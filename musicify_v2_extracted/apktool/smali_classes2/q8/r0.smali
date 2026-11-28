.class public abstract Lq8/r0;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Landroid/widget/LinearLayout;

.field public final Y:Lcom/apple/android/music/common/views/CustomTextView;

.field public final Z:Lq8/H3;

.field public final a0:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public b0:Z

.field public c0:Ljava/lang/Boolean;

.field public d0:Ljava/lang/Integer;

.field public e0:Ljava/lang/String;

.field public f0:Ljava/lang/String;

.field public g0:Ljava/lang/String;

.field public h0:Ljava/lang/Integer;

.field public i0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/LinearLayout;Lcom/apple/android/music/common/views/CustomTextView;Lq8/H3;Landroidx/constraintlayout/widget/ConstraintLayout;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/r0;->X:Landroid/widget/LinearLayout;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/r0;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/r0;->Z:Lq8/H3;

    .line 10
    .line 11
    iput-object p6, p0, Lq8/r0;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 12
    .line 13
    return-void
.end method
