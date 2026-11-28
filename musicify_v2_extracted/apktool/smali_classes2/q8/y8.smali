.class public abstract Lq8/y8;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public X:Lcom/apple/android/music/common/R0;

.field public Y:I

.field public final Z:Landroid/view/View;

.field public final a0:Landroid/view/View;

.field public final b0:Landroid/view/View;

.field public final c0:Landroid/view/View;

.field public final d0:Landroid/view/View;

.field public e0:Lcom/apple/android/music/model/CollectionItemView;


# direct methods
.method public constructor <init>(Landroid/view/View;Landroid/widget/ImageView;Landroidx/databinding/f;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V
    .locals 1

    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p3, p1, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    iput-object p5, p0, Lq8/y8;->a0:Landroid/view/View;

    .line 4
    iput-object p6, p0, Lq8/y8;->Z:Landroid/view/View;

    .line 5
    iput-object p7, p0, Lq8/y8;->b0:Landroid/view/View;

    .line 6
    iput-object p2, p0, Lq8/y8;->c0:Landroid/view/View;

    .line 7
    iput-object p4, p0, Lq8/y8;->d0:Landroid/view/View;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    iput-object p3, p0, Lq8/y8;->Z:Landroid/view/View;

    iput-object p4, p0, Lq8/y8;->a0:Landroid/view/View;

    iput-object p5, p0, Lq8/y8;->b0:Landroid/view/View;

    iput-object p6, p0, Lq8/y8;->c0:Landroid/view/View;

    iput-object p7, p0, Lq8/y8;->d0:Landroid/view/View;

    return-void
.end method
