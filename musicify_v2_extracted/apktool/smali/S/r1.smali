.class public final LS/r1;
.super Lo1/Y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lo1/Y<",
        "LS/s1;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "LS/r1;",
        "Lo1/Y;",
        "LS/s1;",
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
.field public final a:LO0/e$b;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    sget-object v0, LO0/c$a;->k:LO0/e$b;

    .line 2
    .line 3
    invoke-direct {p0}, Lo1/Y;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, LS/r1;->a:LO0/e$b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()LO0/i$c;
    .locals 1

    .line 1
    new-instance v0, LS/s1;

    .line 2
    .line 3
    invoke-direct {v0}, LO0/i$c;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LS/r1;->a:LO0/e$b;

    .line 7
    .line 8
    iput-object p0, v0, LS/s1;->L:LO0/e$b;

    .line 9
    .line 10
    return-object v0
.end method

.method public final c(LO0/i$c;)V
    .locals 0

    .line 1
    check-cast p1, LS/s1;

    .line 2
    .line 3
    iget-object p0, p0, LS/r1;->a:LO0/e$b;

    .line 4
    .line 5
    iput-object p0, p1, LS/s1;->L:LO0/e$b;

    .line 6
    .line 7
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p1, LS/r1;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    check-cast p1, LS/r1;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_1
    const/4 p1, 0x0

    .line 13
    :goto_0
    if-nez p1, :cond_2

    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_2
    iget-object p0, p0, LS/r1;->a:LO0/e$b;

    .line 18
    .line 19
    iget-object p1, p1, LS/r1;->a:LO0/e$b;

    .line 20
    .line 21
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, LS/r1;->a:LO0/e$b;

    .line 2
    .line 3
    iget p0, p0, LO0/e$b;->a:F

    .line 4
    .line 5
    invoke-static {p0}, Ljava/lang/Float;->hashCode(F)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method
