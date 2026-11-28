.class public final Lcom/apple/android/music/common/views/Loader$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/Animator$AnimatorListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/views/Loader;->getAnimationListener()Landroid/animation/Animator$AnimatorListener;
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
    iput-object p1, p0, Lcom/apple/android/music/common/views/Loader$c;->a:Lcom/apple/android/music/common/views/Loader;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    sget p1, Lcom/apple/android/music/common/views/Loader;->y:I

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/Loader$c;->a:Lcom/apple/android/music/common/views/Loader;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/Loader;->a()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    sget p1, Lcom/apple/android/music/common/views/Loader;->y:I

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/Loader$c;->a:Lcom/apple/android/music/common/views/Loader;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/Loader;->a()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onAnimationRepeat(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onAnimationStart(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    return-void
.end method
