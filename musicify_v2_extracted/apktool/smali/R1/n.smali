.class public final LR1/n;
.super Lo1/m;
.source "MusicApp"

# interfaces
.implements Lo1/k0;
.implements Lo1/h;


# instance fields
.field public final Q:LT0/J;

.field public T:Lm1/w0$a;


# direct methods
.method public constructor <init>()V
    .locals 8

    .line 1
    invoke-direct {p0}, Lo1/m;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LT0/J;

    .line 5
    .line 6
    new-instance v1, LR1/n$a;

    .line 7
    .line 8
    const-string v6, "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V"

    .line 9
    .line 10
    const/4 v7, 0x0

    .line 11
    const/4 v2, 0x2

    .line 12
    const-class v4, LR1/n;

    .line 13
    .line 14
    const-string v5, "onFocusStateChange"

    .line 15
    .line 16
    move-object v3, p0

    .line 17
    invoke-direct/range {v1 .. v7}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 18
    .line 19
    .line 20
    const/16 p0, 0x9

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-direct {v0, v2, v1, p0}, LT0/J;-><init>(ILoi/p;I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v3, v0}, Lo1/m;->r2(Lo1/j;)Lo1/j;

    .line 27
    .line 28
    .line 29
    iput-object v0, v3, LR1/n;->Q:LT0/J;

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final u0()V
    .locals 2

    .line 1
    new-instance v0, Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LR1/o;

    .line 7
    .line 8
    invoke-direct {v1, v0, p0}, LR1/o;-><init>(Lkotlin/jvm/internal/F;LR1/n;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, v1}, Lo1/l0;->a(LO0/i$c;Loi/a;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lm1/w0;

    .line 17
    .line 18
    iget-object v1, p0, LR1/n;->Q:LT0/J;

    .line 19
    .line 20
    invoke-virtual {v1}, LT0/J;->w2()LT0/H;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, LT0/H;->a()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    iget-object v1, p0, LR1/n;->T:Lm1/w0$a;

    .line 31
    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    invoke-interface {v1}, Lm1/w0$a;->release()V

    .line 35
    .line 36
    .line 37
    :cond_0
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-interface {v0}, Lm1/w0;->a()LW/b0;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/4 v0, 0x0

    .line 45
    :goto_0
    iput-object v0, p0, LR1/n;->T:Lm1/w0$a;

    .line 46
    .line 47
    :cond_2
    return-void
.end method
