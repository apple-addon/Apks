.class public final Luj/a;
.super Luj/o;
.source "MusicApp"


# instance fields
.field public final b:Luj/H;

.field public final c:Luj/H;


# direct methods
.method public constructor <init>(Luj/H;Luj/H;)V
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "abbreviation"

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
    iput-object p1, p0, Luj/a;->b:Luj/H;

    .line 15
    .line 16
    iput-object p2, p0, Luj/a;->c:Luj/H;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final bridge synthetic J0(Lvj/g;)Luj/z;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Luj/a;->U0(Lvj/g;)Luj/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final bridge synthetic L0(Z)Luj/o0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Luj/a;->T0(Z)Luj/a;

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
    invoke-virtual {p0, p1}, Luj/a;->U0(Lvj/g;)Luj/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final bridge synthetic O0(Z)Luj/H;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Luj/a;->T0(Z)Luj/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final P0(Luj/W;)Luj/H;
    .locals 2

    .line 1
    const-string v0, "newAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Luj/a;

    .line 7
    .line 8
    iget-object v1, p0, Luj/a;->b:Luj/H;

    .line 9
    .line 10
    invoke-virtual {v1, p1}, Luj/H;->P0(Luj/W;)Luj/H;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object p0, p0, Luj/a;->c:Luj/H;

    .line 15
    .line 16
    invoke-direct {v0, p1, p0}, Luj/a;-><init>(Luj/H;Luj/H;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public final Q0()Luj/H;
    .locals 0

    .line 1
    iget-object p0, p0, Luj/a;->b:Luj/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final bridge synthetic R0(Lvj/g;)Luj/H;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Luj/a;->U0(Lvj/g;)Luj/a;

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
    new-instance v0, Luj/a;

    .line 2
    .line 3
    iget-object p0, p0, Luj/a;->c:Luj/H;

    .line 4
    .line 5
    invoke-direct {v0, p1, p0}, Luj/a;-><init>(Luj/H;Luj/H;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final T0(Z)Luj/a;
    .locals 2

    .line 1
    new-instance v0, Luj/a;

    .line 2
    .line 3
    iget-object v1, p0, Luj/a;->b:Luj/H;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, Luj/H;->O0(Z)Luj/H;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object p0, p0, Luj/a;->c:Luj/H;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Luj/H;->O0(Z)Luj/H;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-direct {v0, v1, p0}, Luj/a;-><init>(Luj/H;Luj/H;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public final U0(Lvj/g;)Luj/a;
    .locals 2

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Luj/a;

    .line 7
    .line 8
    iget-object v1, p0, Luj/a;->b:Luj/H;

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
    iget-object p0, p0, Luj/a;->c:Luj/H;

    .line 17
    .line 18
    invoke-virtual {p1, p0}, Lvj/g;->h(Lxj/f;)Luj/z;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Luj/H;

    .line 23
    .line 24
    invoke-direct {v0, v1, p0}, Luj/a;-><init>(Luj/H;Luj/H;)V

    .line 25
    .line 26
    .line 27
    return-object v0
.end method
