package ru.netology.repository;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class PostRepository {
  private final Map<Long, PostEntity> postMap = new ConcurrentHashMap<>();
  private AtomicLong UID = new AtomicLong(1L);

  public List<PostEntity> all() {
    return postMap.values().stream().collect(Collectors.toList());
  }

  public Optional<PostEntity> getById(long id) {
    return Optional.ofNullable(postMap.get(id));
  }

  public Optional<PostEntity> save(PostEntity post) {
    long id = post.getId();

    if (id == 0) {
      id = UID.getAndIncrement();
      post.setId(id);
    } else {
      PostEntity oldPost = postMap.get(id);
      if (oldPost == null) {
        return Optional.empty();
      }
    }

    postMap.put(id, post);
    return Optional.of(post);
  }

  public Optional<PostEntity> removeById(long id) {
    return Optional.ofNullable(postMap.remove(id));
  }
}
