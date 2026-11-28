.class Lcom/apple/android/music/model/notifications/InappNotificationsDB$4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/model/notifications/InappNotificationsDB;->getNotificationSingle(Ljava/lang/String;)Lzh/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lzh/p<",
        "Lcom/apple/android/music/model/notifications/InappPayload;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/model/notifications/InappNotificationsDB;

.field final synthetic val$target:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/notifications/InappNotificationsDB;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$4;->this$0:Lcom/apple/android/music/model/notifications/InappNotificationsDB;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$4;->val$target:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public subscribe(Lzh/n;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/n<",
            "Lcom/apple/android/music/model/notifications/InappPayload;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$4;->this$0:Lcom/apple/android/music/model/notifications/InappNotificationsDB;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/InappNotificationsDB$4;->val$target:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0, p0}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->b(Lcom/apple/android/music/model/notifications/InappNotificationsDB;Ljava/lang/String;)Lcom/apple/android/music/model/notifications/InappPayload;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p1, LMh/a$a;

    .line 10
    .line 11
    invoke-virtual {p1}, LMh/a$a;->e()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1, p0}, LMh/a$a;->a(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance p0, Ljava/lang/Throwable;

    .line 24
    .line 25
    const-string v0, "no currently valid notification"

    .line 26
    .line 27
    invoke-direct {p0, v0}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, p0}, LMh/a$a;->c(Ljava/lang/Throwable;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
.end method
