ALTER TABLE book_category
DROP
FOREIGN KEY book_category_book_FK;

ALTER TABLE book_category
DROP
FOREIGN KEY book_category_category_FK;

ALTER TABLE book
    ADD `category-id` INT NULL;

ALTER TABLE category
    ADD descrition VARCHAR(255) NULL;

ALTER TABLE book
    ADD CONSTRAINT `FK_BOOK_ON_CATEGORY-ID` FOREIGN KEY (`category-id`) REFERENCES category (id);

ALTER TABLE member_book
    ADD CONSTRAINT fk_memboo_on_book FOREIGN KEY (book_id) REFERENCES book (id);

ALTER TABLE member_book
    ADD CONSTRAINT fk_memboo_on_member FOREIGN KEY (member_id) REFERENCES member (id);

DROP TABLE book_category;

ALTER TABLE book
DROP
COLUMN category;

ALTER TABLE category
DROP
COLUMN `description`;

ALTER TABLE category
DROP
COLUMN id;

ALTER TABLE book
    MODIFY author VARCHAR (255);

ALTER TABLE book
    MODIFY author VARCHAR (255) NULL;

ALTER TABLE member
    MODIFY email VARCHAR (255);

ALTER TABLE member
    MODIFY email VARCHAR (255) NULL;

ALTER TABLE member
    MODIFY full_name VARCHAR (255);

ALTER TABLE member
    MODIFY full_name VARCHAR (255) NULL;

ALTER TABLE book
    MODIFY genere VARCHAR (255);

ALTER TABLE category
    ADD id INT AUTO_INCREMENT NOT NULL PRIMARY KEY;

ALTER TABLE category
    MODIFY name VARCHAR (255);

ALTER TABLE category
    MODIFY name VARCHAR (255) NULL;

ALTER TABLE member
DROP
COLUMN registration_date;

ALTER TABLE member
    ADD registration_date datetime NULL;

ALTER TABLE book
    MODIFY title VARCHAR (255);

ALTER TABLE book
    MODIFY title VARCHAR (255) NULL;
ALTER TABLE book_category
    DROP FOREIGN KEY book_category_book_FK;

ALTER TABLE book_category
    DROP FOREIGN KEY book_category_category_FK;

ALTER TABLE book
    ADD `category-id` INT NULL;

ALTER TABLE category
    ADD descrition VARCHAR(255) NULL;

ALTER TABLE book
    ADD CONSTRAINT `FK_BOOK_ON_CATEGORY-ID` FOREIGN KEY (`category-id`) REFERENCES category (id);

ALTER TABLE member_book
    ADD CONSTRAINT fk_memboo_on_book FOREIGN KEY (book_id) REFERENCES book (id);

ALTER TABLE member_book
    ADD CONSTRAINT fk_memboo_on_member FOREIGN KEY (member_id) REFERENCES member (id);

DROP TABLE book_category;

ALTER TABLE book
    DROP COLUMN category;

ALTER TABLE category
    DROP COLUMN `description`;

ALTER TABLE category
    DROP COLUMN id;

ALTER TABLE book
    MODIFY author VARCHAR(255);

ALTER TABLE book
    MODIFY author VARCHAR(255) NULL;

ALTER TABLE member
    MODIFY email VARCHAR(255);

ALTER TABLE member
    MODIFY email VARCHAR(255) NULL;

ALTER TABLE member
    MODIFY full_name VARCHAR(255);

ALTER TABLE member
    MODIFY full_name VARCHAR(255) NULL;

ALTER TABLE book
    MODIFY genere VARCHAR(255);

ALTER TABLE category
    ADD id INT AUTO_INCREMENT NOT NULL PRIMARY KEY;

ALTER TABLE category
    MODIFY name VARCHAR(255);

ALTER TABLE category
    MODIFY name VARCHAR(255) NULL;

ALTER TABLE member
    DROP COLUMN registration_date;

ALTER TABLE member
    ADD registration_date datetime NULL;

ALTER TABLE book
    MODIFY title VARCHAR(255);

ALTER TABLE book
    MODIFY title VARCHAR(255) NULL;
ALTER TABLE book_category
    DROP FOREIGN KEY book_category_book_FK;

ALTER TABLE book_category
    DROP FOREIGN KEY book_category_category_FK;

ALTER TABLE book
    ADD `category-id` INT NULL;

ALTER TABLE category
    ADD descrition VARCHAR(255) NULL;

ALTER TABLE book
    ADD CONSTRAINT `FK_BOOK_ON_CATEGORY-ID` FOREIGN KEY (`category-id`) REFERENCES category (id);

ALTER TABLE member_book
    ADD CONSTRAINT fk_memboo_on_book FOREIGN KEY (book_id) REFERENCES book (id);

ALTER TABLE member_book
    ADD CONSTRAINT fk_memboo_on_member FOREIGN KEY (member_id) REFERENCES member (id);

DROP TABLE book_category;

ALTER TABLE book
    DROP COLUMN category;

ALTER TABLE category
    DROP COLUMN `description`;

ALTER TABLE category
    DROP COLUMN id;

ALTER TABLE book
    MODIFY author VARCHAR(255);

ALTER TABLE book
    MODIFY author VARCHAR(255) NULL;

ALTER TABLE member
    MODIFY email VARCHAR(255);

ALTER TABLE member
    MODIFY email VARCHAR(255) NULL;

ALTER TABLE member
    MODIFY full_name VARCHAR(255);

ALTER TABLE member
    MODIFY full_name VARCHAR(255) NULL;

ALTER TABLE book
    MODIFY genere VARCHAR(255);

ALTER TABLE category
    ADD id INT AUTO_INCREMENT NOT NULL PRIMARY KEY;

ALTER TABLE category
    MODIFY name VARCHAR(255);

ALTER TABLE category
    MODIFY name VARCHAR(255) NULL;

ALTER TABLE member
    DROP COLUMN registration_date;

ALTER TABLE member
    ADD registration_date datetime NULL;

ALTER TABLE book
    MODIFY title VARCHAR(255);

ALTER TABLE book
    MODIFY title VARCHAR(255) NULL;