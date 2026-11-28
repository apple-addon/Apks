.class public Lantlr/CppCodeGenerator;
.super Lantlr/CodeGenerator;
.source "SourceFile"


# static fields
.field protected static final NONUNIQUE:Ljava/lang/String;

.field public static final caseSizeThreshold:I = 0x7f

.field private static nameSpace:Lantlr/NameSpace; = null

.field private static namespaceAntlr:Ljava/lang/String; = null

.field private static namespaceStd:Ljava/lang/String; = null

.field private static final postIncludeCpp:Ljava/lang/String; = "post_include_cpp"

.field private static final postIncludeHpp:Ljava/lang/String; = "post_include_hpp"

.field private static final preIncludeCpp:Ljava/lang/String; = "pre_include_cpp"

.field private static final preIncludeHpp:Ljava/lang/String; = "pre_include_hpp"


# instance fields
.field DEBUG_CPP_CODE_GENERATOR:Z

.field private astTypes:Lantlr/collections/impl/Vector;

.field astVarNumber:I

.field commonExtraArgs:Ljava/lang/String;

.field commonExtraParams:Ljava/lang/String;

.field commonLocalVars:Ljava/lang/String;

.field currentASTResult:Ljava/lang/String;

.field currentRule:Lantlr/RuleBlock;

.field declaredASTVariables:Ljava/util/Hashtable;

.field exceptionThrown:Ljava/lang/String;

.field protected genAST:Z

.field protected genHashLines:Z

.field labeledElementASTInit:Ljava/lang/String;

.field labeledElementASTType:Ljava/lang/String;

.field labeledElementInit:Ljava/lang/String;

.field labeledElementType:Ljava/lang/String;

.field lt1Value:Ljava/lang/String;

.field protected noConstructors:Z

.field protected outputFile:Ljava/lang/String;

.field protected outputLine:I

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
    sput-object v0, Lantlr/CppCodeGenerator;->NONUNIQUE:Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, "ANTLR_USE_NAMESPACE(std)"

    .line 9
    .line 10
    sput-object v0, Lantlr/CppCodeGenerator;->namespaceStd:Ljava/lang/String;

    .line 11
    .line 12
    const-string v0, "ANTLR_USE_NAMESPACE(antlr)"

    .line 13
    .line 14
    sput-object v0, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    sput-object v0, Lantlr/CppCodeGenerator;->nameSpace:Lantlr/NameSpace;

    .line 18
    .line 19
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
    iput-boolean v0, p0, Lantlr/CppCodeGenerator;->DEBUG_CPP_CODE_GENERATOR:Z

    .line 6
    .line 7
    iput v0, p0, Lantlr/CppCodeGenerator;->syntacticPredLevel:I

    .line 8
    .line 9
    iput-boolean v0, p0, Lantlr/CppCodeGenerator;->genAST:Z

    .line 10
    .line 11
    iput-boolean v0, p0, Lantlr/CppCodeGenerator;->saveText:Z

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    iput-boolean v1, p0, Lantlr/CppCodeGenerator;->genHashLines:Z

    .line 15
    .line 16
    iput-boolean v0, p0, Lantlr/CppCodeGenerator;->noConstructors:Z

    .line 17
    .line 18
    iput-boolean v0, p0, Lantlr/CppCodeGenerator;->usingCustomAST:Z

    .line 19
    .line 20
    new-instance v0, Ljava/util/Hashtable;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/Hashtable;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lantlr/CppCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 26
    .line 27
    new-instance v0, Ljava/util/Hashtable;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/util/Hashtable;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lantlr/CppCodeGenerator;->declaredASTVariables:Ljava/util/Hashtable;

    .line 33
    .line 34
    iput v1, p0, Lantlr/CppCodeGenerator;->astVarNumber:I

    .line 35
    .line 36
    new-instance v0, Lantlr/CppCharFormatter;

    .line 37
    .line 38
    invoke-direct {v0}, Lantlr/CppCharFormatter;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object v0, p0, Lantlr/CodeGenerator;->charFormatter:Lantlr/CharFormatter;

    .line 42
    .line 43
    return-void
.end method

.method private GenRuleInvocation(Lantlr/RuleRefElement;)V
    .locals 5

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
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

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
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const-string v0, "false"

    .line 45
    .line 46
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    :goto_0
    iget-object v0, p0, Lantlr/CppCodeGenerator;->commonExtraArgs:Ljava/lang/String;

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
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    iget-object v0, p0, Lantlr/CppCodeGenerator;->commonExtraArgs:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lantlr/CppCodeGenerator;->commonExtraArgs:Ljava/lang/String;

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
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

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
    iget v3, p1, Lantlr/GrammarElement;->line:I

    .line 106
    .line 107
    iget-object v4, p0, Lantlr/CppCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 108
    .line 109
    invoke-virtual {p0, v2, v3, v4, v1}, Lantlr/CppCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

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
    iget-object v4, p0, Lantlr/CppCodeGenerator;->currentRule:Lantlr/RuleBlock;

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
    const-string v4, " on line "

    .line 150
    .line 151
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    .line 155
    .line 156
    .line 157
    move-result v4

    .line 158
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    invoke-virtual {v1, v3}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    :cond_5
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    iget-object v0, v0, Lantlr/RuleSymbol;->block:Lantlr/RuleBlock;

    .line 172
    .line 173
    iget-object v0, v0, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    .line 174
    .line 175
    if-nez v0, :cond_6

    .line 176
    .line 177
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 178
    .line 179
    new-instance v1, Ljava/lang/StringBuffer;

    .line 180
    .line 181
    const-string v2, "Rule \'"

    .line 182
    .line 183
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    iget-object v2, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 187
    .line 188
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 189
    .line 190
    .line 191
    const-string v2, "\' accepts no arguments"

    .line 192
    .line 193
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 201
    .line 202
    invoke-virtual {v2}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    .line 207
    .line 208
    .line 209
    move-result v3

    .line 210
    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    .line 211
    .line 212
    .line 213
    move-result p1

    .line 214
    invoke-virtual {v0, v1, v2, v3, p1}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 215
    .line 216
    .line 217
    :cond_6
    const-string p1, ");"

    .line 218
    .line 219
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->_println(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 223
    .line 224
    instance-of p1, p1, Lantlr/TreeWalkerGrammar;

    .line 225
    .line 226
    if-eqz p1, :cond_7

    .line 227
    .line 228
    const-string p1, "_t = _retTree;"

    .line 229
    .line 230
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    :cond_7
    return-void
.end method

.method private charIsDigit(Ljava/lang/String;I)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ge p2, v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Ljava/lang/String;->charAt(I)C

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-static {p1}, Ljava/lang/Character;->isDigit(C)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return p1
.end method

.method private convertJavaToCppString(Ljava/lang/String;Z)Ljava/lang/String;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    new-instance v2, Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/lang/String;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v3, "\""

    .line 11
    .line 12
    const-string v4, "\'"

    .line 13
    .line 14
    if-eqz p2, :cond_1

    .line 15
    .line 16
    invoke-virtual {v1, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    if-eqz v5, :cond_0

    .line 21
    .line 22
    invoke-virtual {v1, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    if-nez v5, :cond_3

    .line 27
    .line 28
    :cond_0
    iget-object v5, v0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 29
    .line 30
    new-instance v6, Ljava/lang/StringBuffer;

    .line 31
    .line 32
    const-string v7, "Invalid character literal: \'"

    .line 33
    .line 34
    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v6, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v6, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    invoke-virtual {v5, v6}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    invoke-virtual {v1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-eqz v5, :cond_2

    .line 56
    .line 57
    invoke-virtual {v1, v3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    if-nez v5, :cond_3

    .line 62
    .line 63
    :cond_2
    iget-object v5, v0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 64
    .line 65
    new-instance v6, Ljava/lang/StringBuffer;

    .line 66
    .line 67
    const-string v7, "Invalid character string: \'"

    .line 68
    .line 69
    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v6, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v6, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    invoke-virtual {v5, v6}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    :cond_3
    :goto_0
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    const/4 v6, 0x1

    .line 90
    sub-int/2addr v5, v6

    .line 91
    invoke-virtual {v1, v6, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    iget-object v7, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 96
    .line 97
    instance-of v8, v7, Lantlr/LexerGrammar;

    .line 98
    .line 99
    const/16 v9, 0xff

    .line 100
    .line 101
    const-string v11, ""

    .line 102
    .line 103
    if-eqz v8, :cond_5

    .line 104
    .line 105
    check-cast v7, Lantlr/LexerGrammar;

    .line 106
    .line 107
    iget-object v7, v7, Lantlr/LexerGrammar;->charVocabulary:Lantlr/collections/impl/BitSet;

    .line 108
    .line 109
    invoke-virtual {v7}, Lantlr/collections/impl/BitSet;->size()I

    .line 110
    .line 111
    .line 112
    move-result v7

    .line 113
    sub-int/2addr v7, v6

    .line 114
    if-le v7, v9, :cond_4

    .line 115
    .line 116
    const-string v11, "L"

    .line 117
    .line 118
    :cond_4
    :goto_1
    const/4 v8, 0x0

    .line 119
    const/4 v12, 0x0

    .line 120
    goto :goto_2

    .line 121
    :cond_5
    const/16 v7, 0xff

    .line 122
    .line 123
    goto :goto_1

    .line 124
    :goto_2
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 125
    .line 126
    .line 127
    move-result v13

    .line 128
    if-lt v8, v13, :cond_7

    .line 129
    .line 130
    if-nez p2, :cond_6

    .line 131
    .line 132
    new-instance v1, Ljava/lang/StringBuffer;

    .line 133
    .line 134
    invoke-direct {v1, v11}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    :cond_6
    return-object v2

    .line 151
    :cond_7
    invoke-virtual {v5, v8}, Ljava/lang/String;->charAt(I)C

    .line 152
    .line 153
    .line 154
    move-result v13

    .line 155
    const/16 v14, 0x5c

    .line 156
    .line 157
    if-ne v13, v14, :cond_15

    .line 158
    .line 159
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 160
    .line 161
    .line 162
    move-result v13

    .line 163
    add-int/lit8 v10, v8, 0x1

    .line 164
    .line 165
    const-string v9, "Invalid escape in char literal: \'"

    .line 166
    .line 167
    const-string v6, "\' looking at \'"

    .line 168
    .line 169
    if-ne v13, v10, :cond_8

    .line 170
    .line 171
    iget-object v13, v0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 172
    .line 173
    new-instance v15, Ljava/lang/StringBuffer;

    .line 174
    .line 175
    invoke-direct {v15, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v15, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v15, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v5, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v14

    .line 188
    invoke-virtual {v15, v14}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v15, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v15}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v14

    .line 198
    invoke-virtual {v13, v14}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    :cond_8
    invoke-virtual {v5, v10}, Ljava/lang/String;->charAt(I)C

    .line 202
    .line 203
    .line 204
    move-result v13

    .line 205
    const/16 v14, 0x22

    .line 206
    .line 207
    if-eq v13, v14, :cond_14

    .line 208
    .line 209
    const/16 v14, 0x27

    .line 210
    .line 211
    if-eq v13, v14, :cond_14

    .line 212
    .line 213
    const/16 v14, 0x5c

    .line 214
    .line 215
    if-eq v13, v14, :cond_14

    .line 216
    .line 217
    const/16 v14, 0x66

    .line 218
    .line 219
    if-eq v13, v14, :cond_13

    .line 220
    .line 221
    const/16 v14, 0x6e

    .line 222
    .line 223
    if-eq v13, v14, :cond_12

    .line 224
    .line 225
    const/16 v14, 0x72

    .line 226
    .line 227
    if-eq v13, v14, :cond_11

    .line 228
    .line 229
    const/16 v14, 0x61

    .line 230
    .line 231
    if-eq v13, v14, :cond_10

    .line 232
    .line 233
    const/16 v14, 0x62

    .line 234
    .line 235
    const/16 v15, 0x8

    .line 236
    .line 237
    if-eq v13, v14, :cond_f

    .line 238
    .line 239
    const/16 v14, 0x74

    .line 240
    .line 241
    if-eq v13, v14, :cond_e

    .line 242
    .line 243
    const/16 v14, 0x75

    .line 244
    .line 245
    if-eq v13, v14, :cond_c

    .line 246
    .line 247
    packed-switch v13, :pswitch_data_0

    .line 248
    .line 249
    .line 250
    goto :goto_3

    .line 251
    :pswitch_0
    add-int/lit8 v9, v8, 0x2

    .line 252
    .line 253
    invoke-direct {v0, v5, v9}, Lantlr/CppCodeGenerator;->charIsDigit(Ljava/lang/String;I)Z

    .line 254
    .line 255
    .line 256
    move-result v12

    .line 257
    if-eqz v12, :cond_9

    .line 258
    .line 259
    invoke-virtual {v5, v10}, Ljava/lang/String;->charAt(I)C

    .line 260
    .line 261
    .line 262
    invoke-virtual {v5, v9}, Ljava/lang/String;->charAt(I)C

    .line 263
    .line 264
    .line 265
    add-int/lit8 v8, v8, 0x3

    .line 266
    .line 267
    goto :goto_3

    .line 268
    :cond_9
    invoke-virtual {v5, v10}, Ljava/lang/String;->charAt(I)C

    .line 269
    .line 270
    .line 271
    move v8, v9

    .line 272
    :goto_3
    iget-object v9, v0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 273
    .line 274
    new-instance v10, Ljava/lang/StringBuffer;

    .line 275
    .line 276
    const-string v12, "Unhandled escape in char literal: \'"

    .line 277
    .line 278
    invoke-direct {v10, v12}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v10, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 282
    .line 283
    .line 284
    invoke-virtual {v10, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 285
    .line 286
    .line 287
    invoke-virtual {v5, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v6

    .line 291
    invoke-virtual {v10, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 292
    .line 293
    .line 294
    invoke-virtual {v10, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 295
    .line 296
    .line 297
    invoke-virtual {v10}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v6

    .line 301
    invoke-virtual {v9, v6}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    const/4 v12, 0x0

    .line 305
    goto/16 :goto_5

    .line 306
    .line 307
    :pswitch_1
    add-int/lit8 v6, v8, 0x2

    .line 308
    .line 309
    invoke-direct {v0, v5, v6}, Lantlr/CppCodeGenerator;->charIsDigit(Ljava/lang/String;I)Z

    .line 310
    .line 311
    .line 312
    move-result v9

    .line 313
    if-eqz v9, :cond_b

    .line 314
    .line 315
    add-int/lit8 v9, v8, 0x3

    .line 316
    .line 317
    invoke-direct {v0, v5, v9}, Lantlr/CppCodeGenerator;->charIsDigit(Ljava/lang/String;I)Z

    .line 318
    .line 319
    .line 320
    move-result v12

    .line 321
    if-eqz v12, :cond_a

    .line 322
    .line 323
    invoke-virtual {v5, v10}, Ljava/lang/String;->charAt(I)C

    .line 324
    .line 325
    .line 326
    move-result v10

    .line 327
    add-int/lit8 v10, v10, -0x30

    .line 328
    .line 329
    mul-int/lit8 v10, v10, 0x40

    .line 330
    .line 331
    invoke-virtual {v5, v6}, Ljava/lang/String;->charAt(I)C

    .line 332
    .line 333
    .line 334
    move-result v6

    .line 335
    add-int/lit8 v6, v6, -0x30

    .line 336
    .line 337
    mul-int/lit8 v6, v6, 0x8

    .line 338
    .line 339
    add-int/2addr v10, v6

    .line 340
    invoke-virtual {v5, v9}, Ljava/lang/String;->charAt(I)C

    .line 341
    .line 342
    .line 343
    move-result v6

    .line 344
    add-int/lit8 v6, v6, -0x30

    .line 345
    .line 346
    add-int v12, v10, v6

    .line 347
    .line 348
    add-int/lit8 v8, v8, 0x4

    .line 349
    .line 350
    goto/16 :goto_5

    .line 351
    .line 352
    :cond_a
    invoke-virtual {v5, v10}, Ljava/lang/String;->charAt(I)C

    .line 353
    .line 354
    .line 355
    move-result v8

    .line 356
    add-int/lit8 v8, v8, -0x30

    .line 357
    .line 358
    mul-int/lit8 v8, v8, 0x8

    .line 359
    .line 360
    invoke-virtual {v5, v6}, Ljava/lang/String;->charAt(I)C

    .line 361
    .line 362
    .line 363
    move-result v6

    .line 364
    add-int/lit8 v6, v6, -0x30

    .line 365
    .line 366
    add-int v12, v8, v6

    .line 367
    .line 368
    move v8, v9

    .line 369
    goto/16 :goto_5

    .line 370
    .line 371
    :cond_b
    invoke-virtual {v5, v10}, Ljava/lang/String;->charAt(I)C

    .line 372
    .line 373
    .line 374
    move-result v8

    .line 375
    add-int/lit8 v12, v8, -0x30

    .line 376
    .line 377
    :goto_4
    move v8, v6

    .line 378
    goto/16 :goto_5

    .line 379
    .line 380
    :cond_c
    add-int/lit8 v10, v8, 0x5

    .line 381
    .line 382
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 383
    .line 384
    .line 385
    move-result v13

    .line 386
    if-ge v10, v13, :cond_d

    .line 387
    .line 388
    add-int/lit8 v6, v8, 0x2

    .line 389
    .line 390
    invoke-virtual {v5, v6}, Ljava/lang/String;->charAt(I)C

    .line 391
    .line 392
    .line 393
    move-result v6

    .line 394
    const/16 v9, 0x10

    .line 395
    .line 396
    invoke-static {v6, v9}, Ljava/lang/Character;->digit(CI)I

    .line 397
    .line 398
    .line 399
    move-result v6

    .line 400
    mul-int/lit16 v6, v6, 0x1000

    .line 401
    .line 402
    add-int/lit8 v12, v8, 0x3

    .line 403
    .line 404
    invoke-virtual {v5, v12}, Ljava/lang/String;->charAt(I)C

    .line 405
    .line 406
    .line 407
    move-result v12

    .line 408
    invoke-static {v12, v9}, Ljava/lang/Character;->digit(CI)I

    .line 409
    .line 410
    .line 411
    move-result v12

    .line 412
    mul-int/lit16 v12, v12, 0x100

    .line 413
    .line 414
    add-int/2addr v6, v12

    .line 415
    add-int/lit8 v12, v8, 0x4

    .line 416
    .line 417
    invoke-virtual {v5, v12}, Ljava/lang/String;->charAt(I)C

    .line 418
    .line 419
    .line 420
    move-result v12

    .line 421
    invoke-static {v12, v9}, Ljava/lang/Character;->digit(CI)I

    .line 422
    .line 423
    .line 424
    move-result v12

    .line 425
    mul-int/lit8 v12, v12, 0x10

    .line 426
    .line 427
    add-int/2addr v6, v12

    .line 428
    invoke-virtual {v5, v10}, Ljava/lang/String;->charAt(I)C

    .line 429
    .line 430
    .line 431
    move-result v10

    .line 432
    invoke-static {v10, v9}, Ljava/lang/Character;->digit(CI)I

    .line 433
    .line 434
    .line 435
    move-result v10

    .line 436
    add-int v12, v6, v10

    .line 437
    .line 438
    add-int/lit8 v8, v8, 0x6

    .line 439
    .line 440
    goto :goto_5

    .line 441
    :cond_d
    iget-object v10, v0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 442
    .line 443
    new-instance v13, Ljava/lang/StringBuffer;

    .line 444
    .line 445
    invoke-direct {v13, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 446
    .line 447
    .line 448
    invoke-virtual {v13, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 449
    .line 450
    .line 451
    invoke-virtual {v13, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 452
    .line 453
    .line 454
    invoke-virtual {v5, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 455
    .line 456
    .line 457
    move-result-object v6

    .line 458
    invoke-virtual {v13, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 459
    .line 460
    .line 461
    invoke-virtual {v13, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 462
    .line 463
    .line 464
    invoke-virtual {v13}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v6

    .line 468
    invoke-virtual {v10, v6}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 469
    .line 470
    .line 471
    goto :goto_5

    .line 472
    :cond_e
    add-int/lit8 v8, v8, 0x2

    .line 473
    .line 474
    const/16 v12, 0x9

    .line 475
    .line 476
    goto :goto_5

    .line 477
    :cond_f
    add-int/lit8 v8, v8, 0x2

    .line 478
    .line 479
    const/16 v12, 0x8

    .line 480
    .line 481
    goto :goto_5

    .line 482
    :cond_10
    add-int/lit8 v8, v8, 0x2

    .line 483
    .line 484
    const/4 v12, 0x7

    .line 485
    goto :goto_5

    .line 486
    :cond_11
    add-int/lit8 v8, v8, 0x2

    .line 487
    .line 488
    const/16 v12, 0xd

    .line 489
    .line 490
    goto :goto_5

    .line 491
    :cond_12
    add-int/lit8 v8, v8, 0x2

    .line 492
    .line 493
    const/16 v12, 0xa

    .line 494
    .line 495
    goto :goto_5

    .line 496
    :cond_13
    add-int/lit8 v8, v8, 0x2

    .line 497
    .line 498
    const/16 v12, 0xc

    .line 499
    .line 500
    goto :goto_5

    .line 501
    :cond_14
    invoke-virtual {v5, v10}, Ljava/lang/String;->charAt(I)C

    .line 502
    .line 503
    .line 504
    move-result v12

    .line 505
    add-int/lit8 v8, v8, 0x2

    .line 506
    .line 507
    goto :goto_5

    .line 508
    :cond_15
    add-int/lit8 v6, v8, 0x1

    .line 509
    .line 510
    invoke-virtual {v5, v8}, Ljava/lang/String;->charAt(I)C

    .line 511
    .line 512
    .line 513
    move-result v12

    .line 514
    goto/16 :goto_4

    .line 515
    .line 516
    :goto_5
    iget-object v6, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 517
    .line 518
    instance-of v6, v6, Lantlr/LexerGrammar;

    .line 519
    .line 520
    if-eqz v6, :cond_18

    .line 521
    .line 522
    if-le v12, v7, :cond_18

    .line 523
    .line 524
    const/16 v6, 0x20

    .line 525
    .line 526
    if-gt v6, v12, :cond_16

    .line 527
    .line 528
    const/16 v6, 0x7f

    .line 529
    .line 530
    if-ge v12, v6, :cond_16

    .line 531
    .line 532
    iget-object v6, v0, Lantlr/CodeGenerator;->charFormatter:Lantlr/CharFormatter;

    .line 533
    .line 534
    const/4 v9, 0x1

    .line 535
    invoke-interface {v6, v12, v9}, Lantlr/CharFormatter;->escapeChar(IZ)Ljava/lang/String;

    .line 536
    .line 537
    .line 538
    move-result-object v6

    .line 539
    goto :goto_6

    .line 540
    :cond_16
    new-instance v6, Ljava/lang/StringBuffer;

    .line 541
    .line 542
    const-string v9, "0x"

    .line 543
    .line 544
    invoke-direct {v6, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 545
    .line 546
    .line 547
    const/16 v9, 0x10

    .line 548
    .line 549
    invoke-static {v12, v9}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 550
    .line 551
    .line 552
    move-result-object v9

    .line 553
    invoke-virtual {v6, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 554
    .line 555
    .line 556
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 557
    .line 558
    .line 559
    move-result-object v6

    .line 560
    :goto_6
    iget-object v9, v0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 561
    .line 562
    new-instance v10, Ljava/lang/StringBuffer;

    .line 563
    .line 564
    const-string v13, "Character out of range in "

    .line 565
    .line 566
    invoke-direct {v10, v13}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 567
    .line 568
    .line 569
    if-eqz p2, :cond_17

    .line 570
    .line 571
    const-string v13, "char literal"

    .line 572
    .line 573
    goto :goto_7

    .line 574
    :cond_17
    const-string v13, "string constant"

    .line 575
    .line 576
    :goto_7
    invoke-virtual {v10, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 577
    .line 578
    .line 579
    const-string v13, ": \'"

    .line 580
    .line 581
    invoke-virtual {v10, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 582
    .line 583
    .line 584
    invoke-virtual {v10, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 585
    .line 586
    .line 587
    invoke-virtual {v10, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 588
    .line 589
    .line 590
    invoke-virtual {v10}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 591
    .line 592
    .line 593
    move-result-object v10

    .line 594
    invoke-virtual {v9, v10}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 595
    .line 596
    .line 597
    iget-object v9, v0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 598
    .line 599
    new-instance v10, Ljava/lang/StringBuffer;

    .line 600
    .line 601
    const-string v13, "Vocabulary size: "

    .line 602
    .line 603
    invoke-direct {v10, v13}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 604
    .line 605
    .line 606
    invoke-virtual {v10, v7}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 607
    .line 608
    .line 609
    const-string v13, " Character "

    .line 610
    .line 611
    invoke-virtual {v10, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 612
    .line 613
    .line 614
    invoke-virtual {v10, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 615
    .line 616
    .line 617
    invoke-virtual {v10}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 618
    .line 619
    .line 620
    move-result-object v6

    .line 621
    invoke-virtual {v9, v6}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 622
    .line 623
    .line 624
    :cond_18
    if-eqz p2, :cond_1c

    .line 625
    .line 626
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 627
    .line 628
    .line 629
    move-result v2

    .line 630
    if-eq v8, v2, :cond_19

    .line 631
    .line 632
    iget-object v2, v0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 633
    .line 634
    new-instance v6, Ljava/lang/StringBuffer;

    .line 635
    .line 636
    const-string v9, "Invalid char literal: \'"

    .line 637
    .line 638
    invoke-direct {v6, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 639
    .line 640
    .line 641
    invoke-virtual {v6, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 642
    .line 643
    .line 644
    invoke-virtual {v6, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 645
    .line 646
    .line 647
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 648
    .line 649
    .line 650
    move-result-object v6

    .line 651
    invoke-virtual {v2, v6}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 652
    .line 653
    .line 654
    :cond_19
    const/16 v6, 0xff

    .line 655
    .line 656
    if-gt v7, v6, :cond_1b

    .line 657
    .line 658
    if-gt v12, v6, :cond_1a

    .line 659
    .line 660
    and-int/lit16 v2, v12, 0x80

    .line 661
    .line 662
    if-eqz v2, :cond_1a

    .line 663
    .line 664
    new-instance v2, Ljava/lang/StringBuffer;

    .line 665
    .line 666
    const-string v9, "static_cast<unsigned char>(\'"

    .line 667
    .line 668
    invoke-direct {v2, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 669
    .line 670
    .line 671
    iget-object v9, v0, Lantlr/CodeGenerator;->charFormatter:Lantlr/CharFormatter;

    .line 672
    .line 673
    const/4 v10, 0x1

    .line 674
    invoke-interface {v9, v12, v10}, Lantlr/CharFormatter;->escapeChar(IZ)Ljava/lang/String;

    .line 675
    .line 676
    .line 677
    move-result-object v9

    .line 678
    invoke-virtual {v2, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 679
    .line 680
    .line 681
    const-string v9, "\')"

    .line 682
    .line 683
    invoke-virtual {v2, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 684
    .line 685
    .line 686
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 687
    .line 688
    .line 689
    move-result-object v2

    .line 690
    :goto_8
    const/4 v6, 0x1

    .line 691
    const/16 v9, 0xff

    .line 692
    .line 693
    goto/16 :goto_2

    .line 694
    .line 695
    :cond_1a
    const/4 v10, 0x1

    .line 696
    new-instance v2, Ljava/lang/StringBuffer;

    .line 697
    .line 698
    invoke-direct {v2, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 699
    .line 700
    .line 701
    iget-object v9, v0, Lantlr/CodeGenerator;->charFormatter:Lantlr/CharFormatter;

    .line 702
    .line 703
    invoke-interface {v9, v12, v10}, Lantlr/CharFormatter;->escapeChar(IZ)Ljava/lang/String;

    .line 704
    .line 705
    .line 706
    move-result-object v9

    .line 707
    invoke-virtual {v2, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 708
    .line 709
    .line 710
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 711
    .line 712
    .line 713
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 714
    .line 715
    .line 716
    move-result-object v2

    .line 717
    goto :goto_8

    .line 718
    :cond_1b
    const/4 v10, 0x1

    .line 719
    new-instance v2, Ljava/lang/StringBuffer;

    .line 720
    .line 721
    const-string v9, "L\'"

    .line 722
    .line 723
    invoke-direct {v2, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 724
    .line 725
    .line 726
    iget-object v9, v0, Lantlr/CodeGenerator;->charFormatter:Lantlr/CharFormatter;

    .line 727
    .line 728
    invoke-interface {v9, v12, v10}, Lantlr/CharFormatter;->escapeChar(IZ)Ljava/lang/String;

    .line 729
    .line 730
    .line 731
    move-result-object v9

    .line 732
    invoke-virtual {v2, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 733
    .line 734
    .line 735
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 736
    .line 737
    .line 738
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 739
    .line 740
    .line 741
    move-result-object v2

    .line 742
    goto :goto_8

    .line 743
    :cond_1c
    const/16 v6, 0xff

    .line 744
    .line 745
    const/4 v10, 0x1

    .line 746
    new-instance v9, Ljava/lang/StringBuffer;

    .line 747
    .line 748
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 749
    .line 750
    .line 751
    move-result-object v2

    .line 752
    invoke-direct {v9, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 753
    .line 754
    .line 755
    iget-object v2, v0, Lantlr/CodeGenerator;->charFormatter:Lantlr/CharFormatter;

    .line 756
    .line 757
    invoke-interface {v2, v12, v10}, Lantlr/CharFormatter;->escapeChar(IZ)Ljava/lang/String;

    .line 758
    .line 759
    .line 760
    move-result-object v2

    .line 761
    invoke-virtual {v9, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 762
    .line 763
    .line 764
    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 765
    .line 766
    .line 767
    move-result-object v2

    .line 768
    goto :goto_8

    .line 769
    :pswitch_data_0
    .packed-switch 0x30
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method private fixNameSpaceOption(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "\""

    .line 2
    .line 3
    invoke-static {p1, v0, v0}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x2

    .line 12
    if-le v0, v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    sub-int/2addr v0, v1

    .line 19
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "::"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    new-instance v0, Ljava/lang/StringBuffer;

    .line 36
    .line 37
    invoke-direct {v0, p1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    :cond_0
    return-object p1
.end method

.method private genBlockFinish(Lantlr/CppBlockFinishingInfo;Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-boolean v0, p1, Lantlr/CppBlockFinishingInfo;->needAnErrorClause:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-boolean v0, p1, Lantlr/CppBlockFinishingInfo;->generatedAnIf:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-boolean v1, p1, Lantlr/CppBlockFinishingInfo;->generatedSwitch:Z

    .line 10
    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    :cond_0
    if-eqz v0, :cond_1

    .line 14
    .line 15
    const-string v0, "else {"

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const-string v0, "{"

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 27
    .line 28
    add-int/lit8 v0, v0, 0x1

    .line 29
    .line 30
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 31
    .line 32
    invoke-virtual {p0, p2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 36
    .line 37
    add-int/lit8 p2, p2, -0x1

    .line 38
    .line 39
    iput p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 40
    .line 41
    const-string p2, "}"

    .line 42
    .line 43
    invoke-virtual {p0, p2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :cond_2
    iget-object p1, p1, Lantlr/CppBlockFinishingInfo;->postscript:Ljava/lang/String;

    .line 47
    .line 48
    if-eqz p1, :cond_3

    .line 49
    .line 50
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_3
    return-void
.end method

.method private genElementAST(Lantlr/AlternativeElement;)V
    .locals 13

    .line 1
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    instance-of v1, v0, Lantlr/TreeWalkerGrammar;

    .line 4
    .line 5
    const-string v2, " "

    .line 6
    .line 7
    const-string v3, "_AST"

    .line 8
    .line 9
    const-string v4, "tmp"

    .line 10
    .line 11
    const-string v5, "_in = "

    .line 12
    .line 13
    const-string v6, ";"

    .line 14
    .line 15
    const/4 v7, 0x1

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
    iget-object v0, p0, Lantlr/CppCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 29
    .line 30
    new-instance v1, Ljava/lang/StringBuffer;

    .line 31
    .line 32
    invoke-direct {v1, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget v4, p0, Lantlr/CppCodeGenerator;->astVarNumber:I

    .line 36
    .line 37
    invoke-virtual {v1, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iget v3, p0, Lantlr/CppCodeGenerator;->astVarNumber:I

    .line 48
    .line 49
    add-int/2addr v3, v7

    .line 50
    iput v3, p0, Lantlr/CppCodeGenerator;->astVarNumber:I

    .line 51
    .line 52
    invoke-direct {p0, p1, v1}, Lantlr/CppCodeGenerator;->mapTreeVariable(Lantlr/AlternativeElement;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    new-instance p1, Ljava/lang/StringBuffer;

    .line 56
    .line 57
    iget-object v3, p0, Lantlr/CppCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 58
    .line 59
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-direct {p1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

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
    if-eqz v0, :cond_17

    .line 92
    .line 93
    iget v0, p0, Lantlr/CppCodeGenerator;->syntacticPredLevel:I

    .line 94
    .line 95
    if-nez v0, :cond_17

    .line 96
    .line 97
    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->genAST:Z

    .line 98
    .line 99
    const/4 v1, 0x0

    .line 100
    const/4 v8, 0x3

    .line 101
    if-eqz v0, :cond_3

    .line 102
    .line 103
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    if-nez v0, :cond_2

    .line 108
    .line 109
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-eq v0, v8, :cond_3

    .line 114
    .line 115
    :cond_2
    const/4 v0, 0x1

    .line 116
    goto :goto_0

    .line 117
    :cond_3
    const/4 v0, 0x0

    .line 118
    :goto_0
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 119
    .line 120
    .line 121
    move-result v9

    .line 122
    if-eq v9, v8, :cond_4

    .line 123
    .line 124
    instance-of v8, p1, Lantlr/TokenRefElement;

    .line 125
    .line 126
    if-eqz v8, :cond_4

    .line 127
    .line 128
    const/4 v0, 0x1

    .line 129
    :cond_4
    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 130
    .line 131
    iget-boolean v8, v8, Lantlr/Grammar;->hasSyntacticPredicate:Z

    .line 132
    .line 133
    if-eqz v8, :cond_5

    .line 134
    .line 135
    if-eqz v0, :cond_5

    .line 136
    .line 137
    const/4 v1, 0x1

    .line 138
    :cond_5
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v8

    .line 142
    if-eqz v8, :cond_6

    .line 143
    .line 144
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v8

    .line 152
    goto :goto_1

    .line 153
    :cond_6
    iget-object v8, p0, Lantlr/CppCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 154
    .line 155
    new-instance v9, Ljava/lang/StringBuffer;

    .line 156
    .line 157
    invoke-direct {v9, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    iget v4, p0, Lantlr/CppCodeGenerator;->astVarNumber:I

    .line 161
    .line 162
    invoke-virtual {v9, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 163
    .line 164
    .line 165
    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    iget v9, p0, Lantlr/CppCodeGenerator;->astVarNumber:I

    .line 170
    .line 171
    add-int/2addr v9, v7

    .line 172
    iput v9, p0, Lantlr/CppCodeGenerator;->astVarNumber:I

    .line 173
    .line 174
    move-object v12, v8

    .line 175
    move-object v8, v4

    .line 176
    move-object v4, v12

    .line 177
    :goto_1
    if-eqz v0, :cond_9

    .line 178
    .line 179
    instance-of v9, p1, Lantlr/GrammarAtom;

    .line 180
    .line 181
    if-eqz v9, :cond_8

    .line 182
    .line 183
    move-object v9, p1

    .line 184
    check-cast v9, Lantlr/GrammarAtom;

    .line 185
    .line 186
    invoke-virtual {v9}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v10

    .line 190
    if-eqz v10, :cond_7

    .line 191
    .line 192
    new-instance v10, Ljava/lang/StringBuffer;

    .line 193
    .line 194
    const-string v11, "Ref"

    .line 195
    .line 196
    invoke-direct {v10, v11}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v9}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v9

    .line 203
    invoke-virtual {v10, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 204
    .line 205
    .line 206
    invoke-virtual {v10}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v9

    .line 210
    invoke-virtual {p0, p1, v8, v9}, Lantlr/CppCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    goto :goto_2

    .line 214
    :cond_7
    iget-object v9, p0, Lantlr/CppCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 215
    .line 216
    invoke-virtual {p0, p1, v8, v9}, Lantlr/CppCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    goto :goto_2

    .line 220
    :cond_8
    iget-object v9, p0, Lantlr/CppCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 221
    .line 222
    invoke-virtual {p0, p1, v8, v9}, Lantlr/CppCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    :cond_9
    :goto_2
    new-instance v9, Ljava/lang/StringBuffer;

    .line 226
    .line 227
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v8

    .line 231
    invoke-direct {v9, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v9, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 235
    .line 236
    .line 237
    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v3

    .line 241
    invoke-direct {p0, p1, v3}, Lantlr/CppCodeGenerator;->mapTreeVariable(Lantlr/AlternativeElement;Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 245
    .line 246
    instance-of v8, v8, Lantlr/TreeWalkerGrammar;

    .line 247
    .line 248
    if-eqz v8, :cond_a

    .line 249
    .line 250
    new-instance v8, Ljava/lang/StringBuffer;

    .line 251
    .line 252
    iget-object v9, p0, Lantlr/CppCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 253
    .line 254
    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v9

    .line 258
    invoke-direct {v8, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v8, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 262
    .line 263
    .line 264
    invoke-virtual {v8, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 265
    .line 266
    .line 267
    invoke-virtual {v8, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 268
    .line 269
    .line 270
    iget-object v2, p0, Lantlr/CppCodeGenerator;->labeledElementASTInit:Ljava/lang/String;

    .line 271
    .line 272
    invoke-virtual {v8, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 273
    .line 274
    .line 275
    invoke-virtual {v8, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 276
    .line 277
    .line 278
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v2

    .line 282
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    :cond_a
    if-eqz v1, :cond_b

    .line 286
    .line 287
    const-string v2, "if ( inputState->guessing == 0 ) {"

    .line 288
    .line 289
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 293
    .line 294
    add-int/2addr v2, v7

    .line 295
    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 296
    .line 297
    :cond_b
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v2

    .line 301
    const-string v8, " = "

    .line 302
    .line 303
    if-eqz v2, :cond_d

    .line 304
    .line 305
    instance-of v2, p1, Lantlr/GrammarAtom;

    .line 306
    .line 307
    if-eqz v2, :cond_c

    .line 308
    .line 309
    new-instance v2, Ljava/lang/StringBuffer;

    .line 310
    .line 311
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v9

    .line 315
    invoke-direct {v2, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v2, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 319
    .line 320
    .line 321
    move-object v9, p1

    .line 322
    check-cast v9, Lantlr/GrammarAtom;

    .line 323
    .line 324
    invoke-virtual {p0, v9, v4}, Lantlr/CppCodeGenerator;->getASTCreateString(Lantlr/GrammarAtom;Ljava/lang/String;)Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v4

    .line 328
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 329
    .line 330
    .line 331
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 332
    .line 333
    .line 334
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    goto :goto_3

    .line 342
    :cond_c
    new-instance v2, Ljava/lang/StringBuffer;

    .line 343
    .line 344
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v9

    .line 348
    invoke-direct {v2, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    invoke-virtual {v2, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 352
    .line 353
    .line 354
    invoke-virtual {p0, v4}, Lantlr/CppCodeGenerator;->getASTCreateString(Ljava/lang/String;)Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v4

    .line 358
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 359
    .line 360
    .line 361
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 362
    .line 363
    .line 364
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    :cond_d
    :goto_3
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v2

    .line 375
    if-nez v2, :cond_f

    .line 376
    .line 377
    if-eqz v0, :cond_f

    .line 378
    .line 379
    iget-object v0, p0, Lantlr/CppCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 380
    .line 381
    instance-of v2, p1, Lantlr/GrammarAtom;

    .line 382
    .line 383
    if-eqz v2, :cond_e

    .line 384
    .line 385
    new-instance v2, Ljava/lang/StringBuffer;

    .line 386
    .line 387
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v4

    .line 391
    invoke-direct {v2, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v2, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 395
    .line 396
    .line 397
    move-object v4, p1

    .line 398
    check-cast v4, Lantlr/GrammarAtom;

    .line 399
    .line 400
    invoke-virtual {p0, v4, v0}, Lantlr/CppCodeGenerator;->getASTCreateString(Lantlr/GrammarAtom;Ljava/lang/String;)Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v4

    .line 404
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 405
    .line 406
    .line 407
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 408
    .line 409
    .line 410
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v2

    .line 414
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 415
    .line 416
    .line 417
    goto :goto_4

    .line 418
    :cond_e
    new-instance v2, Ljava/lang/StringBuffer;

    .line 419
    .line 420
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v4

    .line 424
    invoke-direct {v2, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 425
    .line 426
    .line 427
    invoke-virtual {v2, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 428
    .line 429
    .line 430
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->getASTCreateString(Ljava/lang/String;)Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v4

    .line 434
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 435
    .line 436
    .line 437
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 438
    .line 439
    .line 440
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v2

    .line 444
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 445
    .line 446
    .line 447
    :goto_4
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 448
    .line 449
    instance-of v2, v2, Lantlr/TreeWalkerGrammar;

    .line 450
    .line 451
    if-eqz v2, :cond_f

    .line 452
    .line 453
    new-instance v2, Ljava/lang/StringBuffer;

    .line 454
    .line 455
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v4

    .line 459
    invoke-direct {v2, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 460
    .line 461
    .line 462
    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 463
    .line 464
    .line 465
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 466
    .line 467
    .line 468
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 469
    .line 470
    .line 471
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object v0

    .line 475
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 476
    .line 477
    .line 478
    :cond_f
    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->genAST:Z

    .line 479
    .line 480
    if-eqz v0, :cond_16

    .line 481
    .line 482
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 483
    .line 484
    .line 485
    move-result v0

    .line 486
    const-string v2, "));"

    .line 487
    .line 488
    const-string v4, "RefAST("

    .line 489
    .line 490
    const-string v5, ");"

    .line 491
    .line 492
    if-eq v0, v7, :cond_13

    .line 493
    .line 494
    const/4 v6, 0x2

    .line 495
    if-eq v0, v6, :cond_10

    .line 496
    .line 497
    goto/16 :goto_7

    .line 498
    .line 499
    :cond_10
    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->usingCustomAST:Z

    .line 500
    .line 501
    const-string v6, "astFactory->makeASTRoot(currentAST, "

    .line 502
    .line 503
    if-nez v0, :cond_12

    .line 504
    .line 505
    instance-of v0, p1, Lantlr/GrammarAtom;

    .line 506
    .line 507
    if-eqz v0, :cond_11

    .line 508
    .line 509
    check-cast p1, Lantlr/GrammarAtom;

    .line 510
    .line 511
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object p1

    .line 515
    if-eqz p1, :cond_11

    .line 516
    .line 517
    goto :goto_5

    .line 518
    :cond_11
    new-instance p1, Ljava/lang/StringBuffer;

    .line 519
    .line 520
    invoke-direct {p1, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 521
    .line 522
    .line 523
    invoke-virtual {p1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 524
    .line 525
    .line 526
    invoke-virtual {p1, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 527
    .line 528
    .line 529
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 530
    .line 531
    .line 532
    move-result-object p1

    .line 533
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 534
    .line 535
    .line 536
    goto :goto_7

    .line 537
    :cond_12
    :goto_5
    new-instance p1, Ljava/lang/StringBuffer;

    .line 538
    .line 539
    invoke-direct {p1, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 540
    .line 541
    .line 542
    sget-object v0, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 543
    .line 544
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 545
    .line 546
    .line 547
    invoke-virtual {p1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 548
    .line 549
    .line 550
    invoke-virtual {p1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 551
    .line 552
    .line 553
    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 554
    .line 555
    .line 556
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 557
    .line 558
    .line 559
    move-result-object p1

    .line 560
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 561
    .line 562
    .line 563
    goto :goto_7

    .line 564
    :cond_13
    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->usingCustomAST:Z

    .line 565
    .line 566
    const-string v6, "astFactory->addASTChild(currentAST, "

    .line 567
    .line 568
    if-nez v0, :cond_15

    .line 569
    .line 570
    instance-of v0, p1, Lantlr/GrammarAtom;

    .line 571
    .line 572
    if-eqz v0, :cond_14

    .line 573
    .line 574
    check-cast p1, Lantlr/GrammarAtom;

    .line 575
    .line 576
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    .line 577
    .line 578
    .line 579
    move-result-object p1

    .line 580
    if-eqz p1, :cond_14

    .line 581
    .line 582
    goto :goto_6

    .line 583
    :cond_14
    new-instance p1, Ljava/lang/StringBuffer;

    .line 584
    .line 585
    invoke-direct {p1, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 586
    .line 587
    .line 588
    invoke-virtual {p1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 589
    .line 590
    .line 591
    invoke-virtual {p1, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 592
    .line 593
    .line 594
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 595
    .line 596
    .line 597
    move-result-object p1

    .line 598
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 599
    .line 600
    .line 601
    goto :goto_7

    .line 602
    :cond_15
    :goto_6
    new-instance p1, Ljava/lang/StringBuffer;

    .line 603
    .line 604
    invoke-direct {p1, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 605
    .line 606
    .line 607
    sget-object v0, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 608
    .line 609
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 610
    .line 611
    .line 612
    invoke-virtual {p1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 613
    .line 614
    .line 615
    invoke-virtual {p1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 616
    .line 617
    .line 618
    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 619
    .line 620
    .line 621
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 622
    .line 623
    .line 624
    move-result-object p1

    .line 625
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 626
    .line 627
    .line 628
    :cond_16
    :goto_7
    if-eqz v1, :cond_17

    .line 629
    .line 630
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 631
    .line 632
    sub-int/2addr p1, v7

    .line 633
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 634
    .line 635
    const-string p1, "}"

    .line 636
    .line 637
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 638
    .line 639
    .line 640
    :cond_17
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
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-direct {p0, p1}, Lantlr/CppCodeGenerator;->genErrorHandler(Lantlr/ExceptionSpec;)V

    .line 61
    .line 62
    .line 63
    :cond_3
    return-void
.end method

.method private genErrorHandler(Lantlr/ExceptionSpec;)V
    .locals 5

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
    const-string v3, ") {"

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
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 48
    .line 49
    add-int/lit8 v2, v2, 0x1

    .line 50
    .line 51
    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 52
    .line 53
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 54
    .line 55
    iget-boolean v2, v2, Lantlr/Grammar;->hasSyntacticPredicate:Z

    .line 56
    .line 57
    if-eqz v2, :cond_1

    .line 58
    .line 59
    const-string v2, "if (inputState->guessing==0) {"

    .line 60
    .line 61
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 65
    .line 66
    add-int/lit8 v2, v2, 0x1

    .line 67
    .line 68
    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 69
    .line 70
    :cond_1
    new-instance v2, Lantlr/ActionTransInfo;

    .line 71
    .line 72
    invoke-direct {v2}, Lantlr/ActionTransInfo;-><init>()V

    .line 73
    .line 74
    .line 75
    iget-object v3, v1, Lantlr/ExceptionHandler;->action:Lantlr/Token;

    .line 76
    .line 77
    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->genLineNo(Lantlr/Token;)V

    .line 78
    .line 79
    .line 80
    iget-object v3, v1, Lantlr/ExceptionHandler;->action:Lantlr/Token;

    .line 81
    .line 82
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    iget-object v1, v1, Lantlr/ExceptionHandler;->action:Lantlr/Token;

    .line 87
    .line 88
    invoke-virtual {v1}, Lantlr/Token;->getLine()I

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    iget-object v4, p0, Lantlr/CppCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 93
    .line 94
    invoke-virtual {p0, v3, v1, v4, v2}, Lantlr/CppCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->printAction(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0}, Lantlr/CppCodeGenerator;->genLineNo2()V

    .line 102
    .line 103
    .line 104
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 105
    .line 106
    iget-boolean v1, v1, Lantlr/Grammar;->hasSyntacticPredicate:Z

    .line 107
    .line 108
    const-string v2, "}"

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
    const-string v1, "} else {"

    .line 119
    .line 120
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 124
    .line 125
    add-int/lit8 v1, v1, 0x1

    .line 126
    .line 127
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 128
    .line 129
    const-string v1, "throw;"

    .line 130
    .line 131
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 135
    .line 136
    add-int/lit8 v1, v1, -0x1

    .line 137
    .line 138
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 139
    .line 140
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    :cond_2
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 144
    .line 145
    add-int/lit8 v1, v1, -0x1

    .line 146
    .line 147
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 148
    .line 149
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    add-int/lit8 v0, v0, 0x1

    .line 153
    .line 154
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
    const-string p1, "try { // for error handling"

    .line 50
    .line 51
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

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
    const-string v0, "_ttype = testLiteralsTable(_ttype);"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private genLiteralsTestForPartialToken()V
    .locals 1

    .line 1
    const-string v0, "_ttype = testLiteralsTable(text.substr(_begin, text.length()-_begin),_ttype);"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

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
    invoke-direct {p0, v1}, Lantlr/CppCodeGenerator;->mangleLiteral(Ljava/lang/String;)Ljava/lang/String;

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
    const-string p1, "EOF"

    .line 65
    .line 66
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    if-eqz p1, :cond_5

    .line 71
    .line 72
    new-instance p1, Ljava/lang/StringBuffer;

    .line 73
    .line 74
    sget-object v0, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 75
    .line 76
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    const-string v0, "Token::EOF_TYPE"

    .line 84
    .line 85
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    goto :goto_0

    .line 93
    :cond_5
    move-object p1, v1

    .line 94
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
    const-string p1, "_t->getType()"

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
    invoke-direct {p0, p1, p2}, Lantlr/CppCodeGenerator;->mapTreeVariable(Lantlr/AlternativeElement;Ljava/lang/String;)V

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
    iget-object v0, p0, Lantlr/CppCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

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
    iget-object p2, p0, Lantlr/CppCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 49
    .line 50
    invoke-virtual {p2, p1}, Ljava/util/Hashtable;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    iget-object p2, p0, Lantlr/CppCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 54
    .line 55
    sget-object v0, Lantlr/CppCodeGenerator;->NONUNIQUE:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {p2, p1, v0}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    iget-object v0, p0, Lantlr/CppCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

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
    .locals 12

    .line 1
    instance-of v0, p1, Lantlr/ParserGrammar;

    .line 2
    .line 3
    const-string v1, "\""

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    instance-of v2, p1, Lantlr/LexerGrammar;

    .line 8
    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    instance-of v2, p1, Lantlr/TreeWalkerGrammar;

    .line 12
    .line 13
    if-eqz v2, :cond_b

    .line 14
    .line 15
    :cond_0
    iget-object v2, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 16
    .line 17
    iget-object v3, v2, Lantlr/Tool;->nameSpace:Lantlr/NameSpace;

    .line 18
    .line 19
    if-eqz v3, :cond_1

    .line 20
    .line 21
    sput-object v3, Lantlr/CppCodeGenerator;->nameSpace:Lantlr/NameSpace;

    .line 22
    .line 23
    :cond_1
    iget-object v2, v2, Lantlr/Tool;->namespaceStd:Ljava/lang/String;

    .line 24
    .line 25
    if-eqz v2, :cond_2

    .line 26
    .line 27
    invoke-direct {p0, v2}, Lantlr/CppCodeGenerator;->fixNameSpaceOption(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    sput-object v2, Lantlr/CppCodeGenerator;->namespaceStd:Ljava/lang/String;

    .line 32
    .line 33
    :cond_2
    iget-object v2, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 34
    .line 35
    iget-object v2, v2, Lantlr/Tool;->namespaceAntlr:Ljava/lang/String;

    .line 36
    .line 37
    if-eqz v2, :cond_3

    .line 38
    .line 39
    invoke-direct {p0, v2}, Lantlr/CppCodeGenerator;->fixNameSpaceOption(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    sput-object v2, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 44
    .line 45
    :cond_3
    iget-object v2, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 46
    .line 47
    iget-boolean v2, v2, Lantlr/Tool;->genHashLines:Z

    .line 48
    .line 49
    iput-boolean v2, p0, Lantlr/CppCodeGenerator;->genHashLines:Z

    .line 50
    .line 51
    const-string v2, "namespace"

    .line 52
    .line 53
    invoke-virtual {p1, v2}, Lantlr/Grammar;->hasOption(Ljava/lang/String;)Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-eqz v3, :cond_4

    .line 58
    .line 59
    invoke-virtual {p1, v2}, Lantlr/Grammar;->getOption(Ljava/lang/String;)Lantlr/Token;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    if-eqz v2, :cond_4

    .line 64
    .line 65
    new-instance v3, Lantlr/NameSpace;

    .line 66
    .line 67
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-direct {v3, v2}, Lantlr/NameSpace;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    sput-object v3, Lantlr/CppCodeGenerator;->nameSpace:Lantlr/NameSpace;

    .line 75
    .line 76
    :cond_4
    const-string v2, "namespaceAntlr"

    .line 77
    .line 78
    invoke-virtual {p1, v2}, Lantlr/Grammar;->hasOption(Ljava/lang/String;)Z

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    const-string v4, "::"

    .line 83
    .line 84
    const/4 v5, 0x2

    .line 85
    if-eqz v3, :cond_6

    .line 86
    .line 87
    invoke-virtual {p1, v2}, Lantlr/Grammar;->getOption(Ljava/lang/String;)Lantlr/Token;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    if-eqz v2, :cond_6

    .line 92
    .line 93
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    invoke-static {v2, v1, v1}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    if-eqz v2, :cond_6

    .line 102
    .line 103
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    if-le v3, v5, :cond_5

    .line 108
    .line 109
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    sub-int/2addr v3, v5

    .line 114
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    invoke-virtual {v2, v3, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    if-nez v3, :cond_5

    .line 127
    .line 128
    new-instance v3, Ljava/lang/StringBuffer;

    .line 129
    .line 130
    invoke-direct {v3, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    :cond_5
    sput-object v2, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 141
    .line 142
    :cond_6
    const-string v2, "namespaceStd"

    .line 143
    .line 144
    invoke-virtual {p1, v2}, Lantlr/Grammar;->hasOption(Ljava/lang/String;)Z

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    if-eqz v3, :cond_8

    .line 149
    .line 150
    invoke-virtual {p1, v2}, Lantlr/Grammar;->getOption(Ljava/lang/String;)Lantlr/Token;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    if-eqz v2, :cond_8

    .line 155
    .line 156
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    invoke-static {v2, v1, v1}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    if-eqz v2, :cond_8

    .line 165
    .line 166
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 167
    .line 168
    .line 169
    move-result v3

    .line 170
    if-le v3, v5, :cond_7

    .line 171
    .line 172
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 173
    .line 174
    .line 175
    move-result v3

    .line 176
    sub-int/2addr v3, v5

    .line 177
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 178
    .line 179
    .line 180
    move-result v5

    .line 181
    invoke-virtual {v2, v3, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    if-nez v3, :cond_7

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
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    :cond_7
    sput-object v2, Lantlr/CppCodeGenerator;->namespaceStd:Ljava/lang/String;

    .line 204
    .line 205
    :cond_8
    const-string v2, "genHashLines"

    .line 206
    .line 207
    invoke-virtual {p1, v2}, Lantlr/Grammar;->hasOption(Ljava/lang/String;)Z

    .line 208
    .line 209
    .line 210
    move-result v3

    .line 211
    const-string v4, "true"

    .line 212
    .line 213
    if-eqz v3, :cond_9

    .line 214
    .line 215
    invoke-virtual {p1, v2}, Lantlr/Grammar;->getOption(Ljava/lang/String;)Lantlr/Token;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    if-eqz v2, :cond_9

    .line 220
    .line 221
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    invoke-static {v2, v1, v1}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v2

    .line 233
    iput-boolean v2, p0, Lantlr/CppCodeGenerator;->genHashLines:Z

    .line 234
    .line 235
    :cond_9
    iget-object v2, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 236
    .line 237
    iget-boolean v2, v2, Lantlr/Tool;->noConstructors:Z

    .line 238
    .line 239
    iput-boolean v2, p0, Lantlr/CppCodeGenerator;->noConstructors:Z

    .line 240
    .line 241
    const-string v2, "noConstructors"

    .line 242
    .line 243
    invoke-virtual {p1, v2}, Lantlr/Grammar;->hasOption(Ljava/lang/String;)Z

    .line 244
    .line 245
    .line 246
    move-result v3

    .line 247
    if-eqz v3, :cond_b

    .line 248
    .line 249
    invoke-virtual {p1, v2}, Lantlr/Grammar;->getOption(Ljava/lang/String;)Lantlr/Token;

    .line 250
    .line 251
    .line 252
    move-result-object v2

    .line 253
    if-eqz v2, :cond_a

    .line 254
    .line 255
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-result v3

    .line 263
    if-nez v3, :cond_a

    .line 264
    .line 265
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v3

    .line 269
    const-string v5, "false"

    .line 270
    .line 271
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result v3

    .line 275
    if-nez v3, :cond_a

    .line 276
    .line 277
    iget-object v3, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 278
    .line 279
    invoke-virtual {v3}, Lantlr/Tool;->getGrammarFile()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v5

    .line 283
    invoke-virtual {v2}, Lantlr/Token;->getLine()I

    .line 284
    .line 285
    .line 286
    move-result v6

    .line 287
    invoke-virtual {v2}, Lantlr/Token;->getColumn()I

    .line 288
    .line 289
    .line 290
    move-result v7

    .line 291
    const-string v8, "noConstructors option must be true or false"

    .line 292
    .line 293
    invoke-virtual {v3, v8, v5, v6, v7}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 294
    .line 295
    .line 296
    :cond_a
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v2

    .line 300
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    move-result v2

    .line 304
    iput-boolean v2, p0, Lantlr/CppCodeGenerator;->noConstructors:Z

    .line 305
    .line 306
    :cond_b
    const-string v2, "nullAST)"

    .line 307
    .line 308
    const-string v3, "("

    .line 309
    .line 310
    const/4 v4, 0x1

    .line 311
    const-string v5, "RecognitionException"

    .line 312
    .line 313
    const-string v6, "nullAST"

    .line 314
    .line 315
    const-string v7, "throw "

    .line 316
    .line 317
    const-string v8, "RefAST"

    .line 318
    .line 319
    const-string v9, ""

    .line 320
    .line 321
    const-string v10, "ASTLabelType"

    .line 322
    .line 323
    if-eqz v0, :cond_d

    .line 324
    .line 325
    new-instance v0, Ljava/lang/StringBuffer;

    .line 326
    .line 327
    sget-object v11, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 328
    .line 329
    invoke-static {v11}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v11

    .line 333
    invoke-direct {v0, v11}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v0, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 337
    .line 338
    .line 339
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    iput-object v0, p0, Lantlr/CppCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 344
    .line 345
    new-instance v0, Ljava/lang/StringBuffer;

    .line 346
    .line 347
    sget-object v8, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 348
    .line 349
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v8

    .line 353
    invoke-direct {v0, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v0, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 357
    .line 358
    .line 359
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    iput-object v0, p0, Lantlr/CppCodeGenerator;->labeledElementASTInit:Ljava/lang/String;

    .line 364
    .line 365
    invoke-virtual {p1, v10}, Lantlr/Grammar;->hasOption(Ljava/lang/String;)Z

    .line 366
    .line 367
    .line 368
    move-result v0

    .line 369
    if-eqz v0, :cond_c

    .line 370
    .line 371
    invoke-virtual {p1, v10}, Lantlr/Grammar;->getOption(Ljava/lang/String;)Lantlr/Token;

    .line 372
    .line 373
    .line 374
    move-result-object p1

    .line 375
    if-eqz p1, :cond_c

    .line 376
    .line 377
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object p1

    .line 381
    invoke-static {p1, v1, v1}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object p1

    .line 385
    if-eqz p1, :cond_c

    .line 386
    .line 387
    iput-boolean v4, p0, Lantlr/CppCodeGenerator;->usingCustomAST:Z

    .line 388
    .line 389
    iput-object p1, p0, Lantlr/CppCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 390
    .line 391
    new-instance v0, Ljava/lang/StringBuffer;

    .line 392
    .line 393
    invoke-direct {v0, p1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 394
    .line 395
    .line 396
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 397
    .line 398
    .line 399
    sget-object p1, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 400
    .line 401
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 402
    .line 403
    .line 404
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 405
    .line 406
    .line 407
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object p1

    .line 411
    iput-object p1, p0, Lantlr/CppCodeGenerator;->labeledElementASTInit:Ljava/lang/String;

    .line 412
    .line 413
    :cond_c
    new-instance p1, Ljava/lang/StringBuffer;

    .line 414
    .line 415
    sget-object v0, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 416
    .line 417
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    const-string v0, "RefToken "

    .line 425
    .line 426
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 427
    .line 428
    .line 429
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object p1

    .line 433
    iput-object p1, p0, Lantlr/CppCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 434
    .line 435
    new-instance p1, Ljava/lang/StringBuffer;

    .line 436
    .line 437
    sget-object v0, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 438
    .line 439
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object v0

    .line 443
    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 444
    .line 445
    .line 446
    const-string v0, "nullToken"

    .line 447
    .line 448
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 449
    .line 450
    .line 451
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 452
    .line 453
    .line 454
    move-result-object p1

    .line 455
    iput-object p1, p0, Lantlr/CppCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 456
    .line 457
    iput-object v9, p0, Lantlr/CppCodeGenerator;->commonExtraArgs:Ljava/lang/String;

    .line 458
    .line 459
    iput-object v9, p0, Lantlr/CppCodeGenerator;->commonExtraParams:Ljava/lang/String;

    .line 460
    .line 461
    iput-object v9, p0, Lantlr/CppCodeGenerator;->commonLocalVars:Ljava/lang/String;

    .line 462
    .line 463
    const-string p1, "LT(1)"

    .line 464
    .line 465
    iput-object p1, p0, Lantlr/CppCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 466
    .line 467
    new-instance p1, Ljava/lang/StringBuffer;

    .line 468
    .line 469
    sget-object v0, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 470
    .line 471
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object v0

    .line 475
    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 476
    .line 477
    .line 478
    invoke-virtual {p1, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 479
    .line 480
    .line 481
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object p1

    .line 485
    iput-object p1, p0, Lantlr/CppCodeGenerator;->exceptionThrown:Ljava/lang/String;

    .line 486
    .line 487
    new-instance p1, Ljava/lang/StringBuffer;

    .line 488
    .line 489
    invoke-direct {p1, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 490
    .line 491
    .line 492
    sget-object v0, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 493
    .line 494
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 495
    .line 496
    .line 497
    const-string v0, "NoViableAltException(LT(1), getFilename());"

    .line 498
    .line 499
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 500
    .line 501
    .line 502
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 503
    .line 504
    .line 505
    move-result-object p1

    .line 506
    iput-object p1, p0, Lantlr/CppCodeGenerator;->throwNoViable:Ljava/lang/String;

    .line 507
    .line 508
    goto/16 :goto_0

    .line 509
    .line 510
    :cond_d
    instance-of v0, p1, Lantlr/LexerGrammar;

    .line 511
    .line 512
    if-eqz v0, :cond_e

    .line 513
    .line 514
    const-string p1, "char "

    .line 515
    .line 516
    iput-object p1, p0, Lantlr/CppCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 517
    .line 518
    const-string p1, "\'\\0\'"

    .line 519
    .line 520
    iput-object p1, p0, Lantlr/CppCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 521
    .line 522
    iput-object v9, p0, Lantlr/CppCodeGenerator;->commonExtraArgs:Ljava/lang/String;

    .line 523
    .line 524
    const-string p1, "bool _createToken"

    .line 525
    .line 526
    iput-object p1, p0, Lantlr/CppCodeGenerator;->commonExtraParams:Ljava/lang/String;

    .line 527
    .line 528
    new-instance p1, Ljava/lang/StringBuffer;

    .line 529
    .line 530
    const-string v0, "int _ttype; "

    .line 531
    .line 532
    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 533
    .line 534
    .line 535
    sget-object v0, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 536
    .line 537
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 538
    .line 539
    .line 540
    const-string v0, "RefToken _token; "

    .line 541
    .line 542
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 543
    .line 544
    .line 545
    sget-object v0, Lantlr/CppCodeGenerator;->namespaceStd:Ljava/lang/String;

    .line 546
    .line 547
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 548
    .line 549
    .line 550
    const-string v0, "string::size_type _begin = text.length();"

    .line 551
    .line 552
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 553
    .line 554
    .line 555
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 556
    .line 557
    .line 558
    move-result-object p1

    .line 559
    iput-object p1, p0, Lantlr/CppCodeGenerator;->commonLocalVars:Ljava/lang/String;

    .line 560
    .line 561
    const-string p1, "LA(1)"

    .line 562
    .line 563
    iput-object p1, p0, Lantlr/CppCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 564
    .line 565
    new-instance p1, Ljava/lang/StringBuffer;

    .line 566
    .line 567
    sget-object v0, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 568
    .line 569
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 570
    .line 571
    .line 572
    move-result-object v0

    .line 573
    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 574
    .line 575
    .line 576
    invoke-virtual {p1, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 577
    .line 578
    .line 579
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 580
    .line 581
    .line 582
    move-result-object p1

    .line 583
    iput-object p1, p0, Lantlr/CppCodeGenerator;->exceptionThrown:Ljava/lang/String;

    .line 584
    .line 585
    new-instance p1, Ljava/lang/StringBuffer;

    .line 586
    .line 587
    invoke-direct {p1, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 588
    .line 589
    .line 590
    sget-object v0, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 591
    .line 592
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 593
    .line 594
    .line 595
    const-string v0, "NoViableAltForCharException(LA(1), getFilename(), getLine(), getColumn());"

    .line 596
    .line 597
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 598
    .line 599
    .line 600
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 601
    .line 602
    .line 603
    move-result-object p1

    .line 604
    iput-object p1, p0, Lantlr/CppCodeGenerator;->throwNoViable:Ljava/lang/String;

    .line 605
    .line 606
    goto/16 :goto_0

    .line 607
    .line 608
    :cond_e
    instance-of v0, p1, Lantlr/TreeWalkerGrammar;

    .line 609
    .line 610
    if-eqz v0, :cond_11

    .line 611
    .line 612
    new-instance v0, Ljava/lang/StringBuffer;

    .line 613
    .line 614
    sget-object v11, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 615
    .line 616
    invoke-static {v11}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 617
    .line 618
    .line 619
    move-result-object v11

    .line 620
    invoke-direct {v0, v11}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 621
    .line 622
    .line 623
    invoke-virtual {v0, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 624
    .line 625
    .line 626
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 627
    .line 628
    .line 629
    move-result-object v0

    .line 630
    iput-object v0, p0, Lantlr/CppCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 631
    .line 632
    new-instance v0, Ljava/lang/StringBuffer;

    .line 633
    .line 634
    sget-object v11, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 635
    .line 636
    invoke-static {v11}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 637
    .line 638
    .line 639
    move-result-object v11

    .line 640
    invoke-direct {v0, v11}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 641
    .line 642
    .line 643
    invoke-virtual {v0, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 644
    .line 645
    .line 646
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 647
    .line 648
    .line 649
    move-result-object v0

    .line 650
    iput-object v0, p0, Lantlr/CppCodeGenerator;->labeledElementASTInit:Ljava/lang/String;

    .line 651
    .line 652
    new-instance v0, Ljava/lang/StringBuffer;

    .line 653
    .line 654
    sget-object v6, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 655
    .line 656
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 657
    .line 658
    .line 659
    move-result-object v6

    .line 660
    invoke-direct {v0, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 661
    .line 662
    .line 663
    invoke-virtual {v0, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 664
    .line 665
    .line 666
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 667
    .line 668
    .line 669
    move-result-object v0

    .line 670
    iput-object v0, p0, Lantlr/CppCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 671
    .line 672
    new-instance v0, Ljava/lang/StringBuffer;

    .line 673
    .line 674
    sget-object v6, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 675
    .line 676
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 677
    .line 678
    .line 679
    move-result-object v6

    .line 680
    invoke-direct {v0, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 681
    .line 682
    .line 683
    invoke-virtual {v0, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 684
    .line 685
    .line 686
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 687
    .line 688
    .line 689
    move-result-object v0

    .line 690
    iput-object v0, p0, Lantlr/CppCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 691
    .line 692
    new-instance v0, Ljava/lang/StringBuffer;

    .line 693
    .line 694
    sget-object v6, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 695
    .line 696
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 697
    .line 698
    .line 699
    move-result-object v6

    .line 700
    invoke-direct {v0, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 701
    .line 702
    .line 703
    const-string v6, "RefAST _t"

    .line 704
    .line 705
    invoke-virtual {v0, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 706
    .line 707
    .line 708
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 709
    .line 710
    .line 711
    move-result-object v0

    .line 712
    iput-object v0, p0, Lantlr/CppCodeGenerator;->commonExtraParams:Ljava/lang/String;

    .line 713
    .line 714
    new-instance v0, Ljava/lang/StringBuffer;

    .line 715
    .line 716
    invoke-direct {v0, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 717
    .line 718
    .line 719
    sget-object v6, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 720
    .line 721
    invoke-virtual {v0, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 722
    .line 723
    .line 724
    const-string v6, "NoViableAltException(_t);"

    .line 725
    .line 726
    invoke-virtual {v0, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 727
    .line 728
    .line 729
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 730
    .line 731
    .line 732
    move-result-object v0

    .line 733
    iput-object v0, p0, Lantlr/CppCodeGenerator;->throwNoViable:Ljava/lang/String;

    .line 734
    .line 735
    const-string v0, "_t"

    .line 736
    .line 737
    iput-object v0, p0, Lantlr/CppCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 738
    .line 739
    invoke-virtual {p1, v10}, Lantlr/Grammar;->hasOption(Ljava/lang/String;)Z

    .line 740
    .line 741
    .line 742
    move-result v6

    .line 743
    if-eqz v6, :cond_f

    .line 744
    .line 745
    invoke-virtual {p1, v10}, Lantlr/Grammar;->getOption(Ljava/lang/String;)Lantlr/Token;

    .line 746
    .line 747
    .line 748
    move-result-object v6

    .line 749
    if-eqz v6, :cond_f

    .line 750
    .line 751
    invoke-virtual {v6}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 752
    .line 753
    .line 754
    move-result-object v6

    .line 755
    invoke-static {v6, v1, v1}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 756
    .line 757
    .line 758
    move-result-object v1

    .line 759
    if-eqz v1, :cond_f

    .line 760
    .line 761
    iput-boolean v4, p0, Lantlr/CppCodeGenerator;->usingCustomAST:Z

    .line 762
    .line 763
    iput-object v1, p0, Lantlr/CppCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 764
    .line 765
    iput-object v1, p0, Lantlr/CppCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 766
    .line 767
    new-instance v4, Ljava/lang/StringBuffer;

    .line 768
    .line 769
    invoke-direct {v4, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 770
    .line 771
    .line 772
    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 773
    .line 774
    .line 775
    sget-object v3, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 776
    .line 777
    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 778
    .line 779
    .line 780
    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 781
    .line 782
    .line 783
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 784
    .line 785
    .line 786
    move-result-object v2

    .line 787
    iput-object v2, p0, Lantlr/CppCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 788
    .line 789
    iput-object v2, p0, Lantlr/CppCodeGenerator;->labeledElementASTInit:Ljava/lang/String;

    .line 790
    .line 791
    new-instance v2, Ljava/lang/StringBuffer;

    .line 792
    .line 793
    invoke-direct {v2, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 794
    .line 795
    .line 796
    const-string v1, " _t"

    .line 797
    .line 798
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 799
    .line 800
    .line 801
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 802
    .line 803
    .line 804
    move-result-object v1

    .line 805
    iput-object v1, p0, Lantlr/CppCodeGenerator;->commonExtraParams:Ljava/lang/String;

    .line 806
    .line 807
    new-instance v1, Ljava/lang/StringBuffer;

    .line 808
    .line 809
    invoke-direct {v1, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 810
    .line 811
    .line 812
    sget-object v2, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 813
    .line 814
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 815
    .line 816
    .line 817
    const-string v2, "NoViableAltException("

    .line 818
    .line 819
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 820
    .line 821
    .line 822
    sget-object v2, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 823
    .line 824
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 825
    .line 826
    .line 827
    const-string v2, "RefAST(_t));"

    .line 828
    .line 829
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 830
    .line 831
    .line 832
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 833
    .line 834
    .line 835
    move-result-object v1

    .line 836
    iput-object v1, p0, Lantlr/CppCodeGenerator;->throwNoViable:Ljava/lang/String;

    .line 837
    .line 838
    iput-object v0, p0, Lantlr/CppCodeGenerator;->lt1Value:Ljava/lang/String;

    .line 839
    .line 840
    :cond_f
    invoke-virtual {p1, v10}, Lantlr/Grammar;->hasOption(Ljava/lang/String;)Z

    .line 841
    .line 842
    .line 843
    move-result v1

    .line 844
    if-nez v1, :cond_10

    .line 845
    .line 846
    new-instance v1, Lantlr/Token;

    .line 847
    .line 848
    new-instance v2, Ljava/lang/StringBuffer;

    .line 849
    .line 850
    sget-object v3, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 851
    .line 852
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 853
    .line 854
    .line 855
    move-result-object v3

    .line 856
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 857
    .line 858
    .line 859
    invoke-virtual {v2, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 860
    .line 861
    .line 862
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 863
    .line 864
    .line 865
    move-result-object v2

    .line 866
    const/4 v3, 0x6

    .line 867
    invoke-direct {v1, v3, v2}, Lantlr/Token;-><init>(ILjava/lang/String;)V

    .line 868
    .line 869
    .line 870
    invoke-virtual {p1, v10, v1}, Lantlr/Grammar;->setOption(Ljava/lang/String;Lantlr/Token;)Z

    .line 871
    .line 872
    .line 873
    :cond_10
    iput-object v0, p0, Lantlr/CppCodeGenerator;->commonExtraArgs:Ljava/lang/String;

    .line 874
    .line 875
    iput-object v9, p0, Lantlr/CppCodeGenerator;->commonLocalVars:Ljava/lang/String;

    .line 876
    .line 877
    new-instance p1, Ljava/lang/StringBuffer;

    .line 878
    .line 879
    sget-object v0, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 880
    .line 881
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 882
    .line 883
    .line 884
    move-result-object v0

    .line 885
    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 886
    .line 887
    .line 888
    invoke-virtual {p1, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 889
    .line 890
    .line 891
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 892
    .line 893
    .line 894
    move-result-object p1

    .line 895
    iput-object p1, p0, Lantlr/CppCodeGenerator;->exceptionThrown:Ljava/lang/String;

    .line 896
    .line 897
    goto :goto_0

    .line 898
    :cond_11
    iget-object p1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 899
    .line 900
    const-string v0, "Unknown grammar type"

    .line 901
    .line 902
    invoke-virtual {p1, v0}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 903
    .line 904
    .line 905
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
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget v0, p0, Lantlr/CppCodeGenerator;->outputLine:I

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->countLines(Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    add-int/2addr v0, v1

    .line 10
    iput v0, p0, Lantlr/CppCodeGenerator;->outputLine:I

    .line 11
    .line 12
    iget-object v0, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public _printAction(Ljava/lang/String;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget v0, p0, Lantlr/CppCodeGenerator;->outputLine:I

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->countLines(Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    add-int/lit8 v1, v1, 0x1

    .line 10
    .line 11
    add-int/2addr v0, v1

    .line 12
    iput v0, p0, Lantlr/CppCodeGenerator;->outputLine:I

    .line 13
    .line 14
    invoke-super {p0, p1}, Lantlr/CodeGenerator;->_printAction(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public _println(Ljava/lang/String;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget v0, p0, Lantlr/CppCodeGenerator;->outputLine:I

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->countLines(Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    add-int/lit8 v1, v1, 0x1

    .line 10
    .line 11
    add-int/2addr v0, v1

    .line 12
    iput v0, p0, Lantlr/CppCodeGenerator;->outputLine:I

    .line 13
    .line 14
    iget-object v0, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public addSemPred(Ljava/lang/String;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/CppCodeGenerator;->semPreds:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/collections/impl/Vector;->appendElement(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lantlr/CppCodeGenerator;->semPreds:Lantlr/collections/impl/Vector;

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

.method public countLines(Ljava/lang/String;)I
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-lt v0, v2, :cond_0

    .line 8
    .line 9
    return v1

    .line 10
    :cond_0
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    const/16 v3, 0xa

    .line 15
    .line 16
    if-ne v2, v3, :cond_1

    .line 17
    .line 18
    add-int/lit8 v1, v1, 0x1

    .line 19
    .line 20
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 21
    .line 22
    goto :goto_0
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
    .locals 5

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
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->genTokenTypes(Lantlr/TokenManager;)V

    .line 8
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->genTokenInterchange(Lantlr/TokenManager;)V

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_3

    .line 9
    :cond_1
    :goto_2
    invoke-virtual {p0}, Lantlr/CppCodeGenerator;->exitIfError()V

    goto :goto_1

    .line 10
    :cond_2
    invoke-interface {v0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lantlr/Grammar;

    .line 11
    iget-boolean v2, v1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v2, :cond_3

    .line 12
    iget-object v2, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    new-instance v3, Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v4, ": C++ mode does not support -debug"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 13
    :cond_3
    iget-object v2, p0, Lantlr/CodeGenerator;->analyzer:Lantlr/LLkGrammarAnalyzer;

    invoke-virtual {v1, v2}, Lantlr/Grammar;->setGrammarAnalyzer(Lantlr/LLkGrammarAnalyzer;)V

    .line 14
    invoke-virtual {v1, p0}, Lantlr/Grammar;->setCodeGenerator(Lantlr/CodeGenerator;)V

    .line 15
    iget-object v2, p0, Lantlr/CodeGenerator;->analyzer:Lantlr/LLkGrammarAnalyzer;

    invoke-interface {v2, v1}, Lantlr/LLkGrammarAnalyzer;->setGrammar(Lantlr/Grammar;)V

    .line 16
    invoke-direct {p0, v1}, Lantlr/CppCodeGenerator;->setupGrammarParameters(Lantlr/Grammar;)V

    .line 17
    invoke-virtual {v1}, Lantlr/Grammar;->generate()V

    .line 18
    invoke-virtual {p0}, Lantlr/CppCodeGenerator;->exitIfError()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 19
    :goto_3
    iget-object v1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const/4 v2, 0x0

    invoke-virtual {v1, v0, v2}, Lantlr/Tool;->reportException(Ljava/lang/Exception;Ljava/lang/String;)V

    :goto_4
    return-void
.end method

.method public gen(Lantlr/ActionElement;)V
    .locals 4

    .line 20
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->DEBUG_CPP_CODE_GENERATOR:Z

    if-eqz v0, :cond_1

    :cond_0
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

    .line 21
    :cond_1
    iget-boolean v0, p1, Lantlr/ActionElement;->isSemPred:Z

    if-eqz v0, :cond_2

    .line 22
    iget-object v0, p1, Lantlr/ActionElement;->actionText:Ljava/lang/String;

    iget p1, p1, Lantlr/GrammarElement;->line:I

    invoke-virtual {p0, v0, p1}, Lantlr/CppCodeGenerator;->genSemPred(Ljava/lang/String;I)V

    goto/16 :goto_0

    .line 23
    :cond_2
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v0, v0, Lantlr/Grammar;->hasSyntacticPredicate:Z

    if-eqz v0, :cond_3

    .line 24
    const-string v0, "if ( inputState->guessing==0 ) {"

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 25
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 26
    :cond_3
    new-instance v0, Lantlr/ActionTransInfo;

    invoke-direct {v0}, Lantlr/ActionTransInfo;-><init>()V

    .line 27
    iget-object v1, p1, Lantlr/ActionElement;->actionText:Ljava/lang/String;

    .line 28
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v2

    .line 29
    iget-object v3, p0, Lantlr/CppCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 30
    invoke-virtual {p0, v1, v2, v3, v0}, Lantlr/CppCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    move-result-object v1

    .line 31
    iget-object v2, v0, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    if-eqz v2, :cond_4

    .line 32
    new-instance v3, Ljava/lang/StringBuffer;

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v3, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v2, " = "

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v2, p0, Lantlr/CppCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "(currentAST.root);"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 33
    :cond_4
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genLineNo(Lantlr/GrammarElement;)V

    .line 34
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->printAction(Ljava/lang/String;)V

    .line 35
    invoke-virtual {p0}, Lantlr/CppCodeGenerator;->genLineNo2()V

    .line 36
    iget-boolean p1, v0, Lantlr/ActionTransInfo;->assignToRoot:Z

    if-eqz p1, :cond_5

    .line 37
    new-instance p1, Ljava/lang/StringBuffer;

    const-string v1, "currentAST.root = "

    invoke-direct {p1, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v1, v0, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ";"

    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 38
    new-instance p1, Ljava/lang/StringBuffer;

    const-string v2, "if ( "

    invoke-direct {p1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, v0, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "!="

    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v2, p0, Lantlr/CppCodeGenerator;->labeledElementASTInit:Ljava/lang/String;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, " &&"

    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 39
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 40
    new-instance p1, Ljava/lang/StringBuffer;

    iget-object v2, v0, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {p1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v2, "->getFirstChild() != "

    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v2, p0, Lantlr/CppCodeGenerator;->labeledElementASTInit:Ljava/lang/String;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, " )"

    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 41
    new-instance p1, Ljava/lang/StringBuffer;

    const-string v2, "  currentAST.child = "

    invoke-direct {p1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, v0, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "->getFirstChild();"

    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 42
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 43
    const-string p1, "else"

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 44
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 45
    new-instance p1, Ljava/lang/StringBuffer;

    const-string v2, "currentAST.child = "

    invoke-direct {p1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v0, v0, Lantlr/ActionTransInfo;->refRuleRoot:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 46
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 47
    const-string p1, "currentAST.advanceChildToEnd();"

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 48
    :cond_5
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->hasSyntacticPredicate:Z

    if-eqz p1, :cond_6

    .line 49
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 50
    const-string p1, "}"

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    :cond_6
    :goto_0
    return-void
.end method

.method public gen(Lantlr/AlternativeBlock;)V
    .locals 3

    .line 51
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->DEBUG_CPP_CODE_GENERATOR:Z

    if-eqz v0, :cond_1

    :cond_0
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

    .line 52
    :cond_1
    const-string v0, "{"

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 53
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genBlockPreamble(Lantlr/AlternativeBlock;)V

    .line 54
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genBlockInitAction(Lantlr/AlternativeBlock;)V

    .line 55
    iget-object v0, p0, Lantlr/CppCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 56
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 57
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lantlr/CppCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 58
    :cond_2
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v1, v1, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    invoke-interface {v1, p1}, Lantlr/LLkGrammarAnalyzer;->deterministic(Lantlr/AlternativeBlock;)Z

    const/4 v1, 0x1

    .line 59
    invoke-virtual {p0, p1, v1}, Lantlr/CppCodeGenerator;->genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/CppBlockFinishingInfo;

    move-result-object p1

    .line 60
    iget-object v1, p0, Lantlr/CppCodeGenerator;->throwNoViable:Ljava/lang/String;

    invoke-direct {p0, p1, v1}, Lantlr/CppCodeGenerator;->genBlockFinish(Lantlr/CppBlockFinishingInfo;Ljava/lang/String;)V

    .line 61
    const-string p1, "}"

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 62
    iput-object v0, p0, Lantlr/CppCodeGenerator;->currentASTResult:Ljava/lang/String;

    return-void
.end method

.method public gen(Lantlr/BlockEndElement;)V
    .locals 3

    .line 63
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->DEBUG_CPP_CODE_GENERATOR:Z

    if-eqz v0, :cond_1

    :cond_0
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

    :cond_1
    return-void
.end method

.method public gen(Lantlr/CharLiteralElement;)V
    .locals 4

    .line 64
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->DEBUG_CPP_CODE_GENERATOR:Z

    if-eqz v0, :cond_1

    .line 65
    :cond_0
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

    .line 66
    :cond_1
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/LexerGrammar;

    if-nez v0, :cond_2

    .line 67
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "cannot ref character literals in grammar: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 68
    :cond_2
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    .line 69
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/CppCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ";"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 70
    :cond_3
    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->saveText:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_4

    .line 71
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v2

    if-ne v2, v1, :cond_4

    const/4 v2, 0x1

    goto :goto_0

    :cond_4
    const/4 v2, 0x0

    :goto_0
    iput-boolean v2, p0, Lantlr/CppCodeGenerator;->saveText:Z

    const/4 v3, 0x3

    if-eqz v2, :cond_5

    .line 72
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v2

    if-ne v2, v3, :cond_6

    .line 73
    :cond_5
    const-string v2, "_saveIndex = text.length();"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 74
    :cond_6
    iget-boolean v2, p1, Lantlr/GrammarAtom;->not:Z

    if-eqz v2, :cond_7

    const-string v2, "matchNot("

    goto :goto_1

    :cond_7
    const-string v2, "match("

    :goto_1
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 75
    iget-object v2, p1, Lantlr/GrammarAtom;->atomText:Ljava/lang/String;

    invoke-direct {p0, v2, v1}, Lantlr/CppCodeGenerator;->convertJavaToCppString(Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 76
    const-string v1, " /* charlit */ );"

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->_println(Ljava/lang/String;)V

    .line 77
    iget-boolean v1, p0, Lantlr/CppCodeGenerator;->saveText:Z

    if-eqz v1, :cond_8

    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result p1

    if-ne p1, v3, :cond_9

    .line 78
    :cond_8
    const-string p1, "text.erase(_saveIndex);"

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 79
    :cond_9
    iput-boolean v0, p0, Lantlr/CppCodeGenerator;->saveText:Z

    return-void
.end method

.method public gen(Lantlr/CharRangeElement;)V
    .locals 4

    .line 80
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->DEBUG_CPP_CODE_GENERATOR:Z

    if-eqz v0, :cond_1

    .line 81
    :cond_0
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "genCharRangeElement("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p1, Lantlr/CharRangeElement;->beginText:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, ".."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v2, p1, Lantlr/CharRangeElement;->endText:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 82
    :cond_1
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/LexerGrammar;

    if-nez v0, :cond_2

    .line 83
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "cannot ref character range in grammar: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 84
    :cond_2
    invoke-virtual {p1}, Lantlr/CharRangeElement;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    iget v0, p0, Lantlr/CppCodeGenerator;->syntacticPredLevel:I

    if-nez v0, :cond_3

    .line 85
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/CharRangeElement;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/CppCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ";"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 86
    :cond_3
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/LexerGrammar;

    const/4 v1, 0x1

    if-eqz v0, :cond_5

    .line 87
    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->saveText:Z

    if-eqz v0, :cond_4

    .line 88
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v0

    const/4 v2, 0x3

    if-ne v0, v2, :cond_5

    :cond_4
    const/4 v0, 0x1

    goto :goto_0

    :cond_5
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_6

    .line 89
    const-string v2, "_saveIndex=text.length();"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 90
    :cond_6
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v3, "matchRange("

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v3, p1, Lantlr/CharRangeElement;->beginText:Ljava/lang/String;

    invoke-direct {p0, v3, v1}, Lantlr/CppCodeGenerator;->convertJavaToCppString(Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 91
    const-string v3, ","

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object p1, p1, Lantlr/CharRangeElement;->endText:Ljava/lang/String;

    invoke-direct {p0, p1, v1}, Lantlr/CppCodeGenerator;->convertJavaToCppString(Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string p1, ");"

    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    .line 92
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    if-eqz v0, :cond_7

    .line 93
    const-string p1, "text.erase(_saveIndex);"

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    :cond_7
    return-void
.end method

.method public gen(Lantlr/LexerGrammar;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 94
    iget-boolean v0, p1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v0, :cond_0

    .line 95
    new-instance v0, Lantlr/collections/impl/Vector;

    invoke-direct {v0}, Lantlr/collections/impl/Vector;-><init>()V

    iput-object v0, p0, Lantlr/CppCodeGenerator;->semPreds:Lantlr/collections/impl/Vector;

    .line 96
    :cond_0
    iget-object v0, p1, Lantlr/LexerGrammar;->charVocabulary:Lantlr/collections/impl/BitSet;

    invoke-virtual {v0}, Lantlr/collections/impl/BitSet;->size()I

    move-result v0

    const/16 v1, 0x100

    if-le v0, v1, :cond_1

    .line 97
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    new-instance v1, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v2, ": Vocabularies of this size still experimental in C++ mode (vocabulary size now: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v2, p1, Lantlr/LexerGrammar;->charVocabulary:Lantlr/collections/impl/BitSet;

    invoke-virtual {v2}, Lantlr/collections/impl/BitSet;->size()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lantlr/Tool;->warning(Ljava/lang/String;)V

    .line 98
    :cond_1
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->setGrammar(Lantlr/Grammar;)V

    .line 99
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/LexerGrammar;

    if-nez v0, :cond_2

    .line 100
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const-string v1, "Internal error generating lexer"

    invoke-virtual {v0, v1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 101
    :cond_2
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genBody(Lantlr/LexerGrammar;)V

    .line 102
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genInclude(Lantlr/LexerGrammar;)V

    return-void
.end method

.method public gen(Lantlr/OneOrMoreBlock;)V
    .locals 10

    .line 103
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->DEBUG_CPP_CODE_GENERATOR:Z

    if-eqz v0, :cond_1

    :cond_0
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

    .line 104
    :cond_1
    const-string v0, "{ // ( ... )+"

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 105
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genBlockPreamble(Lantlr/AlternativeBlock;)V

    .line 106
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 107
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "_cnt_"

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    .line 108
    :cond_2
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "_cnt"

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget v1, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    .line 109
    :goto_0
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "int "

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "=0;"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 110
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_3

    .line 111
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    .line 112
    :cond_3
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "_loop"

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget v2, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    .line 113
    :goto_1
    const-string v2, "for (;;) {"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 114
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    const/4 v3, 0x1

    add-int/2addr v2, v3

    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 115
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genBlockInitAction(Lantlr/AlternativeBlock;)V

    .line 116
    iget-object v2, p0, Lantlr/CppCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 117
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_4

    .line 118
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, Lantlr/CppCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 119
    :cond_4
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v4, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    invoke-interface {v4, p1}, Lantlr/LLkGrammarAnalyzer;->deterministic(Lantlr/OneOrMoreBlock;)Z

    .line 120
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget v4, v4, Lantlr/Grammar;->maxk:I

    .line 121
    iget-boolean v5, p1, Lantlr/AlternativeBlock;->greedy:Z

    const/4 v6, 0x0

    if-nez v5, :cond_5

    .line 122
    iget v5, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    if-gt v5, v4, :cond_5

    .line 123
    iget-object v7, p1, Lantlr/BlockWithImpliedExitPath;->exitCache:[Lantlr/Lookahead;

    aget-object v5, v7, v5

    invoke-virtual {v5}, Lantlr/Lookahead;->containsEpsilon()Z

    move-result v5

    if-eqz v5, :cond_5

    .line 124
    iget v4, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    :goto_2
    const/4 v5, 0x1

    goto :goto_3

    .line 125
    :cond_5
    iget-boolean v5, p1, Lantlr/AlternativeBlock;->greedy:Z

    if-nez v5, :cond_6

    .line 126
    iget v5, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    const v7, 0x7fffffff

    if-ne v5, v7, :cond_6

    goto :goto_2

    :cond_6
    const/4 v5, 0x0

    .line 127
    :goto_3
    const-string v7, "if ( "

    if-eqz v5, :cond_9

    .line 128
    iget-boolean v5, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-nez v5, :cond_7

    iget-boolean v5, p0, Lantlr/CppCodeGenerator;->DEBUG_CPP_CODE_GENERATOR:Z

    if-eqz v5, :cond_8

    .line 129
    :cond_7
    sget-object v5, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v8, Ljava/lang/StringBuffer;

    const-string v9, "nongreedy (...)+ loop; exit depth is "

    invoke-direct {v8, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 130
    iget v9, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v8

    .line 131
    invoke-virtual {v5, v8}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 132
    :cond_8
    iget-object v5, p1, Lantlr/BlockWithImpliedExitPath;->exitCache:[Lantlr/Lookahead;

    invoke-virtual {p0, v5, v4}, Lantlr/CppCodeGenerator;->getLookaheadTestExpression([Lantlr/Lookahead;I)Ljava/lang/String;

    move-result-object v4

    .line 133
    const-string v5, "// nongreedy exit test"

    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 134
    new-instance v5, Ljava/lang/StringBuffer;

    invoke-direct {v5, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v8, ">=1 && "

    invoke-virtual {v5, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, ") goto "

    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, ";"

    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 135
    :cond_9
    invoke-virtual {p0, p1, v6}, Lantlr/CppCodeGenerator;->genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/CppBlockFinishingInfo;

    move-result-object p1

    .line 136
    new-instance v4, Ljava/lang/StringBuffer;

    invoke-direct {v4, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, ">=1 ) { goto "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, "; } else {"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v5, p0, Lantlr/CppCodeGenerator;->throwNoViable:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, "}"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    .line 137
    invoke-direct {p0, p1, v4}, Lantlr/CppCodeGenerator;->genBlockFinish(Lantlr/CppBlockFinishingInfo;Ljava/lang/String;)V

    .line 138
    new-instance p1, Ljava/lang/StringBuffer;

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v0, "++;"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 139
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v3

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 140
    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 141
    new-instance p1, Ljava/lang/StringBuffer;

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v0, ":;"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 142
    const-string p1, "}  // ( ... )+"

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 143
    iput-object v2, p0, Lantlr/CppCodeGenerator;->currentASTResult:Ljava/lang/String;

    return-void
.end method

.method public gen(Lantlr/ParserGrammar;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 144
    iget-boolean v0, p1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v0, :cond_0

    .line 145
    new-instance v0, Lantlr/collections/impl/Vector;

    invoke-direct {v0}, Lantlr/collections/impl/Vector;-><init>()V

    iput-object v0, p0, Lantlr/CppCodeGenerator;->semPreds:Lantlr/collections/impl/Vector;

    .line 146
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->setGrammar(Lantlr/Grammar;)V

    .line 147
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/ParserGrammar;

    if-nez v0, :cond_1

    .line 148
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const-string v1, "Internal error generating parser"

    invoke-virtual {v0, v1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 149
    :cond_1
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genBody(Lantlr/ParserGrammar;)V

    .line 150
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genInclude(Lantlr/ParserGrammar;)V

    return-void
.end method

.method public gen(Lantlr/RuleRefElement;)V
    .locals 6

    .line 151
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->DEBUG_CPP_CODE_GENERATOR:Z

    if-eqz v0, :cond_1

    :cond_0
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

    .line 152
    :cond_1
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v1, p1, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lantlr/Grammar;->getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;

    move-result-object v0

    check-cast v0, Lantlr/RuleSymbol;

    .line 153
    const-string v1, "Rule \'"

    if-eqz v0, :cond_16

    invoke-virtual {v0}, Lantlr/RuleSymbol;->isDefined()Z

    move-result v2

    if-nez v2, :cond_2

    goto/16 :goto_3

    .line 154
    :cond_2
    invoke-direct {p0, p1}, Lantlr/CppCodeGenerator;->genErrorTryForElement(Lantlr/AlternativeElement;)V

    .line 155
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v2, v2, Lantlr/TreeWalkerGrammar;

    if-eqz v2, :cond_3

    .line 156
    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_3

    .line 157
    iget v2, p0, Lantlr/CppCodeGenerator;->syntacticPredLevel:I

    if-nez v2, :cond_3

    .line 158
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v3, " = (_t == ASTNULL) ? "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v3, p0, Lantlr/CppCodeGenerator;->labeledElementASTInit:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, " : "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v3, p0, Lantlr/CppCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, ";"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 159
    :cond_3
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v2, v2, Lantlr/LexerGrammar;

    const/4 v3, 0x3

    if-eqz v2, :cond_5

    iget-boolean v2, p0, Lantlr/CppCodeGenerator;->saveText:Z

    if-eqz v2, :cond_4

    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v2

    if-ne v2, v3, :cond_5

    .line 160
    :cond_4
    const-string v2, "_saveIndex = text.length();"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 161
    :cond_5
    invoke-virtual {p0}, Lantlr/CodeGenerator;->printTabs()V

    .line 162
    iget-object v2, p1, Lantlr/RuleRefElement;->idAssign:Ljava/lang/String;

    if-eqz v2, :cond_7

    .line 163
    iget-object v0, v0, Lantlr/RuleSymbol;->block:Lantlr/RuleBlock;

    iget-object v0, v0, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    if-nez v0, :cond_6

    .line 164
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

    .line 165
    :cond_6
    new-instance v0, Ljava/lang/StringBuffer;

    iget-object v1, p1, Lantlr/RuleRefElement;->idAssign:Ljava/lang/String;

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, "="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    goto :goto_0

    .line 166
    :cond_7
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v2, v2, Lantlr/LexerGrammar;

    if-nez v2, :cond_8

    iget v2, p0, Lantlr/CppCodeGenerator;->syntacticPredLevel:I

    if-nez v2, :cond_8

    iget-object v0, v0, Lantlr/RuleSymbol;->block:Lantlr/RuleBlock;

    iget-object v0, v0, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    if-eqz v0, :cond_8

    .line 167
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

    .line 168
    :cond_8
    :goto_0
    invoke-direct {p0, p1}, Lantlr/CppCodeGenerator;->GenRuleInvocation(Lantlr/RuleRefElement;)V

    .line 169
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/LexerGrammar;

    if-eqz v0, :cond_a

    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->saveText:Z

    if-eqz v0, :cond_9

    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v0

    if-ne v0, v3, :cond_a

    .line 170
    :cond_9
    const-string v0, "text.erase(_saveIndex);"

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 171
    :cond_a
    iget v0, p0, Lantlr/CppCodeGenerator;->syntacticPredLevel:I

    if-nez v0, :cond_15

    .line 172
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v1, v0, Lantlr/Grammar;->hasSyntacticPredicate:Z

    const/4 v2, 0x1

    if-eqz v1, :cond_d

    .line 173
    iget-boolean v0, v0, Lantlr/Grammar;->buildAST:Z

    if-eqz v0, :cond_b

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_c

    .line 174
    :cond_b
    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->genAST:Z

    if-eqz v0, :cond_d

    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v0

    if-ne v0, v2, :cond_d

    :cond_c
    const/4 v0, 0x1

    goto :goto_1

    :cond_d
    const/4 v0, 0x0

    :goto_1
    if-eqz v0, :cond_e

    .line 175
    const-string v1, "if (inputState->guessing==0) {"

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 176
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v1, v2

    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 177
    :cond_e
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v1, v1, Lantlr/Grammar;->buildAST:Z

    if-eqz v1, :cond_f

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_f

    .line 178
    new-instance v1, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v3, "_AST = returnAST;"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 179
    :cond_f
    iget-boolean v1, p0, Lantlr/CppCodeGenerator;->genAST:Z

    if-eqz v1, :cond_13

    .line 180
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v1

    if-eq v1, v2, :cond_11

    const/4 v3, 0x2

    if-eq v1, v3, :cond_10

    goto :goto_2

    .line 181
    :cond_10
    iget-object v1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const-string v3, "Internal: encountered ^ after rule reference"

    invoke-virtual {v1, v3}, Lantlr/Tool;->error(Ljava/lang/String;)V

    goto :goto_2

    .line 182
    :cond_11
    iget-boolean v1, p0, Lantlr/CppCodeGenerator;->usingCustomAST:Z

    if-eqz v1, :cond_12

    .line 183
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v3, "astFactory->addASTChild(currentAST, "

    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    sget-object v3, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, "RefAST(returnAST));"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_2

    .line 184
    :cond_12
    const-string v1, "astFactory->addASTChild( currentAST, returnAST );"

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 185
    :cond_13
    :goto_2
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v1, v1, Lantlr/LexerGrammar;

    if-eqz v1, :cond_14

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_14

    .line 186
    new-instance v1, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/RuleRefElement;->getLabel()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v3, "=_returnToken;"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    :cond_14
    if-eqz v0, :cond_15

    .line 187
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v0, v2

    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 188
    const-string v0, "}"

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 189
    :cond_15
    invoke-direct {p0, p1}, Lantlr/CppCodeGenerator;->genErrorCatchForElement(Lantlr/AlternativeElement;)V

    return-void

    .line 190
    :cond_16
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

    .line 191
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->DEBUG_CPP_CODE_GENERATOR:Z

    if-eqz v0, :cond_1

    :cond_0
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

    .line 192
    :cond_1
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    iget v0, p0, Lantlr/CppCodeGenerator;->syntacticPredLevel:I

    if-nez v0, :cond_2

    .line 193
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/CppCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ";"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 194
    :cond_2
    invoke-direct {p0, p1}, Lantlr/CppCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 195
    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->saveText:Z

    if-eqz v0, :cond_3

    .line 196
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_3

    goto :goto_0

    :cond_3
    const/4 v2, 0x0

    :goto_0
    iput-boolean v2, p0, Lantlr/CppCodeGenerator;->saveText:Z

    .line 197
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genMatch(Lantlr/GrammarAtom;)V

    .line 198
    iput-boolean v0, p0, Lantlr/CppCodeGenerator;->saveText:Z

    .line 199
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of p1, p1, Lantlr/TreeWalkerGrammar;

    if-eqz p1, :cond_4

    .line 200
    const-string p1, "_t = _t->getNextSibling();"

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    :cond_4
    return-void
.end method

.method public gen(Lantlr/TokenRangeElement;)V
    .locals 2

    .line 201
    invoke-direct {p0, p1}, Lantlr/CppCodeGenerator;->genErrorTryForElement(Lantlr/AlternativeElement;)V

    .line 202
    invoke-virtual {p1}, Lantlr/TokenRangeElement;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    iget v0, p0, Lantlr/CppCodeGenerator;->syntacticPredLevel:I

    if-nez v0, :cond_0

    .line 203
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/TokenRangeElement;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/CppCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ";"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 204
    :cond_0
    invoke-direct {p0, p1}, Lantlr/CppCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 205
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

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 206
    invoke-direct {p0, p1}, Lantlr/CppCodeGenerator;->genErrorCatchForElement(Lantlr/AlternativeElement;)V

    return-void
.end method

.method public gen(Lantlr/TokenRefElement;)V
    .locals 3

    .line 207
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->DEBUG_CPP_CODE_GENERATOR:Z

    if-eqz v0, :cond_1

    :cond_0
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

    .line 208
    :cond_1
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/LexerGrammar;

    if-eqz v0, :cond_2

    .line 209
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const-string v1, "Token reference found in lexer"

    invoke-virtual {v0, v1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 210
    :cond_2
    invoke-direct {p0, p1}, Lantlr/CppCodeGenerator;->genErrorTryForElement(Lantlr/AlternativeElement;)V

    .line 211
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    iget v0, p0, Lantlr/CppCodeGenerator;->syntacticPredLevel:I

    if-nez v0, :cond_3

    .line 212
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/CppCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ";"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 213
    :cond_3
    invoke-direct {p0, p1}, Lantlr/CppCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 214
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genMatch(Lantlr/GrammarAtom;)V

    .line 215
    invoke-direct {p0, p1}, Lantlr/CppCodeGenerator;->genErrorCatchForElement(Lantlr/AlternativeElement;)V

    .line 216
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of p1, p1, Lantlr/TreeWalkerGrammar;

    if-eqz p1, :cond_4

    .line 217
    const-string p1, "_t = _t->getNextSibling();"

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    :cond_4
    return-void
.end method

.method public gen(Lantlr/TreeElement;)V
    .locals 6

    .line 218
    new-instance v0, Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/CppCodeGenerator;->labeledElementType:Ljava/lang/String;

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " __t"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget v1, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v1, " = _t;"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 219
    iget-object v0, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v0}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 220
    new-instance v0, Ljava/lang/StringBuffer;

    iget-object v1, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v1}, Lantlr/GrammarAtom;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = (_t == "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/CppCodeGenerator;->labeledElementType:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, "(ASTNULL)) ? "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/CppCodeGenerator;->labeledElementASTInit:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, " : _t;"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 221
    :cond_0
    iget-object v0, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v0}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v0

    const/4 v1, 0x3

    const/4 v2, 0x1

    if-ne v0, v1, :cond_1

    .line 222
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 223
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v3

    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    move-result v4

    .line 224
    const-string v5, "Suffixing a root node with \'!\' is not implemented"

    invoke-virtual {v0, v5, v1, v3, v4}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 225
    iget-object v0, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v0, v2}, Lantlr/AlternativeElement;->setAutoGenType(I)V

    .line 226
    :cond_1
    iget-object v0, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v0}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_2

    .line 227
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 228
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v3

    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    move-result v4

    .line 229
    const-string v5, "Suffixing a root node with \'^\' is redundant; already a root"

    invoke-virtual {v0, v5, v1, v3, v4}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 230
    iget-object v0, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v0, v2}, Lantlr/AlternativeElement;->setAutoGenType(I)V

    .line 231
    :cond_2
    iget-object v0, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-direct {p0, v0}, Lantlr/CppCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 232
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v0, v0, Lantlr/Grammar;->buildAST:Z

    const-string v1, ";"

    if-eqz v0, :cond_3

    .line 233
    new-instance v0, Ljava/lang/StringBuffer;

    sget-object v2, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v2, "ASTPair __currentAST"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget v2, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, " = currentAST;"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 234
    const-string v0, "currentAST.root = currentAST.child;"

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 235
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v2, "currentAST.child = "

    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lantlr/CppCodeGenerator;->labeledElementASTInit:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 236
    :cond_3
    iget-object v0, p1, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    instance-of v2, v0, Lantlr/WildcardElement;

    if-eqz v2, :cond_4

    .line 237
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v2, "if ( _t == ASTNULL ) throw "

    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    sget-object v2, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "MismatchedTokenException();"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_0

    .line 238
    :cond_4
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->genMatch(Lantlr/GrammarAtom;)V

    .line 239
    :goto_0
    const-string v0, "_t = _t->getFirstChild();"

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 240
    :goto_1
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getAlternatives()Lantlr/collections/impl/Vector;

    move-result-object v2

    invoke-virtual {v2}, Lantlr/collections/impl/Vector;->size()I

    move-result v2

    if-lt v0, v2, :cond_6

    .line 241
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v0, v0, Lantlr/Grammar;->buildAST:Z

    if-eqz v0, :cond_5

    .line 242
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v2, "currentAST = __currentAST"

    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget v2, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 243
    :cond_5
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v2, "_t = __t"

    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget p1, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 244
    const-string p1, "_t = _t->getNextSibling();"

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    return-void

    .line 245
    :cond_6
    invoke-virtual {p1, v0}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    move-result-object v2

    .line 246
    iget-object v2, v2, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    :goto_2
    if-nez v2, :cond_7

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    .line 247
    :cond_7
    invoke-virtual {v2}, Lantlr/GrammarElement;->generate()V

    .line 248
    iget-object v2, v2, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    goto :goto_2
.end method

.method public gen(Lantlr/TreeWalkerGrammar;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 249
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->setGrammar(Lantlr/Grammar;)V

    .line 250
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/TreeWalkerGrammar;

    if-nez v0, :cond_0

    .line 251
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    const-string v1, "Internal error generating tree-walker"

    invoke-virtual {v0, v1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 252
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genBody(Lantlr/TreeWalkerGrammar;)V

    .line 253
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genInclude(Lantlr/TreeWalkerGrammar;)V

    return-void
.end method

.method public gen(Lantlr/WildcardElement;)V
    .locals 2

    .line 254
    invoke-virtual {p1}, Lantlr/WildcardElement;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    iget v0, p0, Lantlr/CppCodeGenerator;->syntacticPredLevel:I

    if-nez v0, :cond_0

    .line 255
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/WildcardElement;->getLabel()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, " = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/CppCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ";"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 256
    :cond_0
    invoke-direct {p0, p1}, Lantlr/CppCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 257
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v1, v0, Lantlr/TreeWalkerGrammar;

    if-eqz v1, :cond_1

    .line 258
    new-instance p1, Ljava/lang/StringBuffer;

    const-string v0, "if ( _t == "

    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lantlr/CppCodeGenerator;->labeledElementASTInit:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v0, " ) throw "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v0, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v0, "MismatchedTokenException();"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_0

    .line 259
    :cond_1
    instance-of v1, v0, Lantlr/LexerGrammar;

    if-eqz v1, :cond_5

    .line 260
    instance-of v0, v0, Lantlr/LexerGrammar;

    const/4 v1, 0x3

    if-eqz v0, :cond_3

    .line 261
    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->saveText:Z

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result v0

    if-ne v0, v1, :cond_3

    .line 262
    :cond_2
    const-string v0, "_saveIndex = text.length();"

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 263
    :cond_3
    const-string v0, "matchNot(EOF/*_CHAR*/);"

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 264
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v0, v0, Lantlr/LexerGrammar;

    if-eqz v0, :cond_6

    .line 265
    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->saveText:Z

    if-eqz v0, :cond_4

    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    move-result p1

    if-ne p1, v1, :cond_6

    .line 266
    :cond_4
    const-string p1, "text.erase(_saveIndex);"

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_0

    .line 267
    :cond_5
    new-instance p1, Ljava/lang/StringBuffer;

    const-string v0, "matchNot("

    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const/4 v0, 0x1

    invoke-direct {p0, v0}, Lantlr/CppCodeGenerator;->getValueString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v0, ");"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 268
    :cond_6
    :goto_0
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of p1, p1, Lantlr/TreeWalkerGrammar;

    if-eqz p1, :cond_7

    .line 269
    const-string p1, "_t = _t->getNextSibling();"

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    :cond_7
    return-void
.end method

.method public gen(Lantlr/ZeroOrMoreBlock;)V
    .locals 9

    .line 270
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->DEBUG_CPP_CODE_GENERATOR:Z

    if-eqz v0, :cond_1

    :cond_0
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

    .line 271
    :cond_1
    const-string v0, "{ // ( ... )*"

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 272
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genBlockPreamble(Lantlr/AlternativeBlock;)V

    .line 273
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 274
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    .line 275
    :cond_2
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "_loop"

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget v1, p1, Lantlr/AlternativeBlock;->ID:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    .line 276
    :goto_0
    const-string v1, "for (;;) {"

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 277
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    const/4 v2, 0x1

    add-int/2addr v1, v2

    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 278
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genBlockInitAction(Lantlr/AlternativeBlock;)V

    .line 279
    iget-object v1, p0, Lantlr/CppCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 280
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_3

    .line 281
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lantlr/CppCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 282
    :cond_3
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    invoke-interface {v3, p1}, Lantlr/LLkGrammarAnalyzer;->deterministic(Lantlr/ZeroOrMoreBlock;)Z

    .line 283
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget v3, v3, Lantlr/Grammar;->maxk:I

    .line 284
    iget-boolean v4, p1, Lantlr/AlternativeBlock;->greedy:Z

    const/4 v5, 0x0

    if-nez v4, :cond_4

    .line 285
    iget v4, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    if-gt v4, v3, :cond_4

    .line 286
    iget-object v6, p1, Lantlr/BlockWithImpliedExitPath;->exitCache:[Lantlr/Lookahead;

    aget-object v4, v6, v4

    invoke-virtual {v4}, Lantlr/Lookahead;->containsEpsilon()Z

    move-result v4

    if-eqz v4, :cond_4

    .line 287
    iget v3, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    :goto_1
    const/4 v4, 0x1

    goto :goto_2

    .line 288
    :cond_4
    iget-boolean v4, p1, Lantlr/AlternativeBlock;->greedy:Z

    if-nez v4, :cond_5

    .line 289
    iget v4, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    const v6, 0x7fffffff

    if-ne v4, v6, :cond_5

    goto :goto_1

    :cond_5
    const/4 v4, 0x0

    .line 290
    :goto_2
    const-string v6, ";"

    if-eqz v4, :cond_8

    .line 291
    iget-boolean v4, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-nez v4, :cond_6

    iget-boolean v4, p0, Lantlr/CppCodeGenerator;->DEBUG_CPP_CODE_GENERATOR:Z

    if-eqz v4, :cond_7

    .line 292
    :cond_6
    sget-object v4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v7, Ljava/lang/StringBuffer;

    const-string v8, "nongreedy (...)* loop; exit depth is "

    invoke-direct {v7, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 293
    iget v8, p1, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v7

    .line 294
    invoke-virtual {v4, v7}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 295
    :cond_7
    iget-object v4, p1, Lantlr/BlockWithImpliedExitPath;->exitCache:[Lantlr/Lookahead;

    invoke-virtual {p0, v4, v3}, Lantlr/CppCodeGenerator;->getLookaheadTestExpression([Lantlr/Lookahead;I)Ljava/lang/String;

    move-result-object v3

    .line 296
    const-string v4, "// nongreedy exit test"

    invoke-virtual {p0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 297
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

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 298
    :cond_8
    invoke-virtual {p0, p1, v5}, Lantlr/CppCodeGenerator;->genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/CppBlockFinishingInfo;

    move-result-object p1

    .line 299
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, "goto "

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {p0, p1, v3}, Lantlr/CppCodeGenerator;->genBlockFinish(Lantlr/CppBlockFinishingInfo;Ljava/lang/String;)V

    .line 300
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v2

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 301
    const-string p1, "}"

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 302
    new-instance p1, Ljava/lang/StringBuffer;

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v0, ":;"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 303
    const-string p1, "} // ( ... )*"

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 304
    iput-object v1, p0, Lantlr/CppCodeGenerator;->currentASTResult:Ljava/lang/String;

    return-void
.end method

.method public genASTDeclaration(Lantlr/AlternativeElement;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/CppCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-virtual {p0, p1, v0}, Lantlr/CppCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;)V

    return-void
.end method

.method public genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;)V
    .locals 1

    .line 2
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, p1, v0, p2}, Lantlr/CppCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 3
    iget-object v0, p0, Lantlr/CppCodeGenerator;->declaredASTVariables:Ljava/util/Hashtable;

    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lantlr/CppCodeGenerator;->labeledElementASTInit:Ljava/lang/String;

    .line 5
    instance-of v1, p1, Lantlr/GrammarAtom;

    if-eqz v1, :cond_1

    .line 6
    move-object v1, p1

    check-cast v1, Lantlr/GrammarAtom;

    invoke-virtual {v1}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_1

    .line 7
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v2, "Ref"

    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, "("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/CppCodeGenerator;->labeledElementASTInit:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    .line 8
    :cond_1
    new-instance v1, Ljava/lang/StringBuffer;

    invoke-static {p3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p3

    invoke-direct {v1, p3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string p3, " "

    invoke-virtual {v1, p3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string p2, "_AST = "

    invoke-virtual {v1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string p2, ";"

    invoke-virtual {v1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 9
    iget-object p2, p0, Lantlr/CppCodeGenerator;->declaredASTVariables:Ljava/util/Hashtable;

    invoke-virtual {p2, p1, p1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public genAlt(Lantlr/Alternative;Lantlr/AlternativeBlock;)V
    .locals 8

    .line 1
    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->genAST:Z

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
    iput-boolean v3, p0, Lantlr/CppCodeGenerator;->genAST:Z

    .line 17
    .line 18
    iget-boolean v3, p0, Lantlr/CppCodeGenerator;->saveText:Z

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
    iput-boolean v1, p0, Lantlr/CppCodeGenerator;->saveText:Z

    .line 30
    .line 31
    iget-object v1, p0, Lantlr/CppCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 32
    .line 33
    new-instance v4, Ljava/util/Hashtable;

    .line 34
    .line 35
    invoke-direct {v4}, Ljava/util/Hashtable;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object v4, p0, Lantlr/CppCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 39
    .line 40
    iget-object v4, p1, Lantlr/Alternative;->exceptionSpec:Lantlr/ExceptionSpec;

    .line 41
    .line 42
    if-eqz v4, :cond_2

    .line 43
    .line 44
    const-string v4, "try {      // for error handling"

    .line 45
    .line 46
    invoke-virtual {p0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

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
    iget-object v4, p1, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 55
    .line 56
    :goto_1
    instance-of v5, v4, Lantlr/BlockEndElement;

    .line 57
    .line 58
    if-eqz v5, :cond_7

    .line 59
    .line 60
    iget-boolean v4, p0, Lantlr/CppCodeGenerator;->genAST:Z

    .line 61
    .line 62
    if-eqz v4, :cond_5

    .line 63
    .line 64
    instance-of v4, p2, Lantlr/RuleBlock;

    .line 65
    .line 66
    if-eqz v4, :cond_4

    .line 67
    .line 68
    check-cast p2, Lantlr/RuleBlock;

    .line 69
    .line 70
    iget-boolean v4, p0, Lantlr/CppCodeGenerator;->usingCustomAST:Z

    .line 71
    .line 72
    if-eqz v4, :cond_3

    .line 73
    .line 74
    new-instance v4, Ljava/lang/StringBuffer;

    .line 75
    .line 76
    invoke-virtual {p2}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    invoke-direct {v4, p2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    const-string p2, "_AST = "

    .line 88
    .line 89
    invoke-virtual {v4, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 90
    .line 91
    .line 92
    iget-object p2, p0, Lantlr/CppCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 93
    .line 94
    invoke-virtual {v4, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 95
    .line 96
    .line 97
    const-string p2, "(currentAST.root);"

    .line 98
    .line 99
    invoke-virtual {v4, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    invoke-virtual {p0, p2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_3
    new-instance v4, Ljava/lang/StringBuffer;

    .line 111
    .line 112
    invoke-virtual {p2}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    invoke-direct {v4, p2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    const-string p2, "_AST = currentAST.root;"

    .line 124
    .line 125
    invoke-virtual {v4, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    invoke-virtual {p0, p2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_4
    invoke-virtual {p2}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    if-eqz v4, :cond_5

    .line 141
    .line 142
    iget-object v4, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 143
    .line 144
    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 145
    .line 146
    invoke-virtual {v5}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    invoke-virtual {p2}, Lantlr/GrammarElement;->getLine()I

    .line 151
    .line 152
    .line 153
    move-result v6

    .line 154
    invoke-virtual {p2}, Lantlr/GrammarElement;->getColumn()I

    .line 155
    .line 156
    .line 157
    move-result p2

    .line 158
    const-string v7, "Labeled subrules are not implemented"

    .line 159
    .line 160
    invoke-virtual {v4, v7, v5, v6, p2}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 161
    .line 162
    .line 163
    :cond_5
    :goto_2
    iget-object p2, p1, Lantlr/Alternative;->exceptionSpec:Lantlr/ExceptionSpec;

    .line 164
    .line 165
    if-eqz p2, :cond_6

    .line 166
    .line 167
    iget p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 168
    .line 169
    sub-int/2addr p2, v2

    .line 170
    iput p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 171
    .line 172
    const-string p2, "}"

    .line 173
    .line 174
    invoke-virtual {p0, p2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    iget-object p1, p1, Lantlr/Alternative;->exceptionSpec:Lantlr/ExceptionSpec;

    .line 178
    .line 179
    invoke-direct {p0, p1}, Lantlr/CppCodeGenerator;->genErrorHandler(Lantlr/ExceptionSpec;)V

    .line 180
    .line 181
    .line 182
    :cond_6
    iput-boolean v0, p0, Lantlr/CppCodeGenerator;->genAST:Z

    .line 183
    .line 184
    iput-boolean v3, p0, Lantlr/CppCodeGenerator;->saveText:Z

    .line 185
    .line 186
    iput-object v1, p0, Lantlr/CppCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

    .line 187
    .line 188
    return-void

    .line 189
    :cond_7
    invoke-virtual {v4}, Lantlr/GrammarElement;->generate()V

    .line 190
    .line 191
    .line 192
    iget-object v4, v4, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    .line 193
    .line 194
    goto/16 :goto_1
.end method

.method public genBitsets(Lantlr/collections/impl/Vector;ILjava/lang/String;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 4
    .line 5
    const-string v1, ""

    .line 6
    .line 7
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    invoke-virtual {p1}, Lantlr/collections/impl/Vector;->size()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-lt v2, v3, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p1, v2}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Lantlr/collections/impl/BitSet;

    .line 24
    .line 25
    invoke-virtual {v3, p2}, Lantlr/collections/impl/BitSet;->growToInclude(I)V

    .line 26
    .line 27
    .line 28
    new-instance v4, Ljava/lang/StringBuffer;

    .line 29
    .line 30
    const-string v5, "const unsigned long "

    .line 31
    .line 32
    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v4, p3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->getBitsetName(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 43
    .line 44
    .line 45
    const-string v5, "_data_"

    .line 46
    .line 47
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 48
    .line 49
    .line 50
    const-string v5, "[] = { "

    .line 51
    .line 52
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v3}, Lantlr/collections/impl/BitSet;->toStringOfHalfWords()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 60
    .line 61
    .line 62
    const-string v5, " };"

    .line 63
    .line 64
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    invoke-virtual {p0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const-string v4, "// "

    .line 75
    .line 76
    move-object v6, v4

    .line 77
    const/4 v5, 0x0

    .line 78
    :goto_1
    invoke-interface {v0}, Lantlr/TokenManager;->getVocabulary()Lantlr/collections/impl/Vector;

    .line 79
    .line 80
    .line 81
    move-result-object v7

    .line 82
    invoke-virtual {v7}, Lantlr/collections/impl/Vector;->size()I

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    const/16 v8, 0x20

    .line 87
    .line 88
    if-lt v5, v7, :cond_2

    .line 89
    .line 90
    if-eq v6, v4, :cond_1

    .line 91
    .line 92
    invoke-virtual {p0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    :cond_1
    new-instance v4, Ljava/lang/StringBuffer;

    .line 96
    .line 97
    const-string v5, "const "

    .line 98
    .line 99
    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    sget-object v5, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 103
    .line 104
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 105
    .line 106
    .line 107
    const-string v5, "BitSet "

    .line 108
    .line 109
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v4, p3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->getBitsetName(I)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 120
    .line 121
    .line 122
    const-string v5, "("

    .line 123
    .line 124
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->getBitsetName(I)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 132
    .line 133
    .line 134
    const-string v5, "_data_,"

    .line 135
    .line 136
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v3}, Lantlr/collections/impl/BitSet;->size()I

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    div-int/2addr v3, v8

    .line 144
    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 145
    .line 146
    .line 147
    const-string v3, ");"

    .line 148
    .line 149
    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    add-int/lit8 v2, v2, 0x1

    .line 160
    .line 161
    goto/16 :goto_0

    .line 162
    .line 163
    :cond_2
    invoke-virtual {v3, v5}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 164
    .line 165
    .line 166
    move-result v7

    .line 167
    if-eqz v7, :cond_5

    .line 168
    .line 169
    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 170
    .line 171
    instance-of v7, v7, Lantlr/LexerGrammar;

    .line 172
    .line 173
    const-string v9, " "

    .line 174
    .line 175
    if-eqz v7, :cond_4

    .line 176
    .line 177
    if-gt v8, v5, :cond_3

    .line 178
    .line 179
    const/16 v7, 0x7f

    .line 180
    .line 181
    if-ge v5, v7, :cond_3

    .line 182
    .line 183
    const/16 v7, 0x5c

    .line 184
    .line 185
    if-eq v5, v7, :cond_3

    .line 186
    .line 187
    new-instance v7, Ljava/lang/StringBuffer;

    .line 188
    .line 189
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v6

    .line 193
    invoke-direct {v7, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    iget-object v6, p0, Lantlr/CodeGenerator;->charFormatter:Lantlr/CharFormatter;

    .line 197
    .line 198
    const/4 v8, 0x1

    .line 199
    invoke-interface {v6, v5, v8}, Lantlr/CharFormatter;->escapeChar(IZ)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v6

    .line 203
    invoke-virtual {v7, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 204
    .line 205
    .line 206
    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 207
    .line 208
    .line 209
    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v6

    .line 213
    goto :goto_2

    .line 214
    :cond_3
    new-instance v7, Ljava/lang/StringBuffer;

    .line 215
    .line 216
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v6

    .line 220
    invoke-direct {v7, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    const-string v6, "0x"

    .line 224
    .line 225
    invoke-virtual {v7, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 226
    .line 227
    .line 228
    const/16 v6, 0x10

    .line 229
    .line 230
    invoke-static {v5, v6}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v6

    .line 234
    invoke-virtual {v7, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 235
    .line 236
    .line 237
    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 238
    .line 239
    .line 240
    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v6

    .line 244
    goto :goto_2

    .line 245
    :cond_4
    new-instance v7, Ljava/lang/StringBuffer;

    .line 246
    .line 247
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v6

    .line 251
    invoke-direct {v7, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    invoke-interface {v0, v5}, Lantlr/TokenManager;->getTokenStringAt(I)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v6

    .line 258
    invoke-virtual {v7, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 259
    .line 260
    .line 261
    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 262
    .line 263
    .line 264
    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v6

    .line 268
    :goto_2
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 269
    .line 270
    .line 271
    move-result v7

    .line 272
    const/16 v8, 0x46

    .line 273
    .line 274
    if-le v7, v8, :cond_5

    .line 275
    .line 276
    invoke-virtual {p0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    move-object v6, v4

    .line 280
    :cond_5
    add-int/lit8 v5, v5, 0x1

    .line 281
    .line 282
    goto/16 :goto_1
.end method

.method public genBitsetsHeader(Lantlr/collections/impl/Vector;I)V
    .locals 3

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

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
    new-instance v1, Ljava/lang/StringBuffer;

    .line 24
    .line 25
    const-string v2, "static const unsigned long "

    .line 26
    .line 27
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->getBitsetName(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 35
    .line 36
    .line 37
    const-string v2, "_data_"

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 40
    .line 41
    .line 42
    const-string v2, "[];"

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
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    new-instance v1, Ljava/lang/StringBuffer;

    .line 55
    .line 56
    const-string v2, "static const "

    .line 57
    .line 58
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    sget-object v2, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 64
    .line 65
    .line 66
    const-string v2, "BitSet "

    .line 67
    .line 68
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v0}, Lantlr/CodeGenerator;->getBitsetName(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 76
    .line 77
    .line 78
    const-string v2, ";"

    .line 79
    .line 80
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    add-int/lit8 v0, v0, 0x1

    .line 91
    .line 92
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
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genLineNo(Lantlr/GrammarElement;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p1, Lantlr/AlternativeBlock;->initAction:Ljava/lang/String;

    .line 9
    .line 10
    iget p1, p1, Lantlr/GrammarElement;->line:I

    .line 11
    .line 12
    iget-object v1, p0, Lantlr/CppCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {p0, v0, p1, v1, v2}, Lantlr/CppCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0, p1}, Lantlr/CodeGenerator;->printAction(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lantlr/CppCodeGenerator;->genLineNo2()V

    .line 23
    .line 24
    .line 25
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
    const-string v3, " = "

    .line 33
    .line 34
    const-string v4, " "

    .line 35
    .line 36
    const-string v5, ";"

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
    iget-object v6, p0, Lantlr/CppCodeGenerator;->labeledElementType:Ljava/lang/String;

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
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 75
    .line 76
    .line 77
    iget-object v3, p0, Lantlr/CppCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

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
    new-instance v3, Ljava/lang/StringBuffer;

    .line 112
    .line 113
    const-string v4, "Ref"

    .line 114
    .line 115
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v2}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    invoke-virtual {p0, v1, v2}, Lantlr/CppCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    goto/16 :goto_2

    .line 133
    .line 134
    :cond_2
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;)V

    .line 135
    .line 136
    .line 137
    goto/16 :goto_2

    .line 138
    .line 139
    :cond_3
    :goto_1
    if-nez v2, :cond_4

    .line 140
    .line 141
    move-object v2, v1

    .line 142
    check-cast v2, Lantlr/AlternativeBlock;

    .line 143
    .line 144
    iget-boolean v6, v2, Lantlr/AlternativeBlock;->not:Z

    .line 145
    .line 146
    if-eqz v6, :cond_4

    .line 147
    .line 148
    iget-object v6, p0, Lantlr/CodeGenerator;->analyzer:Lantlr/LLkGrammarAnalyzer;

    .line 149
    .line 150
    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 151
    .line 152
    instance-of v7, v7, Lantlr/LexerGrammar;

    .line 153
    .line 154
    invoke-interface {v6, v2, v7}, Lantlr/LLkGrammarAnalyzer;->subruleCanBeInverted(Lantlr/AlternativeBlock;Z)Z

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    if-eqz v2, :cond_4

    .line 159
    .line 160
    new-instance v2, Ljava/lang/StringBuffer;

    .line 161
    .line 162
    iget-object v6, p0, Lantlr/CppCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 163
    .line 164
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v6

    .line 168
    invoke-direct {v2, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v4

    .line 178
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 182
    .line 183
    .line 184
    iget-object v3, p0, Lantlr/CppCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 185
    .line 186
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 200
    .line 201
    iget-boolean v2, v2, Lantlr/Grammar;->buildAST:Z

    .line 202
    .line 203
    if-eqz v2, :cond_7

    .line 204
    .line 205
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;)V

    .line 206
    .line 207
    .line 208
    goto :goto_2

    .line 209
    :cond_4
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 210
    .line 211
    iget-boolean v2, v2, Lantlr/Grammar;->buildAST:Z

    .line 212
    .line 213
    if-eqz v2, :cond_5

    .line 214
    .line 215
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->genASTDeclaration(Lantlr/AlternativeElement;)V

    .line 216
    .line 217
    .line 218
    :cond_5
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 219
    .line 220
    instance-of v2, v2, Lantlr/LexerGrammar;

    .line 221
    .line 222
    if-eqz v2, :cond_6

    .line 223
    .line 224
    new-instance v2, Ljava/lang/StringBuffer;

    .line 225
    .line 226
    sget-object v6, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 227
    .line 228
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v6

    .line 232
    invoke-direct {v2, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    const-string v6, "RefToken "

    .line 236
    .line 237
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 238
    .line 239
    .line 240
    invoke-virtual {v1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v6

    .line 244
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 245
    .line 246
    .line 247
    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 248
    .line 249
    .line 250
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    :cond_6
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 258
    .line 259
    instance-of v2, v2, Lantlr/TreeWalkerGrammar;

    .line 260
    .line 261
    if-eqz v2, :cond_7

    .line 262
    .line 263
    new-instance v2, Ljava/lang/StringBuffer;

    .line 264
    .line 265
    iget-object v6, p0, Lantlr/CppCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 266
    .line 267
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v6

    .line 271
    invoke-direct {v2, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 275
    .line 276
    .line 277
    invoke-virtual {v1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 282
    .line 283
    .line 284
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 285
    .line 286
    .line 287
    iget-object v1, p0, Lantlr/CppCodeGenerator;->labeledElementInit:Ljava/lang/String;

    .line 288
    .line 289
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 290
    .line 291
    .line 292
    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 293
    .line 294
    .line 295
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    :cond_7
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 303
    .line 304
    goto/16 :goto_0

    .line 305
    .line 306
    :cond_8
    :goto_3
    return-void
.end method

.method public genBody(Lantlr/LexerGrammar;)V
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 1
    new-instance v2, Ljava/lang/StringBuffer;

    iget-object v3, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v3}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v3, ".cpp"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lantlr/CppCodeGenerator;->outputFile:Ljava/lang/String;

    const/4 v3, 0x1

    .line 2
    iput v3, v0, Lantlr/CppCodeGenerator;->outputLine:I

    .line 3
    iget-object v4, v0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    invoke-virtual {v4, v2}, Lantlr/Tool;->openOutputFile(Ljava/lang/String;)Ljava/io/PrintWriter;

    move-result-object v2

    iput-object v2, v0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    const/4 v2, 0x0

    .line 4
    iput-boolean v2, v0, Lantlr/CppCodeGenerator;->genAST:Z

    .line 5
    iput-boolean v3, v0, Lantlr/CppCodeGenerator;->saveText:Z

    .line 6
    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 7
    iget-object v4, v0, Lantlr/CppCodeGenerator;->outputFile:Ljava/lang/String;

    invoke-virtual {v0, v4}, Lantlr/CppCodeGenerator;->genHeader(Ljava/lang/String;)V

    .line 8
    const-string v4, "pre_include_cpp"

    invoke-virtual {v0, v4}, Lantlr/CppCodeGenerator;->printHeaderAction(Ljava/lang/String;)V

    .line 9
    new-instance v4, Ljava/lang/StringBuffer;

    const-string v5, "#include \""

    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v5, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v5}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, ".hpp\""

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 10
    const-string v4, "#include <antlr/CharBuffer.hpp>"

    invoke-virtual {v0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 11
    const-string v4, "#include <antlr/TokenStreamException.hpp>"

    invoke-virtual {v0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 12
    const-string v4, "#include <antlr/TokenStreamIOException.hpp>"

    invoke-virtual {v0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 13
    const-string v4, "#include <antlr/TokenStreamRecognitionException.hpp>"

    invoke-virtual {v0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 14
    const-string v4, "#include <antlr/CharStreamException.hpp>"

    invoke-virtual {v0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 15
    const-string v4, "#include <antlr/CharStreamIOException.hpp>"

    invoke-virtual {v0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 16
    const-string v4, "#include <antlr/NoViableAltForCharException.hpp>"

    invoke-virtual {v0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 17
    iget-object v4, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v4, v4, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v4, :cond_0

    .line 18
    const-string v4, "#include <antlr/DebuggingInputBuffer.hpp>"

    invoke-virtual {v0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 19
    :cond_0
    const-string v4, ""

    invoke-virtual {v0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 20
    const-string v5, "post_include_cpp"

    invoke-virtual {v0, v5}, Lantlr/CppCodeGenerator;->printHeaderAction(Ljava/lang/String;)V

    .line 21
    sget-object v5, Lantlr/CppCodeGenerator;->nameSpace:Lantlr/NameSpace;

    if-eqz v5, :cond_1

    .line 22
    iget-object v6, v0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {v5, v6}, Lantlr/NameSpace;->emitDeclarations(Ljava/io/PrintWriter;)V

    .line 23
    :cond_1
    iget-object v5, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v5, v5, Lantlr/Grammar;->preambleAction:Lantlr/Token;

    invoke-virtual {v0, v5}, Lantlr/CppCodeGenerator;->printAction(Lantlr/Token;)V

    .line 24
    iget-object v5, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v6, v5, Lantlr/Grammar;->superClass:Ljava/lang/String;

    if-eqz v6, :cond_2

    goto :goto_0

    .line 25
    :cond_2
    invoke-virtual {v5}, Lantlr/Grammar;->getSuperClass()Ljava/lang/String;

    move-result-object v5

    const/16 v6, 0x2e

    .line 26
    invoke-virtual {v5, v6}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v7

    const/4 v8, -0x1

    if-eq v7, v8, :cond_3

    .line 27
    invoke-virtual {v5, v6}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v6

    add-int/2addr v6, v3

    invoke-virtual {v5, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v5

    .line 28
    :cond_3
    new-instance v6, Ljava/lang/StringBuffer;

    sget-object v7, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    .line 29
    :goto_0
    iget-boolean v5, v0, Lantlr/CppCodeGenerator;->noConstructors:Z

    const-string v7, "// constructor creation turned of with \'noConstructor\' option"

    if-eqz v5, :cond_4

    .line 30
    const-string v5, "#if 0"

    invoke-virtual {v0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 31
    invoke-virtual {v0, v7}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 32
    :cond_4
    new-instance v5, Ljava/lang/StringBuffer;

    iget-object v8, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v8}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-direct {v5, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v8, "::"

    invoke-virtual {v5, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v9, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v9}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v5, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v9, "("

    invoke-virtual {v5, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v10, Lantlr/CppCodeGenerator;->namespaceStd:Ljava/lang/String;

    invoke-virtual {v5, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v10, "istream& in)"

    invoke-virtual {v5, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 33
    iget v5, v0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v5, v3

    iput v5, v0, Lantlr/CodeGenerator;->tabs:I

    .line 34
    iget-object v5, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v5, v5, Lantlr/Grammar;->debuggingOutput:Z

    const-string v10, "(new "

    const-string v11, ")"

    const-string v12, ": "

    if-eqz v5, :cond_5

    .line 35
    new-instance v5, Ljava/lang/StringBuffer;

    invoke-direct {v5, v12}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v13, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v5, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v13, "DebuggingInputBuffer(new "

    invoke-virtual {v5, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v13, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v5, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v13, "CharBuffer(in)),"

    invoke-virtual {v5, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-boolean v13, v1, Lantlr/LexerGrammar;->caseSensitive:Z

    invoke-virtual {v5, v13}, Ljava/lang/StringBuffer;->append(Z)Ljava/lang/StringBuffer;

    invoke-virtual {v5, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_1

    .line 36
    :cond_5
    new-instance v5, Ljava/lang/StringBuffer;

    invoke-direct {v5, v12}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v13, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v5, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v13, "CharBuffer(in),"

    invoke-virtual {v5, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-boolean v13, v1, Lantlr/LexerGrammar;->caseSensitive:Z

    invoke-virtual {v5, v13}, Ljava/lang/StringBuffer;->append(Z)Ljava/lang/StringBuffer;

    invoke-virtual {v5, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 37
    :goto_1
    iget v5, v0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v5, v3

    iput v5, v0, Lantlr/CodeGenerator;->tabs:I

    .line 38
    const-string v5, "{"

    invoke-virtual {v0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 39
    iget v13, v0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v13, v3

    iput v13, v0, Lantlr/CodeGenerator;->tabs:I

    .line 40
    iget-object v13, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v13, v13, Lantlr/Grammar;->debuggingOutput:Z

    const-string v14, "setupDebugging();"

    const-string v15, "setSemPredNames(_semPredNames);"

    const-string v2, "setRuleNames(_ruleNames);"

    if-eqz v13, :cond_6

    .line 41
    invoke-virtual {v0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 42
    invoke-virtual {v0, v15}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 43
    invoke-virtual {v0, v14}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 44
    :cond_6
    const-string v13, "initLiterals();"

    invoke-virtual {v0, v13}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    move-object/from16 v16, v7

    .line 45
    iget v7, v0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v7, v3

    iput v7, v0, Lantlr/CodeGenerator;->tabs:I

    .line 46
    const-string v7, "}"

    invoke-virtual {v0, v7}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 47
    invoke-virtual {v0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 48
    new-instance v3, Ljava/lang/StringBuffer;

    move-object/from16 v17, v4

    iget-object v4, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v4}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v4, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v4}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v4, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, "InputBuffer& ib)"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 49
    iget v3, v0, Lantlr/CodeGenerator;->tabs:I

    const/4 v4, 0x1

    add-int/2addr v3, v4

    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 50
    iget-object v3, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v3, v3, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v3, :cond_7

    .line 51
    new-instance v3, Ljava/lang/StringBuffer;

    invoke-direct {v3, v12}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v4, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, "DebuggingInputBuffer(ib),"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-boolean v4, v1, Lantlr/LexerGrammar;->caseSensitive:Z

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Z)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_2

    .line 52
    :cond_7
    new-instance v3, Ljava/lang/StringBuffer;

    invoke-direct {v3, v12}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, "(ib,"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-boolean v4, v1, Lantlr/LexerGrammar;->caseSensitive:Z

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Z)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 53
    :goto_2
    iget v3, v0, Lantlr/CodeGenerator;->tabs:I

    const/4 v4, 0x1

    sub-int/2addr v3, v4

    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 54
    invoke-virtual {v0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 55
    iget v3, v0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v3, v4

    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 56
    iget-object v3, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v3, v3, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v3, :cond_8

    .line 57
    invoke-virtual {v0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 58
    invoke-virtual {v0, v15}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 59
    invoke-virtual {v0, v14}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 60
    :cond_8
    invoke-virtual {v0, v13}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 61
    iget v3, v0, Lantlr/CodeGenerator;->tabs:I

    const/4 v4, 0x1

    sub-int/2addr v3, v4

    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 62
    invoke-virtual {v0, v7}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    move-object/from16 v3, v17

    .line 63
    invoke-virtual {v0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 64
    new-instance v4, Ljava/lang/StringBuffer;

    iget-object v9, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v9}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-direct {v4, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v9, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v9}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v4, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v9, "(const "

    invoke-virtual {v4, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v9, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v4, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v9, "LexerSharedInputState& state)"

    invoke-virtual {v4, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 65
    iget v4, v0, Lantlr/CodeGenerator;->tabs:I

    const/4 v9, 0x1

    add-int/2addr v4, v9

    iput v4, v0, Lantlr/CodeGenerator;->tabs:I

    .line 66
    new-instance v4, Ljava/lang/StringBuffer;

    invoke-direct {v4, v12}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v6, "(state,"

    invoke-virtual {v4, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-boolean v1, v1, Lantlr/LexerGrammar;->caseSensitive:Z

    invoke-virtual {v4, v1}, Ljava/lang/StringBuffer;->append(Z)Ljava/lang/StringBuffer;

    invoke-virtual {v4, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 67
    iget v1, v0, Lantlr/CodeGenerator;->tabs:I

    const/4 v4, 0x1

    sub-int/2addr v1, v4

    iput v1, v0, Lantlr/CodeGenerator;->tabs:I

    .line 68
    invoke-virtual {v0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 69
    iget v1, v0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v1, v4

    iput v1, v0, Lantlr/CodeGenerator;->tabs:I

    .line 70
    iget-object v1, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v1, v1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v1, :cond_9

    .line 71
    invoke-virtual {v0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 72
    invoke-virtual {v0, v15}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 73
    invoke-virtual {v0, v14}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 74
    :cond_9
    invoke-virtual {v0, v13}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 75
    iget v1, v0, Lantlr/CodeGenerator;->tabs:I

    const/4 v2, 0x1

    sub-int/2addr v1, v2

    iput v1, v0, Lantlr/CodeGenerator;->tabs:I

    .line 76
    invoke-virtual {v0, v7}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 77
    invoke-virtual {v0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 78
    iget-boolean v1, v0, Lantlr/CppCodeGenerator;->noConstructors:Z

    if-eqz v1, :cond_a

    move-object/from16 v1, v16

    .line 79
    invoke-virtual {v0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 80
    const-string v1, "#endif"

    invoke-virtual {v0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 81
    :cond_a
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "void "

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v2}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "::initLiterals()"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 82
    invoke-virtual {v0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 83
    iget v1, v0, Lantlr/CodeGenerator;->tabs:I

    const/4 v2, 0x1

    add-int/2addr v1, v2

    iput v1, v0, Lantlr/CodeGenerator;->tabs:I

    .line 84
    iget-object v1, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v1, v1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v1}, Lantlr/TokenManager;->getTokenSymbolKeys()Ljava/util/Enumeration;

    move-result-object v1

    .line 85
    :cond_b
    :goto_3
    invoke-interface {v1}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v4

    if-nez v4, :cond_13

    .line 86
    iget v1, v0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v1, v2

    iput v1, v0, Lantlr/CodeGenerator;->tabs:I

    .line 87
    invoke-virtual {v0, v7}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 88
    iget-object v1, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v1, v1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v1, :cond_e

    .line 89
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "const char* "

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v2}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "::_ruleNames[] = {"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 90
    iget v1, v0, Lantlr/CodeGenerator;->tabs:I

    const/4 v2, 0x1

    add-int/2addr v1, v2

    iput v1, v0, Lantlr/CodeGenerator;->tabs:I

    .line 91
    iget-object v1, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v1, v1, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {v1}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object v1

    .line 92
    :cond_c
    :goto_4
    invoke-interface {v1}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v4

    if-nez v4, :cond_d

    .line 93
    const-string v1, "0"

    invoke-virtual {v0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 94
    iget v1, v0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v1, v2

    iput v1, v0, Lantlr/CodeGenerator;->tabs:I

    .line 95
    const-string v1, "};"

    invoke-virtual {v0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_5

    .line 96
    :cond_d
    invoke-interface {v1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lantlr/GrammarSymbol;

    .line 97
    instance-of v5, v4, Lantlr/RuleSymbol;

    if-eqz v5, :cond_c

    .line 98
    new-instance v5, Ljava/lang/StringBuffer;

    const-string v6, "\""

    invoke-direct {v5, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    check-cast v4, Lantlr/RuleSymbol;

    invoke-virtual {v4}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, "\","

    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_4

    .line 99
    :cond_e
    :goto_5
    invoke-virtual/range {p0 .. p0}, Lantlr/CppCodeGenerator;->genNextToken()V

    .line 100
    iget-object v1, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v1, v1, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {v1}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object v4

    const/4 v1, 0x0

    .line 101
    :goto_6
    invoke-interface {v4}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v2

    if-nez v2, :cond_11

    .line 102
    iget-object v1, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v2, v1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v2, :cond_f

    .line 103
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lantlr/CppCodeGenerator;->genSemPredMap(Ljava/lang/String;)V

    .line 104
    :cond_f
    iget-object v1, v0, Lantlr/CodeGenerator;->bitsetsUsed:Lantlr/collections/impl/Vector;

    iget-object v2, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    check-cast v2, Lantlr/LexerGrammar;

    iget-object v2, v2, Lantlr/LexerGrammar;->charVocabulary:Lantlr/collections/impl/BitSet;

    invoke-virtual {v2}, Lantlr/collections/impl/BitSet;->size()I

    move-result v2

    new-instance v4, Ljava/lang/StringBuffer;

    iget-object v5, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v5}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v1, v2, v4}, Lantlr/CppCodeGenerator;->genBitsets(Lantlr/collections/impl/Vector;ILjava/lang/String;)V

    .line 105
    invoke-virtual {v0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 106
    sget-object v1, Lantlr/CppCodeGenerator;->nameSpace:Lantlr/NameSpace;

    if-eqz v1, :cond_10

    .line 107
    iget-object v2, v0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {v1, v2}, Lantlr/NameSpace;->emitClosures(Ljava/io/PrintWriter;)V

    .line 108
    :cond_10
    iget-object v1, v0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {v1}, Ljava/io/PrintWriter;->close()V

    const/4 v1, 0x0

    .line 109
    iput-object v1, v0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    return-void

    .line 110
    :cond_11
    invoke-interface {v4}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lantlr/RuleSymbol;

    .line 111
    invoke-virtual {v2}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v5

    const-string v6, "mnextToken"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_12

    add-int/lit8 v5, v1, 0x1

    .line 112
    new-instance v6, Ljava/lang/StringBuffer;

    iget-object v7, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v7}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    const/4 v9, 0x0

    invoke-virtual {v0, v2, v9, v1, v6}, Lantlr/CppCodeGenerator;->genRule(Lantlr/RuleSymbol;ZILjava/lang/String;)V

    move v1, v5

    goto :goto_7

    :cond_12
    const/4 v9, 0x0

    .line 113
    :goto_7
    invoke-virtual/range {p0 .. p0}, Lantlr/CppCodeGenerator;->exitIfError()V

    goto/16 :goto_6

    :cond_13
    const/4 v9, 0x0

    .line 114
    invoke-interface {v1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 115
    invoke-virtual {v4, v9}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const/16 v6, 0x22

    if-eq v5, v6, :cond_14

    goto/16 :goto_3

    .line 116
    :cond_14
    iget-object v5, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v5, v5, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v5, v4}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    move-result-object v4

    .line 117
    instance-of v5, v4, Lantlr/StringLiteralSymbol;

    if-eqz v5, :cond_b

    .line 118
    check-cast v4, Lantlr/StringLiteralSymbol;

    .line 119
    new-instance v5, Ljava/lang/StringBuffer;

    const-string v6, "literals["

    invoke-direct {v5, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v6, "] = "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Lantlr/TokenSymbol;->getTokenType()I

    move-result v4

    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v4, ";"

    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    goto/16 :goto_3
.end method

.method public genBody(Lantlr/ParserGrammar;)V
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 120
    new-instance v0, Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v1}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, ".cpp"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lantlr/CppCodeGenerator;->outputFile:Ljava/lang/String;

    const/4 v1, 0x1

    .line 121
    iput v1, p0, Lantlr/CppCodeGenerator;->outputLine:I

    .line 122
    iget-object v2, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    invoke-virtual {v2, v0}, Lantlr/Tool;->openOutputFile(Ljava/lang/String;)Ljava/io/PrintWriter;

    move-result-object v0

    iput-object v0, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 123
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v0, v0, Lantlr/Grammar;->buildAST:Z

    iput-boolean v0, p0, Lantlr/CppCodeGenerator;->genAST:Z

    const/4 v0, 0x0

    .line 124
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 125
    iget-object v2, p0, Lantlr/CppCodeGenerator;->outputFile:Ljava/lang/String;

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->genHeader(Ljava/lang/String;)V

    .line 126
    const-string v2, "pre_include_cpp"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->printHeaderAction(Ljava/lang/String;)V

    .line 127
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v3, "#include \""

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v3}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, ".hpp\""

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 128
    const-string v2, "#include <antlr/NoViableAltException.hpp>"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 129
    const-string v2, "#include <antlr/SemanticException.hpp>"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 130
    const-string v2, "#include <antlr/ASTFactory.hpp>"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 131
    const-string v2, "post_include_cpp"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->printHeaderAction(Ljava/lang/String;)V

    .line 132
    sget-object v2, Lantlr/CppCodeGenerator;->nameSpace:Lantlr/NameSpace;

    if-eqz v2, :cond_0

    .line 133
    iget-object v3, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {v2, v3}, Lantlr/NameSpace;->emitDeclarations(Ljava/io/PrintWriter;)V

    .line 134
    :cond_0
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->preambleAction:Lantlr/Token;

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->printAction(Lantlr/Token;)V

    .line 135
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v2, Lantlr/Grammar;->superClass:Ljava/lang/String;

    if-eqz v3, :cond_1

    goto :goto_0

    .line 136
    :cond_1
    invoke-virtual {v2}, Lantlr/Grammar;->getSuperClass()Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0x2e

    .line 137
    invoke-virtual {v2, v3}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v4

    const/4 v5, -0x1

    if-eq v4, v5, :cond_2

    .line 138
    invoke-virtual {v2, v3}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v3

    add-int/2addr v3, v1

    invoke-virtual {v2, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    .line 139
    :cond_2
    new-instance v3, Ljava/lang/StringBuffer;

    sget-object v4, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    .line 140
    :goto_0
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v2, v2, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v2, :cond_5

    .line 141
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v4, "const char* "

    invoke-direct {v2, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v4}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, "::_ruleNames[] = {"

    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 142
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v2, v1

    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 143
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {v2}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object v2

    .line 144
    :cond_3
    :goto_1
    invoke-interface {v2}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v4

    if-nez v4, :cond_4

    .line 145
    const-string v2, "0"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 146
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v2, v1

    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 147
    const-string v2, "};"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_2

    .line 148
    :cond_4
    invoke-interface {v2}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lantlr/GrammarSymbol;

    .line 149
    instance-of v5, v4, Lantlr/RuleSymbol;

    if-eqz v5, :cond_3

    .line 150
    new-instance v5, Ljava/lang/StringBuffer;

    const-string v6, "\""

    invoke-direct {v5, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    check-cast v4, Lantlr/RuleSymbol;

    invoke-virtual {v4}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, "\","

    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_1

    .line 151
    :cond_5
    :goto_2
    iget-boolean v2, p0, Lantlr/CppCodeGenerator;->noConstructors:Z

    const-string v4, "// constructor creation turned of with \'noConstructor\' option"

    if-eqz v2, :cond_6

    .line 152
    const-string v2, "#if 0"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 153
    invoke-virtual {p0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 154
    :cond_6
    new-instance v2, Ljava/lang/StringBuffer;

    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v5}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v2, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v5, "::"

    invoke-virtual {v2, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v6, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v6}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 155
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v6, "("

    invoke-direct {v2, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    sget-object v7, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v2, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v7, "TokenBuffer& tokenBuf, int k)"

    invoke-virtual {v2, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 156
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v7, ": "

    invoke-direct {v2, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v8, "(tokenBuf,k)"

    invoke-virtual {v2, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 157
    const-string v2, "{"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 158
    const-string v8, "}"

    invoke-virtual {p0, v8}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 159
    const-string v9, ""

    invoke-virtual {p0, v9}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 160
    new-instance v10, Ljava/lang/StringBuffer;

    iget-object v11, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v11}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v11

    invoke-direct {v10, v11}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v11, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v11}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v10, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v10}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {p0, v10}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 161
    new-instance v10, Ljava/lang/StringBuffer;

    invoke-direct {v10, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    sget-object v11, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v10, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v11, "TokenBuffer& tokenBuf)"

    invoke-virtual {v10, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v10}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {p0, v10}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 162
    new-instance v10, Ljava/lang/StringBuffer;

    invoke-direct {v10, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v11, "(tokenBuf,"

    invoke-virtual {v10, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v11, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget v11, v11, Lantlr/Grammar;->maxk:I

    invoke-virtual {v10, v11}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v11, ")"

    invoke-virtual {v10, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v10}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {p0, v10}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 163
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 164
    invoke-virtual {p0, v8}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 165
    invoke-virtual {p0, v9}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 166
    new-instance v10, Ljava/lang/StringBuffer;

    iget-object v12, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v12}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v12

    invoke-static {v12}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    invoke-direct {v10, v12}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v12, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v12}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v10, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v10}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {p0, v10}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 167
    new-instance v10, Ljava/lang/StringBuffer;

    invoke-direct {v10, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    sget-object v12, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v10, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v12, "TokenStream& lexer, int k)"

    invoke-virtual {v10, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v10}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {p0, v10}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 168
    new-instance v10, Ljava/lang/StringBuffer;

    invoke-direct {v10, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v12, "(lexer,k)"

    invoke-virtual {v10, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v10}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {p0, v10}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 169
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 170
    invoke-virtual {p0, v8}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 171
    invoke-virtual {p0, v9}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 172
    new-instance v10, Ljava/lang/StringBuffer;

    iget-object v12, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v12}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v12

    invoke-static {v12}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    invoke-direct {v10, v12}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v12, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v12}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v10, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v10}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {p0, v10}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 173
    new-instance v10, Ljava/lang/StringBuffer;

    invoke-direct {v10, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    sget-object v6, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v10, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v6, "TokenStream& lexer)"

    invoke-virtual {v10, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v10}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 174
    new-instance v6, Ljava/lang/StringBuffer;

    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v10, "(lexer,"

    invoke-virtual {v6, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v10, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget v10, v10, Lantlr/Grammar;->maxk:I

    invoke-virtual {v6, v10}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v6, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 175
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 176
    invoke-virtual {p0, v8}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 177
    invoke-virtual {p0, v9}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 178
    new-instance v6, Ljava/lang/StringBuffer;

    iget-object v10, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v10}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v6, v10}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v10, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v10}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v6, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p0, v6}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 179
    new-instance v6, Ljava/lang/StringBuffer;

    const-string v10, "(const "

    invoke-direct {v6, v10}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    sget-object v10, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v6, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v10, "ParserSharedInputState& state)"

    invoke-virtual {v6, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 180
    new-instance v6, Ljava/lang/StringBuffer;

    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, "(state,"

    invoke-virtual {v6, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget v3, v3, Lantlr/Grammar;->maxk:I

    invoke-virtual {v6, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v6, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 181
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 182
    invoke-virtual {p0, v8}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 183
    invoke-virtual {p0, v9}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 184
    iget-boolean v2, p0, Lantlr/CppCodeGenerator;->noConstructors:Z

    if-eqz v2, :cond_7

    .line 185
    invoke-virtual {p0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 186
    const-string v2, "#endif"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 187
    :cond_7
    new-instance v2, Lantlr/collections/impl/Vector;

    invoke-direct {v2}, Lantlr/collections/impl/Vector;-><init>()V

    iput-object v2, p0, Lantlr/CppCodeGenerator;->astTypes:Lantlr/collections/impl/Vector;

    .line 188
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {v2}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object v2

    const/4 v3, 0x0

    .line 189
    :goto_3
    invoke-interface {v2}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v4

    if-nez v4, :cond_a

    .line 190
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genInitFactory(Lantlr/Grammar;)V

    .line 191
    new-instance p1, Ljava/lang/StringBuffer;

    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v0}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genTokenStrings(Ljava/lang/String;)V

    .line 192
    iget-object p1, p0, Lantlr/CodeGenerator;->bitsetsUsed:Lantlr/collections/impl/Vector;

    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v0, v0, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v0}, Lantlr/TokenManager;->maxTokenType()I

    move-result v0

    new-instance v1, Ljava/lang/StringBuffer;

    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v2}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, p1, v0, v1}, Lantlr/CppCodeGenerator;->genBitsets(Lantlr/collections/impl/Vector;ILjava/lang/String;)V

    .line 193
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v0, p1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v0, :cond_8

    .line 194
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genSemPredMap(Ljava/lang/String;)V

    .line 195
    :cond_8
    invoke-virtual {p0, v9}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 196
    invoke-virtual {p0, v9}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 197
    sget-object p1, Lantlr/CppCodeGenerator;->nameSpace:Lantlr/NameSpace;

    if-eqz p1, :cond_9

    .line 198
    iget-object v0, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {p1, v0}, Lantlr/NameSpace;->emitClosures(Ljava/io/PrintWriter;)V

    .line 199
    :cond_9
    iget-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {p1}, Ljava/io/PrintWriter;->close()V

    const/4 p1, 0x0

    .line 200
    iput-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    return-void

    .line 201
    :cond_a
    invoke-interface {v2}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lantlr/GrammarSymbol;

    .line 202
    instance-of v6, v4, Lantlr/RuleSymbol;

    if-eqz v6, :cond_c

    .line 203
    check-cast v4, Lantlr/RuleSymbol;

    .line 204
    iget-object v6, v4, Lantlr/RuleSymbol;->references:Lantlr/collections/impl/Vector;

    invoke-virtual {v6}, Lantlr/collections/impl/Vector;->size()I

    move-result v6

    if-nez v6, :cond_b

    const/4 v6, 0x1

    goto :goto_4

    :cond_b
    const/4 v6, 0x0

    :goto_4
    add-int/lit8 v7, v3, 0x1

    new-instance v8, Ljava/lang/StringBuffer;

    iget-object v10, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v10}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v8, v10}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {p0, v4, v6, v3, v8}, Lantlr/CppCodeGenerator;->genRule(Lantlr/RuleSymbol;ZILjava/lang/String;)V

    move v3, v7

    .line 205
    :cond_c
    invoke-virtual {p0}, Lantlr/CppCodeGenerator;->exitIfError()V

    goto/16 :goto_3
.end method

.method public genBody(Lantlr/TreeWalkerGrammar;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 206
    new-instance p1, Ljava/lang/StringBuffer;

    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v0}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v0, ".cpp"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lantlr/CppCodeGenerator;->outputFile:Ljava/lang/String;

    const/4 v0, 0x1

    .line 207
    iput v0, p0, Lantlr/CppCodeGenerator;->outputLine:I

    .line 208
    iget-object v1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    invoke-virtual {v1, p1}, Lantlr/Tool;->openOutputFile(Ljava/lang/String;)Ljava/io/PrintWriter;

    move-result-object p1

    iput-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 209
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->buildAST:Z

    iput-boolean p1, p0, Lantlr/CppCodeGenerator;->genAST:Z

    const/4 p1, 0x0

    .line 210
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 211
    iget-object v1, p0, Lantlr/CppCodeGenerator;->outputFile:Ljava/lang/String;

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->genHeader(Ljava/lang/String;)V

    .line 212
    const-string v1, "pre_include_cpp"

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->printHeaderAction(Ljava/lang/String;)V

    .line 213
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "#include \""

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v2}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, ".hpp\""

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 214
    const-string v1, "#include <antlr/Token.hpp>"

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 215
    const-string v1, "#include <antlr/AST.hpp>"

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 216
    const-string v1, "#include <antlr/NoViableAltException.hpp>"

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 217
    const-string v1, "#include <antlr/MismatchedTokenException.hpp>"

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 218
    const-string v1, "#include <antlr/SemanticException.hpp>"

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 219
    const-string v1, "#include <antlr/BitSet.hpp>"

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 220
    const-string v1, "post_include_cpp"

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->printHeaderAction(Ljava/lang/String;)V

    .line 221
    sget-object v1, Lantlr/CppCodeGenerator;->nameSpace:Lantlr/NameSpace;

    if-eqz v1, :cond_0

    .line 222
    iget-object v2, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {v1, v2}, Lantlr/NameSpace;->emitDeclarations(Ljava/io/PrintWriter;)V

    .line 223
    :cond_0
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v1, v1, Lantlr/Grammar;->preambleAction:Lantlr/Token;

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->printAction(Lantlr/Token;)V

    .line 224
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v1, Lantlr/Grammar;->superClass:Ljava/lang/String;

    if-eqz v2, :cond_1

    goto :goto_0

    .line 225
    :cond_1
    invoke-virtual {v1}, Lantlr/Grammar;->getSuperClass()Ljava/lang/String;

    move-result-object v1

    const/16 v2, 0x2e

    .line 226
    invoke-virtual {v1, v2}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v3

    const/4 v4, -0x1

    if-eq v3, v4, :cond_2

    .line 227
    invoke-virtual {v1, v2}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v2

    add-int/2addr v2, v0

    invoke-virtual {v1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    .line 228
    :cond_2
    new-instance v2, Ljava/lang/StringBuffer;

    sget-object v3, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 229
    :goto_0
    iget-boolean v1, p0, Lantlr/CppCodeGenerator;->noConstructors:Z

    const-string v2, "// constructor creation turned of with \'noConstructor\' option"

    if-eqz v1, :cond_3

    .line 230
    const-string v1, "#if 0"

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 231
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 232
    :cond_3
    new-instance v1, Ljava/lang/StringBuffer;

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v3}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v3, "::"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v4}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, "()"

    invoke-virtual {v1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 233
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v4, "\t: "

    invoke-direct {v1, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    sget-object v4, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, "TreeParser() {"

    invoke-virtual {v1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 234
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 235
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 236
    const-string v1, "}"

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 237
    iget-boolean v1, p0, Lantlr/CppCodeGenerator;->noConstructors:Z

    if-eqz v1, :cond_4

    .line 238
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 239
    const-string v1, "#endif"

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 240
    :cond_4
    const-string v1, ""

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 241
    new-instance v2, Lantlr/collections/impl/Vector;

    invoke-direct {v2}, Lantlr/collections/impl/Vector;-><init>()V

    iput-object v2, p0, Lantlr/CppCodeGenerator;->astTypes:Lantlr/collections/impl/Vector;

    .line 242
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {v2}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object v2

    const/4 v4, 0x0

    .line 243
    :goto_1
    invoke-interface {v2}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v5

    if-nez v5, :cond_6

    .line 244
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genInitFactory(Lantlr/Grammar;)V

    .line 245
    new-instance p1, Ljava/lang/StringBuffer;

    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v0}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genTokenStrings(Ljava/lang/String;)V

    .line 246
    iget-object p1, p0, Lantlr/CodeGenerator;->bitsetsUsed:Lantlr/collections/impl/Vector;

    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v0, v0, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v0}, Lantlr/TokenManager;->maxTokenType()I

    move-result v0

    new-instance v2, Ljava/lang/StringBuffer;

    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v4}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v2, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, p1, v0, v2}, Lantlr/CppCodeGenerator;->genBitsets(Lantlr/collections/impl/Vector;ILjava/lang/String;)V

    .line 247
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 248
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 249
    sget-object p1, Lantlr/CppCodeGenerator;->nameSpace:Lantlr/NameSpace;

    if-eqz p1, :cond_5

    .line 250
    iget-object v0, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {p1, v0}, Lantlr/NameSpace;->emitClosures(Ljava/io/PrintWriter;)V

    .line 251
    :cond_5
    iget-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {p1}, Ljava/io/PrintWriter;->close()V

    const/4 p1, 0x0

    .line 252
    iput-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    return-void

    .line 253
    :cond_6
    invoke-interface {v2}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lantlr/GrammarSymbol;

    .line 254
    instance-of v6, v5, Lantlr/RuleSymbol;

    if-eqz v6, :cond_8

    .line 255
    check-cast v5, Lantlr/RuleSymbol;

    .line 256
    iget-object v6, v5, Lantlr/RuleSymbol;->references:Lantlr/collections/impl/Vector;

    invoke-virtual {v6}, Lantlr/collections/impl/Vector;->size()I

    move-result v6

    if-nez v6, :cond_7

    const/4 v6, 0x1

    goto :goto_2

    :cond_7
    const/4 v6, 0x0

    :goto_2
    add-int/lit8 v7, v4, 0x1

    new-instance v8, Ljava/lang/StringBuffer;

    iget-object v9, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v9}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-direct {v8, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {p0, v5, v6, v4, v8}, Lantlr/CppCodeGenerator;->genRule(Lantlr/RuleSymbol;ZILjava/lang/String;)V

    move v4, v7

    .line 257
    :cond_8
    invoke-virtual {p0}, Lantlr/CppCodeGenerator;->exitIfError()V

    goto/16 :goto_1
.end method

.method public genCases(Lantlr/collections/impl/BitSet;)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->DEBUG_CPP_CODE_GENERATOR:Z

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    :cond_0
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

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
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    invoke-virtual {p1}, Lantlr/collections/impl/BitSet;->toArray()[I

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const/4 v0, 0x0

    .line 38
    :goto_0
    array-length v1, p1

    .line 39
    if-lt v0, v1, :cond_2

    .line 40
    .line 41
    return-void

    .line 42
    :cond_2
    const-string v1, ""

    .line 43
    .line 44
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    new-instance v2, Ljava/lang/StringBuffer;

    .line 48
    .line 49
    const-string v3, "case "

    .line 50
    .line 51
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    aget v3, p1, v0

    .line 55
    .line 56
    invoke-direct {p0, v3}, Lantlr/CppCodeGenerator;->getValueString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 61
    .line 62
    .line 63
    const-string v3, ":"

    .line 64
    .line 65
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->_println(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    add-int/lit8 v0, v0, 0x1

    .line 79
    .line 80
    goto :goto_0
.end method

.method public genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/CppBlockFinishingInfo;
    .locals 26

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 1
    new-instance v2, Lantlr/CppBlockFinishingInfo;

    invoke-direct {v2}, Lantlr/CppBlockFinishingInfo;-><init>()V

    .line 2
    iget-boolean v3, v0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-nez v3, :cond_0

    iget-boolean v3, v0, Lantlr/CppCodeGenerator;->DEBUG_CPP_CODE_GENERATOR:Z

    if-eqz v3, :cond_1

    :cond_0
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v4, Ljava/lang/StringBuffer;

    const-string v5, "genCommonBlk("

    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v5, ")"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 3
    :cond_1
    iget-boolean v3, v0, Lantlr/CppCodeGenerator;->genAST:Z

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v3, :cond_2

    .line 4
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getAutoGen()Z

    move-result v6

    if-eqz v6, :cond_2

    const/4 v6, 0x1

    goto :goto_0

    :cond_2
    const/4 v6, 0x0

    :goto_0
    iput-boolean v6, v0, Lantlr/CppCodeGenerator;->genAST:Z

    .line 5
    iget-boolean v6, v0, Lantlr/CppCodeGenerator;->saveText:Z

    if-eqz v6, :cond_3

    .line 6
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getAutoGen()Z

    move-result v7

    if-eqz v7, :cond_3

    const/4 v7, 0x1

    goto :goto_1

    :cond_3
    const/4 v7, 0x0

    :goto_1
    iput-boolean v7, v0, Lantlr/CppCodeGenerator;->saveText:Z

    .line 7
    iget-boolean v7, v1, Lantlr/AlternativeBlock;->not:Z

    const-string v8, ""

    if-eqz v7, :cond_8

    .line 8
    iget-object v7, v0, Lantlr/CodeGenerator;->analyzer:Lantlr/LLkGrammarAnalyzer;

    iget-object v9, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v9, v9, Lantlr/LexerGrammar;

    invoke-interface {v7, v1, v9}, Lantlr/LLkGrammarAnalyzer;->subruleCanBeInverted(Lantlr/AlternativeBlock;Z)Z

    move-result v7

    if-eqz v7, :cond_8

    .line 9
    iget-object v3, v0, Lantlr/CodeGenerator;->analyzer:Lantlr/LLkGrammarAnalyzer;

    invoke-interface {v3, v4, v1}, Lantlr/LLkGrammarAnalyzer;->look(ILantlr/AlternativeBlock;)Lantlr/Lookahead;

    move-result-object v3

    .line 10
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_4

    iget v4, v0, Lantlr/CppCodeGenerator;->syntacticPredLevel:I

    if-nez v4, :cond_4

    .line 11
    new-instance v4, Ljava/lang/StringBuffer;

    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getLabel()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v5, " = "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v5, v0, Lantlr/CppCodeGenerator;->lt1Value:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, ";"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 12
    :cond_4
    invoke-direct/range {p0 .. p1}, Lantlr/CppCodeGenerator;->genElementAST(Lantlr/AlternativeElement;)V

    .line 13
    iget-object v1, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v1, v1, Lantlr/TreeWalkerGrammar;

    if-eqz v1, :cond_6

    .line 14
    iget-boolean v1, v0, Lantlr/CppCodeGenerator;->usingCustomAST:Z

    if-eqz v1, :cond_5

    .line 15
    new-instance v1, Ljava/lang/StringBuffer;

    sget-object v4, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v4, "RefAST"

    invoke-virtual {v1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, "(_t),"

    invoke-virtual {v1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v8

    goto :goto_2

    .line 16
    :cond_5
    const-string v8, "_t,"

    .line 17
    :cond_6
    :goto_2
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v4, "match("

    invoke-direct {v1, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v3, v3, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->markBitsetForGen(Lantlr/collections/impl/BitSet;)I

    move-result v3

    invoke-virtual {v0, v3}, Lantlr/CodeGenerator;->getBitsetName(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, ");"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 18
    iget-object v1, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v1, v1, Lantlr/TreeWalkerGrammar;

    if-eqz v1, :cond_7

    .line 19
    const-string v1, "_t = _t->getNextSibling();"

    invoke-virtual {v0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    :cond_7
    return-object v2

    .line 20
    :cond_8
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getAlternatives()Lantlr/collections/impl/Vector;

    move-result-object v7

    invoke-virtual {v7}, Lantlr/collections/impl/Vector;->size()I

    move-result v7

    if-ne v7, v4, :cond_b

    .line 21
    invoke-virtual {v1, v5}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    move-result-object v7

    .line 22
    iget-object v9, v7, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    if-eqz v9, :cond_9

    .line 23
    iget-object v9, v0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 24
    iget-object v10, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v10}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v10

    .line 25
    invoke-virtual {v1, v5}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    move-result-object v11

    iget-object v11, v11, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    invoke-virtual {v11}, Lantlr/GrammarElement;->getLine()I

    move-result v11

    .line 26
    invoke-virtual {v1, v5}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    move-result-object v12

    iget-object v12, v12, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    invoke-virtual {v12}, Lantlr/GrammarElement;->getColumn()I

    move-result v12

    .line 27
    const-string v13, "Syntactic predicate superfluous for single alternative"

    invoke-virtual {v9, v13, v10, v11, v12}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    :cond_9
    if-eqz p2, :cond_b

    .line 28
    iget-object v3, v7, Lantlr/Alternative;->semPred:Ljava/lang/String;

    if-eqz v3, :cond_a

    .line 29
    iget v4, v1, Lantlr/GrammarElement;->line:I

    invoke-virtual {v0, v3, v4}, Lantlr/CppCodeGenerator;->genSemPred(Ljava/lang/String;I)V

    .line 30
    :cond_a
    invoke-virtual {v0, v7, v1}, Lantlr/CppCodeGenerator;->genAlt(Lantlr/Alternative;Lantlr/AlternativeBlock;)V

    return-object v2

    :cond_b
    const/4 v7, 0x0

    const/4 v9, 0x0

    .line 31
    :goto_3
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getAlternatives()Lantlr/collections/impl/Vector;

    move-result-object v10

    invoke-virtual {v10}, Lantlr/collections/impl/Vector;->size()I

    move-result v10

    if-lt v7, v10, :cond_31

    .line 32
    iget v7, v0, Lantlr/CodeGenerator;->makeSwitchThreshold:I

    const-string v10, "{"

    const-string v11, "_t = ASTNULL;"

    const-string v12, " )"

    const-string v13, "if (_t == "

    const-string v14, "}"

    if-lt v9, v7, :cond_10

    .line 33
    invoke-direct {v0, v4}, Lantlr/CppCodeGenerator;->lookaheadString(I)Ljava/lang/String;

    move-result-object v7

    .line 34
    iget-object v9, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v9, v9, Lantlr/TreeWalkerGrammar;

    if-eqz v9, :cond_c

    .line 35
    new-instance v9, Ljava/lang/StringBuffer;

    invoke-direct {v9, v13}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v15, v0, Lantlr/CppCodeGenerator;->labeledElementASTInit:Ljava/lang/String;

    invoke-virtual {v9, v15}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v9, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v0, v9}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 36
    iget v9, v0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v9, v4

    iput v9, v0, Lantlr/CodeGenerator;->tabs:I

    .line 37
    invoke-virtual {v0, v11}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 38
    iget v9, v0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v9, v4

    iput v9, v0, Lantlr/CodeGenerator;->tabs:I

    .line 39
    :cond_c
    new-instance v9, Ljava/lang/StringBuffer;

    const-string v15, "switch ( "

    invoke-direct {v9, v15}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v7, ") {"

    invoke-virtual {v9, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v0, v7}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    const/4 v7, 0x0

    .line 40
    :goto_4
    iget-object v9, v1, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    invoke-virtual {v9}, Lantlr/collections/impl/Vector;->size()I

    move-result v9

    if-lt v7, v9, :cond_d

    .line 41
    const-string v7, "default:"

    invoke-virtual {v0, v7}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 42
    iget v7, v0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v7, v4

    iput v7, v0, Lantlr/CodeGenerator;->tabs:I

    move-object/from16 v17, v8

    const/4 v5, 0x1

    goto :goto_6

    .line 43
    :cond_d
    invoke-virtual {v1, v7}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    move-result-object v9

    .line 44
    invoke-static {v9}, Lantlr/CppCodeGenerator;->suitableForCaseExpression(Lantlr/Alternative;)Z

    move-result v15

    if-nez v15, :cond_e

    move-object/from16 v17, v8

    goto :goto_5

    .line 45
    :cond_e
    iget-object v15, v9, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    aget-object v15, v15, v4

    .line 46
    iget-object v5, v15, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    invoke-virtual {v5}, Lantlr/collections/impl/BitSet;->degree()I

    move-result v5

    if-nez v5, :cond_f

    invoke-virtual {v15}, Lantlr/Lookahead;->containsEpsilon()Z

    move-result v5

    if-nez v5, :cond_f

    .line 47
    iget-object v5, v0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 48
    iget-object v15, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v15}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v15

    .line 49
    iget-object v4, v9, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    invoke-virtual {v4}, Lantlr/GrammarElement;->getLine()I

    move-result v4

    iget-object v9, v9, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    invoke-virtual {v9}, Lantlr/GrammarElement;->getColumn()I

    move-result v9

    move-object/from16 v17, v8

    .line 50
    const-string v8, "Alternate omitted due to empty prediction set"

    invoke-virtual {v5, v8, v15, v4, v9}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    goto :goto_5

    :cond_f
    move-object/from16 v17, v8

    .line 51
    iget-object v4, v15, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    invoke-virtual {v0, v4}, Lantlr/CppCodeGenerator;->genCases(Lantlr/collections/impl/BitSet;)V

    .line 52
    invoke-virtual {v0, v10}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 53
    iget v4, v0, Lantlr/CodeGenerator;->tabs:I

    const/4 v5, 0x1

    add-int/2addr v4, v5

    iput v4, v0, Lantlr/CodeGenerator;->tabs:I

    .line 54
    invoke-virtual {v0, v9, v1}, Lantlr/CppCodeGenerator;->genAlt(Lantlr/Alternative;Lantlr/AlternativeBlock;)V

    .line 55
    const-string v4, "break;"

    invoke-virtual {v0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 56
    iget v4, v0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v4, v5

    iput v4, v0, Lantlr/CodeGenerator;->tabs:I

    .line 57
    invoke-virtual {v0, v14}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    :goto_5
    add-int/lit8 v7, v7, 0x1

    move-object/from16 v8, v17

    const/4 v4, 0x1

    const/4 v5, 0x0

    goto :goto_4

    :cond_10
    move-object/from16 v17, v8

    const/4 v5, 0x0

    .line 58
    :goto_6
    iget-object v4, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v7, v4, Lantlr/LexerGrammar;

    if-eqz v7, :cond_11

    iget v4, v4, Lantlr/Grammar;->maxk:I

    goto :goto_7

    :cond_11
    const/4 v4, 0x0

    :goto_7
    const/4 v7, 0x0

    const/4 v8, 0x0

    :goto_8
    if-gez v4, :cond_16

    move-object/from16 v1, v17

    const/4 v4, 0x1

    :goto_9
    if-le v4, v7, :cond_15

    .line 59
    iput-boolean v3, v0, Lantlr/CppCodeGenerator;->genAST:Z

    .line 60
    iput-boolean v6, v0, Lantlr/CppCodeGenerator;->saveText:Z

    if-eqz v5, :cond_13

    .line 61
    iget v3, v0, Lantlr/CodeGenerator;->tabs:I

    const/4 v4, 0x1

    sub-int/2addr v3, v4

    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    .line 62
    new-instance v3, Ljava/lang/StringBuffer;

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v3, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v14}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v2, Lantlr/CppBlockFinishingInfo;->postscript:Ljava/lang/String;

    .line 63
    iput-boolean v4, v2, Lantlr/CppBlockFinishingInfo;->generatedSwitch:Z

    if-lez v8, :cond_12

    const/4 v4, 0x1

    goto :goto_a

    :cond_12
    const/4 v4, 0x0

    .line 64
    :goto_a
    iput-boolean v4, v2, Lantlr/CppBlockFinishingInfo;->generatedAnIf:Z

    goto :goto_c

    .line 65
    :cond_13
    iput-object v1, v2, Lantlr/CppBlockFinishingInfo;->postscript:Ljava/lang/String;

    const/4 v1, 0x0

    .line 66
    iput-boolean v1, v2, Lantlr/CppBlockFinishingInfo;->generatedSwitch:Z

    if-lez v8, :cond_14

    const/4 v4, 0x1

    goto :goto_b

    :cond_14
    const/4 v4, 0x0

    .line 67
    :goto_b
    iput-boolean v4, v2, Lantlr/CppBlockFinishingInfo;->generatedAnIf:Z

    :goto_c
    return-object v2

    .line 68
    :cond_15
    iget v9, v0, Lantlr/CodeGenerator;->tabs:I

    const/4 v10, 0x1

    sub-int/2addr v9, v10

    iput v9, v0, Lantlr/CodeGenerator;->tabs:I

    .line 69
    new-instance v9, Ljava/lang/StringBuffer;

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v9, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v14}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    add-int/lit8 v4, v4, 0x1

    goto :goto_9

    .line 70
    :cond_16
    iget-boolean v9, v0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-nez v9, :cond_18

    iget-boolean v9, v0, Lantlr/CppCodeGenerator;->DEBUG_CPP_CODE_GENERATOR:Z

    if-eqz v9, :cond_17

    goto :goto_d

    :cond_17
    move/from16 v18, v3

    goto :goto_e

    :cond_18
    :goto_d
    sget-object v9, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v15, Ljava/lang/StringBuffer;

    move/from16 v18, v3

    const-string v3, "checking depth "

    invoke-direct {v15, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v15, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v15}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v9, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    :goto_e
    const/4 v3, 0x0

    .line 71
    :goto_f
    iget-object v9, v1, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    invoke-virtual {v9}, Lantlr/collections/impl/Vector;->size()I

    move-result v9

    if-lt v3, v9, :cond_19

    add-int/lit8 v4, v4, -0x1

    move/from16 v3, v18

    goto/16 :goto_8

    .line 72
    :cond_19
    invoke-virtual {v1, v3}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    move-result-object v9

    .line 73
    iget-boolean v15, v0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-nez v15, :cond_1b

    iget-boolean v15, v0, Lantlr/CppCodeGenerator;->DEBUG_CPP_CODE_GENERATOR:Z

    if-eqz v15, :cond_1a

    goto :goto_10

    :cond_1a
    move/from16 v19, v6

    move-object/from16 p2, v14

    goto :goto_11

    :cond_1b
    :goto_10
    sget-object v15, Ljava/lang/System;->out:Ljava/io/PrintStream;

    move/from16 v19, v6

    new-instance v6, Ljava/lang/StringBuffer;

    move-object/from16 p2, v14

    const-string v14, "genAlt: "

    invoke-direct {v6, v14}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v15, v6}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    :goto_11
    if-eqz v5, :cond_1d

    .line 74
    invoke-static {v9}, Lantlr/CppCodeGenerator;->suitableForCaseExpression(Lantlr/Alternative;)Z

    move-result v6

    if-eqz v6, :cond_1d

    .line 75
    iget-boolean v6, v0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-nez v6, :cond_1c

    iget-boolean v6, v0, Lantlr/CppCodeGenerator;->DEBUG_CPP_CODE_GENERATOR:Z

    if-eqz v6, :cond_22

    .line 76
    :cond_1c
    sget-object v6, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v9, "ignoring alt because it was in the switch"

    invoke-virtual {v6, v9}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    goto :goto_14

    .line 77
    :cond_1d
    iget-object v6, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v14, v6, Lantlr/LexerGrammar;

    if-eqz v14, :cond_24

    .line 78
    iget v14, v9, Lantlr/Alternative;->lookaheadDepth:I

    const v15, 0x7fffffff

    if-ne v14, v15, :cond_1e

    .line 79
    iget v14, v6, Lantlr/Grammar;->maxk:I

    :cond_1e
    :goto_12
    const/4 v6, 0x1

    if-lt v14, v6, :cond_20

    .line 80
    iget-object v6, v9, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    aget-object v6, v6, v14

    invoke-virtual {v6}, Lantlr/Lookahead;->containsEpsilon()Z

    move-result v6

    if-nez v6, :cond_1f

    goto :goto_13

    :cond_1f
    add-int/lit8 v14, v14, -0x1

    goto :goto_12

    :cond_20
    :goto_13
    if-eq v14, v4, :cond_23

    .line 81
    iget-boolean v6, v0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    if-nez v6, :cond_21

    iget-boolean v6, v0, Lantlr/CppCodeGenerator;->DEBUG_CPP_CODE_GENERATOR:Z

    if-eqz v6, :cond_22

    .line 82
    :cond_21
    sget-object v6, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v9, Ljava/lang/StringBuffer;

    const-string v15, "ignoring alt because effectiveDepth!=altDepth;"

    invoke-direct {v9, v15}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v14}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v14, "!="

    invoke-virtual {v9, v14}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v9, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v6, v9}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    :cond_22
    :goto_14
    move-object/from16 v21, v2

    move/from16 v23, v3

    move/from16 v20, v4

    move/from16 v22, v5

    move-object/from16 v25, v10

    const/4 v2, 0x1

    move-object/from16 v3, p2

    goto/16 :goto_1c

    .line 83
    :cond_23
    invoke-virtual {v0, v9, v14}, Lantlr/CppCodeGenerator;->lookaheadIsEmpty(Lantlr/Alternative;I)Z

    move-result v6

    .line 84
    invoke-virtual {v0, v9, v14}, Lantlr/CppCodeGenerator;->getLookaheadTestExpression(Lantlr/Alternative;I)Ljava/lang/String;

    move-result-object v14

    goto :goto_15

    .line 85
    :cond_24
    iget v6, v6, Lantlr/Grammar;->maxk:I

    invoke-virtual {v0, v9, v6}, Lantlr/CppCodeGenerator;->lookaheadIsEmpty(Lantlr/Alternative;I)Z

    move-result v6

    .line 86
    iget-object v14, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget v14, v14, Lantlr/Grammar;->maxk:I

    invoke-virtual {v0, v9, v14}, Lantlr/CppCodeGenerator;->getLookaheadTestExpression(Lantlr/Alternative;I)Ljava/lang/String;

    move-result-object v14

    .line 87
    :goto_15
    iget-object v15, v9, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    const/16 v16, 0x1

    aget-object v15, v15, v16

    iget-object v15, v15, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    invoke-virtual {v15}, Lantlr/collections/impl/BitSet;->degree()I

    move-result v15

    move/from16 v20, v4

    const-string v4, "else if "

    move/from16 v22, v5

    const-string v5, "if "

    move/from16 v23, v3

    const-string v3, " {"

    move/from16 v24, v7

    const/16 v7, 0x7f

    if-le v15, v7, :cond_27

    .line 88
    invoke-static {v9}, Lantlr/CppCodeGenerator;->suitableForCaseExpression(Lantlr/Alternative;)Z

    move-result v7

    if-eqz v7, :cond_27

    if-nez v8, :cond_26

    .line 89
    iget-object v4, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v4, v4, Lantlr/TreeWalkerGrammar;

    if-eqz v4, :cond_25

    .line 90
    new-instance v4, Ljava/lang/StringBuffer;

    invoke-direct {v4, v13}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v6, v0, Lantlr/CppCodeGenerator;->labeledElementASTInit:Ljava/lang/String;

    invoke-virtual {v4, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 91
    iget v4, v0, Lantlr/CodeGenerator;->tabs:I

    const/4 v6, 0x1

    add-int/2addr v4, v6

    iput v4, v0, Lantlr/CodeGenerator;->tabs:I

    .line 92
    invoke-virtual {v0, v11}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 93
    iget v4, v0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v4, v6

    iput v4, v0, Lantlr/CodeGenerator;->tabs:I

    .line 94
    :cond_25
    new-instance v4, Ljava/lang/StringBuffer;

    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v14}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    :goto_16
    move-object/from16 v21, v2

    move-object/from16 v25, v10

    goto/16 :goto_1a

    .line 95
    :cond_26
    new-instance v5, Ljava/lang/StringBuffer;

    invoke-direct {v5, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v14}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_16

    .line 96
    :cond_27
    const-string v7, "else {"

    if-eqz v6, :cond_29

    .line 97
    iget-object v6, v9, Lantlr/Alternative;->semPred:Ljava/lang/String;

    if-nez v6, :cond_29

    .line 98
    iget-object v6, v9, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    if-nez v6, :cond_29

    if-nez v8, :cond_28

    .line 99
    invoke-virtual {v0, v10}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    :goto_17
    const/4 v6, 0x0

    goto :goto_18

    .line 100
    :cond_28
    invoke-virtual {v0, v7}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_17

    .line 101
    :goto_18
    iput-boolean v6, v2, Lantlr/CppBlockFinishingInfo;->needAnErrorClause:Z

    goto :goto_16

    :cond_29
    const/4 v6, 0x0

    .line 102
    iget-object v15, v9, Lantlr/Alternative;->semPred:Ljava/lang/String;

    if-eqz v15, :cond_2c

    .line 103
    new-instance v15, Lantlr/ActionTransInfo;

    invoke-direct {v15}, Lantlr/ActionTransInfo;-><init>()V

    .line 104
    iget-object v6, v9, Lantlr/Alternative;->semPred:Ljava/lang/String;

    move-object/from16 v21, v2

    .line 105
    iget v2, v1, Lantlr/GrammarElement;->line:I

    move-object/from16 v25, v10

    .line 106
    iget-object v10, v0, Lantlr/CppCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 107
    invoke-virtual {v0, v6, v2, v10, v15}, Lantlr/CppCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    move-result-object v2

    .line 108
    iget-object v6, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v10, v6, Lantlr/Grammar;->debuggingOutput:Z

    const-string v15, "))"

    const-string v1, "("

    if-eqz v10, :cond_2b

    .line 109
    instance-of v10, v6, Lantlr/ParserGrammar;

    if-nez v10, :cond_2a

    instance-of v6, v6, Lantlr/LexerGrammar;

    if-eqz v6, :cond_2b

    .line 110
    :cond_2a
    new-instance v6, Ljava/lang/StringBuffer;

    invoke-direct {v6, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v14}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, "&& fireSemanticPredicateEvaluated(antlr.debug.SemanticPredicateEvent.PREDICTING,"

    invoke-virtual {v6, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 111
    iget-object v1, v0, Lantlr/CodeGenerator;->charFormatter:Lantlr/CharFormatter;

    invoke-interface {v1, v2}, Lantlr/CharFormatter;->escapeString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lantlr/CppCodeGenerator;->addSemPred(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v6, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v1, ","

    invoke-virtual {v6, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6, v15}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 112
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v14

    goto :goto_19

    .line 113
    :cond_2b
    new-instance v6, Ljava/lang/StringBuffer;

    invoke-direct {v6, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v14}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, "&&("

    invoke-virtual {v6, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6, v15}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v14

    goto :goto_19

    :cond_2c
    move-object/from16 v21, v2

    move-object/from16 v25, v10

    :goto_19
    if-lez v8, :cond_2e

    .line 114
    iget-object v1, v9, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    if-eqz v1, :cond_2d

    .line 115
    invoke-virtual {v0, v7}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 116
    iget v1, v0, Lantlr/CodeGenerator;->tabs:I

    const/4 v2, 0x1

    add-int/2addr v1, v2

    iput v1, v0, Lantlr/CodeGenerator;->tabs:I

    .line 117
    iget-object v1, v9, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    invoke-virtual {v0, v1, v14}, Lantlr/CppCodeGenerator;->genSynPred(Lantlr/SynPredBlock;Ljava/lang/String;)V

    add-int/lit8 v7, v24, 0x1

    goto :goto_1b

    .line 118
    :cond_2d
    new-instance v1, Ljava/lang/StringBuffer;

    invoke-direct {v1, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v14}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_1a

    .line 119
    :cond_2e
    iget-object v1, v9, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    if-eqz v1, :cond_2f

    .line 120
    invoke-virtual {v0, v1, v14}, Lantlr/CppCodeGenerator;->genSynPred(Lantlr/SynPredBlock;Ljava/lang/String;)V

    goto :goto_1a

    .line 121
    :cond_2f
    iget-object v1, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v1, v1, Lantlr/TreeWalkerGrammar;

    if-eqz v1, :cond_30

    .line 122
    new-instance v1, Ljava/lang/StringBuffer;

    invoke-direct {v1, v13}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, v0, Lantlr/CppCodeGenerator;->labeledElementASTInit:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 123
    iget v1, v0, Lantlr/CodeGenerator;->tabs:I

    const/4 v2, 0x1

    add-int/2addr v1, v2

    iput v1, v0, Lantlr/CodeGenerator;->tabs:I

    .line 124
    invoke-virtual {v0, v11}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 125
    iget v1, v0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v1, v2

    iput v1, v0, Lantlr/CodeGenerator;->tabs:I

    .line 126
    :cond_30
    new-instance v1, Ljava/lang/StringBuffer;

    invoke-direct {v1, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v14}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    :goto_1a
    move/from16 v7, v24

    :goto_1b
    add-int/lit8 v8, v8, 0x1

    .line 127
    iget v1, v0, Lantlr/CodeGenerator;->tabs:I

    const/4 v2, 0x1

    add-int/2addr v1, v2

    iput v1, v0, Lantlr/CodeGenerator;->tabs:I

    move-object/from16 v1, p1

    .line 128
    invoke-virtual {v0, v9, v1}, Lantlr/CppCodeGenerator;->genAlt(Lantlr/Alternative;Lantlr/AlternativeBlock;)V

    .line 129
    iget v3, v0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v3, v2

    iput v3, v0, Lantlr/CodeGenerator;->tabs:I

    move-object/from16 v3, p2

    .line 130
    invoke-virtual {v0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    :goto_1c
    add-int/lit8 v4, v23, 0x1

    move-object v14, v3

    move v3, v4

    move/from16 v6, v19

    move/from16 v4, v20

    move-object/from16 v2, v21

    move/from16 v5, v22

    move-object/from16 v10, v25

    goto/16 :goto_f

    :cond_31
    move-object/from16 v21, v2

    move/from16 v18, v3

    move/from16 v19, v6

    move-object/from16 v17, v8

    const/4 v2, 0x1

    .line 131
    invoke-virtual {v1, v7}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    move-result-object v3

    .line 132
    invoke-static {v3}, Lantlr/CppCodeGenerator;->suitableForCaseExpression(Lantlr/Alternative;)Z

    move-result v3

    if-eqz v3, :cond_32

    add-int/lit8 v9, v9, 0x1

    :cond_32
    add-int/lit8 v7, v7, 0x1

    move-object/from16 v8, v17

    move/from16 v3, v18

    move/from16 v6, v19

    move-object/from16 v2, v21

    const/4 v4, 0x1

    const/4 v5, 0x0

    goto/16 :goto_3
.end method

.method public genHeader(Ljava/lang/String;)V
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    const-string v1, "/* $ANTLR "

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
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 46
    .line 47
    .line 48
    const-string p1, "\"$ */"

    .line 49
    .line 50
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public genInclude(Lantlr/LexerGrammar;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v1}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, ".hpp"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lantlr/CppCodeGenerator;->outputFile:Ljava/lang/String;

    const/4 v1, 0x1

    .line 2
    iput v1, p0, Lantlr/CppCodeGenerator;->outputLine:I

    .line 3
    iget-object v2, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    invoke-virtual {v2, v0}, Lantlr/Tool;->openOutputFile(Ljava/lang/String;)Ljava/io/PrintWriter;

    move-result-object v0

    iput-object v0, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Lantlr/CppCodeGenerator;->genAST:Z

    .line 5
    iput-boolean v1, p0, Lantlr/CppCodeGenerator;->saveText:Z

    .line 6
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 7
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v3, "#ifndef INC_"

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v3}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, "_hpp_"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 8
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v4, "#define INC_"

    invoke-direct {v2, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v4}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 9
    const-string v2, ""

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 10
    const-string v3, "pre_include_hpp"

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->printHeaderAction(Ljava/lang/String;)V

    .line 11
    const-string v3, "#include <antlr/config.hpp>"

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 12
    iget-object v3, p0, Lantlr/CppCodeGenerator;->outputFile:Ljava/lang/String;

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->genHeader(Ljava/lang/String;)V

    .line 13
    const-string v3, "#include <antlr/CommonToken.hpp>"

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 14
    const-string v3, "#include <antlr/InputBuffer.hpp>"

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 15
    const-string v3, "#include <antlr/BitSet.hpp>"

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 16
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, "#include \""

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v4, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v4}, Lantlr/TokenManager;->getName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v4, Lantlr/CodeGenerator;->TokenTypesFileSuffix:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, ".hpp\""

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 17
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v5, v3, Lantlr/Grammar;->superClass:Ljava/lang/String;

    if-eqz v5, :cond_0

    .line 18
    const-string v3, "\n// Include correct superclass header with a header statement for example:"

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 19
    const-string v3, "// header \"post_include_hpp\" {"

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 20
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v6, "// #include \""

    invoke-direct {v3, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 21
    const-string v3, "// }"

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 22
    const-string v3, "// Or...."

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 23
    const-string v3, "// header {"

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 24
    new-instance v3, Ljava/lang/StringBuffer;

    invoke-direct {v3, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 25
    const-string v3, "// }\n"

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {v3}, Lantlr/Grammar;->getSuperClass()Ljava/lang/String;

    move-result-object v3

    const/16 v4, 0x2e

    .line 27
    invoke-virtual {v3, v4}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v5

    const/4 v6, -0x1

    if-eq v5, v6, :cond_1

    .line 28
    invoke-virtual {v3, v4}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v4

    add-int/2addr v4, v1

    invoke-virtual {v3, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v3

    .line 29
    :cond_1
    new-instance v4, Ljava/lang/StringBuffer;

    const-string v5, "#include <antlr/"

    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, ".hpp>"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 30
    new-instance v4, Ljava/lang/StringBuffer;

    sget-object v5, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    .line 31
    :goto_0
    const-string v3, "post_include_hpp"

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->printHeaderAction(Ljava/lang/String;)V

    .line 32
    sget-object v3, Lantlr/CppCodeGenerator;->nameSpace:Lantlr/NameSpace;

    if-eqz v3, :cond_2

    .line 33
    iget-object v4, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {v3, v4}, Lantlr/NameSpace;->emitDeclarations(Ljava/io/PrintWriter;)V

    .line 34
    :cond_2
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->printHeaderAction(Ljava/lang/String;)V

    .line 35
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->comment:Ljava/lang/String;

    if-eqz v3, :cond_3

    .line 36
    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->_println(Ljava/lang/String;)V

    .line 37
    :cond_3
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, "class CUSTOM_API "

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v4}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, " : public "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 38
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, ", public "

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

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 39
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    const-string v4, "classHeaderSuffix"

    invoke-virtual {v3, v4}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lantlr/Token;

    if-eqz v3, :cond_4

    .line 40
    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v3

    const-string v4, "\""

    invoke-static {v3, v4, v4}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_4

    .line 41
    new-instance v4, Ljava/lang/StringBuffer;

    const-string v5, ", "

    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 42
    :cond_4
    const-string v3, "{"

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 43
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v4, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    const/4 v5, 0x0

    if-eqz v4, :cond_5

    .line 44
    invoke-virtual {p0, v4}, Lantlr/CppCodeGenerator;->genLineNo(Lantlr/Token;)V

    .line 45
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v4, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    invoke-virtual {v4}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v4

    .line 46
    iget-object v6, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v6, v6, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    invoke-virtual {v6}, Lantlr/Token;->getLine()I

    move-result v6

    .line 47
    iget-object v7, p0, Lantlr/CppCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 48
    invoke-virtual {p0, v4, v6, v7, v5}, Lantlr/CppCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    move-result-object v4

    .line 49
    invoke-virtual {p0, v4}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 50
    invoke-virtual {p0}, Lantlr/CppCodeGenerator;->genLineNo2()V

    .line 51
    :cond_5
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 52
    const-string v4, "private:"

    invoke-virtual {p0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 53
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 54
    const-string v6, "void initLiterals();"

    invoke-virtual {p0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 55
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 56
    const-string v6, "public:"

    invoke-virtual {p0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 57
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 58
    const-string v7, "bool getCaseSensitiveLiterals() const"

    invoke-virtual {p0, v7}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 59
    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 60
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v3, v1

    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 61
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v7, "return "

    invoke-direct {v3, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-boolean p1, p1, Lantlr/LexerGrammar;->caseSensitiveLiterals:Z

    invoke-virtual {v3, p1}, Ljava/lang/StringBuffer;->append(Z)Ljava/lang/StringBuffer;

    const-string p1, ";"

    invoke-virtual {v3, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 62
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr p1, v1

    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 63
    const-string p1, "}"

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 64
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 65
    invoke-virtual {p0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 66
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 67
    iget-boolean p1, p0, Lantlr/CppCodeGenerator;->noConstructors:Z

    const-string v3, "// constructor creation turned of with \'noConstructor\' option"

    if-eqz p1, :cond_6

    .line 68
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 69
    const-string p1, "#if 0"

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 70
    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 71
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 72
    :cond_6
    new-instance p1, Ljava/lang/StringBuffer;

    iget-object v6, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v6}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-direct {p1, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v6, "("

    invoke-virtual {p1, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v7, Lantlr/CppCodeGenerator;->namespaceStd:Ljava/lang/String;

    invoke-virtual {p1, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v7, "istream& in);"

    invoke-virtual {p1, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 73
    new-instance p1, Ljava/lang/StringBuffer;

    iget-object v7, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v7}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-direct {p1, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v6, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {p1, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v6, "InputBuffer& ib);"

    invoke-virtual {p1, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 74
    new-instance p1, Ljava/lang/StringBuffer;

    iget-object v6, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v6}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-direct {p1, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v6, "(const "

    invoke-virtual {p1, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v6, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {p1, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v6, "LexerSharedInputState& state);"

    invoke-virtual {p1, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 75
    iget-boolean p1, p0, Lantlr/CppCodeGenerator;->noConstructors:Z

    if-eqz p1, :cond_7

    .line 76
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 77
    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 78
    const-string p1, "#endif"

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 79
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 80
    :cond_7
    new-instance p1, Ljava/lang/StringBuffer;

    sget-object v3, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {p1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v3, "RefToken nextToken();"

    invoke-virtual {p1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 81
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object p1, p1, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {p1}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object p1

    .line 82
    :goto_1
    invoke-interface {p1}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v3

    if-nez v3, :cond_b

    .line 83
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 84
    invoke-virtual {p0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 85
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 86
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz p1, :cond_8

    .line 87
    const-string p1, "static const char* _ruleNames[];"

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 88
    :cond_8
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz p1, :cond_9

    .line 89
    const-string p1, "static const char* _semPredNames[];"

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 90
    :cond_9
    iget-object p1, p0, Lantlr/CodeGenerator;->bitsetsUsed:Lantlr/collections/impl/Vector;

    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    check-cast v1, Lantlr/LexerGrammar;

    iget-object v1, v1, Lantlr/LexerGrammar;->charVocabulary:Lantlr/collections/impl/BitSet;

    invoke-virtual {v1}, Lantlr/collections/impl/BitSet;->size()I

    move-result v1

    invoke-virtual {p0, p1, v1}, Lantlr/CppCodeGenerator;->genBitsetsHeader(Lantlr/collections/impl/Vector;I)V

    .line 91
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 92
    const-string p1, "};"

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 93
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 94
    sget-object p1, Lantlr/CppCodeGenerator;->nameSpace:Lantlr/NameSpace;

    if-eqz p1, :cond_a

    .line 95
    iget-object v0, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {p1, v0}, Lantlr/NameSpace;->emitClosures(Ljava/io/PrintWriter;)V

    .line 96
    :cond_a
    new-instance p1, Ljava/lang/StringBuffer;

    const-string v0, "#endif /*INC_"

    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v0}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v0, "_hpp_*/"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 97
    iget-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {p1}, Ljava/io/PrintWriter;->close()V

    .line 98
    iput-object v5, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    return-void

    .line 99
    :cond_b
    invoke-interface {p1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lantlr/RuleSymbol;

    .line 100
    invoke-virtual {v3}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    move-result-object v6

    const-string v7, "mnextToken"

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_c

    .line 101
    invoke-virtual {p0, v3, v0}, Lantlr/CppCodeGenerator;->genRuleHeader(Lantlr/RuleSymbol;Z)V

    .line 102
    :cond_c
    invoke-virtual {p0}, Lantlr/CppCodeGenerator;->exitIfError()V

    goto/16 :goto_1
.end method

.method public genInclude(Lantlr/ParserGrammar;)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 103
    new-instance p1, Ljava/lang/StringBuffer;

    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v0}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v0, ".hpp"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lantlr/CppCodeGenerator;->outputFile:Ljava/lang/String;

    const/4 v0, 0x1

    .line 104
    iput v0, p0, Lantlr/CppCodeGenerator;->outputLine:I

    .line 105
    iget-object v1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    invoke-virtual {v1, p1}, Lantlr/Tool;->openOutputFile(Ljava/lang/String;)Ljava/io/PrintWriter;

    move-result-object p1

    iput-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 106
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->buildAST:Z

    iput-boolean p1, p0, Lantlr/CppCodeGenerator;->genAST:Z

    const/4 p1, 0x0

    .line 107
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 108
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "#ifndef INC_"

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v2}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "_hpp_"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 109
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v3, "#define INC_"

    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v3}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 110
    const-string v1, ""

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 111
    const-string v2, "pre_include_hpp"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->printHeaderAction(Ljava/lang/String;)V

    .line 112
    const-string v2, "#include <antlr/config.hpp>"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 113
    iget-object v2, p0, Lantlr/CppCodeGenerator;->outputFile:Ljava/lang/String;

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->genHeader(Ljava/lang/String;)V

    .line 114
    const-string v2, "#include <antlr/TokenStream.hpp>"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 115
    const-string v2, "#include <antlr/TokenBuffer.hpp>"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 116
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v3, "#include \""

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v3}, Lantlr/TokenManager;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v3, Lantlr/CodeGenerator;->TokenTypesFileSuffix:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, ".hpp\""

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 117
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v2, Lantlr/Grammar;->superClass:Ljava/lang/String;

    if-eqz v4, :cond_0

    .line 118
    const-string v2, "\n// Include correct superclass header with a header statement for example:"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 119
    const-string v2, "// header \"post_include_hpp\" {"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 120
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v5, "// #include \""

    invoke-direct {v2, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 121
    const-string v2, "// }"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 122
    const-string v2, "// Or...."

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 123
    const-string v2, "// header {"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 124
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-direct {v2, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 125
    const-string v2, "// }\n"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_0

    .line 126
    :cond_0
    invoke-virtual {v2}, Lantlr/Grammar;->getSuperClass()Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0x2e

    .line 127
    invoke-virtual {v2, v3}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v4

    const/4 v5, -0x1

    if-eq v4, v5, :cond_1

    .line 128
    invoke-virtual {v2, v3}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v3

    add-int/2addr v3, v0

    invoke-virtual {v2, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    .line 129
    :cond_1
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, "#include <antlr/"

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, ".hpp>"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 130
    new-instance v3, Ljava/lang/StringBuffer;

    sget-object v4, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    .line 131
    :goto_0
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 132
    const-string v2, "post_include_hpp"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->printHeaderAction(Ljava/lang/String;)V

    .line 133
    sget-object v2, Lantlr/CppCodeGenerator;->nameSpace:Lantlr/NameSpace;

    if-eqz v2, :cond_2

    .line 134
    iget-object v3, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {v2, v3}, Lantlr/NameSpace;->emitDeclarations(Ljava/io/PrintWriter;)V

    .line 135
    :cond_2
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->printHeaderAction(Ljava/lang/String;)V

    .line 136
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->comment:Ljava/lang/String;

    if-eqz v2, :cond_3

    .line 137
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->_println(Ljava/lang/String;)V

    .line 138
    :cond_3
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v3, "class CUSTOM_API "

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v3}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, " : public "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 139
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v3, ", public "

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v3}, Lantlr/TokenManager;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v3, Lantlr/CodeGenerator;->TokenTypesFileSuffix:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 140
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    const-string v3, "classHeaderSuffix"

    invoke-virtual {v2, v3}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lantlr/Token;

    if-eqz v2, :cond_4

    .line 141
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v2

    const-string v3, "\""

    invoke-static {v2, v3, v3}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_4

    .line 142
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, ", "

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 143
    :cond_4
    const-string v2, "{"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 144
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v3, v3, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v3, :cond_5

    .line 145
    const-string v3, "public: static const char* _ruleNames[];"

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 146
    :cond_5
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    const/4 v4, 0x0

    if-eqz v3, :cond_6

    .line 147
    invoke-virtual {v3}, Lantlr/Token;->getLine()I

    move-result v3

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->genLineNo(I)V

    .line 148
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v3

    .line 149
    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v5, v5, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    invoke-virtual {v5}, Lantlr/Token;->getLine()I

    move-result v5

    .line 150
    iget-object v6, p0, Lantlr/CppCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 151
    invoke-virtual {p0, v3, v5, v6, v4}, Lantlr/CppCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    move-result-object v3

    .line 152
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 153
    invoke-virtual {p0}, Lantlr/CppCodeGenerator;->genLineNo2()V

    .line 154
    :cond_6
    const-string v3, "public:"

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 155
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 156
    new-instance v5, Ljava/lang/StringBuffer;

    const-string v6, "void initializeASTFactory( "

    invoke-direct {v5, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    sget-object v6, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v6, "ASTFactory& factory );"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 157
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 158
    iget-boolean v5, p0, Lantlr/CppCodeGenerator;->noConstructors:Z

    const-string v6, "// constructor creation turned of with \'noConstructor\' option"

    if-eqz v5, :cond_7

    .line 159
    const-string v5, "#if 0"

    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 160
    invoke-virtual {p0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 161
    :cond_7
    const-string v5, "protected:"

    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 162
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 163
    new-instance v7, Ljava/lang/StringBuffer;

    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v8}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-direct {v7, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v8, "("

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v9, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v9, "TokenBuffer& tokenBuf, int k);"

    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 164
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 165
    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 166
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 167
    new-instance v7, Ljava/lang/StringBuffer;

    iget-object v9, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v9}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-direct {v7, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v9, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v9, "TokenBuffer& tokenBuf);"

    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 168
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 169
    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 170
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 171
    new-instance v7, Ljava/lang/StringBuffer;

    iget-object v9, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v9}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-direct {v7, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v9, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v9, "TokenStream& lexer, int k);"

    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 172
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 173
    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 174
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 175
    new-instance v7, Ljava/lang/StringBuffer;

    iget-object v9, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v9}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-direct {v7, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v8, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v8, "TokenStream& lexer);"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 176
    new-instance v7, Ljava/lang/StringBuffer;

    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v8}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-direct {v7, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v8, "(const "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v8, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v8, "ParserSharedInputState& state);"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v7}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 177
    iget-boolean v7, p0, Lantlr/CppCodeGenerator;->noConstructors:Z

    const-string v8, "#endif"

    if-eqz v7, :cond_8

    .line 178
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 179
    invoke-virtual {p0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 180
    invoke-virtual {p0, v8}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 181
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 182
    :cond_8
    const-string v6, "int getNumTokens() const"

    invoke-virtual {p0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 183
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    iget v6, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v6, v0

    iput v6, p0, Lantlr/CodeGenerator;->tabs:I

    .line 184
    new-instance v6, Ljava/lang/StringBuffer;

    const-string v7, "return "

    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v9, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v9}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v6, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v9, "::NUM_TOKENS;"

    invoke-virtual {v6, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 185
    iget v6, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v6, v0

    iput v6, p0, Lantlr/CodeGenerator;->tabs:I

    const-string v6, "}"

    invoke-virtual {p0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 186
    const-string v9, "const char* getTokenName( int type ) const"

    invoke-virtual {p0, v9}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 187
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    iget v9, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v9, v0

    iput v9, p0, Lantlr/CodeGenerator;->tabs:I

    .line 188
    const-string v9, "if( type > getNumTokens() ) return 0;"

    invoke-virtual {p0, v9}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 189
    new-instance v9, Ljava/lang/StringBuffer;

    invoke-direct {v9, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v10, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v10}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v10, "::tokenNames[type];"

    invoke-virtual {v9, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {p0, v9}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 190
    iget v9, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v9, v0

    iput v9, p0, Lantlr/CodeGenerator;->tabs:I

    invoke-virtual {p0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 191
    const-string v9, "const char* const* getTokenNames() const"

    invoke-virtual {p0, v9}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 192
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    iget v9, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v9, v0

    iput v9, p0, Lantlr/CodeGenerator;->tabs:I

    .line 193
    new-instance v9, Ljava/lang/StringBuffer;

    invoke-direct {v9, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v10, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v10}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v10, "::tokenNames;"

    invoke-virtual {v9, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {p0, v9}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 194
    iget v9, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v9, v0

    iput v9, p0, Lantlr/CodeGenerator;->tabs:I

    invoke-virtual {p0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 195
    iget-object v9, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v9, v9, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {v9}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object v9

    .line 196
    :goto_1
    invoke-interface {v9}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v10

    if-nez v10, :cond_c

    .line 197
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 198
    new-instance v3, Ljava/lang/StringBuffer;

    sget-object v9, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-direct {v3, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v9, "RefAST getAST()"

    invoke-virtual {v3, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 199
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 200
    iget-boolean v2, p0, Lantlr/CppCodeGenerator;->usingCustomAST:Z

    if-eqz v2, :cond_9

    .line 201
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v2, v0

    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 202
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-direct {v2, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    sget-object v3, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, "RefAST(returnAST);"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 203
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v2, v0

    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    goto :goto_2

    .line 204
    :cond_9
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v2, v0

    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 205
    const-string v2, "return returnAST;"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 206
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v2, v0

    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 207
    :goto_2
    invoke-virtual {p0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 208
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 209
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 210
    new-instance v2, Ljava/lang/StringBuffer;

    iget-object v3, p0, Lantlr/CppCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v3, " returnAST;"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 211
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 212
    const-string v2, "private:"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 213
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 214
    const-string v0, "static const char* tokenNames[];"

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 215
    const-string v0, "#ifndef NO_STATIC_CONSTS"

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->_println(Ljava/lang/String;)V

    .line 216
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v2, "static const int NUM_TOKENS = "

    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v2}, Lantlr/TokenManager;->getVocabulary()Lantlr/collections/impl/Vector;

    move-result-object v2

    invoke-virtual {v2}, Lantlr/collections/impl/Vector;->size()I

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, ";"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 217
    const-string v0, "#else"

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->_println(Ljava/lang/String;)V

    .line 218
    const-string v0, "enum {"

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 219
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v2, "\tNUM_TOKENS = "

    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v2}, Lantlr/TokenManager;->getVocabulary()Lantlr/collections/impl/Vector;

    move-result-object v2

    invoke-virtual {v2}, Lantlr/collections/impl/Vector;->size()I

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 220
    const-string v0, "};"

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 221
    invoke-virtual {p0, v8}, Lantlr/CppCodeGenerator;->_println(Ljava/lang/String;)V

    .line 222
    iget-object v2, p0, Lantlr/CodeGenerator;->bitsetsUsed:Lantlr/collections/impl/Vector;

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v3}, Lantlr/TokenManager;->maxTokenType()I

    move-result v3

    invoke-virtual {p0, v2, v3}, Lantlr/CppCodeGenerator;->genBitsetsHeader(Lantlr/collections/impl/Vector;I)V

    .line 223
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean v2, v2, Lantlr/Grammar;->debuggingOutput:Z

    if-eqz v2, :cond_a

    .line 224
    const-string v2, "static const char* _semPredNames[];"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 225
    :cond_a
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 226
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 227
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 228
    sget-object p1, Lantlr/CppCodeGenerator;->nameSpace:Lantlr/NameSpace;

    if-eqz p1, :cond_b

    .line 229
    iget-object v0, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {p1, v0}, Lantlr/NameSpace;->emitClosures(Ljava/io/PrintWriter;)V

    .line 230
    :cond_b
    new-instance p1, Ljava/lang/StringBuffer;

    const-string v0, "#endif /*INC_"

    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v0}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v0, "_hpp_*/"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 231
    iget-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {p1}, Ljava/io/PrintWriter;->close()V

    .line 232
    iput-object v4, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    return-void

    .line 233
    :cond_c
    invoke-interface {v9}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lantlr/GrammarSymbol;

    .line 234
    instance-of v11, v10, Lantlr/RuleSymbol;

    if-eqz v11, :cond_e

    .line 235
    check-cast v10, Lantlr/RuleSymbol;

    .line 236
    iget-object v11, v10, Lantlr/RuleSymbol;->references:Lantlr/collections/impl/Vector;

    invoke-virtual {v11}, Lantlr/collections/impl/Vector;->size()I

    move-result v11

    if-nez v11, :cond_d

    const/4 v11, 0x1

    goto :goto_3

    :cond_d
    const/4 v11, 0x0

    :goto_3
    invoke-virtual {p0, v10, v11}, Lantlr/CppCodeGenerator;->genRuleHeader(Lantlr/RuleSymbol;Z)V

    .line 237
    :cond_e
    invoke-virtual {p0}, Lantlr/CppCodeGenerator;->exitIfError()V

    goto/16 :goto_1
.end method

.method public genInclude(Lantlr/TreeWalkerGrammar;)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 238
    new-instance p1, Ljava/lang/StringBuffer;

    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v0}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v0, ".hpp"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lantlr/CppCodeGenerator;->outputFile:Ljava/lang/String;

    const/4 v0, 0x1

    .line 239
    iput v0, p0, Lantlr/CppCodeGenerator;->outputLine:I

    .line 240
    iget-object v1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    invoke-virtual {v1, p1}, Lantlr/Tool;->openOutputFile(Ljava/lang/String;)Ljava/io/PrintWriter;

    move-result-object p1

    iput-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 241
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-boolean p1, p1, Lantlr/Grammar;->buildAST:Z

    iput-boolean p1, p0, Lantlr/CppCodeGenerator;->genAST:Z

    const/4 p1, 0x0

    .line 242
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 243
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "#ifndef INC_"

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v2}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "_hpp_"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 244
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v3, "#define INC_"

    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v3}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 245
    const-string v1, ""

    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 246
    const-string v2, "pre_include_hpp"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->printHeaderAction(Ljava/lang/String;)V

    .line 247
    const-string v2, "#include <antlr/config.hpp>"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 248
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v3, "#include \""

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v3}, Lantlr/TokenManager;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v3, Lantlr/CodeGenerator;->TokenTypesFileSuffix:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, ".hpp\""

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 249
    iget-object v2, p0, Lantlr/CppCodeGenerator;->outputFile:Ljava/lang/String;

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->genHeader(Ljava/lang/String;)V

    .line 250
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v4, v2, Lantlr/Grammar;->superClass:Ljava/lang/String;

    if-eqz v4, :cond_0

    .line 251
    const-string v2, "\n// Include correct superclass header with a header statement for example:"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 252
    const-string v2, "// header \"post_include_hpp\" {"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 253
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v5, "// #include \""

    invoke-direct {v2, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 254
    const-string v2, "// }"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 255
    const-string v2, "// Or...."

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 256
    const-string v2, "// header {"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 257
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-direct {v2, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 258
    const-string v2, "// }\n"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    goto :goto_0

    .line 259
    :cond_0
    invoke-virtual {v2}, Lantlr/Grammar;->getSuperClass()Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0x2e

    .line 260
    invoke-virtual {v2, v3}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v4

    const/4 v5, -0x1

    if-eq v4, v5, :cond_1

    .line 261
    invoke-virtual {v2, v3}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v3

    add-int/2addr v3, v0

    invoke-virtual {v2, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    .line 262
    :cond_1
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, "#include <antlr/"

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v4, ".hpp>"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 263
    new-instance v3, Ljava/lang/StringBuffer;

    sget-object v4, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    .line 264
    :goto_0
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 265
    const-string v2, "post_include_hpp"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->printHeaderAction(Ljava/lang/String;)V

    .line 266
    sget-object v2, Lantlr/CppCodeGenerator;->nameSpace:Lantlr/NameSpace;

    if-eqz v2, :cond_2

    .line 267
    iget-object v3, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {v2, v3}, Lantlr/NameSpace;->emitDeclarations(Ljava/io/PrintWriter;)V

    .line 268
    :cond_2
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->printHeaderAction(Ljava/lang/String;)V

    .line 269
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->comment:Ljava/lang/String;

    if-eqz v2, :cond_3

    .line 270
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->_println(Ljava/lang/String;)V

    .line 271
    :cond_3
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v3, "class CUSTOM_API "

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v3}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, " : public "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 272
    new-instance v2, Ljava/lang/StringBuffer;

    const-string v3, ", public "

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v3}, Lantlr/TokenManager;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v3, Lantlr/CodeGenerator;->TokenTypesFileSuffix:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 273
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->options:Ljava/util/Hashtable;

    const-string v3, "classHeaderSuffix"

    invoke-virtual {v2, v3}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lantlr/Token;

    if-eqz v2, :cond_4

    .line 274
    invoke-virtual {v2}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v2

    const-string v3, "\""

    invoke-static {v2, v3, v3}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_4

    .line 275
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, ", "

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 276
    :cond_4
    const-string v2, "{"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 277
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    const/4 v4, 0x0

    if-eqz v3, :cond_5

    .line 278
    invoke-virtual {v3}, Lantlr/Token;->getLine()I

    move-result v3

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->genLineNo(I)V

    .line 279
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    invoke-virtual {v3}, Lantlr/Token;->getText()Ljava/lang/String;

    move-result-object v3

    .line 280
    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v5, v5, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    invoke-virtual {v5}, Lantlr/Token;->getLine()I

    move-result v5

    .line 281
    iget-object v6, p0, Lantlr/CppCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 282
    invoke-virtual {p0, v3, v5, v6, v4}, Lantlr/CppCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    move-result-object v3

    .line 283
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 284
    invoke-virtual {p0}, Lantlr/CppCodeGenerator;->genLineNo2()V

    .line 285
    :cond_5
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 286
    const-string v3, "public:"

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 287
    iget-boolean v5, p0, Lantlr/CppCodeGenerator;->noConstructors:Z

    if-eqz v5, :cond_6

    .line 288
    const-string v5, "#if 0"

    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 289
    const-string v5, "// constructor creation turned of with \'noConstructor\' option"

    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 290
    :cond_6
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 291
    new-instance v5, Ljava/lang/StringBuffer;

    iget-object v6, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v6}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-direct {v5, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v6, "();"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 292
    iget-boolean v5, p0, Lantlr/CppCodeGenerator;->noConstructors:Z

    const-string v6, "#endif"

    if-eqz v5, :cond_7

    .line 293
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 294
    invoke-virtual {p0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 295
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 296
    :cond_7
    new-instance v5, Ljava/lang/StringBuffer;

    const-string v7, "static void initializeASTFactory( "

    invoke-direct {v5, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    sget-object v7, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v5, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v7, "ASTFactory& factory );"

    invoke-virtual {v5, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 297
    const-string v5, "int getNumTokens() const"

    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 298
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    iget v5, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v5, v0

    iput v5, p0, Lantlr/CodeGenerator;->tabs:I

    .line 299
    new-instance v5, Ljava/lang/StringBuffer;

    const-string v7, "return "

    invoke-direct {v5, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v8}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v8, "::NUM_TOKENS;"

    invoke-virtual {v5, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 300
    iget v5, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v5, v0

    iput v5, p0, Lantlr/CodeGenerator;->tabs:I

    const-string v5, "}"

    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 301
    const-string v8, "const char* getTokenName( int type ) const"

    invoke-virtual {p0, v8}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 302
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    iget v8, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v8, v0

    iput v8, p0, Lantlr/CodeGenerator;->tabs:I

    .line 303
    const-string v8, "if( type > getNumTokens() ) return 0;"

    invoke-virtual {p0, v8}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 304
    new-instance v8, Ljava/lang/StringBuffer;

    invoke-direct {v8, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v9, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v9}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v9, "::tokenNames[type];"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {p0, v8}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 305
    iget v8, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v8, v0

    iput v8, p0, Lantlr/CodeGenerator;->tabs:I

    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 306
    const-string v8, "const char* const* getTokenNames() const"

    invoke-virtual {p0, v8}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 307
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    iget v8, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v8, v0

    iput v8, p0, Lantlr/CodeGenerator;->tabs:I

    .line 308
    new-instance v8, Ljava/lang/StringBuffer;

    invoke-direct {v8, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v9, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v9}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v9, "::tokenNames;"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {p0, v8}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 309
    iget v8, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v8, v0

    iput v8, p0, Lantlr/CodeGenerator;->tabs:I

    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 310
    iget-object v8, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v8, v8, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    invoke-virtual {v8}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    move-result-object v8

    .line 311
    :goto_1
    invoke-interface {v8}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v9

    if-nez v9, :cond_a

    .line 312
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 313
    new-instance v3, Ljava/lang/StringBuffer;

    sget-object v8, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-direct {v3, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v8, "RefAST getAST()"

    invoke-virtual {v3, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 314
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 315
    iget-boolean v2, p0, Lantlr/CppCodeGenerator;->usingCustomAST:Z

    if-eqz v2, :cond_8

    .line 316
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v2, v0

    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 317
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-direct {v2, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    sget-object v3, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, "RefAST(returnAST);"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 318
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v2, v0

    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    goto :goto_2

    .line 319
    :cond_8
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    add-int/2addr v2, v0

    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 320
    const-string v2, "return returnAST;"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 321
    iget v2, p0, Lantlr/CodeGenerator;->tabs:I

    sub-int/2addr v2, v0

    iput v2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 322
    :goto_2
    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 323
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 324
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    const-string v2, "protected:"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 325
    new-instance v2, Ljava/lang/StringBuffer;

    iget-object v3, p0, Lantlr/CppCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v3, " returnAST;"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 326
    new-instance v2, Ljava/lang/StringBuffer;

    iget-object v3, p0, Lantlr/CppCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v3, " _retTree;"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 327
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 328
    const-string v2, "private:"

    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 329
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 330
    const-string v0, "static const char* tokenNames[];"

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 331
    const-string v0, "#ifndef NO_STATIC_CONSTS"

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->_println(Ljava/lang/String;)V

    .line 332
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v2, "static const int NUM_TOKENS = "

    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v2}, Lantlr/TokenManager;->getVocabulary()Lantlr/collections/impl/Vector;

    move-result-object v2

    invoke-virtual {v2}, Lantlr/collections/impl/Vector;->size()I

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, ";"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 333
    const-string v0, "#else"

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->_println(Ljava/lang/String;)V

    .line 334
    const-string v0, "enum {"

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 335
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v2, "\tNUM_TOKENS = "

    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v2}, Lantlr/TokenManager;->getVocabulary()Lantlr/collections/impl/Vector;

    move-result-object v2

    invoke-virtual {v2}, Lantlr/collections/impl/Vector;->size()I

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 336
    const-string v0, "};"

    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 337
    invoke-virtual {p0, v6}, Lantlr/CppCodeGenerator;->_println(Ljava/lang/String;)V

    .line 338
    iget-object v2, p0, Lantlr/CodeGenerator;->bitsetsUsed:Lantlr/collections/impl/Vector;

    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v3, v3, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v3}, Lantlr/TokenManager;->maxTokenType()I

    move-result v3

    invoke-virtual {p0, v2, v3}, Lantlr/CppCodeGenerator;->genBitsetsHeader(Lantlr/collections/impl/Vector;I)V

    .line 339
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 340
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 341
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 342
    sget-object p1, Lantlr/CppCodeGenerator;->nameSpace:Lantlr/NameSpace;

    if-eqz p1, :cond_9

    .line 343
    iget-object v0, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {p1, v0}, Lantlr/NameSpace;->emitClosures(Ljava/io/PrintWriter;)V

    .line 344
    :cond_9
    new-instance p1, Ljava/lang/StringBuffer;

    const-string v0, "#endif /*INC_"

    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v0}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v0, "_hpp_*/"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 345
    iget-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    invoke-virtual {p1}, Ljava/io/PrintWriter;->close()V

    .line 346
    iput-object v4, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    return-void

    .line 347
    :cond_a
    invoke-interface {v8}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lantlr/GrammarSymbol;

    .line 348
    instance-of v10, v9, Lantlr/RuleSymbol;

    if-eqz v10, :cond_c

    .line 349
    check-cast v9, Lantlr/RuleSymbol;

    .line 350
    iget-object v10, v9, Lantlr/RuleSymbol;->references:Lantlr/collections/impl/Vector;

    invoke-virtual {v10}, Lantlr/collections/impl/Vector;->size()I

    move-result v10

    if-nez v10, :cond_b

    const/4 v10, 0x1

    goto :goto_3

    :cond_b
    const/4 v10, 0x0

    :goto_3
    invoke-virtual {p0, v9, v10}, Lantlr/CppCodeGenerator;->genRuleHeader(Lantlr/RuleSymbol;Z)V

    .line 351
    :cond_c
    invoke-virtual {p0}, Lantlr/CppCodeGenerator;->exitIfError()V

    goto/16 :goto_1
.end method

.method public genInitFactory(Lantlr/Grammar;)V
    .locals 8

    .line 1
    iget-boolean v0, p1, Lantlr/Grammar;->buildAST:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, ""

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string v0, "factory "

    .line 9
    .line 10
    :goto_0
    new-instance v1, Ljava/lang/StringBuffer;

    .line 11
    .line 12
    const-string v2, "void "

    .line 13
    .line 14
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 22
    .line 23
    .line 24
    const-string v2, "::initializeASTFactory( "

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 27
    .line 28
    .line 29
    sget-object v2, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 32
    .line 33
    .line 34
    const-string v2, "ASTFactory& "

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 40
    .line 41
    .line 42
    const-string v0, ")"

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string v0, "{"

    .line 55
    .line 56
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 60
    .line 61
    const/4 v1, 0x1

    .line 62
    add-int/2addr v0, v1

    .line 63
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 64
    .line 65
    iget-boolean p1, p1, Lantlr/Grammar;->buildAST:Z

    .line 66
    .line 67
    if-eqz p1, :cond_6

    .line 68
    .line 69
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 70
    .line 71
    iget-object p1, p1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 72
    .line 73
    invoke-interface {p1}, Lantlr/TokenManager;->getTokenSymbolKeys()Ljava/util/Enumeration;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-nez v2, :cond_4

    .line 82
    .line 83
    const/4 p1, 0x0

    .line 84
    :goto_2
    iget-object v0, p0, Lantlr/CppCodeGenerator;->astTypes:Lantlr/collections/impl/Vector;

    .line 85
    .line 86
    invoke-virtual {v0}, Lantlr/collections/impl/Vector;->size()I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-lt p1, v0, :cond_2

    .line 91
    .line 92
    new-instance p1, Ljava/lang/StringBuffer;

    .line 93
    .line 94
    const-string v0, "factory.setMaxNodeType("

    .line 95
    .line 96
    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 100
    .line 101
    iget-object v0, v0, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 102
    .line 103
    invoke-interface {v0}, Lantlr/TokenManager;->maxTokenType()I

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 108
    .line 109
    .line 110
    const-string v0, ");"

    .line 111
    .line 112
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 113
    .line 114
    .line 115
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    goto/16 :goto_3

    .line 123
    .line 124
    :cond_2
    iget-object v0, p0, Lantlr/CppCodeGenerator;->astTypes:Lantlr/collections/impl/Vector;

    .line 125
    .line 126
    invoke-virtual {v0, p1}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    check-cast v0, Ljava/lang/String;

    .line 131
    .line 132
    if-eqz v0, :cond_3

    .line 133
    .line 134
    new-instance v2, Ljava/lang/StringBuffer;

    .line 135
    .line 136
    const-string v3, "factory.registerFactory("

    .line 137
    .line 138
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 142
    .line 143
    .line 144
    const-string v3, ", \""

    .line 145
    .line 146
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 150
    .line 151
    .line 152
    const-string v3, "\", "

    .line 153
    .line 154
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 158
    .line 159
    .line 160
    const-string v0, "::factory);"

    .line 161
    .line 162
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 163
    .line 164
    .line 165
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    :cond_3
    add-int/lit8 p1, p1, 0x1

    .line 173
    .line 174
    goto :goto_2

    .line 175
    :cond_4
    invoke-interface {v0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    check-cast v2, Ljava/lang/String;

    .line 180
    .line 181
    invoke-interface {p1, v2}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    invoke-virtual {v3}, Lantlr/TokenSymbol;->getASTNodeType()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v4

    .line 189
    if-eqz v4, :cond_1

    .line 190
    .line 191
    iget-object v4, p0, Lantlr/CppCodeGenerator;->astTypes:Lantlr/collections/impl/Vector;

    .line 192
    .line 193
    invoke-virtual {v3}, Lantlr/TokenSymbol;->getTokenType()I

    .line 194
    .line 195
    .line 196
    move-result v5

    .line 197
    invoke-virtual {v4, v5}, Lantlr/collections/impl/Vector;->ensureCapacity(I)V

    .line 198
    .line 199
    .line 200
    iget-object v4, p0, Lantlr/CppCodeGenerator;->astTypes:Lantlr/collections/impl/Vector;

    .line 201
    .line 202
    invoke-virtual {v3}, Lantlr/TokenSymbol;->getTokenType()I

    .line 203
    .line 204
    .line 205
    move-result v5

    .line 206
    invoke-virtual {v4, v5}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v4

    .line 210
    check-cast v4, Ljava/lang/String;

    .line 211
    .line 212
    if-nez v4, :cond_5

    .line 213
    .line 214
    iget-object v2, p0, Lantlr/CppCodeGenerator;->astTypes:Lantlr/collections/impl/Vector;

    .line 215
    .line 216
    invoke-virtual {v3}, Lantlr/TokenSymbol;->getASTNodeType()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v4

    .line 220
    invoke-virtual {v3}, Lantlr/TokenSymbol;->getTokenType()I

    .line 221
    .line 222
    .line 223
    move-result v3

    .line 224
    invoke-virtual {v2, v4, v3}, Lantlr/collections/impl/Vector;->setElementAt(Ljava/lang/Object;I)V

    .line 225
    .line 226
    .line 227
    goto/16 :goto_1

    .line 228
    .line 229
    :cond_5
    invoke-virtual {v3}, Lantlr/TokenSymbol;->getASTNodeType()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v5

    .line 233
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v5

    .line 237
    if-nez v5, :cond_1

    .line 238
    .line 239
    iget-object v5, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 240
    .line 241
    new-instance v6, Ljava/lang/StringBuffer;

    .line 242
    .line 243
    const-string v7, "Token "

    .line 244
    .line 245
    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v6, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 249
    .line 250
    .line 251
    const-string v2, " taking most specific AST type"

    .line 252
    .line 253
    invoke-virtual {v6, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 254
    .line 255
    .line 256
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    iget-object v6, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 261
    .line 262
    invoke-virtual {v6}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v6

    .line 266
    invoke-virtual {v5, v2, v6, v1, v1}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 267
    .line 268
    .line 269
    iget-object v2, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 270
    .line 271
    new-instance v5, Ljava/lang/StringBuffer;

    .line 272
    .line 273
    const-string v6, "  using "

    .line 274
    .line 275
    invoke-direct {v5, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 279
    .line 280
    .line 281
    const-string v4, " ignoring "

    .line 282
    .line 283
    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 284
    .line 285
    .line 286
    invoke-virtual {v3}, Lantlr/TokenSymbol;->getASTNodeType()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v3

    .line 290
    invoke-virtual {v5, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 291
    .line 292
    .line 293
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v3

    .line 297
    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 298
    .line 299
    invoke-virtual {v4}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v4

    .line 303
    invoke-virtual {v2, v3, v4, v1, v1}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 304
    .line 305
    .line 306
    goto/16 :goto_1

    .line 307
    .line 308
    :cond_6
    :goto_3
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 309
    .line 310
    sub-int/2addr p1, v1

    .line 311
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 312
    .line 313
    const-string p1, "}"

    .line 314
    .line 315
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    return-void
.end method

.method public genLineNo(I)V
    .locals 2

    if-nez p1, :cond_0

    add-int/lit8 p1, p1, 0x1

    .line 1
    :cond_0
    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->genHashLines:Z

    if-eqz v0, :cond_1

    .line 2
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "#line "

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string p1, " \""

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object p1, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    iget-object v1, p1, Lantlr/Tool;->grammarFile:Ljava/lang/String;

    invoke-virtual {p1, v1}, Lantlr/Tool;->fileMinusPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string p1, "\""

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->_println(Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method public genLineNo(Lantlr/GrammarElement;)V
    .locals 0

    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genLineNo(I)V

    :cond_0
    return-void
.end method

.method public genLineNo(Lantlr/Token;)V
    .locals 0

    if-eqz p1, :cond_0

    .line 4
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    move-result p1

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genLineNo(I)V

    :cond_0
    return-void
.end method

.method public genLineNo2()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->genHashLines:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuffer;

    .line 6
    .line 7
    const-string v1, "#line "

    .line 8
    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget v1, p0, Lantlr/CppCodeGenerator;->outputLine:I

    .line 13
    .line 14
    add-int/lit8 v1, v1, 0x1

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 17
    .line 18
    .line 19
    const-string v1, " \""

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lantlr/CppCodeGenerator;->outputFile:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 27
    .line 28
    .line 29
    const-string v1, "\""

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->_println(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :cond_0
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
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genMatchUsingAtomText(Lantlr/GrammarAtom;)V

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genMatchUsingAtomTokenType(Lantlr/GrammarAtom;)V

    goto :goto_0

    .line 6
    :cond_1
    instance-of v0, p1, Lantlr/CharLiteralElement;

    if-eqz v0, :cond_2

    .line 7
    iget-object v0, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "cannot ref character literals in grammar: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lantlr/Tool;->error(Ljava/lang/String;)V

    goto :goto_0

    .line 8
    :cond_2
    instance-of v0, p1, Lantlr/TokenRefElement;

    if-eqz v0, :cond_3

    .line 9
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->genMatchUsingAtomTokenType(Lantlr/GrammarAtom;)V

    goto :goto_0

    .line 10
    :cond_3
    instance-of v0, p1, Lantlr/WildcardElement;

    if-eqz v0, :cond_4

    .line 11
    check-cast p1, Lantlr/WildcardElement;

    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->gen(Lantlr/WildcardElement;)V

    :cond_4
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
    instance-of v0, v0, Lantlr/TreeWalkerGrammar;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->usingCustomAST:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Ljava/lang/StringBuffer;

    .line 12
    .line 13
    sget-object v1, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v1, "RefAST"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 25
    .line 26
    .line 27
    const-string v1, "(_t),"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const-string v0, "_t,"

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const-string v0, ""

    .line 41
    .line 42
    :goto_0
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 43
    .line 44
    instance-of v1, v1, Lantlr/LexerGrammar;

    .line 45
    .line 46
    const/4 v2, 0x3

    .line 47
    if-eqz v1, :cond_3

    .line 48
    .line 49
    iget-boolean v1, p0, Lantlr/CppCodeGenerator;->saveText:Z

    .line 50
    .line 51
    if-eqz v1, :cond_2

    .line 52
    .line 53
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-ne v1, v2, :cond_3

    .line 58
    .line 59
    :cond_2
    const-string v1, "_saveIndex = text.length();"

    .line 60
    .line 61
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    :cond_3
    iget-boolean v1, p1, Lantlr/GrammarAtom;->not:Z

    .line 65
    .line 66
    if-eqz v1, :cond_4

    .line 67
    .line 68
    const-string v1, "matchNot("

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_4
    const-string v1, "match("

    .line 72
    .line 73
    :goto_1
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p1, Lantlr/GrammarAtom;->atomText:Ljava/lang/String;

    .line 80
    .line 81
    const-string v1, "EOF"

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_5

    .line 88
    .line 89
    new-instance v0, Ljava/lang/StringBuffer;

    .line 90
    .line 91
    sget-object v1, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 92
    .line 93
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    const-string v1, "Token::EOF_TYPE"

    .line 101
    .line 102
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_5
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 114
    .line 115
    instance-of v0, v0, Lantlr/LexerGrammar;

    .line 116
    .line 117
    if-eqz v0, :cond_6

    .line 118
    .line 119
    iget-object v0, p1, Lantlr/GrammarAtom;->atomText:Ljava/lang/String;

    .line 120
    .line 121
    const/4 v1, 0x0

    .line 122
    invoke-direct {p0, v0, v1}, Lantlr/CppCodeGenerator;->convertJavaToCppString(Ljava/lang/String;Z)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_6
    iget-object v0, p1, Lantlr/GrammarAtom;->atomText:Ljava/lang/String;

    .line 131
    .line 132
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    :goto_2
    const-string v0, ");"

    .line 136
    .line 137
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->_println(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 141
    .line 142
    instance-of v0, v0, Lantlr/LexerGrammar;

    .line 143
    .line 144
    if-eqz v0, :cond_8

    .line 145
    .line 146
    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->saveText:Z

    .line 147
    .line 148
    if-eqz v0, :cond_7

    .line 149
    .line 150
    invoke-virtual {p1}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    if-ne p1, v2, :cond_8

    .line 155
    .line 156
    :cond_7
    const-string p1, "text.erase(_saveIndex);"

    .line 157
    .line 158
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    :cond_8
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
    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->usingCustomAST:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Ljava/lang/StringBuffer;

    .line 12
    .line 13
    sget-object v1, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v1, "RefAST"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 25
    .line 26
    .line 27
    const-string v1, "(_t),"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const-string v0, "_t,"

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const-string v0, ""

    .line 41
    .line 42
    :goto_0
    new-instance v1, Ljava/lang/StringBuffer;

    .line 43
    .line 44
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-direct {v1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getType()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    invoke-direct {p0, v0}, Lantlr/CppCodeGenerator;->getValueString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    new-instance v1, Ljava/lang/StringBuffer;

    .line 67
    .line 68
    iget-boolean p1, p1, Lantlr/GrammarAtom;->not:Z

    .line 69
    .line 70
    if-eqz p1, :cond_2

    .line 71
    .line 72
    const-string p1, "matchNot("

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_2
    const-string p1, "match("

    .line 76
    .line 77
    :goto_1
    invoke-direct {v1, p1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 81
    .line 82
    .line 83
    const-string p1, ");"

    .line 84
    .line 85
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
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
    const-string v3, "RefToken "

    .line 12
    .line 13
    const-string v4, ""

    .line 14
    .line 15
    if-lt v1, v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    new-instance v0, Ljava/lang/StringBuffer;

    .line 21
    .line 22
    sget-object v1, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 35
    .line 36
    invoke-virtual {v1}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 41
    .line 42
    .line 43
    const-string v1, "::nextToken() { return "

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 46
    .line 47
    .line 48
    sget-object v1, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 51
    .line 52
    .line 53
    const-string v1, "RefToken(new "

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 56
    .line 57
    .line 58
    sget-object v1, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 61
    .line 62
    .line 63
    const-string v1, "CommonToken("

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 66
    .line 67
    .line 68
    sget-object v1, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 71
    .line 72
    .line 73
    const-string v1, "Token::EOF_TYPE, \"\")); }"

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :cond_0
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 90
    .line 91
    iget-object v2, v2, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    .line 92
    .line 93
    invoke-virtual {v2, v1}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    check-cast v2, Lantlr/RuleSymbol;

    .line 98
    .line 99
    invoke-virtual {v2}, Lantlr/RuleSymbol;->isDefined()Z

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    if-eqz v5, :cond_f

    .line 104
    .line 105
    iget-object v2, v2, Lantlr/RuleSymbol;->access:Ljava/lang/String;

    .line 106
    .line 107
    const-string v5, "public"

    .line 108
    .line 109
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-eqz v2, :cond_f

    .line 114
    .line 115
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 116
    .line 117
    iget-object v2, v1, Lantlr/Grammar;->rules:Lantlr/collections/impl/Vector;

    .line 118
    .line 119
    const-string v6, "nextToken"

    .line 120
    .line 121
    invoke-static {v1, v2, v6}, Lantlr/MakeGrammar;->createNextTokenRule(Lantlr/Grammar;Lantlr/collections/impl/Vector;Ljava/lang/String;)Lantlr/RuleBlock;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    new-instance v1, Lantlr/RuleSymbol;

    .line 126
    .line 127
    const-string v6, "mnextToken"

    .line 128
    .line 129
    invoke-direct {v1, v6}, Lantlr/RuleSymbol;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1}, Lantlr/RuleSymbol;->setDefined()V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v1, v2}, Lantlr/RuleSymbol;->setBlock(Lantlr/RuleBlock;)V

    .line 136
    .line 137
    .line 138
    const-string v6, "private"

    .line 139
    .line 140
    iput-object v6, v1, Lantlr/RuleSymbol;->access:Ljava/lang/String;

    .line 141
    .line 142
    iget-object v6, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 143
    .line 144
    invoke-virtual {v6, v1}, Lantlr/Grammar;->define(Lantlr/RuleSymbol;)V

    .line 145
    .line 146
    .line 147
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 148
    .line 149
    iget-object v1, v1, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    .line 150
    .line 151
    invoke-interface {v1, v2}, Lantlr/LLkGrammarAnalyzer;->deterministic(Lantlr/AlternativeBlock;)Z

    .line 152
    .line 153
    .line 154
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 155
    .line 156
    move-object v6, v1

    .line 157
    check-cast v6, Lantlr/LexerGrammar;

    .line 158
    .line 159
    iget-boolean v6, v6, Lantlr/LexerGrammar;->filterMode:Z

    .line 160
    .line 161
    if-eqz v6, :cond_1

    .line 162
    .line 163
    check-cast v1, Lantlr/LexerGrammar;

    .line 164
    .line 165
    iget-object v1, v1, Lantlr/LexerGrammar;->filterRule:Ljava/lang/String;

    .line 166
    .line 167
    :goto_1
    move-object v6, v1

    .line 168
    goto :goto_2

    .line 169
    :cond_1
    const/4 v1, 0x0

    .line 170
    goto :goto_1

    .line 171
    :goto_2
    invoke-virtual {p0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    new-instance v1, Ljava/lang/StringBuffer;

    .line 175
    .line 176
    sget-object v7, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 177
    .line 178
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v7

    .line 182
    invoke-direct {v1, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 186
    .line 187
    .line 188
    iget-object v3, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 189
    .line 190
    invoke-virtual {v3}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 195
    .line 196
    .line 197
    const-string v3, "::nextToken()"

    .line 198
    .line 199
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    const-string v3, "{"

    .line 210
    .line 211
    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 215
    .line 216
    const/4 v7, 0x1

    .line 217
    add-int/2addr v1, v7

    .line 218
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 219
    .line 220
    new-instance v1, Ljava/lang/StringBuffer;

    .line 221
    .line 222
    sget-object v8, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 223
    .line 224
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v8

    .line 228
    invoke-direct {v1, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    const-string v8, "RefToken theRetToken;"

    .line 232
    .line 233
    invoke-virtual {v1, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    const-string v1, "for (;;) {"

    .line 244
    .line 245
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 249
    .line 250
    add-int/2addr v1, v7

    .line 251
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 252
    .line 253
    new-instance v1, Ljava/lang/StringBuffer;

    .line 254
    .line 255
    sget-object v9, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 256
    .line 257
    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v9

    .line 261
    invoke-direct {v1, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v1, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 265
    .line 266
    .line 267
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    new-instance v1, Ljava/lang/StringBuffer;

    .line 275
    .line 276
    const-string v8, "int _ttype = "

    .line 277
    .line 278
    invoke-direct {v1, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    sget-object v8, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 282
    .line 283
    invoke-virtual {v1, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 284
    .line 285
    .line 286
    const-string v8, "Token::INVALID_TYPE;"

    .line 287
    .line 288
    invoke-virtual {v1, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 289
    .line 290
    .line 291
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v1

    .line 295
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 299
    .line 300
    check-cast v1, Lantlr/LexerGrammar;

    .line 301
    .line 302
    iget-boolean v1, v1, Lantlr/LexerGrammar;->filterMode:Z

    .line 303
    .line 304
    if-eqz v1, :cond_5

    .line 305
    .line 306
    const-string v1, "setCommitToPath(false);"

    .line 307
    .line 308
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    if-eqz v6, :cond_5

    .line 312
    .line 313
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 314
    .line 315
    invoke-static {v6}, Lantlr/CodeGenerator;->encodeLexerRuleName(Ljava/lang/String;)Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v8

    .line 319
    invoke-virtual {v1, v8}, Lantlr/Grammar;->isDefined(Ljava/lang/String;)Z

    .line 320
    .line 321
    .line 322
    move-result v1

    .line 323
    const-string v8, " does not exist in this lexer"

    .line 324
    .line 325
    const-string v9, "Filter rule "

    .line 326
    .line 327
    if-nez v1, :cond_2

    .line 328
    .line 329
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 330
    .line 331
    iget-object v1, v1, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 332
    .line 333
    new-instance v5, Ljava/lang/StringBuffer;

    .line 334
    .line 335
    invoke-direct {v5, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 339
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
    invoke-virtual {v1, v5}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    goto :goto_3

    .line 352
    :cond_2
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 353
    .line 354
    invoke-static {v6}, Lantlr/CodeGenerator;->encodeLexerRuleName(Ljava/lang/String;)Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v10

    .line 358
    invoke-virtual {v1, v10}, Lantlr/Grammar;->getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;

    .line 359
    .line 360
    .line 361
    move-result-object v1

    .line 362
    check-cast v1, Lantlr/RuleSymbol;

    .line 363
    .line 364
    invoke-virtual {v1}, Lantlr/RuleSymbol;->isDefined()Z

    .line 365
    .line 366
    .line 367
    move-result v10

    .line 368
    if-nez v10, :cond_3

    .line 369
    .line 370
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 371
    .line 372
    iget-object v1, v1, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 373
    .line 374
    new-instance v5, Ljava/lang/StringBuffer;

    .line 375
    .line 376
    invoke-direct {v5, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 380
    .line 381
    .line 382
    invoke-virtual {v5, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 383
    .line 384
    .line 385
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v5

    .line 389
    invoke-virtual {v1, v5}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    goto :goto_3

    .line 393
    :cond_3
    iget-object v1, v1, Lantlr/RuleSymbol;->access:Ljava/lang/String;

    .line 394
    .line 395
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 396
    .line 397
    .line 398
    move-result v1

    .line 399
    if-eqz v1, :cond_4

    .line 400
    .line 401
    iget-object v1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 402
    .line 403
    iget-object v1, v1, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 404
    .line 405
    new-instance v5, Ljava/lang/StringBuffer;

    .line 406
    .line 407
    invoke-direct {v5, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 408
    .line 409
    .line 410
    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 411
    .line 412
    .line 413
    const-string v8, " must be protected"

    .line 414
    .line 415
    invoke-virtual {v5, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 416
    .line 417
    .line 418
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v5

    .line 422
    invoke-virtual {v1, v5}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 423
    .line 424
    .line 425
    :cond_4
    :goto_3
    const-string v1, "int _m;"

    .line 426
    .line 427
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    const-string v1, "_m = mark();"

    .line 431
    .line 432
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 433
    .line 434
    .line 435
    :cond_5
    const-string v5, "resetText();"

    .line 436
    .line 437
    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 438
    .line 439
    .line 440
    const-string v1, "try {   // for lexical and char stream error handling"

    .line 441
    .line 442
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 443
    .line 444
    .line 445
    iget v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 446
    .line 447
    add-int/2addr v1, v7

    .line 448
    iput v1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 449
    .line 450
    const/4 v1, 0x0

    .line 451
    :goto_4
    invoke-virtual {v2}, Lantlr/AlternativeBlock;->getAlternatives()Lantlr/collections/impl/Vector;

    .line 452
    .line 453
    .line 454
    move-result-object v8

    .line 455
    invoke-virtual {v8}, Lantlr/collections/impl/Vector;->size()I

    .line 456
    .line 457
    .line 458
    move-result v8

    .line 459
    if-lt v1, v8, :cond_d

    .line 460
    .line 461
    const-string v1, "line.separator"

    .line 462
    .line 463
    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    move-result-object v1

    .line 467
    invoke-virtual {p0, v2, v0}, Lantlr/CppCodeGenerator;->genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/CppBlockFinishingInfo;

    .line 468
    .line 469
    .line 470
    move-result-object v0

    .line 471
    new-instance v8, Ljava/lang/StringBuffer;

    .line 472
    .line 473
    const-string v9, "if (LA(1)==EOF_CHAR)"

    .line 474
    .line 475
    invoke-direct {v8, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 476
    .line 477
    .line 478
    invoke-virtual {v8, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 479
    .line 480
    .line 481
    const-string v9, "\t\t\t\t{"

    .line 482
    .line 483
    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 484
    .line 485
    .line 486
    invoke-virtual {v8, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 487
    .line 488
    .line 489
    const-string v9, "\t\t\t\t\tuponEOF();"

    .line 490
    .line 491
    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 492
    .line 493
    .line 494
    invoke-virtual {v8, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 495
    .line 496
    .line 497
    const-string v9, "\t\t\t\t\t_returnToken = makeToken("

    .line 498
    .line 499
    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 500
    .line 501
    .line 502
    sget-object v9, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 503
    .line 504
    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 505
    .line 506
    .line 507
    const-string v9, "Token::EOF_TYPE);"

    .line 508
    .line 509
    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 510
    .line 511
    .line 512
    invoke-virtual {v8, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 513
    .line 514
    .line 515
    const-string v9, "\t\t\t\t}"

    .line 516
    .line 517
    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 518
    .line 519
    .line 520
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 521
    .line 522
    .line 523
    move-result-object v8

    .line 524
    new-instance v10, Ljava/lang/StringBuffer;

    .line 525
    .line 526
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 527
    .line 528
    .line 529
    move-result-object v8

    .line 530
    invoke-direct {v10, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 531
    .line 532
    .line 533
    invoke-virtual {v10, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 534
    .line 535
    .line 536
    const-string v8, "\t\t\t\t"

    .line 537
    .line 538
    invoke-virtual {v10, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 539
    .line 540
    .line 541
    invoke-virtual {v10}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 542
    .line 543
    .line 544
    move-result-object v8

    .line 545
    iget-object v10, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 546
    .line 547
    check-cast v10, Lantlr/LexerGrammar;

    .line 548
    .line 549
    iget-boolean v10, v10, Lantlr/LexerGrammar;->filterMode:Z

    .line 550
    .line 551
    const-string v11, "RecognitionException& e) {"

    .line 552
    .line 553
    const-string v12, "(false);}"

    .line 554
    .line 555
    const-string v13, "else {"

    .line 556
    .line 557
    const-string v14, "}"

    .line 558
    .line 559
    if-eqz v10, :cond_7

    .line 560
    .line 561
    if-nez v6, :cond_6

    .line 562
    .line 563
    new-instance v9, Ljava/lang/StringBuffer;

    .line 564
    .line 565
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v8

    .line 569
    invoke-direct {v9, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 570
    .line 571
    .line 572
    const-string v8, "else {consume(); goto tryAgain;}"

    .line 573
    .line 574
    invoke-virtual {v9, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 575
    .line 576
    .line 577
    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 578
    .line 579
    .line 580
    move-result-object v8

    .line 581
    goto/16 :goto_5

    .line 582
    .line 583
    :cond_6
    new-instance v10, Ljava/lang/StringBuffer;

    .line 584
    .line 585
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 586
    .line 587
    .line 588
    move-result-object v8

    .line 589
    invoke-direct {v10, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 590
    .line 591
    .line 592
    invoke-virtual {v10, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 593
    .line 594
    .line 595
    invoke-virtual {v10, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 596
    .line 597
    .line 598
    const-string v8, "\t\t\t\t\tcommit();"

    .line 599
    .line 600
    invoke-virtual {v10, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 601
    .line 602
    .line 603
    invoke-virtual {v10, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 604
    .line 605
    .line 606
    const-string v8, "\t\t\t\t\ttry {m"

    .line 607
    .line 608
    invoke-virtual {v10, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 609
    .line 610
    .line 611
    invoke-virtual {v10, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 612
    .line 613
    .line 614
    invoke-virtual {v10, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 615
    .line 616
    .line 617
    invoke-virtual {v10, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 618
    .line 619
    .line 620
    const-string v8, "\t\t\t\t\tcatch("

    .line 621
    .line 622
    invoke-virtual {v10, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 623
    .line 624
    .line 625
    sget-object v8, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 626
    .line 627
    invoke-virtual {v10, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 628
    .line 629
    .line 630
    invoke-virtual {v10, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 631
    .line 632
    .line 633
    invoke-virtual {v10, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 634
    .line 635
    .line 636
    const-string v8, "\t\t\t\t\t\t// catastrophic failure"

    .line 637
    .line 638
    invoke-virtual {v10, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 639
    .line 640
    .line 641
    invoke-virtual {v10, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 642
    .line 643
    .line 644
    const-string v8, "\t\t\t\t\t\treportError(e);"

    .line 645
    .line 646
    invoke-virtual {v10, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 647
    .line 648
    .line 649
    invoke-virtual {v10, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 650
    .line 651
    .line 652
    const-string v8, "\t\t\t\t\t\tconsume();"

    .line 653
    .line 654
    invoke-virtual {v10, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 655
    .line 656
    .line 657
    invoke-virtual {v10, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 658
    .line 659
    .line 660
    const-string v8, "\t\t\t\t\t}"

    .line 661
    .line 662
    invoke-virtual {v10, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 663
    .line 664
    .line 665
    invoke-virtual {v10, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 666
    .line 667
    .line 668
    const-string v8, "\t\t\t\t\tgoto tryAgain;"

    .line 669
    .line 670
    invoke-virtual {v10, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 671
    .line 672
    .line 673
    invoke-virtual {v10, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 674
    .line 675
    .line 676
    invoke-virtual {v10, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 677
    .line 678
    .line 679
    invoke-virtual {v10}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 680
    .line 681
    .line 682
    move-result-object v8

    .line 683
    goto :goto_5

    .line 684
    :cond_7
    new-instance v9, Ljava/lang/StringBuffer;

    .line 685
    .line 686
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 687
    .line 688
    .line 689
    move-result-object v8

    .line 690
    invoke-direct {v9, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 691
    .line 692
    .line 693
    invoke-virtual {v9, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 694
    .line 695
    .line 696
    iget-object v8, p0, Lantlr/CppCodeGenerator;->throwNoViable:Ljava/lang/String;

    .line 697
    .line 698
    invoke-virtual {v9, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 699
    .line 700
    .line 701
    invoke-virtual {v9, v14}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 702
    .line 703
    .line 704
    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 705
    .line 706
    .line 707
    move-result-object v8

    .line 708
    :goto_5
    invoke-direct {p0, v0, v8}, Lantlr/CppCodeGenerator;->genBlockFinish(Lantlr/CppBlockFinishingInfo;Ljava/lang/String;)V

    .line 709
    .line 710
    .line 711
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 712
    .line 713
    check-cast v0, Lantlr/LexerGrammar;

    .line 714
    .line 715
    iget-boolean v0, v0, Lantlr/LexerGrammar;->filterMode:Z

    .line 716
    .line 717
    if-eqz v0, :cond_8

    .line 718
    .line 719
    if-eqz v6, :cond_8

    .line 720
    .line 721
    const-string v0, "commit();"

    .line 722
    .line 723
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 724
    .line 725
    .line 726
    :cond_8
    new-instance v0, Ljava/lang/StringBuffer;

    .line 727
    .line 728
    const-string v8, "if ( !_returnToken )"

    .line 729
    .line 730
    invoke-direct {v0, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 731
    .line 732
    .line 733
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 734
    .line 735
    .line 736
    const-string v8, "\t\t\t\tgoto tryAgain; // found SKIP token"

    .line 737
    .line 738
    invoke-virtual {v0, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 739
    .line 740
    .line 741
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 742
    .line 743
    .line 744
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 745
    .line 746
    .line 747
    move-result-object v0

    .line 748
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 749
    .line 750
    .line 751
    const-string v0, "_ttype = _returnToken->getType();"

    .line 752
    .line 753
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 754
    .line 755
    .line 756
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 757
    .line 758
    check-cast v0, Lantlr/LexerGrammar;

    .line 759
    .line 760
    invoke-virtual {v0}, Lantlr/LexerGrammar;->getTestLiterals()Z

    .line 761
    .line 762
    .line 763
    move-result v0

    .line 764
    if-eqz v0, :cond_9

    .line 765
    .line 766
    invoke-direct {p0}, Lantlr/CppCodeGenerator;->genLiteralsTest()V

    .line 767
    .line 768
    .line 769
    :cond_9
    const-string v0, "_returnToken->setType(_ttype);"

    .line 770
    .line 771
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 772
    .line 773
    .line 774
    const-string v0, "return _returnToken;"

    .line 775
    .line 776
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 777
    .line 778
    .line 779
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 780
    .line 781
    sub-int/2addr v0, v7

    .line 782
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 783
    .line 784
    invoke-virtual {p0, v14}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 785
    .line 786
    .line 787
    new-instance v0, Ljava/lang/StringBuffer;

    .line 788
    .line 789
    const-string v1, "catch ("

    .line 790
    .line 791
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 792
    .line 793
    .line 794
    sget-object v8, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 795
    .line 796
    invoke-virtual {v0, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 797
    .line 798
    .line 799
    invoke-virtual {v0, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 800
    .line 801
    .line 802
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 803
    .line 804
    .line 805
    move-result-object v0

    .line 806
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 807
    .line 808
    .line 809
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 810
    .line 811
    add-int/2addr v0, v7

    .line 812
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 813
    .line 814
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 815
    .line 816
    check-cast v0, Lantlr/LexerGrammar;

    .line 817
    .line 818
    iget-boolean v0, v0, Lantlr/LexerGrammar;->filterMode:Z

    .line 819
    .line 820
    const-string v8, "consume();"

    .line 821
    .line 822
    if-eqz v0, :cond_b

    .line 823
    .line 824
    const-string v0, "if ( !getCommitToPath() ) {"

    .line 825
    .line 826
    if-nez v6, :cond_a

    .line 827
    .line 828
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 829
    .line 830
    .line 831
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 832
    .line 833
    add-int/2addr v0, v7

    .line 834
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 835
    .line 836
    invoke-virtual {p0, v8}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 837
    .line 838
    .line 839
    const-string v0, "goto tryAgain;"

    .line 840
    .line 841
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 842
    .line 843
    .line 844
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 845
    .line 846
    sub-int/2addr v0, v7

    .line 847
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 848
    .line 849
    invoke-virtual {p0, v14}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 850
    .line 851
    .line 852
    goto :goto_6

    .line 853
    :cond_a
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 854
    .line 855
    .line 856
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 857
    .line 858
    add-int/2addr v0, v7

    .line 859
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 860
    .line 861
    const-string v0, "rewind(_m);"

    .line 862
    .line 863
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 864
    .line 865
    .line 866
    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 867
    .line 868
    .line 869
    new-instance v0, Ljava/lang/StringBuffer;

    .line 870
    .line 871
    const-string v5, "try {m"

    .line 872
    .line 873
    invoke-direct {v0, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 874
    .line 875
    .line 876
    invoke-virtual {v0, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 877
    .line 878
    .line 879
    invoke-virtual {v0, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 880
    .line 881
    .line 882
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 883
    .line 884
    .line 885
    move-result-object v0

    .line 886
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 887
    .line 888
    .line 889
    new-instance v0, Ljava/lang/StringBuffer;

    .line 890
    .line 891
    const-string v5, "catch("

    .line 892
    .line 893
    invoke-direct {v0, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 894
    .line 895
    .line 896
    sget-object v5, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 897
    .line 898
    invoke-virtual {v0, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 899
    .line 900
    .line 901
    const-string v5, "RecognitionException& ee) {"

    .line 902
    .line 903
    invoke-virtual {v0, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 904
    .line 905
    .line 906
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 907
    .line 908
    .line 909
    move-result-object v0

    .line 910
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 911
    .line 912
    .line 913
    const-string v0, "\t// horrendous failure: error in filter rule"

    .line 914
    .line 915
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 916
    .line 917
    .line 918
    const-string v0, "\treportError(ee);"

    .line 919
    .line 920
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 921
    .line 922
    .line 923
    const-string v0, "\tconsume();"

    .line 924
    .line 925
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 926
    .line 927
    .line 928
    invoke-virtual {p0, v14}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 929
    .line 930
    .line 931
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 932
    .line 933
    sub-int/2addr v0, v7

    .line 934
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 935
    .line 936
    invoke-virtual {p0, v14}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 937
    .line 938
    .line 939
    const-string v0, "else"

    .line 940
    .line 941
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 942
    .line 943
    .line 944
    :cond_b
    :goto_6
    invoke-virtual {v2}, Lantlr/RuleBlock;->getDefaultErrorHandler()Z

    .line 945
    .line 946
    .line 947
    move-result v0

    .line 948
    if-eqz v0, :cond_c

    .line 949
    .line 950
    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 951
    .line 952
    .line 953
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 954
    .line 955
    add-int/2addr v0, v7

    .line 956
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 957
    .line 958
    const-string v0, "reportError(e);"

    .line 959
    .line 960
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 961
    .line 962
    .line 963
    invoke-virtual {p0, v8}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 964
    .line 965
    .line 966
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 967
    .line 968
    sub-int/2addr v0, v7

    .line 969
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 970
    .line 971
    invoke-virtual {p0, v14}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 972
    .line 973
    .line 974
    goto :goto_7

    .line 975
    :cond_c
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 976
    .line 977
    add-int/2addr v0, v7

    .line 978
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 979
    .line 980
    new-instance v0, Ljava/lang/StringBuffer;

    .line 981
    .line 982
    const-string v2, "throw "

    .line 983
    .line 984
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 985
    .line 986
    .line 987
    sget-object v2, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 988
    .line 989
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 990
    .line 991
    .line 992
    const-string v2, "TokenStreamRecognitionException(e);"

    .line 993
    .line 994
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 995
    .line 996
    .line 997
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 998
    .line 999
    .line 1000
    move-result-object v0

    .line 1001
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1002
    .line 1003
    .line 1004
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 1005
    .line 1006
    sub-int/2addr v0, v7

    .line 1007
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 1008
    .line 1009
    :goto_7
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 1010
    .line 1011
    sub-int/2addr v0, v7

    .line 1012
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 1013
    .line 1014
    invoke-virtual {p0, v14}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1015
    .line 1016
    .line 1017
    new-instance v0, Ljava/lang/StringBuffer;

    .line 1018
    .line 1019
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 1020
    .line 1021
    .line 1022
    sget-object v2, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 1023
    .line 1024
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1025
    .line 1026
    .line 1027
    const-string v2, "CharStreamIOException& csie) {"

    .line 1028
    .line 1029
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1030
    .line 1031
    .line 1032
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 1033
    .line 1034
    .line 1035
    move-result-object v0

    .line 1036
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1037
    .line 1038
    .line 1039
    new-instance v0, Ljava/lang/StringBuffer;

    .line 1040
    .line 1041
    const-string v2, "\tthrow "

    .line 1042
    .line 1043
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 1044
    .line 1045
    .line 1046
    sget-object v3, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 1047
    .line 1048
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1049
    .line 1050
    .line 1051
    const-string v3, "TokenStreamIOException(csie.io);"

    .line 1052
    .line 1053
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1054
    .line 1055
    .line 1056
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 1057
    .line 1058
    .line 1059
    move-result-object v0

    .line 1060
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1061
    .line 1062
    .line 1063
    invoke-virtual {p0, v14}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1064
    .line 1065
    .line 1066
    new-instance v0, Ljava/lang/StringBuffer;

    .line 1067
    .line 1068
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 1069
    .line 1070
    .line 1071
    sget-object v1, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 1072
    .line 1073
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1074
    .line 1075
    .line 1076
    const-string v1, "CharStreamException& cse) {"

    .line 1077
    .line 1078
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1079
    .line 1080
    .line 1081
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 1082
    .line 1083
    .line 1084
    move-result-object v0

    .line 1085
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1086
    .line 1087
    .line 1088
    new-instance v0, Ljava/lang/StringBuffer;

    .line 1089
    .line 1090
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 1091
    .line 1092
    .line 1093
    sget-object v1, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 1094
    .line 1095
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1096
    .line 1097
    .line 1098
    const-string v1, "TokenStreamException(cse.getMessage());"

    .line 1099
    .line 1100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1101
    .line 1102
    .line 1103
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 1104
    .line 1105
    .line 1106
    move-result-object v0

    .line 1107
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1108
    .line 1109
    .line 1110
    invoke-virtual {p0, v14}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1111
    .line 1112
    .line 1113
    const-string v0, "tryAgain:;"

    .line 1114
    .line 1115
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->_println(Ljava/lang/String;)V

    .line 1116
    .line 1117
    .line 1118
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 1119
    .line 1120
    sub-int/2addr v0, v7

    .line 1121
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 1122
    .line 1123
    invoke-virtual {p0, v14}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1124
    .line 1125
    .line 1126
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 1127
    .line 1128
    sub-int/2addr v0, v7

    .line 1129
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 1130
    .line 1131
    invoke-virtual {p0, v14}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1132
    .line 1133
    .line 1134
    invoke-virtual {p0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1135
    .line 1136
    .line 1137
    return-void

    .line 1138
    :cond_d
    invoke-virtual {v2, v1}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 1139
    .line 1140
    .line 1141
    move-result-object v8

    .line 1142
    iget-object v8, v8, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    .line 1143
    .line 1144
    aget-object v8, v8, v7

    .line 1145
    .line 1146
    invoke-virtual {v8}, Lantlr/Lookahead;->containsEpsilon()Z

    .line 1147
    .line 1148
    .line 1149
    move-result v8

    .line 1150
    if-eqz v8, :cond_e

    .line 1151
    .line 1152
    iget-object v8, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 1153
    .line 1154
    const-string v9, "found optional path in nextToken()"

    .line 1155
    .line 1156
    invoke-virtual {v8, v9}, Lantlr/Tool;->warning(Ljava/lang/String;)V

    .line 1157
    .line 1158
    .line 1159
    :cond_e
    add-int/lit8 v1, v1, 0x1

    .line 1160
    .line 1161
    goto/16 :goto_4

    .line 1162
    .line 1163
    :cond_f
    add-int/lit8 v1, v1, 0x1

    .line 1164
    .line 1165
    goto/16 :goto_0
.end method

.method public genRule(Lantlr/RuleSymbol;ZILjava/lang/String;)V
    .locals 16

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
    iget-boolean v3, v0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    .line 8
    .line 9
    if-nez v3, :cond_0

    .line 10
    .line 11
    iget-boolean v3, v0, Lantlr/CppCodeGenerator;->DEBUG_CPP_CODE_GENERATOR:Z

    .line 12
    .line 13
    if-eqz v3, :cond_1

    .line 14
    .line 15
    :cond_0
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 16
    .line 17
    new-instance v4, Ljava/lang/StringBuffer;

    .line 18
    .line 19
    const-string v5, "genRule("

    .line 20
    .line 21
    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 29
    .line 30
    .line 31
    const-string v5, ")"

    .line 32
    .line 33
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    invoke-virtual/range {p1 .. p1}, Lantlr/RuleSymbol;->isDefined()Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-nez v3, :cond_2

    .line 48
    .line 49
    iget-object v2, v0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 50
    .line 51
    new-instance v3, Ljava/lang/StringBuffer;

    .line 52
    .line 53
    const-string v4, "undefined rule: "

    .line 54
    .line 55
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v2, v1}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_2
    invoke-virtual/range {p1 .. p1}, Lantlr/RuleSymbol;->getBlock()Lantlr/RuleBlock;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    iput-object v3, v0, Lantlr/CppCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 78
    .line 79
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    iput-object v4, v0, Lantlr/CppCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 84
    .line 85
    iget-object v4, v0, Lantlr/CppCodeGenerator;->declaredASTVariables:Ljava/util/Hashtable;

    .line 86
    .line 87
    invoke-virtual {v4}, Ljava/util/Hashtable;->clear()V

    .line 88
    .line 89
    .line 90
    iget-boolean v4, v0, Lantlr/CppCodeGenerator;->genAST:Z

    .line 91
    .line 92
    const/4 v5, 0x0

    .line 93
    const/4 v6, 0x1

    .line 94
    if-eqz v4, :cond_3

    .line 95
    .line 96
    invoke-virtual {v3}, Lantlr/AlternativeBlock;->getAutoGen()Z

    .line 97
    .line 98
    .line 99
    move-result v7

    .line 100
    if-eqz v7, :cond_3

    .line 101
    .line 102
    const/4 v7, 0x1

    .line 103
    goto :goto_0

    .line 104
    :cond_3
    const/4 v7, 0x0

    .line 105
    :goto_0
    iput-boolean v7, v0, Lantlr/CppCodeGenerator;->genAST:Z

    .line 106
    .line 107
    invoke-virtual {v3}, Lantlr/AlternativeBlock;->getAutoGen()Z

    .line 108
    .line 109
    .line 110
    move-result v7

    .line 111
    iput-boolean v7, v0, Lantlr/CppCodeGenerator;->saveText:Z

    .line 112
    .line 113
    iget-object v7, v1, Lantlr/RuleSymbol;->comment:Ljava/lang/String;

    .line 114
    .line 115
    if-eqz v7, :cond_4

    .line 116
    .line 117
    invoke-virtual {v0, v7}, Lantlr/CppCodeGenerator;->_println(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    :cond_4
    iget-object v7, v3, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    .line 121
    .line 122
    const-string v8, " "

    .line 123
    .line 124
    if-eqz v7, :cond_5

    .line 125
    .line 126
    new-instance v9, Ljava/lang/StringBuffer;

    .line 127
    .line 128
    invoke-virtual {v3}, Lantlr/GrammarElement;->getLine()I

    .line 129
    .line 130
    .line 131
    move-result v10

    .line 132
    invoke-virtual {v3}, Lantlr/GrammarElement;->getColumn()I

    .line 133
    .line 134
    .line 135
    move-result v11

    .line 136
    invoke-virtual {v0, v7, v10, v11}, Lantlr/CodeGenerator;->extractTypeOfAction(Ljava/lang/String;II)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v7

    .line 140
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    invoke-direct {v9, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v9, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v9}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    invoke-virtual {v0, v7}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    goto :goto_1

    .line 158
    :cond_5
    const-string v7, "void "

    .line 159
    .line 160
    invoke-virtual {v0, v7}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    :goto_1
    new-instance v7, Ljava/lang/StringBuffer;

    .line 164
    .line 165
    invoke-static/range {p4 .. p4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v9

    .line 169
    invoke-direct {v7, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v9

    .line 176
    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 177
    .line 178
    .line 179
    const-string v9, "("

    .line 180
    .line 181
    invoke-virtual {v7, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v7

    .line 188
    invoke-virtual {v0, v7}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    iget-object v7, v0, Lantlr/CppCodeGenerator;->commonExtraParams:Ljava/lang/String;

    .line 192
    .line 193
    invoke-virtual {v0, v7}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    iget-object v7, v0, Lantlr/CppCodeGenerator;->commonExtraParams:Ljava/lang/String;

    .line 197
    .line 198
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 199
    .line 200
    .line 201
    move-result v7

    .line 202
    if-eqz v7, :cond_6

    .line 203
    .line 204
    iget-object v7, v3, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    .line 205
    .line 206
    if-eqz v7, :cond_6

    .line 207
    .line 208
    const-string v7, ","

    .line 209
    .line 210
    invoke-virtual {v0, v7}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    :cond_6
    iget-object v7, v3, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    .line 214
    .line 215
    const-string v9, ") "

    .line 216
    .line 217
    const-string v10, ""

    .line 218
    .line 219
    if-eqz v7, :cond_a

    .line 220
    .line 221
    invoke-virtual {v0, v10}, Lantlr/CppCodeGenerator;->_println(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    iget v7, v0, Lantlr/CodeGenerator;->tabs:I

    .line 225
    .line 226
    add-int/2addr v7, v6

    .line 227
    iput v7, v0, Lantlr/CodeGenerator;->tabs:I

    .line 228
    .line 229
    iget-object v7, v3, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    .line 230
    .line 231
    const/16 v11, 0x3d

    .line 232
    .line 233
    invoke-virtual {v7, v11}, Ljava/lang/String;->indexOf(I)I

    .line 234
    .line 235
    .line 236
    move-result v12

    .line 237
    const/4 v13, -0x1

    .line 238
    if-eq v12, v13, :cond_9

    .line 239
    .line 240
    move-object v6, v10

    .line 241
    move v14, v12

    .line 242
    const/4 v15, 0x0

    .line 243
    move-object v12, v7

    .line 244
    move-object v7, v6

    .line 245
    :cond_7
    :goto_2
    if-eq v15, v13, :cond_9

    .line 246
    .line 247
    if-ne v14, v13, :cond_8

    .line 248
    .line 249
    goto :goto_3

    .line 250
    :cond_8
    new-instance v15, Ljava/lang/StringBuffer;

    .line 251
    .line 252
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v7

    .line 256
    invoke-direct {v15, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v15, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 260
    .line 261
    .line 262
    invoke-virtual {v12, v5, v14}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v6

    .line 266
    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v6

    .line 270
    invoke-virtual {v15, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 271
    .line 272
    .line 273
    invoke-virtual {v15}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v7

    .line 277
    const/16 v6, 0x2c

    .line 278
    .line 279
    invoke-virtual {v12, v6, v14}, Ljava/lang/String;->indexOf(II)I

    .line 280
    .line 281
    .line 282
    move-result v15

    .line 283
    const-string v6, ", "

    .line 284
    .line 285
    if-eq v15, v13, :cond_7

    .line 286
    .line 287
    add-int/lit8 v14, v15, 0x1

    .line 288
    .line 289
    invoke-virtual {v12, v14}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v12

    .line 293
    invoke-virtual {v12}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v12

    .line 297
    invoke-virtual {v12, v11}, Ljava/lang/String;->indexOf(I)I

    .line 298
    .line 299
    .line 300
    move-result v14

    .line 301
    if-ne v14, v13, :cond_7

    .line 302
    .line 303
    new-instance v11, Ljava/lang/StringBuffer;

    .line 304
    .line 305
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v7

    .line 309
    invoke-direct {v11, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v11, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 313
    .line 314
    .line 315
    invoke-virtual {v11, v12}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v11}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v7

    .line 322
    const/16 v11, 0x3d

    .line 323
    .line 324
    goto :goto_2

    .line 325
    :cond_9
    :goto_3
    invoke-virtual {v0, v7}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    iget v6, v0, Lantlr/CodeGenerator;->tabs:I

    .line 329
    .line 330
    const/4 v7, 0x1

    .line 331
    sub-int/2addr v6, v7

    .line 332
    iput v6, v0, Lantlr/CodeGenerator;->tabs:I

    .line 333
    .line 334
    invoke-virtual {v0, v9}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    goto :goto_4

    .line 338
    :cond_a
    const/4 v7, 0x1

    .line 339
    invoke-virtual {v0, v9}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    :goto_4
    const-string v6, "{"

    .line 343
    .line 344
    invoke-virtual {v0, v6}, Lantlr/CppCodeGenerator;->_println(Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    iget v6, v0, Lantlr/CodeGenerator;->tabs:I

    .line 348
    .line 349
    add-int/2addr v6, v7

    .line 350
    iput v6, v0, Lantlr/CodeGenerator;->tabs:I

    .line 351
    .line 352
    iget-object v6, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 353
    .line 354
    iget-boolean v7, v6, Lantlr/Grammar;->traceRules:Z

    .line 355
    .line 356
    if-eqz v7, :cond_d

    .line 357
    .line 358
    instance-of v6, v6, Lantlr/TreeWalkerGrammar;

    .line 359
    .line 360
    if-eqz v6, :cond_c

    .line 361
    .line 362
    iget-boolean v6, v0, Lantlr/CppCodeGenerator;->usingCustomAST:Z

    .line 363
    .line 364
    const-string v7, "Tracer traceInOut(this,\""

    .line 365
    .line 366
    if-eqz v6, :cond_b

    .line 367
    .line 368
    new-instance v6, Ljava/lang/StringBuffer;

    .line 369
    .line 370
    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 371
    .line 372
    .line 373
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object v7

    .line 377
    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 378
    .line 379
    .line 380
    const-string v7, "\","

    .line 381
    .line 382
    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 383
    .line 384
    .line 385
    sget-object v7, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 386
    .line 387
    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 388
    .line 389
    .line 390
    const-string v7, "RefAST"

    .line 391
    .line 392
    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 393
    .line 394
    .line 395
    const-string v7, "(_t));"

    .line 396
    .line 397
    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 398
    .line 399
    .line 400
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v6

    .line 404
    invoke-virtual {v0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 405
    .line 406
    .line 407
    goto :goto_5

    .line 408
    :cond_b
    new-instance v6, Ljava/lang/StringBuffer;

    .line 409
    .line 410
    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 411
    .line 412
    .line 413
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v7

    .line 417
    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 418
    .line 419
    .line 420
    const-string v7, "\",_t);"

    .line 421
    .line 422
    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 423
    .line 424
    .line 425
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 426
    .line 427
    .line 428
    move-result-object v6

    .line 429
    invoke-virtual {v0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 430
    .line 431
    .line 432
    goto :goto_5

    .line 433
    :cond_c
    new-instance v6, Ljava/lang/StringBuffer;

    .line 434
    .line 435
    const-string v7, "Tracer traceInOut(this, \""

    .line 436
    .line 437
    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 438
    .line 439
    .line 440
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v7

    .line 444
    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 445
    .line 446
    .line 447
    const-string v7, "\");"

    .line 448
    .line 449
    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 450
    .line 451
    .line 452
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v6

    .line 456
    invoke-virtual {v0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 457
    .line 458
    .line 459
    :cond_d
    :goto_5
    iget-object v6, v3, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    .line 460
    .line 461
    const-string v7, ";"

    .line 462
    .line 463
    if-eqz v6, :cond_e

    .line 464
    .line 465
    invoke-virtual {v0, v3}, Lantlr/CppCodeGenerator;->genLineNo(Lantlr/GrammarElement;)V

    .line 466
    .line 467
    .line 468
    new-instance v6, Ljava/lang/StringBuffer;

    .line 469
    .line 470
    iget-object v9, v3, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    .line 471
    .line 472
    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v9

    .line 476
    invoke-direct {v6, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 477
    .line 478
    .line 479
    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 480
    .line 481
    .line 482
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 483
    .line 484
    .line 485
    move-result-object v6

    .line 486
    invoke-virtual {v0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 487
    .line 488
    .line 489
    invoke-virtual/range {p0 .. p0}, Lantlr/CppCodeGenerator;->genLineNo2()V

    .line 490
    .line 491
    .line 492
    :cond_e
    iget-object v6, v0, Lantlr/CppCodeGenerator;->commonLocalVars:Ljava/lang/String;

    .line 493
    .line 494
    invoke-virtual {v6, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 495
    .line 496
    .line 497
    move-result v6

    .line 498
    if-nez v6, :cond_f

    .line 499
    .line 500
    iget-object v6, v0, Lantlr/CppCodeGenerator;->commonLocalVars:Ljava/lang/String;

    .line 501
    .line 502
    invoke-virtual {v0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 503
    .line 504
    .line 505
    :cond_f
    iget-object v6, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 506
    .line 507
    instance-of v6, v6, Lantlr/LexerGrammar;

    .line 508
    .line 509
    if-eqz v6, :cond_11

    .line 510
    .line 511
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 512
    .line 513
    .line 514
    move-result-object v6

    .line 515
    const-string v9, "mEOF"

    .line 516
    .line 517
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 518
    .line 519
    .line 520
    move-result v6

    .line 521
    const-string v9, "_ttype = "

    .line 522
    .line 523
    if-eqz v6, :cond_10

    .line 524
    .line 525
    new-instance v6, Ljava/lang/StringBuffer;

    .line 526
    .line 527
    invoke-direct {v6, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 528
    .line 529
    .line 530
    sget-object v9, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 531
    .line 532
    invoke-virtual {v6, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 533
    .line 534
    .line 535
    const-string v9, "Token::EOF_TYPE;"

    .line 536
    .line 537
    invoke-virtual {v6, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 538
    .line 539
    .line 540
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v6

    .line 544
    invoke-virtual {v0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 545
    .line 546
    .line 547
    goto :goto_6

    .line 548
    :cond_10
    new-instance v6, Ljava/lang/StringBuffer;

    .line 549
    .line 550
    invoke-direct {v6, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 551
    .line 552
    .line 553
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 554
    .line 555
    .line 556
    move-result-object v9

    .line 557
    const/4 v11, 0x1

    .line 558
    invoke-virtual {v9, v11}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 559
    .line 560
    .line 561
    move-result-object v9

    .line 562
    invoke-virtual {v6, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 563
    .line 564
    .line 565
    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 566
    .line 567
    .line 568
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 569
    .line 570
    .line 571
    move-result-object v6

    .line 572
    invoke-virtual {v0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 573
    .line 574
    .line 575
    :goto_6
    new-instance v6, Ljava/lang/StringBuffer;

    .line 576
    .line 577
    sget-object v9, Lantlr/CppCodeGenerator;->namespaceStd:Ljava/lang/String;

    .line 578
    .line 579
    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 580
    .line 581
    .line 582
    move-result-object v9

    .line 583
    invoke-direct {v6, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 584
    .line 585
    .line 586
    const-string v9, "string::size_type _saveIndex;"

    .line 587
    .line 588
    invoke-virtual {v6, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 589
    .line 590
    .line 591
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 592
    .line 593
    .line 594
    move-result-object v6

    .line 595
    invoke-virtual {v0, v6}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 596
    .line 597
    .line 598
    :cond_11
    iget-object v6, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 599
    .line 600
    iget-boolean v9, v6, Lantlr/Grammar;->debuggingOutput:Z

    .line 601
    .line 602
    if-eqz v9, :cond_13

    .line 603
    .line 604
    instance-of v9, v6, Lantlr/ParserGrammar;

    .line 605
    .line 606
    const-string v11, "fireEnterRule("

    .line 607
    .line 608
    if-eqz v9, :cond_12

    .line 609
    .line 610
    new-instance v6, Ljava/lang/StringBuffer;

    .line 611
    .line 612
    invoke-direct {v6, v11}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 613
    .line 614
    .line 615
    invoke-virtual {v6, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 616
    .line 617
    .line 618
    const-string v2, ",0);"

    .line 619
    .line 620
    invoke-virtual {v6, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 621
    .line 622
    .line 623
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 624
    .line 625
    .line 626
    move-result-object v2

    .line 627
    invoke-virtual {v0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 628
    .line 629
    .line 630
    goto :goto_7

    .line 631
    :cond_12
    instance-of v6, v6, Lantlr/LexerGrammar;

    .line 632
    .line 633
    if-eqz v6, :cond_13

    .line 634
    .line 635
    new-instance v6, Ljava/lang/StringBuffer;

    .line 636
    .line 637
    invoke-direct {v6, v11}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 638
    .line 639
    .line 640
    invoke-virtual {v6, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 641
    .line 642
    .line 643
    const-string v2, ",_ttype);"

    .line 644
    .line 645
    invoke-virtual {v6, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 646
    .line 647
    .line 648
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 649
    .line 650
    .line 651
    move-result-object v2

    .line 652
    invoke-virtual {v0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 653
    .line 654
    .line 655
    :cond_13
    :goto_7
    iget-object v2, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 656
    .line 657
    instance-of v2, v2, Lantlr/TreeWalkerGrammar;

    .line 658
    .line 659
    if-eqz v2, :cond_14

    .line 660
    .line 661
    new-instance v2, Ljava/lang/StringBuffer;

    .line 662
    .line 663
    iget-object v6, v0, Lantlr/CppCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 664
    .line 665
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 666
    .line 667
    .line 668
    move-result-object v6

    .line 669
    invoke-direct {v2, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 670
    .line 671
    .line 672
    invoke-virtual {v2, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 673
    .line 674
    .line 675
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 676
    .line 677
    .line 678
    move-result-object v6

    .line 679
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 680
    .line 681
    .line 682
    const-string v6, "_AST_in = (_t == "

    .line 683
    .line 684
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 685
    .line 686
    .line 687
    iget-object v6, v0, Lantlr/CppCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 688
    .line 689
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 690
    .line 691
    .line 692
    const-string v6, "(ASTNULL)) ? "

    .line 693
    .line 694
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 695
    .line 696
    .line 697
    iget-object v6, v0, Lantlr/CppCodeGenerator;->labeledElementASTInit:Ljava/lang/String;

    .line 698
    .line 699
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 700
    .line 701
    .line 702
    const-string v6, " : _t;"

    .line 703
    .line 704
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 705
    .line 706
    .line 707
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 708
    .line 709
    .line 710
    move-result-object v2

    .line 711
    invoke-virtual {v0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 712
    .line 713
    .line 714
    :cond_14
    iget-object v2, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 715
    .line 716
    iget-boolean v2, v2, Lantlr/Grammar;->buildAST:Z

    .line 717
    .line 718
    const-string v6, "returnAST = "

    .line 719
    .line 720
    if-eqz v2, :cond_15

    .line 721
    .line 722
    new-instance v2, Ljava/lang/StringBuffer;

    .line 723
    .line 724
    invoke-direct {v2, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 725
    .line 726
    .line 727
    iget-object v9, v0, Lantlr/CppCodeGenerator;->labeledElementASTInit:Ljava/lang/String;

    .line 728
    .line 729
    invoke-virtual {v2, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 730
    .line 731
    .line 732
    invoke-virtual {v2, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 733
    .line 734
    .line 735
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 736
    .line 737
    .line 738
    move-result-object v2

    .line 739
    invoke-virtual {v0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 740
    .line 741
    .line 742
    new-instance v2, Ljava/lang/StringBuffer;

    .line 743
    .line 744
    sget-object v9, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 745
    .line 746
    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 747
    .line 748
    .line 749
    move-result-object v9

    .line 750
    invoke-direct {v2, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 751
    .line 752
    .line 753
    const-string v9, "ASTPair currentAST;"

    .line 754
    .line 755
    invoke-virtual {v2, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 756
    .line 757
    .line 758
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 759
    .line 760
    .line 761
    move-result-object v2

    .line 762
    invoke-virtual {v0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 763
    .line 764
    .line 765
    new-instance v2, Ljava/lang/StringBuffer;

    .line 766
    .line 767
    iget-object v9, v0, Lantlr/CppCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    .line 768
    .line 769
    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 770
    .line 771
    .line 772
    move-result-object v9

    .line 773
    invoke-direct {v2, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 774
    .line 775
    .line 776
    invoke-virtual {v2, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 777
    .line 778
    .line 779
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 780
    .line 781
    .line 782
    move-result-object v8

    .line 783
    invoke-virtual {v2, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 784
    .line 785
    .line 786
    const-string v8, "_AST = "

    .line 787
    .line 788
    invoke-virtual {v2, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 789
    .line 790
    .line 791
    iget-object v8, v0, Lantlr/CppCodeGenerator;->labeledElementASTInit:Ljava/lang/String;

    .line 792
    .line 793
    invoke-virtual {v2, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 794
    .line 795
    .line 796
    invoke-virtual {v2, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 797
    .line 798
    .line 799
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 800
    .line 801
    .line 802
    move-result-object v2

    .line 803
    invoke-virtual {v0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 804
    .line 805
    .line 806
    :cond_15
    invoke-virtual {v0, v3}, Lantlr/CppCodeGenerator;->genBlockPreamble(Lantlr/AlternativeBlock;)V

    .line 807
    .line 808
    .line 809
    invoke-virtual {v0, v3}, Lantlr/CppCodeGenerator;->genBlockInitAction(Lantlr/AlternativeBlock;)V

    .line 810
    .line 811
    .line 812
    invoke-virtual {v0, v10}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 813
    .line 814
    .line 815
    invoke-virtual {v3, v10}, Lantlr/RuleBlock;->findExceptionSpec(Ljava/lang/String;)Lantlr/ExceptionSpec;

    .line 816
    .line 817
    .line 818
    move-result-object v2

    .line 819
    if-nez v2, :cond_17

    .line 820
    .line 821
    invoke-virtual {v3}, Lantlr/RuleBlock;->getDefaultErrorHandler()Z

    .line 822
    .line 823
    .line 824
    move-result v8

    .line 825
    if-eqz v8, :cond_16

    .line 826
    .line 827
    goto :goto_8

    .line 828
    :cond_16
    const/4 v9, 0x1

    .line 829
    goto :goto_9

    .line 830
    :cond_17
    :goto_8
    const-string v8, "try {      // for error handling"

    .line 831
    .line 832
    invoke-virtual {v0, v8}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 833
    .line 834
    .line 835
    iget v8, v0, Lantlr/CodeGenerator;->tabs:I

    .line 836
    .line 837
    const/4 v9, 0x1

    .line 838
    add-int/2addr v8, v9

    .line 839
    iput v8, v0, Lantlr/CodeGenerator;->tabs:I

    .line 840
    .line 841
    :goto_9
    iget-object v8, v3, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    .line 842
    .line 843
    invoke-virtual {v8}, Lantlr/collections/impl/Vector;->size()I

    .line 844
    .line 845
    .line 846
    move-result v8

    .line 847
    if-ne v8, v9, :cond_1a

    .line 848
    .line 849
    invoke-virtual {v3, v5}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 850
    .line 851
    .line 852
    move-result-object v5

    .line 853
    iget-object v8, v5, Lantlr/Alternative;->semPred:Ljava/lang/String;

    .line 854
    .line 855
    if-eqz v8, :cond_18

    .line 856
    .line 857
    iget-object v9, v0, Lantlr/CppCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 858
    .line 859
    iget v9, v9, Lantlr/GrammarElement;->line:I

    .line 860
    .line 861
    invoke-virtual {v0, v8, v9}, Lantlr/CppCodeGenerator;->genSemPred(Ljava/lang/String;I)V

    .line 862
    .line 863
    .line 864
    :cond_18
    iget-object v8, v5, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 865
    .line 866
    if-eqz v8, :cond_19

    .line 867
    .line 868
    iget-object v8, v0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 869
    .line 870
    iget-object v9, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 871
    .line 872
    invoke-virtual {v9}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 873
    .line 874
    .line 875
    move-result-object v9

    .line 876
    iget-object v11, v5, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 877
    .line 878
    invoke-virtual {v11}, Lantlr/GrammarElement;->getLine()I

    .line 879
    .line 880
    .line 881
    move-result v11

    .line 882
    iget-object v12, v5, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 883
    .line 884
    invoke-virtual {v12}, Lantlr/GrammarElement;->getColumn()I

    .line 885
    .line 886
    .line 887
    move-result v12

    .line 888
    const-string v13, "Syntactic predicate ignored for single alternative"

    .line 889
    .line 890
    invoke-virtual {v8, v13, v9, v11, v12}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 891
    .line 892
    .line 893
    :cond_19
    invoke-virtual {v0, v5, v3}, Lantlr/CppCodeGenerator;->genAlt(Lantlr/Alternative;Lantlr/AlternativeBlock;)V

    .line 894
    .line 895
    .line 896
    goto :goto_a

    .line 897
    :cond_1a
    iget-object v8, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 898
    .line 899
    iget-object v8, v8, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    .line 900
    .line 901
    invoke-interface {v8, v3}, Lantlr/LLkGrammarAnalyzer;->deterministic(Lantlr/AlternativeBlock;)Z

    .line 902
    .line 903
    .line 904
    invoke-virtual {v0, v3, v5}, Lantlr/CppCodeGenerator;->genCommonBlock(Lantlr/AlternativeBlock;Z)Lantlr/CppBlockFinishingInfo;

    .line 905
    .line 906
    .line 907
    move-result-object v5

    .line 908
    iget-object v8, v0, Lantlr/CppCodeGenerator;->throwNoViable:Ljava/lang/String;

    .line 909
    .line 910
    invoke-direct {v0, v5, v8}, Lantlr/CppCodeGenerator;->genBlockFinish(Lantlr/CppBlockFinishingInfo;Ljava/lang/String;)V

    .line 911
    .line 912
    .line 913
    :goto_a
    const-string v5, "}"

    .line 914
    .line 915
    if-nez v2, :cond_1b

    .line 916
    .line 917
    invoke-virtual {v3}, Lantlr/RuleBlock;->getDefaultErrorHandler()Z

    .line 918
    .line 919
    .line 920
    move-result v8

    .line 921
    if-eqz v8, :cond_1c

    .line 922
    .line 923
    :cond_1b
    iget v8, v0, Lantlr/CodeGenerator;->tabs:I

    .line 924
    .line 925
    const/4 v9, 0x1

    .line 926
    sub-int/2addr v8, v9

    .line 927
    iput v8, v0, Lantlr/CodeGenerator;->tabs:I

    .line 928
    .line 929
    invoke-virtual {v0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 930
    .line 931
    .line 932
    :cond_1c
    if-eqz v2, :cond_1d

    .line 933
    .line 934
    invoke-direct {v0, v2}, Lantlr/CppCodeGenerator;->genErrorHandler(Lantlr/ExceptionSpec;)V

    .line 935
    .line 936
    .line 937
    goto/16 :goto_c

    .line 938
    .line 939
    :cond_1d
    invoke-virtual {v3}, Lantlr/RuleBlock;->getDefaultErrorHandler()Z

    .line 940
    .line 941
    .line 942
    move-result v2

    .line 943
    if-eqz v2, :cond_21

    .line 944
    .line 945
    new-instance v2, Ljava/lang/StringBuffer;

    .line 946
    .line 947
    const-string v8, "catch ("

    .line 948
    .line 949
    invoke-direct {v2, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 950
    .line 951
    .line 952
    iget-object v8, v0, Lantlr/CppCodeGenerator;->exceptionThrown:Ljava/lang/String;

    .line 953
    .line 954
    invoke-virtual {v2, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 955
    .line 956
    .line 957
    const-string v8, "& ex) {"

    .line 958
    .line 959
    invoke-virtual {v2, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 960
    .line 961
    .line 962
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 963
    .line 964
    .line 965
    move-result-object v2

    .line 966
    invoke-virtual {v0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 967
    .line 968
    .line 969
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 970
    .line 971
    const/4 v8, 0x1

    .line 972
    add-int/2addr v2, v8

    .line 973
    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 974
    .line 975
    iget-object v2, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 976
    .line 977
    iget-boolean v2, v2, Lantlr/Grammar;->hasSyntacticPredicate:Z

    .line 978
    .line 979
    if-eqz v2, :cond_1e

    .line 980
    .line 981
    const-string v2, "if( inputState->guessing == 0 ) {"

    .line 982
    .line 983
    invoke-virtual {v0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 984
    .line 985
    .line 986
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 987
    .line 988
    add-int/2addr v2, v8

    .line 989
    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 990
    .line 991
    :cond_1e
    const-string v2, "reportError(ex);"

    .line 992
    .line 993
    invoke-virtual {v0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 994
    .line 995
    .line 996
    iget-object v2, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 997
    .line 998
    instance-of v9, v2, Lantlr/TreeWalkerGrammar;

    .line 999
    .line 1000
    if-nez v9, :cond_1f

    .line 1001
    .line 1002
    iget-object v2, v2, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    .line 1003
    .line 1004
    iget-object v9, v3, Lantlr/RuleBlock;->endNode:Lantlr/RuleEndElement;

    .line 1005
    .line 1006
    invoke-interface {v2, v8, v9}, Lantlr/LLkGrammarAnalyzer;->FOLLOW(ILantlr/RuleEndElement;)Lantlr/Lookahead;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v2

    .line 1010
    iget-object v2, v2, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 1011
    .line 1012
    invoke-virtual {v0, v2}, Lantlr/CodeGenerator;->markBitsetForGen(Lantlr/collections/impl/BitSet;)I

    .line 1013
    .line 1014
    .line 1015
    move-result v2

    .line 1016
    invoke-virtual {v0, v2}, Lantlr/CodeGenerator;->getBitsetName(I)Ljava/lang/String;

    .line 1017
    .line 1018
    .line 1019
    move-result-object v2

    .line 1020
    new-instance v8, Ljava/lang/StringBuffer;

    .line 1021
    .line 1022
    const-string v9, "recover(ex,"

    .line 1023
    .line 1024
    invoke-direct {v8, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 1025
    .line 1026
    .line 1027
    invoke-virtual {v8, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1028
    .line 1029
    .line 1030
    const-string v2, ");"

    .line 1031
    .line 1032
    invoke-virtual {v8, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1033
    .line 1034
    .line 1035
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 1036
    .line 1037
    .line 1038
    move-result-object v2

    .line 1039
    invoke-virtual {v0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1040
    .line 1041
    .line 1042
    const/4 v8, 0x1

    .line 1043
    goto :goto_b

    .line 1044
    :cond_1f
    new-instance v2, Ljava/lang/StringBuffer;

    .line 1045
    .line 1046
    const-string v8, "if ( _t != "

    .line 1047
    .line 1048
    invoke-direct {v2, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 1049
    .line 1050
    .line 1051
    iget-object v8, v0, Lantlr/CppCodeGenerator;->labeledElementASTInit:Ljava/lang/String;

    .line 1052
    .line 1053
    invoke-virtual {v2, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1054
    .line 1055
    .line 1056
    const-string v8, " )"

    .line 1057
    .line 1058
    invoke-virtual {v2, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1059
    .line 1060
    .line 1061
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 1062
    .line 1063
    .line 1064
    move-result-object v2

    .line 1065
    invoke-virtual {v0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1066
    .line 1067
    .line 1068
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1069
    .line 1070
    const/4 v8, 0x1

    .line 1071
    add-int/2addr v2, v8

    .line 1072
    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1073
    .line 1074
    const-string v2, "_t = _t->getNextSibling();"

    .line 1075
    .line 1076
    invoke-virtual {v0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1077
    .line 1078
    .line 1079
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1080
    .line 1081
    sub-int/2addr v2, v8

    .line 1082
    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1083
    .line 1084
    :goto_b
    iget-object v2, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 1085
    .line 1086
    iget-boolean v2, v2, Lantlr/Grammar;->hasSyntacticPredicate:Z

    .line 1087
    .line 1088
    if-eqz v2, :cond_20

    .line 1089
    .line 1090
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1091
    .line 1092
    sub-int/2addr v2, v8

    .line 1093
    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1094
    .line 1095
    const-string v2, "} else {"

    .line 1096
    .line 1097
    invoke-virtual {v0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1098
    .line 1099
    .line 1100
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1101
    .line 1102
    add-int/2addr v2, v8

    .line 1103
    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1104
    .line 1105
    const-string v2, "throw;"

    .line 1106
    .line 1107
    invoke-virtual {v0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1108
    .line 1109
    .line 1110
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1111
    .line 1112
    sub-int/2addr v2, v8

    .line 1113
    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1114
    .line 1115
    invoke-virtual {v0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1116
    .line 1117
    .line 1118
    :cond_20
    iget v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1119
    .line 1120
    sub-int/2addr v2, v8

    .line 1121
    iput v2, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1122
    .line 1123
    invoke-virtual {v0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1124
    .line 1125
    .line 1126
    :cond_21
    :goto_c
    iget-object v2, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 1127
    .line 1128
    iget-boolean v2, v2, Lantlr/Grammar;->buildAST:Z

    .line 1129
    .line 1130
    if-eqz v2, :cond_22

    .line 1131
    .line 1132
    new-instance v2, Ljava/lang/StringBuffer;

    .line 1133
    .line 1134
    invoke-direct {v2, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 1135
    .line 1136
    .line 1137
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 1138
    .line 1139
    .line 1140
    move-result-object v6

    .line 1141
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1142
    .line 1143
    .line 1144
    const-string v6, "_AST;"

    .line 1145
    .line 1146
    invoke-virtual {v2, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1147
    .line 1148
    .line 1149
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 1150
    .line 1151
    .line 1152
    move-result-object v2

    .line 1153
    invoke-virtual {v0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1154
    .line 1155
    .line 1156
    :cond_22
    iget-object v2, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 1157
    .line 1158
    instance-of v2, v2, Lantlr/TreeWalkerGrammar;

    .line 1159
    .line 1160
    if-eqz v2, :cond_23

    .line 1161
    .line 1162
    const-string v2, "_retTree = _t;"

    .line 1163
    .line 1164
    invoke-virtual {v0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1165
    .line 1166
    .line 1167
    :cond_23
    invoke-virtual {v3}, Lantlr/RuleBlock;->getTestLiterals()Z

    .line 1168
    .line 1169
    .line 1170
    move-result v2

    .line 1171
    if-eqz v2, :cond_25

    .line 1172
    .line 1173
    iget-object v1, v1, Lantlr/RuleSymbol;->access:Ljava/lang/String;

    .line 1174
    .line 1175
    const-string v2, "protected"

    .line 1176
    .line 1177
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1178
    .line 1179
    .line 1180
    move-result v1

    .line 1181
    if-eqz v1, :cond_24

    .line 1182
    .line 1183
    invoke-direct/range {p0 .. p0}, Lantlr/CppCodeGenerator;->genLiteralsTestForPartialToken()V

    .line 1184
    .line 1185
    .line 1186
    goto :goto_d

    .line 1187
    :cond_24
    invoke-direct/range {p0 .. p0}, Lantlr/CppCodeGenerator;->genLiteralsTest()V

    .line 1188
    .line 1189
    .line 1190
    :cond_25
    :goto_d
    iget-object v1, v0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 1191
    .line 1192
    instance-of v1, v1, Lantlr/LexerGrammar;

    .line 1193
    .line 1194
    if-eqz v1, :cond_26

    .line 1195
    .line 1196
    new-instance v1, Ljava/lang/StringBuffer;

    .line 1197
    .line 1198
    const-string v2, "if ( _createToken && _token=="

    .line 1199
    .line 1200
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 1201
    .line 1202
    .line 1203
    sget-object v2, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 1204
    .line 1205
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1206
    .line 1207
    .line 1208
    const-string v2, "nullToken && _ttype!="

    .line 1209
    .line 1210
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1211
    .line 1212
    .line 1213
    sget-object v2, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 1214
    .line 1215
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1216
    .line 1217
    .line 1218
    const-string v2, "Token::SKIP ) {"

    .line 1219
    .line 1220
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1221
    .line 1222
    .line 1223
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 1224
    .line 1225
    .line 1226
    move-result-object v1

    .line 1227
    invoke-virtual {v0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1228
    .line 1229
    .line 1230
    const-string v1, "   _token = makeToken(_ttype);"

    .line 1231
    .line 1232
    invoke-virtual {v0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1233
    .line 1234
    .line 1235
    const-string v1, "   _token->setText(text.substr(_begin, text.length()-_begin));"

    .line 1236
    .line 1237
    invoke-virtual {v0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1238
    .line 1239
    .line 1240
    invoke-virtual {v0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1241
    .line 1242
    .line 1243
    const-string v1, "_returnToken = _token;"

    .line 1244
    .line 1245
    invoke-virtual {v0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1246
    .line 1247
    .line 1248
    const-string v1, "_saveIndex=0;"

    .line 1249
    .line 1250
    invoke-virtual {v0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1251
    .line 1252
    .line 1253
    :cond_26
    iget-object v1, v3, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    .line 1254
    .line 1255
    if-eqz v1, :cond_27

    .line 1256
    .line 1257
    new-instance v1, Ljava/lang/StringBuffer;

    .line 1258
    .line 1259
    const-string v2, "return "

    .line 1260
    .line 1261
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 1262
    .line 1263
    .line 1264
    iget-object v2, v3, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    .line 1265
    .line 1266
    invoke-virtual {v3}, Lantlr/GrammarElement;->getLine()I

    .line 1267
    .line 1268
    .line 1269
    move-result v6

    .line 1270
    invoke-virtual {v3}, Lantlr/GrammarElement;->getColumn()I

    .line 1271
    .line 1272
    .line 1273
    move-result v3

    .line 1274
    invoke-virtual {v0, v2, v6, v3}, Lantlr/CodeGenerator;->extractIdOfAction(Ljava/lang/String;II)Ljava/lang/String;

    .line 1275
    .line 1276
    .line 1277
    move-result-object v2

    .line 1278
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1279
    .line 1280
    .line 1281
    invoke-virtual {v1, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 1282
    .line 1283
    .line 1284
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 1285
    .line 1286
    .line 1287
    move-result-object v1

    .line 1288
    invoke-virtual {v0, v1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1289
    .line 1290
    .line 1291
    :cond_27
    iget v1, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1292
    .line 1293
    const/4 v2, 0x1

    .line 1294
    sub-int/2addr v1, v2

    .line 1295
    iput v1, v0, Lantlr/CodeGenerator;->tabs:I

    .line 1296
    .line 1297
    invoke-virtual {v0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1298
    .line 1299
    .line 1300
    invoke-virtual {v0, v10}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 1301
    .line 1302
    .line 1303
    iput-boolean v4, v0, Lantlr/CppCodeGenerator;->genAST:Z

    .line 1304
    .line 1305
    return-void
.end method

.method public genRuleHeader(Lantlr/RuleSymbol;Z)V
    .locals 7

    .line 1
    const/4 p2, 0x1

    .line 2
    iput p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 3
    .line 4
    iget-boolean v0, p0, Lantlr/CodeGenerator;->DEBUG_CODE_GENERATOR:Z

    .line 5
    .line 6
    const-string v1, ")"

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->DEBUG_CPP_CODE_GENERATOR:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    :cond_0
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 15
    .line 16
    new-instance v2, Ljava/lang/StringBuffer;

    .line 17
    .line 18
    const-string v3, "genRuleHeader("

    .line 19
    .line 20
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    invoke-virtual {p1}, Lantlr/RuleSymbol;->isDefined()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_2

    .line 45
    .line 46
    iget-object p2, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 47
    .line 48
    new-instance v0, Ljava/lang/StringBuffer;

    .line 49
    .line 50
    const-string v1, "undefined rule: "

    .line 51
    .line 52
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {p2, p1}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_2
    invoke-virtual {p1}, Lantlr/RuleSymbol;->getBlock()Lantlr/RuleBlock;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iput-object v0, p0, Lantlr/CppCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 75
    .line 76
    invoke-virtual {p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    iput-object v2, p0, Lantlr/CppCodeGenerator;->currentASTResult:Ljava/lang/String;

    .line 81
    .line 82
    iget-boolean v2, p0, Lantlr/CppCodeGenerator;->genAST:Z

    .line 83
    .line 84
    if-eqz v2, :cond_3

    .line 85
    .line 86
    invoke-virtual {v0}, Lantlr/AlternativeBlock;->getAutoGen()Z

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    if-eqz v3, :cond_3

    .line 91
    .line 92
    const/4 v3, 0x1

    .line 93
    goto :goto_0

    .line 94
    :cond_3
    const/4 v3, 0x0

    .line 95
    :goto_0
    iput-boolean v3, p0, Lantlr/CppCodeGenerator;->genAST:Z

    .line 96
    .line 97
    invoke-virtual {v0}, Lantlr/AlternativeBlock;->getAutoGen()Z

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    iput-boolean v3, p0, Lantlr/CppCodeGenerator;->saveText:Z

    .line 102
    .line 103
    new-instance v3, Ljava/lang/StringBuffer;

    .line 104
    .line 105
    iget-object v4, p1, Lantlr/RuleSymbol;->access:Ljava/lang/String;

    .line 106
    .line 107
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    const-string v4, ": "

    .line 115
    .line 116
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    invoke-virtual {p0, v3}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    iget-object v3, v0, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    .line 127
    .line 128
    if-eqz v3, :cond_4

    .line 129
    .line 130
    new-instance v4, Ljava/lang/StringBuffer;

    .line 131
    .line 132
    invoke-virtual {v0}, Lantlr/GrammarElement;->getLine()I

    .line 133
    .line 134
    .line 135
    move-result v5

    .line 136
    invoke-virtual {v0}, Lantlr/GrammarElement;->getColumn()I

    .line 137
    .line 138
    .line 139
    move-result v6

    .line 140
    invoke-virtual {p0, v3, v5, v6}, Lantlr/CodeGenerator;->extractTypeOfAction(Ljava/lang/String;II)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    invoke-direct {v4, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    const-string v3, " "

    .line 152
    .line 153
    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    goto :goto_1

    .line 164
    :cond_4
    const-string v3, "void "

    .line 165
    .line 166
    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    :goto_1
    new-instance v3, Ljava/lang/StringBuffer;

    .line 170
    .line 171
    invoke-virtual {p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-direct {v3, p1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    const-string p1, "("

    .line 183
    .line 184
    invoke-virtual {v3, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    iget-object p1, p0, Lantlr/CppCodeGenerator;->commonExtraParams:Ljava/lang/String;

    .line 195
    .line 196
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    iget-object p1, p0, Lantlr/CppCodeGenerator;->commonExtraParams:Ljava/lang/String;

    .line 200
    .line 201
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 202
    .line 203
    .line 204
    move-result p1

    .line 205
    if-eqz p1, :cond_5

    .line 206
    .line 207
    iget-object p1, v0, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    .line 208
    .line 209
    if-eqz p1, :cond_5

    .line 210
    .line 211
    const-string p1, ","

    .line 212
    .line 213
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    :cond_5
    iget-object p1, v0, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    .line 217
    .line 218
    if-eqz p1, :cond_6

    .line 219
    .line 220
    const-string p1, ""

    .line 221
    .line 222
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->_println(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 226
    .line 227
    add-int/2addr p1, p2

    .line 228
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 229
    .line 230
    iget-object p1, v0, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    .line 231
    .line 232
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 236
    .line 237
    sub-int/2addr p1, p2

    .line 238
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 239
    .line 240
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    goto :goto_2

    .line 244
    :cond_6
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->_print(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    :goto_2
    const-string p1, ";"

    .line 248
    .line 249
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->_println(Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 253
    .line 254
    sub-int/2addr p1, p2

    .line 255
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 256
    .line 257
    iput-boolean v2, p0, Lantlr/CppCodeGenerator;->genAST:Z

    .line 258
    .line 259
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
    iget-object v1, p0, Lantlr/CppCodeGenerator;->currentRule:Lantlr/RuleBlock;

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2, v1, v0}, Lantlr/CppCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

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
    invoke-virtual {p0, p2}, Lantlr/CppCodeGenerator;->addSemPred(Ljava/lang/String;)I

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
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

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
    const-string v0, "throw "

    .line 94
    .line 95
    invoke-direct {p1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    sget-object v0, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 101
    .line 102
    .line 103
    const-string v0, "SemanticException(\""

    .line 104
    .line 105
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 106
    .line 107
    .line 108
    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 109
    .line 110
    .line 111
    const-string p2, "\");"

    .line 112
    .line 113
    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 124
    .line 125
    add-int/lit8 p1, p1, -0x1

    .line 126
    .line 127
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 128
    .line 129
    return-void
.end method

.method public genSemPredMap(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/CppCodeGenerator;->semPreds:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuffer;

    .line 8
    .line 9
    const-string v2, "const char* "

    .line 10
    .line 11
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 15
    .line 16
    .line 17
    const-string p1, "_semPredNames[] = {"

    .line 18
    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 30
    .line 31
    add-int/lit8 p1, p1, 0x1

    .line 32
    .line 33
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 34
    .line 35
    :goto_0
    invoke-interface {v0}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_0

    .line 40
    .line 41
    const-string p1, "0"

    .line 42
    .line 43
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 47
    .line 48
    add-int/lit8 p1, p1, -0x1

    .line 49
    .line 50
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 51
    .line 52
    const-string p1, "};"

    .line 53
    .line 54
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_0
    new-instance p1, Ljava/lang/StringBuffer;

    .line 59
    .line 60
    const-string v1, "\""

    .line 61
    .line 62
    invoke-direct {p1, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 70
    .line 71
    .line 72
    const-string v1, "\","

    .line 73
    .line 74
    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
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
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->DEBUG_CPP_CODE_GENERATOR:Z

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    :cond_0
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 12
    .line 13
    new-instance v2, Ljava/lang/StringBuffer;

    .line 14
    .line 15
    const-string v3, "gen=>("

    .line 16
    .line 17
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 34
    .line 35
    const-string v2, "bool synPredMatched"

    .line 36
    .line 37
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget v2, p1, Lantlr/AlternativeBlock;->ID:I

    .line 41
    .line 42
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 43
    .line 44
    .line 45
    const-string v2, " = false;"

    .line 46
    .line 47
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    new-instance v0, Ljava/lang/StringBuffer;

    .line 58
    .line 59
    const-string v3, "if ("

    .line 60
    .line 61
    invoke-direct {v0, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 65
    .line 66
    .line 67
    const-string p2, ") {"

    .line 68
    .line 69
    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    invoke-virtual {p0, p2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 80
    .line 81
    add-int/lit8 p2, p2, 0x1

    .line 82
    .line 83
    iput p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 84
    .line 85
    iget-object p2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 86
    .line 87
    instance-of p2, p2, Lantlr/TreeWalkerGrammar;

    .line 88
    .line 89
    if-eqz p2, :cond_2

    .line 90
    .line 91
    new-instance p2, Ljava/lang/StringBuffer;

    .line 92
    .line 93
    iget-object v0, p0, Lantlr/CppCodeGenerator;->labeledElementType:Ljava/lang/String;

    .line 94
    .line 95
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-direct {p2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    const-string v0, " __t"

    .line 103
    .line 104
    invoke-virtual {p2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 105
    .line 106
    .line 107
    iget v0, p1, Lantlr/AlternativeBlock;->ID:I

    .line 108
    .line 109
    invoke-virtual {p2, v0}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 110
    .line 111
    .line 112
    const-string v0, " = _t;"

    .line 113
    .line 114
    invoke-virtual {p2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 115
    .line 116
    .line 117
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-virtual {p0, p2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_2
    new-instance p2, Ljava/lang/StringBuffer;

    .line 126
    .line 127
    const-string v0, "int _m"

    .line 128
    .line 129
    invoke-direct {p2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    iget v0, p1, Lantlr/AlternativeBlock;->ID:I

    .line 133
    .line 134
    invoke-virtual {p2, v0}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 135
    .line 136
    .line 137
    const-string v0, " = mark();"

    .line 138
    .line 139
    invoke-virtual {p2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 140
    .line 141
    .line 142
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p2

    .line 146
    invoke-virtual {p0, p2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    :goto_0
    new-instance p2, Ljava/lang/StringBuffer;

    .line 150
    .line 151
    const-string v0, "synPredMatched"

    .line 152
    .line 153
    invoke-direct {p2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    iget v3, p1, Lantlr/AlternativeBlock;->ID:I

    .line 157
    .line 158
    invoke-virtual {p2, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 159
    .line 160
    .line 161
    const-string v3, " = true;"

    .line 162
    .line 163
    invoke-virtual {p2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 164
    .line 165
    .line 166
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object p2

    .line 170
    invoke-virtual {p0, p2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    const-string p2, "inputState->guessing++;"

    .line 174
    .line 175
    invoke-virtual {p0, p2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    iget-object p2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 179
    .line 180
    iget-boolean v3, p2, Lantlr/Grammar;->debuggingOutput:Z

    .line 181
    .line 182
    if-eqz v3, :cond_4

    .line 183
    .line 184
    instance-of v3, p2, Lantlr/ParserGrammar;

    .line 185
    .line 186
    if-nez v3, :cond_3

    .line 187
    .line 188
    instance-of p2, p2, Lantlr/LexerGrammar;

    .line 189
    .line 190
    if-eqz p2, :cond_4

    .line 191
    .line 192
    :cond_3
    const-string p2, "fireSyntacticPredicateStarted();"

    .line 193
    .line 194
    invoke-virtual {p0, p2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    :cond_4
    iget p2, p0, Lantlr/CppCodeGenerator;->syntacticPredLevel:I

    .line 198
    .line 199
    add-int/lit8 p2, p2, 0x1

    .line 200
    .line 201
    iput p2, p0, Lantlr/CppCodeGenerator;->syntacticPredLevel:I

    .line 202
    .line 203
    const-string p2, "try {"

    .line 204
    .line 205
    invoke-virtual {p0, p2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    iget p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 209
    .line 210
    add-int/lit8 p2, p2, 0x1

    .line 211
    .line 212
    iput p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 213
    .line 214
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->gen(Lantlr/AlternativeBlock;)V

    .line 215
    .line 216
    .line 217
    iget p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 218
    .line 219
    add-int/lit8 p2, p2, -0x1

    .line 220
    .line 221
    iput p2, p0, Lantlr/CodeGenerator;->tabs:I

    .line 222
    .line 223
    const-string p2, "}"

    .line 224
    .line 225
    invoke-virtual {p0, p2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    new-instance v3, Ljava/lang/StringBuffer;

    .line 229
    .line 230
    const-string v4, "catch ("

    .line 231
    .line 232
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    iget-object v4, p0, Lantlr/CppCodeGenerator;->exceptionThrown:Ljava/lang/String;

    .line 236
    .line 237
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 238
    .line 239
    .line 240
    const-string v4, "& pe) {"

    .line 241
    .line 242
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 243
    .line 244
    .line 245
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 253
    .line 254
    add-int/lit8 v3, v3, 0x1

    .line 255
    .line 256
    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 257
    .line 258
    new-instance v3, Ljava/lang/StringBuffer;

    .line 259
    .line 260
    invoke-direct {v3, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    iget v0, p1, Lantlr/AlternativeBlock;->ID:I

    .line 264
    .line 265
    invoke-virtual {v3, v0}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 266
    .line 267
    .line 268
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 269
    .line 270
    .line 271
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 279
    .line 280
    add-int/lit8 v0, v0, -0x1

    .line 281
    .line 282
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 283
    .line 284
    invoke-virtual {p0, p2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 288
    .line 289
    instance-of v0, v0, Lantlr/TreeWalkerGrammar;

    .line 290
    .line 291
    if-eqz v0, :cond_5

    .line 292
    .line 293
    new-instance v0, Ljava/lang/StringBuffer;

    .line 294
    .line 295
    const-string v2, "_t = __t"

    .line 296
    .line 297
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    iget v2, p1, Lantlr/AlternativeBlock;->ID:I

    .line 301
    .line 302
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 303
    .line 304
    .line 305
    const-string v2, ";"

    .line 306
    .line 307
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 308
    .line 309
    .line 310
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    goto :goto_1

    .line 318
    :cond_5
    new-instance v0, Ljava/lang/StringBuffer;

    .line 319
    .line 320
    const-string v2, "rewind(_m"

    .line 321
    .line 322
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    iget v2, p1, Lantlr/AlternativeBlock;->ID:I

    .line 326
    .line 327
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 328
    .line 329
    .line 330
    const-string v2, ");"

    .line 331
    .line 332
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 333
    .line 334
    .line 335
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    :goto_1
    const-string v0, "inputState->guessing--;"

    .line 343
    .line 344
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    iget-object v0, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 348
    .line 349
    iget-boolean v2, v0, Lantlr/Grammar;->debuggingOutput:Z

    .line 350
    .line 351
    if-eqz v2, :cond_7

    .line 352
    .line 353
    instance-of v2, v0, Lantlr/ParserGrammar;

    .line 354
    .line 355
    if-nez v2, :cond_6

    .line 356
    .line 357
    instance-of v0, v0, Lantlr/LexerGrammar;

    .line 358
    .line 359
    if-eqz v0, :cond_7

    .line 360
    .line 361
    :cond_6
    new-instance v0, Ljava/lang/StringBuffer;

    .line 362
    .line 363
    const-string v2, "if (synPredMatched"

    .line 364
    .line 365
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 366
    .line 367
    .line 368
    iget v2, p1, Lantlr/AlternativeBlock;->ID:I

    .line 369
    .line 370
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 371
    .line 372
    .line 373
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 374
    .line 375
    .line 376
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 381
    .line 382
    .line 383
    const-string v0, "  fireSyntacticPredicateSucceeded();"

    .line 384
    .line 385
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 386
    .line 387
    .line 388
    const-string v0, "else"

    .line 389
    .line 390
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    const-string v0, "  fireSyntacticPredicateFailed();"

    .line 394
    .line 395
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    :cond_7
    iget v0, p0, Lantlr/CppCodeGenerator;->syntacticPredLevel:I

    .line 399
    .line 400
    add-int/lit8 v0, v0, -0x1

    .line 401
    .line 402
    iput v0, p0, Lantlr/CppCodeGenerator;->syntacticPredLevel:I

    .line 403
    .line 404
    iget v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 405
    .line 406
    add-int/lit8 v0, v0, -0x1

    .line 407
    .line 408
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 409
    .line 410
    invoke-virtual {p0, p2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 411
    .line 412
    .line 413
    new-instance p2, Ljava/lang/StringBuffer;

    .line 414
    .line 415
    const-string v0, "if ( synPredMatched"

    .line 416
    .line 417
    invoke-direct {p2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    iget p1, p1, Lantlr/AlternativeBlock;->ID:I

    .line 421
    .line 422
    invoke-virtual {p2, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 423
    .line 424
    .line 425
    const-string p1, " ) {"

    .line 426
    .line 427
    invoke-virtual {p2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 428
    .line 429
    .line 430
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object p1

    .line 434
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 435
    .line 436
    .line 437
    return-void
.end method

.method public genTokenStrings(Ljava/lang/String;)V
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    const-string v1, "const char* "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 9
    .line 10
    .line 11
    const-string p1, "tokenNames[] = {"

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
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 24
    .line 25
    add-int/lit8 p1, p1, 0x1

    .line 26
    .line 27
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 28
    .line 29
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 30
    .line 31
    iget-object p1, p1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 32
    .line 33
    invoke-interface {p1}, Lantlr/TokenManager;->getVocabulary()Lantlr/collections/impl/Vector;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const/4 v0, 0x0

    .line 38
    :goto_0
    invoke-virtual {p1}, Lantlr/collections/impl/Vector;->size()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-lt v0, v1, :cond_0

    .line 43
    .line 44
    const-string p1, "0"

    .line 45
    .line 46
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 50
    .line 51
    add-int/lit8 p1, p1, -0x1

    .line 52
    .line 53
    iput p1, p0, Lantlr/CodeGenerator;->tabs:I

    .line 54
    .line 55
    const-string p1, "};"

    .line 56
    .line 57
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_0
    invoke-virtual {p1, v0}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    check-cast v1, Ljava/lang/String;

    .line 66
    .line 67
    const-string v2, "<"

    .line 68
    .line 69
    if-nez v1, :cond_1

    .line 70
    .line 71
    new-instance v1, Ljava/lang/StringBuffer;

    .line 72
    .line 73
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 81
    .line 82
    .line 83
    const-string v3, ">"

    .line 84
    .line 85
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    :cond_1
    const-string v3, "\""

    .line 93
    .line 94
    invoke-virtual {v1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    if-nez v4, :cond_2

    .line 99
    .line 100
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    if-nez v2, :cond_2

    .line 105
    .line 106
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    .line 107
    .line 108
    iget-object v2, v2, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 109
    .line 110
    invoke-interface {v2, v1}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    if-eqz v2, :cond_2

    .line 115
    .line 116
    invoke-virtual {v2}, Lantlr/TokenSymbol;->getParaphrase()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    if-eqz v4, :cond_2

    .line 121
    .line 122
    invoke-virtual {v2}, Lantlr/TokenSymbol;->getParaphrase()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-static {v1, v3, v3}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    :cond_2
    iget-object v2, p0, Lantlr/CodeGenerator;->charFormatter:Lantlr/CharFormatter;

    .line 131
    .line 132
    invoke-interface {v2, v1}, Lantlr/CharFormatter;->literalString(Ljava/lang/String;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-virtual {p0, v1}, Lantlr/CodeGenerator;->print(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    const-string v1, ","

    .line 140
    .line 141
    invoke-virtual {p0, v1}, Lantlr/CppCodeGenerator;->_println(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    add-int/lit8 v0, v0, 0x1

    .line 145
    .line 146
    goto :goto_0
.end method

.method public genTokenTypes(Lantlr/TokenManager;)V
    .locals 10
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
    const-string v1, ".hpp"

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
    iput-object v0, p0, Lantlr/CppCodeGenerator;->outputFile:Ljava/lang/String;

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    iput v1, p0, Lantlr/CppCodeGenerator;->outputLine:I

    .line 32
    .line 33
    iget-object v2, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 34
    .line 35
    invoke-virtual {v2, v0}, Lantlr/Tool;->openOutputFile(Ljava/lang/String;)Ljava/io/PrintWriter;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    iput v0, p0, Lantlr/CodeGenerator;->tabs:I

    .line 43
    .line 44
    new-instance v0, Ljava/lang/StringBuffer;

    .line 45
    .line 46
    const-string v2, "#ifndef INC_"

    .line 47
    .line 48
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {p1}, Lantlr/TokenManager;->getName()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 56
    .line 57
    .line 58
    sget-object v2, Lantlr/CodeGenerator;->TokenTypesFileSuffix:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 61
    .line 62
    .line 63
    const-string v2, "_hpp_"

    .line 64
    .line 65
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    new-instance v0, Ljava/lang/StringBuffer;

    .line 76
    .line 77
    const-string v3, "#define INC_"

    .line 78
    .line 79
    invoke-direct {v0, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-interface {p1}, Lantlr/TokenManager;->getName()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 87
    .line 88
    .line 89
    sget-object v3, Lantlr/CodeGenerator;->TokenTypesFileSuffix:Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    const-string v0, ""

    .line 105
    .line 106
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    sget-object v2, Lantlr/CppCodeGenerator;->nameSpace:Lantlr/NameSpace;

    .line 110
    .line 111
    if-eqz v2, :cond_0

    .line 112
    .line 113
    iget-object v3, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 114
    .line 115
    invoke-virtual {v2, v3}, Lantlr/NameSpace;->emitDeclarations(Ljava/io/PrintWriter;)V

    .line 116
    .line 117
    .line 118
    :cond_0
    iget-object v2, p0, Lantlr/CppCodeGenerator;->outputFile:Ljava/lang/String;

    .line 119
    .line 120
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->genHeader(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    const-string v2, "#ifndef CUSTOM_API"

    .line 127
    .line 128
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    const-string v2, "# define CUSTOM_API"

    .line 132
    .line 133
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    const-string v2, "#endif"

    .line 137
    .line 138
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    const-string v0, "#ifdef __cplusplus"

    .line 145
    .line 146
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    new-instance v3, Ljava/lang/StringBuffer;

    .line 150
    .line 151
    const-string v4, "struct CUSTOM_API "

    .line 152
    .line 153
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    invoke-interface {p1}, Lantlr/TokenManager;->getName()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 161
    .line 162
    .line 163
    sget-object v4, Lantlr/CodeGenerator;->TokenTypesFileSuffix:Ljava/lang/String;

    .line 164
    .line 165
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 166
    .line 167
    .line 168
    const-string v4, " {"

    .line 169
    .line 170
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v3

    .line 177
    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 184
    .line 185
    add-int/2addr v3, v1

    .line 186
    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 187
    .line 188
    const-string v3, "enum {"

    .line 189
    .line 190
    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 194
    .line 195
    add-int/2addr v3, v1

    .line 196
    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 197
    .line 198
    invoke-interface {p1}, Lantlr/TokenManager;->getVocabulary()Lantlr/collections/impl/Vector;

    .line 199
    .line 200
    .line 201
    move-result-object v3

    .line 202
    const-string v4, "EOF_ = 1,"

    .line 203
    .line 204
    invoke-virtual {p0, v4}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    const/4 v4, 0x4

    .line 208
    :goto_0
    invoke-virtual {v3}, Lantlr/collections/impl/Vector;->size()I

    .line 209
    .line 210
    .line 211
    move-result v5

    .line 212
    if-lt v4, v5, :cond_2

    .line 213
    .line 214
    const-string v3, "NULL_TREE_LOOKAHEAD = 3"

    .line 215
    .line 216
    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    iget v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 220
    .line 221
    sub-int/2addr v3, v1

    .line 222
    iput v3, p0, Lantlr/CodeGenerator;->tabs:I

    .line 223
    .line 224
    const-string v3, "};"

    .line 225
    .line 226
    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    iget v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 230
    .line 231
    sub-int/2addr v4, v1

    .line 232
    iput v4, p0, Lantlr/CodeGenerator;->tabs:I

    .line 233
    .line 234
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {p0, v3}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {p0, v2}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    sget-object v0, Lantlr/CppCodeGenerator;->nameSpace:Lantlr/NameSpace;

    .line 244
    .line 245
    if-eqz v0, :cond_1

    .line 246
    .line 247
    iget-object v1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 248
    .line 249
    invoke-virtual {v0, v1}, Lantlr/NameSpace;->emitClosures(Ljava/io/PrintWriter;)V

    .line 250
    .line 251
    .line 252
    :cond_1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 253
    .line 254
    const-string v1, "#endif /*INC_"

    .line 255
    .line 256
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    invoke-interface {p1}, Lantlr/TokenManager;->getName()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object p1

    .line 263
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 264
    .line 265
    .line 266
    sget-object p1, Lantlr/CodeGenerator;->TokenTypesFileSuffix:Ljava/lang/String;

    .line 267
    .line 268
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 269
    .line 270
    .line 271
    const-string p1, "_hpp_*/"

    .line 272
    .line 273
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 274
    .line 275
    .line 276
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    iget-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 284
    .line 285
    invoke-virtual {p1}, Ljava/io/PrintWriter;->close()V

    .line 286
    .line 287
    .line 288
    const/4 p1, 0x0

    .line 289
    iput-object p1, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 290
    .line 291
    invoke-virtual {p0}, Lantlr/CppCodeGenerator;->exitIfError()V

    .line 292
    .line 293
    .line 294
    return-void

    .line 295
    :cond_2
    invoke-virtual {v3, v4}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v5

    .line 299
    check-cast v5, Ljava/lang/String;

    .line 300
    .line 301
    if-eqz v5, :cond_7

    .line 302
    .line 303
    const-string v6, "\""

    .line 304
    .line 305
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 306
    .line 307
    .line 308
    move-result v6

    .line 309
    const-string v7, ","

    .line 310
    .line 311
    const-string v8, " = "

    .line 312
    .line 313
    if-eqz v6, :cond_6

    .line 314
    .line 315
    invoke-interface {p1, v5}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 316
    .line 317
    .line 318
    move-result-object v6

    .line 319
    check-cast v6, Lantlr/StringLiteralSymbol;

    .line 320
    .line 321
    if-nez v6, :cond_3

    .line 322
    .line 323
    iget-object v6, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    .line 324
    .line 325
    new-instance v7, Ljava/lang/StringBuffer;

    .line 326
    .line 327
    const-string v8, "String literal "

    .line 328
    .line 329
    invoke-direct {v7, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v7, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 333
    .line 334
    .line 335
    const-string v5, " not in symbol table"

    .line 336
    .line 337
    invoke-virtual {v7, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 338
    .line 339
    .line 340
    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v5

    .line 344
    invoke-virtual {v6, v5}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    goto :goto_1

    .line 348
    :cond_3
    iget-object v9, v6, Lantlr/StringLiteralSymbol;->label:Ljava/lang/String;

    .line 349
    .line 350
    if-eqz v9, :cond_4

    .line 351
    .line 352
    new-instance v5, Ljava/lang/StringBuffer;

    .line 353
    .line 354
    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v6

    .line 358
    invoke-direct {v5, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    invoke-virtual {v5, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 362
    .line 363
    .line 364
    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 365
    .line 366
    .line 367
    invoke-virtual {v5, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 368
    .line 369
    .line 370
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v5

    .line 374
    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 375
    .line 376
    .line 377
    goto :goto_1

    .line 378
    :cond_4
    invoke-direct {p0, v5}, Lantlr/CppCodeGenerator;->mangleLiteral(Ljava/lang/String;)Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v9

    .line 382
    if-eqz v9, :cond_5

    .line 383
    .line 384
    new-instance v5, Ljava/lang/StringBuffer;

    .line 385
    .line 386
    invoke-direct {v5, v9}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 387
    .line 388
    .line 389
    invoke-virtual {v5, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 390
    .line 391
    .line 392
    invoke-virtual {v5, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 393
    .line 394
    .line 395
    invoke-virtual {v5, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 396
    .line 397
    .line 398
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object v5

    .line 402
    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 403
    .line 404
    .line 405
    iput-object v9, v6, Lantlr/StringLiteralSymbol;->label:Ljava/lang/String;

    .line 406
    .line 407
    goto :goto_1

    .line 408
    :cond_5
    new-instance v6, Ljava/lang/StringBuffer;

    .line 409
    .line 410
    const-string v7, "// "

    .line 411
    .line 412
    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 413
    .line 414
    .line 415
    invoke-virtual {v6, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 416
    .line 417
    .line 418
    invoke-virtual {v6, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 419
    .line 420
    .line 421
    invoke-virtual {v6, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 422
    .line 423
    .line 424
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v5

    .line 428
    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 429
    .line 430
    .line 431
    goto :goto_1

    .line 432
    :cond_6
    const-string v6, "<"

    .line 433
    .line 434
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 435
    .line 436
    .line 437
    move-result v6

    .line 438
    if-nez v6, :cond_7

    .line 439
    .line 440
    new-instance v6, Ljava/lang/StringBuffer;

    .line 441
    .line 442
    invoke-direct {v6, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 443
    .line 444
    .line 445
    invoke-virtual {v6, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 446
    .line 447
    .line 448
    invoke-virtual {v6, v4}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 449
    .line 450
    .line 451
    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 452
    .line 453
    .line 454
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 455
    .line 456
    .line 457
    move-result-object v5

    .line 458
    invoke-virtual {p0, v5}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 459
    .line 460
    .line 461
    :cond_7
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 462
    .line 463
    goto/16 :goto_0
.end method

.method public getASTCreateString(Lantlr/GrammarAtom;Ljava/lang/String;)Ljava/lang/String;
    .locals 8

    .line 12
    const-string v0, ")"

    const-string v1, "astFactory->create("

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_2

    .line 13
    iget-object v2, p0, Lantlr/CppCodeGenerator;->astTypes:Lantlr/collections/impl/Vector;

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getType()I

    move-result v3

    invoke-virtual {v2, v3}, Lantlr/collections/impl/Vector;->ensureCapacity(I)V

    .line 14
    iget-object v2, p0, Lantlr/CppCodeGenerator;->astTypes:Lantlr/collections/impl/Vector;

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getType()I

    move-result v3

    invoke-virtual {v2, v3}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-nez v2, :cond_0

    .line 15
    iget-object v2, p0, Lantlr/CppCodeGenerator;->astTypes:Lantlr/collections/impl/Vector;

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getType()I

    move-result p1

    invoke-virtual {v2, v3, p1}, Lantlr/collections/impl/Vector;->setElementAt(Ljava/lang/Object;I)V

    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    .line 17
    iget-object v3, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    new-instance v4, Ljava/lang/StringBuffer;

    const-string v5, "Attempt to redefine AST type for "

    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getText()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    iget-object v5, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v5}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v6

    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    move-result v7

    invoke-virtual {v3, v4, v5, v6, v7}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 18
    iget-object v3, p0, Lantlr/CodeGenerator;->antlrTool:Lantlr/Tool;

    new-instance v4, Ljava/lang/StringBuffer;

    const-string v5, " from \""

    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, "\" to \""

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, "\" sticking to \""

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "\""

    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v4, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    invoke-virtual {v4}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1}, Lantlr/GrammarElement;->getLine()I

    move-result v5

    invoke-virtual {p1}, Lantlr/GrammarElement;->getColumn()I

    move-result p1

    invoke-virtual {v3, v2, v4, v5, p1}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    goto :goto_0

    .line 19
    :cond_1
    iget-object v2, p0, Lantlr/CppCodeGenerator;->astTypes:Lantlr/collections/impl/Vector;

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getASTNodeType()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lantlr/GrammarAtom;->getType()I

    move-result p1

    invoke-virtual {v2, v3, p1}, Lantlr/collections/impl/Vector;->setElementAt(Ljava/lang/Object;I)V

    .line 20
    :goto_0
    new-instance p1, Ljava/lang/StringBuffer;

    invoke-direct {p1, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_2
    const/16 p1, 0x2c

    .line 21
    invoke-virtual {p2, p1}, Ljava/lang/String;->indexOf(I)I

    move-result v2

    const/4 v3, -0x1

    const/4 v4, 0x0

    if-eq v2, v3, :cond_3

    .line 22
    iget-object v2, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    iget-object v2, v2, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-virtual {p2, p1}, Ljava/lang/String;->indexOf(I)I

    move-result p1

    invoke-virtual {p2, v4, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v2, p1}, Lantlr/TokenManager;->tokenDefined(Ljava/lang/String;)Z

    move-result v4

    .line 23
    :cond_3
    iget-boolean p1, p0, Lantlr/CppCodeGenerator;->usingCustomAST:Z

    if-eqz p1, :cond_4

    .line 24
    iget-object p1, p0, Lantlr/CodeGenerator;->grammar:Lantlr/Grammar;

    instance-of v2, p1, Lantlr/TreeWalkerGrammar;

    if-eqz v2, :cond_4

    .line 25
    iget-object p1, p1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {p1, p2}, Lantlr/TokenManager;->tokenDefined(Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_4

    if-nez v4, :cond_4

    .line 26
    new-instance p1, Ljava/lang/StringBuffer;

    invoke-direct {p1, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    sget-object v0, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v0, "RefAST("

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string p2, "))"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 27
    :cond_4
    new-instance p1, Ljava/lang/StringBuffer;

    invoke-direct {p1, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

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

    iget-object v2, p0, Lantlr/CppCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 5
    const-string v2, "(astFactory->make((new "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v2, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 6
    const-string v2, "ASTArray("

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Lantlr/collections/impl/Vector;->size()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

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

    move-result v3

    if-lt v1, v3, :cond_1

    .line 9
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 10
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 11
    :cond_1
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, "->add("

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v1}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v4, ")"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0
.end method

.method public getASTCreateString(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 28
    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->usingCustomAST:Z

    if-eqz v0, :cond_0

    .line 29
    new-instance v0, Ljava/lang/StringBuffer;

    iget-object v1, p0, Lantlr/CppCodeGenerator;->labeledElementASTType:Ljava/lang/String;

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, "(astFactory->create("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    sget-object v1, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, "RefAST("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string p1, ")))"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 30
    :cond_0
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "astFactory->create("

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string p1, ")"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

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
    const-string p1, "true"

    return-object p1

    .line 13
    :cond_1
    new-instance p2, Ljava/lang/StringBuffer;

    const-string v1, "("

    invoke-direct {p2, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object p1, p1, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    invoke-virtual {p0, p1, v0}, Lantlr/CppCodeGenerator;->getLookaheadTestExpression([Lantlr/Lookahead;I)Ljava/lang/String;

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
    invoke-virtual {p0, v1, v3}, Lantlr/CppCodeGenerator;->getLookaheadTestTerm(ILantlr/collections/impl/BitSet;)Ljava/lang/String;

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
    invoke-direct {p0, p1}, Lantlr/CppCodeGenerator;->lookaheadString(I)Ljava/lang/String;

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
    invoke-virtual {p0, p1, v1}, Lantlr/CppCodeGenerator;->getRangeExpression(I[I)Ljava/lang/String;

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
    invoke-direct {p0, v2}, Lantlr/CppCodeGenerator;->getValueString(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    if-lez p2, :cond_4

    .line 89
    .line 90
    const-string v3, " || "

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
    const-string v3, " == "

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
    invoke-direct {p0, p1}, Lantlr/CppCodeGenerator;->lookaheadString(I)Ljava/lang/String;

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
    invoke-direct {p0, v0}, Lantlr/CppCodeGenerator;->getValueString(I)Ljava/lang/String;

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
    invoke-direct {p0, p1}, Lantlr/CppCodeGenerator;->lookaheadString(I)Ljava/lang/String;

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
    invoke-direct {p0, p2}, Lantlr/CppCodeGenerator;->getValueString(I)Ljava/lang/String;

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
    .locals 7

    .line 1
    iget-object v0, p0, Lantlr/CppCodeGenerator;->currentRule:Lantlr/RuleBlock;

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
    xor-int/2addr v0, v1

    .line 19
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    const/4 v5, 0x3

    .line 24
    if-le v4, v5, :cond_1

    .line 25
    .line 26
    invoke-virtual {p1, v2}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    sub-int/2addr v6, v5

    .line 35
    if-ne v4, v6, :cond_1

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    sub-int/2addr v0, v5

    .line 42
    invoke-virtual {p1, v3, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    move v1, v0

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const/4 v1, 0x0

    .line 50
    :goto_0
    iget-object v0, p0, Lantlr/CppCodeGenerator;->currentRule:Lantlr/RuleBlock;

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
    iget-object v0, p0, Lantlr/CppCodeGenerator;->treeVariableMap:Ljava/util/Hashtable;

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
    sget-object p2, Lantlr/CppCodeGenerator;->NONUNIQUE:Ljava/lang/String;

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
    iget-object p1, p0, Lantlr/CppCodeGenerator;->currentRule:Lantlr/RuleBlock;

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
    iget-object p2, p0, Lantlr/CppCodeGenerator;->currentRule:Lantlr/RuleBlock;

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
    iget-object p1, p0, Lantlr/CppCodeGenerator;->currentRule:Lantlr/RuleBlock;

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
    iget-object v0, p0, Lantlr/CppCodeGenerator;->currentRule:Lantlr/RuleBlock;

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
    iget-object v0, p0, Lantlr/CppCodeGenerator;->currentRule:Lantlr/RuleBlock;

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

.method public printAction(Lantlr/Token;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->genLineNo(I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lantlr/CodeGenerator;->printTabs()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-virtual {p0, v0, p1, v1, v1}, Lantlr/CppCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->_printAction(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lantlr/CppCodeGenerator;->genLineNo2()V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public printHeaderAction(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/CodeGenerator;->behavior:Lantlr/DefineGrammarSymbols;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/DefineGrammarSymbols;->headerActions:Ljava/util/Hashtable;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lantlr/Token;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-virtual {p0, v0}, Lantlr/CppCodeGenerator;->genLineNo(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-virtual {p0, v0, p1, v1, v1}, Lantlr/CppCodeGenerator;->processActionForSpecialSymbols(Ljava/lang/String;ILantlr/RuleBlock;Lantlr/ActionTransInfo;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->println(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lantlr/CppCodeGenerator;->genLineNo2()V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public println(Ljava/lang/String;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lantlr/CodeGenerator;->printTabs()V

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lantlr/CppCodeGenerator;->outputLine:I

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lantlr/CppCodeGenerator;->countLines(Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    add-int/2addr v0, v1

    .line 15
    iput v0, p0, Lantlr/CppCodeGenerator;->outputLine:I

    .line 16
    .line 17
    iget-object v0, p0, Lantlr/CodeGenerator;->currentOutput:Ljava/io/PrintWriter;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_0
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
    new-instance v1, Lantlr/actions/cpp/ActionLexer;

    .line 54
    .line 55
    invoke-direct {v1, p1, p3, p0, p4}, Lantlr/actions/cpp/ActionLexer;-><init>(Ljava/lang/String;Lantlr/RuleBlock;Lantlr/CodeGenerator;Lantlr/ActionTransInfo;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, p2}, Lantlr/actions/cpp/ActionLexer;->setLineOffset(I)V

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
    invoke-virtual {v1, p2}, Lantlr/actions/cpp/ActionLexer;->setTool(Lantlr/Tool;)V

    .line 73
    .line 74
    .line 75
    const/4 p2, 0x1

    .line 76
    :try_start_0
    invoke-virtual {v1, p2}, Lantlr/actions/cpp/ActionLexer;->mACTION(Z)V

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
    invoke-virtual {v1, p2}, Lantlr/actions/cpp/ActionLexer;->reportError(Lantlr/RecognitionException;)V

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
    iget-boolean v0, p0, Lantlr/CppCodeGenerator;->usingCustomAST:Z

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
    sget-object v1, Lantlr/CppCodeGenerator;->namespaceAntlr:Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v1, "RefAST("

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 40
    .line 41
    .line 42
    const-string p1, ")"

    .line 43
    .line 44
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    :cond_1
    return-object p1
.end method
