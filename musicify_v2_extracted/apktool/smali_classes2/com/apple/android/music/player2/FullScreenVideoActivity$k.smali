.class public final Lcom/apple/android/music/player2/FullScreenVideoActivity$k;
.super Landroid/database/ContentObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player2/FullScreenVideoActivity;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final a:Landroid/media/AudioManager;

.field public b:Ljava/lang/Integer;

.field public final synthetic c:Lcom/apple/android/music/player2/FullScreenVideoActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;Landroid/os/Handler;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$k;->c:Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroid/database/ContentObserver;-><init>(Landroid/os/Handler;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "audio"

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    instance-of p2, p1, Landroid/media/AudioManager;

    .line 13
    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    check-cast p1, Landroid/media/AudioManager;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    iput-object p1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$k;->a:Landroid/media/AudioManager;

    .line 21
    .line 22
    const/4 p1, -0x1

    .line 23
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$k;->b:Ljava/lang/Integer;

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final deliverSelfNotifications()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final onChange(Z)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$k;->a:Landroid/media/AudioManager;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x3

    .line 6
    invoke-virtual {p1, v0}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$k;->b:Ljava/lang/Integer;

    .line 17
    .line 18
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    iput-object v0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$k;->b:Ljava/lang/Integer;

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    sget v0, Lcom/apple/android/music/player2/FullScreenVideoActivity;->n0:I

    .line 29
    .line 30
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoActivity$k;->c:Lcom/apple/android/music/player2/FullScreenVideoActivity;

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player2/FullScreenVideoActivity;->T(Landroid/media/AudioManager;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method
