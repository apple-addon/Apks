.class public final LL3/w$f;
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
    name = "f"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LL3/w<",
        "[I>;"
    }
.end annotation


# static fields
.field public static final h:LL3/w$f;

.field private static final serialVersionUID:J = 0x1L


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LL3/w$f;

    .line 2
    .line 3
    invoke-direct {v0}, LL3/w$f;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LL3/w$f;->h:LL3/w$f;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const-class v0, [I

    invoke-direct {p0, v0}, LL3/w;-><init>(Ljava/lang/Class;)V

    return-void
.end method

.method public constructor <init>(LL3/w$f;LJ3/s;Ljava/lang/Boolean;)V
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
    invoke-virtual {p0, p1, p2}, LL3/w$f;->x0(Lcom/fasterxml/jackson/core/l;LG3/g;)[I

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
    check-cast p1, [I

    .line 2
    .line 3
    check-cast p2, [I

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LL3/w$f;->v0([I[I)[I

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
    invoke-virtual {p0}, LL3/w$f;->w0()[I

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
    invoke-virtual {p0, p1, p2}, LL3/w$f;->y0(Lcom/fasterxml/jackson/core/l;LG3/g;)[I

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
    new-instance v0, LL3/w$f;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, LL3/w$f;-><init>(LL3/w$f;LJ3/s;Ljava/lang/Boolean;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public v0([I[I)[I
    .locals 3

    .line 1
    array-length v0, p1

    .line 2
    array-length v1, p2

    .line 3
    add-int v2, v0, v1

    .line 4
    .line 5
    invoke-static {p1, v2}, Ljava/util/Arrays;->copyOf([II)[I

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

.method public w0()[I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    return-object v0
.end method

.method public x0(Lcom/fasterxml/jackson/core/l;LG3/g;)[I
    .locals 6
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
    check-cast p1, [I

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
    invoke-virtual {v0}, La4/c;->g()La4/c$f;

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
    check-cast v1, [I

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
    if-eq v4, v5, :cond_5

    .line 37
    .line 38
    sget-object v5, Lcom/fasterxml/jackson/core/p;->r:Lcom/fasterxml/jackson/core/p;

    .line 39
    .line 40
    if-ne v4, v5, :cond_1

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->P1()I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    goto :goto_1

    .line 47
    :catch_0
    move-exception p1

    .line 48
    goto :goto_2

    .line 49
    :cond_1
    sget-object v5, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 50
    .line 51
    if-ne v4, v5, :cond_3

    .line 52
    .line 53
    iget-object v4, p0, LL3/w;->g:LJ3/s;

    .line 54
    .line 55
    if-eqz v4, :cond_2

    .line 56
    .line 57
    invoke-interface {v4, p2}, LJ3/s;->getNullValue(LG3/g;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    invoke-virtual {p0, p2}, LL3/A;->R(LG3/g;)V

    .line 62
    .line 63
    .line 64
    const/4 v4, 0x0

    .line 65
    goto :goto_1

    .line 66
    :cond_3
    invoke-virtual {p0, p1, p2}, LL3/A;->I(Lcom/fasterxml/jackson/core/l;LG3/g;)I

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    :goto_1
    array-length v5, v1

    .line 71
    if-lt v3, v5, :cond_4

    .line 72
    .line 73
    invoke-virtual {v0, v1, v3}, La4/v;->c(Ljava/lang/Object;I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    check-cast v5, [I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 78
    .line 79
    move-object v1, v5

    .line 80
    const/4 v3, 0x0

    .line 81
    :cond_4
    add-int/lit8 v5, v3, 0x1

    .line 82
    .line 83
    :try_start_1
    aput v4, v1, v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 84
    .line 85
    move v3, v5

    .line 86
    goto :goto_0

    .line 87
    :catch_1
    move-exception p1

    .line 88
    move v3, v5

    .line 89
    goto :goto_2

    .line 90
    :cond_5
    invoke-virtual {v0, v1, v3}, La4/v;->e(Ljava/lang/Object;I)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    check-cast p1, [I

    .line 95
    .line 96
    return-object p1

    .line 97
    :goto_2
    invoke-virtual {v0}, La4/v;->d()I

    .line 98
    .line 99
    .line 100
    move-result p2

    .line 101
    add-int/2addr p2, v3

    .line 102
    invoke-static {p1, v1, p2}, LG3/l;->x(Ljava/lang/Throwable;Ljava/lang/Object;I)LG3/l;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    throw p1
.end method

.method public y0(Lcom/fasterxml/jackson/core/l;LG3/g;)[I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LL3/A;->I(Lcom/fasterxml/jackson/core/l;LG3/g;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    filled-new-array {p1}, [I

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
