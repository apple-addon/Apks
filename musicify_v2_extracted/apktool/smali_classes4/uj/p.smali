.class public abstract Luj/p;
.super Luj/o;
.source "MusicApp"


# instance fields
.field public final b:Luj/H;


# direct methods
.method public constructor <init>(Luj/H;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Luj/o;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Luj/p;->b:Luj/H;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final O0(Z)Luj/H;
    .locals 1

    .line 1
    invoke-virtual {p0}, Luj/o;->I0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    iget-object v0, p0, Luj/p;->b:Luj/H;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Luj/H;->O0(Z)Luj/H;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0}, Luj/o;->U()Luj/W;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p1, p0}, Luj/H;->P0(Luj/W;)Luj/H;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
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
    invoke-virtual {p0}, Luj/o;->U()Luj/W;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eq p1, v0, :cond_0

    .line 11
    .line 12
    new-instance v0, Luj/J;

    .line 13
    .line 14
    invoke-direct {v0, p0, p1}, Luj/J;-><init>(Luj/H;Luj/W;)V

    .line 15
    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_0
    return-object p0
.end method

.method public final Q0()Luj/H;
    .locals 0

    .line 1
    iget-object p0, p0, Luj/p;->b:Luj/H;

    .line 2
    .line 3
    return-object p0
.end method
