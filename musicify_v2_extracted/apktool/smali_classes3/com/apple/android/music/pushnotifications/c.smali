.class public final synthetic Lcom/apple/android/music/pushnotifications/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(ZLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/pushnotifications/c;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/pushnotifications/c;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/pushnotifications/c;->b:Ljava/lang/String;

    .line 2
    .line 3
    iget-boolean p0, p0, Lcom/apple/android/music/pushnotifications/c;->a:Z

    .line 4
    .line 5
    invoke-static {v0, p0}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->e(Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
