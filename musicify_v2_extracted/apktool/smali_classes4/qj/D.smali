.class public final Lqj/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:Lqj/E;

.field public final b:LYi/m;

.field public final c:Lsj/u;


# direct methods
.method public constructor <init>(Lqj/E;LYi/m;Lsj/u;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lqj/D;->a:Lqj/E;

    .line 5
    .line 6
    iput-object p2, p0, Lqj/D;->b:LYi/m;

    .line 7
    .line 8
    iput-object p3, p0, Lqj/D;->c:Lsj/u;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lqj/D;->a:Lqj/E;

    .line 2
    .line 3
    iget-object v1, v0, Lqj/E;->a:Lqj/n;

    .line 4
    .line 5
    iget-object v1, v1, Lqj/n;->c:LEi/k;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lqj/E;->a(LEi/k;)Lqj/H;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, v0, Lqj/E;->a:Lqj/n;

    .line 15
    .line 16
    iget-object v0, v0, Lqj/n;->a:Lqj/l;

    .line 17
    .line 18
    iget-object v0, v0, Lqj/l;->e:Lqj/d;

    .line 19
    .line 20
    iget-object v2, p0, Lqj/D;->c:Lsj/u;

    .line 21
    .line 22
    invoke-virtual {v2}, LHi/T;->getReturnType()Luj/z;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-string v3, "getReturnType(...)"

    .line 27
    .line 28
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object p0, p0, Lqj/D;->b:LYi/m;

    .line 32
    .line 33
    invoke-interface {v0, v1, p0, v2}, Lqj/d;->e(Lqj/H;LYi/m;Luj/z;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Lij/g;

    .line 38
    .line 39
    return-object p0
.end method
