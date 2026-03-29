package ru.netology.repository;

import ru.netology.model.Post;

public class PostMapper {
  public static Post toDomain(PostEntity entity) {
    Post post = new Post();
    post.setId(entity.getId());
    post.setContent(entity.getContent());
    return post;
  }

  public static PostEntity toEntity(Post post) {
    PostEntity entity = new PostEntity();
    entity.setId(post.getId());
    entity.setContent(post.getContent());
    return entity;
  }
}
