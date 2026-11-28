.class final LS/i1;
.super Lo1/Y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lo1/Y<",
        "LS/j1;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "LS/i1;",
        "Lo1/Y;",
        "LS/j1;",
        "foundation-layout"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final a:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LS/w1;",
            "LS/t1;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/l;Lp1/G0$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lo1/Y;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS/i1;->a:Loi/l;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()LO0/i$c;
    .locals 2

    .line 1
    new-instance v0, LS/j1;

    .line 2
    .line 3
    sget-object v1, LS/x1;->a:LS/L;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LS/l0;-><init>(LS/t1;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LS/i1;->a:Loi/l;

    .line 9
    .line 10
    iput-object p0, v0, LS/j1;->T:Loi/l;

    .line 11
    .line 12
    return-object v0
.end method

.method public final c(LO0/i$c;)V
    .locals 1

    .line 1
    check-cast p1, LS/j1;

    .line 2
    .line 3
    iget-object v0, p1, LS/j1;->T:Loi/l;

    .line 4
    .line 5
    iget-object p0, p0, LS/i1;->a:Loi/l;

    .line 6
    .line 7
    if-eq v0, p0, :cond_0

    .line 8
    .line 9
    iput-object p0, p1, LS/j1;->T:Loi/l;

    .line 10
    .line 11
    iget-object v0, p1, LS/j1;->U:LS/w1;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, LS/t1;

    .line 20
    .line 21
    iget-object v0, p1, LS/l0;->Q:LS/t1;

    .line 22
    .line 23
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    iput-object p0, p1, LS/l0;->Q:LS/t1;

    .line 30
    .line 31
    invoke-virtual {p1}, LS/l0;->s2()V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, LS/i1;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, LS/i1;

    .line 12
    .line 13
    iget-object p1, p1, LS/i1;->a:Loi/l;

    .line 14
    .line 15
    iget-object p0, p0, LS/i1;->a:Loi/l;

    .line 16
    .line 17
    if-ne p0, p1, :cond_2

    .line 18
    .line 19
    return v0

    .line 20
    :cond_2
    return v2
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, LS/i1;->a:Loi/l;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
