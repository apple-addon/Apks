.class public abstract Lcom/apple/android/music/player/fragment/e;
.super Lcom/apple/android/music/player/fragment/m;
.source "MusicApp"

# interfaces
.implements Lha/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/fragment/e$d;,
        Lcom/apple/android/music/player/fragment/e$e;,
        Lcom/apple/android/music/player/fragment/e$c;
    }
.end annotation


# static fields
.field public static final synthetic k0:I


# instance fields
.field public Z:Lcom/apple/android/music/model/BaseContentItem;

.field public a0:[B

.field public b0:Landroid/animation/AnimatorSet;

.field public c0:Landroid/util/Size;

.field public d0:Landroid/graphics/Matrix;

.field public final e0:Lcom/apple/android/music/player/fragment/e$d;

.field public final f0:Lcom/apple/android/music/player/fragment/e$e;

.field public g0:Z

.field public h0:Z

.field public i0:I

.field public j0:Landroid/view/accessibility/AccessibilityManager;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/fragment/m;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/player/fragment/e$d;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/fragment/e$d;-><init>(Lcom/apple/android/music/player/fragment/e;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/e;->e0:Lcom/apple/android/music/player/fragment/e$d;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/player/fragment/e$e;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/fragment/e$e;-><init>(Lcom/apple/android/music/player/fragment/e;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/e;->f0:Lcom/apple/android/music/player/fragment/e$e;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/e;->g0:Z

    .line 20
    .line 21
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/e;->h0:Z

    .line 22
    .line 23
    iput v0, p0, Lcom/apple/android/music/player/fragment/e;->i0:I

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public D1()V
    .locals 7

    .line 1
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/e;->e0:Lcom/apple/android/music/player/fragment/e$d;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LJ4/B;->m(Lz3/F$c;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, LJ4/B;->Y(Lz3/F$c;)V

    .line 13
    .line 14
    .line 15
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/e;->f0:Lcom/apple/android/music/player/fragment/e$e;

    .line 16
    .line 17
    invoke-static {v2}, Lcom/apple/android/music/player/e;->H(LJ4/B$a;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v2}, Lcom/apple/android/music/player/e;->F(LJ4/B$a;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, LJ4/B;->i0()Lz3/y;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v1, v2}, Lcom/apple/android/music/player/fragment/e$d;->onMediaMetadataChanged(Lz3/y;)V

    .line 28
    .line 29
    .line 30
    const/4 v2, 0x5

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x4

    .line 33
    const/16 v5, 0x8

    .line 34
    .line 35
    const/16 v6, 0x9

    .line 36
    .line 37
    filled-new-array {v4, v2, v3, v5, v6}, [I

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-static {v2}, Lcom/apple/android/music/player/f1;->c([I)Lz3/F$b;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v1, v0, v2}, Lcom/apple/android/music/player/fragment/e$d;->onEvents(Lz3/F;Lz3/F$b;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, LJ4/B;->g()Landroid/os/Bundle;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/m;->J1(Landroid/os/Bundle;)V

    .line 53
    .line 54
    .line 55
    :cond_0
    return-void
.end method

.method public final varargs N1(I[I)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->S1()Landroid/view/View;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/e;->j0:Landroid/view/accessibility/AccessibilityManager;

    .line 7
    .line 8
    invoke-virtual {v2}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/high16 v3, 0x3f800000    # 1.0f

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/view/View;->getAlpha()F

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    cmpl-float v2, v2, v3

    .line 21
    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    sget-object v2, Landroid/view/View;->ALPHA:Landroid/util/Property;

    .line 26
    .line 27
    if-nez p1, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v3, 0x0

    .line 31
    :goto_0
    const/4 v4, 0x1

    .line 32
    new-array v4, v4, [F

    .line 33
    .line 34
    aput v3, v4, v0

    .line 35
    .line 36
    invoke-static {v1, v2, v4}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    new-instance v3, Landroid/animation/AnimatorSet;

    .line 41
    .line 42
    invoke-direct {v3}, Landroid/animation/AnimatorSet;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v3, v2}, Landroid/animation/AnimatorSet;->play(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/e;->Q1(I)Landroid/animation/Animator;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    if-eqz v5, :cond_2

    .line 54
    .line 55
    invoke-virtual {v4, v5}, Landroid/animation/AnimatorSet$Builder;->with(Landroid/animation/Animator;)Landroid/animation/AnimatorSet$Builder;

    .line 56
    .line 57
    .line 58
    :cond_2
    if-nez p1, :cond_3

    .line 59
    .line 60
    invoke-virtual {v1, p1}, Landroid/view/View;->setVisibility(I)V

    .line 61
    .line 62
    .line 63
    new-instance v1, Landroid/view/animation/AccelerateInterpolator;

    .line 64
    .line 65
    invoke-direct {v1}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2, v1}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_3
    new-instance v1, Landroid/view/animation/DecelerateInterpolator;

    .line 73
    .line 74
    invoke-direct {v1}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2, v1}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 78
    .line 79
    .line 80
    :goto_1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/e;->Z1(I)V

    .line 81
    .line 82
    .line 83
    array-length v1, p2

    .line 84
    if-nez v1, :cond_4

    .line 85
    .line 86
    const-wide/16 v0, 0x1f4

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_4
    aget p2, p2, v0

    .line 90
    .line 91
    int-to-long v0, p2

    .line 92
    :goto_2
    invoke-virtual {v3, v0, v1}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 93
    .line 94
    .line 95
    new-instance p2, Lcom/apple/android/music/player/fragment/e$a;

    .line 96
    .line 97
    invoke-direct {p2, p0, p1}, Lcom/apple/android/music/player/fragment/e$a;-><init>(Lcom/apple/android/music/player/fragment/e;I)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v3, p2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 101
    .line 102
    .line 103
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/e;->b0:Landroid/animation/AnimatorSet;

    .line 104
    .line 105
    if-eqz p1, :cond_5

    .line 106
    .line 107
    invoke-virtual {p1}, Landroid/animation/AnimatorSet;->cancel()V

    .line 108
    .line 109
    .line 110
    :cond_5
    iput-object v3, p0, Lcom/apple/android/music/player/fragment/e;->b0:Landroid/animation/AnimatorSet;

    .line 111
    .line 112
    invoke-virtual {v3}, Landroid/animation/AnimatorSet;->start()V

    .line 113
    .line 114
    .line 115
    return-void
.end method

.method public final O1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 2
    .line 3
    const v1, 0x7f0a077b

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/os/Handler;->hasMessages(I)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 13
    .line 14
    invoke-virtual {p0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public abstract P1()Lcom/apple/android/music/player/E0;
.end method

.method public abstract Q1(I)Landroid/animation/Animator;
.end method

.method public abstract R1()Landroid/view/View;
.end method

.method public abstract S1()Landroid/view/View;
.end method

.method public abstract T1()Landroid/view/View;
.end method

.method public abstract U1()LDh/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LDh/e<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end method

.method public abstract V1(Lcom/apple/android/music/playback/player/PlaybackFormat;)V
.end method

.method public abstract W1()Z
.end method

.method public abstract X1(I)V
.end method

.method public Y1(IZ)V
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x0

    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->S1()Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p2, p1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    if-nez p1, :cond_2

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->R1()Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    const p2, 0x7f0a08fe

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    move-object p1, v1

    .line 32
    :goto_0
    if-eqz p1, :cond_2

    .line 33
    .line 34
    const/4 p2, 0x1

    .line 35
    invoke-virtual {p1, p2}, Landroid/view/View;->setEnabled(Z)V

    .line 36
    .line 37
    .line 38
    :cond_2
    :goto_1
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/e;->b0:Landroid/animation/AnimatorSet;

    .line 39
    .line 40
    return-void
.end method

.method public Z1(I)V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    if-ne p1, v0, :cond_1

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->R1()Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    const p1, 0x7f0a08fe

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    :goto_0
    if-eqz p0, :cond_1

    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    invoke-virtual {p0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public a2()V
    .locals 3

    .line 1
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->S1()Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, LJ4/B;->isPlaying()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 24
    .line 25
    const v1, 0x7f0a077b

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 33
    .line 34
    const-wide/16 v1, 0xbb8

    .line 35
    .line 36
    invoke-virtual {p0, v0, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public b2(Lz3/y;Lcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/music/player/fragment/e$c;)V
    .locals 5

    .line 1
    iget-boolean p2, p3, Lcom/apple/android/music/player/fragment/e$c;->a:Z

    .line 2
    .line 3
    if-eqz p2, :cond_5

    .line 4
    .line 5
    iget-object p2, p1, Lz3/y;->J:Landroid/os/Bundle;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    const-string v0, "com.apple.android.music.playback.metadata.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK"

    .line 10
    .line 11
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 16
    .line 17
    iput-boolean p2, v0, Lcom/apple/android/music/player/Y0;->M:Z

    .line 18
    .line 19
    :cond_0
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    if-eqz p2, :cond_1

    .line 24
    .line 25
    invoke-virtual {p2}, LJ4/B;->getDuration()J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    cmp-long v0, v0, v2

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 39
    .line 40
    invoke-virtual {p2}, LJ4/B;->getDuration()J

    .line 41
    .line 42
    .line 43
    move-result-wide v1

    .line 44
    const-wide/16 v3, 0x3e8

    .line 45
    .line 46
    div-long/2addr v1, v3

    .line 47
    long-to-int p2, v1

    .line 48
    iput p2, v0, Lcom/apple/android/music/player/Y0;->c:I

    .line 49
    .line 50
    const/16 p2, 0x7a

    .line 51
    .line 52
    invoke-virtual {v0, p2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 53
    .line 54
    .line 55
    const/16 p2, 0x1c0

    .line 56
    .line 57
    invoke-virtual {v0, p2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 58
    .line 59
    .line 60
    const/16 p2, 0x7b

    .line 61
    .line 62
    invoke-virtual {v0, p2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 63
    .line 64
    .line 65
    const/16 p2, 0x1c1

    .line 66
    .line 67
    invoke-virtual {v0, p2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 68
    .line 69
    .line 70
    :cond_1
    invoke-static {p1}, Lcom/apple/android/music/player/P;->a(Lz3/y;)Lcom/apple/android/music/model/BaseContentItem;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/e;->Z:Lcom/apple/android/music/model/BaseContentItem;

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->U1()LDh/e;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    if-eqz p2, :cond_2

    .line 81
    .line 82
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 83
    .line 84
    invoke-static {p1, v0, p2}, Lcom/apple/android/music/player/f1;->d(Lz3/y;Lcom/apple/android/music/model/PlaybackItem;LDh/e;)Lcom/apple/android/music/model/PlaybackItem;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    check-cast p2, Lcom/apple/android/music/model/BaseContentItem;

    .line 89
    .line 90
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_2
    invoke-static {p1}, Lcom/apple/android/music/player/P;->b(Lz3/y;)Lcom/apple/android/music/model/PlaybackItem;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    check-cast p2, Lcom/apple/android/music/model/BaseContentItem;

    .line 98
    .line 99
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 100
    .line 101
    :goto_0
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 102
    .line 103
    if-eqz p2, :cond_4

    .line 104
    .line 105
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/e;->Z:Lcom/apple/android/music/model/BaseContentItem;

    .line 106
    .line 107
    iget-object v1, p1, Lz3/y;->J:Landroid/os/Bundle;

    .line 108
    .line 109
    if-eqz v1, :cond_3

    .line 110
    .line 111
    const-string v2, "com.apple.android.music.playback.metadata.MEDIA_ITEM_TYPE"

    .line 112
    .line 113
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    iput v1, p2, Lcom/apple/android/music/player/e1;->a0:I

    .line 118
    .line 119
    :cond_3
    iput-object v0, p2, Lcom/apple/android/music/common/r;->j:Lcom/apple/android/music/model/BaseContentItem;

    .line 120
    .line 121
    :cond_4
    const/4 p2, 0x3

    .line 122
    invoke-virtual {p0, p2}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 123
    .line 124
    .line 125
    move-result p2

    .line 126
    if-eqz p2, :cond_5

    .line 127
    .line 128
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->C1()V

    .line 129
    .line 130
    .line 131
    :cond_5
    iget-object p1, p1, Lz3/y;->k:[B

    .line 132
    .line 133
    iget-boolean p2, p3, Lcom/apple/android/music/player/fragment/e$c;->b:Z

    .line 134
    .line 135
    if-nez p2, :cond_7

    .line 136
    .line 137
    if-nez p1, :cond_6

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_6
    return-void

    .line 141
    :cond_7
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->P1()Lcom/apple/android/music/player/E0;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->m1()Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    iget-object p3, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 150
    .line 151
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/player/fragment/m;->F1(Lq8/w0;Lcom/apple/android/music/player/PlayerTransitionImageView;Lcom/apple/android/music/model/PlaybackItem;)V

    .line 152
    .line 153
    .line 154
    return-void
.end method

.method public abstract c2(Lz3/M;)V
.end method

.method public abstract getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
.end method

.method public final i1(F)Landroid/util/Size;
    .locals 6

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    cmpl-float v1, p1, v0

    .line 4
    .line 5
    if-ltz v1, :cond_0

    .line 6
    .line 7
    const v1, 0x3fe38e39

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v1, p1

    .line 12
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/e;->c0:Landroid/util/Size;

    .line 13
    .line 14
    invoke-virtual {v2}, Landroid/util/Size;->getHeight()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    new-instance v3, Landroid/util/Size;

    .line 19
    .line 20
    int-to-float v4, v2

    .line 21
    mul-float/2addr v4, v1

    .line 22
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-direct {v3, v4, v2}, Landroid/util/Size;-><init>(II)V

    .line 27
    .line 28
    .line 29
    new-instance v2, Landroid/graphics/Matrix;

    .line 30
    .line 31
    invoke-direct {v2}, Landroid/graphics/Matrix;-><init>()V

    .line 32
    .line 33
    .line 34
    cmpl-float v4, p1, v1

    .line 35
    .line 36
    const/high16 v5, 0x40000000    # 2.0f

    .line 37
    .line 38
    if-lez v4, :cond_1

    .line 39
    .line 40
    div-float/2addr p1, v1

    .line 41
    invoke-virtual {v3}, Landroid/util/Size;->getWidth()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    int-to-float v1, v1

    .line 46
    div-float/2addr v1, v5

    .line 47
    invoke-virtual {v3}, Landroid/util/Size;->getHeight()I

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    int-to-float v4, v4

    .line 52
    div-float/2addr v4, v5

    .line 53
    invoke-virtual {v2, p1, v0, v1, v4}, Landroid/graphics/Matrix;->setScale(FFFF)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    cmpg-float v4, p1, v1

    .line 58
    .line 59
    if-gez v4, :cond_2

    .line 60
    .line 61
    div-float/2addr v1, p1

    .line 62
    invoke-virtual {v3}, Landroid/util/Size;->getWidth()I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    int-to-float p1, p1

    .line 67
    div-float/2addr p1, v5

    .line 68
    invoke-virtual {v3}, Landroid/util/Size;->getHeight()I

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    int-to-float v4, v4

    .line 73
    div-float/2addr v4, v5

    .line 74
    invoke-virtual {v2, v0, v1, p1, v4}, Landroid/graphics/Matrix;->setScale(FFFF)V

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_2
    invoke-virtual {v2, v0, v0}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 79
    .line 80
    .line 81
    :goto_1
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/e;->d0:Landroid/graphics/Matrix;

    .line 82
    .line 83
    invoke-virtual {p1, v2}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->u1()Landroid/view/TextureView;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-virtual {p0, v2}, Landroid/view/TextureView;->setTransform(Landroid/graphics/Matrix;)V

    .line 91
    .line 92
    .line 93
    return-object v3
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/player/fragment/m;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const v0, 0x7f07051e

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    new-instance v0, Landroid/util/Size;

    .line 16
    .line 17
    invoke-direct {v0, p1, p1}, Landroid/util/Size;-><init>(II)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/e;->c0:Landroid/util/Size;

    .line 21
    .line 22
    new-instance p1, Landroid/graphics/Matrix;

    .line 23
    .line 24
    invoke-direct {p1}, Landroid/graphics/Matrix;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/e;->d0:Landroid/graphics/Matrix;

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/graphics/Matrix;->reset()V

    .line 30
    .line 31
    .line 32
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 33
    .line 34
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const-string v0, "accessibility"

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Landroid/view/accessibility/AccessibilityManager;

    .line 45
    .line 46
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/e;->j0:Landroid/view/accessibility/AccessibilityManager;

    .line 47
    .line 48
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/player/fragment/m;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->O1()V

    .line 5
    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    new-array v0, p1, [I

    .line 9
    .line 10
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/player/fragment/e;->N1(I[I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->a2()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/e;->e0:Lcom/apple/android/music/player/fragment/e$d;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, LJ4/B;->m(Lz3/F$c;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/e;->f0:Lcom/apple/android/music/player/fragment/e$e;

    .line 16
    .line 17
    invoke-static {p0}, Lcom/apple/android/music/player/e;->H(LJ4/B$a;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/player/fragment/m;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    new-instance v0, Lcom/apple/android/music/player/fragment/a;

    .line 9
    .line 10
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/fragment/a;-><init>(Lcom/apple/android/music/player/fragment/e;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/RecyclerView;->j(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->T1()Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->T1()Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    new-instance v0, Lcom/apple/android/music/player/fragment/b;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/fragment/b;-><init>(Lcom/apple/android/music/player/fragment/e;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->T1()Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    new-instance v0, Lcom/apple/android/music/player/fragment/c;

    .line 39
    .line 40
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/fragment/c;-><init>(Lcom/apple/android/music/player/fragment/e;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    new-instance p2, Lcom/apple/android/music/player/fragment/d;

    .line 47
    .line 48
    const/4 v0, 0x0

    .line 49
    invoke-direct {p2, p0, v0}, Lcom/apple/android/music/player/fragment/d;-><init>(Ljava/lang/Object;I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, p2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final p1()Landroid/util/Size;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/e;->c0:Landroid/util/Size;

    .line 2
    .line 3
    return-object p0
.end method

.method public r1(Landroid/os/Message;)Landroid/util/SparseArray;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/Message;",
            ")",
            "Landroid/util/SparseArray<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/player/fragment/e$b;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/fragment/e$b;-><init>(Lcom/apple/android/music/player/fragment/e;)V

    .line 9
    .line 10
    .line 11
    const p0, 0x7f0a077b

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, p0, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-object p1
.end method

.method public final v1()Landroid/graphics/Matrix;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/e;->d0:Landroid/graphics/Matrix;

    .line 2
    .line 3
    return-object p0
.end method

.method public y1(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/player/fragment/m;->y1(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-boolean p1, p0, Lcom/apple/android/music/player/fragment/e;->h0:Z

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->W1()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iput-boolean p1, p0, Lcom/apple/android/music/player/fragment/e;->h0:Z

    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public z1(I)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/player/fragment/m;->z1(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroidx/fragment/app/o;->hashCode()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-ne v0, p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->O1()V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    new-array v0, p1, [I

    .line 25
    .line 26
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/player/fragment/e;->N1(I[I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->a2()V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method
