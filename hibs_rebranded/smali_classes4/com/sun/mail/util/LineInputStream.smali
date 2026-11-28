.class public Lcom/sun/mail/util/LineInputStream;
.super Ljava/io/FilterInputStream;
.source "SourceFile"


# instance fields
.field private lineBuffer:[C


# direct methods
.method public constructor <init>(Ljava/io/InputStream;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ljava/io/FilterInputStream;-><init>(Ljava/io/InputStream;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Lcom/sun/mail/util/LineInputStream;->lineBuffer:[C

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public readLine()Ljava/lang/String;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ljava/io/FilterInputStream;->in:Ljava/io/InputStream;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/sun/mail/util/LineInputStream;->lineBuffer:[C

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    const/16 v1, 0x80

    .line 8
    .line 9
    new-array v1, v1, [C

    .line 10
    .line 11
    iput-object v1, p0, Lcom/sun/mail/util/LineInputStream;->lineBuffer:[C

    .line 12
    .line 13
    :cond_0
    array-length v2, v1

    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    :goto_0
    invoke-virtual {v0}, Ljava/io/InputStream;->read()I

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    const/4 v6, -0x1

    .line 21
    if-ne v5, v6, :cond_1

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    const/16 v7, 0xa

    .line 25
    .line 26
    if-ne v5, v7, :cond_2

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_2
    const/16 v8, 0xd

    .line 30
    .line 31
    if-ne v5, v8, :cond_7

    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/io/InputStream;->read()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-ne v2, v8, :cond_3

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/io/InputStream;->read()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    :cond_3
    if-eq v2, v7, :cond_5

    .line 44
    .line 45
    instance-of v7, v0, Ljava/io/PushbackInputStream;

    .line 46
    .line 47
    if-nez v7, :cond_4

    .line 48
    .line 49
    new-instance v7, Ljava/io/PushbackInputStream;

    .line 50
    .line 51
    invoke-direct {v7, v0}, Ljava/io/PushbackInputStream;-><init>(Ljava/io/InputStream;)V

    .line 52
    .line 53
    .line 54
    iput-object v7, p0, Ljava/io/FilterInputStream;->in:Ljava/io/InputStream;

    .line 55
    .line 56
    move-object v0, v7

    .line 57
    :cond_4
    check-cast v0, Ljava/io/PushbackInputStream;

    .line 58
    .line 59
    invoke-virtual {v0, v2}, Ljava/io/PushbackInputStream;->unread(I)V

    .line 60
    .line 61
    .line 62
    :cond_5
    :goto_1
    if-ne v5, v6, :cond_6

    .line 63
    .line 64
    if-nez v4, :cond_6

    .line 65
    .line 66
    const/4 v0, 0x0

    .line 67
    return-object v0

    .line 68
    :cond_6
    invoke-static {v1, v3, v4}, Ljava/lang/String;->copyValueOf([CII)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    return-object v0

    .line 73
    :cond_7
    add-int/2addr v2, v6

    .line 74
    if-gez v2, :cond_8

    .line 75
    .line 76
    add-int/lit16 v1, v4, 0x80

    .line 77
    .line 78
    new-array v2, v1, [C

    .line 79
    .line 80
    sub-int/2addr v1, v4

    .line 81
    add-int/lit8 v1, v1, -0x1

    .line 82
    .line 83
    iget-object v6, p0, Lcom/sun/mail/util/LineInputStream;->lineBuffer:[C

    .line 84
    .line 85
    invoke-static {v6, v3, v2, v3, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 86
    .line 87
    .line 88
    iput-object v2, p0, Lcom/sun/mail/util/LineInputStream;->lineBuffer:[C

    .line 89
    .line 90
    move-object v9, v2

    .line 91
    move v2, v1

    .line 92
    move-object v1, v9

    .line 93
    :cond_8
    add-int/lit8 v6, v4, 0x1

    .line 94
    .line 95
    int-to-char v5, v5

    .line 96
    aput-char v5, v1, v4

    .line 97
    .line 98
    move v4, v6

    .line 99
    goto :goto_0
.end method
