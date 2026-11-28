.class Lantlr/ImportVocabTokenManager;
.super Lantlr/SimpleTokenManager;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# instance fields
.field private filename:Ljava/lang/String;

.field protected grammar:Lantlr/Grammar;


# direct methods
.method public constructor <init>(Lantlr/Grammar;Ljava/lang/String;Ljava/lang/String;Lantlr/Tool;)V
    .locals 2

    .line 1
    invoke-direct {p0, p3, p4}, Lantlr/SimpleTokenManager;-><init>(Ljava/lang/String;Lantlr/Tool;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lantlr/ImportVocabTokenManager;->grammar:Lantlr/Grammar;

    .line 5
    .line 6
    iput-object p2, p0, Lantlr/ImportVocabTokenManager;->filename:Ljava/lang/String;

    .line 7
    .line 8
    new-instance p1, Ljava/io/File;

    .line 9
    .line 10
    iget-object p2, p0, Lantlr/ImportVocabTokenManager;->filename:Ljava/lang/String;

    .line 11
    .line 12
    invoke-direct {p1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    const-string p3, "Cannot find importVocab file \'"

    .line 20
    .line 21
    const-string p4, "\'"

    .line 22
    .line 23
    if-nez p2, :cond_0

    .line 24
    .line 25
    new-instance p1, Ljava/io/File;

    .line 26
    .line 27
    iget-object p2, p0, Lantlr/SimpleTokenManager;->antlrTool:Lantlr/Tool;

    .line 28
    .line 29
    invoke-virtual {p2}, Lantlr/Tool;->getOutputDirectory()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    iget-object v0, p0, Lantlr/ImportVocabTokenManager;->filename:Ljava/lang/String;

    .line 34
    .line 35
    invoke-direct {p1, p2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    if-nez p2, :cond_0

    .line 43
    .line 44
    iget-object p2, p0, Lantlr/SimpleTokenManager;->antlrTool:Lantlr/Tool;

    .line 45
    .line 46
    new-instance v0, Ljava/lang/StringBuffer;

    .line 47
    .line 48
    invoke-direct {v0, p3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, Lantlr/ImportVocabTokenManager;->filename:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, p4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {p2, v0}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :cond_0
    const/4 p2, 0x1

    .line 67
    invoke-virtual {p0, p2}, Lantlr/SimpleTokenManager;->setReadOnly(Z)V

    .line 68
    .line 69
    .line 70
    :try_start_0
    new-instance p2, Ljava/io/BufferedReader;

    .line 71
    .line 72
    new-instance v0, Ljava/io/FileReader;

    .line 73
    .line 74
    invoke-direct {v0, p1}, Ljava/io/FileReader;-><init>(Ljava/io/File;)V

    .line 75
    .line 76
    .line 77
    invoke-direct {p2, v0}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 78
    .line 79
    .line 80
    new-instance p1, Lantlr/ANTLRTokdefLexer;

    .line 81
    .line 82
    invoke-direct {p1, p2}, Lantlr/ANTLRTokdefLexer;-><init>(Ljava/io/Reader;)V

    .line 83
    .line 84
    .line 85
    new-instance p2, Lantlr/ANTLRTokdefParser;

    .line 86
    .line 87
    invoke-direct {p2, p1}, Lantlr/ANTLRTokdefParser;-><init>(Lantlr/TokenStream;)V

    .line 88
    .line 89
    .line 90
    iget-object p1, p0, Lantlr/SimpleTokenManager;->antlrTool:Lantlr/Tool;

    .line 91
    .line 92
    invoke-virtual {p2, p1}, Lantlr/ANTLRTokdefParser;->setTool(Lantlr/Tool;)V

    .line 93
    .line 94
    .line 95
    iget-object p1, p0, Lantlr/ImportVocabTokenManager;->filename:Ljava/lang/String;

    .line 96
    .line 97
    invoke-virtual {p2, p1}, Lantlr/Parser;->setFilename(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p2, p0}, Lantlr/ANTLRTokdefParser;->file(Lantlr/ImportVocabTokenManager;)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lantlr/RecognitionException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lantlr/TokenStreamException; {:try_start_0 .. :try_end_0} :catch_1

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :catch_0
    move-exception p1

    .line 105
    goto :goto_0

    .line 106
    :catch_1
    iget-object p1, p0, Lantlr/SimpleTokenManager;->antlrTool:Lantlr/Tool;

    .line 107
    .line 108
    new-instance p2, Ljava/lang/StringBuffer;

    .line 109
    .line 110
    const-string p3, "Error reading importVocab file \'"

    .line 111
    .line 112
    invoke-direct {p2, p3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    iget-object p3, p0, Lantlr/ImportVocabTokenManager;->filename:Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {p2, p3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 118
    .line 119
    .line 120
    invoke-virtual {p2, p4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 121
    .line 122
    .line 123
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    invoke-virtual {p1, p2}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    goto :goto_1

    .line 131
    :goto_0
    iget-object p2, p0, Lantlr/SimpleTokenManager;->antlrTool:Lantlr/Tool;

    .line 132
    .line 133
    new-instance p3, Ljava/lang/StringBuffer;

    .line 134
    .line 135
    const-string p4, "Error parsing importVocab file \'"

    .line 136
    .line 137
    invoke-direct {p3, p4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    iget-object p4, p0, Lantlr/ImportVocabTokenManager;->filename:Ljava/lang/String;

    .line 141
    .line 142
    invoke-virtual {p3, p4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 143
    .line 144
    .line 145
    const-string p4, "\': "

    .line 146
    .line 147
    invoke-virtual {p3, p4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 148
    .line 149
    .line 150
    invoke-virtual {p1}, Lantlr/RecognitionException;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    invoke-virtual {p3, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 155
    .line 156
    .line 157
    invoke-virtual {p3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-virtual {p2, p1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    goto :goto_1

    .line 165
    :catch_2
    iget-object p1, p0, Lantlr/SimpleTokenManager;->antlrTool:Lantlr/Tool;

    .line 166
    .line 167
    new-instance p2, Ljava/lang/StringBuffer;

    .line 168
    .line 169
    invoke-direct {p2, p3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    iget-object p3, p0, Lantlr/ImportVocabTokenManager;->filename:Ljava/lang/String;

    .line 173
    .line 174
    invoke-virtual {p2, p3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 175
    .line 176
    .line 177
    invoke-virtual {p2, p4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 178
    .line 179
    .line 180
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object p2

    .line 184
    invoke-virtual {p1, p2}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    :goto_1
    return-void
.end method


# virtual methods
.method public clone()Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-super {p0}, Lantlr/SimpleTokenManager;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lantlr/ImportVocabTokenManager;

    .line 6
    .line 7
    iget-object v1, p0, Lantlr/ImportVocabTokenManager;->filename:Ljava/lang/String;

    .line 8
    .line 9
    iput-object v1, v0, Lantlr/ImportVocabTokenManager;->filename:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v1, p0, Lantlr/ImportVocabTokenManager;->grammar:Lantlr/Grammar;

    .line 12
    .line 13
    iput-object v1, v0, Lantlr/ImportVocabTokenManager;->grammar:Lantlr/Grammar;

    .line 14
    .line 15
    return-object v0
.end method

.method public define(Lantlr/TokenSymbol;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lantlr/SimpleTokenManager;->define(Lantlr/TokenSymbol;)V

    return-void
.end method

.method public define(Ljava/lang/String;I)V
    .locals 1

    .line 2
    const-string v0, "\""

    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    new-instance v0, Lantlr/StringLiteralSymbol;

    invoke-direct {v0, p1}, Lantlr/StringLiteralSymbol;-><init>(Ljava/lang/String;)V

    goto :goto_0

    .line 4
    :cond_0
    new-instance v0, Lantlr/TokenSymbol;

    invoke-direct {v0, p1}, Lantlr/TokenSymbol;-><init>(Ljava/lang/String;)V

    .line 5
    :goto_0
    invoke-virtual {v0, p2}, Lantlr/TokenSymbol;->setTokenType(I)V

    .line 6
    invoke-super {p0, v0}, Lantlr/SimpleTokenManager;->define(Lantlr/TokenSymbol;)V

    add-int/lit8 p2, p2, 0x1

    .line 7
    iget p1, p0, Lantlr/SimpleTokenManager;->maxToken:I

    if-le p2, p1, :cond_1

    goto :goto_1

    :cond_1
    move p2, p1

    :goto_1
    iput p2, p0, Lantlr/SimpleTokenManager;->maxToken:I

    return-void
.end method

.method public isReadOnly()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/SimpleTokenManager;->readOnly:Z

    .line 2
    .line 3
    return v0
.end method

.method public nextTokenType()I
    .locals 1

    .line 1
    invoke-super {p0}, Lantlr/SimpleTokenManager;->nextTokenType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method
