.class public final Lh0/q;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:Lh0/o;

.field public b:Lh0/p;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lh0/p;->Uninitialized:Lh0/p;

    .line 5
    .line 6
    iput-object v0, p0, Lh0/q;->b:Lh0/p;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object p0, p0, Lh0/q;->a:Lh0/o;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lh0/o;->W:LNj/J0;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lh0/o;->W:LNj/J0;

    .line 15
    .line 16
    :cond_1
    :goto_0
    return-void
.end method

.method public final b()V
    .locals 6

    .line 1
    iget-object v0, p0, Lh0/q;->b:Lh0/p;

    .line 2
    .line 3
    sget-object v1, Lh0/p;->Uninitialized:Lh0/p;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string v0, "ToolbarRequester is not initialized."

    .line 9
    .line 10
    invoke-static {v0}, LR/d;->c(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    iget-object p0, p0, Lh0/q;->a:Lh0/o;

    .line 14
    .line 15
    if-eqz p0, :cond_3

    .line 16
    .line 17
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 18
    .line 19
    if-eqz v0, :cond_3

    .line 20
    .line 21
    iget-object v0, p0, Lh0/o;->W:LNj/J0;

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, LNj/x0;->isActive()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-ne v0, v1, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    sget-object v0, Li0/j;->b:Lz0/T;

    .line 34
    .line 35
    invoke-static {p0, v0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Li0/i;

    .line 40
    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    sget-object v3, LNj/I;->UNDISPATCHED:LNj/I;

    .line 49
    .line 50
    new-instance v4, Lh0/n;

    .line 51
    .line 52
    const/4 v5, 0x0

    .line 53
    invoke-direct {v4, p0, v0, v5}, Lh0/n;-><init>(Lh0/o;Li0/i;Lkotlin/coroutines/Continuation;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v2, v5, v3, v4, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Lh0/o;->W:LNj/J0;

    .line 61
    .line 62
    :cond_3
    :goto_1
    return-void
.end method
