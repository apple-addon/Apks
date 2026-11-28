.class public LO9/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LN9/t;


# static fields
.field public static final j:Ljava/lang/String; = "yyyy-MM-dd\'T\'HH:mm:ss\'Z\'"

.field public static final k:I = 0x3e8


# instance fields
.field public b:LG3/u;

.field public c:[B

.field public d:Ljava/security/Key;

.field public e:LN9/B;

.field public f:LN9/f;

.field public g:LN9/b;

.field public h:LN9/d;

.field public i:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LG3/u;

    .line 5
    .line 6
    invoke-direct {v0}, LG3/u;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LO9/l;->b:LG3/u;

    .line 10
    .line 11
    new-instance v0, LP9/c;

    .line 12
    .line 13
    invoke-direct {v0}, LP9/c;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LO9/l;->f:LN9/f;

    .line 17
    .line 18
    new-instance v0, LO9/e;

    .line 19
    .line 20
    invoke-direct {v0}, LO9/e;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LO9/l;->g:LN9/b;

    .line 24
    .line 25
    sget-object v0, LO9/f;->a:LN9/d;

    .line 26
    .line 27
    iput-object v0, p0, LO9/l;->h:LN9/d;

    .line 28
    .line 29
    const-wide/16 v0, 0x0

    .line 30
    .line 31
    iput-wide v0, p0, LO9/l;->i:J

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public a(Ljava/util/Date;)LN9/t;
    .locals 1

    .line 1
    iget-object v0, p0, LO9/l;->g:LN9/b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LN9/b;->e(Ljava/util/Date;)LN9/b;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public b(J)LN9/t;
    .locals 2

    .line 1
    const-wide/16 v0, 0x3e8

    .line 2
    .line 3
    mul-long p1, p1, v0

    .line 4
    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 8
    .line 9
    .line 10
    move-result-wide p1

    .line 11
    iput-wide p1, p0, LO9/l;->i:J

    .line 12
    .line 13
    return-object p0
.end method

.method public c(Ljava/lang/String;)LN9/t;
    .locals 1

    .line 1
    const-string v0, "signing key cannot be null or empty."

    .line 2
    .line 3
    invoke-static {p1, v0}, LR9/b;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LO9/p;->a:LO9/p;

    .line 7
    .line 8
    invoke-interface {v0, p1}, LO9/p;->a(Ljava/lang/String;)[B

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, LO9/l;->c:[B

    .line 13
    .line 14
    return-object p0
.end method

.method public d(Ljava/lang/String;)Z
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    if-ge v1, v3, :cond_4

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    const/4 v4, 0x2

    .line 18
    const/16 v5, 0x2e

    .line 19
    .line 20
    if-ne v2, v4, :cond_2

    .line 21
    .line 22
    invoke-static {v3}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    if-eq v3, v5, :cond_1

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    :cond_1
    return v0

    .line 32
    :cond_2
    if-ne v3, v5, :cond_3

    .line 33
    .line 34
    add-int/lit8 v2, v2, 0x1

    .line 35
    .line 36
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_4
    return v0
.end method

.method public e(Ljava/security/Key;)LN9/t;
    .locals 1

    .line 1
    const-string v0, "signing key cannot be null."

    .line 2
    .line 3
    invoke-static {p1, v0}, LR9/b;->y(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LO9/l;->d:Ljava/security/Key;

    .line 7
    .line 8
    return-object p0
.end method

.method public f(Ljava/lang/String;)LN9/o;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "LN9/o<",
            "LN9/j;",
            "LN9/b;",
            ">;"
        }
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, LO9/l$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LO9/l$b;-><init>(LO9/l;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, LO9/l;->j(Ljava/lang/String;LN9/r;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, LN9/o;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    return-object p1

    .line 13
    :catch_0
    move-exception p1

    .line 14
    new-instance v0, LN9/D;

    .line 15
    .line 16
    const-string v1, "Signed JWSs are not supported."

    .line 17
    .line 18
    invoke-direct {v0, v1, p1}, LN9/D;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    throw v0
.end method

.method public g(Ljava/lang/String;Ljava/lang/Object;)LN9/t;
    .locals 2

    .line 1
    const-string v0, "claim name cannot be null or empty."

    .line 2
    .line 3
    invoke-static {p1, v0}, LR9/b;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v1, "The value cannot be null for claim name: "

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {p2, v0}, LR9/b;->y(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, LO9/l;->g:LN9/b;

    .line 27
    .line 28
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    return-object p0
.end method

.method public h(Ljava/lang/String;)LN9/t;
    .locals 1

    .line 1
    iget-object v0, p0, LO9/l;->g:LN9/b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LN9/b;->g(Ljava/lang/String;)LN9/b;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public i(Ljava/lang/String;)LN9/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "LN9/m<",
            "LN9/b;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LO9/l$d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LO9/l$d;-><init>(LO9/l;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, LO9/l;->j(Ljava/lang/String;LN9/r;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, LN9/m;

    .line 11
    .line 12
    return-object p1
.end method

.method public j(Ljava/lang/String;LN9/r;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "LN9/r<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LN9/i;,
            LN9/v;,
            LN9/A;
        }
    .end annotation

    .line 1
    const-string v0, "JwtHandler argument cannot be null."

    .line 2
    .line 3
    invoke-static {p2, v0}, LR9/b;->y(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "JWT String argument cannot be null or empty."

    .line 7
    .line 8
    invoke-static {p1, v0}, LR9/b;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1}, LO9/l;->parse(Ljava/lang/String;)LN9/o;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    instance-of v0, p1, LN9/m;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    check-cast p1, LN9/m;

    .line 20
    .line 21
    invoke-interface {p1}, LN9/o;->getBody()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    instance-of v0, v0, LN9/b;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-interface {p2, p1}, LN9/r;->c(LN9/m;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1

    .line 34
    :cond_0
    invoke-interface {p2, p1}, LN9/r;->d(LN9/m;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1

    .line 39
    :cond_1
    invoke-interface {p1}, LN9/o;->getBody()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    instance-of v0, v0, LN9/b;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    invoke-interface {p2, p1}, LN9/r;->a(LN9/o;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    return-object p1

    .line 52
    :cond_2
    invoke-interface {p2, p1}, LN9/r;->b(LN9/o;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    return-object p1
.end method

.method public k(Ljava/util/Date;)LN9/t;
    .locals 1

    .line 1
    iget-object v0, p0, LO9/l;->g:LN9/b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LN9/b;->f(Ljava/util/Date;)LN9/b;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public l(Ljava/lang/String;)LN9/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "LN9/o<",
            "LN9/j;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LO9/l$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LO9/l$a;-><init>(LO9/l;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, LO9/l;->j(Ljava/lang/String;LN9/r;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, LN9/o;

    .line 11
    .line 12
    return-object p1
.end method

.method public m(Ljava/util/Date;)LN9/t;
    .locals 1

    .line 1
    iget-object v0, p0, LO9/l;->g:LN9/b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LN9/b;->i(Ljava/util/Date;)LN9/b;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public n(Ljava/lang/String;)LN9/t;
    .locals 1

    .line 1
    iget-object v0, p0, LO9/l;->g:LN9/b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LN9/b;->k(Ljava/lang/String;)LN9/b;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public o(LN9/B;)LN9/t;
    .locals 1

    .line 1
    const-string v0, "SigningKeyResolver cannot be null."

    .line 2
    .line 3
    invoke-static {p1, v0}, LR9/b;->y(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LO9/l;->e:LN9/B;

    .line 7
    .line 8
    return-object p0
.end method

.method public p(LN9/d;)LN9/t;
    .locals 1

    .line 1
    const-string v0, "Clock instance cannot be null."

    .line 2
    .line 3
    invoke-static {p1, v0}, LR9/b;->y(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LO9/l;->h:LN9/d;

    .line 7
    .line 8
    return-object p0
.end method

.method public parse(Ljava/lang/String;)LN9/o;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LN9/i;,
            LN9/v;,
            LN9/A;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const-string v2, "JWT String argument cannot be null or empty."

    .line 6
    .line 7
    invoke-static {v0, v2}, LR9/b;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const/16 v3, 0x80

    .line 13
    .line 14
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toCharArray()[C

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    array-length v4, v3

    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v6, 0x0

    .line 24
    move-object v9, v5

    .line 25
    move-object v10, v9

    .line 26
    const/4 v7, 0x0

    .line 27
    const/4 v8, 0x0

    .line 28
    :goto_0
    const/16 v11, 0x2e

    .line 29
    .line 30
    const/4 v12, 0x1

    .line 31
    if-ge v7, v4, :cond_4

    .line 32
    .line 33
    aget-char v13, v3, v7

    .line 34
    .line 35
    if-ne v13, v11, :cond_3

    .line 36
    .line 37
    invoke-static {v2}, LR9/h;->g(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 38
    .line 39
    .line 40
    move-result-object v11

    .line 41
    if-eqz v11, :cond_0

    .line 42
    .line 43
    invoke-interface {v11}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v11

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    move-object v11, v5

    .line 49
    :goto_1
    if-nez v8, :cond_1

    .line 50
    .line 51
    move-object v10, v11

    .line 52
    goto :goto_2

    .line 53
    :cond_1
    if-ne v8, v12, :cond_2

    .line 54
    .line 55
    move-object v9, v11

    .line 56
    :cond_2
    :goto_2
    add-int/lit8 v8, v8, 0x1

    .line 57
    .line 58
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 59
    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_3
    invoke-virtual {v2, v13}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    :goto_3
    add-int/lit8 v7, v7, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_4
    const/4 v3, 0x2

    .line 69
    if-ne v8, v3, :cond_21

    .line 70
    .line 71
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-lez v3, :cond_5

    .line 76
    .line 77
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    goto :goto_4

    .line 82
    :cond_5
    move-object v2, v5

    .line 83
    :goto_4
    if-eqz v9, :cond_20

    .line 84
    .line 85
    if-eqz v10, :cond_7

    .line 86
    .line 87
    sget-object v0, LO9/p;->b:LO9/p;

    .line 88
    .line 89
    invoke-interface {v0, v10}, LO9/p;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {v1, v0}, LO9/l;->w(Ljava/lang/String;)Ljava/util/Map;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    if-eqz v2, :cond_6

    .line 98
    .line 99
    new-instance v3, LO9/i;

    .line 100
    .line 101
    invoke-direct {v3, v0}, LO9/i;-><init>(Ljava/util/Map;)V

    .line 102
    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_6
    new-instance v3, LO9/g;

    .line 106
    .line 107
    invoke-direct {v3, v0}, LO9/g;-><init>(Ljava/util/Map;)V

    .line 108
    .line 109
    .line 110
    :goto_5
    iget-object v0, v1, LO9/l;->f:LN9/f;

    .line 111
    .line 112
    invoke-interface {v0, v3}, LN9/f;->a(LN9/j;)LN9/e;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    goto :goto_6

    .line 117
    :cond_7
    move-object v0, v5

    .line 118
    move-object v3, v0

    .line 119
    :goto_6
    if-eqz v0, :cond_8

    .line 120
    .line 121
    sget-object v4, LO9/p;->b:LO9/p;

    .line 122
    .line 123
    invoke-interface {v4, v9}, LO9/p;->a(Ljava/lang/String;)[B

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    invoke-interface {v0, v4}, LN9/e;->a([B)[B

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    new-instance v4, Ljava/lang/String;

    .line 132
    .line 133
    sget-object v7, LR9/h;->g:Ljava/nio/charset/Charset;

    .line 134
    .line 135
    invoke-direct {v4, v0, v7}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 136
    .line 137
    .line 138
    goto :goto_7

    .line 139
    :cond_8
    sget-object v0, LO9/p;->b:LO9/p;

    .line 140
    .line 141
    invoke-interface {v0, v9}, LO9/p;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    :goto_7
    invoke-virtual {v4, v6}, Ljava/lang/String;->charAt(I)C

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    const/16 v7, 0x7b

    .line 150
    .line 151
    if-ne v0, v7, :cond_9

    .line 152
    .line 153
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    sub-int/2addr v0, v12

    .line 158
    invoke-virtual {v4, v0}, Ljava/lang/String;->charAt(I)C

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    const/16 v7, 0x7d

    .line 163
    .line 164
    if-ne v0, v7, :cond_9

    .line 165
    .line 166
    invoke-virtual {v1, v4}, LO9/l;->w(Ljava/lang/String;)Ljava/util/Map;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    new-instance v7, LO9/e;

    .line 171
    .line 172
    invoke-direct {v7, v0}, LO9/e;-><init>(Ljava/util/Map;)V

    .line 173
    .line 174
    .line 175
    goto :goto_8

    .line 176
    :cond_9
    move-object v7, v5

    .line 177
    :goto_8
    if-eqz v2, :cond_15

    .line 178
    .line 179
    move-object v0, v3

    .line 180
    check-cast v0, LN9/n;

    .line 181
    .line 182
    if-eqz v3, :cond_a

    .line 183
    .line 184
    invoke-interface {v0}, LN9/n;->getAlgorithm()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v8

    .line 188
    invoke-static {v8}, LR9/h;->C(Ljava/lang/String;)Z

    .line 189
    .line 190
    .line 191
    move-result v13

    .line 192
    if-eqz v13, :cond_a

    .line 193
    .line 194
    invoke-static {v8}, LN9/z;->a(Ljava/lang/String;)LN9/z;

    .line 195
    .line 196
    .line 197
    move-result-object v5

    .line 198
    :cond_a
    if-eqz v5, :cond_14

    .line 199
    .line 200
    sget-object v8, LN9/z;->f:LN9/z;

    .line 201
    .line 202
    if-eq v5, v8, :cond_14

    .line 203
    .line 204
    iget-object v8, v1, LO9/l;->d:Ljava/security/Key;

    .line 205
    .line 206
    if-eqz v8, :cond_c

    .line 207
    .line 208
    iget-object v13, v1, LO9/l;->c:[B

    .line 209
    .line 210
    if-nez v13, :cond_b

    .line 211
    .line 212
    goto :goto_9

    .line 213
    :cond_b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 214
    .line 215
    const-string v2, "A key object and key bytes cannot both be specified. Choose either."

    .line 216
    .line 217
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    throw v0

    .line 221
    :cond_c
    :goto_9
    if-nez v8, :cond_d

    .line 222
    .line 223
    iget-object v13, v1, LO9/l;->c:[B

    .line 224
    .line 225
    if-eqz v13, :cond_f

    .line 226
    .line 227
    :cond_d
    iget-object v13, v1, LO9/l;->e:LN9/B;

    .line 228
    .line 229
    if-eqz v13, :cond_f

    .line 230
    .line 231
    if-eqz v8, :cond_e

    .line 232
    .line 233
    const-string v0, "a key object"

    .line 234
    .line 235
    goto :goto_a

    .line 236
    :cond_e
    const-string v0, "key bytes"

    .line 237
    .line 238
    :goto_a
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 239
    .line 240
    new-instance v3, Ljava/lang/StringBuilder;

    .line 241
    .line 242
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 243
    .line 244
    .line 245
    const-string v4, "A signing key resolver and "

    .line 246
    .line 247
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    const-string v0, " cannot both be specified. Choose either."

    .line 254
    .line 255
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    throw v2

    .line 266
    :cond_f
    if-nez v8, :cond_12

    .line 267
    .line 268
    iget-object v13, v1, LO9/l;->c:[B

    .line 269
    .line 270
    invoke-static {v13}, LR9/f;->p([B)Z

    .line 271
    .line 272
    .line 273
    move-result v14

    .line 274
    if-eqz v14, :cond_11

    .line 275
    .line 276
    iget-object v14, v1, LO9/l;->e:LN9/B;

    .line 277
    .line 278
    if-eqz v14, :cond_11

    .line 279
    .line 280
    if-eqz v7, :cond_10

    .line 281
    .line 282
    invoke-interface {v14, v0, v7}, LN9/B;->b(LN9/n;LN9/b;)Ljava/security/Key;

    .line 283
    .line 284
    .line 285
    move-result-object v8

    .line 286
    goto :goto_b

    .line 287
    :cond_10
    invoke-interface {v14, v0, v4}, LN9/B;->a(LN9/n;Ljava/lang/String;)Ljava/security/Key;

    .line 288
    .line 289
    .line 290
    move-result-object v8

    .line 291
    :cond_11
    :goto_b
    invoke-static {v13}, LR9/f;->p([B)Z

    .line 292
    .line 293
    .line 294
    move-result v0

    .line 295
    if-nez v0, :cond_12

    .line 296
    .line 297
    invoke-virtual {v5}, LN9/z;->g()Z

    .line 298
    .line 299
    .line 300
    move-result v0

    .line 301
    const-string v8, "Key bytes can only be specified for HMAC signatures. Please specify a PublicKey or PrivateKey instance."

    .line 302
    .line 303
    invoke-static {v0, v8}, LR9/b;->n(ZLjava/lang/String;)V

    .line 304
    .line 305
    .line 306
    new-instance v8, Ljavax/crypto/spec/SecretKeySpec;

    .line 307
    .line 308
    invoke-virtual {v5}, LN9/z;->d()Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    invoke-direct {v8, v13, v0}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    .line 313
    .line 314
    .line 315
    :cond_12
    const-string v0, "A signing key must be specified if the specified JWT is digitally signed."

    .line 316
    .line 317
    invoke-static {v8, v0}, LR9/b;->y(Ljava/lang/Object;Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    new-instance v0, Ljava/lang/StringBuilder;

    .line 321
    .line 322
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    .line 328
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 329
    .line 330
    .line 331
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 332
    .line 333
    .line 334
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    :try_start_0
    invoke-virtual {v1, v5, v8}, LO9/l;->v(LN9/z;Ljava/security/Key;)LQ9/h;

    .line 339
    .line 340
    .line 341
    move-result-object v5
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 342
    invoke-interface {v5, v0, v2}, LQ9/h;->a(Ljava/lang/String;Ljava/lang/String;)Z

    .line 343
    .line 344
    .line 345
    move-result v0

    .line 346
    if-eqz v0, :cond_13

    .line 347
    .line 348
    goto :goto_c

    .line 349
    :cond_13
    new-instance v0, LN9/A;

    .line 350
    .line 351
    const-string v2, "JWT signature does not match locally computed signature. JWT validity cannot be asserted and should not be trusted."

    .line 352
    .line 353
    invoke-direct {v0, v2}, LN9/A;-><init>(Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    throw v0

    .line 357
    :catch_0
    move-exception v0

    .line 358
    move-object v2, v0

    .line 359
    invoke-virtual {v5}, LN9/z;->e()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    new-instance v3, Ljava/lang/StringBuilder;

    .line 364
    .line 365
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 366
    .line 367
    .line 368
    const-string v4, "The parsed JWT indicates it was signed with the "

    .line 369
    .line 370
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 371
    .line 372
    .line 373
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 374
    .line 375
    .line 376
    const-string v4, " signature "

    .line 377
    .line 378
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    const-string v4, "algorithm, but the specified signing key of type "

    .line 382
    .line 383
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 384
    .line 385
    .line 386
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 387
    .line 388
    .line 389
    move-result-object v4

    .line 390
    invoke-virtual {v4}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v4

    .line 394
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    const-string v4, " may not be used to validate "

    .line 398
    .line 399
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 400
    .line 401
    .line 402
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 403
    .line 404
    .line 405
    const-string v0, " signatures.  Because the specified "

    .line 406
    .line 407
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 408
    .line 409
    .line 410
    const-string v0, "signing key reflects a specific and expected algorithm, and the JWT does not reflect "

    .line 411
    .line 412
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 413
    .line 414
    .line 415
    const-string v0, "this algorithm, it is likely that the JWT was not expected and therefore should not be "

    .line 416
    .line 417
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 418
    .line 419
    .line 420
    const-string v0, "trusted.  Another possibility is that the parser was configured with the incorrect "

    .line 421
    .line 422
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 423
    .line 424
    .line 425
    const-string v0, "signing key, but this cannot be assumed for security reasons."

    .line 426
    .line 427
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 428
    .line 429
    .line 430
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v0

    .line 434
    new-instance v3, LN9/D;

    .line 435
    .line 436
    invoke-direct {v3, v0, v2}, LN9/D;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 437
    .line 438
    .line 439
    throw v3

    .line 440
    :cond_14
    new-instance v0, LN9/v;

    .line 441
    .line 442
    const-string v2, "JWT string has a digest/signature, but the header does not reference a valid signature algorithm."

    .line 443
    .line 444
    invoke-direct {v0, v2}, LN9/v;-><init>(Ljava/lang/String;)V

    .line 445
    .line 446
    .line 447
    throw v0

    .line 448
    :cond_15
    :goto_c
    iget-wide v8, v1, LO9/l;->i:J

    .line 449
    .line 450
    const-wide/16 v10, 0x0

    .line 451
    .line 452
    cmp-long v0, v8, v10

    .line 453
    .line 454
    if-lez v0, :cond_16

    .line 455
    .line 456
    const/4 v6, 0x1

    .line 457
    :cond_16
    if-eqz v7, :cond_1d

    .line 458
    .line 459
    iget-object v0, v1, LO9/l;->h:LN9/d;

    .line 460
    .line 461
    invoke-interface {v0}, LN9/d;->a()Ljava/util/Date;

    .line 462
    .line 463
    .line 464
    move-result-object v0

    .line 465
    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    .line 466
    .line 467
    .line 468
    move-result-wide v8

    .line 469
    invoke-interface {v7}, LN9/b;->j()Ljava/util/Date;

    .line 470
    .line 471
    .line 472
    move-result-object v5

    .line 473
    const-string v10, " milliseconds."

    .line 474
    .line 475
    const-string v11, " milliseconds.  Allowed clock skew: "

    .line 476
    .line 477
    const-string v12, ", a difference of "

    .line 478
    .line 479
    const-string v13, ". Current time: "

    .line 480
    .line 481
    const-string v14, "yyyy-MM-dd\'T\'HH:mm:ss\'Z\'"

    .line 482
    .line 483
    move-object v15, v2

    .line 484
    if-eqz v5, :cond_19

    .line 485
    .line 486
    move-object/from16 p1, v3

    .line 487
    .line 488
    iget-wide v2, v1, LO9/l;->i:J

    .line 489
    .line 490
    sub-long v2, v8, v2

    .line 491
    .line 492
    move-object/from16 v16, v4

    .line 493
    .line 494
    if-eqz v6, :cond_17

    .line 495
    .line 496
    new-instance v4, Ljava/util/Date;

    .line 497
    .line 498
    invoke-direct {v4, v2, v3}, Ljava/util/Date;-><init>(J)V

    .line 499
    .line 500
    .line 501
    goto :goto_d

    .line 502
    :cond_17
    move-object v4, v0

    .line 503
    :goto_d
    invoke-virtual {v4, v5}, Ljava/util/Date;->after(Ljava/util/Date;)Z

    .line 504
    .line 505
    .line 506
    move-result v4

    .line 507
    if-nez v4, :cond_18

    .line 508
    .line 509
    move-object/from16 v3, p1

    .line 510
    .line 511
    goto :goto_e

    .line 512
    :cond_18
    new-instance v4, Ljava/text/SimpleDateFormat;

    .line 513
    .line 514
    invoke-direct {v4, v14}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 515
    .line 516
    .line 517
    invoke-virtual {v4, v5}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 518
    .line 519
    .line 520
    move-result-object v6

    .line 521
    invoke-virtual {v4, v0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v0

    .line 525
    invoke-virtual {v5}, Ljava/util/Date;->getTime()J

    .line 526
    .line 527
    .line 528
    move-result-wide v4

    .line 529
    sub-long/2addr v2, v4

    .line 530
    new-instance v4, Ljava/lang/StringBuilder;

    .line 531
    .line 532
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 533
    .line 534
    .line 535
    const-string v5, "JWT expired at "

    .line 536
    .line 537
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 538
    .line 539
    .line 540
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 541
    .line 542
    .line 543
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 544
    .line 545
    .line 546
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 547
    .line 548
    .line 549
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 550
    .line 551
    .line 552
    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 553
    .line 554
    .line 555
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 556
    .line 557
    .line 558
    iget-wide v2, v1, LO9/l;->i:J

    .line 559
    .line 560
    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 561
    .line 562
    .line 563
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 564
    .line 565
    .line 566
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 567
    .line 568
    .line 569
    move-result-object v0

    .line 570
    new-instance v2, LN9/i;

    .line 571
    .line 572
    move-object/from16 v3, p1

    .line 573
    .line 574
    invoke-direct {v2, v3, v7, v0}, LN9/i;-><init>(LN9/j;LN9/b;Ljava/lang/String;)V

    .line 575
    .line 576
    .line 577
    throw v2

    .line 578
    :cond_19
    move-object/from16 v16, v4

    .line 579
    .line 580
    :goto_e
    invoke-interface {v7}, LN9/b;->getNotBefore()Ljava/util/Date;

    .line 581
    .line 582
    .line 583
    move-result-object v2

    .line 584
    if-eqz v2, :cond_1c

    .line 585
    .line 586
    iget-wide v4, v1, LO9/l;->i:J

    .line 587
    .line 588
    add-long/2addr v8, v4

    .line 589
    if-eqz v6, :cond_1a

    .line 590
    .line 591
    new-instance v4, Ljava/util/Date;

    .line 592
    .line 593
    invoke-direct {v4, v8, v9}, Ljava/util/Date;-><init>(J)V

    .line 594
    .line 595
    .line 596
    goto :goto_f

    .line 597
    :cond_1a
    move-object v4, v0

    .line 598
    :goto_f
    invoke-virtual {v4, v2}, Ljava/util/Date;->before(Ljava/util/Date;)Z

    .line 599
    .line 600
    .line 601
    move-result v4

    .line 602
    if-nez v4, :cond_1b

    .line 603
    .line 604
    goto :goto_10

    .line 605
    :cond_1b
    new-instance v4, Ljava/text/SimpleDateFormat;

    .line 606
    .line 607
    invoke-direct {v4, v14}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 608
    .line 609
    .line 610
    invoke-virtual {v4, v2}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 611
    .line 612
    .line 613
    move-result-object v5

    .line 614
    invoke-virtual {v4, v0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 615
    .line 616
    .line 617
    move-result-object v0

    .line 618
    invoke-virtual {v2}, Ljava/util/Date;->getTime()J

    .line 619
    .line 620
    .line 621
    move-result-wide v14

    .line 622
    sub-long/2addr v14, v8

    .line 623
    new-instance v2, Ljava/lang/StringBuilder;

    .line 624
    .line 625
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 626
    .line 627
    .line 628
    const-string v4, "JWT must not be accepted before "

    .line 629
    .line 630
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 631
    .line 632
    .line 633
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 634
    .line 635
    .line 636
    invoke-virtual {v2, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 637
    .line 638
    .line 639
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 640
    .line 641
    .line 642
    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 643
    .line 644
    .line 645
    invoke-virtual {v2, v14, v15}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 646
    .line 647
    .line 648
    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 649
    .line 650
    .line 651
    iget-wide v4, v1, LO9/l;->i:J

    .line 652
    .line 653
    invoke-virtual {v2, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 654
    .line 655
    .line 656
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 657
    .line 658
    .line 659
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 660
    .line 661
    .line 662
    move-result-object v0

    .line 663
    new-instance v2, LN9/x;

    .line 664
    .line 665
    invoke-direct {v2, v3, v7, v0}, LN9/x;-><init>(LN9/j;LN9/b;Ljava/lang/String;)V

    .line 666
    .line 667
    .line 668
    throw v2

    .line 669
    :cond_1c
    :goto_10
    invoke-virtual {v1, v3, v7}, LO9/l;->x(LN9/j;LN9/b;)V

    .line 670
    .line 671
    .line 672
    goto :goto_11

    .line 673
    :cond_1d
    move-object v15, v2

    .line 674
    move-object/from16 v16, v4

    .line 675
    .line 676
    :goto_11
    if-eqz v7, :cond_1e

    .line 677
    .line 678
    move-object v4, v7

    .line 679
    goto :goto_12

    .line 680
    :cond_1e
    move-object/from16 v4, v16

    .line 681
    .line 682
    :goto_12
    if-eqz v15, :cond_1f

    .line 683
    .line 684
    new-instance v0, LO9/h;

    .line 685
    .line 686
    check-cast v3, LN9/n;

    .line 687
    .line 688
    move-object v2, v15

    .line 689
    invoke-direct {v0, v3, v4, v2}, LO9/h;-><init>(LN9/n;Ljava/lang/Object;Ljava/lang/String;)V

    .line 690
    .line 691
    .line 692
    return-object v0

    .line 693
    :cond_1f
    new-instance v0, LO9/j;

    .line 694
    .line 695
    invoke-direct {v0, v3, v4}, LO9/j;-><init>(LN9/j;Ljava/lang/Object;)V

    .line 696
    .line 697
    .line 698
    return-object v0

    .line 699
    :cond_20
    new-instance v2, LN9/v;

    .line 700
    .line 701
    new-instance v3, Ljava/lang/StringBuilder;

    .line 702
    .line 703
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 704
    .line 705
    .line 706
    const-string v4, "JWT string \'"

    .line 707
    .line 708
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 709
    .line 710
    .line 711
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 712
    .line 713
    .line 714
    const-string v0, "\' is missing a body/payload."

    .line 715
    .line 716
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 717
    .line 718
    .line 719
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 720
    .line 721
    .line 722
    move-result-object v0

    .line 723
    invoke-direct {v2, v0}, LN9/v;-><init>(Ljava/lang/String;)V

    .line 724
    .line 725
    .line 726
    throw v2

    .line 727
    :cond_21
    new-instance v0, Ljava/lang/StringBuilder;

    .line 728
    .line 729
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 730
    .line 731
    .line 732
    const-string v2, "JWT strings must contain exactly 2 period characters. Found: "

    .line 733
    .line 734
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 735
    .line 736
    .line 737
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 738
    .line 739
    .line 740
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 741
    .line 742
    .line 743
    move-result-object v0

    .line 744
    new-instance v2, LN9/v;

    .line 745
    .line 746
    invoke-direct {v2, v0}, LN9/v;-><init>(Ljava/lang/String;)V

    .line 747
    .line 748
    .line 749
    throw v2
.end method

.method public q(Ljava/lang/String;)LN9/t;
    .locals 1

    .line 1
    iget-object v0, p0, LO9/l;->g:LN9/b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LN9/b;->m(Ljava/lang/String;)LN9/b;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public r(Ljava/lang/String;)LN9/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "LN9/m<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, LO9/l$c;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LO9/l$c;-><init>(LO9/l;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, LO9/l;->j(Ljava/lang/String;LN9/r;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, LN9/m;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    return-object p1

    .line 13
    :catch_0
    move-exception p1

    .line 14
    new-instance v0, LN9/D;

    .line 15
    .line 16
    const-string v1, "Signed JWSs are not supported."

    .line 17
    .line 18
    invoke-direct {v0, v1, p1}, LN9/D;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    throw v0
.end method

.method public s([B)LN9/t;
    .locals 1

    .line 1
    const-string v0, "signing key cannot be null or empty."

    .line 2
    .line 3
    invoke-static {p1, v0}, LR9/b;->u([BLjava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LO9/l;->c:[B

    .line 7
    .line 8
    return-object p0
.end method

.method public t(Ljava/lang/String;)LN9/t;
    .locals 1

    .line 1
    iget-object v0, p0, LO9/l;->g:LN9/b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LN9/b;->c(Ljava/lang/String;)LN9/b;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public u(LN9/f;)LN9/t;
    .locals 1

    .line 1
    const-string v0, "compressionCodecResolver cannot be null."

    .line 2
    .line 3
    invoke-static {p1, v0}, LR9/b;->y(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LO9/l;->f:LN9/f;

    .line 7
    .line 8
    return-object p0
.end method

.method public v(LN9/z;Ljava/security/Key;)LQ9/h;
    .locals 1

    .line 1
    new-instance v0, LQ9/a;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LQ9/a;-><init>(LN9/z;Ljava/security/Key;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public w(Ljava/lang/String;)Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LO9/l;->b:LG3/u;

    .line 2
    .line 3
    const-class v1, Ljava/util/Map;

    .line 4
    .line 5
    invoke-virtual {v0, p1, v1}, LG3/u;->T1(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/util/Map;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, LN9/v;

    .line 14
    .line 15
    new-instance v2, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v3, "Unable to read JSON value: "

    .line 21
    .line 22
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-direct {v1, p1, v0}, LN9/v;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    throw v1
.end method

.method public final x(LN9/j;LN9/b;)V
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x2

    .line 4
    iget-object v3, p0, LO9/l;->g:LN9/b;

    .line 5
    .line 6
    invoke-interface {v3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    if-eqz v4, :cond_6

    .line 19
    .line 20
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    check-cast v4, Ljava/lang/String;

    .line 25
    .line 26
    iget-object v5, p0, LO9/l;->g:LN9/b;

    .line 27
    .line 28
    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    invoke-interface {p2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    const-string v7, "iat"

    .line 37
    .line 38
    invoke-virtual {v7, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    if-nez v7, :cond_1

    .line 43
    .line 44
    const-string v7, "exp"

    .line 45
    .line 46
    invoke-virtual {v7, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    if-nez v7, :cond_1

    .line 51
    .line 52
    const-string v7, "nbf"

    .line 53
    .line 54
    invoke-virtual {v7, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    if-eqz v7, :cond_0

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_0
    instance-of v7, v5, Ljava/util/Date;

    .line 62
    .line 63
    if-eqz v7, :cond_2

    .line 64
    .line 65
    if-eqz v6, :cond_2

    .line 66
    .line 67
    instance-of v7, v6, Ljava/lang/Long;

    .line 68
    .line 69
    if-eqz v7, :cond_2

    .line 70
    .line 71
    new-instance v7, Ljava/util/Date;

    .line 72
    .line 73
    check-cast v6, Ljava/lang/Long;

    .line 74
    .line 75
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 76
    .line 77
    .line 78
    move-result-wide v8

    .line 79
    invoke-direct {v7, v8, v9}, Ljava/util/Date;-><init>(J)V

    .line 80
    .line 81
    .line 82
    move-object v6, v7

    .line 83
    goto :goto_2

    .line 84
    :cond_1
    :goto_1
    iget-object v5, p0, LO9/l;->g:LN9/b;

    .line 85
    .line 86
    const-class v6, Ljava/util/Date;

    .line 87
    .line 88
    invoke-interface {v5, v4, v6}, LN9/b;->W1(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    invoke-interface {p2, v4, v6}, LN9/b;->W1(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    :cond_2
    :goto_2
    if-nez v6, :cond_3

    .line 97
    .line 98
    const-string v6, "Expected %s claim to be: %s, but was not present in the JWT claims."

    .line 99
    .line 100
    new-array v7, v2, [Ljava/lang/Object;

    .line 101
    .line 102
    aput-object v4, v7, v1

    .line 103
    .line 104
    aput-object v5, v7, v0

    .line 105
    .line 106
    invoke-static {v6, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    new-instance v7, LN9/w;

    .line 111
    .line 112
    invoke-direct {v7, p1, p2, v6}, LN9/w;-><init>(LN9/j;LN9/b;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_3
    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v7

    .line 120
    if-nez v7, :cond_4

    .line 121
    .line 122
    const-string v7, "Expected %s claim to be: %s, but was: %s."

    .line 123
    .line 124
    const/4 v8, 0x3

    .line 125
    new-array v8, v8, [Ljava/lang/Object;

    .line 126
    .line 127
    aput-object v4, v8, v1

    .line 128
    .line 129
    aput-object v5, v8, v0

    .line 130
    .line 131
    aput-object v6, v8, v2

    .line 132
    .line 133
    invoke-static {v7, v8}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v6

    .line 137
    new-instance v7, LN9/k;

    .line 138
    .line 139
    invoke-direct {v7, p1, p2, v6}, LN9/k;-><init>(LN9/j;LN9/b;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    goto :goto_3

    .line 143
    :cond_4
    const/4 v7, 0x0

    .line 144
    :goto_3
    if-nez v7, :cond_5

    .line 145
    .line 146
    goto/16 :goto_0

    .line 147
    .line 148
    :cond_5
    invoke-virtual {v7, v4}, LN9/l;->e(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v7, v5}, LN9/l;->f(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    throw v7

    .line 155
    :cond_6
    return-void
.end method
