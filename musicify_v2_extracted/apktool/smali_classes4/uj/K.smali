.class public final Luj/K;
.super Luj/o;
.source "MusicApp"

# interfaces
.implements Luj/n0;


# instance fields
.field public final b:Luj/H;

.field public final c:Luj/z;


# direct methods
.method public constructor <init>(Luj/H;Luj/z;)V
    .locals 1

    .line 1
    const-string v0, "delegate"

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
    invoke-direct {p0}, Luj/o;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Luj/K;->b:Luj/H;

    .line 15
    .line 16
    iput-object p2, p0, Luj/K;->c:Luj/z;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final bridge synthetic J0(Lvj/g;)Luj/z;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Luj/K;->T0(Lvj/g;)Luj/K;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final bridge synthetic M0(Lvj/g;)Luj/o0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Luj/K;->T0(Lvj/g;)Luj/K;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final O0(Z)Luj/H;
    .locals 1

    .line 1
    iget-object v0, p0, Luj/K;->b:Luj/H;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Luj/H;->O0(Z)Luj/H;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Luj/K;->c:Luj/z;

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
    const-string p1, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType"

    .line 22
    .line 23
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    check-cast p0, Luj/H;

    .line 27
    .line 28
    return-object p0
.end method

.method public final P0(Luj/W;)Luj/H;
    .locals 1

    .line 1
    const-string v0, "newAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Luj/K;->b:Luj/H;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Luj/H;->P0(Luj/W;)Luj/H;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p0, p0, Luj/K;->c:Luj/z;

    .line 13
    .line 14
    invoke-static {p1, p0}, LP0/o;->p(Luj/o0;Luj/z;)Luj/o0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string p1, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType"

    .line 19
    .line 20
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    check-cast p0, Luj/H;

    .line 24
    .line 25
    return-object p0
.end method

.method public final Q0()Luj/H;
    .locals 0

    .line 1
    iget-object p0, p0, Luj/K;->b:Luj/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final bridge synthetic R0(Lvj/g;)Luj/H;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Luj/K;->T0(Lvj/g;)Luj/K;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final S0(Luj/H;)Luj/o;
    .locals 1

    .line 1
    new-instance v0, Luj/K;

    .line 2
    .line 3
    iget-object p0, p0, Luj/K;->c:Luj/z;

    .line 4
    .line 5
    invoke-direct {v0, p1, p0}, Luj/K;-><init>(Luj/H;Luj/z;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final T0(Lvj/g;)Luj/K;
    .locals 2

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Luj/K;

    .line 7
    .line 8
    iget-object v1, p0, Luj/K;->b:Luj/H;

    .line 9
    .line 10
    invoke-virtual {p1, v1}, Lvj/g;->h(Lxj/f;)Luj/z;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Luj/H;

    .line 15
    .line 16
    iget-object p0, p0, Luj/K;->c:Luj/z;

    .line 17
    .line 18
    invoke-virtual {p1, p0}, Lvj/g;->h(Lxj/f;)Luj/z;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-direct {v0, v1, p0}, Luj/K;-><init>(Luj/H;Luj/z;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public final getOrigin()Luj/o0;
    .locals 0

    .line 1
    iget-object p0, p0, Luj/K;->b:Luj/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final t()Luj/z;
    .locals 0

    .line 1
    iget-object p0, p0, Luj/K;->c:Luj/z;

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
    iget-object v1, p0, Luj/K;->c:Luj/z;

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
    iget-object p0, p0, Luj/K;->b:Luj/H;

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
