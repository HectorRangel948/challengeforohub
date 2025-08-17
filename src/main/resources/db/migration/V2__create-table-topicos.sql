create table topicos(
    id bigint not null auto_increment,
    titulo varchar(500) not null,
    mensaje varchar(2000) not null,
    fecha_creacion Date not null,
    usuario bigint not null,

    primary key(id),
    constraint fk_topico_usuario_id foreign key(usuario) references usuarios(id)

);