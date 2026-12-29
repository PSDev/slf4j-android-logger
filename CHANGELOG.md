Change Log
==========

Version 2.0.0 *(unreleased)*
--------------------------------

* Requires SLF4J 2.0.x. Apps on SLF4J 1.7.x have to stay on version 1.0.5
* Requires Android 7.0 (API 24) and is published as AAR instead of JAR
* Added support for the fluent logging API of SLF4J 2
* Removed the `org.slf4j.impl` binding classes, SLF4J now finds the library through `ServiceLoader`
* Fixed missing caller information for loggers named after an inner class
* Fixed an exception for logger names containing regex characters

Version 1.0.5 *(2016-04-23)*
--------------------------------

* Updated dependencies

Version 1.0.4 *(2014-07-27)*
--------------------------------

* Fixed DEBUG level error (#3)

Version 1.0.3 *(2014-06-01)*
----------------------------

* Updated dependencies

Version 1.0.2 *(2013-12-20)*
----------------------------

* Changed log level to be an enum

Version 1.0.1 *(2013-09-11)*
----------------------------

* Updated dependencies

Version 1.0.0 *(2013-04-01)*
----------------------------

* Initial release.
