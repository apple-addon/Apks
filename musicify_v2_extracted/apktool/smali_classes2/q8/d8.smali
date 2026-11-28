.class public abstract Lq8/d8;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Landroid/widget/ImageView;

.field public final Y:Landroid/widget/ImageView;

.field public final Z:Lcom/apple/android/music/common/views/CustomTextView;

.field public final a0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final b0:Lcom/google/android/material/card/MaterialCardView;

.field public final c0:Landroid/widget/LinearLayout;

.field public final d0:Lcom/apple/android/music/player/PlayerTransitionImageView;

.field public final e0:Landroid/view/TextureView;

.field public f0:Lcom/apple/android/music/player/e1;

.field public g0:Lcom/apple/android/music/model/PlaybackItem;

.field public h0:Lcom/apple/android/music/model/CollectionItemView;

.field public i0:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/google/android/material/card/MaterialCardView;Landroid/widget/LinearLayout;Lcom/apple/android/music/player/PlayerTransitionImageView;Landroid/view/TextureView;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/d8;->X:Landroid/widget/ImageView;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/d8;->Y:Landroid/widget/ImageView;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/d8;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 10
    .line 11
    iput-object p6, p0, Lq8/d8;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 12
    .line 13
    iput-object p7, p0, Lq8/d8;->b0:Lcom/google/android/material/card/MaterialCardView;

    .line 14
    .line 15
    iput-object p8, p0, Lq8/d8;->c0:Landroid/widget/LinearLayout;

    .line 16
    .line 17
    iput-object p9, p0, Lq8/d8;->d0:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 18
    .line 19
    iput-object p10, p0, Lq8/d8;->e0:Landroid/view/TextureView;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public abstract o0(Lcom/apple/android/music/model/CollectionItemView;)V
.end method

.method public abstract p0(Lcom/apple/android/music/model/PlaybackItem;)V
.end method

.method public abstract q0(Lcom/apple/android/music/player/e1;)V
.end method

.method public abstract setArtistId(Ljava/lang/String;)V
.end method
