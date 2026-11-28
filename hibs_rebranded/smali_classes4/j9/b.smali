.class public Lj9/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ljava/util/Vector;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/Vector;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, v1}, Ljava/util/Vector;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lj9/b;->a:Ljava/util/Vector;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a(Lj9/b;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lj9/b;->a:Ljava/util/Vector;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget-object v2, p1, Lj9/b;->a:Ljava/util/Vector;

    .line 8
    .line 9
    invoke-virtual {v2}, Ljava/util/Vector;->size()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    add-int/2addr v1, v2

    .line 14
    invoke-virtual {v0, v1}, Ljava/util/Vector;->ensureCapacity(I)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    :goto_0
    iget-object v1, p1, Lj9/b;->a:Ljava/util/Vector;

    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/util/Vector;->size()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-lt v0, v1, :cond_0

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    iget-object v1, p0, Lj9/b;->a:Ljava/util/Vector;

    .line 28
    .line 29
    iget-object v2, p1, Lj9/b;->a:Ljava/util/Vector;

    .line 30
    .line 31
    invoke-virtual {v2, v0}, Ljava/util/Vector;->elementAt(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v1, v2}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    add-int/lit8 v0, v0, 0x1

    .line 39
    .line 40
    goto :goto_0
.end method

.method public final b([BLj9/k;)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lj9/k;->e()Ljava/io/OutputStream;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/io/DataOutputStream;

    .line 6
    .line 7
    array-length v1, p1

    .line 8
    const/16 v2, 0x400

    .line 9
    .line 10
    if-le v1, v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, Lj9/b;->e([BLj9/k;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x1

    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    const/4 v4, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v4, 0x0

    .line 23
    :goto_0
    const/4 v5, 0x0

    .line 24
    const/4 v6, 0x0

    .line 25
    :goto_1
    const/16 v7, 0x5c

    .line 26
    .line 27
    const/16 v8, 0x22

    .line 28
    .line 29
    if-lt v5, v1, :cond_8

    .line 30
    .line 31
    if-eqz v4, :cond_2

    .line 32
    .line 33
    invoke-virtual {v0, v8}, Ljava/io/DataOutputStream;->write(I)V

    .line 34
    .line 35
    .line 36
    :cond_2
    if-eqz v6, :cond_6

    .line 37
    .line 38
    :goto_2
    if-lt v2, v1, :cond_3

    .line 39
    .line 40
    goto :goto_3

    .line 41
    :cond_3
    aget-byte p2, p1, v2

    .line 42
    .line 43
    if-eq p2, v8, :cond_4

    .line 44
    .line 45
    if-ne p2, v7, :cond_5

    .line 46
    .line 47
    :cond_4
    invoke-virtual {v0, v7}, Ljava/io/DataOutputStream;->write(I)V

    .line 48
    .line 49
    .line 50
    :cond_5
    invoke-virtual {v0, p2}, Ljava/io/DataOutputStream;->write(I)V

    .line 51
    .line 52
    .line 53
    add-int/lit8 v2, v2, 0x1

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_6
    invoke-virtual {v0, p1}, Ljava/io/OutputStream;->write([B)V

    .line 57
    .line 58
    .line 59
    :goto_3
    if-eqz v4, :cond_7

    .line 60
    .line 61
    invoke-virtual {v0, v8}, Ljava/io/DataOutputStream;->write(I)V

    .line 62
    .line 63
    .line 64
    :cond_7
    return-void

    .line 65
    :cond_8
    aget-byte v9, p1, v5

    .line 66
    .line 67
    if-eqz v9, :cond_e

    .line 68
    .line 69
    const/16 v10, 0xd

    .line 70
    .line 71
    if-eq v9, v10, :cond_e

    .line 72
    .line 73
    const/16 v10, 0xa

    .line 74
    .line 75
    if-eq v9, v10, :cond_e

    .line 76
    .line 77
    and-int/lit16 v10, v9, 0xff

    .line 78
    .line 79
    const/16 v11, 0x7f

    .line 80
    .line 81
    if-le v10, v11, :cond_9

    .line 82
    .line 83
    goto :goto_6

    .line 84
    :cond_9
    const/16 v11, 0x2a

    .line 85
    .line 86
    if-eq v9, v11, :cond_a

    .line 87
    .line 88
    const/16 v11, 0x25

    .line 89
    .line 90
    if-eq v9, v11, :cond_a

    .line 91
    .line 92
    const/16 v11, 0x28

    .line 93
    .line 94
    if-eq v9, v11, :cond_a

    .line 95
    .line 96
    const/16 v11, 0x29

    .line 97
    .line 98
    if-eq v9, v11, :cond_a

    .line 99
    .line 100
    const/16 v11, 0x7b

    .line 101
    .line 102
    if-eq v9, v11, :cond_a

    .line 103
    .line 104
    if-eq v9, v8, :cond_a

    .line 105
    .line 106
    if-eq v9, v7, :cond_a

    .line 107
    .line 108
    const/16 v11, 0x20

    .line 109
    .line 110
    if-gt v10, v11, :cond_d

    .line 111
    .line 112
    :cond_a
    if-eq v9, v8, :cond_c

    .line 113
    .line 114
    if-ne v9, v7, :cond_b

    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_b
    const/4 v4, 0x1

    .line 118
    goto :goto_5

    .line 119
    :cond_c
    :goto_4
    const/4 v4, 0x1

    .line 120
    const/4 v6, 0x1

    .line 121
    :cond_d
    :goto_5
    add-int/lit8 v5, v5, 0x1

    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_e
    :goto_6
    invoke-virtual {p0, p1, p2}, Lj9/b;->e([BLj9/k;)V

    .line 125
    .line 126
    .line 127
    return-void
.end method

.method public final c(Lj9/h;Lj9/k;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lj9/h;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p2, v0}, Lj9/b;->f(Lj9/k;I)Ljava/io/OutputStream;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-interface {p1, p2}, Lj9/h;->writeTo(Ljava/io/OutputStream;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final d(Ljava/io/ByteArrayOutputStream;Lj9/k;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/io/ByteArrayOutputStream;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p2, v0}, Lj9/b;->f(Lj9/k;I)Ljava/io/OutputStream;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p1, p2}, Ljava/io/ByteArrayOutputStream;->writeTo(Ljava/io/OutputStream;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final e([BLj9/k;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lj9/l;
        }
    .end annotation

    .line 1
    array-length v0, p1

    .line 2
    invoke-virtual {p0, p2, v0}, Lj9/b;->f(Lj9/k;I)Ljava/io/OutputStream;

    .line 3
    .line 4
    .line 5
    move-result-object p2

    .line 6
    invoke-virtual {p2, p1}, Ljava/io/OutputStream;->write([B)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final f(Lj9/k;I)Ljava/io/OutputStream;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lj9/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lj9/k;->e()Ljava/io/OutputStream;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/io/DataOutputStream;

    .line 6
    .line 7
    invoke-virtual {p1}, Lj9/k;->p()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/16 v2, 0x7b

    .line 12
    .line 13
    invoke-virtual {v0, v2}, Ljava/io/DataOutputStream;->write(I)V

    .line 14
    .line 15
    .line 16
    invoke-static {p2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {v0, p2}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    const-string p2, "+}\r\n"

    .line 26
    .line 27
    invoke-virtual {v0, p2}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const-string p2, "}\r\n"

    .line 32
    .line 33
    invoke-virtual {v0, p2}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    invoke-virtual {v0}, Ljava/io/DataOutputStream;->flush()V

    .line 37
    .line 38
    .line 39
    if-nez v1, :cond_3

    .line 40
    .line 41
    :goto_1
    invoke-virtual {p1}, Lj9/k;->l()Lj9/m;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-virtual {p2}, Lj9/m;->g()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_1
    invoke-virtual {p2}, Lj9/m;->k()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-nez v1, :cond_2

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_2
    new-instance p1, Lj9/i;

    .line 60
    .line 61
    invoke-direct {p1, p2}, Lj9/i;-><init>(Lj9/m;)V

    .line 62
    .line 63
    .line 64
    throw p1

    .line 65
    :cond_3
    :goto_2
    return-object v0
.end method

.method public g(Lj9/k;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lj9/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lj9/b;->a:Ljava/util/Vector;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-virtual {p1}, Lj9/k;->e()Ljava/io/OutputStream;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Ljava/io/DataOutputStream;

    .line 17
    .line 18
    :goto_1
    if-lt v1, v0, :cond_1

    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    if-lez v1, :cond_2

    .line 22
    .line 23
    const/16 v3, 0x20

    .line 24
    .line 25
    invoke-virtual {v2, v3}, Ljava/io/DataOutputStream;->write(I)V

    .line 26
    .line 27
    .line 28
    :cond_2
    iget-object v3, p0, Lj9/b;->a:Ljava/util/Vector;

    .line 29
    .line 30
    invoke-virtual {v3, v1}, Ljava/util/Vector;->elementAt(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    instance-of v4, v3, Lj9/c;

    .line 35
    .line 36
    if-eqz v4, :cond_3

    .line 37
    .line 38
    check-cast v3, Lj9/c;

    .line 39
    .line 40
    iget-object v3, v3, Lj9/c;->a:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {v2, v3}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_3
    instance-of v4, v3, Ljava/lang/Number;

    .line 47
    .line 48
    if-eqz v4, :cond_4

    .line 49
    .line 50
    check-cast v3, Ljava/lang/Number;

    .line 51
    .line 52
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {v2, v3}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_4
    instance-of v4, v3, Lj9/a;

    .line 61
    .line 62
    if-eqz v4, :cond_5

    .line 63
    .line 64
    check-cast v3, Lj9/a;

    .line 65
    .line 66
    iget-object v3, v3, Lj9/a;->a:[B

    .line 67
    .line 68
    invoke-virtual {p0, v3, p1}, Lj9/b;->b([BLj9/k;)V

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_5
    instance-of v4, v3, [B

    .line 73
    .line 74
    if-eqz v4, :cond_6

    .line 75
    .line 76
    check-cast v3, [B

    .line 77
    .line 78
    invoke-virtual {p0, v3, p1}, Lj9/b;->e([BLj9/k;)V

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_6
    instance-of v4, v3, Ljava/io/ByteArrayOutputStream;

    .line 83
    .line 84
    if-eqz v4, :cond_7

    .line 85
    .line 86
    check-cast v3, Ljava/io/ByteArrayOutputStream;

    .line 87
    .line 88
    invoke-virtual {p0, v3, p1}, Lj9/b;->d(Ljava/io/ByteArrayOutputStream;Lj9/k;)V

    .line 89
    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_7
    instance-of v4, v3, Lj9/h;

    .line 93
    .line 94
    if-eqz v4, :cond_8

    .line 95
    .line 96
    check-cast v3, Lj9/h;

    .line 97
    .line 98
    invoke-virtual {p0, v3, p1}, Lj9/b;->c(Lj9/h;Lj9/k;)V

    .line 99
    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_8
    instance-of v4, v3, Lj9/b;

    .line 103
    .line 104
    if-eqz v4, :cond_9

    .line 105
    .line 106
    const/16 v4, 0x28

    .line 107
    .line 108
    invoke-virtual {v2, v4}, Ljava/io/DataOutputStream;->write(I)V

    .line 109
    .line 110
    .line 111
    check-cast v3, Lj9/b;

    .line 112
    .line 113
    invoke-virtual {v3, p1}, Lj9/b;->g(Lj9/k;)V

    .line 114
    .line 115
    .line 116
    const/16 v3, 0x29

    .line 117
    .line 118
    invoke-virtual {v2, v3}, Ljava/io/DataOutputStream;->write(I)V

    .line 119
    .line 120
    .line 121
    :cond_9
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 122
    .line 123
    goto :goto_1
.end method

.method public h(Lj9/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj9/b;->a:Ljava/util/Vector;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public i(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lj9/b;->a:Ljava/util/Vector;

    .line 2
    .line 3
    new-instance v1, Lj9/c;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lj9/c;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public j(Lj9/h;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj9/b;->a:Ljava/util/Vector;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public k(Ljava/io/ByteArrayOutputStream;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj9/b;->a:Ljava/util/Vector;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public l([B)V
    .locals 1

    .line 1
    iget-object v0, p0, Lj9/b;->a:Ljava/util/Vector;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public m(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lj9/b;->a:Ljava/util/Vector;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public n(J)V
    .locals 2

    .line 1
    iget-object v0, p0, Lj9/b;->a:Ljava/util/Vector;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/Long;

    .line 4
    .line 5
    invoke-direct {v1, p1, p2}, Ljava/lang/Long;-><init>(J)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public o(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lj9/b;->a:Ljava/util/Vector;

    .line 2
    .line 3
    new-instance v1, Lj9/a;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/sun/mail/util/ASCIIUtility;->getBytes(Ljava/lang/String;)[B

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {v1, p1}, Lj9/a;-><init>([B)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public p(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/UnsupportedEncodingException;
        }
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-object v0, p0, Lj9/b;->a:Ljava/util/Vector;

    .line 8
    .line 9
    new-instance v1, Lj9/a;

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-direct {v1, p1}, Lj9/a;-><init>([B)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    return-void
.end method
