.class public Lm6/s$i$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/s$i;->handleMessage(Landroid/os/Message;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/a<",
        "Lc6/b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lm6/s$i;


# direct methods
.method public constructor <init>(Lm6/s$i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/s$i$b;->a:Lm6/s$i;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lc6/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lm6/s$i$b;->a:Lm6/s$i;

    .line 2
    .line 3
    iget-object v0, v0, Lm6/s$i;->a:Lm6/s;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lm6/s;->o2(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lm6/s$i$b;->a:Lm6/s$i;

    .line 13
    .line 14
    iget-object v0, v0, Lm6/s$i;->a:Lm6/s;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {v0, p1}, Lc6/f;->m(Landroid/content/Context;Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getInstance()Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget-object v0, p0, Lm6/s$i$b;->a:Lm6/s$i;

    .line 32
    .line 33
    iget-object v0, v0, Lm6/s$i;->a:Lm6/s;

    .line 34
    .line 35
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-static {v0}, Lc6/f;->c(Landroid/content/Context;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v1, Lm6/s$i$b$a;

    .line 44
    .line 45
    invoke-direct {v1, p0}, Lm6/s$i$b$a;-><init>(Lm6/s$i$b;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->fetchSession(Ljava/lang/String;Lc6/a;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    invoke-static {}, Lm6/s;->f2()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "handler\uff1aonError: "

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lm6/s$i$b;->a:Lm6/s$i;

    .line 30
    .line 31
    iget-object p1, p1, Lm6/s$i;->a:Lm6/s;

    .line 32
    .line 33
    invoke-static {p1}, Lm6/s;->Z1(Lm6/s;)Landroid/os/Handler;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const/4 v0, 0x1

    .line 38
    invoke-virtual {p1, v0}, Landroid/os/Handler;->hasMessages(I)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_0

    .line 43
    .line 44
    iget-object p1, p0, Lm6/s$i$b;->a:Lm6/s$i;

    .line 45
    .line 46
    iget-object p1, p1, Lm6/s$i;->a:Lm6/s;

    .line 47
    .line 48
    invoke-static {p1}, Lm6/s;->Z1(Lm6/s;)Landroid/os/Handler;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 53
    .line 54
    .line 55
    :cond_0
    iget-object p1, p0, Lm6/s$i$b;->a:Lm6/s$i;

    .line 56
    .line 57
    iget-object p1, p1, Lm6/s$i;->a:Lm6/s;

    .line 58
    .line 59
    invoke-static {p1}, Lm6/s;->b2(Lm6/s;)Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_1

    .line 64
    .line 65
    iget-object p1, p0, Lm6/s$i$b;->a:Lm6/s$i;

    .line 66
    .line 67
    iget-object p1, p1, Lm6/s$i;->a:Lm6/s;

    .line 68
    .line 69
    invoke-static {p1}, Lm6/s;->Z1(Lm6/s;)Landroid/os/Handler;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    const-wide/16 v1, 0x7d0

    .line 74
    .line 75
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 76
    .line 77
    .line 78
    :cond_1
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lm6/s$i$b;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
