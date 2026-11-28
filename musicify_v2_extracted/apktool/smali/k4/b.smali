.class public final Lk4/b;
.super Lde/f;
.source "MusicApp"


# direct methods
.method public static h1(LC3/K;)Lk4/a;
    .locals 8

    .line 1
    invoke-virtual {p0}, LC3/K;->v()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, LC3/K;->v()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, LC3/K;->u()J

    .line 16
    .line 17
    .line 18
    move-result-wide v3

    .line 19
    invoke-virtual {p0}, LC3/K;->u()J

    .line 20
    .line 21
    .line 22
    move-result-wide v5

    .line 23
    iget-object v0, p0, LC3/K;->a:[B

    .line 24
    .line 25
    iget v7, p0, LC3/K;->b:I

    .line 26
    .line 27
    iget p0, p0, LC3/K;->c:I

    .line 28
    .line 29
    invoke-static {v0, v7, p0}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    new-instance v0, Lk4/a;

    .line 34
    .line 35
    invoke-direct/range {v0 .. v7}, Lk4/a;-><init>(Ljava/lang/String;Ljava/lang/String;JJ[B)V

    .line 36
    .line 37
    .line 38
    return-object v0
.end method


# virtual methods
.method public final K0(Li4/a;Ljava/nio/ByteBuffer;)Lz3/z;
    .locals 1

    .line 1
    new-instance p0, Lz3/z;

    .line 2
    .line 3
    new-instance p1, LC3/K;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->array()[B

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p2}, Ljava/nio/Buffer;->limit()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    invoke-direct {p1, v0, p2}, LC3/K;-><init>([BI)V

    .line 14
    .line 15
    .line 16
    invoke-static {p1}, Lk4/b;->h1(LC3/K;)Lk4/a;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const/4 p2, 0x1

    .line 21
    new-array p2, p2, [Lz3/z$a;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    aput-object p1, p2, v0

    .line 25
    .line 26
    invoke-direct {p0, p2}, Lz3/z;-><init>([Lz3/z$a;)V

    .line 27
    .line 28
    .line 29
    return-object p0
.end method
