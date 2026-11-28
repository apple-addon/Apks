.class public Ly3/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ly3/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ly3/d;

    .line 2
    .line 3
    invoke-direct {v0}, Ly3/d;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ly3/d;->a:Ly3/d;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public b()V
    .locals 0

    .line 1
    return-void
.end method

.method public c()V
    .locals 0

    .line 1
    return-void
.end method

.method public d()Ly3/d;
    .locals 0

    .line 1
    return-object p0
.end method

.method public e()Ly3/d;
    .locals 0

    .line 1
    return-object p0
.end method

.method public f()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Ly3/d;->a()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public g(Z)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly3/d;->a()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public h(I)Ly3/d;
    .locals 0

    .line 1
    return-object p0
.end method

.method public i(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly3/d;->a()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public j()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Ly3/d;->a()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public k(D)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly3/d;->a()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public l(F)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly3/d;->a()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public m(I)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly3/d;->a()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public n(J)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly3/d;->a()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public o(Ljava/math/BigDecimal;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly3/d;->a()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public p(Ljava/math/BigInteger;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly3/d;->a()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public q(Ljava/lang/String;)Ly3/d;
    .locals 0

    .line 1
    return-object p0
.end method

.method public r()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Ly3/d;->a()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public s(I)Ly3/d;
    .locals 0

    .line 1
    return-object p0
.end method

.method public t(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly3/d;->a()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Ly3/d;->a:Ly3/d;

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    const-string v0, "TokenFilter.INCLUDE_ALL"

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public u(Lcom/fasterxml/jackson/core/l;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ly3/d;->a()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method
