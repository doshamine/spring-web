package ru.netology.service;

import org.springframework.stereotype.Service;
import ru.netology.exception.NotFoundException;
import ru.netology.model.Post;
import ru.netology.repository.PostEntity;
import ru.netology.repository.PostMapper;
import ru.netology.repository.PostRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PostService {
  private final PostRepository repository;

  public PostService(PostRepository repository) {
    this.repository = repository;
  }

  public List<Post> all() {
    return repository.all().stream()
      .filter((PostEntity p) -> !p.isRemoved())
      .map(PostMapper::toDomain)
      .collect(Collectors.toList());
  }

  public Post getById(long id) {
    PostEntity postEntity = repository.getById(id).orElseThrow(NotFoundException::new);

    if (postEntity.isRemoved()) {
      throw new NotFoundException();
    }

    return PostMapper.toDomain(postEntity);
  }

  public Post save(Post post) {
    Optional<PostEntity> optionalPostEntity = repository.getById(post.getId());

    if (optionalPostEntity.isPresent() && optionalPostEntity.get().isRemoved()) {
      throw new NotFoundException();
    }

    PostEntity postEntity = repository.save(PostMapper.toEntity(post))
      .orElseThrow(NotFoundException::new);
    return PostMapper.toDomain(postEntity);
  }

  public void removeById(long id) {
    PostEntity postEntity = repository.getById(id).orElseThrow(NotFoundException::new);

    if (postEntity.isRemoved()) {
      throw new NotFoundException();
    }

    postEntity.setRemoved(true);
    repository.save(postEntity).orElseThrow(NotFoundException::new);
  }
}

