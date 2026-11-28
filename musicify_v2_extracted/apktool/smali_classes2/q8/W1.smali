.class public abstract Lq8/W1;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Lcom/google/android/material/card/MaterialCardView;

.field public final Y:Landroid/widget/ImageView;

.field public final Z:Lcom/apple/android/music/common/views/CustomTextView;

.field public final a0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final b0:Lcom/apple/android/music/common/views/CustomTextView;

.field public c0:F

.field public d0:Ljava/lang/String;

.field public e0:Ljava/lang/String;

.field public f0:Ljava/lang/String;

.field public g0:Landroid/view/View$OnClickListener;

.field public h0:Landroid/view/View$OnClickListener;


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Lcom/google/android/material/card/MaterialCardView;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/W1;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/W1;->Y:Landroid/widget/ImageView;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/W1;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 10
    .line 11
    iput-object p6, p0, Lq8/W1;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 12
    .line 13
    iput-object p7, p0, Lq8/W1;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public abstract o0(Landroid/view/View$OnClickListener;)V
.end method

.method public abstract p0(Ljava/lang/String;)V
.end method

.method public abstract q0(Landroid/view/View$OnClickListener;)V
.end method

.method public abstract r0(F)V
.end method

.method public abstract setDescription(Ljava/lang/String;)V
.end method

.method public abstract setTitle(Ljava/lang/String;)V
.end method
