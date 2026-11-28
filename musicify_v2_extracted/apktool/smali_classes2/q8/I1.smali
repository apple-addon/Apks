.class public abstract Lq8/I1;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Lcom/apple/android/music/common/views/Monogram;

.field public final Y:Lcom/apple/android/music/common/CustomImageView;

.field public Z:Ljava/lang/String;

.field public a0:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/Monogram;Lcom/apple/android/music/common/CustomImageView;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/I1;->X:Lcom/apple/android/music/common/views/Monogram;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/I1;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public abstract setImageUrl(Ljava/lang/String;)V
.end method

.method public abstract setTitle(Ljava/lang/String;)V
.end method
