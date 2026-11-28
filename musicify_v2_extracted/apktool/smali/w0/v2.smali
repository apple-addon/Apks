.class public final synthetic Lw0/v2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lw0/n4;

.field public final synthetic b:LNj/G;

.field public final synthetic c:LI/c;

.field public final synthetic d:Loi/a;


# direct methods
.method public synthetic constructor <init>(Lw0/n4;LNj/G;LI/c;Loi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/v2;->a:Lw0/n4;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/v2;->b:LNj/G;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/v2;->c:LI/c;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/v2;->d:Loi/a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, Lw0/v2;->a:Lw0/n4;

    .line 2
    .line 3
    iget-object v1, v0, Lw0/n4;->d:Lx0/v;

    .line 4
    .line 5
    iget-object v1, v1, Lx0/v;->g:Lz0/C0;

    .line 6
    .line 7
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Lw0/o4;

    .line 12
    .line 13
    sget-object v2, Lw0/o4;->Expanded:Lw0/o4;

    .line 14
    .line 15
    const/4 v3, 0x3

    .line 16
    const/4 v4, 0x0

    .line 17
    iget-object v5, p0, Lw0/v2;->b:LNj/G;

    .line 18
    .line 19
    if-ne v1, v2, :cond_0

    .line 20
    .line 21
    iget-object v1, v0, Lw0/n4;->d:Lx0/v;

    .line 22
    .line 23
    invoke-virtual {v1}, Lx0/v;->e()Lx0/V;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    sget-object v2, Lw0/o4;->PartiallyExpanded:Lw0/o4;

    .line 28
    .line 29
    invoke-interface {v1, v2}, Lx0/V;->f(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    new-instance v1, Lw0/y2;

    .line 36
    .line 37
    iget-object p0, p0, Lw0/v2;->c:LI/c;

    .line 38
    .line 39
    invoke-direct {v1, p0, v4}, Lw0/y2;-><init>(LI/c;Lkotlin/coroutines/Continuation;)V

    .line 40
    .line 41
    .line 42
    invoke-static {v5, v4, v4, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 43
    .line 44
    .line 45
    new-instance p0, Lw0/z2;

    .line 46
    .line 47
    invoke-direct {p0, v0, v4}, Lw0/z2;-><init>(Lw0/n4;Lkotlin/coroutines/Continuation;)V

    .line 48
    .line 49
    .line 50
    invoke-static {v5, v4, v4, p0, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    new-instance v1, Lw0/A2;

    .line 55
    .line 56
    invoke-direct {v1, v0, v4}, Lw0/A2;-><init>(Lw0/n4;Lkotlin/coroutines/Continuation;)V

    .line 57
    .line 58
    .line 59
    invoke-static {v5, v4, v4, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    new-instance v1, Lcom/apple/mediaservices/amskit/ageassurance/a;

    .line 64
    .line 65
    iget-object p0, p0, Lw0/v2;->d:Loi/a;

    .line 66
    .line 67
    const/4 v2, 0x1

    .line 68
    invoke-direct {v1, v2, p0}, Lcom/apple/mediaservices/amskit/ageassurance/a;-><init>(ILoi/a;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v1}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 72
    .line 73
    .line 74
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0
.end method
