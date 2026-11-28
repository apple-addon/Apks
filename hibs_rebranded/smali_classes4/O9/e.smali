.class public LO9/e;
.super LO9/o;
.source "SourceFile"

# interfaces
.implements LN9/b;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LO9/o;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1}, LO9/o;-><init>(Ljava/util/Map;)V

    return-void
.end method


# virtual methods
.method public final E(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-class v0, Ljava/util/Date;

    .line 2
    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    instance-of v0, p1, Ljava/lang/Long;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Ljava/util/Date;

    .line 10
    .line 11
    check-cast p1, Ljava/lang/Long;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 14
    .line 15
    .line 16
    move-result-wide v1

    .line 17
    invoke-direct {v0, v1, v2}, Ljava/util/Date;-><init>(J)V

    .line 18
    .line 19
    .line 20
    move-object p1, v0

    .line 21
    :cond_0
    nop

    .line 22
    instance-of v0, p1, Ljava/lang/Integer;

    .line 23
    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    move-object v0, p1

    .line 27
    check-cast v0, Ljava/lang/Integer;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const-class v1, Ljava/lang/Long;

    .line 34
    .line 35
    if-ne p2, v1, :cond_1

    .line 36
    .line 37
    int-to-long v0, v0

    .line 38
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const-class v1, Ljava/lang/Short;

    .line 44
    .line 45
    if-ne p2, v1, :cond_2

    .line 46
    .line 47
    const/16 v1, -0x8000

    .line 48
    .line 49
    if-gt v1, v0, :cond_2

    .line 50
    .line 51
    const/16 v1, 0x7fff

    .line 52
    .line 53
    if-gt v0, v1, :cond_2

    .line 54
    .line 55
    int-to-short p1, v0

    .line 56
    invoke-static {p1}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    const-class v1, Ljava/lang/Byte;

    .line 62
    .line 63
    if-ne p2, v1, :cond_3

    .line 64
    .line 65
    const/16 v1, -0x80

    .line 66
    .line 67
    if-gt v1, v0, :cond_3

    .line 68
    .line 69
    const/16 v1, 0x7f

    .line 70
    .line 71
    if-gt v0, v1, :cond_3

    .line 72
    .line 73
    int-to-byte p1, v0

    .line 74
    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    :cond_3
    :goto_0
    invoke-virtual {p2, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_4

    .line 83
    .line 84
    invoke-virtual {p2, p1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    return-object p1

    .line 89
    :cond_4
    new-instance v0, LN9/y;

    .line 90
    .line 91
    new-instance v1, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 94
    .line 95
    .line 96
    const-string v2, "Expected value to be of type: "

    .line 97
    .line 98
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    const-string p2, ", but was "

    .line 105
    .line 106
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-direct {v0, p1}, LN9/y;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    throw v0
.end method

.method public W1(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LO9/o;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    const-string v1, "exp"

    .line 10
    .line 11
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    const-string v1, "iat"

    .line 18
    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    const-string v1, "nbf"

    .line 26
    .line 27
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    :cond_1
    invoke-virtual {p0, p1}, LO9/o;->x(Ljava/lang/String;)Ljava/util/Date;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    :cond_2
    invoke-virtual {p0, v0, p2}, LO9/e;->E(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1
.end method

.method public c(Ljava/lang/String;)LN9/b;
    .locals 1

    .line 2
    const-string v0, "iss"

    invoke-virtual {p0, v0, p1}, LO9/o;->B(Ljava/lang/String;Ljava/lang/Object;)V

    return-object p0
.end method

.method public bridge synthetic c(Ljava/lang/String;)LN9/c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO9/e;->c(Ljava/lang/String;)LN9/b;

    move-result-object p1

    return-object p1
.end method

.method public d0()Ljava/util/Date;
    .locals 2

    .line 1
    const-string v0, "iat"

    .line 2
    .line 3
    const-class v1, Ljava/util/Date;

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, LO9/e;->W1(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/util/Date;

    .line 10
    .line 11
    return-object v0
.end method

.method public e(Ljava/util/Date;)LN9/b;
    .locals 1

    .line 2
    const-string v0, "exp"

    invoke-virtual {p0, v0, p1}, LO9/o;->A(Ljava/lang/String;Ljava/util/Date;)V

    return-object p0
.end method

.method public bridge synthetic e(Ljava/util/Date;)LN9/c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO9/e;->e(Ljava/util/Date;)LN9/b;

    move-result-object p1

    return-object p1
.end method

.method public f(Ljava/util/Date;)LN9/b;
    .locals 1

    .line 2
    const-string v0, "iat"

    invoke-virtual {p0, v0, p1}, LO9/o;->A(Ljava/lang/String;Ljava/util/Date;)V

    return-object p0
.end method

.method public bridge synthetic f(Ljava/util/Date;)LN9/c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO9/e;->f(Ljava/util/Date;)LN9/b;

    move-result-object p1

    return-object p1
.end method

.method public g(Ljava/lang/String;)LN9/b;
    .locals 1

    .line 2
    const-string v0, "jti"

    invoke-virtual {p0, v0, p1}, LO9/o;->B(Ljava/lang/String;Ljava/lang/Object;)V

    return-object p0
.end method

.method public bridge synthetic g(Ljava/lang/String;)LN9/c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO9/e;->g(Ljava/lang/String;)LN9/b;

    move-result-object p1

    return-object p1
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "jti"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LO9/o;->y(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getIssuer()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "iss"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LO9/o;->y(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getNotBefore()Ljava/util/Date;
    .locals 2

    .line 1
    const-string v0, "nbf"

    .line 2
    .line 3
    const-class v1, Ljava/util/Date;

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, LO9/e;->W1(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/util/Date;

    .line 10
    .line 11
    return-object v0
.end method

.method public i(Ljava/util/Date;)LN9/b;
    .locals 1

    .line 2
    const-string v0, "nbf"

    invoke-virtual {p0, v0, p1}, LO9/o;->A(Ljava/lang/String;Ljava/util/Date;)V

    return-object p0
.end method

.method public bridge synthetic i(Ljava/util/Date;)LN9/c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO9/e;->i(Ljava/util/Date;)LN9/b;

    move-result-object p1

    return-object p1
.end method

.method public j()Ljava/util/Date;
    .locals 2

    .line 1
    const-string v0, "exp"

    .line 2
    .line 3
    const-class v1, Ljava/util/Date;

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, LO9/e;->W1(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/util/Date;

    .line 10
    .line 11
    return-object v0
.end method

.method public k(Ljava/lang/String;)LN9/b;
    .locals 1

    .line 2
    const-string v0, "aud"

    invoke-virtual {p0, v0, p1}, LO9/o;->B(Ljava/lang/String;Ljava/lang/Object;)V

    return-object p0
.end method

.method public bridge synthetic k(Ljava/lang/String;)LN9/c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO9/e;->k(Ljava/lang/String;)LN9/b;

    move-result-object p1

    return-object p1
.end method

.method public l1()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "aud"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LO9/o;->y(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public m(Ljava/lang/String;)LN9/b;
    .locals 1

    .line 2
    const-string v0, "sub"

    invoke-virtual {p0, v0, p1}, LO9/o;->B(Ljava/lang/String;Ljava/lang/Object;)V

    return-object p0
.end method

.method public bridge synthetic m(Ljava/lang/String;)LN9/c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO9/e;->m(Ljava/lang/String;)LN9/b;

    move-result-object p1

    return-object p1
.end method

.method public p()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "sub"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LO9/o;->y(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
