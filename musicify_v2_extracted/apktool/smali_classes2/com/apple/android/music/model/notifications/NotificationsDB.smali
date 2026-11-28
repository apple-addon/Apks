.class public interface abstract Lcom/apple/android/music/model/notifications/NotificationsDB;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public abstract addDBChangeListener(Lcom/apple/android/music/model/notifications/DBChangeListener;)V
.end method

.method public abstract deleteAllNotifications()V
.end method

.method public abstract getNotificationSingle(Ljava/lang/String;)Lzh/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/music/model/notifications/InappPayload;",
            ">;"
        }
    .end annotation
.end method

.method public abstract handleInappNotification(Lcom/apple/android/music/model/notifications/InappPayload;)V
.end method

.method public abstract removeDBChangeListener(Lcom/apple/android/music/model/notifications/DBChangeListener;)V
.end method

.method public abstract setBannerSetClicked(Ljava/lang/String;)V
.end method

.method public abstract updateCurrentUsage(Ljava/lang/String;I)V
.end method

.method public abstract updateNotifications(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/notifications/InappPayload;",
            ">;)V"
        }
    .end annotation
.end method
