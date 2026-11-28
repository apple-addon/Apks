.class public Lantlr/RuleBlock;
.super Lantlr/AlternativeBlock;
.source "SourceFile"


# instance fields
.field protected argAction:Ljava/lang/String;

.field protected cache:[Lantlr/Lookahead;

.field protected defaultErrorHandler:Z

.field protected endNode:Lantlr/RuleEndElement;

.field exceptionSpecs:Ljava/util/Hashtable;

.field protected ignoreRule:Ljava/lang/String;

.field labeledElements:Lantlr/collections/impl/Vector;

.field protected lock:[Z

.field protected returnAction:Ljava/lang/String;

.field protected ruleName:Ljava/lang/String;

.field protected testLiterals:Z

.field protected throwsSpec:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lantlr/Grammar;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lantlr/AlternativeBlock;-><init>(Lantlr/Grammar;)V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    .line 3
    iput-object v0, p0, Lantlr/RuleBlock;->throwsSpec:Ljava/lang/String;

    .line 4
    iput-object v0, p0, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    const/4 v1, 0x0

    .line 5
    iput-boolean v1, p0, Lantlr/RuleBlock;->testLiterals:Z

    const/4 v1, 0x1

    .line 6
    iput-boolean v1, p0, Lantlr/RuleBlock;->defaultErrorHandler:Z

    .line 7
    iput-object v0, p0, Lantlr/RuleBlock;->ignoreRule:Ljava/lang/String;

    .line 8
    iput-object p2, p0, Lantlr/RuleBlock;->ruleName:Ljava/lang/String;

    .line 9
    new-instance p2, Lantlr/collections/impl/Vector;

    invoke-direct {p2}, Lantlr/collections/impl/Vector;-><init>()V

    iput-object p2, p0, Lantlr/RuleBlock;->labeledElements:Lantlr/collections/impl/Vector;

    .line 10
    iget p2, p1, Lantlr/Grammar;->maxk:I

    add-int/2addr p2, v1

    new-array p2, p2, [Lantlr/Lookahead;

    iput-object p2, p0, Lantlr/RuleBlock;->cache:[Lantlr/Lookahead;

    .line 11
    new-instance p2, Ljava/util/Hashtable;

    invoke-direct {p2}, Ljava/util/Hashtable;-><init>()V

    iput-object p2, p0, Lantlr/RuleBlock;->exceptionSpecs:Ljava/util/Hashtable;

    .line 12
    instance-of p1, p1, Lantlr/ParserGrammar;

    invoke-virtual {p0, p1}, Lantlr/AlternativeBlock;->setAutoGen(Z)V

    return-void
.end method

.method public constructor <init>(Lantlr/Grammar;Ljava/lang/String;IZ)V
    .locals 0

    .line 13
    invoke-direct {p0, p1, p2}, Lantlr/RuleBlock;-><init>(Lantlr/Grammar;Ljava/lang/String;)V

    .line 14
    iput p3, p0, Lantlr/GrammarElement;->line:I

    .line 15
    invoke-virtual {p0, p4}, Lantlr/AlternativeBlock;->setAutoGen(Z)V

    return-void
.end method


# virtual methods
.method public addExceptionSpec(Lantlr/ExceptionSpec;)V
    .locals 3

    .line 1
    iget-object v0, p1, Lantlr/ExceptionSpec;->label:Lantlr/Token;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lantlr/RuleBlock;->findExceptionSpec(Lantlr/Token;)Lantlr/ExceptionSpec;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p1, Lantlr/ExceptionSpec;->label:Lantlr/Token;

    .line 10
    .line 11
    const-string v1, "Rule \'"

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 16
    .line 17
    iget-object v0, v0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 18
    .line 19
    new-instance v2, Ljava/lang/StringBuffer;

    .line 20
    .line 21
    invoke-direct {v2, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lantlr/RuleBlock;->ruleName:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 27
    .line 28
    .line 29
    const-string v1, "\' already has an exception handler for label: "

    .line 30
    .line 31
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 32
    .line 33
    .line 34
    iget-object p1, p1, Lantlr/ExceptionSpec;->label:Lantlr/Token;

    .line 35
    .line 36
    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {v0, p1}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_0
    iget-object p1, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 48
    .line 49
    iget-object p1, p1, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 50
    .line 51
    new-instance v0, Ljava/lang/StringBuffer;

    .line 52
    .line 53
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, Lantlr/RuleBlock;->ruleName:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 59
    .line 60
    .line 61
    const-string v1, "\' already has an exception handler"

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {p1, v0}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    iget-object v0, p0, Lantlr/RuleBlock;->exceptionSpecs:Ljava/util/Hashtable;

    .line 75
    .line 76
    iget-object v1, p1, Lantlr/ExceptionSpec;->label:Lantlr/Token;

    .line 77
    .line 78
    if-nez v1, :cond_2

    .line 79
    .line 80
    const-string v1, ""

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_2
    invoke-virtual {v1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    :goto_0
    invoke-virtual {v0, v1, p1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    :goto_1
    return-void
.end method

.method public findExceptionSpec(Lantlr/Token;)Lantlr/ExceptionSpec;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/RuleBlock;->exceptionSpecs:Ljava/util/Hashtable;

    if-nez p1, :cond_0

    const-string p1, ""

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object p1

    :goto_0
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lantlr/ExceptionSpec;

    return-object p1
.end method

.method public findExceptionSpec(Ljava/lang/String;)Lantlr/ExceptionSpec;
    .locals 1

    .line 2
    iget-object v0, p0, Lantlr/RuleBlock;->exceptionSpecs:Ljava/util/Hashtable;

    if-nez p1, :cond_0

    const-string p1, ""

    :cond_0
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lantlr/ExceptionSpec;

    return-object p1
.end method

.method public generate()V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/Grammar;->generator:Lantlr/CodeGenerator;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lantlr/CodeGenerator;->gen(Lantlr/AlternativeBlock;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public getDefaultErrorHandler()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/RuleBlock;->defaultErrorHandler:Z

    .line 2
    .line 3
    return v0
.end method

.method public getEndElement()Lantlr/RuleEndElement;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/RuleBlock;->endNode:Lantlr/RuleEndElement;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIgnoreRule()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/RuleBlock;->ignoreRule:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRuleName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/RuleBlock;->ruleName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTestLiterals()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/RuleBlock;->testLiterals:Z

    .line 2
    .line 3
    return v0
.end method

.method public isLexerAutoGenRule()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/RuleBlock;->ruleName:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "nextToken"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public look(I)Lantlr/Lookahead;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    .line 4
    .line 5
    invoke-interface {v0, p1, p0}, Lantlr/LLkGrammarAnalyzer;->look(ILantlr/RuleBlock;)Lantlr/Lookahead;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public prepareForAnalysis()V
    .locals 1

    .line 1
    invoke-super {p0}, Lantlr/AlternativeBlock;->prepareForAnalysis()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 5
    .line 6
    iget v0, v0, Lantlr/Grammar;->maxk:I

    .line 7
    .line 8
    add-int/lit8 v0, v0, 0x1

    .line 9
    .line 10
    new-array v0, v0, [Z

    .line 11
    .line 12
    iput-object v0, p0, Lantlr/RuleBlock;->lock:[Z

    .line 13
    .line 14
    return-void
.end method

.method public setDefaultErrorHandler(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lantlr/RuleBlock;->defaultErrorHandler:Z

    .line 2
    .line 3
    return-void
.end method

.method public setEndElement(Lantlr/RuleEndElement;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/RuleBlock;->endNode:Lantlr/RuleEndElement;

    .line 2
    .line 3
    return-void
.end method

.method public setOption(Lantlr/Token;Lantlr/Token;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "defaultErrorHandler"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    const-string v2, "false"

    .line 13
    .line 14
    const/4 v3, 0x1

    .line 15
    const-string v4, "true"

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    iput-boolean v3, p0, Lantlr/RuleBlock;->defaultErrorHandler:Z

    .line 30
    .line 31
    goto/16 :goto_0

    .line 32
    .line 33
    :cond_0
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-eqz p2, :cond_1

    .line 42
    .line 43
    iput-boolean v1, p0, Lantlr/RuleBlock;->defaultErrorHandler:Z

    .line 44
    .line 45
    goto/16 :goto_0

    .line 46
    .line 47
    :cond_1
    iget-object p2, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 48
    .line 49
    iget-object v0, p2, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 50
    .line 51
    invoke-virtual {p2}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    const-string v2, "Value for defaultErrorHandler must be true or false"

    .line 64
    .line 65
    invoke-virtual {v0, v2, p2, v1, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 66
    .line 67
    .line 68
    goto/16 :goto_0

    .line 69
    .line 70
    :cond_2
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const-string v5, "testLiterals"

    .line 75
    .line 76
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-eqz v0, :cond_6

    .line 81
    .line 82
    iget-object v0, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 83
    .line 84
    instance-of v5, v0, Lantlr/LexerGrammar;

    .line 85
    .line 86
    if-nez v5, :cond_3

    .line 87
    .line 88
    iget-object p2, v0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 89
    .line 90
    invoke-virtual {v0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    const-string v2, "testLiterals option only valid for lexer rules"

    .line 103
    .line 104
    invoke-virtual {p2, v2, v0, v1, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 105
    .line 106
    .line 107
    goto/16 :goto_0

    .line 108
    .line 109
    :cond_3
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-eqz v0, :cond_4

    .line 118
    .line 119
    iput-boolean v3, p0, Lantlr/RuleBlock;->testLiterals:Z

    .line 120
    .line 121
    goto/16 :goto_0

    .line 122
    .line 123
    :cond_4
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result p2

    .line 131
    if-eqz p2, :cond_5

    .line 132
    .line 133
    iput-boolean v1, p0, Lantlr/RuleBlock;->testLiterals:Z

    .line 134
    .line 135
    goto/16 :goto_0

    .line 136
    .line 137
    :cond_5
    iget-object p2, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 138
    .line 139
    iget-object v0, p2, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 140
    .line 141
    invoke-virtual {p2}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    const-string v2, "Value for testLiterals must be true or false"

    .line 154
    .line 155
    invoke-virtual {v0, v2, p2, v1, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 156
    .line 157
    .line 158
    goto/16 :goto_0

    .line 159
    .line 160
    :cond_6
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    const-string v5, "ignore"

    .line 165
    .line 166
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    if-eqz v0, :cond_8

    .line 171
    .line 172
    iget-object v0, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 173
    .line 174
    instance-of v1, v0, Lantlr/LexerGrammar;

    .line 175
    .line 176
    if-nez v1, :cond_7

    .line 177
    .line 178
    iget-object p2, v0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 179
    .line 180
    invoke-virtual {v0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 189
    .line 190
    .line 191
    move-result p1

    .line 192
    const-string v2, "ignore option only valid for lexer rules"

    .line 193
    .line 194
    invoke-virtual {p2, v2, v0, v1, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 195
    .line 196
    .line 197
    goto/16 :goto_0

    .line 198
    .line 199
    :cond_7
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    iput-object p1, p0, Lantlr/RuleBlock;->ignoreRule:Ljava/lang/String;

    .line 204
    .line 205
    goto/16 :goto_0

    .line 206
    .line 207
    :cond_8
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    const-string v5, "paraphrase"

    .line 212
    .line 213
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    if-eqz v0, :cond_b

    .line 218
    .line 219
    iget-object v0, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 220
    .line 221
    instance-of v1, v0, Lantlr/LexerGrammar;

    .line 222
    .line 223
    if-nez v1, :cond_9

    .line 224
    .line 225
    iget-object p2, v0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 226
    .line 227
    invoke-virtual {v0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 232
    .line 233
    .line 234
    move-result v1

    .line 235
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 236
    .line 237
    .line 238
    move-result p1

    .line 239
    const-string v2, "paraphrase option only valid for lexer rules"

    .line 240
    .line 241
    invoke-virtual {p2, v2, v0, v1, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 242
    .line 243
    .line 244
    goto/16 :goto_0

    .line 245
    .line 246
    :cond_9
    iget-object p1, v0, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 247
    .line 248
    iget-object v0, p0, Lantlr/RuleBlock;->ruleName:Ljava/lang/String;

    .line 249
    .line 250
    invoke-interface {p1, v0}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    if-nez p1, :cond_a

    .line 255
    .line 256
    iget-object v0, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 257
    .line 258
    iget-object v0, v0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 259
    .line 260
    new-instance v1, Ljava/lang/StringBuffer;

    .line 261
    .line 262
    const-string v2, "cannot find token associated with rule "

    .line 263
    .line 264
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    iget-object v2, p0, Lantlr/RuleBlock;->ruleName:Ljava/lang/String;

    .line 268
    .line 269
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 270
    .line 271
    .line 272
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    invoke-virtual {v0, v1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    :cond_a
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object p2

    .line 283
    invoke-virtual {p1, p2}, Lantlr/TokenSymbol;->setParaphrase(Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    goto :goto_0

    .line 287
    :cond_b
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    const-string v5, "generateAmbigWarnings"

    .line 292
    .line 293
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    move-result v0

    .line 297
    if-eqz v0, :cond_e

    .line 298
    .line 299
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    move-result v0

    .line 307
    if-eqz v0, :cond_c

    .line 308
    .line 309
    iput-boolean v3, p0, Lantlr/AlternativeBlock;->generateAmbigWarnings:Z

    .line 310
    .line 311
    goto :goto_0

    .line 312
    :cond_c
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object p2

    .line 316
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    move-result p2

    .line 320
    if-eqz p2, :cond_d

    .line 321
    .line 322
    iput-boolean v1, p0, Lantlr/AlternativeBlock;->generateAmbigWarnings:Z

    .line 323
    .line 324
    goto :goto_0

    .line 325
    :cond_d
    iget-object p2, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 326
    .line 327
    iget-object v0, p2, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 328
    .line 329
    invoke-virtual {p2}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object p2

    .line 333
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 334
    .line 335
    .line 336
    move-result v1

    .line 337
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 338
    .line 339
    .line 340
    move-result p1

    .line 341
    const-string v2, "Value for generateAmbigWarnings must be true or false"

    .line 342
    .line 343
    invoke-virtual {v0, v2, p2, v1, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 344
    .line 345
    .line 346
    goto :goto_0

    .line 347
    :cond_e
    iget-object p2, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 348
    .line 349
    iget-object p2, p2, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 350
    .line 351
    new-instance v0, Ljava/lang/StringBuffer;

    .line 352
    .line 353
    const-string v1, "Invalid rule option: "

    .line 354
    .line 355
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v1

    .line 362
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 363
    .line 364
    .line 365
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    iget-object v1, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 370
    .line 371
    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v1

    .line 375
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 376
    .line 377
    .line 378
    move-result v2

    .line 379
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 380
    .line 381
    .line 382
    move-result p1

    .line 383
    invoke-virtual {p2, v0, v1, v2, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 384
    .line 385
    .line 386
    :goto_0
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    .line 1
    iget-object v0, p0, Lantlr/RuleBlock;->endNode:Lantlr/RuleEndElement;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/RuleEndElement;->cache:[Lantlr/Lookahead;

    .line 4
    .line 5
    iget-object v1, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 6
    .line 7
    iget v1, v1, Lantlr/Grammar;->maxk:I

    .line 8
    .line 9
    const-string v2, " FOLLOW={"

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    const/4 v4, 0x1

    .line 13
    :goto_0
    if-le v3, v1, :cond_1

    .line 14
    .line 15
    new-instance v0, Ljava/lang/StringBuffer;

    .line 16
    .line 17
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v1, "}"

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v4, :cond_0

    .line 34
    .line 35
    const-string v0, ""

    .line 36
    .line 37
    :cond_0
    new-instance v1, Ljava/lang/StringBuffer;

    .line 38
    .line 39
    iget-object v2, p0, Lantlr/RuleBlock;->ruleName:Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const-string v2, ": "

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 51
    .line 52
    .line 53
    invoke-super {p0}, Lantlr/AlternativeBlock;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 58
    .line 59
    .line 60
    const-string v2, " ;"

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    return-object v0

    .line 73
    :cond_1
    aget-object v5, v0, v3

    .line 74
    .line 75
    if-nez v5, :cond_2

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_2
    new-instance v4, Ljava/lang/StringBuffer;

    .line 79
    .line 80
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-direct {v4, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    aget-object v2, v0, v3

    .line 88
    .line 89
    iget-object v5, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 90
    .line 91
    iget-object v5, v5, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 92
    .line 93
    invoke-interface {v5}, Lantlr/TokenManager;->getVocabulary()Lantlr/collections/impl/Vector;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    const-string v6, ","

    .line 98
    .line 99
    invoke-virtual {v2, v6, v5}, Lantlr/Lookahead;->toString(Ljava/lang/String;Lantlr/collections/impl/Vector;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    const/4 v4, 0x0

    .line 111
    if-ge v3, v1, :cond_3

    .line 112
    .line 113
    add-int/lit8 v5, v3, 0x1

    .line 114
    .line 115
    aget-object v5, v0, v5

    .line 116
    .line 117
    if-eqz v5, :cond_3

    .line 118
    .line 119
    new-instance v5, Ljava/lang/StringBuffer;

    .line 120
    .line 121
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-direct {v5, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    const-string v2, ";"

    .line 129
    .line 130
    invoke-virtual {v5, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    :cond_3
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 138
    .line 139
    goto :goto_0
.end method
