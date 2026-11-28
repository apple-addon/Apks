.class public final Lcom/apple/android/music/common/activity/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/h;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/activity/c;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/activity/a;->a:Lcom/apple/android/music/common/activity/c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onPause(Landroidx/lifecycle/C;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/common/activity/a;->a:Lcom/apple/android/music/common/activity/c;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/apple/android/music/common/activity/c;->c:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroid/view/View;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v1, p1, Lcom/apple/android/music/common/activity/c;->d:Lcom/apple/android/music/common/activity/b;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object p1, p1, Lcom/apple/android/music/common/activity/c;->a:Landroidx/lifecycle/C;

    .line 25
    .line 26
    invoke-interface {p1}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
