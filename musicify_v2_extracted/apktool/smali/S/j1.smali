.class public final LS/j1;
.super LS/l0;
.source "MusicApp"


# instance fields
.field public T:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "LS/w1;",
            "+",
            "LS/t1;",
            ">;"
        }
    .end annotation
.end field

.field public U:LS/w1;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final j2()V
    .locals 3

    .line 1
    invoke-static {p0}, Lo1/l;->a(Lo1/j;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LS/w1;->x:Ljava/util/WeakHashMap;

    .line 6
    .line 7
    invoke-static {v0}, LS/w1$a;->d(Landroid/view/View;)LS/w1;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1, v0}, LS/w1;->a(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LS/j1;->T:Loi/l;

    .line 15
    .line 16
    invoke-interface {v0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, LS/t1;

    .line 21
    .line 22
    iget-object v2, p0, LS/l0;->Q:LS/t1;

    .line 23
    .line 24
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_0

    .line 29
    .line 30
    iput-object v0, p0, LS/l0;->Q:LS/t1;

    .line 31
    .line 32
    invoke-virtual {p0}, LS/l0;->s2()V

    .line 33
    .line 34
    .line 35
    :cond_0
    iput-object v1, p0, LS/j1;->U:LS/w1;

    .line 36
    .line 37
    invoke-super {p0}, LS/h0;->j2()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final k2()V
    .locals 3

    .line 1
    invoke-static {p0}, Lo1/l;->a(Lo1/j;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LS/j1;->U:LS/w1;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget v2, v1, LS/w1;->v:I

    .line 10
    .line 11
    add-int/lit8 v2, v2, -0x1

    .line 12
    .line 13
    iput v2, v1, LS/w1;->v:I

    .line 14
    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    sget-object v2, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-static {v0, v2}, Lx2/E$d;->m(Landroid/view/View;Lx2/q;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v2}, Landroid/view/View;->setWindowInsetsAnimationCallback(Landroid/view/WindowInsetsAnimation$Callback;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, v1, LS/w1;->w:LS/i0;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    invoke-super {p0}, LS/h0;->k2()V

    .line 32
    .line 33
    .line 34
    return-void
.end method
