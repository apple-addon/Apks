.class public final Luj/v;
.super Luj/t;
.source "MusicApp"

# interfaces
.implements Luj/n0;


# instance fields
.field public final d:Luj/t;

.field public final e:Luj/z;


# direct methods
.method public constructor <init>(Luj/t;Luj/z;)V
    .locals 2

    .line 1
    const-string v0, "origin"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "enhancement"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p1, Luj/t;->b:Luj/H;

    .line 12
    .line 13
    iget-object v1, p1, Luj/t;->c:Luj/H;

    .line 14
    .line 15
    invoke-direct {p0, v0, v1}, Luj/t;-><init>(Luj/H;Luj/H;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Luj/v;->d:Luj/t;

    .line 19
    .line 20
    iput-object p2, p0, Luj/v;->e:Luj/z;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final J0(Lvj/g;)Luj/z;
    .locals 2

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Luj/v;

    .line 7
    .line 8
    iget-object v1, p0, Luj/v;->d:Luj/t;

    .line 9
    .line 10
    invoke-virtual {p1, v1}, Lvj/g;->h(Lxj/f;)Luj/z;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Luj/t;

    .line 15
    .line 16
    iget-object p0, p0, Luj/v;->e:Luj/z;

    .line 17
    .line 18
    invoke-virtual {p1, p0}, Lvj/g;->h(Lxj/f;)Luj/z;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-direct {v0, v1, p0}, Luj/v;-><init>(Luj/t;Luj/z;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public final L0(Z)Luj/o0;
    .locals 1

    .line 1
    iget-object v0, p0, Luj/v;->d:Luj/t;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Luj/o0;->L0(Z)Luj/o0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Luj/v;->e:Luj/z;

    .line 8
    .line 9
    invoke-virtual {p0}, Luj/z;->K0()Luj/o0;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0, p1}, Luj/o0;->L0(Z)Luj/o0;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {v0, p0}, LP0/o;->p(Luj/o0;Luj/z;)Luj/o0;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public final M0(Lvj/g;)Luj/o0;
    .locals 2

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Luj/v;

    .line 7
    .line 8
    iget-object v1, p0, Luj/v;->d:Luj/t;

    .line 9
    .line 10
    invoke-virtual {p1, v1}, Lvj/g;->h(Lxj/f;)Luj/z;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Luj/t;

    .line 15
    .line 16
    iget-object p0, p0, Luj/v;->e:Luj/z;

    .line 17
    .line 18
    invoke-virtual {p1, p0}, Lvj/g;->h(Lxj/f;)Luj/z;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-direct {v0, v1, p0}, Luj/v;-><init>(Luj/t;Luj/z;)V

    .line 23
    .line 24
    .line 25
    return-object v0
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
    iget-object v0, p0, Luj/v;->d:Luj/t;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Luj/o0;->N0(Luj/W;)Luj/o0;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p0, p0, Luj/v;->e:Luj/z;

    .line 13
    .line 14
    invoke-static {p1, p0}, LP0/o;->p(Luj/o0;Luj/z;)Luj/o0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public final O0()Luj/H;
    .locals 0

    .line 1
    iget-object p0, p0, Luj/v;->d:Luj/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Luj/t;->O0()Luj/H;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final P0(Lfj/q;Lfj/q;)Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p2, Lfj/q;->d:Lfj/w;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v1, Lfj/w;->Y:[Lvi/l;

    .line 7
    .line 8
    const/16 v2, 0xb

    .line 9
    .line 10
    aget-object v1, v1, v2

    .line 11
    .line 12
    iget-object v2, v0, Lfj/w;->m:Lfj/v;

    .line 13
    .line 14
    invoke-virtual {v2, v0, v1}, Lri/a;->c(Ljava/lang/Object;Lvi/l;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/Boolean;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget-object p0, p0, Luj/v;->e:Luj/z;

    .line 27
    .line 28
    invoke-virtual {p1, p0}, Lfj/q;->Y(Luj/z;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_0
    iget-object p0, p0, Luj/v;->d:Luj/t;

    .line 34
    .line 35
    invoke-virtual {p0, p1, p2}, Luj/t;->P0(Lfj/q;Lfj/q;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method

.method public final getOrigin()Luj/o0;
    .locals 0

    .line 1
    iget-object p0, p0, Luj/v;->d:Luj/t;

    .line 2
    .line 3
    return-object p0
.end method

.method public final t()Luj/z;
    .locals 0

    .line 1
    iget-object p0, p0, Luj/v;->e:Luj/z;

    .line 2
    .line 3
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "[@EnhancedForWarnings("

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Luj/v;->e:Luj/z;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ")] "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Luj/v;->d:Luj/t;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method
