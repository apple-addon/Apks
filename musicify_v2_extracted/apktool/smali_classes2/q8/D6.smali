.class public abstract Lq8/D6;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Lcom/apple/android/music/common/views/CustomTextView;

.field public final Y:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final Z:Lcom/apple/android/music/common/views/CustomTextView;

.field public a0:Lcom/apple/android/music/player/e1;


# direct methods
.method public constructor <init>(Landroid/view/View;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/databinding/f;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p3, p1, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p4, p0, Lq8/D6;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 6
    .line 7
    iput-object p2, p0, Lq8/D6;->Y:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/D6;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public abstract o0(Lcom/apple/android/music/player/e1;)V
.end method
