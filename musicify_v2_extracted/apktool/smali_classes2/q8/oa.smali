.class public abstract Lq8/oa;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final Y:Landroid/widget/FrameLayout;

.field public final Z:Lq8/d8;

.field public final a0:Lq8/h8;

.field public final b0:Lq8/t2;

.field public final c0:Landroidx/recyclerview/widget/RecyclerView;

.field public final d0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

.field public final e0:Landroid/widget/FrameLayout;

.field public final f0:Landroid/widget/FrameLayout;

.field public g0:Lcom/apple/android/music/player/e1;

.field public h0:Lcom/apple/android/music/model/PlaybackItem;

.field public i0:Lcom/apple/android/music/model/CollectionItemView;

.field public j0:Lcom/apple/android/music/player/Y0;

.field public k0:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/FrameLayout;Lq8/d8;Lq8/h8;Lq8/t2;Landroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;Landroid/widget/FrameLayout;Landroid/widget/FrameLayout;)V
    .locals 1

    .line 1
    const/4 v0, 0x6

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/oa;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/oa;->Y:Landroid/widget/FrameLayout;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/oa;->Z:Lq8/d8;

    .line 10
    .line 11
    iput-object p6, p0, Lq8/oa;->a0:Lq8/h8;

    .line 12
    .line 13
    iput-object p7, p0, Lq8/oa;->b0:Lq8/t2;

    .line 14
    .line 15
    iput-object p8, p0, Lq8/oa;->c0:Landroidx/recyclerview/widget/RecyclerView;

    .line 16
    .line 17
    iput-object p9, p0, Lq8/oa;->d0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 18
    .line 19
    iput-object p10, p0, Lq8/oa;->e0:Landroid/widget/FrameLayout;

    .line 20
    .line 21
    iput-object p11, p0, Lq8/oa;->f0:Landroid/widget/FrameLayout;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public abstract o0(Lcom/apple/android/music/model/CollectionItemView;)V
.end method

.method public abstract p0(Lcom/apple/android/music/model/PlaybackItem;)V
.end method

.method public abstract q0(Lcom/apple/android/music/player/e1;)V
.end method

.method public abstract r0(Lcom/apple/android/music/player/Y0;)V
.end method

.method public abstract setArtistId(Ljava/lang/String;)V
.end method
