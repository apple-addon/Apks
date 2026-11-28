.class public abstract Lq8/Ld;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Landroid/widget/LinearLayout;

.field public final Y:Lcom/apple/android/music/common/views/TintableImageView;

.field public final Z:Lcom/apple/android/music/common/views/AutosizeTextView;

.field public a0:Lcom/apple/android/music/model/CollectionItemView;

.field public b0:Lcom/apple/android/music/common/R0;

.field public c0:I


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/LinearLayout;Lcom/apple/android/music/common/views/TintableImageView;Lcom/apple/android/music/common/views/AutosizeTextView;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/Ld;->X:Landroid/widget/LinearLayout;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/Ld;->Y:Lcom/apple/android/music/common/views/TintableImageView;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/Ld;->Z:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public abstract o0(Lcom/apple/android/music/model/CollectionItemView;)V
.end method

.method public abstract p0(Lcom/apple/android/music/common/R0;)V
.end method

.method public abstract setPosition(I)V
.end method
