.class public abstract Lq8/E1;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Landroid/view/View;

.field public Y:Ljava/lang/Object;

.field public Z:I

.field public final a0:Landroid/view/View;

.field public b0:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    iput-object p3, p0, Lq8/E1;->X:Landroid/view/View;

    iput-object p4, p0, Lq8/E1;->a0:Landroid/view/View;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    iput-object p3, p0, Lq8/E1;->a0:Landroid/view/View;

    iput-object p4, p0, Lq8/E1;->X:Landroid/view/View;

    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Lcom/apple/android/music/common/views/TintableImageView;Lcom/apple/android/music/download/views/DownloadProgressButton;)V
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 4
    iput-object p3, p0, Lq8/E1;->a0:Landroid/view/View;

    .line 5
    iput-object p4, p0, Lq8/E1;->X:Landroid/view/View;

    .line 6
    iput-object p5, p0, Lq8/E1;->b0:Ljava/lang/Object;

    .line 7
    iput-object p6, p0, Lq8/E1;->Y:Ljava/lang/Object;

    return-void
.end method
