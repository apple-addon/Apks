.class public Lantlr/MismatchedCharException;
.super Lantlr/RecognitionException;
.source "SourceFile"


# static fields
.field public static final CHAR:I = 0x1

.field public static final NOT_CHAR:I = 0x2

.field public static final NOT_RANGE:I = 0x4

.field public static final NOT_SET:I = 0x6

.field public static final RANGE:I = 0x3

.field public static final SET:I = 0x5


# instance fields
.field public expecting:I

.field public foundChar:I

.field public mismatchType:I

.field public scanner:Lantlr/CharScanner;

.field public set:Lantlr/collections/impl/BitSet;

.field public upper:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const-string v0, "Mismatched char"

    invoke-direct {p0, v0}, Lantlr/RecognitionException;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(CCCZLantlr/CharScanner;)V
    .locals 4

    .line 2
    invoke-virtual {p5}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p5}, Lantlr/CharScanner;->getLine()I

    move-result v1

    invoke-virtual {p5}, Lantlr/CharScanner;->getColumn()I

    move-result v2

    const-string v3, "Mismatched char"

    invoke-direct {p0, v3, v0, v1, v2}, Lantlr/RecognitionException;-><init>(Ljava/lang/String;Ljava/lang/String;II)V

    if-eqz p4, :cond_0

    const/4 p4, 0x4

    goto :goto_0

    :cond_0
    const/4 p4, 0x3

    .line 3
    :goto_0
    iput p4, p0, Lantlr/MismatchedCharException;->mismatchType:I

    .line 4
    iput p1, p0, Lantlr/MismatchedCharException;->foundChar:I

    .line 5
    iput p2, p0, Lantlr/MismatchedCharException;->expecting:I

    .line 6
    iput p3, p0, Lantlr/MismatchedCharException;->upper:I

    .line 7
    iput-object p5, p0, Lantlr/MismatchedCharException;->scanner:Lantlr/CharScanner;

    return-void
.end method

.method public constructor <init>(CCZLantlr/CharScanner;)V
    .locals 4

    .line 8
    invoke-virtual {p4}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p4}, Lantlr/CharScanner;->getLine()I

    move-result v1

    invoke-virtual {p4}, Lantlr/CharScanner;->getColumn()I

    move-result v2

    const-string v3, "Mismatched char"

    invoke-direct {p0, v3, v0, v1, v2}, Lantlr/RecognitionException;-><init>(Ljava/lang/String;Ljava/lang/String;II)V

    if-eqz p3, :cond_0

    const/4 p3, 0x2

    goto :goto_0

    :cond_0
    const/4 p3, 0x1

    .line 9
    :goto_0
    iput p3, p0, Lantlr/MismatchedCharException;->mismatchType:I

    .line 10
    iput p1, p0, Lantlr/MismatchedCharException;->foundChar:I

    .line 11
    iput p2, p0, Lantlr/MismatchedCharException;->expecting:I

    .line 12
    iput-object p4, p0, Lantlr/MismatchedCharException;->scanner:Lantlr/CharScanner;

    return-void
.end method

.method public constructor <init>(CLantlr/collections/impl/BitSet;ZLantlr/CharScanner;)V
    .locals 4

    .line 13
    invoke-virtual {p4}, Lantlr/CharScanner;->getFilename()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p4}, Lantlr/CharScanner;->getLine()I

    move-result v1

    invoke-virtual {p4}, Lantlr/CharScanner;->getColumn()I

    move-result v2

    const-string v3, "Mismatched char"

    invoke-direct {p0, v3, v0, v1, v2}, Lantlr/RecognitionException;-><init>(Ljava/lang/String;Ljava/lang/String;II)V

    if-eqz p3, :cond_0

    const/4 p3, 0x6

    goto :goto_0

    :cond_0
    const/4 p3, 0x5

    .line 14
    :goto_0
    iput p3, p0, Lantlr/MismatchedCharException;->mismatchType:I

    .line 15
    iput p1, p0, Lantlr/MismatchedCharException;->foundChar:I

    .line 16
    iput-object p2, p0, Lantlr/MismatchedCharException;->set:Lantlr/collections/impl/BitSet;

    .line 17
    iput-object p4, p0, Lantlr/MismatchedCharException;->scanner:Lantlr/CharScanner;

    return-void
.end method

.method private appendCharName(Ljava/lang/StringBuffer;I)V
    .locals 1

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    if-eq p2, v0, :cond_3

    .line 4
    .line 5
    const/16 v0, 0xa

    .line 6
    .line 7
    if-eq p2, v0, :cond_2

    .line 8
    .line 9
    const/16 v0, 0xd

    .line 10
    .line 11
    if-eq p2, v0, :cond_1

    .line 12
    .line 13
    const v0, 0xffff

    .line 14
    .line 15
    .line 16
    if-eq p2, v0, :cond_0

    .line 17
    .line 18
    const/16 v0, 0x27

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 21
    .line 22
    .line 23
    int-to-char p2, p2

    .line 24
    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const-string p2, "\'<EOF>\'"

    .line 32
    .line 33
    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const-string p2, "\'\\r\'"

    .line 38
    .line 39
    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    const-string p2, "\'\\n\'"

    .line 44
    .line 45
    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    const-string p2, "\'\\t\'"

    .line 50
    .line 51
    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 52
    .line 53
    .line 54
    :goto_0
    return-void
