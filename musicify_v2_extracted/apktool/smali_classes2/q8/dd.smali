.class public abstract Lq8/dd;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Lcom/apple/android/music/common/views/CustomTextView;

.field public final Y:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final Z:Lcom/apple/android/music/common/CustomImageView;

.field public final a0:Lcom/apple/android/music/common/views/CustomTextView;

.field public b0:Lcom/apple/android/music/model/CollectionItemView;


# direct methods
.method public constructor <init>(Landroid/view/View;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/databinding/f;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p3, p1, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p5, p0, Lq8/dd;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 6
    .line 7
    iput-object p2, p0, Lq8/dd;->Y:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 8
    .line 9
    iput-object p4, p0, Lq8/dd;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 10
    .line 11
    iput-object p6, p0, Lq8/dd;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public abstract o0(Lcom/apple/android/music/model/CollectionItemView;)V
.end method
