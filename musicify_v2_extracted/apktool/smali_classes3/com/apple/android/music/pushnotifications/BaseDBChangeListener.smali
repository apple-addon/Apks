.class public abstract Lcom/apple/android/music/pushnotifications/BaseDBChangeListener;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/model/notifications/DBChangeListener;


# static fields
.field private static final TAG:Ljava/lang/String; = "BaseDBChangeListener"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onItemInserted(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onItemUpdatedByBannerSetId(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onTableDropped()V
    .locals 0

    .line 1
    return-void
.end method

.method public onUpgradeNeeded(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->enqueueRestoreInappNotificationsJob()V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method
