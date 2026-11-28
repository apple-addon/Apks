.class public final Lbd/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/CustomImageView$c;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/CustomImageView$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbd/j;->a:Lcom/apple/android/music/common/CustomImageView$c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lbd/j;->a:Lcom/apple/android/music/common/CustomImageView$c;

    .line 2
    .line 3
    invoke-virtual {p0}, Lbd/k;->getRequest()Lad/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-interface {p0}, Lad/d;->f()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-interface {p0}, Lad/d;->j()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lbd/j;->a:Lcom/apple/android/music/common/CustomImageView$c;

    .line 2
    .line 3
    invoke-virtual {p0}, Lbd/k;->getRequest()Lad/d;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lbd/k;->e:Z

    .line 11
    .line 12
    invoke-interface {p1}, Lad/d;->clear()V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    iput-boolean p1, p0, Lbd/k;->e:Z

    .line 17
    .line 18
    :cond_0
    return-void
.end method
