.class public abstract Lantlr/Grammar;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected analyzerDebug:Z

.field protected antlrTool:Lantlr/Tool;

.field protected buildAST:Z

.field protected classMemberAction:Lantlr/Token;

.field protected className:Ljava/lang/String;

.field protected comment:Ljava/lang/String;

.field protected debuggingOutput:Z

.field protected defaultErrorHandler:Z

.field protected exportVocab:Ljava/lang/String;

.field protected fileName:Ljava/lang/String;

.field protected generator:Lantlr/CodeGenerator;

.field protected hasSyntacticPredicate:Z

.field protected hasUserErrorHandling:Z

.field protected importVocab:Ljava/lang/String;

.field protected interactive:Z

.field protected maxk:I

.field protected options:Ljava/util/Hashtable;

.field protected preambleAction:Lantlr/Token;

.field protected rules:Lantlr/collections/impl/Vector;

.field protected superClass:Ljava/lang/String;

.field protected symbols:Ljava/util/Hashtable;

.field protected theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

.field protected tokenManager:Lantlr/TokenManager;

.field protected traceRules:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Lantlr/Tool;Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lantlr/Grammar;->buildAST:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lantlr/Grammar;->analyzerDebug:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lantlr/Grammar;->interactive:Z

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput-object v1, p0, Lantlr/Grammar;->superClass:Ljava/lang/String;

    .line 13
    .line 14
    iput-object v1, p0, Lantlr/Grammar;->exportVocab:Ljava/lang/String;

    .line 15
    .line 16
    iput-object v1, p0, Lantlr/Grammar;->importVocab:Ljava/lang/String;

    .line 17
    .line 18
    new-instance v2, Lantlr/CommonToken;

    .line 19
    .line 20
    const-string v3, ""

    .line 21
    .line 22
    invoke-direct {v2, v0, v3}, Lantlr/CommonToken;-><init>(ILjava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iput-object v2, p0, Lantlr/Grammar;->preambleAction:Lantlr/Token;

    .line 26
    .line 27
    iput-object v1, p0, Lantlr/Grammar;->className:Ljava/lang/String;

    .line 28
    .line 29
    iput-object v1, p0, Lantlr/Grammar;->fileName:Ljava/lang/String;

    .line 30
    .line 31
    new-instance v2, Lantlr/CommonToken;

    .line 32
    .line 33
    invoke-direct {v2, v0, v3}, Lantlr/CommonToken;-><init>(ILjava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iput-object v2, p0, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    .line 37
    .line 38
    iput-boolean v0, p0, Lantlr/Grammar;->hasSyntacticPredicate:Z

    .line 39
    .line 40
    iput-boolean v0, p0, Lantlr/Grammar;->hasUserErrorHandling:Z

    .line 41
    .line 42
    const/4 v2, 0x1

    .line 43
    iput v2, p0, Lantlr/Grammar;->maxk:I

    .line 44
    .line 45
    iput-boolean v0, p0, Lantlr/Grammar;->traceRules:Z

    .line 46
    .line 47
    iput-boolean v0, p0, Lantlr/Grammar;->debuggingOutput:Z

    .line 48
    .line 49
    iput-boolean v2, p0, Lantlr/Grammar;->defaultErrorHandler:Z

    .line 50
    .line 51
    iput-object v1, p0, Lantlr/Grammar;->comment:Ljava/lang/String;

    .line 52
    .line 53
    iput-object p1, p0, Lantlr/Grammar;->className:Ljava/lang/String;

    .line 54
    .line 55
    iput-object p2, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 56
    .line 57
    new-instance p1, Ljava/util/Hashtable;

    .line 58
    .line 59
    invoke-direct {p1}, Ljava/util/Hashtable;-><init>()V

    .line 60
    .line 61
    .line 62
    iput-object p1, p0, Lantlr/Grammar;->symbols:Ljava/util/Hashtable;

    .line 63
    .line 64
    new-instance p1, Ljava/util/Hashtable;

    .line 65
    .line 66
    invoke-direct {p1}, Ljava/util/Hashtable;-><init>()V

    .line 67
    .line 68
    .line 69
    iput-object p1, p0, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    .line 70
    .line 71
    new-instance p1, Lantlr/collections/impl/Vector;

    .line 72
    .line 73
    const/16 p2, 0x64

    .line 74
    .line 75
    invoke-direct {p1, p2}, Lantlr/collections/impl/Vector;-><init>(I)V

    .line 76
    .line 77
    .line 78
    iput-object p1, p0, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    .line 79
    .line 80
    iput-object p3, p0, Lantlr/Grammar;->superClass:Ljava/lang/String;

    .line 81
    .line 82
    return-void
.end method


# virtual methods
.method public define(Lantlr/RuleSymbol;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/collections/impl/Vector;->appendElement(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lantlr/Grammar;->symbols:Ljava/util/Hashtable;

    .line 7
    .line 8
    invoke-virtual {p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1, p1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public abstract generate()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public getClassName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Grammar;->className:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDefaultErrorHandler()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/Grammar;->defaultErrorHandler:Z

    .line 2
    .line 3
    return v0
.end method

.method public getFilename()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Grammar;->fileName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIntegerOption(Ljava/lang/String;)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/NumberFormatException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lantlr/Token;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lantlr/Token;->getType()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/16 v1, 0x14

    .line 16
    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1

    .line 28
    :cond_0
    new-instance p1, Ljava/lang/NumberFormatException;

    .line 29
    .line 30
    invoke-direct {p1}, Ljava/lang/NumberFormatException;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p1
.end method

.method public getOption(Ljava/lang/String;)Lantlr/Token;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lantlr/Token;

    .line 8
    .line 9
    return-object p1
.end method

.method public abstract getSuperClass()Ljava/lang/String;
.end method

.method public getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Grammar;->symbols:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lantlr/GrammarSymbol;

    .line 8
    .line 9
    return-object p1
.end method

.method public getSymbols()Ljava/util/Enumeration;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Grammar;->symbols:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/Hashtable;->elements()Ljava/util/Enumeration;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public hasOption(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public isDefined(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Grammar;->symbols:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public abstract processArguments([Ljava/lang/String;)V
.end method

.method public setCodeGenerator(Lantlr/CodeGenerator;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/Grammar;->generator:Lantlr/CodeGenerator;

    .line 2
    .line 3
    return-void
.end method

.method public setFilename(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/Grammar;->fileName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setGrammarAnalyzer(Lantlr/LLkGrammarAnalyzer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    .line 2
    .line 3
    return-void
.end method

.method public setOption(Ljava/lang/String;Lantlr/Token;)Z
    .locals 6

    .line 1
    const-string v0, ")"

    .line 2
    .line 3
    iget-object v1, p0, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    .line 4
    .line 5
    invoke-virtual {v1, p1, p2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "k"

    .line 13
    .line 14
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/4 v4, 0x1

    .line 19
    if-eqz v3, :cond_1

    .line 20
    .line 21
    :try_start_0
    invoke-virtual {p0, v2}, Lantlr/Grammar;->getIntegerOption(Ljava/lang/String;)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    iput p1, p0, Lantlr/Grammar;->maxk:I

    .line 26
    .line 27
    if-gtz p1, :cond_0

    .line 28
    .line 29
    iget-object p1, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 30
    .line 31
    new-instance v1, Ljava/lang/StringBuffer;

    .line 32
    .line 33
    const-string v2, "option \'k\' must be greater than 0 (was "

    .line 34
    .line 35
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {p0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    invoke-virtual {p1, v1, v2, v3, v5}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 65
    .line 66
    .line 67
    iput v4, p0, Lantlr/Grammar;->maxk:I
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :catch_0
    iget-object p1, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 71
    .line 72
    new-instance v1, Ljava/lang/StringBuffer;

    .line 73
    .line 74
    const-string v2, "option \'k\' must be an integer (was "

    .line 75
    .line 76
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {p0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 102
    .line 103
    .line 104
    move-result p2

    .line 105
    invoke-virtual {p1, v0, v1, v2, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 106
    .line 107
    .line 108
    :cond_0
    :goto_0
    return v4

    .line 109
    :cond_1
    const-string v0, "codeGenMakeSwitchThreshold"

    .line 110
    .line 111
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    if-eqz v2, :cond_2

    .line 116
    .line 117
    :try_start_1
    invoke-virtual {p0, v0}, Lantlr/Grammar;->getIntegerOption(Ljava/lang/String;)I
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 118
    .line 119
    .line 120
    goto :goto_1

    .line 121
    :catch_1
    iget-object p1, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 122
    .line 123
    invoke-virtual {p0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 132
    .line 133
    .line 134
    move-result p2

    .line 135
    const-string v2, "option \'codeGenMakeSwitchThreshold\' must be an integer"

    .line 136
    .line 137
    invoke-virtual {p1, v2, v0, v1, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 138
    .line 139
    .line 140
    :goto_1
    return v4

    .line 141
    :cond_2
    const-string v0, "codeGenBitsetTestThreshold"

    .line 142
    .line 143
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v2

    .line 147
    if-eqz v2, :cond_3

    .line 148
    .line 149
    :try_start_2
    invoke-virtual {p0, v0}, Lantlr/Grammar;->getIntegerOption(Ljava/lang/String;)I
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_2

    .line 150
    .line 151
    .line 152
    goto :goto_2

    .line 153
    :catch_2
    iget-object p1, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 154
    .line 155
    invoke-virtual {p0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 164
    .line 165
    .line 166
    move-result p2

    .line 167
    const-string v2, "option \'codeGenBitsetTestThreshold\' must be an integer"

    .line 168
    .line 169
    invoke-virtual {p1, v2, v0, v1, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 170
    .line 171
    .line 172
    :goto_2
    return v4

    .line 173
    :cond_3
    const-string v0, "defaultErrorHandler"

    .line 174
    .line 175
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    const-string v2, "false"

    .line 180
    .line 181
    const-string v3, "true"

    .line 182
    .line 183
    const/4 v5, 0x0

    .line 184
    if-eqz v0, :cond_6

    .line 185
    .line 186
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result p1

    .line 190
    if-eqz p1, :cond_4

    .line 191
    .line 192
    iput-boolean v4, p0, Lantlr/Grammar;->defaultErrorHandler:Z

    .line 193
    .line 194
    goto :goto_3

    .line 195
    :cond_4
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result p1

    .line 199
    if-eqz p1, :cond_5

    .line 200
    .line 201
    iput-boolean v5, p0, Lantlr/Grammar;->defaultErrorHandler:Z

    .line 202
    .line 203
    goto :goto_3

    .line 204
    :cond_5
    iget-object p1, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 205
    .line 206
    invoke-virtual {p0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 211
    .line 212
    .line 213
    move-result v1

    .line 214
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 215
    .line 216
    .line 217
    move-result p2

    .line 218
    const-string v2, "Value for defaultErrorHandler must be true or false"

    .line 219
    .line 220
    invoke-virtual {p1, v2, v0, v1, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 221
    .line 222
    .line 223
    :goto_3
    return v4

    .line 224
    :cond_6
    const-string v0, "analyzerDebug"

    .line 225
    .line 226
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v0

    .line 230
    if-eqz v0, :cond_9

    .line 231
    .line 232
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    move-result p1

    .line 236
    if-eqz p1, :cond_7

    .line 237
    .line 238
    iput-boolean v4, p0, Lantlr/Grammar;->analyzerDebug:Z

    .line 239
    .line 240
    goto :goto_4

    .line 241
    :cond_7
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    move-result p1

    .line 245
    if-eqz p1, :cond_8

    .line 246
    .line 247
    iput-boolean v5, p0, Lantlr/Grammar;->analyzerDebug:Z

    .line 248
    .line 249
    goto :goto_4

    .line 250
    :cond_8
    iget-object p1, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 251
    .line 252
    invoke-virtual {p0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 261
    .line 262
    .line 263
    move-result p2

    .line 264
    const-string v2, "option \'analyzerDebug\' must be true or false"

    .line 265
    .line 266
    invoke-virtual {p1, v2, v0, v1, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 267
    .line 268
    .line 269
    :goto_4
    return v4

    .line 270
    :cond_9
    const-string v0, "codeGenDebug"

    .line 271
    .line 272
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    move-result v0

    .line 276
    if-eqz v0, :cond_c

    .line 277
    .line 278
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result p1

    .line 282
    if-eqz p1, :cond_a

    .line 283
    .line 284
    iput-boolean v4, p0, Lantlr/Grammar;->analyzerDebug:Z

    .line 285
    .line 286
    goto :goto_5

    .line 287
    :cond_a
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    move-result p1

    .line 291
    if-eqz p1, :cond_b

    .line 292
    .line 293
    iput-boolean v5, p0, Lantlr/Grammar;->analyzerDebug:Z

    .line 294
    .line 295
    goto :goto_5

    .line 296
    :cond_b
    iget-object p1, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 297
    .line 298
    invoke-virtual {p0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 303
    .line 304
    .line 305
    move-result v1

    .line 306
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 307
    .line 308
    .line 309
    move-result p2

    .line 310
    const-string v2, "option \'codeGenDebug\' must be true or false"

    .line 311
    .line 312
    invoke-virtual {p1, v2, v0, v1, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 313
    .line 314
    .line 315
    :goto_5
    return v4

    .line 316
    :cond_c
    const-string p2, "classHeaderSuffix"

    .line 317
    .line 318
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 319
    .line 320
    .line 321
    move-result p2

    .line 322
    if-eqz p2, :cond_d

    .line 323
    .line 324
    return v4

    .line 325
    :cond_d
    const-string p2, "classHeaderPrefix"

    .line 326
    .line 327
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 328
    .line 329
    .line 330
    move-result p2

    .line 331
    if-eqz p2, :cond_e

    .line 332
    .line 333
    return v4

    .line 334
    :cond_e
    const-string p2, "namespaceAntlr"

    .line 335
    .line 336
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    move-result p2

    .line 340
    if-eqz p2, :cond_f

    .line 341
    .line 342
    return v4

    .line 343
    :cond_f
    const-string p2, "namespaceStd"

    .line 344
    .line 345
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 346
    .line 347
    .line 348
    move-result p2

    .line 349
    if-eqz p2, :cond_10

    .line 350
    .line 351
    return v4

    .line 352
    :cond_10
    const-string p2, "genHashLines"

    .line 353
    .line 354
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result p2

    .line 358
    if-eqz p2, :cond_11

    .line 359
    .line 360
    return v4

    .line 361
    :cond_11
    const-string p2, "noConstructors"

    .line 362
    .line 363
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    move-result p1

    .line 367
    if-eqz p1, :cond_12

    .line 368
    .line 369
    return v4

    .line 370
    :cond_12
    return v5
.end method

.method public setTokenManager(Lantlr/TokenManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    const/16 v1, 0x4e20

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(I)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    .line 9
    .line 10
    invoke-virtual {v1}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0

    .line 25
    :cond_1
    invoke-interface {v1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Lantlr/RuleSymbol;

    .line 30
    .line 31
    iget-object v3, v2, Lantlr/GrammarSymbol;->id:Ljava/lang/String;

    .line 32
    .line 33
    const-string v4, "mnextToken"

    .line 34
    .line 35
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_0

    .line 40
    .line 41
    invoke-virtual {v2}, Lantlr/RuleSymbol;->getBlock()Lantlr/RuleBlock;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v2}, Lantlr/RuleBlock;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 50
    .line 51
    .line 52
    const-string v2, "\n\n"

    .line 53
    .line 54
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 55
    .line 56
    .line 57
    goto :goto_0
.end method
