.class public Lm6/s$i$a;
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
    iput-object p1, p0, Lm6/s$i$a;->a:Lm6/s$i;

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
    iget-object v0, p0, Lm6/s$i$a;->a:Lm6/s$i;

    .line 2
    .line 3
    iget-object v0, v0, Lm6/s$i;->a:Lm6/s;

    .line 4
    .line 5
    invoke-static {v0}, Lm6/s;->V1(Lm6/s;)LP6/R1;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lm6/s$i$a;->a:Lm6/s$i;

    .line 12
    .line 13
    iget-object v0, v0, Lm6/s$i;->a:Lm6/s;

    .line 14
    .line 15
    invoke-static {v0}, Lm6/s;->V1(Lm6/s;)LP6/R1;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lm6/s$i$a;->a:Lm6/s$i;

    .line 26
    .line 27
    iget-object v0, v0, Lm6/s$i;->a:Lm6/s;

    .line 28
    .line 29
    invoke-static {v0}, Lm6/s;->V1(Lm6/s;)LP6/R1;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object v0, p0, Lm6/s$i$a;->a:Lm6/s$i;

    .line 37
    .line 38
    iget-object v0, v0, Lm6/s$i;->a:Lm6/s;

    .line 39
    .line 40
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v0}, Lm6/s;->o2(Landroid/content/Context;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lm6/s$i$a;->a:Lm6/s$i;

    .line 48
    .line 49
    iget-object v0, v0, Lm6/s$i;->a:Lm6/s;

    .line 50
    .line 51
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-static {v0, p1}, Lc6/f;->m(Landroid/content/Context;Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getInstance()Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    iget-object v0, p0, Lm6/s$i$a;->a:Lm6/s$i;

    .line 67
    .line 68
    iget-object v0, v0, Lm6/s$i;->a:Lm6/s;

    .line 69
    .line 70
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-static {v0}, Lc6/f;->c(Landroid/content/Context;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    new-instance v1, Lm6/s$i$a$a;

    .line 79
    .line 80
    invoke-direct {v1, p0}, Lm6/s$i$a$a;-><init>(Lm6/s$i$a;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->fetchSession(Ljava/lang/String;Lc6/a;)V

    .line 84
    .line 85
    .line 86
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
    iget-object p1, p0, Lm6/s$i$a;->a:Lm6/s$i;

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
    const/4 v0, 0x0

    .line 38
    const-wide/16 v1, 0x7d0

    .line 39
    .line 40
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lm6/s$i$a;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
