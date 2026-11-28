.class public abstract Lq8/n3;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final Y:Lcom/apple/android/music/common/views/CustomTextView;

.field public final Z:Landroid/widget/ImageView;

.field public a0:Ljava/lang/String;

.field public b0:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>(Landroid/view/View;Landroid/widget/ImageView;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/databinding/f;Lcom/apple/android/music/common/views/CustomTextView;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p4, p1, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/n3;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 6
    .line 7
    iput-object p5, p0, Lq8/n3;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 8
    .line 9
    iput-object p2, p0, Lq8/n3;->Z:Landroid/widget/ImageView;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public abstract o0(Ljava/lang/String;)V
.end method

.method public abstract p0(Ljava/lang/Boolean;)V
.end method
