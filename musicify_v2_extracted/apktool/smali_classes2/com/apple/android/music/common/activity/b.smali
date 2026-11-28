.class public final Lcom/apple/android/music/common/activity/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# instance fields
.field public a:Z

.field public final synthetic b:Lcom/apple/android/music/common/activity/c;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/c;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/activity/b;->b:Lcom/apple/android/music/common/activity/c;

    .line 5
    .line 6
    iget-object p1, p1, Lcom/apple/android/music/common/activity/c;->c:Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Landroid/view/View;

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    sget-object v0, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 17
    .line 18
    invoke-static {p1}, Lx2/E$e;->a(Landroid/view/View;)Lx2/V;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object p1, p1, Lx2/V;->a:Lx2/V$k;

    .line 26
    .line 27
    const/16 v0, 0x8

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Lx2/V$k;->q(I)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 35
    :goto_1
    iput-boolean p1, p0, Lcom/apple/android/music/common/activity/b;->a:Z

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final onGlobalLayout()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/activity/b;->b:Lcom/apple/android/music/common/activity/c;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/common/activity/c;->c:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Landroid/view/View;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    sget-object v2, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 15
    .line 16
    invoke-static {v1}, Lx2/E$e;->a(Landroid/view/View;)Lx2/V;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object v1, v1, Lx2/V;->a:Lx2/V$k;

    .line 25
    .line 26
    const/16 v2, 0x8

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Lx2/V$k;->q(I)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    :goto_0
    iget-boolean v2, p0, Lcom/apple/android/music/common/activity/b;->a:Z

    .line 33
    .line 34
    if-ne v1, v2, :cond_2

    .line 35
    .line 36
    :goto_1
    return-void

    .line 37
    :cond_2
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    iget-object v0, v0, Lcom/apple/android/music/common/activity/c;->b:Loi/l;

    .line 42
    .line 43
    invoke-interface {v0, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    iput-boolean v1, p0, Lcom/apple/android/music/common/activity/b;->a:Z

    .line 47
    .line 48
    return-void
.end method
