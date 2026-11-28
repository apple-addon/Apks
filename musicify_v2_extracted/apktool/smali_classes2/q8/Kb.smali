.class public abstract Lq8/Kb;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Lcom/google/android/material/card/MaterialCardView;

.field public final Y:Lcom/apple/android/music/common/views/CustomTextView;

.field public final Z:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

.field public a0:F

.field public b0:Ljava/lang/String;

.field public c0:Ljava/lang/Float;

.field public d0:I


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Lcom/google/android/material/card/MaterialCardView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/google/android/material/progressindicator/LinearProgressIndicator;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/Kb;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/Kb;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/Kb;->Z:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public abstract o0(F)V
.end method

.method public abstract p0(I)V
.end method

.method public abstract q0(Ljava/lang/String;)V
.end method

.method public abstract r0(Ljava/lang/Float;)V
.end method
