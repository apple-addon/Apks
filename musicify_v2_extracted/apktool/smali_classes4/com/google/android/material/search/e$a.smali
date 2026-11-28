.class public final Lcom/google/android/material/search/e$a;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/search/e;->d(Z)Landroid/animation/AnimatorSet;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lcom/google/android/material/search/e;


# direct methods
.method public constructor <init>(Lcom/google/android/material/search/e;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/material/search/e$a;->b:Lcom/google/android/material/search/e;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/google/android/material/search/e$a;->a:Z

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lcom/google/android/material/search/e$a;->a:Z

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const/high16 p1, 0x3f800000    # 1.0f

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move p1, v0

    .line 10
    :goto_0
    iget-object p0, p0, Lcom/google/android/material/search/e$a;->b:Lcom/google/android/material/search/e;

    .line 11
    .line 12
    invoke-static {p0, p1}, Lcom/google/android/material/search/e;->a(Lcom/google/android/material/search/e;F)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    iget-object p0, p0, Lcom/google/android/material/search/e;->c:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 17
    .line 18
    iput-object p1, p0, Lcom/google/android/material/internal/ClippableRoundedCornerLayout;->a:Landroid/graphics/Path;

    .line 19
    .line 20
    iput v0, p0, Lcom/google/android/material/internal/ClippableRoundedCornerLayout;->b:F

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final onAnimationStart(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Lcom/google/android/material/search/e$a;->a:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/high16 p1, 0x3f800000    # 1.0f

    .line 8
    .line 9
    :goto_0
    iget-object p0, p0, Lcom/google/android/material/search/e$a;->b:Lcom/google/android/material/search/e;

    .line 10
    .line 11
    invoke-static {p0, p1}, Lcom/google/android/material/search/e;->a(Lcom/google/android/material/search/e;F)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
