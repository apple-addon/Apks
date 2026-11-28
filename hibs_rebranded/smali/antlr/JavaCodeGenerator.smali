.class public Lantlr/JavaCodeGenerator;
.super Lantlr/CodeGenerator;
.source "SourceFile"


# static fields
.field public static final CONTINUE_LAST_MAPPING:I = -0x378

.field protected static final NONUNIQUE:Ljava/lang/String;

.field public static final NO_MAPPING:I = -0x3e7

.field public static final caseSizeThreshold:I = 0x7f


# instance fields
.field astVarNumber:I

.field commonExtraArgs:Ljava/lang/String;

.field commonExtraParams:Ljava/lang/String;

.field commonLocalVars:Ljava/lang/String;

.field currentASTResult:Ljava/lang/String;

.field currentRule:Lantlr/RuleBlock;

.field declaredASTVariables:Ljava/util/Hashtable;

.field private defaultLine:I

.field exceptionThrown:Ljava/lang/String;

.field protected genAST:Z

.field labeledElementASTType:Ljava/lang/String;

.field labeledElementInit:Ljava/lang/String;

.field labeledElementType:Ljava/lang/String;

.field lt1Value:Ljava/lang/String;

.field private printWriterManager:Lantlr/JavaCodeGeneratorPrintWriterManager;

.field protected saveText:Z

.field private semPreds:Lantlr/collections/impl/Vector;

.field protected syntacticPredLevel:I

.field throwNoViable:Ljava/lang/String;

.field treeVariableMap:Ljava/util/Hashtable;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/String;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lantlr/JavaCodeGenerator;->NONUNIQUE:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lantlr/CodeGenerator;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, -0x3e7

    .line 5
    .line 6
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput v0, p0, Lantlr/JavaCodeGenerator;->syntacticPredLevel:I

    .line 10
    .line 11
    iput-boolean v0, p0, Lantlr/JavaCodeGenerator;->genAST:Z

    .line 12
    .line 13
    iput-boolean v0, p0, Lantlr/JavaCodeGenerator;->saveText:Z

    .line 14
    .line 15
    new-instance v0, Ljava/util/Hashtable;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/Hashtable;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lantlr/JavaCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 21
    .line 22
    new-instance v0, Ljava/util/Hashtable;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/util/Hashtable;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lantlr/JavaCodeGenerator;->declaredASTVariables:Ljava/util/Hashtable;

    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    iput v0, p0, Lantlr/JavaCodeGenerator;->astVarNumber:I

    .line 31
    .line 32
    new-instance v0, Lantlr/JavaCharFormatter;

    .line 33
    .line 34
    invoke-direct {v0}, Lantlr/JavaCharFormatter;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lantlr/CodeGenerator;->charFormatter:Lantlr/CharFormatter;

    .line 38
    .line 39
    return-void
.end method

