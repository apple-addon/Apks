.class public abstract Lq8/eb;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Lcom/apple/android/music/common/views/CustomTextView;

.field public final Y:Lcom/apple/android/music/common/views/CustomTextView;

.field public Z:Lcom/apple/android/music/model/CollectionItemView;

.field public a0:Lcom/apple/android/music/common/R0;

.field public b0:F


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/eb;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/eb;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public abstract o0(Lcom/apple/android/music/model/CollectionItemView;)V
.end method

.method public abstract p0(F)V
.end method
