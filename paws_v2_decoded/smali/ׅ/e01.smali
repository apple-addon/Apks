.class public final Lׅ/e01;
.super Landroid/os/Handler;
.source "_"


# instance fields
.field public final B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

.field public final В:Lcom/maxmpz/app/base/BaseApplication;


# direct methods
.method public constructor <init>(Landroid/os/Looper;Lcom/maxmpz/app/base/BaseApplication;Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lׅ/e01;->В:Lcom/maxmpz/app/base/BaseApplication;

    .line 5
    .line 6
    iput-object p3, p0, Lׅ/e01;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 3

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_2

    .line 5
    .line 6
    const/4 p1, 0x2

    .line 7
    if-eq v0, p1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lׅ/e01;->B:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->f:Lׅ/c01;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 18
    .line 19
    const/16 v2, 0x1a

    .line 20
    .line 21
    if-lt v1, v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Landroid/os/Handler;->removeMessages(I)V

    .line 24
    .line 25
    .line 26
    iget-boolean p1, v0, Lׅ/c01;->Н:Z

    .line 27
    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    sget-object p1, Lׅ/gx0;->e:Ljava/lang/Object;

    .line 31
    .line 32
    iget-object p1, v0, Lׅ/c01;->В:Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 33
    .line 34
    invoke-static {p1}, Lׅ/fb0;->у(Lcom/maxmpz/audioplayer/player/PlayerServiceCore;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    :goto_0
    return-void

    .line 38
    :cond_2
    sget-object v0, Lcom/maxmpz/audioplayer/player/PSMediaButtonReceiver;->В:Lׅ/i01;

    .line 39
    .line 40
    iget-object v0, p0, Lׅ/e01;->В:Lcom/maxmpz/app/base/BaseApplication;

    .line 41
    .line 42
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 43
    .line 44
    const-string v1, "null cannot be cast to non-null type android.content.Intent"

    .line 45
    .line 46
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    check-cast p1, Landroid/content/Intent;

    .line 50
    .line 51
    invoke-static {v0, p1}, Lׅ/i01;->х(Landroid/content/Context;Landroid/content/Intent;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method
