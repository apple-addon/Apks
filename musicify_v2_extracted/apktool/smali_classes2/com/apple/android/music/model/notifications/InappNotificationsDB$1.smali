.class Lcom/apple/android/music/model/notifications/InappNotificationsDB$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/model/notifications/InappNotificationsDB;-><init>(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/model/notifications/InappNotificationsDB;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/notifications/InappNotificationsDB;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$1;->this$0:Lcom/apple/android/music/model/notifications/InappNotificationsDB;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)Z
    .locals 1

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Ljava/lang/String;

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$1;->this$0:Lcom/apple/android/music/model/notifications/InappNotificationsDB;

    .line 11
    .line 12
    invoke-static {p0, p1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->h(Lcom/apple/android/music/model/notifications/InappNotificationsDB;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :goto_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method
