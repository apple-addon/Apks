.class public final synthetic LCk/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LNj/G;

.field public final synthetic b:Loi/l;

.field public final synthetic c:LCk/t;

.field public final synthetic d:Lz0/t0;

.field public final synthetic e:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(LNj/G;Loi/l;LCk/t;Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LCk/r;->a:LNj/G;

    .line 5
    .line 6
    iput-object p2, p0, LCk/r;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, LCk/r;->c:LCk/t;

    .line 9
    .line 10
    iput-object p4, p0, LCk/r;->d:Lz0/t0;

    .line 11
    .line 12
    iput-object p5, p0, LCk/r;->e:Lz0/t0;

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
    new-instance v0, LCk/s;

    .line 4
    .line 5
    iget-object v1, p0, LCk/r;->d:Lz0/t0;

    .line 6
    .line 7
    iget-object v2, p0, LCk/r;->e:Lz0/t0;

    .line 8
    .line 9
    iget-object v3, p0, LCk/r;->c:LCk/t;

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-direct {v0, v3, v1, v2, v4}, LCk/s;-><init>(LCk/t;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    iget-object v2, p0, LCk/r;->a:LNj/G;

    .line 17
    .line 18
    invoke-static {v2, v4, v4, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, LCk/r;->b:Loi/l;

    .line 22
    .line 23
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method
