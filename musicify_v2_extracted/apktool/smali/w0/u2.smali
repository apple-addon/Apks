.class public final synthetic Lw0/u2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lw0/n4;

.field public final synthetic b:LNj/G;

.field public final synthetic c:Loi/a;


# direct methods
.method public synthetic constructor <init>(LNj/G;Lw0/n4;Loi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lw0/u2;->a:Lw0/n4;

    .line 5
    .line 6
    iput-object p1, p0, Lw0/u2;->b:LNj/G;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/u2;->c:Loi/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lw0/u2;->a:Lw0/n4;

    .line 2
    .line 3
    iget-object v1, v0, Lw0/n4;->d:Lx0/v;

    .line 4
    .line 5
    iget-object v1, v1, Lx0/v;->d:Loi/l;

    .line 6
    .line 7
    sget-object v2, Lw0/o4;->Hidden:Lw0/o4;

    .line 8
    .line 9
    invoke-interface {v1, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    new-instance v1, Lw0/D2;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-direct {v1, v0, v2}, Lw0/D2;-><init>(Lw0/n4;Lkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    const/4 v3, 0x3

    .line 28
    iget-object v4, p0, Lw0/u2;->b:LNj/G;

    .line 29
    .line 30
    invoke-static {v4, v2, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    new-instance v2, Lcom/apple/android/music/settings2/fragment/z;

    .line 35
    .line 36
    iget-object p0, p0, Lw0/u2;->c:Loi/a;

    .line 37
    .line 38
    const/4 v3, 0x2

    .line 39
    invoke-direct {v2, v0, v3, p0}, Lcom/apple/android/music/settings2/fragment/z;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v2}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 43
    .line 44
    .line 45
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0
.end method
