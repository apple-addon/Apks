.class public abstract Lq8/d7;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Landroid/widget/LinearLayout;

.field public final Y:Landroid/widget/ImageView;

.field public final Z:Lcom/apple/android/music/common/views/CustomTextView;

.field public a0:I

.field public b0:Ljava/lang/String;

.field public c0:Ljava/lang/Boolean;

.field public d0:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/LinearLayout;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/d7;->X:Landroid/widget/LinearLayout;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/d7;->Y:Landroid/widget/ImageView;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/d7;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public abstract o0(Ljava/lang/String;)V
.end method

.method public abstract p0(I)V
.end method

.method public abstract q0(Ljava/lang/String;)V
.end method

.method public abstract r0(Ljava/lang/Boolean;)V
.end method
