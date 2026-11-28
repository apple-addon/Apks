.class public abstract Lq8/l2;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Landroid/view/View;

.field public Y:Lcom/apple/android/music/common/R0;

.field public Z:I

.field public final a0:Landroid/view/View;

.field public final b0:Landroid/view/View;

.field public c0:Lcom/apple/android/music/model/CollectionItemView;


# direct methods
.method public synthetic constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    iput-object p3, p0, Lq8/l2;->X:Landroid/view/View;

    iput-object p4, p0, Lq8/l2;->a0:Landroid/view/View;

    iput-object p5, p0, Lq8/l2;->b0:Landroid/view/View;

    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroid/widget/LinearLayout;Lcom/apple/android/music/common/views/CustomTextButton;)V
    .locals 1

    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    iput-object p3, p0, Lq8/l2;->a0:Landroid/view/View;

    .line 4
    iput-object p4, p0, Lq8/l2;->b0:Landroid/view/View;

    .line 5
    iput-object p5, p0, Lq8/l2;->X:Landroid/view/View;

    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextButton;Lcom/apple/android/music/common/views/CustomTextToggleButton;Lcom/apple/android/music/common/views/CustomTextButton;)V
    .locals 1

    const/4 v0, 0x1

    .line 6
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 7
    iput-object p3, p0, Lq8/l2;->X:Landroid/view/View;

    .line 8
    iput-object p4, p0, Lq8/l2;->b0:Landroid/view/View;

    .line 9
    iput-object p5, p0, Lq8/l2;->a0:Landroid/view/View;

    return-void
.end method
