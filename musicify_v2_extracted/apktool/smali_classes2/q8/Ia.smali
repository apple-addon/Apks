.class public abstract Lq8/Ia;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Lcom/google/android/material/card/MaterialCardView;

.field public final Y:Lcom/apple/android/music/common/views/CustomTextView;

.field public final Z:Lcom/apple/android/music/common/views/CustomTextView;

.field public final a0:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

.field public b0:F

.field public c0:Ljava/lang/String;

.field public d0:Ljava/lang/String;

.field public e0:I


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Lcom/google/android/material/card/MaterialCardView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/google/android/material/progressindicator/LinearProgressIndicator;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/Ia;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/Ia;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 8
    .line 9
    iput-object p5, p0, Lq8/Ia;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 10
    .line 11
    iput-object p6, p0, Lq8/Ia;->a0:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public abstract o0(F)V
.end method

.method public abstract p0(I)V
.end method

.method public abstract q0(Ljava/lang/String;)V
.end method

.method public abstract setTitle(Ljava/lang/String;)V
.end method
