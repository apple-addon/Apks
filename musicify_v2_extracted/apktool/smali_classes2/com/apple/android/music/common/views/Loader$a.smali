.class public final Lcom/apple/android/music/common/views/Loader$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/views/Loader;->e(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/views/Loader;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/Loader;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/Loader$a;->a:Lcom/apple/android/music/common/views/Loader;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/Loader$a;->a:Lcom/apple/android/music/common/views/Loader;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Lcom/apple/android/music/common/views/Loader;->x:Z

    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/common/views/Loader;->a:Landroid/widget/ProgressBar;

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/Loader;->d()V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/common/views/Loader;->k:Landroid/animation/AnimatorSet;

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/animation/AnimatorSet;->end()V

    .line 18
    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    iput-object v1, p0, Lcom/apple/android/music/common/views/Loader;->k:Landroid/animation/AnimatorSet;

    .line 22
    .line 23
    :cond_1
    const/high16 v1, 0x3f800000    # 1.0f

    .line 24
    .line 25
    invoke-virtual {p0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    const/16 v2, 0x8

    .line 33
    .line 34
    if-ne v1, v2, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    :cond_2
    return-void
.end method
