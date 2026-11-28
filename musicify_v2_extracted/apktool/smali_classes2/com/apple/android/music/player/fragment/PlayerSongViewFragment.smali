.class public final Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;
.super Lcom/apple/android/music/player/fragment/m;
.source "MusicApp"

# interfaces
.implements Lha/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$a;,
        Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;,
        Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u0005\u0006\u0007B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;",
        "Lcom/apple/android/music/player/fragment/m;",
        "Lha/e;",
        "<init>",
        "()V",
        "b",
        "PlayerListener",
        "a",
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
.field public static final t0:Ljava/lang/String;


# instance fields
.field public final Z:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;

.field public final a0:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$b;

.field public b0:Lq8/la;

.field public c0:Lcom/apple/android/music/player/E0;

.field public d0:Lcom/apple/android/music/model/BaseContentItem;

.field public e0:Z

.field public f0:Landroid/util/Size;

.field public g0:Landroid/graphics/Matrix;

.field public h0:Z

.field public i0:Z

.field public j0:Z

.field public k0:[Landroid/view/View;

.field public final l0:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$c;

.field public final m0:Landroidx/lifecycle/d0;

.field public final n0:Landroidx/lifecycle/d0;

.field public o0:Lq8/Z4;

.field public p0:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3;

.field public q0:Landroid/animation/Animator;

.field public r0:Lcom/apple/android/music/common/views/EmojiKeyboard;

.field public final s0:LJ4/S;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 2
    .line 3
    const-class v1, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, ".DO_HANDLE_LYRICS_RETURN"

    .line 14
    .line 15
    invoke-static {v0, v1}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/fragment/m;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Z:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$b;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$b;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->a0:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$b;

    .line 17
    .line 18
    new-instance v0, Landroid/util/Size;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-direct {v0, v1, v1}, Landroid/util/Size;-><init>(II)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->f0:Landroid/util/Size;

    .line 25
    .line 26
    new-instance v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$c;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$c;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->l0:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$c;

    .line 32
    .line 33
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 34
    .line 35
    const-class v1, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    new-instance v2, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$e;

    .line 42
    .line 43
    invoke-direct {v2, p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$e;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 44
    .line 45
    .line 46
    new-instance v3, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$f;

    .line 47
    .line 48
    invoke-direct {v3, p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$f;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 49
    .line 50
    .line 51
    new-instance v4, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$g;

    .line 52
    .line 53
    invoke-direct {v4, p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$g;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 54
    .line 55
    .line 56
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    iput-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->m0:Landroidx/lifecycle/d0;

    .line 61
    .line 62
    const-class v1, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    new-instance v1, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$h;

    .line 69
    .line 70
    invoke-direct {v1, p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$h;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 71
    .line 72
    .line 73
    new-instance v2, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$i;

    .line 74
    .line 75
    invoke-direct {v2, p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$i;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 76
    .line 77
    .line 78
    new-instance v3, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$j;

    .line 79
    .line 80
    invoke-direct {v3, p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$j;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 81
    .line 82
    .line 83
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->n0:Landroidx/lifecycle/d0;

    .line 88
    .line 89
    new-instance v0, LJ4/S;

    .line 90
    .line 91
    const/16 v1, 0x9

    .line 92
    .line 93
    invoke-direct {v0, p0, v1}, LJ4/S;-><init>(Ljava/lang/Object;I)V

    .line 94
    .line 95
    .line 96
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->s0:LJ4/S;

    .line 97
    .line 98
    return-void
.end method

.method public static P1(Lq8/Z4;)Lq8/Xf;
    .locals 1

    .line 1
    iget-object p0, p0, Lq8/Z4;->d0:Landroid/widget/ViewSwitcher;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/widget/ViewAnimator;->getCurrentView()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    sget-object v0, Landroidx/databinding/g;->a:Landroidx/databinding/DataBinderMapperImpl;

    .line 10
    .line 11
    invoke-static {p0}, Landroidx/databinding/ViewDataBinding;->o(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lq8/Xf;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method

.method public static final newInstance(Landroid/os/Bundle;)Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final D0()Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 2
    .line 3
    if-eqz p0, :cond_8

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const-string v1, "songViewBinding"

    .line 7
    .line 8
    if-eqz p0, :cond_7

    .line 9
    .line 10
    if-eqz p0, :cond_6

    .line 11
    .line 12
    if-eqz p0, :cond_5

    .line 13
    .line 14
    iget-object v2, p0, Lq8/la;->d0:Lq8/Aa;

    .line 15
    .line 16
    iget-object v2, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 17
    .line 18
    if-eqz p0, :cond_4

    .line 19
    .line 20
    if-eqz p0, :cond_3

    .line 21
    .line 22
    if-eqz p0, :cond_2

    .line 23
    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    iget-object v3, p0, Lq8/la;->l0:Lq8/t2;

    .line 27
    .line 28
    iget-object v3, v3, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 29
    .line 30
    if-eqz p0, :cond_0

    .line 31
    .line 32
    iget-object v0, p0, Lq8/la;->f0:Landroid/widget/ImageButton;

    .line 33
    .line 34
    iget-object v1, p0, Lq8/la;->i0:Landroid/widget/ImageView;

    .line 35
    .line 36
    iget-object v4, p0, Lq8/la;->h0:Landroid/widget/ImageView;

    .line 37
    .line 38
    iget-object v5, p0, Lq8/la;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 39
    .line 40
    iget-object v6, p0, Lq8/la;->b0:Landroid/view/View;

    .line 41
    .line 42
    iget-object p0, p0, Lq8/la;->o0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 43
    .line 44
    const/16 v7, 0x8

    .line 45
    .line 46
    new-array v7, v7, [Landroid/view/View;

    .line 47
    .line 48
    const/4 v8, 0x0

    .line 49
    aput-object v1, v7, v8

    .line 50
    .line 51
    const/4 v1, 0x1

    .line 52
    aput-object v4, v7, v1

    .line 53
    .line 54
    const/4 v1, 0x2

    .line 55
    aput-object v2, v7, v1

    .line 56
    .line 57
    const/4 v1, 0x3

    .line 58
    aput-object v5, v7, v1

    .line 59
    .line 60
    const/4 v1, 0x4

    .line 61
    aput-object v6, v7, v1

    .line 62
    .line 63
    const/4 v1, 0x5

    .line 64
    aput-object p0, v7, v1

    .line 65
    .line 66
    const/4 p0, 0x6

    .line 67
    aput-object v3, v7, p0

    .line 68
    .line 69
    const/4 p0, 0x7

    .line 70
    aput-object v0, v7, p0

    .line 71
    .line 72
    invoke-static {v7}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    return-object p0

    .line 77
    :cond_0
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw v0

    .line 81
    :cond_1
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw v0

    .line 85
    :cond_2
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw v0

    .line 89
    :cond_3
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw v0

    .line 93
    :cond_4
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw v0

    .line 97
    :cond_5
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw v0

    .line 101
    :cond_6
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    throw v0

    .line 105
    :cond_7
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    throw v0

    .line 109
    :cond_8
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 110
    .line 111
    return-object p0
.end method

.method public final D1()V
    .locals 5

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
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Z:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/apple/android/music/player/e;->G(Lz3/F$c;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v1}, Lcom/apple/android/music/player/e;->E(Lz3/F$c;)V

    .line 13
    .line 14
    .line 15
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->a0:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$b;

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
    sget-object v2, Lcom/apple/android/music/player/e;->a:Lcom/apple/android/music/player/e;

    .line 24
    .line 25
    invoke-virtual {v0}, LJ4/B;->i0()Lz3/y;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const-string v4, "getMediaMetadata(...)"

    .line 30
    .line 31
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2, v3}, Lcom/apple/android/music/player/e;->onMediaMetadataChanged(Lz3/y;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, LJ4/B;->i0()Lz3/y;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;->onMediaMetadataChanged(Lz3/y;)V

    .line 45
    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    const/16 v3, 0x8

    .line 49
    .line 50
    const/4 v4, 0x4

    .line 51
    filled-new-array {v4, v2, v3}, [I

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-static {v2}, Lcom/apple/android/music/player/f1;->c([I)Lz3/F$b;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v1, v0, v2}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;->onEvents(Lz3/F;Lz3/F$b;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, LJ4/B;->O()Lz3/W;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    const-string v3, "getVideoSize(...)"

    .line 67
    .line 68
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1, v2}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;->onVideoSizeChanged(Lz3/W;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, LJ4/B;->g()Landroid/os/Bundle;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/m;->J1(Landroid/os/Bundle;)V

    .line 79
    .line 80
    .line 81
    :cond_0
    return-void
.end method

.method public final N1(Landroid/content/Context;Landroid/view/View;Landroid/widget/FrameLayout;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/view/View;",
            "Landroid/widget/FrameLayout;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Landroid/view/View;->getX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    div-int/lit8 v1, v1, 0x2

    .line 10
    .line 11
    int-to-float v1, v1

    .line 12
    add-float/2addr v0, v1

    .line 13
    invoke-virtual {p2}, Landroid/view/View;->getY()F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    int-to-float p2, p2

    .line 22
    sub-float/2addr v1, p2

    .line 23
    invoke-static {v0, p1}, Lcom/apple/android/music/utils/f1;->c(FLandroid/content/Context;)F

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    const v0, 0x7f0b0079

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getInteger(I)I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    div-int/lit8 p0, p0, 0x2

    .line 39
    .line 40
    int-to-float p0, p0

    .line 41
    sub-float/2addr p2, p0

    .line 42
    float-to-int p0, p2

    .line 43
    invoke-static {v1, p1}, Lcom/apple/android/music/utils/f1;->c(FLandroid/content/Context;)F

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    float-to-int p2, p2

    .line 48
    new-instance v0, Lcom/apple/android/music/common/EmojiModel;

    .line 49
    .line 50
    invoke-direct {v0, p4, p0, p2}, Lcom/apple/android/music/common/EmojiModel;-><init>(Ljava/util/List;II)V

    .line 51
    .line 52
    .line 53
    new-instance p0, Lcom/apple/android/music/common/views/Z;

    .line 54
    .line 55
    new-instance p2, LM0/s;

    .line 56
    .line 57
    const/16 p4, 0x8

    .line 58
    .line 59
    invoke-direct {p2, p3, p4}, LM0/s;-><init>(Ljava/lang/Object;I)V

    .line 60
    .line 61
    .line 62
    invoke-direct {p0, p1, v0, p2}, Lcom/apple/android/music/common/views/Z;-><init>(Landroid/content/Context;Lcom/apple/android/music/common/EmojiModel;Loi/l;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p3, p0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public final O(Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)Ljava/util/Map;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;",
            ")",
            "Ljava/util/Map<",
            "Landroid/view/View;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "destination"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const-string v2, "songViewBinding"

    .line 10
    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    sget-object v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;->COVER_ART_CONTAINER:Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;

    .line 14
    .line 15
    invoke-virtual {p1, v3}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->g(Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    new-instance v4, Lkotlin/Pair;

    .line 20
    .line 21
    iget-object v0, v0, Lq8/la;->g0:Lcom/google/android/material/card/MaterialCardView;

    .line 22
    .line 23
    invoke-direct {v4, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    sget-object v3, Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;->COVER_ART_IMAGE:Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;

    .line 31
    .line 32
    invoke-virtual {p1, v3}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->g(Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    new-instance v5, Lkotlin/Pair;

    .line 37
    .line 38
    iget-object v0, v0, Lq8/la;->Y:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 39
    .line 40
    invoke-direct {v5, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 44
    .line 45
    if-eqz p0, :cond_0

    .line 46
    .line 47
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;->VIDEO_SURFACE:Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->g(Lcom/apple/android/music/player/fragment/PlayerMainFragment$m;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    new-instance v0, Lkotlin/Pair;

    .line 54
    .line 55
    iget-object p0, p0, Lq8/la;->p0:Landroid/view/TextureView;

    .line 56
    .line 57
    invoke-direct {v0, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    filled-new-array {v4, v5, v0}, [Lkotlin/Pair;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-static {p0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0

    .line 69
    :cond_0
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw v1

    .line 73
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw v1

    .line 77
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw v1
.end method

.method public final O1()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->i0:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->h0:Z

    .line 6
    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isStateSaved()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->j0:Z

    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-static {p0, v0}, Lcom/apple/android/music/player/e1;->K0(Landroid/content/Context;Landroid/os/Bundle;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void

    .line 39
    :cond_2
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isStateSaved()Z

    .line 40
    .line 41
    .line 42
    const/4 v0, 0x1

    .line 43
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->j0:Z

    .line 44
    .line 45
    return-void
.end method

.method public final Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->m0:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final R1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->n0:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final S1()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lja/i0;->a()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    sget-object v2, Lcom/apple/android/music/utils/G;->k:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-eqz v3, :cond_1

    .line 18
    .line 19
    const v3, 0x7f14078e

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-ne v3, v4, :cond_0

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    :cond_0
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    sget-object v2, Lcom/apple/android/music/utils/G;->l:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 38
    .line 39
    const/4 v2, 0x0

    .line 40
    const-string v3, "songViewBinding"

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    iget-object v0, v0, Lq8/la;->l0:Lq8/t2;

    .line 49
    .line 50
    invoke-virtual {v0, v4}, Lq8/t2;->r0(Ljava/lang/Boolean;)V

    .line 51
    .line 52
    .line 53
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 54
    .line 55
    if-eqz p0, :cond_2

    .line 56
    .line 57
    iget-object p0, p0, Lq8/la;->l0:Lq8/t2;

    .line 58
    .line 59
    iget-object p0, p0, Lq8/t2;->d0:Landroid/widget/ImageView;

    .line 60
    .line 61
    invoke-virtual {p0, v1}, Landroid/widget/ImageView;->setSelected(Z)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_2
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw v2

    .line 69
    :cond_3
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw v2
.end method

.method public final T1(Lcom/apple/android/music/player/viewmodel/EmojiBar;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const-string v2, "songViewBinding"

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v0, v0, Lq8/la;->c0:Lq8/R0;

    .line 15
    .line 16
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 17
    .line 18
    const/16 v3, 0x8

    .line 19
    .line 20
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 27
    .line 28
    if-eqz p0, :cond_0

    .line 29
    .line 30
    iget-object p0, p0, Lq8/la;->e0:Landroid/widget/FrameLayout;

    .line 31
    .line 32
    const/4 p1, 0x0

    .line 33
    invoke-virtual {p0, p1}, Landroid/view/View;->setClickable(Z)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v1

    .line 41
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v1

    .line 45
    :cond_2
    return-void
.end method

.method public final U1(Lq8/Xf;FLoi/a;)Lcom/apple/android/music/player/fragment/z0;
    .locals 9

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p1, Lq8/Xf;->a0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/common/CustomImageView;->k()V

    .line 8
    .line 9
    .line 10
    :cond_0
    if-eqz p1, :cond_1

    .line 11
    .line 12
    iget-object v0, p1, Lq8/Xf;->a0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, v1}, Lcom/apple/android/music/player/PlayerTransitionImageView;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    :cond_1
    new-instance v0, Lkotlin/jvm/internal/B;

    .line 21
    .line 22
    invoke-direct {v0}, Lkotlin/jvm/internal/B;-><init>()V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 26
    .line 27
    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 28
    .line 29
    invoke-static {v1, p2, v2}, Lcom/apple/android/music/player/g1;->c(Lcom/apple/android/music/model/PlaybackItem;FLcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    iget-object v4, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->c0:Lcom/apple/android/music/player/E0;

    .line 34
    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    iget-object p2, p1, Lq8/Xf;->a0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 38
    .line 39
    :goto_0
    move-object v5, p2

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    const/4 p2, 0x0

    .line 42
    goto :goto_0

    .line 43
    :goto_1
    iget-object v6, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 44
    .line 45
    new-instance v8, Lcom/apple/android/music/player/fragment/I0;

    .line 46
    .line 47
    invoke-direct {v8, v0, p1, p3}, Lcom/apple/android/music/player/fragment/I0;-><init>(Lkotlin/jvm/internal/B;Lq8/Xf;Loi/a;)V

    .line 48
    .line 49
    .line 50
    const/4 v7, 0x0

    .line 51
    invoke-static/range {v3 .. v8}, Lcom/apple/android/music/player/g1;->i(Ljava/lang/String;Lq8/w0;Lcom/apple/android/music/player/PlayerTransitionImageView;Lcom/apple/android/music/model/PlaybackItem;ZLcom/apple/android/music/player/fragment/I0;)V

    .line 52
    .line 53
    .line 54
    new-instance p0, Lcom/apple/android/music/player/fragment/z0;

    .line 55
    .line 56
    const/4 p2, 0x0

    .line 57
    invoke-direct {p0, v0, v3, p1, p2}, Lcom/apple/android/music/player/fragment/z0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Landroidx/databinding/ViewDataBinding;I)V

    .line 58
    .line 59
    .line 60
    return-object p0
.end method

.method public final V1()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v2

    .line 14
    :goto_0
    if-eqz v0, :cond_6

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Y0()Lcom/apple/android/music/common/BaseActivityFragment;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x1

    .line 21
    if-eqz v0, :cond_5

    .line 22
    .line 23
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 24
    .line 25
    if-nez v3, :cond_1

    .line 26
    .line 27
    goto :goto_3

    .line 28
    :cond_1
    const/4 v3, 0x0

    .line 29
    iput-boolean v3, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->e0:Z

    .line 30
    .line 31
    invoke-static {}, Lja/i0;->a()Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-nez v4, :cond_3

    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 38
    .line 39
    invoke-static {p0}, Lcom/apple/android/music/player/f1;->i(Lcom/apple/android/music/model/PlaybackItem;)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-nez p0, :cond_2

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    move v1, v3

    .line 47
    :cond_3
    :goto_1
    new-instance p0, Lcom/apple/android/music/metrics/a;

    .line 48
    .line 49
    if-eqz v1, :cond_4

    .line 50
    .line 51
    const-string v1, "LyricsNone"

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_4
    const-string v1, "undefined"

    .line 55
    .line 56
    :goto_2
    const-string v3, "NowPlaying"

    .line 57
    .line 58
    invoke-direct {p0, v3, v1, v0}, Lcom/apple/android/music/metrics/a;-><init>(Ljava/lang/String;Ljava/lang/String;LN8/q;)V

    .line 59
    .line 60
    .line 61
    sget-object v0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 62
    .line 63
    invoke-static {p0, v2}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_5
    :goto_3
    iput-boolean v1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->e0:Z

    .line 68
    .line 69
    :cond_6
    return-void
.end method

.method public final W1(Lcom/apple/android/music/player/viewmodel/EmojiBar;Ljava/lang/String;)V
    .locals 5

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Z1(Lcom/apple/android/music/player/viewmodel/EmojiBar;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    const-string v0, "songViewBinding"

    .line 6
    .line 7
    if-eqz p2, :cond_3

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const-string v2, "requireContext(...)"

    .line 21
    .line 22
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 26
    .line 27
    if-eqz v2, :cond_2

    .line 28
    .line 29
    iget-object v2, v2, Lq8/la;->d0:Lq8/Aa;

    .line 30
    .line 31
    iget-object v2, v2, Lq8/Aa;->Y:Landroid/widget/FrameLayout;

    .line 32
    .line 33
    const-string v3, "editReactionView"

    .line 34
    .line 35
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 39
    .line 40
    if-eqz v3, :cond_1

    .line 41
    .line 42
    iget-object v3, v3, Lq8/la;->e0:Landroid/widget/FrameLayout;

    .line 43
    .line 44
    const-string v4, "emojiContainer"

    .line 45
    .line 46
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-static {p2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {p0, v1, v2, v3, v4}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->N1(Landroid/content/Context;Landroid/view/View;Landroid/widget/FrameLayout;Ljava/util/List;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p1

    .line 61
    :cond_2
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p1

    .line 65
    :cond_3
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->R1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v1, p2}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->updateReaction(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 73
    .line 74
    if-eqz p0, :cond_4

    .line 75
    .line 76
    invoke-virtual {p0, p2}, Lq8/la;->t0(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_4
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw p1
.end method

.method public final X1(F)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/player/g1;->b:[Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 4
    .line 5
    array-length v2, v1

    .line 6
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, [Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 11
    .line 12
    invoke-static {v0, p1, v1}, Lcom/apple/android/music/player/g1;->d(Lcom/apple/android/music/model/PlaybackItem;F[Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getMotionMgrRegistry()LY7/a;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-interface {p0}, LY7/a;->c()V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final Y1(FZ)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/player/g1;->b:[Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 4
    .line 5
    array-length v2, v1

    .line 6
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, [Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 11
    .line 12
    invoke-static {v0, p1, v1}, Lcom/apple/android/music/player/g1;->d(Lcom/apple/android/music/model/PlaybackItem;F[Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isResumed()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    if-nez p2, :cond_0

    .line 25
    .line 26
    const/4 p1, 0x3

    .line 27
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->isThermalThrottled()Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-nez p1, :cond_0

    .line 42
    .line 43
    invoke-static {}, Lja/u0;->e()Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-nez p1, :cond_0

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getMotionMgrRegistry()LY7/a;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-interface {p0}, LY7/a;->d()V

    .line 58
    .line 59
    .line 60
    :cond_0
    return-void
.end method

.method public final Z1(Lcom/apple/android/music/player/viewmodel/EmojiBar;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->T1(Lcom/apple/android/music/player/viewmodel/EmojiBar;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    const-string v2, "songViewBinding"

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    iget-object v0, v0, Lq8/la;->c0:Lq8/R0;

    .line 19
    .line 20
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 30
    .line 31
    if-eqz p0, :cond_1

    .line 32
    .line 33
    iget-object p0, p0, Lq8/la;->e0:Landroid/widget/FrameLayout;

    .line 34
    .line 35
    const/4 p1, 0x1

    .line 36
    invoke-virtual {p0, p1}, Landroid/view/View;->setClickable(Z)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw v1

    .line 44
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw v1
.end method

.method public final f1()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->k0:[Landroid/view/View;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget-object v0, Landroid/graphics/PorterDuff$Mode;->ADD:Landroid/graphics/PorterDuff$Mode;

    .line 6
    .line 7
    array-length v0, p0

    .line 8
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, [Landroid/view/View;

    .line 13
    .line 14
    invoke-static {p0}, Lcom/apple/android/music/player/f1;->k([Landroid/view/View;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final i1(F)Landroid/util/Size;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->f0:Landroid/util/Size;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/util/Size;->getWidth()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/high16 v1, 0x3f800000    # 1.0f

    .line 8
    .line 9
    cmpl-float v1, p1, v1

    .line 10
    .line 11
    if-lez v1, :cond_0

    .line 12
    .line 13
    new-instance v1, Landroid/util/Size;

    .line 14
    .line 15
    int-to-float v2, v0

    .line 16
    div-float/2addr v2, p1

    .line 17
    invoke-static {v2}, Lqi/a;->b(F)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    invoke-direct {v1, v0, p1}, Landroid/util/Size;-><init>(II)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v1, Landroid/util/Size;

    .line 26
    .line 27
    int-to-float v2, v0

    .line 28
    mul-float/2addr v2, p1

    .line 29
    invoke-static {v2}, Lqi/a;->b(F)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    invoke-direct {v1, p1, v0}, Landroid/util/Size;-><init>(II)V

    .line 34
    .line 35
    .line 36
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 37
    .line 38
    if-eqz p1, :cond_1

    .line 39
    .line 40
    iget-object p1, p1, Lq8/la;->p0:Landroid/view/TextureView;

    .line 41
    .line 42
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->g0:Landroid/graphics/Matrix;

    .line 43
    .line 44
    invoke-virtual {p1, p0}, Landroid/view/TextureView;->setTransform(Landroid/graphics/Matrix;)V

    .line 45
    .line 46
    .line 47
    return-object v1

    .line 48
    :cond_1
    const-string p0, "songViewBinding"

    .line 49
    .line 50
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const/4 p0, 0x0

    .line 54
    throw p0
.end method

.method public final m1()Lcom/apple/android/music/player/PlayerTransitionImageView;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_1

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lq8/la;->Y:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    const-string p0, "songViewBinding"

    .line 12
    .line 13
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw v0

    .line 17
    :cond_1
    return-object v0
.end method

.method public final n1()Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteButton;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lq8/la;->l0:Lq8/t2;

    .line 6
    .line 7
    iget-object p0, p0, Lq8/t2;->Z:Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteButton;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final o1()[Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->k0:[Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public final onActivityCreated(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onActivityCreated(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->S1()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/player/fragment/m;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iput-boolean p1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->j0:Z

    .line 14
    .line 15
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 16
    .line 17
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->SONG:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 18
    .line 19
    iput-object v0, p1, Lcom/apple/android/music/player/e1;->d0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->R1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    iput-object p0, p1, Lcom/apple/android/music/player/e1;->g0:Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 26
    .line 27
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/16 v2, 0x8

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    const-string v6, "inflater"

    .line 11
    .line 12
    invoke-static {v1, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-wide/16 v6, 0x1

    .line 16
    .line 17
    sget-object v8, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 18
    .line 19
    invoke-virtual {v0, v6, v7, v8}, Landroidx/fragment/app/o;->postponeEnterTransition(JLjava/util/concurrent/TimeUnit;)V

    .line 20
    .line 21
    .line 22
    new-instance v6, Lcom/apple/android/music/player/E0;

    .line 23
    .line 24
    iget-object v7, v0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 25
    .line 26
    const/4 v8, 0x0

    .line 27
    invoke-direct {v6, v8, v7}, Lcom/apple/android/music/player/E0;-><init>(Landroidx/recyclerview/widget/RecyclerView$f;Lcom/apple/android/music/player/e1;)V

    .line 28
    .line 29
    .line 30
    iput-object v6, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->c0:Lcom/apple/android/music/player/E0;

    .line 31
    .line 32
    const v7, 0x7f0d047a

    .line 33
    .line 34
    .line 35
    const/4 v9, 0x0

    .line 36
    move-object/from16 v10, p2

    .line 37
    .line 38
    invoke-static {v1, v7, v10, v9, v6}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Lq8/la;

    .line 43
    .line 44
    iput-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 45
    .line 46
    const-string v6, "songViewBinding"

    .line 47
    .line 48
    if-eqz v1, :cond_16

    .line 49
    .line 50
    new-instance v7, LJ4/L;

    .line 51
    .line 52
    invoke-direct {v7, v0}, LJ4/L;-><init>(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object v1, v1, Lq8/la;->Y:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 56
    .line 57
    invoke-virtual {v1, v7}, Lcom/apple/android/music/player/PlayerTransitionImageView;->setOnResourceAction(Lcom/apple/android/music/player/PlayerTransitionImageView$b;)V

    .line 58
    .line 59
    .line 60
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 61
    .line 62
    if-eqz v1, :cond_15

    .line 63
    .line 64
    new-instance v7, LG8/e;

    .line 65
    .line 66
    invoke-direct {v7, v0, v3}, LG8/e;-><init>(Ljava/lang/Object;I)V

    .line 67
    .line 68
    .line 69
    iget-object v1, v1, Lq8/la;->Y:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 70
    .line 71
    invoke-virtual {v1, v7}, Lcom/apple/android/music/player/PlayerTransitionImageView;->setOnLoadFailedAction(Lcom/apple/android/music/player/PlayerTransitionImageView$a;)V

    .line 72
    .line 73
    .line 74
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 75
    .line 76
    if-eqz v1, :cond_14

    .line 77
    .line 78
    iget-object v7, v1, Lq8/la;->d0:Lq8/Aa;

    .line 79
    .line 80
    iget-object v10, v7, Lq8/Aa;->X:Landroid/widget/ImageView;

    .line 81
    .line 82
    iget-object v7, v7, Lq8/Aa;->Z:Lq8/ie;

    .line 83
    .line 84
    iget-object v11, v7, Lq8/ie;->Y:Landroid/widget/ImageView;

    .line 85
    .line 86
    iget-object v12, v1, Lq8/la;->l0:Lq8/t2;

    .line 87
    .line 88
    iget-object v12, v12, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 89
    .line 90
    iget-object v13, v1, Lq8/la;->o0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 91
    .line 92
    iget-object v14, v1, Lq8/la;->n0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 93
    .line 94
    iget-object v15, v1, Lq8/la;->i0:Landroid/widget/ImageView;

    .line 95
    .line 96
    move/from16 p3, v3

    .line 97
    .line 98
    iget-object v3, v1, Lq8/la;->h0:Landroid/widget/ImageView;

    .line 99
    .line 100
    move-object/from16 v16, v8

    .line 101
    .line 102
    iget-object v8, v7, Lq8/ie;->Z:Landroid/widget/ImageView;

    .line 103
    .line 104
    iget-object v7, v7, Lq8/ie;->X:Landroid/widget/ImageView;

    .line 105
    .line 106
    iget-object v1, v1, Lq8/la;->b0:Landroid/view/View;

    .line 107
    .line 108
    move/from16 v17, v9

    .line 109
    .line 110
    const/16 v9, 0xa

    .line 111
    .line 112
    new-array v9, v9, [Landroid/view/View;

    .line 113
    .line 114
    aput-object v15, v9, v17

    .line 115
    .line 116
    aput-object v3, v9, v5

    .line 117
    .line 118
    aput-object v10, v9, v4

    .line 119
    .line 120
    aput-object v11, v9, p3

    .line 121
    .line 122
    const/4 v3, 0x4

    .line 123
    aput-object v8, v9, v3

    .line 124
    .line 125
    const/4 v3, 0x5

    .line 126
    aput-object v7, v9, v3

    .line 127
    .line 128
    const/4 v3, 0x6

    .line 129
    aput-object v1, v9, v3

    .line 130
    .line 131
    const/4 v1, 0x7

    .line 132
    aput-object v13, v9, v1

    .line 133
    .line 134
    aput-object v14, v9, v2

    .line 135
    .line 136
    const/16 v1, 0x9

    .line 137
    .line 138
    aput-object v12, v9, v1

    .line 139
    .line 140
    iput-object v9, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->k0:[Landroid/view/View;

    .line 141
    .line 142
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    const v3, 0x7f0603d0

    .line 147
    .line 148
    .line 149
    invoke-virtual {v1, v3}, Landroid/content/Context;->getColor(I)I

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    invoke-static {v1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    const-string v3, "valueOf(...)"

    .line 158
    .line 159
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    iget-object v3, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 163
    .line 164
    if-eqz v3, :cond_13

    .line 165
    .line 166
    iget-object v3, v3, Lq8/la;->d0:Lq8/Aa;

    .line 167
    .line 168
    iget-object v3, v3, Lq8/Aa;->Z:Lq8/ie;

    .line 169
    .line 170
    iget-object v3, v3, Lq8/ie;->Y:Landroid/widget/ImageView;

    .line 171
    .line 172
    invoke-virtual {v3, v1}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 173
    .line 174
    .line 175
    iget-object v3, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 176
    .line 177
    if-eqz v3, :cond_12

    .line 178
    .line 179
    iget-object v3, v3, Lq8/la;->d0:Lq8/Aa;

    .line 180
    .line 181
    iget-object v3, v3, Lq8/Aa;->Z:Lq8/ie;

    .line 182
    .line 183
    iget-object v3, v3, Lq8/ie;->Z:Landroid/widget/ImageView;

    .line 184
    .line 185
    invoke-virtual {v3, v1}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 186
    .line 187
    .line 188
    iget-object v3, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 189
    .line 190
    if-eqz v3, :cond_11

    .line 191
    .line 192
    iget-object v3, v3, Lq8/la;->d0:Lq8/Aa;

    .line 193
    .line 194
    iget-object v3, v3, Lq8/Aa;->Z:Lq8/ie;

    .line 195
    .line 196
    iget-object v3, v3, Lq8/ie;->X:Landroid/widget/ImageView;

    .line 197
    .line 198
    invoke-virtual {v3, v1}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 199
    .line 200
    .line 201
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 202
    .line 203
    if-eqz v1, :cond_10

    .line 204
    .line 205
    iget-object v3, v0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 206
    .line 207
    invoke-virtual {v1, v3}, Lq8/la;->r0(Lcom/apple/android/music/player/Y0;)V

    .line 208
    .line 209
    .line 210
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 211
    .line 212
    if-eqz v1, :cond_f

    .line 213
    .line 214
    iget-object v3, v0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 215
    .line 216
    invoke-virtual {v1, v3}, Lq8/la;->q0(Lcom/apple/android/music/player/e1;)V

    .line 217
    .line 218
    .line 219
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 220
    .line 221
    if-eqz v1, :cond_e

    .line 222
    .line 223
    iget-object v3, v1, Lq8/la;->p0:Landroid/view/TextureView;

    .line 224
    .line 225
    iget-object v1, v1, Lq8/la;->Y:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 226
    .line 227
    new-array v7, v4, [Landroid/view/View;

    .line 228
    .line 229
    aput-object v1, v7, v17

    .line 230
    .line 231
    aput-object v3, v7, v5

    .line 232
    .line 233
    move/from16 v9, v17

    .line 234
    .line 235
    :goto_0
    if-ge v9, v4, :cond_0

    .line 236
    .line 237
    aget-object v1, v7, v9

    .line 238
    .line 239
    invoke-virtual {v1, v5}, Landroid/view/View;->setClipToOutline(Z)V

    .line 240
    .line 241
    .line 242
    new-instance v3, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$d;

    .line 243
    .line 244
    invoke-direct {v3}, Landroid/view/ViewOutlineProvider;-><init>()V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v1, v3}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 248
    .line 249
    .line 250
    add-int/2addr v9, v5

    .line 251
    goto :goto_0

    .line 252
    :cond_0
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 253
    .line 254
    if-eqz v1, :cond_d

    .line 255
    .line 256
    iget-object v1, v1, Lq8/la;->p0:Landroid/view/TextureView;

    .line 257
    .line 258
    iget-object v3, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->g0:Landroid/graphics/Matrix;

    .line 259
    .line 260
    invoke-virtual {v1, v3}, Landroid/view/TextureView;->getTransform(Landroid/graphics/Matrix;)Landroid/graphics/Matrix;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    iput-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->g0:Landroid/graphics/Matrix;

    .line 265
    .line 266
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    const v3, 0x7f0603d2

    .line 271
    .line 272
    .line 273
    invoke-virtual {v1, v3}, Landroid/content/Context;->getColor(I)I

    .line 274
    .line 275
    .line 276
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/m;->w1()V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    const-string v3, "getViewLifecycleOwner(...)"

    .line 284
    .line 285
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    sget v3, Lcom/apple/android/music/utils/T0;->a:I

    .line 289
    .line 290
    const-string v3, "receiver"

    .line 291
    .line 292
    iget-object v7, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->l0:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$c;

    .line 293
    .line 294
    invoke-static {v7, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    sget-object v3, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 298
    .line 299
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 300
    .line 301
    .line 302
    move-result-object v3

    .line 303
    new-instance v8, Landroid/content/IntentFilter;

    .line 304
    .line 305
    const-string v9, "android.intent.action.BATTERY_CHANGED"

    .line 306
    .line 307
    invoke-direct {v8, v9}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v3, v7, v8}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 311
    .line 312
    .line 313
    invoke-interface {v1}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    new-instance v3, Lcom/apple/android/music/utils/S0;

    .line 318
    .line 319
    invoke-direct {v3, v7}, Lcom/apple/android/music/utils/S0;-><init>(Landroid/content/BroadcastReceiver;)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {v1, v3}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 323
    .line 324
    .line 325
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 326
    .line 327
    if-eqz v1, :cond_c

    .line 328
    .line 329
    iget-object v1, v1, Lq8/la;->l0:Lq8/t2;

    .line 330
    .line 331
    iget-object v3, v1, Lq8/t2;->j0:Landroid/widget/ImageView;

    .line 332
    .line 333
    iget-object v7, v0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 334
    .line 335
    new-instance v8, Lcom/apple/android/music/player/fragment/k;

    .line 336
    .line 337
    iget-object v9, v1, Lq8/t2;->e0:Landroid/widget/ImageView;

    .line 338
    .line 339
    iget-object v1, v1, Lq8/t2;->X:Landroid/widget/ImageView;

    .line 340
    .line 341
    invoke-direct {v8, v0, v9, v3, v1}, Lcom/apple/android/music/player/fragment/k;-><init>(Lcom/apple/android/music/player/fragment/m;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/view/View;)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v7, v8}, Landroidx/databinding/a;->addOnPropertyChangedCallback(Landroidx/databinding/h$a;)V

    .line 345
    .line 346
    .line 347
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 348
    .line 349
    if-eqz v1, :cond_b

    .line 350
    .line 351
    new-instance v3, Lcom/apple/android/music/player/fragment/v0;

    .line 352
    .line 353
    invoke-direct {v3, v0}, Lcom/apple/android/music/player/fragment/v0;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 354
    .line 355
    .line 356
    iget-object v1, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 357
    .line 358
    invoke-virtual {v1, v3}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 359
    .line 360
    .line 361
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 362
    .line 363
    if-eqz v1, :cond_a

    .line 364
    .line 365
    new-instance v3, Lcom/apple/android/music/player/fragment/w0;

    .line 366
    .line 367
    invoke-direct {v3, v0}, Lcom/apple/android/music/player/fragment/w0;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 368
    .line 369
    .line 370
    iget-object v1, v1, Lq8/la;->f0:Landroid/widget/ImageButton;

    .line 371
    .line 372
    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 373
    .line 374
    .line 375
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 376
    .line 377
    if-eqz v1, :cond_9

    .line 378
    .line 379
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 380
    .line 381
    .line 382
    move-result-object v3

    .line 383
    new-instance v7, Lcom/apple/android/music/commerce/fragments/v;

    .line 384
    .line 385
    invoke-direct {v7, v0, v5}, Lcom/apple/android/music/commerce/fragments/v;-><init>(Landroidx/fragment/app/o;I)V

    .line 386
    .line 387
    .line 388
    iget-object v1, v1, Lq8/la;->Y:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 389
    .line 390
    iget-object v1, v1, Lcom/apple/android/music/player/PlayerTransitionImageView;->h0:Landroidx/lifecycle/MutableLiveData;

    .line 391
    .line 392
    invoke-virtual {v1, v3, v7}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 393
    .line 394
    .line 395
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 396
    .line 397
    if-eqz v1, :cond_8

    .line 398
    .line 399
    new-instance v3, Lcom/apple/android/music/player/fragment/x0;

    .line 400
    .line 401
    invoke-direct {v3, v0}, Lcom/apple/android/music/player/fragment/x0;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 402
    .line 403
    .line 404
    iget-object v1, v1, Lq8/la;->l0:Lq8/t2;

    .line 405
    .line 406
    invoke-virtual {v1, v3}, Lq8/t2;->s0(Landroid/view/View$OnClickListener;)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getEnterTransition()Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    move-result-object v1

    .line 413
    instance-of v3, v1, Lv5/p;

    .line 414
    .line 415
    if-eqz v3, :cond_1

    .line 416
    .line 417
    check-cast v1, Lv5/p;

    .line 418
    .line 419
    goto :goto_1

    .line 420
    :cond_1
    move-object/from16 v1, v16

    .line 421
    .line 422
    :goto_1
    if-eqz v1, :cond_2

    .line 423
    .line 424
    new-instance v3, Lcom/apple/android/music/player/fragment/K0;

    .line 425
    .line 426
    invoke-direct {v3, v0}, Lcom/apple/android/music/player/fragment/K0;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 427
    .line 428
    .line 429
    invoke-virtual {v1, v3}, Lv5/p;->a(Lv5/p$d;)V

    .line 430
    .line 431
    .line 432
    :cond_2
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getSharedElementEnterTransition()Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    move-result-object v1

    .line 436
    instance-of v3, v1, Lv5/p;

    .line 437
    .line 438
    if-eqz v3, :cond_3

    .line 439
    .line 440
    check-cast v1, Lv5/p;

    .line 441
    .line 442
    goto :goto_2

    .line 443
    :cond_3
    move-object/from16 v1, v16

    .line 444
    .line 445
    :goto_2
    if-eqz v1, :cond_4

    .line 446
    .line 447
    new-instance v3, Lcom/apple/android/music/player/fragment/L0;

    .line 448
    .line 449
    invoke-direct {v3, v0}, Lcom/apple/android/music/player/fragment/L0;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 450
    .line 451
    .line 452
    invoke-virtual {v1, v3}, Lv5/p;->a(Lv5/p$d;)V

    .line 453
    .line 454
    .line 455
    :cond_4
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 456
    .line 457
    if-eqz v1, :cond_7

    .line 458
    .line 459
    const-string v3, "fullplayerSongImage"

    .line 460
    .line 461
    iget-object v1, v1, Lq8/la;->g0:Lcom/google/android/material/card/MaterialCardView;

    .line 462
    .line 463
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 464
    .line 465
    .line 466
    new-instance v3, LRe/U2;

    .line 467
    .line 468
    invoke-direct {v3, v1, v4, v0}, LRe/U2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 469
    .line 470
    .line 471
    invoke-static {v1, v3}, Lx2/t;->a(Landroid/view/View;Ljava/lang/Runnable;)Lx2/t;

    .line 472
    .line 473
    .line 474
    invoke-static {}, Lcom/apple/android/music/utils/i;->t()Z

    .line 475
    .line 476
    .line 477
    move-result v1

    .line 478
    if-eqz v1, :cond_5

    .line 479
    .line 480
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->R1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 481
    .line 482
    .line 483
    move-result-object v1

    .line 484
    invoke-virtual {v1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getMostRecentReactionsListLiveData()Landroidx/lifecycle/H;

    .line 485
    .line 486
    .line 487
    move-result-object v1

    .line 488
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 489
    .line 490
    .line 491
    move-result-object v3

    .line 492
    new-instance v4, LBa/a0;

    .line 493
    .line 494
    invoke-direct {v4, v0, v2}, LBa/a0;-><init>(Ljava/lang/Object;I)V

    .line 495
    .line 496
    .line 497
    new-instance v2, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$sam$androidx_lifecycle_Observer$0;

    .line 498
    .line 499
    invoke-direct {v2, v4}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 500
    .line 501
    .line 502
    invoke-virtual {v1, v3, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 503
    .line 504
    .line 505
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->R1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 506
    .line 507
    .line 508
    move-result-object v1

    .line 509
    invoke-virtual {v1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getShowEmojiBarLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 510
    .line 511
    .line 512
    move-result-object v1

    .line 513
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 514
    .line 515
    .line 516
    move-result-object v2

    .line 517
    new-instance v3, Lcom/apple/android/music/player/fragment/y0;

    .line 518
    .line 519
    invoke-direct {v3, v0}, Lcom/apple/android/music/player/fragment/y0;-><init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V

    .line 520
    .line 521
    .line 522
    new-instance v4, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$sam$androidx_lifecycle_Observer$0;

    .line 523
    .line 524
    invoke-direct {v4, v3}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 525
    .line 526
    .line 527
    invoke-virtual {v1, v2, v4}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 528
    .line 529
    .line 530
    :cond_5
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 531
    .line 532
    if-eqz v0, :cond_6

    .line 533
    .line 534
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 535
    .line 536
    const-string v1, "getRoot(...)"

    .line 537
    .line 538
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 539
    .line 540
    .line 541
    return-object v0

    .line 542
    :cond_6
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 543
    .line 544
    .line 545
    throw v16

    .line 546
    :cond_7
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 547
    .line 548
    .line 549
    throw v16

    .line 550
    :cond_8
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 551
    .line 552
    .line 553
    throw v16

    .line 554
    :cond_9
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 555
    .line 556
    .line 557
    throw v16

    .line 558
    :cond_a
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 559
    .line 560
    .line 561
    throw v16

    .line 562
    :cond_b
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 563
    .line 564
    .line 565
    throw v16

    .line 566
    :cond_c
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 567
    .line 568
    .line 569
    throw v16

    .line 570
    :cond_d
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 571
    .line 572
    .line 573
    throw v16

    .line 574
    :cond_e
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 575
    .line 576
    .line 577
    throw v16

    .line 578
    :cond_f
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 579
    .line 580
    .line 581
    throw v16

    .line 582
    :cond_10
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 583
    .line 584
    .line 585
    throw v16

    .line 586
    :cond_11
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 587
    .line 588
    .line 589
    throw v16

    .line 590
    :cond_12
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 591
    .line 592
    .line 593
    throw v16

    .line 594
    :cond_13
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 595
    .line 596
    .line 597
    throw v16

    .line 598
    :cond_14
    move-object/from16 v16, v8

    .line 599
    .line 600
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 601
    .line 602
    .line 603
    throw v16

    .line 604
    :cond_15
    move-object/from16 v16, v8

    .line 605
    .line 606
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 607
    .line 608
    .line 609
    throw v16

    .line 610
    :cond_16
    move-object/from16 v16, v8

    .line 611
    .line 612
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 613
    .line 614
    .line 615
    throw v16
.end method

.method public final onDestroyView()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/player/fragment/m;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, v0, Lq8/la;->p0:Landroid/view/TextureView;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/apple/android/music/player/g1;->b(Landroid/view/TextureView;)V

    .line 11
    .line 12
    .line 13
    sget v0, Lcom/apple/android/music/utils/T0;->a:I

    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->l0:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$c;

    .line 16
    .line 17
    const-string v1, "receiver"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :try_start_0
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 23
    .line 24
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    .line 31
    :catch_0
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->R1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getMostRecentReactionsListLiveData()Landroidx/lifecycle/H;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Landroidx/lifecycle/H;->removeObservers(Landroidx/lifecycle/C;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->R1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getShowEmojiBarLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-virtual {v0, p0}, Landroidx/lifecycle/H;->removeObservers(Landroidx/lifecycle/C;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_0
    const-string p0, "songViewBinding"

    .line 63
    .line 64
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const/4 p0, 0x0

    .line 68
    throw p0
.end method

.method public final onHiddenChanged(Z)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/player/fragment/m;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getPlayerAspectRatio()F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 13
    .line 14
    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 15
    .line 16
    filled-new-array {v2}, [Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-static {v1, v0, v2}, Lcom/apple/android/music/player/g1;->d(Lcom/apple/android/music/model/PlaybackItem;F[Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/4 v1, 0x0

    .line 25
    const/4 v2, 0x1

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    move v0, v2

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v0, v1

    .line 31
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    :cond_1
    move v1, v2

    .line 40
    :cond_2
    invoke-virtual {v3, v1}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->enablePlayerBackgroundAnimation(Z)V

    .line 41
    .line 42
    .line 43
    if-nez p1, :cond_4

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->S1()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getPlayerAspectRatio()F

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Y1(FZ)V

    .line 57
    .line 58
    .line 59
    const/4 p1, 0x3

    .line 60
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-eqz p1, :cond_3

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->V1()V

    .line 67
    .line 68
    .line 69
    :cond_3
    return-void

    .line 70
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getPlayerAspectRatio()F

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->X1(F)V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public final onResume()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/player/fragment/m;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getPlayerAspectRatio()F

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Y1(FZ)V

    .line 17
    .line 18
    .line 19
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->j0:Z

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->h0:Z

    .line 24
    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->i0:Z

    .line 28
    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 32
    .line 33
    new-instance v1, LR1/a;

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v1, p0, v2}, LR1/a;-><init>(Ljava/lang/Object;I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_1

    .line 48
    .line 49
    const/4 v0, 0x3

    .line 50
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->e0:Z

    .line 57
    .line 58
    if-eqz v0, :cond_1

    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->V1()V

    .line 61
    .line 62
    .line 63
    :cond_1
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "outState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/a;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 10
    .line 11
    iget-boolean p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->j0:Z

    .line 12
    .line 13
    invoke-virtual {p1, v0, p0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getPlayerAspectRatio()F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->X1(F)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Z:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$PlayerListener;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/apple/android/music/player/e;->G(Lz3/F$c;)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->a0:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$b;

    .line 21
    .line 22
    invoke-static {p0}, Lcom/apple/android/music/player/e;->H(LJ4/B$a;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/player/fragment/m;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string p2, "null cannot be cast to non-null type android.view.View"

    .line 14
    .line 15
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast p1, Landroid/view/View;

    .line 19
    .line 20
    invoke-static {p1}, Landroidx/databinding/g;->c(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lq8/Z4;

    .line 25
    .line 26
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->o0:Lq8/Z4;

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->V1()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final p1()Landroid/util/Size;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->f0:Landroid/util/Size;

    .line 2
    .line 3
    return-object p0
.end method

.method public final q1()LN8/e;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v2

    .line 14
    :goto_0
    if-eqz v0, :cond_5

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Y0()Lcom/apple/android/music/common/BaseActivityFragment;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    new-instance v0, LN8/b;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 26
    .line 27
    .line 28
    :goto_1
    invoke-static {}, Lja/i0;->a()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 35
    .line 36
    invoke-static {p0}, Lcom/apple/android/music/player/f1;->i(Lcom/apple/android/music/model/PlaybackItem;)Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    if-nez p0, :cond_2

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    const/4 p0, 0x0

    .line 44
    goto :goto_3

    .line 45
    :cond_3
    :goto_2
    const/4 p0, 0x1

    .line 46
    :goto_3
    new-instance v1, LN8/e;

    .line 47
    .line 48
    if-eqz p0, :cond_4

    .line 49
    .line 50
    const-string v2, "LyricsNone"

    .line 51
    .line 52
    goto :goto_4

    .line 53
    :cond_4
    const-string v2, "undefined"

    .line 54
    .line 55
    :goto_4
    invoke-static {}, Lcom/apple/android/music/playback/util/LocaleUtil;->getSystemLyricsLanguage()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-direct {v1, v2, v3, p0, v0}, LN8/e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;LN8/q;)V

    .line 64
    .line 65
    .line 66
    return-object v1

    .line 67
    :cond_5
    return-object v2
.end method

.method public final r1(Landroid/os/Message;)Landroid/util/SparseArray;
    .locals 0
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
    const-string p0, "msg"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return-object p0
.end method

.method public final s1()Lcom/apple/android/music/common/views/CustomTextView;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-string v0, "subtitle"

    .line 6
    .line 7
    iget-object p0, p0, Lq8/la;->n0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    const-string p0, "songViewBinding"

    .line 14
    .line 15
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    throw p0
.end method

.method public final t1()Lcom/apple/android/music/common/views/CustomTextView;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-string v0, "title"

    .line 6
    .line 7
    iget-object p0, p0, Lq8/la;->o0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    const-string p0, "songViewBinding"

    .line 14
    .line 15
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    throw p0
.end method

.method public final u1()Landroid/view/TextureView;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    iget-boolean v2, p0, Lcom/apple/android/music/player/fragment/m;->f:Z

    .line 7
    .line 8
    const-string v3, "songViewBinding"

    .line 9
    .line 10
    if-nez v2, :cond_1

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v0, v0, Lq8/la;->p0:Landroid/view/TextureView;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    instance-of v0, v0, LY7/d;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    iget-object v0, v0, Lq8/la;->p0:Landroid/view/TextureView;

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/view/TextureView;->isAvailable()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw v1

    .line 39
    :cond_1
    :goto_0
    if-eqz v2, :cond_3

    .line 40
    .line 41
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 42
    .line 43
    if-eqz p0, :cond_2

    .line 44
    .line 45
    iget-object p0, p0, Lq8/la;->p0:Landroid/view/TextureView;

    .line 46
    .line 47
    return-object p0

    .line 48
    :cond_2
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw v1

    .line 52
    :cond_3
    return-object v1
.end method

.method public final v1()Landroid/graphics/Matrix;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->g0:Landroid/graphics/Matrix;

    .line 2
    .line 3
    return-object p0
.end method

.method public final x1()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final y1(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/player/fragment/m;->y1(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getPlayerAspectRatio()F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->X1(F)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final z1(I)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/player/fragment/m;->z1(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Q1()Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel;->getPlayerAspectRatio()F

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->Y1(FZ)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isResumed()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_3

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isHidden()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-nez p1, :cond_3

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->R1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getReactionList()Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Ljava/util/Collection;

    .line 40
    .line 41
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-nez p1, :cond_2

    .line 46
    .line 47
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const-string v0, "requireContext(...)"

    .line 52
    .line 53
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    const-string v2, "songViewBinding"

    .line 60
    .line 61
    if-eqz v0, :cond_1

    .line 62
    .line 63
    iget-object v0, v0, Lq8/la;->d0:Lq8/Aa;

    .line 64
    .line 65
    iget-object v0, v0, Lq8/Aa;->Y:Landroid/widget/FrameLayout;

    .line 66
    .line 67
    const-string v3, "editReactionView"

    .line 68
    .line 69
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget-object v3, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 73
    .line 74
    if-eqz v3, :cond_0

    .line 75
    .line 76
    const-string v2, "emojiContainer"

    .line 77
    .line 78
    iget-object v3, v3, Lq8/la;->e0:Landroid/widget/FrameLayout;

    .line 79
    .line 80
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->R1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    const/4 v4, 0x3

    .line 88
    invoke-virtual {v2, v4, v1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getMostRecentReactions(ILjava/lang/String;)Ljava/util/List;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {p0, p1, v0, v3, v1}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->N1(Landroid/content/Context;Landroid/view/View;Landroid/widget/FrameLayout;Ljava/util/List;)V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_0
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    throw v1

    .line 100
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    throw v1

    .line 104
    :cond_2
    :goto_0
    iget-boolean p1, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->e0:Z

    .line 105
    .line 106
    if-eqz p1, :cond_3

    .line 107
    .line 108
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->V1()V

    .line 109
    .line 110
    .line 111
    :cond_3
    return-void
.end method
