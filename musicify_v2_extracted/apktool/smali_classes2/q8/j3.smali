.class public abstract Lq8/j3;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Landroidx/appcompat/widget/Toolbar;

.field public final Y:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final Z:Lcom/apple/android/music/common/views/CustomTextView;

.field public a0:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public b0:Landroid/graphics/drawable/Drawable;

.field public c0:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Landroid/view/View;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public d0:Ljava/lang/String;

.field public e0:Z


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroidx/appcompat/widget/Toolbar;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/apple/android/music/common/views/CustomTextView;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/j3;->X:Landroidx/appcompat/widget/Toolbar;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/j3;->Y:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/j3;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public abstract o0(Z)V
.end method

.method public abstract p0(Loi/l;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "Landroid/view/View;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract q0(Landroid/graphics/drawable/Drawable;)V
.end method

.method public abstract r0(Landroidx/lifecycle/H;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract setTitle(Ljava/lang/String;)V
.end method
