.class public Lantlr/PythonCodeGenerator;
.super Lantlr/CodeGenerator;
.source "SourceFile"


# static fields
.field protected static final NONUNIQUE:Ljava/lang/String;

.field public static final caseSizeThreshold:I = 0x7f

.field public static final initHeaderAction:Ljava/lang/String; = "__init__"

.field public static final mainHeaderAction:Ljava/lang/String; = "__main__"


# instance fields
.field astVarNumber:I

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

.field lexerClassName:Ljava/lang/String;

.field lt1Value:Ljava/lang/String;

.field parserClassName:Ljava/lang/String;

.field protected saveText:Z

.field private semPreds:Lantlr/collections/impl/Vector;

.field protected syntacticPredLevel:I

.field throwNoViable:Ljava/lang/String;

.field treeVariableMap:Ljava/util/Hashtable;

.field treeWalkerClassName:Ljava/lang/String;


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
    sput-object v0, Lantlr/PythonCodeGenerator;->NONUNIQUE:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lantlr/CodeGenerator;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lantlr/PythonCodeGenerator;->syntacticPredLevel:I

    .line 6
    .line 7
    iput-boolean v0, p0, Lantlr/PythonCodeGenerator;->genAST:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lantlr/PythonCodeGenerator;->saveText:Z

    .line 10
    .line 11
    new-instance v0, Ljava/util/Hashtable;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/Hashtable;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lantlr/PythonCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 17
    .line 18
    new-instance v0, Ljava/util/Hashtable;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/Hashtable;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lantlr/PythonCodeGenerator;->declaredASTVariables:Ljava/util/Hashtable;

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    iput v0, p0, Lantlr/PythonCodeGenerator;->astVarNumber:I

    .line 27
    .line 28
    new-instance v1, Lantlr/PythonCharFormatter;

    .line 29
    .line 30
    invoke-direct {v1}, Lantlr/PythonCharFormatter;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, Lantlr/CodeGenerator;->charFormatter:Lantlr/CharFormatter;

    .line 34
    .line 35
    iput-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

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
    const-string v1, "self."

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 11
    .line 12
    .line 13
    const-string v1, "("

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 26
    .line 27
    instance-of v0, v0, Lantlr/LexerGrammar;

    .line 28
    .line 29
    const-string v1, ", "

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    const-string v0, "True"

    .line 40
    .line 41
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const-string v0, "False"

    .line 46
    .line 47
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    iget-object v0, p0, Lantlr/PythonCodeGenerator;->commonExtraArgs:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-nez v0, :cond_1

    .line 57
    .line 58
    iget-object v0, p1, Lantlr/RuleRefElement;->args:Ljava/lang/String;

    .line 59
    .line 60
    if-eqz v0, :cond_2

    .line 61
    .line 62
    :cond_1
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    :cond_2
    iget-object v0, p0, Lantlr/PythonCodeGenerator;->commonExtraArgs:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    iget-object v0, p0, Lantlr/PythonCodeGenerator;->commonExtraArgs:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_3

    .line 77
    .line 78
    iget-object v0, p1, Lantlr/RuleRefElement;->args:Ljava/lang/String;

    .line 79
    .line 80
    if-eqz v0, :cond_3

    .line 81
    .line 82
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    :cond_3
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 86
    .line 87
    iget-object v1, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 88
    .line 89
    invoke-virtual {v0, v1}, Lantlr/Grammar;->getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Lantlr/RuleSymbol;

    .line 94
    .line 95
    iget-object v1, p1, Lantlr/RuleRefElement;->args:Ljava/lang/String;

    .line 96
    .line 97
    if-eqz v1, :cond_6

    .line 98
    .line 99
    new-instance v1, Lantlr/ActionTransInfo;

    .line 100
    .line 101
    invoke-direct {v1}, Lantlr/ActionTransInfo;-><init>()V

    .line 102
    .line 103
    .line 104
    iget-object v2, p1, Lantlr/RuleRefElement;->args:Ljava/lang/String;

    .line 105
    .line 106
    const/4 v3, 0x0

    .line 107
    iget-object v4, p0, Lantlr/PythonCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 108
    .line 109
    invoke-virtual {p0, v2, v3, v4, v1}, Lantlr/PythonCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    iget-boolean v3, v1, Lantlr/ActionTransInfo;->assignToRoot:Z

    .line 114
    .line 115
    if-nez v3, :cond_4

    .line 116
    .line 117
    iget-object v1, v1, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    .line 118
    .line 119
    if-eqz v1, :cond_5

    .line 120
    .line 121
    :cond_4
    iget-object v1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 122
    .line 123
    new-instance v3, Ljava/lang/StringBuffer;

    .line 124
    .line 125
    const-string v4, "Arguments of rule reference \'"

    .line 126
    .line 127
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    iget-object v4, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 131
    .line 132
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 133
    .line 134
    .line 135
    const-string v4, "\' cannot set or ref #"

    .line 136
    .line 137
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 138
    .line 139
    .line 140
    iget-object v4, p0, Lantlr/PythonCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 141
    .line 142
    invoke-virtual {v4}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 154
    .line 155
    invoke-virtual {v4}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    .line 160
    .line 161
    .line 162
    move-result v5

    .line 163
    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    .line 164
    .line 165
    .line 166
    move-result v6

    .line 167
    invoke-virtual {v1, v3, v4, v5, v6}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 168
    .line 169
    .line 170
    :cond_5
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    iget-object v0, v0, Lantlr/RuleSymbol;->block:Lantlr/RuleBlock;

    .line 174
    .line 175
    iget-object v0, v0, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    .line 176
    .line 177
    if-nez v0, :cond_7

    .line 178
    .line 179
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 180
    .line 181
    new-instance v1, Ljava/lang/StringBuffer;

    .line 182
    .line 183
    const-string v2, "Rule \'"

    .line 184
    .line 185
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    iget-object v2, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 189
    .line 190
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 191
    .line 192
    .line 193
    const-string v2, "\' accepts no arguments"

    .line 194
    .line 195
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 203
    .line 204
    invoke-virtual {v2}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    .line 209
    .line 210
    .line 211
    move-result v3

    .line 212
    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    .line 213
    .line 214
    .line 215
    move-result p1

    .line 216
    invoke-virtual {v0, v1, v2, v3, p1}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 217
    .line 218
    .line 219
    goto :goto_1

    .line 220
    :cond_6
    iget-object v0, v0, Lantlr/RuleSymbol;->block:Lantlr/RuleBlock;

    .line 221
    .line 222
    iget-object v0, v0, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    .line 223
    .line 224
    if-eqz v0, :cond_7

    .line 225
    .line 226
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 227
    .line 228
    new-instance v1, Ljava/lang/StringBuffer;

    .line 229
    .line 230
    const-string v2, "Missing parameters on reference to rule "

    .line 231
    .line 232
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    iget-object v2, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 236
    .line 237
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 238
    .line 239
    .line 240
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 245
    .line 246
    invoke-virtual {v2}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    .line 251
    .line 252
    .line 253
    move-result v3

    .line 254
    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    .line 255
    .line 256
    .line 257
    move-result p1

    .line 258
    invoke-virtual {v0, v1, v2, v3, p1}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 259
    .line 260
    .line 261
    :cond_7
    :goto_1
    const-string p1, ")"

    .line 262
    .line 263
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->_println(Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 267
    .line 268
    instance-of p1, p1, Lantlr/TreeWalkerGrammar;

    .line 269
    .line 270
    if-eqz p1, :cond_8

    .line 271
    .line 272
    const-string p1, "_t = self._retTree"

    .line 273
    .line 274
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    :cond_8
    return-void
.end method

.method private genBitSet(Lantlr/collections/impl/BitSet;I)V
    .locals 9

    .line 1
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 5
    .line 6
    const-string v2, ""

    .line 7
    .line 8
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v2, "### generate bit set"

    .line 12
    .line 13
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v2, Ljava/lang/StringBuffer;

    .line 17
    .line 18
    const-string v3, "def mk"

    .line 19
    .line 20
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p2}, Lantlr/CodeGenerator;->getBitsetName(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 28
    .line 29
    .line 30
    const-string v3, "(): "

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 43
    .line 44
    add-int/lit8 v2, v2, 0x1

    .line 45
    .line 46
    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 47
    .line 48
    invoke-virtual {p1}, Lantlr/collections/impl/BitSet;->lengthInLongWords()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    const/16 v3, 0x8

    .line 53
    .line 54
    if-ge v2, v3, :cond_0

    .line 55
    .line 56
    const-string v1, "### var1"

    .line 57
    .line 58
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    new-instance v1, Ljava/lang/StringBuffer;

    .line 62
    .line 63
    const-string v2, "data = [ "

    .line 64
    .line 65
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1}, Lantlr/collections/impl/BitSet;->toStringOfWords()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 73
    .line 74
    .line 75
    const-string p1, "]"

    .line 76
    .line 77
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_0
    new-instance v3, Ljava/lang/StringBuffer;

    .line 89
    .line 90
    const-string v4, "data = [0L] * "

    .line 91
    .line 92
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 96
    .line 97
    .line 98
    const-string v2, " ### init list"

    .line 99
    .line 100
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1}, Lantlr/collections/impl/BitSet;->toPackedArray()[J

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    :goto_0
    array-length v2, p1

    .line 115
    if-lt v1, v2, :cond_1

    .line 116
    .line 117
    :goto_1
    const-string p1, "return data"

    .line 118
    .line 119
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 123
    .line 124
    add-int/lit8 p1, p1, -0x1

    .line 125
    .line 126
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 127
    .line 128
    new-instance p1, Ljava/lang/StringBuffer;

    .line 129
    .line 130
    invoke-virtual {p0, p2}, Lantlr/CodeGenerator;->getBitsetName(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-direct {p1, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    const-string v1, " = antlr.BitSet(mk"

    .line 142
    .line 143
    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0, p2}, Lantlr/CodeGenerator;->getBitsetName(I)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 151
    .line 152
    .line 153
    const-string p2, "())"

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
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 166
    .line 167
    return-void

    .line 168
    :cond_1
    aget-wide v2, p1, v1

    .line 169
    .line 170
    const-wide/16 v4, 0x0

    .line 171
    .line 172
    cmp-long v6, v2, v4

    .line 173
    .line 174
    if-nez v6, :cond_2

    .line 175
    .line 176
    add-int/lit8 v1, v1, 0x1

    .line 177
    .line 178
    goto :goto_0

    .line 179
    :cond_2
    add-int/lit8 v4, v1, 0x1

    .line 180
    .line 181
    array-length v5, p1

    .line 182
    const-string v6, "L"

    .line 183
    .line 184
    if-eq v4, v5, :cond_6

    .line 185
    .line 186
    aget-wide v7, p1, v4

    .line 187
    .line 188
    cmp-long v5, v2, v7

    .line 189
    .line 190
    if-eqz v5, :cond_3

    .line 191
    .line 192
    goto :goto_5

    .line 193
    :cond_3
    :goto_2
    array-length v2, p1

    .line 194
    if-ge v4, v2, :cond_5

    .line 195
    .line 196
    aget-wide v2, p1, v4

    .line 197
    .line 198
    aget-wide v7, p1, v1

    .line 199
    .line 200
    cmp-long v5, v2, v7

    .line 201
    .line 202
    if-eqz v5, :cond_4

    .line 203
    .line 204
    goto :goto_3

    .line 205
    :cond_4
    add-int/lit8 v4, v4, 0x1

    .line 206
    .line 207
    goto :goto_2

    .line 208
    :cond_5
    :goto_3
    aget-wide v2, p1, v1

    .line 209
    .line 210
    new-instance v5, Ljava/lang/StringBuffer;

    .line 211
    .line 212
    const-string v7, "for x in xrange("

    .line 213
    .line 214
    invoke-direct {v5, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v5, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 218
    .line 219
    .line 220
    const-string v1, ", "

    .line 221
    .line 222
    invoke-virtual {v5, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 223
    .line 224
    .line 225
    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 226
    .line 227
    .line 228
    const-string v1, "):"

    .line 229
    .line 230
    invoke-virtual {v5, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 241
    .line 242
    add-int/lit8 v1, v1, 0x1

    .line 243
    .line 244
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 245
    .line 246
    new-instance v1, Ljava/lang/StringBuffer;

    .line 247
    .line 248
    const-string v5, "data[x] = "

    .line 249
    .line 250
    invoke-direct {v1, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 254
    .line 255
    .line 256
    invoke-virtual {v1, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 257
    .line 258
    .line 259
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 264
    .line 265
    .line 266
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 267
    .line 268
    add-int/lit8 v1, v1, -0x1

    .line 269
    .line 270
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 271
    .line 272
    :goto_4
    move v1, v4

    .line 273
    goto/16 :goto_0

    .line 274
    .line 275
    :cond_6
    :goto_5
    new-instance v2, Ljava/lang/StringBuffer;

    .line 276
    .line 277
    const-string v3, "data["

    .line 278
    .line 279
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 283
    .line 284
    .line 285
    const-string v3, "] ="

    .line 286
    .line 287
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 288
    .line 289
    .line 290
    aget-wide v7, p1, v1

    .line 291
    .line 292
    invoke-virtual {v2, v7, v8}, Ljava/lang/StringBuffer;->append(J)Ljava/lang/StringBuffer;

    .line 293
    .line 294
    .line 295
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 296
    .line 297
    .line 298
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v1

    .line 302
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    goto :goto_4
.end method

.method private genBlockFinish(Lantlr/PythonBlockFinishingInfo;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-boolean v0, p1, Lantlr/PythonBlockFinishingInfo;->needAnErrorClause:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-boolean v0, p1, Lantlr/PythonBlockFinishingInfo;->generatedAnIf:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-boolean v1, p1, Lantlr/PythonBlockFinishingInfo;->generatedSwitch:Z

    .line 10
    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    :cond_0
    if-eqz v0, :cond_1

    .line 14
    .line 15
    const-string v0, "else:"

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 21
    .line 22
    add-int/lit8 v0, v0, 0x1

    .line 23
    .line 24
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 25
    .line 26
    invoke-virtual {p0, p2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 30
    .line 31
    add-int/lit8 p2, p2, -0x1

    .line 32
    .line 33
    iput p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 34
    .line 35
    :cond_2
    iget-object p1, p1, Lantlr/PythonBlockFinishingInfo;->postscript:Ljava/lang/String;

    .line 36
    .line 37
    if-eqz p1, :cond_3

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :cond_3
    return-void
.end method

.method private genBlockFinish1(Lantlr/PythonBlockFinishingInfo;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-boolean v0, p1, Lantlr/PythonBlockFinishingInfo;->needAnErrorClause:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-boolean v0, p1, Lantlr/PythonBlockFinishingInfo;->generatedAnIf:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-boolean v1, p1, Lantlr/PythonBlockFinishingInfo;->generatedSwitch:Z

    .line 10
    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    :cond_0
    if-eqz v0, :cond_1

    .line 14
    .line 15
    const-string v0, "else:"

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 21
    .line 22
    add-int/lit8 v0, v0, 0x1

    .line 23
    .line 24
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 25
    .line 26
    invoke-virtual {p0, p2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 30
    .line 31
    add-int/lit8 p2, p2, -0x1

    .line 32
    .line 33
    iput p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 34
    .line 35
    :cond_2
    iget-object p1, p1, Lantlr/PythonBlockFinishingInfo;->postscript:Ljava/lang/String;

    .line 36
    .line 37
    if-eqz p1, :cond_3

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :cond_3
    return-void
.end method

.method private genElementAST(Lantlr/AlternativeElement;)V
    .locals 8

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
    const-string v3, "_AST"

    .line 8
    .line 9
    const-string v4, "tmp"

    .line 10
    .line 11
    const/4 v5, 0x1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    iget-boolean v1, v0, Lantlr/Grammar;->buildAST:Z

    .line 15
    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, Lantlr/PythonCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 25
    .line 26
    new-instance v1, Ljava/lang/StringBuffer;

    .line 27
    .line 28
    invoke-direct {v1, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget v4, p0, Lantlr/PythonCodeGenerator;->astVarNumber:I

    .line 32
    .line 33
    invoke-virtual {v1, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iget v3, p0, Lantlr/PythonCodeGenerator;->astVarNumber:I

    .line 44
    .line 45
    add-int/2addr v3, v5

    .line 46
    iput v3, p0, Lantlr/PythonCodeGenerator;->astVarNumber:I

    .line 47
    .line 48
    invoke-direct {p0, p1, v1}, Lantlr/PythonCodeGenerator;->mapTreeVariable(Lantlr/AlternativeElement;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    new-instance p1, Ljava/lang/StringBuffer;

    .line 52
    .line 53
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-direct {p1, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    :cond_0
    return-void

    .line 74
    :cond_1
    iget-boolean v0, v0, Lantlr/Grammar;->buildAST:Z

    .line 75
    .line 76
    if-eqz v0, :cond_10

    .line 77
    .line 78
    iget v0, p0, Lantlr/PythonCodeGenerator;->syntacticPredLevel:I

    .line 79
    .line 80
    if-nez v0, :cond_10

    .line 81
    .line 82
    iget-boolean v0, p0, Lantlr/PythonCodeGenerator;->genAST:Z

    .line 83
    .line 84
    const/4 v1, 0x3

    .line 85
    if-eqz v0, :cond_3

    .line 86
    .line 87
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    if-nez v0, :cond_2

    .line 92
    .line 93
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-eq v0, v1, :cond_3

    .line 98
    .line 99
    :cond_2
    const/4 v0, 0x1

    .line 100
    goto :goto_0

    .line 101
    :cond_3
    const/4 v0, 0x0

    .line 102
    :goto_0
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 103
    .line 104
    .line 105
    move-result v6

    .line 106
    if-eq v6, v1, :cond_4

    .line 107
    .line 108
    instance-of v1, p1, Lantlr/TokenRefElement;

    .line 109
    .line 110
    if-eqz v1, :cond_4

    .line 111
    .line 112
    const/4 v0, 0x1

    .line 113
    :cond_4
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 114
    .line 115
    iget-boolean v1, v1, Lantlr/Grammar;->hasSyntacticPredicate:Z

    .line 116
    .line 117
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    if-eqz v1, :cond_5

    .line 122
    .line 123
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    goto :goto_1

    .line 132
    :cond_5
    iget-object v1, p0, Lantlr/PythonCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 133
    .line 134
    new-instance v6, Ljava/lang/StringBuffer;

    .line 135
    .line 136
    invoke-direct {v6, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    iget v4, p0, Lantlr/PythonCodeGenerator;->astVarNumber:I

    .line 140
    .line 141
    invoke-virtual {v6, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    iget v6, p0, Lantlr/PythonCodeGenerator;->astVarNumber:I

    .line 149
    .line 150
    add-int/2addr v6, v5

    .line 151
    iput v6, p0, Lantlr/PythonCodeGenerator;->astVarNumber:I

    .line 152
    .line 153
    :goto_1
    if-eqz v0, :cond_8

    .line 154
    .line 155
    instance-of v6, p1, Lantlr/GrammarAtom;

    .line 156
    .line 157
    if-eqz v6, :cond_7

    .line 158
    .line 159
    move-object v6, p1

    .line 160
    check-cast v6, Lantlr/GrammarAtom;

    .line 161
    .line 162
    invoke-virtual {v6}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v7

    .line 166
    if-eqz v7, :cond_6

    .line 167
    .line 168
    invoke-virtual {v6}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v6

    .line 172
    invoke-virtual {p0, p1, v4, v6}, Lantlr/PythonCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    goto :goto_2

    .line 176
    :cond_6
    iget-object v6, p0, Lantlr/PythonCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 177
    .line 178
    invoke-virtual {p0, p1, v4, v6}, Lantlr/PythonCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    goto :goto_2

    .line 182
    :cond_7
    iget-object v6, p0, Lantlr/PythonCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 183
    .line 184
    invoke-virtual {p0, p1, v4, v6}, Lantlr/PythonCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    :cond_8
    :goto_2
    new-instance v6, Ljava/lang/StringBuffer;

    .line 188
    .line 189
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v4

    .line 193
    invoke-direct {v6, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v6, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 197
    .line 198
    .line 199
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    invoke-direct {p0, p1, v3}, Lantlr/PythonCodeGenerator;->mapTreeVariable(Lantlr/AlternativeElement;Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 207
    .line 208
    instance-of v4, v4, Lantlr/TreeWalkerGrammar;

    .line 209
    .line 210
    if-eqz v4, :cond_9

    .line 211
    .line 212
    new-instance v4, Ljava/lang/StringBuffer;

    .line 213
    .line 214
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v6

    .line 218
    invoke-direct {v4, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    const-string v6, "_in = None"

    .line 222
    .line 223
    invoke-virtual {v4, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 224
    .line 225
    .line 226
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v4

    .line 230
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    :cond_9
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v4

    .line 237
    const-string v6, " = "

    .line 238
    .line 239
    if-eqz v4, :cond_b

    .line 240
    .line 241
    instance-of v4, p1, Lantlr/GrammarAtom;

    .line 242
    .line 243
    if-eqz v4, :cond_a

    .line 244
    .line 245
    new-instance v4, Ljava/lang/StringBuffer;

    .line 246
    .line 247
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v7

    .line 251
    invoke-direct {v4, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v4, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 255
    .line 256
    .line 257
    move-object v7, p1

    .line 258
    check-cast v7, Lantlr/GrammarAtom;

    .line 259
    .line 260
    invoke-virtual {p0, v7, v1}, Lantlr/PythonCodeGenerator;->getASTCreateString(Lantlr/GrammarAtom;Ljava/lang/String;)Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    invoke-virtual {v4, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 265
    .line 266
    .line 267
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    goto :goto_3

    .line 275
    :cond_a
    new-instance v4, Ljava/lang/StringBuffer;

    .line 276
    .line 277
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v7

    .line 281
    invoke-direct {v4, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v4, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 285
    .line 286
    .line 287
    invoke-virtual {p0, v1}, Lantlr/PythonCodeGenerator;->getASTCreateString(Ljava/lang/String;)Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    invoke-virtual {v4, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 292
    .line 293
    .line 294
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    :cond_b
    :goto_3
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v1

    .line 305
    if-nez v1, :cond_d

    .line 306
    .line 307
    if-eqz v0, :cond_d

    .line 308
    .line 309
    iget-object v0, p0, Lantlr/PythonCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 310
    .line 311
    instance-of v1, p1, Lantlr/GrammarAtom;

    .line 312
    .line 313
    if-eqz v1, :cond_c

    .line 314
    .line 315
    new-instance v1, Ljava/lang/StringBuffer;

    .line 316
    .line 317
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v4

    .line 321
    invoke-direct {v1, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {v1, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 325
    .line 326
    .line 327
    move-object v4, p1

    .line 328
    check-cast v4, Lantlr/GrammarAtom;

    .line 329
    .line 330
    invoke-virtual {p0, v4, v0}, Lantlr/PythonCodeGenerator;->getASTCreateString(Lantlr/GrammarAtom;Ljava/lang/String;)Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v4

    .line 334
    invoke-virtual {v1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 335
    .line 336
    .line 337
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 338
    .line 339
    .line 340
    move-result-object v1

    .line 341
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    goto :goto_4

    .line 345
    :cond_c
    new-instance v1, Ljava/lang/StringBuffer;

    .line 346
    .line 347
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v4

    .line 351
    invoke-direct {v1, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 352
    .line 353
    .line 354
    invoke-virtual {v1, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 355
    .line 356
    .line 357
    invoke-virtual {p0, v0}, Lantlr/PythonCodeGenerator;->getASTCreateString(Ljava/lang/String;)Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v4

    .line 361
    invoke-virtual {v1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 362
    .line 363
    .line 364
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    :goto_4
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 372
    .line 373
    instance-of v1, v1, Lantlr/TreeWalkerGrammar;

    .line 374
    .line 375
    if-eqz v1, :cond_d

    .line 376
    .line 377
    new-instance v1, Ljava/lang/StringBuffer;

    .line 378
    .line 379
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v4

    .line 383
    invoke-direct {v1, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 387
    .line 388
    .line 389
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 390
    .line 391
    .line 392
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    :cond_d
    iget-boolean v0, p0, Lantlr/PythonCodeGenerator;->genAST:Z

    .line 400
    .line 401
    if-eqz v0, :cond_10

    .line 402
    .line 403
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 404
    .line 405
    .line 406
    move-result p1

    .line 407
    const-string v0, ")"

    .line 408
    .line 409
    if-eq p1, v5, :cond_f

    .line 410
    .line 411
    const/4 v1, 0x2

    .line 412
    if-eq p1, v1, :cond_e

    .line 413
    .line 414
    goto :goto_5

    .line 415
    :cond_e
    new-instance p1, Ljava/lang/StringBuffer;

    .line 416
    .line 417
    const-string v1, "self.makeASTRoot(currentAST, "

    .line 418
    .line 419
    invoke-direct {p1, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 420
    .line 421
    .line 422
    invoke-virtual {p1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 423
    .line 424
    .line 425
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 426
    .line 427
    .line 428
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    move-result-object p1

    .line 432
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 433
    .line 434
    .line 435
    goto :goto_5

    .line 436
    :cond_f
    new-instance p1, Ljava/lang/StringBuffer;

    .line 437
    .line 438
    const-string v1, "self.addASTChild(currentAST, "

    .line 439
    .line 440
    invoke-direct {p1, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 441
    .line 442
    .line 443
    invoke-virtual {p1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 444
    .line 445
    .line 446
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 447
    .line 448
    .line 449
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object p1

    .line 453
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 454
    .line 455
    .line 456
    :cond_10
    :goto_5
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
    invoke-direct {p0, p1}, Lantlr/PythonCodeGenerator;->genErrorHandler(Lantlr/ExceptionSpec;)V

    .line 56
    .line 57
    .line 58
    :cond_3
    return-void
.end method

.method private genErrorHandler(Lantlr/ExceptionSpec;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p1, Lantlr/ExceptionSpec;->handlers:Lantlr/collections/impl/Vector;

    .line 4
    .line 5
    invoke-virtual {v2}, Lantlr/collections/impl/Vector;->size()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-lt v1, v2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v2, p1, Lantlr/ExceptionSpec;->handlers:Lantlr/collections/impl/Vector;

    .line 13
    .line 14
    invoke-virtual {v2, v1}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Lantlr/ExceptionHandler;

    .line 19
    .line 20
    iget-object v3, v2, Lantlr/ExceptionHandler;->exceptionTypeAndName:Lantlr/Token;

    .line 21
    .line 22
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->removeAssignmentFromDeclaration(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    add-int/lit8 v4, v4, -0x1

    .line 39
    .line 40
    :goto_1
    if-gez v4, :cond_1

    .line 41
    .line 42
    const-string v3, ""

    .line 43
    .line 44
    move-object v4, v3

    .line 45
    goto :goto_2

    .line 46
    :cond_1
    invoke-virtual {v3, v4}, Ljava/lang/String;->charAt(I)C

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    invoke-static {v5}, Ljava/lang/Character;->isLetterOrDigit(C)Z

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    if-nez v5, :cond_4

    .line 55
    .line 56
    invoke-virtual {v3, v4}, Ljava/lang/String;->charAt(I)C

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    const/16 v6, 0x5f

    .line 61
    .line 62
    if-eq v5, v6, :cond_4

    .line 63
    .line 64
    invoke-virtual {v3, v0, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    add-int/lit8 v4, v4, 0x1

    .line 69
    .line 70
    invoke-virtual {v3, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    move-object v4, v3

    .line 75
    move-object v3, v5

    .line 76
    :goto_2
    new-instance v5, Ljava/lang/StringBuffer;

    .line 77
    .line 78
    const-string v6, "except "

    .line 79
    .line 80
    invoke-direct {v5, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v5, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 84
    .line 85
    .line 86
    const-string v3, ", "

    .line 87
    .line 88
    invoke-virtual {v5, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 92
    .line 93
    .line 94
    const-string v3, ":"

    .line 95
    .line 96
    invoke-virtual {v5, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 107
    .line 108
    add-int/lit8 v3, v3, 0x1

    .line 109
    .line 110
    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 111
    .line 112
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 113
    .line 114
    iget-boolean v3, v3, Lantlr/Grammar;->hasSyntacticPredicate:Z

    .line 115
    .line 116
    if-eqz v3, :cond_2

    .line 117
    .line 118
    const-string v3, "if not self.inputState.guessing:"

    .line 119
    .line 120
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 124
    .line 125
    add-int/lit8 v3, v3, 0x1

    .line 126
    .line 127
    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 128
    .line 129
    :cond_2
    new-instance v3, Lantlr/ActionTransInfo;

    .line 130
    .line 131
    invoke-direct {v3}, Lantlr/ActionTransInfo;-><init>()V

    .line 132
    .line 133
    .line 134
    iget-object v5, v2, Lantlr/ExceptionHandler;->action:Lantlr/Token;

    .line 135
    .line 136
    invoke-virtual {v5}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v5

    .line 140
    iget-object v2, v2, Lantlr/ExceptionHandler;->action:Lantlr/Token;

    .line 141
    .line 142
    invoke-virtual {v2}, Lantlr/Token;->getLine()I

    .line 143
    .line 144
    .line 145
    move-result v2

    .line 146
    iget-object v6, p0, Lantlr/PythonCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 147
    .line 148
    invoke-virtual {p0, v5, v2, v6, v3}, Lantlr/PythonCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    invoke-virtual {p0, v2}, Lantlr/PythonCodeGenerator;->printAction(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 156
    .line 157
    iget-boolean v2, v2, Lantlr/Grammar;->hasSyntacticPredicate:Z

    .line 158
    .line 159
    if-eqz v2, :cond_3

    .line 160
    .line 161
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 162
    .line 163
    add-int/lit8 v2, v2, -0x1

    .line 164
    .line 165
    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 166
    .line 167
    const-string v2, "else:"

    .line 168
    .line 169
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 173
    .line 174
    add-int/lit8 v2, v2, 0x1

    .line 175
    .line 176
    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 177
    .line 178
    new-instance v2, Ljava/lang/StringBuffer;

    .line 179
    .line 180
    const-string v3, "raise "

    .line 181
    .line 182
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 196
    .line 197
    add-int/lit8 v2, v2, -0x1

    .line 198
    .line 199
    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 200
    .line 201
    :cond_3
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 202
    .line 203
    add-int/lit8 v2, v2, -0x1

    .line 204
    .line 205
    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 206
    .line 207
    add-int/lit8 v1, v1, 0x1

    .line 208
    .line 209
    goto/16 :goto_0

    .line 210
    .line 211
    :cond_4
    add-int/lit8 v4, v4, -0x1

    .line 212
    .line 213
    goto/16 :goto_1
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
    const-string p1, "try: # for error handling"

    .line 50
    .line 51
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 55
    .line 56
    add-int/lit8 p1, p1, 0x1

    .line 57
    .line 58
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 59
    .line 60
    :cond_3
    return-void
.end method

.method private genLiteralsTest()V
    .locals 1

    .line 1
    const-string v0, "### option { testLiterals=true } "

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "_ttype = self.testLiteralsTable(_ttype)"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private genLiteralsTestForPartialToken()V
    .locals 1

    .line 1
    const-string v0, "_ttype = self.testLiteralsTable(self.text.getString(), _begin, self.text.length()-_begin, _ttype)"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private getValueString(IZ)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    instance-of v1, v0, Lantlr/LexerGrammar;

    .line 4
    .line 5
    if-eqz v1, :cond_1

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
    if-eqz p2, :cond_0

    .line 14
    .line 15
    new-instance p2, Ljava/lang/StringBuffer;

    .line 16
    .line 17
    const-string v0, "u\'"

    .line 18
    .line 19
    invoke-direct {p2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 23
    .line 24
    .line 25
    const-string p1, "\'"

    .line 26
    .line 27
    invoke-virtual {p2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    :cond_0
    return-object p1

    .line 35
    :cond_1
    iget-object p2, v0, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 36
    .line 37
    invoke-interface {p2, p1}, Lantlr/TokenManager;->getTokenSymbolAt(I)Lantlr/TokenSymbol;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    if-nez p2, :cond_2

    .line 42
    .line 43
    new-instance p2, Ljava/lang/StringBuffer;

    .line 44
    .line 45
    invoke-direct {p2}, Ljava/lang/StringBuffer;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p2, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    return-object p1

    .line 56
    :cond_2
    invoke-virtual {p2}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    instance-of v1, p2, Lantlr/StringLiteralSymbol;

    .line 61
    .line 62
    if-nez v1, :cond_3

    .line 63
    .line 64
    return-object v0

    .line 65
    :cond_3
    check-cast p2, Lantlr/StringLiteralSymbol;

    .line 66
    .line 67
    invoke-virtual {p2}, Lantlr/StringLiteralSymbol;->getLabel()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    if-eqz p2, :cond_4

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_4
    invoke-direct {p0, v0}, Lantlr/PythonCodeGenerator;->mangleLiteral(Ljava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    if-nez p2, :cond_5

    .line 79
    .line 80
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    :cond_5
    :goto_0
    return-object p2
.end method

.method public static isEmpty(Ljava/lang/String;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    if-eqz v0, :cond_2

    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    if-lt v2, v3, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    const/16 v4, 0x9

    .line 18
    .line 19
    if-eq v3, v4, :cond_1

    .line 20
    .line 21
    const/16 v4, 0xa

    .line 22
    .line 23
    if-eq v3, v4, :cond_1

    .line 24
    .line 25
    const/16 v4, 0xc

    .line 26
    .line 27
    if-eq v3, v4, :cond_1

    .line 28
    .line 29
    const/16 v4, 0xd

    .line 30
    .line 31
    if-eq v3, v4, :cond_1

    .line 32
    .line 33
    const/16 v4, 0x20

    .line 34
    .line 35
    if-eq v3, v4, :cond_1

    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    :goto_1
    return v0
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
    const-string v1, "self.LA("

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
    invoke-direct {p0, p1, p2}, Lantlr/PythonCodeGenerator;->mapTreeVariable(Lantlr/AlternativeElement;Ljava/lang/String;)V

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
    iget-object v0, p0, Lantlr/PythonCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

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
    iget-object p2, p0, Lantlr/PythonCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 49
    .line 50
    invoke-virtual {p2, p1}, Ljava/util/Hashtable;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    iget-object p2, p0, Lantlr/PythonCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 54
    .line 55
    sget-object v0, Lantlr/PythonCodeGenerator;->NONUNIQUE:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {p2, p1, v0}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    iget-object v0, p0, Lantlr/PythonCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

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
    .locals 9

    .line 1
    instance-of v0, p1, Lantlr/ParserGrammar;

    .line 2
    .line 3
    const-string v1, "None"

    .line 4
    .line 5
    const-string v2, "antlr.RecognitionException"

    .line 6
    .line 7
    const-string v3, "className"

    .line 8
    .line 9
    const-string v4, "ASTLabelType"

    .line 10
    .line 11
    const-string v5, ""

    .line 12
    .line 13
    const-string v6, "\""

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iput-object v5, p0, Lantlr/PythonCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p1, v4}, Lantlr/Grammar;->hasOption(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1, v4}, Lantlr/Grammar;->getOption(Ljava/lang/String;)Lantlr/Token;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0, v6, v6}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    iput-object v0, p0, Lantlr/PythonCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 42
    .line 43
    :cond_0
    iput-object v5, p0, Lantlr/PythonCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 44
    .line 45
    iput-object v1, p0, Lantlr/PythonCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 46
    .line 47
    iput-object v5, p0, Lantlr/PythonCodeGenerator;->commonExtraArgs:Ljava/lang/String;

    .line 48
    .line 49
    const-string v0, "self"

    .line 50
    .line 51
    iput-object v0, p0, Lantlr/PythonCodeGenerator;->commonExtraParams:Ljava/lang/String;

    .line 52
    .line 53
    iput-object v5, p0, Lantlr/PythonCodeGenerator;->commonLocalVars:Ljava/lang/String;

    .line 54
    .line 55
    const-string v0, "self.LT(1)"

    .line 56
    .line 57
    iput-object v0, p0, Lantlr/PythonCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 58
    .line 59
    iput-object v2, p0, Lantlr/PythonCodeGenerator;->exceptionThrown:Ljava/lang/String;

    .line 60
    .line 61
    const-string v0, "raise antlr.NoViableAltException(self.LT(1), self.getFilename())"

    .line 62
    .line 63
    iput-object v0, p0, Lantlr/PythonCodeGenerator;->throwNoViable:Ljava/lang/String;

    .line 64
    .line 65
    const-string v0, "Parser"

    .line 66
    .line 67
    iput-object v0, p0, Lantlr/PythonCodeGenerator;->parserClassName:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {p1, v3}, Lantlr/Grammar;->hasOption(Ljava/lang/String;)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_1

    .line 74
    .line 75
    invoke-virtual {p1, v3}, Lantlr/Grammar;->getOption(Ljava/lang/String;)Lantlr/Token;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-eqz p1, :cond_1

    .line 80
    .line 81
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-static {p1, v6, v6}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    if-eqz p1, :cond_1

    .line 90
    .line 91
    iput-object p1, p0, Lantlr/PythonCodeGenerator;->parserClassName:Ljava/lang/String;

    .line 92
    .line 93
    :cond_1
    return-void

    .line 94
    :cond_2
    instance-of v0, p1, Lantlr/LexerGrammar;

    .line 95
    .line 96
    if-eqz v0, :cond_4

    .line 97
    .line 98
    const-string v0, "char "

    .line 99
    .line 100
    iput-object v0, p0, Lantlr/PythonCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 101
    .line 102
    const-string v0, "\'\\0\'"

    .line 103
    .line 104
    iput-object v0, p0, Lantlr/PythonCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 105
    .line 106
    iput-object v5, p0, Lantlr/PythonCodeGenerator;->commonExtraArgs:Ljava/lang/String;

    .line 107
    .line 108
    const-string v0, "self, _createToken"

    .line 109
    .line 110
    iput-object v0, p0, Lantlr/PythonCodeGenerator;->commonExtraParams:Ljava/lang/String;

    .line 111
    .line 112
    const-string v0, "_ttype = 0\n        _token = None\n        _begin = self.text.length()"

    .line 113
    .line 114
    iput-object v0, p0, Lantlr/PythonCodeGenerator;->commonLocalVars:Ljava/lang/String;

    .line 115
    .line 116
    const-string v0, "self.LA(1)"

    .line 117
    .line 118
    iput-object v0, p0, Lantlr/PythonCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 119
    .line 120
    iput-object v2, p0, Lantlr/PythonCodeGenerator;->exceptionThrown:Ljava/lang/String;

    .line 121
    .line 122
    const-string v0, "self.raise_NoViableAlt(self.LA(1))"

    .line 123
    .line 124
    iput-object v0, p0, Lantlr/PythonCodeGenerator;->throwNoViable:Ljava/lang/String;

    .line 125
    .line 126
    const-string v0, "Lexer"

    .line 127
    .line 128
    iput-object v0, p0, Lantlr/PythonCodeGenerator;->lexerClassName:Ljava/lang/String;

    .line 129
    .line 130
    invoke-virtual {p1, v3}, Lantlr/Grammar;->hasOption(Ljava/lang/String;)Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-eqz v0, :cond_3

    .line 135
    .line 136
    invoke-virtual {p1, v3}, Lantlr/Grammar;->getOption(Ljava/lang/String;)Lantlr/Token;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    if-eqz p1, :cond_3

    .line 141
    .line 142
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-static {p1, v6, v6}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    if-eqz p1, :cond_3

    .line 151
    .line 152
    iput-object p1, p0, Lantlr/PythonCodeGenerator;->lexerClassName:Ljava/lang/String;

    .line 153
    .line 154
    :cond_3
    return-void

    .line 155
    :cond_4
    instance-of v0, p1, Lantlr/TreeWalkerGrammar;

    .line 156
    .line 157
    if-eqz v0, :cond_8

    .line 158
    .line 159
    iput-object v5, p0, Lantlr/PythonCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 160
    .line 161
    iput-object v5, p0, Lantlr/PythonCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 162
    .line 163
    invoke-virtual {p1, v4}, Lantlr/Grammar;->hasOption(Ljava/lang/String;)Z

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    if-eqz v0, :cond_5

    .line 168
    .line 169
    invoke-virtual {p1, v4}, Lantlr/Grammar;->getOption(Ljava/lang/String;)Lantlr/Token;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    if-eqz v0, :cond_5

    .line 174
    .line 175
    invoke-virtual {v0}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-static {v0, v6, v6}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    if-eqz v0, :cond_5

    .line 184
    .line 185
    iput-object v0, p0, Lantlr/PythonCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 186
    .line 187
    iput-object v0, p0, Lantlr/PythonCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 188
    .line 189
    :cond_5
    invoke-virtual {p1, v4}, Lantlr/Grammar;->hasOption(Ljava/lang/String;)Z

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    if-nez v0, :cond_6

    .line 194
    .line 195
    new-instance v0, Lantlr/Token;

    .line 196
    .line 197
    const/4 v7, 0x6

    .line 198
    const-string v8, "<4>AST"

    .line 199
    .line 200
    invoke-direct {v0, v7, v8}, Lantlr/Token;-><init>(ILjava/lang/String;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p1, v4, v0}, Lantlr/Grammar;->setOption(Ljava/lang/String;Lantlr/Token;)Z

    .line 204
    .line 205
    .line 206
    :cond_6
    iput-object v1, p0, Lantlr/PythonCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 207
    .line 208
    const-string v0, "_t"

    .line 209
    .line 210
    iput-object v0, p0, Lantlr/PythonCodeGenerator;->commonExtraArgs:Ljava/lang/String;

    .line 211
    .line 212
    const-string v1, "self, _t"

    .line 213
    .line 214
    iput-object v1, p0, Lantlr/PythonCodeGenerator;->commonExtraParams:Ljava/lang/String;

    .line 215
    .line 216
    iput-object v5, p0, Lantlr/PythonCodeGenerator;->commonLocalVars:Ljava/lang/String;

    .line 217
    .line 218
    iput-object v0, p0, Lantlr/PythonCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 219
    .line 220
    iput-object v2, p0, Lantlr/PythonCodeGenerator;->exceptionThrown:Ljava/lang/String;

    .line 221
    .line 222
    const-string v0, "raise antlr.NoViableAltException(_t)"

    .line 223
    .line 224
    iput-object v0, p0, Lantlr/PythonCodeGenerator;->throwNoViable:Ljava/lang/String;

    .line 225
    .line 226
    const-string v0, "Walker"

    .line 227
    .line 228
    iput-object v0, p0, Lantlr/PythonCodeGenerator;->treeWalkerClassName:Ljava/lang/String;

    .line 229
    .line 230
    invoke-virtual {p1, v3}, Lantlr/Grammar;->hasOption(Ljava/lang/String;)Z

    .line 231
    .line 232
    .line 233
    move-result v0

    .line 234
    if-eqz v0, :cond_7

    .line 235
    .line 236
    invoke-virtual {p1, v3}, Lantlr/Grammar;->getOption(Ljava/lang/String;)Lantlr/Token;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    if-eqz p1, :cond_7

    .line 241
    .line 242
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    invoke-static {p1, v6, v6}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    if-eqz p1, :cond_7

    .line 251
    .line 252
    iput-object p1, p0, Lantlr/PythonCodeGenerator;->treeWalkerClassName:Ljava/lang/String;

    .line 253
    .line 254
    :cond_7
    return-void

    .line 255
    :cond_8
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
.method public _printAction(Ljava/lang/String;)V
    .locals 13

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x1

    .line 12
    const/4 v5, 0x0

    .line 13
    :goto_0
    const/16 v6, 0x20

    .line 14
    .line 15
    const/16 v7, 0xd

    .line 16
    .line 17
    const/16 v8, 0xa

    .line 18
    .line 19
    if-ge v3, v0, :cond_6

    .line 20
    .line 21
    if-nez v4, :cond_1

    .line 22
    .line 23
    goto :goto_2

    .line 24
    :cond_1
    add-int/lit8 v9, v3, 0x1

    .line 25
    .line 26
    invoke-virtual {p1, v3}, Ljava/lang/String;->charAt(I)C

    .line 27
    .line 28
    .line 29
    move-result v10

    .line 30
    if-eq v10, v8, :cond_5

    .line 31
    .line 32
    if-eq v10, v7, :cond_3

    .line 33
    .line 34
    if-eq v10, v6, :cond_2

    .line 35
    .line 36
    move v3, v9

    .line 37
    const/4 v4, 0x0

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    move v3, v9

    .line 40
    goto :goto_0

    .line 41
    :cond_3
    if-gt v9, v0, :cond_4

    .line 42
    .line 43
    invoke-virtual {p1, v9}, Ljava/lang/String;->charAt(I)C

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    if-ne v5, v8, :cond_4

    .line 48
    .line 49
    add-int/lit8 v3, v3, 0x2

    .line 50
    .line 51
    move v5, v3

    .line 52
    goto :goto_1

    .line 53
    :cond_4
    move v5, v9

    .line 54
    :goto_1
    move v3, v5

    .line 55
    goto :goto_0

    .line 56
    :cond_5
    move v3, v9

    .line 57
    move v5, v3

    .line 58
    goto :goto_0

    .line 59
    :cond_6
    :goto_2
    if-nez v4, :cond_7

    .line 60
    .line 61
    add-int/lit8 v3, v3, -0x1

    .line 62
    .line 63
    :cond_7
    sub-int v4, v3, v5

    .line 64
    .line 65
    :cond_8
    add-int/lit8 v0, v0, -0x1

    .line 66
    .line 67
    if-le v0, v3, :cond_9

    .line 68
    .line 69
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    invoke-virtual {p0, v5}, Lantlr/PythonCodeGenerator;->isspace(C)Z

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    if-nez v5, :cond_8

    .line 78
    .line 79
    :cond_9
    const/4 v5, 0x0

    .line 80
    :goto_3
    if-le v3, v0, :cond_a

    .line 81
    .line 82
    iget-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 83
    .line 84
    invoke-virtual {p1}, Ljava/io/PrintWriter;->println()V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_a
    invoke-virtual {p1, v3}, Ljava/lang/String;->charAt(I)C

    .line 89
    .line 90
    .line 91
    move-result v9

    .line 92
    const/16 v10, 0x9

    .line 93
    .line 94
    if-eq v9, v10, :cond_e

    .line 95
    .line 96
    if-eq v9, v8, :cond_d

    .line 97
    .line 98
    if-eq v9, v7, :cond_c

    .line 99
    .line 100
    if-eq v9, v6, :cond_b

    .line 101
    .line 102
    iget-object v10, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 103
    .line 104
    invoke-virtual {v10, v9}, Ljava/io/PrintWriter;->print(C)V

    .line 105
    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_b
    iget-object v9, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 109
    .line 110
    const-string v10, " "

    .line 111
    .line 112
    invoke-virtual {v9, v10}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    goto :goto_4

    .line 116
    :cond_c
    add-int/lit8 v5, v3, 0x1

    .line 117
    .line 118
    if-gt v5, v0, :cond_d

    .line 119
    .line 120
    invoke-virtual {p1, v5}, Ljava/lang/String;->charAt(I)C

    .line 121
    .line 122
    .line 123
    move-result v9

    .line 124
    if-ne v9, v8, :cond_d

    .line 125
    .line 126
    move v3, v5

    .line 127
    :cond_d
    const/4 v5, 0x1

    .line 128
    goto :goto_4

    .line 129
    :cond_e
    sget-object v9, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 130
    .line 131
    const-string v10, "warning: tab characters used in Python action"

    .line 132
    .line 133
    invoke-virtual {v9, v10}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    iget-object v9, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 137
    .line 138
    const-string v10, "        "

    .line 139
    .line 140
    invoke-virtual {v9, v10}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    :goto_4
    if-eqz v5, :cond_14

    .line 144
    .line 145
    iget-object v5, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 146
    .line 147
    const-string v9, "\n"

    .line 148
    .line 149
    invoke-virtual {v5, v9}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->printTabs()V

    .line 153
    .line 154
    .line 155
    add-int/lit8 v3, v3, 0x1

    .line 156
    .line 157
    const/4 v5, 0x0

    .line 158
    const/4 v10, 0x0

    .line 159
    :goto_5
    if-le v3, v0, :cond_f

    .line 160
    .line 161
    goto :goto_8

    .line 162
    :cond_f
    invoke-virtual {p1, v3}, Ljava/lang/String;->charAt(I)C

    .line 163
    .line 164
    .line 165
    move-result v11

    .line 166
    invoke-virtual {p0, v11}, Lantlr/PythonCodeGenerator;->isspace(C)Z

    .line 167
    .line 168
    .line 169
    move-result v12

    .line 170
    if-nez v12, :cond_10

    .line 171
    .line 172
    add-int/lit8 v3, v3, -0x1

    .line 173
    .line 174
    goto :goto_8

    .line 175
    :cond_10
    if-eq v11, v8, :cond_12

    .line 176
    .line 177
    if-eq v11, v7, :cond_11

    .line 178
    .line 179
    goto :goto_6

    .line 180
    :cond_11
    add-int/lit8 v5, v3, 0x1

    .line 181
    .line 182
    if-gt v5, v0, :cond_12

    .line 183
    .line 184
    invoke-virtual {p1, v5}, Ljava/lang/String;->charAt(I)C

    .line 185
    .line 186
    .line 187
    move-result v11

    .line 188
    if-ne v11, v8, :cond_12

    .line 189
    .line 190
    move v3, v5

    .line 191
    :cond_12
    const/4 v5, 0x1

    .line 192
    :goto_6
    if-eqz v5, :cond_13

    .line 193
    .line 194
    iget-object v5, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 195
    .line 196
    invoke-virtual {v5, v9}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->printTabs()V

    .line 200
    .line 201
    .line 202
    const/4 v5, 0x0

    .line 203
    const/4 v10, 0x0

    .line 204
    goto :goto_7

    .line 205
    :cond_13
    if-ge v10, v4, :cond_14

    .line 206
    .line 207
    add-int/lit8 v10, v10, 0x1

    .line 208
    .line 209
    :goto_7
    add-int/lit8 v3, v3, 0x1

    .line 210
    .line 211
    goto :goto_5

    .line 212
    :cond_14
    :goto_8
    add-int/2addr v3, v2

    .line 213
    goto/16 :goto_3
.end method

.method public _printJavadoc(Ljava/lang/String;)V
    .locals 10

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 6
    .line 7
    const-string v2, "\n"

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->printTabs()V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 16
    .line 17
    const-string v3, "###"

    .line 18
    .line 19
    invoke-virtual {v1, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v5, 0x0

    .line 25
    :goto_0
    if-lt v4, v0, :cond_0

    .line 26
    .line 27
    iget-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/io/PrintWriter;->println()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    invoke-virtual {p1, v4}, Ljava/lang/String;->charAt(I)C

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    const/16 v7, 0x9

    .line 38
    .line 39
    const/4 v8, 0x1

    .line 40
    if-eq v6, v7, :cond_4

    .line 41
    .line 42
    const/16 v7, 0xa

    .line 43
    .line 44
    if-eq v6, v7, :cond_3

    .line 45
    .line 46
    const/16 v9, 0xd

    .line 47
    .line 48
    if-eq v6, v9, :cond_2

    .line 49
    .line 50
    const/16 v7, 0x20

    .line 51
    .line 52
    if-eq v6, v7, :cond_1

    .line 53
    .line 54
    iget-object v7, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 55
    .line 56
    invoke-virtual {v7, v6}, Ljava/io/PrintWriter;->print(C)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    iget-object v6, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 61
    .line 62
    const-string v7, " "

    .line 63
    .line 64
    invoke-virtual {v6, v7}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    add-int/lit8 v5, v4, 0x1

    .line 69
    .line 70
    if-gt v5, v0, :cond_3

    .line 71
    .line 72
    invoke-virtual {p1, v5}, Ljava/lang/String;->charAt(I)C

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    if-ne v6, v7, :cond_3

    .line 77
    .line 78
    move v4, v5

    .line 79
    :cond_3
    const/4 v5, 0x1

    .line 80
    goto :goto_1

    .line 81
    :cond_4
    iget-object v6, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 82
    .line 83
    const-string v7, "\t"

    .line 84
    .line 85
    invoke-virtual {v6, v7}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    :goto_1
    if-eqz v5, :cond_5

    .line 89
    .line 90
    iget-object v5, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 91
    .line 92
    invoke-virtual {v5, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->printTabs()V

    .line 96
    .line 97
    .line 98
    iget-object v5, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 99
    .line 100
    invoke-virtual {v5, v3}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    const/4 v5, 0x0

    .line 104
    :cond_5
    add-int/2addr v4, v8

    .line 105
    goto :goto_0
.end method

.method public addSemPred(Ljava/lang/String;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/PythonCodeGenerator;->semPreds:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/collections/impl/Vector;->appendElement(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lantlr/PythonCodeGenerator;->semPreds:Lantlr/collections/impl/Vector;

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

.method public checkCurrentOutputStream()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/NullPointerException;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/NullPointerException;-><init>()V

    .line 9
    .line 10
    .line 11
    throw v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    :catch_0
    const-string v0, "current output is not set"

    .line 13
    .line 14
    invoke-static {v0}, Lantlr/Utils;->error(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :goto_0
    return-void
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

.method public extractIdOfAction(Ljava/lang/String;II)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->removeAssignmentFromDeclaration(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public extractTypeOfAction(Ljava/lang/String;II)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, ""

    .line 2
    .line 3
    return-object p1
.end method

.method public flushTokens()V
    .locals 6

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->checkCurrentOutputStream()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const-string v1, "### import antlr.Token "

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v1, "from antlr import Token"

    .line 15
    .line 16
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v1, "### >>>The Known Token Types <<<"

    .line 20
    .line 21
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 25
    .line 26
    iget-object v2, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    .line 27
    .line 28
    iget-object v2, v2, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/util/Hashtable;->elements()Ljava/util/Enumeration;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    const/4 v3, 0x0

    .line 35
    :goto_0
    invoke-interface {v2}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-nez v4, :cond_0

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    invoke-interface {v2}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    check-cast v4, Lantlr/TokenManager;

    .line 47
    .line 48
    invoke-interface {v4}, Lantlr/TokenManager;->isReadOnly()Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-nez v5, :cond_2

    .line 53
    .line 54
    if-nez v3, :cond_1

    .line 55
    .line 56
    invoke-virtual {p0, v4}, Lantlr/PythonCodeGenerator;->genTokenTypes(Lantlr/TokenManager;)V

    .line 57
    .line 58
    .line 59
    const/4 v3, 0x1

    .line 60
    :cond_1
    iput-object v1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 61
    .line 62
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->genTokenInterchange(Lantlr/TokenManager;)V

    .line 63
    .line 64
    .line 65
    iput-object v1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 66
    .line 67
    :cond_2
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->exitIfError()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :catch_0
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->exitIfError()V

    .line 72
    .line 73
    .line 74
    :goto_1
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->checkCurrentOutputStream()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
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

    if-nez v1, :cond_0

    goto :goto_1

    .line 3
    :cond_0
    invoke-interface {v0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lantlr/Grammar;

    .line 4
    iget-object v2, p0, Lantlr/CodeGenerator;->analyzer:Lantlr/LLkGrammarAnalyzer;

    invoke-virtual {v1, v2}, Lantlr/Grammar;->setGrammarAnalyzer(Lantlr/LLkGrammarAnalyzer;)V

    .line 5
    invoke-virtual {v1, p0}, Lantlr/Grammar;->setCodeGenerator(Lantlr/CodeGenerator;)V

    .line 6
    iget-object v2, p0, Lantlr/CodeGenerator;->analyzer:Lantlr/LLkGrammarAnalyzer;

    invoke-interface {v2, v1}, Lantlr/LLkGrammarAnalyzer;->setGrammar(Lantlr/Grammar;)V

    .line 7
    invoke-direct {p0, v1}, Lantlr/PythonCodeGenerator;->setupGrammarParameters(Lantlr/Grammar;)V

    .line 8
    invoke-virtual {v1}, Lantlr/Grammar;->generate()V

    .line 9
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->exitIfError()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 10
    iget-object v1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const/4 v2, 0x0

    invoke-virtual {v1, v0, v2}, Lantlr/Tool;->reportException(Ljava/lang/Exception;Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method public gen(Lantlr/ActionElement;)V
    .locals 3

    .line 11
    iget-boolean v0, p1, Lantlr/ActionElement;->isSemPred:Z

    if-eqz v0, :cond_0

    .line 12
    iget-object v0, p1, Lantlr/ActionElement;->actionText:Ljava/lang/String;

    iget p1, p1, Lantlr/GrammarElement;->line:I

    invoke-virtual {p0, v0, p1}, Lantlr/PythonCodeGenerator;->genSemPred(Ljava/lang/String;I)V

    goto/16 :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v0, v0, Lantlr/Grammar;->hasSyntacticPredicate:Z

    if-eqz v0, :cond_1

    .line 14
    const-string v0, "if not self.inputState.guessing:"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 15
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 16
    :cond_1
    new-instance v0, Lantlr/ActionTransInfo;

    invoke-direct {v0}, Lantlr/ActionTransInfo;-><init>()V

    .line 17
    iget-object v1, p1, Lantlr/ActionElement;->actionText:Ljava/lang/String;

    .line 18
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result p1

    .line 19
    iget-object v2, p0, Lantlr/PythonCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 20
    invoke-virtual {p0, v1, p1, v2, v0}, Lantlr/PythonCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    move-result-object p1

    .line 21
    iget-object v1, v0, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    if-eqz v1, :cond_2

    .line 22
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = currentAST.root"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 23
    :cond_2
    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->printAction(Ljava/lang/String;)V

    .line 24
    iget-boolean p1, v0, Lantlr/ActionTransInfo;->assignToRoot:Z

    if-eqz p1, :cond_3

    .line 25
    new-instance p1, Ljava/lang/StringBuffer;

    const-string v1, "currentAST.root = "

    invoke-direct {p1, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v1, v0, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 26
    new-instance p1, Ljava/lang/StringBuffer;

    const-string v1, "if ("

    invoke-direct {p1, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v1, v0, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, " != None) and ("

    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, v0, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ".getFirstChild() != None):"

    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 27
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 28
    new-instance p1, Ljava/lang/StringBuffer;

    const-string v1, "currentAST.child = "

    invoke-direct {p1, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, v0, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, ".getFirstChild()"

    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 29
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 30
    const-string p1, "else:"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 31
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 32
    new-instance p1, Ljava/lang/StringBuffer;

    invoke-direct {p1, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v0, v0, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 33
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 34
    const-string p1, "currentAST.advanceChildToEnd()"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 35
    :cond_3
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->hasSyntacticPredicate:Z

    if-eqz p1, :cond_4

    .line 36
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    :cond_4
    :goto_0
    return-void
.end method

.method public gen(Lantlr/AlternativeBlock;)V
    .locals 3

    .line 37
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

    .line 38
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->genBlockPreamble(Lantlr/AlternativeBlock;)V

    .line 39
    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->genBlockInitAction(Lantlr/AlternativeBlock;)V

    .line 40
    iget-object v0, p0, Lantlr/PythonCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 41
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1

    .line 42
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lantlr/PythonCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 43
    :cond_1
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v1, v1, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    invoke-interface {v1, p1}, Lantlr/LLkGrammarAnalyzer;->deterministic(Lantlr/AlternativeBlock;)Z

    .line 44
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    const/4 v2, 0x1

    .line 45
    invoke-virtual {p0, p1, v2}, Lantlr/PythonCodeGenerator;->genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/PythonBlockFinishingInfo;

    move-result-object p1

    .line 46
    iget-object v2, p0, Lantlr/PythonCodeGenerator;->throwNoViable:Ljava/lang/String;

    invoke-direct {p0, p1, v2}, Lantlr/PythonCodeGenerator;->genBlockFinish(Lantlr/PythonBlockFinishingInfo;Ljava/lang/String;)V

    .line 47
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 48
    iput-object v0, p0, Lantlr/PythonCodeGenerator;->currentASTResult:Ljava/lang/String;

    return-void
.end method

.method public gen(Lantlr/BlockEndElement;)V
    .locals 3

    .line 49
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

    .line 50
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

    .line 51
    :cond_0
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 52
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/PythonCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 53
    :cond_1
    iget-boolean v0, p0, Lantlr/PythonCodeGenerator;->saveText:Z

    if-eqz v0, :cond_2

    .line 54
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_2

    goto :goto_0

    :cond_2
    const/4 v2, 0x0

    :goto_0
    iput-boolean v2, p0, Lantlr/PythonCodeGenerator;->saveText:Z

    .line 55
    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->genMatch(Lantlr/GrammarAtom;)V

    .line 56
    iput-boolean v0, p0, Lantlr/PythonCodeGenerator;->saveText:Z

    return-void
.end method

.method public gen(Lantlr/CharRangeElement;)V
    .locals 3

    .line 57
    invoke-virtual {p1}, Lantlr/CharRangeElement;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    iget v0, p0, Lantlr/PythonCodeGenerator;->syntacticPredLevel:I

    if-nez v0, :cond_0

    .line 58
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/CharRangeElement;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/PythonCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 59
    :cond_0
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/LexerGrammar;

    if-eqz v0, :cond_2

    .line 60
    iget-boolean v0, p0, Lantlr/PythonCodeGenerator;->saveText:Z

    if-eqz v0, :cond_1

    .line 61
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

    .line 62
    const-string v1, "_saveIndex = self.text.length()"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 63
    :cond_3
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "self.matchRange(u"

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p1, Lantlr/CharRangeElement;->beginText:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, ", u"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object p1, p1, Lantlr/CharRangeElement;->endText:Ljava/lang/String;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string p1, ")"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    if-eqz v0, :cond_4

    .line 64
    const-string p1, "self.text.setLength(_saveIndex)"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    :cond_4
    return-void
.end method

.method public gen(Lantlr/LexerGrammar;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 65
    iget-boolean v0, p1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v0, :cond_0

    .line 66
    new-instance v0, Lantlr/collections/impl/Vector;

    invoke-direct {v0}, Lantlr/collections/impl/Vector;-><init>()V

    iput-object v0, p0, Lantlr/PythonCodeGenerator;->semPreds:Lantlr/collections/impl/Vector;

    .line 67
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->setGrammar(Lantlr/Grammar;)V

    .line 68
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/LexerGrammar;

    if-nez v0, :cond_1

    .line 69
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const-string v1, "Internal error generating lexer"

    invoke-virtual {v0, v1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 70
    :cond_1
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v0}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/PythonCodeGenerator;->setupOutput(Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 71
    iput-boolean v0, p0, Lantlr/PythonCodeGenerator;->genAST:Z

    const/4 v1, 0x1

    .line 72
    iput-boolean v1, p0, Lantlr/PythonCodeGenerator;->saveText:Z

    .line 73
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 74
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->genHeader()V

    .line 75
    const-string v2, "### import antlr and other modules .."

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 76
    const-string v2, "import sys"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 77
    const-string v2, "import antlr"

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 78
    const-string v2, ""

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 79
    const-string v3, "version = sys.version.split()[0]"

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 80
    const-string v3, "if version < \'2.2.1\':"

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 81
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v3, v1

    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 82
    const-string v3, "False = 0"

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 83
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v3, v1

    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 84
    const-string v3, "if version < \'2.3\':"

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 85
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v3, v1

    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 86
    const-string v3, "True = not False"

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 87
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v3, v1

    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 88
    const-string v3, "### header action >>> "

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 89
    iget-object v3, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    invoke-virtual {v3, v2}, Lantlr/DefineGrammarSymbols;->getHeaderAction(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3, v0}, Lantlr/PythonCodeGenerator;->printActionCode(Ljava/lang/String;I)V

    .line 90
    const-string v3, "### header action <<< "

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 91
    const-string v3, "### preamble action >>> "

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 92
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->preambleAction:Lantlr/Token;

    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3, v0}, Lantlr/PythonCodeGenerator;->printActionCode(Ljava/lang/String;I)V

    .line 93
    const-string v3, "### preamble action <<< "

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 94
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->superClass:Ljava/lang/String;

    if-eqz v3, :cond_2

    goto :goto_0

    .line 95
    :cond_2
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, "antlr."

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v4}, Lantlr/Grammar;->getSuperClass()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    .line 96
    :goto_0
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v4, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    const-string v5, "classHeaderPrefix"

    invoke-virtual {v4, v5}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lantlr/Token;

    .line 97
    const-string v5, "\""

    if-eqz v4, :cond_3

    .line 98
    invoke-virtual {v4}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v5, v5}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 99
    :cond_3
    const-string v4, "### >>>The Literals<<<"

    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 100
    const-string v4, "literals = {}"

    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 101
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v4, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v4}, Lantlr/TokenManager;->getTokenSymbolKeys()Ljava/util/Enumeration;

    move-result-object v4

    .line 102
    :cond_4
    :goto_1
    invoke-interface {v4}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v6

    if-nez v6, :cond_b

    .line 103
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 104
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->flushTokens()V

    .line 105
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {p0, v4}, Lantlr/PythonCodeGenerator;->genJavadocComment(Lantlr/Grammar;)V

    .line 106
    new-instance v4, Ljava/lang/StringBuffer;

    const-string v6, "class "

    invoke-direct {v4, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v6, p0, Lantlr/PythonCodeGenerator;->lexerClassName:Ljava/lang/String;

    invoke-virtual {v4, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v6, "("

    invoke-virtual {v4, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v6, ") :"

    invoke-virtual {v4, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 107
    iget v4, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v4, v1

    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 108
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {p0, v4}, Lantlr/PythonCodeGenerator;->printGrammarAction(Lantlr/Grammar;)V

    .line 109
    const-string v4, "def __init__(self, *argv, **kwargs) :"

    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 110
    iget v4, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v4, v1

    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 111
    new-instance v4, Ljava/lang/StringBuffer;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v4, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v3, ".__init__(self, *argv, **kwargs)"

    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 112
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, "self.caseSensitiveLiterals = "

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-boolean v4, p1, Lantlr/LexerGrammar;->caseSensitiveLiterals:Z

    invoke-virtual {p0, v4}, Lantlr/PythonCodeGenerator;->toString(Z)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 113
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, "self.setCaseSensitive("

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-boolean p1, p1, Lantlr/LexerGrammar;->caseSensitive:Z

    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->toString(Z)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v3, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string p1, ")"

    invoke-virtual {v3, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 114
    const-string p1, "self.literals = literals"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 115
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz p1, :cond_7

    .line 116
    const-string p1, "ruleNames[] = ["

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 117
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object p1, p1, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {p1}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object p1

    .line 118
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v3, v1

    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 119
    :cond_5
    :goto_2
    invoke-interface {p1}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v3

    if-nez v3, :cond_6

    .line 120
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 121
    const-string p1, "]"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_3

    .line 122
    :cond_6
    invoke-interface {p1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lantlr/GrammarSymbol;

    .line 123
    instance-of v4, v3, Lantlr/RuleSymbol;

    if-eqz v4, :cond_5

    .line 124
    new-instance v4, Ljava/lang/StringBuffer;

    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    check-cast v3, Lantlr/RuleSymbol;

    invoke-virtual {v3}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, "\","

    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_2

    .line 125
    :cond_7
    :goto_3
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->genHeaderInit(Lantlr/Grammar;)V

    .line 126
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 127
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->genNextToken()V

    .line 128
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 129
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object p1, p1, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {p1}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object v6

    const/4 p1, 0x0

    .line 130
    :goto_4
    invoke-interface {v6}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v1

    if-nez v1, :cond_9

    .line 131
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz p1, :cond_8

    .line 132
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->genSemPredMap()V

    .line 133
    :cond_8
    iget-object p1, p0, Lantlr/CodeGenerator;->bitsetsUsed:Lantlr/collections/impl/Vector;

    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    check-cast v0, Lantlr/LexerGrammar;

    iget-object v0, v0, Lantlr/LexerGrammar;->charVocabulary:Lantlr/collections/impl/BitSet;

    invoke-virtual {v0}, Lantlr/collections/impl/BitSet;->size()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lantlr/PythonCodeGenerator;->genBitsets(Lantlr/collections/impl/Vector;I)V

    .line 134
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 135
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->genHeaderMain(Lantlr/Grammar;)V

    .line 136
    iget-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {p1}, Ljava/io/PrintWriter;->close()V

    const/4 p1, 0x0

    .line 137
    iput-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    return-void

    .line 138
    :cond_9
    invoke-interface {v6}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lantlr/RuleSymbol;

    .line 139
    invoke-virtual {v1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v3

    const-string v4, "mnextToken"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_a

    add-int/lit8 v3, p1, 0x1

    .line 140
    invoke-virtual {p0, v1, v0, p1}, Lantlr/PythonCodeGenerator;->genRule(Lantlr/RuleSymbol;ZI)V

    move p1, v3

    .line 141
    :cond_a
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->exitIfError()V

    goto :goto_4

    .line 142
    :cond_b
    invoke-interface {v4}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 143
    invoke-virtual {v6, v0}, Ljava/lang/String;->charAt(I)C

    move-result v7

    const/16 v8, 0x22

    if-eq v7, v8, :cond_c

    goto/16 :goto_1

    .line 144
    :cond_c
    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v7, v7, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v7, v6}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    move-result-object v6

    .line 145
    instance-of v7, v6, Lantlr/StringLiteralSymbol;

    if-eqz v7, :cond_4

    .line 146
    check-cast v6, Lantlr/StringLiteralSymbol;

    .line 147
    new-instance v7, Ljava/lang/StringBuffer;

    const-string v8, "literals[u"

    invoke-direct {v7, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v8, "] = "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Lantlr/TokenSymbol;->getTokenType()I

    move-result v6

    invoke-virtual {v7, v6}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto/16 :goto_1
.end method

.method public gen(Lantlr/OneOrMoreBlock;)V
    .locals 11

    .line 148
    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->genBlockPreamble(Lantlr/AlternativeBlock;)V

    .line 149
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 150
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "_cnt_"

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    .line 151
    :cond_0
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "_cnt"

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget v1, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    .line 152
    :goto_0
    new-instance v1, Ljava/lang/StringBuffer;

    invoke-direct {v1}, Ljava/lang/StringBuffer;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "= 0"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 153
    const-string v1, "while True:"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 154
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 155
    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->genBlockInitAction(Lantlr/AlternativeBlock;)V

    .line 156
    iget-object v3, p0, Lantlr/PythonCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 157
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_1

    .line 158
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, Lantlr/PythonCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 159
    :cond_1
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v4, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    invoke-interface {v4, p1}, Lantlr/LLkGrammarAnalyzer;->deterministic(Lantlr/OneOrMoreBlock;)Z

    .line 160
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget v4, v4, Lantlr/Grammar;->maxk:I

    .line 161
    iget-boolean v5, p1, Lantlr/AlternativeBlock;->greedy:Z

    const/4 v6, 0x0

    const/4 v7, 0x1

    if-nez v5, :cond_2

    .line 162
    iget v5, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    if-gt v5, v4, :cond_2

    .line 163
    iget-object v8, p1, Lantlr/BlockWithImpliedExitPath;->exitCache:[Lantlr/Lookahead;

    aget-object v5, v8, v5

    invoke-virtual {v5}, Lantlr/Lookahead;->containsEpsilon()Z

    move-result v5

    if-eqz v5, :cond_2

    .line 164
    iget v4, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    :goto_1
    const/4 v5, 0x1

    goto :goto_2

    .line 165
    :cond_2
    iget-boolean v5, p1, Lantlr/AlternativeBlock;->greedy:Z

    if-nez v5, :cond_3

    .line 166
    iget v5, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    const v8, 0x7fffffff

    if-ne v5, v8, :cond_3

    goto :goto_1

    :cond_3
    const/4 v5, 0x0

    .line 167
    :goto_2
    const-string v8, "break"

    const-string v9, "if "

    if-eqz v5, :cond_4

    .line 168
    new-instance v5, Ljava/lang/StringBuffer;

    const-string v10, "### nongreedy (...)+ loop; exit depth is "

    invoke-direct {v5, v10}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget v10, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    invoke-virtual {v5, v10}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 169
    iget-object v5, p1, Lantlr/BlockWithImpliedExitPath;->exitCache:[Lantlr/Lookahead;

    .line 170
    invoke-virtual {p0, v5, v4}, Lantlr/PythonCodeGenerator;->getLookaheadTestExpression([Lantlr/Lookahead;I)Ljava/lang/String;

    move-result-object v4

    .line 171
    const-string v5, "### nongreedy exit test"

    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 172
    new-instance v5, Ljava/lang/StringBuffer;

    invoke-direct {v5, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v10, " >= 1 and "

    invoke-virtual {v5, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, ":"

    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 173
    iget v4, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v4, v7

    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 174
    invoke-virtual {p0, v8}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 175
    iget v4, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v4, v7

    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 176
    :cond_4
    invoke-virtual {p0, p1, v6}, Lantlr/PythonCodeGenerator;->genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/PythonBlockFinishingInfo;

    move-result-object p1

    .line 177
    invoke-direct {p0, p1, v8}, Lantlr/PythonCodeGenerator;->genBlockFinish(Lantlr/PythonBlockFinishingInfo;Ljava/lang/String;)V

    .line 178
    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 179
    new-instance p1, Ljava/lang/StringBuffer;

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {p1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v2, " += 1"

    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 180
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 181
    new-instance p1, Ljava/lang/StringBuffer;

    invoke-direct {p1, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v0, " < 1:"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 182
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr p1, v7

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 183
    iget-object p1, p0, Lantlr/PythonCodeGenerator;->throwNoViable:Ljava/lang/String;

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 184
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v7

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 185
    iput-object v3, p0, Lantlr/PythonCodeGenerator;->currentASTResult:Ljava/lang/String;

    return-void
.end method

.method public gen(Lantlr/ParserGrammar;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 186
    iget-boolean v0, p1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v0, :cond_0

    .line 187
    new-instance v0, Lantlr/collections/impl/Vector;

    invoke-direct {v0}, Lantlr/collections/impl/Vector;-><init>()V

    iput-object v0, p0, Lantlr/PythonCodeGenerator;->semPreds:Lantlr/collections/impl/Vector;

    .line 188
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->setGrammar(Lantlr/Grammar;)V

    .line 189
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of p1, p1, Lantlr/ParserGrammar;

    if-nez p1, :cond_1

    .line 190
    iget-object p1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const-string v0, "Internal error generating parser"

    invoke-virtual {p1, v0}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 191
    :cond_1
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {p1}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->setupOutput(Ljava/lang/String;)V

    .line 192
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->buildAST:Z

    iput-boolean p1, p0, Lantlr/PythonCodeGenerator;->genAST:Z

    const/4 p1, 0x0

    .line 193
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 194
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->genHeader()V

    .line 195
    const-string v0, "### import antlr and other modules .."

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 196
    const-string v0, "import sys"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 197
    const-string v0, "import antlr"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 198
    const-string v0, ""

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 199
    const-string v1, "version = sys.version.split()[0]"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 200
    const-string v1, "if version < \'2.2.1\':"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 201
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    const/4 v2, 0x1

    add-int/2addr v1, v2

    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 202
    const-string v1, "False = 0"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 203
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v1, v2

    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 204
    const-string v1, "if version < \'2.3\':"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 205
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v1, v2

    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 206
    const-string v1, "True = not False"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 207
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v1, v2

    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 208
    const-string v1, "### header action >>> "

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 209
    iget-object v1, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    invoke-virtual {v1, v0}, Lantlr/DefineGrammarSymbols;->getHeaderAction(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1, p1}, Lantlr/PythonCodeGenerator;->printActionCode(Ljava/lang/String;I)V

    .line 210
    const-string v1, "### header action <<< "

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 211
    const-string v1, "### preamble action>>>"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 212
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v1, v1, Lantlr/Grammar;->preambleAction:Lantlr/Token;

    invoke-virtual {v1}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1, p1}, Lantlr/PythonCodeGenerator;->printActionCode(Ljava/lang/String;I)V

    .line 213
    const-string v1, "### preamble action <<<"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 214
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->flushTokens()V

    .line 215
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v1, v1, Lantlr/Grammar;->superClass:Ljava/lang/String;

    if-eqz v1, :cond_2

    goto :goto_0

    .line 216
    :cond_2
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v3, "antlr."

    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v3}, Lantlr/Grammar;->getSuperClass()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    .line 217
    :goto_0
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {p0, v3}, Lantlr/PythonCodeGenerator;->genJavadocComment(Lantlr/Grammar;)V

    .line 218
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    const-string v4, "classHeaderPrefix"

    invoke-virtual {v3, v4}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lantlr/Token;

    .line 219
    const-string v4, "\""

    if-eqz v3, :cond_3

    .line 220
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v4, v4}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 221
    :cond_3
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v5, "class "

    invoke-direct {v3, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v5, p0, Lantlr/PythonCodeGenerator;->parserClassName:Ljava/lang/String;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, "("

    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 222
    const-string v3, "):"

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 223
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v3, v2

    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 224
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v3, v3, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v3, :cond_6

    .line 225
    const-string v3, "_ruleNames = ["

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 226
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {v3}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object v3

    .line 227
    iget v5, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v5, v2

    iput v5, p0, Lantlr/CodeGenerator;->tabs:I

    .line 228
    :cond_4
    :goto_1
    invoke-interface {v3}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v5

    if-nez v5, :cond_5

    .line 229
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v3, v2

    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 230
    const-string v3, "]"

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_2

    .line 231
    :cond_5
    invoke-interface {v3}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lantlr/GrammarSymbol;

    .line 232
    instance-of v6, v5, Lantlr/RuleSymbol;

    if-eqz v6, :cond_4

    .line 233
    new-instance v6, Ljava/lang/StringBuffer;

    invoke-direct {v6, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    check-cast v5, Lantlr/RuleSymbol;

    invoke-virtual {v5}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v6, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, "\","

    invoke-virtual {v6, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_1

    .line 234
    :cond_6
    :goto_2
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {p0, v3}, Lantlr/PythonCodeGenerator;->printGrammarAction(Lantlr/Grammar;)V

    .line 235
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 236
    const-string v3, "def __init__(self, *args, **kwargs):"

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 237
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v3, v2

    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 238
    new-instance v3, Ljava/lang/StringBuffer;

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v3, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, ".__init__(self, *args, **kwargs)"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 239
    const-string v1, "self.tokenNames = _tokenNames"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 240
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v1, v1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v1, :cond_7

    .line 241
    const-string v1, "self.ruleNames  = _ruleNames"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 242
    const-string v1, "self.semPredNames = _semPredNames"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 243
    const-string v1, "self.setupDebugging(self.tokenBuf)"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 244
    :cond_7
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v1, v1, Lantlr/Grammar;->buildAST:Z

    if-eqz v1, :cond_8

    .line 245
    const-string v1, "self.buildTokenTypeASTClassMap()"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 246
    const-string v1, "self.astFactory = antlr.ASTFactory(self.getTokenTypeToASTClassMap())"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 247
    iget-object v1, p0, Lantlr/PythonCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    if-eqz v1, :cond_8

    .line 248
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v3, "self.astFactory.setASTNodeClass("

    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 249
    iget-object v3, p0, Lantlr/PythonCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, ")"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    .line 250
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 251
    :cond_8
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {p0, v1}, Lantlr/PythonCodeGenerator;->genHeaderInit(Lantlr/Grammar;)V

    .line 252
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 253
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v1, v1, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {v1}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object v1

    const/4 v3, 0x0

    .line 254
    :goto_3
    invoke-interface {v1}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v4

    if-nez v4, :cond_b

    .line 255
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v1, v1, Lantlr/Grammar;->buildAST:Z

    if-eqz v1, :cond_9

    .line 256
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->genTokenASTNodeMap()V

    .line 257
    :cond_9
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->genTokenStrings()V

    .line 258
    iget-object v1, p0, Lantlr/CodeGenerator;->bitsetsUsed:Lantlr/collections/impl/Vector;

    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v2}, Lantlr/TokenManager;->maxTokenType()I

    move-result v2

    invoke-virtual {p0, v1, v2}, Lantlr/PythonCodeGenerator;->genBitsets(Lantlr/collections/impl/Vector;I)V

    .line 259
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v1, v1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v1, :cond_a

    .line 260
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->genSemPredMap()V

    .line 261
    :cond_a
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 262
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 263
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->genHeaderMain(Lantlr/Grammar;)V

    .line 264
    iget-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {p1}, Ljava/io/PrintWriter;->close()V

    const/4 p1, 0x0

    .line 265
    iput-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    return-void

    .line 266
    :cond_b
    invoke-interface {v1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lantlr/GrammarSymbol;

    .line 267
    instance-of v5, v4, Lantlr/RuleSymbol;

    if-eqz v5, :cond_d

    .line 268
    check-cast v4, Lantlr/RuleSymbol;

    .line 269
    iget-object v5, v4, Lantlr/RuleSymbol;->references:Lantlr/collections/impl/Vector;

    invoke-virtual {v5}, Lantlr/collections/impl/Vector;->size()I

    move-result v5

    if-nez v5, :cond_c

    const/4 v5, 0x1

    goto :goto_4

    :cond_c
    const/4 v5, 0x0

    :goto_4
    add-int/lit8 v6, v3, 0x1

    invoke-virtual {p0, v4, v5, v3}, Lantlr/PythonCodeGenerator;->genRule(Lantlr/RuleSymbol;ZI)V

    move v3, v6

    .line 270
    :cond_d
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->exitIfError()V

    goto :goto_3
.end method

.method public gen(Lantlr/RuleRefElement;)V
    .locals 6

    .line 271
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    const-string v1, ")"

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v2, Ljava/lang/StringBuffer;

    const-string v3, "genRR("

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 272
    :cond_0
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    invoke-virtual {v0, v2}, Lantlr/Grammar;->getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;

    move-result-object v0

    check-cast v0, Lantlr/RuleSymbol;

    .line 273
    const-string v2, "Rule \'"

    if-eqz v0, :cond_11

    invoke-virtual {v0}, Lantlr/RuleSymbol;->isDefined()Z

    move-result v3

    if-nez v3, :cond_1

    goto/16 :goto_2

    .line 274
    :cond_1
    invoke-direct {p0, p1}, Lantlr/PythonCodeGenerator;->genErrorTryForElement(Lantlr/AlternativeElement;)V

    .line 275
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v3, v3, Lantlr/TreeWalkerGrammar;

    if-eqz v3, :cond_2

    .line 276
    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_2

    .line 277
    iget v3, p0, Lantlr/PythonCodeGenerator;->syntacticPredLevel:I

    if-nez v3, :cond_2

    .line 278
    new-instance v3, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v4, " = antlr.ifelse(_t == antlr.ASTNULL, None, "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v4, p0, Lantlr/PythonCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 279
    :cond_2
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v1, v1, Lantlr/LexerGrammar;

    const/4 v3, 0x3

    if-eqz v1, :cond_4

    iget-boolean v1, p0, Lantlr/PythonCodeGenerator;->saveText:Z

    if-eqz v1, :cond_3

    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v1

    if-ne v1, v3, :cond_4

    .line 280
    :cond_3
    const-string v1, "_saveIndex = self.text.length()"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 281
    :cond_4
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->printTabs()V

    .line 282
    iget-object v1, p1, Lantlr/RuleRefElement;->idAssign:Ljava/lang/String;

    if-eqz v1, :cond_6

    .line 283
    iget-object v0, v0, Lantlr/RuleSymbol;->block:Lantlr/RuleBlock;

    iget-object v0, v0, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    if-nez v0, :cond_5

    .line 284
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    new-instance v1, Ljava/lang/StringBuffer;

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "\' has no return type"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v2}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v4

    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    move-result v5

    invoke-virtual {v0, v1, v2, v4, v5}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 285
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

    .line 286
    :cond_6
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v1, v1, Lantlr/LexerGrammar;

    if-nez v1, :cond_7

    iget v1, p0, Lantlr/PythonCodeGenerator;->syntacticPredLevel:I

    if-nez v1, :cond_7

    iget-object v0, v0, Lantlr/RuleSymbol;->block:Lantlr/RuleBlock;

    iget-object v0, v0, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    if-eqz v0, :cond_7

    .line 287
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    new-instance v1, Ljava/lang/StringBuffer;

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "\' returns a value"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v2}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v4

    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    move-result v5

    invoke-virtual {v0, v1, v2, v4, v5}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 288
    :cond_7
    :goto_0
    invoke-direct {p0, p1}, Lantlr/PythonCodeGenerator;->GenRuleInvocation(Lantlr/RuleRefElement;)V

    .line 289
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/LexerGrammar;

    if-eqz v0, :cond_9

    iget-boolean v0, p0, Lantlr/PythonCodeGenerator;->saveText:Z

    if-eqz v0, :cond_8

    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v0

    if-ne v0, v3, :cond_9

    .line 290
    :cond_8
    const-string v0, "self.text.setLength(_saveIndex)"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 291
    :cond_9
    iget v0, p0, Lantlr/PythonCodeGenerator;->syntacticPredLevel:I

    if-nez v0, :cond_10

    .line 292
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v1, v0, Lantlr/Grammar;->hasSyntacticPredicate:Z

    if-eqz v1, :cond_b

    .line 293
    iget-boolean v0, v0, Lantlr/Grammar;->buildAST:Z

    if-eqz v0, :cond_a

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_b

    .line 294
    :cond_a
    iget-boolean v0, p0, Lantlr/PythonCodeGenerator;->genAST:Z

    if-eqz v0, :cond_b

    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 295
    :cond_b
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v0, v0, Lantlr/Grammar;->buildAST:Z

    if-eqz v0, :cond_c

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_c

    .line 296
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, "_AST = self.returnAST"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 297
    :cond_c
    iget-boolean v0, p0, Lantlr/PythonCodeGenerator;->genAST:Z

    if-eqz v0, :cond_f

    .line 298
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_e

    const/4 v1, 0x2

    if-eq v0, v1, :cond_d

    goto :goto_1

    .line 299
    :cond_d
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const-string v1, "Internal: encountered ^ after rule reference"

    invoke-virtual {v0, v1}, Lantlr/Tool;->error(Ljava/lang/String;)V

    goto :goto_1

    .line 300
    :cond_e
    const-string v0, "self.addASTChild(currentAST, self.returnAST)"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 301
    :cond_f
    :goto_1
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/LexerGrammar;

    if-eqz v0, :cond_10

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_10

    .line 302
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = self._returnToken"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 303
    :cond_10
    invoke-direct {p0, p1}, Lantlr/PythonCodeGenerator;->genErrorCatchForElement(Lantlr/AlternativeElement;)V

    return-void

    .line 304
    :cond_11
    :goto_2
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    new-instance v1, Ljava/lang/StringBuffer;

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "\' is not defined"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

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

    .line 305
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

    .line 306
    :cond_0
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    iget v0, p0, Lantlr/PythonCodeGenerator;->syntacticPredLevel:I

    if-nez v0, :cond_1

    .line 307
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/PythonCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 308
    :cond_1
    invoke-direct {p0, p1}, Lantlr/PythonCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 309
    iget-boolean v0, p0, Lantlr/PythonCodeGenerator;->saveText:Z

    if-eqz v0, :cond_2

    .line 310
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_2

    goto :goto_0

    :cond_2
    const/4 v2, 0x0

    :goto_0
    iput-boolean v2, p0, Lantlr/PythonCodeGenerator;->saveText:Z

    .line 311
    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->genMatch(Lantlr/GrammarAtom;)V

    .line 312
    iput-boolean v0, p0, Lantlr/PythonCodeGenerator;->saveText:Z

    .line 313
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of p1, p1, Lantlr/TreeWalkerGrammar;

    if-eqz p1, :cond_3

    .line 314
    const-string p1, "_t = _t.getNextSibling()"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    :cond_3
    return-void
.end method

.method public gen(Lantlr/TokenRangeElement;)V
    .locals 2

    .line 315
    invoke-direct {p0, p1}, Lantlr/PythonCodeGenerator;->genErrorTryForElement(Lantlr/AlternativeElement;)V

    .line 316
    invoke-virtual {p1}, Lantlr/TokenRangeElement;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    iget v0, p0, Lantlr/PythonCodeGenerator;->syntacticPredLevel:I

    if-nez v0, :cond_0

    .line 317
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/TokenRangeElement;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/PythonCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 318
    :cond_0
    invoke-direct {p0, p1}, Lantlr/PythonCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 319
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "self.matchRange(u"

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v1, p1, Lantlr/TokenRangeElement;->beginText:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ", u"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p1, Lantlr/TokenRangeElement;->endText:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 320
    invoke-direct {p0, p1}, Lantlr/PythonCodeGenerator;->genErrorCatchForElement(Lantlr/AlternativeElement;)V

    return-void
.end method

.method public gen(Lantlr/TokenRefElement;)V
    .locals 3

    .line 321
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

    .line 322
    :cond_0
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/LexerGrammar;

    if-eqz v0, :cond_1

    .line 323
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const-string v1, "Token reference found in lexer"

    invoke-virtual {v0, v1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 324
    :cond_1
    invoke-direct {p0, p1}, Lantlr/PythonCodeGenerator;->genErrorTryForElement(Lantlr/AlternativeElement;)V

    .line 325
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    iget v0, p0, Lantlr/PythonCodeGenerator;->syntacticPredLevel:I

    if-nez v0, :cond_2

    .line 326
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/PythonCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 327
    :cond_2
    invoke-direct {p0, p1}, Lantlr/PythonCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 328
    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->genMatch(Lantlr/GrammarAtom;)V

    .line 329
    invoke-direct {p0, p1}, Lantlr/PythonCodeGenerator;->genErrorCatchForElement(Lantlr/AlternativeElement;)V

    .line 330
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of p1, p1, Lantlr/TreeWalkerGrammar;

    if-eqz p1, :cond_3

    .line 331
    const-string p1, "_t = _t.getNextSibling()"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    :cond_3
    return-void
.end method

.method public gen(Lantlr/TreeElement;)V
    .locals 6

    .line 332
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "_t"

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget v1, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v1, " = _t"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 333
    iget-object v0, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v0}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 334
    new-instance v0, Ljava/lang/StringBuffer;

    iget-object v1, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = antlr.ifelse(_t == antlr.ASTNULL, None, _t)"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 335
    :cond_0
    iget-object v0, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v0}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v0

    const/4 v1, 0x3

    const/4 v2, 0x1

    if-ne v0, v1, :cond_1

    .line 336
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 337
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v3

    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    move-result v4

    .line 338
    const-string v5, "Suffixing a root node with \'!\' is not implemented"

    invoke-virtual {v0, v5, v1, v3, v4}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 339
    iget-object v0, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v0, v2}, Lantlr/AlternativeElement;->setAutoGenType(I)V

    .line 340
    :cond_1
    iget-object v0, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v0}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_2

    .line 341
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 342
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v3

    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    move-result v4

    .line 343
    const-string v5, "Suffixing a root node with \'^\' is redundant; already a root"

    invoke-virtual {v0, v5, v1, v3, v4}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 344
    iget-object v0, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v0, v2}, Lantlr/AlternativeElement;->setAutoGenType(I)V

    .line 345
    :cond_2
    iget-object v0, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-direct {p0, v0}, Lantlr/PythonCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 346
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v0, v0, Lantlr/Grammar;->buildAST:Z

    if-eqz v0, :cond_3

    .line 347
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "_currentAST"

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget v1, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v1, " = currentAST.copy()"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 348
    const-string v0, "currentAST.root = currentAST.child"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 349
    const-string v0, "currentAST.child = None"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 350
    :cond_3
    iget-object v0, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    instance-of v1, v0, Lantlr/WildcardElement;

    if-eqz v1, :cond_4

    .line 351
    const-string v0, "if not _t: raise antlr.MismatchedTokenException()"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_0

    .line 352
    :cond_4
    invoke-virtual {p0, v0}, Lantlr/PythonCodeGenerator;->genMatch(Lantlr/GrammarAtom;)V

    .line 353
    :goto_0
    const-string v0, "_t = _t.getFirstChild()"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 354
    :goto_1
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getAlternatives()Lantlr/collections/impl/Vector;

    move-result-object v1

    invoke-virtual {v1}, Lantlr/collections/impl/Vector;->size()I

    move-result v1

    if-lt v0, v1, :cond_6

    .line 355
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v0, v0, Lantlr/Grammar;->buildAST:Z

    if-eqz v0, :cond_5

    .line 356
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "currentAST = _currentAST"

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget v1, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 357
    :cond_5
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "_t = _t"

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget p1, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 358
    const-string p1, "_t = _t.getNextSibling()"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    return-void

    .line 359
    :cond_6
    invoke-virtual {p1, v0}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    move-result-object v1

    .line 360
    iget-object v1, v1, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    :goto_2
    if-nez v1, :cond_7

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    .line 361
    :cond_7
    invoke-virtual {v1}, Lantlr/GrammarElement;->generate()V

    .line 362
    iget-object v1, v1, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    goto :goto_2
.end method

.method public gen(Lantlr/TreeWalkerGrammar;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 363
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->setGrammar(Lantlr/Grammar;)V

    .line 364
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of p1, p1, Lantlr/TreeWalkerGrammar;

    if-nez p1, :cond_0

    .line 365
    iget-object p1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const-string v0, "Internal error generating tree-walker"

    invoke-virtual {p1, v0}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 366
    :cond_0
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {p1}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->setupOutput(Ljava/lang/String;)V

    .line 367
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->buildAST:Z

    iput-boolean p1, p0, Lantlr/PythonCodeGenerator;->genAST:Z

    const/4 p1, 0x0

    .line 368
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 369
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->genHeader()V

    .line 370
    const-string v0, "### import antlr and other modules .."

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 371
    const-string v0, "import sys"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 372
    const-string v0, "import antlr"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 373
    const-string v0, ""

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 374
    const-string v1, "version = sys.version.split()[0]"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 375
    const-string v1, "if version < \'2.2.1\':"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 376
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    const/4 v2, 0x1

    add-int/2addr v1, v2

    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 377
    const-string v1, "False = 0"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 378
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v1, v2

    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 379
    const-string v1, "if version < \'2.3\':"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 380
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v1, v2

    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 381
    const-string v1, "True = not False"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 382
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v1, v2

    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 383
    const-string v1, "### header action >>> "

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 384
    iget-object v1, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    invoke-virtual {v1, v0}, Lantlr/DefineGrammarSymbols;->getHeaderAction(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1, p1}, Lantlr/PythonCodeGenerator;->printActionCode(Ljava/lang/String;I)V

    .line 385
    const-string v1, "### header action <<< "

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 386
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->flushTokens()V

    .line 387
    const-string v1, "### user code>>>"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 388
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v1, v1, Lantlr/Grammar;->preambleAction:Lantlr/Token;

    invoke-virtual {v1}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1, p1}, Lantlr/PythonCodeGenerator;->printActionCode(Ljava/lang/String;I)V

    .line 389
    const-string v1, "### user code<<<"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 390
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v1, v1, Lantlr/Grammar;->superClass:Ljava/lang/String;

    if-eqz v1, :cond_1

    goto :goto_0

    .line 391
    :cond_1
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v3, "antlr."

    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v3}, Lantlr/Grammar;->getSuperClass()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    .line 392
    :goto_0
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 393
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    const-string v4, "classHeaderPrefix"

    invoke-virtual {v3, v4}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lantlr/Token;

    if-eqz v3, :cond_2

    .line 394
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v3

    const-string v4, "\""

    invoke-static {v3, v4, v4}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 395
    :cond_2
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {p0, v3}, Lantlr/PythonCodeGenerator;->genJavadocComment(Lantlr/Grammar;)V

    .line 396
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, "class "

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, Lantlr/PythonCodeGenerator;->treeWalkerClassName:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, "("

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, "):"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 397
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v3, v2

    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 398
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 399
    const-string v3, "# ctor .."

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 400
    const-string v3, "def __init__(self, *args, **kwargs):"

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 401
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v3, v2

    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 402
    new-instance v3, Ljava/lang/StringBuffer;

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v3, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, ".__init__(self, *args, **kwargs)"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 403
    const-string v1, "self.tokenNames = _tokenNames"

    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 404
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {p0, v1}, Lantlr/PythonCodeGenerator;->genHeaderInit(Lantlr/Grammar;)V

    .line 405
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v1, v2

    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 406
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 407
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {p0, v0}, Lantlr/PythonCodeGenerator;->printGrammarAction(Lantlr/Grammar;)V

    .line 408
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v0, v0, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {v0}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object v0

    const/4 v1, 0x0

    .line 409
    :goto_1
    invoke-interface {v0}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v3

    if-nez v3, :cond_3

    .line 410
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->genTokenStrings()V

    .line 411
    iget-object v0, p0, Lantlr/CodeGenerator;->bitsetsUsed:Lantlr/collections/impl/Vector;

    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v1, v1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v1}, Lantlr/TokenManager;->maxTokenType()I

    move-result v1

    invoke-virtual {p0, v0, v1}, Lantlr/PythonCodeGenerator;->genBitsets(Lantlr/collections/impl/Vector;I)V

    .line 412
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 413
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->genHeaderMain(Lantlr/Grammar;)V

    .line 414
    iget-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {p1}, Ljava/io/PrintWriter;->close()V

    const/4 p1, 0x0

    .line 415
    iput-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    return-void

    .line 416
    :cond_3
    invoke-interface {v0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lantlr/GrammarSymbol;

    .line 417
    instance-of v4, v3, Lantlr/RuleSymbol;

    if-eqz v4, :cond_5

    .line 418
    check-cast v3, Lantlr/RuleSymbol;

    .line 419
    iget-object v4, v3, Lantlr/RuleSymbol;->references:Lantlr/collections/impl/Vector;

    invoke-virtual {v4}, Lantlr/collections/impl/Vector;->size()I

    move-result v4

    if-nez v4, :cond_4

    const/4 v4, 0x1

    goto :goto_2

    :cond_4
    const/4 v4, 0x0

    :goto_2
    add-int/lit8 v5, v1, 0x1

    invoke-virtual {p0, v3, v4, v1}, Lantlr/PythonCodeGenerator;->genRule(Lantlr/RuleSymbol;ZI)V

    move v1, v5

    .line 420
    :cond_5
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->exitIfError()V

    goto :goto_1
.end method

.method public gen(Lantlr/WildcardElement;)V
    .locals 3

    .line 421
    invoke-virtual {p1}, Lantlr/WildcardElement;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    iget v0, p0, Lantlr/PythonCodeGenerator;->syntacticPredLevel:I

    if-nez v0, :cond_0

    .line 422
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/WildcardElement;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/PythonCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 423
    :cond_0
    invoke-direct {p0, p1}, Lantlr/PythonCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 424
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v1, v0, Lantlr/TreeWalkerGrammar;

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    .line 425
    const-string p1, "if not _t:"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 426
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr p1, v2

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 427
    const-string p1, "raise antlr.MismatchedTokenException()"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 428
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v2

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    goto :goto_0

    .line 429
    :cond_1
    instance-of v1, v0, Lantlr/LexerGrammar;

    if-eqz v1, :cond_5

    .line 430
    instance-of v0, v0, Lantlr/LexerGrammar;

    const/4 v1, 0x3

    if-eqz v0, :cond_3

    .line 431
    iget-boolean v0, p0, Lantlr/PythonCodeGenerator;->saveText:Z

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v0

    if-ne v0, v1, :cond_3

    .line 432
    :cond_2
    const-string v0, "_saveIndex = self.text.length()"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 433
    :cond_3
    const-string v0, "self.matchNot(antlr.EOF_CHAR)"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 434
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/LexerGrammar;

    if-eqz v0, :cond_6

    .line 435
    iget-boolean v0, p0, Lantlr/PythonCodeGenerator;->saveText:Z

    if-eqz v0, :cond_4

    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result p1

    if-ne p1, v1, :cond_6

    .line 436
    :cond_4
    const-string p1, "self.text.setLength(_saveIndex)"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_0

    .line 437
    :cond_5
    new-instance p1, Ljava/lang/StringBuffer;

    const-string v0, "self.matchNot("

    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-direct {p0, v2, v0}, Lantlr/PythonCodeGenerator;->getValueString(IZ)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v0, ")"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 438
    :cond_6
    :goto_0
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of p1, p1, Lantlr/TreeWalkerGrammar;

    if-eqz p1, :cond_7

    .line 439
    const-string p1, "_t = _t.getNextSibling()"

    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    :cond_7
    return-void
.end method

.method public gen(Lantlr/ZeroOrMoreBlock;)V
    .locals 9

    .line 440
    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->genBlockPreamble(Lantlr/AlternativeBlock;)V

    .line 441
    const-string v0, "while True:"

    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 442
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 443
    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->genBlockInitAction(Lantlr/AlternativeBlock;)V

    .line 444
    iget-object v1, p0, Lantlr/PythonCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 445
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_0

    .line 446
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lantlr/PythonCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 447
    :cond_0
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    invoke-interface {v2, p1}, Lantlr/LLkGrammarAnalyzer;->deterministic(Lantlr/ZeroOrMoreBlock;)Z

    .line 448
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget v2, v2, Lantlr/Grammar;->maxk:I

    .line 449
    iget-boolean v3, p1, Lantlr/AlternativeBlock;->greedy:Z

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-nez v3, :cond_1

    .line 450
    iget v3, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    if-gt v3, v2, :cond_1

    .line 451
    iget-object v6, p1, Lantlr/BlockWithImpliedExitPath;->exitCache:[Lantlr/Lookahead;

    aget-object v3, v6, v3

    invoke-virtual {v3}, Lantlr/Lookahead;->containsEpsilon()Z

    move-result v3

    if-eqz v3, :cond_1

    .line 452
    iget v2, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    :goto_0
    const/4 v3, 0x1

    goto :goto_1

    .line 453
    :cond_1
    iget-boolean v3, p1, Lantlr/AlternativeBlock;->greedy:Z

    if-nez v3, :cond_2

    .line 454
    iget v3, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    const v6, 0x7fffffff

    if-ne v3, v6, :cond_2

    goto :goto_0

    :cond_2
    const/4 v3, 0x0

    .line 455
    :goto_1
    const-string v6, "break"

    if-eqz v3, :cond_4

    .line 456
    iget-boolean v3, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-eqz v3, :cond_3

    .line 457
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v7, Ljava/lang/StringBuffer;

    const-string v8, "nongreedy (...)* loop; exit depth is "

    invoke-direct {v7, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 458
    iget v8, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v7

    .line 459
    invoke-virtual {v3, v7}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 460
    :cond_3
    iget-object v3, p1, Lantlr/BlockWithImpliedExitPath;->exitCache:[Lantlr/Lookahead;

    invoke-virtual {p0, v3, v2}, Lantlr/PythonCodeGenerator;->getLookaheadTestExpression([Lantlr/Lookahead;I)Ljava/lang/String;

    move-result-object v2

    .line 461
    const-string v3, "###  nongreedy exit test"

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 462
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v7, "if ("

    invoke-direct {v3, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "):"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 463
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v2, v5

    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 464
    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 465
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v2, v5

    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 466
    :cond_4
    invoke-virtual {p0, p1, v4}, Lantlr/PythonCodeGenerator;->genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/PythonBlockFinishingInfo;

    move-result-object p1

    .line 467
    invoke-direct {p0, p1, v6}, Lantlr/PythonCodeGenerator;->genBlockFinish(Lantlr/PythonBlockFinishingInfo;Ljava/lang/String;)V

    .line 468
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 469
    iput-object v1, p0, Lantlr/PythonCodeGenerator;->currentASTResult:Ljava/lang/String;

    return-void
.end method

.method public genASTDeclaration(Lantlr/AlternativeElement;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/PythonCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {p0, p1, v0}, Lantlr/PythonCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;)V

    return-void
.end method

.method public genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;)V
    .locals 1

    .line 2
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, p1, v0, p2}, Lantlr/PythonCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 3
    iget-object p3, p0, Lantlr/PythonCodeGenerator;->declaredASTVariables:Ljava/util/Hashtable;

    invoke-virtual {p3, p1}, Ljava/util/Hashtable;->contains(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_0

    return-void

    .line 4
    :cond_0
    new-instance p3, Ljava/lang/StringBuffer;

    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p3, p2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string p2, "_AST = None"

    invoke-virtual {p3, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 5
    iget-object p2, p0, Lantlr/PythonCodeGenerator;->declaredASTVariables:Ljava/util/Hashtable;

    invoke-virtual {p2, p1, p1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public genAlt(Lantlr/Alternative;Lantlr/AlternativeBlock;)V
    .locals 8

    .line 1
    iget-boolean v0, p0, Lantlr/PythonCodeGenerator;->genAST:Z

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
    iput-boolean v3, p0, Lantlr/PythonCodeGenerator;->genAST:Z

    .line 17
    .line 18
    iget-boolean v3, p0, Lantlr/PythonCodeGenerator;->saveText:Z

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
    iput-boolean v1, p0, Lantlr/PythonCodeGenerator;->saveText:Z

    .line 30
    .line 31
    iget-object v1, p0, Lantlr/PythonCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 32
    .line 33
    new-instance v4, Ljava/util/Hashtable;

    .line 34
    .line 35
    invoke-direct {v4}, Ljava/util/Hashtable;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object v4, p0, Lantlr/PythonCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 39
    .line 40
    iget-object v4, p1, Lantlr/Alternative;->exceptionSpec:Lantlr/ExceptionSpec;

    .line 41
    .line 42
    if-eqz v4, :cond_2

    .line 43
    .line 44
    const-string v4, "try:"

    .line 45
    .line 46
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 50
    .line 51
    add-int/2addr v4, v2

    .line 52
    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 53
    .line 54
    :cond_2
    const-string v4, "pass"

    .line 55
    .line 56
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-object v4, p1, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 60
    .line 61
    :goto_1
    instance-of v5, v4, Lantlr/BlockEndElement;

    .line 62
    .line 63
    if-eqz v5, :cond_6

    .line 64
    .line 65
    iget-boolean v4, p0, Lantlr/PythonCodeGenerator;->genAST:Z

    .line 66
    .line 67
    if-eqz v4, :cond_4

    .line 68
    .line 69
    instance-of v4, p2, Lantlr/RuleBlock;

    .line 70
    .line 71
    if-eqz v4, :cond_3

    .line 72
    .line 73
    check-cast p2, Lantlr/RuleBlock;

    .line 74
    .line 75
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 76
    .line 77
    iget-boolean v4, v4, Lantlr/Grammar;->hasSyntacticPredicate:Z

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
    const-string p2, "_AST = currentAST.root"

    .line 93
    .line 94
    invoke-virtual {v4, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    invoke-virtual {p0, p2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    iget-object p2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 105
    .line 106
    iget-boolean p2, p2, Lantlr/Grammar;->hasSyntacticPredicate:Z

    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_3
    invoke-virtual {p2}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    if-eqz v4, :cond_4

    .line 114
    .line 115
    iget-object v4, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 116
    .line 117
    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 118
    .line 119
    invoke-virtual {v5}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    invoke-virtual {p2}, Lantlr/GrammarElement;->getLine()I

    .line 124
    .line 125
    .line 126
    move-result v6

    .line 127
    invoke-virtual {p2}, Lantlr/GrammarElement;->getColumn()I

    .line 128
    .line 129
    .line 130
    move-result p2

    .line 131
    const-string v7, "Labeled subrules not yet supported"

    .line 132
    .line 133
    invoke-virtual {v4, v7, v5, v6, p2}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 134
    .line 135
    .line 136
    :cond_4
    :goto_2
    iget-object p1, p1, Lantlr/Alternative;->exceptionSpec:Lantlr/ExceptionSpec;

    .line 137
    .line 138
    if-eqz p1, :cond_5

    .line 139
    .line 140
    iget p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 141
    .line 142
    sub-int/2addr p2, v2

    .line 143
    iput p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 144
    .line 145
    invoke-direct {p0, p1}, Lantlr/PythonCodeGenerator;->genErrorHandler(Lantlr/ExceptionSpec;)V

    .line 146
    .line 147
    .line 148
    :cond_5
    iput-boolean v0, p0, Lantlr/PythonCodeGenerator;->genAST:Z

    .line 149
    .line 150
    iput-boolean v3, p0, Lantlr/PythonCodeGenerator;->saveText:Z

    .line 151
    .line 152
    iput-object v1, p0, Lantlr/PythonCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 153
    .line 154
    return-void

    .line 155
    :cond_6
    invoke-virtual {v4}, Lantlr/GrammarElement;->generate()V

    .line 156
    .line 157
    .line 158
    iget-object v4, v4, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    .line 159
    .line 160
    goto :goto_1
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
    invoke-direct {p0, v1, v0}, Lantlr/PythonCodeGenerator;->genBitSet(Lantlr/collections/impl/BitSet;I)V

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
    iget-object v1, p0, Lantlr/PythonCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {p0, v0, p1, v1, v2}, Lantlr/PythonCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->printAction(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public genBlockPreamble(Lantlr/AlternativeBlock;)V
    .locals 6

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
    const-string v3, " = "

    .line 33
    .line 34
    if-nez v2, :cond_3

    .line 35
    .line 36
    instance-of v4, v1, Lantlr/AlternativeBlock;

    .line 37
    .line 38
    if-eqz v4, :cond_1

    .line 39
    .line 40
    instance-of v4, v1, Lantlr/RuleBlock;

    .line 41
    .line 42
    if-nez v4, :cond_1

    .line 43
    .line 44
    instance-of v4, v1, Lantlr/SynPredBlock;

    .line 45
    .line 46
    if-nez v4, :cond_1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    new-instance v2, Ljava/lang/StringBuffer;

    .line 50
    .line 51
    invoke-virtual {v1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-direct {v2, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 63
    .line 64
    .line 65
    iget-object v3, p0, Lantlr/PythonCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 78
    .line 79
    iget-boolean v2, v2, Lantlr/Grammar;->buildAST:Z

    .line 80
    .line 81
    if-eqz v2, :cond_7

    .line 82
    .line 83
    instance-of v2, v1, Lantlr/GrammarAtom;

    .line 84
    .line 85
    if-eqz v2, :cond_2

    .line 86
    .line 87
    move-object v2, v1

    .line 88
    check-cast v2, Lantlr/GrammarAtom;

    .line 89
    .line 90
    invoke-virtual {v2}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    if-eqz v3, :cond_2

    .line 95
    .line 96
    invoke-virtual {v2}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-virtual {p0, v1, v2}, Lantlr/PythonCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    goto/16 :goto_2

    .line 104
    .line 105
    :cond_2
    invoke-virtual {p0, v1}, Lantlr/PythonCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;)V

    .line 106
    .line 107
    .line 108
    goto/16 :goto_2

    .line 109
    .line 110
    :cond_3
    :goto_1
    if-nez v2, :cond_4

    .line 111
    .line 112
    move-object v2, v1

    .line 113
    check-cast v2, Lantlr/AlternativeBlock;

    .line 114
    .line 115
    iget-boolean v4, v2, Lantlr/AlternativeBlock;->not:Z

    .line 116
    .line 117
    if-eqz v4, :cond_4

    .line 118
    .line 119
    iget-object v4, p0, Lantlr/CodeGenerator;->analyzer:Lantlr/LLkGrammarAnalyzer;

    .line 120
    .line 121
    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 122
    .line 123
    instance-of v5, v5, Lantlr/LexerGrammar;

    .line 124
    .line 125
    invoke-interface {v4, v2, v5}, Lantlr/LLkGrammarAnalyzer;->subruleCanBeInverted(Lantlr/AlternativeBlock;Z)Z

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    if-eqz v2, :cond_4

    .line 130
    .line 131
    new-instance v2, Ljava/lang/StringBuffer;

    .line 132
    .line 133
    invoke-virtual {v1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    invoke-direct {v2, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 145
    .line 146
    .line 147
    iget-object v3, p0, Lantlr/PythonCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 148
    .line 149
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 160
    .line 161
    iget-boolean v2, v2, Lantlr/Grammar;->buildAST:Z

    .line 162
    .line 163
    if-eqz v2, :cond_7

    .line 164
    .line 165
    invoke-virtual {p0, v1}, Lantlr/PythonCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;)V

    .line 166
    .line 167
    .line 168
    goto :goto_2

    .line 169
    :cond_4
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 170
    .line 171
    iget-boolean v2, v2, Lantlr/Grammar;->buildAST:Z

    .line 172
    .line 173
    if-eqz v2, :cond_5

    .line 174
    .line 175
    invoke-virtual {p0, v1}, Lantlr/PythonCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;)V

    .line 176
    .line 177
    .line 178
    :cond_5
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 179
    .line 180
    instance-of v2, v2, Lantlr/LexerGrammar;

    .line 181
    .line 182
    if-eqz v2, :cond_6

    .line 183
    .line 184
    new-instance v2, Ljava/lang/StringBuffer;

    .line 185
    .line 186
    invoke-virtual {v1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    invoke-direct {v2, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    const-string v4, " = None"

    .line 198
    .line 199
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    :cond_6
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 210
    .line 211
    instance-of v2, v2, Lantlr/TreeWalkerGrammar;

    .line 212
    .line 213
    if-eqz v2, :cond_7

    .line 214
    .line 215
    new-instance v2, Ljava/lang/StringBuffer;

    .line 216
    .line 217
    invoke-virtual {v1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    invoke-direct {v2, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 229
    .line 230
    .line 231
    iget-object v1, p0, Lantlr/PythonCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 232
    .line 233
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    :cond_7
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 244
    .line 245
    goto/16 :goto_0

    .line 246
    .line 247
    :cond_8
    :goto_3
    return-void
.end method

.method public genCases(Lantlr/collections/impl/BitSet;)V
    .locals 3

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
    const-string v0, "elif la1 and la1 in "

    .line 38
    .line 39
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 43
    .line 44
    instance-of v0, v0, Lantlr/LexerGrammar;

    .line 45
    .line 46
    const/4 v1, 0x0

    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    const-string v0, "u\'"

    .line 50
    .line 51
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const/4 v0, 0x0

    .line 55
    :goto_0
    array-length v2, p1

    .line 56
    if-lt v0, v2, :cond_1

    .line 57
    .line 58
    const-string p1, "\':\n"

    .line 59
    .line 60
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_1
    aget v2, p1, v0

    .line 65
    .line 66
    invoke-direct {p0, v2, v1}, Lantlr/PythonCodeGenerator;->getValueString(IZ)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    add-int/lit8 v0, v0, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    const-string v0, "["

    .line 77
    .line 78
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    const/4 v0, 0x0

    .line 82
    :cond_3
    :goto_1
    array-length v2, p1

    .line 83
    if-lt v0, v2, :cond_4

    .line 84
    .line 85
    const-string p1, "]:\n"

    .line 86
    .line 87
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :cond_4
    aget v2, p1, v0

    .line 92
    .line 93
    invoke-direct {p0, v2, v1}, Lantlr/PythonCodeGenerator;->getValueString(IZ)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    add-int/lit8 v0, v0, 0x1

    .line 101
    .line 102
    array-length v2, p1

    .line 103
    if-ge v0, v2, :cond_3

    .line 104
    .line 105
    const-string v2, ","

    .line 106
    .line 107
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    goto :goto_1
.end method

.method public genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/PythonBlockFinishingInfo;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    new-instance v2, Lantlr/PythonBlockFinishingInfo;

    .line 6
    .line 7
    invoke-direct {v2}, Lantlr/PythonBlockFinishingInfo;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-boolean v3, v0, Lantlr/PythonCodeGenerator;->genAST:Z

    .line 11
    .line 12
    const/4 v4, 0x1

    .line 13
    const/4 v5, 0x0

    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getAutoGen()Z

    .line 17
    .line 18
    .line 19
    move-result v6

    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    const/4 v6, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v6, 0x0

    .line 25
    :goto_0
    iput-boolean v6, v0, Lantlr/PythonCodeGenerator;->genAST:Z

    .line 26
    .line 27
    iget-boolean v6, v0, Lantlr/PythonCodeGenerator;->saveText:Z

    .line 28
    .line 29
    if-eqz v6, :cond_1

    .line 30
    .line 31
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getAutoGen()Z

    .line 32
    .line 33
    .line 34
    move-result v7

    .line 35
    if-eqz v7, :cond_1

    .line 36
    .line 37
    const/4 v7, 0x1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/4 v7, 0x0

    .line 40
    :goto_1
    iput-boolean v7, v0, Lantlr/PythonCodeGenerator;->saveText:Z

    .line 41
    .line 42
    iget-boolean v7, v1, Lantlr/AlternativeBlock;->not:Z

    .line 43
    .line 44
    const-string v8, ""

    .line 45
    .line 46
    if-eqz v7, :cond_6

    .line 47
    .line 48
    iget-object v7, v0, Lantlr/CodeGenerator;->analyzer:Lantlr/LLkGrammarAnalyzer;

    .line 49
    .line 50
    iget-object v9, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 51
    .line 52
    instance-of v9, v9, Lantlr/LexerGrammar;

    .line 53
    .line 54
    invoke-interface {v7, v1, v9}, Lantlr/LLkGrammarAnalyzer;->subruleCanBeInverted(Lantlr/AlternativeBlock;Z)Z

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    if-eqz v7, :cond_6

    .line 59
    .line 60
    iget-boolean v3, v0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    .line 61
    .line 62
    if-eqz v3, :cond_2

    .line 63
    .line 64
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 65
    .line 66
    const-string v5, "special case: ~(subrule)"

    .line 67
    .line 68
    invoke-virtual {v3, v5}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    :cond_2
    iget-object v3, v0, Lantlr/CodeGenerator;->analyzer:Lantlr/LLkGrammarAnalyzer;

    .line 72
    .line 73
    invoke-interface {v3, v4, v1}, Lantlr/LLkGrammarAnalyzer;->look(ILantlr/AlternativeBlock;)Lantlr/Lookahead;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    if-eqz v4, :cond_3

    .line 82
    .line 83
    iget v4, v0, Lantlr/PythonCodeGenerator;->syntacticPredLevel:I

    .line 84
    .line 85
    if-nez v4, :cond_3

    .line 86
    .line 87
    new-instance v4, Ljava/lang/StringBuffer;

    .line 88
    .line 89
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    const-string v5, " = "

    .line 101
    .line 102
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 103
    .line 104
    .line 105
    iget-object v5, v0, Lantlr/PythonCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    invoke-virtual {v0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    :cond_3
    invoke-direct/range {p0 .. p1}, Lantlr/PythonCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 118
    .line 119
    .line 120
    iget-object v1, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 121
    .line 122
    instance-of v1, v1, Lantlr/TreeWalkerGrammar;

    .line 123
    .line 124
    if-eqz v1, :cond_4

    .line 125
    .line 126
    const-string v8, "_t, "

    .line 127
    .line 128
    :cond_4
    new-instance v1, Ljava/lang/StringBuffer;

    .line 129
    .line 130
    const-string v4, "self.match("

    .line 131
    .line 132
    invoke-direct {v1, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v1, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 136
    .line 137
    .line 138
    iget-object v3, v3, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 139
    .line 140
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->markBitsetForGen(Lantlr/collections/impl/BitSet;)I

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->getBitsetName(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 149
    .line 150
    .line 151
    const-string v3, ")"

    .line 152
    .line 153
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    invoke-virtual {v0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    iget-object v1, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 164
    .line 165
    instance-of v1, v1, Lantlr/TreeWalkerGrammar;

    .line 166
    .line 167
    if-eqz v1, :cond_5

    .line 168
    .line 169
    const-string v1, "_t = _t.getNextSibling()"

    .line 170
    .line 171
    invoke-virtual {v0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    :cond_5
    return-object v2

    .line 175
    :cond_6
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getAlternatives()Lantlr/collections/impl/Vector;

    .line 176
    .line 177
    .line 178
    move-result-object v7

    .line 179
    invoke-virtual {v7}, Lantlr/collections/impl/Vector;->size()I

    .line 180
    .line 181
    .line 182
    move-result v7

    .line 183
    if-ne v7, v4, :cond_9

    .line 184
    .line 185
    invoke-virtual {v1, v5}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 186
    .line 187
    .line 188
    move-result-object v7

    .line 189
    iget-object v9, v7, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 190
    .line 191
    if-eqz v9, :cond_7

    .line 192
    .line 193
    iget-object v9, v0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 194
    .line 195
    iget-object v10, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 196
    .line 197
    invoke-virtual {v10}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v10

    .line 201
    invoke-virtual {v1, v5}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 202
    .line 203
    .line 204
    move-result-object v11

    .line 205
    iget-object v11, v11, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 206
    .line 207
    invoke-virtual {v11}, Lantlr/GrammarElement;->getLine()I

    .line 208
    .line 209
    .line 210
    move-result v11

    .line 211
    invoke-virtual {v1, v5}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 212
    .line 213
    .line 214
    move-result-object v12

    .line 215
    iget-object v12, v12, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 216
    .line 217
    invoke-virtual {v12}, Lantlr/GrammarElement;->getColumn()I

    .line 218
    .line 219
    .line 220
    move-result v12

    .line 221
    const-string v13, "Syntactic predicate superfluous for single alternative"

    .line 222
    .line 223
    invoke-virtual {v9, v13, v10, v11, v12}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 224
    .line 225
    .line 226
    :cond_7
    if-eqz p2, :cond_9

    .line 227
    .line 228
    iget-object v3, v7, Lantlr/Alternative;->semPred:Ljava/lang/String;

    .line 229
    .line 230
    if-eqz v3, :cond_8

    .line 231
    .line 232
    iget v4, v1, Lantlr/GrammarElement;->line:I

    .line 233
    .line 234
    invoke-virtual {v0, v3, v4}, Lantlr/PythonCodeGenerator;->genSemPred(Ljava/lang/String;I)V

    .line 235
    .line 236
    .line 237
    :cond_8
    invoke-virtual {v0, v7, v1}, Lantlr/PythonCodeGenerator;->genAlt(Lantlr/Alternative;Lantlr/AlternativeBlock;)V

    .line 238
    .line 239
    .line 240
    return-object v2

    .line 241
    :cond_9
    const/4 v7, 0x0

    .line 242
    const/4 v9, 0x0

    .line 243
    :goto_2
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getAlternatives()Lantlr/collections/impl/Vector;

    .line 244
    .line 245
    .line 246
    move-result-object v10

    .line 247
    invoke-virtual {v10}, Lantlr/collections/impl/Vector;->size()I

    .line 248
    .line 249
    .line 250
    move-result v10

    .line 251
    if-lt v7, v10, :cond_28

    .line 252
    .line 253
    iget v7, v0, Lantlr/CodeGenerator;->makeSwitchThreshold:I

    .line 254
    .line 255
    const-string v10, "else:"

    .line 256
    .line 257
    const-string v11, "_t = antlr.ASTNULL"

    .line 258
    .line 259
    const-string v12, "if not _t:"

    .line 260
    .line 261
    if-lt v9, v7, :cond_e

    .line 262
    .line 263
    invoke-direct {v0, v4}, Lantlr/PythonCodeGenerator;->lookaheadString(I)Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v7

    .line 267
    iget-object v9, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 268
    .line 269
    instance-of v9, v9, Lantlr/TreeWalkerGrammar;

    .line 270
    .line 271
    if-eqz v9, :cond_a

    .line 272
    .line 273
    invoke-virtual {v0, v12}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 274
    .line 275
    .line 276
    iget v9, v0, Lantlr/CodeGenerator;->tabs:I

    .line 277
    .line 278
    add-int/2addr v9, v4

    .line 279
    iput v9, v0, Lantlr/CodeGenerator;->tabs:I

    .line 280
    .line 281
    invoke-virtual {v0, v11}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    iget v9, v0, Lantlr/CodeGenerator;->tabs:I

    .line 285
    .line 286
    sub-int/2addr v9, v4

    .line 287
    iput v9, v0, Lantlr/CodeGenerator;->tabs:I

    .line 288
    .line 289
    :cond_a
    new-instance v9, Ljava/lang/StringBuffer;

    .line 290
    .line 291
    const-string v13, "la1 = "

    .line 292
    .line 293
    invoke-direct {v9, v13}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v9, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 297
    .line 298
    .line 299
    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v7

    .line 303
    invoke-virtual {v0, v7}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 304
    .line 305
    .line 306
    const-string v7, "if False:"

    .line 307
    .line 308
    invoke-virtual {v0, v7}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    iget v7, v0, Lantlr/CodeGenerator;->tabs:I

    .line 312
    .line 313
    add-int/2addr v7, v4

    .line 314
    iput v7, v0, Lantlr/CodeGenerator;->tabs:I

    .line 315
    .line 316
    const-string v7, "pass"

    .line 317
    .line 318
    invoke-virtual {v0, v7}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    iget v7, v0, Lantlr/CodeGenerator;->tabs:I

    .line 322
    .line 323
    sub-int/2addr v7, v4

    .line 324
    iput v7, v0, Lantlr/CodeGenerator;->tabs:I

    .line 325
    .line 326
    const/4 v7, 0x0

    .line 327
    :goto_3
    iget-object v9, v1, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    .line 328
    .line 329
    invoke-virtual {v9}, Lantlr/collections/impl/Vector;->size()I

    .line 330
    .line 331
    .line 332
    move-result v9

    .line 333
    if-lt v7, v9, :cond_b

    .line 334
    .line 335
    invoke-virtual {v0, v10}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    iget v7, v0, Lantlr/CodeGenerator;->tabs:I

    .line 339
    .line 340
    add-int/2addr v7, v4

    .line 341
    iput v7, v0, Lantlr/CodeGenerator;->tabs:I

    .line 342
    .line 343
    const/4 v5, 0x1

    .line 344
    goto :goto_5

    .line 345
    :cond_b
    invoke-virtual {v1, v7}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 346
    .line 347
    .line 348
    move-result-object v9

    .line 349
    invoke-static {v9}, Lantlr/PythonCodeGenerator;->suitableForCaseExpression(Lantlr/Alternative;)Z

    .line 350
    .line 351
    .line 352
    move-result v13

    .line 353
    if-nez v13, :cond_c

    .line 354
    .line 355
    goto :goto_4

    .line 356
    :cond_c
    iget-object v13, v9, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    .line 357
    .line 358
    aget-object v13, v13, v4

    .line 359
    .line 360
    iget-object v14, v13, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 361
    .line 362
    invoke-virtual {v14}, Lantlr/collections/impl/BitSet;->degree()I

    .line 363
    .line 364
    .line 365
    move-result v14

    .line 366
    if-nez v14, :cond_d

    .line 367
    .line 368
    invoke-virtual {v13}, Lantlr/Lookahead;->containsEpsilon()Z

    .line 369
    .line 370
    .line 371
    move-result v14

    .line 372
    if-nez v14, :cond_d

    .line 373
    .line 374
    iget-object v13, v0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 375
    .line 376
    iget-object v14, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 377
    .line 378
    invoke-virtual {v14}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v14

    .line 382
    iget-object v15, v9, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 383
    .line 384
    invoke-virtual {v15}, Lantlr/GrammarElement;->getLine()I

    .line 385
    .line 386
    .line 387
    move-result v15

    .line 388
    iget-object v9, v9, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 389
    .line 390
    invoke-virtual {v9}, Lantlr/GrammarElement;->getColumn()I

    .line 391
    .line 392
    .line 393
    move-result v9

    .line 394
    const-string v5, "Alternate omitted due to empty prediction set"

    .line 395
    .line 396
    invoke-virtual {v13, v5, v14, v15, v9}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 397
    .line 398
    .line 399
    goto :goto_4

    .line 400
    :cond_d
    iget-object v5, v13, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 401
    .line 402
    invoke-virtual {v0, v5}, Lantlr/PythonCodeGenerator;->genCases(Lantlr/collections/impl/BitSet;)V

    .line 403
    .line 404
    .line 405
    iget v5, v0, Lantlr/CodeGenerator;->tabs:I

    .line 406
    .line 407
    add-int/2addr v5, v4

    .line 408
    iput v5, v0, Lantlr/CodeGenerator;->tabs:I

    .line 409
    .line 410
    invoke-virtual {v0, v9, v1}, Lantlr/PythonCodeGenerator;->genAlt(Lantlr/Alternative;Lantlr/AlternativeBlock;)V

    .line 411
    .line 412
    .line 413
    iget v5, v0, Lantlr/CodeGenerator;->tabs:I

    .line 414
    .line 415
    sub-int/2addr v5, v4

    .line 416
    iput v5, v0, Lantlr/CodeGenerator;->tabs:I

    .line 417
    .line 418
    :goto_4
    add-int/lit8 v7, v7, 0x1

    .line 419
    .line 420
    const/4 v5, 0x0

    .line 421
    goto :goto_3

    .line 422
    :cond_e
    const/4 v5, 0x0

    .line 423
    :goto_5
    iget-object v7, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 424
    .line 425
    instance-of v9, v7, Lantlr/LexerGrammar;

    .line 426
    .line 427
    if-eqz v9, :cond_f

    .line 428
    .line 429
    iget v7, v7, Lantlr/Grammar;->maxk:I

    .line 430
    .line 431
    goto :goto_6

    .line 432
    :cond_f
    const/4 v7, 0x0

    .line 433
    :goto_6
    move v13, v7

    .line 434
    const/4 v7, 0x0

    .line 435
    :goto_7
    if-gez v13, :cond_13

    .line 436
    .line 437
    iput-boolean v3, v0, Lantlr/PythonCodeGenerator;->genAST:Z

    .line 438
    .line 439
    iput-boolean v6, v0, Lantlr/PythonCodeGenerator;->saveText:Z

    .line 440
    .line 441
    if-eqz v5, :cond_11

    .line 442
    .line 443
    iput-object v8, v2, Lantlr/PythonBlockFinishingInfo;->postscript:Ljava/lang/String;

    .line 444
    .line 445
    iput-boolean v4, v2, Lantlr/PythonBlockFinishingInfo;->generatedSwitch:Z

    .line 446
    .line 447
    if-lez v7, :cond_10

    .line 448
    .line 449
    goto :goto_8

    .line 450
    :cond_10
    const/4 v4, 0x0

    .line 451
    :goto_8
    iput-boolean v4, v2, Lantlr/PythonBlockFinishingInfo;->generatedAnIf:Z

    .line 452
    .line 453
    goto :goto_a

    .line 454
    :cond_11
    iput-object v8, v2, Lantlr/PythonBlockFinishingInfo;->postscript:Ljava/lang/String;

    .line 455
    .line 456
    const/4 v1, 0x0

    .line 457
    iput-boolean v1, v2, Lantlr/PythonBlockFinishingInfo;->generatedSwitch:Z

    .line 458
    .line 459
    if-lez v7, :cond_12

    .line 460
    .line 461
    goto :goto_9

    .line 462
    :cond_12
    const/4 v4, 0x0

    .line 463
    :goto_9
    iput-boolean v4, v2, Lantlr/PythonBlockFinishingInfo;->generatedAnIf:Z

    .line 464
    .line 465
    :goto_a
    return-object v2

    .line 466
    :cond_13
    move v9, v7

    .line 467
    const/4 v7, 0x0

    .line 468
    :goto_b
    iget-object v14, v1, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    .line 469
    .line 470
    invoke-virtual {v14}, Lantlr/collections/impl/Vector;->size()I

    .line 471
    .line 472
    .line 473
    move-result v14

    .line 474
    if-lt v7, v14, :cond_14

    .line 475
    .line 476
    add-int/lit8 v13, v13, -0x1

    .line 477
    .line 478
    move v7, v9

    .line 479
    goto :goto_7

    .line 480
    :cond_14
    invoke-virtual {v1, v7}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 481
    .line 482
    .line 483
    move-result-object v14

    .line 484
    iget-boolean v15, v0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    .line 485
    .line 486
    if-eqz v15, :cond_15

    .line 487
    .line 488
    sget-object v15, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 489
    .line 490
    new-instance v4, Ljava/lang/StringBuffer;

    .line 491
    .line 492
    move/from16 v17, v3

    .line 493
    .line 494
    const-string v3, "genAlt: "

    .line 495
    .line 496
    invoke-direct {v4, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 497
    .line 498
    .line 499
    invoke-virtual {v4, v7}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 500
    .line 501
    .line 502
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 503
    .line 504
    .line 505
    move-result-object v3

    .line 506
    invoke-virtual {v15, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 507
    .line 508
    .line 509
    goto :goto_c

    .line 510
    :cond_15
    move/from16 v17, v3

    .line 511
    .line 512
    :goto_c
    if-eqz v5, :cond_16

    .line 513
    .line 514
    invoke-static {v14}, Lantlr/PythonCodeGenerator;->suitableForCaseExpression(Lantlr/Alternative;)Z

    .line 515
    .line 516
    .line 517
    move-result v3

    .line 518
    if-eqz v3, :cond_16

    .line 519
    .line 520
    iget-boolean v3, v0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    .line 521
    .line 522
    if-eqz v3, :cond_1a

    .line 523
    .line 524
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 525
    .line 526
    const-string v4, "ignoring alt because it was in the switch"

    .line 527
    .line 528
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 529
    .line 530
    .line 531
    goto :goto_f

    .line 532
    :cond_16
    iget-object v3, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 533
    .line 534
    instance-of v4, v3, Lantlr/LexerGrammar;

    .line 535
    .line 536
    if-eqz v4, :cond_1c

    .line 537
    .line 538
    iget v4, v14, Lantlr/Alternative;->lookaheadDepth:I

    .line 539
    .line 540
    const v15, 0x7fffffff

    .line 541
    .line 542
    .line 543
    if-ne v4, v15, :cond_17

    .line 544
    .line 545
    iget v4, v3, Lantlr/Grammar;->maxk:I

    .line 546
    .line 547
    :cond_17
    :goto_d
    const/4 v3, 0x1

    .line 548
    if-lt v4, v3, :cond_19

    .line 549
    .line 550
    iget-object v3, v14, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    .line 551
    .line 552
    aget-object v3, v3, v4

    .line 553
    .line 554
    invoke-virtual {v3}, Lantlr/Lookahead;->containsEpsilon()Z

    .line 555
    .line 556
    .line 557
    move-result v3

    .line 558
    if-nez v3, :cond_18

    .line 559
    .line 560
    goto :goto_e

    .line 561
    :cond_18
    add-int/lit8 v4, v4, -0x1

    .line 562
    .line 563
    goto :goto_d

    .line 564
    :cond_19
    :goto_e
    if-eq v4, v13, :cond_1b

    .line 565
    .line 566
    iget-boolean v3, v0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    .line 567
    .line 568
    if-eqz v3, :cond_1a

    .line 569
    .line 570
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 571
    .line 572
    new-instance v14, Ljava/lang/StringBuffer;

    .line 573
    .line 574
    const-string v15, "ignoring alt because effectiveDepth!=altDepth"

    .line 575
    .line 576
    invoke-direct {v14, v15}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 577
    .line 578
    .line 579
    invoke-virtual {v14, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 580
    .line 581
    .line 582
    const-string v4, "!="

    .line 583
    .line 584
    invoke-virtual {v14, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 585
    .line 586
    .line 587
    invoke-virtual {v14, v13}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 588
    .line 589
    .line 590
    invoke-virtual {v14}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 591
    .line 592
    .line 593
    move-result-object v4

    .line 594
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 595
    .line 596
    .line 597
    :cond_1a
    :goto_f
    move-object/from16 v19, v2

    .line 598
    .line 599
    move/from16 p2, v5

    .line 600
    .line 601
    move/from16 v18, v6

    .line 602
    .line 603
    move-object/from16 v20, v8

    .line 604
    .line 605
    const/4 v3, 0x1

    .line 606
    goto/16 :goto_16

    .line 607
    .line 608
    :cond_1b
    invoke-virtual {v0, v14, v4}, Lantlr/PythonCodeGenerator;->lookaheadIsEmpty(Lantlr/Alternative;I)Z

    .line 609
    .line 610
    .line 611
    move-result v3

    .line 612
    invoke-virtual {v0, v14, v4}, Lantlr/PythonCodeGenerator;->getLookaheadTestExpression(Lantlr/Alternative;I)Ljava/lang/String;

    .line 613
    .line 614
    .line 615
    move-result-object v4

    .line 616
    goto :goto_10

    .line 617
    :cond_1c
    iget v3, v3, Lantlr/Grammar;->maxk:I

    .line 618
    .line 619
    invoke-virtual {v0, v14, v3}, Lantlr/PythonCodeGenerator;->lookaheadIsEmpty(Lantlr/Alternative;I)Z

    .line 620
    .line 621
    .line 622
    move-result v3

    .line 623
    iget-object v4, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 624
    .line 625
    iget v4, v4, Lantlr/Grammar;->maxk:I

    .line 626
    .line 627
    invoke-virtual {v0, v14, v4}, Lantlr/PythonCodeGenerator;->getLookaheadTestExpression(Lantlr/Alternative;I)Ljava/lang/String;

    .line 628
    .line 629
    .line 630
    move-result-object v4

    .line 631
    :goto_10
    iget-object v15, v14, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    .line 632
    .line 633
    const/16 v16, 0x1

    .line 634
    .line 635
    aget-object v15, v15, v16

    .line 636
    .line 637
    iget-object v15, v15, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 638
    .line 639
    invoke-virtual {v15}, Lantlr/collections/impl/BitSet;->degree()I

    .line 640
    .line 641
    .line 642
    move-result v15

    .line 643
    move/from16 p2, v5

    .line 644
    .line 645
    const/16 v5, 0x7f

    .line 646
    .line 647
    move/from16 v18, v6

    .line 648
    .line 649
    const-string v6, ":"

    .line 650
    .line 651
    if-le v15, v5, :cond_1e

    .line 652
    .line 653
    invoke-static {v14}, Lantlr/PythonCodeGenerator;->suitableForCaseExpression(Lantlr/Alternative;)Z

    .line 654
    .line 655
    .line 656
    move-result v5

    .line 657
    if-eqz v5, :cond_1e

    .line 658
    .line 659
    if-nez v9, :cond_1d

    .line 660
    .line 661
    new-instance v3, Ljava/lang/StringBuffer;

    .line 662
    .line 663
    const-string v5, "<m1> if "

    .line 664
    .line 665
    invoke-direct {v3, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 666
    .line 667
    .line 668
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 669
    .line 670
    .line 671
    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 672
    .line 673
    .line 674
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 675
    .line 676
    .line 677
    move-result-object v3

    .line 678
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 679
    .line 680
    .line 681
    :goto_11
    move-object/from16 v19, v2

    .line 682
    .line 683
    move-object/from16 v20, v8

    .line 684
    .line 685
    goto/16 :goto_15

    .line 686
    .line 687
    :cond_1d
    new-instance v3, Ljava/lang/StringBuffer;

    .line 688
    .line 689
    const-string v5, "<m2> elif "

    .line 690
    .line 691
    invoke-direct {v3, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 692
    .line 693
    .line 694
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 695
    .line 696
    .line 697
    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 698
    .line 699
    .line 700
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 701
    .line 702
    .line 703
    move-result-object v3

    .line 704
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 705
    .line 706
    .line 707
    goto :goto_11

    .line 708
    :cond_1e
    if-eqz v3, :cond_20

    .line 709
    .line 710
    iget-object v3, v14, Lantlr/Alternative;->semPred:Ljava/lang/String;

    .line 711
    .line 712
    if-nez v3, :cond_20

    .line 713
    .line 714
    iget-object v3, v14, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 715
    .line 716
    if-nez v3, :cond_20

    .line 717
    .line 718
    if-nez v9, :cond_1f

    .line 719
    .line 720
    const-string v3, "##<m3> <closing"

    .line 721
    .line 722
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 723
    .line 724
    .line 725
    :goto_12
    const/4 v3, 0x0

    .line 726
    goto :goto_13

    .line 727
    :cond_1f
    const-string v3, "else: ## <m4>"

    .line 728
    .line 729
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 730
    .line 731
    .line 732
    iget v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 733
    .line 734
    const/4 v4, 0x1

    .line 735
    add-int/2addr v3, v4

    .line 736
    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 737
    .line 738
    goto :goto_12

    .line 739
    :goto_13
    iput-boolean v3, v2, Lantlr/PythonBlockFinishingInfo;->needAnErrorClause:Z

    .line 740
    .line 741
    goto :goto_11

    .line 742
    :cond_20
    const/4 v3, 0x0

    .line 743
    iget-object v5, v14, Lantlr/Alternative;->semPred:Ljava/lang/String;

    .line 744
    .line 745
    if-eqz v5, :cond_23

    .line 746
    .line 747
    new-instance v5, Lantlr/ActionTransInfo;

    .line 748
    .line 749
    invoke-direct {v5}, Lantlr/ActionTransInfo;-><init>()V

    .line 750
    .line 751
    .line 752
    iget-object v15, v14, Lantlr/Alternative;->semPred:Ljava/lang/String;

    .line 753
    .line 754
    iget v3, v1, Lantlr/GrammarElement;->line:I

    .line 755
    .line 756
    move-object/from16 v19, v2

    .line 757
    .line 758
    iget-object v2, v0, Lantlr/PythonCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 759
    .line 760
    invoke-virtual {v0, v15, v3, v2, v5}, Lantlr/PythonCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 761
    .line 762
    .line 763
    move-result-object v2

    .line 764
    iget-object v3, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 765
    .line 766
    instance-of v5, v3, Lantlr/ParserGrammar;

    .line 767
    .line 768
    const-string v15, "))"

    .line 769
    .line 770
    move-object/from16 v20, v8

    .line 771
    .line 772
    const-string v8, "("

    .line 773
    .line 774
    if-nez v5, :cond_21

    .line 775
    .line 776
    instance-of v5, v3, Lantlr/LexerGrammar;

    .line 777
    .line 778
    if-eqz v5, :cond_22

    .line 779
    .line 780
    :cond_21
    iget-boolean v3, v3, Lantlr/Grammar;->debuggingOutput:Z

    .line 781
    .line 782
    if-eqz v3, :cond_22

    .line 783
    .line 784
    new-instance v3, Ljava/lang/StringBuffer;

    .line 785
    .line 786
    invoke-direct {v3, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 787
    .line 788
    .line 789
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 790
    .line 791
    .line 792
    const-string v4, " and fireSemanticPredicateEvaluated(antlr.debug.SemanticPredicateEvent.PREDICTING, "

    .line 793
    .line 794
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 795
    .line 796
    .line 797
    iget-object v4, v0, Lantlr/CodeGenerator;->charFormatter:Lantlr/CharFormatter;

    .line 798
    .line 799
    invoke-interface {v4, v2}, Lantlr/CharFormatter;->escapeString(Ljava/lang/String;)Ljava/lang/String;

    .line 800
    .line 801
    .line 802
    move-result-object v4

    .line 803
    invoke-virtual {v0, v4}, Lantlr/PythonCodeGenerator;->addSemPred(Ljava/lang/String;)I

    .line 804
    .line 805
    .line 806
    move-result v4

    .line 807
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 808
    .line 809
    .line 810
    const-string v4, ", "

    .line 811
    .line 812
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 813
    .line 814
    .line 815
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 816
    .line 817
    .line 818
    invoke-virtual {v3, v15}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 819
    .line 820
    .line 821
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 822
    .line 823
    .line 824
    move-result-object v4

    .line 825
    goto :goto_14

    .line 826
    :cond_22
    new-instance v3, Ljava/lang/StringBuffer;

    .line 827
    .line 828
    invoke-direct {v3, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 829
    .line 830
    .line 831
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 832
    .line 833
    .line 834
    const-string v4, " and ("

    .line 835
    .line 836
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 837
    .line 838
    .line 839
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 840
    .line 841
    .line 842
    invoke-virtual {v3, v15}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 843
    .line 844
    .line 845
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 846
    .line 847
    .line 848
    move-result-object v4

    .line 849
    goto :goto_14

    .line 850
    :cond_23
    move-object/from16 v19, v2

    .line 851
    .line 852
    move-object/from16 v20, v8

    .line 853
    .line 854
    :goto_14
    if-lez v9, :cond_25

    .line 855
    .line 856
    iget-object v2, v14, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 857
    .line 858
    if-eqz v2, :cond_24

    .line 859
    .line 860
    invoke-virtual {v0, v10}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 861
    .line 862
    .line 863
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 864
    .line 865
    const/4 v3, 0x1

    .line 866
    add-int/2addr v2, v3

    .line 867
    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 868
    .line 869
    iget-object v2, v14, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 870
    .line 871
    invoke-virtual {v0, v2, v4}, Lantlr/PythonCodeGenerator;->genSynPred(Lantlr/SynPredBlock;Ljava/lang/String;)V

    .line 872
    .line 873
    .line 874
    goto :goto_15

    .line 875
    :cond_24
    new-instance v2, Ljava/lang/StringBuffer;

    .line 876
    .line 877
    const-string v3, "elif "

    .line 878
    .line 879
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 880
    .line 881
    .line 882
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 883
    .line 884
    .line 885
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 886
    .line 887
    .line 888
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 889
    .line 890
    .line 891
    move-result-object v2

    .line 892
    invoke-virtual {v0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 893
    .line 894
    .line 895
    goto :goto_15

    .line 896
    :cond_25
    iget-object v2, v14, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 897
    .line 898
    if-eqz v2, :cond_26

    .line 899
    .line 900
    invoke-virtual {v0, v2, v4}, Lantlr/PythonCodeGenerator;->genSynPred(Lantlr/SynPredBlock;Ljava/lang/String;)V

    .line 901
    .line 902
    .line 903
    goto :goto_15

    .line 904
    :cond_26
    iget-object v2, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 905
    .line 906
    instance-of v2, v2, Lantlr/TreeWalkerGrammar;

    .line 907
    .line 908
    if-eqz v2, :cond_27

    .line 909
    .line 910
    invoke-virtual {v0, v12}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 911
    .line 912
    .line 913
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 914
    .line 915
    const/4 v3, 0x1

    .line 916
    add-int/2addr v2, v3

    .line 917
    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 918
    .line 919
    invoke-virtual {v0, v11}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 920
    .line 921
    .line 922
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 923
    .line 924
    sub-int/2addr v2, v3

    .line 925
    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 926
    .line 927
    :cond_27
    new-instance v2, Ljava/lang/StringBuffer;

    .line 928
    .line 929
    const-string v3, "if "

    .line 930
    .line 931
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 932
    .line 933
    .line 934
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 935
    .line 936
    .line 937
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 938
    .line 939
    .line 940
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 941
    .line 942
    .line 943
    move-result-object v2

    .line 944
    invoke-virtual {v0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 945
    .line 946
    .line 947
    :goto_15
    add-int/lit8 v9, v9, 0x1

    .line 948
    .line 949
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 950
    .line 951
    const/4 v3, 0x1

    .line 952
    add-int/2addr v2, v3

    .line 953
    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 954
    .line 955
    invoke-virtual {v0, v14, v1}, Lantlr/PythonCodeGenerator;->genAlt(Lantlr/Alternative;Lantlr/AlternativeBlock;)V

    .line 956
    .line 957
    .line 958
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 959
    .line 960
    sub-int/2addr v2, v3

    .line 961
    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 962
    .line 963
    :goto_16
    add-int/lit8 v7, v7, 0x1

    .line 964
    .line 965
    move/from16 v5, p2

    .line 966
    .line 967
    move/from16 v3, v17

    .line 968
    .line 969
    move/from16 v6, v18

    .line 970
    .line 971
    move-object/from16 v2, v19

    .line 972
    .line 973
    move-object/from16 v8, v20

    .line 974
    .line 975
    const/4 v4, 0x1

    .line 976
    goto/16 :goto_b

    .line 977
    .line 978
    :cond_28
    move-object/from16 v19, v2

    .line 979
    .line 980
    move/from16 v17, v3

    .line 981
    .line 982
    move/from16 v18, v6

    .line 983
    .line 984
    move-object/from16 v20, v8

    .line 985
    .line 986
    const/4 v3, 0x1

    .line 987
    invoke-virtual {v1, v7}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 988
    .line 989
    .line 990
    move-result-object v2

    .line 991
    invoke-static {v2}, Lantlr/PythonCodeGenerator;->suitableForCaseExpression(Lantlr/Alternative;)Z

    .line 992
    .line 993
    .line 994
    move-result v2

    .line 995
    if-eqz v2, :cond_29

    .line 996
    .line 997
    add-int/lit8 v9, v9, 0x1

    .line 998
    .line 999
    :cond_29
    add-int/lit8 v7, v7, 0x1

    .line 1000
    .line 1001
    move/from16 v3, v17

    .line 1002
    .line 1003
    move/from16 v6, v18

    .line 1004
    .line 1005
    move-object/from16 v2, v19

    .line 1006
    .line 1007
    move-object/from16 v8, v20

    .line 1008
    .line 1009
    const/4 v4, 0x1

    .line 1010
    const/4 v5, 0x0

    .line 1011
    goto/16 :goto_2
.end method

.method public genHeader()V
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    const-string v1, "### $ANTLR "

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
    const-string v1, ".py\"$"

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

.method public genHeaderInit(Lantlr/Grammar;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-virtual {p1}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v0, p1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string p1, "."

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 17
    .line 18
    .line 19
    const-string p1, "__init__"

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Lantlr/DefineGrammarSymbols;->getHeaderAction(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {v0}, Lantlr/PythonCodeGenerator;->isEmpty(Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_0

    .line 39
    .line 40
    iget-object v0, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Lantlr/DefineGrammarSymbols;->getHeaderAction(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    :cond_0
    invoke-static {v0}, Lantlr/PythonCodeGenerator;->isEmpty(Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-nez p1, :cond_1

    .line 51
    .line 52
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 53
    .line 54
    const-string v1, "### __init__ header action >>> "

    .line 55
    .line 56
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    const/4 v1, 0x0

    .line 60
    invoke-virtual {p0, v0, v1}, Lantlr/PythonCodeGenerator;->printActionCode(Ljava/lang/String;I)V

    .line 61
    .line 62
    .line 63
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 64
    .line 65
    const-string p1, "### __init__ header action <<< "

    .line 66
    .line 67
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    :cond_1
    return-void
.end method

.method public genHeaderMain(Lantlr/Grammar;)V
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-virtual {p1}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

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
    const-string v1, "."

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 17
    .line 18
    .line 19
    const-string v1, "__main__"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v2, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    .line 29
    .line 30
    invoke-virtual {v2, v0}, Lantlr/DefineGrammarSymbols;->getHeaderAction(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {v0}, Lantlr/PythonCodeGenerator;->isEmpty(Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_0

    .line 39
    .line 40
    iget-object v0, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Lantlr/DefineGrammarSymbols;->getHeaderAction(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    :cond_0
    invoke-static {v0}, Lantlr/PythonCodeGenerator;->isEmpty(Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    const-string v2, "### __main__ header action <<< "

    .line 51
    .line 52
    const-string v3, "### __main__ header action >>> "

    .line 53
    .line 54
    const/4 v4, 0x0

    .line 55
    if-eqz v1, :cond_1

    .line 56
    .line 57
    instance-of p1, p1, Lantlr/LexerGrammar;

    .line 58
    .line 59
    if-eqz p1, :cond_2

    .line 60
    .line 61
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 62
    .line 63
    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 64
    .line 65
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->genLexerTest()V

    .line 69
    .line 70
    .line 71
    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 72
    .line 73
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_1
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 80
    .line 81
    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 82
    .line 83
    const-string v1, ""

    .line 84
    .line 85
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0, v0}, Lantlr/PythonCodeGenerator;->printMainFunc(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 95
    .line 96
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 100
    .line 101
    :cond_2
    :goto_0
    return-void
.end method

.method public genJavadocComment(Lantlr/Grammar;)V
    .locals 0

    .line 1
    iget-object p1, p1, Lantlr/Grammar;->comment:Ljava/lang/String;

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->_printJavadoc(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public genJavadocComment(Lantlr/RuleSymbol;)V
    .locals 0

    .line 3
    iget-object p1, p1, Lantlr/RuleSymbol;->comment:Ljava/lang/String;

    if-eqz p1, :cond_0

    .line 4
    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->_printJavadoc(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public genLexerTest()V
    .locals 4

    .line 1
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "if __name__ == \'__main__\' :"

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
    const-string v1, "import sys"

    .line 19
    .line 20
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v1, "import antlr"

    .line 24
    .line 25
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance v1, Ljava/lang/StringBuffer;

    .line 29
    .line 30
    const-string v2, "import "

    .line 31
    .line 32
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const-string v1, ""

    .line 46
    .line 47
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const-string v2, "### create lexer - shall read from stdin"

    .line 51
    .line 52
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const-string v2, "try:"

    .line 56
    .line 57
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 61
    .line 62
    add-int/lit8 v2, v2, 0x1

    .line 63
    .line 64
    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 65
    .line 66
    new-instance v2, Ljava/lang/StringBuffer;

    .line 67
    .line 68
    const-string v3, "for token in "

    .line 69
    .line 70
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 74
    .line 75
    .line 76
    const-string v0, ".Lexer():"

    .line 77
    .line 78
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 89
    .line 90
    add-int/lit8 v0, v0, 0x1

    .line 91
    .line 92
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 93
    .line 94
    const-string v0, "print token"

    .line 95
    .line 96
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 103
    .line 104
    add-int/lit8 v0, v0, -0x2

    .line 105
    .line 106
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 107
    .line 108
    const-string v0, "except antlr.TokenStreamException, e:"

    .line 109
    .line 110
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 114
    .line 115
    add-int/lit8 v0, v0, 0x1

    .line 116
    .line 117
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 118
    .line 119
    const-string v0, "print \"error: exception caught while lexing: \", e"

    .line 120
    .line 121
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 125
    .line 126
    add-int/lit8 v0, v0, -0x2

    .line 127
    .line 128
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 129
    .line 130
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
    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->genMatchUsingAtomText(Lantlr/GrammarAtom;)V

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->genMatchUsingAtomTokenType(Lantlr/GrammarAtom;)V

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
    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->genMatchUsingAtomText(Lantlr/GrammarAtom;)V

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
    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->genMatchUsingAtomText(Lantlr/GrammarAtom;)V

    goto :goto_0

    .line 12
    :cond_4
    instance-of v0, p1, Lantlr/WildcardElement;

    if-eqz v0, :cond_5

    .line 13
    check-cast p1, Lantlr/WildcardElement;

    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->gen(Lantlr/WildcardElement;)V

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
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const-string v1, "_t,"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v1, ""

    .line 11
    .line 12
    :goto_0
    instance-of v0, v0, Lantlr/LexerGrammar;

    .line 13
    .line 14
    const/4 v2, 0x3

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iget-boolean v0, p0, Lantlr/PythonCodeGenerator;->saveText:Z

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-ne v0, v2, :cond_2

    .line 26
    .line 27
    :cond_1
    const-string v0, "_saveIndex = self.text.length()"

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    :cond_2
    iget-boolean v0, p1, Lantlr/GrammarAtom;->not:Z

    .line 33
    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    const-string v0, "self.matchNot("

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_3
    const-string v0, "self.match("

    .line 40
    .line 41
    :goto_1
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p1, Lantlr/GrammarAtom;->atomText:Ljava/lang/String;

    .line 48
    .line 49
    const-string v1, "EOF"

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_4

    .line 56
    .line 57
    const-string v0, "EOF_TYPE"

    .line 58
    .line 59
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_4
    iget-object v0, p1, Lantlr/GrammarAtom;->atomText:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    :goto_2
    const-string v0, ")"

    .line 69
    .line 70
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->_println(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 74
    .line 75
    instance-of v0, v0, Lantlr/LexerGrammar;

    .line 76
    .line 77
    if-eqz v0, :cond_6

    .line 78
    .line 79
    iget-boolean v0, p0, Lantlr/PythonCodeGenerator;->saveText:Z

    .line 80
    .line 81
    if-eqz v0, :cond_5

    .line 82
    .line 83
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-ne p1, v2, :cond_6

    .line 88
    .line 89
    :cond_5
    const-string p1, "self.text.setLength(_saveIndex)"

    .line 90
    .line 91
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    :cond_6
    return-void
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
    const/4 v2, 0x1

    .line 22
    invoke-direct {p0, v0, v2}, Lantlr/PythonCodeGenerator;->getValueString(IZ)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    new-instance v1, Ljava/lang/StringBuffer;

    .line 34
    .line 35
    iget-boolean p1, p1, Lantlr/GrammarAtom;->not:Z

    .line 36
    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    const-string p1, "self.matchNot("

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const-string p1, "self.match("

    .line 43
    .line 44
    :goto_1
    invoke-direct {v1, p1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 48
    .line 49
    .line 50
    const-string p1, ")"

    .line 51
    .line 52
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public genNextToken()V
    .locals 14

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
    const-string v3, "raise antlr.TokenStreamException(str(cse))"

    .line 12
    .line 13
    const-string v4, "try:"

    .line 14
    .line 15
    const-string v5, ""

    .line 16
    .line 17
    const/4 v6, 0x1

    .line 18
    if-lt v1, v2, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v0, "def nextToken(self): "

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 29
    .line 30
    add-int/2addr v0, v6

    .line 31
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 32
    .line 33
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 37
    .line 38
    add-int/2addr v0, v6

    .line 39
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 40
    .line 41
    const-string v0, "self.uponEOF()"

    .line 42
    .line 43
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 47
    .line 48
    sub-int/2addr v0, v6

    .line 49
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 50
    .line 51
    const-string v0, "except antlr.CharStreamIOException, csioe:"

    .line 52
    .line 53
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 57
    .line 58
    add-int/2addr v0, v6

    .line 59
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 60
    .line 61
    const-string v0, "raise antlr.TokenStreamIOException(csioe.io)"

    .line 62
    .line 63
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 67
    .line 68
    sub-int/2addr v0, v6

    .line 69
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 70
    .line 71
    const-string v0, "except antlr.CharStreamException, cse:"

    .line 72
    .line 73
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 77
    .line 78
    add-int/2addr v0, v6

    .line 79
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 80
    .line 81
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 85
    .line 86
    sub-int/2addr v0, v6

    .line 87
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 88
    .line 89
    const-string v0, "return antlr.CommonToken(type=EOF_TYPE, text=\"\")"

    .line 90
    .line 91
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 95
    .line 96
    sub-int/2addr v0, v6

    .line 97
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 98
    .line 99
    return-void

    .line 100
    :cond_0
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 101
    .line 102
    iget-object v2, v2, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    .line 103
    .line 104
    invoke-virtual {v2, v1}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    check-cast v2, Lantlr/RuleSymbol;

    .line 109
    .line 110
    invoke-virtual {v2}, Lantlr/RuleSymbol;->isDefined()Z

    .line 111
    .line 112
    .line 113
    move-result v7

    .line 114
    if-eqz v7, :cond_f

    .line 115
    .line 116
    iget-object v2, v2, Lantlr/RuleSymbol;->access:Ljava/lang/String;

    .line 117
    .line 118
    const-string v7, "public"

    .line 119
    .line 120
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    if-eqz v2, :cond_f

    .line 125
    .line 126
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 127
    .line 128
    iget-object v2, v1, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    .line 129
    .line 130
    const-string v8, "nextToken"

    .line 131
    .line 132
    invoke-static {v1, v2, v8}, Lantlr/MakeGrammar;->createNextTokenRule(Lantlr/Grammar;Lantlr/collections/impl/Vector;Ljava/lang/String;)Lantlr/RuleBlock;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    new-instance v1, Lantlr/RuleSymbol;

    .line 137
    .line 138
    const-string v8, "mnextToken"

    .line 139
    .line 140
    invoke-direct {v1, v8}, Lantlr/RuleSymbol;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v1}, Lantlr/RuleSymbol;->setDefined()V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1, v2}, Lantlr/RuleSymbol;->setBlock(Lantlr/RuleBlock;)V

    .line 147
    .line 148
    .line 149
    const-string v8, "private"

    .line 150
    .line 151
    iput-object v8, v1, Lantlr/RuleSymbol;->access:Ljava/lang/String;

    .line 152
    .line 153
    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 154
    .line 155
    invoke-virtual {v8, v1}, Lantlr/Grammar;->define(Lantlr/RuleSymbol;)V

    .line 156
    .line 157
    .line 158
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 159
    .line 160
    iget-object v1, v1, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    .line 161
    .line 162
    invoke-interface {v1, v2}, Lantlr/LLkGrammarAnalyzer;->deterministic(Lantlr/AlternativeBlock;)Z

    .line 163
    .line 164
    .line 165
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 166
    .line 167
    move-object v8, v1

    .line 168
    check-cast v8, Lantlr/LexerGrammar;

    .line 169
    .line 170
    iget-boolean v8, v8, Lantlr/LexerGrammar;->filterMode:Z

    .line 171
    .line 172
    if-eqz v8, :cond_1

    .line 173
    .line 174
    check-cast v1, Lantlr/LexerGrammar;

    .line 175
    .line 176
    iget-object v1, v1, Lantlr/LexerGrammar;->filterRule:Ljava/lang/String;

    .line 177
    .line 178
    :goto_1
    move-object v8, v1

    .line 179
    goto :goto_2

    .line 180
    :cond_1
    const/4 v1, 0x0

    .line 181
    goto :goto_1

    .line 182
    :goto_2
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    const-string v1, "def nextToken(self):"

    .line 186
    .line 187
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 191
    .line 192
    add-int/2addr v1, v6

    .line 193
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 194
    .line 195
    const-string v1, "while True:"

    .line 196
    .line 197
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    iget v9, p0, Lantlr/CodeGenerator;->tabs:I

    .line 201
    .line 202
    add-int/2addr v9, v6

    .line 203
    iput v9, p0, Lantlr/CodeGenerator;->tabs:I

    .line 204
    .line 205
    const-string v9, "try: ### try again .."

    .line 206
    .line 207
    invoke-virtual {p0, v9}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    iget v9, p0, Lantlr/CodeGenerator;->tabs:I

    .line 211
    .line 212
    add-int/2addr v9, v6

    .line 213
    iput v9, p0, Lantlr/CodeGenerator;->tabs:I

    .line 214
    .line 215
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 219
    .line 220
    add-int/2addr v1, v6

    .line 221
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 222
    .line 223
    const-string v1, "_token = None"

    .line 224
    .line 225
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    const-string v1, "_ttype = INVALID_TYPE"

    .line 229
    .line 230
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 234
    .line 235
    check-cast v1, Lantlr/LexerGrammar;

    .line 236
    .line 237
    iget-boolean v1, v1, Lantlr/LexerGrammar;->filterMode:Z

    .line 238
    .line 239
    if-eqz v1, :cond_5

    .line 240
    .line 241
    const-string v1, "self.setCommitToPath(False)"

    .line 242
    .line 243
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    if-eqz v8, :cond_5

    .line 247
    .line 248
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 249
    .line 250
    invoke-static {v8}, Lantlr/CodeGenerator;->encodeLexerRuleName(Ljava/lang/String;)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v9

    .line 254
    invoke-virtual {v1, v9}, Lantlr/Grammar;->isDefined(Ljava/lang/String;)Z

    .line 255
    .line 256
    .line 257
    move-result v1

    .line 258
    const-string v9, " does not exist in this lexer"

    .line 259
    .line 260
    const-string v10, "Filter rule "

    .line 261
    .line 262
    if-nez v1, :cond_2

    .line 263
    .line 264
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 265
    .line 266
    iget-object v1, v1, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 267
    .line 268
    new-instance v7, Ljava/lang/StringBuffer;

    .line 269
    .line 270
    invoke-direct {v7, v10}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 274
    .line 275
    .line 276
    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 277
    .line 278
    .line 279
    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v7

    .line 283
    invoke-virtual {v1, v7}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    goto :goto_3

    .line 287
    :cond_2
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 288
    .line 289
    invoke-static {v8}, Lantlr/CodeGenerator;->encodeLexerRuleName(Ljava/lang/String;)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v11

    .line 293
    invoke-virtual {v1, v11}, Lantlr/Grammar;->getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;

    .line 294
    .line 295
    .line 296
    move-result-object v1

    .line 297
    check-cast v1, Lantlr/RuleSymbol;

    .line 298
    .line 299
    invoke-virtual {v1}, Lantlr/RuleSymbol;->isDefined()Z

    .line 300
    .line 301
    .line 302
    move-result v11

    .line 303
    if-nez v11, :cond_3

    .line 304
    .line 305
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 306
    .line 307
    iget-object v1, v1, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 308
    .line 309
    new-instance v7, Ljava/lang/StringBuffer;

    .line 310
    .line 311
    invoke-direct {v7, v10}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 315
    .line 316
    .line 317
    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 318
    .line 319
    .line 320
    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v7

    .line 324
    invoke-virtual {v1, v7}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    goto :goto_3

    .line 328
    :cond_3
    iget-object v1, v1, Lantlr/RuleSymbol;->access:Ljava/lang/String;

    .line 329
    .line 330
    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 331
    .line 332
    .line 333
    move-result v1

    .line 334
    if-eqz v1, :cond_4

    .line 335
    .line 336
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 337
    .line 338
    iget-object v1, v1, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 339
    .line 340
    new-instance v7, Ljava/lang/StringBuffer;

    .line 341
    .line 342
    invoke-direct {v7, v10}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 346
    .line 347
    .line 348
    const-string v9, " must be protected"

    .line 349
    .line 350
    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 351
    .line 352
    .line 353
    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v7

    .line 357
    invoke-virtual {v1, v7}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    :cond_4
    :goto_3
    const-string v1, "_m = self.mark()"

    .line 361
    .line 362
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    :cond_5
    const-string v7, "self.resetText()"

    .line 366
    .line 367
    invoke-virtual {p0, v7}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 368
    .line 369
    .line 370
    const-string v1, "try: ## for char stream error handling"

    .line 371
    .line 372
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 376
    .line 377
    add-int/2addr v1, v6

    .line 378
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 379
    .line 380
    const-string v1, "try: ##for lexical error handling"

    .line 381
    .line 382
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 383
    .line 384
    .line 385
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 386
    .line 387
    add-int/lit8 v9, v1, 0x1

    .line 388
    .line 389
    iput v9, p0, Lantlr/CodeGenerator;->tabs:I

    .line 390
    .line 391
    const/4 v1, 0x0

    .line 392
    :goto_4
    invoke-virtual {v2}, Lantlr/AlternativeBlock;->getAlternatives()Lantlr/collections/impl/Vector;

    .line 393
    .line 394
    .line 395
    move-result-object v10

    .line 396
    invoke-virtual {v10}, Lantlr/collections/impl/Vector;->size()I

    .line 397
    .line 398
    .line 399
    move-result v10

    .line 400
    if-lt v1, v10, :cond_d

    .line 401
    .line 402
    const-string v1, "line.separator"

    .line 403
    .line 404
    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 405
    .line 406
    .line 407
    invoke-virtual {p0, v2, v0}, Lantlr/PythonCodeGenerator;->genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/PythonBlockFinishingInfo;

    .line 408
    .line 409
    .line 410
    move-result-object v0

    .line 411
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 412
    .line 413
    check-cast v1, Lantlr/LexerGrammar;

    .line 414
    .line 415
    iget-boolean v1, v1, Lantlr/LexerGrammar;->filterMode:Z

    .line 416
    .line 417
    if-eqz v1, :cond_7

    .line 418
    .line 419
    if-nez v8, :cond_6

    .line 420
    .line 421
    new-instance v1, Ljava/lang/StringBuffer;

    .line 422
    .line 423
    invoke-direct {v1, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 424
    .line 425
    .line 426
    const-string v5, "self.filterdefault(self.LA(1))"

    .line 427
    .line 428
    invoke-virtual {v1, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 429
    .line 430
    .line 431
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v1

    .line 435
    goto :goto_5

    .line 436
    :cond_6
    new-instance v1, Ljava/lang/StringBuffer;

    .line 437
    .line 438
    invoke-direct {v1, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    const-string v5, "self.filterdefault(self.LA(1), self.m"

    .line 442
    .line 443
    invoke-virtual {v1, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 444
    .line 445
    .line 446
    invoke-virtual {v1, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 447
    .line 448
    .line 449
    const-string v5, ", False)"

    .line 450
    .line 451
    invoke-virtual {v1, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 452
    .line 453
    .line 454
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 455
    .line 456
    .line 457
    move-result-object v1

    .line 458
    goto :goto_5

    .line 459
    :cond_7
    const-string v1, "self.default(self.LA(1))"

    .line 460
    .line 461
    :goto_5
    invoke-direct {p0, v0, v1}, Lantlr/PythonCodeGenerator;->genBlockFinish1(Lantlr/PythonBlockFinishingInfo;Ljava/lang/String;)V

    .line 462
    .line 463
    .line 464
    iput v9, p0, Lantlr/CodeGenerator;->tabs:I

    .line 465
    .line 466
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 467
    .line 468
    check-cast v0, Lantlr/LexerGrammar;

    .line 469
    .line 470
    iget-boolean v0, v0, Lantlr/LexerGrammar;->filterMode:Z

    .line 471
    .line 472
    if-eqz v0, :cond_8

    .line 473
    .line 474
    if-eqz v8, :cond_8

    .line 475
    .line 476
    const-string v0, "self.commit()"

    .line 477
    .line 478
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 479
    .line 480
    .line 481
    :cond_8
    const-string v0, "if not self._returnToken:"

    .line 482
    .line 483
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 484
    .line 485
    .line 486
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 487
    .line 488
    add-int/2addr v0, v6

    .line 489
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 490
    .line 491
    const-string v0, "raise antlr.TryAgain ### found SKIP token"

    .line 492
    .line 493
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 494
    .line 495
    .line 496
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 497
    .line 498
    sub-int/2addr v0, v6

    .line 499
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 500
    .line 501
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 502
    .line 503
    check-cast v0, Lantlr/LexerGrammar;

    .line 504
    .line 505
    invoke-virtual {v0}, Lantlr/LexerGrammar;->getTestLiterals()Z

    .line 506
    .line 507
    .line 508
    move-result v0

    .line 509
    if-eqz v0, :cond_9

    .line 510
    .line 511
    const-string v0, "### option { testLiterals=true } "

    .line 512
    .line 513
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 514
    .line 515
    .line 516
    const-string v0, "self.testForLiteral(self._returnToken)"

    .line 517
    .line 518
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 519
    .line 520
    .line 521
    :cond_9
    const-string v0, "### return token to caller"

    .line 522
    .line 523
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 524
    .line 525
    .line 526
    const-string v0, "return self._returnToken"

    .line 527
    .line 528
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 529
    .line 530
    .line 531
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 532
    .line 533
    sub-int/2addr v0, v6

    .line 534
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 535
    .line 536
    const-string v0, "### handle lexical errors ...."

    .line 537
    .line 538
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 539
    .line 540
    .line 541
    const-string v0, "except antlr.RecognitionException, e:"

    .line 542
    .line 543
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 544
    .line 545
    .line 546
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 547
    .line 548
    add-int/2addr v0, v6

    .line 549
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 550
    .line 551
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 552
    .line 553
    check-cast v0, Lantlr/LexerGrammar;

    .line 554
    .line 555
    iget-boolean v0, v0, Lantlr/LexerGrammar;->filterMode:Z

    .line 556
    .line 557
    const-string v1, "self.consume()"

    .line 558
    .line 559
    if-eqz v0, :cond_b

    .line 560
    .line 561
    const-string v0, "raise antlr.TryAgain()"

    .line 562
    .line 563
    if-nez v8, :cond_a

    .line 564
    .line 565
    const-string v4, "if not self.getCommitToPath():"

    .line 566
    .line 567
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 568
    .line 569
    .line 570
    iget v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 571
    .line 572
    add-int/2addr v4, v6

    .line 573
    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 574
    .line 575
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 576
    .line 577
    .line 578
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 579
    .line 580
    .line 581
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 582
    .line 583
    sub-int/2addr v0, v6

    .line 584
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 585
    .line 586
    goto :goto_6

    .line 587
    :cond_a
    const-string v5, "if not self.getCommitToPath(): "

    .line 588
    .line 589
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 590
    .line 591
    .line 592
    iget v5, p0, Lantlr/CodeGenerator;->tabs:I

    .line 593
    .line 594
    add-int/2addr v5, v6

    .line 595
    iput v5, p0, Lantlr/CodeGenerator;->tabs:I

    .line 596
    .line 597
    const-string v5, "self.rewind(_m)"

    .line 598
    .line 599
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 600
    .line 601
    .line 602
    invoke-virtual {p0, v7}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 603
    .line 604
    .line 605
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 606
    .line 607
    .line 608
    iget v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 609
    .line 610
    add-int/2addr v4, v6

    .line 611
    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 612
    .line 613
    new-instance v4, Ljava/lang/StringBuffer;

    .line 614
    .line 615
    const-string v5, "self.m"

    .line 616
    .line 617
    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 618
    .line 619
    .line 620
    invoke-virtual {v4, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 621
    .line 622
    .line 623
    const-string v5, "(False)"

    .line 624
    .line 625
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 626
    .line 627
    .line 628
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 629
    .line 630
    .line 631
    move-result-object v4

    .line 632
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 633
    .line 634
    .line 635
    iget v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 636
    .line 637
    sub-int/2addr v4, v6

    .line 638
    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 639
    .line 640
    const-string v4, "except antlr.RecognitionException, ee:"

    .line 641
    .line 642
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 643
    .line 644
    .line 645
    iget v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 646
    .line 647
    add-int/2addr v4, v6

    .line 648
    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 649
    .line 650
    const-string v4, "### horrendous failure: error in filter rule"

    .line 651
    .line 652
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 653
    .line 654
    .line 655
    const-string v4, "self.reportError(ee)"

    .line 656
    .line 657
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 658
    .line 659
    .line 660
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 661
    .line 662
    .line 663
    iget v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 664
    .line 665
    sub-int/2addr v4, v6

    .line 666
    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 667
    .line 668
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 669
    .line 670
    .line 671
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 672
    .line 673
    sub-int/2addr v0, v6

    .line 674
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 675
    .line 676
    :cond_b
    :goto_6
    invoke-virtual {v2}, Lantlr/RuleBlock;->getDefaultErrorHandler()Z

    .line 677
    .line 678
    .line 679
    move-result v0

    .line 680
    if-eqz v0, :cond_c

    .line 681
    .line 682
    const-string v0, "self.reportError(e)"

    .line 683
    .line 684
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 685
    .line 686
    .line 687
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 688
    .line 689
    .line 690
    goto :goto_7

    .line 691
    :cond_c
    const-string v0, "raise antlr.TokenStreamRecognitionException(e)"

    .line 692
    .line 693
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 694
    .line 695
    .line 696
    :goto_7
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 697
    .line 698
    add-int/lit8 v0, v0, -0x2

    .line 699
    .line 700
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 701
    .line 702
    const-string v0, "### handle char stream errors ..."

    .line 703
    .line 704
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 705
    .line 706
    .line 707
    const-string v0, "except antlr.CharStreamException,cse:"

    .line 708
    .line 709
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 710
    .line 711
    .line 712
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 713
    .line 714
    add-int/2addr v0, v6

    .line 715
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 716
    .line 717
    const-string v0, "if isinstance(cse, antlr.CharStreamIOException):"

    .line 718
    .line 719
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 720
    .line 721
    .line 722
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 723
    .line 724
    add-int/2addr v0, v6

    .line 725
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 726
    .line 727
    const-string v0, "raise antlr.TokenStreamIOException(cse.io)"

    .line 728
    .line 729
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 730
    .line 731
    .line 732
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 733
    .line 734
    sub-int/2addr v0, v6

    .line 735
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 736
    .line 737
    const-string v0, "else:"

    .line 738
    .line 739
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 740
    .line 741
    .line 742
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 743
    .line 744
    add-int/2addr v0, v6

    .line 745
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 746
    .line 747
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 748
    .line 749
    .line 750
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 751
    .line 752
    add-int/lit8 v0, v0, -0x4

    .line 753
    .line 754
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 755
    .line 756
    const-string v0, "except antlr.TryAgain:"

    .line 757
    .line 758
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 759
    .line 760
    .line 761
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 762
    .line 763
    add-int/2addr v0, v6

    .line 764
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 765
    .line 766
    const-string v0, "pass"

    .line 767
    .line 768
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 769
    .line 770
    .line 771
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 772
    .line 773
    add-int/lit8 v0, v0, -0x2

    .line 774
    .line 775
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 776
    .line 777
    return-void

    .line 778
    :cond_d
    invoke-virtual {v2, v1}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 779
    .line 780
    .line 781
    move-result-object v10

    .line 782
    iget-object v11, v10, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    .line 783
    .line 784
    aget-object v11, v11, v6

    .line 785
    .line 786
    invoke-virtual {v11}, Lantlr/Lookahead;->containsEpsilon()Z

    .line 787
    .line 788
    .line 789
    move-result v11

    .line 790
    if-eqz v11, :cond_e

    .line 791
    .line 792
    iget-object v10, v10, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 793
    .line 794
    check-cast v10, Lantlr/RuleRefElement;

    .line 795
    .line 796
    iget-object v10, v10, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 797
    .line 798
    invoke-static {v10}, Lantlr/CodeGenerator;->decodeLexerRuleName(Ljava/lang/String;)Ljava/lang/String;

    .line 799
    .line 800
    .line 801
    move-result-object v10

    .line 802
    iget-object v11, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 803
    .line 804
    new-instance v12, Ljava/lang/StringBuffer;

    .line 805
    .line 806
    const-string v13, "public lexical rule "

    .line 807
    .line 808
    invoke-direct {v12, v13}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 809
    .line 810
    .line 811
    invoke-virtual {v12, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 812
    .line 813
    .line 814
    const-string v10, " is optional (can match \"nothing\")"

    .line 815
    .line 816
    invoke-virtual {v12, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 817
    .line 818
    .line 819
    invoke-virtual {v12}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 820
    .line 821
    .line 822
    move-result-object v10

    .line 823
    invoke-virtual {v11, v10}, Lantlr/Tool;->warning(Ljava/lang/String;)V

    .line 824
    .line 825
    .line 826
    :cond_e
    add-int/lit8 v1, v1, 0x1

    .line 827
    .line 828
    goto/16 :goto_4

    .line 829
    .line 830
    :cond_f
    add-int/lit8 v1, v1, 0x1

    .line 831
    .line 832
    goto/16 :goto_0
.end method

.method public genRule(Lantlr/RuleSymbol;ZI)V
    .locals 16

    move-object/from16 v0, p0

    move/from16 v1, p3

    const/4 v2, 0x1

    .line 1
    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 2
    invoke-virtual/range {p1 .. p1}, Lantlr/RuleSymbol;->isDefined()Z

    move-result v3

    if-nez v3, :cond_0

    .line 3
    iget-object v1, v0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    new-instance v2, Ljava/lang/StringBuffer;

    const-string v3, "undefined rule: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lantlr/Tool;->error(Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    invoke-virtual/range {p1 .. p1}, Lantlr/RuleSymbol;->getBlock()Lantlr/RuleBlock;

    move-result-object v3

    .line 5
    iput-object v3, v0, Lantlr/PythonCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 6
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v4

    iput-object v4, v0, Lantlr/PythonCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 7
    iget-object v4, v0, Lantlr/PythonCodeGenerator;->declaredASTVariables:Ljava/util/Hashtable;

    invoke-virtual {v4}, Ljava/util/Hashtable;->clear()V

    .line 8
    iget-boolean v4, v0, Lantlr/PythonCodeGenerator;->genAST:Z

    const/4 v5, 0x0

    if-eqz v4, :cond_1

    .line 9
    invoke-virtual {v3}, Lantlr/AlternativeBlock;->getAutoGen()Z

    move-result v6

    if-eqz v6, :cond_1

    const/4 v6, 0x1

    goto :goto_0

    :cond_1
    const/4 v6, 0x0

    :goto_0
    iput-boolean v6, v0, Lantlr/PythonCodeGenerator;->genAST:Z

    .line 10
    invoke-virtual {v3}, Lantlr/AlternativeBlock;->getAutoGen()Z

    move-result v6

    iput-boolean v6, v0, Lantlr/PythonCodeGenerator;->saveText:Z

    .line 11
    invoke-virtual/range {p0 .. p1}, Lantlr/PythonCodeGenerator;->genJavadocComment(Lantlr/RuleSymbol;)V

    .line 12
    new-instance v6, Ljava/lang/StringBuffer;

    const-string v7, "def "

    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v7, "("

    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 13
    iget-object v6, v0, Lantlr/PythonCodeGenerator;->commonExtraParams:Ljava/lang/String;

    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 14
    iget-object v6, v0, Lantlr/PythonCodeGenerator;->commonExtraParams:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-eqz v6, :cond_2

    iget-object v6, v3, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    if-eqz v6, :cond_2

    .line 15
    const-string v6, ","

    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 16
    :cond_2
    iget-object v6, v3, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    const-string v7, "):"

    const-string v8, ""

    if-eqz v6, :cond_3

    .line 17
    invoke-virtual {v0, v8}, Lantlr/CodeGenerator;->_println(Ljava/lang/String;)V

    .line 18
    iget v6, v0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v6, v2

    iput v6, v0, Lantlr/CodeGenerator;->tabs:I

    .line 19
    iget-object v6, v3, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 20
    iget v6, v0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v6, v2

    iput v6, v0, Lantlr/CodeGenerator;->tabs:I

    .line 21
    invoke-virtual {v0, v7}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    goto :goto_1

    .line 22
    :cond_3
    invoke-virtual {v0, v7}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 23
    :goto_1
    invoke-virtual {v0, v8}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 24
    iget v6, v0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v6, v2

    iput v6, v0, Lantlr/CodeGenerator;->tabs:I

    .line 25
    iget-object v6, v3, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    if-eqz v6, :cond_5

    const/16 v7, 0x3d

    .line 26
    invoke-virtual {v6, v7}, Ljava/lang/String;->indexOf(I)I

    move-result v6

    if-ltz v6, :cond_4

    .line 27
    iget-object v6, v3, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_2

    .line 28
    :cond_4
    new-instance v6, Ljava/lang/StringBuffer;

    iget-object v7, v3, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    invoke-virtual {v3}, Lantlr/GrammarElement;->getLine()I

    move-result v9

    invoke-virtual {v3}, Lantlr/GrammarElement;->getColumn()I

    move-result v10

    invoke-virtual {v0, v7, v9, v10}, Lantlr/PythonCodeGenerator;->extractIdOfAction(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v7, " = None"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 29
    :cond_5
    :goto_2
    iget-object v6, v0, Lantlr/PythonCodeGenerator;->commonLocalVars:Ljava/lang/String;

    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 30
    iget-object v6, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v7, v6, Lantlr/Grammar;->traceRules:Z

    const-string v9, "\")"

    if-eqz v7, :cond_7

    .line 31
    instance-of v6, v6, Lantlr/TreeWalkerGrammar;

    const-string v7, "self.traceIn(\""

    if-eqz v6, :cond_6

    .line 32
    new-instance v6, Ljava/lang/StringBuffer;

    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v7, "\",_t)"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_3

    .line 33
    :cond_6
    new-instance v6, Ljava/lang/StringBuffer;

    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 34
    :cond_7
    :goto_3
    iget-object v6, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v6, v6, Lantlr/LexerGrammar;

    if-eqz v6, :cond_9

    .line 35
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v6

    const-string v7, "mEOF"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_8

    .line 36
    const-string v6, "_ttype = EOF_TYPE"

    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_4

    .line 37
    :cond_8
    new-instance v6, Ljava/lang/StringBuffer;

    const-string v7, "_ttype = "

    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 38
    :goto_4
    const-string v6, "_saveIndex = 0"

    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 39
    :cond_9
    iget-object v6, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v7, v6, Lantlr/Grammar;->debuggingOutput:Z

    const-string v10, ", _ttype)"

    const-string v11, ", 0)"

    if-eqz v7, :cond_b

    .line 40
    instance-of v7, v6, Lantlr/ParserGrammar;

    const-string v12, "self.fireEnterRule("

    if-eqz v7, :cond_a

    .line 41
    new-instance v6, Ljava/lang/StringBuffer;

    invoke-direct {v6, v12}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v6, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_5

    .line 42
    :cond_a
    instance-of v6, v6, Lantlr/LexerGrammar;

    if-eqz v6, :cond_b

    .line 43
    new-instance v6, Ljava/lang/StringBuffer;

    invoke-direct {v6, v12}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v6, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 44
    :cond_b
    :goto_5
    iget-object v6, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v7, v6, Lantlr/Grammar;->debuggingOutput:Z

    if-nez v7, :cond_c

    iget-boolean v6, v6, Lantlr/Grammar;->traceRules:Z

    if-eqz v6, :cond_d

    .line 45
    :cond_c
    const-string v6, "try: ### debugging"

    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 46
    iget v6, v0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v6, v2

    iput v6, v0, Lantlr/CodeGenerator;->tabs:I

    .line 47
    :cond_d
    iget-object v6, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v6, v6, Lantlr/TreeWalkerGrammar;

    if-eqz v6, :cond_e

    .line 48
    new-instance v6, Ljava/lang/StringBuffer;

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v7, "_AST_in = None"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 49
    const-string v6, "if _t != antlr.ASTNULL:"

    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 50
    iget v6, v0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v6, v2

    iput v6, v0, Lantlr/CodeGenerator;->tabs:I

    .line 51
    new-instance v6, Ljava/lang/StringBuffer;

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v7, "_AST_in = _t"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 52
    iget v6, v0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v6, v2

    iput v6, v0, Lantlr/CodeGenerator;->tabs:I

    .line 53
    :cond_e
    iget-object v6, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v6, v6, Lantlr/Grammar;->buildAST:Z

    if-eqz v6, :cond_f

    .line 54
    const-string v6, "self.returnAST = None"

    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 55
    const-string v6, "currentAST = antlr.ASTPair()"

    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 56
    new-instance v6, Ljava/lang/StringBuffer;

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v7, "_AST = None"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 57
    :cond_f
    invoke-virtual {v0, v3}, Lantlr/PythonCodeGenerator;->genBlockPreamble(Lantlr/AlternativeBlock;)V

    .line 58
    invoke-virtual {v0, v3}, Lantlr/PythonCodeGenerator;->genBlockInitAction(Lantlr/AlternativeBlock;)V

    .line 59
    invoke-virtual {v3, v8}, Lantlr/RuleBlock;->findExceptionSpec(Ljava/lang/String;)Lantlr/ExceptionSpec;

    move-result-object v6

    if-nez v6, :cond_10

    .line 60
    invoke-virtual {v3}, Lantlr/RuleBlock;->getDefaultErrorHandler()Z

    move-result v7

    if-eqz v7, :cond_11

    .line 61
    :cond_10
    const-string v7, "try:      ## for error handling"

    invoke-virtual {v0, v7}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 62
    iget v7, v0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v7, v2

    iput v7, v0, Lantlr/CodeGenerator;->tabs:I

    .line 63
    :cond_11
    iget v7, v0, Lantlr/CodeGenerator;->tabs:I

    .line 64
    iget-object v12, v3, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    invoke-virtual {v12}, Lantlr/collections/impl/Vector;->size()I

    move-result v12

    if-ne v12, v2, :cond_14

    .line 65
    invoke-virtual {v3, v5}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    move-result-object v5

    .line 66
    iget-object v12, v5, Lantlr/Alternative;->semPred:Ljava/lang/String;

    if-eqz v12, :cond_12

    .line 67
    iget-object v13, v0, Lantlr/PythonCodeGenerator;->currentRule:Lantlr/RuleBlock;

    iget v13, v13, Lantlr/GrammarElement;->line:I

    invoke-virtual {v0, v12, v13}, Lantlr/PythonCodeGenerator;->genSemPred(Ljava/lang/String;I)V

    .line 68
    :cond_12
    iget-object v12, v5, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    if-eqz v12, :cond_13

    .line 69
    iget-object v12, v0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 70
    iget-object v13, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v13}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v13

    .line 71
    iget-object v14, v5, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    invoke-virtual {v14}, Lantlr/GrammarElement;->getLine()I

    move-result v14

    .line 72
    iget-object v15, v5, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    invoke-virtual {v15}, Lantlr/GrammarElement;->getColumn()I

    move-result v15

    .line 73
    const-string v2, "Syntactic predicate ignored for single alternative"

    invoke-virtual {v12, v2, v13, v14, v15}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 74
    :cond_13
    invoke-virtual {v0, v5, v3}, Lantlr/PythonCodeGenerator;->genAlt(Lantlr/Alternative;Lantlr/AlternativeBlock;)V

    goto :goto_6

    .line 75
    :cond_14
    iget-object v2, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    invoke-interface {v2, v3}, Lantlr/LLkGrammarAnalyzer;->deterministic(Lantlr/AlternativeBlock;)Z

    .line 76
    invoke-virtual {v0, v3, v5}, Lantlr/PythonCodeGenerator;->genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/PythonBlockFinishingInfo;

    move-result-object v2

    .line 77
    iget-object v5, v0, Lantlr/PythonCodeGenerator;->throwNoViable:Ljava/lang/String;

    invoke-direct {v0, v2, v5}, Lantlr/PythonCodeGenerator;->genBlockFinish(Lantlr/PythonBlockFinishingInfo;Ljava/lang/String;)V

    .line 78
    :goto_6
    iput v7, v0, Lantlr/CodeGenerator;->tabs:I

    if-nez v6, :cond_15

    .line 79
    invoke-virtual {v3}, Lantlr/RuleBlock;->getDefaultErrorHandler()Z

    move-result v2

    if-eqz v2, :cond_16

    .line 80
    :cond_15
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    const/4 v5, 0x1

    sub-int/2addr v2, v5

    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 81
    invoke-virtual {v0, v8}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    :cond_16
    if-eqz v6, :cond_17

    .line 82
    invoke-direct {v0, v6}, Lantlr/PythonCodeGenerator;->genErrorHandler(Lantlr/ExceptionSpec;)V

    goto/16 :goto_8

    .line 83
    :cond_17
    invoke-virtual {v3}, Lantlr/RuleBlock;->getDefaultErrorHandler()Z

    move-result v2

    if-eqz v2, :cond_1b

    .line 84
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v5, "except "

    invoke-direct {v2, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v5, v0, Lantlr/PythonCodeGenerator;->exceptionThrown:Ljava/lang/String;

    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, ", ex:"

    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 85
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    const/4 v5, 0x1

    add-int/2addr v2, v5

    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 86
    iget-object v2, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v2, v2, Lantlr/Grammar;->hasSyntacticPredicate:Z

    if-eqz v2, :cond_18

    .line 87
    const-string v2, "if not self.inputState.guessing:"

    invoke-virtual {v0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 88
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v2, v5

    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 89
    :cond_18
    const-string v2, "self.reportError(ex)"

    invoke-virtual {v0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 90
    iget-object v2, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v6, v2, Lantlr/TreeWalkerGrammar;

    if-nez v6, :cond_19

    .line 91
    iget-object v2, v2, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    iget-object v6, v3, Lantlr/RuleBlock;->endNode:Lantlr/RuleEndElement;

    invoke-interface {v2, v5, v6}, Lantlr/LLkGrammarAnalyzer;->FOLLOW(ILantlr/RuleEndElement;)Lantlr/Lookahead;

    move-result-object v2

    .line 92
    iget-object v2, v2, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    invoke-virtual {v0, v2}, Lantlr/CodeGenerator;->markBitsetForGen(Lantlr/collections/impl/BitSet;)I

    move-result v2

    invoke-virtual {v0, v2}, Lantlr/CodeGenerator;->getBitsetName(I)Ljava/lang/String;

    move-result-object v2

    .line 93
    const-string v5, "self.consume()"

    invoke-virtual {v0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 94
    new-instance v5, Ljava/lang/StringBuffer;

    const-string v6, "self.consumeUntil("

    invoke-direct {v5, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v5, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    const/4 v5, 0x1

    goto :goto_7

    .line 95
    :cond_19
    const-string v2, "if _t:"

    invoke-virtual {v0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 96
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    const/4 v5, 0x1

    add-int/2addr v2, v5

    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 97
    const-string v2, "_t = _t.getNextSibling()"

    invoke-virtual {v0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 98
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v2, v5

    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 99
    :goto_7
    iget-object v2, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v2, v2, Lantlr/Grammar;->hasSyntacticPredicate:Z

    if-eqz v2, :cond_1a

    .line 100
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v2, v5

    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 101
    const-string v2, "else:"

    invoke-virtual {v0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 102
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v2, v5

    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 103
    const-string v2, "raise ex"

    invoke-virtual {v0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 104
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v2, v5

    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 105
    :cond_1a
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v2, v5

    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 106
    invoke-virtual {v0, v8}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 107
    :cond_1b
    :goto_8
    iget-object v2, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v2, v2, Lantlr/Grammar;->buildAST:Z

    if-eqz v2, :cond_1c

    .line 108
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v5, "self.returnAST = "

    invoke-direct {v2, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, "_AST"

    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 109
    :cond_1c
    iget-object v2, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v2, v2, Lantlr/TreeWalkerGrammar;

    if-eqz v2, :cond_1d

    .line 110
    const-string v2, "self._retTree = _t"

    invoke-virtual {v0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 111
    :cond_1d
    invoke-virtual {v3}, Lantlr/RuleBlock;->getTestLiterals()Z

    move-result v2

    if-eqz v2, :cond_1f

    move-object/from16 v2, p1

    .line 112
    iget-object v5, v2, Lantlr/RuleSymbol;->access:Ljava/lang/String;

    const-string v6, "protected"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1e

    .line 113
    invoke-direct/range {p0 .. p0}, Lantlr/PythonCodeGenerator;->genLiteralsTestForPartialToken()V

    goto :goto_9

    .line 114
    :cond_1e
    invoke-direct/range {p0 .. p0}, Lantlr/PythonCodeGenerator;->genLiteralsTest()V

    goto :goto_9

    :cond_1f
    move-object/from16 v2, p1

    .line 115
    :goto_9
    iget-object v5, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v5, v5, Lantlr/LexerGrammar;

    if-eqz v5, :cond_20

    .line 116
    const-string v5, "self.set_return_token(_createToken, _token, _ttype, _begin)"

    invoke-virtual {v0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 117
    :cond_20
    iget-object v5, v3, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    if-eqz v5, :cond_21

    .line 118
    new-instance v5, Ljava/lang/StringBuffer;

    const-string v6, "return "

    invoke-direct {v5, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 119
    iget-object v6, v3, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    .line 120
    invoke-virtual {v3}, Lantlr/GrammarElement;->getLine()I

    move-result v7

    .line 121
    invoke-virtual {v3}, Lantlr/GrammarElement;->getColumn()I

    move-result v3

    .line 122
    invoke-virtual {v0, v6, v7, v3}, Lantlr/PythonCodeGenerator;->extractIdOfAction(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v5, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    .line 123
    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 124
    :cond_21
    iget-object v3, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v5, v3, Lantlr/Grammar;->debuggingOutput:Z

    if-nez v5, :cond_23

    iget-boolean v3, v3, Lantlr/Grammar;->traceRules:Z

    if-eqz v3, :cond_22

    goto :goto_a

    :cond_22
    const/4 v2, 0x1

    goto/16 :goto_d

    .line 125
    :cond_23
    :goto_a
    iget v3, v0, Lantlr/CodeGenerator;->tabs:I

    const/4 v5, 0x1

    sub-int/2addr v3, v5

    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 126
    const-string v3, "finally:  ### debugging"

    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 127
    iget v3, v0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v3, v5

    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 128
    iget-object v3, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v5, v3, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v5, :cond_25

    .line 129
    instance-of v5, v3, Lantlr/ParserGrammar;

    const-string v6, "self.fireExitRule("

    if-eqz v5, :cond_24

    .line 130
    new-instance v3, Ljava/lang/StringBuffer;

    invoke-direct {v3, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_b

    .line 131
    :cond_24
    instance-of v3, v3, Lantlr/LexerGrammar;

    if-eqz v3, :cond_25

    .line 132
    new-instance v3, Ljava/lang/StringBuffer;

    invoke-direct {v3, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 133
    :cond_25
    :goto_b
    iget-object v1, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v3, v1, Lantlr/Grammar;->traceRules:Z

    if-eqz v3, :cond_27

    .line 134
    instance-of v1, v1, Lantlr/TreeWalkerGrammar;

    const-string v3, "self.traceOut(\""

    if-eqz v1, :cond_26

    .line 135
    new-instance v1, Ljava/lang/StringBuffer;

    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "\", _t)"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_c

    .line 136
    :cond_26
    new-instance v1, Ljava/lang/StringBuffer;

    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 137
    :cond_27
    :goto_c
    iget v1, v0, Lantlr/CodeGenerator;->tabs:I

    const/4 v2, 0x1

    sub-int/2addr v1, v2

    iput v1, v0, Lantlr/CodeGenerator;->tabs:I

    .line 138
    :goto_d
    iget v1, v0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v1, v2

    iput v1, v0, Lantlr/CodeGenerator;->tabs:I

    .line 139
    invoke-virtual {v0, v8}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 140
    iput-boolean v4, v0, Lantlr/PythonCodeGenerator;->genAST:Z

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
    iget-object v1, p0, Lantlr/PythonCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2, v1, v0}, Lantlr/PythonCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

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
    invoke-virtual {p0, p2}, Lantlr/PythonCodeGenerator;->addSemPred(Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 44
    .line 45
    .line 46
    const-string v1, ", "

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
    const-string v1, "if not "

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
    const-string p1, ":"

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
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 86
    .line 87
    add-int/lit8 p1, p1, 0x1

    .line 88
    .line 89
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 90
    .line 91
    new-instance p1, Ljava/lang/StringBuffer;

    .line 92
    .line 93
    const-string v0, "raise antlr.SemanticException(\""

    .line 94
    .line 95
    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 99
    .line 100
    .line 101
    const-string p2, "\")"

    .line 102
    .line 103
    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 114
    .line 115
    add-int/lit8 p1, p1, -0x1

    .line 116
    .line 117
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 118
    .line 119
    return-void
.end method

.method public genSemPredMap()V
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/PythonCodeGenerator;->semPreds:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "_semPredNames = ["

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
    const-string v0, "]"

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
    .locals 5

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
    const-string v2, "synPredMatched"

    .line 32
    .line 33
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget v3, p1, Lantlr/AlternativeBlock;->ID:I

    .line 37
    .line 38
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 39
    .line 40
    .line 41
    const-string v3, " = False"

    .line 42
    .line 43
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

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
    new-instance v0, Ljava/lang/StringBuffer;

    .line 54
    .line 55
    const-string v4, "if "

    .line 56
    .line 57
    invoke-direct {v0, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 61
    .line 62
    .line 63
    const-string p2, ":"

    .line 64
    .line 65
    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 76
    .line 77
    add-int/lit8 v0, v0, 0x1

    .line 78
    .line 79
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 80
    .line 81
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 82
    .line 83
    instance-of v0, v0, Lantlr/TreeWalkerGrammar;

    .line 84
    .line 85
    if-eqz v0, :cond_1

    .line 86
    .line 87
    new-instance v0, Ljava/lang/StringBuffer;

    .line 88
    .line 89
    const-string v4, "_t"

    .line 90
    .line 91
    invoke-direct {v0, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iget v4, p1, Lantlr/AlternativeBlock;->ID:I

    .line 95
    .line 96
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 97
    .line 98
    .line 99
    const-string v4, " = _t"

    .line 100
    .line 101
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 113
    .line 114
    const-string v4, "_m"

    .line 115
    .line 116
    invoke-direct {v0, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    iget v4, p1, Lantlr/AlternativeBlock;->ID:I

    .line 120
    .line 121
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 122
    .line 123
    .line 124
    const-string v4, " = self.mark()"

    .line 125
    .line 126
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    :goto_0
    new-instance v0, Ljava/lang/StringBuffer;

    .line 137
    .line 138
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    iget v4, p1, Lantlr/AlternativeBlock;->ID:I

    .line 142
    .line 143
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 144
    .line 145
    .line 146
    const-string v4, " = True"

    .line 147
    .line 148
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    const-string v0, "self.inputState.guessing += 1"

    .line 159
    .line 160
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 164
    .line 165
    iget-boolean v4, v0, Lantlr/Grammar;->debuggingOutput:Z

    .line 166
    .line 167
    if-eqz v4, :cond_3

    .line 168
    .line 169
    instance-of v4, v0, Lantlr/ParserGrammar;

    .line 170
    .line 171
    if-nez v4, :cond_2

    .line 172
    .line 173
    instance-of v0, v0, Lantlr/LexerGrammar;

    .line 174
    .line 175
    if-eqz v0, :cond_3

    .line 176
    .line 177
    :cond_2
    const-string v0, "self.fireSyntacticPredicateStarted()"

    .line 178
    .line 179
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    :cond_3
    iget v0, p0, Lantlr/PythonCodeGenerator;->syntacticPredLevel:I

    .line 183
    .line 184
    add-int/lit8 v0, v0, 0x1

    .line 185
    .line 186
    iput v0, p0, Lantlr/PythonCodeGenerator;->syntacticPredLevel:I

    .line 187
    .line 188
    const-string v0, "try:"

    .line 189
    .line 190
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 194
    .line 195
    add-int/lit8 v0, v0, 0x1

    .line 196
    .line 197
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 198
    .line 199
    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->gen(Lantlr/AlternativeBlock;)V

    .line 200
    .line 201
    .line 202
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 203
    .line 204
    add-int/lit8 v0, v0, -0x1

    .line 205
    .line 206
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 207
    .line 208
    new-instance v0, Ljava/lang/StringBuffer;

    .line 209
    .line 210
    const-string v4, "except "

    .line 211
    .line 212
    invoke-direct {v0, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    iget-object v4, p0, Lantlr/PythonCodeGenerator;->exceptionThrown:Ljava/lang/String;

    .line 216
    .line 217
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 218
    .line 219
    .line 220
    const-string v4, ", pe:"

    .line 221
    .line 222
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 223
    .line 224
    .line 225
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 233
    .line 234
    add-int/lit8 v0, v0, 0x1

    .line 235
    .line 236
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 237
    .line 238
    new-instance v0, Ljava/lang/StringBuffer;

    .line 239
    .line 240
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    iget v2, p1, Lantlr/AlternativeBlock;->ID:I

    .line 244
    .line 245
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 246
    .line 247
    .line 248
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 249
    .line 250
    .line 251
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 259
    .line 260
    add-int/lit8 v0, v0, -0x1

    .line 261
    .line 262
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 263
    .line 264
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 265
    .line 266
    instance-of v0, v0, Lantlr/TreeWalkerGrammar;

    .line 267
    .line 268
    if-eqz v0, :cond_4

    .line 269
    .line 270
    new-instance v0, Ljava/lang/StringBuffer;

    .line 271
    .line 272
    const-string v1, "_t = _t"

    .line 273
    .line 274
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    iget v1, p1, Lantlr/AlternativeBlock;->ID:I

    .line 278
    .line 279
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 280
    .line 281
    .line 282
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    goto :goto_1

    .line 290
    :cond_4
    new-instance v0, Ljava/lang/StringBuffer;

    .line 291
    .line 292
    const-string v2, "self.rewind(_m"

    .line 293
    .line 294
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    iget v2, p1, Lantlr/AlternativeBlock;->ID:I

    .line 298
    .line 299
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 300
    .line 301
    .line 302
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 303
    .line 304
    .line 305
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    :goto_1
    const-string v0, "self.inputState.guessing -= 1"

    .line 313
    .line 314
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 318
    .line 319
    iget-boolean v1, v0, Lantlr/Grammar;->debuggingOutput:Z

    .line 320
    .line 321
    const-string v2, "if synPredMatched"

    .line 322
    .line 323
    if-eqz v1, :cond_6

    .line 324
    .line 325
    instance-of v1, v0, Lantlr/ParserGrammar;

    .line 326
    .line 327
    if-nez v1, :cond_5

    .line 328
    .line 329
    instance-of v0, v0, Lantlr/LexerGrammar;

    .line 330
    .line 331
    if-eqz v0, :cond_6

    .line 332
    .line 333
    :cond_5
    new-instance v0, Ljava/lang/StringBuffer;

    .line 334
    .line 335
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    iget v1, p1, Lantlr/AlternativeBlock;->ID:I

    .line 339
    .line 340
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 341
    .line 342
    .line 343
    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 344
    .line 345
    .line 346
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v0

    .line 350
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 354
    .line 355
    add-int/lit8 v0, v0, 0x1

    .line 356
    .line 357
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 358
    .line 359
    const-string v0, "self.fireSyntacticPredicateSucceeded()"

    .line 360
    .line 361
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 365
    .line 366
    add-int/lit8 v0, v0, -0x1

    .line 367
    .line 368
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 369
    .line 370
    const-string v0, "else:"

    .line 371
    .line 372
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 376
    .line 377
    add-int/lit8 v0, v0, 0x1

    .line 378
    .line 379
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 380
    .line 381
    const-string v0, "self.fireSyntacticPredicateFailed()"

    .line 382
    .line 383
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 387
    .line 388
    add-int/lit8 v0, v0, -0x1

    .line 389
    .line 390
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 391
    .line 392
    :cond_6
    iget v0, p0, Lantlr/PythonCodeGenerator;->syntacticPredLevel:I

    .line 393
    .line 394
    add-int/lit8 v0, v0, -0x1

    .line 395
    .line 396
    iput v0, p0, Lantlr/PythonCodeGenerator;->syntacticPredLevel:I

    .line 397
    .line 398
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 399
    .line 400
    add-int/lit8 v0, v0, -0x1

    .line 401
    .line 402
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 403
    .line 404
    new-instance v0, Ljava/lang/StringBuffer;

    .line 405
    .line 406
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 407
    .line 408
    .line 409
    iget p1, p1, Lantlr/AlternativeBlock;->ID:I

    .line 410
    .line 411
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 412
    .line 413
    .line 414
    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 415
    .line 416
    .line 417
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object p1

    .line 421
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    return-void
.end method

.method public genTokenASTNodeMap()V
    .locals 8

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "def buildTokenTypeASTClassMap(self):"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    add-int/2addr v0, v1

    .line 15
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 16
    .line 17
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 18
    .line 19
    iget-object v0, v0, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 20
    .line 21
    invoke-interface {v0}, Lantlr/TokenManager;->getVocabulary()Lantlr/collections/impl/Vector;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const/4 v2, 0x0

    .line 26
    const/4 v3, 0x0

    .line 27
    const/4 v4, 0x0

    .line 28
    :goto_0
    invoke-virtual {v0}, Lantlr/collections/impl/Vector;->size()I

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-lt v2, v5, :cond_1

    .line 33
    .line 34
    if-nez v3, :cond_0

    .line 35
    .line 36
    const-string v0, "self.tokenTypeToASTClassMap = None"

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 42
    .line 43
    sub-int/2addr v0, v1

    .line 44
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    invoke-virtual {v0, v2}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    check-cast v5, Ljava/lang/String;

    .line 52
    .line 53
    if-eqz v5, :cond_3

    .line 54
    .line 55
    iget-object v6, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 56
    .line 57
    iget-object v6, v6, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 58
    .line 59
    invoke-interface {v6, v5}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    if-eqz v5, :cond_3

    .line 64
    .line 65
    invoke-virtual {v5}, Lantlr/TokenSymbol;->getASTNodeType()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    if-eqz v6, :cond_3

    .line 70
    .line 71
    add-int/lit8 v3, v3, 0x1

    .line 72
    .line 73
    if-nez v4, :cond_2

    .line 74
    .line 75
    const-string v4, "self.tokenTypeToASTClassMap = {}"

    .line 76
    .line 77
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    const/4 v4, 0x1

    .line 81
    :cond_2
    new-instance v6, Ljava/lang/StringBuffer;

    .line 82
    .line 83
    const-string v7, "self.tokenTypeToASTClassMap["

    .line 84
    .line 85
    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v5}, Lantlr/TokenSymbol;->getTokenType()I

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 93
    .line 94
    .line 95
    const-string v7, "] = "

    .line 96
    .line 97
    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v5}, Lantlr/TokenSymbol;->getASTNodeType()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    invoke-virtual {v6, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    invoke-virtual {p0, v5}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 115
    .line 116
    goto :goto_0
.end method

.method public genTokenStrings()V
    .locals 8

    .line 1
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 5
    .line 6
    const-string v2, ""

    .line 7
    .line 8
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v3, "_tokenNames = ["

    .line 12
    .line 13
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 17
    .line 18
    add-int/lit8 v3, v3, 0x1

    .line 19
    .line 20
    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 21
    .line 22
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 23
    .line 24
    iget-object v3, v3, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 25
    .line 26
    invoke-interface {v3}, Lantlr/TokenManager;->getVocabulary()Lantlr/collections/impl/Vector;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    :goto_0
    invoke-virtual {v3}, Lantlr/collections/impl/Vector;->size()I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-lt v1, v4, :cond_0

    .line 35
    .line 36
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 37
    .line 38
    add-int/lit8 v1, v1, -0x1

    .line 39
    .line 40
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 41
    .line 42
    const-string v1, "]"

    .line 43
    .line 44
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 48
    .line 49
    return-void

    .line 50
    :cond_0
    invoke-virtual {v3, v1}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    check-cast v4, Ljava/lang/String;

    .line 55
    .line 56
    const-string v5, "<"

    .line 57
    .line 58
    if-nez v4, :cond_1

    .line 59
    .line 60
    new-instance v4, Ljava/lang/StringBuffer;

    .line 61
    .line 62
    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    invoke-virtual {v4, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 70
    .line 71
    .line 72
    const-string v6, ">"

    .line 73
    .line 74
    invoke-virtual {v4, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    :cond_1
    const-string v6, "\""

    .line 82
    .line 83
    invoke-virtual {v4, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    if-nez v7, :cond_2

    .line 88
    .line 89
    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    if-nez v5, :cond_2

    .line 94
    .line 95
    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 96
    .line 97
    iget-object v5, v5, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 98
    .line 99
    invoke-interface {v5, v4}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    if-eqz v5, :cond_2

    .line 104
    .line 105
    invoke-virtual {v5}, Lantlr/TokenSymbol;->getParaphrase()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    if-eqz v7, :cond_2

    .line 110
    .line 111
    invoke-virtual {v5}, Lantlr/TokenSymbol;->getParaphrase()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    invoke-static {v4, v6, v6}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    :cond_2
    iget-object v5, p0, Lantlr/CodeGenerator;->charFormatter:Lantlr/CharFormatter;

    .line 120
    .line 121
    invoke-interface {v5, v4}, Lantlr/CharFormatter;->literalString(Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v3}, Lantlr/collections/impl/Vector;->size()I

    .line 129
    .line 130
    .line 131
    move-result v4

    .line 132
    add-int/lit8 v4, v4, -0x1

    .line 133
    .line 134
    if-eq v1, v4, :cond_3

    .line 135
    .line 136
    const-string v4, ", "

    .line 137
    .line 138
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->_print(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    :cond_3
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->_println(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    add-int/lit8 v1, v1, 0x1

    .line 145
    .line 146
    goto :goto_0
.end method

.method public genTokenTypes(Lantlr/TokenManager;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 3
    .line 4
    invoke-interface {p1}, Lantlr/TokenManager;->getVocabulary()Lantlr/collections/impl/Vector;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const-string v1, "SKIP                = antlr.SKIP"

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v1, "INVALID_TYPE        = antlr.INVALID_TYPE"

    .line 14
    .line 15
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v1, "EOF_TYPE            = antlr.EOF_TYPE"

    .line 19
    .line 20
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v1, "EOF                 = antlr.EOF"

    .line 24
    .line 25
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v1, "NULL_TREE_LOOKAHEAD = antlr.NULL_TREE_LOOKAHEAD"

    .line 29
    .line 30
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v1, "MIN_USER_TYPE       = antlr.MIN_USER_TYPE"

    .line 34
    .line 35
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const/4 v1, 0x4

    .line 39
    :goto_0
    invoke-virtual {v0}, Lantlr/collections/impl/Vector;->size()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-lt v1, v2, :cond_0

    .line 44
    .line 45
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 46
    .line 47
    add-int/lit8 p1, p1, -0x1

    .line 48
    .line 49
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 50
    .line 51
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->exitIfError()V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_0
    invoke-virtual {v0, v1}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Ljava/lang/String;

    .line 60
    .line 61
    if-eqz v2, :cond_5

    .line 62
    .line 63
    const-string v3, "\""

    .line 64
    .line 65
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    const-string v4, " = "

    .line 70
    .line 71
    if-eqz v3, :cond_4

    .line 72
    .line 73
    invoke-interface {p1, v2}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    check-cast v3, Lantlr/StringLiteralSymbol;

    .line 78
    .line 79
    if-nez v3, :cond_1

    .line 80
    .line 81
    iget-object v5, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 82
    .line 83
    new-instance v6, Ljava/lang/StringBuffer;

    .line 84
    .line 85
    const-string v7, "String literal "

    .line 86
    .line 87
    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v6, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 91
    .line 92
    .line 93
    const-string v7, " not in symbol table"

    .line 94
    .line 95
    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    invoke-virtual {v5, v6}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    :cond_1
    iget-object v5, v3, Lantlr/StringLiteralSymbol;->label:Ljava/lang/String;

    .line 106
    .line 107
    if-eqz v5, :cond_2

    .line 108
    .line 109
    new-instance v2, Ljava/lang/StringBuffer;

    .line 110
    .line 111
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_2
    invoke-direct {p0, v2}, Lantlr/PythonCodeGenerator;->mangleLiteral(Ljava/lang/String;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    if-eqz v5, :cond_3

    .line 137
    .line 138
    new-instance v2, Ljava/lang/StringBuffer;

    .line 139
    .line 140
    invoke-direct {v2, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    iput-object v5, v3, Lantlr/StringLiteralSymbol;->label:Ljava/lang/String;

    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_3
    new-instance v3, Ljava/lang/StringBuffer;

    .line 160
    .line 161
    const-string v5, "### "

    .line 162
    .line 163
    invoke-direct {v3, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 170
    .line 171
    .line 172
    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    goto :goto_1

    .line 183
    :cond_4
    const-string v3, "<"

    .line 184
    .line 185
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    if-nez v3, :cond_5

    .line 190
    .line 191
    new-instance v3, Ljava/lang/StringBuffer;

    .line 192
    .line 193
    invoke-direct {v3, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 197
    .line 198
    .line 199
    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    :cond_5
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 210
    .line 211
    goto/16 :goto_0
.end method

.method public getASTCreateString(Lantlr/GrammarAtom;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    if-eqz p1, :cond_0

    .line 11
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 12
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "self.astFactory.create("

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string p2, ", "

    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string p1, ")"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 13
    :cond_0
    invoke-virtual {p0, p2}, Lantlr/PythonCodeGenerator;->getASTCreateString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public getASTCreateString(Lantlr/collections/impl/Vector;)Ljava/lang/String;
    .locals 3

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
    const-string v1, "antlr.make("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const/4 v1, 0x0

    .line 5
    :cond_1
    :goto_0
    invoke-virtual {p1}, Lantlr/collections/impl/Vector;->size()I

    move-result v2

    if-lt v1, v2, :cond_2

    .line 6
    const-string p1, ")"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 7
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 8
    :cond_2
    invoke-virtual {p1, v1}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    add-int/lit8 v1, v1, 0x1

    .line 9
    invoke-virtual {p1}, Lantlr/collections/impl/Vector;->size()I

    move-result v2

    if-ge v1, v2, :cond_1

    .line 10
    const-string v2, ", "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    goto :goto_0
.end method

.method public getASTCreateString(Ljava/lang/String;)Ljava/lang/String;
    .locals 7

    .line 14
    const-string v0, ""

    if-nez p1, :cond_0

    move-object p1, v0

    :cond_0
    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    .line 15
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v4

    const/16 v5, 0x2c

    if-lt v2, v4, :cond_6

    const/4 v2, 0x2

    .line 16
    const-string v4, ")"

    const-string v6, "self.astFactory.create("

    if-ge v3, v2, :cond_5

    .line 17
    invoke-virtual {p1, v5}, Ljava/lang/String;->indexOf(I)I

    move-result v2

    .line 18
    invoke-virtual {p1, v5}, Ljava/lang/String;->lastIndexOf(I)I

    if-lez v3, :cond_1

    .line 19
    invoke-virtual {p1, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    :cond_1
    move-object v1, p1

    .line 20
    :goto_1
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v2, v1}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    move-result-object v1

    if-eqz v1, :cond_3

    .line 21
    invoke-virtual {v1}, Lantlr/TokenSymbol;->getASTNodeType()Ljava/lang/String;

    move-result-object v1

    if-nez v3, :cond_2

    .line 22
    const-string v0, ", \"\""

    :cond_2
    if-eqz v1, :cond_3

    .line 23
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-direct {v2, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string p1, ", "

    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 24
    :cond_3
    iget-object v0, p0, Lantlr/PythonCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    const-string v1, "AST"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 25
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-direct {v0, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 26
    :cond_4
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-direct {v0, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 27
    :cond_5
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-direct {v0, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 28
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
    const-string p1, "True"

    return-object p1

    .line 13
    :cond_1
    iget-object p1, p1, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    invoke-virtual {p0, p1, v0}, Lantlr/PythonCodeGenerator;->getLookaheadTestExpression([Lantlr/Lookahead;I)Ljava/lang/String;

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
    const-string v2, ") and ("

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 7
    :cond_1
    aget-object v2, p1, v1

    invoke-virtual {v2}, Lantlr/Lookahead;->containsEpsilon()Z

    move-result v2

    if-eqz v2, :cond_2

    .line 8
    const-string v2, "True"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    goto :goto_1

    .line 9
    :cond_2
    invoke-virtual {p0, v1, v3}, Lantlr/PythonCodeGenerator;->getLookaheadTestTerm(ILantlr/collections/impl/BitSet;)Ljava/lang/String;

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
    invoke-direct {p0, p1}, Lantlr/PythonCodeGenerator;->lookaheadString(I)Ljava/lang/String;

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
    invoke-virtual {p0, p1, v1}, Lantlr/PythonCodeGenerator;->getRangeExpression(I[I)Ljava/lang/String;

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
    const-string p1, "True"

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
    const/4 v3, 0x1

    .line 85
    invoke-direct {p0, v2, v3}, Lantlr/PythonCodeGenerator;->getValueString(IZ)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    if-lez p2, :cond_4

    .line 90
    .line 91
    const-string v3, " or "

    .line 92
    .line 93
    invoke-virtual {p1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 94
    .line 95
    .line 96
    :cond_4
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 97
    .line 98
    .line 99
    const-string v3, "=="

    .line 100
    .line 101
    invoke-virtual {p1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 105
    .line 106
    .line 107
    add-int/lit8 p2, p2, 0x1

    .line 108
    .line 109
    goto :goto_0
.end method

.method public getRangeExpression(I[I)Ljava/lang/String;
    .locals 4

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
    const/4 v2, 0x1

    .line 19
    sub-int/2addr v1, v2

    .line 20
    aget p2, p2, v1

    .line 21
    .line 22
    new-instance v1, Ljava/lang/StringBuffer;

    .line 23
    .line 24
    const-string v3, "("

    .line 25
    .line 26
    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0, p1}, Lantlr/PythonCodeGenerator;->lookaheadString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 34
    .line 35
    .line 36
    const-string v3, " >= "

    .line 37
    .line 38
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 39
    .line 40
    .line 41
    invoke-direct {p0, v0, v2}, Lantlr/PythonCodeGenerator;->getValueString(IZ)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 46
    .line 47
    .line 48
    const-string v0, " and "

    .line 49
    .line 50
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 51
    .line 52
    .line 53
    invoke-direct {p0, p1}, Lantlr/PythonCodeGenerator;->lookaheadString(I)Ljava/lang/String;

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
    invoke-direct {p0, p2, v2}, Lantlr/PythonCodeGenerator;->getValueString(IZ)Ljava/lang/String;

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

.method public isspace(C)Z
    .locals 1

    const/16 v0, 0x9

    if-eq p1, v0, :cond_0

    const/16 v0, 0xa

    if-eq p1, v0, :cond_0

    const/16 v0, 0xd

    if-eq p1, v0, :cond_0

    const/16 v0, 0x20

    if-eq p1, v0, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    const/4 p1, 0x1

    :goto_0
    return p1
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
    iget-object v0, p0, Lantlr/PythonCodeGenerator;->currentRule:Lantlr/RuleBlock;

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
    iget-object v0, p0, Lantlr/PythonCodeGenerator;->currentRule:Lantlr/RuleBlock;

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
    iget-object v0, p0, Lantlr/PythonCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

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
    sget-object p2, Lantlr/PythonCodeGenerator;->NONUNIQUE:Ljava/lang/String;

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
    iget-object p1, p0, Lantlr/PythonCodeGenerator;->currentRule:Lantlr/RuleBlock;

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
    iget-object p2, p0, Lantlr/PythonCodeGenerator;->currentRule:Lantlr/RuleBlock;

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
    iget-object p1, p0, Lantlr/PythonCodeGenerator;->currentRule:Lantlr/RuleBlock;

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
    iget-object v0, p0, Lantlr/PythonCodeGenerator;->currentRule:Lantlr/RuleBlock;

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
    iget-object v0, p0, Lantlr/PythonCodeGenerator;->currentRule:Lantlr/RuleBlock;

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

.method public od(Ljava/lang/String;IILjava/lang/String;)V
    .locals 3

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    invoke-virtual {v0, p4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :goto_0
    if-le p2, p3, :cond_0

    .line 7
    .line 8
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 9
    .line 10
    const-string p2, ""

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p1, p2}, Ljava/lang/String;->charAt(I)C

    .line 17
    .line 18
    .line 19
    move-result p4

    .line 20
    const/16 v0, 0x9

    .line 21
    .line 22
    if-eq p4, v0, :cond_3

    .line 23
    .line 24
    const/16 v0, 0xa

    .line 25
    .line 26
    if-eq p4, v0, :cond_2

    .line 27
    .line 28
    const/16 v0, 0x20

    .line 29
    .line 30
    if-eq p4, v0, :cond_1

    .line 31
    .line 32
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 33
    .line 34
    new-instance v1, Ljava/lang/StringBuffer;

    .line 35
    .line 36
    const-string v2, " "

    .line 37
    .line 38
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, p4}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 42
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
    move-result-object p4

    .line 51
    invoke-virtual {v0, p4}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    sget-object p4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 56
    .line 57
    const-string v0, " sp "

    .line 58
    .line 59
    invoke-virtual {p4, v0}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    sget-object p4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 64
    .line 65
    const-string v0, " nl "

    .line 66
    .line 67
    invoke-virtual {p4, v0}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_3
    sget-object p4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 72
    .line 73
    const-string v0, " ht "

    .line 74
    .line 75
    invoke-virtual {p4, v0}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :goto_1
    add-int/lit8 p2, p2, 0x1

    .line 79
    .line 80
    goto :goto_0
.end method

.method public printAction(Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lantlr/PythonCodeGenerator;->printTabs()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->_printAction(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public printActionCode(Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lantlr/PythonCodeGenerator;->processActionCode(Ljava/lang/String;I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->printAction(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public printGrammarAction(Lantlr/Grammar;)V
    .locals 3

    .line 1
    const-string v0, "### user action >>>"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    .line 7
    .line 8
    invoke-virtual {v0}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object p1, p1, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    .line 13
    .line 14
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iget-object v1, p0, Lantlr/PythonCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-virtual {p0, v0, p1, v1, v2}, Lantlr/PythonCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0, p1}, Lantlr/PythonCodeGenerator;->printAction(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string p1, "### user action <<<"

    .line 29
    .line 30
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public printMainFunc(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 5
    .line 6
    const-string v2, "if __name__ == \'__main__\':"

    .line 7
    .line 8
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->println(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 12
    .line 13
    add-int/lit8 v2, v2, 0x1

    .line 14
    .line 15
    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 16
    .line 17
    invoke-virtual {p0, p1, v1}, Lantlr/PythonCodeGenerator;->printActionCode(Ljava/lang/String;I)V

    .line 18
    .line 19
    .line 20
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 21
    .line 22
    return-void
.end method

.method public printTabs()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 3
    .line 4
    if-lt v0, v1, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    iget-object v1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 8
    .line 9
    const-string v2, "    "

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    add-int/lit8 v0, v0, 0x1

    .line 15
    .line 16
    goto :goto_0
.end method

.method public processActionCode(Ljava/lang/String;I)Ljava/lang/String;
    .locals 4

    .line 1
    const-string v0, "Error reading action:"

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    invoke-static {p1}, Lantlr/PythonCodeGenerator;->isEmpty(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    goto :goto_2

    .line 12
    :cond_0
    new-instance v1, Lantlr/actions/python/CodeLexer;

    .line 13
    .line 14
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 15
    .line 16
    invoke-virtual {v2}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    iget-object v3, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 21
    .line 22
    invoke-direct {v1, p1, v2, p2, v3}, Lantlr/actions/python/CodeLexer;-><init>(Ljava/lang/String;Ljava/lang/String;ILantlr/Tool;)V

    .line 23
    .line 24
    .line 25
    const/4 p2, 0x1

    .line 26
    :try_start_0
    invoke-virtual {v1, p2}, Lantlr/actions/python/CodeLexer;->mACTION(Z)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Lantlr/CharScanner;->getTokenObject()Lantlr/Token;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1
    :try_end_0
    .catch Lantlr/RecognitionException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lantlr/TokenStreamException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lantlr/CharStreamException; {:try_start_0 .. :try_end_0} :catch_1

    .line 37
    goto :goto_1

    .line 38
    :catch_0
    move-exception p2

    .line 39
    goto :goto_0

    .line 40
    :catch_1
    iget-object p2, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 41
    .line 42
    new-instance v1, Ljava/lang/StringBuffer;

    .line 43
    .line 44
    invoke-direct {v1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {p2, v0}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :catch_2
    iget-object p2, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 59
    .line 60
    new-instance v1, Ljava/lang/StringBuffer;

    .line 61
    .line 62
    invoke-direct {v1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {p2, v0}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :goto_0
    invoke-virtual {v1, p2}, Lantlr/actions/python/CodeLexer;->reportError(Lantlr/RecognitionException;)V

    .line 77
    .line 78
    .line 79
    :goto_1
    return-object p1

    .line 80
    :cond_1
    :goto_2
    const-string p1, ""

    .line 81
    .line 82
    return-object p1
.end method

.method public processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "Error reading action:"

    .line 2
    .line 3
    if-eqz p1, :cond_3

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
    goto :goto_2

    .line 12
    :cond_0
    invoke-static {p1}, Lantlr/PythonCodeGenerator;->isEmpty(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    const-string p1, ""

    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_1
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 22
    .line 23
    if-nez v1, :cond_2

    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_2
    new-instance v1, Lantlr/actions/python/ActionLexer;

    .line 27
    .line 28
    invoke-direct {v1, p1, p3, p0, p4}, Lantlr/actions/python/ActionLexer;-><init>(Ljava/lang/String;Lantlr/RuleBlock;Lantlr/CodeGenerator;Lantlr/ActionTransInfo;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, p2}, Lantlr/actions/python/ActionLexer;->setLineOffset(I)V

    .line 32
    .line 33
    .line 34
    iget-object p2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 35
    .line 36
    invoke-virtual {p2}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-virtual {v1, p2}, Lantlr/CharScanner;->setFilename(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget-object p2, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 44
    .line 45
    invoke-virtual {v1, p2}, Lantlr/actions/python/ActionLexer;->setTool(Lantlr/Tool;)V

    .line 46
    .line 47
    .line 48
    const/4 p2, 0x1

    .line 49
    :try_start_0
    invoke-virtual {v1, p2}, Lantlr/actions/python/ActionLexer;->mACTION(Z)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Lantlr/CharScanner;->getTokenObject()Lantlr/Token;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1
    :try_end_0
    .catch Lantlr/RecognitionException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lantlr/TokenStreamException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lantlr/CharStreamException; {:try_start_0 .. :try_end_0} :catch_1

    .line 60
    goto :goto_1

    .line 61
    :catch_0
    move-exception p2

    .line 62
    goto :goto_0

    .line 63
    :catch_1
    iget-object p2, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 64
    .line 65
    new-instance p3, Ljava/lang/StringBuffer;

    .line 66
    .line 67
    invoke-direct {p3, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p3, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p3

    .line 77
    invoke-virtual {p2, p3}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :catch_2
    iget-object p2, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 82
    .line 83
    new-instance p3, Ljava/lang/StringBuffer;

    .line 84
    .line 85
    invoke-direct {p3, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p3, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 89
    .line 90
    .line 91
    invoke-virtual {p3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    invoke-virtual {p2, p3}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :goto_0
    invoke-virtual {v1, p2}, Lantlr/actions/python/ActionLexer;->reportError(Lantlr/RecognitionException;)V

    .line 100
    .line 101
    .line 102
    :goto_1
    return-object p1

    .line 103
    :cond_3
    :goto_2
    const/4 p1, 0x0

    .line 104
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
    const-string p1, ".py"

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

.method public toString(Z)Ljava/lang/String;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const-string p1, "True"

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string p1, "False"

    .line 7
    .line 8
    :goto_0
    return-object p1
.end method
