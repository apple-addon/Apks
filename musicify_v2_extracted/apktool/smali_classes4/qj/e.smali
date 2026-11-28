.class public final Lqj/e;
.super Lqj/a;
.source "MusicApp"

# interfaces
.implements Lqj/d;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lqj/a<",
        "LFi/b;",
        ">;",
        "Lqj/d<",
        "LFi/b;",
        "Lij/g<",
        "*>;>;"
    }
.end annotation


# instance fields
.field public final b:Lqj/f;


# direct methods
.method public constructor <init>(LEi/D;LEi/H;Lrj/a;)V
    .locals 1

    .line 1
    const-string v0, "module"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "protocol"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p3}, Lqj/a;-><init>(Lrj/a;)V

    .line 12
    .line 13
    .line 14
    new-instance p3, Lqj/f;

    .line 15
    .line 16
    invoke-direct {p3, p1, p2}, Lqj/f;-><init>(LEi/D;LEi/H;)V

    .line 17
    .line 18
    .line 19
    iput-object p3, p0, Lqj/e;->b:Lqj/f;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final e(Lqj/H;LYi/m;Luj/z;)Ljava/lang/Object;
    .locals 0

    .line 1
    const-string p0, "proto"

    .line 2
    .line 3
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return-object p0
.end method

.method public final g(Lqj/H;LYi/m;Luj/z;)Ljava/lang/Object;
    .locals 1

    .line 1
    const-string v0, "proto"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lqj/a;->a:Lrj/a;

    .line 7
    .line 8
    iget-object v0, v0, Lpj/a;->i:Lej/h$f;

    .line 9
    .line 10
    invoke-static {p2, v0}, Laj/e;->a(Lej/h$d;Lej/h$f;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    check-cast p2, LYi/a$b$c;

    .line 15
    .line 16
    if-nez p2, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    return-object p0

    .line 20
    :cond_0
    iget-object p0, p0, Lqj/e;->b:Lqj/f;

    .line 21
    .line 22
    iget-object p1, p1, Lqj/H;->a:Laj/c;

    .line 23
    .line 24
    invoke-virtual {p0, p3, p2, p1}, Lqj/f;->c(Luj/z;LYi/a$b$c;Laj/c;)Lij/g;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public final l(LYi/a;Laj/c;)LFi/c;
    .locals 1

    .line 1
    const-string v0, "proto"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "nameResolver"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lqj/e;->b:Lqj/f;

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2}, Lqj/f;->a(LYi/a;Laj/c;)LFi/c;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
