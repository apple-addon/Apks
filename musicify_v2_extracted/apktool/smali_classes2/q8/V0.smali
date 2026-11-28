.class public abstract Lq8/V0;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Lcom/apple/android/music/common/views/CustomTextButton;

.field public Y:Lcom/apple/android/music/model/CollectionItemView;

.field public Z:Lcom/apple/android/music/common/R0;

.field public a0:I

.field public b0:F

.field public c0:F

.field public d0:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextButton;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/V0;->X:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public abstract o0(Lcom/apple/android/music/model/CollectionItemView;)V
.end method

.method public abstract p0(Lcom/apple/android/music/common/R0;)V
.end method

.method public abstract q0(F)V
.end method

.method public abstract setLabel(Ljava/lang/String;)V
.end method

.method public abstract setPosition(I)V
.end method
