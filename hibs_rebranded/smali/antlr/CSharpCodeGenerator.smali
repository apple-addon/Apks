.class public Lantlr/CSharpCodeGenerator;
.super Lantlr/CodeGenerator;
.source "SourceFile"


# static fields
.field protected static final NONUNIQUE:Ljava/lang/String;

.field public static final caseSizeThreshold:I = 0x7f

.field private static nameSpace:Lantlr/CSharpNameSpace;


# instance fields
.field private astTypes:Ljava/util/Vector;

.field astVarNumber:I

.field blockNestingLevel:I

.field commonExtraArgs:Ljava/lang/String;

.field commonExtraParams:Ljava/lang/String;

.field commonLocalVars:Ljava/lang/String;

.field currentASTResult:Ljava/lang/String;

.field currentRule:Lantlr/RuleBlock;

.field declaredASTVariables:Ljava/util/Hashtable;

.field exceptionThrown:Ljava/lang/String;

.field protected genAST:Z

.field labeledElementASTType:Ljava/lang/String;

.field labeledElementInit:Ljava/lang/String;

.field labeledElementType:Ljava/lang/String;

.field lt1Value:Ljava/lang/String;

.field saveIndexCreateLevel:I

.field protected saveText:Z

.field private semPreds:Lantlr/collections/impl/Vector;

.field protected syntacticPredLevel:I

.field throwNoViable:Ljava/lang/String;

.field treeVariableMap:Ljava/util/Hashtable;

.field usingCustomAST:Z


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
    sput-object v0, Lantlr/CSharpCodeGenerator;->NONUNIQUE:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    sput-object v0, Lantlr/CSharpCodeGenerator;->nameSpace:Lantlr/CSharpNameSpace;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lantlr/CodeGenerator;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lantlr/CSharpCodeGenerator;->syntacticPredLevel:I

    .line 6
    .line 7
    iput-boolean v0, p0, Lantlr/CSharpCodeGenerator;->genAST:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lantlr/CSharpCodeGenerator;->saveText:Z

    .line 10
    .line 11
    iput-boolean v0, p0, Lantlr/CSharpCodeGenerator;->usingCustomAST:Z

    .line 12
    .line 13
    new-instance v0, Ljava/util/Hashtable;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/Hashtable;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lantlr/CSharpCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 19
    .line 20
    new-instance v0, Ljava/util/Hashtable;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/Hashtable;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lantlr/CSharpCodeGenerator;->declaredASTVariables:Ljava/util/Hashtable;

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    iput v0, p0, Lantlr/CSharpCodeGenerator;->astVarNumber:I

    .line 29
    .line 30
    new-instance v0, Lantlr/CSharpCharFormatter;

    .line 31
    .line 32
    invoke-direct {v0}, Lantlr/CSharpCharFormatter;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lantlr/CodeGenerator;->charFormatter:Lantlr/CharFormatter;

    .line 36
    .line 37
    return-void
.end method

