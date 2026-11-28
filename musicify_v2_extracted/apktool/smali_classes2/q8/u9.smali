.class public abstract Lq8/u9;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Landroid/widget/ImageView;

.field public final Y:Lcom/apple/android/music/common/views/CustomTextView;

.field public final Z:Lcom/apple/android/music/common/views/CustomTextView;

.field public a0:Ljava/lang/CharSequence;

.field public b0:Ljava/lang/CharSequence;

.field public c0:Landroid/graphics/drawable/Drawable;


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/u9;->X:Landroid/widget/ImageView;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/u9;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/u9;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public abstract o0(Ljava/lang/CharSequence;)V
.end method

.method public abstract p0(Ljava/lang/CharSequence;)V
.end method

.method public abstract q0(Landroid/graphics/drawable/Drawable;)V
.end method
