.class public final Lkd/d;
.super Lkd/b;
.source "MusicApp"


# static fields
.field public static final W:[B

.field public static final X:[B

.field public static final Y:[B

.field public static final Z:[B


# instance fields
.field public H:[B

.field public L:I

.field public final M:I

.field public final Q:I

.field public T:[C

.field public final U:I

.field public final V:Z

.field public final x:Lnd/c;

.field public final y:B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    sget-object v1, Ljd/a;->b:[B

    .line 3
    .line 4
    invoke-virtual {v1}, [B->clone()Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    check-cast v1, [B

    .line 9
    .line 10
    sput-object v1, Lkd/d;->W:[B

    .line 11
    .line 12
    new-array v1, v0, [B

    .line 13
    .line 14
    fill-array-data v1, :array_0

    .line 15
    .line 16
    .line 17
    sput-object v1, Lkd/d;->X:[B

    .line 18
    .line 19
    new-array v0, v0, [B

    .line 20
    .line 21
    fill-array-data v0, :array_1

    .line 22
    .line 23
    .line 24
    sput-object v0, Lkd/d;->Y:[B

    .line 25
    .line 26
    const/4 v0, 0x5

    .line 27
    new-array v0, v0, [B

    .line 28
    .line 29
    fill-array-data v0, :array_2

    .line 30
    .line 31
    .line 32
    sput-object v0, Lkd/d;->Z:[B

    .line 33
    .line 34
    return-void

    .line 35
    :array_0
    .array-data 1
        0x6et
        0x75t
        0x6ct
        0x6ct
    .end array-data

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    :array_1
    .array-data 1
        0x74t
        0x72t
        0x75t
        0x65t
    .end array-data

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    :array_2
    .array-data 1
        0x66t
        0x61t
        0x6ct
        0x73t
        0x65t
    .end array-data
.end method

.method public constructor <init>(Li2/a;ILod/p;Lnd/c;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lkd/b;-><init>(Li2/a;ILod/p;)V

    .line 2
    .line 3
    .line 4
    const/16 p2, 0x22

    .line 5
    .line 6
    iput-byte p2, p0, Lkd/d;->y:B

    .line 7
    .line 8
    iput-object p4, p0, Lkd/d;->x:Lnd/c;

    .line 9
    .line 10
    const/4 p2, 0x1

    .line 11
    iput-boolean p2, p0, Lkd/d;->V:Z

    .line 12
    .line 13
    iget-object p3, p1, Li2/a;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p3, [B

    .line 16
    .line 17
    const-string p4, "Trying to call same allocXxx() method second time"

    .line 18
    .line 19
    if-nez p3, :cond_5

    .line 20
    .line 21
    iget-object p3, p1, Li2/a;->a:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p3, Lnd/a;

    .line 24
    .line 25
    invoke-virtual {p3, p2}, Lnd/a;->a(I)[B

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p1, Li2/a;->b:Ljava/lang/Object;

    .line 30
    .line 31
    iput-object v0, p0, Lkd/d;->H:[B

    .line 32
    .line 33
    array-length v0, v0

    .line 34
    iput v0, p0, Lkd/d;->M:I

    .line 35
    .line 36
    shr-int/lit8 v0, v0, 0x3

    .line 37
    .line 38
    iput v0, p0, Lkd/d;->Q:I

    .line 39
    .line 40
    iget-object v0, p1, Li2/a;->d:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, [C

    .line 43
    .line 44
    if-nez v0, :cond_4

    .line 45
    .line 46
    sget-object p4, Lnd/a;->d:[I

    .line 47
    .line 48
    aget p4, p4, p2

    .line 49
    .line 50
    if-lez p4, :cond_0

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    const/4 p4, 0x0

    .line 54
    :goto_0
    iget-object p3, p3, Lnd/a;->b:[[C

    .line 55
    .line 56
    aget-object v0, p3, p2

    .line 57
    .line 58
    if-eqz v0, :cond_2

    .line 59
    .line 60
    array-length v1, v0

    .line 61
    if-ge v1, p4, :cond_1

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    const/4 p4, 0x0

    .line 65
    aput-object p4, p3, p2

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_2
    :goto_1
    new-array v0, p4, [C

    .line 69
    .line 70
    :goto_2
    iput-object v0, p1, Li2/a;->d:Ljava/lang/Object;

    .line 71
    .line 72
    iput-object v0, p0, Lkd/d;->T:[C

    .line 73
    .line 74
    array-length p1, v0

    .line 75
    iput p1, p0, Lkd/d;->U:I

    .line 76
    .line 77
    sget-object p1, Lcom/fasterxml/jackson/core/f$b;->ESCAPE_NON_ASCII:Lcom/fasterxml/jackson/core/f$b;

    .line 78
    .line 79
    invoke-virtual {p0, p1}, Lid/a;->M0(Lcom/fasterxml/jackson/core/f$b;)Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_3

    .line 84
    .line 85
    const/16 p1, 0x7f

    .line 86
    .line 87
    iput p1, p0, Lkd/b;->h:I

    .line 88
    .line 89
    :cond_3
    return-void

    .line 90
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 91
    .line 92
    invoke-direct {p0, p4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    throw p0

    .line 96
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 97
    .line 98
    invoke-direct {p0, p4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw p0
.end method

.method public static T0(LBd/f;[BIII)I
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
    invoke-virtual {p0, v0}, Lkd/d;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lkd/d;->L:I

    .line 7
    .line 8
    add-int/lit8 v0, v0, 0x6

    .line 9
    .line 10
    iget v1, p0, Lkd/d;->M:I

    .line 11
    .line 12
    if-lt v0, v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-boolean v0, p0, Lid/a;->c:Z

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    iget v0, p0, Lkd/d;->L:I

    .line 22
    .line 23
    add-int/lit8 v0, v0, 0x8

    .line 24
    .line 25
    if-lt v0, v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object v0, p0, Lkd/d;->H:[B

    .line 31
    .line 32
    iget v1, p0, Lkd/d;->L:I

    .line 33
    .line 34
    add-int/lit8 v2, v1, 0x1

    .line 35
    .line 36
    iput v2, p0, Lkd/d;->L:I

    .line 37
    .line 38
    iget-byte v3, p0, Lkd/d;->y:B

    .line 39
    .line 40
    aput-byte v3, v0, v1

    .line 41
    .line 42
    invoke-static {v0, p1, v2}, Ljd/d;->g([BII)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    iget-object v0, p0, Lkd/d;->H:[B

    .line 47
    .line 48
    add-int/lit8 v1, p1, 0x1

    .line 49
    .line 50
    iput v1, p0, Lkd/d;->L:I

    .line 51
    .line 52
    aput-byte v3, v0, p1

    .line 53
    .line 54
    return-void

    .line 55
    :cond_2
    iget-object v0, p0, Lkd/d;->H:[B

    .line 56
    .line 57
    iget v1, p0, Lkd/d;->L:I

    .line 58
    .line 59
    invoke-static {v0, p1, v1}, Ljd/d;->g([BII)I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    iput p1, p0, Lkd/d;->L:I

    .line 64
    .line 65
    return-void
.end method

.method public final G(C)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lkd/d;->L:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x3

    .line 4
    .line 5
    iget v1, p0, Lkd/d;->M:I

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lkd/d;->H:[B

    .line 13
    .line 14
    const/16 v1, 0x7f

    .line 15
    .line 16
    if-gt p1, v1, :cond_1

    .line 17
    .line 18
    iget v1, p0, Lkd/d;->L:I

    .line 19
    .line 20
    add-int/lit8 v2, v1, 0x1

    .line 21
    .line 22
    iput v2, p0, Lkd/d;->L:I

    .line 23
    .line 24
    int-to-byte p0, p1

    .line 25
    aput-byte p0, v0, v1

    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    const/16 v1, 0x800

    .line 29
    .line 30
    if-ge p1, v1, :cond_2

    .line 31
    .line 32
    iget v1, p0, Lkd/d;->L:I

    .line 33
    .line 34
    add-int/lit8 v2, v1, 0x1

    .line 35
    .line 36
    iput v2, p0, Lkd/d;->L:I

    .line 37
    .line 38
    shr-int/lit8 v3, p1, 0x6

    .line 39
    .line 40
    or-int/lit16 v3, v3, 0xc0

    .line 41
    .line 42
    int-to-byte v3, v3

    .line 43
    aput-byte v3, v0, v1

    .line 44
    .line 45
    add-int/lit8 v1, v1, 0x2

    .line 46
    .line 47
    iput v1, p0, Lkd/d;->L:I

    .line 48
    .line 49
    and-int/lit8 p0, p1, 0x3f

    .line 50
    .line 51
    or-int/lit16 p0, p0, 0x80

    .line 52
    .line 53
    int-to-byte p0, p0

    .line 54
    aput-byte p0, v0, v2

    .line 55
    .line 56
    return-void

    .line 57
    :cond_2
    const/4 v0, 0x0

    .line 58
    const/4 v1, 0x0

    .line 59
    invoke-virtual {p0, p1, v1, v1, v0}, Lkd/d;->S0(III[C)I

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final L(Ljava/lang/String;)V
    .locals 14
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
    iget-object v1, p0, Lkd/d;->T:[C

    .line 6
    .line 7
    array-length v2, v1

    .line 8
    const/4 v3, 0x0

    .line 9
    if-gt v0, v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, v3, v0, v1, v3}, Ljava/lang/String;->getChars(II[CI)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v1, v0}, Lkd/d;->c0([CI)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    array-length v2, v1

    .line 19
    if-gt v0, v2, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1, v3, v0, v1, v3}, Ljava/lang/String;->getChars(II[CI)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v1, v0}, Lkd/d;->c0([CI)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    iget v4, p0, Lkd/d;->M:I

    .line 29
    .line 30
    shr-int/lit8 v5, v4, 0x2

    .line 31
    .line 32
    shr-int/lit8 v6, v4, 0x4

    .line 33
    .line 34
    add-int/2addr v5, v6

    .line 35
    invoke-static {v2, v5}, Ljava/lang/Math;->min(II)I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    mul-int/lit8 v5, v2, 0x3

    .line 40
    .line 41
    move v6, v3

    .line 42
    :goto_0
    if-lez v0, :cond_8

    .line 43
    .line 44
    invoke-static {v2, v0}, Ljava/lang/Math;->min(II)I

    .line 45
    .line 46
    .line 47
    move-result v7

    .line 48
    add-int v8, v6, v7

    .line 49
    .line 50
    invoke-virtual {p1, v6, v8, v1, v3}, Ljava/lang/String;->getChars(II[CI)V

    .line 51
    .line 52
    .line 53
    iget v8, p0, Lkd/d;->L:I

    .line 54
    .line 55
    add-int/2addr v8, v5

    .line 56
    if-le v8, v4, :cond_2

    .line 57
    .line 58
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 59
    .line 60
    .line 61
    :cond_2
    const/4 v8, 0x1

    .line 62
    if-le v7, v8, :cond_3

    .line 63
    .line 64
    add-int/lit8 v8, v7, -0x1

    .line 65
    .line 66
    aget-char v8, v1, v8

    .line 67
    .line 68
    const v9, 0xd800

    .line 69
    .line 70
    .line 71
    if-lt v8, v9, :cond_3

    .line 72
    .line 73
    const v9, 0xdbff

    .line 74
    .line 75
    .line 76
    if-gt v8, v9, :cond_3

    .line 77
    .line 78
    add-int/lit8 v7, v7, -0x1

    .line 79
    .line 80
    :cond_3
    move v8, v3

    .line 81
    :goto_1
    if-ge v8, v7, :cond_7

    .line 82
    .line 83
    :cond_4
    aget-char v9, v1, v8

    .line 84
    .line 85
    const/16 v10, 0x7f

    .line 86
    .line 87
    if-le v9, v10, :cond_6

    .line 88
    .line 89
    add-int/lit8 v8, v8, 0x1

    .line 90
    .line 91
    const/16 v10, 0x800

    .line 92
    .line 93
    if-ge v9, v10, :cond_5

    .line 94
    .line 95
    iget-object v10, p0, Lkd/d;->H:[B

    .line 96
    .line 97
    iget v11, p0, Lkd/d;->L:I

    .line 98
    .line 99
    add-int/lit8 v12, v11, 0x1

    .line 100
    .line 101
    iput v12, p0, Lkd/d;->L:I

    .line 102
    .line 103
    shr-int/lit8 v13, v9, 0x6

    .line 104
    .line 105
    or-int/lit16 v13, v13, 0xc0

    .line 106
    .line 107
    int-to-byte v13, v13

    .line 108
    aput-byte v13, v10, v11

    .line 109
    .line 110
    add-int/lit8 v11, v11, 0x2

    .line 111
    .line 112
    iput v11, p0, Lkd/d;->L:I

    .line 113
    .line 114
    and-int/lit8 v9, v9, 0x3f

    .line 115
    .line 116
    or-int/lit16 v9, v9, 0x80

    .line 117
    .line 118
    int-to-byte v9, v9

    .line 119
    aput-byte v9, v10, v12

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_5
    invoke-virtual {p0, v9, v8, v7, v1}, Lkd/d;->S0(III[C)I

    .line 123
    .line 124
    .line 125
    move-result v8

    .line 126
    goto :goto_1

    .line 127
    :cond_6
    iget-object v10, p0, Lkd/d;->H:[B

    .line 128
    .line 129
    iget v11, p0, Lkd/d;->L:I

    .line 130
    .line 131
    add-int/lit8 v12, v11, 0x1

    .line 132
    .line 133
    iput v12, p0, Lkd/d;->L:I

    .line 134
    .line 135
    int-to-byte v9, v9

    .line 136
    aput-byte v9, v10, v11

    .line 137
    .line 138
    add-int/lit8 v8, v8, 0x1

    .line 139
    .line 140
    if-lt v8, v7, :cond_4

    .line 141
    .line 142
    :cond_7
    add-int/2addr v6, v7

    .line 143
    sub-int/2addr v0, v7

    .line 144
    goto :goto_0

    .line 145
    :cond_8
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
    invoke-virtual {p1}, Ljd/e;->d()[B

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    array-length v0, p1

    .line 42
    if-lez v0, :cond_3

    .line 43
    .line 44
    invoke-virtual {p0, p1}, Lkd/d;->W0([B)V

    .line 45
    .line 46
    .line 47
    :cond_3
    :goto_0
    return-void

    .line 48
    :cond_4
    const/16 p1, 0x3a

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_5
    const/16 p1, 0x2c

    .line 52
    .line 53
    :goto_1
    iget v0, p0, Lkd/d;->L:I

    .line 54
    .line 55
    iget v1, p0, Lkd/d;->M:I

    .line 56
    .line 57
    if-lt v0, v1, :cond_6

    .line 58
    .line 59
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 60
    .line 61
    .line 62
    :cond_6
    iget-object v0, p0, Lkd/d;->H:[B

    .line 63
    .line 64
    iget v1, p0, Lkd/d;->L:I

    .line 65
    .line 66
    add-int/lit8 v2, v1, 0x1

    .line 67
    .line 68
    iput v2, p0, Lkd/d;->L:I

    .line 69
    .line 70
    aput-byte p1, v0, v1

    .line 71
    .line 72
    return-void
.end method

.method public final Q0()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lkd/d;->L:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iput v1, p0, Lkd/d;->L:I

    .line 7
    .line 8
    iget-object v2, p0, Lkd/d;->x:Lnd/c;

    .line 9
    .line 10
    iget-object p0, p0, Lkd/d;->H:[B

    .line 11
    .line 12
    invoke-virtual {v2, p0, v1, v0}, Lnd/c;->write([BII)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final R0(II)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lkd/d;->H:[B

    .line 2
    .line 3
    const v0, 0xd800

    .line 4
    .line 5
    .line 6
    if-lt p1, v0, :cond_0

    .line 7
    .line 8
    const v0, 0xdfff

    .line 9
    .line 10
    .line 11
    if-gt p1, v0, :cond_0

    .line 12
    .line 13
    add-int/lit8 v0, p2, 0x1

    .line 14
    .line 15
    const/16 v1, 0x5c

    .line 16
    .line 17
    aput-byte v1, p0, p2

    .line 18
    .line 19
    add-int/lit8 v1, p2, 0x2

    .line 20
    .line 21
    const/16 v2, 0x75

    .line 22
    .line 23
    aput-byte v2, p0, v0

    .line 24
    .line 25
    add-int/lit8 v0, p2, 0x3

    .line 26
    .line 27
    shr-int/lit8 v2, p1, 0xc

    .line 28
    .line 29
    and-int/lit8 v2, v2, 0xf

    .line 30
    .line 31
    sget-object v3, Lkd/d;->W:[B

    .line 32
    .line 33
    aget-byte v2, v3, v2

    .line 34
    .line 35
    aput-byte v2, p0, v1

    .line 36
    .line 37
    add-int/lit8 v1, p2, 0x4

    .line 38
    .line 39
    shr-int/lit8 v2, p1, 0x8

    .line 40
    .line 41
    and-int/lit8 v2, v2, 0xf

    .line 42
    .line 43
    aget-byte v2, v3, v2

    .line 44
    .line 45
    aput-byte v2, p0, v0

    .line 46
    .line 47
    add-int/lit8 v0, p2, 0x5

    .line 48
    .line 49
    shr-int/lit8 v2, p1, 0x4

    .line 50
    .line 51
    and-int/lit8 v2, v2, 0xf

    .line 52
    .line 53
    aget-byte v2, v3, v2

    .line 54
    .line 55
    aput-byte v2, p0, v1

    .line 56
    .line 57
    add-int/lit8 p2, p2, 0x6

    .line 58
    .line 59
    and-int/lit8 p1, p1, 0xf

    .line 60
    .line 61
    aget-byte p1, v3, p1

    .line 62
    .line 63
    aput-byte p1, p0, v0

    .line 64
    .line 65
    return p2

    .line 66
    :cond_0
    add-int/lit8 v0, p2, 0x1

    .line 67
    .line 68
    shr-int/lit8 v1, p1, 0xc

    .line 69
    .line 70
    or-int/lit16 v1, v1, 0xe0

    .line 71
    .line 72
    int-to-byte v1, v1

    .line 73
    aput-byte v1, p0, p2

    .line 74
    .line 75
    add-int/lit8 v1, p2, 0x2

    .line 76
    .line 77
    shr-int/lit8 v2, p1, 0x6

    .line 78
    .line 79
    and-int/lit8 v2, v2, 0x3f

    .line 80
    .line 81
    or-int/lit16 v2, v2, 0x80

    .line 82
    .line 83
    int-to-byte v2, v2

    .line 84
    aput-byte v2, p0, v0

    .line 85
    .line 86
    add-int/lit8 p2, p2, 0x3

    .line 87
    .line 88
    and-int/lit8 p1, p1, 0x3f

    .line 89
    .line 90
    or-int/lit16 p1, p1, 0x80

    .line 91
    .line 92
    int-to-byte p1, p1

    .line 93
    aput-byte p1, p0, v1

    .line 94
    .line 95
    return p2
.end method

.method public final S(Ljd/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljd/e;->d()[B

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    array-length v0, p1

    .line 6
    if-lez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lkd/d;->W0([B)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final S0(III[C)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const v0, 0xd800

    .line 2
    .line 3
    .line 4
    if-lt p1, v0, :cond_3

    .line 5
    .line 6
    const v1, 0xdfff

    .line 7
    .line 8
    .line 9
    if-gt p1, v1, :cond_3

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-ge p2, p3, :cond_2

    .line 13
    .line 14
    if-eqz p4, :cond_2

    .line 15
    .line 16
    aget-char p3, p4, p2

    .line 17
    .line 18
    const p4, 0xdc00

    .line 19
    .line 20
    .line 21
    if-lt p3, p4, :cond_1

    .line 22
    .line 23
    if-gt p3, v1, :cond_1

    .line 24
    .line 25
    sub-int/2addr p1, v0

    .line 26
    shl-int/lit8 p1, p1, 0xa

    .line 27
    .line 28
    const/high16 v0, 0x10000

    .line 29
    .line 30
    add-int/2addr p1, v0

    .line 31
    sub-int/2addr p3, p4

    .line 32
    add-int/2addr p3, p1

    .line 33
    iget p1, p0, Lkd/d;->L:I

    .line 34
    .line 35
    add-int/lit8 p1, p1, 0x4

    .line 36
    .line 37
    iget p4, p0, Lkd/d;->M:I

    .line 38
    .line 39
    if-le p1, p4, :cond_0

    .line 40
    .line 41
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 42
    .line 43
    .line 44
    :cond_0
    iget-object p1, p0, Lkd/d;->H:[B

    .line 45
    .line 46
    iget p4, p0, Lkd/d;->L:I

    .line 47
    .line 48
    add-int/lit8 v0, p4, 0x1

    .line 49
    .line 50
    iput v0, p0, Lkd/d;->L:I

    .line 51
    .line 52
    shr-int/lit8 v1, p3, 0x12

    .line 53
    .line 54
    or-int/lit16 v1, v1, 0xf0

    .line 55
    .line 56
    int-to-byte v1, v1

    .line 57
    aput-byte v1, p1, p4

    .line 58
    .line 59
    add-int/lit8 v1, p4, 0x2

    .line 60
    .line 61
    iput v1, p0, Lkd/d;->L:I

    .line 62
    .line 63
    shr-int/lit8 v2, p3, 0xc

    .line 64
    .line 65
    and-int/lit8 v2, v2, 0x3f

    .line 66
    .line 67
    or-int/lit16 v2, v2, 0x80

    .line 68
    .line 69
    int-to-byte v2, v2

    .line 70
    aput-byte v2, p1, v0

    .line 71
    .line 72
    add-int/lit8 v0, p4, 0x3

    .line 73
    .line 74
    iput v0, p0, Lkd/d;->L:I

    .line 75
    .line 76
    shr-int/lit8 v2, p3, 0x6

    .line 77
    .line 78
    and-int/lit8 v2, v2, 0x3f

    .line 79
    .line 80
    or-int/lit16 v2, v2, 0x80

    .line 81
    .line 82
    int-to-byte v2, v2

    .line 83
    aput-byte v2, p1, v1

    .line 84
    .line 85
    add-int/lit8 p4, p4, 0x4

    .line 86
    .line 87
    iput p4, p0, Lkd/d;->L:I

    .line 88
    .line 89
    and-int/lit8 p0, p3, 0x3f

    .line 90
    .line 91
    or-int/lit16 p0, p0, 0x80

    .line 92
    .line 93
    int-to-byte p0, p0

    .line 94
    aput-byte p0, p1, v0

    .line 95
    .line 96
    add-int/lit8 p2, p2, 0x1

    .line 97
    .line 98
    return p2

    .line 99
    :cond_1
    new-instance p2, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    const-string p4, "Incomplete surrogate pair: first char 0x"

    .line 102
    .line 103
    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-static {p1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string p1, ", second 0x"

    .line 114
    .line 115
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-static {p3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->a(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    throw v2

    .line 133
    :cond_2
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    const-string p2, "Split surrogate on writeRaw() input (last character): first character 0x%4x"

    .line 142
    .line 143
    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/f;->a(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    throw v2

    .line 151
    :cond_3
    iget-object p3, p0, Lkd/d;->H:[B

    .line 152
    .line 153
    iget p4, p0, Lkd/d;->L:I

    .line 154
    .line 155
    add-int/lit8 v0, p4, 0x1

    .line 156
    .line 157
    iput v0, p0, Lkd/d;->L:I

    .line 158
    .line 159
    shr-int/lit8 v1, p1, 0xc

    .line 160
    .line 161
    or-int/lit16 v1, v1, 0xe0

    .line 162
    .line 163
    int-to-byte v1, v1

    .line 164
    aput-byte v1, p3, p4

    .line 165
    .line 166
    add-int/lit8 v1, p4, 0x2

    .line 167
    .line 168
    iput v1, p0, Lkd/d;->L:I

    .line 169
    .line 170
    shr-int/lit8 v2, p1, 0x6

    .line 171
    .line 172
    and-int/lit8 v2, v2, 0x3f

    .line 173
    .line 174
    or-int/lit16 v2, v2, 0x80

    .line 175
    .line 176
    int-to-byte v2, v2

    .line 177
    aput-byte v2, p3, v0

    .line 178
    .line 179
    add-int/lit8 p4, p4, 0x3

    .line 180
    .line 181
    iput p4, p0, Lkd/d;->L:I

    .line 182
    .line 183
    and-int/lit8 p0, p1, 0x3f

    .line 184
    .line 185
    or-int/lit16 p0, p0, 0x80

    .line 186
    .line 187
    int-to-byte p0, p0

    .line 188
    aput-byte p0, p3, v1

    .line 189
    .line 190
    return p2
.end method

.method public final U0(Lcom/fasterxml/jackson/core/a;LBd/f;[B)I
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/e;
        }
    .end annotation

    .line 1
    iget v0, p0, Lkd/d;->M:I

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
    invoke-static {p2, p3, v5, v6, v4}, Lkd/d;->T0(LBd/f;[BIII)I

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
    iget p2, p0, Lkd/d;->L:I

    .line 27
    .line 28
    if-le p2, v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Lkd/d;->Q0()V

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
    iget-object p3, p0, Lkd/d;->H:[B

    .line 51
    .line 52
    iget v0, p0, Lkd/d;->L:I

    .line 53
    .line 54
    invoke-virtual {p1, p2, v2, v0, p3}, Lcom/fasterxml/jackson/core/a;->c(III[B)I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    iput p1, p0, Lkd/d;->L:I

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
    iget v9, p0, Lkd/d;->L:I

    .line 65
    .line 66
    if-le v9, v0, :cond_6

    .line 67
    .line 68
    invoke-virtual {p0}, Lkd/d;->Q0()V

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
    iget-object v9, p0, Lkd/d;->H:[B

    .line 95
    .line 96
    iget v10, p0, Lkd/d;->L:I

    .line 97
    .line 98
    invoke-virtual {p1, v9, v8, v10}, Lcom/fasterxml/jackson/core/a;->a([BII)I

    .line 99
    .line 100
    .line 101
    move-result v8

    .line 102
    iput v8, p0, Lkd/d;->L:I

    .line 103
    .line 104
    add-int/lit8 v1, v1, -0x1

    .line 105
    .line 106
    if-gtz v1, :cond_0

    .line 107
    .line 108
    iget-object v1, p0, Lkd/d;->H:[B

    .line 109
    .line 110
    add-int/lit8 v9, v8, 0x1

    .line 111
    .line 112
    iput v9, p0, Lkd/d;->L:I

    .line 113
    .line 114
    const/16 v10, 0x5c

    .line 115
    .line 116
    aput-byte v10, v1, v8

    .line 117
    .line 118
    add-int/lit8 v8, v8, 0x2

    .line 119
    .line 120
    iput v8, p0, Lkd/d;->L:I

    .line 121
    .line 122
    const/16 v8, 0x6e

    .line 123
    .line 124
    aput-byte v8, v1, v9

    .line 125
    .line 126
    iget v1, p1, Lcom/fasterxml/jackson/core/a;->g:I

    .line 127
    .line 128
    shr-int/2addr v1, v2

    .line 129
    goto :goto_0
.end method

.method public final V0(Lcom/fasterxml/jackson/core/a;LBd/f;[BI)I
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/e;
        }
    .end annotation

    .line 1
    iget v0, p0, Lkd/d;->M:I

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
    invoke-static {p2, p3, v5, v6, p4}, Lkd/d;->T0(LBd/f;[BIII)I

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
    iget v8, p0, Lkd/d;->L:I

    .line 30
    .line 31
    if-le v8, v0, :cond_3

    .line 32
    .line 33
    invoke-virtual {p0}, Lkd/d;->Q0()V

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
    iget-object v8, p0, Lkd/d;->H:[B

    .line 60
    .line 61
    iget v9, p0, Lkd/d;->L:I

    .line 62
    .line 63
    invoke-virtual {p1, v8, v7, v9}, Lcom/fasterxml/jackson/core/a;->a([BII)I

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    iput v7, p0, Lkd/d;->L:I

    .line 68
    .line 69
    add-int/lit8 v1, v1, -0x1

    .line 70
    .line 71
    if-gtz v1, :cond_0

    .line 72
    .line 73
    iget-object v1, p0, Lkd/d;->H:[B

    .line 74
    .line 75
    add-int/lit8 v8, v7, 0x1

    .line 76
    .line 77
    iput v8, p0, Lkd/d;->L:I

    .line 78
    .line 79
    const/16 v9, 0x5c

    .line 80
    .line 81
    aput-byte v9, v1, v7

    .line 82
    .line 83
    add-int/lit8 v7, v7, 0x2

    .line 84
    .line 85
    iput v7, p0, Lkd/d;->L:I

    .line 86
    .line 87
    const/16 v7, 0x6e

    .line 88
    .line 89
    aput-byte v7, v1, v8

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
    invoke-static {p2, p3, v5, v6, p4}, Lkd/d;->T0(LBd/f;[BIII)I

    .line 98
    .line 99
    .line 100
    move-result p2

    .line 101
    if-lez p2, :cond_7

    .line 102
    .line 103
    iget v1, p0, Lkd/d;->L:I

    .line 104
    .line 105
    if-le v1, v0, :cond_5

    .line 106
    .line 107
    invoke-virtual {p0}, Lkd/d;->Q0()V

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
    iget-object p2, p0, Lkd/d;->H:[B

    .line 127
    .line 128
    iget p3, p0, Lkd/d;->L:I

    .line 129
    .line 130
    invoke-virtual {p1, v0, v2, p3, p2}, Lcom/fasterxml/jackson/core/a;->c(III[B)I

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    iput p1, p0, Lkd/d;->L:I

    .line 135
    .line 136
    sub-int/2addr p4, v2

    .line 137
    :cond_7
    return p4
.end method

.method public final W0([B)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    array-length v0, p1

    .line 2
    iget v1, p0, Lkd/d;->L:I

    .line 3
    .line 4
    add-int/2addr v1, v0

    .line 5
    iget v2, p0, Lkd/d;->M:I

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-le v1, v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 11
    .line 12
    .line 13
    const/16 v1, 0x200

    .line 14
    .line 15
    if-le v0, v1, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, Lkd/d;->x:Lnd/c;

    .line 18
    .line 19
    invoke-virtual {p0, p1, v3, v0}, Lnd/c;->write([BII)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-object v1, p0, Lkd/d;->H:[B

    .line 24
    .line 25
    iget v2, p0, Lkd/d;->L:I

    .line 26
    .line 27
    invoke-static {p1, v3, v1, v2, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 28
    .line 29
    .line 30
    iget p1, p0, Lkd/d;->L:I

    .line 31
    .line 32
    add-int/2addr p1, v0

    .line 33
    iput p1, p0, Lkd/d;->L:I

    .line 34
    .line 35
    return-void
.end method

.method public final X0(II)I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lkd/d;->H:[B

    .line 2
    .line 3
    add-int/lit8 v0, p2, 0x1

    .line 4
    .line 5
    const/16 v1, 0x5c

    .line 6
    .line 7
    aput-byte v1, p0, p2

    .line 8
    .line 9
    add-int/lit8 v1, p2, 0x2

    .line 10
    .line 11
    const/16 v2, 0x75

    .line 12
    .line 13
    aput-byte v2, p0, v0

    .line 14
    .line 15
    const/16 v0, 0xff

    .line 16
    .line 17
    sget-object v2, Lkd/d;->W:[B

    .line 18
    .line 19
    if-le p1, v0, :cond_0

    .line 20
    .line 21
    shr-int/lit8 v0, p1, 0x8

    .line 22
    .line 23
    and-int/lit16 v3, v0, 0xff

    .line 24
    .line 25
    add-int/lit8 v4, p2, 0x3

    .line 26
    .line 27
    shr-int/lit8 v3, v3, 0x4

    .line 28
    .line 29
    aget-byte v3, v2, v3

    .line 30
    .line 31
    aput-byte v3, p0, v1

    .line 32
    .line 33
    add-int/lit8 p2, p2, 0x4

    .line 34
    .line 35
    and-int/lit8 v0, v0, 0xf

    .line 36
    .line 37
    aget-byte v0, v2, v0

    .line 38
    .line 39
    aput-byte v0, p0, v4

    .line 40
    .line 41
    and-int/lit16 p1, p1, 0xff

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    add-int/lit8 v0, p2, 0x3

    .line 45
    .line 46
    const/16 v3, 0x30

    .line 47
    .line 48
    aput-byte v3, p0, v1

    .line 49
    .line 50
    add-int/lit8 p2, p2, 0x4

    .line 51
    .line 52
    aput-byte v3, p0, v0

    .line 53
    .line 54
    :goto_0
    add-int/lit8 v0, p2, 0x1

    .line 55
    .line 56
    shr-int/lit8 v1, p1, 0x4

    .line 57
    .line 58
    aget-byte v1, v2, v1

    .line 59
    .line 60
    aput-byte v1, p0, p2

    .line 61
    .line 62
    add-int/lit8 p2, p2, 0x2

    .line 63
    .line 64
    and-int/lit8 p1, p1, 0xf

    .line 65
    .line 66
    aget-byte p1, v2, p1

    .line 67
    .line 68
    aput-byte p1, p0, v0

    .line 69
    .line 70
    return p2
.end method

.method public final Y0()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lkd/d;->L:I

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    add-int/2addr v0, v1

    .line 5
    iget v2, p0, Lkd/d;->M:I

    .line 6
    .line 7
    if-lt v0, v2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lkd/d;->H:[B

    .line 13
    .line 14
    iget v2, p0, Lkd/d;->L:I

    .line 15
    .line 16
    sget-object v3, Lkd/d;->X:[B

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    invoke-static {v3, v4, v0, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 20
    .line 21
    .line 22
    iget v0, p0, Lkd/d;->L:I

    .line 23
    .line 24
    add-int/2addr v0, v1

    .line 25
    iput v0, p0, Lkd/d;->L:I

    .line 26
    .line 27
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
    iget v0, p0, Lkd/d;->L:I

    .line 2
    .line 3
    iget v1, p0, Lkd/d;->M:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lkd/d;->H:[B

    .line 11
    .line 12
    iget v2, p0, Lkd/d;->L:I

    .line 13
    .line 14
    add-int/lit8 v3, v2, 0x1

    .line 15
    .line 16
    iput v3, p0, Lkd/d;->L:I

    .line 17
    .line 18
    iget-byte v3, p0, Lkd/d;->y:B

    .line 19
    .line 20
    aput-byte v3, v0, v2

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lkd/d;->L(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget p1, p0, Lkd/d;->L:I

    .line 26
    .line 27
    if-lt p1, v1, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 30
    .line 31
    .line 32
    :cond_1
    iget-object p1, p0, Lkd/d;->H:[B

    .line 33
    .line 34
    iget v0, p0, Lkd/d;->L:I

    .line 35
    .line 36
    add-int/lit8 v1, v0, 0x1

    .line 37
    .line 38
    iput v1, p0, Lkd/d;->L:I

    .line 39
    .line 40
    aput-byte v3, p1, v0

    .line 41
    .line 42
    return-void
.end method

.method public final a1(IILjava/lang/String;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    add-int/2addr p2, p1

    .line 2
    iget v0, p0, Lkd/d;->L:I

    .line 3
    .line 4
    iget-object v1, p0, Lkd/d;->H:[B

    .line 5
    .line 6
    iget-object v2, p0, Lkd/b;->g:[I

    .line 7
    .line 8
    :goto_0
    const/16 v3, 0x7f

    .line 9
    .line 10
    if-ge p1, p2, :cond_1

    .line 11
    .line 12
    invoke-virtual {p3, p1}, Ljava/lang/String;->charAt(I)C

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    if-gt v4, v3, :cond_1

    .line 17
    .line 18
    aget v5, v2, v4

    .line 19
    .line 20
    if-eqz v5, :cond_0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    add-int/lit8 v3, v0, 0x1

    .line 24
    .line 25
    int-to-byte v4, v4

    .line 26
    aput-byte v4, v1, v0

    .line 27
    .line 28
    add-int/lit8 p1, p1, 0x1

    .line 29
    .line 30
    move v0, v3

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    :goto_1
    iput v0, p0, Lkd/d;->L:I

    .line 33
    .line 34
    if-ge p1, p2, :cond_10

    .line 35
    .line 36
    iget v1, p0, Lkd/b;->h:I

    .line 37
    .line 38
    const/16 v2, 0x7ff

    .line 39
    .line 40
    const/16 v4, 0x5c

    .line 41
    .line 42
    iget v5, p0, Lkd/d;->M:I

    .line 43
    .line 44
    if-nez v1, :cond_8

    .line 45
    .line 46
    sub-int v1, p2, p1

    .line 47
    .line 48
    mul-int/lit8 v1, v1, 0x6

    .line 49
    .line 50
    add-int/2addr v1, v0

    .line 51
    if-le v1, v5, :cond_2

    .line 52
    .line 53
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 54
    .line 55
    .line 56
    :cond_2
    iget v0, p0, Lkd/d;->L:I

    .line 57
    .line 58
    iget-object v1, p0, Lkd/d;->H:[B

    .line 59
    .line 60
    iget-object v5, p0, Lkd/b;->g:[I

    .line 61
    .line 62
    :goto_2
    if-ge p1, p2, :cond_7

    .line 63
    .line 64
    add-int/lit8 v6, p1, 0x1

    .line 65
    .line 66
    invoke-virtual {p3, p1}, Ljava/lang/String;->charAt(I)C

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    if-gt p1, v3, :cond_5

    .line 71
    .line 72
    aget v7, v5, p1

    .line 73
    .line 74
    if-nez v7, :cond_3

    .line 75
    .line 76
    add-int/lit8 v7, v0, 0x1

    .line 77
    .line 78
    int-to-byte p1, p1

    .line 79
    aput-byte p1, v1, v0

    .line 80
    .line 81
    move p1, v6

    .line 82
    move v0, v7

    .line 83
    goto :goto_2

    .line 84
    :cond_3
    if-lez v7, :cond_4

    .line 85
    .line 86
    add-int/lit8 p1, v0, 0x1

    .line 87
    .line 88
    aput-byte v4, v1, v0

    .line 89
    .line 90
    add-int/lit8 v0, v0, 0x2

    .line 91
    .line 92
    int-to-byte v7, v7

    .line 93
    aput-byte v7, v1, p1

    .line 94
    .line 95
    :goto_3
    move p1, v6

    .line 96
    goto :goto_2

    .line 97
    :cond_4
    invoke-virtual {p0, p1, v0}, Lkd/d;->X0(II)I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    goto :goto_3

    .line 102
    :cond_5
    if-gt p1, v2, :cond_6

    .line 103
    .line 104
    add-int/lit8 v7, v0, 0x1

    .line 105
    .line 106
    shr-int/lit8 v8, p1, 0x6

    .line 107
    .line 108
    or-int/lit16 v8, v8, 0xc0

    .line 109
    .line 110
    int-to-byte v8, v8

    .line 111
    aput-byte v8, v1, v0

    .line 112
    .line 113
    add-int/lit8 v0, v0, 0x2

    .line 114
    .line 115
    and-int/lit8 p1, p1, 0x3f

    .line 116
    .line 117
    or-int/lit16 p1, p1, 0x80

    .line 118
    .line 119
    int-to-byte p1, p1

    .line 120
    aput-byte p1, v1, v7

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_6
    invoke-virtual {p0, p1, v0}, Lkd/d;->R0(II)I

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    move v0, p1

    .line 128
    goto :goto_3

    .line 129
    :cond_7
    iput v0, p0, Lkd/d;->L:I

    .line 130
    .line 131
    return-void

    .line 132
    :cond_8
    sub-int v1, p2, p1

    .line 133
    .line 134
    mul-int/lit8 v1, v1, 0x6

    .line 135
    .line 136
    add-int/2addr v1, v0

    .line 137
    if-le v1, v5, :cond_9

    .line 138
    .line 139
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 140
    .line 141
    .line 142
    :cond_9
    iget v0, p0, Lkd/d;->L:I

    .line 143
    .line 144
    iget-object v1, p0, Lkd/d;->H:[B

    .line 145
    .line 146
    iget-object v5, p0, Lkd/b;->g:[I

    .line 147
    .line 148
    iget v6, p0, Lkd/b;->h:I

    .line 149
    .line 150
    :goto_4
    if-ge p1, p2, :cond_f

    .line 151
    .line 152
    add-int/lit8 v7, p1, 0x1

    .line 153
    .line 154
    invoke-virtual {p3, p1}, Ljava/lang/String;->charAt(I)C

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    if-gt p1, v3, :cond_c

    .line 159
    .line 160
    aget v8, v5, p1

    .line 161
    .line 162
    if-nez v8, :cond_a

    .line 163
    .line 164
    add-int/lit8 v8, v0, 0x1

    .line 165
    .line 166
    int-to-byte p1, p1

    .line 167
    aput-byte p1, v1, v0

    .line 168
    .line 169
    move p1, v7

    .line 170
    move v0, v8

    .line 171
    goto :goto_4

    .line 172
    :cond_a
    if-lez v8, :cond_b

    .line 173
    .line 174
    add-int/lit8 p1, v0, 0x1

    .line 175
    .line 176
    aput-byte v4, v1, v0

    .line 177
    .line 178
    add-int/lit8 v0, v0, 0x2

    .line 179
    .line 180
    int-to-byte v8, v8

    .line 181
    aput-byte v8, v1, p1

    .line 182
    .line 183
    :goto_5
    move p1, v7

    .line 184
    goto :goto_4

    .line 185
    :cond_b
    invoke-virtual {p0, p1, v0}, Lkd/d;->X0(II)I

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    goto :goto_5

    .line 190
    :cond_c
    if-le p1, v6, :cond_d

    .line 191
    .line 192
    invoke-virtual {p0, p1, v0}, Lkd/d;->X0(II)I

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    goto :goto_5

    .line 197
    :cond_d
    if-gt p1, v2, :cond_e

    .line 198
    .line 199
    add-int/lit8 v8, v0, 0x1

    .line 200
    .line 201
    shr-int/lit8 v9, p1, 0x6

    .line 202
    .line 203
    or-int/lit16 v9, v9, 0xc0

    .line 204
    .line 205
    int-to-byte v9, v9

    .line 206
    aput-byte v9, v1, v0

    .line 207
    .line 208
    add-int/lit8 v0, v0, 0x2

    .line 209
    .line 210
    and-int/lit8 p1, p1, 0x3f

    .line 211
    .line 212
    or-int/lit16 p1, p1, 0x80

    .line 213
    .line 214
    int-to-byte p1, p1

    .line 215
    aput-byte p1, v1, v8

    .line 216
    .line 217
    goto :goto_5

    .line 218
    :cond_e
    invoke-virtual {p0, p1, v0}, Lkd/d;->R0(II)I

    .line 219
    .line 220
    .line 221
    move-result p1

    .line 222
    move v0, p1

    .line 223
    goto :goto_5

    .line 224
    :cond_f
    iput v0, p0, Lkd/d;->L:I

    .line 225
    .line 226
    :cond_10
    return-void
.end method

.method public final b1([CII)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    add-int/2addr p3, p2

    .line 2
    iget v0, p0, Lkd/d;->L:I

    .line 3
    .line 4
    iget-object v1, p0, Lkd/d;->H:[B

    .line 5
    .line 6
    iget-object v2, p0, Lkd/b;->g:[I

    .line 7
    .line 8
    :goto_0
    const/16 v3, 0x7f

    .line 9
    .line 10
    if-ge p2, p3, :cond_1

    .line 11
    .line 12
    aget-char v4, p1, p2

    .line 13
    .line 14
    if-gt v4, v3, :cond_1

    .line 15
    .line 16
    aget v5, v2, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    add-int/lit8 v3, v0, 0x1

    .line 22
    .line 23
    int-to-byte v4, v4

    .line 24
    aput-byte v4, v1, v0

    .line 25
    .line 26
    add-int/lit8 p2, p2, 0x1

    .line 27
    .line 28
    move v0, v3

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    :goto_1
    iput v0, p0, Lkd/d;->L:I

    .line 31
    .line 32
    if-ge p2, p3, :cond_10

    .line 33
    .line 34
    iget v1, p0, Lkd/b;->h:I

    .line 35
    .line 36
    const/16 v2, 0x7ff

    .line 37
    .line 38
    const/16 v4, 0x5c

    .line 39
    .line 40
    iget v5, p0, Lkd/d;->M:I

    .line 41
    .line 42
    if-nez v1, :cond_8

    .line 43
    .line 44
    sub-int v1, p3, p2

    .line 45
    .line 46
    mul-int/lit8 v1, v1, 0x6

    .line 47
    .line 48
    add-int/2addr v1, v0

    .line 49
    if-le v1, v5, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 52
    .line 53
    .line 54
    :cond_2
    iget v0, p0, Lkd/d;->L:I

    .line 55
    .line 56
    iget-object v1, p0, Lkd/d;->H:[B

    .line 57
    .line 58
    iget-object v5, p0, Lkd/b;->g:[I

    .line 59
    .line 60
    :goto_2
    if-ge p2, p3, :cond_7

    .line 61
    .line 62
    add-int/lit8 v6, p2, 0x1

    .line 63
    .line 64
    aget-char p2, p1, p2

    .line 65
    .line 66
    if-gt p2, v3, :cond_5

    .line 67
    .line 68
    aget v7, v5, p2

    .line 69
    .line 70
    if-nez v7, :cond_3

    .line 71
    .line 72
    add-int/lit8 v7, v0, 0x1

    .line 73
    .line 74
    int-to-byte p2, p2

    .line 75
    aput-byte p2, v1, v0

    .line 76
    .line 77
    move p2, v6

    .line 78
    move v0, v7

    .line 79
    goto :goto_2

    .line 80
    :cond_3
    if-lez v7, :cond_4

    .line 81
    .line 82
    add-int/lit8 p2, v0, 0x1

    .line 83
    .line 84
    aput-byte v4, v1, v0

    .line 85
    .line 86
    add-int/lit8 v0, v0, 0x2

    .line 87
    .line 88
    int-to-byte v7, v7

    .line 89
    aput-byte v7, v1, p2

    .line 90
    .line 91
    :goto_3
    move p2, v6

    .line 92
    goto :goto_2

    .line 93
    :cond_4
    invoke-virtual {p0, p2, v0}, Lkd/d;->X0(II)I

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    goto :goto_3

    .line 98
    :cond_5
    if-gt p2, v2, :cond_6

    .line 99
    .line 100
    add-int/lit8 v7, v0, 0x1

    .line 101
    .line 102
    shr-int/lit8 v8, p2, 0x6

    .line 103
    .line 104
    or-int/lit16 v8, v8, 0xc0

    .line 105
    .line 106
    int-to-byte v8, v8

    .line 107
    aput-byte v8, v1, v0

    .line 108
    .line 109
    add-int/lit8 v0, v0, 0x2

    .line 110
    .line 111
    and-int/lit8 p2, p2, 0x3f

    .line 112
    .line 113
    or-int/lit16 p2, p2, 0x80

    .line 114
    .line 115
    int-to-byte p2, p2

    .line 116
    aput-byte p2, v1, v7

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_6
    invoke-virtual {p0, p2, v0}, Lkd/d;->R0(II)I

    .line 120
    .line 121
    .line 122
    move-result p2

    .line 123
    move v0, p2

    .line 124
    goto :goto_3

    .line 125
    :cond_7
    iput v0, p0, Lkd/d;->L:I

    .line 126
    .line 127
    return-void

    .line 128
    :cond_8
    sub-int v1, p3, p2

    .line 129
    .line 130
    mul-int/lit8 v1, v1, 0x6

    .line 131
    .line 132
    add-int/2addr v1, v0

    .line 133
    if-le v1, v5, :cond_9

    .line 134
    .line 135
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 136
    .line 137
    .line 138
    :cond_9
    iget v0, p0, Lkd/d;->L:I

    .line 139
    .line 140
    iget-object v1, p0, Lkd/d;->H:[B

    .line 141
    .line 142
    iget-object v5, p0, Lkd/b;->g:[I

    .line 143
    .line 144
    iget v6, p0, Lkd/b;->h:I

    .line 145
    .line 146
    :goto_4
    if-ge p2, p3, :cond_f

    .line 147
    .line 148
    add-int/lit8 v7, p2, 0x1

    .line 149
    .line 150
    aget-char p2, p1, p2

    .line 151
    .line 152
    if-gt p2, v3, :cond_c

    .line 153
    .line 154
    aget v8, v5, p2

    .line 155
    .line 156
    if-nez v8, :cond_a

    .line 157
    .line 158
    add-int/lit8 v8, v0, 0x1

    .line 159
    .line 160
    int-to-byte p2, p2

    .line 161
    aput-byte p2, v1, v0

    .line 162
    .line 163
    move p2, v7

    .line 164
    move v0, v8

    .line 165
    goto :goto_4

    .line 166
    :cond_a
    if-lez v8, :cond_b

    .line 167
    .line 168
    add-int/lit8 p2, v0, 0x1

    .line 169
    .line 170
    aput-byte v4, v1, v0

    .line 171
    .line 172
    add-int/lit8 v0, v0, 0x2

    .line 173
    .line 174
    int-to-byte v8, v8

    .line 175
    aput-byte v8, v1, p2

    .line 176
    .line 177
    :goto_5
    move p2, v7

    .line 178
    goto :goto_4

    .line 179
    :cond_b
    invoke-virtual {p0, p2, v0}, Lkd/d;->X0(II)I

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    goto :goto_5

    .line 184
    :cond_c
    if-le p2, v6, :cond_d

    .line 185
    .line 186
    invoke-virtual {p0, p2, v0}, Lkd/d;->X0(II)I

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    goto :goto_5

    .line 191
    :cond_d
    if-gt p2, v2, :cond_e

    .line 192
    .line 193
    add-int/lit8 v8, v0, 0x1

    .line 194
    .line 195
    shr-int/lit8 v9, p2, 0x6

    .line 196
    .line 197
    or-int/lit16 v9, v9, 0xc0

    .line 198
    .line 199
    int-to-byte v9, v9

    .line 200
    aput-byte v9, v1, v0

    .line 201
    .line 202
    add-int/lit8 v0, v0, 0x2

    .line 203
    .line 204
    and-int/lit8 p2, p2, 0x3f

    .line 205
    .line 206
    or-int/lit16 p2, p2, 0x80

    .line 207
    .line 208
    int-to-byte p2, p2

    .line 209
    aput-byte p2, v1, v8

    .line 210
    .line 211
    goto :goto_5

    .line 212
    :cond_e
    invoke-virtual {p0, p2, v0}, Lkd/d;->R0(II)I

    .line 213
    .line 214
    .line 215
    move-result p2

    .line 216
    move v0, p2

    .line 217
    goto :goto_5

    .line 218
    :cond_f
    iput v0, p0, Lkd/d;->L:I

    .line 219
    .line 220
    :cond_10
    return-void
.end method

.method public final c0([CI)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    add-int v0, p2, p2

    .line 2
    .line 3
    add-int/2addr v0, p2

    .line 4
    iget v1, p0, Lkd/d;->L:I

    .line 5
    .line 6
    add-int/2addr v1, v0

    .line 7
    const/4 v2, 0x0

    .line 8
    const/16 v3, 0x800

    .line 9
    .line 10
    const/16 v4, 0x80

    .line 11
    .line 12
    iget v5, p0, Lkd/d;->M:I

    .line 13
    .line 14
    if-le v1, v5, :cond_6

    .line 15
    .line 16
    if-ge v5, v0, :cond_5

    .line 17
    .line 18
    iget-object v0, p0, Lkd/d;->H:[B

    .line 19
    .line 20
    :goto_0
    if-ge v2, p2, :cond_a

    .line 21
    .line 22
    :cond_0
    aget-char v1, p1, v2

    .line 23
    .line 24
    if-lt v1, v4, :cond_3

    .line 25
    .line 26
    iget v1, p0, Lkd/d;->L:I

    .line 27
    .line 28
    add-int/lit8 v1, v1, 0x3

    .line 29
    .line 30
    if-lt v1, v5, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 33
    .line 34
    .line 35
    :cond_1
    add-int/lit8 v1, v2, 0x1

    .line 36
    .line 37
    aget-char v2, p1, v2

    .line 38
    .line 39
    if-ge v2, v3, :cond_2

    .line 40
    .line 41
    iget v6, p0, Lkd/d;->L:I

    .line 42
    .line 43
    add-int/lit8 v7, v6, 0x1

    .line 44
    .line 45
    iput v7, p0, Lkd/d;->L:I

    .line 46
    .line 47
    shr-int/lit8 v8, v2, 0x6

    .line 48
    .line 49
    or-int/lit16 v8, v8, 0xc0

    .line 50
    .line 51
    int-to-byte v8, v8

    .line 52
    aput-byte v8, v0, v6

    .line 53
    .line 54
    add-int/lit8 v6, v6, 0x2

    .line 55
    .line 56
    iput v6, p0, Lkd/d;->L:I

    .line 57
    .line 58
    and-int/lit8 v2, v2, 0x3f

    .line 59
    .line 60
    or-int/2addr v2, v4

    .line 61
    int-to-byte v2, v2

    .line 62
    aput-byte v2, v0, v7

    .line 63
    .line 64
    :goto_1
    move v2, v1

    .line 65
    goto :goto_0

    .line 66
    :cond_2
    invoke-virtual {p0, v2, v1, p2, p1}, Lkd/d;->S0(III[C)I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    goto :goto_1

    .line 71
    :cond_3
    iget v6, p0, Lkd/d;->L:I

    .line 72
    .line 73
    if-lt v6, v5, :cond_4

    .line 74
    .line 75
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 76
    .line 77
    .line 78
    :cond_4
    iget v6, p0, Lkd/d;->L:I

    .line 79
    .line 80
    add-int/lit8 v7, v6, 0x1

    .line 81
    .line 82
    iput v7, p0, Lkd/d;->L:I

    .line 83
    .line 84
    int-to-byte v1, v1

    .line 85
    aput-byte v1, v0, v6

    .line 86
    .line 87
    add-int/lit8 v2, v2, 0x1

    .line 88
    .line 89
    if-lt v2, p2, :cond_0

    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_5
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 93
    .line 94
    .line 95
    :cond_6
    :goto_2
    if-ge v2, p2, :cond_a

    .line 96
    .line 97
    :cond_7
    aget-char v0, p1, v2

    .line 98
    .line 99
    const/16 v1, 0x7f

    .line 100
    .line 101
    if-le v0, v1, :cond_9

    .line 102
    .line 103
    add-int/lit8 v2, v2, 0x1

    .line 104
    .line 105
    if-ge v0, v3, :cond_8

    .line 106
    .line 107
    iget-object v1, p0, Lkd/d;->H:[B

    .line 108
    .line 109
    iget v5, p0, Lkd/d;->L:I

    .line 110
    .line 111
    add-int/lit8 v6, v5, 0x1

    .line 112
    .line 113
    iput v6, p0, Lkd/d;->L:I

    .line 114
    .line 115
    shr-int/lit8 v7, v0, 0x6

    .line 116
    .line 117
    or-int/lit16 v7, v7, 0xc0

    .line 118
    .line 119
    int-to-byte v7, v7

    .line 120
    aput-byte v7, v1, v5

    .line 121
    .line 122
    add-int/lit8 v5, v5, 0x2

    .line 123
    .line 124
    iput v5, p0, Lkd/d;->L:I

    .line 125
    .line 126
    and-int/lit8 v0, v0, 0x3f

    .line 127
    .line 128
    or-int/2addr v0, v4

    .line 129
    int-to-byte v0, v0

    .line 130
    aput-byte v0, v1, v6

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_8
    invoke-virtual {p0, v0, v2, p2, p1}, Lkd/d;->S0(III[C)I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    move v2, v0

    .line 138
    goto :goto_2

    .line 139
    :cond_9
    iget-object v1, p0, Lkd/d;->H:[B

    .line 140
    .line 141
    iget v5, p0, Lkd/d;->L:I

    .line 142
    .line 143
    add-int/lit8 v6, v5, 0x1

    .line 144
    .line 145
    iput v6, p0, Lkd/d;->L:I

    .line 146
    .line 147
    int-to-byte v0, v0

    .line 148
    aput-byte v0, v1, v5

    .line 149
    .line 150
    add-int/lit8 v2, v2, 0x1

    .line 151
    .line 152
    if-lt v2, p2, :cond_7

    .line 153
    .line 154
    :cond_a
    :goto_3
    return-void
.end method

.method public final c1(Ljava/lang/String;Z)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-byte v0, p0, Lkd/d;->y:B

    .line 2
    .line 3
    iget v1, p0, Lkd/d;->M:I

    .line 4
    .line 5
    if-eqz p2, :cond_1

    .line 6
    .line 7
    iget v2, p0, Lkd/d;->L:I

    .line 8
    .line 9
    if-lt v2, v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v2, p0, Lkd/d;->H:[B

    .line 15
    .line 16
    iget v3, p0, Lkd/d;->L:I

    .line 17
    .line 18
    add-int/lit8 v4, v3, 0x1

    .line 19
    .line 20
    iput v4, p0, Lkd/d;->L:I

    .line 21
    .line 22
    aput-byte v0, v2, v3

    .line 23
    .line 24
    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    const/4 v3, 0x0

    .line 29
    :goto_0
    if-lez v2, :cond_3

    .line 30
    .line 31
    iget v4, p0, Lkd/d;->Q:I

    .line 32
    .line 33
    invoke-static {v4, v2}, Ljava/lang/Math;->min(II)I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    iget v5, p0, Lkd/d;->L:I

    .line 38
    .line 39
    add-int/2addr v5, v4

    .line 40
    if-le v5, v1, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 43
    .line 44
    .line 45
    :cond_2
    invoke-virtual {p0, v3, v4, p1}, Lkd/d;->a1(IILjava/lang/String;)V

    .line 46
    .line 47
    .line 48
    add-int/2addr v3, v4

    .line 49
    sub-int/2addr v2, v4

    .line 50
    goto :goto_0

    .line 51
    :cond_3
    if-eqz p2, :cond_5

    .line 52
    .line 53
    iget p1, p0, Lkd/d;->L:I

    .line 54
    .line 55
    if-lt p1, v1, :cond_4

    .line 56
    .line 57
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 58
    .line 59
    .line 60
    :cond_4
    iget-object p1, p0, Lkd/d;->H:[B

    .line 61
    .line 62
    iget p2, p0, Lkd/d;->L:I

    .line 63
    .line 64
    add-int/lit8 v1, p2, 0x1

    .line 65
    .line 66
    iput v1, p0, Lkd/d;->L:I

    .line 67
    .line 68
    aput-byte v0, p1, p2

    .line 69
    .line 70
    :cond_5
    return-void
.end method

.method public final close()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lkd/d;->H:[B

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
    invoke-virtual {p0}, Lkd/d;->l()V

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
    invoke-virtual {p0}, Lkd/d;->m()V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 32
    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    iput v0, p0, Lkd/d;->L:I

    .line 36
    .line 37
    iget-object v0, p0, Lkd/d;->x:Lnd/c;

    .line 38
    .line 39
    iget-object v2, p0, Lkd/b;->f:Li2/a;

    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    sget-object v0, Lcom/fasterxml/jackson/core/f$b;->AUTO_CLOSE_TARGET:Lcom/fasterxml/jackson/core/f$b;

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Lid/a;->M0(Lcom/fasterxml/jackson/core/f$b;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    sget-object v0, Lcom/fasterxml/jackson/core/f$b;->FLUSH_PASSED_TO_STREAM:Lcom/fasterxml/jackson/core/f$b;

    .line 56
    .line 57
    invoke-virtual {p0, v0}, Lid/a;->M0(Lcom/fasterxml/jackson/core/f$b;)Z

    .line 58
    .line 59
    .line 60
    :cond_3
    :goto_1
    iget-object v0, p0, Lkd/d;->H:[B

    .line 61
    .line 62
    const-string v3, "Trying to release buffer smaller than original"

    .line 63
    .line 64
    const/4 v4, 0x0

    .line 65
    if-eqz v0, :cond_6

    .line 66
    .line 67
    iget-boolean v5, p0, Lkd/d;->V:Z

    .line 68
    .line 69
    if-eqz v5, :cond_6

    .line 70
    .line 71
    iput-object v4, p0, Lkd/d;->H:[B

    .line 72
    .line 73
    iget-object v5, v2, Li2/a;->b:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v5, [B

    .line 76
    .line 77
    if-eq v0, v5, :cond_5

    .line 78
    .line 79
    array-length v6, v0

    .line 80
    array-length v5, v5

    .line 81
    if-lt v6, v5, :cond_4

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 85
    .line 86
    invoke-direct {p0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw p0

    .line 90
    :cond_5
    :goto_2
    iput-object v4, v2, Li2/a;->b:Ljava/lang/Object;

    .line 91
    .line 92
    iget-object v5, v2, Li2/a;->a:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v5, Lnd/a;

    .line 95
    .line 96
    iget-object v5, v5, Lnd/a;->a:[[B

    .line 97
    .line 98
    aput-object v0, v5, v1

    .line 99
    .line 100
    :cond_6
    iget-object v0, p0, Lkd/d;->T:[C

    .line 101
    .line 102
    if-eqz v0, :cond_9

    .line 103
    .line 104
    iput-object v4, p0, Lkd/d;->T:[C

    .line 105
    .line 106
    iget-object p0, v2, Li2/a;->d:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast p0, [C

    .line 109
    .line 110
    if-eq v0, p0, :cond_8

    .line 111
    .line 112
    array-length v5, v0

    .line 113
    array-length p0, p0

    .line 114
    if-lt v5, p0, :cond_7

    .line 115
    .line 116
    goto :goto_3

    .line 117
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 118
    .line 119
    invoke-direct {p0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    throw p0

    .line 123
    :cond_8
    :goto_3
    iput-object v4, v2, Li2/a;->d:Ljava/lang/Object;

    .line 124
    .line 125
    iget-object p0, v2, Li2/a;->a:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast p0, Lnd/a;

    .line 128
    .line 129
    iget-object p0, p0, Lnd/a;->b:[[C

    .line 130
    .line 131
    aput-object v0, p0, v1

    .line 132
    .line 133
    :cond_9
    return-void
.end method

.method public final d1([CII)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :cond_0
    iget v0, p0, Lkd/d;->Q:I

    .line 2
    .line 3
    invoke-static {v0, p3}, Ljava/lang/Math;->min(II)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lkd/d;->L:I

    .line 8
    .line 9
    add-int/2addr v1, v0

    .line 10
    iget v2, p0, Lkd/d;->M:I

    .line 11
    .line 12
    if-le v1, v2, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 15
    .line 16
    .line 17
    :cond_1
    invoke-virtual {p0, p1, p2, v0}, Lkd/d;->b1([CII)V

    .line 18
    .line 19
    .line 20
    add-int/2addr p2, v0

    .line 21
    sub-int/2addr p3, v0

    .line 22
    if-gtz p3, :cond_0

    .line 23
    .line 24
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
    invoke-virtual {p0, v0}, Lkd/d;->L0(Ljava/lang/String;)V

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
    iget v0, p0, Lkd/d;->L:I

    .line 67
    .line 68
    iget v1, p0, Lkd/d;->M:I

    .line 69
    .line 70
    if-lt v0, v1, :cond_4

    .line 71
    .line 72
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 73
    .line 74
    .line 75
    :cond_4
    iget-object v0, p0, Lkd/d;->H:[B

    .line 76
    .line 77
    iget v1, p0, Lkd/d;->L:I

    .line 78
    .line 79
    add-int/lit8 v2, v1, 0x1

    .line 80
    .line 81
    iput v2, p0, Lkd/d;->L:I

    .line 82
    .line 83
    const/16 p0, 0x5b

    .line 84
    .line 85
    aput-byte p0, v0, v1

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
    invoke-virtual {p0, v0}, Lkd/d;->L0(Ljava/lang/String;)V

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
    iget v0, p0, Lkd/d;->L:I

    .line 23
    .line 24
    iget v1, p0, Lkd/d;->M:I

    .line 25
    .line 26
    if-lt v0, v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 29
    .line 30
    .line 31
    :cond_1
    iget-object v0, p0, Lkd/d;->H:[B

    .line 32
    .line 33
    iget v1, p0, Lkd/d;->L:I

    .line 34
    .line 35
    add-int/lit8 v2, v1, 0x1

    .line 36
    .line 37
    iput v2, p0, Lkd/d;->L:I

    .line 38
    .line 39
    const/16 p0, 0x7b

    .line 40
    .line 41
    aput-byte p0, v0, v1

    .line 42
    .line 43
    return-void
.end method

.method public final flush()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lkd/d;->x:Lnd/c;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    sget-object v0, Lcom/fasterxml/jackson/core/f$b;->FLUSH_PASSED_TO_STREAM:Lcom/fasterxml/jackson/core/f$b;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lid/a;->M0(Lcom/fasterxml/jackson/core/f$b;)Z

    .line 11
    .line 12
    .line 13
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
    invoke-virtual {p0, v1}, Lkd/d;->L0(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, Lkd/d;->L:I

    .line 9
    .line 10
    iget v2, p0, Lkd/d;->M:I

    .line 11
    .line 12
    if-lt v1, v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v1, p0, Lkd/d;->H:[B

    .line 18
    .line 19
    iget v3, p0, Lkd/d;->L:I

    .line 20
    .line 21
    add-int/lit8 v4, v3, 0x1

    .line 22
    .line 23
    iput v4, p0, Lkd/d;->L:I

    .line 24
    .line 25
    iget-byte v4, p0, Lkd/d;->y:B

    .line 26
    .line 27
    aput-byte v4, v1, v3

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
    invoke-virtual {p0, p1, p2, v3}, Lkd/d;->U0(Lcom/fasterxml/jackson/core/a;LBd/f;[B)I

    .line 51
    .line 52
    .line 53
    move-result p3

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    invoke-virtual {p0, p1, p2, v3, p3}, Lkd/d;->V0(Lcom/fasterxml/jackson/core/a;LBd/f;[BI)I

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
    iget p1, p0, Lkd/d;->L:I

    .line 65
    .line 66
    if-lt p1, v2, :cond_2

    .line 67
    .line 68
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 69
    .line 70
    .line 71
    :cond_2
    iget-object p1, p0, Lkd/d;->H:[B

    .line 72
    .line 73
    iget p2, p0, Lkd/d;->L:I

    .line 74
    .line 75
    add-int/lit8 v0, p2, 0x1

    .line 76
    .line 77
    iput v0, p0, Lkd/d;->L:I

    .line 78
    .line 79
    aput-byte v4, p1, p2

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
    invoke-virtual {p0, v0}, Lkd/d;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lkd/d;->L:I

    .line 7
    .line 8
    iget v1, p0, Lkd/d;->M:I

    .line 9
    .line 10
    if-lt v0, v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lkd/d;->H:[B

    .line 16
    .line 17
    iget v2, p0, Lkd/d;->L:I

    .line 18
    .line 19
    add-int/lit8 v3, v2, 0x1

    .line 20
    .line 21
    iput v3, p0, Lkd/d;->L:I

    .line 22
    .line 23
    iget-byte v3, p0, Lkd/d;->y:B

    .line 24
    .line 25
    aput-byte v3, v0, v2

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
    iget v6, p0, Lkd/d;->L:I

    .line 39
    .line 40
    if-le v6, v2, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Lkd/d;->Q0()V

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
    iget-object v7, p0, Lkd/d;->H:[B

    .line 68
    .line 69
    iget v8, p0, Lkd/d;->L:I

    .line 70
    .line 71
    invoke-virtual {p1, v7, v6, v8}, Lcom/fasterxml/jackson/core/a;->a([BII)I

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    iput v6, p0, Lkd/d;->L:I

    .line 76
    .line 77
    add-int/lit8 v4, v4, -0x1

    .line 78
    .line 79
    if-gtz v4, :cond_1

    .line 80
    .line 81
    iget-object v4, p0, Lkd/d;->H:[B

    .line 82
    .line 83
    add-int/lit8 v7, v6, 0x1

    .line 84
    .line 85
    iput v7, p0, Lkd/d;->L:I

    .line 86
    .line 87
    const/16 v8, 0x5c

    .line 88
    .line 89
    aput-byte v8, v4, v6

    .line 90
    .line 91
    add-int/lit8 v6, v6, 0x2

    .line 92
    .line 93
    iput v6, p0, Lkd/d;->L:I

    .line 94
    .line 95
    const/16 v6, 0x6e

    .line 96
    .line 97
    aput-byte v6, v4, v7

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
    iget v0, p0, Lkd/d;->L:I

    .line 106
    .line 107
    if-le v0, v2, :cond_4

    .line 108
    .line 109
    invoke-virtual {p0}, Lkd/d;->Q0()V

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
    iget-object p2, p0, Lkd/d;->H:[B

    .line 128
    .line 129
    iget v0, p0, Lkd/d;->L:I

    .line 130
    .line 131
    invoke-virtual {p1, p3, p4, v0, p2}, Lcom/fasterxml/jackson/core/a;->c(III[B)I

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    iput p1, p0, Lkd/d;->L:I

    .line 136
    .line 137
    :cond_6
    iget p1, p0, Lkd/d;->L:I

    .line 138
    .line 139
    if-lt p1, v1, :cond_7

    .line 140
    .line 141
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 142
    .line 143
    .line 144
    :cond_7
    iget-object p1, p0, Lkd/d;->H:[B

    .line 145
    .line 146
    iget p2, p0, Lkd/d;->L:I

    .line 147
    .line 148
    add-int/lit8 p3, p2, 0x1

    .line 149
    .line 150
    iput p3, p0, Lkd/d;->L:I

    .line 151
    .line 152
    aput-byte v3, p1, p2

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
    invoke-virtual {p0, v0}, Lkd/d;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lkd/d;->L:I

    .line 7
    .line 8
    add-int/lit8 v0, v0, 0x5

    .line 9
    .line 10
    iget v1, p0, Lkd/d;->M:I

    .line 11
    .line 12
    if-lt v0, v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 15
    .line 16
    .line 17
    :cond_0
    if-eqz p1, :cond_1

    .line 18
    .line 19
    sget-object p1, Lkd/d;->Y:[B

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    sget-object p1, Lkd/d;->Z:[B

    .line 23
    .line 24
    :goto_0
    array-length v0, p1

    .line 25
    iget-object v1, p0, Lkd/d;->H:[B

    .line 26
    .line 27
    iget v2, p0, Lkd/d;->L:I

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-static {p1, v3, v1, v2, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 31
    .line 32
    .line 33
    iget p1, p0, Lkd/d;->L:I

    .line 34
    .line 35
    add-int/2addr p1, v0

    .line 36
    iput p1, p0, Lkd/d;->L:I

    .line 37
    .line 38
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
    iget v0, p0, Lkd/d;->L:I

    .line 26
    .line 27
    iget v1, p0, Lkd/d;->M:I

    .line 28
    .line 29
    if-lt v0, v1, :cond_2

    .line 30
    .line 31
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 32
    .line 33
    .line 34
    :cond_2
    iget-object v0, p0, Lkd/d;->H:[B

    .line 35
    .line 36
    iget v1, p0, Lkd/d;->L:I

    .line 37
    .line 38
    add-int/lit8 v2, v1, 0x1

    .line 39
    .line 40
    iput v2, p0, Lkd/d;->L:I

    .line 41
    .line 42
    const/16 v2, 0x5d

    .line 43
    .line 44
    aput-byte v2, v0, v1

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
    invoke-virtual {p0, v0}, Lkd/d;->L0(Ljava/lang/String;)V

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
    iget p1, p0, Lkd/d;->L:I

    .line 27
    .line 28
    iget v0, p0, Lkd/d;->M:I

    .line 29
    .line 30
    if-lt p1, v0, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 33
    .line 34
    .line 35
    :cond_2
    iget-object p1, p0, Lkd/d;->H:[B

    .line 36
    .line 37
    iget v0, p0, Lkd/d;->L:I

    .line 38
    .line 39
    add-int/lit8 v1, v0, 0x1

    .line 40
    .line 41
    iput v1, p0, Lkd/d;->L:I

    .line 42
    .line 43
    const/16 p0, 0x7b

    .line 44
    .line 45
    aput-byte p0, p1, v0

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
    iget v0, p0, Lkd/d;->L:I

    .line 27
    .line 28
    iget v1, p0, Lkd/d;->M:I

    .line 29
    .line 30
    if-lt v0, v1, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 33
    .line 34
    .line 35
    :cond_2
    iget-object v0, p0, Lkd/d;->H:[B

    .line 36
    .line 37
    iget v1, p0, Lkd/d;->L:I

    .line 38
    .line 39
    add-int/lit8 v3, v1, 0x1

    .line 40
    .line 41
    iput v3, p0, Lkd/d;->L:I

    .line 42
    .line 43
    const/16 v3, 0x7d

    .line 44
    .line 45
    aput-byte v3, v0, v1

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
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->a:Lcom/fasterxml/jackson/core/m;

    .line 2
    .line 3
    iget-byte v1, p0, Lkd/d;->y:B

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const-string v3, "Can not write a field name, expecting a value"

    .line 7
    .line 8
    iget v4, p0, Lkd/d;->U:I

    .line 9
    .line 10
    const/4 v5, 0x4

    .line 11
    iget v6, p0, Lkd/d;->Q:I

    .line 12
    .line 13
    const/4 v7, 0x0

    .line 14
    iget v8, p0, Lkd/d;->M:I

    .line 15
    .line 16
    const/4 v9, 0x1

    .line 17
    if-eqz v0, :cond_8

    .line 18
    .line 19
    iget-object v0, p0, Lid/a;->d:Lkd/c;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Lkd/c;->d(Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eq v0, v5, :cond_7

    .line 26
    .line 27
    if-ne v0, v9, :cond_0

    .line 28
    .line 29
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->a:Lcom/fasterxml/jackson/core/m;

    .line 30
    .line 31
    invoke-interface {v0, p0}, Lcom/fasterxml/jackson/core/m;->e(Lkd/b;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->a:Lcom/fasterxml/jackson/core/m;

    .line 36
    .line 37
    invoke-interface {v0, p0}, Lcom/fasterxml/jackson/core/m;->c(Lcom/fasterxml/jackson/core/f;)V

    .line 38
    .line 39
    .line 40
    :goto_0
    iget-boolean v0, p0, Lkd/b;->k:Z

    .line 41
    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {p0, p1, v7}, Lkd/d;->c1(Ljava/lang/String;Z)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-le v0, v4, :cond_2

    .line 53
    .line 54
    invoke-virtual {p0, p1, v9}, Lkd/d;->c1(Ljava/lang/String;Z)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_2
    iget v2, p0, Lkd/d;->L:I

    .line 59
    .line 60
    if-lt v2, v8, :cond_3

    .line 61
    .line 62
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 63
    .line 64
    .line 65
    :cond_3
    iget-object v2, p0, Lkd/d;->H:[B

    .line 66
    .line 67
    iget v3, p0, Lkd/d;->L:I

    .line 68
    .line 69
    add-int/lit8 v4, v3, 0x1

    .line 70
    .line 71
    iput v4, p0, Lkd/d;->L:I

    .line 72
    .line 73
    aput-byte v1, v2, v3

    .line 74
    .line 75
    iget-object v2, p0, Lkd/d;->T:[C

    .line 76
    .line 77
    invoke-virtual {p1, v7, v0, v2, v7}, Ljava/lang/String;->getChars(II[CI)V

    .line 78
    .line 79
    .line 80
    if-gt v0, v6, :cond_5

    .line 81
    .line 82
    iget p1, p0, Lkd/d;->L:I

    .line 83
    .line 84
    add-int/2addr p1, v0

    .line 85
    if-le p1, v8, :cond_4

    .line 86
    .line 87
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 88
    .line 89
    .line 90
    :cond_4
    iget-object p1, p0, Lkd/d;->T:[C

    .line 91
    .line 92
    invoke-virtual {p0, p1, v7, v0}, Lkd/d;->b1([CII)V

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_5
    iget-object p1, p0, Lkd/d;->T:[C

    .line 97
    .line 98
    invoke-virtual {p0, p1, v7, v0}, Lkd/d;->d1([CII)V

    .line 99
    .line 100
    .line 101
    :goto_1
    iget p1, p0, Lkd/d;->L:I

    .line 102
    .line 103
    if-lt p1, v8, :cond_6

    .line 104
    .line 105
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 106
    .line 107
    .line 108
    :cond_6
    iget-object p1, p0, Lkd/d;->H:[B

    .line 109
    .line 110
    iget v0, p0, Lkd/d;->L:I

    .line 111
    .line 112
    add-int/lit8 v2, v0, 0x1

    .line 113
    .line 114
    iput v2, p0, Lkd/d;->L:I

    .line 115
    .line 116
    aput-byte v1, p1, v0

    .line 117
    .line 118
    return-void

    .line 119
    :cond_7
    invoke-virtual {p0, v3}, Lcom/fasterxml/jackson/core/f;->a(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    throw v2

    .line 123
    :cond_8
    iget-object v0, p0, Lid/a;->d:Lkd/c;

    .line 124
    .line 125
    invoke-virtual {v0, p1}, Lkd/c;->d(Ljava/lang/String;)I

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-eq v0, v5, :cond_12

    .line 130
    .line 131
    if-ne v0, v9, :cond_a

    .line 132
    .line 133
    iget v0, p0, Lkd/d;->L:I

    .line 134
    .line 135
    if-lt v0, v8, :cond_9

    .line 136
    .line 137
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 138
    .line 139
    .line 140
    :cond_9
    iget-object v0, p0, Lkd/d;->H:[B

    .line 141
    .line 142
    iget v2, p0, Lkd/d;->L:I

    .line 143
    .line 144
    add-int/lit8 v3, v2, 0x1

    .line 145
    .line 146
    iput v3, p0, Lkd/d;->L:I

    .line 147
    .line 148
    const/16 v3, 0x2c

    .line 149
    .line 150
    aput-byte v3, v0, v2

    .line 151
    .line 152
    :cond_a
    iget-boolean v0, p0, Lkd/b;->k:Z

    .line 153
    .line 154
    if-eqz v0, :cond_b

    .line 155
    .line 156
    invoke-virtual {p0, p1, v7}, Lkd/d;->c1(Ljava/lang/String;Z)V

    .line 157
    .line 158
    .line 159
    return-void

    .line 160
    :cond_b
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    if-le v0, v4, :cond_c

    .line 165
    .line 166
    invoke-virtual {p0, p1, v9}, Lkd/d;->c1(Ljava/lang/String;Z)V

    .line 167
    .line 168
    .line 169
    return-void

    .line 170
    :cond_c
    iget v2, p0, Lkd/d;->L:I

    .line 171
    .line 172
    if-lt v2, v8, :cond_d

    .line 173
    .line 174
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 175
    .line 176
    .line 177
    :cond_d
    iget-object v2, p0, Lkd/d;->H:[B

    .line 178
    .line 179
    iget v3, p0, Lkd/d;->L:I

    .line 180
    .line 181
    add-int/lit8 v4, v3, 0x1

    .line 182
    .line 183
    iput v4, p0, Lkd/d;->L:I

    .line 184
    .line 185
    aput-byte v1, v2, v3

    .line 186
    .line 187
    if-gt v0, v6, :cond_f

    .line 188
    .line 189
    add-int/2addr v4, v0

    .line 190
    if-le v4, v8, :cond_e

    .line 191
    .line 192
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 193
    .line 194
    .line 195
    :cond_e
    invoke-virtual {p0, v7, v0, p1}, Lkd/d;->a1(IILjava/lang/String;)V

    .line 196
    .line 197
    .line 198
    goto :goto_2

    .line 199
    :cond_f
    invoke-static {v6, v0}, Ljava/lang/Math;->min(II)I

    .line 200
    .line 201
    .line 202
    move-result v2

    .line 203
    iget v3, p0, Lkd/d;->L:I

    .line 204
    .line 205
    add-int/2addr v3, v2

    .line 206
    if-le v3, v8, :cond_10

    .line 207
    .line 208
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 209
    .line 210
    .line 211
    :cond_10
    invoke-virtual {p0, v7, v2, p1}, Lkd/d;->a1(IILjava/lang/String;)V

    .line 212
    .line 213
    .line 214
    add-int/2addr v7, v2

    .line 215
    sub-int/2addr v0, v2

    .line 216
    if-gtz v0, :cond_f

    .line 217
    .line 218
    :goto_2
    iget p1, p0, Lkd/d;->L:I

    .line 219
    .line 220
    if-lt p1, v8, :cond_11

    .line 221
    .line 222
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 223
    .line 224
    .line 225
    :cond_11
    iget-object p1, p0, Lkd/d;->H:[B

    .line 226
    .line 227
    iget v0, p0, Lkd/d;->L:I

    .line 228
    .line 229
    add-int/lit8 v2, v0, 0x1

    .line 230
    .line 231
    iput v2, p0, Lkd/d;->L:I

    .line 232
    .line 233
    aput-byte v1, p1, v0

    .line 234
    .line 235
    return-void

    .line 236
    :cond_12
    invoke-virtual {p0, v3}, Lcom/fasterxml/jackson/core/f;->a(Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    throw v2
.end method

.method public final o(Ljd/e;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->a:Lcom/fasterxml/jackson/core/m;

    .line 2
    .line 3
    iget-byte v1, p0, Lkd/d;->y:B

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const-string v3, "Can not write a field name, expecting a value"

    .line 7
    .line 8
    const/4 v4, 0x4

    .line 9
    iget v5, p0, Lkd/d;->M:I

    .line 10
    .line 11
    const/4 v6, 0x1

    .line 12
    if-eqz v0, :cond_6

    .line 13
    .line 14
    iget-object v0, p0, Lid/a;->d:Lkd/c;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljd/e;->e()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v7

    .line 20
    invoke-virtual {v0, v7}, Lkd/c;->d(Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eq v0, v4, :cond_5

    .line 25
    .line 26
    if-ne v0, v6, :cond_0

    .line 27
    .line 28
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->a:Lcom/fasterxml/jackson/core/m;

    .line 29
    .line 30
    invoke-interface {v0, p0}, Lcom/fasterxml/jackson/core/m;->e(Lkd/b;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object v0, p0, Lcom/fasterxml/jackson/core/f;->a:Lcom/fasterxml/jackson/core/m;

    .line 35
    .line 36
    invoke-interface {v0, p0}, Lcom/fasterxml/jackson/core/m;->c(Lcom/fasterxml/jackson/core/f;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    iget-boolean v0, p0, Lkd/b;->k:Z

    .line 40
    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    iget v2, p0, Lkd/d;->L:I

    .line 44
    .line 45
    if-lt v2, v5, :cond_1

    .line 46
    .line 47
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 48
    .line 49
    .line 50
    :cond_1
    iget-object v2, p0, Lkd/d;->H:[B

    .line 51
    .line 52
    iget v3, p0, Lkd/d;->L:I

    .line 53
    .line 54
    add-int/lit8 v4, v3, 0x1

    .line 55
    .line 56
    iput v4, p0, Lkd/d;->L:I

    .line 57
    .line 58
    aput-byte v1, v2, v3

    .line 59
    .line 60
    :cond_2
    invoke-virtual {p1}, Ljd/e;->c()[B

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p0, p1}, Lkd/d;->W0([B)V

    .line 65
    .line 66
    .line 67
    if-nez v0, :cond_4

    .line 68
    .line 69
    iget p1, p0, Lkd/d;->L:I

    .line 70
    .line 71
    if-lt p1, v5, :cond_3

    .line 72
    .line 73
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 74
    .line 75
    .line 76
    :cond_3
    iget-object p1, p0, Lkd/d;->H:[B

    .line 77
    .line 78
    iget v0, p0, Lkd/d;->L:I

    .line 79
    .line 80
    add-int/lit8 v2, v0, 0x1

    .line 81
    .line 82
    iput v2, p0, Lkd/d;->L:I

    .line 83
    .line 84
    aput-byte v1, p1, v0

    .line 85
    .line 86
    :cond_4
    return-void

    .line 87
    :cond_5
    invoke-virtual {p0, v3}, Lcom/fasterxml/jackson/core/f;->a(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw v2

    .line 91
    :cond_6
    iget-object v0, p0, Lid/a;->d:Lkd/c;

    .line 92
    .line 93
    invoke-virtual {p1}, Ljd/e;->e()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    invoke-virtual {v0, v7}, Lkd/c;->d(Ljava/lang/String;)I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eq v0, v4, :cond_e

    .line 102
    .line 103
    if-ne v0, v6, :cond_8

    .line 104
    .line 105
    iget v0, p0, Lkd/d;->L:I

    .line 106
    .line 107
    if-lt v0, v5, :cond_7

    .line 108
    .line 109
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 110
    .line 111
    .line 112
    :cond_7
    iget-object v0, p0, Lkd/d;->H:[B

    .line 113
    .line 114
    iget v2, p0, Lkd/d;->L:I

    .line 115
    .line 116
    add-int/lit8 v3, v2, 0x1

    .line 117
    .line 118
    iput v3, p0, Lkd/d;->L:I

    .line 119
    .line 120
    const/16 v3, 0x2c

    .line 121
    .line 122
    aput-byte v3, v0, v2

    .line 123
    .line 124
    :cond_8
    iget-boolean v0, p0, Lkd/b;->k:Z

    .line 125
    .line 126
    if-eqz v0, :cond_a

    .line 127
    .line 128
    iget-object v0, p0, Lkd/d;->H:[B

    .line 129
    .line 130
    iget v1, p0, Lkd/d;->L:I

    .line 131
    .line 132
    invoke-virtual {p1, v1, v0}, Ljd/e;->a(I[B)I

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-gez v0, :cond_9

    .line 137
    .line 138
    invoke-virtual {p1}, Ljd/e;->c()[B

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-virtual {p0, p1}, Lkd/d;->W0([B)V

    .line 143
    .line 144
    .line 145
    return-void

    .line 146
    :cond_9
    iget p1, p0, Lkd/d;->L:I

    .line 147
    .line 148
    add-int/2addr p1, v0

    .line 149
    iput p1, p0, Lkd/d;->L:I

    .line 150
    .line 151
    return-void

    .line 152
    :cond_a
    iget v0, p0, Lkd/d;->L:I

    .line 153
    .line 154
    if-lt v0, v5, :cond_b

    .line 155
    .line 156
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 157
    .line 158
    .line 159
    :cond_b
    iget-object v0, p0, Lkd/d;->H:[B

    .line 160
    .line 161
    iget v2, p0, Lkd/d;->L:I

    .line 162
    .line 163
    add-int/lit8 v3, v2, 0x1

    .line 164
    .line 165
    iput v3, p0, Lkd/d;->L:I

    .line 166
    .line 167
    aput-byte v1, v0, v2

    .line 168
    .line 169
    invoke-virtual {p1, v3, v0}, Ljd/e;->a(I[B)I

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    if-gez v0, :cond_c

    .line 174
    .line 175
    invoke-virtual {p1}, Ljd/e;->c()[B

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-virtual {p0, p1}, Lkd/d;->W0([B)V

    .line 180
    .line 181
    .line 182
    goto :goto_1

    .line 183
    :cond_c
    iget p1, p0, Lkd/d;->L:I

    .line 184
    .line 185
    add-int/2addr p1, v0

    .line 186
    iput p1, p0, Lkd/d;->L:I

    .line 187
    .line 188
    :goto_1
    iget p1, p0, Lkd/d;->L:I

    .line 189
    .line 190
    if-lt p1, v5, :cond_d

    .line 191
    .line 192
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 193
    .line 194
    .line 195
    :cond_d
    iget-object p1, p0, Lkd/d;->H:[B

    .line 196
    .line 197
    iget v0, p0, Lkd/d;->L:I

    .line 198
    .line 199
    add-int/lit8 v2, v0, 0x1

    .line 200
    .line 201
    iput v2, p0, Lkd/d;->L:I

    .line 202
    .line 203
    aput-byte v1, p1, v0

    .line 204
    .line 205
    return-void

    .line 206
    :cond_e
    invoke-virtual {p0, v3}, Lcom/fasterxml/jackson/core/f;->a(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    throw v2
.end method

.method public final o0(Ljava/lang/String;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "write a string"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lkd/d;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lkd/d;->Y0()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget v1, p0, Lkd/d;->Q:I

    .line 17
    .line 18
    if-le v0, v1, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    invoke-virtual {p0, p1, v0}, Lkd/d;->c1(Ljava/lang/String;Z)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    iget v1, p0, Lkd/d;->L:I

    .line 26
    .line 27
    add-int/2addr v1, v0

    .line 28
    iget v2, p0, Lkd/d;->M:I

    .line 29
    .line 30
    if-lt v1, v2, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 33
    .line 34
    .line 35
    :cond_2
    iget-object v1, p0, Lkd/d;->H:[B

    .line 36
    .line 37
    iget v3, p0, Lkd/d;->L:I

    .line 38
    .line 39
    add-int/lit8 v4, v3, 0x1

    .line 40
    .line 41
    iput v4, p0, Lkd/d;->L:I

    .line 42
    .line 43
    iget-byte v4, p0, Lkd/d;->y:B

    .line 44
    .line 45
    aput-byte v4, v1, v3

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    invoke-virtual {p0, v1, v0, p1}, Lkd/d;->a1(IILjava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iget p1, p0, Lkd/d;->L:I

    .line 52
    .line 53
    if-lt p1, v2, :cond_3

    .line 54
    .line 55
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 56
    .line 57
    .line 58
    :cond_3
    iget-object p1, p0, Lkd/d;->H:[B

    .line 59
    .line 60
    iget v0, p0, Lkd/d;->L:I

    .line 61
    .line 62
    add-int/lit8 v1, v0, 0x1

    .line 63
    .line 64
    iput v1, p0, Lkd/d;->L:I

    .line 65
    .line 66
    aput-byte v4, p1, v0

    .line 67
    .line 68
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
    invoke-virtual {p0, v0}, Lkd/d;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lkd/d;->Y0()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final r(D)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lid/a;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    invoke-static {p1, p2}, Ljava/lang/Double;->isNaN(D)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {p1, p2}, Ljava/lang/Double;->isInfinite(D)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    :cond_0
    sget-object v0, Lcom/fasterxml/jackson/core/f$b;->QUOTE_NON_NUMERIC_NUMBERS:Lcom/fasterxml/jackson/core/f$b;

    .line 18
    .line 19
    iget v1, p0, Lid/a;->b:I

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/fasterxml/jackson/core/f$b;->e(I)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const-string v0, "write a number"

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Lkd/d;->L0(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p0, p1}, Lkd/d;->L(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    :goto_0
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p0, p1}, Lkd/d;->o0(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final t(F)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lid/a;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {p1}, Ljava/lang/Float;->isInfinite(F)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    :cond_0
    sget-object v0, Lcom/fasterxml/jackson/core/f$b;->QUOTE_NON_NUMERIC_NUMBERS:Lcom/fasterxml/jackson/core/f$b;

    .line 18
    .line 19
    iget v1, p0, Lid/a;->b:I

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/fasterxml/jackson/core/f$b;->e(I)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const-string v0, "write a number"

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Lkd/d;->L0(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-static {p1}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p0, p1}, Lkd/d;->L(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    :goto_0
    invoke-static {p1}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p0, p1}, Lkd/d;->o0(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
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
    invoke-virtual {p0, v0}, Lkd/d;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lkd/d;->L:I

    .line 7
    .line 8
    add-int/lit8 v0, v0, 0xb

    .line 9
    .line 10
    iget v1, p0, Lkd/d;->M:I

    .line 11
    .line 12
    if-lt v0, v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-boolean v0, p0, Lid/a;->c:Z

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    iget v0, p0, Lkd/d;->L:I

    .line 22
    .line 23
    add-int/lit8 v0, v0, 0xd

    .line 24
    .line 25
    if-lt v0, v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object v0, p0, Lkd/d;->H:[B

    .line 31
    .line 32
    iget v1, p0, Lkd/d;->L:I

    .line 33
    .line 34
    add-int/lit8 v2, v1, 0x1

    .line 35
    .line 36
    iput v2, p0, Lkd/d;->L:I

    .line 37
    .line 38
    iget-byte v3, p0, Lkd/d;->y:B

    .line 39
    .line 40
    aput-byte v3, v0, v1

    .line 41
    .line 42
    invoke-static {v0, p1, v2}, Ljd/d;->g([BII)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    iget-object v0, p0, Lkd/d;->H:[B

    .line 47
    .line 48
    add-int/lit8 v1, p1, 0x1

    .line 49
    .line 50
    iput v1, p0, Lkd/d;->L:I

    .line 51
    .line 52
    aput-byte v3, v0, p1

    .line 53
    .line 54
    return-void

    .line 55
    :cond_2
    iget-object v0, p0, Lkd/d;->H:[B

    .line 56
    .line 57
    iget v1, p0, Lkd/d;->L:I

    .line 58
    .line 59
    invoke-static {v0, p1, v1}, Ljd/d;->g([BII)I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    iput p1, p0, Lkd/d;->L:I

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
    invoke-virtual {p0, v0}, Lkd/d;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lid/a;->c:Z

    .line 7
    .line 8
    iget v1, p0, Lkd/d;->M:I

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget v0, p0, Lkd/d;->L:I

    .line 13
    .line 14
    add-int/lit8 v0, v0, 0x17

    .line 15
    .line 16
    if-lt v0, v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lkd/d;->H:[B

    .line 22
    .line 23
    iget v1, p0, Lkd/d;->L:I

    .line 24
    .line 25
    add-int/lit8 v2, v1, 0x1

    .line 26
    .line 27
    iput v2, p0, Lkd/d;->L:I

    .line 28
    .line 29
    iget-byte v3, p0, Lkd/d;->y:B

    .line 30
    .line 31
    aput-byte v3, v0, v1

    .line 32
    .line 33
    invoke-static {p1, p2, v0, v2}, Ljd/d;->i(J[BI)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    iget-object p2, p0, Lkd/d;->H:[B

    .line 38
    .line 39
    add-int/lit8 v0, p1, 0x1

    .line 40
    .line 41
    iput v0, p0, Lkd/d;->L:I

    .line 42
    .line 43
    aput-byte v3, p2, p1

    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    iget v0, p0, Lkd/d;->L:I

    .line 47
    .line 48
    add-int/lit8 v0, v0, 0x15

    .line 49
    .line 50
    if-lt v0, v1, :cond_2

    .line 51
    .line 52
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 53
    .line 54
    .line 55
    :cond_2
    iget-object v0, p0, Lkd/d;->H:[B

    .line 56
    .line 57
    iget v1, p0, Lkd/d;->L:I

    .line 58
    .line 59
    invoke-static {p1, p2, v0, v1}, Ljd/d;->i(J[BI)I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    iput p1, p0, Lkd/d;->L:I

    .line 64
    .line 65
    return-void
.end method

.method public final v0(Ljd/e;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "write a string"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lkd/d;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lkd/d;->L:I

    .line 7
    .line 8
    iget v1, p0, Lkd/d;->M:I

    .line 9
    .line 10
    if-lt v0, v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lkd/d;->H:[B

    .line 16
    .line 17
    iget v2, p0, Lkd/d;->L:I

    .line 18
    .line 19
    add-int/lit8 v3, v2, 0x1

    .line 20
    .line 21
    iput v3, p0, Lkd/d;->L:I

    .line 22
    .line 23
    iget-byte v4, p0, Lkd/d;->y:B

    .line 24
    .line 25
    aput-byte v4, v0, v2

    .line 26
    .line 27
    invoke-virtual {p1, v3, v0}, Ljd/e;->a(I[B)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-gez v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {p1}, Ljd/e;->c()[B

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p0, p1}, Lkd/d;->W0([B)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    iget p1, p0, Lkd/d;->L:I

    .line 42
    .line 43
    add-int/2addr p1, v0

    .line 44
    iput p1, p0, Lkd/d;->L:I

    .line 45
    .line 46
    :goto_0
    iget p1, p0, Lkd/d;->L:I

    .line 47
    .line 48
    if-lt p1, v1, :cond_2

    .line 49
    .line 50
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 51
    .line 52
    .line 53
    :cond_2
    iget-object p1, p0, Lkd/d;->H:[B

    .line 54
    .line 55
    iget v0, p0, Lkd/d;->L:I

    .line 56
    .line 57
    add-int/lit8 v1, v0, 0x1

    .line 58
    .line 59
    iput v1, p0, Lkd/d;->L:I

    .line 60
    .line 61
    aput-byte v4, p1, v0

    .line 62
    .line 63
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
    invoke-virtual {p0, v0}, Lkd/d;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lid/a;->c:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lkd/d;->Z0(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {p0, p1}, Lkd/d;->L(Ljava/lang/String;)V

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
    invoke-virtual {p0, v0}, Lkd/d;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lkd/d;->Y0()V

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
    invoke-virtual {p0, p1}, Lkd/d;->Z0(Ljava/lang/String;)V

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
    invoke-virtual {p0, p1}, Lkd/d;->L(Ljava/lang/String;)V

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
    invoke-virtual {p0, v0}, Lkd/d;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lkd/d;->Y0()V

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
    invoke-virtual {p0, p1}, Lkd/d;->Z0(Ljava/lang/String;)V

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
    invoke-virtual {p0, p1}, Lkd/d;->L(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final z0([CII)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "write a string"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lkd/d;->L0(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lkd/d;->L:I

    .line 7
    .line 8
    iget v1, p0, Lkd/d;->M:I

    .line 9
    .line 10
    if-lt v0, v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lkd/d;->H:[B

    .line 16
    .line 17
    iget v2, p0, Lkd/d;->L:I

    .line 18
    .line 19
    add-int/lit8 v3, v2, 0x1

    .line 20
    .line 21
    iput v3, p0, Lkd/d;->L:I

    .line 22
    .line 23
    iget-byte v4, p0, Lkd/d;->y:B

    .line 24
    .line 25
    aput-byte v4, v0, v2

    .line 26
    .line 27
    iget v0, p0, Lkd/d;->Q:I

    .line 28
    .line 29
    if-gt p3, v0, :cond_2

    .line 30
    .line 31
    add-int/2addr v3, p3

    .line 32
    if-le v3, v1, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 35
    .line 36
    .line 37
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lkd/d;->b1([CII)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lkd/d;->d1([CII)V

    .line 42
    .line 43
    .line 44
    :goto_0
    iget p1, p0, Lkd/d;->L:I

    .line 45
    .line 46
    if-lt p1, v1, :cond_3

    .line 47
    .line 48
    invoke-virtual {p0}, Lkd/d;->Q0()V

    .line 49
    .line 50
    .line 51
    :cond_3
    iget-object p1, p0, Lkd/d;->H:[B

    .line 52
    .line 53
    iget p2, p0, Lkd/d;->L:I

    .line 54
    .line 55
    add-int/lit8 p3, p2, 0x1

    .line 56
    .line 57
    iput p3, p0, Lkd/d;->L:I

    .line 58
    .line 59
    aput-byte v4, p1, p2

    .line 60
    .line 61
    return-void
.end method