.method private GenRuleInvocation(Lantlr/RuleRefElement;)V
    .locals 7

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    iget-object v1, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "("

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 25
    .line 26
    instance-of v0, v0, Lantlr/LexerGrammar;

    .line 27
    .line 28
    const-string v1, ","

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    const-string v0, "true"

    .line 39
    .line 40
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const-string v0, "false"

    .line 45
    .line 46
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    :goto_0
    iget-object v0, p0, Lantlr/CSharpCodeGenerator;->commonExtraArgs:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_1

    .line 56
    .line 57
    iget-object v0, p1, Lantlr/RuleRefElement;->args:Ljava/lang/String;

    .line 58
    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    :cond_1
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    iget-object v0, p0, Lantlr/CSharpCodeGenerator;->commonExtraArgs:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lantlr/CSharpCodeGenerator;->commonExtraArgs:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_3

    .line 76
    .line 77
    iget-object v0, p1, Lantlr/RuleRefElement;->args:Ljava/lang/String;

    .line 78
    .line 79
    if-eqz v0, :cond_3

    .line 80
    .line 81
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    :cond_3
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 85
    .line 86
    iget-object v1, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v0, v1}, Lantlr/Grammar;->getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    check-cast v0, Lantlr/RuleSymbol;

    .line 93
    .line 94
    iget-object v1, p1, Lantlr/RuleRefElement;->args:Ljava/lang/String;

    .line 95
    .line 96
    if-eqz v1, :cond_6

    .line 97
    .line 98
    new-instance v1, Lantlr/ActionTransInfo;

    .line 99
    .line 100
    invoke-direct {v1}, Lantlr/ActionTransInfo;-><init>()V

    .line 101
    .line 102
    .line 103
    iget-object v2, p1, Lantlr/RuleRefElement;->args:Ljava/lang/String;

    .line 104
    .line 105
    const/4 v3, 0x0

    .line 106
    iget-object v4, p0, Lantlr/CSharpCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 107
    .line 108
    invoke-virtual {p0, v2, v3, v4, v1}, Lantlr/CSharpCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    iget-boolean v3, v1, Lantlr/ActionTransInfo;->assignToRoot:Z

    .line 113
    .line 114
    if-nez v3, :cond_4

    .line 115
    .line 116
    iget-object v1, v1, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    .line 117
    .line 118
    if-eqz v1, :cond_5

    .line 119
    .line 120
    :cond_4
    iget-object v1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 121
    .line 122
    new-instance v3, Ljava/lang/StringBuffer;

    .line 123
    .line 124
    const-string v4, "Arguments of rule reference \'"

    .line 125
    .line 126
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    iget-object v4, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 130
    .line 131
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 132
    .line 133
    .line 134
    const-string v4, "\' cannot set or ref #"

    .line 135
    .line 136
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 137
    .line 138
    .line 139
    iget-object v4, p0, Lantlr/CSharpCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 140
    .line 141
    invoke-virtual {v4}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 153
    .line 154
    invoke-virtual {v4}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v4

    .line 158
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    .line 159
    .line 160
    .line 161
    move-result v5

    .line 162
    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    .line 163
    .line 164
    .line 165
    move-result v6

    .line 166
    invoke-virtual {v1, v3, v4, v5, v6}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 167
    .line 168
    .line 169
    :cond_5
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    iget-object v0, v0, Lantlr/RuleSymbol;->block:Lantlr/RuleBlock;

    .line 173
    .line 174
    iget-object v0, v0, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    .line 175
    .line 176
    if-nez v0, :cond_7

    .line 177
    .line 178
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 179
    .line 180
    new-instance v1, Ljava/lang/StringBuffer;

    .line 181
    .line 182
    const-string v2, "Rule \'"

    .line 183
    .line 184
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    iget-object v2, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 188
    .line 189
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 190
    .line 191
    .line 192
    const-string v2, "\' accepts no arguments"

    .line 193
    .line 194
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 202
    .line 203
    invoke-virtual {v2}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    .line 208
    .line 209
    .line 210
    move-result v3

    .line 211
    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    .line 212
    .line 213
    .line 214
    move-result p1

    .line 215
    invoke-virtual {v0, v1, v2, v3, p1}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 216
    .line 217
    .line 218
    goto :goto_1

    .line 219
    :cond_6
    iget-object v0, v0, Lantlr/RuleSymbol;->block:Lantlr/RuleBlock;

    .line 220
    .line 221
    iget-object v0, v0, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    .line 222
    .line 223
    if-eqz v0, :cond_7

    .line 224
    .line 225
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 226
    .line 227
    new-instance v1, Ljava/lang/StringBuffer;

    .line 228
    .line 229
    const-string v2, "Missing parameters on reference to rule "

    .line 230
    .line 231
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    iget-object v2, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 235
    .line 236
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 237
    .line 238
    .line 239
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 244
    .line 245
    invoke-virtual {v2}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    .line 250
    .line 251
    .line 252
    move-result v3

    .line 253
    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    .line 254
    .line 255
    .line 256
    move-result p1

    .line 257
    invoke-virtual {v0, v1, v2, v3, p1}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 258
    .line 259
    .line 260
    :cond_7
    :goto_1
    const-string p1, ");"

    .line 261
    .line 262
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->_println(Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 266
    .line 267
    instance-of p1, p1, Lantlr/TreeWalkerGrammar;

    .line 268
    .line 269
    if-eqz p1, :cond_8

    .line 270
    .line 271
    const-string p1, "_t = retTree_;"

    .line 272
    .line 273
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    :cond_8
    return-void
.end method

.method private static OctalToUnicode(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x4

    .line 6
    if-gt v1, v0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/16 v1, 0x27

    .line 14
    .line 15
    if-ne v1, v0, :cond_0

    .line 16
    .line 17
    const/16 v0, 0x5c

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-ne v0, v3, :cond_0

    .line 25
    .line 26
    const/16 v0, 0x30

    .line 27
    .line 28
    const/4 v3, 0x2

    .line 29
    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-gt v0, v4, :cond_0

    .line 34
    .line 35
    const/16 v0, 0x37

    .line 36
    .line 37
    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-lt v0, v4, :cond_0

    .line 42
    .line 43
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    sub-int/2addr v0, v2

    .line 48
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-ne v1, v0, :cond_0

    .line 53
    .line 54
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    sub-int/2addr v0, v2

    .line 59
    invoke-virtual {p0, v3, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    const/16 v0, 0x8

    .line 64
    .line 65
    invoke-static {p0, v0}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    new-instance v0, Ljava/lang/StringBuffer;

    .line 70
    .line 71
    const-string v1, "\'\\x"

    .line 72
    .line 73
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    invoke-static {p0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-virtual {v0, p0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 85
    .line 86
    .line 87
    const-string p0, "\'"

    .line 88
    .line 89
    invoke-virtual {v0, p0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    :cond_0
    return-object p0
.end method

.method private declareSaveIndexVariableIfNeeded()V
    .locals 1

    .line 1
    iget v0, p0, Lantlr/CSharpCodeGenerator;->saveIndexCreateLevel:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "int _saveIndex = 0;"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget v0, p0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 11
    .line 12
    iput v0, p0, Lantlr/CSharpCodeGenerator;->saveIndexCreateLevel:I

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method private genBitSet(Lantlr/collections/impl/BitSet;I)V
    .locals 8

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    const-string v1, "private static long[] mk_"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lantlr/CSharpCodeGenerator;->getBitsetName(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 13
    .line 14
    .line 15
    const-string v1, "()"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v0, "{"

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 33
    .line 34
    add-int/lit8 v0, v0, 0x1

    .line 35
    .line 36
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 37
    .line 38
    invoke-virtual {p1}, Lantlr/collections/impl/BitSet;->lengthInLongWords()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    const/16 v2, 0x8

    .line 43
    .line 44
    if-ge v0, v2, :cond_0

    .line 45
    .line 46
    new-instance v0, Ljava/lang/StringBuffer;

    .line 47
    .line 48
    const-string v2, "long[] data = { "

    .line 49
    .line 50
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, Lantlr/collections/impl/BitSet;->toStringOfWords()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 58
    .line 59
    .line 60
    const-string p1, "};"

    .line 61
    .line 62
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_0
    new-instance v2, Ljava/lang/StringBuffer;

    .line 74
    .line 75
    const-string v3, "long[] data = new long["

    .line 76
    .line 77
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 81
    .line 82
    .line 83
    const-string v0, "];"

    .line 84
    .line 85
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1}, Lantlr/collections/impl/BitSet;->toPackedArray()[J

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    const/4 v0, 0x0

    .line 100
    :goto_0
    array-length v2, p1

    .line 101
    if-lt v0, v2, :cond_1

    .line 102
    .line 103
    :goto_1
    const-string p1, "return data;"

    .line 104
    .line 105
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 109
    .line 110
    add-int/lit8 p1, p1, -0x1

    .line 111
    .line 112
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 113
    .line 114
    const-string p1, "}"

    .line 115
    .line 116
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    new-instance p1, Ljava/lang/StringBuffer;

    .line 120
    .line 121
    const-string v0, "public static readonly BitSet "

    .line 122
    .line 123
    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0, p2}, Lantlr/CSharpCodeGenerator;->getBitsetName(I)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 131
    .line 132
    .line 133
    const-string v0, " = new BitSet("

    .line 134
    .line 135
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 136
    .line 137
    .line 138
    const-string v0, "mk_"

    .line 139
    .line 140
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0, p2}, Lantlr/CSharpCodeGenerator;->getBitsetName(I)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 148
    .line 149
    .line 150
    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 151
    .line 152
    .line 153
    const-string p2, ");"

    .line 154
    .line 155
    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 156
    .line 157
    .line 158
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    :cond_1
    add-int/lit8 v2, v0, 0x1

    .line 167
    .line 168
    array-length v3, p1

    .line 169
    if-eq v2, v3, :cond_5

    .line 170
    .line 171
    aget-wide v3, p1, v0

    .line 172
    .line 173
    aget-wide v5, p1, v2

    .line 174
    .line 175
    cmp-long v7, v3, v5

    .line 176
    .line 177
    if-eqz v7, :cond_2

    .line 178
    .line 179
    goto :goto_5

    .line 180
    :cond_2
    :goto_2
    array-length v3, p1

    .line 181
    if-ge v2, v3, :cond_4

    .line 182
    .line 183
    aget-wide v3, p1, v2

    .line 184
    .line 185
    aget-wide v5, p1, v0

    .line 186
    .line 187
    cmp-long v7, v3, v5

    .line 188
    .line 189
    if-eqz v7, :cond_3

    .line 190
    .line 191
    goto :goto_3

    .line 192
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 193
    .line 194
    goto :goto_2

    .line 195
    :cond_4
    :goto_3
    new-instance v3, Ljava/lang/StringBuffer;

    .line 196
    .line 197
    const-string v4, "for (int i = "

    .line 198
    .line 199
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v3, v0}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 203
    .line 204
    .line 205
    const-string v4, "; i<="

    .line 206
    .line 207
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 208
    .line 209
    .line 210
    add-int/lit8 v4, v2, -0x1

    .line 211
    .line 212
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 213
    .line 214
    .line 215
    const-string v4, "; i++) { data[i]="

    .line 216
    .line 217
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 218
    .line 219
    .line 220
    aget-wide v4, p1, v0

    .line 221
    .line 222
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 223
    .line 224
    .line 225
    const-string v0, "L; }"

    .line 226
    .line 227
    invoke-virtual {v3, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    :goto_4
    move v0, v2

    .line 238
    goto/16 :goto_0

    .line 239
    .line 240
    :cond_5
    :goto_5
    new-instance v3, Ljava/lang/StringBuffer;

    .line 241
    .line 242
    const-string v4, "data["

    .line 243
    .line 244
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v3, v0}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 248
    .line 249
    .line 250
    const-string v4, "]="

    .line 251
    .line 252
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 253
    .line 254
    .line 255
    aget-wide v4, p1, v0

    .line 256
    .line 257
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 258
    .line 259
    .line 260
    const-string v0, "L;"

    .line 261
    .line 262
    invoke-virtual {v3, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 263
    .line 264
    .line 265
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    goto :goto_4
.end method

.method private genBlockFinish(Lantlr/CSharpBlockFinishingInfo;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-boolean v0, p1, Lantlr/CSharpBlockFinishingInfo;->needAnErrorClause:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-boolean v0, p1, Lantlr/CSharpBlockFinishingInfo;->generatedAnIf:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-boolean v1, p1, Lantlr/CSharpBlockFinishingInfo;->generatedSwitch:Z

    .line 10
    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    :cond_0
    const-string v1, "{"

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    const-string v0, "else"

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 30
    .line 31
    add-int/lit8 v0, v0, 0x1

    .line 32
    .line 33
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 34
    .line 35
    invoke-virtual {p0, p2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 39
    .line 40
    add-int/lit8 v0, v0, -0x1

    .line 41
    .line 42
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 43
    .line 44
    const-string v0, "}"

    .line 45
    .line 46
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    iget-object v0, p1, Lantlr/CSharpBlockFinishingInfo;->postscript:Ljava/lang/String;

    .line 50
    .line 51
    if-eqz v0, :cond_6

    .line 52
    .line 53
    iget-boolean v1, p1, Lantlr/CSharpBlockFinishingInfo;->needAnErrorClause:Z

    .line 54
    .line 55
    if-eqz v1, :cond_5

    .line 56
    .line 57
    iget-boolean v1, p1, Lantlr/CSharpBlockFinishingInfo;->generatedSwitch:Z

    .line 58
    .line 59
    if-eqz v1, :cond_5

    .line 60
    .line 61
    iget-boolean v1, p1, Lantlr/CSharpBlockFinishingInfo;->generatedAnIf:Z

    .line 62
    .line 63
    if-nez v1, :cond_5

    .line 64
    .line 65
    if-eqz p2, :cond_5

    .line 66
    .line 67
    const-string v0, "throw"

    .line 68
    .line 69
    invoke-virtual {p2, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_4

    .line 74
    .line 75
    const-string v0, "goto"

    .line 76
    .line 77
    invoke-virtual {p2, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    if-nez p2, :cond_3

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_3
    iget-object p1, p1, Lantlr/CSharpBlockFinishingInfo;->postscript:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_4
    :goto_1
    iget-object p2, p1, Lantlr/CSharpBlockFinishingInfo;->postscript:Ljava/lang/String;

    .line 91
    .line 92
    const-string v0, "break;"

    .line 93
    .line 94
    invoke-virtual {p2, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    move-result p2

    .line 98
    add-int/lit8 p2, p2, 0x6

    .line 99
    .line 100
    iget-object p1, p1, Lantlr/CSharpBlockFinishingInfo;->postscript:Ljava/lang/String;

    .line 101
    .line 102
    invoke-virtual {p1, p2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_5
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    :cond_6
    :goto_2
    return-void
.end method

.method private genElementAST(Lantlr/AlternativeElement;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    instance-of v1, v0, Lantlr/TreeWalkerGrammar;

    .line 4
    .line 5
    const-string v2, "_in = "

    .line 6
    .line 7
    const-string v3, " "

    .line 8
    .line 9
    const-string v4, "_AST"

    .line 10
    .line 11
    const-string v5, "tmp"

    .line 12
    .line 13
    const/4 v6, 0x1

    .line 14
    const-string v7, ";"

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    iget-boolean v1, v0, Lantlr/Grammar;->buildAST:Z

    .line 19
    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    iget-object v0, p0, Lantlr/CSharpCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 29
    .line 30
    new-instance v1, Ljava/lang/StringBuffer;

    .line 31
    .line 32
    invoke-direct {v1, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget v5, p0, Lantlr/CSharpCodeGenerator;->astVarNumber:I

    .line 36
    .line 37
    invoke-virtual {v1, v5}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iget v4, p0, Lantlr/CSharpCodeGenerator;->astVarNumber:I

    .line 48
    .line 49
    add-int/2addr v4, v6

    .line 50
    iput v4, p0, Lantlr/CSharpCodeGenerator;->astVarNumber:I

    .line 51
    .line 52
    invoke-direct {p0, p1, v1}, Lantlr/CSharpCodeGenerator;->mapTreeVariable(Lantlr/AlternativeElement;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    new-instance p1, Ljava/lang/StringBuffer;

    .line 56
    .line 57
    iget-object v4, p0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 58
    .line 59
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-direct {p1, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    :cond_0
    return-void

    .line 89
    :cond_1
    iget-boolean v0, v0, Lantlr/Grammar;->buildAST:Z

    .line 90
    .line 91
    if-eqz v0, :cond_14

    .line 92
    .line 93
    iget v0, p0, Lantlr/CSharpCodeGenerator;->syntacticPredLevel:I

    .line 94
    .line 95
    if-nez v0, :cond_14

    .line 96
    .line 97
    iget-boolean v0, p0, Lantlr/CSharpCodeGenerator;->genAST:Z

    .line 98
    .line 99
    const/4 v1, 0x3

    .line 100
    if-eqz v0, :cond_3

    .line 101
    .line 102
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    if-nez v0, :cond_2

    .line 107
    .line 108
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-eq v0, v1, :cond_3

    .line 113
    .line 114
    :cond_2
    const/4 v0, 0x1

    .line 115
    goto :goto_0

    .line 116
    :cond_3
    const/4 v0, 0x0

    .line 117
    :goto_0
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 118
    .line 119
    .line 120
    move-result v8

    .line 121
    if-eq v8, v1, :cond_4

    .line 122
    .line 123
    instance-of v1, p1, Lantlr/TokenRefElement;

    .line 124
    .line 125
    if-eqz v1, :cond_4

    .line 126
    .line 127
    const/4 v0, 0x1

    .line 128
    :cond_4
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 129
    .line 130
    iget-boolean v1, v1, Lantlr/Grammar;->hasSyntacticPredicate:Z

    .line 131
    .line 132
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    if-eqz v1, :cond_5

    .line 137
    .line 138
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    goto :goto_1

    .line 147
    :cond_5
    iget-object v1, p0, Lantlr/CSharpCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 148
    .line 149
    new-instance v8, Ljava/lang/StringBuffer;

    .line 150
    .line 151
    invoke-direct {v8, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    iget v5, p0, Lantlr/CSharpCodeGenerator;->astVarNumber:I

    .line 155
    .line 156
    invoke-virtual {v8, v5}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 157
    .line 158
    .line 159
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    iget v8, p0, Lantlr/CSharpCodeGenerator;->astVarNumber:I

    .line 164
    .line 165
    add-int/2addr v8, v6

    .line 166
    iput v8, p0, Lantlr/CSharpCodeGenerator;->astVarNumber:I

    .line 167
    .line 168
    :goto_1
    if-eqz v0, :cond_8

    .line 169
    .line 170
    instance-of v8, p1, Lantlr/GrammarAtom;

    .line 171
    .line 172
    if-eqz v8, :cond_7

    .line 173
    .line 174
    move-object v8, p1

    .line 175
    check-cast v8, Lantlr/GrammarAtom;

    .line 176
    .line 177
    invoke-virtual {v8}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v9

    .line 181
    if-eqz v9, :cond_6

    .line 182
    .line 183
    invoke-virtual {v8}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v8

    .line 187
    invoke-virtual {p0, p1, v5, v8}, Lantlr/CSharpCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    goto :goto_2

    .line 191
    :cond_6
    iget-object v8, p0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 192
    .line 193
    invoke-virtual {p0, p1, v5, v8}, Lantlr/CSharpCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    goto :goto_2

    .line 197
    :cond_7
    iget-object v8, p0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 198
    .line 199
    invoke-virtual {p0, p1, v5, v8}, Lantlr/CSharpCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    :cond_8
    :goto_2
    new-instance v8, Ljava/lang/StringBuffer;

    .line 203
    .line 204
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v5

    .line 208
    invoke-direct {v8, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v8, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v4

    .line 218
    invoke-direct {p0, p1, v4}, Lantlr/CSharpCodeGenerator;->mapTreeVariable(Lantlr/AlternativeElement;Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 222
    .line 223
    instance-of v5, v5, Lantlr/TreeWalkerGrammar;

    .line 224
    .line 225
    if-eqz v5, :cond_9

    .line 226
    .line 227
    new-instance v5, Ljava/lang/StringBuffer;

    .line 228
    .line 229
    iget-object v8, p0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 230
    .line 231
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v8

    .line 235
    invoke-direct {v5, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v5, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 242
    .line 243
    .line 244
    const-string v3, "_in = null;"

    .line 245
    .line 246
    invoke-virtual {v5, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 247
    .line 248
    .line 249
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    :cond_9
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v3

    .line 260
    const-string v5, " = "

    .line 261
    .line 262
    if-eqz v3, :cond_b

    .line 263
    .line 264
    instance-of v3, p1, Lantlr/GrammarAtom;

    .line 265
    .line 266
    if-eqz v3, :cond_a

    .line 267
    .line 268
    new-instance v3, Ljava/lang/StringBuffer;

    .line 269
    .line 270
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v8

    .line 274
    invoke-direct {v3, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 278
    .line 279
    .line 280
    move-object v8, p1

    .line 281
    check-cast v8, Lantlr/GrammarAtom;

    .line 282
    .line 283
    invoke-virtual {p0, v8, v1}, Lantlr/CSharpCodeGenerator;->getASTCreateString(Lantlr/GrammarAtom;Ljava/lang/String;)Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v1

    .line 287
    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 288
    .line 289
    .line 290
    invoke-virtual {v3, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 291
    .line 292
    .line 293
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v1

    .line 297
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    goto :goto_3

    .line 301
    :cond_a
    new-instance v3, Ljava/lang/StringBuffer;

    .line 302
    .line 303
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v8

    .line 307
    invoke-direct {v3, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 311
    .line 312
    .line 313
    invoke-virtual {p0, v1}, Lantlr/CSharpCodeGenerator;->getASTCreateString(Ljava/lang/String;)Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 318
    .line 319
    .line 320
    invoke-virtual {v3, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 321
    .line 322
    .line 323
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v1

    .line 327
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    :cond_b
    :goto_3
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v1

    .line 334
    if-nez v1, :cond_d

    .line 335
    .line 336
    if-eqz v0, :cond_d

    .line 337
    .line 338
    iget-object v0, p0, Lantlr/CSharpCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 339
    .line 340
    instance-of v1, p1, Lantlr/GrammarAtom;

    .line 341
    .line 342
    if-eqz v1, :cond_c

    .line 343
    .line 344
    new-instance v1, Ljava/lang/StringBuffer;

    .line 345
    .line 346
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v3

    .line 350
    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v1, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 354
    .line 355
    .line 356
    move-object v3, p1

    .line 357
    check-cast v3, Lantlr/GrammarAtom;

    .line 358
    .line 359
    invoke-virtual {p0, v3, v0}, Lantlr/CSharpCodeGenerator;->getASTCreateString(Lantlr/GrammarAtom;Ljava/lang/String;)Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v3

    .line 363
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 364
    .line 365
    .line 366
    invoke-virtual {v1, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 367
    .line 368
    .line 369
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v1

    .line 373
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    goto :goto_4

    .line 377
    :cond_c
    new-instance v1, Ljava/lang/StringBuffer;

    .line 378
    .line 379
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v3

    .line 383
    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v1, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 387
    .line 388
    .line 389
    invoke-virtual {p0, v0}, Lantlr/CSharpCodeGenerator;->getASTCreateString(Ljava/lang/String;)Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v3

    .line 393
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 394
    .line 395
    .line 396
    invoke-virtual {v1, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 397
    .line 398
    .line 399
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 404
    .line 405
    .line 406
    :goto_4
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 407
    .line 408
    instance-of v1, v1, Lantlr/TreeWalkerGrammar;

    .line 409
    .line 410
    if-eqz v1, :cond_d

    .line 411
    .line 412
    new-instance v1, Ljava/lang/StringBuffer;

    .line 413
    .line 414
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v3

    .line 418
    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 419
    .line 420
    .line 421
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 422
    .line 423
    .line 424
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 425
    .line 426
    .line 427
    invoke-virtual {v1, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 428
    .line 429
    .line 430
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v0

    .line 434
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 435
    .line 436
    .line 437
    :cond_d
    iget-boolean v0, p0, Lantlr/CSharpCodeGenerator;->genAST:Z

    .line 438
    .line 439
    if-eqz v0, :cond_14

    .line 440
    .line 441
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 442
    .line 443
    .line 444
    move-result v0

    .line 445
    const-string v1, ");"

    .line 446
    .line 447
    if-eq v0, v6, :cond_11

    .line 448
    .line 449
    const/4 v2, 0x2

    .line 450
    if-eq v0, v2, :cond_e

    .line 451
    .line 452
    goto/16 :goto_7

    .line 453
    .line 454
    :cond_e
    iget-boolean v0, p0, Lantlr/CSharpCodeGenerator;->usingCustomAST:Z

    .line 455
    .line 456
    if-nez v0, :cond_10

    .line 457
    .line 458
    instance-of v0, p1, Lantlr/GrammarAtom;

    .line 459
    .line 460
    if-eqz v0, :cond_f

    .line 461
    .line 462
    check-cast p1, Lantlr/GrammarAtom;

    .line 463
    .line 464
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object p1

    .line 468
    if-eqz p1, :cond_f

    .line 469
    .line 470
    goto :goto_5

    .line 471
    :cond_f
    new-instance p1, Ljava/lang/StringBuffer;

    .line 472
    .line 473
    const-string v0, "astFactory.makeASTRoot(ref currentAST, "

    .line 474
    .line 475
    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 476
    .line 477
    .line 478
    invoke-virtual {p1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 479
    .line 480
    .line 481
    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 482
    .line 483
    .line 484
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 485
    .line 486
    .line 487
    move-result-object p1

    .line 488
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 489
    .line 490
    .line 491
    goto :goto_7

    .line 492
    :cond_10
    :goto_5
    new-instance p1, Ljava/lang/StringBuffer;

    .line 493
    .line 494
    const-string v0, "astFactory.makeASTRoot(ref currentAST, (AST)"

    .line 495
    .line 496
    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 497
    .line 498
    .line 499
    invoke-virtual {p1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 500
    .line 501
    .line 502
    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 503
    .line 504
    .line 505
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 506
    .line 507
    .line 508
    move-result-object p1

    .line 509
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 510
    .line 511
    .line 512
    goto :goto_7

    .line 513
    :cond_11
    iget-boolean v0, p0, Lantlr/CSharpCodeGenerator;->usingCustomAST:Z

    .line 514
    .line 515
    if-nez v0, :cond_13

    .line 516
    .line 517
    instance-of v0, p1, Lantlr/GrammarAtom;

    .line 518
    .line 519
    if-eqz v0, :cond_12

    .line 520
    .line 521
    check-cast p1, Lantlr/GrammarAtom;

    .line 522
    .line 523
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    .line 524
    .line 525
    .line 526
    move-result-object p1

    .line 527
    if-eqz p1, :cond_12

    .line 528
    .line 529
    goto :goto_6

    .line 530
    :cond_12
    new-instance p1, Ljava/lang/StringBuffer;

    .line 531
    .line 532
    const-string v0, "astFactory.addASTChild(ref currentAST, "

    .line 533
    .line 534
    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 535
    .line 536
    .line 537
    invoke-virtual {p1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 538
    .line 539
    .line 540
    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 541
    .line 542
    .line 543
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    move-result-object p1

    .line 547
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 548
    .line 549
    .line 550
    goto :goto_7

    .line 551
    :cond_13
    :goto_6
    new-instance p1, Ljava/lang/StringBuffer;

    .line 552
    .line 553
    const-string v0, "astFactory.addASTChild(ref currentAST, (AST)"

    .line 554
    .line 555
    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 556
    .line 557
    .line 558
    invoke-virtual {p1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 559
    .line 560
    .line 561
    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 562
    .line 563
    .line 564
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 565
    .line 566
    .line 567
    move-result-object p1

    .line 568
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 569
    .line 570
    .line 571
    :cond_14
    :goto_7
    return-void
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
    move-result-object p1

    .line 43
    invoke-virtual {v0, p1}, Lantlr/RuleBlock;->findExceptionSpec(Ljava/lang/String;)Lantlr/ExceptionSpec;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-eqz p1, :cond_3

    .line 48
    .line 49
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 50
    .line 51
    add-int/lit8 v0, v0, -0x1

    .line 52
    .line 53
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 54
    .line 55
    const-string v0, "}"

    .line 56
    .line 57
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-direct {p0, p1}, Lantlr/CSharpCodeGenerator;->genErrorHandler(Lantlr/ExceptionSpec;)V

    .line 61
    .line 62
    .line 63
    :cond_3
    return-void
.end method

.method private genErrorHandler(Lantlr/ExceptionSpec;)V
    .locals 6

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
    new-instance v2, Ljava/lang/StringBuffer;

    .line 20
    .line 21
    const-string v3, "catch ("

    .line 22
    .line 23
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v3, v1, Lantlr/ExceptionHandler;->exceptionTypeAndName:Lantlr/Token;

    .line 27
    .line 28
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 33
    .line 34
    .line 35
    const-string v3, ")"

    .line 36
    .line 37
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const-string v2, "{"

    .line 48
    .line 49
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 53
    .line 54
    add-int/lit8 v3, v3, 0x1

    .line 55
    .line 56
    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 57
    .line 58
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 59
    .line 60
    iget-boolean v3, v3, Lantlr/Grammar;->hasSyntacticPredicate:Z

    .line 61
    .line 62
    if-eqz v3, :cond_1

    .line 63
    .line 64
    const-string v3, "if (0 == inputState.guessing)"

    .line 65
    .line 66
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 73
    .line 74
    add-int/lit8 v3, v3, 0x1

    .line 75
    .line 76
    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 77
    .line 78
    :cond_1
    new-instance v3, Lantlr/ActionTransInfo;

    .line 79
    .line 80
    invoke-direct {v3}, Lantlr/ActionTransInfo;-><init>()V

    .line 81
    .line 82
    .line 83
    iget-object v4, v1, Lantlr/ExceptionHandler;->action:Lantlr/Token;

    .line 84
    .line 85
    invoke-virtual {v4}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    iget-object v1, v1, Lantlr/ExceptionHandler;->action:Lantlr/Token;

    .line 90
    .line 91
    invoke-virtual {v1}, Lantlr/Token;->getLine()I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    iget-object v5, p0, Lantlr/CSharpCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 96
    .line 97
    invoke-virtual {p0, v4, v1, v5, v3}, Lantlr/CSharpCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->printAction(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 105
    .line 106
    iget-boolean v1, v1, Lantlr/Grammar;->hasSyntacticPredicate:Z

    .line 107
    .line 108
    const-string v3, "}"

    .line 109
    .line 110
    if-eqz v1, :cond_2

    .line 111
    .line 112
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 113
    .line 114
    add-int/lit8 v1, v1, -0x1

    .line 115
    .line 116
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 117
    .line 118
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    const-string v1, "else"

    .line 122
    .line 123
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 130
    .line 131
    add-int/lit8 v1, v1, 0x1

    .line 132
    .line 133
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 134
    .line 135
    const-string v1, "throw;"

    .line 136
    .line 137
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 141
    .line 142
    add-int/lit8 v1, v1, -0x1

    .line 143
    .line 144
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 145
    .line 146
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    :cond_2
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 150
    .line 151
    add-int/lit8 v1, v1, -0x1

    .line 152
    .line 153
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 154
    .line 155
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    add-int/lit8 v0, v0, 0x1

    .line 159
    .line 160
    goto/16 :goto_0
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
    move-result-object p1

    .line 43
    invoke-virtual {v0, p1}, Lantlr/RuleBlock;->findExceptionSpec(Ljava/lang/String;)Lantlr/ExceptionSpec;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-eqz p1, :cond_3

    .line 48
    .line 49
    const-string p1, "try   // for error handling"

    .line 50
    .line 51
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string p1, "{"

    .line 55
    .line 56
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 60
    .line 61
    add-int/lit8 p1, p1, 0x1

    .line 62
    .line 63
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 64
    .line 65
    :cond_3
    return-void
.end method

.method private genLiteralsTest()V
    .locals 1

    .line 1
    const-string v0, "_ttype = testLiteralsTable(_ttype);"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private genLiteralsTestForPartialToken()V
    .locals 1

    .line 1
    const-string v0, "_ttype = testLiteralsTable(text.ToString(_begin, text.Length-_begin), _ttype);"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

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
    invoke-direct {p0, v1}, Lantlr/CSharpCodeGenerator;->mangleLiteral(Ljava/lang/String;)Ljava/lang/String;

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
    instance-of v1, v0, Lantlr/TreeWalkerGrammar;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const-string p1, "_t.Type"

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    instance-of v0, v0, Lantlr/LexerGrammar;

    .line 11
    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-ne p1, v0, :cond_1

    .line 16
    .line 17
    const-string p1, "cached_LA1"

    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_1
    const/4 v0, 0x2

    .line 21
    if-ne p1, v0, :cond_2

    .line 22
    .line 23
    const-string p1, "cached_LA2"

    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_2
    new-instance v0, Ljava/lang/StringBuffer;

    .line 27
    .line 28
    const-string v1, "LA("

    .line 29
    .line 30
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 34
    .line 35
    .line 36
    const-string p1, ")"

    .line 37
    .line 38
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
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
    invoke-direct {p0, p1, p2}, Lantlr/CSharpCodeGenerator;->mapTreeVariable(Lantlr/AlternativeElement;Ljava/lang/String;)V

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
    iget-object v0, p0, Lantlr/CSharpCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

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
    iget-object p2, p0, Lantlr/CSharpCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 49
    .line 50
    invoke-virtual {p2, p1}, Ljava/util/Hashtable;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    iget-object p2, p0, Lantlr/CSharpCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 54
    .line 55
    sget-object v0, Lantlr/CSharpCodeGenerator;->NONUNIQUE:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {p2, p1, v0}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    iget-object v0, p0, Lantlr/CSharpCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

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
    .locals 8

    .line 1
    instance-of v0, p1, Lantlr/ParserGrammar;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    instance-of v1, p1, Lantlr/LexerGrammar;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    instance-of v1, p1, Lantlr/TreeWalkerGrammar;

    .line 10
    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    :cond_0
    iget-object v1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 14
    .line 15
    iget-object v1, v1, Lantlr/Tool;->nameSpace:Lantlr/NameSpace;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    new-instance v2, Lantlr/CSharpNameSpace;

    .line 20
    .line 21
    invoke-virtual {v1}, Lantlr/NameSpace;->getName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-direct {v2, v1}, Lantlr/CSharpNameSpace;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    sput-object v2, Lantlr/CSharpCodeGenerator;->nameSpace:Lantlr/CSharpNameSpace;

    .line 29
    .line 30
    :cond_1
    const-string v1, "namespace"

    .line 31
    .line 32
    invoke-virtual {p1, v1}, Lantlr/Grammar;->hasOption(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    invoke-virtual {p1, v1}, Lantlr/Grammar;->getOption(Ljava/lang/String;)Lantlr/Token;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    new-instance v2, Lantlr/CSharpNameSpace;

    .line 45
    .line 46
    invoke-virtual {v1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-direct {v2, v1}, Lantlr/CSharpNameSpace;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    sput-object v2, Lantlr/CSharpCodeGenerator;->nameSpace:Lantlr/CSharpNameSpace;

    .line 54
    .line 55
    :cond_2
    const-string v1, "null"

    .line 56
    .line 57
    const/4 v2, 0x1

    .line 58
    const-string v3, "RecognitionException"

    .line 59
    .line 60
    const-string v4, "\""

    .line 61
    .line 62
    const-string v5, "AST"

    .line 63
    .line 64
    const-string v6, ""

    .line 65
    .line 66
    const-string v7, "ASTLabelType"

    .line 67
    .line 68
    if-eqz v0, :cond_4

    .line 69
    .line 70
    iput-object v5, p0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {p1, v7}, Lantlr/Grammar;->hasOption(Ljava/lang/String;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_3

    .line 77
    .line 78
    invoke-virtual {p1, v7}, Lantlr/Grammar;->getOption(Ljava/lang/String;)Lantlr/Token;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-eqz p1, :cond_3

    .line 83
    .line 84
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-static {p1, v4, v4}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    if-eqz p1, :cond_3

    .line 93
    .line 94
    iput-boolean v2, p0, Lantlr/CSharpCodeGenerator;->usingCustomAST:Z

    .line 95
    .line 96
    iput-object p1, p0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 97
    .line 98
    :cond_3
    const-string p1, "IToken "

    .line 99
    .line 100
    iput-object p1, p0, Lantlr/CSharpCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 101
    .line 102
    iput-object v1, p0, Lantlr/CSharpCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 103
    .line 104
    iput-object v6, p0, Lantlr/CSharpCodeGenerator;->commonExtraArgs:Ljava/lang/String;

    .line 105
    .line 106
    iput-object v6, p0, Lantlr/CSharpCodeGenerator;->commonExtraParams:Ljava/lang/String;

    .line 107
    .line 108
    iput-object v6, p0, Lantlr/CSharpCodeGenerator;->commonLocalVars:Ljava/lang/String;

    .line 109
    .line 110
    const-string p1, "LT(1)"

    .line 111
    .line 112
    iput-object p1, p0, Lantlr/CSharpCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 113
    .line 114
    iput-object v3, p0, Lantlr/CSharpCodeGenerator;->exceptionThrown:Ljava/lang/String;

    .line 115
    .line 116
    const-string p1, "throw new NoViableAltException(LT(1), getFilename());"

    .line 117
    .line 118
    iput-object p1, p0, Lantlr/CSharpCodeGenerator;->throwNoViable:Ljava/lang/String;

    .line 119
    .line 120
    goto/16 :goto_1

    .line 121
    .line 122
    :cond_4
    instance-of v0, p1, Lantlr/LexerGrammar;

    .line 123
    .line 124
    if-eqz v0, :cond_5

    .line 125
    .line 126
    const-string p1, "char "

    .line 127
    .line 128
    iput-object p1, p0, Lantlr/CSharpCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 129
    .line 130
    const-string p1, "\'\\0\'"

    .line 131
    .line 132
    iput-object p1, p0, Lantlr/CSharpCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 133
    .line 134
    iput-object v6, p0, Lantlr/CSharpCodeGenerator;->commonExtraArgs:Ljava/lang/String;

    .line 135
    .line 136
    const-string p1, "bool _createToken"

    .line 137
    .line 138
    iput-object p1, p0, Lantlr/CSharpCodeGenerator;->commonExtraParams:Ljava/lang/String;

    .line 139
    .line 140
    const-string p1, "int _ttype; IToken _token=null; int _begin=text.Length;"

    .line 141
    .line 142
    iput-object p1, p0, Lantlr/CSharpCodeGenerator;->commonLocalVars:Ljava/lang/String;

    .line 143
    .line 144
    const-string p1, "cached_LA1"

    .line 145
    .line 146
    iput-object p1, p0, Lantlr/CSharpCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 147
    .line 148
    iput-object v3, p0, Lantlr/CSharpCodeGenerator;->exceptionThrown:Ljava/lang/String;

    .line 149
    .line 150
    const-string p1, "throw new NoViableAltForCharException(cached_LA1, getFilename(), getLine(), getColumn());"

    .line 151
    .line 152
    iput-object p1, p0, Lantlr/CSharpCodeGenerator;->throwNoViable:Ljava/lang/String;

    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_5
    instance-of v0, p1, Lantlr/TreeWalkerGrammar;

    .line 156
    .line 157
    if-eqz v0, :cond_9

    .line 158
    .line 159
    iput-object v5, p0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 160
    .line 161
    iput-object v5, p0, Lantlr/CSharpCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 162
    .line 163
    invoke-virtual {p1, v7}, Lantlr/Grammar;->hasOption(Ljava/lang/String;)Z

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    if-eqz v0, :cond_6

    .line 168
    .line 169
    invoke-virtual {p1, v7}, Lantlr/Grammar;->getOption(Ljava/lang/String;)Lantlr/Token;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    if-eqz v0, :cond_6

    .line 174
    .line 175
    invoke-virtual {v0}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-static {v0, v4, v4}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    if-eqz v0, :cond_6

    .line 184
    .line 185
    iput-boolean v2, p0, Lantlr/CSharpCodeGenerator;->usingCustomAST:Z

    .line 186
    .line 187
    iput-object v0, p0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 188
    .line 189
    iput-object v0, p0, Lantlr/CSharpCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 190
    .line 191
    :cond_6
    invoke-virtual {p1, v7}, Lantlr/Grammar;->hasOption(Ljava/lang/String;)Z

    .line 192
    .line 193
    .line 194
    move-result v0

    .line 195
    if-nez v0, :cond_7

    .line 196
    .line 197
    new-instance v0, Lantlr/Token;

    .line 198
    .line 199
    const/4 v2, 0x6

    .line 200
    invoke-direct {v0, v2, v5}, Lantlr/Token;-><init>(ILjava/lang/String;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p1, v7, v0}, Lantlr/Grammar;->setOption(Ljava/lang/String;Lantlr/Token;)Z

    .line 204
    .line 205
    .line 206
    :cond_7
    iput-object v1, p0, Lantlr/CSharpCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 207
    .line 208
    const-string p1, "_t"

    .line 209
    .line 210
    iput-object p1, p0, Lantlr/CSharpCodeGenerator;->commonExtraArgs:Ljava/lang/String;

    .line 211
    .line 212
    const-string v0, "AST _t"

    .line 213
    .line 214
    iput-object v0, p0, Lantlr/CSharpCodeGenerator;->commonExtraParams:Ljava/lang/String;

    .line 215
    .line 216
    iput-object v6, p0, Lantlr/CSharpCodeGenerator;->commonLocalVars:Ljava/lang/String;

    .line 217
    .line 218
    iget-boolean v0, p0, Lantlr/CSharpCodeGenerator;->usingCustomAST:Z

    .line 219
    .line 220
    if-eqz v0, :cond_8

    .line 221
    .line 222
    new-instance p1, Ljava/lang/StringBuffer;

    .line 223
    .line 224
    const-string v0, "(_t==ASTNULL) ? null : ("

    .line 225
    .line 226
    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    iget-object v0, p0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 230
    .line 231
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 232
    .line 233
    .line 234
    const-string v0, ")_t"

    .line 235
    .line 236
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 237
    .line 238
    .line 239
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    iput-object p1, p0, Lantlr/CSharpCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 244
    .line 245
    goto :goto_0

    .line 246
    :cond_8
    iput-object p1, p0, Lantlr/CSharpCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 247
    .line 248
    :goto_0
    iput-object v3, p0, Lantlr/CSharpCodeGenerator;->exceptionThrown:Ljava/lang/String;

    .line 249
    .line 250
    const-string p1, "throw new NoViableAltException(_t);"

    .line 251
    .line 252
    iput-object p1, p0, Lantlr/CSharpCodeGenerator;->throwNoViable:Ljava/lang/String;

    .line 253
    .line 254
    goto :goto_1

    .line 255
    :cond_9
    iget-object p1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 256
    .line 257
    const-string v0, "Unknown grammar type"

    .line 258
    .line 259
    invoke-virtual {p1, v0}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    :goto_1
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
.method public addSemPred(Ljava/lang/String;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/CSharpCodeGenerator;->semPreds:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/collections/impl/Vector;->appendElement(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lantlr/CSharpCodeGenerator;->semPreds:Lantlr/collections/impl/Vector;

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
    invoke-virtual {p0, v1}, Lantlr/CSharpCodeGenerator;->genTokenTypes(Lantlr/TokenManager;)V

    .line 8
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->genTokenInterchange(Lantlr/TokenManager;)V

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_3

    .line 9
    :cond_1
    :goto_2
    invoke-virtual {p0}, Lantlr/CSharpCodeGenerator;->exitIfError()V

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
    invoke-direct {p0, v1}, Lantlr/CSharpCodeGenerator;->setupGrammarParameters(Lantlr/Grammar;)V

    .line 15
    invoke-virtual {v1}, Lantlr/Grammar;->generate()V

    .line 16
    invoke-virtual {p0}, Lantlr/CSharpCodeGenerator;->exitIfError()V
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
    .locals 4

    .line 18
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "genAction("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 19
    :cond_0
    iget-boolean v0, p1, Lantlr/ActionElement;->isSemPred:Z

    if-eqz v0, :cond_1

    .line 20
    iget-object v0, p1, Lantlr/ActionElement;->actionText:Ljava/lang/String;

    iget p1, p1, Lantlr/GrammarElement;->line:I

    invoke-virtual {p0, v0, p1}, Lantlr/CSharpCodeGenerator;->genSemPred(Ljava/lang/String;I)V

    goto/16 :goto_0

    .line 21
    :cond_1
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v0, v0, Lantlr/Grammar;->hasSyntacticPredicate:Z

    if-eqz v0, :cond_2

    .line 22
    const-string v0, "if (0==inputState.guessing)"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 23
    const-string v0, "{"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 24
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 25
    :cond_2
    new-instance v0, Lantlr/ActionTransInfo;

    invoke-direct {v0}, Lantlr/ActionTransInfo;-><init>()V

    .line 26
    iget-object v1, p1, Lantlr/ActionElement;->actionText:Ljava/lang/String;

    .line 27
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result p1

    .line 28
    iget-object v2, p0, Lantlr/CSharpCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 29
    invoke-virtual {p0, v1, p1, v2, v0}, Lantlr/CSharpCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    move-result-object p1

    .line 30
    iget-object v1, v0, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    if-eqz v1, :cond_3

    .line 31
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = ("

    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ")currentAST.root;"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 32
    :cond_3
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->printAction(Ljava/lang/String;)V

    .line 33
    iget-boolean p1, v0, Lantlr/ActionTransInfo;->assignToRoot:Z

    if-eqz p1, :cond_4

    .line 34
    new-instance p1, Ljava/lang/StringBuffer;

    const-string v1, "currentAST.root = "

    invoke-direct {p1, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v1, v0, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ";"

    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 35
    new-instance p1, Ljava/lang/StringBuffer;

    const-string v2, "if ( (null != "

    invoke-direct {p1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, v0, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, ") && (null != "

    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v2, v0, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, ".getFirstChild()) )"

    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 36
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 37
    new-instance p1, Ljava/lang/StringBuffer;

    const-string v2, "currentAST.child = "

    invoke-direct {p1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v3, v0, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    invoke-virtual {p1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, ".getFirstChild();"

    invoke-virtual {p1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 38
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 39
    const-string p1, "else"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 40
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 41
    new-instance p1, Ljava/lang/StringBuffer;

    invoke-direct {p1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v0, v0, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 42
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 43
    const-string p1, "currentAST.advanceChildToEnd();"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 44
    :cond_4
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->hasSyntacticPredicate:Z

    if-eqz p1, :cond_5

    .line 45
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 46
    const-string p1, "}"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    :cond_5
    :goto_0
    return-void
.end method

.method public gen(Lantlr/AlternativeBlock;)V
    .locals 3

    .line 47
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

    .line 48
    :cond_0
    const-string v0, "{"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 49
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 50
    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->genBlockPreamble(Lantlr/AlternativeBlock;)V

    .line 51
    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->genBlockInitAction(Lantlr/AlternativeBlock;)V

    .line 52
    iget-object v0, p0, Lantlr/CSharpCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 53
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_1

    .line 54
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lantlr/CSharpCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 55
    :cond_1
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    invoke-interface {v2, p1}, Lantlr/LLkGrammarAnalyzer;->deterministic(Lantlr/AlternativeBlock;)Z

    .line 56
    invoke-virtual {p0, p1, v1}, Lantlr/CSharpCodeGenerator;->genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/CSharpBlockFinishingInfo;

    move-result-object p1

    .line 57
    iget-object v2, p0, Lantlr/CSharpCodeGenerator;->throwNoViable:Ljava/lang/String;

    invoke-direct {p0, p1, v2}, Lantlr/CSharpCodeGenerator;->genBlockFinish(Lantlr/CSharpBlockFinishingInfo;Ljava/lang/String;)V

    .line 58
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 59
    const-string p1, "}"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 60
    iput-object v0, p0, Lantlr/CSharpCodeGenerator;->currentASTResult:Ljava/lang/String;

    return-void
.end method

.method public gen(Lantlr/BlockEndElement;)V
    .locals 3

    .line 61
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

    .line 62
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

    .line 63
    :cond_0
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 64
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/CSharpCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ";"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 65
    :cond_1
    iget-boolean v0, p0, Lantlr/CSharpCodeGenerator;->saveText:Z

    if-eqz v0, :cond_2

    .line 66
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_2

    goto :goto_0

    :cond_2
    const/4 v2, 0x0

    :goto_0
    iput-boolean v2, p0, Lantlr/CSharpCodeGenerator;->saveText:Z

    .line 67
    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->genMatch(Lantlr/GrammarAtom;)V

    .line 68
    iput-boolean v0, p0, Lantlr/CSharpCodeGenerator;->saveText:Z

    return-void
.end method

.method public gen(Lantlr/CharRangeElement;)V
    .locals 3

    .line 69
    invoke-virtual {p1}, Lantlr/CharRangeElement;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    iget v0, p0, Lantlr/CSharpCodeGenerator;->syntacticPredLevel:I

    if-nez v0, :cond_0

    .line 70
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/CharRangeElement;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/CSharpCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ";"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 71
    :cond_0
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/LexerGrammar;

    if-eqz v0, :cond_2

    .line 72
    iget-boolean v0, p0, Lantlr/CSharpCodeGenerator;->saveText:Z

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v0

    const/4 v1, 0x3

    if-ne v0, v1, :cond_2

    :cond_1
    const/4 v0, 0x1

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_3

    .line 73
    const-string v1, "_saveIndex = text.Length;"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 74
    :cond_3
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "matchRange("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p1, Lantlr/CharRangeElement;->beginText:Ljava/lang/String;

    invoke-static {v2}, Lantlr/CSharpCodeGenerator;->OctalToUnicode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, ","

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object p1, p1, Lantlr/CharRangeElement;->endText:Ljava/lang/String;

    invoke-static {p1}, Lantlr/CSharpCodeGenerator;->OctalToUnicode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string p1, ");"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    if-eqz v0, :cond_4

    .line 75
    const-string p1, "text.Length = _saveIndex;"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    :cond_4
    return-void
.end method

.method public gen(Lantlr/LexerGrammar;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 76
    iget-boolean v0, p1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v0, :cond_0

    .line 77
    new-instance v0, Lantlr/collections/impl/Vector;

    invoke-direct {v0}, Lantlr/collections/impl/Vector;-><init>()V

    iput-object v0, p0, Lantlr/CSharpCodeGenerator;->semPreds:Lantlr/collections/impl/Vector;

    .line 78
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->setGrammar(Lantlr/Grammar;)V

    .line 79
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/LexerGrammar;

    if-nez v0, :cond_1

    .line 80
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const-string v1, "Internal error generating lexer"

    invoke-virtual {v0, v1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 81
    :cond_1
    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->genBody(Lantlr/LexerGrammar;)V

    return-void
.end method

.method public gen(Lantlr/OneOrMoreBlock;)V
    .locals 9

    .line 82
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "gen+("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 83
    :cond_0
    const-string v0, "{ // ( ... )+"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 84
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 85
    iget v0, p0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    add-int/2addr v0, v1

    iput v0, p0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 86
    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->genBlockPreamble(Lantlr/AlternativeBlock;)V

    .line 87
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 88
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v2, "_cnt_"

    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    .line 89
    :cond_1
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v2, "_cnt"

    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget v2, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    .line 90
    :goto_0
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v3, "int "

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, "=0;"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 91
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_2

    .line 92
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v2

    goto :goto_1

    .line 93
    :cond_2
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v3, "_loop"

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget v3, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    .line 94
    :goto_1
    const-string v3, "for (;;)"

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 95
    const-string v3, "{"

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 96
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v3, v1

    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 97
    iget v3, p0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    add-int/2addr v3, v1

    iput v3, p0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 98
    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->genBlockInitAction(Lantlr/AlternativeBlock;)V

    .line 99
    iget-object v3, p0, Lantlr/CSharpCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 100
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_3

    .line 101
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, Lantlr/CSharpCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 102
    :cond_3
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v4, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    invoke-interface {v4, p1}, Lantlr/LLkGrammarAnalyzer;->deterministic(Lantlr/OneOrMoreBlock;)Z

    .line 103
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget v4, v4, Lantlr/Grammar;->maxk:I

    .line 104
    iget-boolean v5, p1, Lantlr/AlternativeBlock;->greedy:Z

    const/4 v6, 0x0

    if-nez v5, :cond_4

    .line 105
    iget v5, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    if-gt v5, v4, :cond_4

    .line 106
    iget-object v7, p1, Lantlr/BlockWithImpliedExitPath;->exitCache:[Lantlr/Lookahead;

    aget-object v5, v7, v5

    invoke-virtual {v5}, Lantlr/Lookahead;->containsEpsilon()Z

    move-result v5

    if-eqz v5, :cond_4

    .line 107
    iget v4, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    :goto_2
    const/4 v5, 0x1

    goto :goto_3

    .line 108
    :cond_4
    iget-boolean v5, p1, Lantlr/AlternativeBlock;->greedy:Z

    if-nez v5, :cond_5

    .line 109
    iget v5, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    const v7, 0x7fffffff

    if-ne v5, v7, :cond_5

    goto :goto_2

    :cond_5
    const/4 v5, 0x0

    :goto_3
    if-eqz v5, :cond_7

    .line 110
    iget-boolean v5, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-eqz v5, :cond_6

    .line 111
    sget-object v5, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v7, Ljava/lang/StringBuffer;

    const-string v8, "nongreedy (...)+ loop; exit depth is "

    invoke-direct {v7, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 112
    iget v8, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v7

    .line 113
    invoke-virtual {v5, v7}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 114
    :cond_6
    iget-object v5, p1, Lantlr/BlockWithImpliedExitPath;->exitCache:[Lantlr/Lookahead;

    invoke-virtual {p0, v5, v4}, Lantlr/CSharpCodeGenerator;->getLookaheadTestExpression([Lantlr/Lookahead;I)Ljava/lang/String;

    move-result-object v4

    .line 115
    const-string v5, "// nongreedy exit test"

    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 116
    new-instance v5, Ljava/lang/StringBuffer;

    const-string v7, "if (("

    invoke-direct {v5, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v7, " >= 1) && "

    invoke-virtual {v5, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, ") goto "

    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, "_breakloop;"

    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 117
    :cond_7
    invoke-virtual {p0, p1, v6}, Lantlr/CSharpCodeGenerator;->genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/CSharpBlockFinishingInfo;

    move-result-object p1

    .line 118
    new-instance v4, Ljava/lang/StringBuffer;

    const-string v5, "if ("

    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, " >= 1) { goto "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, "_breakloop; } else { "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v5, p0, Lantlr/CSharpCodeGenerator;->throwNoViable:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, "; }"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    .line 119
    invoke-direct {p0, p1, v4}, Lantlr/CSharpCodeGenerator;->genBlockFinish(Lantlr/CSharpBlockFinishingInfo;Ljava/lang/String;)V

    .line 120
    new-instance p1, Ljava/lang/StringBuffer;

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v0, "++;"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 121
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 122
    iget p1, p0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    add-int/lit8 v0, p1, -0x1

    iput v0, p0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    iget v0, p0, Lantlr/CSharpCodeGenerator;->saveIndexCreateLevel:I

    if-ne p1, v0, :cond_8

    .line 123
    iput v6, p0, Lantlr/CSharpCodeGenerator;->saveIndexCreateLevel:I

    .line 124
    :cond_8
    const-string p1, "}"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 125
    new-instance p1, Ljava/lang/StringBuffer;

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v0, "_breakloop:"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 126
    const-string p1, ";"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 127
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 128
    iget p1, p0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    add-int/lit8 v0, p1, -0x1

    iput v0, p0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    iget v0, p0, Lantlr/CSharpCodeGenerator;->saveIndexCreateLevel:I

    if-ne p1, v0, :cond_9

    .line 129
    iput v6, p0, Lantlr/CSharpCodeGenerator;->saveIndexCreateLevel:I

    .line 130
    :cond_9
    const-string p1, "}    // ( ... )+"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 131
    iput-object v3, p0, Lantlr/CSharpCodeGenerator;->currentASTResult:Ljava/lang/String;

    return-void
.end method

.method public gen(Lantlr/ParserGrammar;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 132
    iget-boolean v0, p1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v0, :cond_0

    .line 133
    new-instance v0, Lantlr/collections/impl/Vector;

    invoke-direct {v0}, Lantlr/collections/impl/Vector;-><init>()V

    iput-object v0, p0, Lantlr/CSharpCodeGenerator;->semPreds:Lantlr/collections/impl/Vector;

    .line 134
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->setGrammar(Lantlr/Grammar;)V

    .line 135
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/ParserGrammar;

    if-nez v0, :cond_1

    .line 136
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const-string v1, "Internal error generating parser"

    invoke-virtual {v0, v1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 137
    :cond_1
    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->genBody(Lantlr/ParserGrammar;)V

    return-void
.end method

.method public gen(Lantlr/RuleRefElement;)V
    .locals 6

    .line 138
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "genRR("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 139
    :cond_0
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v1, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lantlr/Grammar;->getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;

    move-result-object v0

    check-cast v0, Lantlr/RuleSymbol;

    .line 140
    const-string v1, "Rule \'"

    if-eqz v0, :cond_15

    invoke-virtual {v0}, Lantlr/RuleSymbol;->isDefined()Z

    move-result v2

    if-nez v2, :cond_1

    goto/16 :goto_3

    .line 141
    :cond_1
    invoke-direct {p0, p1}, Lantlr/CSharpCodeGenerator;->genErrorTryForElement(Lantlr/AlternativeElement;)V

    .line 142
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v2, v2, Lantlr/TreeWalkerGrammar;

    if-eqz v2, :cond_2

    .line 143
    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_2

    .line 144
    iget v2, p0, Lantlr/CSharpCodeGenerator;->syntacticPredLevel:I

    if-nez v2, :cond_2

    .line 145
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v3, " = _t==ASTNULL ? null : "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v3, p0, Lantlr/CSharpCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, ";"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 146
    :cond_2
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v2, v2, Lantlr/LexerGrammar;

    const/4 v3, 0x3

    if-eqz v2, :cond_4

    iget-boolean v2, p0, Lantlr/CSharpCodeGenerator;->saveText:Z

    if-eqz v2, :cond_3

    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v2

    if-ne v2, v3, :cond_4

    .line 147
    :cond_3
    invoke-direct {p0}, Lantlr/CSharpCodeGenerator;->declareSaveIndexVariableIfNeeded()V

    .line 148
    const-string v2, "_saveIndex = text.Length;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 149
    :cond_4
    invoke-virtual {p0}, Lantlr/CodeGenerator;->printTabs()V

    .line 150
    iget-object v2, p1, Lantlr/RuleRefElement;->idAssign:Ljava/lang/String;

    if-eqz v2, :cond_6

    .line 151
    iget-object v0, v0, Lantlr/RuleSymbol;->block:Lantlr/RuleBlock;

    iget-object v0, v0, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    if-nez v0, :cond_5

    .line 152
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    new-instance v2, Ljava/lang/StringBuffer;

    invoke-direct {v2, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v1, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, "\' has no return type"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v2}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v4

    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    move-result v5

    invoke-virtual {v0, v1, v2, v4, v5}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 153
    :cond_5
    new-instance v0, Ljava/lang/StringBuffer;

    iget-object v1, p1, Lantlr/RuleRefElement;->idAssign:Ljava/lang/String;

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, "="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    goto :goto_0

    .line 154
    :cond_6
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v2, v2, Lantlr/LexerGrammar;

    if-nez v2, :cond_7

    iget v2, p0, Lantlr/CSharpCodeGenerator;->syntacticPredLevel:I

    if-nez v2, :cond_7

    iget-object v0, v0, Lantlr/RuleSymbol;->block:Lantlr/RuleBlock;

    iget-object v0, v0, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    if-eqz v0, :cond_7

    .line 155
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    new-instance v2, Ljava/lang/StringBuffer;

    invoke-direct {v2, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v1, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, "\' returns a value"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v2}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v4

    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    move-result v5

    invoke-virtual {v0, v1, v2, v4, v5}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 156
    :cond_7
    :goto_0
    invoke-direct {p0, p1}, Lantlr/CSharpCodeGenerator;->GenRuleInvocation(Lantlr/RuleRefElement;)V

    .line 157
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/LexerGrammar;

    if-eqz v0, :cond_9

    iget-boolean v0, p0, Lantlr/CSharpCodeGenerator;->saveText:Z

    if-eqz v0, :cond_8

    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v0

    if-ne v0, v3, :cond_9

    .line 158
    :cond_8
    invoke-direct {p0}, Lantlr/CSharpCodeGenerator;->declareSaveIndexVariableIfNeeded()V

    .line 159
    const-string v0, "text.Length = _saveIndex;"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 160
    :cond_9
    iget v0, p0, Lantlr/CSharpCodeGenerator;->syntacticPredLevel:I

    if-nez v0, :cond_14

    .line 161
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v1, v0, Lantlr/Grammar;->hasSyntacticPredicate:Z

    const/4 v2, 0x1

    if-eqz v1, :cond_c

    .line 162
    iget-boolean v0, v0, Lantlr/Grammar;->buildAST:Z

    if-eqz v0, :cond_a

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_b

    .line 163
    :cond_a
    iget-boolean v0, p0, Lantlr/CSharpCodeGenerator;->genAST:Z

    if-eqz v0, :cond_c

    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v0

    if-ne v0, v2, :cond_c

    :cond_b
    const/4 v0, 0x1

    goto :goto_1

    :cond_c
    const/4 v0, 0x0

    :goto_1
    if-eqz v0, :cond_d

    .line 164
    const-string v1, "if (0 == inputState.guessing)"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 165
    const-string v1, "{"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 166
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v1, v2

    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 167
    :cond_d
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v1, v1, Lantlr/Grammar;->buildAST:Z

    if-eqz v1, :cond_e

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_e

    .line 168
    new-instance v1, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v3, "_AST = ("

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v3, p0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, ")returnAST;"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 169
    :cond_e
    iget-boolean v1, p0, Lantlr/CSharpCodeGenerator;->genAST:Z

    if-eqz v1, :cond_12

    .line 170
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v1

    if-eq v1, v2, :cond_10

    const/4 v3, 0x2

    if-eq v1, v3, :cond_f

    goto :goto_2

    .line 171
    :cond_f
    iget-object v1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const-string v3, "Internal: encountered ^ after rule reference"

    invoke-virtual {v1, v3}, Lantlr/Tool;->error(Ljava/lang/String;)V

    goto :goto_2

    .line 172
    :cond_10
    iget-boolean v1, p0, Lantlr/CSharpCodeGenerator;->usingCustomAST:Z

    if-eqz v1, :cond_11

    .line 173
    const-string v1, "astFactory.addASTChild(ref currentAST, (AST)returnAST);"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_2

    .line 174
    :cond_11
    const-string v1, "astFactory.addASTChild(ref currentAST, returnAST);"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 175
    :cond_12
    :goto_2
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v1, v1, Lantlr/LexerGrammar;

    if-eqz v1, :cond_13

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_13

    .line 176
    new-instance v1, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v3, " = returnToken_;"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    :cond_13
    if-eqz v0, :cond_14

    .line 177
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v0, v2

    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 178
    const-string v0, "}"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 179
    :cond_14
    invoke-direct {p0, p1}, Lantlr/CSharpCodeGenerator;->genErrorCatchForElement(Lantlr/AlternativeElement;)V

    return-void

    .line 180
    :cond_15
    :goto_3
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    new-instance v2, Ljava/lang/StringBuffer;

    invoke-direct {v2, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v1, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, "\' is not defined"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v2}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v3

    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    move-result p1

    invoke-virtual {v0, v1, v2, v3, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    return-void
.end method

.method public gen(Lantlr/StringLiteralElement;)V
    .locals 3

    .line 181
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

    .line 182
    :cond_0
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    iget v0, p0, Lantlr/CSharpCodeGenerator;->syntacticPredLevel:I

    if-nez v0, :cond_1

    .line 183
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/CSharpCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ";"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 184
    :cond_1
    invoke-direct {p0, p1}, Lantlr/CSharpCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 185
    iget-boolean v0, p0, Lantlr/CSharpCodeGenerator;->saveText:Z

    if-eqz v0, :cond_2

    .line 186
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_2

    goto :goto_0

    :cond_2
    const/4 v2, 0x0

    :goto_0
    iput-boolean v2, p0, Lantlr/CSharpCodeGenerator;->saveText:Z

    .line 187
    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->genMatch(Lantlr/GrammarAtom;)V

    .line 188
    iput-boolean v0, p0, Lantlr/CSharpCodeGenerator;->saveText:Z

    .line 189
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of p1, p1, Lantlr/TreeWalkerGrammar;

    if-eqz p1, :cond_3

    .line 190
    const-string p1, "_t = _t.getNextSibling();"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    :cond_3
    return-void
.end method

.method public gen(Lantlr/TokenRangeElement;)V
    .locals 2

    .line 191
    invoke-direct {p0, p1}, Lantlr/CSharpCodeGenerator;->genErrorTryForElement(Lantlr/AlternativeElement;)V

    .line 192
    invoke-virtual {p1}, Lantlr/TokenRangeElement;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    iget v0, p0, Lantlr/CSharpCodeGenerator;->syntacticPredLevel:I

    if-nez v0, :cond_0

    .line 193
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/TokenRangeElement;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/CSharpCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ";"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 194
    :cond_0
    invoke-direct {p0, p1}, Lantlr/CSharpCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 195
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "matchRange("

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v1, p1, Lantlr/TokenRangeElement;->beginText:Ljava/lang/String;

    invoke-static {v1}, Lantlr/CSharpCodeGenerator;->OctalToUnicode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ","

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p1, Lantlr/TokenRangeElement;->endText:Ljava/lang/String;

    invoke-static {v1}, Lantlr/CSharpCodeGenerator;->OctalToUnicode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ");"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 196
    invoke-direct {p0, p1}, Lantlr/CSharpCodeGenerator;->genErrorCatchForElement(Lantlr/AlternativeElement;)V

    return-void
.end method

.method public gen(Lantlr/TokenRefElement;)V
    .locals 3

    .line 197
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

    .line 198
    :cond_0
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/LexerGrammar;

    if-eqz v0, :cond_1

    .line 199
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const-string v1, "Token reference found in lexer"

    invoke-virtual {v0, v1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 200
    :cond_1
    invoke-direct {p0, p1}, Lantlr/CSharpCodeGenerator;->genErrorTryForElement(Lantlr/AlternativeElement;)V

    .line 201
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    iget v0, p0, Lantlr/CSharpCodeGenerator;->syntacticPredLevel:I

    if-nez v0, :cond_2

    .line 202
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/CSharpCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ";"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 203
    :cond_2
    invoke-direct {p0, p1}, Lantlr/CSharpCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 204
    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->genMatch(Lantlr/GrammarAtom;)V

    .line 205
    invoke-direct {p0, p1}, Lantlr/CSharpCodeGenerator;->genErrorCatchForElement(Lantlr/AlternativeElement;)V

    .line 206
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of p1, p1, Lantlr/TreeWalkerGrammar;

    if-eqz p1, :cond_3

    .line 207
    const-string p1, "_t = _t.getNextSibling();"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    :cond_3
    return-void
.end method

.method public gen(Lantlr/TreeElement;)V
    .locals 6

    .line 208
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "AST __t"

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget v1, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v1, " = _t;"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 209
    iget-object v0, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v0}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 210
    new-instance v0, Ljava/lang/StringBuffer;

    iget-object v1, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = (ASTNULL == _t) ? null : ("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ")_t;"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 211
    :cond_0
    iget-object v0, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v0}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v0

    const/4 v1, 0x3

    const/4 v2, 0x1

    if-ne v0, v1, :cond_1

    .line 212
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 213
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v3

    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    move-result v4

    .line 214
    const-string v5, "Suffixing a root node with \'!\' is not implemented"

    invoke-virtual {v0, v5, v1, v3, v4}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 215
    iget-object v0, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v0, v2}, Lantlr/AlternativeElement;->setAutoGenType(I)V

    .line 216
    :cond_1
    iget-object v0, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v0}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_2

    .line 217
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 218
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v3

    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    move-result v4

    .line 219
    const-string v5, "Suffixing a root node with \'^\' is redundant; already a root"

    invoke-virtual {v0, v5, v1, v3, v4}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 220
    iget-object v0, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v0, v2}, Lantlr/AlternativeElement;->setAutoGenType(I)V

    .line 221
    :cond_2
    iget-object v0, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-direct {p0, v0}, Lantlr/CSharpCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 222
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v0, v0, Lantlr/Grammar;->buildAST:Z

    if-eqz v0, :cond_3

    .line 223
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "ASTPair __currentAST"

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget v1, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v1, " = currentAST.copy();"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 224
    const-string v0, "currentAST.root = currentAST.child;"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 225
    const-string v0, "currentAST.child = null;"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 226
    :cond_3
    iget-object v0, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    instance-of v1, v0, Lantlr/WildcardElement;

    if-eqz v1, :cond_4

    .line 227
    const-string v0, "if (null == _t) throw new MismatchedTokenException();"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_0

    .line 228
    :cond_4
    invoke-virtual {p0, v0}, Lantlr/CSharpCodeGenerator;->genMatch(Lantlr/GrammarAtom;)V

    .line 229
    :goto_0
    const-string v0, "_t = _t.getFirstChild();"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 230
    :goto_1
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getAlternatives()Lantlr/collections/impl/Vector;

    move-result-object v1

    invoke-virtual {v1}, Lantlr/collections/impl/Vector;->size()I

    move-result v1

    if-lt v0, v1, :cond_6

    .line 231
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v0, v0, Lantlr/Grammar;->buildAST:Z

    const-string v1, ";"

    if-eqz v0, :cond_5

    .line 232
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v2, "currentAST = __currentAST"

    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget v2, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 233
    :cond_5
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v2, "_t = __t"

    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget p1, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 234
    const-string p1, "_t = _t.getNextSibling();"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    return-void

    .line 235
    :cond_6
    invoke-virtual {p1, v0}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    move-result-object v1

    .line 236
    iget-object v1, v1, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    :goto_2
    if-nez v1, :cond_7

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    .line 237
    :cond_7
    invoke-virtual {v1}, Lantlr/GrammarElement;->generate()V

    .line 238
    iget-object v1, v1, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    goto :goto_2
.end method

.method public gen(Lantlr/TreeWalkerGrammar;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 239
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->setGrammar(Lantlr/Grammar;)V

    .line 240
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/TreeWalkerGrammar;

    if-nez v0, :cond_0

    .line 241
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const-string v1, "Internal error generating tree-walker"

    invoke-virtual {v0, v1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 242
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->genBody(Lantlr/TreeWalkerGrammar;)V

    return-void
.end method

.method public gen(Lantlr/WildcardElement;)V
    .locals 2

    .line 243
    invoke-virtual {p1}, Lantlr/WildcardElement;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    iget v0, p0, Lantlr/CSharpCodeGenerator;->syntacticPredLevel:I

    if-nez v0, :cond_0

    .line 244
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/WildcardElement;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/CSharpCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ";"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 245
    :cond_0
    invoke-direct {p0, p1}, Lantlr/CSharpCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 246
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v1, v0, Lantlr/TreeWalkerGrammar;

    if-eqz v1, :cond_1

    .line 247
    const-string p1, "if (null == _t) throw new MismatchedTokenException();"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_0

    .line 248
    :cond_1
    instance-of v1, v0, Lantlr/LexerGrammar;

    if-eqz v1, :cond_5

    .line 249
    instance-of v0, v0, Lantlr/LexerGrammar;

    const/4 v1, 0x3

    if-eqz v0, :cond_3

    .line 250
    iget-boolean v0, p0, Lantlr/CSharpCodeGenerator;->saveText:Z

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v0

    if-ne v0, v1, :cond_3

    .line 251
    :cond_2
    invoke-direct {p0}, Lantlr/CSharpCodeGenerator;->declareSaveIndexVariableIfNeeded()V

    .line 252
    const-string v0, "_saveIndex = text.Length;"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 253
    :cond_3
    const-string v0, "matchNot(EOF/*_CHAR*/);"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 254
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/LexerGrammar;

    if-eqz v0, :cond_6

    .line 255
    iget-boolean v0, p0, Lantlr/CSharpCodeGenerator;->saveText:Z

    if-eqz v0, :cond_4

    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result p1

    if-ne p1, v1, :cond_6

    .line 256
    :cond_4
    invoke-direct {p0}, Lantlr/CSharpCodeGenerator;->declareSaveIndexVariableIfNeeded()V

    .line 257
    const-string p1, "text.Length = _saveIndex;"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_0

    .line 258
    :cond_5
    new-instance p1, Ljava/lang/StringBuffer;

    const-string v0, "matchNot("

    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const/4 v0, 0x1

    invoke-direct {p0, v0}, Lantlr/CSharpCodeGenerator;->getValueString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v0, ");"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 259
    :cond_6
    :goto_0
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of p1, p1, Lantlr/TreeWalkerGrammar;

    if-eqz p1, :cond_7

    .line 260
    const-string p1, "_t = _t.getNextSibling();"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    :cond_7
    return-void
.end method

.method public gen(Lantlr/ZeroOrMoreBlock;)V
    .locals 9

    .line 261
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "gen*("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 262
    :cond_0
    const-string v0, "{    // ( ... )*"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 263
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 264
    iget v0, p0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    add-int/2addr v0, v1

    iput v0, p0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 265
    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->genBlockPreamble(Lantlr/AlternativeBlock;)V

    .line 266
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 267
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    .line 268
    :cond_1
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v2, "_loop"

    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget v2, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    .line 269
    :goto_0
    const-string v2, "for (;;)"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 270
    const-string v2, "{"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 271
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v2, v1

    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 272
    iget v2, p0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    add-int/2addr v2, v1

    iput v2, p0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 273
    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->genBlockInitAction(Lantlr/AlternativeBlock;)V

    .line 274
    iget-object v2, p0, Lantlr/CSharpCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 275
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_2

    .line 276
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lantlr/CSharpCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 277
    :cond_2
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    invoke-interface {v3, p1}, Lantlr/LLkGrammarAnalyzer;->deterministic(Lantlr/ZeroOrMoreBlock;)Z

    .line 278
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget v3, v3, Lantlr/Grammar;->maxk:I

    .line 279
    iget-boolean v4, p1, Lantlr/AlternativeBlock;->greedy:Z

    const/4 v5, 0x0

    if-nez v4, :cond_3

    .line 280
    iget v4, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    if-gt v4, v3, :cond_3

    .line 281
    iget-object v6, p1, Lantlr/BlockWithImpliedExitPath;->exitCache:[Lantlr/Lookahead;

    aget-object v4, v6, v4

    invoke-virtual {v4}, Lantlr/Lookahead;->containsEpsilon()Z

    move-result v4

    if-eqz v4, :cond_3

    .line 282
    iget v3, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    :goto_1
    const/4 v4, 0x1

    goto :goto_2

    .line 283
    :cond_3
    iget-boolean v4, p1, Lantlr/AlternativeBlock;->greedy:Z

    if-nez v4, :cond_4

    .line 284
    iget v4, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    const v6, 0x7fffffff

    if-ne v4, v6, :cond_4

    goto :goto_1

    :cond_4
    const/4 v4, 0x0

    .line 285
    :goto_2
    const-string v6, "_breakloop;"

    if-eqz v4, :cond_6

    .line 286
    iget-boolean v4, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-eqz v4, :cond_5

    .line 287
    sget-object v4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v7, Ljava/lang/StringBuffer;

    const-string v8, "nongreedy (...)* loop; exit depth is "

    invoke-direct {v7, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 288
    iget v8, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v7

    .line 289
    invoke-virtual {v4, v7}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 290
    :cond_5
    iget-object v4, p1, Lantlr/BlockWithImpliedExitPath;->exitCache:[Lantlr/Lookahead;

    invoke-virtual {p0, v4, v3}, Lantlr/CSharpCodeGenerator;->getLookaheadTestExpression([Lantlr/Lookahead;I)Ljava/lang/String;

    move-result-object v3

    .line 291
    const-string v4, "// nongreedy exit test"

    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 292
    new-instance v4, Ljava/lang/StringBuffer;

    const-string v7, "if ("

    invoke-direct {v4, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, ") goto "

    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 293
    :cond_6
    invoke-virtual {p0, p1, v5}, Lantlr/CSharpCodeGenerator;->genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/CSharpBlockFinishingInfo;

    move-result-object p1

    .line 294
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, "goto "

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {p0, p1, v3}, Lantlr/CSharpCodeGenerator;->genBlockFinish(Lantlr/CSharpBlockFinishingInfo;Ljava/lang/String;)V

    .line 295
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 296
    iget p1, p0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    add-int/lit8 v3, p1, -0x1

    iput v3, p0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    iget v3, p0, Lantlr/CSharpCodeGenerator;->saveIndexCreateLevel:I

    if-ne p1, v3, :cond_7

    .line 297
    iput v5, p0, Lantlr/CSharpCodeGenerator;->saveIndexCreateLevel:I

    .line 298
    :cond_7
    const-string p1, "}"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 299
    new-instance p1, Ljava/lang/StringBuffer;

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v0, "_breakloop:"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 300
    const-string p1, ";"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 301
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 302
    iget p1, p0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    add-int/lit8 v0, p1, -0x1

    iput v0, p0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    iget v0, p0, Lantlr/CSharpCodeGenerator;->saveIndexCreateLevel:I

    if-ne p1, v0, :cond_8

    .line 303
    iput v5, p0, Lantlr/CSharpCodeGenerator;->saveIndexCreateLevel:I

    .line 304
    :cond_8
    const-string p1, "}    // ( ... )*"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 305
    iput-object v2, p0, Lantlr/CSharpCodeGenerator;->currentASTResult:Ljava/lang/String;

    return-void
.end method

.method public genASTDeclaration(Lantlr/AlternativeElement;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {p0, p1, v0}, Lantlr/CSharpCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;)V

    return-void
.end method

.method public genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;)V
    .locals 1

    .line 2
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, p1, v0, p2}, Lantlr/CSharpCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 3
    iget-object v0, p0, Lantlr/CSharpCodeGenerator;->declaredASTVariables:Ljava/util/Hashtable;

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

    invoke-virtual {p0, p2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 5
    iget-object p2, p0, Lantlr/CSharpCodeGenerator;->declaredASTVariables:Ljava/util/Hashtable;

    invoke-virtual {p2, p1, p1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public genAlt(Lantlr/Alternative;Lantlr/AlternativeBlock;)V
    .locals 8

    .line 1
    iget-boolean v0, p0, Lantlr/CSharpCodeGenerator;->genAST:Z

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
    iput-boolean v3, p0, Lantlr/CSharpCodeGenerator;->genAST:Z

    .line 17
    .line 18
    iget-boolean v3, p0, Lantlr/CSharpCodeGenerator;->saveText:Z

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
    iput-boolean v1, p0, Lantlr/CSharpCodeGenerator;->saveText:Z

    .line 30
    .line 31
    iget-object v1, p0, Lantlr/CSharpCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 32
    .line 33
    new-instance v4, Ljava/util/Hashtable;

    .line 34
    .line 35
    invoke-direct {v4}, Ljava/util/Hashtable;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object v4, p0, Lantlr/CSharpCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 39
    .line 40
    iget-object v4, p1, Lantlr/Alternative;->exceptionSpec:Lantlr/ExceptionSpec;

    .line 41
    .line 42
    if-eqz v4, :cond_2

    .line 43
    .line 44
    const-string v4, "try        // for error handling"

    .line 45
    .line 46
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const-string v4, "{"

    .line 50
    .line 51
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 55
    .line 56
    add-int/2addr v4, v2

    .line 57
    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 58
    .line 59
    :cond_2
    iget-object v4, p1, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 60
    .line 61
    :goto_1
    instance-of v5, v4, Lantlr/BlockEndElement;

    .line 62
    .line 63
    if-eqz v5, :cond_7

    .line 64
    .line 65
    iget-boolean v4, p0, Lantlr/CSharpCodeGenerator;->genAST:Z

    .line 66
    .line 67
    if-eqz v4, :cond_5

    .line 68
    .line 69
    instance-of v4, p2, Lantlr/RuleBlock;

    .line 70
    .line 71
    if-eqz v4, :cond_4

    .line 72
    .line 73
    check-cast p2, Lantlr/RuleBlock;

    .line 74
    .line 75
    iget-boolean v4, p0, Lantlr/CSharpCodeGenerator;->usingCustomAST:Z

    .line 76
    .line 77
    if-eqz v4, :cond_3

    .line 78
    .line 79
    new-instance v4, Ljava/lang/StringBuffer;

    .line 80
    .line 81
    invoke-virtual {p2}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    invoke-direct {v4, p2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    const-string p2, "_AST = ("

    .line 93
    .line 94
    invoke-virtual {v4, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 95
    .line 96
    .line 97
    iget-object p2, p0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 98
    .line 99
    invoke-virtual {v4, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 100
    .line 101
    .line 102
    const-string p2, ")currentAST.root;"

    .line 103
    .line 104
    invoke-virtual {v4, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    invoke-virtual {p0, p2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_3
    new-instance v4, Ljava/lang/StringBuffer;

    .line 116
    .line 117
    invoke-virtual {p2}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    invoke-direct {v4, p2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    const-string p2, "_AST = currentAST.root;"

    .line 129
    .line 130
    invoke-virtual {v4, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    invoke-virtual {p0, p2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_4
    invoke-virtual {p2}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    if-eqz v4, :cond_5

    .line 146
    .line 147
    iget-object v4, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 148
    .line 149
    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 150
    .line 151
    invoke-virtual {v5}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v5

    .line 155
    invoke-virtual {p2}, Lantlr/GrammarElement;->getLine()I

    .line 156
    .line 157
    .line 158
    move-result v6

    .line 159
    invoke-virtual {p2}, Lantlr/GrammarElement;->getColumn()I

    .line 160
    .line 161
    .line 162
    move-result p2

    .line 163
    const-string v7, "Labeled subrules not yet supported"

    .line 164
    .line 165
    invoke-virtual {v4, v7, v5, v6, p2}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 166
    .line 167
    .line 168
    :cond_5
    :goto_2
    iget-object p2, p1, Lantlr/Alternative;->exceptionSpec:Lantlr/ExceptionSpec;

    .line 169
    .line 170
    if-eqz p2, :cond_6

    .line 171
    .line 172
    iget p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 173
    .line 174
    sub-int/2addr p2, v2

    .line 175
    iput p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 176
    .line 177
    const-string p2, "}"

    .line 178
    .line 179
    invoke-virtual {p0, p2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    iget-object p1, p1, Lantlr/Alternative;->exceptionSpec:Lantlr/ExceptionSpec;

    .line 183
    .line 184
    invoke-direct {p0, p1}, Lantlr/CSharpCodeGenerator;->genErrorHandler(Lantlr/ExceptionSpec;)V

    .line 185
    .line 186
    .line 187
    :cond_6
    iput-boolean v0, p0, Lantlr/CSharpCodeGenerator;->genAST:Z

    .line 188
    .line 189
    iput-boolean v3, p0, Lantlr/CSharpCodeGenerator;->saveText:Z

    .line 190
    .line 191
    iput-object v1, p0, Lantlr/CSharpCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 192
    .line 193
    return-void

    .line 194
    :cond_7
    invoke-virtual {v4}, Lantlr/GrammarElement;->generate()V

    .line 195
    .line 196
    .line 197
    iget-object v4, v4, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    .line 198
    .line 199
    goto/16 :goto_1
.end method

.method public genBitsets(Lantlr/collections/impl/Vector;I)V
    .locals 2

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    :goto_0
    invoke-virtual {p1}, Lantlr/collections/impl/Vector;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-lt v0, v1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {p1, v0}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Lantlr/collections/impl/BitSet;

    .line 19
    .line 20
    invoke-virtual {v1, p2}, Lantlr/collections/impl/BitSet;->growToInclude(I)V

    .line 21
    .line 22
    .line 23
    invoke-direct {p0, v1, v0}, Lantlr/CSharpCodeGenerator;->genBitSet(Lantlr/collections/impl/BitSet;I)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0
.end method

.method public genBlockInitAction(Lantlr/AlternativeBlock;)V
    .locals 3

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
    move-result p1

    .line 9
    iget-object v1, p0, Lantlr/CSharpCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {p0, v0, p1, v1, v2}, Lantlr/CSharpCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->printAction(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public genBlockPreamble(Lantlr/AlternativeBlock;)V
    .locals 8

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
    goto/16 :goto_3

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
    instance-of v2, v1, Lantlr/RuleRefElement;

    .line 31
    .line 32
    const-string v3, ";"

    .line 33
    .line 34
    const-string v4, " = "

    .line 35
    .line 36
    const-string v5, " "

    .line 37
    .line 38
    if-nez v2, :cond_3

    .line 39
    .line 40
    instance-of v6, v1, Lantlr/AlternativeBlock;

    .line 41
    .line 42
    if-eqz v6, :cond_1

    .line 43
    .line 44
    instance-of v6, v1, Lantlr/RuleBlock;

    .line 45
    .line 46
    if-nez v6, :cond_1

    .line 47
    .line 48
    instance-of v6, v1, Lantlr/SynPredBlock;

    .line 49
    .line 50
    if-nez v6, :cond_1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    new-instance v2, Ljava/lang/StringBuffer;

    .line 54
    .line 55
    iget-object v6, p0, Lantlr/CSharpCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 56
    .line 57
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    invoke-direct {v2, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 75
    .line 76
    .line 77
    iget-object v4, p0, Lantlr/CSharpCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 93
    .line 94
    iget-boolean v2, v2, Lantlr/Grammar;->buildAST:Z

    .line 95
    .line 96
    if-eqz v2, :cond_7

    .line 97
    .line 98
    instance-of v2, v1, Lantlr/GrammarAtom;

    .line 99
    .line 100
    if-eqz v2, :cond_2

    .line 101
    .line 102
    move-object v2, v1

    .line 103
    check-cast v2, Lantlr/GrammarAtom;

    .line 104
    .line 105
    invoke-virtual {v2}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    if-eqz v3, :cond_2

    .line 110
    .line 111
    invoke-virtual {v2}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-virtual {p0, v1, v2}, Lantlr/CSharpCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    goto/16 :goto_2

    .line 119
    .line 120
    :cond_2
    invoke-virtual {p0, v1}, Lantlr/CSharpCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;)V

    .line 121
    .line 122
    .line 123
    goto/16 :goto_2

    .line 124
    .line 125
    :cond_3
    :goto_1
    if-nez v2, :cond_4

    .line 126
    .line 127
    move-object v2, v1

    .line 128
    check-cast v2, Lantlr/AlternativeBlock;

    .line 129
    .line 130
    iget-boolean v6, v2, Lantlr/AlternativeBlock;->not:Z

    .line 131
    .line 132
    if-eqz v6, :cond_4

    .line 133
    .line 134
    iget-object v6, p0, Lantlr/CodeGenerator;->analyzer:Lantlr/LLkGrammarAnalyzer;

    .line 135
    .line 136
    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 137
    .line 138
    instance-of v7, v7, Lantlr/LexerGrammar;

    .line 139
    .line 140
    invoke-interface {v6, v2, v7}, Lantlr/LLkGrammarAnalyzer;->subruleCanBeInverted(Lantlr/AlternativeBlock;Z)Z

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    if-eqz v2, :cond_4

    .line 145
    .line 146
    new-instance v2, Ljava/lang/StringBuffer;

    .line 147
    .line 148
    iget-object v6, p0, Lantlr/CSharpCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 149
    .line 150
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v6

    .line 154
    invoke-direct {v2, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v5

    .line 164
    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 168
    .line 169
    .line 170
    iget-object v4, p0, Lantlr/CSharpCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 171
    .line 172
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 186
    .line 187
    iget-boolean v2, v2, Lantlr/Grammar;->buildAST:Z

    .line 188
    .line 189
    if-eqz v2, :cond_7

    .line 190
    .line 191
    invoke-virtual {p0, v1}, Lantlr/CSharpCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;)V

    .line 192
    .line 193
    .line 194
    goto :goto_2

    .line 195
    :cond_4
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 196
    .line 197
    iget-boolean v2, v2, Lantlr/Grammar;->buildAST:Z

    .line 198
    .line 199
    if-eqz v2, :cond_5

    .line 200
    .line 201
    invoke-virtual {p0, v1}, Lantlr/CSharpCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;)V

    .line 202
    .line 203
    .line 204
    :cond_5
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 205
    .line 206
    instance-of v2, v2, Lantlr/LexerGrammar;

    .line 207
    .line 208
    if-eqz v2, :cond_6

    .line 209
    .line 210
    new-instance v2, Ljava/lang/StringBuffer;

    .line 211
    .line 212
    const-string v6, "IToken "

    .line 213
    .line 214
    invoke-direct {v2, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v6

    .line 221
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 222
    .line 223
    .line 224
    const-string v6, " = null;"

    .line 225
    .line 226
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v2

    .line 233
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    :cond_6
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 237
    .line 238
    instance-of v2, v2, Lantlr/TreeWalkerGrammar;

    .line 239
    .line 240
    if-eqz v2, :cond_7

    .line 241
    .line 242
    new-instance v2, Ljava/lang/StringBuffer;

    .line 243
    .line 244
    iget-object v6, p0, Lantlr/CSharpCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 245
    .line 246
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v6

    .line 250
    invoke-direct {v2, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 254
    .line 255
    .line 256
    invoke-virtual {v1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 264
    .line 265
    .line 266
    iget-object v1, p0, Lantlr/CSharpCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 267
    .line 268
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 269
    .line 270
    .line 271
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    :cond_7
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 282
    .line 283
    goto/16 :goto_0

    .line 284
    .line 285
    :cond_8
    :goto_3
    return-void
.end method

.method public genBody(Lantlr/LexerGrammar;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v0}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CSharpCodeGenerator;->setupOutput(Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lantlr/CSharpCodeGenerator;->genAST:Z

    const/4 v1, 0x1

    .line 3
    iput-boolean v1, p0, Lantlr/CSharpCodeGenerator;->saveText:Z

    .line 4
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 5
    invoke-virtual {p0}, Lantlr/CSharpCodeGenerator;->genHeader()V

    .line 6
    iget-object v2, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    const-string v3, ""

    invoke-virtual {v2, v3}, Lantlr/DefineGrammarSymbols;->getHeaderAction(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 7
    sget-object v2, Lantlr/CSharpCodeGenerator;->nameSpace:Lantlr/CSharpNameSpace;

    if-eqz v2, :cond_0

    .line 8
    iget-object v4, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {v2, v4}, Lantlr/CSharpNameSpace;->emitDeclarations(Ljava/io/PrintWriter;)V

    .line 9
    :cond_0
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v2, v1

    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 10
    const-string v2, "// Generate header specific to lexer CSharp file"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 11
    const-string v2, "using System;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 12
    const-string v2, "using Stream                          = System.IO.Stream;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 13
    const-string v2, "using TextReader                      = System.IO.TextReader;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 14
    const-string v2, "using Hashtable                       = System.Collections.Hashtable;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 15
    const-string v2, "using Comparer                        = System.Collections.Comparer;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 16
    iget-boolean v2, p1, Lantlr/LexerGrammar;->caseSensitiveLiterals:Z

    if-nez v2, :cond_1

    .line 17
    const-string v2, "using CaseInsensitiveHashCodeProvider = System.Collections.CaseInsensitiveHashCodeProvider;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 18
    const-string v2, "using CaseInsensitiveComparer         = System.Collections.CaseInsensitiveComparer;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 19
    :cond_1
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 20
    const-string v2, "using TokenStreamException            = antlr.TokenStreamException;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 21
    const-string v2, "using TokenStreamIOException          = antlr.TokenStreamIOException;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 22
    const-string v2, "using TokenStreamRecognitionException = antlr.TokenStreamRecognitionException;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 23
    const-string v2, "using CharStreamException             = antlr.CharStreamException;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 24
    const-string v2, "using CharStreamIOException           = antlr.CharStreamIOException;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 25
    const-string v2, "using ANTLRException                  = antlr.ANTLRException;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 26
    const-string v2, "using CharScanner                     = antlr.CharScanner;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 27
    const-string v2, "using InputBuffer                     = antlr.InputBuffer;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 28
    const-string v2, "using ByteBuffer                      = antlr.ByteBuffer;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 29
    const-string v2, "using CharBuffer                      = antlr.CharBuffer;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 30
    const-string v2, "using Token                           = antlr.Token;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 31
    const-string v2, "using IToken                          = antlr.IToken;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 32
    const-string v2, "using CommonToken                     = antlr.CommonToken;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 33
    const-string v2, "using SemanticException               = antlr.SemanticException;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 34
    const-string v2, "using RecognitionException            = antlr.RecognitionException;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 35
    const-string v2, "using NoViableAltForCharException     = antlr.NoViableAltForCharException;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 36
    const-string v2, "using MismatchedCharException         = antlr.MismatchedCharException;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 37
    const-string v2, "using TokenStream                     = antlr.TokenStream;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 38
    const-string v2, "using LexerSharedInputState           = antlr.LexerSharedInputState;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 39
    const-string v2, "using BitSet                          = antlr.collections.impl.BitSet;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 40
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->preambleAction:Lantlr/Token;

    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 41
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->superClass:Ljava/lang/String;

    if-eqz v2, :cond_2

    goto :goto_0

    .line 42
    :cond_2
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v4, "antlr."

    invoke-direct {v2, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v4}, Lantlr/Grammar;->getSuperClass()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    .line 43
    :goto_0
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v4, Lantlr/Grammar;->comment:Ljava/lang/String;

    if-eqz v4, :cond_3

    .line 44
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->_println(Ljava/lang/String;)V

    .line 45
    :cond_3
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v4, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    const-string v5, "classHeaderPrefix"

    invoke-virtual {v4, v5}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lantlr/Token;

    .line 46
    const-string v5, "\""

    const-string v6, "public "

    if-nez v4, :cond_4

    .line 47
    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    goto :goto_1

    .line 48
    :cond_4
    invoke-virtual {v4}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v5, v5}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_5

    .line 49
    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    goto :goto_1

    .line 50
    :cond_5
    new-instance v7, Ljava/lang/StringBuffer;

    invoke-direct {v7, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v4, " "

    invoke-virtual {v7, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 51
    :goto_1
    new-instance v4, Ljava/lang/StringBuffer;

    const-string v7, "class "

    invoke-direct {v4, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v7}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v4, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v7, " : "

    invoke-virtual {v4, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 52
    const-string v2, ", TokenStream"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 53
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    const-string v4, "classHeaderSuffix"

    invoke-virtual {v2, v4}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lantlr/Token;

    .line 54
    const-string v4, ", "

    if-eqz v2, :cond_6

    .line 55
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v5, v5}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_6

    .line 56
    new-instance v5, Ljava/lang/StringBuffer;

    invoke-direct {v5, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 57
    :cond_6
    const-string v2, " {"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 58
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v2, v1

    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 59
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-virtual {p0, v2}, Lantlr/CSharpCodeGenerator;->genTokenDefinitions(Lantlr/TokenManager;)V

    .line 60
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v2

    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v5, v5, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    invoke-virtual {v5}, Lantlr/Token;->getLine()I

    move-result v5

    iget-object v7, p0, Lantlr/CSharpCodeGenerator;->currentRule:Lantlr/RuleBlock;

    const/4 v8, 0x0

    invoke-virtual {p0, v2, v5, v7, v8}, Lantlr/CSharpCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    move-result-object v2

    .line 61
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 62
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-direct {v2, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v5}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, "(Stream ins) : this(new ByteBuffer(ins))"

    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 63
    const-string v2, "{"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 64
    const-string v5, "}"

    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 65
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 66
    new-instance v7, Ljava/lang/StringBuffer;

    invoke-direct {v7, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v9, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v9}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v9, "(TextReader r) : this(new CharBuffer(r))"

    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 67
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 68
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 69
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 70
    new-instance v7, Ljava/lang/StringBuffer;

    invoke-direct {v7, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v9, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v9}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v9, "(InputBuffer ib)"

    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 71
    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v7, v7, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v7, :cond_7

    .line 72
    const-string v7, " : this(new LexerSharedInputState(new antlr.debug.DebuggingInputBuffer(ib)))"

    invoke-virtual {p0, v7}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_2

    .line 73
    :cond_7
    const-string v7, " : this(new LexerSharedInputState(ib))"

    invoke-virtual {p0, v7}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 74
    :goto_2
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 75
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 76
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 77
    new-instance v7, Ljava/lang/StringBuffer;

    invoke-direct {v7, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v6, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v6}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v7, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v6, "(LexerSharedInputState state) : base(state)"

    invoke-virtual {v7, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 78
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 79
    iget v6, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v6, v1

    iput v6, p0, Lantlr/CodeGenerator;->tabs:I

    .line 80
    const-string v6, "initialize();"

    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 81
    iget v6, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v6, v1

    iput v6, p0, Lantlr/CodeGenerator;->tabs:I

    .line 82
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 83
    const-string v6, "private void initialize()"

    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 84
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 85
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v2, v1

    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 86
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v2, v2, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v2, :cond_8

    .line 87
    const-string v2, "ruleNames  = _ruleNames;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 88
    const-string v2, "semPredNames = _semPredNames;"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 89
    const-string v2, "setupDebugging();"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 90
    :cond_8
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v6, "caseSensitiveLiterals = "

    invoke-direct {v2, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-boolean v6, p1, Lantlr/LexerGrammar;->caseSensitiveLiterals:Z

    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Z)Ljava/lang/StringBuffer;

    const-string v6, ";"

    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 91
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v6, "setCaseSensitive("

    invoke-direct {v2, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-boolean v6, p1, Lantlr/LexerGrammar;->caseSensitive:Z

    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Z)Ljava/lang/StringBuffer;

    const-string v6, ");"

    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 92
    iget-boolean p1, p1, Lantlr/LexerGrammar;->caseSensitiveLiterals:Z

    if-eqz p1, :cond_9

    .line 93
    const-string p1, "literals = new Hashtable(100, (float) 0.4, null, Comparer.Default);"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_3

    .line 94
    :cond_9
    const-string p1, "literals = new Hashtable(100, (float) 0.4, CaseInsensitiveHashCodeProvider.Default, CaseInsensitiveComparer.Default);"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 95
    :goto_3
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object p1, p1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {p1}, Lantlr/TokenManager;->getTokenSymbolKeys()Ljava/util/Enumeration;

    move-result-object p1

    .line 96
    :cond_a
    :goto_4
    invoke-interface {p1}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v2

    if-nez v2, :cond_12

    .line 97
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 98
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 99
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz p1, :cond_d

    .line 100
    const-string p1, "private static readonly string[] _ruleNames = new string[] {"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 101
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object p1, p1, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {p1}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object p1

    .line 102
    :cond_b
    :goto_5
    invoke-interface {p1}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v2

    if-nez v2, :cond_c

    .line 103
    const-string p1, "};"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_6

    .line 104
    :cond_c
    invoke-interface {p1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lantlr/GrammarSymbol;

    .line 105
    instance-of v4, v2, Lantlr/RuleSymbol;

    if-eqz v4, :cond_b

    .line 106
    new-instance v4, Ljava/lang/StringBuffer;

    const-string v6, "  \""

    invoke-direct {v4, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    check-cast v2, Lantlr/RuleSymbol;

    invoke-virtual {v2}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "\","

    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_5

    .line 107
    :cond_d
    :goto_6
    invoke-virtual {p0}, Lantlr/CSharpCodeGenerator;->genNextToken()V

    .line 108
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object p1, p1, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {p1}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object v2

    const/4 p1, 0x0

    .line 109
    :goto_7
    invoke-interface {v2}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v4

    if-nez v4, :cond_10

    .line 110
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz p1, :cond_e

    .line 111
    invoke-virtual {p0}, Lantlr/CSharpCodeGenerator;->genSemPredMap()V

    .line 112
    :cond_e
    iget-object p1, p0, Lantlr/CodeGenerator;->bitsetsUsed:Lantlr/collections/impl/Vector;

    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    check-cast v0, Lantlr/LexerGrammar;

    iget-object v0, v0, Lantlr/LexerGrammar;->charVocabulary:Lantlr/collections/impl/BitSet;

    invoke-virtual {v0}, Lantlr/collections/impl/BitSet;->size()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lantlr/CSharpCodeGenerator;->genBitsets(Lantlr/collections/impl/Vector;I)V

    .line 113
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 114
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 115
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 116
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 117
    sget-object p1, Lantlr/CSharpCodeGenerator;->nameSpace:Lantlr/CSharpNameSpace;

    if-eqz p1, :cond_f

    .line 118
    iget-object v0, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {p1, v0}, Lantlr/CSharpNameSpace;->emitClosures(Ljava/io/PrintWriter;)V

    .line 119
    :cond_f
    iget-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {p1}, Ljava/io/PrintWriter;->close()V

    .line 120
    iput-object v8, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    return-void

    .line 121
    :cond_10
    invoke-interface {v2}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lantlr/RuleSymbol;

    .line 122
    invoke-virtual {v4}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v6

    const-string v7, "mnextToken"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_11

    add-int/lit8 v6, p1, 0x1

    .line 123
    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v7, v7, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-virtual {p0, v4, v0, p1, v7}, Lantlr/CSharpCodeGenerator;->genRule(Lantlr/RuleSymbol;ZILantlr/TokenManager;)V

    move p1, v6

    .line 124
    :cond_11
    invoke-virtual {p0}, Lantlr/CSharpCodeGenerator;->exitIfError()V

    goto :goto_7

    .line 125
    :cond_12
    invoke-interface {p1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 126
    invoke-virtual {v2, v0}, Ljava/lang/String;->charAt(I)C

    move-result v7

    const/16 v9, 0x22

    if-eq v7, v9, :cond_13

    goto/16 :goto_4

    .line 127
    :cond_13
    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v7, v7, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v7, v2}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    move-result-object v2

    .line 128
    instance-of v7, v2, Lantlr/StringLiteralSymbol;

    if-eqz v7, :cond_a

    .line 129
    check-cast v2, Lantlr/StringLiteralSymbol;

    .line 130
    new-instance v7, Ljava/lang/StringBuffer;

    const-string v9, "literals.Add("

    invoke-direct {v7, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Lantlr/TokenSymbol;->getTokenType()I

    move-result v2

    invoke-virtual {v7, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v7, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto/16 :goto_4
.end method

.method public genBody(Lantlr/ParserGrammar;)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 131
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v0}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CSharpCodeGenerator;->setupOutput(Ljava/lang/String;)V

    .line 132
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v0, v0, Lantlr/Grammar;->buildAST:Z

    iput-boolean v0, p0, Lantlr/CSharpCodeGenerator;->genAST:Z

    const/4 v0, 0x0

    .line 133
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 134
    invoke-virtual {p0}, Lantlr/CSharpCodeGenerator;->genHeader()V

    .line 135
    iget-object v1, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    const-string v2, ""

    invoke-virtual {v1, v2}, Lantlr/DefineGrammarSymbols;->getHeaderAction(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 136
    sget-object v1, Lantlr/CSharpCodeGenerator;->nameSpace:Lantlr/CSharpNameSpace;

    if-eqz v1, :cond_0

    .line 137
    iget-object v3, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {v1, v3}, Lantlr/CSharpNameSpace;->emitDeclarations(Ljava/io/PrintWriter;)V

    .line 138
    :cond_0
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    const/4 v3, 0x1

    add-int/2addr v1, v3

    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 139
    const-string v1, "// Generate the header common to all output files."

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 140
    const-string v1, "using System;"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 141
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 142
    const-string v1, "using TokenBuffer              = antlr.TokenBuffer;"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 143
    const-string v1, "using TokenStreamException     = antlr.TokenStreamException;"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 144
    const-string v1, "using TokenStreamIOException   = antlr.TokenStreamIOException;"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 145
    const-string v1, "using ANTLRException           = antlr.ANTLRException;"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 146
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v1}, Lantlr/Grammar;->getSuperClass()Ljava/lang/String;

    move-result-object v1

    .line 147
    const-string v4, "."

    invoke-virtual {p0, v1, v4}, Lantlr/CSharpCodeGenerator;->split(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v4

    .line 148
    new-instance v5, Ljava/lang/StringBuffer;

    const-string v6, "using "

    invoke-direct {v5, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    array-length v6, v4

    sub-int/2addr v6, v3

    aget-object v4, v4, v6

    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, " = antlr."

    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ";"

    invoke-virtual {v5, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 149
    const-string v1, "using Token                    = antlr.Token;"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 150
    const-string v1, "using IToken                   = antlr.IToken;"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 151
    const-string v1, "using TokenStream              = antlr.TokenStream;"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 152
    const-string v1, "using RecognitionException     = antlr.RecognitionException;"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 153
    const-string v1, "using NoViableAltException     = antlr.NoViableAltException;"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 154
    const-string v1, "using MismatchedTokenException = antlr.MismatchedTokenException;"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 155
    const-string v1, "using SemanticException        = antlr.SemanticException;"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 156
    const-string v1, "using ParserSharedInputState   = antlr.ParserSharedInputState;"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 157
    const-string v1, "using BitSet                   = antlr.collections.impl.BitSet;"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 158
    iget-boolean v1, p0, Lantlr/CSharpCodeGenerator;->genAST:Z

    if-eqz v1, :cond_1

    .line 159
    const-string v1, "using AST                      = antlr.collections.AST;"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 160
    const-string v1, "using ASTPair                  = antlr.ASTPair;"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 161
    const-string v1, "using ASTFactory               = antlr.ASTFactory;"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 162
    const-string v1, "using ASTArray                 = antlr.collections.impl.ASTArray;"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 163
    :cond_1
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v1, v1, Lantlr/Grammar;->preambleAction:Lantlr/Token;

    invoke-virtual {v1}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 164
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v1, v1, Lantlr/Grammar;->superClass:Ljava/lang/String;

    if-eqz v1, :cond_2

    goto :goto_0

    .line 165
    :cond_2
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v4, "antlr."

    invoke-direct {v1, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v4}, Lantlr/Grammar;->getSuperClass()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    .line 166
    :goto_0
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v4, Lantlr/Grammar;->comment:Ljava/lang/String;

    if-eqz v4, :cond_3

    .line 167
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->_println(Ljava/lang/String;)V

    .line 168
    :cond_3
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v4, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    const-string v5, "classHeaderPrefix"

    invoke-virtual {v4, v5}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lantlr/Token;

    .line 169
    const-string v5, "\""

    const-string v6, "public "

    if-nez v4, :cond_4

    .line 170
    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    goto :goto_1

    .line 171
    :cond_4
    invoke-virtual {v4}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v5, v5}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_5

    .line 172
    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    goto :goto_1

    .line 173
    :cond_5
    new-instance v7, Ljava/lang/StringBuffer;

    invoke-direct {v7, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v4, " "

    invoke-virtual {v7, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 174
    :goto_1
    new-instance v4, Ljava/lang/StringBuffer;

    const-string v7, "class "

    invoke-direct {v4, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v7}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v4, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v7, " : "

    invoke-virtual {v4, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 175
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v1, v1, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    const-string v4, "classHeaderSuffix"

    invoke-virtual {v1, v4}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lantlr/Token;

    if-eqz v1, :cond_6

    .line 176
    invoke-virtual {v1}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v5, v5}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_6

    .line 177
    new-instance v4, Ljava/lang/StringBuffer;

    const-string v5, "              , "

    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 178
    :cond_6
    const-string v1, "{"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 179
    iget v4, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v4, v3

    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 180
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v4, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-virtual {p0, v4}, Lantlr/CSharpCodeGenerator;->genTokenDefinitions(Lantlr/TokenManager;)V

    .line 181
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v4, v4, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v4, :cond_9

    .line 182
    const-string v4, "private static readonly string[] _ruleNames = new string[] {"

    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 183
    iget v4, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v4, v3

    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 184
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v4, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {v4}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object v4

    .line 185
    :cond_7
    :goto_2
    invoke-interface {v4}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v5

    if-nez v5, :cond_8

    .line 186
    iget v4, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v4, v3

    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 187
    const-string v4, "};"

    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_3

    .line 188
    :cond_8
    invoke-interface {v4}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lantlr/GrammarSymbol;

    .line 189
    instance-of v7, v5, Lantlr/RuleSymbol;

    if-eqz v7, :cond_7

    .line 190
    new-instance v7, Ljava/lang/StringBuffer;

    const-string v8, "  \""

    invoke-direct {v7, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    check-cast v5, Lantlr/RuleSymbol;

    invoke-virtual {v5}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v7, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, "\","

    invoke-virtual {v7, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_2

    .line 191
    :cond_9
    :goto_3
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v4, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    invoke-virtual {v4}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v4

    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v5, v5, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    invoke-virtual {v5}, Lantlr/Token;->getLine()I

    move-result v5

    iget-object v7, p0, Lantlr/CSharpCodeGenerator;->currentRule:Lantlr/RuleBlock;

    const/4 v8, 0x0

    invoke-virtual {p0, v4, v5, v7, v8}, Lantlr/CSharpCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    move-result-object v4

    .line 192
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 193
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 194
    const-string v4, "protected void initialize()"

    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 195
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 196
    iget v4, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v4, v3

    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 197
    const-string v4, "tokenNames = tokenNames_;"

    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 198
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v4, v4, Lantlr/Grammar;->buildAST:Z

    if-eqz v4, :cond_a

    .line 199
    const-string v4, "initializeFactory();"

    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 200
    :cond_a
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v4, v4, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v4, :cond_b

    .line 201
    const-string v4, "ruleNames  = _ruleNames;"

    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 202
    const-string v4, "semPredNames = _semPredNames;"

    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 203
    const-string v4, "setupDebugging(tokenBuf);"

    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 204
    :cond_b
    iget v4, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v4, v3

    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 205
    const-string v4, "}"

    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 206
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 207
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 208
    new-instance v5, Ljava/lang/StringBuffer;

    const-string v7, "protected "

    invoke-direct {v5, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v9, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v9}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v5, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v9, "(TokenBuffer tokenBuf, int k) : base(tokenBuf, k)"

    invoke-virtual {v5, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 209
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 210
    iget v5, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v5, v3

    iput v5, p0, Lantlr/CodeGenerator;->tabs:I

    .line 211
    const-string v5, "initialize();"

    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 212
    iget v9, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v9, v3

    iput v9, p0, Lantlr/CodeGenerator;->tabs:I

    .line 213
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 214
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 215
    new-instance v9, Ljava/lang/StringBuffer;

    invoke-direct {v9, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v10, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v10}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v10, "(TokenBuffer tokenBuf) : this(tokenBuf,"

    invoke-virtual {v9, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v10, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget v10, v10, Lantlr/Grammar;->maxk:I

    invoke-virtual {v9, v10}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v10, ")"

    invoke-virtual {v9, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {p0, v9}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 216
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 217
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 218
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 219
    new-instance v9, Ljava/lang/StringBuffer;

    invoke-direct {v9, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v7}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v9, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v7, "(TokenStream lexer, int k) : base(lexer,k)"

    invoke-virtual {v9, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 220
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 221
    iget v7, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v7, v3

    iput v7, p0, Lantlr/CodeGenerator;->tabs:I

    .line 222
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 223
    iget v7, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v7, v3

    iput v7, p0, Lantlr/CodeGenerator;->tabs:I

    .line 224
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 225
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 226
    new-instance v7, Ljava/lang/StringBuffer;

    invoke-direct {v7, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v9, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v9}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v9, "(TokenStream lexer) : this(lexer,"

    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v9, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget v9, v9, Lantlr/Grammar;->maxk:I

    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v7, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 227
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 228
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 229
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 230
    new-instance v7, Ljava/lang/StringBuffer;

    invoke-direct {v7, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v6, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v6}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v7, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v6, "(ParserSharedInputState state) : base(state,"

    invoke-virtual {v7, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v6, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget v6, v6, Lantlr/Grammar;->maxk:I

    invoke-virtual {v7, v6}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v7, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 231
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 232
    iget v6, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v6, v3

    iput v6, p0, Lantlr/CodeGenerator;->tabs:I

    .line 233
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 234
    iget v5, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v5, v3

    iput v5, p0, Lantlr/CodeGenerator;->tabs:I

    .line 235
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 236
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 237
    new-instance v5, Ljava/util/Vector;

    const/16 v6, 0x64

    invoke-direct {v5, v6}, Ljava/util/Vector;-><init>(I)V

    iput-object v5, p0, Lantlr/CSharpCodeGenerator;->astTypes:Ljava/util/Vector;

    .line 238
    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v5, v5, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {v5}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object v5

    const/4 v6, 0x0

    .line 239
    :goto_4
    invoke-interface {v5}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v7

    if-nez v7, :cond_11

    .line 240
    iget-boolean v0, p0, Lantlr/CSharpCodeGenerator;->usingCustomAST:Z

    if-eqz v0, :cond_c

    .line 241
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v5, "public new "

    invoke-direct {v0, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v5, p0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {v0, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, " getAST()"

    invoke-virtual {v0, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 242
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 243
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v0, v3

    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 244
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v5, "return ("

    invoke-direct {v0, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v5, p0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {v0, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, ") returnAST;"

    invoke-virtual {v0, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 245
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v0, v3

    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 246
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 247
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 248
    :cond_c
    const-string v0, "private void initializeFactory()"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 249
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 250
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v0, v3

    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 251
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v0, v0, Lantlr/Grammar;->buildAST:Z

    if-eqz v0, :cond_e

    .line 252
    const-string v0, "if (astFactory == null)"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 253
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 254
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v0, v3

    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 255
    iget-boolean v0, p0, Lantlr/CSharpCodeGenerator;->usingCustomAST:Z

    if-eqz v0, :cond_d

    .line 256
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "astFactory = new ASTFactory(\""

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, "\");"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_5

    .line 257
    :cond_d
    const-string v0, "astFactory = new ASTFactory();"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 258
    :goto_5
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v0, v3

    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 259
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 260
    const-string v0, "initializeASTFactory( astFactory );"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 261
    :cond_e
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v0, v3

    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 262
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 263
    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->genInitFactory(Lantlr/Grammar;)V

    .line 264
    invoke-virtual {p0}, Lantlr/CSharpCodeGenerator;->genTokenStrings()V

    .line 265
    iget-object p1, p0, Lantlr/CodeGenerator;->bitsetsUsed:Lantlr/collections/impl/Vector;

    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v0, v0, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v0}, Lantlr/TokenManager;->maxTokenType()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lantlr/CSharpCodeGenerator;->genBitsets(Lantlr/collections/impl/Vector;I)V

    .line 266
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz p1, :cond_f

    .line 267
    invoke-virtual {p0}, Lantlr/CSharpCodeGenerator;->genSemPredMap()V

    .line 268
    :cond_f
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 269
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v3

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 270
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 271
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v3

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 272
    sget-object p1, Lantlr/CSharpCodeGenerator;->nameSpace:Lantlr/CSharpNameSpace;

    if-eqz p1, :cond_10

    .line 273
    iget-object v0, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {p1, v0}, Lantlr/CSharpNameSpace;->emitClosures(Ljava/io/PrintWriter;)V

    .line 274
    :cond_10
    iget-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {p1}, Ljava/io/PrintWriter;->close()V

    .line 275
    iput-object v8, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    return-void

    .line 276
    :cond_11
    invoke-interface {v5}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lantlr/GrammarSymbol;

    .line 277
    instance-of v9, v7, Lantlr/RuleSymbol;

    if-eqz v9, :cond_13

    .line 278
    check-cast v7, Lantlr/RuleSymbol;

    .line 279
    iget-object v9, v7, Lantlr/RuleSymbol;->references:Lantlr/collections/impl/Vector;

    invoke-virtual {v9}, Lantlr/collections/impl/Vector;->size()I

    move-result v9

    if-nez v9, :cond_12

    const/4 v9, 0x1

    goto :goto_6

    :cond_12
    const/4 v9, 0x0

    :goto_6
    add-int/lit8 v10, v6, 0x1

    iget-object v11, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v11, v11, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-virtual {p0, v7, v9, v6, v11}, Lantlr/CSharpCodeGenerator;->genRule(Lantlr/RuleSymbol;ZILantlr/TokenManager;)V

    move v6, v10

    .line 280
    :cond_13
    invoke-virtual {p0}, Lantlr/CSharpCodeGenerator;->exitIfError()V

    goto/16 :goto_4
.end method

.method public genBody(Lantlr/TreeWalkerGrammar;)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 281
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {p1}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->setupOutput(Ljava/lang/String;)V

    .line 282
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->buildAST:Z

    iput-boolean p1, p0, Lantlr/CSharpCodeGenerator;->genAST:Z

    const/4 p1, 0x0

    .line 283
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 284
    invoke-virtual {p0}, Lantlr/CSharpCodeGenerator;->genHeader()V

    .line 285
    iget-object v0, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    const-string v1, ""

    invoke-virtual {v0, v1}, Lantlr/DefineGrammarSymbols;->getHeaderAction(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 286
    sget-object v0, Lantlr/CSharpCodeGenerator;->nameSpace:Lantlr/CSharpNameSpace;

    if-eqz v0, :cond_0

    .line 287
    iget-object v2, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {v0, v2}, Lantlr/CSharpNameSpace;->emitDeclarations(Ljava/io/PrintWriter;)V

    .line 288
    :cond_0
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    const/4 v2, 0x1

    add-int/2addr v0, v2

    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 289
    const-string v0, "// Generate header specific to the tree-parser CSharp file"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 290
    const-string v0, "using System;"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 291
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 292
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v3, "using "

    invoke-direct {v0, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v3}, Lantlr/Grammar;->getSuperClass()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, " = antlr."

    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v3}, Lantlr/Grammar;->getSuperClass()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, ";"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 293
    const-string v0, "using Token                    = antlr.Token;"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 294
    const-string v0, "using IToken                   = antlr.IToken;"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 295
    const-string v0, "using AST                      = antlr.collections.AST;"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 296
    const-string v0, "using RecognitionException     = antlr.RecognitionException;"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 297
    const-string v0, "using ANTLRException           = antlr.ANTLRException;"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 298
    const-string v0, "using NoViableAltException     = antlr.NoViableAltException;"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 299
    const-string v0, "using MismatchedTokenException = antlr.MismatchedTokenException;"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 300
    const-string v0, "using SemanticException        = antlr.SemanticException;"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 301
    const-string v0, "using BitSet                   = antlr.collections.impl.BitSet;"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 302
    const-string v0, "using ASTPair                  = antlr.ASTPair;"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 303
    const-string v0, "using ASTFactory               = antlr.ASTFactory;"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 304
    const-string v0, "using ASTArray                 = antlr.collections.impl.ASTArray;"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 305
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v0, v0, Lantlr/Grammar;->preambleAction:Lantlr/Token;

    invoke-virtual {v0}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 306
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v0, v0, Lantlr/Grammar;->superClass:Ljava/lang/String;

    if-eqz v0, :cond_1

    goto :goto_0

    .line 307
    :cond_1
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v3, "antlr."

    invoke-direct {v0, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v3}, Lantlr/Grammar;->getSuperClass()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    .line 308
    :goto_0
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 309
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->comment:Ljava/lang/String;

    if-eqz v3, :cond_2

    .line 310
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->_println(Ljava/lang/String;)V

    .line 311
    :cond_2
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    const-string v4, "classHeaderPrefix"

    invoke-virtual {v3, v4}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lantlr/Token;

    .line 312
    const-string v4, "public "

    const-string v5, "\""

    if-nez v3, :cond_3

    .line 313
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    goto :goto_1

    .line 314
    :cond_3
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v5, v5}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_4

    .line 315
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    goto :goto_1

    .line 316
    :cond_4
    new-instance v6, Ljava/lang/StringBuffer;

    invoke-direct {v6, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v3, " "

    invoke-virtual {v6, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 317
    :goto_1
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v6, "class "

    invoke-direct {v3, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v6, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v6}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v6, " : "

    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 318
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v0, v0, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    const-string v3, "classHeaderSuffix"

    invoke-virtual {v0, v3}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lantlr/Token;

    if-eqz v0, :cond_5

    .line 319
    invoke-virtual {v0}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v5, v5}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_5

    .line 320
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v5, "              , "

    invoke-direct {v3, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 321
    :cond_5
    const-string v0, "{"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 322
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v3, v2

    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 323
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-virtual {p0, v3}, Lantlr/CSharpCodeGenerator;->genTokenDefinitions(Lantlr/TokenManager;)V

    .line 324
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v3

    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v5, v5, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    invoke-virtual {v5}, Lantlr/Token;->getLine()I

    move-result v5

    iget-object v6, p0, Lantlr/CSharpCodeGenerator;->currentRule:Lantlr/RuleBlock;

    const/4 v7, 0x0

    invoke-virtual {p0, v3, v5, v6, v7}, Lantlr/CSharpCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    move-result-object v3

    .line 325
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 326
    new-instance v3, Ljava/lang/StringBuffer;

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v4}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, "()"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 327
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 328
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v3, v2

    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 329
    const-string v3, "tokenNames = tokenNames_;"

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 330
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v3, v2

    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 331
    const-string v3, "}"

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 332
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 333
    new-instance v4, Ljava/util/Vector;

    invoke-direct {v4}, Ljava/util/Vector;-><init>()V

    iput-object v4, p0, Lantlr/CSharpCodeGenerator;->astTypes:Ljava/util/Vector;

    .line 334
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v4, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {v4}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object v4

    const/4 v5, 0x0

    .line 335
    :goto_2
    invoke-interface {v4}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v6

    if-nez v6, :cond_8

    .line 336
    iget-boolean p1, p0, Lantlr/CSharpCodeGenerator;->usingCustomAST:Z

    if-eqz p1, :cond_6

    .line 337
    new-instance p1, Ljava/lang/StringBuffer;

    const-string v4, "public new "

    invoke-direct {p1, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {p1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, " getAST()"

    invoke-virtual {p1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 338
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 339
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr p1, v2

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 340
    new-instance p1, Ljava/lang/StringBuffer;

    const-string v0, "return ("

    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v0, ") returnAST;"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 341
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v2

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 342
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 343
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 344
    :cond_6
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->genInitFactory(Lantlr/Grammar;)V

    .line 345
    invoke-virtual {p0}, Lantlr/CSharpCodeGenerator;->genTokenStrings()V

    .line 346
    iget-object p1, p0, Lantlr/CodeGenerator;->bitsetsUsed:Lantlr/collections/impl/Vector;

    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v0, v0, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v0}, Lantlr/TokenManager;->maxTokenType()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lantlr/CSharpCodeGenerator;->genBitsets(Lantlr/collections/impl/Vector;I)V

    .line 347
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v2

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 348
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 349
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 350
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v2

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 351
    sget-object p1, Lantlr/CSharpCodeGenerator;->nameSpace:Lantlr/CSharpNameSpace;

    if-eqz p1, :cond_7

    .line 352
    iget-object v0, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {p1, v0}, Lantlr/CSharpNameSpace;->emitClosures(Ljava/io/PrintWriter;)V

    .line 353
    :cond_7
    iget-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {p1}, Ljava/io/PrintWriter;->close()V

    .line 354
    iput-object v7, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    return-void

    .line 355
    :cond_8
    invoke-interface {v4}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lantlr/GrammarSymbol;

    .line 356
    instance-of v8, v6, Lantlr/RuleSymbol;

    if-eqz v8, :cond_a

    .line 357
    check-cast v6, Lantlr/RuleSymbol;

    .line 358
    iget-object v8, v6, Lantlr/RuleSymbol;->references:Lantlr/collections/impl/Vector;

    invoke-virtual {v8}, Lantlr/collections/impl/Vector;->size()I

    move-result v8

    if-nez v8, :cond_9

    const/4 v8, 0x1

    goto :goto_3

    :cond_9
    const/4 v8, 0x0

    :goto_3
    add-int/lit8 v9, v5, 0x1

    iget-object v10, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v10, v10, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-virtual {p0, v6, v8, v5, v10}, Lantlr/CSharpCodeGenerator;->genRule(Lantlr/RuleSymbol;ZILantlr/TokenManager;)V

    move v5, v9

    .line 359
    :cond_a
    invoke-virtual {p0}, Lantlr/CSharpCodeGenerator;->exitIfError()V

    goto/16 :goto_2
.end method

.method public genCases(Lantlr/collections/impl/BitSet;)V
    .locals 8

    .line 1
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 6
    .line 7
    new-instance v1, Ljava/lang/StringBuffer;

    .line 8
    .line 9
    const-string v2, "genCases("

    .line 10
    .line 11
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 15
    .line 16
    .line 17
    const-string v2, ")"

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    invoke-virtual {p1}, Lantlr/collections/impl/BitSet;->toArray()[I

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 34
    .line 35
    instance-of v0, v0, Lantlr/LexerGrammar;

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    const/4 v0, 0x4

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/4 v0, 0x1

    .line 43
    :goto_0
    const/4 v2, 0x0

    .line 44
    const/4 v3, 0x0

    .line 45
    const/4 v4, 0x1

    .line 46
    const/4 v5, 0x1

    .line 47
    :goto_1
    array-length v6, p1

    .line 48
    const-string v7, ""

    .line 49
    .line 50
    if-lt v3, v6, :cond_3

    .line 51
    .line 52
    if-nez v5, :cond_2

    .line 53
    .line 54
    invoke-virtual {p0, v7}, Lantlr/CodeGenerator;->_println(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    :cond_2
    return-void

    .line 58
    :cond_3
    if-ne v4, v1, :cond_4

    .line 59
    .line 60
    invoke-virtual {p0, v7}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_4
    const-string v5, "  "

    .line 65
    .line 66
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :goto_2
    new-instance v5, Ljava/lang/StringBuffer;

    .line 70
    .line 71
    const-string v6, "case "

    .line 72
    .line 73
    invoke-direct {v5, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    aget v6, p1, v3

    .line 77
    .line 78
    invoke-direct {p0, v6}, Lantlr/CSharpCodeGenerator;->getValueString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 83
    .line 84
    .line 85
    const-string v6, ":"

    .line 86
    .line 87
    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    if-ne v4, v0, :cond_5

    .line 98
    .line 99
    invoke-virtual {p0, v7}, Lantlr/CodeGenerator;->_println(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    const/4 v4, 0x1

    .line 103
    const/4 v5, 0x1

    .line 104
    goto :goto_3

    .line 105
    :cond_5
    add-int/lit8 v4, v4, 0x1

    .line 106
    .line 107
    const/4 v5, 0x0

    .line 108
    :goto_3
    add-int/lit8 v3, v3, 0x1

    .line 109
    .line 110
    goto :goto_1
.end method

.method public genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/CSharpBlockFinishingInfo;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    new-instance v2, Lantlr/CSharpBlockFinishingInfo;

    .line 6
    .line 7
    invoke-direct {v2}, Lantlr/CSharpBlockFinishingInfo;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-boolean v3, v0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    .line 11
    .line 12
    if-eqz v3, :cond_0

    .line 13
    .line 14
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 15
    .line 16
    new-instance v4, Ljava/lang/StringBuffer;

    .line 17
    .line 18
    const-string v5, "genCommonBlock("

    .line 19
    .line 20
    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v4, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 24
    .line 25
    .line 26
    const-string v5, ")"

    .line 27
    .line 28
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    iget-boolean v3, v0, Lantlr/CSharpCodeGenerator;->genAST:Z

    .line 39
    .line 40
    const/4 v4, 0x1

    .line 41
    const/4 v5, 0x0

    .line 42
    if-eqz v3, :cond_1

    .line 43
    .line 44
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getAutoGen()Z

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    if-eqz v6, :cond_1

    .line 49
    .line 50
    const/4 v6, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    const/4 v6, 0x0

    .line 53
    :goto_0
    iput-boolean v6, v0, Lantlr/CSharpCodeGenerator;->genAST:Z

    .line 54
    .line 55
    iget-boolean v6, v0, Lantlr/CSharpCodeGenerator;->saveText:Z

    .line 56
    .line 57
    if-eqz v6, :cond_2

    .line 58
    .line 59
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getAutoGen()Z

    .line 60
    .line 61
    .line 62
    move-result v7

    .line 63
    if-eqz v7, :cond_2

    .line 64
    .line 65
    const/4 v7, 0x1

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    const/4 v7, 0x0

    .line 68
    :goto_1
    iput-boolean v7, v0, Lantlr/CSharpCodeGenerator;->saveText:Z

    .line 69
    .line 70
    iget-boolean v7, v1, Lantlr/AlternativeBlock;->not:Z

    .line 71
    .line 72
    const-string v8, ""

    .line 73
    .line 74
    if-eqz v7, :cond_8

    .line 75
    .line 76
    iget-object v7, v0, Lantlr/CodeGenerator;->analyzer:Lantlr/LLkGrammarAnalyzer;

    .line 77
    .line 78
    iget-object v9, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 79
    .line 80
    instance-of v9, v9, Lantlr/LexerGrammar;

    .line 81
    .line 82
    invoke-interface {v7, v1, v9}, Lantlr/LLkGrammarAnalyzer;->subruleCanBeInverted(Lantlr/AlternativeBlock;Z)Z

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    if-eqz v7, :cond_8

    .line 87
    .line 88
    iget-boolean v3, v0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    .line 89
    .line 90
    if-eqz v3, :cond_3

    .line 91
    .line 92
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 93
    .line 94
    const-string v5, "special case: ~(subrule)"

    .line 95
    .line 96
    invoke-virtual {v3, v5}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    :cond_3
    iget-object v3, v0, Lantlr/CodeGenerator;->analyzer:Lantlr/LLkGrammarAnalyzer;

    .line 100
    .line 101
    invoke-interface {v3, v4, v1}, Lantlr/LLkGrammarAnalyzer;->look(ILantlr/AlternativeBlock;)Lantlr/Lookahead;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    if-eqz v4, :cond_4

    .line 110
    .line 111
    iget v4, v0, Lantlr/CSharpCodeGenerator;->syntacticPredLevel:I

    .line 112
    .line 113
    if-nez v4, :cond_4

    .line 114
    .line 115
    new-instance v4, Ljava/lang/StringBuffer;

    .line 116
    .line 117
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    const-string v5, " = "

    .line 129
    .line 130
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 131
    .line 132
    .line 133
    iget-object v5, v0, Lantlr/CSharpCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 134
    .line 135
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 136
    .line 137
    .line 138
    const-string v5, ";"

    .line 139
    .line 140
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v4

    .line 147
    invoke-virtual {v0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    :cond_4
    invoke-direct/range {p0 .. p1}, Lantlr/CSharpCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 151
    .line 152
    .line 153
    iget-object v1, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 154
    .line 155
    instance-of v1, v1, Lantlr/TreeWalkerGrammar;

    .line 156
    .line 157
    if-eqz v1, :cond_6

    .line 158
    .line 159
    iget-boolean v1, v0, Lantlr/CSharpCodeGenerator;->usingCustomAST:Z

    .line 160
    .line 161
    if-eqz v1, :cond_5

    .line 162
    .line 163
    const-string v8, "(AST)_t,"

    .line 164
    .line 165
    goto :goto_2

    .line 166
    :cond_5
    const-string v8, "_t,"

    .line 167
    .line 168
    :cond_6
    :goto_2
    new-instance v1, Ljava/lang/StringBuffer;

    .line 169
    .line 170
    const-string v4, "match("

    .line 171
    .line 172
    invoke-direct {v1, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v1, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 176
    .line 177
    .line 178
    iget-object v3, v3, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 179
    .line 180
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->markBitsetForGen(Lantlr/collections/impl/BitSet;)I

    .line 181
    .line 182
    .line 183
    move-result v3

    .line 184
    invoke-virtual {v0, v3}, Lantlr/CSharpCodeGenerator;->getBitsetName(I)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 189
    .line 190
    .line 191
    const-string v3, ");"

    .line 192
    .line 193
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    invoke-virtual {v0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    iget-object v1, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 204
    .line 205
    instance-of v1, v1, Lantlr/TreeWalkerGrammar;

    .line 206
    .line 207
    if-eqz v1, :cond_7

    .line 208
    .line 209
    const-string v1, "_t = _t.getNextSibling();"

    .line 210
    .line 211
    invoke-virtual {v0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    :cond_7
    return-object v2

    .line 215
    :cond_8
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getAlternatives()Lantlr/collections/impl/Vector;

    .line 216
    .line 217
    .line 218
    move-result-object v7

    .line 219
    invoke-virtual {v7}, Lantlr/collections/impl/Vector;->size()I

    .line 220
    .line 221
    .line 222
    move-result v7

    .line 223
    if-ne v7, v4, :cond_b

    .line 224
    .line 225
    invoke-virtual {v1, v5}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 226
    .line 227
    .line 228
    move-result-object v7

    .line 229
    iget-object v9, v7, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 230
    .line 231
    if-eqz v9, :cond_9

    .line 232
    .line 233
    iget-object v9, v0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 234
    .line 235
    iget-object v10, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 236
    .line 237
    invoke-virtual {v10}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v10

    .line 241
    invoke-virtual {v1, v5}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 242
    .line 243
    .line 244
    move-result-object v11

    .line 245
    iget-object v11, v11, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 246
    .line 247
    invoke-virtual {v11}, Lantlr/GrammarElement;->getLine()I

    .line 248
    .line 249
    .line 250
    move-result v11

    .line 251
    invoke-virtual {v1, v5}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 252
    .line 253
    .line 254
    move-result-object v12

    .line 255
    iget-object v12, v12, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 256
    .line 257
    invoke-virtual {v12}, Lantlr/GrammarElement;->getColumn()I

    .line 258
    .line 259
    .line 260
    move-result v12

    .line 261
    const-string v13, "Syntactic predicate superfluous for single alternative"

    .line 262
    .line 263
    invoke-virtual {v9, v13, v10, v11, v12}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 264
    .line 265
    .line 266
    :cond_9
    if-eqz p2, :cond_b

    .line 267
    .line 268
    iget-object v3, v7, Lantlr/Alternative;->semPred:Ljava/lang/String;

    .line 269
    .line 270
    if-eqz v3, :cond_a

    .line 271
    .line 272
    iget v4, v1, Lantlr/GrammarElement;->line:I

    .line 273
    .line 274
    invoke-virtual {v0, v3, v4}, Lantlr/CSharpCodeGenerator;->genSemPred(Ljava/lang/String;I)V

    .line 275
    .line 276
    .line 277
    :cond_a
    invoke-virtual {v0, v7, v1}, Lantlr/CSharpCodeGenerator;->genAlt(Lantlr/Alternative;Lantlr/AlternativeBlock;)V

    .line 278
    .line 279
    .line 280
    return-object v2

    .line 281
    :cond_b
    const/4 v7, 0x0

    .line 282
    const/4 v9, 0x0

    .line 283
    :goto_3
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getAlternatives()Lantlr/collections/impl/Vector;

    .line 284
    .line 285
    .line 286
    move-result-object v10

    .line 287
    invoke-virtual {v10}, Lantlr/collections/impl/Vector;->size()I

    .line 288
    .line 289
    .line 290
    move-result v10

    .line 291
    if-lt v7, v10, :cond_30

    .line 292
    .line 293
    iget v7, v0, Lantlr/CodeGenerator;->makeSwitchThreshold:I

    .line 294
    .line 295
    const-string v10, "_t = ASTNULL;"

    .line 296
    .line 297
    const-string v11, "}"

    .line 298
    .line 299
    const-string v12, "{"

    .line 300
    .line 301
    if-lt v9, v7, :cond_11

    .line 302
    .line 303
    invoke-direct {v0, v4}, Lantlr/CSharpCodeGenerator;->lookaheadString(I)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v7

    .line 307
    iget-object v9, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 308
    .line 309
    instance-of v9, v9, Lantlr/TreeWalkerGrammar;

    .line 310
    .line 311
    if-eqz v9, :cond_c

    .line 312
    .line 313
    const-string v9, "if (null == _t)"

    .line 314
    .line 315
    invoke-virtual {v0, v9}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    iget v9, v0, Lantlr/CodeGenerator;->tabs:I

    .line 319
    .line 320
    add-int/2addr v9, v4

    .line 321
    iput v9, v0, Lantlr/CodeGenerator;->tabs:I

    .line 322
    .line 323
    invoke-virtual {v0, v10}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    iget v9, v0, Lantlr/CodeGenerator;->tabs:I

    .line 327
    .line 328
    sub-int/2addr v9, v4

    .line 329
    iput v9, v0, Lantlr/CodeGenerator;->tabs:I

    .line 330
    .line 331
    :cond_c
    new-instance v9, Ljava/lang/StringBuffer;

    .line 332
    .line 333
    const-string v13, "switch ( "

    .line 334
    .line 335
    invoke-direct {v9, v13}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {v9, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 339
    .line 340
    .line 341
    const-string v7, " )"

    .line 342
    .line 343
    invoke-virtual {v9, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 344
    .line 345
    .line 346
    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v7

    .line 350
    invoke-virtual {v0, v7}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v0, v12}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    iget v7, v0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 357
    .line 358
    add-int/2addr v7, v4

    .line 359
    iput v7, v0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 360
    .line 361
    const/4 v7, 0x0

    .line 362
    :goto_4
    iget-object v9, v1, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    .line 363
    .line 364
    invoke-virtual {v9}, Lantlr/collections/impl/Vector;->size()I

    .line 365
    .line 366
    .line 367
    move-result v9

    .line 368
    if-lt v7, v9, :cond_d

    .line 369
    .line 370
    const-string v7, "default:"

    .line 371
    .line 372
    invoke-virtual {v0, v7}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    iget v7, v0, Lantlr/CodeGenerator;->tabs:I

    .line 376
    .line 377
    add-int/2addr v7, v4

    .line 378
    iput v7, v0, Lantlr/CodeGenerator;->tabs:I

    .line 379
    .line 380
    const/4 v5, 0x1

    .line 381
    goto :goto_6

    .line 382
    :cond_d
    invoke-virtual {v1, v7}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 383
    .line 384
    .line 385
    move-result-object v9

    .line 386
    invoke-static {v9}, Lantlr/CSharpCodeGenerator;->suitableForCaseExpression(Lantlr/Alternative;)Z

    .line 387
    .line 388
    .line 389
    move-result v13

    .line 390
    if-nez v13, :cond_e

    .line 391
    .line 392
    goto :goto_5

    .line 393
    :cond_e
    iget-object v13, v9, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    .line 394
    .line 395
    aget-object v13, v13, v4

    .line 396
    .line 397
    iget-object v14, v13, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 398
    .line 399
    invoke-virtual {v14}, Lantlr/collections/impl/BitSet;->degree()I

    .line 400
    .line 401
    .line 402
    move-result v14

    .line 403
    if-nez v14, :cond_f

    .line 404
    .line 405
    invoke-virtual {v13}, Lantlr/Lookahead;->containsEpsilon()Z

    .line 406
    .line 407
    .line 408
    move-result v14

    .line 409
    if-nez v14, :cond_f

    .line 410
    .line 411
    iget-object v13, v0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 412
    .line 413
    iget-object v14, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 414
    .line 415
    invoke-virtual {v14}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object v14

    .line 419
    iget-object v15, v9, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 420
    .line 421
    invoke-virtual {v15}, Lantlr/GrammarElement;->getLine()I

    .line 422
    .line 423
    .line 424
    move-result v15

    .line 425
    iget-object v9, v9, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 426
    .line 427
    invoke-virtual {v9}, Lantlr/GrammarElement;->getColumn()I

    .line 428
    .line 429
    .line 430
    move-result v9

    .line 431
    const-string v5, "Alternate omitted due to empty prediction set"

    .line 432
    .line 433
    invoke-virtual {v13, v5, v14, v15, v9}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 434
    .line 435
    .line 436
    goto :goto_5

    .line 437
    :cond_f
    iget-object v5, v13, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 438
    .line 439
    invoke-virtual {v0, v5}, Lantlr/CSharpCodeGenerator;->genCases(Lantlr/collections/impl/BitSet;)V

    .line 440
    .line 441
    .line 442
    invoke-virtual {v0, v12}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 443
    .line 444
    .line 445
    iget v5, v0, Lantlr/CodeGenerator;->tabs:I

    .line 446
    .line 447
    add-int/2addr v5, v4

    .line 448
    iput v5, v0, Lantlr/CodeGenerator;->tabs:I

    .line 449
    .line 450
    iget v5, v0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 451
    .line 452
    add-int/2addr v5, v4

    .line 453
    iput v5, v0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 454
    .line 455
    invoke-virtual {v0, v9, v1}, Lantlr/CSharpCodeGenerator;->genAlt(Lantlr/Alternative;Lantlr/AlternativeBlock;)V

    .line 456
    .line 457
    .line 458
    const-string v5, "break;"

    .line 459
    .line 460
    invoke-virtual {v0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 461
    .line 462
    .line 463
    iget v5, v0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 464
    .line 465
    add-int/lit8 v9, v5, -0x1

    .line 466
    .line 467
    iput v9, v0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 468
    .line 469
    iget v9, v0, Lantlr/CSharpCodeGenerator;->saveIndexCreateLevel:I

    .line 470
    .line 471
    if-ne v5, v9, :cond_10

    .line 472
    .line 473
    const/4 v5, 0x0

    .line 474
    iput v5, v0, Lantlr/CSharpCodeGenerator;->saveIndexCreateLevel:I

    .line 475
    .line 476
    :cond_10
    iget v5, v0, Lantlr/CodeGenerator;->tabs:I

    .line 477
    .line 478
    sub-int/2addr v5, v4

    .line 479
    iput v5, v0, Lantlr/CodeGenerator;->tabs:I

    .line 480
    .line 481
    invoke-virtual {v0, v11}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 482
    .line 483
    .line 484
    :goto_5
    add-int/lit8 v7, v7, 0x1

    .line 485
    .line 486
    const/4 v5, 0x0

    .line 487
    goto :goto_4

    .line 488
    :cond_11
    const/4 v5, 0x0

    .line 489
    :goto_6
    iget-object v7, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 490
    .line 491
    instance-of v9, v7, Lantlr/LexerGrammar;

    .line 492
    .line 493
    if-eqz v9, :cond_12

    .line 494
    .line 495
    iget v7, v7, Lantlr/Grammar;->maxk:I

    .line 496
    .line 497
    goto :goto_7

    .line 498
    :cond_12
    const/4 v7, 0x0

    .line 499
    :goto_7
    move v13, v7

    .line 500
    const/4 v7, 0x0

    .line 501
    const/4 v9, 0x0

    .line 502
    :goto_8
    if-gez v13, :cond_19

    .line 503
    .line 504
    const/4 v1, 0x1

    .line 505
    :goto_9
    if-le v1, v7, :cond_17

    .line 506
    .line 507
    iput-boolean v3, v0, Lantlr/CSharpCodeGenerator;->genAST:Z

    .line 508
    .line 509
    iput-boolean v6, v0, Lantlr/CSharpCodeGenerator;->saveText:Z

    .line 510
    .line 511
    if-eqz v5, :cond_15

    .line 512
    .line 513
    iget v1, v0, Lantlr/CodeGenerator;->tabs:I

    .line 514
    .line 515
    sub-int/2addr v1, v4

    .line 516
    iput v1, v0, Lantlr/CodeGenerator;->tabs:I

    .line 517
    .line 518
    new-instance v1, Ljava/lang/StringBuffer;

    .line 519
    .line 520
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 521
    .line 522
    .line 523
    move-result-object v3

    .line 524
    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 525
    .line 526
    .line 527
    const-string v3, "break; }"

    .line 528
    .line 529
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 530
    .line 531
    .line 532
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 533
    .line 534
    .line 535
    move-result-object v1

    .line 536
    iput-object v1, v2, Lantlr/CSharpBlockFinishingInfo;->postscript:Ljava/lang/String;

    .line 537
    .line 538
    iget v1, v0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 539
    .line 540
    add-int/lit8 v3, v1, -0x1

    .line 541
    .line 542
    iput v3, v0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 543
    .line 544
    iget v3, v0, Lantlr/CSharpCodeGenerator;->saveIndexCreateLevel:I

    .line 545
    .line 546
    if-ne v1, v3, :cond_13

    .line 547
    .line 548
    const/4 v1, 0x0

    .line 549
    iput v1, v0, Lantlr/CSharpCodeGenerator;->saveIndexCreateLevel:I

    .line 550
    .line 551
    goto :goto_a

    .line 552
    :cond_13
    const/4 v1, 0x0

    .line 553
    :goto_a
    iput-boolean v4, v2, Lantlr/CSharpBlockFinishingInfo;->generatedSwitch:Z

    .line 554
    .line 555
    if-lez v9, :cond_14

    .line 556
    .line 557
    goto :goto_b

    .line 558
    :cond_14
    const/4 v4, 0x0

    .line 559
    :goto_b
    iput-boolean v4, v2, Lantlr/CSharpBlockFinishingInfo;->generatedAnIf:Z

    .line 560
    .line 561
    goto :goto_d

    .line 562
    :cond_15
    const/4 v1, 0x0

    .line 563
    iput-object v8, v2, Lantlr/CSharpBlockFinishingInfo;->postscript:Ljava/lang/String;

    .line 564
    .line 565
    iput-boolean v1, v2, Lantlr/CSharpBlockFinishingInfo;->generatedSwitch:Z

    .line 566
    .line 567
    if-lez v9, :cond_16

    .line 568
    .line 569
    goto :goto_c

    .line 570
    :cond_16
    const/4 v4, 0x0

    .line 571
    :goto_c
    iput-boolean v4, v2, Lantlr/CSharpBlockFinishingInfo;->generatedAnIf:Z

    .line 572
    .line 573
    :goto_d
    return-object v2

    .line 574
    :cond_17
    new-instance v10, Ljava/lang/StringBuffer;

    .line 575
    .line 576
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 577
    .line 578
    .line 579
    move-result-object v8

    .line 580
    invoke-direct {v10, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 581
    .line 582
    .line 583
    invoke-virtual {v10, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 584
    .line 585
    .line 586
    invoke-virtual {v10}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 587
    .line 588
    .line 589
    move-result-object v8

    .line 590
    iget v10, v0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 591
    .line 592
    add-int/lit8 v12, v10, -0x1

    .line 593
    .line 594
    iput v12, v0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 595
    .line 596
    iget v12, v0, Lantlr/CSharpCodeGenerator;->saveIndexCreateLevel:I

    .line 597
    .line 598
    if-ne v10, v12, :cond_18

    .line 599
    .line 600
    const/4 v10, 0x0

    .line 601
    iput v10, v0, Lantlr/CSharpCodeGenerator;->saveIndexCreateLevel:I

    .line 602
    .line 603
    :cond_18
    add-int/lit8 v1, v1, 0x1

    .line 604
    .line 605
    goto :goto_9

    .line 606
    :cond_19
    iget-boolean v14, v0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    .line 607
    .line 608
    if-eqz v14, :cond_1a

    .line 609
    .line 610
    sget-object v14, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 611
    .line 612
    new-instance v15, Ljava/lang/StringBuffer;

    .line 613
    .line 614
    const-string v4, "checking depth "

    .line 615
    .line 616
    invoke-direct {v15, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 617
    .line 618
    .line 619
    invoke-virtual {v15, v13}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 620
    .line 621
    .line 622
    invoke-virtual {v15}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 623
    .line 624
    .line 625
    move-result-object v4

    .line 626
    invoke-virtual {v14, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 627
    .line 628
    .line 629
    :cond_1a
    const/4 v4, 0x0

    .line 630
    :goto_e
    iget-object v14, v1, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    .line 631
    .line 632
    invoke-virtual {v14}, Lantlr/collections/impl/Vector;->size()I

    .line 633
    .line 634
    .line 635
    move-result v14

    .line 636
    if-lt v4, v14, :cond_1b

    .line 637
    .line 638
    add-int/lit8 v13, v13, -0x1

    .line 639
    .line 640
    const/4 v4, 0x1

    .line 641
    goto/16 :goto_8

    .line 642
    .line 643
    :cond_1b
    invoke-virtual {v1, v4}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 644
    .line 645
    .line 646
    move-result-object v14

    .line 647
    iget-boolean v15, v0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    .line 648
    .line 649
    if-eqz v15, :cond_1c

    .line 650
    .line 651
    sget-object v15, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 652
    .line 653
    move/from16 v17, v3

    .line 654
    .line 655
    new-instance v3, Ljava/lang/StringBuffer;

    .line 656
    .line 657
    move/from16 v18, v6

    .line 658
    .line 659
    const-string v6, "genAlt: "

    .line 660
    .line 661
    invoke-direct {v3, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 662
    .line 663
    .line 664
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 665
    .line 666
    .line 667
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 668
    .line 669
    .line 670
    move-result-object v3

    .line 671
    invoke-virtual {v15, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 672
    .line 673
    .line 674
    goto :goto_f

    .line 675
    :cond_1c
    move/from16 v17, v3

    .line 676
    .line 677
    move/from16 v18, v6

    .line 678
    .line 679
    :goto_f
    if-eqz v5, :cond_1d

    .line 680
    .line 681
    invoke-static {v14}, Lantlr/CSharpCodeGenerator;->suitableForCaseExpression(Lantlr/Alternative;)Z

    .line 682
    .line 683
    .line 684
    move-result v3

    .line 685
    if-eqz v3, :cond_1d

    .line 686
    .line 687
    iget-boolean v3, v0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    .line 688
    .line 689
    if-eqz v3, :cond_21

    .line 690
    .line 691
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 692
    .line 693
    const-string v6, "ignoring alt because it was in the switch"

    .line 694
    .line 695
    invoke-virtual {v3, v6}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 696
    .line 697
    .line 698
    goto :goto_12

    .line 699
    :cond_1d
    iget-object v3, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 700
    .line 701
    instance-of v6, v3, Lantlr/LexerGrammar;

    .line 702
    .line 703
    if-eqz v6, :cond_23

    .line 704
    .line 705
    iget v6, v14, Lantlr/Alternative;->lookaheadDepth:I

    .line 706
    .line 707
    const v15, 0x7fffffff

    .line 708
    .line 709
    .line 710
    if-ne v6, v15, :cond_1e

    .line 711
    .line 712
    iget v6, v3, Lantlr/Grammar;->maxk:I

    .line 713
    .line 714
    :cond_1e
    :goto_10
    const/4 v3, 0x1

    .line 715
    if-lt v6, v3, :cond_20

    .line 716
    .line 717
    iget-object v3, v14, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    .line 718
    .line 719
    aget-object v3, v3, v6

    .line 720
    .line 721
    invoke-virtual {v3}, Lantlr/Lookahead;->containsEpsilon()Z

    .line 722
    .line 723
    .line 724
    move-result v3

    .line 725
    if-nez v3, :cond_1f

    .line 726
    .line 727
    goto :goto_11

    .line 728
    :cond_1f
    add-int/lit8 v6, v6, -0x1

    .line 729
    .line 730
    goto :goto_10

    .line 731
    :cond_20
    :goto_11
    if-eq v6, v13, :cond_22

    .line 732
    .line 733
    iget-boolean v3, v0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    .line 734
    .line 735
    if-eqz v3, :cond_21

    .line 736
    .line 737
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 738
    .line 739
    new-instance v14, Ljava/lang/StringBuffer;

    .line 740
    .line 741
    const-string v15, "ignoring alt because effectiveDepth!=altDepth;"

    .line 742
    .line 743
    invoke-direct {v14, v15}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 744
    .line 745
    .line 746
    invoke-virtual {v14, v6}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 747
    .line 748
    .line 749
    const-string v6, "!="

    .line 750
    .line 751
    invoke-virtual {v14, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 752
    .line 753
    .line 754
    invoke-virtual {v14, v13}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 755
    .line 756
    .line 757
    invoke-virtual {v14}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 758
    .line 759
    .line 760
    move-result-object v6

    .line 761
    invoke-virtual {v3, v6}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 762
    .line 763
    .line 764
    :cond_21
    :goto_12
    move-object/from16 v21, v2

    .line 765
    .line 766
    move/from16 v22, v4

    .line 767
    .line 768
    move/from16 p2, v5

    .line 769
    .line 770
    move-object/from16 v19, v8

    .line 771
    .line 772
    move-object v4, v11

    .line 773
    move/from16 v20, v13

    .line 774
    .line 775
    const/4 v2, 0x0

    .line 776
    const/4 v3, 0x1

    .line 777
    goto/16 :goto_1b

    .line 778
    .line 779
    :cond_22
    invoke-virtual {v0, v14, v6}, Lantlr/CSharpCodeGenerator;->lookaheadIsEmpty(Lantlr/Alternative;I)Z

    .line 780
    .line 781
    .line 782
    move-result v3

    .line 783
    invoke-virtual {v0, v14, v6}, Lantlr/CSharpCodeGenerator;->getLookaheadTestExpression(Lantlr/Alternative;I)Ljava/lang/String;

    .line 784
    .line 785
    .line 786
    move-result-object v6

    .line 787
    goto :goto_13

    .line 788
    :cond_23
    iget v3, v3, Lantlr/Grammar;->maxk:I

    .line 789
    .line 790
    invoke-virtual {v0, v14, v3}, Lantlr/CSharpCodeGenerator;->lookaheadIsEmpty(Lantlr/Alternative;I)Z

    .line 791
    .line 792
    .line 793
    move-result v3

    .line 794
    iget-object v6, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 795
    .line 796
    iget v6, v6, Lantlr/Grammar;->maxk:I

    .line 797
    .line 798
    invoke-virtual {v0, v14, v6}, Lantlr/CSharpCodeGenerator;->getLookaheadTestExpression(Lantlr/Alternative;I)Ljava/lang/String;

    .line 799
    .line 800
    .line 801
    move-result-object v6

    .line 802
    :goto_13
    iget-object v15, v14, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    .line 803
    .line 804
    const/16 v16, 0x1

    .line 805
    .line 806
    aget-object v15, v15, v16

    .line 807
    .line 808
    iget-object v15, v15, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 809
    .line 810
    invoke-virtual {v15}, Lantlr/collections/impl/BitSet;->degree()I

    .line 811
    .line 812
    .line 813
    move-result v15

    .line 814
    move/from16 p2, v5

    .line 815
    .line 816
    const/16 v5, 0x7f

    .line 817
    .line 818
    move-object/from16 v19, v8

    .line 819
    .line 820
    const-string v8, "else if "

    .line 821
    .line 822
    move/from16 v20, v13

    .line 823
    .line 824
    const-string v13, "if "

    .line 825
    .line 826
    if-le v15, v5, :cond_25

    .line 827
    .line 828
    invoke-static {v14}, Lantlr/CSharpCodeGenerator;->suitableForCaseExpression(Lantlr/Alternative;)Z

    .line 829
    .line 830
    .line 831
    move-result v5

    .line 832
    if-eqz v5, :cond_25

    .line 833
    .line 834
    if-nez v9, :cond_24

    .line 835
    .line 836
    new-instance v3, Ljava/lang/StringBuffer;

    .line 837
    .line 838
    invoke-direct {v3, v13}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 839
    .line 840
    .line 841
    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 842
    .line 843
    .line 844
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 845
    .line 846
    .line 847
    move-result-object v3

    .line 848
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 849
    .line 850
    .line 851
    invoke-virtual {v0, v12}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 852
    .line 853
    .line 854
    :goto_14
    move-object/from16 v21, v2

    .line 855
    .line 856
    move/from16 v22, v4

    .line 857
    .line 858
    move-object/from16 v23, v11

    .line 859
    .line 860
    goto/16 :goto_18

    .line 861
    .line 862
    :cond_24
    new-instance v3, Ljava/lang/StringBuffer;

    .line 863
    .line 864
    invoke-direct {v3, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 865
    .line 866
    .line 867
    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 868
    .line 869
    .line 870
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 871
    .line 872
    .line 873
    move-result-object v3

    .line 874
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 875
    .line 876
    .line 877
    invoke-virtual {v0, v12}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 878
    .line 879
    .line 880
    goto :goto_14

    .line 881
    :cond_25
    const-string v5, "else {"

    .line 882
    .line 883
    if-eqz v3, :cond_27

    .line 884
    .line 885
    iget-object v3, v14, Lantlr/Alternative;->semPred:Ljava/lang/String;

    .line 886
    .line 887
    if-nez v3, :cond_27

    .line 888
    .line 889
    iget-object v3, v14, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 890
    .line 891
    if-nez v3, :cond_27

    .line 892
    .line 893
    if-nez v9, :cond_26

    .line 894
    .line 895
    invoke-virtual {v0, v12}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 896
    .line 897
    .line 898
    :goto_15
    const/4 v3, 0x0

    .line 899
    goto :goto_16

    .line 900
    :cond_26
    invoke-virtual {v0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 901
    .line 902
    .line 903
    goto :goto_15

    .line 904
    :goto_16
    iput-boolean v3, v2, Lantlr/CSharpBlockFinishingInfo;->needAnErrorClause:Z

    .line 905
    .line 906
    goto :goto_14

    .line 907
    :cond_27
    iget-object v3, v14, Lantlr/Alternative;->semPred:Ljava/lang/String;

    .line 908
    .line 909
    if-eqz v3, :cond_2a

    .line 910
    .line 911
    new-instance v3, Lantlr/ActionTransInfo;

    .line 912
    .line 913
    invoke-direct {v3}, Lantlr/ActionTransInfo;-><init>()V

    .line 914
    .line 915
    .line 916
    iget-object v15, v14, Lantlr/Alternative;->semPred:Ljava/lang/String;

    .line 917
    .line 918
    move-object/from16 v21, v2

    .line 919
    .line 920
    iget v2, v1, Lantlr/GrammarElement;->line:I

    .line 921
    .line 922
    move/from16 v22, v4

    .line 923
    .line 924
    iget-object v4, v0, Lantlr/CSharpCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 925
    .line 926
    invoke-virtual {v0, v15, v2, v4, v3}, Lantlr/CSharpCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 927
    .line 928
    .line 929
    move-result-object v2

    .line 930
    iget-object v3, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 931
    .line 932
    instance-of v4, v3, Lantlr/ParserGrammar;

    .line 933
    .line 934
    const-string v15, "))"

    .line 935
    .line 936
    move-object/from16 v23, v11

    .line 937
    .line 938
    const-string v11, "("

    .line 939
    .line 940
    if-nez v4, :cond_28

    .line 941
    .line 942
    instance-of v4, v3, Lantlr/LexerGrammar;

    .line 943
    .line 944
    if-eqz v4, :cond_29

    .line 945
    .line 946
    :cond_28
    iget-boolean v3, v3, Lantlr/Grammar;->debuggingOutput:Z

    .line 947
    .line 948
    if-eqz v3, :cond_29

    .line 949
    .line 950
    new-instance v3, Ljava/lang/StringBuffer;

    .line 951
    .line 952
    invoke-direct {v3, v11}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 953
    .line 954
    .line 955
    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 956
    .line 957
    .line 958
    const-string v4, "&& fireSemanticPredicateEvaluated(antlr.debug.SemanticPredicateEventArgs.PREDICTING,"

    .line 959
    .line 960
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 961
    .line 962
    .line 963
    iget-object v4, v0, Lantlr/CodeGenerator;->charFormatter:Lantlr/CharFormatter;

    .line 964
    .line 965
    invoke-interface {v4, v2}, Lantlr/CharFormatter;->escapeString(Ljava/lang/String;)Ljava/lang/String;

    .line 966
    .line 967
    .line 968
    move-result-object v4

    .line 969
    invoke-virtual {v0, v4}, Lantlr/CSharpCodeGenerator;->addSemPred(Ljava/lang/String;)I

    .line 970
    .line 971
    .line 972
    move-result v4

    .line 973
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 974
    .line 975
    .line 976
    const-string v4, ","

    .line 977
    .line 978
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 979
    .line 980
    .line 981
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 982
    .line 983
    .line 984
    invoke-virtual {v3, v15}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 985
    .line 986
    .line 987
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 988
    .line 989
    .line 990
    move-result-object v6

    .line 991
    goto :goto_17

    .line 992
    :cond_29
    new-instance v3, Ljava/lang/StringBuffer;

    .line 993
    .line 994
    invoke-direct {v3, v11}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 995
    .line 996
    .line 997
    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 998
    .line 999
    .line 1000
    const-string v4, "&&("

    .line 1001
    .line 1002
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1003
    .line 1004
    .line 1005
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1006
    .line 1007
    .line 1008
    invoke-virtual {v3, v15}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1009
    .line 1010
    .line 1011
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 1012
    .line 1013
    .line 1014
    move-result-object v6

    .line 1015
    goto :goto_17

    .line 1016
    :cond_2a
    move-object/from16 v21, v2

    .line 1017
    .line 1018
    move/from16 v22, v4

    .line 1019
    .line 1020
    move-object/from16 v23, v11

    .line 1021
    .line 1022
    :goto_17
    if-lez v9, :cond_2c

    .line 1023
    .line 1024
    iget-object v2, v14, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 1025
    .line 1026
    if-eqz v2, :cond_2b

    .line 1027
    .line 1028
    invoke-virtual {v0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1029
    .line 1030
    .line 1031
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1032
    .line 1033
    const/4 v3, 0x1

    .line 1034
    add-int/2addr v2, v3

    .line 1035
    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1036
    .line 1037
    iget v2, v0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 1038
    .line 1039
    add-int/2addr v2, v3

    .line 1040
    iput v2, v0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 1041
    .line 1042
    iget-object v2, v14, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 1043
    .line 1044
    invoke-virtual {v0, v2, v6}, Lantlr/CSharpCodeGenerator;->genSynPred(Lantlr/SynPredBlock;Ljava/lang/String;)V

    .line 1045
    .line 1046
    .line 1047
    add-int/lit8 v7, v7, 0x1

    .line 1048
    .line 1049
    goto :goto_18

    .line 1050
    :cond_2b
    new-instance v2, Ljava/lang/StringBuffer;

    .line 1051
    .line 1052
    invoke-direct {v2, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 1053
    .line 1054
    .line 1055
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1056
    .line 1057
    .line 1058
    const-string v3, " {"

    .line 1059
    .line 1060
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1061
    .line 1062
    .line 1063
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 1064
    .line 1065
    .line 1066
    move-result-object v2

    .line 1067
    invoke-virtual {v0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1068
    .line 1069
    .line 1070
    goto :goto_18

    .line 1071
    :cond_2c
    iget-object v2, v14, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 1072
    .line 1073
    if-eqz v2, :cond_2d

    .line 1074
    .line 1075
    invoke-virtual {v0, v2, v6}, Lantlr/CSharpCodeGenerator;->genSynPred(Lantlr/SynPredBlock;Ljava/lang/String;)V

    .line 1076
    .line 1077
    .line 1078
    goto :goto_18

    .line 1079
    :cond_2d
    iget-object v2, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 1080
    .line 1081
    instance-of v2, v2, Lantlr/TreeWalkerGrammar;

    .line 1082
    .line 1083
    if-eqz v2, :cond_2e

    .line 1084
    .line 1085
    const-string v2, "if (_t == null)"

    .line 1086
    .line 1087
    invoke-virtual {v0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1088
    .line 1089
    .line 1090
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1091
    .line 1092
    const/4 v3, 0x1

    .line 1093
    add-int/2addr v2, v3

    .line 1094
    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1095
    .line 1096
    invoke-virtual {v0, v10}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1097
    .line 1098
    .line 1099
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1100
    .line 1101
    sub-int/2addr v2, v3

    .line 1102
    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1103
    .line 1104
    :cond_2e
    new-instance v2, Ljava/lang/StringBuffer;

    .line 1105
    .line 1106
    invoke-direct {v2, v13}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 1107
    .line 1108
    .line 1109
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1110
    .line 1111
    .line 1112
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 1113
    .line 1114
    .line 1115
    move-result-object v2

    .line 1116
    invoke-virtual {v0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1117
    .line 1118
    .line 1119
    invoke-virtual {v0, v12}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1120
    .line 1121
    .line 1122
    :goto_18
    iget v2, v0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 1123
    .line 1124
    const/4 v3, 0x1

    .line 1125
    add-int/2addr v2, v3

    .line 1126
    iput v2, v0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 1127
    .line 1128
    add-int/lit8 v9, v9, 0x1

    .line 1129
    .line 1130
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1131
    .line 1132
    add-int/2addr v2, v3

    .line 1133
    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1134
    .line 1135
    invoke-virtual {v0, v14, v1}, Lantlr/CSharpCodeGenerator;->genAlt(Lantlr/Alternative;Lantlr/AlternativeBlock;)V

    .line 1136
    .line 1137
    .line 1138
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1139
    .line 1140
    sub-int/2addr v2, v3

    .line 1141
    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1142
    .line 1143
    iget v2, v0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 1144
    .line 1145
    add-int/lit8 v4, v2, -0x1

    .line 1146
    .line 1147
    iput v4, v0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 1148
    .line 1149
    iget v4, v0, Lantlr/CSharpCodeGenerator;->saveIndexCreateLevel:I

    .line 1150
    .line 1151
    if-ne v2, v4, :cond_2f

    .line 1152
    .line 1153
    const/4 v2, 0x0

    .line 1154
    iput v2, v0, Lantlr/CSharpCodeGenerator;->saveIndexCreateLevel:I

    .line 1155
    .line 1156
    :goto_19
    move-object/from16 v4, v23

    .line 1157
    .line 1158
    goto :goto_1a

    .line 1159
    :cond_2f
    const/4 v2, 0x0

    .line 1160
    goto :goto_19

    .line 1161
    :goto_1a
    invoke-virtual {v0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1162
    .line 1163
    .line 1164
    :goto_1b
    add-int/lit8 v5, v22, 0x1

    .line 1165
    .line 1166
    move-object v11, v4

    .line 1167
    move v4, v5

    .line 1168
    move/from16 v3, v17

    .line 1169
    .line 1170
    move/from16 v6, v18

    .line 1171
    .line 1172
    move-object/from16 v8, v19

    .line 1173
    .line 1174
    move/from16 v13, v20

    .line 1175
    .line 1176
    move-object/from16 v2, v21

    .line 1177
    .line 1178
    move/from16 v5, p2

    .line 1179
    .line 1180
    goto/16 :goto_e

    .line 1181
    .line 1182
    :cond_30
    move-object/from16 v21, v2

    .line 1183
    .line 1184
    move/from16 v17, v3

    .line 1185
    .line 1186
    move/from16 v18, v6

    .line 1187
    .line 1188
    move-object/from16 v19, v8

    .line 1189
    .line 1190
    const/4 v2, 0x0

    .line 1191
    const/4 v3, 0x1

    .line 1192
    invoke-virtual {v1, v7}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 1193
    .line 1194
    .line 1195
    move-result-object v4

    .line 1196
    invoke-static {v4}, Lantlr/CSharpCodeGenerator;->suitableForCaseExpression(Lantlr/Alternative;)Z

    .line 1197
    .line 1198
    .line 1199
    move-result v4

    .line 1200
    if-eqz v4, :cond_31

    .line 1201
    .line 1202
    add-int/lit8 v9, v9, 0x1

    .line 1203
    .line 1204
    :cond_31
    add-int/lit8 v7, v7, 0x1

    .line 1205
    .line 1206
    move/from16 v3, v17

    .line 1207
    .line 1208
    move/from16 v6, v18

    .line 1209
    .line 1210
    move-object/from16 v8, v19

    .line 1211
    .line 1212
    move-object/from16 v2, v21

    .line 1213
    .line 1214
    const/4 v4, 0x1

    .line 1215
    const/4 v5, 0x0

    .line 1216
    goto/16 :goto_3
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
    const-string v1, ".cs\"$"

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
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public genInitFactory(Lantlr/Grammar;)V
    .locals 6

    .line 1
    iget-boolean v0, p1, Lantlr/Grammar;->buildAST:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const-string v0, "static public void initializeASTFactory( ASTFactory factory )"

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v0, "{"

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 16
    .line 17
    add-int/lit8 v0, v0, 0x1

    .line 18
    .line 19
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 20
    .line 21
    new-instance v0, Ljava/lang/StringBuffer;

    .line 22
    .line 23
    const-string v1, "factory.setMaxNodeType("

    .line 24
    .line 25
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v1, p1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 29
    .line 30
    invoke-interface {v1}, Lantlr/TokenManager;->maxTokenType()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 35
    .line 36
    .line 37
    const-string v1, ");"

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 50
    .line 51
    invoke-interface {v0}, Lantlr/TokenManager;->getVocabulary()Lantlr/collections/impl/Vector;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const/4 v1, 0x0

    .line 56
    :goto_0
    invoke-virtual {v0}, Lantlr/collections/impl/Vector;->size()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-lt v1, v2, :cond_0

    .line 61
    .line 62
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 63
    .line 64
    add-int/lit8 p1, p1, -0x1

    .line 65
    .line 66
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 67
    .line 68
    const-string p1, "}"

    .line 69
    .line 70
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_0
    invoke-virtual {v0, v1}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    check-cast v2, Ljava/lang/String;

    .line 79
    .line 80
    if-eqz v2, :cond_1

    .line 81
    .line 82
    iget-object v3, p1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 83
    .line 84
    invoke-interface {v3, v2}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    if-eqz v3, :cond_1

    .line 89
    .line 90
    invoke-virtual {v3}, Lantlr/TokenSymbol;->getASTNodeType()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    if-eqz v4, :cond_1

    .line 95
    .line 96
    new-instance v4, Ljava/lang/StringBuffer;

    .line 97
    .line 98
    const-string v5, "factory.setTokenTypeASTNodeType("

    .line 99
    .line 100
    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 104
    .line 105
    .line 106
    const-string v2, ", \""

    .line 107
    .line 108
    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v3}, Lantlr/TokenSymbol;->getASTNodeType()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 116
    .line 117
    .line 118
    const-string v2, "\");"

    .line 119
    .line 120
    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_2
    :goto_1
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
    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->genMatchUsingAtomText(Lantlr/GrammarAtom;)V

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->genMatchUsingAtomTokenType(Lantlr/GrammarAtom;)V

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
    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->genMatchUsingAtomText(Lantlr/GrammarAtom;)V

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
    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->genMatchUsingAtomText(Lantlr/GrammarAtom;)V

    goto :goto_0

    .line 12
    :cond_4
    instance-of v0, p1, Lantlr/WildcardElement;

    if-eqz v0, :cond_5

    .line 13
    check-cast p1, Lantlr/WildcardElement;

    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->gen(Lantlr/WildcardElement;)V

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
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    instance-of v1, v0, Lantlr/TreeWalkerGrammar;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    iget-boolean v1, p0, Lantlr/CSharpCodeGenerator;->usingCustomAST:Z

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    const-string v1, "(AST)_t,"

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string v1, "_t,"

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const-string v1, ""

    .line 18
    .line 19
    :goto_0
    instance-of v0, v0, Lantlr/LexerGrammar;

    .line 20
    .line 21
    const/4 v2, 0x3

    .line 22
    if-eqz v0, :cond_3

    .line 23
    .line 24
    iget-boolean v0, p0, Lantlr/CSharpCodeGenerator;->saveText:Z

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-ne v0, v2, :cond_3

    .line 33
    .line 34
    :cond_2
    invoke-direct {p0}, Lantlr/CSharpCodeGenerator;->declareSaveIndexVariableIfNeeded()V

    .line 35
    .line 36
    .line 37
    const-string v0, "_saveIndex = text.Length;"

    .line 38
    .line 39
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :cond_3
    iget-boolean v0, p1, Lantlr/GrammarAtom;->not:Z

    .line 43
    .line 44
    if-eqz v0, :cond_4

    .line 45
    .line 46
    const-string v0, "matchNot("

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_4
    const-string v0, "match("

    .line 50
    .line 51
    :goto_1
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p1, Lantlr/GrammarAtom;->atomText:Ljava/lang/String;

    .line 58
    .line 59
    const-string v1, "EOF"

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_5

    .line 66
    .line 67
    const-string v0, "Token.EOF_TYPE"

    .line 68
    .line 69
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_5
    iget-object v0, p1, Lantlr/GrammarAtom;->atomText:Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :goto_2
    const-string v0, ");"

    .line 79
    .line 80
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->_println(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 84
    .line 85
    instance-of v0, v0, Lantlr/LexerGrammar;

    .line 86
    .line 87
    if-eqz v0, :cond_7

    .line 88
    .line 89
    iget-boolean v0, p0, Lantlr/CSharpCodeGenerator;->saveText:Z

    .line 90
    .line 91
    if-eqz v0, :cond_6

    .line 92
    .line 93
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-ne p1, v2, :cond_7

    .line 98
    .line 99
    :cond_6
    invoke-direct {p0}, Lantlr/CSharpCodeGenerator;->declareSaveIndexVariableIfNeeded()V

    .line 100
    .line 101
    .line 102
    const-string p1, "text.Length = _saveIndex;"

    .line 103
    .line 104
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    :cond_7
    return-void
.end method

.method public genMatchUsingAtomTokenType(Lantlr/GrammarAtom;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    instance-of v0, v0, Lantlr/TreeWalkerGrammar;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-boolean v0, p0, Lantlr/CSharpCodeGenerator;->usingCustomAST:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const-string v0, "(AST)_t,"

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string v0, "_t,"

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const-string v0, ""

    .line 18
    .line 19
    :goto_0
    new-instance v1, Ljava/lang/StringBuffer;

    .line 20
    .line 21
    invoke-direct {v1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getType()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    invoke-direct {p0, v0}, Lantlr/CSharpCodeGenerator;->getValueString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    new-instance v1, Ljava/lang/StringBuffer;

    .line 40
    .line 41
    iget-boolean p1, p1, Lantlr/GrammarAtom;->not:Z

    .line 42
    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    const-string p1, "matchNot("

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    const-string p1, "match("

    .line 49
    .line 50
    :goto_1
    invoke-direct {v1, p1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 54
    .line 55
    .line 56
    const-string p1, ");"

    .line 57
    .line 58
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public genNextToken()V
    .locals 15

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 4
    .line 5
    iget-object v2, v2, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    .line 6
    .line 7
    invoke-virtual {v2}, Lantlr/collections/impl/Vector;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const-string v3, "override public IToken nextToken()\t\t\t//throws TokenStreamException"

    .line 12
    .line 13
    const-string v4, ""

    .line 14
    .line 15
    const-string v5, "{"

    .line 16
    .line 17
    const-string v6, "}"

    .line 18
    .line 19
    const/4 v7, 0x1

    .line 20
    if-lt v1, v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 32
    .line 33
    add-int/2addr v0, v7

    .line 34
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 35
    .line 36
    const-string v0, "try"

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 45
    .line 46
    add-int/2addr v0, v7

    .line 47
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 48
    .line 49
    const-string v0, "uponEOF();"

    .line 50
    .line 51
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 55
    .line 56
    sub-int/2addr v0, v7

    .line 57
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 58
    .line 59
    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    const-string v0, "catch(CharStreamIOException csioe)"

    .line 63
    .line 64
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 71
    .line 72
    add-int/2addr v0, v7

    .line 73
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 74
    .line 75
    const-string v0, "throw new TokenStreamIOException(csioe.io);"

    .line 76
    .line 77
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 81
    .line 82
    sub-int/2addr v0, v7

    .line 83
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 84
    .line 85
    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    const-string v0, "catch(CharStreamException cse)"

    .line 89
    .line 90
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 97
    .line 98
    add-int/2addr v0, v7

    .line 99
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 100
    .line 101
    const-string v0, "throw new TokenStreamException(cse.Message);"

    .line 102
    .line 103
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 107
    .line 108
    sub-int/2addr v0, v7

    .line 109
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 110
    .line 111
    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    const-string v0, "return new CommonToken(Token.EOF_TYPE, \"\");"

    .line 115
    .line 116
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 120
    .line 121
    sub-int/2addr v0, v7

    .line 122
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 123
    .line 124
    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    return-void

    .line 131
    :cond_0
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 132
    .line 133
    iget-object v2, v2, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    .line 134
    .line 135
    invoke-virtual {v2, v1}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    check-cast v2, Lantlr/RuleSymbol;

    .line 140
    .line 141
    invoke-virtual {v2}, Lantlr/RuleSymbol;->isDefined()Z

    .line 142
    .line 143
    .line 144
    move-result v8

    .line 145
    if-eqz v8, :cond_f

    .line 146
    .line 147
    iget-object v2, v2, Lantlr/RuleSymbol;->access:Ljava/lang/String;

    .line 148
    .line 149
    const-string v8, "public"

    .line 150
    .line 151
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    if-eqz v2, :cond_f

    .line 156
    .line 157
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 158
    .line 159
    iget-object v2, v1, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    .line 160
    .line 161
    const-string v9, "nextToken"

    .line 162
    .line 163
    invoke-static {v1, v2, v9}, Lantlr/MakeGrammar;->createNextTokenRule(Lantlr/Grammar;Lantlr/collections/impl/Vector;Ljava/lang/String;)Lantlr/RuleBlock;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    new-instance v1, Lantlr/RuleSymbol;

    .line 168
    .line 169
    const-string v9, "mnextToken"

    .line 170
    .line 171
    invoke-direct {v1, v9}, Lantlr/RuleSymbol;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v1}, Lantlr/RuleSymbol;->setDefined()V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v1, v2}, Lantlr/RuleSymbol;->setBlock(Lantlr/RuleBlock;)V

    .line 178
    .line 179
    .line 180
    const-string v9, "private"

    .line 181
    .line 182
    iput-object v9, v1, Lantlr/RuleSymbol;->access:Ljava/lang/String;

    .line 183
    .line 184
    iget-object v9, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 185
    .line 186
    invoke-virtual {v9, v1}, Lantlr/Grammar;->define(Lantlr/RuleSymbol;)V

    .line 187
    .line 188
    .line 189
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 190
    .line 191
    iget-object v1, v1, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    .line 192
    .line 193
    invoke-interface {v1, v2}, Lantlr/LLkGrammarAnalyzer;->deterministic(Lantlr/AlternativeBlock;)Z

    .line 194
    .line 195
    .line 196
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 197
    .line 198
    move-object v9, v1

    .line 199
    check-cast v9, Lantlr/LexerGrammar;

    .line 200
    .line 201
    iget-boolean v9, v9, Lantlr/LexerGrammar;->filterMode:Z

    .line 202
    .line 203
    if-eqz v9, :cond_1

    .line 204
    .line 205
    check-cast v1, Lantlr/LexerGrammar;

    .line 206
    .line 207
    iget-object v1, v1, Lantlr/LexerGrammar;->filterRule:Ljava/lang/String;

    .line 208
    .line 209
    :goto_1
    move-object v9, v1

    .line 210
    goto :goto_2

    .line 211
    :cond_1
    const/4 v1, 0x0

    .line 212
    goto :goto_1

    .line 213
    :goto_2
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 223
    .line 224
    add-int/2addr v1, v7

    .line 225
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 226
    .line 227
    iput v7, p0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 228
    .line 229
    iput v0, p0, Lantlr/CSharpCodeGenerator;->saveIndexCreateLevel:I

    .line 230
    .line 231
    const-string v1, "IToken theRetToken = null;"

    .line 232
    .line 233
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    const-string v1, "tryAgain:"

    .line 237
    .line 238
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->_println(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    const-string v1, "for (;;)"

    .line 242
    .line 243
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 250
    .line 251
    add-int/2addr v1, v7

    .line 252
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 253
    .line 254
    const-string v1, "IToken _token = null;"

    .line 255
    .line 256
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    const-string v1, "int _ttype = Token.INVALID_TYPE;"

    .line 260
    .line 261
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 265
    .line 266
    check-cast v1, Lantlr/LexerGrammar;

    .line 267
    .line 268
    iget-boolean v1, v1, Lantlr/LexerGrammar;->filterMode:Z

    .line 269
    .line 270
    if-eqz v1, :cond_5

    .line 271
    .line 272
    const-string v1, "setCommitToPath(false);"

    .line 273
    .line 274
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    if-eqz v9, :cond_5

    .line 278
    .line 279
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 280
    .line 281
    invoke-static {v9}, Lantlr/CodeGenerator;->encodeLexerRuleName(Ljava/lang/String;)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v3

    .line 285
    invoke-virtual {v1, v3}, Lantlr/Grammar;->isDefined(Ljava/lang/String;)Z

    .line 286
    .line 287
    .line 288
    move-result v1

    .line 289
    const-string v3, " does not exist in this lexer"

    .line 290
    .line 291
    const-string v10, "Filter rule "

    .line 292
    .line 293
    if-nez v1, :cond_2

    .line 294
    .line 295
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 296
    .line 297
    iget-object v1, v1, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 298
    .line 299
    new-instance v8, Ljava/lang/StringBuffer;

    .line 300
    .line 301
    invoke-direct {v8, v10}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 305
    .line 306
    .line 307
    invoke-virtual {v8, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 308
    .line 309
    .line 310
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v3

    .line 314
    invoke-virtual {v1, v3}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    goto :goto_3

    .line 318
    :cond_2
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 319
    .line 320
    invoke-static {v9}, Lantlr/CodeGenerator;->encodeLexerRuleName(Ljava/lang/String;)Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v11

    .line 324
    invoke-virtual {v1, v11}, Lantlr/Grammar;->getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    check-cast v1, Lantlr/RuleSymbol;

    .line 329
    .line 330
    invoke-virtual {v1}, Lantlr/RuleSymbol;->isDefined()Z

    .line 331
    .line 332
    .line 333
    move-result v11

    .line 334
    if-nez v11, :cond_3

    .line 335
    .line 336
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 337
    .line 338
    iget-object v1, v1, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 339
    .line 340
    new-instance v8, Ljava/lang/StringBuffer;

    .line 341
    .line 342
    invoke-direct {v8, v10}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 346
    .line 347
    .line 348
    invoke-virtual {v8, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 349
    .line 350
    .line 351
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v3

    .line 355
    invoke-virtual {v1, v3}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    goto :goto_3

    .line 359
    :cond_3
    iget-object v1, v1, Lantlr/RuleSymbol;->access:Ljava/lang/String;

    .line 360
    .line 361
    invoke-virtual {v1, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 362
    .line 363
    .line 364
    move-result v1

    .line 365
    if-eqz v1, :cond_4

    .line 366
    .line 367
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 368
    .line 369
    iget-object v1, v1, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 370
    .line 371
    new-instance v3, Ljava/lang/StringBuffer;

    .line 372
    .line 373
    invoke-direct {v3, v10}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    invoke-virtual {v3, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 377
    .line 378
    .line 379
    const-string v8, " must be protected"

    .line 380
    .line 381
    invoke-virtual {v3, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 382
    .line 383
    .line 384
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 385
    .line 386
    .line 387
    move-result-object v3

    .line 388
    invoke-virtual {v1, v3}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 389
    .line 390
    .line 391
    :cond_4
    :goto_3
    const-string v1, "int _m;"

    .line 392
    .line 393
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 394
    .line 395
    .line 396
    const-string v1, "_m = mark();"

    .line 397
    .line 398
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    :cond_5
    const-string v3, "resetText();"

    .line 402
    .line 403
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 404
    .line 405
    .line 406
    const-string v1, "try     // for char stream error handling"

    .line 407
    .line 408
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 409
    .line 410
    .line 411
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 412
    .line 413
    .line 414
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 415
    .line 416
    add-int/2addr v1, v7

    .line 417
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 418
    .line 419
    const-string v1, "try     // for lexical error handling"

    .line 420
    .line 421
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 425
    .line 426
    .line 427
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 428
    .line 429
    add-int/2addr v1, v7

    .line 430
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 431
    .line 432
    const/4 v1, 0x0

    .line 433
    :goto_4
    invoke-virtual {v2}, Lantlr/AlternativeBlock;->getAlternatives()Lantlr/collections/impl/Vector;

    .line 434
    .line 435
    .line 436
    move-result-object v8

    .line 437
    invoke-virtual {v8}, Lantlr/collections/impl/Vector;->size()I

    .line 438
    .line 439
    .line 440
    move-result v8

    .line 441
    if-lt v1, v8, :cond_d

    .line 442
    .line 443
    const-string v1, "line.separator"

    .line 444
    .line 445
    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 446
    .line 447
    .line 448
    move-result-object v1

    .line 449
    invoke-virtual {p0, v2, v0}, Lantlr/CSharpCodeGenerator;->genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/CSharpBlockFinishingInfo;

    .line 450
    .line 451
    .line 452
    move-result-object v0

    .line 453
    new-instance v8, Ljava/lang/StringBuffer;

    .line 454
    .line 455
    const-string v10, "if (cached_LA1==EOF_CHAR) { uponEOF(); returnToken_ = makeToken(Token.EOF_TYPE); }"

    .line 456
    .line 457
    invoke-direct {v8, v10}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 458
    .line 459
    .line 460
    invoke-virtual {v8, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 461
    .line 462
    .line 463
    const-string v10, "\t\t\t\t"

    .line 464
    .line 465
    invoke-virtual {v8, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 466
    .line 467
    .line 468
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 469
    .line 470
    .line 471
    move-result-object v8

    .line 472
    iget-object v10, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 473
    .line 474
    check-cast v10, Lantlr/LexerGrammar;

    .line 475
    .line 476
    iget-boolean v10, v10, Lantlr/LexerGrammar;->filterMode:Z

    .line 477
    .line 478
    const-string v11, "(false);}"

    .line 479
    .line 480
    if-eqz v10, :cond_7

    .line 481
    .line 482
    const-string v10, "\t\t\t\t}"

    .line 483
    .line 484
    const-string v12, "\t\t\t\t\tgoto tryAgain;"

    .line 485
    .line 486
    if-nez v9, :cond_6

    .line 487
    .line 488
    new-instance v1, Ljava/lang/StringBuffer;

    .line 489
    .line 490
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 491
    .line 492
    .line 493
    move-result-object v8

    .line 494
    invoke-direct {v1, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 495
    .line 496
    .line 497
    const-string v8, "\t\t\t\telse"

    .line 498
    .line 499
    invoke-virtual {v1, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 500
    .line 501
    .line 502
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 503
    .line 504
    .line 505
    move-result-object v1

    .line 506
    new-instance v8, Ljava/lang/StringBuffer;

    .line 507
    .line 508
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 509
    .line 510
    .line 511
    move-result-object v1

    .line 512
    invoke-direct {v8, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 513
    .line 514
    .line 515
    const-string v1, "\t\t\t\t{"

    .line 516
    .line 517
    invoke-virtual {v8, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 518
    .line 519
    .line 520
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 521
    .line 522
    .line 523
    move-result-object v1

    .line 524
    new-instance v8, Ljava/lang/StringBuffer;

    .line 525
    .line 526
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 527
    .line 528
    .line 529
    move-result-object v1

    .line 530
    invoke-direct {v8, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 531
    .line 532
    .line 533
    const-string v1, "\t\t\t\t\tconsume();"

    .line 534
    .line 535
    invoke-virtual {v8, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 536
    .line 537
    .line 538
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 539
    .line 540
    .line 541
    move-result-object v1

    .line 542
    new-instance v8, Ljava/lang/StringBuffer;

    .line 543
    .line 544
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 545
    .line 546
    .line 547
    move-result-object v1

    .line 548
    invoke-direct {v8, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 549
    .line 550
    .line 551
    invoke-virtual {v8, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 552
    .line 553
    .line 554
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 555
    .line 556
    .line 557
    move-result-object v1

    .line 558
    new-instance v8, Ljava/lang/StringBuffer;

    .line 559
    .line 560
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 561
    .line 562
    .line 563
    move-result-object v1

    .line 564
    invoke-direct {v8, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 565
    .line 566
    .line 567
    invoke-virtual {v8, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 568
    .line 569
    .line 570
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 571
    .line 572
    .line 573
    move-result-object v1

    .line 574
    goto/16 :goto_5

    .line 575
    .line 576
    :cond_6
    new-instance v13, Ljava/lang/StringBuffer;

    .line 577
    .line 578
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 579
    .line 580
    .line 581
    move-result-object v8

    .line 582
    invoke-direct {v13, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 583
    .line 584
    .line 585
    const-string v8, "\t\t\t\t\telse"

    .line 586
    .line 587
    invoke-virtual {v13, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 588
    .line 589
    .line 590
    invoke-virtual {v13, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 591
    .line 592
    .line 593
    const-string v8, "\t\t\t\t\t{"

    .line 594
    .line 595
    invoke-virtual {v13, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 596
    .line 597
    .line 598
    invoke-virtual {v13, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 599
    .line 600
    .line 601
    const-string v14, "\t\t\t\t\tcommit();"

    .line 602
    .line 603
    invoke-virtual {v13, v14}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 604
    .line 605
    .line 606
    invoke-virtual {v13, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 607
    .line 608
    .line 609
    const-string v14, "\t\t\t\t\ttry {m"

    .line 610
    .line 611
    invoke-virtual {v13, v14}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 612
    .line 613
    .line 614
    invoke-virtual {v13, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 615
    .line 616
    .line 617
    invoke-virtual {v13, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 618
    .line 619
    .line 620
    invoke-virtual {v13, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 621
    .line 622
    .line 623
    const-string v14, "\t\t\t\t\tcatch(RecognitionException e)"

    .line 624
    .line 625
    invoke-virtual {v13, v14}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 626
    .line 627
    .line 628
    invoke-virtual {v13, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 629
    .line 630
    .line 631
    invoke-virtual {v13, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 632
    .line 633
    .line 634
    invoke-virtual {v13, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 635
    .line 636
    .line 637
    const-string v8, "\t\t\t\t\t\t// catastrophic failure"

    .line 638
    .line 639
    invoke-virtual {v13, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 640
    .line 641
    .line 642
    invoke-virtual {v13, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 643
    .line 644
    .line 645
    const-string v8, "\t\t\t\t\t\treportError(e);"

    .line 646
    .line 647
    invoke-virtual {v13, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 648
    .line 649
    .line 650
    invoke-virtual {v13, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 651
    .line 652
    .line 653
    const-string v8, "\t\t\t\t\t\tconsume();"

    .line 654
    .line 655
    invoke-virtual {v13, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 656
    .line 657
    .line 658
    invoke-virtual {v13, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 659
    .line 660
    .line 661
    const-string v8, "\t\t\t\t\t}"

    .line 662
    .line 663
    invoke-virtual {v13, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 664
    .line 665
    .line 666
    invoke-virtual {v13, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 667
    .line 668
    .line 669
    invoke-virtual {v13, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 670
    .line 671
    .line 672
    invoke-virtual {v13, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 673
    .line 674
    .line 675
    invoke-virtual {v13, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 676
    .line 677
    .line 678
    invoke-virtual {v13}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 679
    .line 680
    .line 681
    move-result-object v1

    .line 682
    goto :goto_5

    .line 683
    :cond_7
    new-instance v1, Ljava/lang/StringBuffer;

    .line 684
    .line 685
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 686
    .line 687
    .line 688
    move-result-object v8

    .line 689
    invoke-direct {v1, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 690
    .line 691
    .line 692
    const-string v8, "else {"

    .line 693
    .line 694
    invoke-virtual {v1, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 695
    .line 696
    .line 697
    iget-object v8, p0, Lantlr/CSharpCodeGenerator;->throwNoViable:Ljava/lang/String;

    .line 698
    .line 699
    invoke-virtual {v1, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 700
    .line 701
    .line 702
    invoke-virtual {v1, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 703
    .line 704
    .line 705
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 706
    .line 707
    .line 708
    move-result-object v1

    .line 709
    :goto_5
    invoke-direct {p0, v0, v1}, Lantlr/CSharpCodeGenerator;->genBlockFinish(Lantlr/CSharpBlockFinishingInfo;Ljava/lang/String;)V

    .line 710
    .line 711
    .line 712
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 713
    .line 714
    check-cast v0, Lantlr/LexerGrammar;

    .line 715
    .line 716
    iget-boolean v0, v0, Lantlr/LexerGrammar;->filterMode:Z

    .line 717
    .line 718
    if-eqz v0, :cond_8

    .line 719
    .line 720
    if-eqz v9, :cond_8

    .line 721
    .line 722
    const-string v0, "commit();"

    .line 723
    .line 724
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 725
    .line 726
    .line 727
    :cond_8
    const-string v0, "if ( null==returnToken_ ) goto tryAgain; // found SKIP token"

    .line 728
    .line 729
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 730
    .line 731
    .line 732
    const-string v0, "_ttype = returnToken_.Type;"

    .line 733
    .line 734
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 735
    .line 736
    .line 737
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 738
    .line 739
    check-cast v0, Lantlr/LexerGrammar;

    .line 740
    .line 741
    invoke-virtual {v0}, Lantlr/LexerGrammar;->getTestLiterals()Z

    .line 742
    .line 743
    .line 744
    move-result v0

    .line 745
    if-eqz v0, :cond_9

    .line 746
    .line 747
    invoke-direct {p0}, Lantlr/CSharpCodeGenerator;->genLiteralsTest()V

    .line 748
    .line 749
    .line 750
    :cond_9
    const-string v0, "returnToken_.Type = _ttype;"

    .line 751
    .line 752
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 753
    .line 754
    .line 755
    const-string v0, "return returnToken_;"

    .line 756
    .line 757
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 758
    .line 759
    .line 760
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 761
    .line 762
    sub-int/2addr v0, v7

    .line 763
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 764
    .line 765
    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 766
    .line 767
    .line 768
    const-string v0, "catch (RecognitionException e) {"

    .line 769
    .line 770
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 771
    .line 772
    .line 773
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 774
    .line 775
    add-int/2addr v0, v7

    .line 776
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 777
    .line 778
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 779
    .line 780
    check-cast v0, Lantlr/LexerGrammar;

    .line 781
    .line 782
    iget-boolean v0, v0, Lantlr/LexerGrammar;->filterMode:Z

    .line 783
    .line 784
    const-string v1, "consume();"

    .line 785
    .line 786
    if-eqz v0, :cond_b

    .line 787
    .line 788
    const-string v0, "if (!getCommitToPath())"

    .line 789
    .line 790
    if-nez v9, :cond_a

    .line 791
    .line 792
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 793
    .line 794
    .line 795
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 796
    .line 797
    .line 798
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 799
    .line 800
    add-int/2addr v0, v7

    .line 801
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 802
    .line 803
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 804
    .line 805
    .line 806
    const-string v0, "goto tryAgain;"

    .line 807
    .line 808
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 809
    .line 810
    .line 811
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 812
    .line 813
    sub-int/2addr v0, v7

    .line 814
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 815
    .line 816
    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 817
    .line 818
    .line 819
    goto :goto_6

    .line 820
    :cond_a
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 821
    .line 822
    .line 823
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 824
    .line 825
    .line 826
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 827
    .line 828
    add-int/2addr v0, v7

    .line 829
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 830
    .line 831
    const-string v0, "rewind(_m);"

    .line 832
    .line 833
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 834
    .line 835
    .line 836
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 837
    .line 838
    .line 839
    new-instance v0, Ljava/lang/StringBuffer;

    .line 840
    .line 841
    const-string v3, "try {m"

    .line 842
    .line 843
    invoke-direct {v0, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 844
    .line 845
    .line 846
    invoke-virtual {v0, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 847
    .line 848
    .line 849
    invoke-virtual {v0, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 850
    .line 851
    .line 852
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 853
    .line 854
    .line 855
    move-result-object v0

    .line 856
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 857
    .line 858
    .line 859
    const-string v0, "catch(RecognitionException ee) {"

    .line 860
    .line 861
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 862
    .line 863
    .line 864
    const-string v0, "\t// horrendous failure: error in filter rule"

    .line 865
    .line 866
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 867
    .line 868
    .line 869
    const-string v0, "\treportError(ee);"

    .line 870
    .line 871
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 872
    .line 873
    .line 874
    const-string v0, "\tconsume();"

    .line 875
    .line 876
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 877
    .line 878
    .line 879
    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 880
    .line 881
    .line 882
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 883
    .line 884
    sub-int/2addr v0, v7

    .line 885
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 886
    .line 887
    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 888
    .line 889
    .line 890
    const-string v0, "else"

    .line 891
    .line 892
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 893
    .line 894
    .line 895
    :cond_b
    :goto_6
    invoke-virtual {v2}, Lantlr/RuleBlock;->getDefaultErrorHandler()Z

    .line 896
    .line 897
    .line 898
    move-result v0

    .line 899
    if-eqz v0, :cond_c

    .line 900
    .line 901
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 902
    .line 903
    .line 904
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 905
    .line 906
    add-int/2addr v0, v7

    .line 907
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 908
    .line 909
    const-string v0, "reportError(e);"

    .line 910
    .line 911
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 912
    .line 913
    .line 914
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 915
    .line 916
    .line 917
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 918
    .line 919
    sub-int/2addr v0, v7

    .line 920
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 921
    .line 922
    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 923
    .line 924
    .line 925
    goto :goto_7

    .line 926
    :cond_c
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 927
    .line 928
    add-int/2addr v0, v7

    .line 929
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 930
    .line 931
    const-string v0, "throw new TokenStreamRecognitionException(e);"

    .line 932
    .line 933
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 934
    .line 935
    .line 936
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 937
    .line 938
    sub-int/2addr v0, v7

    .line 939
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 940
    .line 941
    :goto_7
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 942
    .line 943
    sub-int/2addr v0, v7

    .line 944
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 945
    .line 946
    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 947
    .line 948
    .line 949
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 950
    .line 951
    sub-int/2addr v0, v7

    .line 952
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 953
    .line 954
    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 955
    .line 956
    .line 957
    const-string v0, "catch (CharStreamException cse) {"

    .line 958
    .line 959
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 960
    .line 961
    .line 962
    const-string v0, "\tif ( cse is CharStreamIOException ) {"

    .line 963
    .line 964
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 965
    .line 966
    .line 967
    const-string v0, "\t\tthrow new TokenStreamIOException(((CharStreamIOException)cse).io);"

    .line 968
    .line 969
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 970
    .line 971
    .line 972
    const-string v0, "\t}"

    .line 973
    .line 974
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 975
    .line 976
    .line 977
    const-string v1, "\telse {"

    .line 978
    .line 979
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 980
    .line 981
    .line 982
    const-string v1, "\t\tthrow new TokenStreamException(cse.Message);"

    .line 983
    .line 984
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 985
    .line 986
    .line 987
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 988
    .line 989
    .line 990
    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 991
    .line 992
    .line 993
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 994
    .line 995
    sub-int/2addr v0, v7

    .line 996
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 997
    .line 998
    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 999
    .line 1000
    .line 1001
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 1002
    .line 1003
    sub-int/2addr v0, v7

    .line 1004
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 1005
    .line 1006
    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1007
    .line 1008
    .line 1009
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1010
    .line 1011
    .line 1012
    return-void

    .line 1013
    :cond_d
    invoke-virtual {v2, v1}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 1014
    .line 1015
    .line 1016
    move-result-object v8

    .line 1017
    iget-object v10, v8, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    .line 1018
    .line 1019
    aget-object v10, v10, v7

    .line 1020
    .line 1021
    invoke-virtual {v10}, Lantlr/Lookahead;->containsEpsilon()Z

    .line 1022
    .line 1023
    .line 1024
    move-result v10

    .line 1025
    if-eqz v10, :cond_e

    .line 1026
    .line 1027
    iget-object v8, v8, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 1028
    .line 1029
    check-cast v8, Lantlr/RuleRefElement;

    .line 1030
    .line 1031
    iget-object v8, v8, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 1032
    .line 1033
    invoke-static {v8}, Lantlr/CodeGenerator;->decodeLexerRuleName(Ljava/lang/String;)Ljava/lang/String;

    .line 1034
    .line 1035
    .line 1036
    move-result-object v8

    .line 1037
    iget-object v10, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 1038
    .line 1039
    new-instance v11, Ljava/lang/StringBuffer;

    .line 1040
    .line 1041
    const-string v12, "public lexical rule "

    .line 1042
    .line 1043
    invoke-direct {v11, v12}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 1044
    .line 1045
    .line 1046
    invoke-virtual {v11, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1047
    .line 1048
    .line 1049
    const-string v8, " is optional (can match \"nothing\")"

    .line 1050
    .line 1051
    invoke-virtual {v11, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1052
    .line 1053
    .line 1054
    invoke-virtual {v11}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 1055
    .line 1056
    .line 1057
    move-result-object v8

    .line 1058
    invoke-virtual {v10, v8}, Lantlr/Tool;->warning(Ljava/lang/String;)V

    .line 1059
    .line 1060
    .line 1061
    :cond_e
    add-int/lit8 v1, v1, 0x1

    .line 1062
    .line 1063
    goto/16 :goto_4

    .line 1064
    .line 1065
    :cond_f
    add-int/lit8 v1, v1, 0x1

    .line 1066
    .line 1067
    goto/16 :goto_0
.end method

.method public genRule(Lantlr/RuleSymbol;ZILantlr/TokenManager;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 9
    .line 10
    iget-boolean v4, v0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    .line 11
    .line 12
    const-string v5, ")"

    .line 13
    .line 14
    if-eqz v4, :cond_0

    .line 15
    .line 16
    sget-object v4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 17
    .line 18
    new-instance v6, Ljava/lang/StringBuffer;

    .line 19
    .line 20
    const-string v7, "genRule("

    .line 21
    .line 22
    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v7

    .line 29
    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v6, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    invoke-virtual {v4, v6}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    invoke-virtual/range {p1 .. p1}, Lantlr/RuleSymbol;->isDefined()Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-nez v4, :cond_1

    .line 47
    .line 48
    iget-object v2, v0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 49
    .line 50
    new-instance v3, Ljava/lang/StringBuffer;

    .line 51
    .line 52
    const-string v4, "undefined rule: "

    .line 53
    .line 54
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v2, v1}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_1
    invoke-virtual/range {p1 .. p1}, Lantlr/RuleSymbol;->getBlock()Lantlr/RuleBlock;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    iput-object v4, v0, Lantlr/CSharpCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 77
    .line 78
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    iput-object v6, v0, Lantlr/CSharpCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 83
    .line 84
    iget-object v6, v0, Lantlr/CSharpCodeGenerator;->declaredASTVariables:Ljava/util/Hashtable;

    .line 85
    .line 86
    invoke-virtual {v6}, Ljava/util/Hashtable;->clear()V

    .line 87
    .line 88
    .line 89
    iget-boolean v6, v0, Lantlr/CSharpCodeGenerator;->genAST:Z

    .line 90
    .line 91
    const/4 v7, 0x0

    .line 92
    if-eqz v6, :cond_2

    .line 93
    .line 94
    invoke-virtual {v4}, Lantlr/AlternativeBlock;->getAutoGen()Z

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    if-eqz v8, :cond_2

    .line 99
    .line 100
    const/4 v8, 0x1

    .line 101
    goto :goto_0

    .line 102
    :cond_2
    const/4 v8, 0x0

    .line 103
    :goto_0
    iput-boolean v8, v0, Lantlr/CSharpCodeGenerator;->genAST:Z

    .line 104
    .line 105
    invoke-virtual {v4}, Lantlr/AlternativeBlock;->getAutoGen()Z

    .line 106
    .line 107
    .line 108
    move-result v8

    .line 109
    iput-boolean v8, v0, Lantlr/CSharpCodeGenerator;->saveText:Z

    .line 110
    .line 111
    iget-object v8, v1, Lantlr/RuleSymbol;->comment:Ljava/lang/String;

    .line 112
    .line 113
    if-eqz v8, :cond_3

    .line 114
    .line 115
    invoke-virtual {v0, v8}, Lantlr/CodeGenerator;->_println(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    :cond_3
    new-instance v8, Ljava/lang/StringBuffer;

    .line 119
    .line 120
    iget-object v9, v1, Lantlr/RuleSymbol;->access:Ljava/lang/String;

    .line 121
    .line 122
    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v9

    .line 126
    invoke-direct {v8, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    const-string v9, " "

    .line 130
    .line 131
    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v8

    .line 138
    invoke-virtual {v0, v8}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    iget-object v8, v4, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    .line 142
    .line 143
    if-eqz v8, :cond_4

    .line 144
    .line 145
    new-instance v10, Ljava/lang/StringBuffer;

    .line 146
    .line 147
    invoke-virtual {v4}, Lantlr/GrammarElement;->getLine()I

    .line 148
    .line 149
    .line 150
    move-result v11

    .line 151
    invoke-virtual {v4}, Lantlr/GrammarElement;->getColumn()I

    .line 152
    .line 153
    .line 154
    move-result v12

    .line 155
    invoke-virtual {v0, v8, v11, v12}, Lantlr/CodeGenerator;->extractTypeOfAction(Ljava/lang/String;II)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v8

    .line 159
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v8

    .line 163
    invoke-direct {v10, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v10, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v10}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v8

    .line 173
    invoke-virtual {v0, v8}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    goto :goto_1

    .line 177
    :cond_4
    const-string v8, "void "

    .line 178
    .line 179
    invoke-virtual {v0, v8}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    :goto_1
    new-instance v8, Ljava/lang/StringBuffer;

    .line 183
    .line 184
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v10

    .line 188
    invoke-static {v10}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v10

    .line 192
    invoke-direct {v8, v10}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    const-string v10, "("

    .line 196
    .line 197
    invoke-virtual {v8, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v8

    .line 204
    invoke-virtual {v0, v8}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    iget-object v8, v0, Lantlr/CSharpCodeGenerator;->commonExtraParams:Ljava/lang/String;

    .line 208
    .line 209
    invoke-virtual {v0, v8}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    iget-object v8, v0, Lantlr/CSharpCodeGenerator;->commonExtraParams:Ljava/lang/String;

    .line 213
    .line 214
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 215
    .line 216
    .line 217
    move-result v8

    .line 218
    if-eqz v8, :cond_5

    .line 219
    .line 220
    iget-object v8, v4, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    .line 221
    .line 222
    if-eqz v8, :cond_5

    .line 223
    .line 224
    const-string v8, ","

    .line 225
    .line 226
    invoke-virtual {v0, v8}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    :cond_5
    iget-object v8, v4, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    .line 230
    .line 231
    const-string v10, ""

    .line 232
    .line 233
    if-eqz v8, :cond_6

    .line 234
    .line 235
    invoke-virtual {v0, v10}, Lantlr/CodeGenerator;->_println(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    iget v8, v0, Lantlr/CodeGenerator;->tabs:I

    .line 239
    .line 240
    add-int/2addr v8, v3

    .line 241
    iput v8, v0, Lantlr/CodeGenerator;->tabs:I

    .line 242
    .line 243
    iget-object v8, v4, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    .line 244
    .line 245
    invoke-virtual {v0, v8}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    iget v8, v0, Lantlr/CodeGenerator;->tabs:I

    .line 249
    .line 250
    sub-int/2addr v8, v3

    .line 251
    iput v8, v0, Lantlr/CodeGenerator;->tabs:I

    .line 252
    .line 253
    invoke-virtual {v0, v5}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    goto :goto_2

    .line 257
    :cond_6
    invoke-virtual {v0, v5}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    :goto_2
    new-instance v5, Ljava/lang/StringBuffer;

    .line 261
    .line 262
    const-string v8, " //throws "

    .line 263
    .line 264
    invoke-direct {v5, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    iget-object v8, v0, Lantlr/CSharpCodeGenerator;->exceptionThrown:Ljava/lang/String;

    .line 268
    .line 269
    invoke-virtual {v5, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 270
    .line 271
    .line 272
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v5

    .line 276
    invoke-virtual {v0, v5}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    iget-object v5, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 280
    .line 281
    instance-of v8, v5, Lantlr/ParserGrammar;

    .line 282
    .line 283
    if-eqz v8, :cond_7

    .line 284
    .line 285
    const-string v5, ", TokenStreamException"

    .line 286
    .line 287
    invoke-virtual {v0, v5}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    goto :goto_3

    .line 291
    :cond_7
    instance-of v5, v5, Lantlr/LexerGrammar;

    .line 292
    .line 293
    if-eqz v5, :cond_8

    .line 294
    .line 295
    const-string v5, ", CharStreamException, TokenStreamException"

    .line 296
    .line 297
    invoke-virtual {v0, v5}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    :cond_8
    :goto_3
    iget-object v5, v4, Lantlr/RuleBlock;->throwsSpec:Ljava/lang/String;

    .line 301
    .line 302
    if-eqz v5, :cond_a

    .line 303
    .line 304
    iget-object v5, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 305
    .line 306
    instance-of v5, v5, Lantlr/LexerGrammar;

    .line 307
    .line 308
    if-eqz v5, :cond_9

    .line 309
    .line 310
    iget-object v5, v0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 311
    .line 312
    new-instance v8, Ljava/lang/StringBuffer;

    .line 313
    .line 314
    const-string v11, "user-defined throws spec not allowed (yet) for lexer rule "

    .line 315
    .line 316
    invoke-direct {v8, v11}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    iget-object v11, v4, Lantlr/RuleBlock;->ruleName:Ljava/lang/String;

    .line 320
    .line 321
    invoke-virtual {v8, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 322
    .line 323
    .line 324
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v8

    .line 328
    invoke-virtual {v5, v8}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    goto :goto_4

    .line 332
    :cond_9
    new-instance v5, Ljava/lang/StringBuffer;

    .line 333
    .line 334
    const-string v8, ", "

    .line 335
    .line 336
    invoke-direct {v5, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 337
    .line 338
    .line 339
    iget-object v8, v4, Lantlr/RuleBlock;->throwsSpec:Ljava/lang/String;

    .line 340
    .line 341
    invoke-virtual {v5, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 342
    .line 343
    .line 344
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v5

    .line 348
    invoke-virtual {v0, v5}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    :cond_a
    :goto_4
    invoke-virtual {v0, v10}, Lantlr/CodeGenerator;->_println(Ljava/lang/String;)V

    .line 352
    .line 353
    .line 354
    const-string v5, "{"

    .line 355
    .line 356
    invoke-virtual {v0, v5}, Lantlr/CodeGenerator;->_println(Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    iget v8, v0, Lantlr/CodeGenerator;->tabs:I

    .line 360
    .line 361
    add-int/2addr v8, v3

    .line 362
    iput v8, v0, Lantlr/CodeGenerator;->tabs:I

    .line 363
    .line 364
    iget-object v8, v4, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    .line 365
    .line 366
    const-string v11, ";"

    .line 367
    .line 368
    if-eqz v8, :cond_b

    .line 369
    .line 370
    new-instance v12, Ljava/lang/StringBuffer;

    .line 371
    .line 372
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v8

    .line 376
    invoke-direct {v12, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    invoke-virtual {v12, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 380
    .line 381
    .line 382
    invoke-virtual {v12}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v8

    .line 386
    invoke-virtual {v0, v8}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 387
    .line 388
    .line 389
    :cond_b
    iget-object v8, v0, Lantlr/CSharpCodeGenerator;->commonLocalVars:Ljava/lang/String;

    .line 390
    .line 391
    invoke-virtual {v0, v8}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    iget-object v8, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 395
    .line 396
    iget-boolean v12, v8, Lantlr/Grammar;->traceRules:Z

    .line 397
    .line 398
    const-string v13, "\");"

    .line 399
    .line 400
    const-string v14, "\",_t);"

    .line 401
    .line 402
    if-eqz v12, :cond_e

    .line 403
    .line 404
    instance-of v8, v8, Lantlr/TreeWalkerGrammar;

    .line 405
    .line 406
    const-string v12, "traceIn(\""

    .line 407
    .line 408
    if-eqz v8, :cond_d

    .line 409
    .line 410
    iget-boolean v8, v0, Lantlr/CSharpCodeGenerator;->usingCustomAST:Z

    .line 411
    .line 412
    if-eqz v8, :cond_c

    .line 413
    .line 414
    new-instance v8, Ljava/lang/StringBuffer;

    .line 415
    .line 416
    invoke-direct {v8, v12}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v12

    .line 423
    invoke-virtual {v8, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 424
    .line 425
    .line 426
    const-string v12, "\",(AST)_t);"

    .line 427
    .line 428
    invoke-virtual {v8, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 429
    .line 430
    .line 431
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v8

    .line 435
    invoke-virtual {v0, v8}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 436
    .line 437
    .line 438
    goto :goto_5

    .line 439
    :cond_c
    new-instance v8, Ljava/lang/StringBuffer;

    .line 440
    .line 441
    invoke-direct {v8, v12}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 442
    .line 443
    .line 444
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v12

    .line 448
    invoke-virtual {v8, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 449
    .line 450
    .line 451
    invoke-virtual {v8, v14}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 452
    .line 453
    .line 454
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 455
    .line 456
    .line 457
    move-result-object v8

    .line 458
    invoke-virtual {v0, v8}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 459
    .line 460
    .line 461
    goto :goto_5

    .line 462
    :cond_d
    new-instance v8, Ljava/lang/StringBuffer;

    .line 463
    .line 464
    invoke-direct {v8, v12}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 465
    .line 466
    .line 467
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    move-result-object v12

    .line 471
    invoke-virtual {v8, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 472
    .line 473
    .line 474
    invoke-virtual {v8, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 475
    .line 476
    .line 477
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 478
    .line 479
    .line 480
    move-result-object v8

    .line 481
    invoke-virtual {v0, v8}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 482
    .line 483
    .line 484
    :cond_e
    :goto_5
    iget-object v8, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 485
    .line 486
    instance-of v8, v8, Lantlr/LexerGrammar;

    .line 487
    .line 488
    if-eqz v8, :cond_10

    .line 489
    .line 490
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 491
    .line 492
    .line 493
    move-result-object v8

    .line 494
    const-string v12, "mEOF"

    .line 495
    .line 496
    invoke-virtual {v8, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 497
    .line 498
    .line 499
    move-result v8

    .line 500
    if-eqz v8, :cond_f

    .line 501
    .line 502
    const-string v8, "_ttype = Token.EOF_TYPE;"

    .line 503
    .line 504
    invoke-virtual {v0, v8}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 505
    .line 506
    .line 507
    goto :goto_6

    .line 508
    :cond_f
    new-instance v8, Ljava/lang/StringBuffer;

    .line 509
    .line 510
    const-string v12, "_ttype = "

    .line 511
    .line 512
    invoke-direct {v8, v12}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 513
    .line 514
    .line 515
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 516
    .line 517
    .line 518
    move-result-object v12

    .line 519
    invoke-virtual {v12, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v12

    .line 523
    invoke-virtual {v8, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 524
    .line 525
    .line 526
    invoke-virtual {v8, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 527
    .line 528
    .line 529
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 530
    .line 531
    .line 532
    move-result-object v8

    .line 533
    invoke-virtual {v0, v8}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 534
    .line 535
    .line 536
    :goto_6
    iput v3, v0, Lantlr/CSharpCodeGenerator;->blockNestingLevel:I

    .line 537
    .line 538
    iput v7, v0, Lantlr/CSharpCodeGenerator;->saveIndexCreateLevel:I

    .line 539
    .line 540
    :cond_10
    iget-object v8, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 541
    .line 542
    iget-boolean v12, v8, Lantlr/Grammar;->debuggingOutput:Z

    .line 543
    .line 544
    const-string v15, ",_ttype);"

    .line 545
    .line 546
    const-string v7, ",0);"

    .line 547
    .line 548
    if-eqz v12, :cond_12

    .line 549
    .line 550
    instance-of v12, v8, Lantlr/ParserGrammar;

    .line 551
    .line 552
    const-string v3, "fireEnterRule("

    .line 553
    .line 554
    if-eqz v12, :cond_11

    .line 555
    .line 556
    new-instance v8, Ljava/lang/StringBuffer;

    .line 557
    .line 558
    invoke-direct {v8, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 559
    .line 560
    .line 561
    invoke-virtual {v8, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 562
    .line 563
    .line 564
    invoke-virtual {v8, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 565
    .line 566
    .line 567
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 568
    .line 569
    .line 570
    move-result-object v3

    .line 571
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 572
    .line 573
    .line 574
    goto :goto_7

    .line 575
    :cond_11
    instance-of v8, v8, Lantlr/LexerGrammar;

    .line 576
    .line 577
    if-eqz v8, :cond_12

    .line 578
    .line 579
    new-instance v8, Ljava/lang/StringBuffer;

    .line 580
    .line 581
    invoke-direct {v8, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 582
    .line 583
    .line 584
    invoke-virtual {v8, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 585
    .line 586
    .line 587
    invoke-virtual {v8, v15}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 588
    .line 589
    .line 590
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 591
    .line 592
    .line 593
    move-result-object v3

    .line 594
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 595
    .line 596
    .line 597
    :cond_12
    :goto_7
    iget-object v3, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 598
    .line 599
    iget-boolean v8, v3, Lantlr/Grammar;->debuggingOutput:Z

    .line 600
    .line 601
    if-nez v8, :cond_13

    .line 602
    .line 603
    iget-boolean v3, v3, Lantlr/Grammar;->traceRules:Z

    .line 604
    .line 605
    if-eqz v3, :cond_14

    .line 606
    .line 607
    :cond_13
    const-string v3, "try { // debugging"

    .line 608
    .line 609
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 610
    .line 611
    .line 612
    iget v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 613
    .line 614
    const/4 v8, 0x1

    .line 615
    add-int/2addr v3, v8

    .line 616
    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 617
    .line 618
    :cond_14
    iget-object v3, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 619
    .line 620
    instance-of v3, v3, Lantlr/TreeWalkerGrammar;

    .line 621
    .line 622
    if-eqz v3, :cond_15

    .line 623
    .line 624
    new-instance v3, Ljava/lang/StringBuffer;

    .line 625
    .line 626
    iget-object v8, v0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 627
    .line 628
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 629
    .line 630
    .line 631
    move-result-object v8

    .line 632
    invoke-direct {v3, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 633
    .line 634
    .line 635
    invoke-virtual {v3, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 636
    .line 637
    .line 638
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 639
    .line 640
    .line 641
    move-result-object v8

    .line 642
    invoke-virtual {v3, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 643
    .line 644
    .line 645
    const-string v8, "_AST_in = ("

    .line 646
    .line 647
    invoke-virtual {v3, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 648
    .line 649
    .line 650
    iget-object v8, v0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 651
    .line 652
    invoke-virtual {v3, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 653
    .line 654
    .line 655
    const-string v8, ")_t;"

    .line 656
    .line 657
    invoke-virtual {v3, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 658
    .line 659
    .line 660
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 661
    .line 662
    .line 663
    move-result-object v3

    .line 664
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 665
    .line 666
    .line 667
    :cond_15
    iget-object v3, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 668
    .line 669
    iget-boolean v3, v3, Lantlr/Grammar;->buildAST:Z

    .line 670
    .line 671
    if-eqz v3, :cond_16

    .line 672
    .line 673
    const-string v3, "returnAST = null;"

    .line 674
    .line 675
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 676
    .line 677
    .line 678
    const-string v3, "ASTPair currentAST = new ASTPair();"

    .line 679
    .line 680
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 681
    .line 682
    .line 683
    new-instance v3, Ljava/lang/StringBuffer;

    .line 684
    .line 685
    iget-object v8, v0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 686
    .line 687
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 688
    .line 689
    .line 690
    move-result-object v8

    .line 691
    invoke-direct {v3, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 692
    .line 693
    .line 694
    invoke-virtual {v3, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 695
    .line 696
    .line 697
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 698
    .line 699
    .line 700
    move-result-object v8

    .line 701
    invoke-virtual {v3, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 702
    .line 703
    .line 704
    const-string v8, "_AST = null;"

    .line 705
    .line 706
    invoke-virtual {v3, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 707
    .line 708
    .line 709
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 710
    .line 711
    .line 712
    move-result-object v3

    .line 713
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 714
    .line 715
    .line 716
    :cond_16
    invoke-virtual {v0, v4}, Lantlr/CSharpCodeGenerator;->genBlockPreamble(Lantlr/AlternativeBlock;)V

    .line 717
    .line 718
    .line 719
    invoke-virtual {v0, v4}, Lantlr/CSharpCodeGenerator;->genBlockInitAction(Lantlr/AlternativeBlock;)V

    .line 720
    .line 721
    .line 722
    invoke-virtual {v0, v10}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 723
    .line 724
    .line 725
    invoke-virtual {v4, v10}, Lantlr/RuleBlock;->findExceptionSpec(Ljava/lang/String;)Lantlr/ExceptionSpec;

    .line 726
    .line 727
    .line 728
    move-result-object v3

    .line 729
    if-nez v3, :cond_18

    .line 730
    .line 731
    invoke-virtual {v4}, Lantlr/RuleBlock;->getDefaultErrorHandler()Z

    .line 732
    .line 733
    .line 734
    move-result v8

    .line 735
    if-eqz v8, :cond_17

    .line 736
    .line 737
    goto :goto_8

    .line 738
    :cond_17
    const/4 v9, 0x1

    .line 739
    goto :goto_9

    .line 740
    :cond_18
    :goto_8
    const-string v8, "try {      // for error handling"

    .line 741
    .line 742
    invoke-virtual {v0, v8}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 743
    .line 744
    .line 745
    iget v8, v0, Lantlr/CodeGenerator;->tabs:I

    .line 746
    .line 747
    const/4 v9, 0x1

    .line 748
    add-int/2addr v8, v9

    .line 749
    iput v8, v0, Lantlr/CodeGenerator;->tabs:I

    .line 750
    .line 751
    :goto_9
    iget-object v8, v4, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    .line 752
    .line 753
    invoke-virtual {v8}, Lantlr/collections/impl/Vector;->size()I

    .line 754
    .line 755
    .line 756
    move-result v8

    .line 757
    if-ne v8, v9, :cond_1b

    .line 758
    .line 759
    const/4 v8, 0x0

    .line 760
    invoke-virtual {v4, v8}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 761
    .line 762
    .line 763
    move-result-object v8

    .line 764
    iget-object v9, v8, Lantlr/Alternative;->semPred:Ljava/lang/String;

    .line 765
    .line 766
    if-eqz v9, :cond_19

    .line 767
    .line 768
    iget-object v12, v0, Lantlr/CSharpCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 769
    .line 770
    iget v12, v12, Lantlr/GrammarElement;->line:I

    .line 771
    .line 772
    invoke-virtual {v0, v9, v12}, Lantlr/CSharpCodeGenerator;->genSemPred(Ljava/lang/String;I)V

    .line 773
    .line 774
    .line 775
    :cond_19
    iget-object v9, v8, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 776
    .line 777
    if-eqz v9, :cond_1a

    .line 778
    .line 779
    iget-object v9, v0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 780
    .line 781
    iget-object v12, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 782
    .line 783
    invoke-virtual {v12}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 784
    .line 785
    .line 786
    move-result-object v12

    .line 787
    move/from16 v16, v6

    .line 788
    .line 789
    iget-object v6, v8, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 790
    .line 791
    invoke-virtual {v6}, Lantlr/GrammarElement;->getLine()I

    .line 792
    .line 793
    .line 794
    move-result v6

    .line 795
    move-object/from16 v17, v10

    .line 796
    .line 797
    iget-object v10, v8, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 798
    .line 799
    invoke-virtual {v10}, Lantlr/GrammarElement;->getColumn()I

    .line 800
    .line 801
    .line 802
    move-result v10

    .line 803
    move-object/from16 v18, v13

    .line 804
    .line 805
    const-string v13, "Syntactic predicate ignored for single alternative"

    .line 806
    .line 807
    invoke-virtual {v9, v13, v12, v6, v10}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 808
    .line 809
    .line 810
    goto :goto_a

    .line 811
    :cond_1a
    move/from16 v16, v6

    .line 812
    .line 813
    move-object/from16 v17, v10

    .line 814
    .line 815
    move-object/from16 v18, v13

    .line 816
    .line 817
    :goto_a
    invoke-virtual {v0, v8, v4}, Lantlr/CSharpCodeGenerator;->genAlt(Lantlr/Alternative;Lantlr/AlternativeBlock;)V

    .line 818
    .line 819
    .line 820
    goto :goto_b

    .line 821
    :cond_1b
    move/from16 v16, v6

    .line 822
    .line 823
    move-object/from16 v17, v10

    .line 824
    .line 825
    move-object/from16 v18, v13

    .line 826
    .line 827
    iget-object v6, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 828
    .line 829
    iget-object v6, v6, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    .line 830
    .line 831
    invoke-interface {v6, v4}, Lantlr/LLkGrammarAnalyzer;->deterministic(Lantlr/AlternativeBlock;)Z

    .line 832
    .line 833
    .line 834
    const/4 v6, 0x0

    .line 835
    invoke-virtual {v0, v4, v6}, Lantlr/CSharpCodeGenerator;->genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/CSharpBlockFinishingInfo;

    .line 836
    .line 837
    .line 838
    move-result-object v6

    .line 839
    iget-object v8, v0, Lantlr/CSharpCodeGenerator;->throwNoViable:Ljava/lang/String;

    .line 840
    .line 841
    invoke-direct {v0, v6, v8}, Lantlr/CSharpCodeGenerator;->genBlockFinish(Lantlr/CSharpBlockFinishingInfo;Ljava/lang/String;)V

    .line 842
    .line 843
    .line 844
    :goto_b
    const-string v6, "}"

    .line 845
    .line 846
    if-nez v3, :cond_1c

    .line 847
    .line 848
    invoke-virtual {v4}, Lantlr/RuleBlock;->getDefaultErrorHandler()Z

    .line 849
    .line 850
    .line 851
    move-result v8

    .line 852
    if-eqz v8, :cond_1d

    .line 853
    .line 854
    :cond_1c
    iget v8, v0, Lantlr/CodeGenerator;->tabs:I

    .line 855
    .line 856
    const/4 v9, 0x1

    .line 857
    sub-int/2addr v8, v9

    .line 858
    iput v8, v0, Lantlr/CodeGenerator;->tabs:I

    .line 859
    .line 860
    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 861
    .line 862
    .line 863
    :cond_1d
    if-eqz v3, :cond_1e

    .line 864
    .line 865
    invoke-direct {v0, v3}, Lantlr/CSharpCodeGenerator;->genErrorHandler(Lantlr/ExceptionSpec;)V

    .line 866
    .line 867
    .line 868
    goto/16 :goto_d

    .line 869
    .line 870
    :cond_1e
    invoke-virtual {v4}, Lantlr/RuleBlock;->getDefaultErrorHandler()Z

    .line 871
    .line 872
    .line 873
    move-result v3

    .line 874
    if-eqz v3, :cond_22

    .line 875
    .line 876
    new-instance v3, Ljava/lang/StringBuffer;

    .line 877
    .line 878
    const-string v8, "catch ("

    .line 879
    .line 880
    invoke-direct {v3, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 881
    .line 882
    .line 883
    iget-object v8, v0, Lantlr/CSharpCodeGenerator;->exceptionThrown:Ljava/lang/String;

    .line 884
    .line 885
    invoke-virtual {v3, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 886
    .line 887
    .line 888
    const-string v8, " ex)"

    .line 889
    .line 890
    invoke-virtual {v3, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 891
    .line 892
    .line 893
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 894
    .line 895
    .line 896
    move-result-object v3

    .line 897
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 898
    .line 899
    .line 900
    invoke-virtual {v0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 901
    .line 902
    .line 903
    iget v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 904
    .line 905
    const/4 v8, 0x1

    .line 906
    add-int/2addr v3, v8

    .line 907
    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 908
    .line 909
    iget-object v3, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 910
    .line 911
    iget-boolean v3, v3, Lantlr/Grammar;->hasSyntacticPredicate:Z

    .line 912
    .line 913
    if-eqz v3, :cond_1f

    .line 914
    .line 915
    const-string v3, "if (0 == inputState.guessing)"

    .line 916
    .line 917
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 918
    .line 919
    .line 920
    invoke-virtual {v0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 921
    .line 922
    .line 923
    iget v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 924
    .line 925
    add-int/2addr v3, v8

    .line 926
    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 927
    .line 928
    :cond_1f
    const-string v3, "reportError(ex);"

    .line 929
    .line 930
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 931
    .line 932
    .line 933
    iget-object v3, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 934
    .line 935
    instance-of v9, v3, Lantlr/TreeWalkerGrammar;

    .line 936
    .line 937
    if-nez v9, :cond_20

    .line 938
    .line 939
    iget-object v3, v3, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    .line 940
    .line 941
    iget-object v9, v4, Lantlr/RuleBlock;->endNode:Lantlr/RuleEndElement;

    .line 942
    .line 943
    invoke-interface {v3, v8, v9}, Lantlr/LLkGrammarAnalyzer;->FOLLOW(ILantlr/RuleEndElement;)Lantlr/Lookahead;

    .line 944
    .line 945
    .line 946
    move-result-object v3

    .line 947
    iget-object v3, v3, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 948
    .line 949
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->markBitsetForGen(Lantlr/collections/impl/BitSet;)I

    .line 950
    .line 951
    .line 952
    move-result v3

    .line 953
    invoke-virtual {v0, v3}, Lantlr/CSharpCodeGenerator;->getBitsetName(I)Ljava/lang/String;

    .line 954
    .line 955
    .line 956
    move-result-object v3

    .line 957
    new-instance v8, Ljava/lang/StringBuffer;

    .line 958
    .line 959
    const-string v9, "recover(ex,"

    .line 960
    .line 961
    invoke-direct {v8, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 962
    .line 963
    .line 964
    invoke-virtual {v8, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 965
    .line 966
    .line 967
    const-string v3, ");"

    .line 968
    .line 969
    invoke-virtual {v8, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 970
    .line 971
    .line 972
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 973
    .line 974
    .line 975
    move-result-object v3

    .line 976
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 977
    .line 978
    .line 979
    const/4 v8, 0x1

    .line 980
    goto :goto_c

    .line 981
    :cond_20
    const-string v3, "if (null != _t)"

    .line 982
    .line 983
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 984
    .line 985
    .line 986
    invoke-virtual {v0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 987
    .line 988
    .line 989
    iget v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 990
    .line 991
    const/4 v8, 0x1

    .line 992
    add-int/2addr v3, v8

    .line 993
    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 994
    .line 995
    const-string v3, "_t = _t.getNextSibling();"

    .line 996
    .line 997
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 998
    .line 999
    .line 1000
    iget v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1001
    .line 1002
    sub-int/2addr v3, v8

    .line 1003
    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1004
    .line 1005
    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1006
    .line 1007
    .line 1008
    :goto_c
    iget-object v3, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 1009
    .line 1010
    iget-boolean v3, v3, Lantlr/Grammar;->hasSyntacticPredicate:Z

    .line 1011
    .line 1012
    if-eqz v3, :cond_21

    .line 1013
    .line 1014
    iget v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1015
    .line 1016
    sub-int/2addr v3, v8

    .line 1017
    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1018
    .line 1019
    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1020
    .line 1021
    .line 1022
    const-string v3, "else"

    .line 1023
    .line 1024
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1025
    .line 1026
    .line 1027
    invoke-virtual {v0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1028
    .line 1029
    .line 1030
    iget v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1031
    .line 1032
    add-int/2addr v3, v8

    .line 1033
    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1034
    .line 1035
    const-string v3, "throw ex;"

    .line 1036
    .line 1037
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1038
    .line 1039
    .line 1040
    iget v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1041
    .line 1042
    sub-int/2addr v3, v8

    .line 1043
    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1044
    .line 1045
    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1046
    .line 1047
    .line 1048
    :cond_21
    iget v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1049
    .line 1050
    sub-int/2addr v3, v8

    .line 1051
    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1052
    .line 1053
    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1054
    .line 1055
    .line 1056
    :cond_22
    :goto_d
    iget-object v3, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 1057
    .line 1058
    iget-boolean v3, v3, Lantlr/Grammar;->buildAST:Z

    .line 1059
    .line 1060
    if-eqz v3, :cond_23

    .line 1061
    .line 1062
    new-instance v3, Ljava/lang/StringBuffer;

    .line 1063
    .line 1064
    const-string v8, "returnAST = "

    .line 1065
    .line 1066
    invoke-direct {v3, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 1067
    .line 1068
    .line 1069
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 1070
    .line 1071
    .line 1072
    move-result-object v8

    .line 1073
    invoke-virtual {v3, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1074
    .line 1075
    .line 1076
    const-string v8, "_AST;"

    .line 1077
    .line 1078
    invoke-virtual {v3, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1079
    .line 1080
    .line 1081
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 1082
    .line 1083
    .line 1084
    move-result-object v3

    .line 1085
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1086
    .line 1087
    .line 1088
    :cond_23
    iget-object v3, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 1089
    .line 1090
    instance-of v3, v3, Lantlr/TreeWalkerGrammar;

    .line 1091
    .line 1092
    if-eqz v3, :cond_24

    .line 1093
    .line 1094
    const-string v3, "retTree_ = _t;"

    .line 1095
    .line 1096
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1097
    .line 1098
    .line 1099
    :cond_24
    invoke-virtual {v4}, Lantlr/RuleBlock;->getTestLiterals()Z

    .line 1100
    .line 1101
    .line 1102
    move-result v3

    .line 1103
    if-eqz v3, :cond_26

    .line 1104
    .line 1105
    iget-object v3, v1, Lantlr/RuleSymbol;->access:Ljava/lang/String;

    .line 1106
    .line 1107
    const-string v8, "protected"

    .line 1108
    .line 1109
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1110
    .line 1111
    .line 1112
    move-result v3

    .line 1113
    if-eqz v3, :cond_25

    .line 1114
    .line 1115
    invoke-direct/range {p0 .. p0}, Lantlr/CSharpCodeGenerator;->genLiteralsTestForPartialToken()V

    .line 1116
    .line 1117
    .line 1118
    goto :goto_e

    .line 1119
    :cond_25
    invoke-direct/range {p0 .. p0}, Lantlr/CSharpCodeGenerator;->genLiteralsTest()V

    .line 1120
    .line 1121
    .line 1122
    :cond_26
    :goto_e
    iget-object v3, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 1123
    .line 1124
    instance-of v3, v3, Lantlr/LexerGrammar;

    .line 1125
    .line 1126
    if-eqz v3, :cond_27

    .line 1127
    .line 1128
    const-string v3, "if (_createToken && (null == _token) && (_ttype != Token.SKIP))"

    .line 1129
    .line 1130
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1131
    .line 1132
    .line 1133
    invoke-virtual {v0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1134
    .line 1135
    .line 1136
    iget v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1137
    .line 1138
    const/4 v5, 0x1

    .line 1139
    add-int/2addr v3, v5

    .line 1140
    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1141
    .line 1142
    const-string v3, "_token = makeToken(_ttype);"

    .line 1143
    .line 1144
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1145
    .line 1146
    .line 1147
    const-string v3, "_token.setText(text.ToString(_begin, text.Length-_begin));"

    .line 1148
    .line 1149
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1150
    .line 1151
    .line 1152
    iget v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1153
    .line 1154
    sub-int/2addr v3, v5

    .line 1155
    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1156
    .line 1157
    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1158
    .line 1159
    .line 1160
    const-string v3, "returnToken_ = _token;"

    .line 1161
    .line 1162
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1163
    .line 1164
    .line 1165
    :cond_27
    iget-object v3, v4, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    .line 1166
    .line 1167
    if-eqz v3, :cond_28

    .line 1168
    .line 1169
    new-instance v3, Ljava/lang/StringBuffer;

    .line 1170
    .line 1171
    const-string v5, "return "

    .line 1172
    .line 1173
    invoke-direct {v3, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 1174
    .line 1175
    .line 1176
    iget-object v5, v4, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    .line 1177
    .line 1178
    invoke-virtual {v4}, Lantlr/GrammarElement;->getLine()I

    .line 1179
    .line 1180
    .line 1181
    move-result v8

    .line 1182
    invoke-virtual {v4}, Lantlr/GrammarElement;->getColumn()I

    .line 1183
    .line 1184
    .line 1185
    move-result v4

    .line 1186
    invoke-virtual {v0, v5, v8, v4}, Lantlr/CodeGenerator;->extractIdOfAction(Ljava/lang/String;II)Ljava/lang/String;

    .line 1187
    .line 1188
    .line 1189
    move-result-object v4

    .line 1190
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1191
    .line 1192
    .line 1193
    invoke-virtual {v3, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1194
    .line 1195
    .line 1196
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 1197
    .line 1198
    .line 1199
    move-result-object v3

    .line 1200
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1201
    .line 1202
    .line 1203
    :cond_28
    iget-object v3, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 1204
    .line 1205
    iget-boolean v4, v3, Lantlr/Grammar;->debuggingOutput:Z

    .line 1206
    .line 1207
    if-nez v4, :cond_2a

    .line 1208
    .line 1209
    iget-boolean v3, v3, Lantlr/Grammar;->traceRules:Z

    .line 1210
    .line 1211
    if-eqz v3, :cond_29

    .line 1212
    .line 1213
    goto :goto_f

    .line 1214
    :cond_29
    const/4 v2, 0x1

    .line 1215
    goto/16 :goto_12

    .line 1216
    .line 1217
    :cond_2a
    :goto_f
    iget v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1218
    .line 1219
    const/4 v4, 0x1

    .line 1220
    sub-int/2addr v3, v4

    .line 1221
    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1222
    .line 1223
    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1224
    .line 1225
    .line 1226
    const-string v3, "finally"

    .line 1227
    .line 1228
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1229
    .line 1230
    .line 1231
    const-string v3, "{ // debugging"

    .line 1232
    .line 1233
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1234
    .line 1235
    .line 1236
    iget v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1237
    .line 1238
    add-int/2addr v3, v4

    .line 1239
    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1240
    .line 1241
    iget-object v3, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 1242
    .line 1243
    iget-boolean v4, v3, Lantlr/Grammar;->debuggingOutput:Z

    .line 1244
    .line 1245
    if-eqz v4, :cond_2c

    .line 1246
    .line 1247
    instance-of v4, v3, Lantlr/ParserGrammar;

    .line 1248
    .line 1249
    const-string v5, "fireExitRule("

    .line 1250
    .line 1251
    if-eqz v4, :cond_2b

    .line 1252
    .line 1253
    new-instance v3, Ljava/lang/StringBuffer;

    .line 1254
    .line 1255
    invoke-direct {v3, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 1256
    .line 1257
    .line 1258
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 1259
    .line 1260
    .line 1261
    invoke-virtual {v3, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1262
    .line 1263
    .line 1264
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 1265
    .line 1266
    .line 1267
    move-result-object v2

    .line 1268
    invoke-virtual {v0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1269
    .line 1270
    .line 1271
    goto :goto_10

    .line 1272
    :cond_2b
    instance-of v3, v3, Lantlr/LexerGrammar;

    .line 1273
    .line 1274
    if-eqz v3, :cond_2c

    .line 1275
    .line 1276
    new-instance v3, Ljava/lang/StringBuffer;

    .line 1277
    .line 1278
    invoke-direct {v3, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 1279
    .line 1280
    .line 1281
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 1282
    .line 1283
    .line 1284
    invoke-virtual {v3, v15}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1285
    .line 1286
    .line 1287
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 1288
    .line 1289
    .line 1290
    move-result-object v2

    .line 1291
    invoke-virtual {v0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1292
    .line 1293
    .line 1294
    :cond_2c
    :goto_10
    iget-object v2, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 1295
    .line 1296
    iget-boolean v3, v2, Lantlr/Grammar;->traceRules:Z

    .line 1297
    .line 1298
    if-eqz v3, :cond_2e

    .line 1299
    .line 1300
    instance-of v2, v2, Lantlr/TreeWalkerGrammar;

    .line 1301
    .line 1302
    const-string v3, "traceOut(\""

    .line 1303
    .line 1304
    if-eqz v2, :cond_2d

    .line 1305
    .line 1306
    new-instance v2, Ljava/lang/StringBuffer;

    .line 1307
    .line 1308
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 1309
    .line 1310
    .line 1311
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 1312
    .line 1313
    .line 1314
    move-result-object v1

    .line 1315
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1316
    .line 1317
    .line 1318
    invoke-virtual {v2, v14}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1319
    .line 1320
    .line 1321
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 1322
    .line 1323
    .line 1324
    move-result-object v1

    .line 1325
    invoke-virtual {v0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1326
    .line 1327
    .line 1328
    goto :goto_11

    .line 1329
    :cond_2d
    new-instance v2, Ljava/lang/StringBuffer;

    .line 1330
    .line 1331
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 1332
    .line 1333
    .line 1334
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 1335
    .line 1336
    .line 1337
    move-result-object v1

    .line 1338
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1339
    .line 1340
    .line 1341
    move-object/from16 v1, v18

    .line 1342
    .line 1343
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1344
    .line 1345
    .line 1346
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 1347
    .line 1348
    .line 1349
    move-result-object v1

    .line 1350
    invoke-virtual {v0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1351
    .line 1352
    .line 1353
    :cond_2e
    :goto_11
    iget v1, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1354
    .line 1355
    const/4 v2, 0x1

    .line 1356
    sub-int/2addr v1, v2

    .line 1357
    iput v1, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1358
    .line 1359
    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1360
    .line 1361
    .line 1362
    :goto_12
    iget v1, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1363
    .line 1364
    sub-int/2addr v1, v2

    .line 1365
    iput v1, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1366
    .line 1367
    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1368
    .line 1369
    .line 1370
    move-object/from16 v1, v17

    .line 1371
    .line 1372
    invoke-virtual {v0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 1373
    .line 1374
    .line 1375
    move/from16 v1, v16

    .line 1376
    .line 1377
    iput-boolean v1, v0, Lantlr/CSharpCodeGenerator;->genAST:Z

    .line 1378
    .line 1379
    return-void
.end method

.method public genSemPred(Ljava/lang/String;I)V
    .locals 2

    .line 1
    new-instance v0, Lantlr/ActionTransInfo;

    .line 2
    .line 3
    invoke-direct {v0}, Lantlr/ActionTransInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lantlr/CSharpCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2, v1, v0}, Lantlr/CSharpCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p2, p0, Lantlr/CodeGenerator;->charFormatter:Lantlr/CharFormatter;

    .line 13
    .line 14
    invoke-interface {p2, p1}, Lantlr/CharFormatter;->escapeString(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 19
    .line 20
    iget-boolean v1, v0, Lantlr/Grammar;->debuggingOutput:Z

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    instance-of v1, v0, Lantlr/ParserGrammar;

    .line 25
    .line 26
    if-nez v1, :cond_0

    .line 27
    .line 28
    instance-of v0, v0, Lantlr/LexerGrammar;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    :cond_0
    new-instance v0, Ljava/lang/StringBuffer;

    .line 33
    .line 34
    const-string v1, "fireSemanticPredicateEvaluated(antlr.debug.SemanticPredicateEvent.VALIDATING,"

    .line 35
    .line 36
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p2}, Lantlr/CSharpCodeGenerator;->addSemPred(Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 44
    .line 45
    .line 46
    const-string v1, ","

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 52
    .line 53
    .line 54
    const-string p1, ")"

    .line 55
    .line 56
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    :cond_1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 64
    .line 65
    const-string v1, "if (!("

    .line 66
    .line 67
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 71
    .line 72
    .line 73
    const-string p1, "))"

    .line 74
    .line 75
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    new-instance p1, Ljava/lang/StringBuffer;

    .line 86
    .line 87
    const-string v0, "  throw new SemanticException(\""

    .line 88
    .line 89
    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 93
    .line 94
    .line 95
    const-string p2, "\");"

    .line 96
    .line 97
    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    return-void
.end method

.method public genSemPredMap()V
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/CSharpCodeGenerator;->semPreds:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "private string[] _semPredNames = {"

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 13
    .line 14
    add-int/lit8 v1, v1, 0x1

    .line 15
    .line 16
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 17
    .line 18
    :goto_0
    invoke-interface {v0}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 25
    .line 26
    add-int/lit8 v0, v0, -0x1

    .line 27
    .line 28
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 29
    .line 30
    const-string v0, "};"

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_0
    new-instance v1, Ljava/lang/StringBuffer;

    .line 37
    .line 38
    const-string v2, "\""

    .line 39
    .line 40
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-interface {v0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 48
    .line 49
    .line 50
    const-string v2, "\","

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    goto :goto_0
.end method

.method public genSynPred(Lantlr/SynPredBlock;Ljava/lang/String;)V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    .line 2
    .line 3
    const-string v1, ")"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 8
    .line 9
    new-instance v2, Ljava/lang/StringBuffer;

    .line 10
    .line 11
    const-string v3, "gen=>("

    .line 12
    .line 13
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    new-instance v0, Ljava/lang/StringBuffer;

    .line 30
    .line 31
    const-string v2, "bool synPredMatched"

    .line 32
    .line 33
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget v2, p1, Lantlr/AlternativeBlock;->ID:I

    .line 37
    .line 38
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 39
    .line 40
    .line 41
    const-string v2, " = false;"

    .line 42
    .line 43
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 54
    .line 55
    instance-of v0, v0, Lantlr/TreeWalkerGrammar;

    .line 56
    .line 57
    if-eqz v0, :cond_1

    .line 58
    .line 59
    const-string v0, "if (_t==null) _t=ASTNULL;"

    .line 60
    .line 61
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    :cond_1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 65
    .line 66
    const-string v3, "if ("

    .line 67
    .line 68
    invoke-direct {v0, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-virtual {p0, p2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    const-string p2, "{"

    .line 85
    .line 86
    invoke-virtual {p0, p2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 90
    .line 91
    add-int/lit8 v0, v0, 0x1

    .line 92
    .line 93
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 94
    .line 95
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 96
    .line 97
    instance-of v0, v0, Lantlr/TreeWalkerGrammar;

    .line 98
    .line 99
    if-eqz v0, :cond_2

    .line 100
    .line 101
    new-instance v0, Ljava/lang/StringBuffer;

    .line 102
    .line 103
    const-string v3, "AST __t"

    .line 104
    .line 105
    invoke-direct {v0, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    iget v3, p1, Lantlr/AlternativeBlock;->ID:I

    .line 109
    .line 110
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 111
    .line 112
    .line 113
    const-string v3, " = _t;"

    .line 114
    .line 115
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_2
    new-instance v0, Ljava/lang/StringBuffer;

    .line 127
    .line 128
    const-string v3, "int _m"

    .line 129
    .line 130
    invoke-direct {v0, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    iget v3, p1, Lantlr/AlternativeBlock;->ID:I

    .line 134
    .line 135
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 136
    .line 137
    .line 138
    const-string v3, " = mark();"

    .line 139
    .line 140
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    :goto_0
    new-instance v0, Ljava/lang/StringBuffer;

    .line 151
    .line 152
    const-string v3, "synPredMatched"

    .line 153
    .line 154
    invoke-direct {v0, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    iget v4, p1, Lantlr/AlternativeBlock;->ID:I

    .line 158
    .line 159
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 160
    .line 161
    .line 162
    const-string v4, " = true;"

    .line 163
    .line 164
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    const-string v0, "inputState.guessing++;"

    .line 175
    .line 176
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 180
    .line 181
    iget-boolean v4, v0, Lantlr/Grammar;->debuggingOutput:Z

    .line 182
    .line 183
    if-eqz v4, :cond_4

    .line 184
    .line 185
    instance-of v4, v0, Lantlr/ParserGrammar;

    .line 186
    .line 187
    if-nez v4, :cond_3

    .line 188
    .line 189
    instance-of v0, v0, Lantlr/LexerGrammar;

    .line 190
    .line 191
    if-eqz v0, :cond_4

    .line 192
    .line 193
    :cond_3
    const-string v0, "fireSyntacticPredicateStarted();"

    .line 194
    .line 195
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    :cond_4
    iget v0, p0, Lantlr/CSharpCodeGenerator;->syntacticPredLevel:I

    .line 199
    .line 200
    add-int/lit8 v0, v0, 0x1

    .line 201
    .line 202
    iput v0, p0, Lantlr/CSharpCodeGenerator;->syntacticPredLevel:I

    .line 203
    .line 204
    const-string v0, "try {"

    .line 205
    .line 206
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 210
    .line 211
    add-int/lit8 v0, v0, 0x1

    .line 212
    .line 213
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 214
    .line 215
    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->gen(Lantlr/AlternativeBlock;)V

    .line 216
    .line 217
    .line 218
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 219
    .line 220
    add-int/lit8 v0, v0, -0x1

    .line 221
    .line 222
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 223
    .line 224
    const-string v0, "}"

    .line 225
    .line 226
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    new-instance v4, Ljava/lang/StringBuffer;

    .line 230
    .line 231
    const-string v5, "catch ("

    .line 232
    .line 233
    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    iget-object v5, p0, Lantlr/CSharpCodeGenerator;->exceptionThrown:Ljava/lang/String;

    .line 237
    .line 238
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v4, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v4

    .line 248
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {p0, p2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    iget v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 255
    .line 256
    add-int/lit8 v4, v4, 0x1

    .line 257
    .line 258
    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 259
    .line 260
    new-instance v4, Ljava/lang/StringBuffer;

    .line 261
    .line 262
    invoke-direct {v4, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    iget v3, p1, Lantlr/AlternativeBlock;->ID:I

    .line 266
    .line 267
    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 268
    .line 269
    .line 270
    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 271
    .line 272
    .line 273
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v2

    .line 277
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 281
    .line 282
    add-int/lit8 v2, v2, -0x1

    .line 283
    .line 284
    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 285
    .line 286
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 290
    .line 291
    instance-of v2, v2, Lantlr/TreeWalkerGrammar;

    .line 292
    .line 293
    if-eqz v2, :cond_5

    .line 294
    .line 295
    new-instance v2, Ljava/lang/StringBuffer;

    .line 296
    .line 297
    const-string v3, "_t = __t"

    .line 298
    .line 299
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    iget v3, p1, Lantlr/AlternativeBlock;->ID:I

    .line 303
    .line 304
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 305
    .line 306
    .line 307
    const-string v3, ";"

    .line 308
    .line 309
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 310
    .line 311
    .line 312
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v2

    .line 316
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    goto :goto_1

    .line 320
    :cond_5
    new-instance v2, Ljava/lang/StringBuffer;

    .line 321
    .line 322
    const-string v3, "rewind(_m"

    .line 323
    .line 324
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    iget v3, p1, Lantlr/AlternativeBlock;->ID:I

    .line 328
    .line 329
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 330
    .line 331
    .line 332
    const-string v3, ");"

    .line 333
    .line 334
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 335
    .line 336
    .line 337
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v2

    .line 341
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    :goto_1
    const-string v2, "inputState.guessing--;"

    .line 345
    .line 346
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 350
    .line 351
    iget-boolean v3, v2, Lantlr/Grammar;->debuggingOutput:Z

    .line 352
    .line 353
    if-eqz v3, :cond_7

    .line 354
    .line 355
    instance-of v3, v2, Lantlr/ParserGrammar;

    .line 356
    .line 357
    if-nez v3, :cond_6

    .line 358
    .line 359
    instance-of v2, v2, Lantlr/LexerGrammar;

    .line 360
    .line 361
    if-eqz v2, :cond_7

    .line 362
    .line 363
    :cond_6
    new-instance v2, Ljava/lang/StringBuffer;

    .line 364
    .line 365
    const-string v3, "if (synPredMatched"

    .line 366
    .line 367
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 368
    .line 369
    .line 370
    iget v3, p1, Lantlr/AlternativeBlock;->ID:I

    .line 371
    .line 372
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 373
    .line 374
    .line 375
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 376
    .line 377
    .line 378
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v1

    .line 382
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 383
    .line 384
    .line 385
    const-string v1, "  fireSyntacticPredicateSucceeded();"

    .line 386
    .line 387
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 388
    .line 389
    .line 390
    const-string v1, "else"

    .line 391
    .line 392
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    const-string v1, "  fireSyntacticPredicateFailed();"

    .line 396
    .line 397
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 398
    .line 399
    .line 400
    :cond_7
    iget v1, p0, Lantlr/CSharpCodeGenerator;->syntacticPredLevel:I

    .line 401
    .line 402
    add-int/lit8 v1, v1, -0x1

    .line 403
    .line 404
    iput v1, p0, Lantlr/CSharpCodeGenerator;->syntacticPredLevel:I

    .line 405
    .line 406
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 407
    .line 408
    add-int/lit8 v1, v1, -0x1

    .line 409
    .line 410
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 411
    .line 412
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 413
    .line 414
    .line 415
    new-instance v0, Ljava/lang/StringBuffer;

    .line 416
    .line 417
    const-string v1, "if ( synPredMatched"

    .line 418
    .line 419
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 420
    .line 421
    .line 422
    iget p1, p1, Lantlr/AlternativeBlock;->ID:I

    .line 423
    .line 424
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 425
    .line 426
    .line 427
    const-string p1, " )"

    .line 428
    .line 429
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 430
    .line 431
    .line 432
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object p1

    .line 436
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 437
    .line 438
    .line 439
    invoke-virtual {p0, p2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 440
    .line 441
    .line 442
    return-void
.end method

.method public genTokenDefinitions(Lantlr/TokenManager;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lantlr/TokenManager;->getVocabulary()Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "public const int EOF = 1;"

    .line 6
    .line 7
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v1, "public const int NULL_TREE_LOOKAHEAD = 3;"

    .line 11
    .line 12
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x4

    .line 16
    :goto_0
    invoke-virtual {v0}, Lantlr/collections/impl/Vector;->size()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-lt v1, v2, :cond_0

    .line 21
    .line 22
    const-string p1, ""

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    invoke-virtual {v0, v1}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, Ljava/lang/String;

    .line 33
    .line 34
    if-eqz v2, :cond_5

    .line 35
    .line 36
    const-string v3, "\""

    .line 37
    .line 38
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    const-string v4, ";"

    .line 43
    .line 44
    const-string v5, "public const int "

    .line 45
    .line 46
    const-string v6, " = "

    .line 47
    .line 48
    if-eqz v3, :cond_4

    .line 49
    .line 50
    invoke-interface {p1, v2}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    check-cast v3, Lantlr/StringLiteralSymbol;

    .line 55
    .line 56
    if-nez v3, :cond_1

    .line 57
    .line 58
    iget-object v3, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 59
    .line 60
    new-instance v4, Ljava/lang/StringBuffer;

    .line 61
    .line 62
    const-string v5, "String literal "

    .line 63
    .line 64
    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 68
    .line 69
    .line 70
    const-string v2, " not in symbol table"

    .line 71
    .line 72
    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v3, v2}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    goto/16 :goto_1

    .line 83
    .line 84
    :cond_1
    iget-object v7, v3, Lantlr/StringLiteralSymbol;->label:Ljava/lang/String;

    .line 85
    .line 86
    if-eqz v7, :cond_2

    .line 87
    .line 88
    new-instance v2, Ljava/lang/StringBuffer;

    .line 89
    .line 90
    invoke-direct {v2, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    iget-object v3, v3, Lantlr/StringLiteralSymbol;->label:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_2
    invoke-direct {p0, v2}, Lantlr/CSharpCodeGenerator;->mangleLiteral(Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v7

    .line 119
    if-eqz v7, :cond_3

    .line 120
    .line 121
    new-instance v2, Ljava/lang/StringBuffer;

    .line 122
    .line 123
    invoke-direct {v2, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v2, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    iput-object v7, v3, Lantlr/StringLiteralSymbol;->label:Ljava/lang/String;

    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_3
    new-instance v3, Ljava/lang/StringBuffer;

    .line 149
    .line 150
    const-string v4, "// "

    .line 151
    .line 152
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    goto :goto_1

    .line 172
    :cond_4
    const-string v3, "<"

    .line 173
    .line 174
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    if-nez v3, :cond_5

    .line 179
    .line 180
    new-instance v3, Ljava/lang/StringBuffer;

    .line 181
    .line 182
    invoke-direct {v3, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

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
    move-result-object v2

    .line 201
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    :cond_5
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 205
    .line 206
    goto/16 :goto_0
.end method

.method public genTokenStrings()V
    .locals 7

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "public static readonly string[] tokenNames_ = new string[] {"

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 12
    .line 13
    add-int/lit8 v1, v1, 0x1

    .line 14
    .line 15
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 16
    .line 17
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 18
    .line 19
    iget-object v1, v1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 20
    .line 21
    invoke-interface {v1}, Lantlr/TokenManager;->getVocabulary()Lantlr/collections/impl/Vector;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const/4 v2, 0x0

    .line 26
    :goto_0
    invoke-virtual {v1}, Lantlr/collections/impl/Vector;->size()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-lt v2, v3, :cond_0

    .line 31
    .line 32
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 33
    .line 34
    add-int/lit8 v0, v0, -0x1

    .line 35
    .line 36
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 37
    .line 38
    const-string v0, "};"

    .line 39
    .line 40
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    invoke-virtual {v1, v2}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Ljava/lang/String;

    .line 49
    .line 50
    const-string v4, "<"

    .line 51
    .line 52
    if-nez v3, :cond_1

    .line 53
    .line 54
    new-instance v3, Ljava/lang/StringBuffer;

    .line 55
    .line 56
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 64
    .line 65
    .line 66
    const-string v5, ">"

    .line 67
    .line 68
    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    :cond_1
    const-string v5, "\""

    .line 76
    .line 77
    invoke-virtual {v3, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    if-nez v6, :cond_2

    .line 82
    .line 83
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    if-nez v4, :cond_2

    .line 88
    .line 89
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 90
    .line 91
    iget-object v4, v4, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 92
    .line 93
    invoke-interface {v4, v3}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    if-eqz v4, :cond_3

    .line 98
    .line 99
    invoke-virtual {v4}, Lantlr/TokenSymbol;->getParaphrase()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    if-eqz v6, :cond_3

    .line 104
    .line 105
    invoke-virtual {v4}, Lantlr/TokenSymbol;->getParaphrase()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    invoke-static {v3, v5, v5}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    goto :goto_1

    .line 114
    :cond_2
    invoke-virtual {v3, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    if-eqz v4, :cond_3

    .line 119
    .line 120
    invoke-static {v3, v5, v5}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    :cond_3
    :goto_1
    iget-object v4, p0, Lantlr/CodeGenerator;->charFormatter:Lantlr/CharFormatter;

    .line 125
    .line 126
    invoke-interface {v4, v3}, Lantlr/CharFormatter;->literalString(Ljava/lang/String;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v1}, Lantlr/collections/impl/Vector;->size()I

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    add-int/lit8 v3, v3, -0x1

    .line 138
    .line 139
    if-eq v2, v3, :cond_4

    .line 140
    .line 141
    const-string v3, ","

    .line 142
    .line 143
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    :cond_4
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->_println(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    add-int/lit8 v2, v2, 0x1

    .line 150
    .line 151
    goto :goto_0
.end method

.method public genTokenTypes(Lantlr/TokenManager;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-interface {p1}, Lantlr/TokenManager;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sget-object v1, Lantlr/CodeGenerator;->TokenTypesFileSuffix:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, v0}, Lantlr/CSharpCodeGenerator;->setupOutput(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 28
    .line 29
    invoke-virtual {p0}, Lantlr/CSharpCodeGenerator;->genHeader()V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    .line 33
    .line 34
    const-string v1, ""

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lantlr/DefineGrammarSymbols;->getHeaderAction(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    sget-object v0, Lantlr/CSharpCodeGenerator;->nameSpace:Lantlr/CSharpNameSpace;

    .line 44
    .line 45
    if-eqz v0, :cond_0

    .line 46
    .line 47
    iget-object v1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lantlr/CSharpNameSpace;->emitDeclarations(Ljava/io/PrintWriter;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 53
    .line 54
    add-int/lit8 v0, v0, 0x1

    .line 55
    .line 56
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 57
    .line 58
    new-instance v0, Ljava/lang/StringBuffer;

    .line 59
    .line 60
    const-string v1, "public class "

    .line 61
    .line 62
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {p1}, Lantlr/TokenManager;->getName()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 70
    .line 71
    .line 72
    sget-object v1, Lantlr/CodeGenerator;->TokenTypesFileSuffix:Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    const-string v0, "{"

    .line 85
    .line 86
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 90
    .line 91
    add-int/lit8 v0, v0, 0x1

    .line 92
    .line 93
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 94
    .line 95
    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->genTokenDefinitions(Lantlr/TokenManager;)V

    .line 96
    .line 97
    .line 98
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 99
    .line 100
    add-int/lit8 p1, p1, -0x1

    .line 101
    .line 102
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 103
    .line 104
    const-string p1, "}"

    .line 105
    .line 106
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 110
    .line 111
    add-int/lit8 p1, p1, -0x1

    .line 112
    .line 113
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 114
    .line 115
    sget-object p1, Lantlr/CSharpCodeGenerator;->nameSpace:Lantlr/CSharpNameSpace;

    .line 116
    .line 117
    if-eqz p1, :cond_1

    .line 118
    .line 119
    iget-object v0, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 120
    .line 121
    invoke-virtual {p1, v0}, Lantlr/CSharpNameSpace;->emitClosures(Ljava/io/PrintWriter;)V

    .line 122
    .line 123
    .line 124
    :cond_1
    iget-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 125
    .line 126
    invoke-virtual {p1}, Ljava/io/PrintWriter;->close()V

    .line 127
    .line 128
    .line 129
    const/4 p1, 0x0

    .line 130
    iput-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 131
    .line 132
    invoke-virtual {p0}, Lantlr/CSharpCodeGenerator;->exitIfError()V

    .line 133
    .line 134
    .line 135
    return-void
.end method

.method public getASTCreateString(Lantlr/GrammarAtom;Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .line 12
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "astFactory.create("

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    if-nez p1, :cond_0

    .line 13
    invoke-virtual {p0, p2}, Lantlr/CSharpCodeGenerator;->getASTCreateString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 14
    :cond_0
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    move-result-object v1

    const-string v2, ") "

    const-string v3, "("

    if-eqz v1, :cond_3

    .line 15
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v1, v1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getText()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v1, v4}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 16
    invoke-virtual {v1}, Lantlr/TokenSymbol;->getASTNodeType()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    move-result-object v5

    if-eq v4, v5, :cond_1

    goto :goto_0

    .line 17
    :cond_1
    invoke-virtual {v1}, Lantlr/TokenSymbol;->getASTNodeType()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_4

    .line 18
    new-instance p1, Ljava/lang/StringBuffer;

    invoke-direct {p1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Lantlr/TokenSymbol;->getASTNodeType()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    .line 19
    :cond_2
    :goto_0
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-direct {v0, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ") astFactory.create("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string p2, ", \""

    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string p1, "\")"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    .line 20
    :cond_3
    iget-boolean p1, p0, Lantlr/CSharpCodeGenerator;->usingCustomAST:Z

    if-eqz p1, :cond_4

    .line 21
    new-instance p1, Ljava/lang/StringBuffer;

    invoke-direct {p1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object p2, p0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_4
    :goto_1
    return-object v0
.end method

.method public getASTCreateString(Lantlr/collections/impl/Vector;)Ljava/lang/String;
    .locals 4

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

    iget-object v2, p0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 5
    const-string v2, ") astFactory.make("

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    .line 6
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const/4 v1, 0x0

    .line 7
    invoke-virtual {p1, v1}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const/4 v1, 0x1

    .line 8
    :goto_0
    invoke-virtual {p1}, Lantlr/collections/impl/Vector;->size()I

    move-result v2

    if-lt v1, v2, :cond_1

    .line 9
    const-string p1, ")"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 10
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 11
    :cond_1
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v3, ", "

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v1}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0
.end method

.method public getASTCreateString(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    if-nez p1, :cond_0

    .line 22
    const-string p1, ""

    .line 23
    :cond_0
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "astFactory.create("

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0x2c

    .line 24
    invoke-virtual {p1, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v2

    const/4 v3, -0x1

    if-eq v2, v3, :cond_1

    const/4 v3, 0x0

    .line 25
    invoke-virtual {p1, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v3

    add-int/lit8 v2, v2, 0x1

    .line 26
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v4

    invoke-virtual {p1, v2, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    .line 27
    invoke-virtual {p1, v1}, Ljava/lang/String;->indexOf(I)I

    move-object p1, v3

    .line 28
    :cond_1
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v1, v1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v1, p1}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    move-result-object p1

    .line 29
    const-string v1, ") "

    const-string v2, "("

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lantlr/TokenSymbol;->getASTNodeType()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_2

    .line 30
    new-instance v3, Ljava/lang/StringBuffer;

    invoke-direct {v3, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lantlr/TokenSymbol;->getASTNodeType()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v3, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    .line 31
    :cond_2
    iget-boolean p1, p0, Lantlr/CSharpCodeGenerator;->usingCustomAST:Z

    if-eqz p1, :cond_3

    .line 32
    new-instance p1, Ljava/lang/StringBuffer;

    invoke-direct {p1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lantlr/CSharpCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_3
    :goto_0
    return-object v0
.end method

.method public getBitsetName(I)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    const-string v1, "tokenSet_"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 9
    .line 10
    .line 11
    const-string p1, "_"

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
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

    invoke-virtual {p0, p1, v0}, Lantlr/CSharpCodeGenerator;->getLookaheadTestExpression([Lantlr/Lookahead;I)Ljava/lang/String;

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
    invoke-virtual {p0, v1, v3}, Lantlr/CSharpCodeGenerator;->getLookaheadTestTerm(ILantlr/collections/impl/BitSet;)Ljava/lang/String;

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
    invoke-direct {p0, p1}, Lantlr/CSharpCodeGenerator;->lookaheadString(I)Ljava/lang/String;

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
    invoke-virtual {p0, p1, v1}, Lantlr/CSharpCodeGenerator;->getRangeExpression(I[I)Ljava/lang/String;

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
    invoke-virtual {p0, p1}, Lantlr/CSharpCodeGenerator;->getBitsetName(I)Ljava/lang/String;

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
    invoke-direct {p0, v2}, Lantlr/CSharpCodeGenerator;->getValueString(I)Ljava/lang/String;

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
    invoke-direct {p0, p1}, Lantlr/CSharpCodeGenerator;->lookaheadString(I)Ljava/lang/String;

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
    invoke-direct {p0, v0}, Lantlr/CSharpCodeGenerator;->getValueString(I)Ljava/lang/String;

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
    invoke-direct {p0, p1}, Lantlr/CSharpCodeGenerator;->lookaheadString(I)Ljava/lang/String;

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
    invoke-direct {p0, p2}, Lantlr/CSharpCodeGenerator;->getValueString(I)Ljava/lang/String;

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

.method public getTokenTypesClassName()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 4
    .line 5
    new-instance v1, Ljava/lang/String;

    .line 6
    .line 7
    new-instance v2, Ljava/lang/StringBuffer;

    .line 8
    .line 9
    invoke-interface {v0}, Lantlr/TokenManager;->getName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-direct {v2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sget-object v0, Lantlr/CodeGenerator;->TokenTypesFileSuffix:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-direct {v1, v0}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-object v1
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
    iget-object v0, p0, Lantlr/CSharpCodeGenerator;->currentRule:Lantlr/RuleBlock;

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
    iget-object v0, p0, Lantlr/CSharpCodeGenerator;->currentRule:Lantlr/RuleBlock;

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
    iget-object v0, p0, Lantlr/CSharpCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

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
    sget-object p2, Lantlr/CSharpCodeGenerator;->NONUNIQUE:Ljava/lang/String;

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
    iget-object p1, p0, Lantlr/CSharpCodeGenerator;->currentRule:Lantlr/RuleBlock;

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
    iget-object p2, p0, Lantlr/CSharpCodeGenerator;->currentRule:Lantlr/RuleBlock;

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
    iget-object p1, p0, Lantlr/CSharpCodeGenerator;->currentRule:Lantlr/RuleBlock;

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
    iget-object v0, p0, Lantlr/CSharpCodeGenerator;->currentRule:Lantlr/RuleBlock;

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
    iget-object v0, p0, Lantlr/CSharpCodeGenerator;->currentRule:Lantlr/RuleBlock;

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
    new-instance v1, Lantlr/actions/csharp/ActionLexer;

    .line 54
    .line 55
    invoke-direct {v1, p1, p3, p0, p4}, Lantlr/actions/csharp/ActionLexer;-><init>(Ljava/lang/String;Lantlr/RuleBlock;Lantlr/CodeGenerator;Lantlr/ActionTransInfo;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, p2}, Lantlr/actions/csharp/ActionLexer;->setLineOffset(I)V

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
    invoke-virtual {v1, p2}, Lantlr/actions/csharp/ActionLexer;->setTool(Lantlr/Tool;)V

    .line 73
    .line 74
    .line 75
    const/4 p2, 0x1

    .line 76
    :try_start_0
    invoke-virtual {v1, p2}, Lantlr/actions/csharp/ActionLexer;->mACTION(Z)V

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
    invoke-virtual {v1, p2}, Lantlr/actions/csharp/ActionLexer;->reportError(Lantlr/RecognitionException;)V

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

.method public processStringForASTConstructor(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lantlr/CSharpCodeGenerator;->usingCustomAST:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 6
    .line 7
    instance-of v1, v0, Lantlr/TreeWalkerGrammar;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    instance-of v1, v0, Lantlr/ParserGrammar;

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    :cond_0
    iget-object v0, v0, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 16
    .line 17
    invoke-interface {v0, p1}, Lantlr/TokenManager;->tokenDefined(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    new-instance v0, Ljava/lang/StringBuffer;

    .line 24
    .line 25
    const-string v1, "(AST)"

    .line 26
    .line 27
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    :cond_1
    return-object p1
.end method

.method public setupOutput(Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuffer;

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {v1, p1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string p1, ".cs"

    .line 13
    .line 14
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {v0, p1}, Lantlr/Tool;->openOutputFile(Ljava/lang/String;)Ljava/io/PrintWriter;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 26
    .line 27
    return-void
.end method

.method public split(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/util/StringTokenizer;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Ljava/util/StringTokenizer;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/StringTokenizer;->countTokens()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    new-array p1, p1, [Ljava/lang/String;

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    :goto_0
    invoke-virtual {v0}, Ljava/util/StringTokenizer;->hasMoreTokens()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_0
    invoke-virtual {v0}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    aput-object v1, p1, p2

    .line 25
    .line 26
    add-int/lit8 p2, p2, 0x1

    .line 27
    .line 28
    goto :goto_0
.end method
