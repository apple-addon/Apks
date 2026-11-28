.class public abstract Lq8/j6;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Lcom/apple/android/music/common/views/CustomTextView;

.field public final Y:Landroid/widget/ImageView;

.field public final Z:Landroid/widget/RelativeLayout;

.field public final a0:Lcom/apple/android/music/common/views/AutosizeTextView;

.field public b0:Z

.field public c0:Z

.field public d0:Ljava/lang/String;

.field public e0:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;Lcom/apple/android/music/common/views/AutosizeTextView;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/j6;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/j6;->Y:Landroid/widget/ImageView;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/j6;->Z:Landroid/widget/RelativeLayout;

    .line 10
    .line 11
    iput-object p6, p0, Lq8/j6;->a0:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public abstract o0(Z)V
.end method

.method public abstract p0(Z)V
.end method

.method public abstract setDescription(Ljava/lang/String;)V
.end method

.method public abstract setTitle(Ljava/lang/String;)V
.end method