.method private GenRuleInvocation(Lantlr/RuleRefElement;)V
    .locals 8

    .line 1
    iget v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iput v1, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->getPrintWriterManager()Lantlr/JavaCodeGeneratorPrintWriterManager;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-interface {v1, v2}, Lantlr/JavaCodeGeneratorPrintWriterManager;->startSingleSourceLineMapping(I)V

    .line 18
    .line 19
    .line 20
    new-instance v1, Ljava/lang/StringBuffer;

    .line 21
    .line 22
    iget-object v2, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v2, "("

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->getPrintWriterManager()Lantlr/JavaCodeGeneratorPrintWriterManager;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-interface {v1}, Lantlr/JavaCodeGeneratorPrintWriterManager;->endMapping()V

    .line 48
    .line 49
    .line 50
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 51
    .line 52
    instance-of v1, v1, Lantlr/LexerGrammar;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    .line 54
    const-string v2, ","

    .line 55
    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    :try_start_1
    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    if-eqz v1, :cond_0

    .line 63
    .line 64
    const-string v1, "true"

    .line 65
    .line 66
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :catchall_0
    move-exception p1

    .line 71
    goto/16 :goto_2

    .line 72
    .line 73
    :cond_0
    const-string v1, "false"

    .line 74
    .line 75
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :goto_0
    iget-object v1, p0, Lantlr/JavaCodeGenerator;->commonExtraArgs:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-nez v1, :cond_1

    .line 85
    .line 86
    iget-object v1, p1, Lantlr/RuleRefElement;->args:Ljava/lang/String;

    .line 87
    .line 88
    if-eqz v1, :cond_2

    .line 89
    .line 90
    :cond_1
    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    :cond_2
    iget-object v1, p0, Lantlr/JavaCodeGenerator;->commonExtraArgs:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, Lantlr/JavaCodeGenerator;->commonExtraArgs:Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_3

    .line 105
    .line 106
    iget-object v1, p1, Lantlr/RuleRefElement;->args:Ljava/lang/String;

    .line 107
    .line 108
    if-eqz v1, :cond_3

    .line 109
    .line 110
    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    :cond_3
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 114
    .line 115
    iget-object v2, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {v1, v2}, Lantlr/Grammar;->getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    check-cast v1, Lantlr/RuleSymbol;

    .line 122
    .line 123
    iget-object v2, p1, Lantlr/RuleRefElement;->args:Ljava/lang/String;

    .line 124
    .line 125
    if-eqz v2, :cond_6

    .line 126
    .line 127
    new-instance v2, Lantlr/ActionTransInfo;

    .line 128
    .line 129
    invoke-direct {v2}, Lantlr/ActionTransInfo;-><init>()V

    .line 130
    .line 131
    .line 132
    iget-object v3, p1, Lantlr/RuleRefElement;->args:Ljava/lang/String;

    .line 133
    .line 134
    iget-object v4, p0, Lantlr/JavaCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 135
    .line 136
    const/4 v5, 0x0

    .line 137
    invoke-virtual {p0, v3, v5, v4, v2}, Lantlr/JavaCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    iget-boolean v4, v2, Lantlr/ActionTransInfo;->assignToRoot:Z

    .line 142
    .line 143
    if-nez v4, :cond_4

    .line 144
    .line 145
    iget-object v2, v2, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    .line 146
    .line 147
    if-eqz v2, :cond_5

    .line 148
    .line 149
    :cond_4
    iget-object v2, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 150
    .line 151
    new-instance v4, Ljava/lang/StringBuffer;

    .line 152
    .line 153
    const-string v5, "Arguments of rule reference \'"

    .line 154
    .line 155
    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    iget-object v5, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 159
    .line 160
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 161
    .line 162
    .line 163
    const-string v5, "\' cannot set or ref #"

    .line 164
    .line 165
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 166
    .line 167
    .line 168
    iget-object v5, p0, Lantlr/JavaCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 169
    .line 170
    invoke-virtual {v5}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 175
    .line 176
    .line 177
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 182
    .line 183
    invoke-virtual {v5}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v5

    .line 187
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    .line 188
    .line 189
    .line 190
    move-result v6

    .line 191
    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    .line 192
    .line 193
    .line 194
    move-result v7

    .line 195
    invoke-virtual {v2, v4, v5, v6, v7}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 196
    .line 197
    .line 198
    :cond_5
    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    iget-object v1, v1, Lantlr/RuleSymbol;->block:Lantlr/RuleBlock;

    .line 202
    .line 203
    iget-object v1, v1, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    .line 204
    .line 205
    if-nez v1, :cond_7

    .line 206
    .line 207
    iget-object v1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 208
    .line 209
    new-instance v2, Ljava/lang/StringBuffer;

    .line 210
    .line 211
    const-string v3, "Rule \'"

    .line 212
    .line 213
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    iget-object v3, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 217
    .line 218
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 219
    .line 220
    .line 221
    const-string v3, "\' accepts no arguments"

    .line 222
    .line 223
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 224
    .line 225
    .line 226
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 231
    .line 232
    invoke-virtual {v3}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    .line 237
    .line 238
    .line 239
    move-result v4

    .line 240
    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    .line 241
    .line 242
    .line 243
    move-result p1

    .line 244
    invoke-virtual {v1, v2, v3, v4, p1}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 245
    .line 246
    .line 247
    goto :goto_1

    .line 248
    :cond_6
    iget-object v1, v1, Lantlr/RuleSymbol;->block:Lantlr/RuleBlock;

    .line 249
    .line 250
    iget-object v1, v1, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    .line 251
    .line 252
    if-eqz v1, :cond_7

    .line 253
    .line 254
    iget-object v1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 255
    .line 256
    new-instance v2, Ljava/lang/StringBuffer;

    .line 257
    .line 258
    const-string v3, "Missing parameters on reference to rule "

    .line 259
    .line 260
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    iget-object v3, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 264
    .line 265
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 266
    .line 267
    .line 268
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v2

    .line 272
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 273
    .line 274
    invoke-virtual {v3}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    .line 279
    .line 280
    .line 281
    move-result v4

    .line 282
    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    .line 283
    .line 284
    .line 285
    move-result p1

    .line 286
    invoke-virtual {v1, v2, v3, v4, p1}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 287
    .line 288
    .line 289
    :cond_7
    :goto_1
    const-string p1, ");"

    .line 290
    .line 291
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->_println(Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 295
    .line 296
    instance-of p1, p1, Lantlr/TreeWalkerGrammar;

    .line 297
    .line 298
    if-eqz p1, :cond_8

    .line 299
    .line 300
    const-string p1, "_t = _retTree;"

    .line 301
    .line 302
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 303
    .line 304
    .line 305
    :cond_8
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 306
    .line 307
    return-void

    .line 308
    :goto_2
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 309
    .line 310
    throw p1
.end method

.method private genBitSet(Lantlr/collections/impl/BitSet;I)V
    .locals 8

    .line 1
    iget v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 2
    .line 3
    const/16 v1, -0x3e7

    .line 4
    .line 5
    :try_start_0
    iput v1, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 6
    .line 7
    new-instance v1, Ljava/lang/StringBuffer;

    .line 8
    .line 9
    const-string v2, "private static final long[] mk"

    .line 10
    .line 11
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p2}, Lantlr/CodeGenerator;->getBitsetName(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    const-string v2, "() {"

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Lantlr/collections/impl/BitSet;->lengthInLongWords()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    const/16 v2, 0x8

    .line 38
    .line 39
    if-ge v1, v2, :cond_0

    .line 40
    .line 41
    new-instance v1, Ljava/lang/StringBuffer;

    .line 42
    .line 43
    const-string v2, "\tlong[] data = { "

    .line 44
    .line 45
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, Lantlr/collections/impl/BitSet;->toStringOfWords()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 53
    .line 54
    .line 55
    const-string p1, "};"

    .line 56
    .line 57
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :catchall_0
    move-exception p1

    .line 69
    goto/16 :goto_6

    .line 70
    .line 71
    :cond_0
    new-instance v2, Ljava/lang/StringBuffer;

    .line 72
    .line 73
    const-string v3, "\tlong[] data = new long["

    .line 74
    .line 75
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 79
    .line 80
    .line 81
    const-string v1, "];"

    .line 82
    .line 83
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1}, Lantlr/collections/impl/BitSet;->toPackedArray()[J

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    const/4 v1, 0x0

    .line 98
    :goto_0
    array-length v2, p1

    .line 99
    if-lt v1, v2, :cond_1

    .line 100
    .line 101
    :goto_1
    const-string p1, "\treturn data;"

    .line 102
    .line 103
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    const-string p1, "}"

    .line 107
    .line 108
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    new-instance p1, Ljava/lang/StringBuffer;

    .line 112
    .line 113
    const-string v1, "public static final BitSet "

    .line 114
    .line 115
    invoke-direct {p1, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0, p2}, Lantlr/CodeGenerator;->getBitsetName(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 123
    .line 124
    .line 125
    const-string v1, " = new BitSet("

    .line 126
    .line 127
    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 128
    .line 129
    .line 130
    const-string v1, "mk"

    .line 131
    .line 132
    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0, p2}, Lantlr/CodeGenerator;->getBitsetName(I)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 140
    .line 141
    .line 142
    const-string p2, "()"

    .line 143
    .line 144
    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 145
    .line 146
    .line 147
    const-string p2, ");"

    .line 148
    .line 149
    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 150
    .line 151
    .line 152
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 157
    .line 158
    .line 159
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 160
    .line 161
    return-void

    .line 162
    :cond_1
    :try_start_1
    aget-wide v2, p1, v1

    .line 163
    .line 164
    const-wide/16 v4, 0x0

    .line 165
    .line 166
    cmp-long v6, v2, v4

    .line 167
    .line 168
    if-nez v6, :cond_2

    .line 169
    .line 170
    add-int/lit8 v1, v1, 0x1

    .line 171
    .line 172
    goto :goto_0

    .line 173
    :cond_2
    add-int/lit8 v4, v1, 0x1

    .line 174
    .line 175
    array-length v5, p1

    .line 176
    if-eq v4, v5, :cond_6

    .line 177
    .line 178
    aget-wide v5, p1, v4

    .line 179
    .line 180
    cmp-long v7, v2, v5

    .line 181
    .line 182
    if-eqz v7, :cond_3

    .line 183
    .line 184
    goto :goto_5

    .line 185
    :cond_3
    :goto_2
    array-length v2, p1

    .line 186
    if-ge v4, v2, :cond_5

    .line 187
    .line 188
    aget-wide v2, p1, v4

    .line 189
    .line 190
    aget-wide v5, p1, v1

    .line 191
    .line 192
    cmp-long v7, v2, v5

    .line 193
    .line 194
    if-eqz v7, :cond_4

    .line 195
    .line 196
    goto :goto_3

    .line 197
    :cond_4
    add-int/lit8 v4, v4, 0x1

    .line 198
    .line 199
    goto :goto_2

    .line 200
    :cond_5
    :goto_3
    new-instance v2, Ljava/lang/StringBuffer;

    .line 201
    .line 202
    const-string v3, "\tfor (int i = "

    .line 203
    .line 204
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 208
    .line 209
    .line 210
    const-string v3, "; i<="

    .line 211
    .line 212
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 213
    .line 214
    .line 215
    add-int/lit8 v3, v4, -0x1

    .line 216
    .line 217
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 218
    .line 219
    .line 220
    const-string v3, "; i++) { data[i]="

    .line 221
    .line 222
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 223
    .line 224
    .line 225
    aget-wide v5, p1, v1

    .line 226
    .line 227
    invoke-virtual {v2, v5, v6}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 228
    .line 229
    .line 230
    const-string v1, "L; }"

    .line 231
    .line 232
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 233
    .line 234
    .line 235
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    :goto_4
    move v1, v4

    .line 243
    goto/16 :goto_0

    .line 244
    .line 245
    :cond_6
    :goto_5
    new-instance v2, Ljava/lang/StringBuffer;

    .line 246
    .line 247
    const-string v3, "\tdata["

    .line 248
    .line 249
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 253
    .line 254
    .line 255
    const-string v3, "]="

    .line 256
    .line 257
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 258
    .line 259
    .line 260
    aget-wide v5, p1, v1

    .line 261
    .line 262
    invoke-virtual {v2, v5, v6}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 263
    .line 264
    .line 265
    const-string v1, "L;"

    .line 266
    .line 267
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 268
    .line 269
    .line 270
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 275
    .line 276
    .line 277
    goto :goto_4

    .line 278
    :goto_6
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 279
    .line 280
    throw p1
.end method

.method private genBlockFinish(Lantlr/JavaBlockFinishingInfo;Ljava/lang/String;I)V
    .locals 2

    .line 1
    iget v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 2
    .line 3
    :try_start_0
    iput p3, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 4
    .line 5
    iget-boolean p3, p1, Lantlr/JavaBlockFinishingInfo;->needAnErrorClause:Z

    .line 6
    .line 7
    if-eqz p3, :cond_2

    .line 8
    .line 9
    iget-boolean p3, p1, Lantlr/JavaBlockFinishingInfo;->generatedAnIf:Z

    .line 10
    .line 11
    if-nez p3, :cond_0

    .line 12
    .line 13
    iget-boolean v1, p1, Lantlr/JavaBlockFinishingInfo;->generatedSwitch:Z

    .line 14
    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    goto :goto_2

    .line 20
    :cond_0
    :goto_0
    if-eqz p3, :cond_1

    .line 21
    .line 22
    const-string p3, "else {"

    .line 23
    .line 24
    invoke-virtual {p0, p3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const-string p3, "{"

    .line 29
    .line 30
    invoke-virtual {p0, p3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :goto_1
    iget p3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 34
    .line 35
    add-int/lit8 p3, p3, 0x1

    .line 36
    .line 37
    iput p3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 38
    .line 39
    invoke-virtual {p0, p2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 43
    .line 44
    add-int/lit8 p2, p2, -0x1

    .line 45
    .line 46
    iput p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 47
    .line 48
    const-string p2, "}"

    .line 49
    .line 50
    invoke-virtual {p0, p2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    iget-object p1, p1, Lantlr/JavaBlockFinishingInfo;->postscript:Ljava/lang/String;

    .line 54
    .line 55
    if-eqz p1, :cond_3

    .line 56
    .line 57
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    .line 59
    .line 60
    :cond_3
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 61
    .line 62
    return-void

    .line 63
    :goto_2
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 64
    .line 65
    throw p1
.end method

.method private genElementAST(Lantlr/AlternativeElement;)V
    .locals 11

    .line 1
    iget v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iput v1, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 8
    .line 9
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 10
    .line 11
    instance-of v2, v1, Lantlr/TreeWalkerGrammar;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    const-string v3, "_in = "

    .line 14
    .line 15
    const-string v4, " "

    .line 16
    .line 17
    const-string v5, "_AST"

    .line 18
    .line 19
    const-string v6, "tmp"

    .line 20
    .line 21
    const/4 v7, 0x1

    .line 22
    const-string v8, ";"

    .line 23
    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    :try_start_1
    iget-boolean v2, v1, Lantlr/Grammar;->buildAST:Z

    .line 27
    .line 28
    if-nez v2, :cond_1

    .line 29
    .line 30
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    iget-object v1, p0, Lantlr/JavaCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 37
    .line 38
    new-instance v2, Ljava/lang/StringBuffer;

    .line 39
    .line 40
    invoke-direct {v2, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget v6, p0, Lantlr/JavaCodeGenerator;->astVarNumber:I

    .line 44
    .line 45
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    iget v5, p0, Lantlr/JavaCodeGenerator;->astVarNumber:I

    .line 56
    .line 57
    add-int/2addr v5, v7

    .line 58
    iput v5, p0, Lantlr/JavaCodeGenerator;->astVarNumber:I

    .line 59
    .line 60
    invoke-direct {p0, p1, v2}, Lantlr/JavaCodeGenerator;->mapTreeVariable(Lantlr/AlternativeElement;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    new-instance p1, Ljava/lang/StringBuffer;

    .line 64
    .line 65
    iget-object v5, p0, Lantlr/JavaCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 66
    .line 67
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-direct {p1, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :catchall_0
    move-exception p1

    .line 98
    goto/16 :goto_7

    .line 99
    .line 100
    :cond_0
    :goto_0
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 101
    .line 102
    return-void

    .line 103
    :cond_1
    :try_start_2
    iget-boolean v1, v1, Lantlr/Grammar;->buildAST:Z

    .line 104
    .line 105
    if-eqz v1, :cond_10

    .line 106
    .line 107
    iget v1, p0, Lantlr/JavaCodeGenerator;->syntacticPredLevel:I

    .line 108
    .line 109
    if-nez v1, :cond_10

    .line 110
    .line 111
    iget-boolean v1, p0, Lantlr/JavaCodeGenerator;->genAST:Z

    .line 112
    .line 113
    const/4 v2, 0x3

    .line 114
    if-eqz v1, :cond_3

    .line 115
    .line 116
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    if-nez v1, :cond_2

    .line 121
    .line 122
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    if-eq v1, v2, :cond_3

    .line 127
    .line 128
    :cond_2
    const/4 v1, 0x1

    .line 129
    goto :goto_1

    .line 130
    :cond_3
    const/4 v1, 0x0

    .line 131
    :goto_1
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 132
    .line 133
    .line 134
    move-result v9

    .line 135
    if-eq v9, v2, :cond_4

    .line 136
    .line 137
    instance-of v2, p1, Lantlr/TokenRefElement;

    .line 138
    .line 139
    if-eqz v2, :cond_4

    .line 140
    .line 141
    const/4 v1, 0x1

    .line 142
    :cond_4
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 143
    .line 144
    iget-boolean v2, v2, Lantlr/Grammar;->hasSyntacticPredicate:Z

    .line 145
    .line 146
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    if-eqz v2, :cond_5

    .line 151
    .line 152
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v6

    .line 160
    goto :goto_2

    .line 161
    :cond_5
    iget-object v2, p0, Lantlr/JavaCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 162
    .line 163
    new-instance v9, Ljava/lang/StringBuffer;

    .line 164
    .line 165
    invoke-direct {v9, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    iget v6, p0, Lantlr/JavaCodeGenerator;->astVarNumber:I

    .line 169
    .line 170
    invoke-virtual {v9, v6}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v6

    .line 177
    iget v9, p0, Lantlr/JavaCodeGenerator;->astVarNumber:I

    .line 178
    .line 179
    add-int/2addr v9, v7

    .line 180
    iput v9, p0, Lantlr/JavaCodeGenerator;->astVarNumber:I

    .line 181
    .line 182
    :goto_2
    if-eqz v1, :cond_8

    .line 183
    .line 184
    instance-of v9, p1, Lantlr/GrammarAtom;

    .line 185
    .line 186
    if-eqz v9, :cond_7

    .line 187
    .line 188
    move-object v9, p1

    .line 189
    check-cast v9, Lantlr/GrammarAtom;

    .line 190
    .line 191
    invoke-virtual {v9}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v10

    .line 195
    if-eqz v10, :cond_6

    .line 196
    .line 197
    invoke-virtual {v9}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v9

    .line 201
    invoke-virtual {p0, p1, v6, v9}, Lantlr/JavaCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    goto :goto_3

    .line 205
    :cond_6
    iget-object v9, p0, Lantlr/JavaCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 206
    .line 207
    invoke-virtual {p0, p1, v6, v9}, Lantlr/JavaCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    goto :goto_3

    .line 211
    :cond_7
    iget-object v9, p0, Lantlr/JavaCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 212
    .line 213
    invoke-virtual {p0, p1, v6, v9}, Lantlr/JavaCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    :cond_8
    :goto_3
    new-instance v9, Ljava/lang/StringBuffer;

    .line 217
    .line 218
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v6

    .line 222
    invoke-direct {v9, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v9, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 226
    .line 227
    .line 228
    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v5

    .line 232
    invoke-direct {p0, p1, v5}, Lantlr/JavaCodeGenerator;->mapTreeVariable(Lantlr/AlternativeElement;Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    iget-object v6, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 236
    .line 237
    instance-of v6, v6, Lantlr/TreeWalkerGrammar;

    .line 238
    .line 239
    if-eqz v6, :cond_9

    .line 240
    .line 241
    new-instance v6, Ljava/lang/StringBuffer;

    .line 242
    .line 243
    iget-object v9, p0, Lantlr/JavaCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 244
    .line 245
    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v9

    .line 249
    invoke-direct {v6, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v6, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 253
    .line 254
    .line 255
    invoke-virtual {v6, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 256
    .line 257
    .line 258
    const-string v4, "_in = null;"

    .line 259
    .line 260
    invoke-virtual {v6, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v4

    .line 267
    invoke-virtual {p0, v4}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    :cond_9
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 274
    const-string v6, " = "

    .line 275
    .line 276
    if-eqz v4, :cond_b

    .line 277
    .line 278
    :try_start_3
    instance-of v4, p1, Lantlr/GrammarAtom;

    .line 279
    .line 280
    if-eqz v4, :cond_a

    .line 281
    .line 282
    new-instance v4, Ljava/lang/StringBuffer;

    .line 283
    .line 284
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v9

    .line 288
    invoke-direct {v4, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v4, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 292
    .line 293
    .line 294
    move-object v9, p1

    .line 295
    check-cast v9, Lantlr/GrammarAtom;

    .line 296
    .line 297
    invoke-virtual {p0, v9, v2}, Lantlr/JavaCodeGenerator;->getASTCreateString(Lantlr/GrammarAtom;Ljava/lang/String;)Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v2

    .line 301
    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 302
    .line 303
    .line 304
    invoke-virtual {v4, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 305
    .line 306
    .line 307
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v2

    .line 311
    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    goto :goto_4

    .line 315
    :cond_a
    new-instance v4, Ljava/lang/StringBuffer;

    .line 316
    .line 317
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v9

    .line 321
    invoke-direct {v4, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {v4, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 325
    .line 326
    .line 327
    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->getASTCreateString(Ljava/lang/String;)Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v2

    .line 331
    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 332
    .line 333
    .line 334
    invoke-virtual {v4, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 335
    .line 336
    .line 337
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v2

    .line 341
    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    :cond_b
    :goto_4
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v2

    .line 348
    if-nez v2, :cond_d

    .line 349
    .line 350
    if-eqz v1, :cond_d

    .line 351
    .line 352
    iget-object v1, p0, Lantlr/JavaCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 353
    .line 354
    instance-of v2, p1, Lantlr/GrammarAtom;

    .line 355
    .line 356
    if-eqz v2, :cond_c

    .line 357
    .line 358
    new-instance v2, Ljava/lang/StringBuffer;

    .line 359
    .line 360
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object v4

    .line 364
    invoke-direct {v2, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 368
    .line 369
    .line 370
    move-object v4, p1

    .line 371
    check-cast v4, Lantlr/GrammarAtom;

    .line 372
    .line 373
    invoke-virtual {p0, v4, v1}, Lantlr/JavaCodeGenerator;->getASTCreateString(Lantlr/GrammarAtom;Ljava/lang/String;)Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object v4

    .line 377
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 378
    .line 379
    .line 380
    invoke-virtual {v2, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 381
    .line 382
    .line 383
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v2

    .line 387
    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 388
    .line 389
    .line 390
    goto :goto_5

    .line 391
    :cond_c
    new-instance v2, Ljava/lang/StringBuffer;

    .line 392
    .line 393
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v4

    .line 397
    invoke-direct {v2, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 401
    .line 402
    .line 403
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->getASTCreateString(Ljava/lang/String;)Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v4

    .line 407
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 408
    .line 409
    .line 410
    invoke-virtual {v2, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 411
    .line 412
    .line 413
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v2

    .line 417
    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    :goto_5
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 421
    .line 422
    instance-of v2, v2, Lantlr/TreeWalkerGrammar;

    .line 423
    .line 424
    if-eqz v2, :cond_d

    .line 425
    .line 426
    new-instance v2, Ljava/lang/StringBuffer;

    .line 427
    .line 428
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    move-result-object v4

    .line 432
    invoke-direct {v2, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 433
    .line 434
    .line 435
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 436
    .line 437
    .line 438
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 439
    .line 440
    .line 441
    invoke-virtual {v2, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 442
    .line 443
    .line 444
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v1

    .line 448
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 449
    .line 450
    .line 451
    :cond_d
    iget-boolean v1, p0, Lantlr/JavaCodeGenerator;->genAST:Z

    .line 452
    .line 453
    if-eqz v1, :cond_10

    .line 454
    .line 455
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 456
    .line 457
    .line 458
    move-result p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 459
    const-string v1, ");"

    .line 460
    .line 461
    if-eq p1, v7, :cond_f

    .line 462
    .line 463
    const/4 v2, 0x2

    .line 464
    if-eq p1, v2, :cond_e

    .line 465
    .line 466
    goto :goto_6

    .line 467
    :cond_e
    :try_start_4
    new-instance p1, Ljava/lang/StringBuffer;

    .line 468
    .line 469
    const-string v2, "astFactory.makeASTRoot(currentAST, "

    .line 470
    .line 471
    invoke-direct {p1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 472
    .line 473
    .line 474
    invoke-virtual {p1, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 475
    .line 476
    .line 477
    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 478
    .line 479
    .line 480
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object p1

    .line 484
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 485
    .line 486
    .line 487
    goto :goto_6

    .line 488
    :cond_f
    new-instance p1, Ljava/lang/StringBuffer;

    .line 489
    .line 490
    const-string v2, "astFactory.addASTChild(currentAST, "

    .line 491
    .line 492
    invoke-direct {p1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 493
    .line 494
    .line 495
    invoke-virtual {p1, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 496
    .line 497
    .line 498
    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 499
    .line 500
    .line 501
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 502
    .line 503
    .line 504
    move-result-object p1

    .line 505
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 506
    .line 507
    .line 508
    :cond_10
    :goto_6
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 509
    .line 510
    return-void

    .line 511
    :goto_7
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 512
    .line 513
    throw p1
.end method

.method private genErrorCatchForElement(Lantlr/AlternativeElement;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p1, Lantlr/AlternativeElement;->enclosingRuleName:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 11
    .line 12
    instance-of v1, v1, Lantlr/LexerGrammar;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-static {v0}, Lantlr/CodeGenerator;->encodeLexerRuleName(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :cond_1
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Lantlr/Grammar;->getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lantlr/RuleSymbol;

    .line 27
    .line 28
    if-nez v0, :cond_2

    .line 29
    .line 30
    iget-object v1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 31
    .line 32
    const-string v2, "Enclosing rule not found!"

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_2
    iget-object v0, v0, Lantlr/RuleSymbol;->block:Lantlr/RuleBlock;

    .line 38
    .line 39
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Lantlr/RuleBlock;->findExceptionSpec(Ljava/lang/String;)Lantlr/ExceptionSpec;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 50
    .line 51
    add-int/lit8 v1, v1, -0x1

    .line 52
    .line 53
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 54
    .line 55
    const-string v1, "}"

    .line 56
    .line 57
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    invoke-virtual {p0, v1, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 62
    .line 63
    .line 64
    invoke-direct {p0, v0}, Lantlr/JavaCodeGenerator;->genErrorHandler(Lantlr/ExceptionSpec;)V

    .line 65
    .line 66
    .line 67
    :cond_3
    return-void
.end method

.method private genErrorHandler(Lantlr/ExceptionSpec;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p1, Lantlr/ExceptionSpec;->handlers:Lantlr/collections/impl/Vector;

    .line 3
    .line 4
    invoke-virtual {v1}, Lantlr/collections/impl/Vector;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v1, p1, Lantlr/ExceptionSpec;->handlers:Lantlr/collections/impl/Vector;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lantlr/ExceptionHandler;

    .line 18
    .line 19
    iget v2, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 20
    .line 21
    :try_start_0
    iget-object v3, v1, Lantlr/ExceptionHandler;->action:Lantlr/Token;

    .line 22
    .line 23
    invoke-virtual {v3}, Lantlr/Token;->getLine()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    iput v3, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 28
    .line 29
    new-instance v3, Ljava/lang/StringBuffer;

    .line 30
    .line 31
    const-string v4, "catch ("

    .line 32
    .line 33
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object v4, v1, Lantlr/ExceptionHandler;->exceptionTypeAndName:Lantlr/Token;

    .line 37
    .line 38
    invoke-virtual {v4}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 43
    .line 44
    .line 45
    const-string v4, ") {"

    .line 46
    .line 47
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    iget-object v4, v1, Lantlr/ExceptionHandler;->exceptionTypeAndName:Lantlr/Token;

    .line 55
    .line 56
    invoke-virtual {v4}, Lantlr/Token;->getLine()I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    invoke-virtual {p0, v3, v4}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 61
    .line 62
    .line 63
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 64
    .line 65
    add-int/lit8 v3, v3, 0x1

    .line 66
    .line 67
    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 68
    .line 69
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 70
    .line 71
    iget-boolean v3, v3, Lantlr/Grammar;->hasSyntacticPredicate:Z

    .line 72
    .line 73
    if-eqz v3, :cond_1

    .line 74
    .line 75
    const-string v3, "if (inputState.guessing==0) {"

    .line 76
    .line 77
    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 81
    .line 82
    add-int/lit8 v3, v3, 0x1

    .line 83
    .line 84
    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :catchall_0
    move-exception p1

    .line 88
    goto :goto_2

    .line 89
    :cond_1
    :goto_1
    new-instance v3, Lantlr/ActionTransInfo;

    .line 90
    .line 91
    invoke-direct {v3}, Lantlr/ActionTransInfo;-><init>()V

    .line 92
    .line 93
    .line 94
    iget-object v4, v1, Lantlr/ExceptionHandler;->action:Lantlr/Token;

    .line 95
    .line 96
    invoke-virtual {v4}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    iget-object v5, v1, Lantlr/ExceptionHandler;->action:Lantlr/Token;

    .line 101
    .line 102
    invoke-virtual {v5}, Lantlr/Token;->getLine()I

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    iget-object v6, p0, Lantlr/JavaCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 107
    .line 108
    invoke-virtual {p0, v4, v5, v6, v3}, Lantlr/JavaCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->printAction(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 116
    .line 117
    iget-boolean v3, v3, Lantlr/Grammar;->hasSyntacticPredicate:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 118
    .line 119
    const-string v4, "}"

    .line 120
    .line 121
    if-eqz v3, :cond_2

    .line 122
    .line 123
    :try_start_1
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 124
    .line 125
    add-int/lit8 v3, v3, -0x1

    .line 126
    .line 127
    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 128
    .line 129
    const-string v3, "} else {"

    .line 130
    .line 131
    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 135
    .line 136
    add-int/lit8 v3, v3, 0x1

    .line 137
    .line 138
    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 139
    .line 140
    new-instance v3, Ljava/lang/StringBuffer;

    .line 141
    .line 142
    const-string v5, "throw "

    .line 143
    .line 144
    invoke-direct {v3, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    iget-object v1, v1, Lantlr/ExceptionHandler;->exceptionTypeAndName:Lantlr/Token;

    .line 148
    .line 149
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->extractIdOfAction(Lantlr/Token;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 154
    .line 155
    .line 156
    const-string v1, ";"

    .line 157
    .line 158
    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 169
    .line 170
    add-int/lit8 v1, v1, -0x1

    .line 171
    .line 172
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 173
    .line 174
    invoke-virtual {p0, v4}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    :cond_2
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 178
    .line 179
    add-int/lit8 v1, v1, -0x1

    .line 180
    .line 181
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 182
    .line 183
    invoke-virtual {p0, v4}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 184
    .line 185
    .line 186
    iput v2, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 187
    .line 188
    add-int/lit8 v0, v0, 0x1

    .line 189
    .line 190
    goto/16 :goto_0

    .line 191
    .line 192
    :goto_2
    iput v2, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 193
    .line 194
    throw p1
.end method

.method private genErrorTryForElement(Lantlr/AlternativeElement;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p1, Lantlr/AlternativeElement;->enclosingRuleName:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 11
    .line 12
    instance-of v1, v1, Lantlr/LexerGrammar;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-static {v0}, Lantlr/CodeGenerator;->encodeLexerRuleName(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :cond_1
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Lantlr/Grammar;->getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lantlr/RuleSymbol;

    .line 27
    .line 28
    if-nez v0, :cond_2

    .line 29
    .line 30
    iget-object v1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 31
    .line 32
    const-string v2, "Enclosing rule not found!"

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_2
    iget-object v0, v0, Lantlr/RuleSymbol;->block:Lantlr/RuleBlock;

    .line 38
    .line 39
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Lantlr/RuleBlock;->findExceptionSpec(Ljava/lang/String;)Lantlr/ExceptionSpec;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    const-string v0, "try { // for error handling"

    .line 50
    .line 51
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    invoke-virtual {p0, v0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 56
    .line 57
    .line 58
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 59
    .line 60
    add-int/lit8 p1, p1, 0x1

    .line 61
    .line 62
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 63
    .line 64
    :cond_3
    return-void
.end method

.method private genLiteralsTest()V
    .locals 1

    .line 1
    const-string v0, "_ttype = testLiteralsTable(_ttype);"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private genLiteralsTestForPartialToken()V
    .locals 1

    .line 1
    const-string v0, "_ttype = testLiteralsTable(new String(text.getBuffer(),_begin,text.length()-_begin),_ttype);"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private getValueString(I)Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    instance-of v1, v0, Lantlr/LexerGrammar;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lantlr/CodeGenerator;->charFormatter:Lantlr/CharFormatter;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Lantlr/CharFormatter;->literalChar(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, v0, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 15
    .line 16
    invoke-interface {v0, p1}, Lantlr/TokenManager;->getTokenSymbolAt(I)Lantlr/TokenSymbol;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    new-instance v0, Ljava/lang/StringBuffer;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1

    .line 35
    :cond_1
    invoke-virtual {v0}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    instance-of v2, v0, Lantlr/StringLiteralSymbol;

    .line 40
    .line 41
    if-eqz v2, :cond_4

    .line 42
    .line 43
    check-cast v0, Lantlr/StringLiteralSymbol;

    .line 44
    .line 45
    invoke-virtual {v0}, Lantlr/StringLiteralSymbol;->getLabel()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    :cond_2
    move-object p1, v0

    .line 52
    goto :goto_0

    .line 53
    :cond_3
    invoke-direct {p0, v1}, Lantlr/JavaCodeGenerator;->mangleLiteral(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-nez v0, :cond_2

    .line 58
    .line 59
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    goto :goto_0

    .line 64
    :cond_4
    move-object p1, v1

    .line 65
    :goto_0
    return-object p1
.end method

.method private lookaheadString(I)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    instance-of v0, v0, Lantlr/TreeWalkerGrammar;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string p1, "_t.getType()"

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/StringBuffer;

    .line 11
    .line 12
    const-string v1, "LA("

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 18
    .line 19
    .line 20
    const-string p1, ")"

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method private mangleLiteral(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/Tool;->literalsPrefix:Ljava/lang/String;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x1

    .line 7
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    sub-int/2addr v3, v1

    .line 12
    if-lt v2, v3, :cond_1

    .line 13
    .line 14
    iget-object p1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 15
    .line 16
    iget-boolean p1, p1, Lantlr/Tool;->upperCaseMangledLiterals:Z

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :cond_0
    return-object v0

    .line 25
    :cond_1
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    invoke-static {v3}, Ljava/lang/Character;->isLetter(C)Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-nez v3, :cond_2

    .line 34
    .line 35
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    const/16 v4, 0x5f

    .line 40
    .line 41
    if-eq v3, v4, :cond_2

    .line 42
    .line 43
    const/4 p1, 0x0

    .line 44
    return-object p1

    .line 45
    :cond_2
    new-instance v3, Ljava/lang/StringBuffer;

    .line 46
    .line 47
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-direct {v3, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    invoke-virtual {v3, v0}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    add-int/lit8 v2, v2, 0x1

    .line 66
    .line 67
    goto :goto_0
.end method

.method private mapTreeVariable(Lantlr/AlternativeElement;Ljava/lang/String;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lantlr/TreeElement;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lantlr/TreeElement;

    .line 6
    .line 7
    iget-object p1, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    .line 8
    .line 9
    invoke-direct {p0, p1, p2}, Lantlr/JavaCodeGenerator;->mapTreeVariable(Lantlr/AlternativeElement;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    instance-of v0, p1, Lantlr/TokenRefElement;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    check-cast p1, Lantlr/TokenRefElement;

    .line 24
    .line 25
    iget-object p1, p1, Lantlr/GrammarAtom;->atomText:Ljava/lang/String;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    instance-of v0, p1, Lantlr/RuleRefElement;

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    check-cast p1, Lantlr/RuleRefElement;

    .line 33
    .line 34
    iget-object p1, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    const/4 p1, 0x0

    .line 38
    :goto_0
    if-eqz p1, :cond_4

    .line 39
    .line 40
    iget-object v0, p0, Lantlr/JavaCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    iget-object p2, p0, Lantlr/JavaCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 49
    .line 50
    invoke-virtual {p2, p1}, Ljava/util/Hashtable;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    iget-object p2, p0, Lantlr/JavaCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 54
    .line 55
    sget-object v0, Lantlr/JavaCodeGenerator;->NONUNIQUE:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {p2, p1, v0}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    iget-object v0, p0, Lantlr/JavaCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 62
    .line 63
    invoke-virtual {v0, p1, p2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    :cond_4
    :goto_1
    return-void
.end method

.method private setupGrammarParameters(Lantlr/Grammar;)V
    .locals 7

    .line 1
    instance-of v0, p1, Lantlr/ParserGrammar;

    .line 2
    .line 3
    const-string v1, "null"

    .line 4
    .line 5
    const-string v2, "RecognitionException"

    .line 6
    .line 7
    const-string v3, "\""

    .line 8
    .line 9
    const-string v4, "AST"

    .line 10
    .line 11
    const-string v5, ""

    .line 12
    .line 13
    const-string v6, "ASTLabelType"

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iput-object v4, p0, Lantlr/JavaCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p1, v6}, Lantlr/Grammar;->hasOption(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1, v6}, Lantlr/Grammar;->getOption(Ljava/lang/String;)Lantlr/Token;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {p1, v3, v3}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    iput-object p1, p0, Lantlr/JavaCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 42
    .line 43
    :cond_0
    const-string p1, "Token "

    .line 44
    .line 45
    iput-object p1, p0, Lantlr/JavaCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 46
    .line 47
    iput-object v1, p0, Lantlr/JavaCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 48
    .line 49
    iput-object v5, p0, Lantlr/JavaCodeGenerator;->commonExtraArgs:Ljava/lang/String;

    .line 50
    .line 51
    iput-object v5, p0, Lantlr/JavaCodeGenerator;->commonExtraParams:Ljava/lang/String;

    .line 52
    .line 53
    iput-object v5, p0, Lantlr/JavaCodeGenerator;->commonLocalVars:Ljava/lang/String;

    .line 54
    .line 55
    const-string p1, "LT(1)"

    .line 56
    .line 57
    iput-object p1, p0, Lantlr/JavaCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 58
    .line 59
    iput-object v2, p0, Lantlr/JavaCodeGenerator;->exceptionThrown:Ljava/lang/String;

    .line 60
    .line 61
    const-string p1, "throw new NoViableAltException(LT(1), getFilename());"

    .line 62
    .line 63
    iput-object p1, p0, Lantlr/JavaCodeGenerator;->throwNoViable:Ljava/lang/String;

    .line 64
    .line 65
    goto/16 :goto_0

    .line 66
    .line 67
    :cond_1
    instance-of v0, p1, Lantlr/LexerGrammar;

    .line 68
    .line 69
    if-eqz v0, :cond_2

    .line 70
    .line 71
    const-string p1, "char "

    .line 72
    .line 73
    iput-object p1, p0, Lantlr/JavaCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 74
    .line 75
    const-string p1, "\'\\0\'"

    .line 76
    .line 77
    iput-object p1, p0, Lantlr/JavaCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 78
    .line 79
    iput-object v5, p0, Lantlr/JavaCodeGenerator;->commonExtraArgs:Ljava/lang/String;

    .line 80
    .line 81
    const-string p1, "boolean _createToken"

    .line 82
    .line 83
    iput-object p1, p0, Lantlr/JavaCodeGenerator;->commonExtraParams:Ljava/lang/String;

    .line 84
    .line 85
    const-string p1, "int _ttype; Token _token=null; int _begin=text.length();"

    .line 86
    .line 87
    iput-object p1, p0, Lantlr/JavaCodeGenerator;->commonLocalVars:Ljava/lang/String;

    .line 88
    .line 89
    const-string p1, "LA(1)"

    .line 90
    .line 91
    iput-object p1, p0, Lantlr/JavaCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 92
    .line 93
    iput-object v2, p0, Lantlr/JavaCodeGenerator;->exceptionThrown:Ljava/lang/String;

    .line 94
    .line 95
    const-string p1, "throw new NoViableAltForCharException((char)LA(1), getFilename(), getLine(), getColumn());"

    .line 96
    .line 97
    iput-object p1, p0, Lantlr/JavaCodeGenerator;->throwNoViable:Ljava/lang/String;

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_2
    instance-of v0, p1, Lantlr/TreeWalkerGrammar;

    .line 101
    .line 102
    if-eqz v0, :cond_5

    .line 103
    .line 104
    iput-object v4, p0, Lantlr/JavaCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 105
    .line 106
    iput-object v4, p0, Lantlr/JavaCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 107
    .line 108
    invoke-virtual {p1, v6}, Lantlr/Grammar;->hasOption(Ljava/lang/String;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_3

    .line 113
    .line 114
    invoke-virtual {p1, v6}, Lantlr/Grammar;->getOption(Ljava/lang/String;)Lantlr/Token;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    if-eqz v0, :cond_3

    .line 119
    .line 120
    invoke-virtual {v0}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-static {v0, v3, v3}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    if-eqz v0, :cond_3

    .line 129
    .line 130
    iput-object v0, p0, Lantlr/JavaCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 131
    .line 132
    iput-object v0, p0, Lantlr/JavaCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 133
    .line 134
    :cond_3
    invoke-virtual {p1, v6}, Lantlr/Grammar;->hasOption(Ljava/lang/String;)Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-nez v0, :cond_4

    .line 139
    .line 140
    new-instance v0, Lantlr/Token;

    .line 141
    .line 142
    const/4 v3, 0x6

    .line 143
    invoke-direct {v0, v3, v4}, Lantlr/Token;-><init>(ILjava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p1, v6, v0}, Lantlr/Grammar;->setOption(Ljava/lang/String;Lantlr/Token;)Z

    .line 147
    .line 148
    .line 149
    :cond_4
    iput-object v1, p0, Lantlr/JavaCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 150
    .line 151
    const-string p1, "_t"

    .line 152
    .line 153
    iput-object p1, p0, Lantlr/JavaCodeGenerator;->commonExtraArgs:Ljava/lang/String;

    .line 154
    .line 155
    const-string p1, "AST _t"

    .line 156
    .line 157
    iput-object p1, p0, Lantlr/JavaCodeGenerator;->commonExtraParams:Ljava/lang/String;

    .line 158
    .line 159
    iput-object v5, p0, Lantlr/JavaCodeGenerator;->commonLocalVars:Ljava/lang/String;

    .line 160
    .line 161
    new-instance p1, Ljava/lang/StringBuffer;

    .line 162
    .line 163
    const-string v0, "("

    .line 164
    .line 165
    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    iget-object v0, p0, Lantlr/JavaCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 169
    .line 170
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 171
    .line 172
    .line 173
    const-string v0, ")_t"

    .line 174
    .line 175
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 176
    .line 177
    .line 178
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    iput-object p1, p0, Lantlr/JavaCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 183
    .line 184
    iput-object v2, p0, Lantlr/JavaCodeGenerator;->exceptionThrown:Ljava/lang/String;

    .line 185
    .line 186
    const-string p1, "throw new NoViableAltException(_t);"

    .line 187
    .line 188
    iput-object p1, p0, Lantlr/JavaCodeGenerator;->throwNoViable:Ljava/lang/String;

    .line 189
    .line 190
    goto :goto_0

    .line 191
    :cond_5
    iget-object p1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 192
    .line 193
    const-string v0, "Unknown grammar type"

    .line 194
    .line 195
    invoke-virtual {p1, v0}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    :goto_0
    return-void
.end method

.method private static suitableForCaseExpression(Lantlr/Alternative;)Z
    .locals 2

    .line 1
    iget v0, p0, Lantlr/Alternative;->lookaheadDepth:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lantlr/Alternative;->semPred:Ljava/lang/String;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    .line 11
    .line 12
    aget-object v0, v0, v1

    .line 13
    .line 14
    invoke-virtual {v0}, Lantlr/Lookahead;->containsEpsilon()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    iget-object p0, p0, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    .line 21
    .line 22
    aget-object p0, p0, v1

    .line 23
    .line 24
    iget-object p0, p0, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 25
    .line 26
    invoke-virtual {p0}, Lantlr/collections/impl/BitSet;->degree()I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    const/16 v0, 0x7f

    .line 31
    .line 32
    if-gt p0, v0, :cond_0

    .line 33
    .line 34
    return v1

    .line 35
    :cond_0
    const/4 p0, 0x0

    .line 36
    return p0
.end method


# virtual methods
.method public _print(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    invoke-virtual {p0, p1, v0}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;I)V

    return-void
.end method

.method public _print(Ljava/lang/String;I)V
    .locals 2

    const/16 v0, -0x378

    if-gtz p2, :cond_0

    if-ne p2, v0, :cond_1

    .line 2
    :cond_0
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->getPrintWriterManager()Lantlr/JavaCodeGeneratorPrintWriterManager;

    move-result-object v1

    invoke-interface {v1, p2}, Lantlr/JavaCodeGeneratorPrintWriterManager;->startMapping(I)V

    .line 3
    :cond_1
    invoke-super {p0, p1}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    if-gtz p2, :cond_2

    if-ne p2, v0, :cond_3

    .line 4
    :cond_2
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->getPrintWriterManager()Lantlr/JavaCodeGeneratorPrintWriterManager;

    move-result-object p1

    invoke-interface {p1}, Lantlr/JavaCodeGeneratorPrintWriterManager;->endMapping()V

    :cond_3
    return-void
.end method

.method public _println(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    invoke-virtual {p0, p1, v0}, Lantlr/JavaCodeGenerator;->_println(Ljava/lang/String;I)V

    return-void
.end method

.method public _println(Ljava/lang/String;I)V
    .locals 2

    const/16 v0, -0x378

    if-gtz p2, :cond_0

    if-ne p2, v0, :cond_1

    .line 2
    :cond_0
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->getPrintWriterManager()Lantlr/JavaCodeGeneratorPrintWriterManager;

    move-result-object v1

    invoke-interface {v1, p2}, Lantlr/JavaCodeGeneratorPrintWriterManager;->startMapping(I)V

    .line 3
    :cond_1
    invoke-super {p0, p1}, Lantlr/CodeGenerator;->_println(Ljava/lang/String;)V

    if-gtz p2, :cond_2

    if-ne p2, v0, :cond_3

    .line 4
    :cond_2
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->getPrintWriterManager()Lantlr/JavaCodeGeneratorPrintWriterManager;

    move-result-object p1

    invoke-interface {p1}, Lantlr/JavaCodeGeneratorPrintWriterManager;->endMapping()V

    :cond_3
    return-void
.end method

.method public addSemPred(Ljava/lang/String;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/JavaCodeGenerator;->semPreds:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/collections/impl/Vector;->appendElement(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lantlr/JavaCodeGenerator;->semPreds:Lantlr/collections/impl/Vector;

    .line 7
    .line 8
    invoke-virtual {p1}, Lantlr/collections/impl/Vector;->size()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    add-int/lit8 p1, p1, -0x1

    .line 13
    .line 14
    return p1
.end method

.method public exitIfError()V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/Tool;->hasError()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 10
    .line 11
    const-string v1, "Exiting due to errors."

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lantlr/Tool;->fatalError(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public gen()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    iget-object v0, v0, Lantlr/DefineGrammarSymbols;->grammars:Ljava/util/Hashtable;

    invoke-virtual {v0}, Ljava/util/Hashtable;->elements()Ljava/util/Enumeration;

    move-result-object v0

    .line 2
    :goto_0
    invoke-interface {v0}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v1

    if-nez v1, :cond_2

    .line 3
    iget-object v0, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    iget-object v0, v0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    invoke-virtual {v0}, Ljava/util/Hashtable;->elements()Ljava/util/Enumeration;

    move-result-object v0

    .line 4
    :goto_1
    invoke-interface {v0}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_4

    .line 5
    :cond_0
    invoke-interface {v0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lantlr/TokenManager;

    .line 6
    invoke-interface {v1}, Lantlr/TokenManager;->isReadOnly()Z

    move-result v2

    if-nez v2, :cond_1

    .line 7
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->genTokenTypes(Lantlr/TokenManager;)V

    .line 8
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->genTokenInterchange(Lantlr/TokenManager;)V

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_3

    .line 9
    :cond_1
    :goto_2
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->exitIfError()V

    goto :goto_1

    .line 10
    :cond_2
    invoke-interface {v0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lantlr/Grammar;

    .line 11
    iget-object v2, p0, Lantlr/CodeGenerator;->analyzer:Lantlr/LLkGrammarAnalyzer;

    invoke-virtual {v1, v2}, Lantlr/Grammar;->setGrammarAnalyzer(Lantlr/LLkGrammarAnalyzer;)V

    .line 12
    invoke-virtual {v1, p0}, Lantlr/Grammar;->setCodeGenerator(Lantlr/CodeGenerator;)V

    .line 13
    iget-object v2, p0, Lantlr/CodeGenerator;->analyzer:Lantlr/LLkGrammarAnalyzer;

    invoke-interface {v2, v1}, Lantlr/LLkGrammarAnalyzer;->setGrammar(Lantlr/Grammar;)V

    .line 14
    invoke-direct {p0, v1}, Lantlr/JavaCodeGenerator;->setupGrammarParameters(Lantlr/Grammar;)V

    .line 15
    invoke-virtual {v1}, Lantlr/Grammar;->generate()V

    .line 16
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->exitIfError()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 17
    :goto_3
    iget-object v1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const/4 v2, 0x0

    invoke-virtual {v1, v0, v2}, Lantlr/Tool;->reportException(Ljava/lang/Exception;Ljava/lang/String;)V

    :goto_4
    return-void
.end method

.method public gen(Lantlr/ActionElement;)V
    .locals 5

    .line 18
    const-string v0, ";"

    iget v1, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 19
    :try_start_0
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v2

    iput v2, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 20
    iget-boolean v2, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-eqz v2, :cond_0

    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, "genAction("

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v4, ")"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_2

    .line 21
    :cond_0
    :goto_0
    iget-boolean v2, p1, Lantlr/ActionElement;->isSemPred:Z

    if-eqz v2, :cond_1

    .line 22
    iget-object v0, p1, Lantlr/ActionElement;->actionText:Ljava/lang/String;

    iget p1, p1, Lantlr/GrammarElement;->line:I

    invoke-virtual {p0, v0, p1}, Lantlr/JavaCodeGenerator;->genSemPred(Ljava/lang/String;I)V

    goto/16 :goto_1

    .line 23
    :cond_1
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v2, v2, Lantlr/Grammar;->hasSyntacticPredicate:Z

    if-eqz v2, :cond_2

    .line 24
    const-string v2, "if ( inputState.guessing==0 ) {"

    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 25
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 v2, v2, 0x1

    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 26
    :cond_2
    new-instance v2, Lantlr/ActionTransInfo;

    invoke-direct {v2}, Lantlr/ActionTransInfo;-><init>()V

    .line 27
    iget-object v3, p1, Lantlr/ActionElement;->actionText:Ljava/lang/String;

    .line 28
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result p1

    .line 29
    iget-object v4, p0, Lantlr/JavaCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 30
    invoke-virtual {p0, v3, p1, v4, v2}, Lantlr/JavaCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    move-result-object p1

    .line 31
    iget-object v3, v2, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    if-eqz v3, :cond_3

    .line 32
    new-instance v4, Ljava/lang/StringBuffer;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v4, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v3, " = ("

    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v3, p0, Lantlr/JavaCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, ")currentAST.root;"

    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 33
    :cond_3
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->printAction(Ljava/lang/String;)V

    .line 34
    iget-boolean p1, v2, Lantlr/ActionTransInfo;->assignToRoot:Z

    const/16 v3, -0x3e7

    if-eqz p1, :cond_4

    .line 35
    new-instance p1, Ljava/lang/StringBuffer;

    const-string v4, "currentAST.root = "

    invoke-direct {p1, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v4, v2, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    invoke-virtual {p1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 36
    new-instance p1, Ljava/lang/StringBuffer;

    const-string v4, "currentAST.child = "

    invoke-direct {p1, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v4, v2, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    invoke-virtual {p1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, "!=null &&"

    invoke-virtual {p1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v4, v2, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    invoke-virtual {p1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, ".getFirstChild()!=null ?"

    invoke-virtual {p1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 37
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 38
    new-instance p1, Ljava/lang/StringBuffer;

    iget-object v4, v2, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {p1, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v4, ".getFirstChild() : "

    invoke-virtual {p1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v2, v2, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 39
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 40
    const-string p1, "currentAST.advanceChildToEnd();"

    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 41
    :cond_4
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->hasSyntacticPredicate:Z

    if-eqz p1, :cond_5

    .line 42
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 43
    const-string p1, "}"

    invoke-virtual {p0, p1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    :cond_5
    :goto_1
    iput v1, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    return-void

    :goto_2
    iput v1, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 45
    throw p1
.end method

.method public gen(Lantlr/AlternativeBlock;)V
    .locals 4

    .line 46
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "gen("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 47
    :cond_0
    const-string v0, "{"

    const/16 v1, -0x3e7

    invoke-virtual {p0, v0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 48
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->genBlockPreamble(Lantlr/AlternativeBlock;)V

    .line 49
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->genBlockInitAction(Lantlr/AlternativeBlock;)V

    .line 50
    iget-object v0, p0, Lantlr/JavaCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 51
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_1

    .line 52
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lantlr/JavaCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 53
    :cond_1
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    invoke-interface {v2, p1}, Lantlr/LLkGrammarAnalyzer;->deterministic(Lantlr/AlternativeBlock;)Z

    const/4 v2, 0x1

    .line 54
    invoke-virtual {p0, p1, v2}, Lantlr/JavaCodeGenerator;->genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/JavaBlockFinishingInfo;

    move-result-object v2

    .line 55
    iget-object v3, p0, Lantlr/JavaCodeGenerator;->throwNoViable:Ljava/lang/String;

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result p1

    invoke-direct {p0, v2, v3, p1}, Lantlr/JavaCodeGenerator;->genBlockFinish(Lantlr/JavaBlockFinishingInfo;Ljava/lang/String;I)V

    .line 56
    const-string p1, "}"

    invoke-virtual {p0, p1, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 57
    iput-object v0, p0, Lantlr/JavaCodeGenerator;->currentASTResult:Ljava/lang/String;

    return-void
.end method

.method public gen(Lantlr/BlockEndElement;)V
    .locals 3

    .line 58
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "genRuleEnd("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string p1, ")"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public gen(Lantlr/CharLiteralElement;)V
    .locals 3

    .line 59
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "genChar("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 60
    :cond_0
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 61
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/JavaCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ";"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 62
    :cond_1
    iget-boolean v0, p0, Lantlr/JavaCodeGenerator;->saveText:Z

    if-eqz v0, :cond_2

    .line 63
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_2

    goto :goto_0

    :cond_2
    const/4 v2, 0x0

    :goto_0
    iput-boolean v2, p0, Lantlr/JavaCodeGenerator;->saveText:Z

    .line 64
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->genMatch(Lantlr/GrammarAtom;)V

    .line 65
    iput-boolean v0, p0, Lantlr/JavaCodeGenerator;->saveText:Z

    return-void
.end method

.method public gen(Lantlr/CharRangeElement;)V
    .locals 4

    .line 66
    iget v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 67
    :try_start_0
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v1

    iput v1, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 68
    invoke-virtual {p1}, Lantlr/CharRangeElement;->getLabel()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    iget v1, p0, Lantlr/JavaCodeGenerator;->syntacticPredLevel:I

    if-nez v1, :cond_0

    .line 69
    new-instance v1, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/CharRangeElement;->getLabel()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v2, " = "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v2, p0, Lantlr/JavaCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, ";"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    .line 70
    :cond_0
    :goto_0
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v1, v1, Lantlr/LexerGrammar;

    if-eqz v1, :cond_2

    .line 71
    iget-boolean v1, p0, Lantlr/JavaCodeGenerator;->saveText:Z

    if-eqz v1, :cond_1

    .line 72
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v1

    const/4 v2, 0x3

    if-ne v1, v2, :cond_2

    :cond_1
    const/4 v1, 0x1

    goto :goto_1

    :cond_2
    const/4 v1, 0x0

    :goto_1
    if-eqz v1, :cond_3

    .line 73
    const-string v2, "_saveIndex=text.length();"

    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 74
    :cond_3
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v3, "matchRange("

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v3, p1, Lantlr/CharRangeElement;->beginText:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, ","

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object p1, p1, Lantlr/CharRangeElement;->endText:Ljava/lang/String;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string p1, ");"

    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    if-eqz v1, :cond_4

    .line 75
    const-string p1, "text.setLength(_saveIndex);"

    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    :cond_4
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    return-void

    :goto_2
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 77
    throw p1
.end method

.method public gen(Lantlr/LexerGrammar;)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 78
    const-string v0, ";"

    const-string v1, ""

    const-string v2, "public "

    const-string v3, "}"

    iget v4, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    const/16 v5, -0x3e7

    .line 79
    :try_start_0
    iput v5, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 80
    iget-boolean v6, p1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v6, :cond_0

    .line 81
    new-instance v6, Lantlr/collections/impl/Vector;

    invoke-direct {v6}, Lantlr/collections/impl/Vector;-><init>()V

    iput-object v6, p0, Lantlr/JavaCodeGenerator;->semPreds:Lantlr/collections/impl/Vector;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_7

    .line 82
    :cond_0
    :goto_0
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->setGrammar(Lantlr/Grammar;)V

    .line 83
    iget-object v6, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v6, v6, Lantlr/LexerGrammar;

    if-nez v6, :cond_1

    .line 84
    iget-object v6, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const-string v7, "Internal error generating lexer"

    invoke-virtual {v6, v7}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 85
    :cond_1
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->getPrintWriterManager()Lantlr/JavaCodeGeneratorPrintWriterManager;

    move-result-object v6

    iget-object v7, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-interface {v6, v7, v8}, Lantlr/JavaCodeGeneratorPrintWriterManager;->setupOutput(Lantlr/Tool;Lantlr/Grammar;)Ljava/io/PrintWriter;

    move-result-object v6

    iput-object v6, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    const/4 v6, 0x0

    .line 86
    iput-boolean v6, p0, Lantlr/JavaCodeGenerator;->genAST:Z

    const/4 v7, 0x1

    .line 87
    iput-boolean v7, p0, Lantlr/JavaCodeGenerator;->saveText:Z

    .line 88
    iput v6, p0, Lantlr/CodeGenerator;->tabs:I

    .line 89
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->genHeader()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    :try_start_1
    iget-object v8, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    invoke-virtual {v8, v1}, Lantlr/DefineGrammarSymbols;->getHeaderActionLine(Ljava/lang/String;)I

    move-result v8

    iput v8, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 91
    iget-object v8, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    invoke-virtual {v8, v1}, Lantlr/DefineGrammarSymbols;->getHeaderAction(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {p0, v8}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 92
    :try_start_2
    iput v5, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 93
    const-string v5, "import java.io.InputStream;"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 94
    const-string v5, "import antlr.TokenStreamException;"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 95
    const-string v5, "import antlr.TokenStreamIOException;"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 96
    const-string v5, "import antlr.TokenStreamRecognitionException;"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 97
    const-string v5, "import antlr.CharStreamException;"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 98
    const-string v5, "import antlr.CharStreamIOException;"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 99
    const-string v5, "import antlr.ANTLRException;"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 100
    const-string v5, "import java.io.Reader;"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 101
    const-string v5, "import java.util.Hashtable;"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 102
    new-instance v5, Ljava/lang/StringBuffer;

    const-string v8, "import antlr."

    invoke-direct {v5, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v8}, Lantlr/Grammar;->getSuperClass()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 103
    const-string v5, "import antlr.InputBuffer;"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 104
    const-string v5, "import antlr.ByteBuffer;"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 105
    const-string v5, "import antlr.CharBuffer;"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 106
    const-string v5, "import antlr.Token;"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 107
    const-string v5, "import antlr.CommonToken;"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 108
    const-string v5, "import antlr.RecognitionException;"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 109
    const-string v5, "import antlr.NoViableAltForCharException;"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 110
    const-string v5, "import antlr.MismatchedCharException;"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 111
    const-string v5, "import antlr.TokenStream;"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 112
    const-string v5, "import antlr.ANTLRHashString;"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 113
    const-string v5, "import antlr.LexerSharedInputState;"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 114
    const-string v5, "import antlr.collections.impl.BitSet;"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 115
    const-string v5, "import antlr.SemanticException;"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 116
    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v5, v5, Lantlr/Grammar;->preambleAction:Lantlr/Token;

    invoke-virtual {v5}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 117
    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v5, v5, Lantlr/Grammar;->superClass:Ljava/lang/String;

    if-eqz v5, :cond_2

    goto :goto_1

    .line 118
    :cond_2
    new-instance v5, Ljava/lang/StringBuffer;

    const-string v8, "antlr."

    invoke-direct {v5, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v8}, Lantlr/Grammar;->getSuperClass()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    .line 119
    :goto_1
    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v8, v8, Lantlr/Grammar;->comment:Ljava/lang/String;

    if-eqz v8, :cond_3

    .line 120
    invoke-virtual {p0, v8}, Lantlr/JavaCodeGenerator;->_println(Ljava/lang/String;)V

    .line 121
    :cond_3
    const-string v8, "public"

    .line 122
    iget-object v9, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v9, v9, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    const-string v10, "classHeaderPrefix"

    invoke-virtual {v9, v10}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lantlr/Token;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 123
    const-string v10, "\""

    if-eqz v9, :cond_4

    .line 124
    :try_start_3
    invoke-virtual {v9}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v10, v10}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_4

    move-object v8, v9

    .line 125
    :cond_4
    new-instance v9, Ljava/lang/StringBuffer;

    invoke-direct {v9, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v8, " "

    invoke-virtual {v9, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {p0, v8}, Lantlr/JavaCodeGenerator;->print(Ljava/lang/String;)V

    .line 126
    new-instance v8, Ljava/lang/StringBuffer;

    const-string v9, "class "

    invoke-direct {v8, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v9, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v9}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v9, " extends "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v8, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->print(Ljava/lang/String;)V

    .line 127
    new-instance v5, Ljava/lang/StringBuffer;

    const-string v8, " implements "

    invoke-direct {v5, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v8, v8, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v8}, Lantlr/TokenManager;->getName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v8, Lantlr/CodeGenerator;->TokenTypesFileSuffix:Ljava/lang/String;

    invoke-virtual {v5, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v8, ", TokenStream"

    invoke-virtual {v5, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 128
    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v5, v5, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    const-string v8, "classHeaderSuffix"

    invoke-virtual {v5, v8}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lantlr/Token;

    if-eqz v5, :cond_5

    .line 129
    invoke-virtual {v5}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v10, v10}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_5

    .line 130
    new-instance v8, Ljava/lang/StringBuffer;

    const-string v9, ", "

    invoke-direct {v8, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->print(Ljava/lang/String;)V

    .line 131
    :cond_5
    const-string v5, " {"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 132
    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v5, v5, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    invoke-virtual {v5}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v5

    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v8, v8, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    invoke-virtual {v8}, Lantlr/Token;->getLine()I

    move-result v8

    iget-object v9, p0, Lantlr/JavaCodeGenerator;->currentRule:Lantlr/RuleBlock;

    const/4 v10, 0x0

    invoke-virtual {p0, v5, v8, v9, v10}, Lantlr/JavaCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    move-result-object v5

    .line 133
    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v8, v8, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    invoke-virtual {v8}, Lantlr/Token;->getLine()I

    move-result v8

    .line 134
    invoke-virtual {p0, v5, v8}, Lantlr/JavaCodeGenerator;->print(Ljava/lang/String;I)V

    .line 135
    new-instance v5, Ljava/lang/StringBuffer;

    invoke-direct {v5, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v8}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v8, "(InputStream in) {"

    invoke-virtual {v5, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 136
    iget v5, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v5, v7

    iput v5, p0, Lantlr/CodeGenerator;->tabs:I

    .line 137
    const-string v5, "this(new ByteBuffer(in));"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 138
    iget v5, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v5, v7

    iput v5, p0, Lantlr/CodeGenerator;->tabs:I

    .line 139
    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 140
    new-instance v5, Ljava/lang/StringBuffer;

    invoke-direct {v5, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v8}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v8, "(Reader in) {"

    invoke-virtual {v5, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 141
    iget v5, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v5, v7

    iput v5, p0, Lantlr/CodeGenerator;->tabs:I

    .line 142
    const-string v5, "this(new CharBuffer(in));"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 143
    iget v5, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v5, v7

    iput v5, p0, Lantlr/CodeGenerator;->tabs:I

    .line 144
    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 145
    new-instance v5, Ljava/lang/StringBuffer;

    invoke-direct {v5, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v8}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v8, "(InputBuffer ib) {"

    invoke-virtual {v5, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 146
    iget v5, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v5, v7

    iput v5, p0, Lantlr/CodeGenerator;->tabs:I

    .line 147
    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v5, v5, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v5, :cond_6

    .line 148
    const-string v5, "this(new LexerSharedInputState(new antlr.debug.DebuggingInputBuffer(ib)));"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_2

    .line 149
    :cond_6
    const-string v5, "this(new LexerSharedInputState(ib));"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 150
    :goto_2
    iget v5, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v5, v7

    iput v5, p0, Lantlr/CodeGenerator;->tabs:I

    .line 151
    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 152
    new-instance v5, Ljava/lang/StringBuffer;

    invoke-direct {v5, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v2}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v5, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "(LexerSharedInputState state) {"

    invoke-virtual {v5, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 153
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v2, v7

    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 154
    const-string v2, "super(state);"

    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 155
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v2, v2, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v2, :cond_7

    .line 156
    const-string v2, "  ruleNames  = _ruleNames;"

    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 157
    const-string v2, "  semPredNames = _semPredNames;"

    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 158
    const-string v2, "  setupDebugging();"

    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 159
    :cond_7
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v5, "caseSensitiveLiterals = "

    invoke-direct {v2, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-boolean v5, p1, Lantlr/LexerGrammar;->caseSensitiveLiterals:Z

    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Z)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 160
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v2, "setCaseSensitive("

    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-boolean p1, p1, Lantlr/LexerGrammar;->caseSensitive:Z

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Z)Ljava/lang/StringBuffer;

    const-string p1, ");"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 161
    const-string p1, "literals = new Hashtable();"

    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 162
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object p1, p1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {p1}, Lantlr/TokenManager;->getTokenSymbolKeys()Ljava/util/Enumeration;

    move-result-object p1

    .line 163
    :cond_8
    :goto_3
    invoke-interface {p1}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v0

    if-nez v0, :cond_f

    .line 164
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v7

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 165
    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 166
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz p1, :cond_b

    .line 167
    const-string p1, "private static final String _ruleNames[] = {"

    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 168
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object p1, p1, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {p1}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object p1

    .line 169
    :cond_9
    :goto_4
    invoke-interface {p1}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v0

    if-nez v0, :cond_a

    .line 170
    const-string p1, "};"

    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_5

    .line 171
    :cond_a
    invoke-interface {p1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lantlr/GrammarSymbol;

    .line 172
    instance-of v2, v0, Lantlr/RuleSymbol;

    if-eqz v2, :cond_9

    .line 173
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v5, "  \""

    invoke-direct {v2, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    check-cast v0, Lantlr/RuleSymbol;

    invoke-virtual {v0}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v0, "\","

    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_4

    .line 174
    :cond_b
    :goto_5
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->genNextToken()V

    .line 175
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object p1, p1, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {p1}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object p1

    const/4 v0, 0x0

    .line 176
    :goto_6
    invoke-interface {p1}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v2

    if-nez v2, :cond_d

    .line 177
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz p1, :cond_c

    .line 178
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->genSemPredMap()V

    .line 179
    :cond_c
    iget-object p1, p0, Lantlr/CodeGenerator;->bitsetsUsed:Lantlr/collections/impl/Vector;

    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    check-cast v0, Lantlr/LexerGrammar;

    iget-object v0, v0, Lantlr/LexerGrammar;->charVocabulary:Lantlr/collections/impl/BitSet;

    invoke-virtual {v0}, Lantlr/collections/impl/BitSet;->size()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lantlr/JavaCodeGenerator;->genBitsets(Lantlr/collections/impl/Vector;I)V

    .line 180
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 181
    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 182
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->getPrintWriterManager()Lantlr/JavaCodeGeneratorPrintWriterManager;

    move-result-object p1

    invoke-interface {p1}, Lantlr/JavaCodeGeneratorPrintWriterManager;->finishOutput()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 183
    iput v4, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    return-void

    .line 184
    :cond_d
    :try_start_4
    invoke-interface {p1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lantlr/RuleSymbol;

    .line 185
    invoke-virtual {v2}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v5

    const-string v7, "mnextToken"

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_e

    add-int/lit8 v5, v0, 0x1

    .line 186
    invoke-virtual {p0, v2, v6, v0}, Lantlr/JavaCodeGenerator;->genRule(Lantlr/RuleSymbol;ZI)V

    move v0, v5

    .line 187
    :cond_e
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->exitIfError()V

    goto :goto_6

    .line 188
    :cond_f
    invoke-interface {p1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 189
    invoke-virtual {v0, v6}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v5, 0x22

    if-eq v2, v5, :cond_10

    goto/16 :goto_3

    .line 190
    :cond_10
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v2, v0}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    move-result-object v0

    .line 191
    instance-of v2, v0, Lantlr/StringLiteralSymbol;

    if-eqz v2, :cond_8

    .line 192
    check-cast v0, Lantlr/StringLiteralSymbol;

    .line 193
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v5, "literals.put(new ANTLRHashString("

    invoke-direct {v2, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, ", this), new Integer("

    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Lantlr/TokenSymbol;->getTokenType()I

    move-result v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v0, "));"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    goto/16 :goto_3

    :catchall_1
    move-exception p1

    .line 194
    iput v5, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 195
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 196
    :goto_7
    iput v4, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 197
    throw p1
.end method

.method public gen(Lantlr/OneOrMoreBlock;)V
    .locals 13

    .line 198
    const-string v0, "}"

    iget v1, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 199
    :try_start_0
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v2

    iput v2, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 200
    iget-boolean v2, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-eqz v2, :cond_0

    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, "gen+("

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v4, ")"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_5

    .line 201
    :cond_0
    :goto_0
    const-string v2, "{"

    const/16 v3, -0x3e7

    invoke-virtual {p0, v2, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 202
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->genBlockPreamble(Lantlr/AlternativeBlock;)V

    .line 203
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_1

    .line 204
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v4, "_cnt_"

    invoke-direct {v2, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_1

    .line 205
    :cond_1
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v4, "_cnt"

    invoke-direct {v2, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget v4, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    .line 206
    :goto_1
    new-instance v4, Ljava/lang/StringBuffer;

    const-string v5, "int "

    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, "=0;"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v4}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 207
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_2

    .line 208
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v4

    goto :goto_2

    .line 209
    :cond_2
    new-instance v4, Ljava/lang/StringBuffer;

    const-string v5, "_loop"

    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget v5, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    .line 210
    :goto_2
    new-instance v5, Ljava/lang/StringBuffer;

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-direct {v5, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v6, ":"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 211
    const-string v5, "do {"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 212
    iget v5, p0, Lantlr/CodeGenerator;->tabs:I

    const/4 v6, 0x1

    add-int/2addr v5, v6

    iput v5, p0, Lantlr/CodeGenerator;->tabs:I

    .line 213
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->genBlockInitAction(Lantlr/AlternativeBlock;)V

    .line 214
    iget-object v5, p0, Lantlr/JavaCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 215
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_3

    .line 216
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v7

    iput-object v7, p0, Lantlr/JavaCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 217
    :cond_3
    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v7, v7, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    invoke-interface {v7, p1}, Lantlr/LLkGrammarAnalyzer;->deterministic(Lantlr/OneOrMoreBlock;)Z

    .line 218
    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget v7, v7, Lantlr/Grammar;->maxk:I

    .line 219
    iget-boolean v8, p1, Lantlr/AlternativeBlock;->greedy:Z

    const/4 v9, 0x0

    if-nez v8, :cond_4

    .line 220
    iget v8, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    if-gt v8, v7, :cond_4

    .line 221
    iget-object v10, p1, Lantlr/BlockWithImpliedExitPath;->exitCache:[Lantlr/Lookahead;

    aget-object v8, v10, v8

    invoke-virtual {v8}, Lantlr/Lookahead;->containsEpsilon()Z

    move-result v8

    if-eqz v8, :cond_4

    .line 222
    iget v7, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    :goto_3
    const/4 v8, 0x1

    goto :goto_4

    .line 223
    :cond_4
    iget-boolean v8, p1, Lantlr/AlternativeBlock;->greedy:Z

    if-nez v8, :cond_5

    .line 224
    iget v8, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const v10, 0x7fffffff

    if-ne v8, v10, :cond_5

    goto :goto_3

    :cond_5
    const/4 v8, 0x0

    .line 225
    :goto_4
    const-string v10, "if ( "

    if-eqz v8, :cond_7

    .line 226
    :try_start_1
    iget-boolean v8, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-eqz v8, :cond_6

    .line 227
    sget-object v8, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v11, Ljava/lang/StringBuffer;

    const-string v12, "nongreedy (...)+ loop; exit depth is "

    invoke-direct {v11, v12}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 228
    iget v12, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    invoke-virtual {v11, v12}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v11}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v11

    .line 229
    invoke-virtual {v8, v11}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 230
    :cond_6
    iget-object v8, p1, Lantlr/BlockWithImpliedExitPath;->exitCache:[Lantlr/Lookahead;

    invoke-virtual {p0, v8, v7}, Lantlr/JavaCodeGenerator;->getLookaheadTestExpression([Lantlr/Lookahead;I)Ljava/lang/String;

    move-result-object v7

    .line 231
    const-string v8, "// nongreedy exit test"

    invoke-virtual {p0, v8, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 232
    new-instance v3, Ljava/lang/StringBuffer;

    invoke-direct {v3, v10}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v8, ">=1 && "

    invoke-virtual {v3, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v7, ") break "

    invoke-virtual {v3, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v7, ";"

    invoke-virtual {v3, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    const/16 v7, -0x378

    invoke-virtual {p0, v3, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 233
    :cond_7
    invoke-virtual {p0, p1, v9}, Lantlr/JavaCodeGenerator;->genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/JavaBlockFinishingInfo;

    move-result-object v3

    .line 234
    new-instance v7, Ljava/lang/StringBuffer;

    invoke-direct {v7, v10}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v8, ">=1 ) { break "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, "; } else {"

    invoke-virtual {v7, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v4, p0, Lantlr/JavaCodeGenerator;->throwNoViable:Ljava/lang/String;

    invoke-virtual {v7, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    .line 235
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result p1

    .line 236
    invoke-direct {p0, v3, v4, p1}, Lantlr/JavaCodeGenerator;->genBlockFinish(Lantlr/JavaBlockFinishingInfo;Ljava/lang/String;I)V

    .line 237
    new-instance p1, Ljava/lang/StringBuffer;

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {p1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v2, "++;"

    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 238
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v6

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 239
    const-string p1, "} while (true);"

    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 240
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 241
    iput-object v5, p0, Lantlr/JavaCodeGenerator;->currentASTResult:Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 242
    iput v1, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    return-void

    :goto_5
    iput v1, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 243
    throw p1
.end method

.method public gen(Lantlr/ParserGrammar;)V
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 244
    const-string v0, "protected "

    const-string v1, ");"

    const-string v2, "public "

    const-string v3, "  tokenNames = _tokenNames;"

    const-string v4, "}"

    const-string v5, ""

    iget v6, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    const/16 v7, -0x3e7

    .line 245
    :try_start_0
    iput v7, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 246
    iget-boolean v8, p1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v8, :cond_0

    .line 247
    new-instance v8, Lantlr/collections/impl/Vector;

    invoke-direct {v8}, Lantlr/collections/impl/Vector;-><init>()V

    iput-object v8, p0, Lantlr/JavaCodeGenerator;->semPreds:Lantlr/collections/impl/Vector;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_6

    .line 248
    :cond_0
    :goto_0
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->setGrammar(Lantlr/Grammar;)V

    .line 249
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of p1, p1, Lantlr/ParserGrammar;

    if-nez p1, :cond_1

    .line 250
    iget-object p1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const-string v8, "Internal error generating parser"

    invoke-virtual {p1, v8}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 251
    :cond_1
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->getPrintWriterManager()Lantlr/JavaCodeGeneratorPrintWriterManager;

    move-result-object p1

    iget-object v8, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    iget-object v9, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-interface {p1, v8, v9}, Lantlr/JavaCodeGeneratorPrintWriterManager;->setupOutput(Lantlr/Tool;Lantlr/Grammar;)Ljava/io/PrintWriter;

    move-result-object p1

    iput-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 252
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->buildAST:Z

    iput-boolean p1, p0, Lantlr/JavaCodeGenerator;->genAST:Z

    const/4 p1, 0x0

    .line 253
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 254
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->genHeader()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 255
    :try_start_1
    iget-object v8, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    invoke-virtual {v8, v5}, Lantlr/DefineGrammarSymbols;->getHeaderActionLine(Ljava/lang/String;)I

    move-result v8

    iput v8, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 256
    iget-object v8, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    invoke-virtual {v8, v5}, Lantlr/DefineGrammarSymbols;->getHeaderAction(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {p0, v8}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 257
    :try_start_2
    iput v7, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 258
    const-string v7, "import antlr.TokenBuffer;"

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 259
    const-string v7, "import antlr.TokenStreamException;"

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 260
    const-string v7, "import antlr.TokenStreamIOException;"

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 261
    const-string v7, "import antlr.ANTLRException;"

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 262
    new-instance v7, Ljava/lang/StringBuffer;

    const-string v8, "import antlr."

    invoke-direct {v7, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v8}, Lantlr/Grammar;->getSuperClass()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v8, ";"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 263
    const-string v7, "import antlr.Token;"

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 264
    const-string v7, "import antlr.TokenStream;"

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 265
    const-string v7, "import antlr.RecognitionException;"

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 266
    const-string v7, "import antlr.NoViableAltException;"

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 267
    const-string v7, "import antlr.MismatchedTokenException;"

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 268
    const-string v7, "import antlr.SemanticException;"

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 269
    const-string v7, "import antlr.ParserSharedInputState;"

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 270
    const-string v7, "import antlr.collections.impl.BitSet;"

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 271
    iget-boolean v7, p0, Lantlr/JavaCodeGenerator;->genAST:Z

    if-eqz v7, :cond_2

    .line 272
    const-string v7, "import antlr.collections.AST;"

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 273
    const-string v7, "import java.util.Hashtable;"

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 274
    const-string v7, "import antlr.ASTFactory;"

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 275
    const-string v7, "import antlr.ASTPair;"

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 276
    const-string v7, "import antlr.collections.impl.ASTArray;"

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 277
    :cond_2
    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v7, v7, Lantlr/Grammar;->preambleAction:Lantlr/Token;

    invoke-virtual {v7}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 278
    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v7, v7, Lantlr/Grammar;->superClass:Ljava/lang/String;

    if-eqz v7, :cond_3

    goto :goto_1

    .line 279
    :cond_3
    new-instance v7, Ljava/lang/StringBuffer;

    const-string v8, "antlr."

    invoke-direct {v7, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v8}, Lantlr/Grammar;->getSuperClass()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v7

    .line 280
    :goto_1
    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v8, v8, Lantlr/Grammar;->comment:Ljava/lang/String;

    if-eqz v8, :cond_4

    .line 281
    invoke-virtual {p0, v8}, Lantlr/JavaCodeGenerator;->_println(Ljava/lang/String;)V

    .line 282
    :cond_4
    const-string v8, "public"

    .line 283
    iget-object v9, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v9, v9, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    const-string v10, "classHeaderPrefix"

    invoke-virtual {v9, v10}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lantlr/Token;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 284
    const-string v10, "\""

    if-eqz v9, :cond_5

    .line 285
    :try_start_3
    invoke-virtual {v9}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v10, v10}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_5

    move-object v8, v9

    .line 286
    :cond_5
    new-instance v9, Ljava/lang/StringBuffer;

    invoke-direct {v9, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v8, " "

    invoke-virtual {v9, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {p0, v8}, Lantlr/JavaCodeGenerator;->print(Ljava/lang/String;)V

    .line 287
    new-instance v8, Ljava/lang/StringBuffer;

    const-string v9, "class "

    invoke-direct {v8, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v9, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v9}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v9, " extends "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v8, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->print(Ljava/lang/String;)V

    .line 288
    new-instance v7, Ljava/lang/StringBuffer;

    const-string v8, "       implements "

    invoke-direct {v7, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v8, v8, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v8}, Lantlr/TokenManager;->getName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v8, Lantlr/CodeGenerator;->TokenTypesFileSuffix:Ljava/lang/String;

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 289
    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v7, v7, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    const-string v8, "classHeaderSuffix"

    invoke-virtual {v7, v8}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lantlr/Token;

    if-eqz v7, :cond_6

    .line 290
    invoke-virtual {v7}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v10, v10}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_6

    .line 291
    new-instance v8, Ljava/lang/StringBuffer;

    const-string v9, ", "

    invoke-direct {v8, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->print(Ljava/lang/String;)V

    .line 292
    :cond_6
    const-string v7, " {"

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 293
    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v7, v7, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v7, :cond_9

    .line 294
    const-string v7, "private static final String _ruleNames[] = {"

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 295
    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v7, v7, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {v7}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object v7

    .line 296
    :cond_7
    :goto_2
    invoke-interface {v7}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v8

    if-nez v8, :cond_8

    .line 297
    const-string v7, "};"

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_3

    .line 298
    :cond_8
    invoke-interface {v7}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lantlr/GrammarSymbol;

    .line 299
    instance-of v9, v8, Lantlr/RuleSymbol;

    if-eqz v9, :cond_7

    .line 300
    new-instance v9, Ljava/lang/StringBuffer;

    const-string v10, "  \""

    invoke-direct {v9, v10}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    check-cast v8, Lantlr/RuleSymbol;

    invoke-virtual {v8}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v9, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v8, "\","

    invoke-virtual {v9, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {p0, v8}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_2

    .line 301
    :cond_9
    :goto_3
    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v7, v7, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    invoke-virtual {v7}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v7

    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v8, v8, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    invoke-virtual {v8}, Lantlr/Token;->getLine()I

    move-result v8

    iget-object v9, p0, Lantlr/JavaCodeGenerator;->currentRule:Lantlr/RuleBlock;

    const/4 v10, 0x0

    invoke-virtual {p0, v7, v8, v9, v10}, Lantlr/JavaCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    move-result-object v7

    .line 302
    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v8, v8, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    invoke-virtual {v8}, Lantlr/Token;->getLine()I

    move-result v8

    .line 303
    invoke-virtual {p0, v7, v8}, Lantlr/JavaCodeGenerator;->print(Ljava/lang/String;I)V

    .line 304
    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 305
    new-instance v7, Ljava/lang/StringBuffer;

    invoke-direct {v7, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v8}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v8, "(TokenBuffer tokenBuf, int k) {"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 306
    const-string v7, "  super(tokenBuf,k);"

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 307
    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 308
    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v7, v7, Lantlr/Grammar;->debuggingOutput:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    const-string v8, "  semPredNames = _semPredNames;"

    const-string v9, "  ruleNames  = _ruleNames;"

    if-eqz v7, :cond_a

    .line 309
    :try_start_4
    invoke-virtual {p0, v9}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 310
    invoke-virtual {p0, v8}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 311
    const-string v7, "  setupDebugging(tokenBuf);"

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 312
    :cond_a
    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v7, v7, Lantlr/Grammar;->buildAST:Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    const-string v10, "  astFactory = new ASTFactory(getTokenTypeToASTClassMap());"

    const-string v11, "  buildTokenTypeASTClassMap();"

    if-eqz v7, :cond_b

    .line 313
    :try_start_5
    invoke-virtual {p0, v11}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 314
    invoke-virtual {p0, v10}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 315
    :cond_b
    invoke-virtual {p0, v4}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 316
    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 317
    new-instance v7, Ljava/lang/StringBuffer;

    invoke-direct {v7, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v12, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v12}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v7, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v12, "(TokenBuffer tokenBuf) {"

    invoke-virtual {v7, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 318
    new-instance v7, Ljava/lang/StringBuffer;

    const-string v12, "  this(tokenBuf,"

    invoke-direct {v7, v12}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v12, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget v12, v12, Lantlr/Grammar;->maxk:I

    invoke-virtual {v7, v12}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v7, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 319
    invoke-virtual {p0, v4}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 320
    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 321
    new-instance v7, Ljava/lang/StringBuffer;

    invoke-direct {v7, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v0}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v0, "(TokenStream lexer, int k) {"

    invoke-virtual {v7, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 322
    const-string v0, "  super(lexer,k);"

    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 323
    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 324
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v0, v0, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v0, :cond_c

    .line 325
    invoke-virtual {p0, v9}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 326
    invoke-virtual {p0, v8}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 327
    const-string v0, "  setupDebugging(lexer);"

    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 328
    :cond_c
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v0, v0, Lantlr/Grammar;->buildAST:Z

    if-eqz v0, :cond_d

    .line 329
    invoke-virtual {p0, v11}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 330
    invoke-virtual {p0, v10}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 331
    :cond_d
    invoke-virtual {p0, v4}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 332
    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 333
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v7}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v0, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v7, "(TokenStream lexer) {"

    invoke-virtual {v0, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 334
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v7, "  this(lexer,"

    invoke-direct {v0, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget v7, v7, Lantlr/Grammar;->maxk:I

    invoke-virtual {v0, v7}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 335
    invoke-virtual {p0, v4}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 336
    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 337
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v2}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "(ParserSharedInputState state) {"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 338
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v2, "  super(state,"

    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget v2, v2, Lantlr/Grammar;->maxk:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 339
    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 340
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v0, v0, Lantlr/Grammar;->buildAST:Z

    if-eqz v0, :cond_e

    .line 341
    invoke-virtual {p0, v11}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 342
    invoke-virtual {p0, v10}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 343
    :cond_e
    invoke-virtual {p0, v4}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 344
    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 345
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v0, v0, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {v0}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object v0

    const/4 v1, 0x0

    .line 346
    :goto_4
    invoke-interface {v0}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v2

    if-nez v2, :cond_11

    .line 347
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->genTokenStrings()V

    .line 348
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->buildAST:Z

    if-eqz p1, :cond_f

    .line 349
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->genTokenASTNodeMap()V

    .line 350
    :cond_f
    iget-object p1, p0, Lantlr/CodeGenerator;->bitsetsUsed:Lantlr/collections/impl/Vector;

    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v0, v0, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v0}, Lantlr/TokenManager;->maxTokenType()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lantlr/JavaCodeGenerator;->genBitsets(Lantlr/collections/impl/Vector;I)V

    .line 351
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz p1, :cond_10

    .line 352
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->genSemPredMap()V

    .line 353
    :cond_10
    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 354
    invoke-virtual {p0, v4}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 355
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->getPrintWriterManager()Lantlr/JavaCodeGeneratorPrintWriterManager;

    move-result-object p1

    invoke-interface {p1}, Lantlr/JavaCodeGeneratorPrintWriterManager;->finishOutput()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 356
    iput v6, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    return-void

    .line 357
    :cond_11
    :try_start_6
    invoke-interface {v0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lantlr/GrammarSymbol;

    .line 358
    instance-of v3, v2, Lantlr/RuleSymbol;

    if-eqz v3, :cond_13

    .line 359
    check-cast v2, Lantlr/RuleSymbol;

    .line 360
    iget-object v3, v2, Lantlr/RuleSymbol;->references:Lantlr/collections/impl/Vector;

    invoke-virtual {v3}, Lantlr/collections/impl/Vector;->size()I

    move-result v3

    if-nez v3, :cond_12

    const/4 v3, 0x1

    goto :goto_5

    :cond_12
    const/4 v3, 0x0

    :goto_5
    add-int/lit8 v7, v1, 0x1

    invoke-virtual {p0, v2, v3, v1}, Lantlr/JavaCodeGenerator;->genRule(Lantlr/RuleSymbol;ZI)V

    move v1, v7

    .line 361
    :cond_13
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->exitIfError()V

    goto :goto_4

    :catchall_1
    move-exception p1

    .line 362
    iput v7, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 363
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 364
    :goto_6
    iput v6, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 365
    throw p1
.end method

.method public gen(Lantlr/RuleRefElement;)V
    .locals 7

    .line 366
    iget v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 367
    :try_start_0
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v1

    iput v1, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 368
    iget-boolean v1, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-eqz v1, :cond_0

    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v2, Ljava/lang/StringBuffer;

    const-string v3, "genRR("

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v3, ")"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    .line 369
    :cond_0
    :goto_0
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lantlr/Grammar;->getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;

    move-result-object v1

    check-cast v1, Lantlr/RuleSymbol;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 370
    const-string v2, "Rule \'"

    if-eqz v1, :cond_11

    :try_start_1
    invoke-virtual {v1}, Lantlr/RuleSymbol;->isDefined()Z

    move-result v3

    if-nez v3, :cond_1

    goto/16 :goto_3

    .line 371
    :cond_1
    invoke-direct {p0, p1}, Lantlr/JavaCodeGenerator;->genErrorTryForElement(Lantlr/AlternativeElement;)V

    .line 372
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v3, v3, Lantlr/TreeWalkerGrammar;

    if-eqz v3, :cond_2

    .line 373
    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_2

    .line 374
    iget v3, p0, Lantlr/JavaCodeGenerator;->syntacticPredLevel:I

    if-nez v3, :cond_2

    .line 375
    new-instance v3, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v4, " = _t==ASTNULL ? null : "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v4, p0, Lantlr/JavaCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, ";"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 376
    :cond_2
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v3, v3, Lantlr/LexerGrammar;

    const/4 v4, 0x3

    if-eqz v3, :cond_4

    iget-boolean v3, p0, Lantlr/JavaCodeGenerator;->saveText:Z

    if-eqz v3, :cond_3

    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v3

    if-ne v3, v4, :cond_4

    .line 377
    :cond_3
    const-string v3, "_saveIndex=text.length();"

    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 378
    :cond_4
    invoke-virtual {p0}, Lantlr/CodeGenerator;->printTabs()V

    .line 379
    iget-object v3, p1, Lantlr/RuleRefElement;->idAssign:Ljava/lang/String;

    if-eqz v3, :cond_6

    .line 380
    iget-object v1, v1, Lantlr/RuleSymbol;->block:Lantlr/RuleBlock;

    iget-object v1, v1, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    if-nez v1, :cond_5

    .line 381
    iget-object v1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    new-instance v3, Ljava/lang/StringBuffer;

    invoke-direct {v3, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "\' has no return type"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v3}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v5

    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    move-result v6

    invoke-virtual {v1, v2, v3, v5, v6}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 382
    :cond_5
    new-instance v1, Ljava/lang/StringBuffer;

    iget-object v2, p1, Lantlr/RuleRefElement;->idAssign:Ljava/lang/String;

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v2, "="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    goto :goto_1

    .line 383
    :cond_6
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v3, v3, Lantlr/LexerGrammar;

    if-nez v3, :cond_7

    iget v3, p0, Lantlr/JavaCodeGenerator;->syntacticPredLevel:I

    if-nez v3, :cond_7

    iget-object v1, v1, Lantlr/RuleSymbol;->block:Lantlr/RuleBlock;

    iget-object v1, v1, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    if-eqz v1, :cond_7

    .line 384
    iget-object v1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    new-instance v3, Ljava/lang/StringBuffer;

    invoke-direct {v3, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "\' returns a value"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v3}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v5

    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    move-result v6

    invoke-virtual {v1, v2, v3, v5, v6}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 385
    :cond_7
    :goto_1
    invoke-direct {p0, p1}, Lantlr/JavaCodeGenerator;->GenRuleInvocation(Lantlr/RuleRefElement;)V

    .line 386
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v1, v1, Lantlr/LexerGrammar;

    if-eqz v1, :cond_9

    iget-boolean v1, p0, Lantlr/JavaCodeGenerator;->saveText:Z

    if-eqz v1, :cond_8

    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v1

    if-ne v1, v4, :cond_9

    .line 387
    :cond_8
    const-string v1, "text.setLength(_saveIndex);"

    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 388
    :cond_9
    iget v1, p0, Lantlr/JavaCodeGenerator;->syntacticPredLevel:I

    if-nez v1, :cond_10

    .line 389
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v2, v1, Lantlr/Grammar;->hasSyntacticPredicate:Z

    if-eqz v2, :cond_b

    .line 390
    iget-boolean v1, v1, Lantlr/Grammar;->buildAST:Z

    if-eqz v1, :cond_a

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_b

    .line 391
    :cond_a
    iget-boolean v1, p0, Lantlr/JavaCodeGenerator;->genAST:Z

    if-eqz v1, :cond_b

    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 392
    :cond_b
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v1, v1, Lantlr/Grammar;->buildAST:Z

    if-eqz v1, :cond_c

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_c

    .line 393
    new-instance v1, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v2, "_AST = ("

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v2, p0, Lantlr/JavaCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, ")returnAST;"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 394
    :cond_c
    iget-boolean v1, p0, Lantlr/JavaCodeGenerator;->genAST:Z

    if-eqz v1, :cond_f

    .line 395
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v1

    const/4 v2, 0x1

    if-eq v1, v2, :cond_e

    const/4 v2, 0x2

    if-eq v1, v2, :cond_d

    goto :goto_2

    .line 396
    :cond_d
    iget-object v1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const-string v2, "Internal: encountered ^ after rule reference"

    invoke-virtual {v1, v2}, Lantlr/Tool;->error(Ljava/lang/String;)V

    goto :goto_2

    .line 397
    :cond_e
    const-string v1, "astFactory.addASTChild(currentAST, returnAST);"

    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 398
    :cond_f
    :goto_2
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v1, v1, Lantlr/LexerGrammar;

    if-eqz v1, :cond_10

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_10

    .line 399
    new-instance v1, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v2, "=_returnToken;"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 400
    :cond_10
    invoke-direct {p0, p1}, Lantlr/JavaCodeGenerator;->genErrorCatchForElement(Lantlr/AlternativeElement;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 401
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    return-void

    .line 402
    :cond_11
    :goto_3
    :try_start_2
    iget-object v1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    new-instance v3, Ljava/lang/StringBuffer;

    invoke-direct {v3, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "\' is not defined"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v3}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v4

    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    move-result p1

    invoke-virtual {v1, v2, v3, v4, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 403
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    return-void

    :goto_4
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 404
    throw p1
.end method

.method public gen(Lantlr/StringLiteralElement;)V
    .locals 3

    .line 405
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "genString("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 406
    :cond_0
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    iget v0, p0, Lantlr/JavaCodeGenerator;->syntacticPredLevel:I

    if-nez v0, :cond_1

    .line 407
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/JavaCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ";"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 408
    :cond_1
    invoke-direct {p0, p1}, Lantlr/JavaCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 409
    iget-boolean v0, p0, Lantlr/JavaCodeGenerator;->saveText:Z

    if-eqz v0, :cond_2

    .line 410
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_2

    goto :goto_0

    :cond_2
    const/4 v2, 0x0

    :goto_0
    iput-boolean v2, p0, Lantlr/JavaCodeGenerator;->saveText:Z

    .line 411
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->genMatch(Lantlr/GrammarAtom;)V

    .line 412
    iput-boolean v0, p0, Lantlr/JavaCodeGenerator;->saveText:Z

    .line 413
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/TreeWalkerGrammar;

    if-eqz v0, :cond_3

    .line 414
    const-string v0, "_t = _t.getNextSibling();"

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result p1

    invoke-virtual {p0, v0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    :cond_3
    return-void
.end method

.method public gen(Lantlr/TokenRangeElement;)V
    .locals 2

    .line 415
    invoke-direct {p0, p1}, Lantlr/JavaCodeGenerator;->genErrorTryForElement(Lantlr/AlternativeElement;)V

    .line 416
    invoke-virtual {p1}, Lantlr/TokenRangeElement;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    iget v0, p0, Lantlr/JavaCodeGenerator;->syntacticPredLevel:I

    if-nez v0, :cond_0

    .line 417
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/TokenRangeElement;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/JavaCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ";"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 418
    :cond_0
    invoke-direct {p0, p1}, Lantlr/JavaCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 419
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "matchRange("

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v1, p1, Lantlr/TokenRangeElement;->beginText:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ","

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p1, Lantlr/TokenRangeElement;->endText:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ");"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 420
    invoke-direct {p0, p1}, Lantlr/JavaCodeGenerator;->genErrorCatchForElement(Lantlr/AlternativeElement;)V

    return-void
.end method

.method public gen(Lantlr/TokenRefElement;)V
    .locals 3

    .line 421
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "genTokenRef("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 422
    :cond_0
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/LexerGrammar;

    if-eqz v0, :cond_1

    .line 423
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const-string v1, "Token reference found in lexer"

    invoke-virtual {v0, v1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 424
    :cond_1
    invoke-direct {p0, p1}, Lantlr/JavaCodeGenerator;->genErrorTryForElement(Lantlr/AlternativeElement;)V

    .line 425
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    iget v0, p0, Lantlr/JavaCodeGenerator;->syntacticPredLevel:I

    if-nez v0, :cond_2

    .line 426
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/JavaCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ";"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 427
    :cond_2
    invoke-direct {p0, p1}, Lantlr/JavaCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 428
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->genMatch(Lantlr/GrammarAtom;)V

    .line 429
    invoke-direct {p0, p1}, Lantlr/JavaCodeGenerator;->genErrorCatchForElement(Lantlr/AlternativeElement;)V

    .line 430
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/TreeWalkerGrammar;

    if-eqz v0, :cond_3

    .line 431
    const-string v0, "_t = _t.getNextSibling();"

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result p1

    invoke-virtual {p0, v0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    :cond_3
    return-void
.end method

.method public gen(Lantlr/TreeElement;)V
    .locals 7

    .line 432
    iget v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 433
    :try_start_0
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v1

    iput v1, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 434
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "AST __t"

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget v2, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, " = _t;"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 435
    iget-object v1, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 436
    new-instance v1, Ljava/lang/StringBuffer;

    iget-object v2, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v2}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v2, " = _t==ASTNULL ? null :("

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v2, p0, Lantlr/JavaCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, ")_t;"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v2}, Lantlr/GrammarElement;->getLine()I

    move-result v2

    invoke-virtual {p0, v1, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    .line 437
    :cond_0
    :goto_0
    iget-object v1, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v1

    const/4 v2, 0x3

    const/4 v3, 0x1

    if-ne v1, v2, :cond_1

    .line 438
    iget-object v1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const-string v2, "Suffixing a root node with \'!\' is not implemented"

    .line 439
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v4}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v5

    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    move-result v6

    .line 440
    invoke-virtual {v1, v2, v4, v5, v6}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 441
    iget-object v1, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v1, v3}, Lantlr/AlternativeElement;->setAutoGenType(I)V

    .line 442
    :cond_1
    iget-object v1, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v1

    const/4 v2, 0x2

    if-ne v1, v2, :cond_2

    .line 443
    iget-object v1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const-string v2, "Suffixing a root node with \'^\' is redundant; already a root"

    .line 444
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v4}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v5

    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    move-result v6

    .line 445
    invoke-virtual {v1, v2, v4, v5, v6}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 446
    iget-object v1, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v1, v3}, Lantlr/AlternativeElement;->setAutoGenType(I)V

    .line 447
    :cond_2
    iget-object v1, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-direct {p0, v1}, Lantlr/JavaCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 448
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v1, v1, Lantlr/Grammar;->buildAST:Z

    if-eqz v1, :cond_3

    .line 449
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "ASTPair __currentAST"

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget v2, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, " = currentAST.copy();"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 450
    const-string v1, "currentAST.root = currentAST.child;"

    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 451
    const-string v1, "currentAST.child = null;"

    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 452
    :cond_3
    iget-object v1, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    instance-of v2, v1, Lantlr/WildcardElement;

    if-eqz v2, :cond_4

    .line 453
    const-string v2, "if ( _t==null ) throw new MismatchedTokenException();"

    invoke-virtual {v1}, Lantlr/GrammarElement;->getLine()I

    move-result v1

    invoke-virtual {p0, v2, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    goto :goto_1

    .line 454
    :cond_4
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->genMatch(Lantlr/GrammarAtom;)V

    .line 455
    :goto_1
    const-string v1, "_t = _t.getFirstChild();"

    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    const/4 v1, 0x0

    .line 456
    :goto_2
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getAlternatives()Lantlr/collections/impl/Vector;

    move-result-object v2

    invoke-virtual {v2}, Lantlr/collections/impl/Vector;->size()I

    move-result v2

    if-lt v1, v2, :cond_6

    .line 457
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v1, v1, Lantlr/Grammar;->buildAST:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v2, ";"

    if-eqz v1, :cond_5

    .line 458
    :try_start_1
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v3, "currentAST = __currentAST"

    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget v3, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 459
    :cond_5
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v3, "_t = __t"

    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget p1, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 460
    const-string p1, "_t = _t.getNextSibling();"

    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 461
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    return-void

    .line 462
    :cond_6
    :try_start_2
    invoke-virtual {p1, v1}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    move-result-object v2

    .line 463
    iget-object v2, v2, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    :goto_3
    if-nez v2, :cond_7

    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    .line 464
    :cond_7
    invoke-virtual {v2}, Lantlr/GrammarElement;->generate()V

    .line 465
    iget-object v2, v2, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_3

    .line 466
    :goto_4
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 467
    throw p1
.end method

.method public gen(Lantlr/TreeWalkerGrammar;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 468
    const-string v0, "}"

    const-string v1, ""

    iget v2, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    const/16 v3, -0x3e7

    .line 469
    :try_start_0
    iput v3, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 470
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->setGrammar(Lantlr/Grammar;)V

    .line 471
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of p1, p1, Lantlr/TreeWalkerGrammar;

    if-nez p1, :cond_0

    .line 472
    iget-object p1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const-string v4, "Internal error generating tree-walker"

    invoke-virtual {p1, v4}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    .line 473
    :cond_0
    :goto_0
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->getPrintWriterManager()Lantlr/JavaCodeGeneratorPrintWriterManager;

    move-result-object p1

    iget-object v4, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-interface {p1, v4, v5}, Lantlr/JavaCodeGeneratorPrintWriterManager;->setupOutput(Lantlr/Tool;Lantlr/Grammar;)Ljava/io/PrintWriter;

    move-result-object p1

    iput-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 474
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->buildAST:Z

    iput-boolean p1, p0, Lantlr/JavaCodeGenerator;->genAST:Z

    const/4 p1, 0x0

    .line 475
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 476
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->genHeader()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 477
    :try_start_1
    iget-object v4, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    invoke-virtual {v4, v1}, Lantlr/DefineGrammarSymbols;->getHeaderActionLine(Ljava/lang/String;)I

    move-result v4

    iput v4, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 478
    iget-object v4, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    invoke-virtual {v4, v1}, Lantlr/DefineGrammarSymbols;->getHeaderAction(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v4}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 479
    :try_start_2
    iput v3, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 480
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, "import antlr."

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v4}, Lantlr/Grammar;->getSuperClass()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, ";"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 481
    const-string v3, "import antlr.Token;"

    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 482
    const-string v3, "import antlr.collections.AST;"

    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 483
    const-string v3, "import antlr.RecognitionException;"

    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 484
    const-string v3, "import antlr.ANTLRException;"

    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 485
    const-string v3, "import antlr.NoViableAltException;"

    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 486
    const-string v3, "import antlr.MismatchedTokenException;"

    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 487
    const-string v3, "import antlr.SemanticException;"

    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 488
    const-string v3, "import antlr.collections.impl.BitSet;"

    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 489
    const-string v3, "import antlr.ASTPair;"

    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 490
    const-string v3, "import antlr.collections.impl.ASTArray;"

    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 491
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->preambleAction:Lantlr/Token;

    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 492
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->superClass:Ljava/lang/String;

    if-eqz v3, :cond_1

    goto :goto_1

    .line 493
    :cond_1
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, "antlr."

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v4}, Lantlr/Grammar;->getSuperClass()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    .line 494
    :goto_1
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 495
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v4, Lantlr/Grammar;->comment:Ljava/lang/String;

    if-eqz v4, :cond_2

    .line 496
    invoke-virtual {p0, v4}, Lantlr/JavaCodeGenerator;->_println(Ljava/lang/String;)V

    .line 497
    :cond_2
    const-string v4, "public"

    .line 498
    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v5, v5, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    const-string v6, "classHeaderPrefix"

    invoke-virtual {v5, v6}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lantlr/Token;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 499
    const-string v6, "\""

    if-eqz v5, :cond_3

    .line 500
    :try_start_3
    invoke-virtual {v5}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v6, v6}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_3

    move-object v4, v5

    .line 501
    :cond_3
    new-instance v5, Ljava/lang/StringBuffer;

    invoke-direct {v5, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v4, " "

    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v4}, Lantlr/JavaCodeGenerator;->print(Ljava/lang/String;)V

    .line 502
    new-instance v4, Ljava/lang/StringBuffer;

    const-string v5, "class "

    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v5}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, " extends "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->print(Ljava/lang/String;)V

    .line 503
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, "       implements "

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v4, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v4}, Lantlr/TokenManager;->getName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v4, Lantlr/CodeGenerator;->TokenTypesFileSuffix:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 504
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    const-string v4, "classHeaderSuffix"

    invoke-virtual {v3, v4}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lantlr/Token;

    if-eqz v3, :cond_4

    .line 505
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v6, v6}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_4

    .line 506
    new-instance v4, Ljava/lang/StringBuffer;

    const-string v5, ", "

    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->print(Ljava/lang/String;)V

    .line 507
    :cond_4
    const-string v3, " {"

    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 508
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v4, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    invoke-virtual {v4}, Lantlr/Token;->getLine()I

    move-result v4

    iget-object v5, p0, Lantlr/JavaCodeGenerator;->currentRule:Lantlr/RuleBlock;

    const/4 v6, 0x0

    invoke-virtual {p0, v3, v4, v5, v6}, Lantlr/JavaCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    move-result-object v3

    .line 509
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v4, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    invoke-virtual {v4}, Lantlr/Token;->getLine()I

    move-result v4

    .line 510
    invoke-virtual {p0, v3, v4}, Lantlr/JavaCodeGenerator;->print(Ljava/lang/String;I)V

    .line 511
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, "public "

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v4}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, "() {"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 512
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    const/4 v4, 0x1

    add-int/2addr v3, v4

    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 513
    const-string v3, "tokenNames = _tokenNames;"

    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 514
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v3, v4

    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 515
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 516
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 517
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {v3}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object v3

    const/4 v5, 0x0

    .line 518
    :goto_2
    invoke-interface {v3}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v6

    if-nez v6, :cond_5

    .line 519
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->genTokenStrings()V

    .line 520
    iget-object p1, p0, Lantlr/CodeGenerator;->bitsetsUsed:Lantlr/collections/impl/Vector;

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v3}, Lantlr/TokenManager;->maxTokenType()I

    move-result v3

    invoke-virtual {p0, p1, v3}, Lantlr/JavaCodeGenerator;->genBitsets(Lantlr/collections/impl/Vector;I)V

    .line 521
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 522
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 523
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->getPrintWriterManager()Lantlr/JavaCodeGeneratorPrintWriterManager;

    move-result-object p1

    invoke-interface {p1}, Lantlr/JavaCodeGeneratorPrintWriterManager;->finishOutput()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 524
    iput v2, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    return-void

    .line 525
    :cond_5
    :try_start_4
    invoke-interface {v3}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lantlr/GrammarSymbol;

    .line 526
    instance-of v7, v6, Lantlr/RuleSymbol;

    if-eqz v7, :cond_7

    .line 527
    check-cast v6, Lantlr/RuleSymbol;

    .line 528
    iget-object v7, v6, Lantlr/RuleSymbol;->references:Lantlr/collections/impl/Vector;

    invoke-virtual {v7}, Lantlr/collections/impl/Vector;->size()I

    move-result v7

    if-nez v7, :cond_6

    const/4 v7, 0x1

    goto :goto_3

    :cond_6
    const/4 v7, 0x0

    :goto_3
    add-int/lit8 v8, v5, 0x1

    invoke-virtual {p0, v6, v7, v5}, Lantlr/JavaCodeGenerator;->genRule(Lantlr/RuleSymbol;ZI)V

    move v5, v8

    .line 529
    :cond_7
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->exitIfError()V

    goto :goto_2

    :catchall_1
    move-exception p1

    .line 530
    iput v3, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 531
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 532
    :goto_4
    iput v2, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 533
    throw p1
.end method

.method public gen(Lantlr/WildcardElement;)V
    .locals 3

    .line 534
    iget v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 535
    :try_start_0
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v1

    iput v1, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 536
    invoke-virtual {p1}, Lantlr/WildcardElement;->getLabel()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    iget v1, p0, Lantlr/JavaCodeGenerator;->syntacticPredLevel:I

    if-nez v1, :cond_0

    .line 537
    new-instance v1, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/WildcardElement;->getLabel()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v2, " = "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v2, p0, Lantlr/JavaCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, ";"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    .line 538
    :cond_0
    :goto_0
    invoke-direct {p0, p1}, Lantlr/JavaCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 539
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v2, v1, Lantlr/TreeWalkerGrammar;

    if-eqz v2, :cond_1

    .line 540
    const-string p1, "if ( _t==null ) throw new MismatchedTokenException();"

    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_1

    .line 541
    :cond_1
    instance-of v2, v1, Lantlr/LexerGrammar;

    if-eqz v2, :cond_5

    .line 542
    instance-of v1, v1, Lantlr/LexerGrammar;

    const/4 v2, 0x3

    if-eqz v1, :cond_3

    .line 543
    iget-boolean v1, p0, Lantlr/JavaCodeGenerator;->saveText:Z

    if-eqz v1, :cond_2

    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v1

    if-ne v1, v2, :cond_3

    .line 544
    :cond_2
    const-string v1, "_saveIndex=text.length();"

    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 545
    :cond_3
    const-string v1, "matchNot(EOF_CHAR);"

    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 546
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v1, v1, Lantlr/LexerGrammar;

    if-eqz v1, :cond_6

    .line 547
    iget-boolean v1, p0, Lantlr/JavaCodeGenerator;->saveText:Z

    if-eqz v1, :cond_4

    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result p1

    if-ne p1, v2, :cond_6

    .line 548
    :cond_4
    const-string p1, "text.setLength(_saveIndex);"

    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_1

    .line 549
    :cond_5
    new-instance p1, Ljava/lang/StringBuffer;

    const-string v1, "matchNot("

    invoke-direct {p1, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const/4 v1, 0x1

    invoke-direct {p0, v1}, Lantlr/JavaCodeGenerator;->getValueString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ");"

    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 550
    :cond_6
    :goto_1
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of p1, p1, Lantlr/TreeWalkerGrammar;

    if-eqz p1, :cond_7

    .line 551
    const-string p1, "_t = _t.getNextSibling();"

    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 552
    :cond_7
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    return-void

    :goto_2
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 553
    throw p1
.end method

.method public gen(Lantlr/ZeroOrMoreBlock;)V
    .locals 10

    .line 554
    iget v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 555
    :try_start_0
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v1

    iput v1, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 556
    iget-boolean v1, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-eqz v1, :cond_0

    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v2, Ljava/lang/StringBuffer;

    const-string v3, "gen*("

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v3, ")"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    .line 557
    :cond_0
    :goto_0
    const-string v1, "{"

    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 558
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->genBlockPreamble(Lantlr/AlternativeBlock;)V

    .line 559
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1

    .line 560
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    .line 561
    :cond_1
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "_loop"

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget v2, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    .line 562
    :goto_1
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v3, ":"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 563
    const-string v2, "do {"

    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 564
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    const/4 v3, 0x1

    add-int/2addr v2, v3

    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 565
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->genBlockInitAction(Lantlr/AlternativeBlock;)V

    .line 566
    iget-object v2, p0, Lantlr/JavaCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 567
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_2

    .line 568
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, Lantlr/JavaCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 569
    :cond_2
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v4, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    invoke-interface {v4, p1}, Lantlr/LLkGrammarAnalyzer;->deterministic(Lantlr/ZeroOrMoreBlock;)Z

    .line 570
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget v4, v4, Lantlr/Grammar;->maxk:I

    .line 571
    iget-boolean v5, p1, Lantlr/AlternativeBlock;->greedy:Z

    const/4 v6, 0x0

    if-nez v5, :cond_3

    .line 572
    iget v5, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    if-gt v5, v4, :cond_3

    .line 573
    iget-object v7, p1, Lantlr/BlockWithImpliedExitPath;->exitCache:[Lantlr/Lookahead;

    aget-object v5, v7, v5

    invoke-virtual {v5}, Lantlr/Lookahead;->containsEpsilon()Z

    move-result v5

    if-eqz v5, :cond_3

    .line 574
    iget v4, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    :goto_2
    const/4 v5, 0x1

    goto :goto_3

    .line 575
    :cond_3
    iget-boolean v5, p1, Lantlr/AlternativeBlock;->greedy:Z

    if-nez v5, :cond_4

    .line 576
    iget v5, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const v7, 0x7fffffff

    if-ne v5, v7, :cond_4

    goto :goto_2

    :cond_4
    const/4 v5, 0x0

    .line 577
    :goto_3
    const-string v7, ";"

    if-eqz v5, :cond_6

    .line 578
    :try_start_1
    iget-boolean v5, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-eqz v5, :cond_5

    .line 579
    sget-object v5, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v8, Ljava/lang/StringBuffer;

    const-string v9, "nongreedy (...)* loop; exit depth is "

    invoke-direct {v8, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 580
    iget v9, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v8

    .line 581
    invoke-virtual {v5, v8}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 582
    :cond_5
    iget-object v5, p1, Lantlr/BlockWithImpliedExitPath;->exitCache:[Lantlr/Lookahead;

    invoke-virtual {p0, v5, v4}, Lantlr/JavaCodeGenerator;->getLookaheadTestExpression([Lantlr/Lookahead;I)Ljava/lang/String;

    move-result-object v4

    .line 583
    const-string v5, "// nongreedy exit test"

    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 584
    new-instance v5, Ljava/lang/StringBuffer;

    const-string v8, "if ("

    invoke-direct {v5, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, ") break "

    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v4}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 585
    :cond_6
    invoke-virtual {p0, p1, v6}, Lantlr/JavaCodeGenerator;->genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/JavaBlockFinishingInfo;

    move-result-object v4

    .line 586
    new-instance v5, Ljava/lang/StringBuffer;

    const-string v6, "break "

    invoke-direct {v5, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result p1

    invoke-direct {p0, v4, v1, p1}, Lantlr/JavaCodeGenerator;->genBlockFinish(Lantlr/JavaBlockFinishingInfo;Ljava/lang/String;I)V

    .line 587
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v3

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 588
    const-string p1, "} while (true);"

    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 589
    const-string p1, "}"

    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 590
    iput-object v2, p0, Lantlr/JavaCodeGenerator;->currentASTResult:Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 591
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    return-void

    :goto_4
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 592
    throw p1
.end method

.method public genASTDeclaration(Lantlr/AlternativeElement;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/JavaCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {p0, p1, v0}, Lantlr/JavaCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;)V

    return-void
.end method

.method public genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;)V
    .locals 1

    .line 2
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, p1, v0, p2}, Lantlr/JavaCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 3
    iget-object v0, p0, Lantlr/JavaCodeGenerator;->declaredASTVariables:Ljava/util/Hashtable;

    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 4
    :cond_0
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-static {p3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p3

    invoke-direct {v0, p3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string p3, " "

    invoke-virtual {v0, p3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string p2, "_AST = null;"

    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 5
    iget-object p2, p0, Lantlr/JavaCodeGenerator;->declaredASTVariables:Ljava/util/Hashtable;

    invoke-virtual {p2, p1, p1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public genAlt(Lantlr/Alternative;Lantlr/AlternativeBlock;)V
    .locals 8

    .line 1
    iget-boolean v0, p0, Lantlr/JavaCodeGenerator;->genAST:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lantlr/Alternative;->getAutoGen()Z

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    const/4 v3, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v3, 0x0

    .line 16
    :goto_0
    iput-boolean v3, p0, Lantlr/JavaCodeGenerator;->genAST:Z

    .line 17
    .line 18
    iget-boolean v3, p0, Lantlr/JavaCodeGenerator;->saveText:Z

    .line 19
    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1}, Lantlr/Alternative;->getAutoGen()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_1

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    :cond_1
    iput-boolean v1, p0, Lantlr/JavaCodeGenerator;->saveText:Z

    .line 30
    .line 31
    iget-object v1, p0, Lantlr/JavaCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 32
    .line 33
    new-instance v4, Ljava/util/Hashtable;

    .line 34
    .line 35
    invoke-direct {v4}, Ljava/util/Hashtable;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object v4, p0, Lantlr/JavaCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 39
    .line 40
    iget-object v4, p1, Lantlr/Alternative;->exceptionSpec:Lantlr/ExceptionSpec;

    .line 41
    .line 42
    if-eqz v4, :cond_2

    .line 43
    .line 44
    iget-object v4, p1, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 45
    .line 46
    invoke-virtual {v4}, Lantlr/GrammarElement;->getLine()I

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    const-string v5, "try {      // for error handling"

    .line 51
    .line 52
    invoke-virtual {p0, v5, v4}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 53
    .line 54
    .line 55
    iget v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 56
    .line 57
    add-int/2addr v4, v2

    .line 58
    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 59
    .line 60
    :cond_2
    iget-object v4, p1, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 61
    .line 62
    :goto_1
    instance-of v5, v4, Lantlr/BlockEndElement;

    .line 63
    .line 64
    if-eqz v5, :cond_6

    .line 65
    .line 66
    iget-boolean v4, p0, Lantlr/JavaCodeGenerator;->genAST:Z

    .line 67
    .line 68
    if-eqz v4, :cond_4

    .line 69
    .line 70
    instance-of v4, p2, Lantlr/RuleBlock;

    .line 71
    .line 72
    if-eqz v4, :cond_3

    .line 73
    .line 74
    check-cast p2, Lantlr/RuleBlock;

    .line 75
    .line 76
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 77
    .line 78
    iget-boolean v4, v4, Lantlr/Grammar;->hasSyntacticPredicate:Z

    .line 79
    .line 80
    new-instance v4, Ljava/lang/StringBuffer;

    .line 81
    .line 82
    invoke-virtual {p2}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    invoke-direct {v4, p2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    const-string p2, "_AST = ("

    .line 94
    .line 95
    invoke-virtual {v4, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 96
    .line 97
    .line 98
    iget-object p2, p0, Lantlr/JavaCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {v4, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 101
    .line 102
    .line 103
    const-string p2, ")currentAST.root;"

    .line 104
    .line 105
    invoke-virtual {v4, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    const/16 v4, -0x378

    .line 113
    .line 114
    invoke-virtual {p0, p2, v4}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 115
    .line 116
    .line 117
    iget-object p2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 118
    .line 119
    iget-boolean p2, p2, Lantlr/Grammar;->hasSyntacticPredicate:Z

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_3
    invoke-virtual {p2}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    if-eqz v4, :cond_4

    .line 127
    .line 128
    iget-object v4, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 129
    .line 130
    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 131
    .line 132
    invoke-virtual {v5}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    invoke-virtual {p2}, Lantlr/GrammarElement;->getLine()I

    .line 137
    .line 138
    .line 139
    move-result v6

    .line 140
    invoke-virtual {p2}, Lantlr/GrammarElement;->getColumn()I

    .line 141
    .line 142
    .line 143
    move-result p2

    .line 144
    const-string v7, "Labeled subrules not yet supported"

    .line 145
    .line 146
    invoke-virtual {v4, v7, v5, v6, p2}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 147
    .line 148
    .line 149
    :cond_4
    :goto_2
    iget-object p2, p1, Lantlr/Alternative;->exceptionSpec:Lantlr/ExceptionSpec;

    .line 150
    .line 151
    if-eqz p2, :cond_5

    .line 152
    .line 153
    iget p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 154
    .line 155
    sub-int/2addr p2, v2

    .line 156
    iput p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 157
    .line 158
    const-string p2, "}"

    .line 159
    .line 160
    const/16 v2, -0x3e7

    .line 161
    .line 162
    invoke-virtual {p0, p2, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 163
    .line 164
    .line 165
    iget-object p1, p1, Lantlr/Alternative;->exceptionSpec:Lantlr/ExceptionSpec;

    .line 166
    .line 167
    invoke-direct {p0, p1}, Lantlr/JavaCodeGenerator;->genErrorHandler(Lantlr/ExceptionSpec;)V

    .line 168
    .line 169
    .line 170
    :cond_5
    iput-boolean v0, p0, Lantlr/JavaCodeGenerator;->genAST:Z

    .line 171
    .line 172
    iput-boolean v3, p0, Lantlr/JavaCodeGenerator;->saveText:Z

    .line 173
    .line 174
    iput-object v1, p0, Lantlr/JavaCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 175
    .line 176
    return-void

    .line 177
    :cond_6
    invoke-virtual {v4}, Lantlr/GrammarElement;->generate()V

    .line 178
    .line 179
    .line 180
    iget-object v4, v4, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    .line 181
    .line 182
    goto :goto_1
.end method

.method public genBitsets(Lantlr/collections/impl/Vector;I)V
    .locals 2

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const/16 v1, -0x3e7

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    :goto_0
    invoke-virtual {p1}, Lantlr/collections/impl/Vector;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-lt v0, v1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p1, v0}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lantlr/collections/impl/BitSet;

    .line 21
    .line 22
    invoke-virtual {v1, p2}, Lantlr/collections/impl/BitSet;->growToInclude(I)V

    .line 23
    .line 24
    .line 25
    invoke-direct {p0, v1, v0}, Lantlr/JavaCodeGenerator;->genBitSet(Lantlr/collections/impl/BitSet;I)V

    .line 26
    .line 27
    .line 28
    add-int/lit8 v0, v0, 0x1

    .line 29
    .line 30
    goto :goto_0
.end method

.method public genBlockInitAction(Lantlr/AlternativeBlock;)V
    .locals 4

    .line 1
    iget-object v0, p1, Lantlr/AlternativeBlock;->initAction:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lantlr/JavaCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-virtual {p0, v0, v1, v2, v3}, Lantlr/JavaCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-virtual {p0, v0, p1}, Lantlr/JavaCodeGenerator;->printAction(Ljava/lang/String;I)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public genBlockPreamble(Lantlr/AlternativeBlock;)V
    .locals 9

    .line 1
    instance-of v0, p1, Lantlr/RuleBlock;

    .line 2
    .line 3
    if-eqz v0, :cond_8

    .line 4
    .line 5
    check-cast p1, Lantlr/RuleBlock;

    .line 6
    .line 7
    iget-object v0, p1, Lantlr/RuleBlock;->labeledElements:Lantlr/collections/impl/Vector;

    .line 8
    .line 9
    if-eqz v0, :cond_8

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    :goto_0
    iget-object v1, p1, Lantlr/RuleBlock;->labeledElements:Lantlr/collections/impl/Vector;

    .line 13
    .line 14
    invoke-virtual {v1}, Lantlr/collections/impl/Vector;->size()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-lt v0, v1, :cond_0

    .line 19
    .line 20
    goto/16 :goto_4

    .line 21
    .line 22
    :cond_0
    iget-object v1, p1, Lantlr/RuleBlock;->labeledElements:Lantlr/collections/impl/Vector;

    .line 23
    .line 24
    invoke-virtual {v1, v0}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lantlr/AlternativeElement;

    .line 29
    .line 30
    iget v2, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 31
    .line 32
    :try_start_0
    invoke-virtual {v1}, Lantlr/GrammarElement;->getLine()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    iput v3, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 37
    .line 38
    instance-of v3, v1, Lantlr/RuleRefElement;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    const-string v4, ";"

    .line 41
    .line 42
    const-string v5, " = "

    .line 43
    .line 44
    const-string v6, " "

    .line 45
    .line 46
    if-nez v3, :cond_3

    .line 47
    .line 48
    :try_start_1
    instance-of v3, v1, Lantlr/AlternativeBlock;

    .line 49
    .line 50
    if-eqz v3, :cond_1

    .line 51
    .line 52
    instance-of v3, v1, Lantlr/RuleBlock;

    .line 53
    .line 54
    if-nez v3, :cond_1

    .line 55
    .line 56
    instance-of v3, v1, Lantlr/SynPredBlock;

    .line 57
    .line 58
    if-nez v3, :cond_1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :catchall_0
    move-exception p1

    .line 62
    goto/16 :goto_3

    .line 63
    .line 64
    :cond_1
    new-instance v3, Ljava/lang/StringBuffer;

    .line 65
    .line 66
    iget-object v7, p0, Lantlr/JavaCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 67
    .line 68
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v7

    .line 72
    invoke-direct {v3, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 86
    .line 87
    .line 88
    iget-object v5, p0, Lantlr/JavaCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 104
    .line 105
    iget-boolean v3, v3, Lantlr/Grammar;->buildAST:Z

    .line 106
    .line 107
    if-eqz v3, :cond_7

    .line 108
    .line 109
    instance-of v3, v1, Lantlr/GrammarAtom;

    .line 110
    .line 111
    if-eqz v3, :cond_2

    .line 112
    .line 113
    move-object v3, v1

    .line 114
    check-cast v3, Lantlr/GrammarAtom;

    .line 115
    .line 116
    invoke-virtual {v3}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    if-eqz v3, :cond_2

    .line 121
    .line 122
    move-object v3, v1

    .line 123
    check-cast v3, Lantlr/GrammarAtom;

    .line 124
    .line 125
    invoke-virtual {v3}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    invoke-virtual {p0, v1, v3}, Lantlr/JavaCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    goto/16 :goto_2

    .line 133
    .line 134
    :cond_2
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;)V

    .line 135
    .line 136
    .line 137
    goto/16 :goto_2

    .line 138
    .line 139
    :cond_3
    :goto_1
    instance-of v3, v1, Lantlr/RuleRefElement;

    .line 140
    .line 141
    if-nez v3, :cond_4

    .line 142
    .line 143
    move-object v3, v1

    .line 144
    check-cast v3, Lantlr/AlternativeBlock;

    .line 145
    .line 146
    iget-boolean v3, v3, Lantlr/AlternativeBlock;->not:Z

    .line 147
    .line 148
    if-eqz v3, :cond_4

    .line 149
    .line 150
    iget-object v3, p0, Lantlr/CodeGenerator;->analyzer:Lantlr/LLkGrammarAnalyzer;

    .line 151
    .line 152
    move-object v7, v1

    .line 153
    check-cast v7, Lantlr/AlternativeBlock;

    .line 154
    .line 155
    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 156
    .line 157
    instance-of v8, v8, Lantlr/LexerGrammar;

    .line 158
    .line 159
    invoke-interface {v3, v7, v8}, Lantlr/LLkGrammarAnalyzer;->subruleCanBeInverted(Lantlr/AlternativeBlock;Z)Z

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    if-eqz v3, :cond_4

    .line 164
    .line 165
    new-instance v3, Ljava/lang/StringBuffer;

    .line 166
    .line 167
    iget-object v7, p0, Lantlr/JavaCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 168
    .line 169
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v7

    .line 173
    invoke-direct {v3, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v6

    .line 183
    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 187
    .line 188
    .line 189
    iget-object v5, p0, Lantlr/JavaCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 190
    .line 191
    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v3

    .line 201
    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 205
    .line 206
    iget-boolean v3, v3, Lantlr/Grammar;->buildAST:Z

    .line 207
    .line 208
    if-eqz v3, :cond_7

    .line 209
    .line 210
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;)V

    .line 211
    .line 212
    .line 213
    goto :goto_2

    .line 214
    :cond_4
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 215
    .line 216
    iget-boolean v3, v3, Lantlr/Grammar;->buildAST:Z

    .line 217
    .line 218
    if-eqz v3, :cond_5

    .line 219
    .line 220
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;)V

    .line 221
    .line 222
    .line 223
    :cond_5
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 224
    .line 225
    instance-of v3, v3, Lantlr/LexerGrammar;

    .line 226
    .line 227
    if-eqz v3, :cond_6

    .line 228
    .line 229
    new-instance v3, Ljava/lang/StringBuffer;

    .line 230
    .line 231
    const-string v7, "Token "

    .line 232
    .line 233
    invoke-direct {v3, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v7

    .line 240
    invoke-virtual {v3, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 241
    .line 242
    .line 243
    const-string v7, "=null;"

    .line 244
    .line 245
    invoke-virtual {v3, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 246
    .line 247
    .line 248
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v3

    .line 252
    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    :cond_6
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 256
    .line 257
    instance-of v3, v3, Lantlr/TreeWalkerGrammar;

    .line 258
    .line 259
    if-eqz v3, :cond_7

    .line 260
    .line 261
    new-instance v3, Ljava/lang/StringBuffer;

    .line 262
    .line 263
    iget-object v7, p0, Lantlr/JavaCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 264
    .line 265
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v7

    .line 269
    invoke-direct {v3, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 273
    .line 274
    .line 275
    invoke-virtual {v1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v1

    .line 279
    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 280
    .line 281
    .line 282
    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 283
    .line 284
    .line 285
    iget-object v1, p0, Lantlr/JavaCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 286
    .line 287
    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 288
    .line 289
    .line 290
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 291
    .line 292
    .line 293
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v1

    .line 297
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 298
    .line 299
    .line 300
    :cond_7
    :goto_2
    iput v2, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 301
    .line 302
    add-int/lit8 v0, v0, 0x1

    .line 303
    .line 304
    goto/16 :goto_0

    .line 305
    .line 306
    :goto_3
    iput v2, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 307
    .line 308
    throw p1

    .line 309
    :cond_8
    :goto_4
    return-void
.end method

.method public genCases(Lantlr/collections/impl/BitSet;I)V
    .locals 8

    .line 1
    iget v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 2
    .line 3
    :try_start_0
    iput p2, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 4
    .line 5
    iget-boolean p2, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuffer;

    .line 12
    .line 13
    const-string v2, "genCases("

    .line 14
    .line 15
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    const-string v2, ")"

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {p2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    goto :goto_5

    .line 36
    :cond_0
    :goto_0
    invoke-virtual {p1}, Lantlr/collections/impl/BitSet;->toArray()[I

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget-object p2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 41
    .line 42
    instance-of p2, p2, Lantlr/LexerGrammar;

    .line 43
    .line 44
    const/4 v1, 0x1

    .line 45
    if-eqz p2, :cond_1

    .line 46
    .line 47
    const/4 p2, 0x4

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    const/4 p2, 0x1

    .line 50
    :goto_1
    const/4 v2, 0x0

    .line 51
    const/4 v3, 0x0

    .line 52
    const/4 v4, 0x1

    .line 53
    const/4 v5, 0x1

    .line 54
    :goto_2
    array-length v6, p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    const-string v7, ""

    .line 56
    .line 57
    if-lt v3, v6, :cond_3

    .line 58
    .line 59
    if-nez v5, :cond_2

    .line 60
    .line 61
    :try_start_1
    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->_println(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    .line 63
    .line 64
    :cond_2
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 65
    .line 66
    return-void

    .line 67
    :cond_3
    if-ne v4, v1, :cond_4

    .line 68
    .line 69
    :try_start_2
    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->print(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_4
    const-string v5, "  "

    .line 74
    .line 75
    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :goto_3
    new-instance v5, Ljava/lang/StringBuffer;

    .line 79
    .line 80
    const-string v6, "case "

    .line 81
    .line 82
    invoke-direct {v5, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    aget v6, p1, v3

    .line 86
    .line 87
    invoke-direct {p0, v6}, Lantlr/JavaCodeGenerator;->getValueString(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 92
    .line 93
    .line 94
    const-string v6, ":"

    .line 95
    .line 96
    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    if-ne v4, p2, :cond_5

    .line 107
    .line 108
    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->_println(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 109
    .line 110
    .line 111
    const/4 v4, 0x1

    .line 112
    const/4 v5, 0x1

    .line 113
    goto :goto_4

    .line 114
    :cond_5
    add-int/lit8 v4, v4, 0x1

    .line 115
    .line 116
    const/4 v5, 0x0

    .line 117
    :goto_4
    add-int/lit8 v3, v3, 0x1

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :goto_5
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 121
    .line 122
    throw p1
.end method

.method public genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/JavaBlockFinishingInfo;
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget v2, v1, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 6
    .line 7
    :try_start_0
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarElement;->getLine()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    iput v3, v1, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 12
    .line 13
    new-instance v3, Lantlr/JavaBlockFinishingInfo;

    .line 14
    .line 15
    invoke-direct {v3}, Lantlr/JavaBlockFinishingInfo;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-boolean v4, v1, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 19
    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    :try_start_1
    sget-object v4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 23
    .line 24
    new-instance v5, Ljava/lang/StringBuffer;

    .line 25
    .line 26
    const-string v6, "genCommonBlock("

    .line 27
    .line 28
    invoke-direct {v5, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v5, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 32
    .line 33
    .line 34
    const-string v6, ")"

    .line 35
    .line 36
    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    invoke-virtual {v4, v5}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception v0

    .line 48
    goto/16 :goto_1b

    .line 49
    .line 50
    :cond_0
    :goto_0
    :try_start_2
    iget-boolean v4, v1, Lantlr/JavaCodeGenerator;->genAST:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    .line 51
    .line 52
    const/4 v5, 0x0

    .line 53
    const/4 v6, 0x1

    .line 54
    if-eqz v4, :cond_1

    .line 55
    .line 56
    :try_start_3
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getAutoGen()Z

    .line 57
    .line 58
    .line 59
    move-result v7
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 60
    if-eqz v7, :cond_1

    .line 61
    .line 62
    const/4 v7, 0x1

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    const/4 v7, 0x0

    .line 65
    :goto_1
    :try_start_4
    iput-boolean v7, v1, Lantlr/JavaCodeGenerator;->genAST:Z

    .line 66
    .line 67
    iget-boolean v7, v1, Lantlr/JavaCodeGenerator;->saveText:Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 68
    .line 69
    if-eqz v7, :cond_2

    .line 70
    .line 71
    :try_start_5
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getAutoGen()Z

    .line 72
    .line 73
    .line 74
    move-result v8
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 75
    if-eqz v8, :cond_2

    .line 76
    .line 77
    const/4 v8, 0x1

    .line 78
    goto :goto_2

    .line 79
    :cond_2
    const/4 v8, 0x0

    .line 80
    :goto_2
    :try_start_6
    iput-boolean v8, v1, Lantlr/JavaCodeGenerator;->saveText:Z

    .line 81
    .line 82
    iget-boolean v8, v0, Lantlr/AlternativeBlock;->not:Z
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 83
    .line 84
    const-string v9, ""

    .line 85
    .line 86
    if-eqz v8, :cond_7

    .line 87
    .line 88
    :try_start_7
    iget-object v8, v1, Lantlr/CodeGenerator;->analyzer:Lantlr/LLkGrammarAnalyzer;

    .line 89
    .line 90
    iget-object v10, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 91
    .line 92
    instance-of v10, v10, Lantlr/LexerGrammar;

    .line 93
    .line 94
    invoke-interface {v8, v0, v10}, Lantlr/LLkGrammarAnalyzer;->subruleCanBeInverted(Lantlr/AlternativeBlock;Z)Z

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    if-eqz v8, :cond_7

    .line 99
    .line 100
    iget-boolean v4, v1, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    .line 101
    .line 102
    if-eqz v4, :cond_3

    .line 103
    .line 104
    sget-object v4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 105
    .line 106
    const-string v5, "special case: ~(subrule)"

    .line 107
    .line 108
    invoke-virtual {v4, v5}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    :cond_3
    iget-object v4, v1, Lantlr/CodeGenerator;->analyzer:Lantlr/LLkGrammarAnalyzer;

    .line 112
    .line 113
    invoke-interface {v4, v6, v0}, Lantlr/LLkGrammarAnalyzer;->look(ILantlr/AlternativeBlock;)Lantlr/Lookahead;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    if-eqz v5, :cond_4

    .line 122
    .line 123
    iget v5, v1, Lantlr/JavaCodeGenerator;->syntacticPredLevel:I

    .line 124
    .line 125
    if-nez v5, :cond_4

    .line 126
    .line 127
    new-instance v5, Ljava/lang/StringBuffer;

    .line 128
    .line 129
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v6

    .line 137
    invoke-direct {v5, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    const-string v6, " = "

    .line 141
    .line 142
    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 143
    .line 144
    .line 145
    iget-object v6, v1, Lantlr/JavaCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 146
    .line 147
    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 148
    .line 149
    .line 150
    const-string v6, ";"

    .line 151
    .line 152
    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    :cond_4
    invoke-direct/range {p0 .. p1}, Lantlr/JavaCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 163
    .line 164
    .line 165
    iget-object v0, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 166
    .line 167
    instance-of v0, v0, Lantlr/TreeWalkerGrammar;

    .line 168
    .line 169
    if-eqz v0, :cond_5

    .line 170
    .line 171
    const-string v9, "_t,"

    .line 172
    .line 173
    :cond_5
    new-instance v0, Ljava/lang/StringBuffer;

    .line 174
    .line 175
    const-string v5, "match("

    .line 176
    .line 177
    invoke-direct {v0, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v0, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 181
    .line 182
    .line 183
    iget-object v4, v4, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 184
    .line 185
    invoke-virtual {v1, v4}, Lantlr/CodeGenerator;->markBitsetForGen(Lantlr/collections/impl/BitSet;)I

    .line 186
    .line 187
    .line 188
    move-result v4

    .line 189
    invoke-virtual {v1, v4}, Lantlr/CodeGenerator;->getBitsetName(I)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v4

    .line 193
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 194
    .line 195
    .line 196
    const-string v4, ");"

    .line 197
    .line 198
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-virtual {v1, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    iget-object v0, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 209
    .line 210
    instance-of v0, v0, Lantlr/TreeWalkerGrammar;

    .line 211
    .line 212
    if-eqz v0, :cond_6

    .line 213
    .line 214
    const-string v0, "_t = _t.getNextSibling();"

    .line 215
    .line 216
    invoke-virtual {v1, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 217
    .line 218
    .line 219
    :cond_6
    iput v2, v1, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 220
    .line 221
    return-object v3

    .line 222
    :cond_7
    :try_start_8
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getAlternatives()Lantlr/collections/impl/Vector;

    .line 223
    .line 224
    .line 225
    move-result-object v8

    .line 226
    invoke-virtual {v8}, Lantlr/collections/impl/Vector;->size()I

    .line 227
    .line 228
    .line 229
    move-result v8
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 230
    if-ne v8, v6, :cond_a

    .line 231
    .line 232
    :try_start_9
    invoke-virtual {v0, v5}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 233
    .line 234
    .line 235
    move-result-object v8

    .line 236
    iget-object v10, v8, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 237
    .line 238
    if-eqz v10, :cond_8

    .line 239
    .line 240
    iget-object v10, v1, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 241
    .line 242
    const-string v11, "Syntactic predicate superfluous for single alternative"

    .line 243
    .line 244
    iget-object v12, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 245
    .line 246
    invoke-virtual {v12}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v12

    .line 250
    invoke-virtual {v0, v5}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 251
    .line 252
    .line 253
    move-result-object v13

    .line 254
    iget-object v13, v13, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 255
    .line 256
    invoke-virtual {v13}, Lantlr/GrammarElement;->getLine()I

    .line 257
    .line 258
    .line 259
    move-result v13

    .line 260
    invoke-virtual {v0, v5}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 261
    .line 262
    .line 263
    move-result-object v14

    .line 264
    iget-object v14, v14, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 265
    .line 266
    invoke-virtual {v14}, Lantlr/GrammarElement;->getColumn()I

    .line 267
    .line 268
    .line 269
    move-result v14

    .line 270
    invoke-virtual {v10, v11, v12, v13, v14}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 271
    .line 272
    .line 273
    :cond_8
    if-eqz p2, :cond_a

    .line 274
    .line 275
    iget-object v4, v8, Lantlr/Alternative;->semPred:Ljava/lang/String;

    .line 276
    .line 277
    if-eqz v4, :cond_9

    .line 278
    .line 279
    iget v5, v0, Lantlr/GrammarElement;->line:I

    .line 280
    .line 281
    invoke-virtual {v1, v4, v5}, Lantlr/JavaCodeGenerator;->genSemPred(Ljava/lang/String;I)V

    .line 282
    .line 283
    .line 284
    :cond_9
    invoke-virtual {v1, v8, v0}, Lantlr/JavaCodeGenerator;->genAlt(Lantlr/Alternative;Lantlr/AlternativeBlock;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 285
    .line 286
    .line 287
    iput v2, v1, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 288
    .line 289
    return-object v3

    .line 290
    :cond_a
    const/4 v8, 0x0

    .line 291
    const/4 v10, 0x0

    .line 292
    :goto_3
    :try_start_a
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getAlternatives()Lantlr/collections/impl/Vector;

    .line 293
    .line 294
    .line 295
    move-result-object v11

    .line 296
    invoke-virtual {v11}, Lantlr/collections/impl/Vector;->size()I

    .line 297
    .line 298
    .line 299
    move-result v11

    .line 300
    if-lt v8, v11, :cond_2b

    .line 301
    .line 302
    iget v8, v1, Lantlr/CodeGenerator;->makeSwitchThreshold:I
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 303
    .line 304
    const-string v11, "{"

    .line 305
    .line 306
    const-string v12, "if (_t==null) _t=ASTNULL;"

    .line 307
    .line 308
    const-string v13, "}"

    .line 309
    .line 310
    if-lt v10, v8, :cond_f

    .line 311
    .line 312
    :try_start_b
    invoke-direct {v1, v6}, Lantlr/JavaCodeGenerator;->lookaheadString(I)Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v8

    .line 316
    iget-object v10, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 317
    .line 318
    instance-of v10, v10, Lantlr/TreeWalkerGrammar;

    .line 319
    .line 320
    if-eqz v10, :cond_b

    .line 321
    .line 322
    invoke-virtual {v1, v12}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    :cond_b
    new-instance v10, Ljava/lang/StringBuffer;

    .line 326
    .line 327
    const-string v14, "switch ( "

    .line 328
    .line 329
    invoke-direct {v10, v14}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v10, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 333
    .line 334
    .line 335
    const-string v8, ") {"

    .line 336
    .line 337
    invoke-virtual {v10, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 338
    .line 339
    .line 340
    invoke-virtual {v10}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v8

    .line 344
    invoke-virtual {v1, v8}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    const/4 v8, 0x0

    .line 348
    :goto_4
    iget-object v10, v0, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    .line 349
    .line 350
    invoke-virtual {v10}, Lantlr/collections/impl/Vector;->size()I

    .line 351
    .line 352
    .line 353
    move-result v10

    .line 354
    if-lt v8, v10, :cond_c

    .line 355
    .line 356
    const-string v8, "default:"

    .line 357
    .line 358
    invoke-virtual {v1, v8}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    iget v8, v1, Lantlr/CodeGenerator;->tabs:I

    .line 362
    .line 363
    add-int/2addr v8, v6

    .line 364
    iput v8, v1, Lantlr/CodeGenerator;->tabs:I

    .line 365
    .line 366
    goto :goto_6

    .line 367
    :cond_c
    invoke-virtual {v0, v8}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 368
    .line 369
    .line 370
    move-result-object v10

    .line 371
    invoke-static {v10}, Lantlr/JavaCodeGenerator;->suitableForCaseExpression(Lantlr/Alternative;)Z

    .line 372
    .line 373
    .line 374
    move-result v14

    .line 375
    if-nez v14, :cond_d

    .line 376
    .line 377
    goto :goto_5

    .line 378
    :cond_d
    iget-object v14, v10, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    .line 379
    .line 380
    aget-object v14, v14, v6

    .line 381
    .line 382
    iget-object v15, v14, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 383
    .line 384
    invoke-virtual {v15}, Lantlr/collections/impl/BitSet;->degree()I

    .line 385
    .line 386
    .line 387
    move-result v15

    .line 388
    if-nez v15, :cond_e

    .line 389
    .line 390
    invoke-virtual {v14}, Lantlr/Lookahead;->containsEpsilon()Z

    .line 391
    .line 392
    .line 393
    move-result v15

    .line 394
    if-nez v15, :cond_e

    .line 395
    .line 396
    iget-object v14, v1, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 397
    .line 398
    const-string v15, "Alternate omitted due to empty prediction set"

    .line 399
    .line 400
    iget-object v5, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 401
    .line 402
    invoke-virtual {v5}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v5

    .line 406
    iget-object v6, v10, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 407
    .line 408
    invoke-virtual {v6}, Lantlr/GrammarElement;->getLine()I

    .line 409
    .line 410
    .line 411
    move-result v6

    .line 412
    iget-object v10, v10, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 413
    .line 414
    invoke-virtual {v10}, Lantlr/GrammarElement;->getColumn()I

    .line 415
    .line 416
    .line 417
    move-result v10

    .line 418
    invoke-virtual {v14, v15, v5, v6, v10}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 419
    .line 420
    .line 421
    goto :goto_5

    .line 422
    :cond_e
    iget-object v5, v14, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 423
    .line 424
    iget-object v6, v10, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 425
    .line 426
    invoke-virtual {v6}, Lantlr/GrammarElement;->getLine()I

    .line 427
    .line 428
    .line 429
    move-result v6

    .line 430
    invoke-virtual {v1, v5, v6}, Lantlr/JavaCodeGenerator;->genCases(Lantlr/collections/impl/BitSet;I)V

    .line 431
    .line 432
    .line 433
    iget-object v5, v10, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 434
    .line 435
    invoke-virtual {v5}, Lantlr/GrammarElement;->getLine()I

    .line 436
    .line 437
    .line 438
    move-result v5

    .line 439
    invoke-virtual {v1, v11, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 440
    .line 441
    .line 442
    iget v5, v1, Lantlr/CodeGenerator;->tabs:I

    .line 443
    .line 444
    const/4 v6, 0x1

    .line 445
    add-int/2addr v5, v6

    .line 446
    iput v5, v1, Lantlr/CodeGenerator;->tabs:I

    .line 447
    .line 448
    invoke-virtual {v1, v10, v0}, Lantlr/JavaCodeGenerator;->genAlt(Lantlr/Alternative;Lantlr/AlternativeBlock;)V

    .line 449
    .line 450
    .line 451
    const-string v5, "break;"

    .line 452
    .line 453
    const/16 v6, -0x3e7

    .line 454
    .line 455
    invoke-virtual {v1, v5, v6}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 456
    .line 457
    .line 458
    iget v5, v1, Lantlr/CodeGenerator;->tabs:I

    .line 459
    .line 460
    const/4 v10, 0x1

    .line 461
    sub-int/2addr v5, v10

    .line 462
    iput v5, v1, Lantlr/CodeGenerator;->tabs:I

    .line 463
    .line 464
    invoke-virtual {v1, v13, v6}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 465
    .line 466
    .line 467
    :goto_5
    add-int/lit8 v8, v8, 0x1

    .line 468
    .line 469
    const/4 v5, 0x0

    .line 470
    const/4 v6, 0x1

    .line 471
    goto :goto_4

    .line 472
    :cond_f
    const/4 v6, 0x0

    .line 473
    :goto_6
    :try_start_c
    iget-object v5, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 474
    .line 475
    instance-of v8, v5, Lantlr/LexerGrammar;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 476
    .line 477
    if-eqz v8, :cond_10

    .line 478
    .line 479
    :try_start_d
    iget v5, v5, Lantlr/Grammar;->maxk:I

    .line 480
    .line 481
    goto :goto_7

    .line 482
    :cond_10
    const/4 v5, 0x0

    .line 483
    :goto_7
    const/4 v8, 0x0

    .line 484
    const/4 v10, 0x0

    .line 485
    :goto_8
    if-gez v5, :cond_15

    .line 486
    .line 487
    const/4 v0, 0x1

    .line 488
    :goto_9
    if-le v0, v10, :cond_14

    .line 489
    .line 490
    iput-boolean v4, v1, Lantlr/JavaCodeGenerator;->genAST:Z

    .line 491
    .line 492
    iput-boolean v7, v1, Lantlr/JavaCodeGenerator;->saveText:Z

    .line 493
    .line 494
    if-eqz v6, :cond_12

    .line 495
    .line 496
    iget v0, v1, Lantlr/CodeGenerator;->tabs:I

    .line 497
    .line 498
    const/4 v4, 0x1

    .line 499
    sub-int/2addr v0, v4

    .line 500
    iput v0, v1, Lantlr/CodeGenerator;->tabs:I

    .line 501
    .line 502
    new-instance v0, Ljava/lang/StringBuffer;

    .line 503
    .line 504
    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 505
    .line 506
    .line 507
    move-result-object v4

    .line 508
    invoke-direct {v0, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 509
    .line 510
    .line 511
    invoke-virtual {v0, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 512
    .line 513
    .line 514
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 515
    .line 516
    .line 517
    move-result-object v0

    .line 518
    iput-object v0, v3, Lantlr/JavaBlockFinishingInfo;->postscript:Ljava/lang/String;

    .line 519
    .line 520
    const/4 v0, 0x1

    .line 521
    iput-boolean v0, v3, Lantlr/JavaBlockFinishingInfo;->generatedSwitch:Z

    .line 522
    .line 523
    if-lez v8, :cond_11

    .line 524
    .line 525
    const/4 v5, 0x1

    .line 526
    goto :goto_a

    .line 527
    :cond_11
    const/4 v5, 0x0

    .line 528
    :goto_a
    iput-boolean v5, v3, Lantlr/JavaBlockFinishingInfo;->generatedAnIf:Z

    .line 529
    .line 530
    goto :goto_c

    .line 531
    :cond_12
    iput-object v9, v3, Lantlr/JavaBlockFinishingInfo;->postscript:Ljava/lang/String;

    .line 532
    .line 533
    const/4 v0, 0x0

    .line 534
    iput-boolean v0, v3, Lantlr/JavaBlockFinishingInfo;->generatedSwitch:Z

    .line 535
    .line 536
    if-lez v8, :cond_13

    .line 537
    .line 538
    const/4 v5, 0x1

    .line 539
    goto :goto_b

    .line 540
    :cond_13
    const/4 v5, 0x0

    .line 541
    :goto_b
    iput-boolean v5, v3, Lantlr/JavaBlockFinishingInfo;->generatedAnIf:Z
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 542
    .line 543
    :goto_c
    iput v2, v1, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 544
    .line 545
    return-object v3

    .line 546
    :cond_14
    :try_start_e
    new-instance v5, Ljava/lang/StringBuffer;

    .line 547
    .line 548
    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 549
    .line 550
    .line 551
    move-result-object v9

    .line 552
    invoke-direct {v5, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 553
    .line 554
    .line 555
    invoke-virtual {v5, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 556
    .line 557
    .line 558
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 559
    .line 560
    .line 561
    move-result-object v9
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    .line 562
    add-int/lit8 v0, v0, 0x1

    .line 563
    .line 564
    goto :goto_9

    .line 565
    :cond_15
    :try_start_f
    iget-boolean v14, v1, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_4

    .line 566
    .line 567
    if-eqz v14, :cond_16

    .line 568
    .line 569
    :try_start_10
    sget-object v14, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 570
    .line 571
    new-instance v15, Ljava/lang/StringBuffer;

    .line 572
    .line 573
    move/from16 v17, v4

    .line 574
    .line 575
    const-string v4, "checking depth "

    .line 576
    .line 577
    invoke-direct {v15, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 578
    .line 579
    .line 580
    invoke-virtual {v15, v5}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 581
    .line 582
    .line 583
    invoke-virtual {v15}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 584
    .line 585
    .line 586
    move-result-object v4

    .line 587
    invoke-virtual {v14, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_0

    .line 588
    .line 589
    .line 590
    goto :goto_d

    .line 591
    :cond_16
    move/from16 v17, v4

    .line 592
    .line 593
    :goto_d
    const/4 v4, 0x0

    .line 594
    :goto_e
    :try_start_11
    iget-object v14, v0, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    .line 595
    .line 596
    invoke-virtual {v14}, Lantlr/collections/impl/Vector;->size()I

    .line 597
    .line 598
    .line 599
    move-result v14

    .line 600
    if-lt v4, v14, :cond_17

    .line 601
    .line 602
    add-int/lit8 v5, v5, -0x1

    .line 603
    .line 604
    move/from16 v4, v17

    .line 605
    .line 606
    goto :goto_8

    .line 607
    :cond_17
    invoke-virtual {v0, v4}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 608
    .line 609
    .line 610
    move-result-object v14

    .line 611
    iget-boolean v15, v1, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_4

    .line 612
    .line 613
    if-eqz v15, :cond_18

    .line 614
    .line 615
    :try_start_12
    sget-object v15, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 616
    .line 617
    move/from16 v18, v7

    .line 618
    .line 619
    new-instance v7, Ljava/lang/StringBuffer;

    .line 620
    .line 621
    move-object/from16 v19, v9

    .line 622
    .line 623
    const-string v9, "genAlt: "

    .line 624
    .line 625
    invoke-direct {v7, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 626
    .line 627
    .line 628
    invoke-virtual {v7, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 629
    .line 630
    .line 631
    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 632
    .line 633
    .line 634
    move-result-object v7

    .line 635
    invoke-virtual {v15, v7}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 636
    .line 637
    .line 638
    goto :goto_f

    .line 639
    :cond_18
    move/from16 v18, v7

    .line 640
    .line 641
    move-object/from16 v19, v9

    .line 642
    .line 643
    :goto_f
    if-eqz v6, :cond_19

    .line 644
    .line 645
    invoke-static {v14}, Lantlr/JavaCodeGenerator;->suitableForCaseExpression(Lantlr/Alternative;)Z

    .line 646
    .line 647
    .line 648
    move-result v7

    .line 649
    if-eqz v7, :cond_19

    .line 650
    .line 651
    iget-boolean v7, v1, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    .line 652
    .line 653
    if-eqz v7, :cond_1d

    .line 654
    .line 655
    sget-object v7, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 656
    .line 657
    const-string v9, "ignoring alt because it was in the switch"

    .line 658
    .line 659
    invoke-virtual {v7, v9}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_0

    .line 660
    .line 661
    .line 662
    goto :goto_12

    .line 663
    :cond_19
    :try_start_13
    iget-object v7, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 664
    .line 665
    instance-of v9, v7, Lantlr/LexerGrammar;
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_4

    .line 666
    .line 667
    if-eqz v9, :cond_1f

    .line 668
    .line 669
    :try_start_14
    iget v9, v14, Lantlr/Alternative;->lookaheadDepth:I

    .line 670
    .line 671
    const v15, 0x7fffffff

    .line 672
    .line 673
    .line 674
    if-ne v9, v15, :cond_1a

    .line 675
    .line 676
    iget v9, v7, Lantlr/Grammar;->maxk:I

    .line 677
    .line 678
    :cond_1a
    :goto_10
    const/4 v7, 0x1

    .line 679
    if-lt v9, v7, :cond_1c

    .line 680
    .line 681
    iget-object v7, v14, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    .line 682
    .line 683
    aget-object v7, v7, v9

    .line 684
    .line 685
    invoke-virtual {v7}, Lantlr/Lookahead;->containsEpsilon()Z

    .line 686
    .line 687
    .line 688
    move-result v7

    .line 689
    if-nez v7, :cond_1b

    .line 690
    .line 691
    goto :goto_11

    .line 692
    :cond_1b
    add-int/lit8 v9, v9, -0x1

    .line 693
    .line 694
    goto :goto_10

    .line 695
    :cond_1c
    :goto_11
    if-eq v9, v5, :cond_1e

    .line 696
    .line 697
    iget-boolean v7, v1, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    .line 698
    .line 699
    if-eqz v7, :cond_1d

    .line 700
    .line 701
    sget-object v7, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 702
    .line 703
    new-instance v14, Ljava/lang/StringBuffer;

    .line 704
    .line 705
    const-string v15, "ignoring alt because effectiveDepth!=altDepth;"

    .line 706
    .line 707
    invoke-direct {v14, v15}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 708
    .line 709
    .line 710
    invoke-virtual {v14, v9}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 711
    .line 712
    .line 713
    const-string v9, "!="

    .line 714
    .line 715
    invoke-virtual {v14, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 716
    .line 717
    .line 718
    invoke-virtual {v14, v5}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 719
    .line 720
    .line 721
    invoke-virtual {v14}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 722
    .line 723
    .line 724
    move-result-object v9

    .line 725
    invoke-virtual {v7, v9}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 726
    .line 727
    .line 728
    :cond_1d
    :goto_12
    move/from16 v22, v2

    .line 729
    .line 730
    move-object/from16 v21, v3

    .line 731
    .line 732
    move/from16 v23, v4

    .line 733
    .line 734
    move/from16 p2, v5

    .line 735
    .line 736
    move/from16 v20, v6

    .line 737
    .line 738
    move-object/from16 v25, v11

    .line 739
    .line 740
    move-object v3, v13

    .line 741
    const/4 v2, 0x1

    .line 742
    goto/16 :goto_19

    .line 743
    .line 744
    :cond_1e
    invoke-virtual {v1, v14, v9}, Lantlr/JavaCodeGenerator;->lookaheadIsEmpty(Lantlr/Alternative;I)Z

    .line 745
    .line 746
    .line 747
    move-result v7

    .line 748
    invoke-virtual {v1, v14, v9}, Lantlr/JavaCodeGenerator;->getLookaheadTestExpression(Lantlr/Alternative;I)Ljava/lang/String;

    .line 749
    .line 750
    .line 751
    move-result-object v9
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_0

    .line 752
    goto :goto_13

    .line 753
    :cond_1f
    :try_start_15
    iget v7, v7, Lantlr/Grammar;->maxk:I

    .line 754
    .line 755
    invoke-virtual {v1, v14, v7}, Lantlr/JavaCodeGenerator;->lookaheadIsEmpty(Lantlr/Alternative;I)Z

    .line 756
    .line 757
    .line 758
    move-result v7

    .line 759
    iget-object v9, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 760
    .line 761
    iget v9, v9, Lantlr/Grammar;->maxk:I

    .line 762
    .line 763
    invoke-virtual {v1, v14, v9}, Lantlr/JavaCodeGenerator;->getLookaheadTestExpression(Lantlr/Alternative;I)Ljava/lang/String;

    .line 764
    .line 765
    .line 766
    move-result-object v9

    .line 767
    :goto_13
    iget v15, v1, Lantlr/JavaCodeGenerator;->defaultLine:I
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_4

    .line 768
    .line 769
    move/from16 p2, v5

    .line 770
    .line 771
    :try_start_16
    iget-object v5, v14, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 772
    .line 773
    invoke-virtual {v5}, Lantlr/GrammarElement;->getLine()I

    .line 774
    .line 775
    .line 776
    move-result v5

    .line 777
    iput v5, v1, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 778
    .line 779
    iget-object v5, v14, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    .line 780
    .line 781
    const/16 v16, 0x1

    .line 782
    .line 783
    aget-object v5, v5, v16

    .line 784
    .line 785
    iget-object v5, v5, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 786
    .line 787
    invoke-virtual {v5}, Lantlr/collections/impl/BitSet;->degree()I

    .line 788
    .line 789
    .line 790
    move-result v5
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_3

    .line 791
    move/from16 v20, v6

    .line 792
    .line 793
    const-string v6, "else if "

    .line 794
    .line 795
    move/from16 v22, v2

    .line 796
    .line 797
    const-string v2, "if "

    .line 798
    .line 799
    move/from16 v23, v4

    .line 800
    .line 801
    const-string v4, " {"

    .line 802
    .line 803
    move-object/from16 v24, v13

    .line 804
    .line 805
    const/16 v13, 0x7f

    .line 806
    .line 807
    if-le v5, v13, :cond_21

    .line 808
    .line 809
    :try_start_17
    invoke-static {v14}, Lantlr/JavaCodeGenerator;->suitableForCaseExpression(Lantlr/Alternative;)Z

    .line 810
    .line 811
    .line 812
    move-result v5

    .line 813
    if-eqz v5, :cond_21

    .line 814
    .line 815
    if-nez v8, :cond_20

    .line 816
    .line 817
    new-instance v5, Ljava/lang/StringBuffer;

    .line 818
    .line 819
    invoke-direct {v5, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 820
    .line 821
    .line 822
    invoke-virtual {v5, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 823
    .line 824
    .line 825
    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 826
    .line 827
    .line 828
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 829
    .line 830
    .line 831
    move-result-object v2

    .line 832
    invoke-virtual {v1, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 833
    .line 834
    .line 835
    :goto_14
    move-object/from16 v21, v3

    .line 836
    .line 837
    move-object/from16 v25, v11

    .line 838
    .line 839
    goto/16 :goto_18

    .line 840
    .line 841
    :catchall_1
    move-exception v0

    .line 842
    goto/16 :goto_1a

    .line 843
    .line 844
    :cond_20
    new-instance v2, Ljava/lang/StringBuffer;

    .line 845
    .line 846
    invoke-direct {v2, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 847
    .line 848
    .line 849
    invoke-virtual {v2, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 850
    .line 851
    .line 852
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 853
    .line 854
    .line 855
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 856
    .line 857
    .line 858
    move-result-object v2

    .line 859
    invoke-virtual {v1, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_1

    .line 860
    .line 861
    .line 862
    goto :goto_14

    .line 863
    :cond_21
    const-string v5, "else {"

    .line 864
    .line 865
    if-eqz v7, :cond_23

    .line 866
    .line 867
    :try_start_18
    iget-object v7, v14, Lantlr/Alternative;->semPred:Ljava/lang/String;

    .line 868
    .line 869
    if-nez v7, :cond_23

    .line 870
    .line 871
    iget-object v7, v14, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 872
    .line 873
    if-nez v7, :cond_23

    .line 874
    .line 875
    if-nez v8, :cond_22

    .line 876
    .line 877
    invoke-virtual {v1, v11}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 878
    .line 879
    .line 880
    :goto_15
    const/4 v7, 0x0

    .line 881
    goto :goto_16

    .line 882
    :cond_22
    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 883
    .line 884
    .line 885
    goto :goto_15

    .line 886
    :goto_16
    iput-boolean v7, v3, Lantlr/JavaBlockFinishingInfo;->needAnErrorClause:Z

    .line 887
    .line 888
    goto :goto_14

    .line 889
    :cond_23
    const/4 v7, 0x0

    .line 890
    iget-object v13, v14, Lantlr/Alternative;->semPred:Ljava/lang/String;

    .line 891
    .line 892
    if-eqz v13, :cond_26

    .line 893
    .line 894
    new-instance v13, Lantlr/ActionTransInfo;

    .line 895
    .line 896
    invoke-direct {v13}, Lantlr/ActionTransInfo;-><init>()V

    .line 897
    .line 898
    .line 899
    iget-object v7, v14, Lantlr/Alternative;->semPred:Ljava/lang/String;

    .line 900
    .line 901
    move-object/from16 v21, v3

    .line 902
    .line 903
    iget v3, v0, Lantlr/GrammarElement;->line:I

    .line 904
    .line 905
    move-object/from16 v25, v11

    .line 906
    .line 907
    iget-object v11, v1, Lantlr/JavaCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 908
    .line 909
    invoke-virtual {v1, v7, v3, v11, v13}, Lantlr/JavaCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 910
    .line 911
    .line 912
    move-result-object v3

    .line 913
    iget-object v7, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 914
    .line 915
    instance-of v11, v7, Lantlr/ParserGrammar;
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_1

    .line 916
    .line 917
    const-string v13, "))"

    .line 918
    .line 919
    const-string v0, "("

    .line 920
    .line 921
    if-nez v11, :cond_24

    .line 922
    .line 923
    :try_start_19
    instance-of v11, v7, Lantlr/LexerGrammar;

    .line 924
    .line 925
    if-eqz v11, :cond_25

    .line 926
    .line 927
    :cond_24
    iget-boolean v7, v7, Lantlr/Grammar;->debuggingOutput:Z

    .line 928
    .line 929
    if-eqz v7, :cond_25

    .line 930
    .line 931
    new-instance v7, Ljava/lang/StringBuffer;

    .line 932
    .line 933
    invoke-direct {v7, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 934
    .line 935
    .line 936
    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 937
    .line 938
    .line 939
    const-string v0, "&& fireSemanticPredicateEvaluated(antlr.debug.SemanticPredicateEvent.PREDICTING,"

    .line 940
    .line 941
    invoke-virtual {v7, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 942
    .line 943
    .line 944
    iget-object v0, v1, Lantlr/CodeGenerator;->charFormatter:Lantlr/CharFormatter;

    .line 945
    .line 946
    invoke-interface {v0, v3}, Lantlr/CharFormatter;->escapeString(Ljava/lang/String;)Ljava/lang/String;

    .line 947
    .line 948
    .line 949
    move-result-object v0

    .line 950
    invoke-virtual {v1, v0}, Lantlr/JavaCodeGenerator;->addSemPred(Ljava/lang/String;)I

    .line 951
    .line 952
    .line 953
    move-result v0

    .line 954
    invoke-virtual {v7, v0}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 955
    .line 956
    .line 957
    const-string v0, ","

    .line 958
    .line 959
    invoke-virtual {v7, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 960
    .line 961
    .line 962
    invoke-virtual {v7, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 963
    .line 964
    .line 965
    invoke-virtual {v7, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 966
    .line 967
    .line 968
    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 969
    .line 970
    .line 971
    move-result-object v9

    .line 972
    goto :goto_17

    .line 973
    :cond_25
    new-instance v7, Ljava/lang/StringBuffer;

    .line 974
    .line 975
    invoke-direct {v7, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 976
    .line 977
    .line 978
    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 979
    .line 980
    .line 981
    const-string v0, "&&("

    .line 982
    .line 983
    invoke-virtual {v7, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 984
    .line 985
    .line 986
    invoke-virtual {v7, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 987
    .line 988
    .line 989
    invoke-virtual {v7, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 990
    .line 991
    .line 992
    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 993
    .line 994
    .line 995
    move-result-object v9

    .line 996
    goto :goto_17

    .line 997
    :cond_26
    move-object/from16 v21, v3

    .line 998
    .line 999
    move-object/from16 v25, v11

    .line 1000
    .line 1001
    :goto_17
    if-lez v8, :cond_28

    .line 1002
    .line 1003
    iget-object v0, v14, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 1004
    .line 1005
    if-eqz v0, :cond_27

    .line 1006
    .line 1007
    invoke-virtual {v0}, Lantlr/GrammarElement;->getLine()I

    .line 1008
    .line 1009
    .line 1010
    move-result v0

    .line 1011
    invoke-virtual {v1, v5, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 1012
    .line 1013
    .line 1014
    iget v0, v1, Lantlr/CodeGenerator;->tabs:I

    .line 1015
    .line 1016
    const/4 v2, 0x1

    .line 1017
    add-int/2addr v0, v2

    .line 1018
    iput v0, v1, Lantlr/CodeGenerator;->tabs:I

    .line 1019
    .line 1020
    iget-object v0, v14, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 1021
    .line 1022
    invoke-virtual {v1, v0, v9}, Lantlr/JavaCodeGenerator;->genSynPred(Lantlr/SynPredBlock;Ljava/lang/String;)V

    .line 1023
    .line 1024
    .line 1025
    add-int/lit8 v10, v10, 0x1

    .line 1026
    .line 1027
    goto :goto_18

    .line 1028
    :cond_27
    new-instance v0, Ljava/lang/StringBuffer;

    .line 1029
    .line 1030
    invoke-direct {v0, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 1031
    .line 1032
    .line 1033
    invoke-virtual {v0, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1034
    .line 1035
    .line 1036
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1037
    .line 1038
    .line 1039
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 1040
    .line 1041
    .line 1042
    move-result-object v0

    .line 1043
    invoke-virtual {v1, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 1044
    .line 1045
    .line 1046
    goto :goto_18

    .line 1047
    :cond_28
    iget-object v0, v14, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 1048
    .line 1049
    if-eqz v0, :cond_29

    .line 1050
    .line 1051
    invoke-virtual {v1, v0, v9}, Lantlr/JavaCodeGenerator;->genSynPred(Lantlr/SynPredBlock;Ljava/lang/String;)V

    .line 1052
    .line 1053
    .line 1054
    goto :goto_18

    .line 1055
    :cond_29
    iget-object v0, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 1056
    .line 1057
    instance-of v0, v0, Lantlr/TreeWalkerGrammar;

    .line 1058
    .line 1059
    if-eqz v0, :cond_2a

    .line 1060
    .line 1061
    invoke-virtual {v1, v12}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 1062
    .line 1063
    .line 1064
    :cond_2a
    new-instance v0, Ljava/lang/StringBuffer;

    .line 1065
    .line 1066
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 1067
    .line 1068
    .line 1069
    invoke-virtual {v0, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1070
    .line 1071
    .line 1072
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1073
    .line 1074
    .line 1075
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 1076
    .line 1077
    .line 1078
    move-result-object v0

    .line 1079
    invoke-virtual {v1, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_1

    .line 1080
    .line 1081
    .line 1082
    :goto_18
    :try_start_1a
    iput v15, v1, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 1083
    .line 1084
    add-int/lit8 v8, v8, 0x1

    .line 1085
    .line 1086
    iget v0, v1, Lantlr/CodeGenerator;->tabs:I

    .line 1087
    .line 1088
    const/4 v2, 0x1

    .line 1089
    add-int/2addr v0, v2

    .line 1090
    iput v0, v1, Lantlr/CodeGenerator;->tabs:I

    .line 1091
    .line 1092
    move-object/from16 v0, p1

    .line 1093
    .line 1094
    invoke-virtual {v1, v14, v0}, Lantlr/JavaCodeGenerator;->genAlt(Lantlr/Alternative;Lantlr/AlternativeBlock;)V

    .line 1095
    .line 1096
    .line 1097
    iget v3, v1, Lantlr/CodeGenerator;->tabs:I

    .line 1098
    .line 1099
    sub-int/2addr v3, v2

    .line 1100
    iput v3, v1, Lantlr/CodeGenerator;->tabs:I

    .line 1101
    .line 1102
    move-object/from16 v3, v24

    .line 1103
    .line 1104
    invoke-virtual {v1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 1105
    .line 1106
    .line 1107
    :goto_19
    add-int/lit8 v4, v23, 0x1

    .line 1108
    .line 1109
    move/from16 v5, p2

    .line 1110
    .line 1111
    move-object v13, v3

    .line 1112
    move/from16 v7, v18

    .line 1113
    .line 1114
    move-object/from16 v9, v19

    .line 1115
    .line 1116
    move/from16 v6, v20

    .line 1117
    .line 1118
    move-object/from16 v3, v21

    .line 1119
    .line 1120
    move/from16 v2, v22

    .line 1121
    .line 1122
    move-object/from16 v11, v25

    .line 1123
    .line 1124
    goto/16 :goto_e

    .line 1125
    .line 1126
    :catchall_2
    move-exception v0

    .line 1127
    move/from16 v2, v22

    .line 1128
    .line 1129
    goto :goto_1b

    .line 1130
    :catchall_3
    move-exception v0

    .line 1131
    move/from16 v22, v2

    .line 1132
    .line 1133
    :goto_1a
    iput v15, v1, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 1134
    .line 1135
    throw v0

    .line 1136
    :catchall_4
    move-exception v0

    .line 1137
    move/from16 v22, v2

    .line 1138
    .line 1139
    goto :goto_1b

    .line 1140
    :cond_2b
    move/from16 v22, v2

    .line 1141
    .line 1142
    move-object/from16 v21, v3

    .line 1143
    .line 1144
    move/from16 v17, v4

    .line 1145
    .line 1146
    move/from16 v18, v7

    .line 1147
    .line 1148
    move-object/from16 v19, v9

    .line 1149
    .line 1150
    const/4 v2, 0x1

    .line 1151
    invoke-virtual {v0, v8}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 1152
    .line 1153
    .line 1154
    move-result-object v3

    .line 1155
    invoke-static {v3}, Lantlr/JavaCodeGenerator;->suitableForCaseExpression(Lantlr/Alternative;)Z

    .line 1156
    .line 1157
    .line 1158
    move-result v3
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_2

    .line 1159
    if-eqz v3, :cond_2c

    .line 1160
    .line 1161
    add-int/lit8 v10, v10, 0x1

    .line 1162
    .line 1163
    :cond_2c
    add-int/lit8 v8, v8, 0x1

    .line 1164
    .line 1165
    move/from16 v4, v17

    .line 1166
    .line 1167
    move/from16 v7, v18

    .line 1168
    .line 1169
    move-object/from16 v9, v19

    .line 1170
    .line 1171
    move-object/from16 v3, v21

    .line 1172
    .line 1173
    move/from16 v2, v22

    .line 1174
    .line 1175
    const/4 v5, 0x0

    .line 1176
    const/4 v6, 0x1

    .line 1177
    goto/16 :goto_3

    .line 1178
    .line 1179
    :goto_1b
    iput v2, v1, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 1180
    .line 1181
    throw v0
.end method

.method public genHeader()V
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    const-string v1, "// $ANTLR "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lantlr/Tool;->version:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 11
    .line 12
    .line 13
    const-string v1, ": "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 16
    .line 17
    .line 18
    const-string v1, "\""

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 21
    .line 22
    .line 23
    iget-object v2, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 24
    .line 25
    iget-object v3, v2, Lantlr/Tool;->grammarFile:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v2, v3}, Lantlr/Tool;->fileMinusPath(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 35
    .line 36
    .line 37
    const-string v2, " -> "

    .line 38
    .line 39
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 46
    .line 47
    invoke-virtual {v1}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 52
    .line 53
    .line 54
    const-string v1, ".java\"$"

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    const/16 v1, -0x3e7

    .line 64
    .line 65
    invoke-virtual {p0, v0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public genMatch(Lantlr/GrammarAtom;)V
    .locals 3

    .line 2
    instance-of v0, p1, Lantlr/StringLiteralElement;

    if-eqz v0, :cond_1

    .line 3
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/LexerGrammar;

    if-eqz v0, :cond_0

    .line 4
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->genMatchUsingAtomText(Lantlr/GrammarAtom;)V

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->genMatchUsingAtomTokenType(Lantlr/GrammarAtom;)V

    goto :goto_0

    .line 6
    :cond_1
    instance-of v0, p1, Lantlr/CharLiteralElement;

    if-eqz v0, :cond_3

    .line 7
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/LexerGrammar;

    if-eqz v0, :cond_2

    .line 8
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->genMatchUsingAtomText(Lantlr/GrammarAtom;)V

    goto :goto_0

    .line 9
    :cond_2
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "cannot ref character literals in grammar: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lantlr/Tool;->error(Ljava/lang/String;)V

    goto :goto_0

    .line 10
    :cond_3
    instance-of v0, p1, Lantlr/TokenRefElement;

    if-eqz v0, :cond_4

    .line 11
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->genMatchUsingAtomText(Lantlr/GrammarAtom;)V

    goto :goto_0

    .line 12
    :cond_4
    instance-of v0, p1, Lantlr/WildcardElement;

    if-eqz v0, :cond_5

    .line 13
    check-cast p1, Lantlr/WildcardElement;

    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->gen(Lantlr/WildcardElement;)V

    :cond_5
    :goto_0
    return-void
.end method

.method public genMatch(Lantlr/collections/impl/BitSet;)V
    .locals 0

    .line 1
    return-void
.end method

.method public genMatchUsingAtomText(Lantlr/GrammarAtom;)V
    .locals 4

    .line 1
    iget v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iput v1, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 8
    .line 9
    const-string v1, ""

    .line 10
    .line 11
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 12
    .line 13
    instance-of v3, v2, Lantlr/TreeWalkerGrammar;

    .line 14
    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    const-string v1, "_t,"

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    goto :goto_3

    .line 22
    :cond_0
    :goto_0
    instance-of v2, v2, Lantlr/LexerGrammar;

    .line 23
    .line 24
    const/4 v3, 0x3

    .line 25
    if-eqz v2, :cond_2

    .line 26
    .line 27
    iget-boolean v2, p0, Lantlr/JavaCodeGenerator;->saveText:Z

    .line 28
    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-ne v2, v3, :cond_2

    .line 36
    .line 37
    :cond_1
    const-string v2, "_saveIndex=text.length();"

    .line 38
    .line 39
    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :cond_2
    iget-boolean v2, p1, Lantlr/GrammarAtom;->not:Z

    .line 43
    .line 44
    if-eqz v2, :cond_3

    .line 45
    .line 46
    const-string v2, "matchNot("

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    const-string v2, "match("

    .line 50
    .line 51
    :goto_1
    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->print(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const/16 v2, -0x3e7

    .line 55
    .line 56
    invoke-virtual {p0, v1, v2}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    iget-object v1, p1, Lantlr/GrammarAtom;->atomText:Ljava/lang/String;

    .line 60
    .line 61
    const-string v2, "EOF"

    .line 62
    .line 63
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_4

    .line 68
    .line 69
    const-string v1, "Token.EOF_TYPE"

    .line 70
    .line 71
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_4
    iget-object v1, p1, Lantlr/GrammarAtom;->atomText:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    :goto_2
    const-string v1, ");"

    .line 81
    .line 82
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->_println(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 86
    .line 87
    instance-of v1, v1, Lantlr/LexerGrammar;

    .line 88
    .line 89
    if-eqz v1, :cond_6

    .line 90
    .line 91
    iget-boolean v1, p0, Lantlr/JavaCodeGenerator;->saveText:Z

    .line 92
    .line 93
    if-eqz v1, :cond_5

    .line 94
    .line 95
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    if-ne p1, v3, :cond_6

    .line 100
    .line 101
    :cond_5
    const-string p1, "text.setLength(_saveIndex);"

    .line 102
    .line 103
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 104
    .line 105
    .line 106
    :cond_6
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 107
    .line 108
    return-void

    .line 109
    :goto_3
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 110
    .line 111
    throw p1
.end method

.method public genMatchUsingAtomTokenType(Lantlr/GrammarAtom;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    instance-of v0, v0, Lantlr/TreeWalkerGrammar;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "_t,"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v0, ""

    .line 11
    .line 12
    :goto_0
    new-instance v1, Ljava/lang/StringBuffer;

    .line 13
    .line 14
    invoke-direct {v1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getType()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-direct {p0, v0}, Lantlr/JavaCodeGenerator;->getValueString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v1, Ljava/lang/StringBuffer;

    .line 33
    .line 34
    iget-boolean v2, p1, Lantlr/GrammarAtom;->not:Z

    .line 35
    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    const-string v2, "matchNot("

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const-string v2, "match("

    .line 42
    .line 43
    :goto_1
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 47
    .line 48
    .line 49
    const-string v0, ");"

    .line 50
    .line 51
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    invoke-virtual {p0, v0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public genNextToken()V
    .locals 15

    .line 1
    const-string v0, "resetText();"

    .line 2
    .line 3
    const-string v1, "public"

    .line 4
    .line 5
    iget v2, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 6
    .line 7
    const/16 v3, -0x3e7

    .line 8
    .line 9
    :try_start_0
    iput v3, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    :goto_0
    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 14
    .line 15
    iget-object v5, v5, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    .line 16
    .line 17
    invoke-virtual {v5}, Lantlr/collections/impl/Vector;->size()I

    .line 18
    .line 19
    .line 20
    move-result v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    const-string v6, "\t\tthrow new TokenStreamException(cse.getMessage());"

    .line 22
    .line 23
    const-string v7, "public Token nextToken() throws TokenStreamException {"

    .line 24
    .line 25
    const-string v8, "\t}"

    .line 26
    .line 27
    const-string v9, ""

    .line 28
    .line 29
    const-string v10, "}"

    .line 30
    .line 31
    if-lt v4, v5, :cond_0

    .line 32
    .line 33
    :try_start_1
    invoke-virtual {p0, v9}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string v0, "\ttry {uponEOF();}"

    .line 40
    .line 41
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const-string v0, "\tcatch(CharStreamIOException csioe) {"

    .line 45
    .line 46
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const-string v0, "\t\tthrow new TokenStreamIOException(csioe.io);"

    .line 50
    .line 51
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, v8}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const-string v0, "\tcatch(CharStreamException cse) {"

    .line 58
    .line 59
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v6}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, v8}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const-string v0, "\treturn new CommonToken(Token.EOF_TYPE, \"\");"

    .line 69
    .line 70
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v10}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, v9}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 77
    .line 78
    .line 79
    iput v2, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 80
    .line 81
    return-void

    .line 82
    :catchall_0
    move-exception v0

    .line 83
    goto/16 :goto_7

    .line 84
    .line 85
    :cond_0
    :try_start_2
    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 86
    .line 87
    iget-object v5, v5, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    .line 88
    .line 89
    invoke-virtual {v5, v4}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    check-cast v5, Lantlr/RuleSymbol;

    .line 94
    .line 95
    invoke-virtual {v5}, Lantlr/RuleSymbol;->isDefined()Z

    .line 96
    .line 97
    .line 98
    move-result v11

    .line 99
    if-eqz v11, :cond_f

    .line 100
    .line 101
    iget-object v5, v5, Lantlr/RuleSymbol;->access:Ljava/lang/String;

    .line 102
    .line 103
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v5

    .line 107
    if-eqz v5, :cond_f

    .line 108
    .line 109
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 110
    .line 111
    iget-object v5, v4, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    .line 112
    .line 113
    const-string v11, "nextToken"

    .line 114
    .line 115
    invoke-static {v4, v5, v11}, Lantlr/MakeGrammar;->createNextTokenRule(Lantlr/Grammar;Lantlr/collections/impl/Vector;Ljava/lang/String;)Lantlr/RuleBlock;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    new-instance v5, Lantlr/RuleSymbol;

    .line 120
    .line 121
    const-string v11, "mnextToken"

    .line 122
    .line 123
    invoke-direct {v5, v11}, Lantlr/RuleSymbol;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v5}, Lantlr/RuleSymbol;->setDefined()V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v5, v4}, Lantlr/RuleSymbol;->setBlock(Lantlr/RuleBlock;)V

    .line 130
    .line 131
    .line 132
    const-string v11, "private"

    .line 133
    .line 134
    iput-object v11, v5, Lantlr/RuleSymbol;->access:Ljava/lang/String;

    .line 135
    .line 136
    iget-object v11, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 137
    .line 138
    invoke-virtual {v11, v5}, Lantlr/Grammar;->define(Lantlr/RuleSymbol;)V

    .line 139
    .line 140
    .line 141
    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 142
    .line 143
    iget-object v5, v5, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    .line 144
    .line 145
    invoke-interface {v5, v4}, Lantlr/LLkGrammarAnalyzer;->deterministic(Lantlr/AlternativeBlock;)Z

    .line 146
    .line 147
    .line 148
    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 149
    .line 150
    move-object v11, v5

    .line 151
    check-cast v11, Lantlr/LexerGrammar;

    .line 152
    .line 153
    iget-boolean v11, v11, Lantlr/LexerGrammar;->filterMode:Z

    .line 154
    .line 155
    if-eqz v11, :cond_1

    .line 156
    .line 157
    check-cast v5, Lantlr/LexerGrammar;

    .line 158
    .line 159
    iget-object v5, v5, Lantlr/LexerGrammar;->filterRule:Ljava/lang/String;

    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_1
    const/4 v5, 0x0

    .line 163
    :goto_1
    invoke-virtual {p0, v9}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    iget v7, p0, Lantlr/CodeGenerator;->tabs:I

    .line 170
    .line 171
    const/4 v11, 0x1

    .line 172
    add-int/2addr v7, v11

    .line 173
    iput v7, p0, Lantlr/CodeGenerator;->tabs:I

    .line 174
    .line 175
    const-string v7, "Token theRetToken=null;"

    .line 176
    .line 177
    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    const-string v7, "tryAgain:"

    .line 181
    .line 182
    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->_println(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    const-string v7, "for (;;) {"

    .line 186
    .line 187
    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    iget v7, p0, Lantlr/CodeGenerator;->tabs:I

    .line 191
    .line 192
    add-int/2addr v7, v11

    .line 193
    iput v7, p0, Lantlr/CodeGenerator;->tabs:I

    .line 194
    .line 195
    const-string v7, "Token _token = null;"

    .line 196
    .line 197
    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    const-string v7, "int _ttype = Token.INVALID_TYPE;"

    .line 201
    .line 202
    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 206
    .line 207
    check-cast v7, Lantlr/LexerGrammar;

    .line 208
    .line 209
    iget-boolean v7, v7, Lantlr/LexerGrammar;->filterMode:Z

    .line 210
    .line 211
    if-eqz v7, :cond_5

    .line 212
    .line 213
    const-string v7, "setCommitToPath(false);"

    .line 214
    .line 215
    invoke-virtual {p0, v7}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    if-eqz v5, :cond_5

    .line 219
    .line 220
    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 221
    .line 222
    invoke-static {v5}, Lantlr/CodeGenerator;->encodeLexerRuleName(Ljava/lang/String;)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v12

    .line 226
    invoke-virtual {v7, v12}, Lantlr/Grammar;->isDefined(Ljava/lang/String;)Z

    .line 227
    .line 228
    .line 229
    move-result v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 230
    const-string v12, " does not exist in this lexer"

    .line 231
    .line 232
    const-string v13, "Filter rule "

    .line 233
    .line 234
    if-nez v7, :cond_2

    .line 235
    .line 236
    :try_start_3
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 237
    .line 238
    iget-object v1, v1, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 239
    .line 240
    new-instance v7, Ljava/lang/StringBuffer;

    .line 241
    .line 242
    invoke-direct {v7, v13}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v7, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 246
    .line 247
    .line 248
    invoke-virtual {v7, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 249
    .line 250
    .line 251
    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v7

    .line 255
    invoke-virtual {v1, v7}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    goto :goto_2

    .line 259
    :cond_2
    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 260
    .line 261
    invoke-static {v5}, Lantlr/CodeGenerator;->encodeLexerRuleName(Ljava/lang/String;)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v14

    .line 265
    invoke-virtual {v7, v14}, Lantlr/Grammar;->getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;

    .line 266
    .line 267
    .line 268
    move-result-object v7

    .line 269
    check-cast v7, Lantlr/RuleSymbol;

    .line 270
    .line 271
    invoke-virtual {v7}, Lantlr/RuleSymbol;->isDefined()Z

    .line 272
    .line 273
    .line 274
    move-result v14

    .line 275
    if-nez v14, :cond_3

    .line 276
    .line 277
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 278
    .line 279
    iget-object v1, v1, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 280
    .line 281
    new-instance v7, Ljava/lang/StringBuffer;

    .line 282
    .line 283
    invoke-direct {v7, v13}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v7, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 287
    .line 288
    .line 289
    invoke-virtual {v7, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 290
    .line 291
    .line 292
    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v7

    .line 296
    invoke-virtual {v1, v7}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    goto :goto_2

    .line 300
    :cond_3
    iget-object v7, v7, Lantlr/RuleSymbol;->access:Ljava/lang/String;

    .line 301
    .line 302
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    move-result v1

    .line 306
    if-eqz v1, :cond_4

    .line 307
    .line 308
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 309
    .line 310
    iget-object v1, v1, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 311
    .line 312
    new-instance v7, Ljava/lang/StringBuffer;

    .line 313
    .line 314
    invoke-direct {v7, v13}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v7, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 318
    .line 319
    .line 320
    const-string v12, " must be protected"

    .line 321
    .line 322
    invoke-virtual {v7, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 323
    .line 324
    .line 325
    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v7

    .line 329
    invoke-virtual {v1, v7}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    :cond_4
    :goto_2
    const-string v1, "int _m;"

    .line 333
    .line 334
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    const-string v1, "_m = mark();"

    .line 338
    .line 339
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    :cond_5
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    const-string v1, "try {   // for char stream error handling"

    .line 346
    .line 347
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 348
    .line 349
    .line 350
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 351
    .line 352
    add-int/2addr v1, v11

    .line 353
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 354
    .line 355
    const-string v1, "try {   // for lexical error handling"

    .line 356
    .line 357
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 361
    .line 362
    add-int/2addr v1, v11

    .line 363
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 364
    .line 365
    const/4 v1, 0x0

    .line 366
    :goto_3
    invoke-virtual {v4}, Lantlr/AlternativeBlock;->getAlternatives()Lantlr/collections/impl/Vector;

    .line 367
    .line 368
    .line 369
    move-result-object v7

    .line 370
    invoke-virtual {v7}, Lantlr/collections/impl/Vector;->size()I

    .line 371
    .line 372
    .line 373
    move-result v7

    .line 374
    if-lt v1, v7, :cond_d

    .line 375
    .line 376
    const-string v1, "line.separator"

    .line 377
    .line 378
    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v1

    .line 382
    invoke-virtual {p0, v4, v3}, Lantlr/JavaCodeGenerator;->genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/JavaBlockFinishingInfo;

    .line 383
    .line 384
    .line 385
    move-result-object v3

    .line 386
    const-string v7, "if (LA(1)==EOF_CHAR) {uponEOF(); _returnToken = makeToken(Token.EOF_TYPE);}"

    .line 387
    .line 388
    new-instance v12, Ljava/lang/StringBuffer;

    .line 389
    .line 390
    invoke-direct {v12, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    invoke-virtual {v12, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 394
    .line 395
    .line 396
    const-string v7, "\t\t\t\t"

    .line 397
    .line 398
    invoke-virtual {v12, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 399
    .line 400
    .line 401
    invoke-virtual {v12}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    move-result-object v7

    .line 405
    iget-object v12, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 406
    .line 407
    check-cast v12, Lantlr/LexerGrammar;

    .line 408
    .line 409
    iget-boolean v12, v12, Lantlr/LexerGrammar;->filterMode:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 410
    .line 411
    const-string v13, "(false);}"

    .line 412
    .line 413
    const-string v14, "else {"

    .line 414
    .line 415
    if-eqz v12, :cond_7

    .line 416
    .line 417
    if-nez v5, :cond_6

    .line 418
    .line 419
    :try_start_4
    new-instance v1, Ljava/lang/StringBuffer;

    .line 420
    .line 421
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v7

    .line 425
    invoke-direct {v1, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    const-string v7, "else {consume(); continue tryAgain;}"

    .line 429
    .line 430
    invoke-virtual {v1, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 431
    .line 432
    .line 433
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v1

    .line 437
    goto :goto_4

    .line 438
    :cond_6
    new-instance v12, Ljava/lang/StringBuffer;

    .line 439
    .line 440
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v7

    .line 444
    invoke-direct {v12, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 445
    .line 446
    .line 447
    invoke-virtual {v12, v14}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 448
    .line 449
    .line 450
    invoke-virtual {v12, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 451
    .line 452
    .line 453
    const-string v7, "\t\t\t\t\tcommit();"

    .line 454
    .line 455
    invoke-virtual {v12, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 456
    .line 457
    .line 458
    invoke-virtual {v12, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 459
    .line 460
    .line 461
    const-string v7, "\t\t\t\t\ttry {m"

    .line 462
    .line 463
    invoke-virtual {v12, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 464
    .line 465
    .line 466
    invoke-virtual {v12, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 467
    .line 468
    .line 469
    invoke-virtual {v12, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 470
    .line 471
    .line 472
    invoke-virtual {v12, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 473
    .line 474
    .line 475
    const-string v7, "\t\t\t\t\tcatch(RecognitionException e) {"

    .line 476
    .line 477
    invoke-virtual {v12, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 478
    .line 479
    .line 480
    invoke-virtual {v12, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 481
    .line 482
    .line 483
    const-string v7, "\t\t\t\t\t\t// catastrophic failure"

    .line 484
    .line 485
    invoke-virtual {v12, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 486
    .line 487
    .line 488
    invoke-virtual {v12, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 489
    .line 490
    .line 491
    const-string v7, "\t\t\t\t\t\treportError(e);"

    .line 492
    .line 493
    invoke-virtual {v12, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 494
    .line 495
    .line 496
    invoke-virtual {v12, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 497
    .line 498
    .line 499
    const-string v7, "\t\t\t\t\t\tconsume();"

    .line 500
    .line 501
    invoke-virtual {v12, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 502
    .line 503
    .line 504
    invoke-virtual {v12, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 505
    .line 506
    .line 507
    const-string v7, "\t\t\t\t\t}"

    .line 508
    .line 509
    invoke-virtual {v12, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 510
    .line 511
    .line 512
    invoke-virtual {v12, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 513
    .line 514
    .line 515
    const-string v7, "\t\t\t\t\tcontinue tryAgain;"

    .line 516
    .line 517
    invoke-virtual {v12, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 518
    .line 519
    .line 520
    invoke-virtual {v12, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 521
    .line 522
    .line 523
    const-string v1, "\t\t\t\t}"

    .line 524
    .line 525
    invoke-virtual {v12, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 526
    .line 527
    .line 528
    invoke-virtual {v12}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object v1

    .line 532
    goto :goto_4

    .line 533
    :cond_7
    new-instance v1, Ljava/lang/StringBuffer;

    .line 534
    .line 535
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 536
    .line 537
    .line 538
    move-result-object v7

    .line 539
    invoke-direct {v1, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 540
    .line 541
    .line 542
    invoke-virtual {v1, v14}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 543
    .line 544
    .line 545
    iget-object v7, p0, Lantlr/JavaCodeGenerator;->throwNoViable:Ljava/lang/String;

    .line 546
    .line 547
    invoke-virtual {v1, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 548
    .line 549
    .line 550
    invoke-virtual {v1, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 551
    .line 552
    .line 553
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 554
    .line 555
    .line 556
    move-result-object v1

    .line 557
    :goto_4
    invoke-virtual {v4}, Lantlr/GrammarElement;->getLine()I

    .line 558
    .line 559
    .line 560
    move-result v7

    .line 561
    invoke-direct {p0, v3, v1, v7}, Lantlr/JavaCodeGenerator;->genBlockFinish(Lantlr/JavaBlockFinishingInfo;Ljava/lang/String;I)V

    .line 562
    .line 563
    .line 564
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 565
    .line 566
    check-cast v1, Lantlr/LexerGrammar;

    .line 567
    .line 568
    iget-boolean v1, v1, Lantlr/LexerGrammar;->filterMode:Z

    .line 569
    .line 570
    if-eqz v1, :cond_8

    .line 571
    .line 572
    if-eqz v5, :cond_8

    .line 573
    .line 574
    const-string v1, "commit();"

    .line 575
    .line 576
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 577
    .line 578
    .line 579
    :cond_8
    const-string v1, "if ( _returnToken==null ) continue tryAgain; // found SKIP token"

    .line 580
    .line 581
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 582
    .line 583
    .line 584
    const-string v1, "_ttype = _returnToken.getType();"

    .line 585
    .line 586
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 587
    .line 588
    .line 589
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 590
    .line 591
    check-cast v1, Lantlr/LexerGrammar;

    .line 592
    .line 593
    invoke-virtual {v1}, Lantlr/LexerGrammar;->getTestLiterals()Z

    .line 594
    .line 595
    .line 596
    move-result v1

    .line 597
    if-eqz v1, :cond_9

    .line 598
    .line 599
    invoke-direct {p0}, Lantlr/JavaCodeGenerator;->genLiteralsTest()V

    .line 600
    .line 601
    .line 602
    :cond_9
    const-string v1, "_returnToken.setType(_ttype);"

    .line 603
    .line 604
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 605
    .line 606
    .line 607
    const-string v1, "return _returnToken;"

    .line 608
    .line 609
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 610
    .line 611
    .line 612
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 613
    .line 614
    sub-int/2addr v1, v11

    .line 615
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 616
    .line 617
    invoke-virtual {p0, v10}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 618
    .line 619
    .line 620
    const-string v1, "catch (RecognitionException e) {"

    .line 621
    .line 622
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 623
    .line 624
    .line 625
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 626
    .line 627
    add-int/2addr v1, v11

    .line 628
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 629
    .line 630
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 631
    .line 632
    check-cast v1, Lantlr/LexerGrammar;

    .line 633
    .line 634
    iget-boolean v1, v1, Lantlr/LexerGrammar;->filterMode:Z

    .line 635
    .line 636
    if-eqz v1, :cond_b

    .line 637
    .line 638
    if-nez v5, :cond_a

    .line 639
    .line 640
    const-string v0, "if ( !getCommitToPath() ) {consume(); continue tryAgain;}"

    .line 641
    .line 642
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 643
    .line 644
    .line 645
    goto :goto_5

    .line 646
    :cond_a
    const-string v1, "if ( !getCommitToPath() ) {"

    .line 647
    .line 648
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 649
    .line 650
    .line 651
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 652
    .line 653
    add-int/2addr v1, v11

    .line 654
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 655
    .line 656
    const-string v1, "rewind(_m);"

    .line 657
    .line 658
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 659
    .line 660
    .line 661
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 662
    .line 663
    .line 664
    new-instance v0, Ljava/lang/StringBuffer;

    .line 665
    .line 666
    const-string v1, "try {m"

    .line 667
    .line 668
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 669
    .line 670
    .line 671
    invoke-virtual {v0, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 672
    .line 673
    .line 674
    invoke-virtual {v0, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 675
    .line 676
    .line 677
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 678
    .line 679
    .line 680
    move-result-object v0

    .line 681
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 682
    .line 683
    .line 684
    const-string v0, "catch(RecognitionException ee) {"

    .line 685
    .line 686
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 687
    .line 688
    .line 689
    const-string v0, "\t// horrendous failure: error in filter rule"

    .line 690
    .line 691
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 692
    .line 693
    .line 694
    const-string v0, "\treportError(ee);"

    .line 695
    .line 696
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 697
    .line 698
    .line 699
    const-string v0, "\tconsume();"

    .line 700
    .line 701
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 702
    .line 703
    .line 704
    invoke-virtual {p0, v10}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 705
    .line 706
    .line 707
    const-string v0, "continue tryAgain;"

    .line 708
    .line 709
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 710
    .line 711
    .line 712
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 713
    .line 714
    sub-int/2addr v0, v11

    .line 715
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 716
    .line 717
    invoke-virtual {p0, v10}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 718
    .line 719
    .line 720
    :cond_b
    :goto_5
    invoke-virtual {v4}, Lantlr/RuleBlock;->getDefaultErrorHandler()Z

    .line 721
    .line 722
    .line 723
    move-result v0

    .line 724
    if-eqz v0, :cond_c

    .line 725
    .line 726
    const-string v0, "reportError(e);"

    .line 727
    .line 728
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 729
    .line 730
    .line 731
    const-string v0, "consume();"

    .line 732
    .line 733
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 734
    .line 735
    .line 736
    goto :goto_6

    .line 737
    :cond_c
    const-string v0, "throw new TokenStreamRecognitionException(e);"

    .line 738
    .line 739
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 740
    .line 741
    .line 742
    :goto_6
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 743
    .line 744
    sub-int/2addr v0, v11

    .line 745
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 746
    .line 747
    invoke-virtual {p0, v10}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 748
    .line 749
    .line 750
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 751
    .line 752
    sub-int/2addr v0, v11

    .line 753
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 754
    .line 755
    invoke-virtual {p0, v10}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 756
    .line 757
    .line 758
    const-string v0, "catch (CharStreamException cse) {"

    .line 759
    .line 760
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 761
    .line 762
    .line 763
    const-string v0, "\tif ( cse instanceof CharStreamIOException ) {"

    .line 764
    .line 765
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 766
    .line 767
    .line 768
    const-string v0, "\t\tthrow new TokenStreamIOException(((CharStreamIOException)cse).io);"

    .line 769
    .line 770
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 771
    .line 772
    .line 773
    invoke-virtual {p0, v8}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 774
    .line 775
    .line 776
    const-string v0, "\telse {"

    .line 777
    .line 778
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 779
    .line 780
    .line 781
    invoke-virtual {p0, v6}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 782
    .line 783
    .line 784
    invoke-virtual {p0, v8}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 785
    .line 786
    .line 787
    invoke-virtual {p0, v10}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 788
    .line 789
    .line 790
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 791
    .line 792
    sub-int/2addr v0, v11

    .line 793
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 794
    .line 795
    invoke-virtual {p0, v10}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 796
    .line 797
    .line 798
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 799
    .line 800
    sub-int/2addr v0, v11

    .line 801
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 802
    .line 803
    invoke-virtual {p0, v10}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 804
    .line 805
    .line 806
    invoke-virtual {p0, v9}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 807
    .line 808
    .line 809
    iput v2, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 810
    .line 811
    return-void

    .line 812
    :cond_d
    :try_start_5
    invoke-virtual {v4, v1}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 813
    .line 814
    .line 815
    move-result-object v7

    .line 816
    iget-object v12, v7, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    .line 817
    .line 818
    aget-object v12, v12, v11

    .line 819
    .line 820
    invoke-virtual {v12}, Lantlr/Lookahead;->containsEpsilon()Z

    .line 821
    .line 822
    .line 823
    move-result v12

    .line 824
    if-eqz v12, :cond_e

    .line 825
    .line 826
    iget-object v7, v7, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 827
    .line 828
    check-cast v7, Lantlr/RuleRefElement;

    .line 829
    .line 830
    iget-object v7, v7, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 831
    .line 832
    invoke-static {v7}, Lantlr/CodeGenerator;->decodeLexerRuleName(Ljava/lang/String;)Ljava/lang/String;

    .line 833
    .line 834
    .line 835
    move-result-object v7

    .line 836
    iget-object v12, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 837
    .line 838
    new-instance v13, Ljava/lang/StringBuffer;

    .line 839
    .line 840
    const-string v14, "public lexical rule "

    .line 841
    .line 842
    invoke-direct {v13, v14}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 843
    .line 844
    .line 845
    invoke-virtual {v13, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 846
    .line 847
    .line 848
    const-string v7, " is optional (can match \"nothing\")"

    .line 849
    .line 850
    invoke-virtual {v13, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 851
    .line 852
    .line 853
    invoke-virtual {v13}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 854
    .line 855
    .line 856
    move-result-object v7

    .line 857
    invoke-virtual {v12, v7}, Lantlr/Tool;->warning(Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 858
    .line 859
    .line 860
    :cond_e
    add-int/lit8 v1, v1, 0x1

    .line 861
    .line 862
    goto/16 :goto_3

    .line 863
    .line 864
    :cond_f
    add-int/lit8 v4, v4, 0x1

    .line 865
    .line 866
    goto/16 :goto_0

    .line 867
    .line 868
    :goto_7
    iput v2, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 869
    .line 870
    throw v0
.end method

.method public genRule(Lantlr/RuleSymbol;ZI)V
    .locals 19

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move/from16 v2, p3

    const/4 v3, 0x1

    .line 1
    iput v3, v1, Lantlr/CodeGenerator;->tabs:I

    .line 2
    iget-boolean v4, v1, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    const-string v5, ")"

    if-eqz v4, :cond_0

    sget-object v4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v6, Ljava/lang/StringBuffer;

    const-string v7, "genRule("

    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 3
    :cond_0
    invoke-virtual/range {p1 .. p1}, Lantlr/RuleSymbol;->isDefined()Z

    move-result v4

    if-nez v4, :cond_1

    .line 4
    iget-object v2, v1, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, "undefined rule: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Lantlr/Tool;->error(Ljava/lang/String;)V

    return-void

    .line 5
    :cond_1
    invoke-virtual/range {p1 .. p1}, Lantlr/RuleSymbol;->getBlock()Lantlr/RuleBlock;

    move-result-object v4

    .line 6
    iget v6, v1, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 7
    :try_start_0
    invoke-virtual {v4}, Lantlr/GrammarElement;->getLine()I

    move-result v7

    iput v7, v1, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 8
    iput-object v4, v1, Lantlr/JavaCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 9
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v7

    iput-object v7, v1, Lantlr/JavaCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 10
    iget-object v7, v1, Lantlr/JavaCodeGenerator;->declaredASTVariables:Ljava/util/Hashtable;

    invoke-virtual {v7}, Ljava/util/Hashtable;->clear()V

    .line 11
    iget-boolean v7, v1, Lantlr/JavaCodeGenerator;->genAST:Z

    if-eqz v7, :cond_2

    .line 12
    invoke-virtual {v4}, Lantlr/AlternativeBlock;->getAutoGen()Z

    move-result v9

    if-eqz v9, :cond_2

    const/4 v9, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    move v2, v6

    goto/16 :goto_14

    :cond_2
    const/4 v9, 0x0

    :goto_0
    iput-boolean v9, v1, Lantlr/JavaCodeGenerator;->genAST:Z

    .line 13
    invoke-virtual {v4}, Lantlr/AlternativeBlock;->getAutoGen()Z

    move-result v9

    iput-boolean v9, v1, Lantlr/JavaCodeGenerator;->saveText:Z

    .line 14
    iget-object v9, v0, Lantlr/RuleSymbol;->comment:Ljava/lang/String;

    if-eqz v9, :cond_3

    .line 15
    invoke-virtual {v1, v9}, Lantlr/JavaCodeGenerator;->_println(Ljava/lang/String;)V

    .line 16
    :cond_3
    new-instance v9, Ljava/lang/StringBuffer;

    iget-object v10, v0, Lantlr/RuleSymbol;->access:Ljava/lang/String;

    invoke-static {v10}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v9, v10}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v10, " final "

    invoke-virtual {v9, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v1, v9}, Lantlr/JavaCodeGenerator;->print(Ljava/lang/String;)V

    .line 17
    iget-object v9, v4, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v10, " "

    if-eqz v9, :cond_4

    .line 18
    :try_start_1
    new-instance v11, Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Lantlr/GrammarElement;->getLine()I

    move-result v12

    invoke-virtual {v4}, Lantlr/GrammarElement;->getColumn()I

    move-result v13

    invoke-virtual {v1, v9, v12, v13}, Lantlr/CodeGenerator;->extractTypeOfAction(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-direct {v11, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v11}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v1, v9}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    goto :goto_1

    .line 19
    :cond_4
    const-string v9, "void "

    invoke-virtual {v1, v9}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    .line 20
    :goto_1
    new-instance v9, Ljava/lang/StringBuffer;

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v11

    invoke-direct {v9, v11}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v11, "("

    invoke-virtual {v9, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v1, v9}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    .line 21
    iget-object v9, v1, Lantlr/JavaCodeGenerator;->commonExtraParams:Ljava/lang/String;

    invoke-virtual {v1, v9}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    .line 22
    iget-object v9, v1, Lantlr/JavaCodeGenerator;->commonExtraParams:Ljava/lang/String;

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v9

    if-eqz v9, :cond_5

    iget-object v9, v4, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    if-eqz v9, :cond_5

    .line 23
    const-string v9, ","

    invoke-virtual {v1, v9}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    .line 24
    :cond_5
    iget-object v9, v4, Lantlr/RuleBlock;->argAction:Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const-string v11, ""

    if-eqz v9, :cond_6

    .line 25
    :try_start_2
    invoke-virtual {v1, v11}, Lantlr/JavaCodeGenerator;->_println(Ljava/lang/String;)V

    .line 26
    iget v9, v1, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v9, v3

    iput v9, v1, Lantlr/CodeGenerator;->tabs:I

    .line 27
    iget-object v9, v4, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    invoke-virtual {v1, v9}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 28
    iget v9, v1, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v9, v3

    iput v9, v1, Lantlr/CodeGenerator;->tabs:I

    .line 29
    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->print(Ljava/lang/String;)V

    goto :goto_2

    .line 30
    :cond_6
    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    .line 31
    :goto_2
    new-instance v5, Ljava/lang/StringBuffer;

    const-string v9, " throws "

    invoke-direct {v5, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v9, v1, Lantlr/JavaCodeGenerator;->exceptionThrown:Ljava/lang/String;

    invoke-virtual {v5, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    .line 32
    iget-object v5, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v9, v5, Lantlr/ParserGrammar;

    if-eqz v9, :cond_7

    .line 33
    const-string v5, ", TokenStreamException"

    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    goto :goto_3

    .line 34
    :cond_7
    instance-of v5, v5, Lantlr/LexerGrammar;

    if-eqz v5, :cond_8

    .line 35
    const-string v5, ", CharStreamException, TokenStreamException"

    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    .line 36
    :cond_8
    :goto_3
    iget-object v5, v4, Lantlr/RuleBlock;->throwsSpec:Ljava/lang/String;

    if-eqz v5, :cond_a

    .line 37
    iget-object v5, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v5, v5, Lantlr/LexerGrammar;

    if-eqz v5, :cond_9

    .line 38
    iget-object v5, v1, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    new-instance v9, Ljava/lang/StringBuffer;

    const-string v12, "user-defined throws spec not allowed (yet) for lexer rule "

    invoke-direct {v9, v12}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v12, v4, Lantlr/RuleBlock;->ruleName:Ljava/lang/String;

    invoke-virtual {v9, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v5, v9}, Lantlr/Tool;->error(Ljava/lang/String;)V

    goto :goto_4

    .line 39
    :cond_9
    new-instance v5, Ljava/lang/StringBuffer;

    const-string v9, ", "

    invoke-direct {v5, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v9, v4, Lantlr/RuleBlock;->throwsSpec:Ljava/lang/String;

    invoke-virtual {v5, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    .line 40
    :cond_a
    :goto_4
    const-string v5, " {"

    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->_println(Ljava/lang/String;)V

    .line 41
    iget v5, v1, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v5, v3

    iput v5, v1, Lantlr/CodeGenerator;->tabs:I

    .line 42
    iget-object v5, v4, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    const-string v9, ";"

    if-eqz v5, :cond_b

    .line 43
    :try_start_3
    new-instance v12, Ljava/lang/StringBuffer;

    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v12, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v12, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v12}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 44
    :cond_b
    iget-object v5, v1, Lantlr/JavaCodeGenerator;->commonLocalVars:Ljava/lang/String;

    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 45
    iget-object v5, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v12, v5, Lantlr/Grammar;->traceRules:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    const-string v13, "\");"

    const-string v14, "\",_t);"

    if-eqz v12, :cond_d

    .line 46
    :try_start_4
    instance-of v5, v5, Lantlr/TreeWalkerGrammar;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    const-string v12, "traceIn(\""

    if-eqz v5, :cond_c

    .line 47
    :try_start_5
    new-instance v5, Ljava/lang/StringBuffer;

    invoke-direct {v5, v12}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v5, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5, v14}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_5

    .line 48
    :cond_c
    new-instance v5, Ljava/lang/StringBuffer;

    invoke-direct {v5, v12}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v5, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 49
    :cond_d
    :goto_5
    iget-object v5, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v5, v5, Lantlr/LexerGrammar;

    if-eqz v5, :cond_f

    .line 50
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v5

    const-string v12, "mEOF"

    invoke-virtual {v5, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_e

    .line 51
    const-string v5, "_ttype = Token.EOF_TYPE;"

    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_6

    .line 52
    :cond_e
    new-instance v5, Ljava/lang/StringBuffer;

    const-string v12, "_ttype = "

    invoke-direct {v5, v12}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v12, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v5, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 53
    :goto_6
    const-string v5, "int _saveIndex;"

    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 54
    :cond_f
    iget-object v5, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v12, v5, Lantlr/Grammar;->debuggingOutput:Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    const-string v15, ",_ttype);"

    const-string v8, ",0);"

    if-eqz v12, :cond_11

    .line 55
    :try_start_6
    instance-of v12, v5, Lantlr/ParserGrammar;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    const-string v3, "fireEnterRule("

    if-eqz v12, :cond_10

    .line 56
    :try_start_7
    new-instance v5, Ljava/lang/StringBuffer;

    invoke-direct {v5, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v5, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_7

    .line 57
    :cond_10
    instance-of v5, v5, Lantlr/LexerGrammar;

    if-eqz v5, :cond_11

    .line 58
    new-instance v5, Ljava/lang/StringBuffer;

    invoke-direct {v5, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v5, v15}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 59
    :cond_11
    :goto_7
    iget-object v3, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v5, v3, Lantlr/Grammar;->debuggingOutput:Z

    if-nez v5, :cond_12

    iget-boolean v3, v3, Lantlr/Grammar;->traceRules:Z

    if-eqz v3, :cond_13

    .line 60
    :cond_12
    const-string v3, "try { // debugging"

    invoke-virtual {v1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 61
    iget v3, v1, Lantlr/CodeGenerator;->tabs:I

    const/4 v5, 0x1

    add-int/2addr v3, v5

    iput v3, v1, Lantlr/CodeGenerator;->tabs:I

    .line 62
    :cond_13
    iget-object v3, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v3, v3, Lantlr/TreeWalkerGrammar;

    if-eqz v3, :cond_14

    .line 63
    new-instance v3, Ljava/lang/StringBuffer;

    iget-object v5, v1, Lantlr/JavaCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v3, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, "_AST_in = (_t == ASTNULL) ? null : ("

    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v5, v1, Lantlr/JavaCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, ")_t;"

    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    const/16 v5, -0x3e7

    invoke-virtual {v1, v3, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 64
    :cond_14
    iget-object v3, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v3, v3, Lantlr/Grammar;->buildAST:Z

    if-eqz v3, :cond_15

    .line 65
    const-string v3, "returnAST = null;"

    invoke-virtual {v1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 66
    const-string v3, "ASTPair currentAST = new ASTPair();"

    invoke-virtual {v1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 67
    new-instance v3, Ljava/lang/StringBuffer;

    iget-object v5, v1, Lantlr/JavaCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v3, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, "_AST = null;"

    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 68
    :cond_15
    invoke-virtual {v1, v4}, Lantlr/JavaCodeGenerator;->genBlockPreamble(Lantlr/AlternativeBlock;)V

    .line 69
    invoke-virtual {v1, v4}, Lantlr/JavaCodeGenerator;->genBlockInitAction(Lantlr/AlternativeBlock;)V

    .line 70
    invoke-virtual {v1, v11}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 71
    invoke-virtual {v4, v11}, Lantlr/RuleBlock;->findExceptionSpec(Ljava/lang/String;)Lantlr/ExceptionSpec;

    move-result-object v3

    if-nez v3, :cond_17

    .line 72
    invoke-virtual {v4}, Lantlr/RuleBlock;->getDefaultErrorHandler()Z

    move-result v5

    if-eqz v5, :cond_16

    goto :goto_8

    :cond_16
    const/4 v10, 0x1

    goto :goto_9

    .line 73
    :cond_17
    :goto_8
    const-string v5, "try {      // for error handling"

    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 74
    iget v5, v1, Lantlr/CodeGenerator;->tabs:I

    const/4 v10, 0x1

    add-int/2addr v5, v10

    iput v5, v1, Lantlr/CodeGenerator;->tabs:I

    .line 75
    :goto_9
    iget-object v5, v4, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    invoke-virtual {v5}, Lantlr/collections/impl/Vector;->size()I

    move-result v5
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    if-ne v5, v10, :cond_1a

    const/4 v5, 0x0

    .line 76
    :try_start_8
    invoke-virtual {v4, v5}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    move-result-object v5

    .line 77
    iget-object v10, v5, Lantlr/Alternative;->semPred:Ljava/lang/String;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    if-eqz v10, :cond_18

    .line 78
    :try_start_9
    iget-object v12, v1, Lantlr/JavaCodeGenerator;->currentRule:Lantlr/RuleBlock;

    iget v12, v12, Lantlr/GrammarElement;->line:I

    invoke-virtual {v1, v10, v12}, Lantlr/JavaCodeGenerator;->genSemPred(Ljava/lang/String;I)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 79
    :cond_18
    :try_start_a
    iget-object v10, v5, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    if-eqz v10, :cond_19

    .line 80
    iget-object v10, v1, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 81
    const-string v12, "Syntactic predicate ignored for single alternative"
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    move/from16 v16, v6

    .line 82
    :try_start_b
    iget-object v6, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v6}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v6

    move/from16 v17, v7

    .line 83
    iget-object v7, v5, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    invoke-virtual {v7}, Lantlr/GrammarElement;->getLine()I

    move-result v7

    move-object/from16 v18, v11

    .line 84
    iget-object v11, v5, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    invoke-virtual {v11}, Lantlr/GrammarElement;->getColumn()I

    move-result v11

    .line 85
    invoke-virtual {v10, v12, v6, v7, v11}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    goto :goto_b

    :catchall_1
    move-exception v0

    :goto_a
    move/from16 v2, v16

    goto/16 :goto_14

    :catchall_2
    move-exception v0

    move/from16 v16, v6

    goto :goto_a

    :cond_19
    move/from16 v16, v6

    move/from16 v17, v7

    move-object/from16 v18, v11

    .line 86
    :goto_b
    invoke-virtual {v1, v5, v4}, Lantlr/JavaCodeGenerator;->genAlt(Lantlr/Alternative;Lantlr/AlternativeBlock;)V

    goto :goto_c

    :cond_1a
    move/from16 v16, v6

    move/from16 v17, v7

    move-object/from16 v18, v11

    .line 87
    iget-object v5, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v5, v5, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    invoke-interface {v5, v4}, Lantlr/LLkGrammarAnalyzer;->deterministic(Lantlr/AlternativeBlock;)Z

    const/4 v5, 0x0

    .line 88
    invoke-virtual {v1, v4, v5}, Lantlr/JavaCodeGenerator;->genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/JavaBlockFinishingInfo;

    move-result-object v5

    .line 89
    iget-object v6, v1, Lantlr/JavaCodeGenerator;->throwNoViable:Ljava/lang/String;

    invoke-virtual {v4}, Lantlr/GrammarElement;->getLine()I

    move-result v7

    invoke-direct {v1, v5, v6, v7}, Lantlr/JavaCodeGenerator;->genBlockFinish(Lantlr/JavaBlockFinishingInfo;Ljava/lang/String;I)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    .line 90
    :goto_c
    const-string v5, "}"

    if-nez v3, :cond_1b

    :try_start_c
    invoke-virtual {v4}, Lantlr/RuleBlock;->getDefaultErrorHandler()Z

    move-result v6

    if-eqz v6, :cond_1c

    .line 91
    :cond_1b
    iget v6, v1, Lantlr/CodeGenerator;->tabs:I

    const/4 v7, 0x1

    sub-int/2addr v6, v7

    iput v6, v1, Lantlr/CodeGenerator;->tabs:I

    .line 92
    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    :cond_1c
    if-eqz v3, :cond_1d

    .line 93
    invoke-direct {v1, v3}, Lantlr/JavaCodeGenerator;->genErrorHandler(Lantlr/ExceptionSpec;)V

    goto/16 :goto_e

    .line 94
    :cond_1d
    invoke-virtual {v4}, Lantlr/RuleBlock;->getDefaultErrorHandler()Z

    move-result v3

    if-eqz v3, :cond_21

    .line 95
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v6, "catch ("

    invoke-direct {v3, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v6, v1, Lantlr/JavaCodeGenerator;->exceptionThrown:Ljava/lang/String;

    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v6, " ex) {"

    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 96
    iget v3, v1, Lantlr/CodeGenerator;->tabs:I

    const/4 v6, 0x1

    add-int/2addr v3, v6

    iput v3, v1, Lantlr/CodeGenerator;->tabs:I

    .line 97
    iget-object v3, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v3, v3, Lantlr/Grammar;->hasSyntacticPredicate:Z

    if-eqz v3, :cond_1e

    .line 98
    const-string v3, "if (inputState.guessing==0) {"

    invoke-virtual {v1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 99
    iget v3, v1, Lantlr/CodeGenerator;->tabs:I

    const/4 v6, 0x1

    add-int/2addr v3, v6

    iput v3, v1, Lantlr/CodeGenerator;->tabs:I

    .line 100
    :cond_1e
    const-string v3, "reportError(ex);"

    invoke-virtual {v1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 101
    iget-object v3, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v6, v3, Lantlr/TreeWalkerGrammar;

    if-nez v6, :cond_1f

    .line 102
    iget-object v3, v3, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    iget-object v6, v4, Lantlr/RuleBlock;->endNode:Lantlr/RuleEndElement;

    const/4 v7, 0x1

    invoke-interface {v3, v7, v6}, Lantlr/LLkGrammarAnalyzer;->FOLLOW(ILantlr/RuleEndElement;)Lantlr/Lookahead;

    move-result-object v3

    .line 103
    iget-object v3, v3, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    invoke-virtual {v1, v3}, Lantlr/CodeGenerator;->markBitsetForGen(Lantlr/collections/impl/BitSet;)I

    move-result v3

    invoke-virtual {v1, v3}, Lantlr/CodeGenerator;->getBitsetName(I)Ljava/lang/String;

    move-result-object v3

    .line 104
    new-instance v6, Ljava/lang/StringBuffer;

    const-string v7, "recover(ex,"

    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, ");"

    invoke-virtual {v6, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_d

    .line 105
    :cond_1f
    const-string v3, "if (_t!=null) {_t = _t.getNextSibling();}"

    invoke-virtual {v1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 106
    :goto_d
    iget-object v3, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v3, v3, Lantlr/Grammar;->hasSyntacticPredicate:Z

    if-eqz v3, :cond_20

    .line 107
    iget v3, v1, Lantlr/CodeGenerator;->tabs:I

    const/4 v6, 0x1

    sub-int/2addr v3, v6

    iput v3, v1, Lantlr/CodeGenerator;->tabs:I

    .line 108
    const-string v3, "} else {"

    invoke-virtual {v1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 109
    const-string v3, "  throw ex;"

    invoke-virtual {v1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 110
    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 111
    :cond_20
    iget v3, v1, Lantlr/CodeGenerator;->tabs:I

    const/4 v6, 0x1

    sub-int/2addr v3, v6

    iput v3, v1, Lantlr/CodeGenerator;->tabs:I

    .line 112
    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 113
    :cond_21
    :goto_e
    iget-object v3, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v3, v3, Lantlr/Grammar;->buildAST:Z

    if-eqz v3, :cond_22

    .line 114
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v6, "returnAST = "

    invoke-direct {v3, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v6, "_AST;"

    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 115
    :cond_22
    iget-object v3, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v3, v3, Lantlr/TreeWalkerGrammar;

    if-eqz v3, :cond_23

    .line 116
    const-string v3, "_retTree = _t;"

    invoke-virtual {v1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 117
    :cond_23
    invoke-virtual {v4}, Lantlr/RuleBlock;->getTestLiterals()Z

    move-result v3

    if-eqz v3, :cond_25

    .line 118
    iget-object v3, v0, Lantlr/RuleSymbol;->access:Ljava/lang/String;

    const-string v6, "protected"

    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_24

    .line 119
    invoke-direct/range {p0 .. p0}, Lantlr/JavaCodeGenerator;->genLiteralsTestForPartialToken()V

    goto :goto_f

    .line 120
    :cond_24
    invoke-direct/range {p0 .. p0}, Lantlr/JavaCodeGenerator;->genLiteralsTest()V

    .line 121
    :cond_25
    :goto_f
    iget-object v3, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v3, v3, Lantlr/LexerGrammar;

    if-eqz v3, :cond_26

    .line 122
    const-string v3, "if ( _createToken && _token==null && _ttype!=Token.SKIP ) {"

    invoke-virtual {v1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 123
    const-string v3, "\t_token = makeToken(_ttype);"

    invoke-virtual {v1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 124
    const-string v3, "\t_token.setText(new String(text.getBuffer(), _begin, text.length()-_begin));"

    invoke-virtual {v1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 125
    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 126
    const-string v3, "_returnToken = _token;"

    invoke-virtual {v1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 127
    :cond_26
    iget-object v3, v4, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    if-eqz v3, :cond_27

    .line 128
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v6, "return "

    invoke-direct {v3, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v6, v4, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    invoke-virtual {v4}, Lantlr/GrammarElement;->getLine()I

    move-result v7

    invoke-virtual {v4}, Lantlr/GrammarElement;->getColumn()I

    move-result v4

    invoke-virtual {v1, v6, v7, v4}, Lantlr/CodeGenerator;->extractIdOfAction(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 129
    :cond_27
    iget-object v3, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v4, v3, Lantlr/Grammar;->debuggingOutput:Z

    if-nez v4, :cond_29

    iget-boolean v3, v3, Lantlr/Grammar;->traceRules:Z

    if-eqz v3, :cond_28

    goto :goto_10

    :cond_28
    const/4 v2, 0x1

    goto/16 :goto_13

    .line 130
    :cond_29
    :goto_10
    iget v3, v1, Lantlr/CodeGenerator;->tabs:I

    const/4 v4, 0x1

    sub-int/2addr v3, v4

    iput v3, v1, Lantlr/CodeGenerator;->tabs:I

    .line 131
    const-string v3, "} finally { // debugging"

    invoke-virtual {v1, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 132
    iget v3, v1, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v3, v4

    iput v3, v1, Lantlr/CodeGenerator;->tabs:I

    .line 133
    iget-object v3, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v4, v3, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v4, :cond_2b

    .line 134
    instance-of v4, v3, Lantlr/ParserGrammar;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    const-string v6, "fireExitRule("

    if-eqz v4, :cond_2a

    .line 135
    :try_start_d
    new-instance v3, Ljava/lang/StringBuffer;

    invoke-direct {v3, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_11

    .line 136
    :cond_2a
    instance-of v3, v3, Lantlr/LexerGrammar;

    if-eqz v3, :cond_2b

    .line 137
    new-instance v3, Ljava/lang/StringBuffer;

    invoke-direct {v3, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v15}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 138
    :cond_2b
    :goto_11
    iget-object v2, v1, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v3, v2, Lantlr/Grammar;->traceRules:Z

    if-eqz v3, :cond_2d

    .line 139
    instance-of v2, v2, Lantlr/TreeWalkerGrammar;
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    const-string v3, "traceOut(\""

    if-eqz v2, :cond_2c

    .line 140
    :try_start_e
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v14}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_12

    .line 141
    :cond_2c
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 142
    :cond_2d
    :goto_12
    iget v0, v1, Lantlr/CodeGenerator;->tabs:I

    const/4 v2, 0x1

    sub-int/2addr v0, v2

    iput v0, v1, Lantlr/CodeGenerator;->tabs:I

    .line 143
    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 144
    :goto_13
    iget v0, v1, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v0, v2

    iput v0, v1, Lantlr/CodeGenerator;->tabs:I

    .line 145
    invoke-virtual {v1, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    move-object/from16 v0, v18

    .line 146
    invoke-virtual {v1, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    move/from16 v0, v17

    .line 147
    iput-boolean v0, v1, Lantlr/JavaCodeGenerator;->genAST:Z
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    move/from16 v2, v16

    .line 148
    iput v2, v1, Lantlr/JavaCodeGenerator;->defaultLine:I

    return-void

    :goto_14
    iput v2, v1, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 149
    throw v0
.end method

.method public genSemPred(Ljava/lang/String;I)V
    .locals 3

    .line 1
    new-instance v0, Lantlr/ActionTransInfo;

    .line 2
    .line 3
    invoke-direct {v0}, Lantlr/ActionTransInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lantlr/JavaCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2, v1, v0}, Lantlr/JavaCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, Lantlr/CodeGenerator;->charFormatter:Lantlr/CharFormatter;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Lantlr/CharFormatter;->escapeString(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 19
    .line 20
    iget-boolean v2, v1, Lantlr/Grammar;->debuggingOutput:Z

    .line 21
    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    instance-of v2, v1, Lantlr/ParserGrammar;

    .line 25
    .line 26
    if-nez v2, :cond_0

    .line 27
    .line 28
    instance-of v1, v1, Lantlr/LexerGrammar;

    .line 29
    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    :cond_0
    new-instance v1, Ljava/lang/StringBuffer;

    .line 33
    .line 34
    const-string v2, "fireSemanticPredicateEvaluated(antlr.debug.SemanticPredicateEvent.VALIDATING,"

    .line 35
    .line 36
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->addSemPred(Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 44
    .line 45
    .line 46
    const-string v2, ","

    .line 47
    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 52
    .line 53
    .line 54
    const-string p1, ")"

    .line 55
    .line 56
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    :cond_1
    new-instance v1, Ljava/lang/StringBuffer;

    .line 64
    .line 65
    const-string v2, "if (!("

    .line 66
    .line 67
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 71
    .line 72
    .line 73
    const-string p1, "))"

    .line 74
    .line 75
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p0, p1, p2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 83
    .line 84
    .line 85
    new-instance p1, Ljava/lang/StringBuffer;

    .line 86
    .line 87
    const-string v1, "  throw new SemanticException(\""

    .line 88
    .line 89
    invoke-direct {p1, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 93
    .line 94
    .line 95
    const-string v0, "\");"

    .line 96
    .line 97
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p0, p1, p2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 105
    .line 106
    .line 107
    return-void
.end method

.method public genSemPredMap()V
    .locals 4

    .line 1
    iget-object v0, p0, Lantlr/JavaCodeGenerator;->semPreds:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "private String _semPredNames[] = {"

    .line 8
    .line 9
    const/16 v2, -0x3e7

    .line 10
    .line 11
    invoke-virtual {p0, v1, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    :goto_0
    invoke-interface {v0}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    const-string v0, "};"

    .line 21
    .line 22
    invoke-virtual {p0, v0, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    new-instance v1, Ljava/lang/StringBuffer;

    .line 27
    .line 28
    const-string v3, "\""

    .line 29
    .line 30
    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 38
    .line 39
    .line 40
    const-string v3, "\","

    .line 41
    .line 42
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {p0, v1, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    .line 50
    .line 51
    .line 52
    goto :goto_0
.end method

.method public genSynPred(Lantlr/SynPredBlock;Ljava/lang/String;)V
    .locals 8

    .line 1
    const-string v0, "synPredMatched"

    .line 2
    .line 3
    const-string v1, " = false;"

    .line 4
    .line 5
    const-string v2, "}"

    .line 6
    .line 7
    iget v3, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 8
    .line 9
    :try_start_0
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    iput v4, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 14
    .line 15
    iget-boolean v4, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    const-string v5, ")"

    .line 18
    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    :try_start_1
    sget-object v4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 22
    .line 23
    new-instance v6, Ljava/lang/StringBuffer;

    .line 24
    .line 25
    const-string v7, "gen=>("

    .line 26
    .line 27
    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v6, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v6, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    invoke-virtual {v4, v6}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    goto/16 :goto_3

    .line 46
    .line 47
    :cond_0
    :goto_0
    new-instance v4, Ljava/lang/StringBuffer;

    .line 48
    .line 49
    const-string v6, "boolean synPredMatched"

    .line 50
    .line 51
    invoke-direct {v4, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget v6, p1, Lantlr/AlternativeBlock;->ID:I

    .line 55
    .line 56
    invoke-virtual {v4, v6}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-virtual {p0, v4}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 70
    .line 71
    instance-of v4, v4, Lantlr/TreeWalkerGrammar;

    .line 72
    .line 73
    if-eqz v4, :cond_1

    .line 74
    .line 75
    const-string v4, "if (_t==null) _t=ASTNULL;"

    .line 76
    .line 77
    invoke-virtual {p0, v4}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    :cond_1
    new-instance v4, Ljava/lang/StringBuffer;

    .line 81
    .line 82
    const-string v6, "if ("

    .line 83
    .line 84
    invoke-direct {v4, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v4, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 88
    .line 89
    .line 90
    const-string p2, ") {"

    .line 91
    .line 92
    invoke-virtual {v4, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    invoke-virtual {p0, p2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    iget p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 103
    .line 104
    add-int/lit8 p2, p2, 0x1

    .line 105
    .line 106
    iput p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 107
    .line 108
    iget-object p2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 109
    .line 110
    instance-of p2, p2, Lantlr/TreeWalkerGrammar;

    .line 111
    .line 112
    if-eqz p2, :cond_2

    .line 113
    .line 114
    new-instance p2, Ljava/lang/StringBuffer;

    .line 115
    .line 116
    const-string v4, "AST __t"

    .line 117
    .line 118
    invoke-direct {p2, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    iget v4, p1, Lantlr/AlternativeBlock;->ID:I

    .line 122
    .line 123
    invoke-virtual {p2, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 124
    .line 125
    .line 126
    const-string v4, " = _t;"

    .line 127
    .line 128
    invoke-virtual {p2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 129
    .line 130
    .line 131
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    invoke-virtual {p0, p2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_2
    new-instance p2, Ljava/lang/StringBuffer;

    .line 140
    .line 141
    const-string v4, "int _m"

    .line 142
    .line 143
    invoke-direct {p2, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    iget v4, p1, Lantlr/AlternativeBlock;->ID:I

    .line 147
    .line 148
    invoke-virtual {p2, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 149
    .line 150
    .line 151
    const-string v4, " = mark();"

    .line 152
    .line 153
    invoke-virtual {p2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 154
    .line 155
    .line 156
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p2

    .line 160
    invoke-virtual {p0, p2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    :goto_1
    new-instance p2, Ljava/lang/StringBuffer;

    .line 164
    .line 165
    invoke-direct {p2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    iget v4, p1, Lantlr/AlternativeBlock;->ID:I

    .line 169
    .line 170
    invoke-virtual {p2, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 171
    .line 172
    .line 173
    const-string v4, " = true;"

    .line 174
    .line 175
    invoke-virtual {p2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 176
    .line 177
    .line 178
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object p2

    .line 182
    invoke-virtual {p0, p2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    const-string p2, "inputState.guessing++;"

    .line 186
    .line 187
    invoke-virtual {p0, p2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    iget-object p2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 191
    .line 192
    iget-boolean v4, p2, Lantlr/Grammar;->debuggingOutput:Z

    .line 193
    .line 194
    if-eqz v4, :cond_4

    .line 195
    .line 196
    instance-of v4, p2, Lantlr/ParserGrammar;

    .line 197
    .line 198
    if-nez v4, :cond_3

    .line 199
    .line 200
    instance-of p2, p2, Lantlr/LexerGrammar;

    .line 201
    .line 202
    if-eqz p2, :cond_4

    .line 203
    .line 204
    :cond_3
    const-string p2, "fireSyntacticPredicateStarted();"

    .line 205
    .line 206
    invoke-virtual {p0, p2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    :cond_4
    iget p2, p0, Lantlr/JavaCodeGenerator;->syntacticPredLevel:I

    .line 210
    .line 211
    add-int/lit8 p2, p2, 0x1

    .line 212
    .line 213
    iput p2, p0, Lantlr/JavaCodeGenerator;->syntacticPredLevel:I

    .line 214
    .line 215
    const-string p2, "try {"

    .line 216
    .line 217
    invoke-virtual {p0, p2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    iget p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 221
    .line 222
    add-int/lit8 p2, p2, 0x1

    .line 223
    .line 224
    iput p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 225
    .line 226
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->gen(Lantlr/AlternativeBlock;)V

    .line 227
    .line 228
    .line 229
    iget p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 230
    .line 231
    add-int/lit8 p2, p2, -0x1

    .line 232
    .line 233
    iput p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 234
    .line 235
    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    new-instance p2, Ljava/lang/StringBuffer;

    .line 239
    .line 240
    const-string v4, "catch ("

    .line 241
    .line 242
    invoke-direct {p2, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    iget-object v4, p0, Lantlr/JavaCodeGenerator;->exceptionThrown:Ljava/lang/String;

    .line 246
    .line 247
    invoke-virtual {p2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 248
    .line 249
    .line 250
    const-string v4, " pe) {"

    .line 251
    .line 252
    invoke-virtual {p2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 253
    .line 254
    .line 255
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object p2

    .line 259
    invoke-virtual {p0, p2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    iget p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 263
    .line 264
    add-int/lit8 p2, p2, 0x1

    .line 265
    .line 266
    iput p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 267
    .line 268
    new-instance p2, Ljava/lang/StringBuffer;

    .line 269
    .line 270
    invoke-direct {p2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    iget v0, p1, Lantlr/AlternativeBlock;->ID:I

    .line 274
    .line 275
    invoke-virtual {p2, v0}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 276
    .line 277
    .line 278
    invoke-virtual {p2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 279
    .line 280
    .line 281
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object p2

    .line 285
    invoke-virtual {p0, p2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    iget p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 289
    .line 290
    add-int/lit8 p2, p2, -0x1

    .line 291
    .line 292
    iput p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 293
    .line 294
    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    iget-object p2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 298
    .line 299
    instance-of p2, p2, Lantlr/TreeWalkerGrammar;

    .line 300
    .line 301
    if-eqz p2, :cond_5

    .line 302
    .line 303
    new-instance p2, Ljava/lang/StringBuffer;

    .line 304
    .line 305
    const-string v0, "_t = __t"

    .line 306
    .line 307
    invoke-direct {p2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    iget v0, p1, Lantlr/AlternativeBlock;->ID:I

    .line 311
    .line 312
    invoke-virtual {p2, v0}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 313
    .line 314
    .line 315
    const-string v0, ";"

    .line 316
    .line 317
    invoke-virtual {p2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 318
    .line 319
    .line 320
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object p2

    .line 324
    invoke-virtual {p0, p2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    goto :goto_2

    .line 328
    :cond_5
    new-instance p2, Ljava/lang/StringBuffer;

    .line 329
    .line 330
    const-string v0, "rewind(_m"

    .line 331
    .line 332
    invoke-direct {p2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    iget v0, p1, Lantlr/AlternativeBlock;->ID:I

    .line 336
    .line 337
    invoke-virtual {p2, v0}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 338
    .line 339
    .line 340
    const-string v0, ");"

    .line 341
    .line 342
    invoke-virtual {p2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 343
    .line 344
    .line 345
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object p2

    .line 349
    invoke-virtual {p0, p2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    :goto_2
    const-string p2, "inputState.guessing--;"

    .line 353
    .line 354
    invoke-virtual {p0, p2}, Lantlr/JavaCodeGenerator;->_println(Ljava/lang/String;)V

    .line 355
    .line 356
    .line 357
    iget-object p2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 358
    .line 359
    iget-boolean v0, p2, Lantlr/Grammar;->debuggingOutput:Z

    .line 360
    .line 361
    if-eqz v0, :cond_7

    .line 362
    .line 363
    instance-of v0, p2, Lantlr/ParserGrammar;

    .line 364
    .line 365
    if-nez v0, :cond_6

    .line 366
    .line 367
    instance-of p2, p2, Lantlr/LexerGrammar;

    .line 368
    .line 369
    if-eqz p2, :cond_7

    .line 370
    .line 371
    :cond_6
    new-instance p2, Ljava/lang/StringBuffer;

    .line 372
    .line 373
    const-string v0, "if (synPredMatched"

    .line 374
    .line 375
    invoke-direct {p2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    iget v0, p1, Lantlr/AlternativeBlock;->ID:I

    .line 379
    .line 380
    invoke-virtual {p2, v0}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 381
    .line 382
    .line 383
    invoke-virtual {p2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 384
    .line 385
    .line 386
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object p2

    .line 390
    invoke-virtual {p0, p2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    const-string p2, "  fireSyntacticPredicateSucceeded();"

    .line 394
    .line 395
    invoke-virtual {p0, p2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    const-string p2, "else"

    .line 399
    .line 400
    invoke-virtual {p0, p2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 401
    .line 402
    .line 403
    const-string p2, "  fireSyntacticPredicateFailed();"

    .line 404
    .line 405
    invoke-virtual {p0, p2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 406
    .line 407
    .line 408
    :cond_7
    iget p2, p0, Lantlr/JavaCodeGenerator;->syntacticPredLevel:I

    .line 409
    .line 410
    add-int/lit8 p2, p2, -0x1

    .line 411
    .line 412
    iput p2, p0, Lantlr/JavaCodeGenerator;->syntacticPredLevel:I

    .line 413
    .line 414
    iget p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 415
    .line 416
    add-int/lit8 p2, p2, -0x1

    .line 417
    .line 418
    iput p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 419
    .line 420
    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 421
    .line 422
    .line 423
    new-instance p2, Ljava/lang/StringBuffer;

    .line 424
    .line 425
    const-string v0, "if ( synPredMatched"

    .line 426
    .line 427
    invoke-direct {p2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    iget p1, p1, Lantlr/AlternativeBlock;->ID:I

    .line 431
    .line 432
    invoke-virtual {p2, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 433
    .line 434
    .line 435
    const-string p1, " ) {"

    .line 436
    .line 437
    invoke-virtual {p2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 438
    .line 439
    .line 440
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object p1

    .line 444
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 445
    .line 446
    .line 447
    iput v3, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 448
    .line 449
    return-void

    .line 450
    :goto_3
    iput v3, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 451
    .line 452
    throw p1
.end method

.method public genTokenASTNodeMap()V
    .locals 9

    .line 1
    iget v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 2
    .line 3
    const/16 v1, -0x3e7

    .line 4
    .line 5
    :try_start_0
    iput v1, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 6
    .line 7
    const-string v1, ""

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "protected void buildTokenTypeASTClassMap() {"

    .line 13
    .line 14
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    add-int/2addr v1, v2

    .line 21
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 22
    .line 23
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 24
    .line 25
    iget-object v1, v1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 26
    .line 27
    invoke-interface {v1}, Lantlr/TokenManager;->getVocabulary()Lantlr/collections/impl/Vector;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    :goto_0
    invoke-virtual {v1}, Lantlr/collections/impl/Vector;->size()I

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    if-lt v3, v6, :cond_1

    .line 39
    .line 40
    if-nez v4, :cond_0

    .line 41
    .line 42
    const-string v1, "tokenTypeToASTClassMap=null;"

    .line 43
    .line 44
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :catchall_0
    move-exception v1

    .line 49
    goto :goto_2

    .line 50
    :cond_0
    :goto_1
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 51
    .line 52
    sub-int/2addr v1, v2

    .line 53
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 54
    .line 55
    const-string v1, "};"

    .line 56
    .line 57
    invoke-virtual {p0, v1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    .line 59
    .line 60
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 61
    .line 62
    return-void

    .line 63
    :cond_1
    :try_start_1
    invoke-virtual {v1, v3}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    check-cast v6, Ljava/lang/String;

    .line 68
    .line 69
    if-eqz v6, :cond_3

    .line 70
    .line 71
    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 72
    .line 73
    iget-object v7, v7, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 74
    .line 75
    invoke-interface {v7, v6}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    if-eqz v6, :cond_3

    .line 80
    .line 81
    invoke-virtual {v6}, Lantlr/TokenSymbol;->getASTNodeType()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v7

    .line 85
    if-eqz v7, :cond_3

    .line 86
    .line 87
    add-int/lit8 v4, v4, 0x1

    .line 88
    .line 89
    if-nez v5, :cond_2

    .line 90
    .line 91
    const-string v5, "tokenTypeToASTClassMap = new Hashtable();"

    .line 92
    .line 93
    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    const/4 v5, 0x1

    .line 97
    :cond_2
    new-instance v7, Ljava/lang/StringBuffer;

    .line 98
    .line 99
    const-string v8, "tokenTypeToASTClassMap.put(new Integer("

    .line 100
    .line 101
    invoke-direct {v7, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v6}, Lantlr/TokenSymbol;->getTokenType()I

    .line 105
    .line 106
    .line 107
    move-result v8

    .line 108
    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 109
    .line 110
    .line 111
    const-string v8, "), "

    .line 112
    .line 113
    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v6}, Lantlr/TokenSymbol;->getASTNodeType()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v6

    .line 120
    invoke-virtual {v7, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 121
    .line 122
    .line 123
    const-string v6, ".class);"

    .line 124
    .line 125
    invoke-virtual {v7, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v6

    .line 132
    invoke-virtual {p0, v6}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 133
    .line 134
    .line 135
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 136
    .line 137
    goto :goto_0

    .line 138
    :goto_2
    iput v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 139
    .line 140
    throw v1
.end method

.method public genTokenStrings()V
    .locals 8

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const-string v1, "\""

    .line 4
    .line 5
    iget v2, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 6
    .line 7
    const/16 v3, -0x3e7

    .line 8
    .line 9
    :try_start_0
    iput v3, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v3, "public static final String[] _tokenNames = {"

    .line 15
    .line 16
    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 20
    .line 21
    add-int/lit8 v3, v3, 0x1

    .line 22
    .line 23
    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 24
    .line 25
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 26
    .line 27
    iget-object v3, v3, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 28
    .line 29
    invoke-interface {v3}, Lantlr/TokenManager;->getVocabulary()Lantlr/collections/impl/Vector;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    const/4 v4, 0x0

    .line 34
    :goto_0
    invoke-virtual {v3}, Lantlr/collections/impl/Vector;->size()I

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    if-lt v4, v5, :cond_0

    .line 39
    .line 40
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 41
    .line 42
    add-int/lit8 v0, v0, -0x1

    .line 43
    .line 44
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 45
    .line 46
    const-string v0, "};"

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    .line 51
    iput v2, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 52
    .line 53
    return-void

    .line 54
    :catchall_0
    move-exception v0

    .line 55
    goto :goto_1

    .line 56
    :cond_0
    :try_start_1
    invoke-virtual {v3, v4}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    check-cast v5, Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 61
    .line 62
    const-string v6, "<"

    .line 63
    .line 64
    if-nez v5, :cond_1

    .line 65
    .line 66
    :try_start_2
    new-instance v5, Ljava/lang/StringBuffer;

    .line 67
    .line 68
    invoke-direct {v5, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    invoke-virtual {v5, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 76
    .line 77
    .line 78
    const-string v7, ">"

    .line 79
    .line 80
    invoke-virtual {v5, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    :cond_1
    invoke-virtual {v5, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 88
    .line 89
    .line 90
    move-result v7

    .line 91
    if-nez v7, :cond_2

    .line 92
    .line 93
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    if-nez v6, :cond_2

    .line 98
    .line 99
    iget-object v6, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 100
    .line 101
    iget-object v6, v6, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 102
    .line 103
    invoke-interface {v6, v5}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    if-eqz v6, :cond_2

    .line 108
    .line 109
    invoke-virtual {v6}, Lantlr/TokenSymbol;->getParaphrase()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v7

    .line 113
    if-eqz v7, :cond_2

    .line 114
    .line 115
    invoke-virtual {v6}, Lantlr/TokenSymbol;->getParaphrase()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    invoke-static {v5, v1, v1}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    :cond_2
    iget-object v6, p0, Lantlr/CodeGenerator;->charFormatter:Lantlr/CharFormatter;

    .line 124
    .line 125
    invoke-interface {v6, v5}, Lantlr/CharFormatter;->literalString(Ljava/lang/String;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->print(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v3}, Lantlr/collections/impl/Vector;->size()I

    .line 133
    .line 134
    .line 135
    move-result v5

    .line 136
    add-int/lit8 v5, v5, -0x1

    .line 137
    .line 138
    if-eq v4, v5, :cond_3

    .line 139
    .line 140
    const-string v5, ","

    .line 141
    .line 142
    invoke-virtual {p0, v5}, Lantlr/JavaCodeGenerator;->_print(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    :cond_3
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->_println(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 146
    .line 147
    .line 148
    add-int/lit8 v4, v4, 0x1

    .line 149
    .line 150
    goto :goto_0

    .line 151
    :goto_1
    iput v2, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 152
    .line 153
    throw v0
.end method

.method public genTokenTypes(Lantlr/TokenManager;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    iget v1, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 4
    .line 5
    const/16 v2, -0x3e7

    .line 6
    .line 7
    :try_start_0
    iput v2, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->getPrintWriterManager()Lantlr/JavaCodeGeneratorPrintWriterManager;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    iget-object v4, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 14
    .line 15
    new-instance v5, Ljava/lang/StringBuffer;

    .line 16
    .line 17
    invoke-interface {p1}, Lantlr/TokenManager;->getName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v6

    .line 21
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    invoke-direct {v5, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    sget-object v6, Lantlr/CodeGenerator;->TokenTypesFileSuffix:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    invoke-interface {v3, v4, v5}, Lantlr/JavaCodeGeneratorPrintWriterManager;->setupOutput(Lantlr/Tool;Ljava/lang/String;)Ljava/io/PrintWriter;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    iput-object v3, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 42
    .line 43
    const/4 v3, 0x0

    .line 44
    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 45
    .line 46
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->genHeader()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    :try_start_1
    iget-object v3, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    .line 50
    .line 51
    invoke-virtual {v3, v0}, Lantlr/DefineGrammarSymbols;->getHeaderActionLine(Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    iput v3, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 56
    .line 57
    iget-object v3, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    .line 58
    .line 59
    invoke-virtual {v3, v0}, Lantlr/DefineGrammarSymbols;->getHeaderAction(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 64
    .line 65
    .line 66
    :try_start_2
    iput v2, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 67
    .line 68
    new-instance v0, Ljava/lang/StringBuffer;

    .line 69
    .line 70
    const-string v2, "public interface "

    .line 71
    .line 72
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-interface {p1}, Lantlr/TokenManager;->getName()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 80
    .line 81
    .line 82
    sget-object v2, Lantlr/CodeGenerator;->TokenTypesFileSuffix:Ljava/lang/String;

    .line 83
    .line 84
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 85
    .line 86
    .line 87
    const-string v2, " {"

    .line 88
    .line 89
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {p0, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 100
    .line 101
    add-int/lit8 v0, v0, 0x1

    .line 102
    .line 103
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 104
    .line 105
    invoke-interface {p1}, Lantlr/TokenManager;->getVocabulary()Lantlr/collections/impl/Vector;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    const-string v2, "int EOF = 1;"

    .line 110
    .line 111
    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    const-string v2, "int NULL_TREE_LOOKAHEAD = 3;"

    .line 115
    .line 116
    invoke-virtual {p0, v2}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    const/4 v2, 0x4

    .line 120
    :goto_0
    invoke-virtual {v0}, Lantlr/collections/impl/Vector;->size()I

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    if-lt v2, v3, :cond_0

    .line 125
    .line 126
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 127
    .line 128
    add-int/lit8 p1, p1, -0x1

    .line 129
    .line 130
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 131
    .line 132
    const-string p1, "}"

    .line 133
    .line 134
    invoke-virtual {p0, p1}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->getPrintWriterManager()Lantlr/JavaCodeGeneratorPrintWriterManager;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-interface {p1}, Lantlr/JavaCodeGeneratorPrintWriterManager;->finishOutput()V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->exitIfError()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 145
    .line 146
    .line 147
    iput v1, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 148
    .line 149
    return-void

    .line 150
    :catchall_0
    move-exception p1

    .line 151
    goto/16 :goto_2

    .line 152
    .line 153
    :cond_0
    :try_start_3
    invoke-virtual {v0, v2}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    check-cast v3, Ljava/lang/String;

    .line 158
    .line 159
    if-eqz v3, :cond_5

    .line 160
    .line 161
    const-string v4, "\""

    .line 162
    .line 163
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 164
    .line 165
    .line 166
    move-result v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 167
    const-string v5, ";"

    .line 168
    .line 169
    const-string v6, "int "

    .line 170
    .line 171
    const-string v7, " = "

    .line 172
    .line 173
    if-eqz v4, :cond_4

    .line 174
    .line 175
    :try_start_4
    invoke-interface {p1, v3}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 176
    .line 177
    .line 178
    move-result-object v4

    .line 179
    check-cast v4, Lantlr/StringLiteralSymbol;

    .line 180
    .line 181
    if-nez v4, :cond_1

    .line 182
    .line 183
    iget-object v4, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 184
    .line 185
    new-instance v5, Ljava/lang/StringBuffer;

    .line 186
    .line 187
    const-string v6, "String literal "

    .line 188
    .line 189
    invoke-direct {v5, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v5, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 193
    .line 194
    .line 195
    const-string v3, " not in symbol table"

    .line 196
    .line 197
    invoke-virtual {v5, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    invoke-virtual {v4, v3}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    goto/16 :goto_1

    .line 208
    .line 209
    :cond_1
    iget-object v8, v4, Lantlr/StringLiteralSymbol;->label:Ljava/lang/String;

    .line 210
    .line 211
    if-eqz v8, :cond_2

    .line 212
    .line 213
    new-instance v3, Ljava/lang/StringBuffer;

    .line 214
    .line 215
    invoke-direct {v3, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    iget-object v4, v4, Lantlr/StringLiteralSymbol;->label:Ljava/lang/String;

    .line 219
    .line 220
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 221
    .line 222
    .line 223
    invoke-virtual {v3, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 224
    .line 225
    .line 226
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    goto :goto_1

    .line 240
    :cond_2
    invoke-direct {p0, v3}, Lantlr/JavaCodeGenerator;->mangleLiteral(Ljava/lang/String;)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v8

    .line 244
    if-eqz v8, :cond_3

    .line 245
    .line 246
    new-instance v3, Ljava/lang/StringBuffer;

    .line 247
    .line 248
    invoke-direct {v3, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v3, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 252
    .line 253
    .line 254
    invoke-virtual {v3, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 255
    .line 256
    .line 257
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 258
    .line 259
    .line 260
    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v3

    .line 267
    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    iput-object v8, v4, Lantlr/StringLiteralSymbol;->label:Ljava/lang/String;

    .line 271
    .line 272
    goto :goto_1

    .line 273
    :cond_3
    new-instance v4, Ljava/lang/StringBuffer;

    .line 274
    .line 275
    const-string v5, "// "

    .line 276
    .line 277
    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 281
    .line 282
    .line 283
    invoke-virtual {v4, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 284
    .line 285
    .line 286
    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 287
    .line 288
    .line 289
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v3

    .line 293
    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    goto :goto_1

    .line 297
    :cond_4
    const-string v4, "<"

    .line 298
    .line 299
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 300
    .line 301
    .line 302
    move-result v4

    .line 303
    if-nez v4, :cond_5

    .line 304
    .line 305
    new-instance v4, Ljava/lang/StringBuffer;

    .line 306
    .line 307
    invoke-direct {v4, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 311
    .line 312
    .line 313
    invoke-virtual {v4, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 314
    .line 315
    .line 316
    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 317
    .line 318
    .line 319
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 320
    .line 321
    .line 322
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v3

    .line 326
    invoke-virtual {p0, v3}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    :cond_5
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 330
    .line 331
    goto/16 :goto_0

    .line 332
    .line 333
    :catchall_1
    move-exception p1

    .line 334
    iput v2, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 335
    .line 336
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 337
    :goto_2
    iput v1, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    .line 338
    .line 339
    throw p1
.end method

.method public getASTCreateString(Lantlr/GrammarAtom;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    if-eqz p1, :cond_0

    .line 12
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 13
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "("

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 14
    const-string v1, "astFactory.create("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string p2, ",\""

    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string p1, "\")"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 15
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 16
    :cond_0
    invoke-virtual {p0, p2}, Lantlr/JavaCodeGenerator;->getASTCreateString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public getASTCreateString(Lantlr/collections/impl/Vector;)Ljava/lang/String;
    .locals 5

    .line 1
    invoke-virtual {p1}, Lantlr/collections/impl/Vector;->size()I

    move-result v0

    if-nez v0, :cond_0

    .line 2
    const-string p1, ""

    return-object p1

    .line 3
    :cond_0
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lantlr/JavaCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 5
    const-string v2, ")astFactory.make( (new ASTArray("

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/collections/impl/Vector;->size()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 6
    const-string v2, "))"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const/4 v1, 0x0

    .line 8
    :goto_0
    invoke-virtual {p1}, Lantlr/collections/impl/Vector;->size()I

    move-result v2

    const-string v3, ")"

    if-lt v1, v2, :cond_1

    .line 9
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 10
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 11
    :cond_1
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v4, ".add("

    invoke-direct {v2, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v1}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0
.end method

.method public getASTCreateString(Ljava/lang/String;)Ljava/lang/String;
    .locals 7

    .line 17
    const-string v0, ""

    if-nez p1, :cond_0

    move-object p1, v0

    :cond_0
    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    .line 18
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v4

    const/16 v5, 0x2c

    if-lt v2, v4, :cond_6

    const/4 v2, 0x2

    .line 19
    const-string v4, "("

    const-string v6, ")"

    if-ge v3, v2, :cond_5

    .line 20
    invoke-virtual {p1, v5}, Ljava/lang/String;->indexOf(I)I

    move-result v2

    .line 21
    invoke-virtual {p1, v5}, Ljava/lang/String;->lastIndexOf(I)I

    if-lez v3, :cond_1

    .line 22
    invoke-virtual {p1, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    :cond_1
    move-object v1, p1

    .line 23
    :goto_1
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v2, v1}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    move-result-object v1

    .line 24
    const-string v2, "astFactory.create("

    if-eqz v1, :cond_3

    .line 25
    invoke-virtual {v1}, Lantlr/TokenSymbol;->getASTNodeType()Ljava/lang/String;

    move-result-object v1

    if-nez v3, :cond_2

    .line 26
    const-string v0, ",\"\""

    :cond_2
    if-eqz v1, :cond_3

    .line 27
    new-instance v3, Ljava/lang/StringBuffer;

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 28
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string p1, ",\""

    invoke-virtual {v3, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string p1, "\")"

    invoke-virtual {v3, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 29
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 30
    :cond_3
    iget-object v0, p0, Lantlr/JavaCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    const-string v1, "AST"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 31
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 32
    :cond_4
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-direct {v0, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lantlr/JavaCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 33
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 35
    :cond_5
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-direct {v0, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lantlr/JavaCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ")astFactory.create("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 36
    :cond_6
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    move-result v4

    if-ne v4, v5, :cond_7

    add-int/lit8 v3, v3, 0x1

    :cond_7
    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_0
.end method

.method public getLookaheadTestExpression(Lantlr/Alternative;I)Ljava/lang/String;
    .locals 2

    .line 10
    iget v0, p1, Lantlr/Alternative;->lookaheadDepth:I

    const v1, 0x7fffffff

    if-ne v0, v1, :cond_0

    .line 11
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget v0, v0, Lantlr/Grammar;->maxk:I

    :cond_0
    if-nez p2, :cond_1

    .line 12
    const-string p1, "( true )"

    return-object p1

    .line 13
    :cond_1
    new-instance p2, Ljava/lang/StringBuffer;

    const-string v1, "("

    invoke-direct {p2, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object p1, p1, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    invoke-virtual {p0, p1, v0}, Lantlr/JavaCodeGenerator;->getLookaheadTestExpression([Lantlr/Lookahead;I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string p1, ")"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public getLookaheadTestExpression([Lantlr/Lookahead;I)Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    const/16 v1, 0x64

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(I)V

    .line 2
    const-string v1, "("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const/4 v1, 0x1

    const/4 v2, 0x1

    :goto_0
    if-le v1, p2, :cond_0

    .line 3
    const-string p1, ")"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 4
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 5
    :cond_0
    aget-object v3, p1, v1

    iget-object v3, v3, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    if-nez v2, :cond_1

    .line 6
    const-string v2, ") && ("

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 7
    :cond_1
    aget-object v2, p1, v1

    invoke-virtual {v2}, Lantlr/Lookahead;->containsEpsilon()Z

    move-result v2

    if-eqz v2, :cond_2

    .line 8
    const-string v2, "true"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    goto :goto_1

    .line 9
    :cond_2
    invoke-virtual {p0, v1, v3}, Lantlr/JavaCodeGenerator;->getLookaheadTestTerm(ILantlr/collections/impl/BitSet;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    :goto_1
    add-int/lit8 v1, v1, 0x1

    const/4 v2, 0x0

    goto :goto_0
.end method

.method public getLookaheadTestTerm(ILantlr/collections/impl/BitSet;)Ljava/lang/String;
    .locals 4

    .line 1
    invoke-direct {p0, p1}, Lantlr/JavaCodeGenerator;->lookaheadString(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p2}, Lantlr/collections/impl/BitSet;->toArray()[I

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v1}, Lantlr/CodeGenerator;->elementsAreRange([I)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p1, v1}, Lantlr/JavaCodeGenerator;->getRangeExpression(I[I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    invoke-virtual {p2}, Lantlr/collections/impl/BitSet;->degree()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-nez p1, :cond_1

    .line 25
    .line 26
    const-string p1, "true"

    .line 27
    .line 28
    return-object p1

    .line 29
    :cond_1
    iget v2, p0, Lantlr/CodeGenerator;->bitsetTestThreshold:I

    .line 30
    .line 31
    if-lt p1, v2, :cond_2

    .line 32
    .line 33
    invoke-virtual {p0, p2}, Lantlr/CodeGenerator;->markBitsetForGen(Lantlr/collections/impl/BitSet;)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    new-instance p2, Ljava/lang/StringBuffer;

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->getBitsetName(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-direct {p2, p1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const-string p1, ".member("

    .line 51
    .line 52
    invoke-virtual {p2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 56
    .line 57
    .line 58
    const-string p1, ")"

    .line 59
    .line 60
    invoke-virtual {p2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    return-object p1

    .line 68
    :cond_2
    new-instance p1, Ljava/lang/StringBuffer;

    .line 69
    .line 70
    invoke-direct {p1}, Ljava/lang/StringBuffer;-><init>()V

    .line 71
    .line 72
    .line 73
    const/4 p2, 0x0

    .line 74
    :goto_0
    array-length v2, v1

    .line 75
    if-lt p2, v2, :cond_3

    .line 76
    .line 77
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    return-object p1

    .line 82
    :cond_3
    aget v2, v1, p2

    .line 83
    .line 84
    invoke-direct {p0, v2}, Lantlr/JavaCodeGenerator;->getValueString(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    if-lez p2, :cond_4

    .line 89
    .line 90
    const-string v3, "||"

    .line 91
    .line 92
    invoke-virtual {p1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 93
    .line 94
    .line 95
    :cond_4
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 96
    .line 97
    .line 98
    const-string v3, "=="

    .line 99
    .line 100
    invoke-virtual {p1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 104
    .line 105
    .line 106
    add-int/lit8 p2, p2, 0x1

    .line 107
    .line 108
    goto :goto_0
.end method

.method public getPrintWriterManager()Lantlr/JavaCodeGeneratorPrintWriterManager;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/JavaCodeGenerator;->printWriterManager:Lantlr/JavaCodeGeneratorPrintWriterManager;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;

    .line 6
    .line 7
    invoke-direct {v0}, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lantlr/JavaCodeGenerator;->printWriterManager:Lantlr/JavaCodeGeneratorPrintWriterManager;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lantlr/JavaCodeGenerator;->printWriterManager:Lantlr/JavaCodeGeneratorPrintWriterManager;

    .line 13
    .line 14
    return-object v0
.end method

.method public getRangeExpression(I[I)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {p2}, Lantlr/CodeGenerator;->elementsAreRange([I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 8
    .line 9
    const-string v1, "getRangeExpression called with non-range"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    aget v0, p2, v0

    .line 16
    .line 17
    array-length v1, p2

    .line 18
    add-int/lit8 v1, v1, -0x1

    .line 19
    .line 20
    aget p2, p2, v1

    .line 21
    .line 22
    new-instance v1, Ljava/lang/StringBuffer;

    .line 23
    .line 24
    const-string v2, "("

    .line 25
    .line 26
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0, p1}, Lantlr/JavaCodeGenerator;->lookaheadString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 34
    .line 35
    .line 36
    const-string v2, " >= "

    .line 37
    .line 38
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 39
    .line 40
    .line 41
    invoke-direct {p0, v0}, Lantlr/JavaCodeGenerator;->getValueString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 46
    .line 47
    .line 48
    const-string v0, " && "

    .line 49
    .line 50
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 51
    .line 52
    .line 53
    invoke-direct {p0, p1}, Lantlr/JavaCodeGenerator;->lookaheadString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 58
    .line 59
    .line 60
    const-string p1, " <= "

    .line 61
    .line 62
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 63
    .line 64
    .line 65
    invoke-direct {p0, p2}, Lantlr/JavaCodeGenerator;->getValueString(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 70
    .line 71
    .line 72
    const-string p1, ")"

    .line 73
    .line 74
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    return-object p1
.end method

.method public lookaheadIsEmpty(Lantlr/Alternative;I)Z
    .locals 4

    .line 1
    iget v0, p1, Lantlr/Alternative;->lookaheadDepth:I

    .line 2
    .line 3
    const v1, 0x7fffffff

    .line 4
    .line 5
    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 9
    .line 10
    iget v0, v0, Lantlr/Grammar;->maxk:I

    .line 11
    .line 12
    :cond_0
    const/4 v1, 0x1

    .line 13
    const/4 v2, 0x1

    .line 14
    :goto_0
    if-gt v2, v0, :cond_3

    .line 15
    .line 16
    if-le v2, p2, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    iget-object v3, p1, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    .line 20
    .line 21
    aget-object v3, v3, v2

    .line 22
    .line 23
    iget-object v3, v3, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 24
    .line 25
    invoke-virtual {v3}, Lantlr/collections/impl/BitSet;->degree()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_2

    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    return p1

    .line 33
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    :goto_1
    return v1
.end method

.method public mapTreeId(Ljava/lang/String;Lantlr/ActionTransInfo;)Ljava/lang/String;
    .locals 6

    .line 1
    iget-object v0, p0, Lantlr/JavaCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 7
    .line 8
    instance-of v1, v0, Lantlr/TreeWalkerGrammar;

    .line 9
    .line 10
    const-string v2, "_in"

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    iget-boolean v0, v0, Lantlr/Grammar;->buildAST:Z

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const/4 v4, 0x3

    .line 26
    if-le v0, v4, :cond_2

    .line 27
    .line 28
    invoke-virtual {p1, v2}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    sub-int/2addr v5, v4

    .line 37
    if-ne v0, v5, :cond_2

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    sub-int/2addr v0, v4

    .line 44
    invoke-virtual {p1, v3, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const/4 v1, 0x0

    .line 50
    :goto_0
    iget-object v0, p0, Lantlr/JavaCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 51
    .line 52
    iget-object v0, v0, Lantlr/RuleBlock;->labeledElements:Lantlr/collections/impl/Vector;

    .line 53
    .line 54
    invoke-virtual {v0}, Lantlr/collections/impl/Vector;->size()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    const-string v4, "_AST"

    .line 59
    .line 60
    if-lt v3, v0, :cond_9

    .line 61
    .line 62
    iget-object v0, p0, Lantlr/JavaCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 63
    .line 64
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Ljava/lang/String;

    .line 69
    .line 70
    if-eqz v0, :cond_6

    .line 71
    .line 72
    sget-object p2, Lantlr/JavaCodeGenerator;->NONUNIQUE:Ljava/lang/String;

    .line 73
    .line 74
    const/4 v3, 0x0

    .line 75
    const-string v4, " in rule "

    .line 76
    .line 77
    const-string v5, "Ambiguous reference to AST element "

    .line 78
    .line 79
    if-ne v0, p2, :cond_3

    .line 80
    .line 81
    iget-object p2, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 82
    .line 83
    new-instance v0, Ljava/lang/StringBuffer;

    .line 84
    .line 85
    invoke-direct {v0, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 92
    .line 93
    .line 94
    iget-object p1, p0, Lantlr/JavaCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 95
    .line 96
    invoke-virtual {p1}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p2, p1}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    return-object v3

    .line 111
    :cond_3
    iget-object p2, p0, Lantlr/JavaCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 112
    .line 113
    invoke-virtual {p2}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result p2

    .line 121
    if-eqz p2, :cond_4

    .line 122
    .line 123
    iget-object p2, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 124
    .line 125
    new-instance v0, Ljava/lang/StringBuffer;

    .line 126
    .line 127
    invoke-direct {v0, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 134
    .line 135
    .line 136
    iget-object p1, p0, Lantlr/JavaCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 137
    .line 138
    invoke-virtual {p1}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-virtual {p2, p1}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    return-object v3

    .line 153
    :cond_4
    if-eqz v1, :cond_5

    .line 154
    .line 155
    new-instance p1, Ljava/lang/StringBuffer;

    .line 156
    .line 157
    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 161
    .line 162
    .line 163
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    :cond_5
    return-object v0

    .line 168
    :cond_6
    iget-object v0, p0, Lantlr/JavaCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 169
    .line 170
    invoke-virtual {v0}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    if-eqz v0, :cond_8

    .line 179
    .line 180
    new-instance v0, Ljava/lang/StringBuffer;

    .line 181
    .line 182
    if-eqz v1, :cond_7

    .line 183
    .line 184
    invoke-direct {v0, p1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    const-string p1, "_AST_in"

    .line 188
    .line 189
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 190
    .line 191
    .line 192
    :goto_1
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    goto :goto_2

    .line 197
    :cond_7
    invoke-direct {v0, p1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 201
    .line 202
    .line 203
    goto :goto_1

    .line 204
    :goto_2
    if-eqz p2, :cond_8

    .line 205
    .line 206
    if-nez v1, :cond_8

    .line 207
    .line 208
    iput-object p1, p2, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    .line 209
    .line 210
    :cond_8
    return-object p1

    .line 211
    :cond_9
    iget-object v0, p0, Lantlr/JavaCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 212
    .line 213
    iget-object v0, v0, Lantlr/RuleBlock;->labeledElements:Lantlr/collections/impl/Vector;

    .line 214
    .line 215
    invoke-virtual {v0, v3}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    check-cast v0, Lantlr/AlternativeElement;

    .line 220
    .line 221
    invoke-virtual {v0}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v0

    .line 229
    if-eqz v0, :cond_b

    .line 230
    .line 231
    if-eqz v1, :cond_a

    .line 232
    .line 233
    goto :goto_3

    .line 234
    :cond_a
    new-instance p2, Ljava/lang/StringBuffer;

    .line 235
    .line 236
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    invoke-direct {p2, p1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {p2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 244
    .line 245
    .line 246
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    :goto_3
    return-object p1

    .line 251
    :cond_b
    add-int/lit8 v3, v3, 0x1

    .line 252
    .line 253
    goto/16 :goto_0
.end method

.method public print(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    invoke-virtual {p0, p1, v0}, Lantlr/JavaCodeGenerator;->print(Ljava/lang/String;I)V

    return-void
.end method

.method public print(Ljava/lang/String;I)V
    .locals 2

    const/16 v0, -0x378

    if-gtz p2, :cond_0

    if-ne p2, v0, :cond_1

    .line 2
    :cond_0
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->getPrintWriterManager()Lantlr/JavaCodeGeneratorPrintWriterManager;

    move-result-object v1

    invoke-interface {v1, p2}, Lantlr/JavaCodeGeneratorPrintWriterManager;->startMapping(I)V

    .line 3
    :cond_1
    invoke-super {p0, p1}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    if-gtz p2, :cond_2

    if-ne p2, v0, :cond_3

    .line 4
    :cond_2
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->getPrintWriterManager()Lantlr/JavaCodeGeneratorPrintWriterManager;

    move-result-object p1

    invoke-interface {p1}, Lantlr/JavaCodeGeneratorPrintWriterManager;->endMapping()V

    :cond_3
    return-void
.end method

.method public printAction(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    invoke-virtual {p0, p1, v0}, Lantlr/JavaCodeGenerator;->printAction(Ljava/lang/String;I)V

    return-void
.end method

.method public printAction(Ljava/lang/String;I)V
    .locals 1

    .line 2
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->getPrintWriterManager()Lantlr/JavaCodeGeneratorPrintWriterManager;

    move-result-object v0

    invoke-interface {v0, p2}, Lantlr/JavaCodeGeneratorPrintWriterManager;->startMapping(I)V

    .line 3
    invoke-super {p0, p1}, Lantlr/CodeGenerator;->printAction(Ljava/lang/String;)V

    .line 4
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->getPrintWriterManager()Lantlr/JavaCodeGeneratorPrintWriterManager;

    move-result-object p1

    invoke-interface {p1}, Lantlr/JavaCodeGeneratorPrintWriterManager;->endMapping()V

    return-void
.end method

.method public println(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget v0, p0, Lantlr/JavaCodeGenerator;->defaultLine:I

    invoke-virtual {p0, p1, v0}, Lantlr/JavaCodeGenerator;->println(Ljava/lang/String;I)V

    return-void
.end method

.method public println(Ljava/lang/String;I)V
    .locals 2

    const/16 v0, -0x378

    if-gtz p2, :cond_0

    if-ne p2, v0, :cond_1

    .line 2
    :cond_0
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->getPrintWriterManager()Lantlr/JavaCodeGeneratorPrintWriterManager;

    move-result-object v1

    invoke-interface {v1, p2}, Lantlr/JavaCodeGeneratorPrintWriterManager;->startSingleSourceLineMapping(I)V

    .line 3
    :cond_1
    invoke-super {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    if-gtz p2, :cond_2

    if-ne p2, v0, :cond_3

    .line 4
    :cond_2
    invoke-virtual {p0}, Lantlr/JavaCodeGenerator;->getPrintWriterManager()Lantlr/JavaCodeGeneratorPrintWriterManager;

    move-result-object p1

    invoke-interface {p1}, Lantlr/JavaCodeGeneratorPrintWriterManager;->endMapping()V

    :cond_3
    return-void
.end method

.method public processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;
    .locals 4

    .line 1
    const-string v0, "Error reading action:"

    .line 2
    .line 3
    if-eqz p1, :cond_6

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto/16 :goto_1

    .line 12
    .line 13
    :cond_0
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 14
    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_1
    iget-boolean v1, v1, Lantlr/Grammar;->buildAST:Z

    .line 19
    .line 20
    const/4 v2, -0x1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    const/16 v1, 0x23

    .line 24
    .line 25
    invoke-virtual {p1, v1}, Ljava/lang/String;->indexOf(I)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-ne v1, v2, :cond_4

    .line 30
    .line 31
    :cond_2
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 32
    .line 33
    instance-of v3, v1, Lantlr/TreeWalkerGrammar;

    .line 34
    .line 35
    if-nez v3, :cond_4

    .line 36
    .line 37
    instance-of v3, v1, Lantlr/LexerGrammar;

    .line 38
    .line 39
    if-nez v3, :cond_3

    .line 40
    .line 41
    instance-of v1, v1, Lantlr/ParserGrammar;

    .line 42
    .line 43
    if-eqz v1, :cond_5

    .line 44
    .line 45
    :cond_3
    const/16 v1, 0x24

    .line 46
    .line 47
    invoke-virtual {p1, v1}, Ljava/lang/String;->indexOf(I)I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eq v1, v2, :cond_5

    .line 52
    .line 53
    :cond_4
    new-instance v1, Lantlr/actions/java/ActionLexer;

    .line 54
    .line 55
    invoke-direct {v1, p1, p3, p0, p4}, Lantlr/actions/java/ActionLexer;-><init>(Ljava/lang/String;Lantlr/RuleBlock;Lantlr/CodeGenerator;Lantlr/ActionTransInfo;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, p2}, Lantlr/actions/java/ActionLexer;->setLineOffset(I)V

    .line 59
    .line 60
    .line 61
    iget-object p2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 62
    .line 63
    invoke-virtual {p2}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-virtual {v1, p2}, Lantlr/CharScanner;->setFilename(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    iget-object p2, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 71
    .line 72
    invoke-virtual {v1, p2}, Lantlr/actions/java/ActionLexer;->setTool(Lantlr/Tool;)V

    .line 73
    .line 74
    .line 75
    const/4 p2, 0x1

    .line 76
    :try_start_0
    invoke-virtual {v1, p2}, Lantlr/actions/java/ActionLexer;->mACTION(Z)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1}, Lantlr/CharScanner;->getTokenObject()Lantlr/Token;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1
    :try_end_0
    .catch Lantlr/RecognitionException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lantlr/TokenStreamException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lantlr/CharStreamException; {:try_start_0 .. :try_end_0} :catch_1

    .line 87
    :cond_5
    return-object p1

    .line 88
    :catch_0
    move-exception p2

    .line 89
    goto :goto_0

    .line 90
    :catch_1
    iget-object p2, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 91
    .line 92
    new-instance p3, Ljava/lang/StringBuffer;

    .line 93
    .line 94
    invoke-direct {p3, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p3, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 98
    .line 99
    .line 100
    invoke-virtual {p3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p3

    .line 104
    invoke-virtual {p2, p3}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    return-object p1

    .line 108
    :catch_2
    iget-object p2, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 109
    .line 110
    new-instance p3, Ljava/lang/StringBuffer;

    .line 111
    .line 112
    invoke-direct {p3, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p3, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 116
    .line 117
    .line 118
    invoke-virtual {p3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p3

    .line 122
    invoke-virtual {p2, p3}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    return-object p1

    .line 126
    :goto_0
    invoke-virtual {v1, p2}, Lantlr/actions/java/ActionLexer;->reportError(Lantlr/RecognitionException;)V

    .line 127
    .line 128
    .line 129
    return-object p1

    .line 130
    :cond_6
    :goto_1
    const/4 p1, 0x0

    .line 131
    return-object p1
.end method

.method public setPrintWriterManager(Lantlr/JavaCodeGeneratorPrintWriterManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/JavaCodeGenerator;->printWriterManager:Lantlr/JavaCodeGeneratorPrintWriterManager;

    .line 2
    .line 3
    return-void
.end method

.method public setTool(Lantlr/Tool;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lantlr/CodeGenerator;->setTool(Lantlr/Tool;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
