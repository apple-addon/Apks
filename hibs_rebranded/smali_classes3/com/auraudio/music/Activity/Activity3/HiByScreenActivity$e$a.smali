.class public Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;->outputStart()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$a;->a:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Integer;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Lcom/hiby/music/roon/RoonServer;->pause()V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$a;->a:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;

    .line 19
    .line 20
    iget-object p1, p1, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;->b:Ljava/lang/ref/WeakReference;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;->z3(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;)Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const v0, 0x7f1305ae

    .line 33
    .line 34
    .line 35
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$a;->a:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;->b:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;->A3(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$a;->a:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;->b:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;->A3(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$a;->a(Ljava/lang/Integer;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e$a;->a:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$e;->b:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;

    .line 10
    .line 11
    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;->y3(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;Loa/c;)Loa/c;

    .line 12
    .line 13
    .line 14
    return-void
.end method
