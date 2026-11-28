.class public abstract Lq8/U7;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Landroid/view/View;

.field public final Y:Lcom/apple/android/music/common/CustomImageView;

.field public Z:Lcom/apple/android/music/model/CollectionItemView;

.field public a0:Lcom/apple/android/music/common/R0;

.field public b0:I

.field public c0:Z


# direct methods
.method public constructor <init>(Landroid/view/View;Landroid/view/View;Landroidx/databinding/f;Lcom/apple/android/music/common/CustomImageView;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p3, p1, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p2, p0, Lq8/U7;->X:Landroid/view/View;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/U7;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public abstract o0(Lcom/apple/android/music/model/CollectionItemView;)V
.end method

.method public abstract p0(Lcom/apple/android/music/common/R0;)V
.end method

.method public abstract q0(Z)V
.end method

.method public abstract setPosition(I)V
.end method
