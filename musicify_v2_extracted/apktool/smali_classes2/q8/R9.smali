.class public abstract Lq8/R9;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Landroid/widget/ImageView;

.field public final Y:Lcom/apple/android/music/common/TrackActionButton;

.field public final Z:Lcom/apple/android/music/common/views/CustomTextView;

.field public a0:Lcom/apple/android/music/model/CollectionItemView;

.field public b0:Lcom/apple/android/music/common/R0;

.field public c0:I

.field public d0:Z

.field public e0:Z

.field public f0:Lq8/w0;

.field public g0:Z

.field public h0:F


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageView;Lcom/apple/android/music/common/TrackActionButton;Lcom/apple/android/music/common/views/CustomTextView;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/R9;->X:Landroid/widget/ImageView;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/R9;->Y:Lcom/apple/android/music/common/TrackActionButton;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/R9;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public abstract o0(Z)V
.end method

.method public abstract p0(Lq8/w0;)V
.end method

.method public abstract q0(Lcom/apple/android/music/model/CollectionItemView;)V
.end method

.method public abstract r0(Lcom/apple/android/music/common/R0;)V
.end method

.method public abstract s0(Z)V
.end method

.method public abstract setPosition(I)V
.end method

.method public abstract t0(Z)V
.end method

.method public abstract u0(F)V
.end method
