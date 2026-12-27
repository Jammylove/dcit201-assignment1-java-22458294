# Q4 Abstraction

## Trying to create Notification directly

I tried:

Notification n = new Notification("0244123456", "Hello");

Error:

Notification is abstract; cannot be instantiated

Notification is abstract because it is only a general template.
It does not know its channel, how to validate its recipient,
or its cost. Only subclasses like SmsNotification,
EmailNotification and PushNotification know those details.

## Abstract class vs interface

Notification is an abstract class because all notifications
share state (recipient and message), a constructor, and
common behaviour in send(). Subclasses must implement
getChannel(), isValidRecipient() and getCost().

Schedulable is an interface because scheduling is an optional
capability, not something every notification has. Only
SmsNotification and EmailNotification implement it.
PushNotification does not.

A class can extend only one class, but it can implement
many interfaces. NotificationService uses instanceof to
check which notifications are Schedulable before scheduling.