.class public final Luj/r;
.super Luj/t;
.source "MusicApp"


# instance fields
.field public final d:Luj/W;


# direct methods
.method public constructor <init>(LBi/m;Luj/W;)V
    .locals 2

    .line 1
    const-string v0, "attributes"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LBi/m;->o()Luj/H;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1}, LBi/m;->p()Luj/H;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string v1, "getNullableAnyType(...)"

    .line 15
    .line 16
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0, v0, p1}, Luj/t;-><init>(Luj/H;Luj/H;)V

    .line 20
    .line 21
    .line 22
    iput-object p2, p0, Luj/r;->d:Luj/W;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final I0()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final J0(Lvj/g;)Luj/z;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final L0(Z)Luj/o0;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final M0(Lvj/g;)Luj/o0;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final N0(Luj/W;)Luj/o0;
    .locals 1

    .line 1
    const-string v0, "newAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Luj/r;

    .line 7
    .line 8
    iget-object p0, p0, Luj/t;->c:Luj/H;

    .line 9
    .line 10
    invoke-static {p0}, LD1/c;->m(Luj/z;)LBi/m;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-direct {v0, p0, p1}, Luj/r;-><init>(LBi/m;Luj/W;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final O0()Luj/H;
    .locals 0

    .line 1
    iget-object p0, p0, Luj/t;->c:Luj/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final P0(Lfj/q;Lfj/q;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "dynamic"

    .line 2
    .line 3
    return-object p0
.end method

.method public final U()Luj/W;
    .locals 0

    .line 1
    iget-object p0, p0, Luj/r;->d:Luj/W;

    .line 2
    .line 3
    return-object p0
.end method
