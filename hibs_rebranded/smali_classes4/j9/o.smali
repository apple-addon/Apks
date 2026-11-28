.class public Lj9/o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:I = 0x100

.field public static final c:I = 0x40000

.field public static final d:I = 0x10


# instance fields
.field public a:Ljava/io/BufferedInputStream;


# direct methods
.method public constructor <init>(Ljava/io/InputStream;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/io/BufferedInputStream;

    .line 5
    .line 6
    const/16 v1, 0x800

    .line 7
    .line 8
    invoke-direct {v0, p1, v1}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lj9/o;->a:Ljava/io/BufferedInputStream;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public a()Lj9/e;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lj9/o;->b(Lj9/e;)Lj9/e;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public b(Lj9/e;)Lj9/e;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    new-instance p1, Lj9/e;

    .line 5
    .line 6
    const/16 v1, 0x80

    .line 7
    .line 8
    new-array v2, v1, [B

    .line 9
    .line 10
    invoke-direct {p1, v2, v0, v1}, Lj9/e;-><init>([BII)V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {p1}, Lj9/e;->a()[B

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x0

    .line 18
    :cond_1
    :goto_0
    const/4 v3, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    :goto_1
    const/4 v5, -0x1

    .line 21
    if-nez v3, :cond_7

    .line 22
    .line 23
    iget-object v4, p0, Lj9/o;->a:Ljava/io/BufferedInputStream;

    .line 24
    .line 25
    invoke-virtual {v4}, Ljava/io/BufferedInputStream;->read()I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-ne v4, v5, :cond_2

    .line 30
    .line 31
    goto :goto_3

    .line 32
    :cond_2
    const/16 v5, 0xa

    .line 33
    .line 34
    if-eq v4, v5, :cond_3

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_3
    if-lez v2, :cond_4

    .line 38
    .line 39
    add-int/lit8 v5, v2, -0x1

    .line 40
    .line 41
    aget-byte v5, v1, v5

    .line 42
    .line 43
    const/16 v6, 0xd

    .line 44
    .line 45
    if-ne v5, v6, :cond_4

    .line 46
    .line 47
    const/4 v3, 0x1

    .line 48
    :cond_4
    :goto_2
    array-length v5, v1

    .line 49
    if-lt v2, v5, :cond_6

    .line 50
    .line 51
    array-length v1, v1

    .line 52
    const/high16 v5, 0x40000

    .line 53
    .line 54
    if-le v1, v5, :cond_5

    .line 55
    .line 56
    const/high16 v1, 0x40000

    .line 57
    .line 58
    :cond_5
    invoke-virtual {p1, v1}, Lj9/e;->e(I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, Lj9/e;->a()[B

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    :cond_6
    add-int/lit8 v5, v2, 0x1

    .line 66
    .line 67
    int-to-byte v6, v4

    .line 68
    aput-byte v6, v1, v2

    .line 69
    .line 70
    move v2, v5

    .line 71
    goto :goto_1

    .line 72
    :cond_7
    :goto_3
    if-eq v4, v5, :cond_10

    .line 73
    .line 74
    const/4 v3, 0x5

    .line 75
    if-lt v2, v3, :cond_f

    .line 76
    .line 77
    add-int/lit8 v3, v2, -0x3

    .line 78
    .line 79
    aget-byte v4, v1, v3

    .line 80
    .line 81
    const/16 v5, 0x7d

    .line 82
    .line 83
    if-eq v4, v5, :cond_8

    .line 84
    .line 85
    goto :goto_7

    .line 86
    :cond_8
    add-int/lit8 v4, v2, -0x4

    .line 87
    .line 88
    :goto_4
    if-gez v4, :cond_9

    .line 89
    .line 90
    goto :goto_5

    .line 91
    :cond_9
    aget-byte v5, v1, v4

    .line 92
    .line 93
    const/16 v6, 0x7b

    .line 94
    .line 95
    if-ne v5, v6, :cond_e

    .line 96
    .line 97
    :goto_5
    if-gez v4, :cond_a

    .line 98
    .line 99
    goto :goto_7

    .line 100
    :cond_a
    add-int/lit8 v4, v4, 0x1

    .line 101
    .line 102
    :try_start_0
    invoke-static {v1, v4, v3}, Lcom/sun/mail/util/ASCIIUtility;->parseInt([BII)I

    .line 103
    .line 104
    .line 105
    move-result v3
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 106
    if-lez v3, :cond_1

    .line 107
    .line 108
    array-length v4, v1

    .line 109
    sub-int/2addr v4, v2

    .line 110
    add-int/lit8 v5, v3, 0x10

    .line 111
    .line 112
    if-le v5, v4, :cond_c

    .line 113
    .line 114
    sub-int/2addr v5, v4

    .line 115
    const/16 v1, 0x100

    .line 116
    .line 117
    if-le v1, v5, :cond_b

    .line 118
    .line 119
    const/16 v5, 0x100

    .line 120
    .line 121
    :cond_b
    invoke-virtual {p1, v5}, Lj9/e;->e(I)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1}, Lj9/e;->a()[B

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    :cond_c
    :goto_6
    if-gtz v3, :cond_d

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_d
    iget-object v4, p0, Lj9/o;->a:Ljava/io/BufferedInputStream;

    .line 132
    .line 133
    invoke-virtual {v4, v1, v2, v3}, Ljava/io/BufferedInputStream;->read([BII)I

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    sub-int/2addr v3, v4

    .line 138
    add-int/2addr v2, v4

    .line 139
    goto :goto_6

    .line 140
    :cond_e
    add-int/lit8 v4, v4, -0x1

    .line 141
    .line 142
    goto :goto_4

    .line 143
    :catch_0
    :cond_f
    :goto_7
    invoke-virtual {p1, v2}, Lj9/e;->f(I)V

    .line 144
    .line 145
    .line 146
    return-object p1

    .line 147
    :cond_10
    new-instance p1, Ljava/io/IOException;

    .line 148
    .line 149
    invoke-direct {p1}, Ljava/io/IOException;-><init>()V

    .line 150
    .line 151
    .line 152
    throw p1
.end method
