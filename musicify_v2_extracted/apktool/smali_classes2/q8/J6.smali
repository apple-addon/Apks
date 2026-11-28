.class public abstract Lq8/J6;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Landroid/view/View;

.field public final Y:Lcom/apple/android/music/common/views/CustomTextView;

.field public final Z:Lcom/apple/android/music/common/views/CustomTextView;

.field public final a0:Landroid/widget/RelativeLayout;

.field public final b0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final c0:Landroid/widget/LinearLayout;

.field public d0:Lcom/apple/android/music/model/CollectionItemView;

.field public e0:Z

.field public f0:I

.field public g0:Lcom/apple/android/music/common/R0;


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/RelativeLayout;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/LinearLayout;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/J6;->X:Landroid/view/View;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/J6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/J6;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 10
    .line 11
    iput-object p6, p0, Lq8/J6;->a0:Landroid/widget/RelativeLayout;

    .line 12
    .line 13
    iput-object p7, p0, Lq8/J6;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 14
    .line 15
    iput-object p8, p0, Lq8/J6;->c0:Landroid/widget/LinearLayout;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public abstract o0(Lcom/apple/android/music/model/CollectionItemView;)V
.end method

.method public abstract p0(Lcom/apple/android/music/common/R0;)V
.end method

.method public abstract setPosition(I)V
.end method
