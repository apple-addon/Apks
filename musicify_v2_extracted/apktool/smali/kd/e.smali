.class public final Lkd/e;
.super Lkd/b;
.source "MusicApp"


# static fields
.field public static final U:[C


# instance fields
.field public H:[C

.field public L:I

.field public M:I

.field public final Q:I

.field public T:[C

.field public final x:Ljava/io/Writer;

.field public final y:C


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Ljd/a;->a:[C

    .line 2
    .line 3
    invoke-virtual {v0}, [C->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [C

    .line 8
    .line 9
    sput-object v0, Lkd/e;->U:[C

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Li2/a;ILod/p;Ljava/io/Writer;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lkd/b;-><init>(Li2/a;ILod/p;)V

    .line 2
    .line 3
    .line 4
    const/16 p2, 0x22

    .line 5
    .line 6
    iput-char p2, p0, Lkd/e;->y:C

    .line 7
    .line 8
    iput-object p4, p0, Lkd/e;->x:Ljava/io/Writer;

    .line 9
    .line 10
    iget-object p2, p1, Li2/a;->d:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p2, [C

    .line 13
    .line 14
    if-nez p2, :cond_3

    .line 15
    .line 16
    iget-object p2, p1, Li2/a;->a:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p2, Lnd/a;

    .line 19
    .line 20
    sget-object p3, Lnd/a;->d:[I

    .line 21
    .line 22
    const/4 p4, 0x1

    .line 23
    aget p3, p3, p4

    .line 24
    .line 25
    if-lez p3, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p3, 0x0

    .line 29
    :goto_0
    iget-object p2, p2, Lnd/a;->b:[[C

    .line 30
    .line 31
    aget-object v0, p2, p4

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    array-length v1, v0

    .line 36
    if-ge v1, p3, :cond_1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/4 p3, 0x0

    .line 40
    aput-object p3, p2, p4

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    :goto_1
    new-array v0, p3, [C

    .line 44
    .line 45
    :goto_2
    iput-object v0, p1, Li2/a;->d:Ljava/lang/Object;

    .line 46
    .line 47
    iput-object v0, p0, Lkd/e;->H:[C

    .line 48
    .line 49
    array-length p1, v0

    .line 50
    iput p1, p0, Lkd/e;->Q:I

    .line 51
    .line 52
    return-void

    .line 53
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string p1, "Trying to call same allocXxx() method second time"

    .line 56
    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0
.end method

.method public static V0(LBd/f;[BIII)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    if-ge p2, p3, :cond_0

    .line 3
    .line 4
    add-int/lit8 v1, v0, 0x1

    .line 5
    .line 6
    add-int/lit8 v2, p2, 0x1

    .line 7
    .line 8
    aget-byte p2, p1, p2

    .line 9
    .line 10
    aput-byte p2, p1, v0

    .line 11
    .line 12
    move v0, v1

    .line 13
    move p2, v2

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    array-length p2, p1

    .line 16
    invoke-static {p4, p2}, Ljava/lang/Math;->min(II)I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    :cond_1
    sub-int p3, p2, v0

    .line 21
    .line 22
    if-nez p3, :cond_2

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_2
    invoke-virtual {p0, p1, v0, p3}, LBd/f;->read([BII)I

    .line 26
    .line 27
    .line 28
    move-result p3

    .line 29
    if-gez p3, :cond_3

    .line 30
    .line 31
    :goto_1
    return v0

    .line 32
    :cond_3
    add-int/2addr v0, p3

    .line 33
    const/4 p3, 0x3

    .line 34
    if-lt v0, p3, :cond_1

    .line 35
    .line 36
    return v0
.end method


# virtual methods
.method public final C(S)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "write a number"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lkd/e;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lid/a;->c:Z

    .line 7
    .line 8
    iget v1, p0, Lkd/e;->Q:I

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget v0, p0, Lkd/e;->M:I

    .line 13
    .line 14
    add-int/lit8 v0, v0, 0x8

    .line 15
    .line 16
    if-lt v0, v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lkd/e;->H:[C

    .line 22
    .line 23
    iget v1, p0, Lkd/e;->M:I

    .line 24
    .line 25
    add-int/lit8 v2, v1, 0x1

    .line 26
    .line 27
    iput v2, p0, Lkd/e;->M:I

    .line 28
    .line 29
    iget-char v3, p0, Lkd/e;->y:C

    .line 30
    .line 31
    aput-char v3, v0, v1

    .line 32
    .line 33
    invoke-static {v0, p1, v2}, Ljd/d;->h([CII)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    iget-object v0, p0, Lkd/e;->H:[C

    .line 38
    .line 39
    add-int/lit8 v1, p1, 0x1

    .line 40
    .line 41
    iput v1, p0, Lkd/e;->M:I

    .line 42
    .line 43
    aput-char v3, v0, p1

    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    iget v0, p0, Lkd/e;->M:I

    .line 47
    .line 48
    add-int/lit8 v0, v0, 0x6

    .line 49
    .line 50
    if-lt v0, v1, :cond_2

    .line 51
    .line 52
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 53
    .line 54
    .line 55
    :cond_2
    iget-object v0, p0, Lkd/e;->H:[C

    .line 56
    .line 57
    iget v1, p0, Lkd/e;->M:I

    .line 58
    .line 59
    invoke-static {v0, p1, v1}, Ljd/d;->h([CII)I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    iput p1, p0, Lkd/e;->M:I

    .line 64
    .line 65
    return-void
.end method

.method public final G(C)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lkd/e;->M:I

    .line 2
    .line 3
    iget v1, p0, Lkd/e;->Q:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lkd/e;->H:[C

    .line 11
    .line 12
    iget v1, p0, Lkd/e;->M:I

    .line 13
    .line 14
    add-int/lit8 v2, v1, 0x1

    .line 15
    .line 16
    iput v2, p0, Lkd/e;->M:I

    .line 17
    .line 18
    aput-char p1, v0, v1

    .line 19
    .line 20
    return-void
.end method

.method public final L(Ljava/lang/String;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lkd/e;->M:I

    .line 6
    .line 7
    iget v2, p0, Lkd/e;->Q:I

    .line 8
    .line 9
    sub-int v1, v2, v1

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 14
    .line 15
    .line 16
    iget v1, p0, Lkd/e;->M:I

    .line 17
    .line 18
    sub-int v1, v2, v1

    .line 19
    .line 20
    :cond_0
    const/4 v3, 0x0

    .line 21
    if-lt v1, v0, :cond_1

    .line 22
    .line 23
    iget-object v1, p0, Lkd/e;->H:[C

    .line 24
    .line 25
    iget v2, p0, Lkd/e;->M:I

    .line 26
    .line 27
    invoke-virtual {p1, v3, v0, v1, v2}, Ljava/lang/String;->getChars(II[CI)V

    .line 28
    .line 29
    .line 30
    iget p1, p0, Lkd/e;->M:I

    .line 31
    .line 32
    add-int/2addr p1, v0

    .line 33
    iput p1, p0, Lkd/e;->M:I

    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    iget v0, p0, Lkd/e;->M:I

    .line 37
    .line 38
    sub-int v1, v2, v0

    .line 39
    .line 40
    iget-object v4, p0, Lkd/e;->H:[C

    .line 41
    .line 42
    invoke-virtual {p1, v3, v1, v4, v0}, Ljava/lang/String;->getChars(II[CI)V

    .line 43
    .line 44
    .line 45
    iget v0, p0, Lkd/e;->M:I

    .line 46
    .line 47
    add-int/2addr v0, v1

    .line 48
    iput v0, p0, Lkd/e;->M:I

    .line 49
    .line 50
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    sub-int/2addr v0, v1

    .line 58
    :goto_0
    if-le v0, v2, :cond_2

    .line 59
    .line 60
    add-int v4, v1, v2

    .line 61
    .line 62
    iget-object v5, p0, Lkd/e;->H:[C

    .line 63
    .line 64
    invoke-virtual {p1, v1, v4, v5, v3}, Ljava/lang/String;->getChars(II[CI)V

    .line 65
    .line 66
    .line 67
    iput v3, p0, Lkd/e;->L:I

    .line 68
    .line 69
    iput v2, p0, Lkd/e;->M:I

    .line 70
    .line 71
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 72
    .line 73
    .line 74
    sub-int/2addr v0, v2

    .line 75
    move v1, v4

    .line 76
    goto :goto_0

    .line 77
    :cond_2
    add-int v2, v1, v0

    .line 78
    .line 79
    iget-object v4, p0, Lkd/e;->H:[C

    .line 80
    .line 81
    invoke-virtual {p1, v1, v2, v4, v3}, Ljava/lang/String;->getChars(II[CI)V

    .line 82
    .line 83
    .line 84
    iput v3, p0, Lkd/e;->L:I

    .line 85
    .line 86
    iput v0, p0, Lkd/e;->M:I

    .line 87
    .line 88
    return-void
.end method

.method public final L0(Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lid/a;->d:Lkd/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lkd/c;->e()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/fasterxml/jackson/core/f;->a:Lcom/fasterxml/jackson/core/m;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v0, p1}, Lkd/b;->O0(ILjava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    const/4 v1, 0x1

    .line 16
    if-eq v0, v1, :cond_5

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq v0, v1, :cond_4

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    if-eq v0, v1, :cond_2

    .line 23
    .line 24
    const/4 v1, 0x5

    .line 25
    if-eq v0, v1, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {p0, p1}, Lkd/b;->N0(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const/4 p0, 0x0

    .line 32
    throw p0

    .line 33
    :cond_2
    iget-object p1, p0, Lkd/b;->j:Ljd/e;

    .line 34
    .line 35
    if-eqz p1, :cond_3

    .line 36
    .line 37
    iget-object p1, p1, Ljd/e;->a:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Lkd/e;->L(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :cond_3
    :goto_0
    return-void

    .line 43
    :cond_4
    const/16 p1, 0x3a

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_5
    const/16 p1, 0x2c

    .line 47
    .line 48
    :goto_1
    iget v0, p0, Lkd/e;->M:I

    .line 49
    .line 50
    iget v1, p0, Lkd/e;->Q:I

    .line 51
    .line 52
    if-lt v0, v1, :cond_6

    .line 53
    .line 54
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 55
    .line 56
    .line 57
    :cond_6
    iget-object v0, p0, Lkd/e;->H:[C

    .line 58
    .line 59
    iget v1, p0, Lkd/e;->M:I

    .line 60
    .line 61
    add-int/lit8 v2, v1, 0x1

    .line 62
    .line 63
    iput v2, p0, Lkd/e;->M:I

    .line 64
    .line 65
    aput-char p1, v0, v1

    .line 66
    .line 67
    return-void
.end method

.method public final Q0()[C
    .locals 5

    .line 1
    const/16 v0, 0xe

    .line 2
    .line 3
    new-array v0, v0, [C

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/16 v2, 0x5c

    .line 7
    .line 8
    aput-char v2, v0, v1

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    aput-char v2, v0, v1

    .line 12
    .line 13
    const/4 v1, 0x3

    .line 14
    const/16 v3, 0x75

    .line 15
    .line 16
    aput-char v3, v0, v1

    .line 17
    .line 18
    const/4 v1, 0x4

    .line 19
    const/16 v4, 0x30

    .line 20
    .line 21
    aput-char v4, v0, v1

    .line 22
    .line 23
    const/4 v1, 0x5

    .line 24
    aput-char v4, v0, v1

    .line 25
    .line 26
    const/16 v1, 0x8

    .line 27
    .line 28
    aput-char v2, v0, v1

    .line 29
    .line 30
    const/16 v1, 0x9

    .line 31
    .line 32
    aput-char v3, v0, v1

    .line 33
    .line 34
    iput-object v0, p0, Lkd/e;->T:[C

    .line 35
    .line 36
    return-object v0
.end method

.method public final R0(CI)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/e;
        }
    .end annotation

    .line 1
    iget v0, p0, Lkd/e;->Q:I

    .line 2
    .line 3
    const/16 v1, 0x5c

    .line 4
    .line 5
    if-ltz p2, :cond_1

    .line 6
    .line 7
    iget p1, p0, Lkd/e;->M:I

    .line 8
    .line 9
    add-int/lit8 p1, p1, 0x2

    .line 10
    .line 11
    if-le p1, v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object p1, p0, Lkd/e;->H:[C

    .line 17
    .line 18
    iget v0, p0, Lkd/e;->M:I

    .line 19
    .line 20
    add-int/lit8 v2, v0, 0x1

    .line 21
    .line 22
    iput v2, p0, Lkd/e;->M:I

    .line 23
    .line 24
    aput-char v1, p1, v0

    .line 25
    .line 26
    add-int/lit8 v0, v0, 0x2

    .line 27
    .line 28
    iput v0, p0, Lkd/e;->M:I

    .line 29
    .line 30
    int-to-char p0, p2

    .line 31
    aput-char p0, p1, v2

    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    const/4 v2, -0x2

    .line 35
    if-eq p2, v2, :cond_4

    .line 36
    .line 37
    iget p2, p0, Lkd/e;->M:I

    .line 38
    .line 39
    add-int/lit8 p2, p2, 0x5

    .line 40
    .line 41
    if-lt p2, v0, :cond_2

    .line 42
    .line 43
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 44
    .line 45
    .line 46
    :cond_2
    iget p2, p0, Lkd/e;->M:I

    .line 47
    .line 48
    iget-object v0, p0, Lkd/e;->H:[C

    .line 49
    .line 50
    add-int/lit8 v2, p2, 0x1

    .line 51
    .line 52
    aput-char v1, v0, p2

    .line 53
    .line 54
    add-int/lit8 v1, p2, 0x2

    .line 55
    .line 56
    const/16 v3, 0x75

    .line 57
    .line 58
    aput-char v3, v0, v2

    .line 59
    .line 60
    const/16 v2, 0xff

    .line 61
    .line 62
    sget-object v3, Lkd/e;->U:[C

    .line 63
    .line 64
    if-le p1, v2, :cond_3

    .line 65
    .line 66
    shr-int/lit8 v2, p1, 0x8

    .line 67
    .line 68
    and-int/lit16 v4, v2, 0xff

    .line 69
    .line 70
    add-int/lit8 v5, p2, 0x3

    .line 71
    .line 72
    shr-int/lit8 v4, v4, 0x4

    .line 73
    .line 74
    aget-char v4, v3, v4

    .line 75
    .line 76
    aput-char v4, v0, v1

    .line 77
    .line 78
    add-int/lit8 p2, p2, 0x4

    .line 79
    .line 80
    and-int/lit8 v1, v2, 0xf

    .line 81
    .line 82
    aget-char v1, v3, v1

    .line 83
    .line 84
    aput-char v1, v0, v5

    .line 85
    .line 86
    and-int/lit16 p1, p1, 0xff

    .line 87
    .line 88
    int-to-char p1, p1

    .line 89
    goto :goto_0

    .line 90
    :cond_3
    add-int/lit8 v2, p2, 0x3

    .line 91
    .line 92
    const/16 v4, 0x30

    .line 93
    .line 94
    aput-char v4, v0, v1

    .line 95
    .line 96
    add-int/lit8 p2, p2, 0x4

    .line 97
    .line 98
    aput-char v4, v0, v2

    .line 99
    .line 100
    :goto_0
    add-int/lit8 v1, p2, 0x1

    .line 101
    .line 102
    shr-int/lit8 v2, p1, 0x4

    .line 103
    .line 104
    aget-char v2, v3, v2

    .line 105
    .line 106
    aput-char v2, v0, p2

    .line 107
    .line 108
    add-int/lit8 p2, p2, 0x2

    .line 109
    .line 110
    and-int/lit8 p1, p1, 0xf

    .line 111
    .line 112
    aget-char p1, v3, p1

    .line 113
    .line 114
    aput-char p1, v0, v1

    .line 115
    .line 116
    iput p2, p0, Lkd/e;->M:I

    .line 117
    .line 118
    return-void

    .line 119
    :cond_4
    const/4 p0, 0x0

    .line 120
    throw p0
.end method

.method public final S(Ljd/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p1, p1, Ljd/e;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lkd/e;->L(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final S0()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lkd/e;->M:I

    .line 2
    .line 3
    iget v1, p0, Lkd/e;->L:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    if-lez v0, :cond_0

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    iput v2, p0, Lkd/e;->L:I

    .line 10
    .line 11
    iput v2, p0, Lkd/e;->M:I

    .line 12
    .line 13
    iget-object v2, p0, Lkd/e;->x:Ljava/io/Writer;

    .line 14
    .line 15
    iget-object p0, p0, Lkd/e;->H:[C

    .line 16
    .line 17
    invoke-virtual {v2, p0, v1, v0}, Ljava/io/Writer;->write([CII)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final T0([CIICI)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/e;
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    const/16 v1, 0x5c

    .line 3
    .line 4
    iget-object v2, p0, Lkd/e;->x:Ljava/io/Writer;

    .line 5
    .line 6
    if-ltz p5, :cond_2

    .line 7
    .line 8
    const/4 p4, 0x1

    .line 9
    if-le p2, p4, :cond_0

    .line 10
    .line 11
    if-ge p2, p3, :cond_0

    .line 12
    .line 13
    add-int/lit8 p0, p2, -0x2

    .line 14
    .line 15
    aput-char v1, p1, p0

    .line 16
    .line 17
    add-int/lit8 p2, p2, -0x1

    .line 18
    .line 19
    int-to-char p3, p5

    .line 20
    aput-char p3, p1, p2

    .line 21
    .line 22
    return p0

    .line 23
    :cond_0
    iget-object p1, p0, Lkd/e;->T:[C

    .line 24
    .line 25
    if-nez p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Lkd/e;->Q0()[C

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    :cond_1
    int-to-char p0, p5

    .line 32
    aput-char p0, p1, p4

    .line 33
    .line 34
    const/4 p0, 0x0

    .line 35
    invoke-virtual {v2, p1, p0, v0}, Ljava/io/Writer;->write([CII)V

    .line 36
    .line 37
    .line 38
    return p2

    .line 39
    :cond_2
    const/4 v3, -0x2

    .line 40
    if-eq p5, v3, :cond_7

    .line 41
    .line 42
    const/16 p5, 0xff

    .line 43
    .line 44
    const/4 v4, 0x5

    .line 45
    sget-object v5, Lkd/e;->U:[C

    .line 46
    .line 47
    if-le p2, v4, :cond_4

    .line 48
    .line 49
    if-ge p2, p3, :cond_4

    .line 50
    .line 51
    add-int/lit8 p0, p2, -0x6

    .line 52
    .line 53
    add-int/lit8 p3, p2, -0x5

    .line 54
    .line 55
    aput-char v1, p1, p0

    .line 56
    .line 57
    add-int/lit8 p0, p2, -0x4

    .line 58
    .line 59
    const/16 v0, 0x75

    .line 60
    .line 61
    aput-char v0, p1, p3

    .line 62
    .line 63
    if-le p4, p5, :cond_3

    .line 64
    .line 65
    shr-int/lit8 p3, p4, 0x8

    .line 66
    .line 67
    and-int/lit16 p5, p3, 0xff

    .line 68
    .line 69
    add-int/lit8 v0, p2, -0x3

    .line 70
    .line 71
    shr-int/lit8 p5, p5, 0x4

    .line 72
    .line 73
    aget-char p5, v5, p5

    .line 74
    .line 75
    aput-char p5, p1, p0

    .line 76
    .line 77
    add-int/2addr p2, v3

    .line 78
    and-int/lit8 p0, p3, 0xf

    .line 79
    .line 80
    aget-char p0, v5, p0

    .line 81
    .line 82
    aput-char p0, p1, v0

    .line 83
    .line 84
    and-int/lit16 p0, p4, 0xff

    .line 85
    .line 86
    int-to-char p4, p0

    .line 87
    goto :goto_0

    .line 88
    :cond_3
    add-int/lit8 p3, p2, -0x3

    .line 89
    .line 90
    const/16 p5, 0x30

    .line 91
    .line 92
    aput-char p5, p1, p0

    .line 93
    .line 94
    add-int/2addr p2, v3

    .line 95
    aput-char p5, p1, p3

    .line 96
    .line 97
    :goto_0
    add-int/lit8 p0, p2, 0x1

    .line 98
    .line 99
    shr-int/lit8 p3, p4, 0x4

    .line 100
    .line 101
    aget-char p3, v5, p3

    .line 102
    .line 103
    aput-char p3, p1, p2

    .line 104
    .line 105
    and-int/lit8 p3, p4, 0xf

    .line 106
    .line 107
    aget-char p3, v5, p3

    .line 108
    .line 109
    aput-char p3, p1, p0

    .line 110
    .line 111
    add-int/lit8 p2, p2, -0x4

    .line 112
    .line 113
    return p2

    .line 114
    :cond_4
    iget-object p1, p0, Lkd/e;->T:[C

    .line 115
    .line 116
    if-nez p1, :cond_5

    .line 117
    .line 118
    invoke-virtual {p0}, Lkd/e;->Q0()[C

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    :cond_5
    iget p3, p0, Lkd/e;->M:I

    .line 123
    .line 124
    iput p3, p0, Lkd/e;->L:I

    .line 125
    .line 126
    const/4 p0, 0x6

    .line 127
    if-le p4, p5, :cond_6

    .line 128
    .line 129
    shr-int/lit8 p3, p4, 0x8

    .line 130
    .line 131
    and-int/lit16 p5, p3, 0xff

    .line 132
    .line 133
    and-int/lit16 v0, p4, 0xff

    .line 134
    .line 135
    shr-int/lit8 p5, p5, 0x4

    .line 136
    .line 137
    aget-char p5, v5, p5

    .line 138
    .line 139
    const/16 v1, 0xa

    .line 140
    .line 141
    aput-char p5, p1, v1

    .line 142
    .line 143
    and-int/lit8 p3, p3, 0xf

    .line 144
    .line 145
    aget-char p3, v5, p3

    .line 146
    .line 147
    const/16 p5, 0xb

    .line 148
    .line 149
    aput-char p3, p1, p5

    .line 150
    .line 151
    shr-int/lit8 p3, v0, 0x4

    .line 152
    .line 153
    aget-char p3, v5, p3

    .line 154
    .line 155
    const/16 p5, 0xc

    .line 156
    .line 157
    aput-char p3, p1, p5

    .line 158
    .line 159
    and-int/lit8 p3, p4, 0xf

    .line 160
    .line 161
    aget-char p3, v5, p3

    .line 162
    .line 163
    const/16 p4, 0xd

    .line 164
    .line 165
    aput-char p3, p1, p4

    .line 166
    .line 167
    const/16 p3, 0x8

    .line 168
    .line 169
    invoke-virtual {v2, p1, p3, p0}, Ljava/io/Writer;->write([CII)V

    .line 170
    .line 171
    .line 172
    return p2

    .line 173
    :cond_6
    shr-int/lit8 p3, p4, 0x4

    .line 174
    .line 175
    aget-char p3, v5, p3

    .line 176
    .line 177
    aput-char p3, p1, p0

    .line 178
    .line 179
    and-int/lit8 p3, p4, 0xf

    .line 180
    .line 181
    aget-char p3, v5, p3

    .line 182
    .line 183
    const/4 p4, 0x7

    .line 184
    aput-char p3, p1, p4

    .line 185
    .line 186
    invoke-virtual {v2, p1, v0, p0}, Ljava/io/Writer;->write([CII)V

    .line 187
    .line 188
    .line 189
    return p2

    .line 190
    :cond_7
    const/4 p0, 0x0

    .line 191
    throw p0
.end method

.method public final U0(CI)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/e;
        }
    .end annotation

    .line 1
    const/16 v0, 0x5c

    .line 2
    .line 3
    iget-object v1, p0, Lkd/e;->x:Ljava/io/Writer;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    if-ltz p2, :cond_2

    .line 7
    .line 8
    iget p1, p0, Lkd/e;->M:I

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    if-lt p1, v2, :cond_0

    .line 12
    .line 13
    add-int/lit8 v1, p1, -0x2

    .line 14
    .line 15
    iput v1, p0, Lkd/e;->L:I

    .line 16
    .line 17
    iget-object p0, p0, Lkd/e;->H:[C

    .line 18
    .line 19
    sub-int/2addr p1, v3

    .line 20
    aput-char v0, p0, v1

    .line 21
    .line 22
    int-to-char p2, p2

    .line 23
    aput-char p2, p0, p1

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget-object p1, p0, Lkd/e;->T:[C

    .line 27
    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Lkd/e;->Q0()[C

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    :cond_1
    iget v0, p0, Lkd/e;->M:I

    .line 35
    .line 36
    iput v0, p0, Lkd/e;->L:I

    .line 37
    .line 38
    int-to-char p0, p2

    .line 39
    aput-char p0, p1, v3

    .line 40
    .line 41
    const/4 p0, 0x0

    .line 42
    invoke-virtual {v1, p1, p0, v2}, Ljava/io/Writer;->write([CII)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_2
    const/4 v3, -0x2

    .line 47
    if-eq p2, v3, :cond_7

    .line 48
    .line 49
    iget p2, p0, Lkd/e;->M:I

    .line 50
    .line 51
    const/4 v3, 0x6

    .line 52
    const/16 v4, 0xff

    .line 53
    .line 54
    sget-object v5, Lkd/e;->U:[C

    .line 55
    .line 56
    if-lt p2, v3, :cond_4

    .line 57
    .line 58
    iget-object v1, p0, Lkd/e;->H:[C

    .line 59
    .line 60
    add-int/lit8 v3, p2, -0x6

    .line 61
    .line 62
    iput v3, p0, Lkd/e;->L:I

    .line 63
    .line 64
    aput-char v0, v1, v3

    .line 65
    .line 66
    add-int/lit8 p0, p2, -0x5

    .line 67
    .line 68
    const/16 v0, 0x75

    .line 69
    .line 70
    aput-char v0, v1, p0

    .line 71
    .line 72
    if-le p1, v4, :cond_3

    .line 73
    .line 74
    shr-int/lit8 p0, p1, 0x8

    .line 75
    .line 76
    and-int/lit16 v0, p0, 0xff

    .line 77
    .line 78
    add-int/lit8 v3, p2, -0x4

    .line 79
    .line 80
    shr-int/lit8 v0, v0, 0x4

    .line 81
    .line 82
    aget-char v0, v5, v0

    .line 83
    .line 84
    aput-char v0, v1, v3

    .line 85
    .line 86
    add-int/lit8 p2, p2, -0x3

    .line 87
    .line 88
    and-int/lit8 p0, p0, 0xf

    .line 89
    .line 90
    aget-char p0, v5, p0

    .line 91
    .line 92
    aput-char p0, v1, p2

    .line 93
    .line 94
    and-int/lit16 p0, p1, 0xff

    .line 95
    .line 96
    int-to-char p1, p0

    .line 97
    goto :goto_0

    .line 98
    :cond_3
    add-int/lit8 p0, p2, -0x4

    .line 99
    .line 100
    const/16 v0, 0x30

    .line 101
    .line 102
    aput-char v0, v1, p0

    .line 103
    .line 104
    add-int/lit8 p2, p2, -0x3

    .line 105
    .line 106
    aput-char v0, v1, p2

    .line 107
    .line 108
    :goto_0
    add-int/lit8 p0, p2, 0x1

    .line 109
    .line 110
    shr-int/lit8 v0, p1, 0x4

    .line 111
    .line 112
    aget-char v0, v5, v0

    .line 113
    .line 114
    aput-char v0, v1, p0

    .line 115
    .line 116
    add-int/2addr p2, v2

    .line 117
    and-int/lit8 p0, p1, 0xf

    .line 118
    .line 119
    aget-char p0, v5, p0

    .line 120
    .line 121
    aput-char p0, v1, p2

    .line 122
    .line 123
    return-void

    .line 124
    :cond_4
    iget-object p2, p0, Lkd/e;->T:[C

    .line 125
    .line 126
    if-nez p2, :cond_5

    .line 127
    .line 128
    invoke-virtual {p0}, Lkd/e;->Q0()[C

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    :cond_5
    iget v0, p0, Lkd/e;->M:I

    .line 133
    .line 134
    iput v0, p0, Lkd/e;->L:I

    .line 135
    .line 136
    if-le p1, v4, :cond_6

    .line 137
    .line 138
    shr-int/lit8 p0, p1, 0x8

    .line 139
    .line 140
    and-int/lit16 v0, p0, 0xff

    .line 141
    .line 142
    and-int/lit16 v2, p1, 0xff

    .line 143
    .line 144
    shr-int/lit8 v0, v0, 0x4

    .line 145
    .line 146
    aget-char v0, v5, v0

    .line 147
    .line 148
    const/16 v4, 0xa

    .line 149
    .line 150
    aput-char v0, p2, v4

    .line 151
    .line 152
    and-int/lit8 p0, p0, 0xf

    .line 153
    .line 154
    aget-char p0, v5, p0

    .line 155
    .line 156
    const/16 v0, 0xb

    .line 157
    .line 158
    aput-char p0, p2, v0

    .line 159
    .line 160
    shr-int/lit8 p0, v2, 0x4

    .line 161
    .line 162
    aget-char p0, v5, p0

    .line 163
    .line 164
    const/16 v0, 0xc

    .line 165
    .line 166
    aput-char p0, p2, v0

    .line 167
    .line 168
    and-int/lit8 p0, p1, 0xf

    .line 169
    .line 170
    aget-char p0, v5, p0

    .line 171
    .line 172
    const/16 p1, 0xd

    .line 173
    .line 174
    aput-char p0, p2, p1

    .line 175
    .line 176
    const/16 p0, 0x8

    .line 177
    .line 178
    invoke-virtual {v1, p2, p0, v3}, Ljava/io/Writer;->write([CII)V

    .line 179
    .line 180
    .line 181
    return-void

    .line 182
    :cond_6
    shr-int/lit8 p0, p1, 0x4

    .line 183
    .line 184
    aget-char p0, v5, p0

    .line 185
    .line 186
    aput-char p0, p2, v3

    .line 187
    .line 188
    and-int/lit8 p0, p1, 0xf

    .line 189
    .line 190
    aget-char p0, v5, p0

    .line 191
    .line 192
    const/4 p1, 0x7

    .line 193
    aput-char p0, p2, p1

    .line 194
    .line 195
    invoke-virtual {v1, p2, v2, v3}, Ljava/io/Writer;->write([CII)V

    .line 196
    .line 197
    .line 198
    return-void

    .line 199
    :cond_7
    const/4 p0, 0x0

    .line 200
    throw p0
.end method

.method public final W0(Lcom/fasterxml/jackson/core/a;LBd/f;[B)I
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/e;
        }
    .end annotation

    .line 1
    iget v0, p0, Lkd/e;->Q:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x6

    .line 4
    .line 5
    iget v1, p1, Lcom/fasterxml/jackson/core/a;->g:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    shr-int/2addr v1, v2

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, -0x3

    .line 11
    move v5, v3

    .line 12
    move v6, v5

    .line 13
    move v7, v6

    .line 14
    :cond_0
    :goto_0
    const/4 v8, 0x3

    .line 15
    if-le v5, v4, :cond_5

    .line 16
    .line 17
    array-length v4, p3

    .line 18
    invoke-static {p2, p3, v5, v6, v4}, Lkd/e;->V0(LBd/f;[BIII)I

    .line 19
    .line 20
    .line 21
    move-result v6

    .line 22
    if-ge v6, v8, :cond_4

    .line 23
    .line 24
    if-lez v6, :cond_3

    .line 25
    .line 26
    iget p2, p0, Lkd/e;->M:I

    .line 27
    .line 28
    if-le p2, v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 31
    .line 32
    .line 33
    :cond_1
    aget-byte p2, p3, v3

    .line 34
    .line 35
    shl-int/lit8 p2, p2, 0x10

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    if-ge v0, v6, :cond_2

    .line 39
    .line 40
    aget-byte p3, p3, v0

    .line 41
    .line 42
    and-int/lit16 p3, p3, 0xff

    .line 43
    .line 44
    shl-int/lit8 p3, p3, 0x8

    .line 45
    .line 46
    or-int/2addr p2, p3

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    move v2, v0

    .line 49
    :goto_1
    add-int/2addr v7, v2

    .line 50
    iget-object p3, p0, Lkd/e;->H:[C

    .line 51
    .line 52
    iget v0, p0, Lkd/e;->M:I

    .line 53
    .line 54
    invoke-virtual {p1, p2, v2, v0, p3}, Lcom/fasterxml/jackson/core/a;->d(III[C)I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    iput p1, p0, Lkd/e;->M:I

    .line 59
    .line 60
    :cond_3
    return v7

    .line 61
    :cond_4
    add-int/lit8 v4, v6, -0x3

    .line 62
    .line 63
    move v5, v3

    .line 64
    :cond_5
    iget v9, p0, Lkd/e;->M:I

    .line 65
    .line 66
    if-le v9, v0, :cond_6

    .line 67
    .line 68
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 69
    .line 70
    .line 71
    :cond_6
    add-int/lit8 v9, v5, 0x1

    .line 72
    .line 73
    aget-byte v10, p3, v5

    .line 74
    .line 75
    shl-int/lit8 v10, v10, 0x8

    .line 76
    .line 77
    add-int/lit8 v11, v5, 0x2

    .line 78
    .line 79
    aget-byte v9, p3, v9

    .line 80
    .line 81
    and-int/lit16 v9, v9, 0xff

    .line 82
    .line 83
    or-int/2addr v9, v10

    .line 84
    shl-int/lit8 v9, v9, 0x8

    .line 85
    .line 86
    add-int/2addr v5, v8

    .line 87
    aget-byte v8, p3, v11

    .line 88
    .line 89
    and-int/lit16 v8, v8, 0xff

    .line 90
    .line 91
    or-int/2addr v8, v9

    .line 92
    add-int/lit8 v7, v7, 0x3

    .line 93
    .line 94
    iget-object v9, p0, Lkd/e;->H:[C

    .line 95
    .line 96
    iget v10, p0, Lkd/e;->M:I

    .line 97
    .line 98
    invoke-virtual {p1, v9, v8, v10}, Lcom/fasterxml/jackson/core/a;->b([CII)I

    .line 99
    .line 100
    .line 101
    move-result v8

    .line 102
    iput v8, p0, Lkd/e;->M:I

    .line 103
    .line 104
    add-int/lit8 v1, v1, -0x1

    .line 105
    .line 106
    if-gtz v1, :cond_0

    .line 107
    .line 108
    iget-object v1, p0, Lkd/e;->H:[C

    .line 109
    .line 110
    add-int/lit8 v9, v8, 0x1

    .line 111
    .line 112
    iput v9, p0, Lkd/e;->M:I

    .line 113
    .line 114
    const/16 v10, 0x5c

    .line 115
    .line 116
    aput-char v10, v1, v8

    .line 117
    .line 118
    add-int/lit8 v8, v8, 0x2

    .line 119
    .line 120
    iput v8, p0, Lkd/e;->M:I

    .line 121
    .line 122
    const/16 v8, 0x6e

    .line 123
    .line 124
    aput-char v8, v1, v9

    .line 125
    .line 126
    iget v1, p1, Lcom/fasterxml/jackson/core/a;->g:I

    .line 127
    .line 128
    shr-int/2addr v1, v2

    .line 129
    goto :goto_0
.end method

.method public final X0(Lcom/fasterxml/jackson/core/a;LBd/f;[BI)I
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/e;
        }
    .end annotation

    .line 1
    iget v0, p0, Lkd/e;->Q:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x6

    .line 4
    .line 5
    iget v1, p1, Lcom/fasterxml/jackson/core/a;->g:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    shr-int/2addr v1, v2

    .line 9
    const/4 v3, -0x3

    .line 10
    const/4 v4, 0x0

    .line 11
    move v5, v4

    .line 12
    move v6, v5

    .line 13
    :cond_0
    :goto_0
    if-le p4, v2, :cond_4

    .line 14
    .line 15
    const/4 v7, 0x3

    .line 16
    if-le v5, v3, :cond_2

    .line 17
    .line 18
    invoke-static {p2, p3, v5, v6, p4}, Lkd/e;->V0(LBd/f;[BIII)I

    .line 19
    .line 20
    .line 21
    move-result v6

    .line 22
    if-ge v6, v7, :cond_1

    .line 23
    .line 24
    move v5, v4

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    add-int/lit8 v3, v6, -0x3

    .line 27
    .line 28
    move v5, v4

    .line 29
    :cond_2
    iget v8, p0, Lkd/e;->M:I

    .line 30
    .line 31
    if-le v8, v0, :cond_3

    .line 32
    .line 33
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 34
    .line 35
    .line 36
    :cond_3
    add-int/lit8 v8, v5, 0x1

    .line 37
    .line 38
    aget-byte v9, p3, v5

    .line 39
    .line 40
    shl-int/lit8 v9, v9, 0x8

    .line 41
    .line 42
    add-int/lit8 v10, v5, 0x2

    .line 43
    .line 44
    aget-byte v8, p3, v8

    .line 45
    .line 46
    and-int/lit16 v8, v8, 0xff

    .line 47
    .line 48
    or-int/2addr v8, v9

    .line 49
    shl-int/lit8 v8, v8, 0x8

    .line 50
    .line 51
    add-int/2addr v5, v7

    .line 52
    aget-byte v7, p3, v10

    .line 53
    .line 54
    and-int/lit16 v7, v7, 0xff

    .line 55
    .line 56
    or-int/2addr v7, v8

    .line 57
    add-int/lit8 p4, p4, -0x3

    .line 58
    .line 59
    iget-object v8, p0, Lkd/e;->H:[C

    .line 60
    .line 61
    iget v9, p0, Lkd/e;->M:I

    .line 62
    .line 63
    invoke-virtual {p1, v8, v7, v9}, Lcom/fasterxml/jackson/core/a;->b([CII)I

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    iput v7, p0, Lkd/e;->M:I

    .line 68
    .line 69
    add-int/lit8 v1, v1, -0x1

    .line 70
    .line 71
    if-gtz v1, :cond_0

    .line 72
    .line 73
    iget-object v1, p0, Lkd/e;->H:[C

    .line 74
    .line 75
    add-int/lit8 v8, v7, 0x1

    .line 76
    .line 77
    iput v8, p0, Lkd/e;->M:I

    .line 78
    .line 79
    const/16 v9, 0x5c

    .line 80
    .line 81
    aput-char v9, v1, v7

    .line 82
    .line 83
    add-int/lit8 v7, v7, 0x2

    .line 84
    .line 85
    iput v7, p0, Lkd/e;->M:I

    .line 86
    .line 87
    const/16 v7, 0x6e

    .line 88
    .line 89
    aput-char v7, v1, v8

    .line 90
    .line 91
    iget v1, p1, Lcom/fasterxml/jackson/core/a;->g:I

    .line 92
    .line 93
    shr-int/2addr v1, v2

    .line 94
    goto :goto_0

    .line 95
    :cond_4
    :goto_1
    if-lez p4, :cond_7

    .line 96
    .line 97
    invoke-static {p2, p3, v5, v6, p4}, Lkd/e;->V0(LBd/f;[BIII)I

    .line 98
    .line 99
    .line 100
    move-result p2

    .line 101
    if-lez p2, :cond_7

    .line 102
    .line 103
    iget v1, p0, Lkd/e;->M:I

    .line 104
    .line 105
    if-le v1, v0, :cond_5

    .line 106
    .line 107
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 108
    .line 109
    .line 110
    :cond_5
    aget-byte v0, p3, v4

    .line 111
    .line 112
    shl-int/lit8 v0, v0, 0x10

    .line 113
    .line 114
    const/4 v1, 0x1

    .line 115
    if-ge v1, p2, :cond_6

    .line 116
    .line 117
    aget-byte p2, p3, v1

    .line 118
    .line 119
    and-int/lit16 p2, p2, 0xff

    .line 120
    .line 121
    shl-int/lit8 p2, p2, 0x8

    .line 122
    .line 123
    or-int/2addr v0, p2

    .line 124
    goto :goto_2

    .line 125
    :cond_6
    move v2, v1

    .line 126
    :goto_2
    iget-object p2, p0, Lkd/e;->H:[C

    .line 127
    .line 128
    iget p3, p0, Lkd/e;->M:I

    .line 129
    .line 130
    invoke-virtual {p1, v0, v2, p3, p2}, Lcom/fasterxml/jackson/core/a;->d(III[C)I

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    iput p1, p0, Lkd/e;->M:I

    .line 135
    .line 136
    sub-int/2addr p4, v2

    .line 137
    :cond_7
    return p4
.end method

.method public final Y0()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lkd/e;->M:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x4

    .line 4
    .line 5
    iget v1, p0, Lkd/e;->Q:I

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget v0, p0, Lkd/e;->M:I

    .line 13
    .line 14
    iget-object v1, p0, Lkd/e;->H:[C

    .line 15
    .line 16
    const/16 v2, 0x6e

    .line 17
    .line 18
    aput-char v2, v1, v0

    .line 19
    .line 20
    add-int/lit8 v2, v0, 0x1

    .line 21
    .line 22
    const/16 v3, 0x75

    .line 23
    .line 24
    aput-char v3, v1, v2

    .line 25
    .line 26
    add-int/lit8 v2, v0, 0x2

    .line 27
    .line 28
    const/16 v3, 0x6c

    .line 29
    .line 30
    aput-char v3, v1, v2

    .line 31
    .line 32
    add-int/lit8 v2, v0, 0x3

    .line 33
    .line 34
    aput-char v3, v1, v2

    .line 35
    .line 36
    add-int/lit8 v0, v0, 0x4

    .line 37
    .line 38
    iput v0, p0, Lkd/e;->M:I

    .line 39
    .line 40
    return-void
.end method

.method public final Z0(Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lkd/e;->M:I

    .line 2
    .line 3
    iget v1, p0, Lkd/e;->Q:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lkd/e;->H:[C

    .line 11
    .line 12
    iget v2, p0, Lkd/e;->M:I

    .line 13
    .line 14
    add-int/lit8 v3, v2, 0x1

    .line 15
    .line 16
    iput v3, p0, Lkd/e;->M:I

    .line 17
    .line 18
    iget-char v3, p0, Lkd/e;->y:C

    .line 19
    .line 20
    aput-char v3, v0, v2

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lkd/e;->L(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget p1, p0, Lkd/e;->M:I

    .line 26
    .line 27
    if-lt p1, v1, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 30
    .line 31
    .line 32
    :cond_1
    iget-object p1, p0, Lkd/e;->H:[C

    .line 33
    .line 34
    iget v0, p0, Lkd/e;->M:I

    .line 35
    .line 36
    add-int/lit8 v1, v0, 0x1

    .line 37
    .line 38
    iput v1, p0, Lkd/e;->M:I

    .line 39
    .line 40
    aput-char v3, p1, v0

    .line 41
    .line 42
    return-void
.end method

.method public final a1(Ljava/lang/String;)V
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v8, 0x0

    .line 10
    iget-object v9, v0, Lkd/e;->x:Ljava/io/Writer;

    .line 11
    .line 12
    iget v10, v0, Lkd/e;->Q:I

    .line 13
    .line 14
    if-le v1, v10, :cond_b

    .line 15
    .line 16
    invoke-virtual {v0}, Lkd/e;->S0()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result v11

    .line 23
    move v1, v8

    .line 24
    :goto_0
    add-int v2, v1, v10

    .line 25
    .line 26
    if-le v2, v11, :cond_0

    .line 27
    .line 28
    sub-int v2, v11, v1

    .line 29
    .line 30
    move v3, v2

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    move v3, v10

    .line 33
    :goto_1
    add-int v12, v1, v3

    .line 34
    .line 35
    iget-object v2, v0, Lkd/e;->H:[C

    .line 36
    .line 37
    invoke-virtual {v6, v1, v12, v2, v8}, Ljava/lang/String;->getChars(II[CI)V

    .line 38
    .line 39
    .line 40
    iget v13, v0, Lkd/b;->h:I

    .line 41
    .line 42
    if-eqz v13, :cond_5

    .line 43
    .line 44
    iget-object v14, v0, Lkd/b;->g:[I

    .line 45
    .line 46
    array-length v1, v14

    .line 47
    add-int/lit8 v2, v13, 0x1

    .line 48
    .line 49
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 50
    .line 51
    .line 52
    move-result v15

    .line 53
    move v1, v8

    .line 54
    move v2, v1

    .line 55
    move v4, v2

    .line 56
    :goto_2
    if-ge v1, v3, :cond_9

    .line 57
    .line 58
    :goto_3
    iget-object v5, v0, Lkd/e;->H:[C

    .line 59
    .line 60
    move/from16 v16, v4

    .line 61
    .line 62
    aget-char v4, v5, v1

    .line 63
    .line 64
    if-ge v4, v15, :cond_1

    .line 65
    .line 66
    aget v16, v14, v4

    .line 67
    .line 68
    if-eqz v16, :cond_2

    .line 69
    .line 70
    goto :goto_4

    .line 71
    :cond_1
    if-le v4, v13, :cond_2

    .line 72
    .line 73
    const/16 v16, -0x1

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 77
    .line 78
    if-lt v1, v3, :cond_4

    .line 79
    .line 80
    :goto_4
    sub-int v7, v1, v2

    .line 81
    .line 82
    if-lez v7, :cond_3

    .line 83
    .line 84
    invoke-virtual {v9, v5, v2, v7}, Ljava/io/Writer;->write([CII)V

    .line 85
    .line 86
    .line 87
    if-lt v1, v3, :cond_3

    .line 88
    .line 89
    goto :goto_7

    .line 90
    :cond_3
    add-int/lit8 v2, v1, 0x1

    .line 91
    .line 92
    iget-object v1, v0, Lkd/e;->H:[C

    .line 93
    .line 94
    move/from16 v5, v16

    .line 95
    .line 96
    invoke-virtual/range {v0 .. v5}, Lkd/e;->T0([CIICI)I

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    move v4, v2

    .line 101
    move v2, v1

    .line 102
    move v1, v4

    .line 103
    move v4, v5

    .line 104
    goto :goto_2

    .line 105
    :cond_4
    move/from16 v4, v16

    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_5
    iget-object v7, v0, Lkd/b;->g:[I

    .line 109
    .line 110
    array-length v13, v7

    .line 111
    move v1, v8

    .line 112
    move v2, v1

    .line 113
    :goto_5
    if-ge v1, v3, :cond_9

    .line 114
    .line 115
    :cond_6
    iget-object v4, v0, Lkd/e;->H:[C

    .line 116
    .line 117
    aget-char v5, v4, v1

    .line 118
    .line 119
    if-ge v5, v13, :cond_7

    .line 120
    .line 121
    aget v14, v7, v5

    .line 122
    .line 123
    if-eqz v14, :cond_7

    .line 124
    .line 125
    goto :goto_6

    .line 126
    :cond_7
    add-int/lit8 v1, v1, 0x1

    .line 127
    .line 128
    if-lt v1, v3, :cond_6

    .line 129
    .line 130
    :goto_6
    sub-int v14, v1, v2

    .line 131
    .line 132
    if-lez v14, :cond_8

    .line 133
    .line 134
    invoke-virtual {v9, v4, v2, v14}, Ljava/io/Writer;->write([CII)V

    .line 135
    .line 136
    .line 137
    if-lt v1, v3, :cond_8

    .line 138
    .line 139
    goto :goto_7

    .line 140
    :cond_8
    add-int/lit8 v2, v1, 0x1

    .line 141
    .line 142
    iget-object v1, v0, Lkd/e;->H:[C

    .line 143
    .line 144
    move v4, v5

    .line 145
    aget v5, v7, v4

    .line 146
    .line 147
    invoke-virtual/range {v0 .. v5}, Lkd/e;->T0([CIICI)I

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    move/from16 v17, v2

    .line 152
    .line 153
    move v2, v1

    .line 154
    move/from16 v1, v17

    .line 155
    .line 156
    goto :goto_5

    .line 157
    :cond_9
    :goto_7
    if-lt v12, v11, :cond_a

    .line 158
    .line 159
    goto/16 :goto_b

    .line 160
    .line 161
    :cond_a
    move v1, v12

    .line 162
    goto/16 :goto_0

    .line 163
    .line 164
    :cond_b
    iget v2, v0, Lkd/e;->M:I

    .line 165
    .line 166
    add-int/2addr v2, v1

    .line 167
    if-le v2, v10, :cond_c

    .line 168
    .line 169
    invoke-virtual {v0}, Lkd/e;->S0()V

    .line 170
    .line 171
    .line 172
    :cond_c
    iget-object v2, v0, Lkd/e;->H:[C

    .line 173
    .line 174
    iget v3, v0, Lkd/e;->M:I

    .line 175
    .line 176
    invoke-virtual {v6, v8, v1, v2, v3}, Ljava/lang/String;->getChars(II[CI)V

    .line 177
    .line 178
    .line 179
    iget v2, v0, Lkd/b;->h:I

    .line 180
    .line 181
    if-eqz v2, :cond_11

    .line 182
    .line 183
    iget v3, v0, Lkd/e;->M:I

    .line 184
    .line 185
    add-int/2addr v3, v1

    .line 186
    iget-object v1, v0, Lkd/b;->g:[I

    .line 187
    .line 188
    array-length v4, v1

    .line 189
    add-int/lit8 v5, v2, 0x1

    .line 190
    .line 191
    invoke-static {v4, v5}, Ljava/lang/Math;->min(II)I

    .line 192
    .line 193
    .line 194
    move-result v4

    .line 195
    :goto_8
    iget v5, v0, Lkd/e;->M:I

    .line 196
    .line 197
    if-ge v5, v3, :cond_15

    .line 198
    .line 199
    :cond_d
    iget-object v5, v0, Lkd/e;->H:[C

    .line 200
    .line 201
    iget v6, v0, Lkd/e;->M:I

    .line 202
    .line 203
    aget-char v7, v5, v6

    .line 204
    .line 205
    if-ge v7, v4, :cond_e

    .line 206
    .line 207
    aget v8, v1, v7

    .line 208
    .line 209
    if-eqz v8, :cond_10

    .line 210
    .line 211
    goto :goto_9

    .line 212
    :cond_e
    if-le v7, v2, :cond_10

    .line 213
    .line 214
    const/4 v8, -0x1

    .line 215
    :goto_9
    iget v10, v0, Lkd/e;->L:I

    .line 216
    .line 217
    sub-int/2addr v6, v10

    .line 218
    if-lez v6, :cond_f

    .line 219
    .line 220
    invoke-virtual {v9, v5, v10, v6}, Ljava/io/Writer;->write([CII)V

    .line 221
    .line 222
    .line 223
    :cond_f
    iget v5, v0, Lkd/e;->M:I

    .line 224
    .line 225
    add-int/lit8 v5, v5, 0x1

    .line 226
    .line 227
    iput v5, v0, Lkd/e;->M:I

    .line 228
    .line 229
    invoke-virtual {v0, v7, v8}, Lkd/e;->U0(CI)V

    .line 230
    .line 231
    .line 232
    goto :goto_8

    .line 233
    :cond_10
    add-int/lit8 v6, v6, 0x1

    .line 234
    .line 235
    iput v6, v0, Lkd/e;->M:I

    .line 236
    .line 237
    if-lt v6, v3, :cond_d

    .line 238
    .line 239
    goto :goto_b

    .line 240
    :cond_11
    iget v2, v0, Lkd/e;->M:I

    .line 241
    .line 242
    add-int/2addr v2, v1

    .line 243
    iget-object v1, v0, Lkd/b;->g:[I

    .line 244
    .line 245
    array-length v3, v1

    .line 246
    :goto_a
    iget v4, v0, Lkd/e;->M:I

    .line 247
    .line 248
    if-ge v4, v2, :cond_15

    .line 249
    .line 250
    :cond_12
    iget-object v4, v0, Lkd/e;->H:[C

    .line 251
    .line 252
    iget v5, v0, Lkd/e;->M:I

    .line 253
    .line 254
    aget-char v6, v4, v5

    .line 255
    .line 256
    if-ge v6, v3, :cond_14

    .line 257
    .line 258
    aget v6, v1, v6

    .line 259
    .line 260
    if-eqz v6, :cond_14

    .line 261
    .line 262
    iget v6, v0, Lkd/e;->L:I

    .line 263
    .line 264
    sub-int/2addr v5, v6

    .line 265
    if-lez v5, :cond_13

    .line 266
    .line 267
    invoke-virtual {v9, v4, v6, v5}, Ljava/io/Writer;->write([CII)V

    .line 268
    .line 269
    .line 270
    :cond_13
    iget-object v4, v0, Lkd/e;->H:[C

    .line 271
    .line 272
    iget v5, v0, Lkd/e;->M:I

    .line 273
    .line 274
    add-int/lit8 v6, v5, 0x1

    .line 275
    .line 276
    iput v6, v0, Lkd/e;->M:I

    .line 277
    .line 278
    aget-char v4, v4, v5

    .line 279
    .line 280
    aget v5, v1, v4

    .line 281
    .line 282
    invoke-virtual {v0, v4, v5}, Lkd/e;->U0(CI)V

    .line 283
    .line 284
    .line 285
    goto :goto_a

    .line 286
    :cond_14
    add-int/lit8 v5, v5, 0x1

    .line 287
    .line 288
    iput v5, v0, Lkd/e;->M:I

    .line 289
    .line 290
    if-lt v5, v2, :cond_12

    .line 291
    .line 292
    :cond_15
    :goto_b
    return-void
.end method

.method public final c0([CI)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ge p2, v0, :cond_1

    .line 5
    .line 6
    iget v0, p0, Lkd/e;->Q:I

    .line 7
    .line 8
    iget v2, p0, Lkd/e;->M:I

    .line 9
    .line 10
    sub-int/2addr v0, v2

    .line 11
    if-le p2, v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lkd/e;->H:[C

    .line 17
    .line 18
    iget v2, p0, Lkd/e;->M:I

    .line 19
    .line 20
    invoke-static {p1, v1, v0, v2, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 21
    .line 22
    .line 23
    iget p1, p0, Lkd/e;->M:I

    .line 24
    .line 25
    add-int/2addr p1, p2

    .line 26
    iput p1, p0, Lkd/e;->M:I

    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Lkd/e;->x:Ljava/io/Writer;

    .line 33
    .line 34
    invoke-virtual {p0, p1, v1, p2}, Ljava/io/Writer;->write([CII)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final close()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lkd/e;->H:[C

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    sget-object v0, Lcom/fasterxml/jackson/core/f$b;->AUTO_CLOSE_JSON_CONTENT:Lcom/fasterxml/jackson/core/f$b;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lid/a;->M0(Lcom/fasterxml/jackson/core/f$b;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    :goto_0
    iget-object v0, p0, Lid/a;->d:Lkd/c;

    .line 15
    .line 16
    iget v0, v0, Lcom/fasterxml/jackson/core/j;->a:I

    .line 17
    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lkd/e;->l()V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v2, 0x2

    .line 25
    if-ne v0, v2, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Lkd/e;->m()V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 32
    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    iput v0, p0, Lkd/e;->L:I

    .line 36
    .line 37
    iput v0, p0, Lkd/e;->M:I

    .line 38
    .line 39
    iget-object v0, p0, Lkd/b;->f:Li2/a;

    .line 40
    .line 41
    iget-object v2, p0, Lkd/e;->x:Ljava/io/Writer;

    .line 42
    .line 43
    if-eqz v2, :cond_3

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    sget-object v3, Lcom/fasterxml/jackson/core/f$b;->AUTO_CLOSE_TARGET:Lcom/fasterxml/jackson/core/f$b;

    .line 49
    .line 50
    invoke-virtual {p0, v3}, Lid/a;->M0(Lcom/fasterxml/jackson/core/f$b;)Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_2

    .line 55
    .line 56
    invoke-virtual {v2}, Ljava/io/Writer;->close()V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    sget-object v3, Lcom/fasterxml/jackson/core/f$b;->FLUSH_PASSED_TO_STREAM:Lcom/fasterxml/jackson/core/f$b;

    .line 61
    .line 62
    invoke-virtual {p0, v3}, Lid/a;->M0(Lcom/fasterxml/jackson/core/f$b;)Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-eqz v3, :cond_3

    .line 67
    .line 68
    invoke-virtual {v2}, Ljava/io/Writer;->flush()V

    .line 69
    .line 70
    .line 71
    :cond_3
    :goto_1
    iget-object v2, p0, Lkd/e;->H:[C

    .line 72
    .line 73
    if-eqz v2, :cond_6

    .line 74
    .line 75
    const/4 v3, 0x0

    .line 76
    iput-object v3, p0, Lkd/e;->H:[C

    .line 77
    .line 78
    iget-object p0, v0, Li2/a;->d:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast p0, [C

    .line 81
    .line 82
    if-eq v2, p0, :cond_5

    .line 83
    .line 84
    array-length v4, v2

    .line 85
    array-length p0, p0

    .line 86
    if-lt v4, p0, :cond_4

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 90
    .line 91
    const-string v0, "Trying to release buffer smaller than original"

    .line 92
    .line 93
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw p0

    .line 97
    :cond_5
    :goto_2
    iput-object v3, v0, Li2/a;->d:Ljava/lang/Object;

    .line 98
    .line 99
    iget-object p0, v0, Li2/a;->a:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast p0, Lnd/a;

    .line 102
    .line 103
    iget-object p0, p0, Lnd/a;->b:[[C

    .line 104
    .line 105
    aput-object v2, p0, v1

    .line 106
    .line 107
    :cond_6
    return-void
.end method

.method public final e0()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "start an array"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lkd/e;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lid/a;->d:Lkd/c;

    .line 7
    .line 8
    iget-object v1, v0, Lkd/c;->e:Lkd/c;

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    const/4 v3, 0x0

    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    new-instance v1, Lkd/c;

    .line 15
    .line 16
    iget-object v4, v0, Lkd/c;->d:Lkd/a;

    .line 17
    .line 18
    if-nez v4, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance v3, Lkd/a;

    .line 22
    .line 23
    iget-object v4, v4, Lkd/a;->a:Lkd/b;

    .line 24
    .line 25
    invoke-direct {v3, v4}, Lkd/a;-><init>(Lkd/b;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    invoke-direct {v1, v2, v0, v3}, Lkd/c;-><init>(ILkd/c;Lkd/a;)V

    .line 29
    .line 30
    .line 31
    iput-object v1, v0, Lkd/c;->e:Lkd/c;

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    iput v2, v1, Lcom/fasterxml/jackson/core/j;->a:I

    .line 35
    .line 36
    const/4 v0, -0x1

    .line 37
    iput v0, v1, Lcom/fasterxml/jackson/core/j;->b:I

    .line 38
    .line 39
    iput-object v3, v1, Lkd/c;->f:Ljava/lang/String;

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    iput-boolean v0, v1, Lkd/c;->h:Z

    .line 43
    .line 44
    iput-object v3, v1, Lkd/c;->g:Ljava/lang/Object;

    .line 45
    .line 46
    iget-object v0, v1, Lkd/c;->d:Lkd/a;

    .line 47
    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    iput-object v3, v0, Lkd/a;->b:Ljava/lang/String;

    .line 51
    .line 52
    iput-object v3, v0, Lkd/a;->c:Ljava/lang/String;

    .line 53
    .line 54
    iput-object v3, v0, Lkd/a;->d:Ljava/util/HashSet;

    .line 55
    .line 56
    :cond_2
    :goto_1
    iput-object v1, p0, Lid/a;->d:Lkd/c;

    .line 57
    .line 58
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->a:Lcom/fasterxml/jackson/core/m;

    .line 59
    .line 60
    if-eqz v0, :cond_3

    .line 61
    .line 62
    invoke-interface {v0, p0}, Lcom/fasterxml/jackson/core/m;->i(Lkd/b;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_3
    iget v0, p0, Lkd/e;->M:I

    .line 67
    .line 68
    iget v1, p0, Lkd/e;->Q:I

    .line 69
    .line 70
    if-lt v0, v1, :cond_4

    .line 71
    .line 72
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 73
    .line 74
    .line 75
    :cond_4
    iget-object v0, p0, Lkd/e;->H:[C

    .line 76
    .line 77
    iget v1, p0, Lkd/e;->M:I

    .line 78
    .line 79
    add-int/lit8 v2, v1, 0x1

    .line 80
    .line 81
    iput v2, p0, Lkd/e;->M:I

    .line 82
    .line 83
    const/16 p0, 0x5b

    .line 84
    .line 85
    aput-char p0, v0, v1

    .line 86
    .line 87
    return-void
.end method

.method public final f0()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "start an object"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lkd/e;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lid/a;->d:Lkd/c;

    .line 7
    .line 8
    invoke-virtual {v0}, Lkd/c;->c()Lkd/c;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lid/a;->d:Lkd/c;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->a:Lcom/fasterxml/jackson/core/m;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-interface {v0, p0}, Lcom/fasterxml/jackson/core/m;->d(Lkd/b;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    iget v0, p0, Lkd/e;->M:I

    .line 23
    .line 24
    iget v1, p0, Lkd/e;->Q:I

    .line 25
    .line 26
    if-lt v0, v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 29
    .line 30
    .line 31
    :cond_1
    iget-object v0, p0, Lkd/e;->H:[C

    .line 32
    .line 33
    iget v1, p0, Lkd/e;->M:I

    .line 34
    .line 35
    add-int/lit8 v2, v1, 0x1

    .line 36
    .line 37
    iput v2, p0, Lkd/e;->M:I

    .line 38
    .line 39
    const/16 p0, 0x7b

    .line 40
    .line 41
    aput-char p0, v0, v1

    .line 42
    .line 43
    return-void
.end method

.method public final flush()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lkd/e;->x:Ljava/io/Writer;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    sget-object v1, Lcom/fasterxml/jackson/core/f$b;->FLUSH_PASSED_TO_STREAM:Lcom/fasterxml/jackson/core/f$b;

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Lid/a;->M0(Lcom/fasterxml/jackson/core/f$b;)Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/io/Writer;->flush()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final i(Lcom/fasterxml/jackson/core/a;LBd/f;I)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/e;
        }
    .end annotation

    .line 1
    const-string v0, "Too few bytes available: missing "

    .line 2
    .line 3
    const-string v1, "write a binary value"

    .line 4
    .line 5
    invoke-virtual {p0, v1}, Lkd/e;->L0(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, Lkd/e;->M:I

    .line 9
    .line 10
    iget v2, p0, Lkd/e;->Q:I

    .line 11
    .line 12
    if-lt v1, v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v1, p0, Lkd/e;->H:[C

    .line 18
    .line 19
    iget v3, p0, Lkd/e;->M:I

    .line 20
    .line 21
    add-int/lit8 v4, v3, 0x1

    .line 22
    .line 23
    iput v4, p0, Lkd/e;->M:I

    .line 24
    .line 25
    iget-char v4, p0, Lkd/e;->y:C

    .line 26
    .line 27
    aput-char v4, v1, v3

    .line 28
    .line 29
    iget-object v1, p0, Lkd/b;->f:Li2/a;

    .line 30
    .line 31
    iget-object v3, v1, Li2/a;->c:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v3, [B

    .line 34
    .line 35
    if-nez v3, :cond_4

    .line 36
    .line 37
    iget-object v3, v1, Li2/a;->a:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v3, Lnd/a;

    .line 40
    .line 41
    const/4 v5, 0x3

    .line 42
    invoke-virtual {v3, v5}, Lnd/a;->a(I)[B

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    iput-object v3, v1, Li2/a;->c:Ljava/lang/Object;

    .line 47
    .line 48
    if-gez p3, :cond_1

    .line 49
    .line 50
    :try_start_0
    invoke-virtual {p0, p1, p2, v3}, Lkd/e;->W0(Lcom/fasterxml/jackson/core/a;LBd/f;[B)I

    .line 51
    .line 52
    .line 53
    move-result p3

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    invoke-virtual {p0, p1, p2, v3, p3}, Lkd/e;->X0(Lcom/fasterxml/jackson/core/a;LBd/f;[BI)I

    .line 56
    .line 57
    .line 58
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    if-gtz p1, :cond_3

    .line 60
    .line 61
    :goto_0
    invoke-virtual {v1, v3}, Li2/a;->b([B)V

    .line 62
    .line 63
    .line 64
    iget p1, p0, Lkd/e;->M:I

    .line 65
    .line 66
    if-lt p1, v2, :cond_2

    .line 67
    .line 68
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 69
    .line 70
    .line 71
    :cond_2
    iget-object p1, p0, Lkd/e;->H:[C

    .line 72
    .line 73
    iget p2, p0, Lkd/e;->M:I

    .line 74
    .line 75
    add-int/lit8 v0, p2, 0x1

    .line 76
    .line 77
    iput v0, p0, Lkd/e;->M:I

    .line 78
    .line 79
    aput-char v4, p1, p2

    .line 80
    .line 81
    return p3

    .line 82
    :cond_3
    :try_start_1
    new-instance p2, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string p1, " bytes (out of "

    .line 91
    .line 92
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string p1, ")"

    .line 99
    .line 100
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->a(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    const/4 p0, 0x0

    .line 111
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 112
    :catchall_0
    move-exception p0

    .line 113
    invoke-virtual {v1, v3}, Li2/a;->b([B)V

    .line 114
    .line 115
    .line 116
    throw p0

    .line 117
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 118
    .line 119
    const-string p1, "Trying to call same allocXxx() method second time"

    .line 120
    .line 121
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    throw p0
.end method

.method public final j(Lcom/fasterxml/jackson/core/a;[BII)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/e;
        }
    .end annotation

    .line 1
    const-string v0, "write a binary value"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lkd/e;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lkd/e;->M:I

    .line 7
    .line 8
    iget v1, p0, Lkd/e;->Q:I

    .line 9
    .line 10
    if-lt v0, v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lkd/e;->H:[C

    .line 16
    .line 17
    iget v2, p0, Lkd/e;->M:I

    .line 18
    .line 19
    add-int/lit8 v3, v2, 0x1

    .line 20
    .line 21
    iput v3, p0, Lkd/e;->M:I

    .line 22
    .line 23
    iget-char v3, p0, Lkd/e;->y:C

    .line 24
    .line 25
    aput-char v3, v0, v2

    .line 26
    .line 27
    add-int/2addr p4, p3

    .line 28
    add-int/lit8 v0, p4, -0x3

    .line 29
    .line 30
    add-int/lit8 v2, v1, -0x6

    .line 31
    .line 32
    iget v4, p1, Lcom/fasterxml/jackson/core/a;->g:I

    .line 33
    .line 34
    const/4 v5, 0x2

    .line 35
    :goto_0
    shr-int/2addr v4, v5

    .line 36
    :cond_1
    if-gt p3, v0, :cond_3

    .line 37
    .line 38
    iget v6, p0, Lkd/e;->M:I

    .line 39
    .line 40
    if-le v6, v2, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 43
    .line 44
    .line 45
    :cond_2
    add-int/lit8 v6, p3, 0x1

    .line 46
    .line 47
    aget-byte v7, p2, p3

    .line 48
    .line 49
    shl-int/lit8 v7, v7, 0x8

    .line 50
    .line 51
    add-int/lit8 v8, p3, 0x2

    .line 52
    .line 53
    aget-byte v6, p2, v6

    .line 54
    .line 55
    and-int/lit16 v6, v6, 0xff

    .line 56
    .line 57
    or-int/2addr v6, v7

    .line 58
    shl-int/lit8 v6, v6, 0x8

    .line 59
    .line 60
    add-int/lit8 p3, p3, 0x3

    .line 61
    .line 62
    aget-byte v7, p2, v8

    .line 63
    .line 64
    and-int/lit16 v7, v7, 0xff

    .line 65
    .line 66
    or-int/2addr v6, v7

    .line 67
    iget-object v7, p0, Lkd/e;->H:[C

    .line 68
    .line 69
    iget v8, p0, Lkd/e;->M:I

    .line 70
    .line 71
    invoke-virtual {p1, v7, v6, v8}, Lcom/fasterxml/jackson/core/a;->b([CII)I

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    iput v6, p0, Lkd/e;->M:I

    .line 76
    .line 77
    add-int/lit8 v4, v4, -0x1

    .line 78
    .line 79
    if-gtz v4, :cond_1

    .line 80
    .line 81
    iget-object v4, p0, Lkd/e;->H:[C

    .line 82
    .line 83
    add-int/lit8 v7, v6, 0x1

    .line 84
    .line 85
    iput v7, p0, Lkd/e;->M:I

    .line 86
    .line 87
    const/16 v8, 0x5c

    .line 88
    .line 89
    aput-char v8, v4, v6

    .line 90
    .line 91
    add-int/lit8 v6, v6, 0x2

    .line 92
    .line 93
    iput v6, p0, Lkd/e;->M:I

    .line 94
    .line 95
    const/16 v6, 0x6e

    .line 96
    .line 97
    aput-char v6, v4, v7

    .line 98
    .line 99
    iget v4, p1, Lcom/fasterxml/jackson/core/a;->g:I

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_3
    sub-int/2addr p4, p3

    .line 103
    if-lez p4, :cond_6

    .line 104
    .line 105
    iget v0, p0, Lkd/e;->M:I

    .line 106
    .line 107
    if-le v0, v2, :cond_4

    .line 108
    .line 109
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 110
    .line 111
    .line 112
    :cond_4
    add-int/lit8 v0, p3, 0x1

    .line 113
    .line 114
    aget-byte p3, p2, p3

    .line 115
    .line 116
    shl-int/lit8 p3, p3, 0x10

    .line 117
    .line 118
    if-ne p4, v5, :cond_5

    .line 119
    .line 120
    aget-byte p2, p2, v0

    .line 121
    .line 122
    and-int/lit16 p2, p2, 0xff

    .line 123
    .line 124
    shl-int/lit8 p2, p2, 0x8

    .line 125
    .line 126
    or-int/2addr p3, p2

    .line 127
    :cond_5
    iget-object p2, p0, Lkd/e;->H:[C

    .line 128
    .line 129
    iget v0, p0, Lkd/e;->M:I

    .line 130
    .line 131
    invoke-virtual {p1, p3, p4, v0, p2}, Lcom/fasterxml/jackson/core/a;->d(III[C)I

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    iput p1, p0, Lkd/e;->M:I

    .line 136
    .line 137
    :cond_6
    iget p1, p0, Lkd/e;->M:I

    .line 138
    .line 139
    if-lt p1, v1, :cond_7

    .line 140
    .line 141
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 142
    .line 143
    .line 144
    :cond_7
    iget-object p1, p0, Lkd/e;->H:[C

    .line 145
    .line 146
    iget p2, p0, Lkd/e;->M:I

    .line 147
    .line 148
    add-int/lit8 p3, p2, 0x1

    .line 149
    .line 150
    iput p3, p0, Lkd/e;->M:I

    .line 151
    .line 152
    aput-char v3, p1, p2

    .line 153
    .line 154
    return-void
.end method

.method public final k(Z)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "write a boolean value"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lkd/e;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lkd/e;->M:I

    .line 7
    .line 8
    add-int/lit8 v0, v0, 0x5

    .line 9
    .line 10
    iget v1, p0, Lkd/e;->Q:I

    .line 11
    .line 12
    if-lt v0, v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget v0, p0, Lkd/e;->M:I

    .line 18
    .line 19
    iget-object v1, p0, Lkd/e;->H:[C

    .line 20
    .line 21
    const/16 v2, 0x65

    .line 22
    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    const/16 p1, 0x74

    .line 26
    .line 27
    aput-char p1, v1, v0

    .line 28
    .line 29
    add-int/lit8 p1, v0, 0x1

    .line 30
    .line 31
    const/16 v3, 0x72

    .line 32
    .line 33
    aput-char v3, v1, p1

    .line 34
    .line 35
    add-int/lit8 p1, v0, 0x2

    .line 36
    .line 37
    const/16 v3, 0x75

    .line 38
    .line 39
    aput-char v3, v1, p1

    .line 40
    .line 41
    add-int/lit8 v0, v0, 0x3

    .line 42
    .line 43
    aput-char v2, v1, v0

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/16 p1, 0x66

    .line 47
    .line 48
    aput-char p1, v1, v0

    .line 49
    .line 50
    add-int/lit8 p1, v0, 0x1

    .line 51
    .line 52
    const/16 v3, 0x61

    .line 53
    .line 54
    aput-char v3, v1, p1

    .line 55
    .line 56
    add-int/lit8 p1, v0, 0x2

    .line 57
    .line 58
    const/16 v3, 0x6c

    .line 59
    .line 60
    aput-char v3, v1, p1

    .line 61
    .line 62
    add-int/lit8 p1, v0, 0x3

    .line 63
    .line 64
    const/16 v3, 0x73

    .line 65
    .line 66
    aput-char v3, v1, p1

    .line 67
    .line 68
    add-int/lit8 v0, v0, 0x4

    .line 69
    .line 70
    aput-char v2, v1, v0

    .line 71
    .line 72
    :goto_0
    add-int/lit8 v0, v0, 0x1

    .line 73
    .line 74
    iput v0, p0, Lkd/e;->M:I

    .line 75
    .line 76
    return-void
.end method

.method public final l()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lid/a;->d:Lkd/c;

    .line 2
    .line 3
    iget v1, v0, Lcom/fasterxml/jackson/core/j;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v1, v2, :cond_0

    .line 7
    .line 8
    move v1, v2

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    :goto_0
    const/4 v3, 0x0

    .line 12
    if-eqz v1, :cond_3

    .line 13
    .line 14
    iget-object v1, p0, Lcom/fasterxml/jackson/core/f;->a:Lcom/fasterxml/jackson/core/m;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    iget v0, v0, Lcom/fasterxml/jackson/core/j;->b:I

    .line 19
    .line 20
    add-int/2addr v0, v2

    .line 21
    invoke-interface {v1, p0, v0}, Lcom/fasterxml/jackson/core/m;->h(Lkd/b;I)V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    iget v0, p0, Lkd/e;->M:I

    .line 26
    .line 27
    iget v1, p0, Lkd/e;->Q:I

    .line 28
    .line 29
    if-lt v0, v1, :cond_2

    .line 30
    .line 31
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 32
    .line 33
    .line 34
    :cond_2
    iget-object v0, p0, Lkd/e;->H:[C

    .line 35
    .line 36
    iget v1, p0, Lkd/e;->M:I

    .line 37
    .line 38
    add-int/lit8 v2, v1, 0x1

    .line 39
    .line 40
    iput v2, p0, Lkd/e;->M:I

    .line 41
    .line 42
    const/16 v2, 0x5d

    .line 43
    .line 44
    aput-char v2, v0, v1

    .line 45
    .line 46
    :goto_1
    iget-object v0, p0, Lid/a;->d:Lkd/c;

    .line 47
    .line 48
    iput-object v3, v0, Lkd/c;->g:Ljava/lang/Object;

    .line 49
    .line 50
    iget-object v0, v0, Lkd/c;->c:Lkd/c;

    .line 51
    .line 52
    iput-object v0, p0, Lid/a;->d:Lkd/c;

    .line 53
    .line 54
    return-void

    .line 55
    :cond_3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/j;->b()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const-string v1, "Current context not Array but "

    .line 60
    .line 61
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {p0, v0}, Lcom/fasterxml/jackson/core/f;->a(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw v3
.end method

.method public final l0(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "start an object"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lkd/e;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lid/a;->d:Lkd/c;

    .line 7
    .line 8
    invoke-virtual {v0}, Lkd/c;->c()Lkd/c;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lid/a;->d:Lkd/c;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iput-object p1, v0, Lkd/c;->g:Ljava/lang/Object;

    .line 17
    .line 18
    :cond_0
    iget-object p1, p0, Lcom/fasterxml/jackson/core/f;->a:Lcom/fasterxml/jackson/core/m;

    .line 19
    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-interface {p1, p0}, Lcom/fasterxml/jackson/core/m;->d(Lkd/b;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    iget p1, p0, Lkd/e;->M:I

    .line 27
    .line 28
    iget v0, p0, Lkd/e;->Q:I

    .line 29
    .line 30
    if-lt p1, v0, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 33
    .line 34
    .line 35
    :cond_2
    iget-object p1, p0, Lkd/e;->H:[C

    .line 36
    .line 37
    iget v0, p0, Lkd/e;->M:I

    .line 38
    .line 39
    add-int/lit8 v1, v0, 0x1

    .line 40
    .line 41
    iput v1, p0, Lkd/e;->M:I

    .line 42
    .line 43
    const/16 p0, 0x7b

    .line 44
    .line 45
    aput-char p0, p1, v0

    .line 46
    .line 47
    return-void
.end method

.method public final m()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lid/a;->d:Lkd/c;

    .line 2
    .line 3
    iget v1, v0, Lcom/fasterxml/jackson/core/j;->a:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-ne v1, v2, :cond_0

    .line 8
    .line 9
    move v1, v3

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    const/4 v2, 0x0

    .line 13
    if-eqz v1, :cond_3

    .line 14
    .line 15
    iget-object v1, p0, Lcom/fasterxml/jackson/core/f;->a:Lcom/fasterxml/jackson/core/m;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget v0, v0, Lcom/fasterxml/jackson/core/j;->b:I

    .line 20
    .line 21
    add-int/2addr v0, v3

    .line 22
    invoke-interface {v1, p0, v0}, Lcom/fasterxml/jackson/core/m;->f(Lkd/b;I)V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    iget v0, p0, Lkd/e;->M:I

    .line 27
    .line 28
    iget v1, p0, Lkd/e;->Q:I

    .line 29
    .line 30
    if-lt v0, v1, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 33
    .line 34
    .line 35
    :cond_2
    iget-object v0, p0, Lkd/e;->H:[C

    .line 36
    .line 37
    iget v1, p0, Lkd/e;->M:I

    .line 38
    .line 39
    add-int/lit8 v3, v1, 0x1

    .line 40
    .line 41
    iput v3, p0, Lkd/e;->M:I

    .line 42
    .line 43
    const/16 v3, 0x7d

    .line 44
    .line 45
    aput-char v3, v0, v1

    .line 46
    .line 47
    :goto_1
    iget-object v0, p0, Lid/a;->d:Lkd/c;

    .line 48
    .line 49
    iput-object v2, v0, Lkd/c;->g:Ljava/lang/Object;

    .line 50
    .line 51
    iget-object v0, v0, Lkd/c;->c:Lkd/c;

    .line 52
    .line 53
    iput-object v0, p0, Lid/a;->d:Lkd/c;

    .line 54
    .line 55
    return-void

    .line 56
    :cond_3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/j;->b()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const-string v1, "Current context not Object but "

    .line 61
    .line 62
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {p0, v0}, Lcom/fasterxml/jackson/core/f;->a(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw v2
.end method

.method public final n(Ljava/lang/String;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lid/a;->d:Lkd/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lkd/c;->d(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x4

    .line 8
    if-eq v0, v1, :cond_a

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    move v0, v1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    iget-object v2, p0, Lcom/fasterxml/jackson/core/f;->a:Lcom/fasterxml/jackson/core/m;

    .line 17
    .line 18
    iget-char v3, p0, Lkd/e;->y:C

    .line 19
    .line 20
    iget v4, p0, Lkd/e;->Q:I

    .line 21
    .line 22
    if-eqz v2, :cond_5

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-interface {v2, p0}, Lcom/fasterxml/jackson/core/m;->e(Lkd/b;)V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    invoke-interface {v2, p0}, Lcom/fasterxml/jackson/core/m;->c(Lcom/fasterxml/jackson/core/f;)V

    .line 31
    .line 32
    .line 33
    :goto_1
    iget-boolean v0, p0, Lkd/b;->k:Z

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lkd/e;->a1(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    iget v0, p0, Lkd/e;->M:I

    .line 42
    .line 43
    if-lt v0, v4, :cond_3

    .line 44
    .line 45
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 46
    .line 47
    .line 48
    :cond_3
    iget-object v0, p0, Lkd/e;->H:[C

    .line 49
    .line 50
    iget v1, p0, Lkd/e;->M:I

    .line 51
    .line 52
    add-int/lit8 v2, v1, 0x1

    .line 53
    .line 54
    iput v2, p0, Lkd/e;->M:I

    .line 55
    .line 56
    aput-char v3, v0, v1

    .line 57
    .line 58
    invoke-virtual {p0, p1}, Lkd/e;->a1(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    iget p1, p0, Lkd/e;->M:I

    .line 62
    .line 63
    if-lt p1, v4, :cond_4

    .line 64
    .line 65
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 66
    .line 67
    .line 68
    :cond_4
    iget-object p1, p0, Lkd/e;->H:[C

    .line 69
    .line 70
    iget v0, p0, Lkd/e;->M:I

    .line 71
    .line 72
    add-int/lit8 v1, v0, 0x1

    .line 73
    .line 74
    iput v1, p0, Lkd/e;->M:I

    .line 75
    .line 76
    aput-char v3, p1, v0

    .line 77
    .line 78
    return-void

    .line 79
    :cond_5
    iget v2, p0, Lkd/e;->M:I

    .line 80
    .line 81
    add-int/2addr v2, v1

    .line 82
    if-lt v2, v4, :cond_6

    .line 83
    .line 84
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 85
    .line 86
    .line 87
    :cond_6
    if-eqz v0, :cond_7

    .line 88
    .line 89
    iget-object v0, p0, Lkd/e;->H:[C

    .line 90
    .line 91
    iget v1, p0, Lkd/e;->M:I

    .line 92
    .line 93
    add-int/lit8 v2, v1, 0x1

    .line 94
    .line 95
    iput v2, p0, Lkd/e;->M:I

    .line 96
    .line 97
    const/16 v2, 0x2c

    .line 98
    .line 99
    aput-char v2, v0, v1

    .line 100
    .line 101
    :cond_7
    iget-boolean v0, p0, Lkd/b;->k:Z

    .line 102
    .line 103
    if-eqz v0, :cond_8

    .line 104
    .line 105
    invoke-virtual {p0, p1}, Lkd/e;->a1(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :cond_8
    iget-object v0, p0, Lkd/e;->H:[C

    .line 110
    .line 111
    iget v1, p0, Lkd/e;->M:I

    .line 112
    .line 113
    add-int/lit8 v2, v1, 0x1

    .line 114
    .line 115
    iput v2, p0, Lkd/e;->M:I

    .line 116
    .line 117
    aput-char v3, v0, v1

    .line 118
    .line 119
    invoke-virtual {p0, p1}, Lkd/e;->a1(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    iget p1, p0, Lkd/e;->M:I

    .line 123
    .line 124
    if-lt p1, v4, :cond_9

    .line 125
    .line 126
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 127
    .line 128
    .line 129
    :cond_9
    iget-object p1, p0, Lkd/e;->H:[C

    .line 130
    .line 131
    iget v0, p0, Lkd/e;->M:I

    .line 132
    .line 133
    add-int/lit8 v1, v0, 0x1

    .line 134
    .line 135
    iput v1, p0, Lkd/e;->M:I

    .line 136
    .line 137
    aput-char v3, p1, v0

    .line 138
    .line 139
    return-void

    .line 140
    :cond_a
    const-string p1, "Can not write a field name, expecting a value"

    .line 141
    .line 142
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->a(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    const/4 p0, 0x0

    .line 146
    throw p0
.end method

.method public final o(Ljd/e;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lid/a;->d:Lkd/c;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljd/e;->e()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lkd/c;->d(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x4

    .line 12
    if-eq v0, v1, :cond_b

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    move v0, v1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v0, v2

    .line 21
    :goto_0
    iget-object v3, p0, Lcom/fasterxml/jackson/core/f;->a:Lcom/fasterxml/jackson/core/m;

    .line 22
    .line 23
    iget-char v4, p0, Lkd/e;->y:C

    .line 24
    .line 25
    iget v5, p0, Lkd/e;->Q:I

    .line 26
    .line 27
    if-eqz v3, :cond_5

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-interface {v3, p0}, Lcom/fasterxml/jackson/core/m;->e(Lkd/b;)V

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-interface {v3, p0}, Lcom/fasterxml/jackson/core/m;->c(Lcom/fasterxml/jackson/core/f;)V

    .line 36
    .line 37
    .line 38
    :goto_1
    invoke-virtual {p1}, Ljd/e;->b()[C

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iget-boolean v0, p0, Lkd/b;->k:Z

    .line 43
    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    array-length v0, p1

    .line 47
    invoke-virtual {p0, p1, v0}, Lkd/e;->c0([CI)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    iget v0, p0, Lkd/e;->M:I

    .line 52
    .line 53
    if-lt v0, v5, :cond_3

    .line 54
    .line 55
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 56
    .line 57
    .line 58
    :cond_3
    iget-object v0, p0, Lkd/e;->H:[C

    .line 59
    .line 60
    iget v1, p0, Lkd/e;->M:I

    .line 61
    .line 62
    add-int/lit8 v2, v1, 0x1

    .line 63
    .line 64
    iput v2, p0, Lkd/e;->M:I

    .line 65
    .line 66
    aput-char v4, v0, v1

    .line 67
    .line 68
    array-length v0, p1

    .line 69
    invoke-virtual {p0, p1, v0}, Lkd/e;->c0([CI)V

    .line 70
    .line 71
    .line 72
    iget p1, p0, Lkd/e;->M:I

    .line 73
    .line 74
    if-lt p1, v5, :cond_4

    .line 75
    .line 76
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 77
    .line 78
    .line 79
    :cond_4
    iget-object p1, p0, Lkd/e;->H:[C

    .line 80
    .line 81
    iget v0, p0, Lkd/e;->M:I

    .line 82
    .line 83
    add-int/lit8 v1, v0, 0x1

    .line 84
    .line 85
    iput v1, p0, Lkd/e;->M:I

    .line 86
    .line 87
    aput-char v4, p1, v0

    .line 88
    .line 89
    return-void

    .line 90
    :cond_5
    iget v3, p0, Lkd/e;->M:I

    .line 91
    .line 92
    add-int/2addr v3, v1

    .line 93
    if-lt v3, v5, :cond_6

    .line 94
    .line 95
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 96
    .line 97
    .line 98
    :cond_6
    if-eqz v0, :cond_7

    .line 99
    .line 100
    iget-object v0, p0, Lkd/e;->H:[C

    .line 101
    .line 102
    iget v3, p0, Lkd/e;->M:I

    .line 103
    .line 104
    add-int/lit8 v6, v3, 0x1

    .line 105
    .line 106
    iput v6, p0, Lkd/e;->M:I

    .line 107
    .line 108
    const/16 v6, 0x2c

    .line 109
    .line 110
    aput-char v6, v0, v3

    .line 111
    .line 112
    :cond_7
    invoke-virtual {p1}, Ljd/e;->b()[C

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    iget-boolean v0, p0, Lkd/b;->k:Z

    .line 117
    .line 118
    if-eqz v0, :cond_8

    .line 119
    .line 120
    array-length v0, p1

    .line 121
    invoke-virtual {p0, p1, v0}, Lkd/e;->c0([CI)V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :cond_8
    iget-object v0, p0, Lkd/e;->H:[C

    .line 126
    .line 127
    iget v3, p0, Lkd/e;->M:I

    .line 128
    .line 129
    add-int/lit8 v6, v3, 0x1

    .line 130
    .line 131
    iput v6, p0, Lkd/e;->M:I

    .line 132
    .line 133
    aput-char v4, v0, v3

    .line 134
    .line 135
    array-length v3, p1

    .line 136
    add-int v7, v6, v3

    .line 137
    .line 138
    add-int/2addr v7, v1

    .line 139
    if-lt v7, v5, :cond_a

    .line 140
    .line 141
    invoke-virtual {p0, p1, v3}, Lkd/e;->c0([CI)V

    .line 142
    .line 143
    .line 144
    iget p1, p0, Lkd/e;->M:I

    .line 145
    .line 146
    if-lt p1, v5, :cond_9

    .line 147
    .line 148
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 149
    .line 150
    .line 151
    :cond_9
    iget-object p1, p0, Lkd/e;->H:[C

    .line 152
    .line 153
    iget v0, p0, Lkd/e;->M:I

    .line 154
    .line 155
    add-int/lit8 v1, v0, 0x1

    .line 156
    .line 157
    iput v1, p0, Lkd/e;->M:I

    .line 158
    .line 159
    aput-char v4, p1, v0

    .line 160
    .line 161
    return-void

    .line 162
    :cond_a
    invoke-static {p1, v2, v0, v6, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 163
    .line 164
    .line 165
    iget p1, p0, Lkd/e;->M:I

    .line 166
    .line 167
    add-int/2addr p1, v3

    .line 168
    iget-object v0, p0, Lkd/e;->H:[C

    .line 169
    .line 170
    add-int/lit8 v1, p1, 0x1

    .line 171
    .line 172
    iput v1, p0, Lkd/e;->M:I

    .line 173
    .line 174
    aput-char v4, v0, p1

    .line 175
    .line 176
    return-void

    .line 177
    :cond_b
    const-string p1, "Can not write a field name, expecting a value"

    .line 178
    .line 179
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->a(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    const/4 p0, 0x0

    .line 183
    throw p0
.end method

.method public final o0(Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "write a string"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lkd/e;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lkd/e;->Y0()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget v0, p0, Lkd/e;->M:I

    .line 13
    .line 14
    iget v1, p0, Lkd/e;->Q:I

    .line 15
    .line 16
    if-lt v0, v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 19
    .line 20
    .line 21
    :cond_1
    iget-object v0, p0, Lkd/e;->H:[C

    .line 22
    .line 23
    iget v2, p0, Lkd/e;->M:I

    .line 24
    .line 25
    add-int/lit8 v3, v2, 0x1

    .line 26
    .line 27
    iput v3, p0, Lkd/e;->M:I

    .line 28
    .line 29
    iget-char v3, p0, Lkd/e;->y:C

    .line 30
    .line 31
    aput-char v3, v0, v2

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Lkd/e;->a1(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget p1, p0, Lkd/e;->M:I

    .line 37
    .line 38
    if-lt p1, v1, :cond_2

    .line 39
    .line 40
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 41
    .line 42
    .line 43
    :cond_2
    iget-object p1, p0, Lkd/e;->H:[C

    .line 44
    .line 45
    iget v0, p0, Lkd/e;->M:I

    .line 46
    .line 47
    add-int/lit8 v1, v0, 0x1

    .line 48
    .line 49
    iput v1, p0, Lkd/e;->M:I

    .line 50
    .line 51
    aput-char v3, p1, v0

    .line 52
    .line 53
    return-void
.end method

.method public final p()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "write a null"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lkd/e;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lkd/e;->Y0()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final r(D)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lid/a;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    sget-object v0, Lcom/fasterxml/jackson/core/f$b;->QUOTE_NON_NUMERIC_NUMBERS:Lcom/fasterxml/jackson/core/f$b;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lid/a;->M0(Lcom/fasterxml/jackson/core/f$b;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {p1, p2}, Ljava/lang/Double;->isNaN(D)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    invoke-static {p1, p2}, Ljava/lang/Double;->isInfinite(D)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const-string v0, "write a number"

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Lkd/e;->L0(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1}, Lkd/e;->L(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    :goto_0
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p0, p1}, Lkd/e;->o0(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final t(F)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lid/a;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    sget-object v0, Lcom/fasterxml/jackson/core/f$b;->QUOTE_NON_NUMERIC_NUMBERS:Lcom/fasterxml/jackson/core/f$b;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lid/a;->M0(Lcom/fasterxml/jackson/core/f$b;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    invoke-static {p1}, Ljava/lang/Float;->isInfinite(F)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const-string v0, "write a number"

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Lkd/e;->L0(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p1}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1}, Lkd/e;->L(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    :goto_0
    invoke-static {p1}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p0, p1}, Lkd/e;->o0(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final u(I)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "write a number"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lkd/e;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lid/a;->c:Z

    .line 7
    .line 8
    iget v1, p0, Lkd/e;->Q:I

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget v0, p0, Lkd/e;->M:I

    .line 13
    .line 14
    add-int/lit8 v0, v0, 0xd

    .line 15
    .line 16
    if-lt v0, v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lkd/e;->H:[C

    .line 22
    .line 23
    iget v1, p0, Lkd/e;->M:I

    .line 24
    .line 25
    add-int/lit8 v2, v1, 0x1

    .line 26
    .line 27
    iput v2, p0, Lkd/e;->M:I

    .line 28
    .line 29
    iget-char v3, p0, Lkd/e;->y:C

    .line 30
    .line 31
    aput-char v3, v0, v1

    .line 32
    .line 33
    invoke-static {v0, p1, v2}, Ljd/d;->h([CII)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    iget-object v0, p0, Lkd/e;->H:[C

    .line 38
    .line 39
    add-int/lit8 v1, p1, 0x1

    .line 40
    .line 41
    iput v1, p0, Lkd/e;->M:I

    .line 42
    .line 43
    aput-char v3, v0, p1

    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    iget v0, p0, Lkd/e;->M:I

    .line 47
    .line 48
    add-int/lit8 v0, v0, 0xb

    .line 49
    .line 50
    if-lt v0, v1, :cond_2

    .line 51
    .line 52
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 53
    .line 54
    .line 55
    :cond_2
    iget-object v0, p0, Lkd/e;->H:[C

    .line 56
    .line 57
    iget v1, p0, Lkd/e;->M:I

    .line 58
    .line 59
    invoke-static {v0, p1, v1}, Ljd/d;->h([CII)I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    iput p1, p0, Lkd/e;->M:I

    .line 64
    .line 65
    return-void
.end method

.method public final v(J)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "write a number"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lkd/e;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lid/a;->c:Z

    .line 7
    .line 8
    iget v1, p0, Lkd/e;->Q:I

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget v0, p0, Lkd/e;->M:I

    .line 13
    .line 14
    add-int/lit8 v0, v0, 0x17

    .line 15
    .line 16
    if-lt v0, v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lkd/e;->H:[C

    .line 22
    .line 23
    iget v1, p0, Lkd/e;->M:I

    .line 24
    .line 25
    add-int/lit8 v2, v1, 0x1

    .line 26
    .line 27
    iput v2, p0, Lkd/e;->M:I

    .line 28
    .line 29
    iget-char v3, p0, Lkd/e;->y:C

    .line 30
    .line 31
    aput-char v3, v0, v1

    .line 32
    .line 33
    invoke-static {p1, p2, v0, v2}, Ljd/d;->j(J[CI)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    iget-object p2, p0, Lkd/e;->H:[C

    .line 38
    .line 39
    add-int/lit8 v0, p1, 0x1

    .line 40
    .line 41
    iput v0, p0, Lkd/e;->M:I

    .line 42
    .line 43
    aput-char v3, p2, p1

    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    iget v0, p0, Lkd/e;->M:I

    .line 47
    .line 48
    add-int/lit8 v0, v0, 0x15

    .line 49
    .line 50
    if-lt v0, v1, :cond_2

    .line 51
    .line 52
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 53
    .line 54
    .line 55
    :cond_2
    iget-object v0, p0, Lkd/e;->H:[C

    .line 56
    .line 57
    iget v1, p0, Lkd/e;->M:I

    .line 58
    .line 59
    invoke-static {p1, p2, v0, v1}, Ljd/d;->j(J[CI)I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    iput p1, p0, Lkd/e;->M:I

    .line 64
    .line 65
    return-void
.end method

.method public final v0(Ljd/e;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "write a string"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lkd/e;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lkd/e;->M:I

    .line 7
    .line 8
    iget v1, p0, Lkd/e;->Q:I

    .line 9
    .line 10
    if-lt v0, v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lkd/e;->H:[C

    .line 16
    .line 17
    iget v2, p0, Lkd/e;->M:I

    .line 18
    .line 19
    add-int/lit8 v3, v2, 0x1

    .line 20
    .line 21
    iput v3, p0, Lkd/e;->M:I

    .line 22
    .line 23
    iget-char v3, p0, Lkd/e;->y:C

    .line 24
    .line 25
    aput-char v3, v0, v2

    .line 26
    .line 27
    invoke-virtual {p1}, Ljd/e;->b()[C

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    array-length v0, p1

    .line 32
    const/16 v2, 0x20

    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    if-ge v0, v2, :cond_2

    .line 36
    .line 37
    iget v2, p0, Lkd/e;->M:I

    .line 38
    .line 39
    sub-int v2, v1, v2

    .line 40
    .line 41
    if-le v0, v2, :cond_1

    .line 42
    .line 43
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 44
    .line 45
    .line 46
    :cond_1
    iget-object v2, p0, Lkd/e;->H:[C

    .line 47
    .line 48
    iget v5, p0, Lkd/e;->M:I

    .line 49
    .line 50
    invoke-static {p1, v4, v2, v5, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 51
    .line 52
    .line 53
    iget p1, p0, Lkd/e;->M:I

    .line 54
    .line 55
    add-int/2addr p1, v0

    .line 56
    iput p1, p0, Lkd/e;->M:I

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 60
    .line 61
    .line 62
    iget-object v2, p0, Lkd/e;->x:Ljava/io/Writer;

    .line 63
    .line 64
    invoke-virtual {v2, p1, v4, v0}, Ljava/io/Writer;->write([CII)V

    .line 65
    .line 66
    .line 67
    :goto_0
    iget p1, p0, Lkd/e;->M:I

    .line 68
    .line 69
    if-lt p1, v1, :cond_3

    .line 70
    .line 71
    invoke-virtual {p0}, Lkd/e;->S0()V

    .line 72
    .line 73
    .line 74
    :cond_3
    iget-object p1, p0, Lkd/e;->H:[C

    .line 75
    .line 76
    iget v0, p0, Lkd/e;->M:I

    .line 77
    .line 78
    add-int/lit8 v1, v0, 0x1

    .line 79
    .line 80
    iput v1, p0, Lkd/e;->M:I

    .line 81
    .line 82
    aput-char v3, p1, v0

    .line 83
    .line 84
    return-void
.end method

.method public final w(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "write a number"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lkd/e;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lid/a;->c:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lkd/e;->Z0(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {p0, p1}, Lkd/e;->L(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final x(Ljava/math/BigDecimal;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "write a number"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lkd/e;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lkd/e;->Y0()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-boolean v0, p0, Lid/a;->c:Z

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lid/a;->D0(Ljava/math/BigDecimal;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p0, p1}, Lkd/e;->Z0(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    invoke-virtual {p0, p1}, Lid/a;->D0(Ljava/math/BigDecimal;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p0, p1}, Lkd/e;->L(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final z(Ljava/math/BigInteger;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "write a number"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lkd/e;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lkd/e;->Y0()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-boolean v0, p0, Lid/a;->c:Z

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/math/BigInteger;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p0, p1}, Lkd/e;->Z0(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    invoke-virtual {p1}, Ljava/math/BigInteger;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p0, p1}, Lkd/e;->L(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final z0([CII)V
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "write a string"

    .line 6
    .line 7
    invoke-virtual {v0, v2}, Lkd/e;->L0(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget v2, v0, Lkd/e;->M:I

    .line 11
    .line 12
    iget v3, v0, Lkd/e;->Q:I

    .line 13
    .line 14
    if-lt v2, v3, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Lkd/e;->S0()V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v2, v0, Lkd/e;->H:[C

    .line 20
    .line 21
    iget v4, v0, Lkd/e;->M:I

    .line 22
    .line 23
    add-int/lit8 v5, v4, 0x1

    .line 24
    .line 25
    iput v5, v0, Lkd/e;->M:I

    .line 26
    .line 27
    iget-char v5, v0, Lkd/e;->y:C

    .line 28
    .line 29
    aput-char v5, v2, v4

    .line 30
    .line 31
    iget v2, v0, Lkd/b;->h:I

    .line 32
    .line 33
    iget-object v4, v0, Lkd/e;->x:Ljava/io/Writer;

    .line 34
    .line 35
    const/16 v6, 0x20

    .line 36
    .line 37
    if-eqz v2, :cond_8

    .line 38
    .line 39
    add-int v7, p3, p2

    .line 40
    .line 41
    iget-object v8, v0, Lkd/b;->g:[I

    .line 42
    .line 43
    array-length v9, v8

    .line 44
    add-int/lit8 v10, v2, 0x1

    .line 45
    .line 46
    invoke-static {v9, v10}, Ljava/lang/Math;->min(II)I

    .line 47
    .line 48
    .line 49
    move-result v9

    .line 50
    const/4 v10, 0x0

    .line 51
    move v11, v10

    .line 52
    move/from16 v10, p2

    .line 53
    .line 54
    :goto_0
    if-ge v10, v7, :cond_f

    .line 55
    .line 56
    move v12, v10

    .line 57
    :cond_1
    aget-char v13, v1, v12

    .line 58
    .line 59
    if-ge v13, v9, :cond_2

    .line 60
    .line 61
    aget v11, v8, v13

    .line 62
    .line 63
    if-eqz v11, :cond_3

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    if-le v13, v2, :cond_3

    .line 67
    .line 68
    const/4 v11, -0x1

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    add-int/lit8 v12, v12, 0x1

    .line 71
    .line 72
    if-lt v12, v7, :cond_1

    .line 73
    .line 74
    :goto_1
    sub-int v14, v12, v10

    .line 75
    .line 76
    if-ge v14, v6, :cond_5

    .line 77
    .line 78
    iget v15, v0, Lkd/e;->M:I

    .line 79
    .line 80
    add-int/2addr v15, v14

    .line 81
    if-le v15, v3, :cond_4

    .line 82
    .line 83
    invoke-virtual {v0}, Lkd/e;->S0()V

    .line 84
    .line 85
    .line 86
    :cond_4
    if-lez v14, :cond_6

    .line 87
    .line 88
    iget-object v15, v0, Lkd/e;->H:[C

    .line 89
    .line 90
    iget v6, v0, Lkd/e;->M:I

    .line 91
    .line 92
    invoke-static {v1, v10, v15, v6, v14}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 93
    .line 94
    .line 95
    iget v6, v0, Lkd/e;->M:I

    .line 96
    .line 97
    add-int/2addr v6, v14

    .line 98
    iput v6, v0, Lkd/e;->M:I

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_5
    invoke-virtual {v0}, Lkd/e;->S0()V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v4, v1, v10, v14}, Ljava/io/Writer;->write([CII)V

    .line 105
    .line 106
    .line 107
    :cond_6
    :goto_2
    if-lt v12, v7, :cond_7

    .line 108
    .line 109
    goto :goto_6

    .line 110
    :cond_7
    add-int/lit8 v10, v12, 0x1

    .line 111
    .line 112
    invoke-virtual {v0, v13, v11}, Lkd/e;->R0(CI)V

    .line 113
    .line 114
    .line 115
    const/16 v6, 0x20

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_8
    add-int v2, p3, p2

    .line 119
    .line 120
    iget-object v6, v0, Lkd/b;->g:[I

    .line 121
    .line 122
    array-length v7, v6

    .line 123
    move/from16 v8, p2

    .line 124
    .line 125
    :goto_3
    if-ge v8, v2, :cond_f

    .line 126
    .line 127
    move v9, v8

    .line 128
    :cond_9
    aget-char v10, v1, v9

    .line 129
    .line 130
    if-ge v10, v7, :cond_a

    .line 131
    .line 132
    aget v10, v6, v10

    .line 133
    .line 134
    if-eqz v10, :cond_a

    .line 135
    .line 136
    goto :goto_4

    .line 137
    :cond_a
    add-int/lit8 v9, v9, 0x1

    .line 138
    .line 139
    if-lt v9, v2, :cond_9

    .line 140
    .line 141
    :goto_4
    sub-int v10, v9, v8

    .line 142
    .line 143
    const/16 v11, 0x20

    .line 144
    .line 145
    if-ge v10, v11, :cond_c

    .line 146
    .line 147
    iget v12, v0, Lkd/e;->M:I

    .line 148
    .line 149
    add-int/2addr v12, v10

    .line 150
    if-le v12, v3, :cond_b

    .line 151
    .line 152
    invoke-virtual {v0}, Lkd/e;->S0()V

    .line 153
    .line 154
    .line 155
    :cond_b
    if-lez v10, :cond_d

    .line 156
    .line 157
    iget-object v12, v0, Lkd/e;->H:[C

    .line 158
    .line 159
    iget v13, v0, Lkd/e;->M:I

    .line 160
    .line 161
    invoke-static {v1, v8, v12, v13, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 162
    .line 163
    .line 164
    iget v8, v0, Lkd/e;->M:I

    .line 165
    .line 166
    add-int/2addr v8, v10

    .line 167
    iput v8, v0, Lkd/e;->M:I

    .line 168
    .line 169
    goto :goto_5

    .line 170
    :cond_c
    invoke-virtual {v0}, Lkd/e;->S0()V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v4, v1, v8, v10}, Ljava/io/Writer;->write([CII)V

    .line 174
    .line 175
    .line 176
    :cond_d
    :goto_5
    if-lt v9, v2, :cond_e

    .line 177
    .line 178
    goto :goto_6

    .line 179
    :cond_e
    add-int/lit8 v8, v9, 0x1

    .line 180
    .line 181
    aget-char v9, v1, v9

    .line 182
    .line 183
    aget v10, v6, v9

    .line 184
    .line 185
    invoke-virtual {v0, v9, v10}, Lkd/e;->R0(CI)V

    .line 186
    .line 187
    .line 188
    goto :goto_3

    .line 189
    :cond_f
    :goto_6
    iget v1, v0, Lkd/e;->M:I

    .line 190
    .line 191
    if-lt v1, v3, :cond_10

    .line 192
    .line 193
    invoke-virtual {v0}, Lkd/e;->S0()V

    .line 194
    .line 195
    .line 196
    :cond_10
    iget-object v1, v0, Lkd/e;->H:[C

    .line 197
    .line 198
    iget v2, v0, Lkd/e;->M:I

    .line 199
    .line 200
    add-int/lit8 v3, v2, 0x1

    .line 201
    .line 202
    iput v3, v0, Lkd/e;->M:I

    .line 203
    .line 204
    aput-char v5, v1, v2

    .line 205
    .line 206
    return-void
.end method
