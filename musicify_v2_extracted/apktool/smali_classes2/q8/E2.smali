.class public abstract Lq8/E2;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Landroid/widget/ImageView;

.field public final Y:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final Z:Landroid/view/View;

.field public final a0:Landroidx/cardview/widget/CardView;

.field public final b0:Landroidx/compose/ui/platform/ComposeView;

.field public final c0:Lcom/apple/android/music/common/CustomImageView;

.field public final d0:Lcom/apple/android/music/common/views/CustomTextView;

.field public e0:Ljava/lang/String;

.field public f0:Ljava/lang/Integer;

.field public g0:Landroid/graphics/drawable/Drawable;

.field public h0:Landroid/graphics/drawable/Drawable;

.field public i0:Ljava/lang/Integer;

.field public j0:[Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageView;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/view/View;Landroidx/cardview/widget/CardView;Landroidx/compose/ui/platform/ComposeView;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextView;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/E2;->X:Landroid/widget/ImageView;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/E2;->Y:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/E2;->Z:Landroid/view/View;

    .line 10
    .line 11
    iput-object p6, p0, Lq8/E2;->a0:Landroidx/cardview/widget/CardView;

    .line 12
    .line 13
    iput-object p7, p0, Lq8/E2;->b0:Landroidx/compose/ui/platform/ComposeView;

    .line 14
    .line 15
    iput-object p8, p0, Lq8/E2;->c0:Lcom/apple/android/music/common/CustomImageView;

    .line 16
    .line 17
    iput-object p9, p0, Lq8/E2;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public abstract o0(Ljava/lang/Integer;)V
.end method

.method public abstract p0(Landroid/graphics/drawable/Drawable;)V
.end method

.method public abstract q0(Landroid/graphics/drawable/Drawable;)V
.end method

.method public abstract r0(Ljava/lang/Integer;)V
.end method

.method public abstract setImageUrls([Ljava/lang/String;)V
.end method

.method public abstract setTitle(Ljava/lang/String;)V
.end method
