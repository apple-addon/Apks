.class public final synthetic LCk/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Loi/a;

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:LNj/G;

.field public final synthetic d:LQ/k;

.field public final synthetic e:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(LNj/G;LQ/k;Loi/a;Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LCk/h;->a:Loi/a;

    .line 5
    .line 6
    iput-object p4, p0, LCk/h;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p1, p0, LCk/h;->c:LNj/G;

    .line 9
    .line 10
    iput-object p2, p0, LCk/h;->d:LQ/k;

    .line 11
    .line 12
    iput-object p5, p0, LCk/h;->e:Lz0/t0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LCk/h;->b:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LQ/b;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v1, LCk/i$c;

    .line 12
    .line 13
    iget-object v2, p0, LCk/h;->d:LQ/k;

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-direct {v1, v2, v0, v3}, LCk/i$c;-><init>(LQ/k;LQ/b;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x3

    .line 20
    iget-object v2, p0, LCk/h;->c:LNj/G;

    .line 21
    .line 22
    invoke-static {v2, v3, v3, v1, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, LCk/h;->e:Lz0/t0;

    .line 26
    .line 27
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Ljava/lang/Boolean;

    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    iget-object p0, p0, LCk/h;->a:Loi/a;

    .line 40
    .line 41
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    :cond_1
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 45
    .line 46
    invoke-interface {v0, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    .line 51
    return-object p0
.end method
