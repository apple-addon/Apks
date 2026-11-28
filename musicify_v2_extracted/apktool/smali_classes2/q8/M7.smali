.class public abstract Lq8/M7;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Lcom/apple/android/music/common/CustomImageView;

.field public final Y:Lcom/apple/android/music/common/views/CustomTextView;

.field public Z:Lcom/apple/android/music/model/CollectionItemView;

.field public a0:Lcom/apple/android/music/common/R0;

.field public b0:I

.field public final c0:Landroid/view/View;

.field public final d0:Landroid/view/View;

.field public final e0:Landroid/view/View;

.field public final f0:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/view/View;Landroid/view/View;Landroidx/databinding/f;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V
    .locals 1

    const/4 v0, 0x1

    .line 8
    invoke-direct {p0, p3, p1, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 9
    iput-object p5, p0, Lq8/M7;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 10
    iput-object p6, p0, Lq8/M7;->c0:Landroid/view/View;

    .line 11
    iput-object p2, p0, Lq8/M7;->f0:Landroid/view/View;

    .line 12
    iput-object p4, p0, Lq8/M7;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 13
    iput-object p7, p0, Lq8/M7;->d0:Landroid/view/View;

    .line 14
    iput-object p8, p0, Lq8/M7;->e0:Landroid/view/View;

    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/CustomImageView;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextView;)V
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 2
    iput-object p3, p0, Lq8/M7;->c0:Landroid/view/View;

    .line 3
    iput-object p4, p0, Lq8/M7;->d0:Landroid/view/View;

    .line 4
    iput-object p5, p0, Lq8/M7;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 5
    iput-object p6, p0, Lq8/M7;->e0:Landroid/view/View;

    .line 6
    iput-object p7, p0, Lq8/M7;->f0:Landroid/view/View;

    .line 7
    iput-object p8, p0, Lq8/M7;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    return-void
.end method
