package service;

import model.Notification;

public interface Notifier {
    void send(Notification notification);

    String getChannelName();
}
