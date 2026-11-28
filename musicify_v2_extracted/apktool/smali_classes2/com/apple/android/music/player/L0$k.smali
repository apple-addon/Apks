.class public final Lcom/apple/android/music/player/L0$k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lia/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/L0;->D(IILandroid/content/Context;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:Z


# direct methods
.method public constructor <init>(Ljava/lang/ref/WeakReference;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;IIZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;",
            "IIZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/L0$k;->a:Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/L0$k;->b:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/player/L0$k;->c:I

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/player/L0$k;->d:I

    .line 11
    .line 12
    iput-boolean p5, p0, Lcom/apple/android/music/player/L0$k;->e:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onBrowserConnected(LJ4/x;)V
    .locals 3

    .line 1
    const-string v0, "mediaBrowser"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/player/L0$k;->a:Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Landroid/content/Context;

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    sget-object p0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    sget-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/apple/android/music/player/L0$k;->b:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 25
    .line 26
    iget v1, p0, Lcom/apple/android/music/player/L0$k;->c:I

    .line 27
    .line 28
    iget v2, p0, Lcom/apple/android/music/player/L0$k;->d:I

    .line 29
    .line 30
    iget-boolean p0, p0, Lcom/apple/android/music/player/L0$k;->e:Z

    .line 31
    .line 32
    invoke-static {v1, v2, p1, v0, p0}, Lcom/apple/android/music/player/L0;->T(IILandroid/content/Context;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Z)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final onConnectionFailed()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/L0$k;->b:Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 6
    .line 7
    .line 8
    return-void
.end method
