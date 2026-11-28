.class public abstract Lq8/u7;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Lcom/apple/android/music/common/views/CustomCheckBox;

.field public Y:Lcom/apple/android/music/model/CollectionItemView;

.field public Z:Z

.field public a0:Lcom/apple/android/music/common/R0;

.field public b0:I

.field public final c0:Landroid/view/View;

.field public final d0:Landroid/view/View;

.field public e0:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/views/CustomCheckBox;Lcom/apple/android/music/common/CustomImageView;)V
    .locals 1

    const/4 v0, 0x1

    .line 6
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 7
    iput-object p3, p0, Lq8/u7;->c0:Landroid/view/View;

    .line 8
    iput-object p4, p0, Lq8/u7;->X:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 9
    iput-object p5, p0, Lq8/u7;->d0:Landroid/view/View;

    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomCheckBox;Landroid/widget/ImageView;)V
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 2
    iput-object p3, p0, Lq8/u7;->c0:Landroid/view/View;

    .line 3
    iput-object p4, p0, Lq8/u7;->d0:Landroid/view/View;

    .line 4
    iput-object p5, p0, Lq8/u7;->X:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 5
    iput-object p6, p0, Lq8/u7;->e0:Ljava/lang/Object;

    return-void
.end method
