.class public final synthetic LCk/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Loi/l;

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:LNj/G;

.field public final synthetic d:LQ/k;

.field public final synthetic e:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Loi/l;Lz0/t0;LNj/G;LQ/k;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LCk/f;->a:Loi/l;

    .line 5
    .line 6
    iput-object p2, p0, LCk/f;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, LCk/f;->c:LNj/G;

    .line 9
    .line 10
    iput-object p4, p0, LCk/f;->d:LQ/k;

    .line 11
    .line 12
    iput-object p5, p0, LCk/f;->e:Lz0/t0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, LU0/c;

    .line 2
    .line 3
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    iget-object v1, p0, LCk/f;->b:Lz0/t0;

    .line 6
    .line 7
    invoke-interface {v1, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    new-instance v0, LQ/b;

    .line 11
    .line 12
    invoke-direct {v0}, LQ/b;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v1, LCk/i$a;

    .line 16
    .line 17
    iget-object v2, p0, LCk/f;->d:LQ/k;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-direct {v1, v2, v0, v3}, LCk/i$a;-><init>(LQ/k;LQ/b;Lkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    const/4 v2, 0x3

    .line 24
    iget-object v4, p0, LCk/f;->c:LNj/G;

    .line 25
    .line 26
    invoke-static {v4, v3, v3, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, LCk/f;->e:Lz0/t0;

    .line 30
    .line 31
    invoke-interface {v1, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, LCk/f;->a:Loi/l;

    .line 35
    .line 36
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0
.end method
