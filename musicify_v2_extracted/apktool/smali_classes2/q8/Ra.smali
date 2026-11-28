.class public abstract Lq8/Ra;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

.field public final Y:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public Z:Ljava/lang/String;

.field public a0:Z

.field public b0:Ljava/lang/Boolean;

.field public c0:Landroid/view/View$OnClickListener;


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/ExpandCollapseTextView;Landroidx/constraintlayout/widget/ConstraintLayout;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/Ra;->X:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/Ra;->Y:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public abstract o0(Landroid/view/View$OnClickListener;)V
.end method

.method public abstract p0(Z)V
.end method

.method public abstract q0(Ljava/lang/Boolean;)V
.end method

.method public abstract setText(Ljava/lang/String;)V
.end method