.end method


# virtual methods
.method public getMessage()Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lantlr/MismatchedCharException;->mismatchType:I

    .line 7
    .line 8
    const-string v2, ", found "

    .line 9
    .line 10
    const-string v3, "NOT "

    .line 11
    .line 12
    const-string v4, "expecting "

    .line 13
    .line 14
    packed-switch v1, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    invoke-super {p0}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 22
    .line 23
    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :pswitch_0
    new-instance v1, Ljava/lang/StringBuffer;

    .line 27
    .line 28
    invoke-direct {v1, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget v2, p0, Lantlr/MismatchedCharException;->mismatchType:I

    .line 32
    .line 33
    const/4 v4, 0x6

    .line 34
    if-ne v2, v4, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const-string v3, ""

    .line 38
    .line 39
    :goto_0
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 40
    .line 41
    .line 42
    const-string v2, "one of ("

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 52
    .line 53
    .line 54
    iget-object v1, p0, Lantlr/MismatchedCharException;->set:Lantlr/collections/impl/BitSet;

    .line 55
    .line 56
    invoke-virtual {v1}, Lantlr/collections/impl/BitSet;->toArray()[I

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    const/4 v2, 0x0

    .line 61
    :goto_1
    array-length v3, v1

    .line 62
    if-lt v2, v3, :cond_1

    .line 63
    .line 64
    const-string v1, "), found "

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 67
    .line 68
    .line 69
    iget v1, p0, Lantlr/MismatchedCharException;->foundChar:I

    .line 70
    .line 71
    invoke-direct {p0, v0, v1}, Lantlr/MismatchedCharException;->appendCharName(Ljava/lang/StringBuffer;I)V

    .line 72
    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_1
    aget v3, v1, v2

    .line 76
    .line 77
    invoke-direct {p0, v0, v3}, Lantlr/MismatchedCharException;->appendCharName(Ljava/lang/StringBuffer;I)V

    .line 78
    .line 79
    .line 80
    add-int/lit8 v2, v2, 0x1

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :pswitch_1
    const-string v1, "expecting token "

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 86
    .line 87
    .line 88
    iget v1, p0, Lantlr/MismatchedCharException;->mismatchType:I

    .line 89
    .line 90
    const/4 v4, 0x4

    .line 91
    if-ne v1, v4, :cond_2

    .line 92
    .line 93
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 94
    .line 95
    .line 96
    :cond_2
    const-string v1, "in range: "

    .line 97
    .line 98
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 99
    .line 100
    .line 101
    iget v1, p0, Lantlr/MismatchedCharException;->expecting:I

    .line 102
    .line 103
    invoke-direct {p0, v0, v1}, Lantlr/MismatchedCharException;->appendCharName(Ljava/lang/StringBuffer;I)V

    .line 104
    .line 105
    .line 106
    const-string v1, ".."

    .line 107
    .line 108
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 109
    .line 110
    .line 111
    iget v1, p0, Lantlr/MismatchedCharException;->upper:I

    .line 112
    .line 113
    invoke-direct {p0, v0, v1}, Lantlr/MismatchedCharException;->appendCharName(Ljava/lang/StringBuffer;I)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 117
    .line 118
    .line 119
    iget v1, p0, Lantlr/MismatchedCharException;->foundChar:I

    .line 120
    .line 121
    invoke-direct {p0, v0, v1}, Lantlr/MismatchedCharException;->appendCharName(Ljava/lang/StringBuffer;I)V

    .line 122
    .line 123
    .line 124
    goto :goto_2

    .line 125
    :pswitch_2
    const-string v1, "expecting anything but \'"

    .line 126
    .line 127
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 128
    .line 129
    .line 130
    iget v1, p0, Lantlr/MismatchedCharException;->expecting:I

    .line 131
    .line 132
    invoke-direct {p0, v0, v1}, Lantlr/MismatchedCharException;->appendCharName(Ljava/lang/StringBuffer;I)V

    .line 133
    .line 134
    .line 135
    const-string v1, "\'; got it anyway"

    .line 136
    .line 137
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 138
    .line 139
    .line 140
    goto :goto_2

    .line 141
    :pswitch_3
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 142
    .line 143
    .line 144
    iget v1, p0, Lantlr/MismatchedCharException;->expecting:I

    .line 145
    .line 146
    invoke-direct {p0, v0, v1}, Lantlr/MismatchedCharException;->appendCharName(Ljava/lang/StringBuffer;I)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 150
    .line 151
    .line 152
    iget v1, p0, Lantlr/MismatchedCharException;->foundChar:I

    .line 153
    .line 154
    invoke-direct {p0, v0, v1}, Lantlr/MismatchedCharException;->appendCharName(Ljava/lang/StringBuffer;I)V

    .line 155
    .line 156
    .line 157
    :goto_2
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    return-object v0

    .line 162
    nop

    .line 163
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
