.class final Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;
.super Lcom/sun/jersey/core/header/reader/HttpHeaderReader;
.source "SourceFile"


# instance fields
.field private event:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

.field private header:Ljava/lang/String;

.field private index:I

.field private length:I

.field private processComments:Z

.field private value:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    .line 6
    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;-><init>(Ljava/lang/String;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;-><init>()V

    if-nez p1, :cond_0

    .line 2
    const-string p1, ""

    :cond_0
    iput-object p1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->header:Ljava/lang/String;

    .line 3
    iput-boolean p2, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->processComments:Z

    const/4 p2, 0x0

    .line 4
    iput p2, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    iput p1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->length:I

    return-void
.end method

.method private getNextCharacter(Z)C
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->skipWhiteSpace()Z

    .line 4
    .line 5
    .line 6
    :cond_0
    iget p1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 7
    .line 8
    iget v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->length:I

    .line 9
    .line 10
    if-ge p1, v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->header:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/lang/String;->charAt(I)C

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1

    .line 19
    :cond_1
    new-instance p1, Ljava/text/ParseException;

    .line 20
    .line 21
    const-string v0, "End of header"

    .line 22
    .line 23
    iget v1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 24
    .line 25
    invoke-direct {p1, v0, v1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    throw p1
.end method

.method private process(C)Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x7f

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-le p1, v0, :cond_0

    .line 5
    .line 6
    iget p1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 7
    .line 8
    add-int/2addr p1, v1

    .line 9
    iput p1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 10
    .line 11
    sget-object p1, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;->Control:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    sget-object v0, Lcom/sun/jersey/core/header/GrammarUtil;->TYPE_TABLE:[I

    .line 15
    .line 16
    aget v0, v0, p1

    .line 17
    .line 18
    if-eqz v0, :cond_6

    .line 19
    .line 20
    if-eq v0, v1, :cond_5

    .line 21
    .line 22
    const/4 v2, 0x2

    .line 23
    if-eq v0, v2, :cond_3

    .line 24
    .line 25
    const/4 v2, 0x3

    .line 26
    if-eq v0, v2, :cond_2

    .line 27
    .line 28
    const/4 v2, 0x4

    .line 29
    if-ne v0, v2, :cond_1

    .line 30
    .line 31
    iget v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 32
    .line 33
    add-int/2addr v0, v1

    .line 34
    iput v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 35
    .line 36
    invoke-static {p1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->value:Ljava/lang/String;

    .line 41
    .line 42
    sget-object p1, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;->Control:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 43
    .line 44
    return-object p1

    .line 45
    :cond_1
    new-instance p1, Ljava/text/ParseException;

    .line 46
    .line 47
    const-string v0, "White space not allowed"

    .line 48
    .line 49
    iget v1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 50
    .line 51
    invoke-direct {p1, v0, v1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 52
    .line 53
    .line 54
    throw p1

    .line 55
    :cond_2
    iget v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 56
    .line 57
    add-int/2addr v0, v1

    .line 58
    iput v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 59
    .line 60
    invoke-static {p1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iput-object p1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->value:Ljava/lang/String;

    .line 65
    .line 66
    sget-object p1, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;->Separator:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 67
    .line 68
    return-object p1

    .line 69
    :cond_3
    iget-boolean p1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->processComments:Z

    .line 70
    .line 71
    if-eqz p1, :cond_4

    .line 72
    .line 73
    invoke-direct {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->processComment()V

    .line 74
    .line 75
    .line 76
    sget-object p1, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;->Comment:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 77
    .line 78
    return-object p1

    .line 79
    :cond_4
    new-instance p1, Ljava/text/ParseException;

    .line 80
    .line 81
    const-string v0, "Comments are not allowed"

    .line 82
    .line 83
    iget v1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 84
    .line 85
    invoke-direct {p1, v0, v1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 86
    .line 87
    .line 88
    throw p1

    .line 89
    :cond_5
    invoke-direct {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->processQuotedString()V

    .line 90
    .line 91
    .line 92
    sget-object p1, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;->QuotedString:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 93
    .line 94
    return-object p1

    .line 95
    :cond_6
    iget p1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 96
    .line 97
    add-int/lit8 v0, p1, 0x1

    .line 98
    .line 99
    :goto_0
    iput v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 100
    .line 101
    iget v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 102
    .line 103
    iget v2, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->length:I

    .line 104
    .line 105
    if-ge v0, v2, :cond_8

    .line 106
    .line 107
    iget-object v2, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->header:Ljava/lang/String;

    .line 108
    .line 109
    invoke-virtual {v2, v0}, Ljava/lang/String;->charAt(I)C

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    invoke-static {v0}, Lcom/sun/jersey/core/header/GrammarUtil;->isToken(C)Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-nez v0, :cond_7

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_7
    iget v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 121
    .line 122
    add-int/2addr v0, v1

    .line 123
    goto :goto_0

    .line 124
    :cond_8
    :goto_1
    iget-object v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->header:Ljava/lang/String;

    .line 125
    .line 126
    iget v1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 127
    .line 128
    invoke-virtual {v0, p1, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    iput-object p1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->value:Ljava/lang/String;

    .line 133
    .line 134
    sget-object p1, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;->Token:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 135
    .line 136
    return-object p1
.end method

.method private processComment()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iput v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    :goto_0
    if-lez v3, :cond_4

    .line 10
    .line 11
    iget v4, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 12
    .line 13
    iget v5, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->length:I

    .line 14
    .line 15
    if-ge v4, v5, :cond_4

    .line 16
    .line 17
    iget-object v5, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->header:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v5, v4}, Ljava/lang/String;->charAt(I)C

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    const/16 v5, 0x5c

    .line 24
    .line 25
    if-ne v4, v5, :cond_0

    .line 26
    .line 27
    iget v2, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 28
    .line 29
    add-int/2addr v2, v1

    .line 30
    iput v2, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 31
    .line 32
    :goto_1
    const/4 v2, 0x1

    .line 33
    goto :goto_2

    .line 34
    :cond_0
    const/16 v5, 0xd

    .line 35
    .line 36
    if-ne v4, v5, :cond_1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/16 v5, 0x28

    .line 40
    .line 41
    if-ne v4, v5, :cond_2

    .line 42
    .line 43
    add-int/lit8 v3, v3, 0x1

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/16 v5, 0x29

    .line 47
    .line 48
    if-ne v4, v5, :cond_3

    .line 49
    .line 50
    add-int/lit8 v3, v3, -0x1

    .line 51
    .line 52
    :cond_3
    :goto_2
    iget v4, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 53
    .line 54
    add-int/2addr v4, v1

    .line 55
    iput v4, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_4
    if-nez v3, :cond_6

    .line 59
    .line 60
    if-eqz v2, :cond_5

    .line 61
    .line 62
    iget-object v2, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->header:Ljava/lang/String;

    .line 63
    .line 64
    iget v3, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 65
    .line 66
    sub-int/2addr v3, v1

    .line 67
    invoke-static {v2, v0, v3}, Lcom/sun/jersey/core/header/GrammarUtil;->filterToken(Ljava/lang/String;II)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    goto :goto_3

    .line 72
    :cond_5
    iget-object v2, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->header:Ljava/lang/String;

    .line 73
    .line 74
    iget v3, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 75
    .line 76
    sub-int/2addr v3, v1

    .line 77
    invoke-virtual {v2, v0, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    :goto_3
    iput-object v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->value:Ljava/lang/String;

    .line 82
    .line 83
    return-void

    .line 84
    :cond_6
    new-instance v0, Ljava/text/ParseException;

    .line 85
    .line 86
    const-string v1, "Unbalanced comments"

    .line 87
    .line 88
    iget v2, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 89
    .line 90
    invoke-direct {v0, v1, v2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 91
    .line 92
    .line 93
    throw v0
.end method

.method private processQuotedString()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iput v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    iget v3, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 9
    .line 10
    iget v4, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->length:I

    .line 11
    .line 12
    if-ge v3, v4, :cond_4

    .line 13
    .line 14
    iget-object v4, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->header:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v4, v3}, Ljava/lang/String;->charAt(I)C

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    const/16 v4, 0x5c

    .line 21
    .line 22
    if-ne v3, v4, :cond_0

    .line 23
    .line 24
    iget v2, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 25
    .line 26
    add-int/2addr v2, v1

    .line 27
    iput v2, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 28
    .line 29
    :goto_1
    const/4 v2, 0x1

    .line 30
    goto :goto_3

    .line 31
    :cond_0
    const/16 v4, 0xd

    .line 32
    .line 33
    if-ne v3, v4, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/16 v4, 0x22

    .line 37
    .line 38
    if-ne v3, v4, :cond_3

    .line 39
    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    iget-object v2, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->header:Ljava/lang/String;

    .line 43
    .line 44
    iget v3, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 45
    .line 46
    invoke-static {v2, v0, v3}, Lcom/sun/jersey/core/header/GrammarUtil;->filterToken(Ljava/lang/String;II)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    iget-object v2, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->header:Ljava/lang/String;

    .line 52
    .line 53
    iget v3, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 54
    .line 55
    invoke-virtual {v2, v0, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    :goto_2
    iput-object v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->value:Ljava/lang/String;

    .line 60
    .line 61
    iget v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 62
    .line 63
    add-int/2addr v0, v1

    .line 64
    iput v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 65
    .line 66
    return-void

    .line 67
    :cond_3
    :goto_3
    iget v3, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 68
    .line 69
    add-int/2addr v3, v1

    .line 70
    iput v3, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_4
    new-instance v0, Ljava/text/ParseException;

    .line 74
    .line 75
    const-string v1, "Unbalanced quoted string"

    .line 76
    .line 77
    iget v2, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 78
    .line 79
    invoke-direct {v0, v1, v2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 80
    .line 81
    .line 82
    throw v0
.end method

.method private skipWhiteSpace()Z
    .locals 2

    .line 1
    :goto_0
    iget v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 2
    .line 3
    iget v1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->length:I

    .line 4
    .line 5
    if-ge v0, v1, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->header:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Ljava/lang/String;->charAt(I)C

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {v0}, Lcom/sun/jersey/core/header/GrammarUtil;->isWhiteSpace(C)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x1

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    return v1

    .line 21
    :cond_0
    iget v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 22
    .line 23
    add-int/2addr v0, v1

    .line 24
    iput v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v0, 0x0

    .line 28
    return v0
.end method


# virtual methods
.method public getEvent()Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->event:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 2
    .line 3
    return-object v0
.end method

.method public getEventValue()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->value:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 2
    .line 3
    return v0
.end method

.method public getRemainder()Ljava/lang/String;
    .locals 2

    .line 1
    iget v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 2
    .line 3
    iget v1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->length:I

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->header:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    return-object v0
.end method

.method public hasNext()Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->skipWhiteSpace()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public hasNextSeparator(CZ)Z
    .locals 3

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->skipWhiteSpace()Z

    .line 4
    .line 5
    .line 6
    :cond_0
    iget p2, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 7
    .line 8
    iget v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->length:I

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-lt p2, v0, :cond_1

    .line 12
    .line 13
    return v1

    .line 14
    :cond_1
    iget-object v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->header:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v0, p2}, Ljava/lang/String;->charAt(I)C

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    sget-object v0, Lcom/sun/jersey/core/header/GrammarUtil;->TYPE_TABLE:[I

    .line 21
    .line 22
    aget v0, v0, p2

    .line 23
    .line 24
    const/4 v2, 0x3

    .line 25
    if-ne v0, v2, :cond_2

    .line 26
    .line 27
    if-ne p2, p1, :cond_2

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    :cond_2
    return v1
.end method

.method public next()Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->getNextCharacter(Z)C

    move-result v0

    invoke-direct {p0, v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->process(C)Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    move-result-object v0

    iput-object v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->event:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    return-object v0
.end method

.method public next(Z)Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->getNextCharacter(Z)C

    move-result p1

    invoke-direct {p0, p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->process(C)Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    move-result-object p1

    iput-object p1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->event:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    return-object p1
.end method

.method public nextSeparatedString(CC)Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextSeparator(C)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 5
    .line 6
    :goto_0
    iget v1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 7
    .line 8
    iget v2, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->length:I

    .line 9
    .line 10
    if-ge v1, v2, :cond_1

    .line 11
    .line 12
    iget-object v2, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->header:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v2, v1}, Ljava/lang/String;->charAt(I)C

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-ne v1, p2, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    iget v1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 22
    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 24
    .line 25
    iput v1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    :goto_1
    iget v1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 29
    .line 30
    const-string v2, "\'"

    .line 31
    .line 32
    if-eq v0, v1, :cond_3

    .line 33
    .line 34
    iget p1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->length:I

    .line 35
    .line 36
    if-eq v1, p1, :cond_2

    .line 37
    .line 38
    sget-object p1, Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;->Token:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 39
    .line 40
    iput-object p1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->event:Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 41
    .line 42
    iget-object p1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->header:Ljava/lang/String;

    .line 43
    .line 44
    add-int/lit8 p2, v1, 0x1

    .line 45
    .line 46
    iput p2, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 47
    .line 48
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iput-object p1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->value:Ljava/lang/String;

    .line 53
    .line 54
    return-object p1

    .line 55
    :cond_2
    new-instance p1, Ljava/text/ParseException;

    .line 56
    .line 57
    new-instance v0, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 60
    .line 61
    .line 62
    const-string v1, "No end separator \'"

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    iget v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 78
    .line 79
    invoke-direct {p1, p2, v0}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 80
    .line 81
    .line 82
    throw p1

    .line 83
    :cond_3
    new-instance v0, Ljava/text/ParseException;

    .line 84
    .line 85
    new-instance v1, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 88
    .line 89
    .line 90
    const-string v3, "No characters between the separators \'"

    .line 91
    .line 92
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string p1, "\' and \'"

    .line 99
    .line 100
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    iget p2, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderReaderImpl;->index:I

    .line 114
    .line 115
    invoke-direct {v0, p1, p2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 116
    .line 117
    .line 118
    throw v0
.end method
