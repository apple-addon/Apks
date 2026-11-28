.class public Lantlr/MismatchedTokenException;
.super Lantlr/RecognitionException;
.source "SourceFile"


# static fields
.field public static final NOT_RANGE:I = 0x4

.field public static final NOT_SET:I = 0x6

.field public static final NOT_TOKEN:I = 0x2

.field public static final RANGE:I = 0x3

.field public static final SET:I = 0x5

.field public static final TOKEN:I = 0x1


# instance fields
.field public expecting:I

.field public mismatchType:I

.field public node:Lantlr/collections/AST;

.field public set:Lantlr/collections/impl/BitSet;

.field public token:Lantlr/Token;

.field tokenNames:[Ljava/lang/String;

.field tokenText:Ljava/lang/String;

.field public upper:I


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    const-string v0, "<AST>"

    const/4 v1, -0x1

    const-string v2, "Mismatched Token: expecting any AST node"

    invoke-direct {p0, v2, v0, v1, v1}, Lantlr/RecognitionException;-><init>(Ljava/lang/String;Ljava/lang/String;II)V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lantlr/MismatchedTokenException;->tokenText:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>([Ljava/lang/String;Lantlr/Token;IIZLjava/lang/String;)V
    .locals 3

    .line 28
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    move-result v0

    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    move-result v1

    const-string v2, "Mismatched Token"

    invoke-direct {p0, v2, p6, v0, v1}, Lantlr/RecognitionException;-><init>(Ljava/lang/String;Ljava/lang/String;II)V

    const/4 p6, 0x0

    .line 29
    iput-object p6, p0, Lantlr/MismatchedTokenException;->tokenText:Ljava/lang/String;

    .line 30
    iput-object p1, p0, Lantlr/MismatchedTokenException;->tokenNames:[Ljava/lang/String;

    .line 31
    iput-object p2, p0, Lantlr/MismatchedTokenException;->token:Lantlr/Token;

    .line 32
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lantlr/MismatchedTokenException;->tokenText:Ljava/lang/String;

    if-eqz p5, :cond_0

    const/4 p1, 0x4

    goto :goto_0

    :cond_0
    const/4 p1, 0x3

    .line 33
    :goto_0
    iput p1, p0, Lantlr/MismatchedTokenException;->mismatchType:I

    .line 34
    iput p3, p0, Lantlr/MismatchedTokenException;->expecting:I

    .line 35
    iput p4, p0, Lantlr/MismatchedTokenException;->upper:I

    return-void
.end method

.method public constructor <init>([Ljava/lang/String;Lantlr/Token;IZLjava/lang/String;)V
    .locals 3

    .line 36
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    move-result v0

    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    move-result v1

    const-string v2, "Mismatched Token"

    invoke-direct {p0, v2, p5, v0, v1}, Lantlr/RecognitionException;-><init>(Ljava/lang/String;Ljava/lang/String;II)V

    const/4 p5, 0x0

    .line 37
    iput-object p5, p0, Lantlr/MismatchedTokenException;->tokenText:Ljava/lang/String;

    .line 38
    iput-object p1, p0, Lantlr/MismatchedTokenException;->tokenNames:[Ljava/lang/String;

    .line 39
    iput-object p2, p0, Lantlr/MismatchedTokenException;->token:Lantlr/Token;

    .line 40
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lantlr/MismatchedTokenException;->tokenText:Ljava/lang/String;

    if-eqz p4, :cond_0

    const/4 p1, 0x2

    goto :goto_0

    :cond_0
    const/4 p1, 0x1

    .line 41
    :goto_0
    iput p1, p0, Lantlr/MismatchedTokenException;->mismatchType:I

    .line 42
    iput p3, p0, Lantlr/MismatchedTokenException;->expecting:I

    return-void
.end method

.method public constructor <init>([Ljava/lang/String;Lantlr/Token;Lantlr/collections/impl/BitSet;ZLjava/lang/String;)V
    .locals 3

    .line 43
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    move-result v0

    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    move-result v1

    const-string v2, "Mismatched Token"

    invoke-direct {p0, v2, p5, v0, v1}, Lantlr/RecognitionException;-><init>(Ljava/lang/String;Ljava/lang/String;II)V

    const/4 p5, 0x0

    .line 44
    iput-object p5, p0, Lantlr/MismatchedTokenException;->tokenText:Ljava/lang/String;

    .line 45
    iput-object p1, p0, Lantlr/MismatchedTokenException;->tokenNames:[Ljava/lang/String;

    .line 46
    iput-object p2, p0, Lantlr/MismatchedTokenException;->token:Lantlr/Token;

    .line 47
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lantlr/MismatchedTokenException;->tokenText:Ljava/lang/String;

    if-eqz p4, :cond_0

    const/4 p1, 0x6

    goto :goto_0

    :cond_0
    const/4 p1, 0x5

    .line 48
    :goto_0
    iput p1, p0, Lantlr/MismatchedTokenException;->mismatchType:I

    .line 49
    iput-object p3, p0, Lantlr/MismatchedTokenException;->set:Lantlr/collections/impl/BitSet;

    return-void
.end method

.method public constructor <init>([Ljava/lang/String;Lantlr/collections/AST;IIZ)V
    .locals 4

    const/4 v0, -0x1

    if-nez p2, :cond_0

    const/4 v1, -0x1

    goto :goto_0

    .line 3
    :cond_0
    invoke-interface {p2}, Lantlr/collections/AST;->getLine()I

    move-result v1

    :goto_0
    if-nez p2, :cond_1

    goto :goto_1

    :cond_1
    invoke-interface {p2}, Lantlr/collections/AST;->getColumn()I

    move-result v0

    :goto_1
    const-string v2, "Mismatched Token"

    const-string v3, "<AST>"

    invoke-direct {p0, v2, v3, v1, v0}, Lantlr/RecognitionException;-><init>(Ljava/lang/String;Ljava/lang/String;II)V

    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Lantlr/MismatchedTokenException;->tokenText:Ljava/lang/String;

    .line 5
    iput-object p1, p0, Lantlr/MismatchedTokenException;->tokenNames:[Ljava/lang/String;

    .line 6
    iput-object p2, p0, Lantlr/MismatchedTokenException;->node:Lantlr/collections/AST;

    if-nez p2, :cond_2

    .line 7
    const-string p1, "<empty tree>"

    iput-object p1, p0, Lantlr/MismatchedTokenException;->tokenText:Ljava/lang/String;

    goto :goto_2

    .line 8
    :cond_2
    invoke-interface {p2}, Lantlr/collections/AST;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lantlr/MismatchedTokenException;->tokenText:Ljava/lang/String;

    :goto_2
    if-eqz p5, :cond_3

    const/4 p1, 0x4

    goto :goto_3

    :cond_3
    const/4 p1, 0x3

    .line 9
    :goto_3
    iput p1, p0, Lantlr/MismatchedTokenException;->mismatchType:I

    .line 10
    iput p3, p0, Lantlr/MismatchedTokenException;->expecting:I

    .line 11
    iput p4, p0, Lantlr/MismatchedTokenException;->upper:I

    return-void
.end method

.method public constructor <init>([Ljava/lang/String;Lantlr/collections/AST;IZ)V
    .locals 4

    const/4 v0, -0x1

    if-nez p2, :cond_0

    const/4 v1, -0x1

    goto :goto_0

    .line 12
    :cond_0
    invoke-interface {p2}, Lantlr/collections/AST;->getLine()I

    move-result v1

    :goto_0
    if-nez p2, :cond_1

    goto :goto_1

    :cond_1
    invoke-interface {p2}, Lantlr/collections/AST;->getColumn()I

    move-result v0

    :goto_1
    const-string v2, "Mismatched Token"

    const-string v3, "<AST>"

    invoke-direct {p0, v2, v3, v1, v0}, Lantlr/RecognitionException;-><init>(Ljava/lang/String;Ljava/lang/String;II)V

    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lantlr/MismatchedTokenException;->tokenText:Ljava/lang/String;

    .line 14
    iput-object p1, p0, Lantlr/MismatchedTokenException;->tokenNames:[Ljava/lang/String;

    .line 15
    iput-object p2, p0, Lantlr/MismatchedTokenException;->node:Lantlr/collections/AST;

    if-nez p2, :cond_2

    .line 16
    const-string p1, "<empty tree>"

    iput-object p1, p0, Lantlr/MismatchedTokenException;->tokenText:Ljava/lang/String;

    goto :goto_2

    .line 17
    :cond_2
    invoke-interface {p2}, Lantlr/collections/AST;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lantlr/MismatchedTokenException;->tokenText:Ljava/lang/String;

    :goto_2
    if-eqz p4, :cond_3

    const/4 p1, 0x2

    goto :goto_3

    :cond_3
    const/4 p1, 0x1

    .line 18
    :goto_3
    iput p1, p0, Lantlr/MismatchedTokenException;->mismatchType:I

    .line 19
    iput p3, p0, Lantlr/MismatchedTokenException;->expecting:I

    return-void
.end method

.method public constructor <init>([Ljava/lang/String;Lantlr/collections/AST;Lantlr/collections/impl/BitSet;Z)V
    .locals 4

    const/4 v0, -0x1

    if-nez p2, :cond_0

    const/4 v1, -0x1

    goto :goto_0

    .line 20
    :cond_0
    invoke-interface {p2}, Lantlr/collections/AST;->getLine()I

    move-result v1

    :goto_0
    if-nez p2, :cond_1

    goto :goto_1

    :cond_1
    invoke-interface {p2}, Lantlr/collections/AST;->getColumn()I

    move-result v0

    :goto_1
    const-string v2, "Mismatched Token"

    const-string v3, "<AST>"

    invoke-direct {p0, v2, v3, v1, v0}, Lantlr/RecognitionException;-><init>(Ljava/lang/String;Ljava/lang/String;II)V

    const/4 v0, 0x0

    .line 21
    iput-object v0, p0, Lantlr/MismatchedTokenException;->tokenText:Ljava/lang/String;

    .line 22
    iput-object p1, p0, Lantlr/MismatchedTokenException;->tokenNames:[Ljava/lang/String;

    .line 23
    iput-object p2, p0, Lantlr/MismatchedTokenException;->node:Lantlr/collections/AST;

    if-nez p2, :cond_2

    .line 24
    const-string p1, "<empty tree>"

    iput-object p1, p0, Lantlr/MismatchedTokenException;->tokenText:Ljava/lang/String;

    goto :goto_2

    .line 25
    :cond_2
    invoke-interface {p2}, Lantlr/collections/AST;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lantlr/MismatchedTokenException;->tokenText:Ljava/lang/String;

    :goto_2
    if-eqz p4, :cond_3

    const/4 p1, 0x6

    goto :goto_3

    :cond_3
    const/4 p1, 0x5

    .line 26
    :goto_3
    iput p1, p0, Lantlr/MismatchedTokenException;->mismatchType:I

    .line 27
    iput-object p3, p0, Lantlr/MismatchedTokenException;->set:Lantlr/collections/impl/BitSet;

    return-void
.end method

.method private tokenName(I)Ljava/lang/String;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, "<Set of tokens>"

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    if-ltz p1, :cond_2

    .line 7
    .line 8
    iget-object v0, p0, Lantlr/MismatchedTokenException;->tokenNames:[Ljava/lang/String;

    .line 9
    .line 10
    array-length v1, v0

    .line 11
    if-lt p1, v1, :cond_1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    aget-object p1, v0, p1

    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_2
    :goto_0
    new-instance v0, Ljava/lang/StringBuffer;

    .line 18
    .line 19
    const-string v1, "<"

    .line 20
    .line 21
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 29
    .line 30
    .line 31
    const-string p1, ">"

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1
.end method


# virtual methods
.method public getMessage()Ljava/lang/String;
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lantlr/MismatchedTokenException;->mismatchType:I

    .line 7
    .line 8
    const-string v2, ".."

    .line 9
    .line 10
    const-string v3, "expecting "

    .line 11
    .line 12
    const-string v4, ", found \'"

    .line 13
    .line 14
    const-string v5, "\'"

    .line 15
    .line 16
    packed-switch v1, :pswitch_data_0

    .line 17
    .line 18
    .line 19
    invoke-super {p0}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 24
    .line 25
    .line 26
    goto/16 :goto_2

    .line 27
    .line 28
    :pswitch_0
    new-instance v1, Ljava/lang/StringBuffer;

    .line 29
    .line 30
    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget v2, p0, Lantlr/MismatchedTokenException;->mismatchType:I

    .line 34
    .line 35
    const/4 v3, 0x6

    .line 36
    if-ne v2, v3, :cond_0

    .line 37
    .line 38
    const-string v2, "NOT "

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const-string v2, ""

    .line 42
    .line 43
    :goto_0
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 44
    .line 45
    .line 46
    const-string v2, "one of ("

    .line 47
    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Lantlr/MismatchedTokenException;->set:Lantlr/collections/impl/BitSet;

    .line 59
    .line 60
    invoke-virtual {v1}, Lantlr/collections/impl/BitSet;->toArray()[I

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    const/4 v2, 0x0

    .line 65
    :goto_1
    array-length v3, v1

    .line 66
    if-lt v2, v3, :cond_1

    .line 67
    .line 68
    new-instance v1, Ljava/lang/StringBuffer;

    .line 69
    .line 70
    const-string v2, "), found \'"

    .line 71
    .line 72
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    iget-object v2, p0, Lantlr/MismatchedTokenException;->tokenText:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 88
    .line 89
    .line 90
    goto/16 :goto_2

    .line 91
    .line 92
    :cond_1
    const-string v3, " "

    .line 93
    .line 94
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 95
    .line 96
    .line 97
    aget v3, v1, v2

    .line 98
    .line 99
    invoke-direct {p0, v3}, Lantlr/MismatchedTokenException;->tokenName(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 104
    .line 105
    .line 106
    add-int/lit8 v2, v2, 0x1

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :pswitch_1
    new-instance v1, Ljava/lang/StringBuffer;

    .line 110
    .line 111
    const-string v3, "expecting token NOT in range: "

    .line 112
    .line 113
    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    iget v3, p0, Lantlr/MismatchedTokenException;->expecting:I

    .line 117
    .line 118
    invoke-direct {p0, v3}, Lantlr/MismatchedTokenException;->tokenName(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 126
    .line 127
    .line 128
    iget v2, p0, Lantlr/MismatchedTokenException;->upper:I

    .line 129
    .line 130
    invoke-direct {p0, v2}, Lantlr/MismatchedTokenException;->tokenName(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 138
    .line 139
    .line 140
    iget-object v2, p0, Lantlr/MismatchedTokenException;->tokenText:Ljava/lang/String;

    .line 141
    .line 142
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v1, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 153
    .line 154
    .line 155
    goto :goto_2

    .line 156
    :pswitch_2
    new-instance v1, Ljava/lang/StringBuffer;

    .line 157
    .line 158
    const-string v3, "expecting token in range: "

    .line 159
    .line 160
    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    iget v3, p0, Lantlr/MismatchedTokenException;->expecting:I

    .line 164
    .line 165
    invoke-direct {p0, v3}, Lantlr/MismatchedTokenException;->tokenName(I)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 173
    .line 174
    .line 175
    iget v2, p0, Lantlr/MismatchedTokenException;->upper:I

    .line 176
    .line 177
    invoke-direct {p0, v2}, Lantlr/MismatchedTokenException;->tokenName(I)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 185
    .line 186
    .line 187
    iget-object v2, p0, Lantlr/MismatchedTokenException;->tokenText:Ljava/lang/String;

    .line 188
    .line 189
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v1, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 200
    .line 201
    .line 202
    goto :goto_2

    .line 203
    :pswitch_3
    new-instance v1, Ljava/lang/StringBuffer;

    .line 204
    .line 205
    const-string v2, "expecting anything but "

    .line 206
    .line 207
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    iget v2, p0, Lantlr/MismatchedTokenException;->expecting:I

    .line 211
    .line 212
    invoke-direct {p0, v2}, Lantlr/MismatchedTokenException;->tokenName(I)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 217
    .line 218
    .line 219
    const-string v2, "; got it anyway"

    .line 220
    .line 221
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 229
    .line 230
    .line 231
    goto :goto_2

    .line 232
    :pswitch_4
    new-instance v1, Ljava/lang/StringBuffer;

    .line 233
    .line 234
    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    iget v2, p0, Lantlr/MismatchedTokenException;->expecting:I

    .line 238
    .line 239
    invoke-direct {p0, v2}, Lantlr/MismatchedTokenException;->tokenName(I)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 244
    .line 245
    .line 246
    invoke-virtual {v1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 247
    .line 248
    .line 249
    iget-object v2, p0, Lantlr/MismatchedTokenException;->tokenText:Ljava/lang/String;

    .line 250
    .line 251
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 252
    .line 253
    .line 254
    invoke-virtual {v1, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 255
    .line 256
    .line 257
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 262
    .line 263
    .line 264
    :goto_2
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    return-object v0

    .line 269
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
