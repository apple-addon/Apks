.class public Lq8/a;
.super LE8/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq8/a$e;
    }
.end annotation


# static fields
.field public static final b:I = 0x2000000


# direct methods
.method public constructor <init>(LF8/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LE8/a;-><init>(LF8/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic t(Lq8/a;Lg8/f;)Lg8/g;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LE8/a;->a(Lg8/f;)Lg8/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic u(Lq8/a;Lg8/f;)Lg8/g;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LE8/a;->a(Lg8/f;)Lg8/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic v(Lq8/a;Lg8/f;)Lg8/g;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LE8/a;->a(Lg8/f;)Lg8/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic w(Lq8/a;Lg8/f;)Lg8/g;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LE8/a;->a(Lg8/f;)Lg8/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public varargs A(Lr8/e;[Lc8/b;)[Lr8/n;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, LE8/a;->m([Lc8/b;)[LD8/a;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    new-instance v0, Lt8/w;

    .line 6
    .line 7
    invoke-direct {v0, p2}, Lt8/w;-><init>([LD8/a;)V

    .line 8
    .line 9
    .line 10
    new-instance p2, Ls8/m;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-direct {p2, p1, v0}, Ls8/m;-><init>([BLt8/w;)V

    .line 17
    .line 18
    .line 19
    const-string p1, "GetAliasMembership"

    .line 20
    .line 21
    invoke-virtual {p0, p2, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Ls8/n;

    .line 26
    .line 27
    invoke-virtual {p1}, Ls8/n;->i()Lt8/A;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Lt8/A;->g()[J

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const/4 p2, 0x0

    .line 36
    if-nez p1, :cond_0

    .line 37
    .line 38
    new-array p1, p2, [J

    .line 39
    .line 40
    :cond_0
    array-length v0, p1

    .line 41
    new-array v1, v0, [Lr8/n;

    .line 42
    .line 43
    :goto_0
    if-ge p2, v0, :cond_1

    .line 44
    .line 45
    new-instance v2, Lr8/n;

    .line 46
    .line 47
    aget-wide v3, p1, p2

    .line 48
    .line 49
    invoke-direct {v2, v3, v4}, Lr8/n;-><init>(J)V

    .line 50
    .line 51
    .line 52
    aput-object v2, v1, p2

    .line 53
    .line 54
    add-int/lit8 p2, p2, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    return-object v1
.end method

.method public B(Lr8/e;)[Lr8/p;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const v0, 0xffff

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, v0}, Lq8/a;->C(Lr8/e;I)[Lr8/p;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public C(Lr8/e;I)[Lr8/p;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance v1, Lq8/a$b;

    .line 11
    .line 12
    invoke-direct {v1, p0, p1, p2}, Lq8/a$b;-><init>(Lq8/a;[BI)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0, v1}, Lq8/a;->y(Ljava/util/List;Lq8/a$e;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lq8/a;->p0(Ljava/util/List;)[Lr8/p;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public D(Lr8/e;)[Lr8/d;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, -0x1

    .line 2
    const v1, 0xffff

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0, p1, v0, v1}, Lq8/a;->E(Lr8/e;II)[Lr8/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public E(Lr8/e;II)[Lr8/d;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    new-instance v4, Ls8/E$a;

    .line 14
    .line 15
    invoke-direct {v4, p1, v2, p2, p3}, Ls8/E$a;-><init>([BIII)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v4}, LE8/a;->a(Lg8/f;)Lg8/g;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    check-cast v4, Ls8/F;

    .line 23
    .line 24
    invoke-virtual {v4}, Ls8/F;->j()Le8/d;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    check-cast v5, Lt8/n;

    .line 29
    .line 30
    invoke-virtual {v5}, Lt8/r;->g()Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    if-nez v5, :cond_0

    .line 35
    .line 36
    new-instance v5, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    :cond_0
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    add-int/2addr v2, v6

    .line 46
    invoke-virtual {v4}, Ls8/F;->m()I

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    add-int/2addr v3, v6

    .line 51
    invoke-virtual {v4}, Lg8/g;->f()I

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    sget-object v7, Lh8/a;->dd:Lh8/a;

    .line 56
    .line 57
    invoke-virtual {v7, v6}, Lh8/a;->c(I)Z

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    if-eqz v7, :cond_1

    .line 62
    .line 63
    invoke-interface {v0, v5}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    sget-object p1, Lh8/a;->cd:Lh8/a;

    .line 68
    .line 69
    invoke-virtual {p1, v6}, Lh8/a;->c(I)Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-nez p1, :cond_3

    .line 74
    .line 75
    sget-object p1, Lh8/a;->b:Lh8/a;

    .line 76
    .line 77
    invoke-virtual {p1, v6}, Lh8/a;->c(I)Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-nez p1, :cond_3

    .line 82
    .line 83
    invoke-virtual {v4}, Ls8/F;->l()I

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-ne v3, p1, :cond_2

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_2
    new-instance p1, Lb8/f;

    .line 91
    .line 92
    const-string p2, "QueryDisplayInformation2"

    .line 93
    .line 94
    invoke-direct {p1, p2, v6}, Lb8/f;-><init>(Ljava/lang/String;I)V

    .line 95
    .line 96
    .line 97
    throw p1

    .line 98
    :cond_3
    :goto_1
    invoke-interface {v0, v5}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 99
    .line 100
    .line 101
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    new-array p1, p1, [Lr8/d;

    .line 106
    .line 107
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 112
    .line 113
    .line 114
    move-result p3

    .line 115
    if-eqz p3, :cond_4

    .line 116
    .line 117
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p3

    .line 121
    check-cast p3, Lt8/m;

    .line 122
    .line 123
    add-int/lit8 v0, v1, 0x1

    .line 124
    .line 125
    new-instance v8, Lr8/d;

    .line 126
    .line 127
    invoke-virtual {p3}, Lt8/m;->k()I

    .line 128
    .line 129
    .line 130
    move-result v2

    .line 131
    int-to-long v3, v2

    .line 132
    invoke-virtual {p3}, Lt8/m;->g()LD8/c$a;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-virtual {p0, v2}, LE8/a;->i(LD8/c;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    invoke-virtual {p3}, Lt8/m;->i()LD8/c$a;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    invoke-virtual {p0, v2}, LE8/a;->i(LD8/c;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v6

    .line 148
    invoke-virtual {p3}, Lt8/m;->h()I

    .line 149
    .line 150
    .line 151
    move-result v7

    .line 152
    move-object v2, v8

    .line 153
    invoke-direct/range {v2 .. v7}, Lr8/d;-><init>(JLjava/lang/String;Ljava/lang/String;I)V

    .line 154
    .line 155
    .line 156
    aput-object v8, p1, v1

    .line 157
    .line 158
    move v1, v0

    .line 159
    goto :goto_2

    .line 160
    :cond_4
    return-object p1
.end method

.method public F(Lr8/e;)Lr8/f;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/I$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Ls8/I$a;-><init>([B)V

    .line 8
    .line 9
    .line 10
    const-string p1, "SamrQueryInformationDomain2[12]"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ls8/K;

    .line 17
    .line 18
    invoke-virtual {p1}, Ls8/K;->j()Le8/d;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lt8/o;

    .line 23
    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    return-object p1

    .line 28
    :cond_0
    new-instance v6, Lr8/f;

    .line 29
    .line 30
    invoke-virtual {p1}, Lt8/o;->g()J

    .line 31
    .line 32
    .line 33
    move-result-wide v1

    .line 34
    invoke-virtual {p1}, Lt8/o;->h()J

    .line 35
    .line 36
    .line 37
    move-result-wide v3

    .line 38
    invoke-virtual {p1}, Lt8/o;->i()I

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    move-object v0, v6

    .line 43
    invoke-direct/range {v0 .. v5}, Lr8/f;-><init>(JJI)V

    .line 44
    .line 45
    .line 46
    return-object v6
.end method

.method public G(Lr8/e;)Lr8/g;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/J$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Ls8/J$a;-><init>([B)V

    .line 8
    .line 9
    .line 10
    const-string p1, "SamrQueryInformationDomain[3]"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ls8/K;

    .line 17
    .line 18
    invoke-virtual {p1}, Ls8/K;->j()Le8/d;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lt8/p;

    .line 23
    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    return-object p1

    .line 28
    :cond_0
    new-instance v0, Lr8/g;

    .line 29
    .line 30
    invoke-virtual {p1}, Lt8/p;->g()J

    .line 31
    .line 32
    .line 33
    move-result-wide v1

    .line 34
    invoke-direct {v0, v1, v2}, Lr8/g;-><init>(J)V

    .line 35
    .line 36
    .line 37
    return-object v0
.end method

.method public H(Lr8/e;)Lr8/h;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/J$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Ls8/J$b;-><init>([B)V

    .line 8
    .line 9
    .line 10
    const-string p1, "SamrQueryInformationDomain[1]"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ls8/K;

    .line 17
    .line 18
    invoke-virtual {p1}, Ls8/K;->j()Le8/d;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lt8/q;

    .line 23
    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    return-object p1

    .line 28
    :cond_0
    new-instance v8, Lr8/h;

    .line 29
    .line 30
    invoke-virtual {p1}, Lt8/q;->i()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-virtual {p1}, Lt8/q;->j()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    invoke-virtual {p1}, Lt8/q;->k()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    invoke-virtual {p1}, Lt8/q;->g()J

    .line 43
    .line 44
    .line 45
    move-result-wide v4

    .line 46
    invoke-virtual {p1}, Lt8/q;->h()J

    .line 47
    .line 48
    .line 49
    move-result-wide v6

    .line 50
    move-object v0, v8

    .line 51
    invoke-direct/range {v0 .. v7}, Lr8/h;-><init>(IIIJJ)V

    .line 52
    .line 53
    .line 54
    return-object v8
.end method

.method public I(Lr8/t;)[Lr8/p;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const v0, 0xffff

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, v0}, Lq8/a;->J(Lr8/t;I)[Lr8/p;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public J(Lr8/t;I)[Lr8/p;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance v1, Lq8/a$a;

    .line 11
    .line 12
    invoke-direct {v1, p0, p1, p2}, Lq8/a$a;-><init>(Lq8/a;[BI)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0, v1}, Lq8/a;->y(Ljava/util/List;Lq8/a$e;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lq8/a;->p0(Ljava/util/List;)[Lr8/p;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public K(Lr8/l;)Lr8/k;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/L$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Ls8/L$a;-><init>([B)V

    .line 8
    .line 9
    .line 10
    const-string p1, "SamrQueryInformationGroup[1]"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ls8/M;

    .line 17
    .line 18
    invoke-virtual {p1}, Ls8/M;->j()Le8/d;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lt8/u;

    .line 23
    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    return-object p1

    .line 28
    :cond_0
    new-instance v6, Lr8/k;

    .line 29
    .line 30
    invoke-virtual {p1}, Lt8/u;->j()LD8/c$a;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p0, v0}, LE8/a;->i(LD8/c;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1}, Lt8/u;->h()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    invoke-virtual {p1}, Lt8/u;->i()J

    .line 43
    .line 44
    .line 45
    move-result-wide v3

    .line 46
    invoke-virtual {p1}, Lt8/u;->g()LD8/c$a;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p0, p1}, LE8/a;->i(LD8/c;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    move-object v0, v6

    .line 55
    invoke-direct/range {v0 .. v5}, Lr8/k;-><init>(Ljava/lang/String;IJLjava/lang/String;)V

    .line 56
    .line 57
    .line 58
    return-object v6
.end method

.method public L(Lr8/e;)[Lr8/p;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const v0, 0xffff

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, v0}, Lq8/a;->M(Lr8/e;I)[Lr8/p;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public M(Lr8/e;I)[Lr8/p;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance v1, Lq8/a$c;

    .line 11
    .line 12
    invoke-direct {v1, p0, p1, p2}, Lq8/a$c;-><init>(Lq8/a;[BI)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0, v1}, Lq8/a;->y(Ljava/util/List;Lq8/a$e;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lq8/a;->p0(Ljava/util/List;)[Lr8/p;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public N(Lr8/v;)[Lr8/o;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/o;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Ls8/o;-><init>([B)V

    .line 8
    .line 9
    .line 10
    const-string p1, "GetGroupsForUser"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ls8/p;

    .line 17
    .line 18
    invoke-virtual {p1}, Ls8/p;->i()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0, p1}, Lq8/a;->n0(Ljava/util/List;)[Lr8/o;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public O(Lr8/l;)[Lr8/o;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/s;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Ls8/s;-><init>([B)V

    .line 8
    .line 9
    .line 10
    const-string p1, "GetMembersForGroup"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ls8/t;

    .line 17
    .line 18
    invoke-virtual {p1}, Ls8/t;->i()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0, p1}, Lq8/a;->n0(Ljava/util/List;)[Lr8/o;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public P(Lr8/b;)[Lc8/b;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/q;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Ls8/q;-><init>([B)V

    .line 8
    .line 9
    .line 10
    const-string p1, "SamrGetMembersInAlias"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ls8/r;

    .line 17
    .line 18
    invoke-virtual {p1}, Ls8/r;->i()[LD8/a;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0, p1}, LE8/a;->h([LD8/a;)[Lc8/b;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public Q(Lr8/t;Ljava/lang/String;)Lc8/b;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/u;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p2}, LD8/c$a;->j(Ljava/lang/String;)LD8/c$a;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-direct {v0, p1, p2}, Ls8/u;-><init>([BLD8/c$a;)V

    .line 12
    .line 13
    .line 14
    const-string p1, "SamrLookupDomainInSamServer"

    .line 15
    .line 16
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Ls8/v;

    .line 21
    .line 22
    invoke-virtual {p1}, Ls8/v;->i()LD8/a;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0, p1}, LE8/a;->f(LD8/a;)Lc8/b;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public R(Lc8/a;)[B
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v4, 0x1

    .line 2
    const/4 v5, 0x1

    .line 3
    const/4 v2, 0x1

    .line 4
    const/4 v3, 0x1

    .line 5
    move-object v0, p0

    .line 6
    move-object v1, p1

    .line 7
    invoke-virtual/range {v0 .. v5}, Lq8/a;->S(Lc8/a;ZZZZ)[B

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public S(Lc8/a;ZZZZ)[B
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    or-int/lit8 p2, p2, 0x2

    .line 4
    .line 5
    :cond_0
    if-eqz p4, :cond_1

    .line 6
    .line 7
    or-int/lit8 p2, p2, 0x4

    .line 8
    .line 9
    :cond_1
    if-eqz p5, :cond_2

    .line 10
    .line 11
    or-int/lit8 p2, p2, 0x8

    .line 12
    .line 13
    :cond_2
    new-instance p3, Ls8/P;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {p3, p1, p2}, Ls8/P;-><init>([BI)V

    .line 20
    .line 21
    .line 22
    const-string p1, "SamrQuerySecurityObject"

    .line 23
    .line 24
    invoke-virtual {p0, p3, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Ls8/Q;

    .line 29
    .line 30
    invoke-virtual {p1}, Ls8/Q;->i()Lt8/z;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p0, p1}, Lq8/a;->q0(Lt8/z;)[B

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method

.method public T(Lr8/v;)Lr8/u;
    .locals 48
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    new-instance v0, Ls8/N$a;

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p1}, LE8/a;->d(Lc8/a;)[B

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-direct {v0, v2}, Ls8/N$a;-><init>([B)V

    .line 10
    .line 11
    .line 12
    const-string v2, "SamrQueryInformationUser[21]"

    .line 13
    .line 14
    invoke-virtual {v1, v0, v2}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ls8/O;

    .line 19
    .line 20
    invoke-virtual {v0}, Ls8/O;->j()Le8/d;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lt8/B;

    .line 25
    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    return-object v0

    .line 30
    :cond_0
    :try_start_0
    new-instance v46, Lr8/u;

    .line 31
    .line 32
    invoke-virtual {v0}, Lt8/B;->p()J

    .line 33
    .line 34
    .line 35
    move-result-wide v3

    .line 36
    invoke-virtual {v0}, Lt8/B;->o()J

    .line 37
    .line 38
    .line 39
    move-result-wide v5

    .line 40
    invoke-virtual {v0}, Lt8/B;->z()J

    .line 41
    .line 42
    .line 43
    move-result-wide v7

    .line 44
    invoke-virtual {v0}, Lt8/B;->g()J

    .line 45
    .line 46
    .line 47
    move-result-wide v9

    .line 48
    invoke-virtual {v0}, Lt8/B;->x()J

    .line 49
    .line 50
    .line 51
    move-result-wide v11

    .line 52
    invoke-virtual {v0}, Lt8/B;->A()J

    .line 53
    .line 54
    .line 55
    move-result-wide v13

    .line 56
    invoke-virtual {v0}, Lt8/B;->K()LD8/c$a;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v1, v2}, LE8/a;->i(LD8/c;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v15

    .line 64
    invoke-virtual {v0}, Lt8/B;->l()LD8/c$a;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v1, v2}, LE8/a;->i(LD8/c;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v16

    .line 72
    invoke-virtual {v0}, Lt8/B;->m()LD8/c$a;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-virtual {v1, v2}, LE8/a;->i(LD8/c;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v17

    .line 80
    invoke-virtual {v0}, Lt8/B;->n()LD8/c$a;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-virtual {v1, v2}, LE8/a;->i(LD8/c;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v18

    .line 88
    invoke-virtual {v0}, Lt8/B;->F()LD8/c$a;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {v1, v2}, LE8/a;->i(LD8/c;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v19

    .line 96
    invoke-virtual {v0}, Lt8/B;->E()LD8/c$a;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-virtual {v1, v2}, LE8/a;->i(LD8/c;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v20

    .line 104
    invoke-virtual {v0}, Lt8/B;->h()LD8/c$a;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-virtual {v1, v2}, LE8/a;->i(LD8/c;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v21

    .line 112
    invoke-virtual {v0}, Lt8/B;->M()LD8/c$a;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-virtual {v1, v2}, LE8/a;->i(LD8/c;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v22

    .line 120
    invoke-virtual {v0}, Lt8/B;->I()LD8/c$a;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    invoke-virtual {v1, v2}, LE8/a;->i(LD8/c;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v23

    .line 128
    invoke-virtual {v0}, Lt8/B;->w()LD8/c$a;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-virtual {v1, v2}, LE8/a;->i(LD8/c;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v24

    .line 136
    invoke-virtual {v0}, Lt8/B;->q()LD8/b;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    invoke-virtual {v2}, LD8/b;->g()[I

    .line 141
    .line 142
    .line 143
    move-result-object v25

    .line 144
    invoke-virtual {v0}, Lt8/B;->u()LD8/b;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    invoke-virtual {v2}, LD8/b;->g()[I

    .line 149
    .line 150
    .line 151
    move-result-object v26

    .line 152
    invoke-virtual {v0}, Lt8/B;->C()LD8/c$a;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    invoke-virtual {v2}, LD8/c;->h()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v27

    .line 160
    invoke-virtual {v0}, Lt8/B;->G()Lt8/z;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    invoke-virtual {v1, v2}, Lq8/a;->q0(Lt8/z;)[B

    .line 165
    .line 166
    .line 167
    move-result-object v28

    .line 168
    invoke-virtual {v0}, Lt8/B;->J()J

    .line 169
    .line 170
    .line 171
    move-result-wide v29

    .line 172
    invoke-virtual {v0}, Lt8/B;->B()J

    .line 173
    .line 174
    .line 175
    move-result-wide v31

    .line 176
    invoke-virtual {v0}, Lt8/B;->H()J

    .line 177
    .line 178
    .line 179
    move-result-wide v33

    .line 180
    invoke-virtual {v0}, Lt8/B;->L()J

    .line 181
    .line 182
    .line 183
    move-result-wide v35

    .line 184
    invoke-virtual {v0}, Lt8/B;->t()Lt8/v;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    invoke-virtual {v1, v2}, Lq8/a;->o0(Lt8/v;)Lr8/m;

    .line 189
    .line 190
    .line 191
    move-result-object v37

    .line 192
    invoke-virtual {v0}, Lt8/B;->i()I

    .line 193
    .line 194
    .line 195
    move-result v38

    .line 196
    invoke-virtual {v0}, Lt8/B;->s()I

    .line 197
    .line 198
    .line 199
    move-result v39

    .line 200
    invoke-virtual {v0}, Lt8/B;->k()I

    .line 201
    .line 202
    .line 203
    move-result v40

    .line 204
    invoke-virtual {v0}, Lt8/B;->j()I

    .line 205
    .line 206
    .line 207
    move-result v41

    .line 208
    invoke-virtual {v0}, Lt8/B;->r()C

    .line 209
    .line 210
    .line 211
    move-result v2

    .line 212
    const/16 v42, 0x0

    .line 213
    .line 214
    const/16 v43, 0x1

    .line 215
    .line 216
    if-eqz v2, :cond_1

    .line 217
    .line 218
    const/16 v44, 0x1

    .line 219
    .line 220
    goto :goto_0

    .line 221
    :cond_1
    const/16 v44, 0x0

    .line 222
    .line 223
    :goto_0
    invoke-virtual {v0}, Lt8/B;->v()C

    .line 224
    .line 225
    .line 226
    move-result v2

    .line 227
    if-eqz v2, :cond_2

    .line 228
    .line 229
    const/16 v45, 0x1

    .line 230
    .line 231
    goto :goto_1

    .line 232
    :cond_2
    const/16 v45, 0x0

    .line 233
    .line 234
    :goto_1
    invoke-virtual {v0}, Lt8/B;->y()C

    .line 235
    .line 236
    .line 237
    move-result v2

    .line 238
    if-eqz v2, :cond_3

    .line 239
    .line 240
    const/16 v47, 0x1

    .line 241
    .line 242
    goto :goto_2

    .line 243
    :cond_3
    const/16 v47, 0x0

    .line 244
    .line 245
    :goto_2
    invoke-virtual {v0}, Lt8/B;->D()C

    .line 246
    .line 247
    .line 248
    move-result v0

    .line 249
    if-eqz v0, :cond_4

    .line 250
    .line 251
    const/4 v0, 0x1

    .line 252
    goto :goto_3

    .line 253
    :cond_4
    const/4 v0, 0x0

    .line 254
    :goto_3
    move-object/from16 v2, v46

    .line 255
    .line 256
    move/from16 v42, v44

    .line 257
    .line 258
    move/from16 v43, v45

    .line 259
    .line 260
    move/from16 v44, v47

    .line 261
    .line 262
    move/from16 v45, v0

    .line 263
    .line 264
    invoke-direct/range {v2 .. v45}, Lr8/u;-><init>(JJJJJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[I[ILjava/lang/String;[BJJJJLr8/m;IIIIZZZZ)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    .line 265
    .line 266
    .line 267
    return-object v46

    .line 268
    :catch_0
    move-exception v0

    .line 269
    goto :goto_4

    .line 270
    :catch_1
    move-exception v0

    .line 271
    :goto_4
    new-instance v2, Ljava/rmi/UnmarshalException;

    .line 272
    .line 273
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v3

    .line 277
    invoke-direct {v2, v3, v0}, Ljava/rmi/UnmarshalException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 278
    .line 279
    .line 280
    throw v2
.end method

.method public U(Lr8/e;)[Lr8/p;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lq8/a;->V(Lr8/e;I)[Lr8/p;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public V(Lr8/e;I)[Lr8/p;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const v0, 0xffff

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, p2, v0}, Lq8/a;->W(Lr8/e;II)[Lr8/p;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public W(Lr8/e;II)[Lr8/p;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance v1, Lq8/a$d;

    .line 11
    .line 12
    invoke-direct {v1, p0, p1, p2, p3}, Lq8/a$d;-><init>(Lq8/a;[BII)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0, v1}, Lq8/a;->y(Ljava/util/List;Lq8/a$e;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lq8/a;->p0(Ljava/util/List;)[Lr8/p;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public varargs X(Lr8/e;[Ljava/lang/String;)[Lr8/r;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/y;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p2}, LE8/a;->e([Ljava/lang/String;)[LD8/c$a;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-direct {v0, p1, p2}, Ls8/y;-><init>([B[LD8/c$a;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x3

    .line 15
    new-array p1, p1, [Lh8/a;

    .line 16
    .line 17
    sget-object p2, Lh8/a;->b:Lh8/a;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    aput-object p2, p1, v1

    .line 21
    .line 22
    sget-object p2, Lh8/a;->bs:Lh8/a;

    .line 23
    .line 24
    const/4 v2, 0x1

    .line 25
    aput-object p2, p1, v2

    .line 26
    .line 27
    sget-object p2, Lh8/a;->ks:Lh8/a;

    .line 28
    .line 29
    const/4 v3, 0x2

    .line 30
    aput-object p2, p1, v3

    .line 31
    .line 32
    const-string p2, "SamrLookupNamesInDomain"

    .line 33
    .line 34
    invoke-virtual {p0, v0, p2, p1}, LE8/a;->b(Lg8/f;Ljava/lang/String;[Lh8/a;)Lg8/g;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Ls8/z;

    .line 39
    .line 40
    invoke-virtual {p1}, Ls8/z;->i()Lt8/A;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {p2}, Lt8/A;->g()[J

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    if-nez p2, :cond_0

    .line 49
    .line 50
    new-array p2, v1, [J

    .line 51
    .line 52
    :cond_0
    invoke-virtual {p1}, Ls8/z;->j()Lt8/A;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1}, Lt8/A;->g()[J

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    if-nez p1, :cond_1

    .line 61
    .line 62
    new-array p1, v1, [J

    .line 63
    .line 64
    :cond_1
    array-length v0, p2

    .line 65
    array-length v4, p1

    .line 66
    if-ne v0, v4, :cond_4

    .line 67
    .line 68
    array-length v0, p2

    .line 69
    new-array v3, v0, [Lr8/r;

    .line 70
    .line 71
    :goto_0
    if-ge v1, v0, :cond_3

    .line 72
    .line 73
    aget-wide v4, p2, v1

    .line 74
    .line 75
    const-wide/16 v6, 0x0

    .line 76
    .line 77
    cmp-long v8, v4, v6

    .line 78
    .line 79
    if-nez v8, :cond_2

    .line 80
    .line 81
    const/4 v4, 0x0

    .line 82
    aput-object v4, v3, v1

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_2
    new-instance v6, Lr8/r;

    .line 86
    .line 87
    aget-wide v7, p1, v1

    .line 88
    .line 89
    long-to-int v8, v7

    .line 90
    invoke-direct {v6, v4, v5, v8}, Lr8/r;-><init>(JI)V

    .line 91
    .line 92
    .line 93
    aput-object v6, v3, v1

    .line 94
    .line 95
    :goto_1
    add-int/2addr v1, v2

    .line 96
    goto :goto_0

    .line 97
    :cond_3
    return-object v3

    .line 98
    :cond_4
    new-instance v0, Ljava/rmi/UnmarshalException;

    .line 99
    .line 100
    array-length p2, p2

    .line 101
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    array-length p1, p1

    .line 106
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    new-array v3, v3, [Ljava/lang/Object;

    .line 111
    .line 112
    aput-object p2, v3, v1

    .line 113
    .line 114
    aput-object p1, v3, v2

    .line 115
    .line 116
    const-string p1, "Expected RelativeIds.length == Uses.length but %d != %d"

    .line 117
    .line 118
    invoke-static {p1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-direct {v0, p1}, Ljava/rmi/UnmarshalException;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    throw v0
.end method

.method public varargs Y(Lr8/e;[J)[Lr8/q;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/w;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1, p2}, Ls8/w;-><init>([B[J)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x3

    .line 11
    new-array p1, p1, [Lh8/a;

    .line 12
    .line 13
    sget-object v1, Lh8/a;->b:Lh8/a;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    aput-object v1, p1, v2

    .line 17
    .line 18
    sget-object v1, Lh8/a;->bs:Lh8/a;

    .line 19
    .line 20
    const/4 v3, 0x1

    .line 21
    aput-object v1, p1, v3

    .line 22
    .line 23
    sget-object v1, Lh8/a;->ks:Lh8/a;

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    aput-object v1, p1, v4

    .line 27
    .line 28
    const-string v1, "SamrLookupIdsInDomain"

    .line 29
    .line 30
    invoke-virtual {p0, v0, v1, p1}, LE8/a;->b(Lg8/f;Ljava/lang/String;[Lh8/a;)Lg8/g;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Ls8/x;

    .line 35
    .line 36
    invoke-virtual {p1}, Ls8/x;->i()Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p1}, Ls8/x;->j()Lt8/A;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1}, Lt8/A;->g()[J

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-nez p1, :cond_0

    .line 49
    .line 50
    new-array p1, v2, [J

    .line 51
    .line 52
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    new-array v1, v1, [Lr8/q;

    .line 57
    .line 58
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    if-ge v2, v4, :cond_2

    .line 63
    .line 64
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    check-cast v4, LD8/c;

    .line 69
    .line 70
    invoke-virtual {p0, v4}, LE8/a;->i(LD8/c;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    if-nez v4, :cond_1

    .line 75
    .line 76
    const/4 v4, 0x0

    .line 77
    aput-object v4, v1, v2

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_1
    new-instance v5, Lr8/q;

    .line 81
    .line 82
    aget-wide v6, p2, v2

    .line 83
    .line 84
    aget-wide v8, p1, v2

    .line 85
    .line 86
    long-to-int v9, v8

    .line 87
    invoke-direct {v5, v6, v7, v4, v9}, Lr8/q;-><init>(JLjava/lang/String;I)V

    .line 88
    .line 89
    .line 90
    aput-object v5, v1, v2

    .line 91
    .line 92
    :goto_1
    add-int/2addr v2, v3

    .line 93
    goto :goto_0

    .line 94
    :cond_2
    return-object v1
.end method

.method public Z(Lr8/e;J)Lr8/b;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const v0, 0x2000c

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, p2, p3, v0}, Lq8/a;->a0(Lr8/e;JI)Lr8/b;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public a0(Lr8/e;JI)Lr8/b;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/A;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1, p4, p2, p3}, Ls8/A;-><init>([BIJ)V

    .line 8
    .line 9
    .line 10
    const-string p1, "SamrOpenAlias"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lg8/d;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lq8/a;->k0(Lg8/d;)Lr8/b;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public b0(Lr8/t;Lc8/b;)Lr8/e;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/high16 v0, 0x2000000

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, v0}, Lq8/a;->c0(Lr8/t;Lc8/b;I)Lr8/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c0(Lr8/t;Lc8/b;I)Lr8/e;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/B;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p2}, LE8/a;->l(Lc8/b;)LD8/a;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-direct {v0, p1, p3, p2}, Ls8/B;-><init>([BILD8/a;)V

    .line 12
    .line 13
    .line 14
    const-string p1, "SamrOpenDomain"

    .line 15
    .line 16
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lg8/d;

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lq8/a;->l0(Lg8/d;)Lr8/e;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public d0(Lr8/e;J)Lr8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/high16 v0, 0x2000000

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, v0}, Lq8/a;->e0(Lr8/e;JI)Lr8/l;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public e0(Lr8/e;JI)Lr8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/C;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1, p4, p2, p3}, Ls8/C;-><init>([BIJ)V

    .line 8
    .line 9
    .line 10
    const-string p1, "SamrOpenGroupRequest"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lg8/d;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lq8/a;->m0(Lg8/d;)Lr8/l;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public f0()Lr8/t;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lq8/a;->g0(Ljava/lang/String;)Lr8/t;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public g0(Ljava/lang/String;)Lr8/t;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/high16 v0, 0x2000000

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lq8/a;->h0(Ljava/lang/String;I)Lr8/t;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public h0(Ljava/lang/String;I)Lr8/t;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->r(Ljava/lang/String;)LD8/d$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1, p2}, Ls8/b;-><init>(LD8/d$b;I)V

    .line 8
    .line 9
    .line 10
    const-string p1, "SamrConnect2"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lg8/d;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lq8/a;->r0(Lg8/d;)Lr8/t;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public i0(Lr8/e;J)Lr8/v;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const v0, 0x2011b

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, p2, p3, v0}, Lq8/a;->j0(Lr8/e;JI)Lr8/v;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public j0(Lr8/e;JI)Lr8/v;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/D;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1, p4, p2, p3}, Ls8/D;-><init>([BIJ)V

    .line 8
    .line 9
    .line 10
    const-string p1, "SamrOpenUserRequest"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lg8/d;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lq8/a;->s0(Lg8/d;)Lr8/v;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public final k0(Lg8/d;)Lr8/b;
    .locals 1

    .line 1
    new-instance v0, Lr8/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Lg8/d;->i()[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lr8/b;-><init>([B)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final l0(Lg8/d;)Lr8/e;
    .locals 1

    .line 1
    new-instance v0, Lr8/e;

    .line 2
    .line 3
    invoke-virtual {p1}, Lg8/d;->i()[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lr8/e;-><init>([B)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final m0(Lg8/d;)Lr8/l;
    .locals 1

    .line 1
    new-instance v0, Lr8/l;

    .line 2
    .line 3
    invoke-virtual {p1}, Lg8/d;->i()[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lr8/l;-><init>([B)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final n0(Ljava/util/List;)[Lr8/o;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lt8/k;",
            ">;)[",
            "Lr8/o;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    new-array p1, v0, [Lr8/o;

    .line 5
    .line 6
    return-object p1

    .line 7
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    new-array v2, v1, [Lr8/o;

    .line 12
    .line 13
    :goto_0
    if-ge v0, v1, :cond_2

    .line 14
    .line 15
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Lt8/k;

    .line 20
    .line 21
    if-nez v3, :cond_1

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    aput-object v3, v2, v0

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    new-instance v4, Lr8/o;

    .line 28
    .line 29
    invoke-virtual {v3}, Lt8/k;->h()I

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    int-to-long v5, v5

    .line 34
    invoke-virtual {v3}, Lt8/k;->g()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    invoke-direct {v4, v5, v6, v3}, Lr8/o;-><init>(JI)V

    .line 39
    .line 40
    .line 41
    aput-object v4, v2, v0

    .line 42
    .line 43
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    return-object v2
.end method

.method public final o0(Lt8/v;)Lr8/m;
    .locals 1

    .line 1
    new-instance v0, Lr8/m;

    .line 2
    .line 3
    invoke-virtual {p1}, Lt8/v;->g()[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lr8/m;-><init>([B)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final p0(Ljava/util/List;)[Lr8/p;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lt8/x;",
            ">;)[",
            "Lr8/p;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-array v0, v0, [Lr8/p;

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lt8/x;

    .line 23
    .line 24
    if-nez v2, :cond_0

    .line 25
    .line 26
    add-int/lit8 v2, v1, 0x1

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    aput-object v3, v0, v1

    .line 30
    .line 31
    move v1, v2

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    add-int/lit8 v3, v1, 0x1

    .line 34
    .line 35
    new-instance v4, Lr8/p;

    .line 36
    .line 37
    invoke-virtual {v2}, Lt8/x;->h()I

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    int-to-long v5, v5

    .line 42
    invoke-virtual {v2}, Lt8/x;->g()LD8/c$a;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v2}, LD8/c;->h()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-direct {v4, v5, v6, v2}, Lr8/p;-><init>(JLjava/lang/String;)V

    .line 51
    .line 52
    .line 53
    aput-object v4, v0, v1

    .line 54
    .line 55
    move v1, v3

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    return-object v0
.end method

.method public final q0(Lt8/z;)[B
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    invoke-virtual {p1}, Lt8/z;->g()[B

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final r0(Lg8/d;)Lr8/t;
    .locals 1

    .line 1
    new-instance v0, Lr8/t;

    .line 2
    .line 3
    invoke-virtual {p1}, Lg8/d;->i()[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lr8/t;-><init>([B)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final s0(Lg8/d;)Lr8/v;
    .locals 1

    .line 1
    new-instance v0, Lr8/v;

    .line 2
    .line 3
    invoke-virtual {p1}, Lg8/d;->i()[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Lr8/v;-><init>([B)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public x(Lc8/a;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Ls8/a;-><init>([B)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, LE8/a;->a(Lg8/f;)Lg8/g;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lg8/d;

    .line 15
    .line 16
    sget-object v0, Lh8/a;->b:Lh8/a;

    .line 17
    .line 18
    invoke-virtual {p1}, Lg8/g;->f()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {v0, v1}, Lh8/a;->c(I)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    return p1

    .line 30
    :cond_0
    sget-object v0, Lh8/a;->ds:Lh8/a;

    .line 31
    .line 32
    invoke-virtual {p1}, Lg8/g;->f()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    invoke-virtual {v0, v1}, Lh8/a;->c(I)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    const/4 p1, 0x0

    .line 43
    return p1

    .line 44
    :cond_1
    new-instance v0, Lb8/f;

    .line 45
    .line 46
    const-string v1, "SamrCloseHandle"

    .line 47
    .line 48
    invoke-virtual {p1}, Lg8/g;->f()I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    invoke-direct {v0, v1, p1}, Lb8/f;-><init>(Ljava/lang/String;I)V

    .line 53
    .line 54
    .line 55
    throw v0
.end method

.method public final y(Ljava/util/List;Lq8/a$e;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "TT;>;",
            "Lq8/a$e;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2, v0}, Lq8/a$e;->a(I)Ls8/j;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0}, Lg8/g;->f()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-virtual {v0}, Ls8/j;->k()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    invoke-virtual {v0}, Ls8/j;->i()Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    sget-object v4, Lh8/a;->dd:Lh8/a;

    .line 19
    .line 20
    invoke-virtual {v4, v1}, Lh8/a;->c(I)Z

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    if-nez v5, :cond_1

    .line 25
    .line 26
    sget-object v5, Lh8/a;->cd:Lh8/a;

    .line 27
    .line 28
    invoke-virtual {v5, v1}, Lh8/a;->c(I)Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-nez v5, :cond_1

    .line 33
    .line 34
    sget-object v5, Lh8/a;->b:Lh8/a;

    .line 35
    .line 36
    invoke-virtual {v5, v1}, Lh8/a;->c(I)Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_0

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_0
    new-instance p1, Lb8/f;

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-direct {p1, p2, v1}, Lb8/f;-><init>(Ljava/lang/String;I)V

    .line 54
    .line 55
    .line 56
    throw p1

    .line 57
    :cond_1
    :goto_1
    if-eqz v3, :cond_2

    .line 58
    .line 59
    invoke-interface {p1, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 60
    .line 61
    .line 62
    :cond_2
    invoke-virtual {v4, v1}, Lh8/a;->c(I)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_3

    .line 67
    .line 68
    move v0, v2

    .line 69
    goto :goto_0

    .line 70
    :cond_3
    return-void
.end method

.method public z(Lr8/b;)Lr8/a;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/G$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE8/a;->d(Lc8/a;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Ls8/G$a;-><init>([B)V

    .line 8
    .line 9
    .line 10
    const-string p1, "SamrQueryInformationAlias[1]"

    .line 11
    .line 12
    invoke-virtual {p0, v0, p1}, LE8/a;->c(Lg8/f;Ljava/lang/String;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ls8/H;

    .line 17
    .line 18
    invoke-virtual {p1}, Ls8/H;->j()Le8/d;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lt8/l;

    .line 23
    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    return-object p1

    .line 28
    :cond_0
    new-instance v0, Lr8/a;

    .line 29
    .line 30
    invoke-virtual {p1}, Lt8/l;->i()LD8/c$a;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {p0, v1}, LE8/a;->i(LD8/c;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1}, Lt8/l;->h()J

    .line 39
    .line 40
    .line 41
    move-result-wide v2

    .line 42
    invoke-virtual {p1}, Lt8/l;->g()LD8/c$a;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p0, p1}, LE8/a;->i(LD8/c;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-direct {v0, v1, v2, v3, p1}, Lr8/a;-><init>(Ljava/lang/String;JLjava/lang/String;)V

    .line 51
    .line 52
    .line 53
    return-object v0
.end method
