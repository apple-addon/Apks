.class public abstract Lq8/F7;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Landroid/view/View;

.field public final Y:Landroid/widget/ImageView;

.field public Z:Lcom/apple/android/music/model/CollectionItemView;

.field public a0:Lcom/apple/android/music/common/R0;

.field public b0:I

.field public c0:Z

.field public d0:I

.field public final e0:Landroid/view/View;

.field public final f0:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroid/widget/ImageView;Lcom/apple/android/music/common/CustomImageView;Landroid/view/View;)V
    .locals 1

    const/4 v0, 0x1

    .line 6
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 7
    iput-object p3, p0, Lq8/F7;->X:Landroid/view/View;

    .line 8
    iput-object p4, p0, Lq8/F7;->Y:Landroid/widget/ImageView;

    .line 9
    iput-object p5, p0, Lq8/F7;->f0:Landroid/view/View;

    .line 10
    iput-object p6, p0, Lq8/F7;->e0:Landroid/view/View;

    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/FrameLayout;)V
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 2
    iput-object p3, p0, Lq8/F7;->X:Landroid/view/View;

    .line 3
    iput-object p4, p0, Lq8/F7;->Y:Landroid/widget/ImageView;

    .line 4
    iput-object p5, p0, Lq8/F7;->e0:Landroid/view/View;

    .line 5
    iput-object p6, p0, Lq8/F7;->f0:Landroid/view/View;

    return-void
.end method
