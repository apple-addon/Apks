.class public final Lhj/d;
.super Luj/g0;
.source "MusicApp"


# instance fields
.field public final b:Luj/g0;


# direct methods
.method public constructor <init>(Luj/g0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Luj/g0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhj/d;->b:Luj/g0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lhj/d;->b:Luj/g0;

    .line 2
    .line 3
    invoke-virtual {p0}, Luj/g0;->a()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final b()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final c(LFi/g;)LFi/g;
    .locals 1

    .line 1
    const-string v0, "annotations"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lhj/d;->b:Luj/g0;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Luj/g0;->c(LFi/g;)LFi/g;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final d(Luj/z;)Luj/d0;
    .locals 2

    .line 1
    iget-object p0, p0, Lhj/d;->b:Luj/g0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Luj/g0;->d(Luj/z;)Luj/d0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p1}, Luj/z;->n0()Luj/Y;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-interface {p1}, Luj/Y;->d()LEi/h;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    instance-of v1, p1, LEi/g0;

    .line 19
    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    move-object v0, p1

    .line 23
    check-cast v0, LEi/g0;

    .line 24
    .line 25
    :cond_0
    invoke-static {p0, v0}, LIj/b;->e(Luj/d0;LEi/g0;)Luj/d0;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :cond_1
    return-object v0
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lhj/d;->b:Luj/g0;

    .line 2
    .line 3
    invoke-virtual {p0}, Luj/g0;->e()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final f(Luj/z;Luj/p0;)Luj/z;
    .locals 1

    .line 1
    const-string v0, "topLevelType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "position"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lhj/d;->b:Luj/g0;

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2}, Luj/g0;->f(Luj/z;Luj/p0;)Luj/z;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
