CREATE DATABASE IF NOT EXISTS identity-provisioning;

ALTER DATABASE identity-provisioning
  DEFAULT CHARACTER SET utf8
  DEFAULT COLLATE utf8_general_ci;

CREATE USER IF NOT EXISTS 'identity-provisioning'@'%' IDENTIFIED BY 'identity-provisioning';

GRANT ALL PRIVILEGES ON identity-provisioning.* TO 'identity-provisioning'@'%';

FLUSH PRIVILEGES;
