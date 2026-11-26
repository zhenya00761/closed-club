INSERT INTO users (full_name) VALUES
    ('Иван Иванов'),
    ('Пётр Петров'),
    ('Александр Смирнов'),
    ('Дмитрий Козлов'),
    ('Сергей Новиков'),
    ('Андрей Морозов'),
    ('Максим Волков'),
    ('Артём Соколов'),
    ('Михаил Лебедев'),
    ('Никита Попов');

INSERT INTO qrcode (qrcode, user_id)
SELECT
    gen_random_uuid(),
    users.id
FROM users
CROSS JOIN generate_series(1, 3);
