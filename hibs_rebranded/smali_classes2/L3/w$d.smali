.class public final LL3/w$d;
.super LL3/w;
.source "SourceFile"


# annotations
.annotation runtime LH3/a;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = LL3/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LL3/w<",
        "[D>;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const-class v0, [D

    invoke-direct {p0, v0}, LL3/w;-><init>(Ljava/lang/Class;)V

    return-void
.end method

.method public constructor <init>(LL3/w$d;LJ3/s;Ljava/lang/Boolean;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3}, LL3/w;-><init>(LL3/w;LJ3/s;Ljava/lang/Boolean;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LL3/w$d;->x0(Lcom/fasterxml/jackson/core/l;LG3/g;)[D

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic m0(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [D

    .line 2
    .line 3
    check-cast p2, [D

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LL3/w$d;->v0([D[D)[D

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public bridge synthetic n0()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LL3/w$d;->w0()[D

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic s0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LL3/w$d;->y0(Lcom/fasterxml/jackson/core/l;LG3/g;)[D

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public u0(LJ3/s;Ljava/lang/Boolean;)LL3/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ3/s;",
            "Ljava/lang/Boolean;",
            ")",
            "LL3/w<",
            "*>;"
        }
    .end annotation

    .line 1
    new-instance v0, LL3/w$d;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, LL3/w$d;-><init>(LL3/w$d;LJ3/s;Ljava/lang/Boolean;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public v0([D[D)[D
    .locals 3

    .line 1
    array-length v0, p1

    .line 2
    array-length v1, p2

    .line 3
    add-int v2, v0, v1

    .line 4
    .line 5
    invoke-static {p1, v2}, Ljava/util/Arrays;->copyOf([DI)[D

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-static {p2, v2, p1, v0, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 11
    .line 12
    .line 13
    return-object p1
.end method

.method public w0()[D
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [D

    .line 3
    .line 4
    return-object v0
.end method

.method public x0(Lcom/fasterxml/jackson/core/l;LG3/g;)[D
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->y3()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, LL3/w;->r0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, [D

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-virtual {p2}, LG3/g;->S()La4/c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, La4/c;->e()La4/c$d;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, La4/v;->f()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, [D

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    const/4 v3, 0x0

    .line 30
    :goto_0
    :try_start_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    sget-object v5, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    .line 35
    .line 36
    if-eq v4, v5, :cond_3

    .line 37
    .line 38
    sget-object v5, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 39
    .line 40
    if-ne v4, v5, :cond_1

    .line 41
    .line 42
    iget-object v4, p0, LL3/w;->g:LJ3/s;

    .line 43
    .line 44
    if-eqz v4, :cond_1

    .line 45
    .line 46
    invoke-interface {v4, p2}, LJ3/s;->getNullValue(LG3/g;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :catch_0
    move-exception p1

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    invoke-virtual {p0, p1, p2}, LL3/A;->E(Lcom/fasterxml/jackson/core/l;LG3/g;)D

    .line 53
    .line 54
    .line 55
    move-result-wide v4

    .line 56
    array-length v6, v1

    .line 57
    if-lt v3, v6, :cond_2

    .line 58
    .line 59
    invoke-virtual {v0, v1, v3}, La4/v;->c(Ljava/lang/Object;I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    check-cast v6, [D
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 64
    .line 65
    move-object v1, v6

    .line 66
    const/4 v3, 0x0

    .line 67
    :cond_2
    add-int/lit8 v6, v3, 0x1

    .line 68
    .line 69
    :try_start_1
    aput-wide v4, v1, v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 70
    .line 71
    move v3, v6

    .line 72
    goto :goto_0

    .line 73
    :catch_1
    move-exception p1

    .line 74
    move v3, v6

    .line 75
    goto :goto_1

    .line 76
    :cond_3
    invoke-virtual {v0, v1, v3}, La4/v;->e(Ljava/lang/Object;I)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    check-cast p1, [D

    .line 81
    .line 82
    return-object p1

    .line 83
    :goto_1
    invoke-virtual {v0}, La4/v;->d()I

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    add-int/2addr p2, v3

    .line 88
    invoke-static {p1, v1, p2}, LG3/l;->x(Ljava/lang/Throwable;Ljava/lang/Object;I)LG3/l;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    throw p1
.end method

.method public y0(Lcom/fasterxml/jackson/core/l;LG3/g;)[D
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LL3/A;->E(Lcom/fasterxml/jackson/core/l;LG3/g;)D

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    const/4 v0, 0x1

    .line 6
    new-array v0, v0, [D

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    aput-wide p1, v0, v1

    .line 10
    .line 11
    return-object v0
.end method
