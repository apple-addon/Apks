.class public abstract Lq8/Rd;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Lcom/apple/android/music/common/CustomImageView;

.field public final Y:Lcom/apple/android/music/common/CustomImageView;

.field public final Z:Lcom/apple/android/music/common/CustomImageView;

.field public final a0:Lcom/apple/android/music/common/views/Monogram;

.field public final b0:Lcom/apple/android/music/common/views/Monogram;

.field public final c0:Lcom/apple/android/music/common/views/Monogram;

.field public final d0:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public e0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lai/u<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field public f0:Ljava/lang/Integer;

.field public g0:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/Monogram;Lcom/apple/android/music/common/views/Monogram;Lcom/apple/android/music/common/views/Monogram;Landroidx/constraintlayout/widget/ConstraintLayout;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/Rd;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/Rd;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/Rd;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 10
    .line 11
    iput-object p6, p0, Lq8/Rd;->a0:Lcom/apple/android/music/common/views/Monogram;

    .line 12
    .line 13
    iput-object p7, p0, Lq8/Rd;->b0:Lcom/apple/android/music/common/views/Monogram;

    .line 14
    .line 15
    iput-object p8, p0, Lq8/Rd;->c0:Lcom/apple/android/music/common/views/Monogram;

    .line 16
    .line 17
    iput-object p9, p0, Lq8/Rd;->d0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public abstract o0(Ljava/lang/Integer;)V
.end method

.method public abstract p0(Ljava/lang/Integer;)V
.end method

.method public abstract q0(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lai/u<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation
.end method
