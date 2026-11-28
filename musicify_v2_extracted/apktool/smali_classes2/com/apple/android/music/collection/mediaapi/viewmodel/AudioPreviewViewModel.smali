.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\r\u0010\r\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u000e\u0010\u0003R*\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013\"\u0004\u0008\u0014\u0010\u0015R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0017\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001a\"\u0004\u0008\u001b\u0010\u001cR\u001c\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001fR\u0017\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u001d8F\u00a2\u0006\u0006\u001a\u0004\u0008 \u0010!\u00a8\u0006#"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;",
        "Landroidx/lifecycle/b0;",
        "<init>",
        "()V",
        "",
        "progress",
        "",
        "updatePreviewPlayProgress",
        "(F)V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "item",
        "playPreviewForEntity",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "resetPreviewState",
        "onCleared",
        "Lz0/t0;",
        "itemPreviewed",
        "Lz0/t0;",
        "getItemPreviewed",
        "()Lz0/t0;",
        "setItemPreviewed",
        "(Lz0/t0;)V",
        "Lb8/c;",
        "previewPlayer",
        "Lb8/c;",
        "getPreviewPlayer",
        "()Lb8/c;",
        "setPreviewPlayer",
        "(Lb8/c;)V",
        "LQj/j0;",
        "_previewProgressStateFlow",
        "LQj/j0;",
        "getPreviewProgressStateFlow",
        "()LQj/j0;",
        "previewProgressStateFlow",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private _previewProgressStateFlow:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field private itemPreviewed:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private previewPlayer:Lb8/c;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->itemPreviewed:Lz0/t0;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->_previewProgressStateFlow:LQj/j0;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final getItemPreviewed()Lz0/t0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/t0<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->itemPreviewed:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPreviewPlayer()Lb8/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->previewPlayer:Lb8/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPreviewProgressStateFlow()LQj/j0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/j0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->_previewProgressStateFlow:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public onCleared()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->itemPreviewed:Lz0/t0;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-interface {v0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->previewPlayer:Lb8/c;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v2, v0, Lb8/c;->b:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 15
    .line 16
    invoke-virtual {v2}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->stop()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lb8/c;->c()V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->previewPlayer:Lb8/c;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, Lb8/c;->b()V

    .line 27
    .line 28
    .line 29
    :cond_1
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->previewPlayer:Lb8/c;

    .line 30
    .line 31
    return-void
.end method

.method public final playPreviewForEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 4

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->previewPlayer:Lb8/c;

    .line 7
    .line 8
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->itemPreviewed:Lz0/t0;

    .line 12
    .line 13
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const/4 v1, 0x0

    .line 18
    if-ne p1, v0, :cond_1

    .line 19
    .line 20
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->itemPreviewed:Lz0/t0;

    .line 21
    .line 22
    invoke-interface {p1, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->getPreviewProgressStateFlow()LQj/j0;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {p1, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->previewPlayer:Lb8/c;

    .line 38
    .line 39
    if-eqz p0, :cond_0

    .line 40
    .line 41
    iget-object p1, p0, Lb8/c;->b:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->pause()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Lb8/c;->c()V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void

    .line 50
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->_previewProgressStateFlow:LQj/j0;

    .line 51
    .line 52
    const v2, 0x3c23d70a    # 0.01f

    .line 53
    .line 54
    .line 55
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-interface {v0, v2}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 67
    .line 68
    sget-object v2, LXj/b;->b:LXj/b;

    .line 69
    .line 70
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel$a;

    .line 71
    .line 72
    invoke-direct {v3, p1, p0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel$a;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;Lkotlin/coroutines/Continuation;)V

    .line 73
    .line 74
    .line 75
    const/4 p0, 0x2

    .line 76
    invoke-static {v0, v2, v1, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public final resetPreviewState()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->itemPreviewed:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->itemPreviewed:Lz0/t0;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-interface {v0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->previewPlayer:Lb8/c;

    .line 29
    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    iget-object v0, p0, Lb8/c;->b:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->stop()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Lb8/c;->c()V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void
.end method

.method public final setItemPreviewed(Lz0/t0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->itemPreviewed:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method

.method public final setPreviewPlayer(Lb8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->previewPlayer:Lb8/c;

    .line 2
    .line 3
    return-void
.end method

.method public final updatePreviewPlayProgress(F)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->itemPreviewed:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    const/16 v1, 0x64

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    int-to-float v2, v1

    .line 20
    div-float v2, p1, v2

    .line 21
    .line 22
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v0, v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewProgress(Ljava/lang/Float;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    cmpl-float v2, p1, v0

    .line 31
    .line 32
    if-lez v2, :cond_1

    .line 33
    .line 34
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->_previewProgressStateFlow:LQj/j0;

    .line 35
    .line 36
    int-to-float v1, v1

    .line 37
    div-float v1, p1, v1

    .line 38
    .line 39
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-interface {v2, v1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    const/high16 v1, 0x42c80000    # 100.0f

    .line 47
    .line 48
    cmpl-float p1, p1, v1

    .line 49
    .line 50
    if-ltz p1, :cond_3

    .line 51
    .line 52
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->itemPreviewed:Lz0/t0;

    .line 53
    .line 54
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 59
    .line 60
    if-eqz p1, :cond_2

    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    if-eqz p1, :cond_2

    .line 67
    .line 68
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-virtual {p1, v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewPlaying(Ljava/lang/Boolean;)V

    .line 71
    .line 72
    .line 73
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;->itemPreviewed:Lz0/t0;

    .line 74
    .line 75
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 80
    .line 81
    if-eqz p0, :cond_3

    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    if-eqz p0, :cond_3

    .line 88
    .line 89
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->setPreviewProgress(Ljava/lang/Float;)V

    .line 94
    .line 95
    .line 96
    :cond_3
    return-void
.end method
