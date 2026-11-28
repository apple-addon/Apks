.class public Lantlr/LLkAnalyzer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lantlr/LLkGrammarAnalyzer;


# instance fields
.field public DEBUG_ANALYZER:Z

.field charFormatter:Lantlr/CharFormatter;

.field private currentBlock:Lantlr/AlternativeBlock;

.field protected grammar:Lantlr/Grammar;

.field protected lexicalAnalysis:Z

.field protected tool:Lantlr/Tool;


# direct methods
.method public constructor <init>(Lantlr/Tool;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput-object v1, p0, Lantlr/LLkAnalyzer;->tool:Lantlr/Tool;

    .line 9
    .line 10
    iput-object v1, p0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    .line 11
    .line 12
    iput-boolean v0, p0, Lantlr/LLkAnalyzer;->lexicalAnalysis:Z

    .line 13
    .line 14
    new-instance v0, Lantlr/JavaCharFormatter;

    .line 15
    .line 16
    invoke-direct {v0}, Lantlr/JavaCharFormatter;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lantlr/LLkAnalyzer;->charFormatter:Lantlr/CharFormatter;

    .line 20
    .line 21
    iput-object p1, p0, Lantlr/LLkAnalyzer;->tool:Lantlr/Tool;

    .line 22
    .line 23
    return-void
.end method

.method private getAltLookahead(Lantlr/AlternativeBlock;II)Lantlr/Lookahead;
    .locals 1

    .line 1
    invoke-virtual {p1, p2}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p1, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 6
    .line 7
    iget-object v0, p1, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    .line 8
    .line 9
    aget-object v0, v0, p3

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p2, p3}, Lantlr/GrammarElement;->look(I)Lantlr/Lookahead;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object p1, p1, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    .line 18
    .line 19
    aput-object v0, p1, p3

    .line 20
    .line 21
    :cond_0
    return-object v0
.end method

.method public static lookaheadEquivForApproxAndFullAnalysis([Lantlr/Lookahead;I)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x1

    .line 3
    :goto_0
    add-int/lit8 v2, p1, -0x1

    .line 4
    .line 5
    if-le v1, v2, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    aget-object v2, p0, v1

    .line 9
    .line 10
    iget-object v2, v2, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 11
    .line 12
    invoke-virtual {v2}, Lantlr/collections/impl/BitSet;->degree()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-le v2, v0, :cond_1

    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    return p0

    .line 20
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    goto :goto_0
.end method

.method private removeCompetingPredictionSets(Lantlr/collections/impl/BitSet;Lantlr/AlternativeElement;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    .line 2
    .line 3
    iget v1, v0, Lantlr/AlternativeBlock;->analysisAlt:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v0, v0, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 10
    .line 11
    instance-of v1, v0, Lantlr/TreeElement;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    check-cast v0, Lantlr/TreeElement;

    .line 16
    .line 17
    iget-object v0, v0, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    .line 18
    .line 19
    if-eq v0, p2, :cond_1

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    if-eq p2, v0, :cond_1

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    const/4 p2, 0x0

    .line 26
    :goto_0
    iget-object v0, p0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    .line 27
    .line 28
    iget v1, v0, Lantlr/AlternativeBlock;->analysisAlt:I

    .line 29
    .line 30
    if-lt p2, v1, :cond_2

    .line 31
    .line 32
    return-void

    .line 33
    :cond_2
    invoke-virtual {v0, p2}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v0, v0, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 38
    .line 39
    const/4 v1, 0x1

    .line 40
    invoke-virtual {v0, v1}, Lantlr/GrammarElement;->look(I)Lantlr/Lookahead;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v0, v0, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Lantlr/collections/impl/BitSet;->subtractInPlace(Lantlr/collections/impl/BitSet;)V

    .line 47
    .line 48
    .line 49
    add-int/lit8 p2, p2, 0x1

    .line 50
    .line 51
    goto :goto_0
.end method

.method private removeCompetingPredictionSetsFromWildcard([Lantlr/Lookahead;Lantlr/AlternativeElement;I)V
    .locals 3

    .line 1
    const/4 p2, 0x1

    .line 2
    :goto_0
    if-le p2, p3, :cond_0

    .line 3
    .line 4
    return-void

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    :goto_1
    iget-object v1, p0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    .line 7
    .line 8
    iget v2, v1, Lantlr/AlternativeBlock;->analysisAlt:I

    .line 9
    .line 10
    if-lt v0, v2, :cond_1

    .line 11
    .line 12
    add-int/lit8 p2, p2, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    invoke-virtual {v1, v0}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget-object v1, v1, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 20
    .line 21
    aget-object v2, p1, p2

    .line 22
    .line 23
    iget-object v2, v2, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 24
    .line 25
    invoke-virtual {v1, p2}, Lantlr/GrammarElement;->look(I)Lantlr/Lookahead;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v1, v1, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 30
    .line 31
    invoke-virtual {v2, v1}, Lantlr/collections/impl/BitSet;->subtractInPlace(Lantlr/collections/impl/BitSet;)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 v0, v0, 0x1

    .line 35
    .line 36
    goto :goto_1
.end method

.method private reset()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iput-boolean v1, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    .line 6
    .line 7
    iput-object v0, p0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    .line 8
    .line 9
    iput-boolean v1, p0, Lantlr/LLkAnalyzer;->lexicalAnalysis:Z

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public FOLLOW(ILantlr/RuleEndElement;)Lantlr/Lookahead;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v2, Lantlr/BlockEndElement;->block:Lantlr/AlternativeBlock;

    .line 8
    .line 9
    check-cast v3, Lantlr/RuleBlock;

    .line 10
    .line 11
    iget-boolean v4, v0, Lantlr/LLkAnalyzer;->lexicalAnalysis:Z

    .line 12
    .line 13
    if-eqz v4, :cond_0

    .line 14
    .line 15
    invoke-virtual {v3}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-static {v3}, Lantlr/CodeGenerator;->encodeLexerRuleName(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {v3}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    :goto_0
    iget-boolean v4, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    .line 29
    .line 30
    const-string v5, ","

    .line 31
    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    sget-object v4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 35
    .line 36
    new-instance v6, Ljava/lang/StringBuffer;

    .line 37
    .line 38
    const-string v7, "FOLLOW("

    .line 39
    .line 40
    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v6, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v6, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v6, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 50
    .line 51
    .line 52
    const-string v7, ")"

    .line 53
    .line 54
    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    invoke-virtual {v4, v6}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    :cond_1
    iget-object v4, v2, Lantlr/BlockEndElement;->lock:[Z

    .line 65
    .line 66
    aget-boolean v6, v4, v1

    .line 67
    .line 68
    if-eqz v6, :cond_3

    .line 69
    .line 70
    iget-boolean v1, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    .line 71
    .line 72
    if-eqz v1, :cond_2

    .line 73
    .line 74
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 75
    .line 76
    new-instance v2, Ljava/lang/StringBuffer;

    .line 77
    .line 78
    const-string v4, "FOLLOW cycle to "

    .line 79
    .line 80
    invoke-direct {v2, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    :cond_2
    new-instance v1, Lantlr/Lookahead;

    .line 94
    .line 95
    invoke-direct {v1, v3}, Lantlr/Lookahead;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    return-object v1

    .line 99
    :cond_3
    iget-object v6, v2, Lantlr/RuleEndElement;->cache:[Lantlr/Lookahead;

    .line 100
    .line 101
    aget-object v6, v6, v1

    .line 102
    .line 103
    const-string v7, "saving FOLLOW("

    .line 104
    .line 105
    const/4 v8, 0x0

    .line 106
    const-string v9, ": "

    .line 107
    .line 108
    const-string v10, ") for "

    .line 109
    .line 110
    if-eqz v6, :cond_a

    .line 111
    .line 112
    iget-boolean v4, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    .line 113
    .line 114
    if-eqz v4, :cond_4

    .line 115
    .line 116
    sget-object v4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 117
    .line 118
    new-instance v6, Ljava/lang/StringBuffer;

    .line 119
    .line 120
    const-string v11, "cache entry FOLLOW("

    .line 121
    .line 122
    invoke-direct {v6, v11}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v6, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v6, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v6, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v6, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 135
    .line 136
    .line 137
    iget-object v11, v2, Lantlr/RuleEndElement;->cache:[Lantlr/Lookahead;

    .line 138
    .line 139
    aget-object v11, v11, v1

    .line 140
    .line 141
    iget-object v12, v0, Lantlr/LLkAnalyzer;->charFormatter:Lantlr/CharFormatter;

    .line 142
    .line 143
    iget-object v13, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    .line 144
    .line 145
    invoke-virtual {v11, v5, v12, v13}, Lantlr/Lookahead;->toString(Ljava/lang/String;Lantlr/CharFormatter;Lantlr/Grammar;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v11

    .line 149
    invoke-virtual {v6, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v6

    .line 156
    invoke-virtual {v4, v6}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    :cond_4
    iget-object v4, v2, Lantlr/RuleEndElement;->cache:[Lantlr/Lookahead;

    .line 160
    .line 161
    aget-object v4, v4, v1

    .line 162
    .line 163
    iget-object v6, v4, Lantlr/Lookahead;->cycle:Ljava/lang/String;

    .line 164
    .line 165
    if-nez v6, :cond_5

    .line 166
    .line 167
    invoke-virtual {v4}, Lantlr/Lookahead;->clone()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    check-cast v1, Lantlr/Lookahead;

    .line 172
    .line 173
    return-object v1

    .line 174
    :cond_5
    iget-object v4, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    .line 175
    .line 176
    invoke-virtual {v4, v6}, Lantlr/Grammar;->getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;

    .line 177
    .line 178
    .line 179
    move-result-object v4

    .line 180
    check-cast v4, Lantlr/RuleSymbol;

    .line 181
    .line 182
    invoke-virtual {v4}, Lantlr/RuleSymbol;->getBlock()Lantlr/RuleBlock;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    iget-object v4, v4, Lantlr/RuleBlock;->endNode:Lantlr/RuleEndElement;

    .line 187
    .line 188
    iget-object v6, v4, Lantlr/RuleEndElement;->cache:[Lantlr/Lookahead;

    .line 189
    .line 190
    aget-object v6, v6, v1

    .line 191
    .line 192
    if-nez v6, :cond_6

    .line 193
    .line 194
    iget-object v2, v2, Lantlr/RuleEndElement;->cache:[Lantlr/Lookahead;

    .line 195
    .line 196
    aget-object v1, v2, v1

    .line 197
    .line 198
    invoke-virtual {v1}, Lantlr/Lookahead;->clone()Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    check-cast v1, Lantlr/Lookahead;

    .line 203
    .line 204
    return-object v1

    .line 205
    :cond_6
    iget-boolean v6, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    .line 206
    .line 207
    const-string v11, ": from "

    .line 208
    .line 209
    if-eqz v6, :cond_7

    .line 210
    .line 211
    sget-object v6, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 212
    .line 213
    new-instance v12, Ljava/lang/StringBuffer;

    .line 214
    .line 215
    const-string v13, "combining FOLLOW("

    .line 216
    .line 217
    invoke-direct {v12, v13}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v12, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 221
    .line 222
    .line 223
    invoke-virtual {v12, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 224
    .line 225
    .line 226
    invoke-virtual {v12, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v12, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 230
    .line 231
    .line 232
    iget-object v13, v2, Lantlr/RuleEndElement;->cache:[Lantlr/Lookahead;

    .line 233
    .line 234
    aget-object v13, v13, v1

    .line 235
    .line 236
    iget-object v14, v0, Lantlr/LLkAnalyzer;->charFormatter:Lantlr/CharFormatter;

    .line 237
    .line 238
    iget-object v15, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    .line 239
    .line 240
    invoke-virtual {v13, v5, v14, v15}, Lantlr/Lookahead;->toString(Ljava/lang/String;Lantlr/CharFormatter;Lantlr/Grammar;)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v13

    .line 244
    invoke-virtual {v12, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 245
    .line 246
    .line 247
    const-string v13, " with FOLLOW for "

    .line 248
    .line 249
    invoke-virtual {v12, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 250
    .line 251
    .line 252
    iget-object v13, v4, Lantlr/BlockEndElement;->block:Lantlr/AlternativeBlock;

    .line 253
    .line 254
    check-cast v13, Lantlr/RuleBlock;

    .line 255
    .line 256
    invoke-virtual {v13}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v13

    .line 260
    invoke-virtual {v12, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v12, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 264
    .line 265
    .line 266
    iget-object v9, v4, Lantlr/RuleEndElement;->cache:[Lantlr/Lookahead;

    .line 267
    .line 268
    aget-object v9, v9, v1

    .line 269
    .line 270
    iget-object v13, v0, Lantlr/LLkAnalyzer;->charFormatter:Lantlr/CharFormatter;

    .line 271
    .line 272
    iget-object v14, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    .line 273
    .line 274
    invoke-virtual {v9, v5, v13, v14}, Lantlr/Lookahead;->toString(Ljava/lang/String;Lantlr/CharFormatter;Lantlr/Grammar;)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v9

    .line 278
    invoke-virtual {v12, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 279
    .line 280
    .line 281
    invoke-virtual {v12}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v9

    .line 285
    invoke-virtual {v6, v9}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    :cond_7
    iget-object v6, v4, Lantlr/RuleEndElement;->cache:[Lantlr/Lookahead;

    .line 289
    .line 290
    aget-object v6, v6, v1

    .line 291
    .line 292
    iget-object v9, v6, Lantlr/Lookahead;->cycle:Ljava/lang/String;

    .line 293
    .line 294
    if-nez v9, :cond_8

    .line 295
    .line 296
    iget-object v4, v2, Lantlr/RuleEndElement;->cache:[Lantlr/Lookahead;

    .line 297
    .line 298
    aget-object v4, v4, v1

    .line 299
    .line 300
    invoke-virtual {v4, v6}, Lantlr/Lookahead;->combineWith(Lantlr/Lookahead;)V

    .line 301
    .line 302
    .line 303
    iget-object v4, v2, Lantlr/RuleEndElement;->cache:[Lantlr/Lookahead;

    .line 304
    .line 305
    aget-object v4, v4, v1

    .line 306
    .line 307
    iput-object v8, v4, Lantlr/Lookahead;->cycle:Ljava/lang/String;

    .line 308
    .line 309
    goto :goto_1

    .line 310
    :cond_8
    invoke-virtual {v0, v1, v4}, Lantlr/LLkAnalyzer;->FOLLOW(ILantlr/RuleEndElement;)Lantlr/Lookahead;

    .line 311
    .line 312
    .line 313
    move-result-object v4

    .line 314
    iget-object v6, v2, Lantlr/RuleEndElement;->cache:[Lantlr/Lookahead;

    .line 315
    .line 316
    aget-object v6, v6, v1

    .line 317
    .line 318
    invoke-virtual {v6, v4}, Lantlr/Lookahead;->combineWith(Lantlr/Lookahead;)V

    .line 319
    .line 320
    .line 321
    iget-object v6, v2, Lantlr/RuleEndElement;->cache:[Lantlr/Lookahead;

    .line 322
    .line 323
    aget-object v6, v6, v1

    .line 324
    .line 325
    iget-object v4, v4, Lantlr/Lookahead;->cycle:Ljava/lang/String;

    .line 326
    .line 327
    iput-object v4, v6, Lantlr/Lookahead;->cycle:Ljava/lang/String;

    .line 328
    .line 329
    :goto_1
    iget-boolean v4, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    .line 330
    .line 331
    if-eqz v4, :cond_9

    .line 332
    .line 333
    sget-object v4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 334
    .line 335
    new-instance v6, Ljava/lang/StringBuffer;

    .line 336
    .line 337
    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v6, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 341
    .line 342
    .line 343
    invoke-virtual {v6, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 344
    .line 345
    .line 346
    invoke-virtual {v6, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 347
    .line 348
    .line 349
    invoke-virtual {v6, v11}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 350
    .line 351
    .line 352
    iget-object v3, v2, Lantlr/RuleEndElement;->cache:[Lantlr/Lookahead;

    .line 353
    .line 354
    aget-object v3, v3, v1

    .line 355
    .line 356
    iget-object v7, v0, Lantlr/LLkAnalyzer;->charFormatter:Lantlr/CharFormatter;

    .line 357
    .line 358
    iget-object v8, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    .line 359
    .line 360
    invoke-virtual {v3, v5, v7, v8}, Lantlr/Lookahead;->toString(Ljava/lang/String;Lantlr/CharFormatter;Lantlr/Grammar;)Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object v3

    .line 364
    invoke-virtual {v6, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 365
    .line 366
    .line 367
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object v3

    .line 371
    invoke-virtual {v4, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 372
    .line 373
    .line 374
    :cond_9
    iget-object v2, v2, Lantlr/RuleEndElement;->cache:[Lantlr/Lookahead;

    .line 375
    .line 376
    aget-object v1, v2, v1

    .line 377
    .line 378
    invoke-virtual {v1}, Lantlr/Lookahead;->clone()Ljava/lang/Object;

    .line 379
    .line 380
    .line 381
    move-result-object v1

    .line 382
    check-cast v1, Lantlr/Lookahead;

    .line 383
    .line 384
    return-object v1

    .line 385
    :cond_a
    const/4 v6, 0x1

    .line 386
    aput-boolean v6, v4, v1

    .line 387
    .line 388
    new-instance v4, Lantlr/Lookahead;

    .line 389
    .line 390
    invoke-direct {v4}, Lantlr/Lookahead;-><init>()V

    .line 391
    .line 392
    .line 393
    iget-object v11, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    .line 394
    .line 395
    invoke-virtual {v11, v3}, Lantlr/Grammar;->getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;

    .line 396
    .line 397
    .line 398
    move-result-object v11

    .line 399
    check-cast v11, Lantlr/RuleSymbol;

    .line 400
    .line 401
    const/4 v12, 0x0

    .line 402
    const/4 v13, 0x0

    .line 403
    :goto_2
    invoke-virtual {v11}, Lantlr/RuleSymbol;->numReferences()I

    .line 404
    .line 405
    .line 406
    move-result v14

    .line 407
    if-lt v13, v14, :cond_f

    .line 408
    .line 409
    iget-object v8, v2, Lantlr/BlockEndElement;->lock:[Z

    .line 410
    .line 411
    aput-boolean v12, v8, v1

    .line 412
    .line 413
    iget-object v8, v4, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 414
    .line 415
    invoke-virtual {v8}, Lantlr/collections/impl/BitSet;->nil()Z

    .line 416
    .line 417
    .line 418
    move-result v8

    .line 419
    if-eqz v8, :cond_d

    .line 420
    .line 421
    iget-object v8, v4, Lantlr/Lookahead;->cycle:Ljava/lang/String;

    .line 422
    .line 423
    if-nez v8, :cond_d

    .line 424
    .line 425
    iget-object v8, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    .line 426
    .line 427
    instance-of v11, v8, Lantlr/TreeWalkerGrammar;

    .line 428
    .line 429
    if-eqz v11, :cond_b

    .line 430
    .line 431
    iget-object v6, v4, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 432
    .line 433
    const/4 v8, 0x3

    .line 434
    invoke-virtual {v6, v8}, Lantlr/collections/impl/BitSet;->add(I)V

    .line 435
    .line 436
    .line 437
    goto :goto_3

    .line 438
    :cond_b
    instance-of v8, v8, Lantlr/LexerGrammar;

    .line 439
    .line 440
    if-eqz v8, :cond_c

    .line 441
    .line 442
    invoke-virtual {v4}, Lantlr/Lookahead;->setEpsilon()V

    .line 443
    .line 444
    .line 445
    goto :goto_3

    .line 446
    :cond_c
    iget-object v8, v4, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 447
    .line 448
    invoke-virtual {v8, v6}, Lantlr/collections/impl/BitSet;->add(I)V

    .line 449
    .line 450
    .line 451
    :cond_d
    :goto_3
    iget-boolean v6, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    .line 452
    .line 453
    if-eqz v6, :cond_e

    .line 454
    .line 455
    sget-object v6, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 456
    .line 457
    new-instance v8, Ljava/lang/StringBuffer;

    .line 458
    .line 459
    invoke-direct {v8, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 460
    .line 461
    .line 462
    invoke-virtual {v8, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 463
    .line 464
    .line 465
    invoke-virtual {v8, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 466
    .line 467
    .line 468
    invoke-virtual {v8, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 469
    .line 470
    .line 471
    invoke-virtual {v8, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 472
    .line 473
    .line 474
    iget-object v3, v0, Lantlr/LLkAnalyzer;->charFormatter:Lantlr/CharFormatter;

    .line 475
    .line 476
    iget-object v7, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    .line 477
    .line 478
    invoke-virtual {v4, v5, v3, v7}, Lantlr/Lookahead;->toString(Ljava/lang/String;Lantlr/CharFormatter;Lantlr/Grammar;)Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v3

    .line 482
    invoke-virtual {v8, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 483
    .line 484
    .line 485
    invoke-virtual {v8}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 486
    .line 487
    .line 488
    move-result-object v3

    .line 489
    invoke-virtual {v6, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 490
    .line 491
    .line 492
    :cond_e
    iget-object v2, v2, Lantlr/RuleEndElement;->cache:[Lantlr/Lookahead;

    .line 493
    .line 494
    invoke-virtual {v4}, Lantlr/Lookahead;->clone()Ljava/lang/Object;

    .line 495
    .line 496
    .line 497
    move-result-object v3

    .line 498
    check-cast v3, Lantlr/Lookahead;

    .line 499
    .line 500
    aput-object v3, v2, v1

    .line 501
    .line 502
    return-object v4

    .line 503
    :cond_f
    invoke-virtual {v11, v13}, Lantlr/RuleSymbol;->getReference(I)Lantlr/RuleRefElement;

    .line 504
    .line 505
    .line 506
    move-result-object v14

    .line 507
    iget-boolean v15, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    .line 508
    .line 509
    const-string v6, "] is "

    .line 510
    .line 511
    if-eqz v15, :cond_10

    .line 512
    .line 513
    sget-object v15, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 514
    .line 515
    new-instance v12, Ljava/lang/StringBuffer;

    .line 516
    .line 517
    const-string v8, "next["

    .line 518
    .line 519
    invoke-direct {v12, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 520
    .line 521
    .line 522
    invoke-virtual {v12, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 523
    .line 524
    .line 525
    invoke-virtual {v12, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 526
    .line 527
    .line 528
    iget-object v8, v14, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    .line 529
    .line 530
    invoke-virtual {v8}, Lantlr/GrammarElement;->toString()Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object v8

    .line 534
    invoke-virtual {v12, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 535
    .line 536
    .line 537
    invoke-virtual {v12}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 538
    .line 539
    .line 540
    move-result-object v8

    .line 541
    invoke-virtual {v15, v8}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 542
    .line 543
    .line 544
    :cond_10
    iget-object v8, v14, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    .line 545
    .line 546
    invoke-virtual {v8, v1}, Lantlr/GrammarElement;->look(I)Lantlr/Lookahead;

    .line 547
    .line 548
    .line 549
    move-result-object v8

    .line 550
    iget-boolean v12, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    .line 551
    .line 552
    if-eqz v12, :cond_11

    .line 553
    .line 554
    sget-object v12, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 555
    .line 556
    new-instance v14, Ljava/lang/StringBuffer;

    .line 557
    .line 558
    const-string v15, "FIRST of next["

    .line 559
    .line 560
    invoke-direct {v14, v15}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 561
    .line 562
    .line 563
    invoke-virtual {v14, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 564
    .line 565
    .line 566
    const-string v15, "] ptr is "

    .line 567
    .line 568
    invoke-virtual {v14, v15}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 569
    .line 570
    .line 571
    invoke-virtual {v8}, Lantlr/Lookahead;->toString()Ljava/lang/String;

    .line 572
    .line 573
    .line 574
    move-result-object v15

    .line 575
    invoke-virtual {v14, v15}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 576
    .line 577
    .line 578
    invoke-virtual {v14}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 579
    .line 580
    .line 581
    move-result-object v14

    .line 582
    invoke-virtual {v12, v14}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 583
    .line 584
    .line 585
    :cond_11
    iget-object v12, v8, Lantlr/Lookahead;->cycle:Ljava/lang/String;

    .line 586
    .line 587
    if-eqz v12, :cond_12

    .line 588
    .line 589
    invoke-virtual {v12, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 590
    .line 591
    .line 592
    move-result v12

    .line 593
    if-eqz v12, :cond_12

    .line 594
    .line 595
    const/4 v12, 0x0

    .line 596
    iput-object v12, v8, Lantlr/Lookahead;->cycle:Ljava/lang/String;

    .line 597
    .line 598
    goto :goto_4

    .line 599
    :cond_12
    const/4 v12, 0x0

    .line 600
    :goto_4
    invoke-virtual {v4, v8}, Lantlr/Lookahead;->combineWith(Lantlr/Lookahead;)V

    .line 601
    .line 602
    .line 603
    iget-boolean v8, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    .line 604
    .line 605
    if-eqz v8, :cond_13

    .line 606
    .line 607
    sget-object v8, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 608
    .line 609
    new-instance v14, Ljava/lang/StringBuffer;

    .line 610
    .line 611
    const-string v15, "combined FOLLOW["

    .line 612
    .line 613
    invoke-direct {v14, v15}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 614
    .line 615
    .line 616
    invoke-virtual {v14, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 617
    .line 618
    .line 619
    invoke-virtual {v14, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 620
    .line 621
    .line 622
    invoke-virtual {v4}, Lantlr/Lookahead;->toString()Ljava/lang/String;

    .line 623
    .line 624
    .line 625
    move-result-object v6

    .line 626
    invoke-virtual {v14, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 627
    .line 628
    .line 629
    invoke-virtual {v14}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 630
    .line 631
    .line 632
    move-result-object v6

    .line 633
    invoke-virtual {v8, v6}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 634
    .line 635
    .line 636
    :cond_13
    add-int/lit8 v13, v13, 0x1

    .line 637
    .line 638
    move-object v8, v12

    .line 639
    const/4 v6, 0x1

    .line 640
    const/4 v12, 0x0

    .line 641
    goto/16 :goto_2
.end method

.method public altUsesWildcardDefault(Lantlr/Alternative;)Z
    .locals 2

    .line 1
    iget-object p1, p1, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 2
    .line 3
    instance-of v0, p1, Lantlr/TreeElement;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, Lantlr/TreeElement;

    .line 10
    .line 11
    iget-object v0, v0, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    .line 12
    .line 13
    instance-of v0, v0, Lantlr/WildcardElement;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    return v1

    .line 18
    :cond_0
    instance-of v0, p1, Lantlr/WildcardElement;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object p1, p1, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    .line 23
    .line 24
    instance-of p1, p1, Lantlr/BlockEndElement;

    .line 25
    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    return v1

    .line 29
    :cond_1
    const/4 p1, 0x0

    .line 30
    return p1
.end method

.method public deterministic(Lantlr/AlternativeBlock;)Z
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v9, p1

    .line 1
    iget-boolean v1, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v1, :cond_0

    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v2, Ljava/lang/StringBuffer;

    const-string v3, "deterministic("

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v3, ")"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 2
    :cond_0
    iget-object v1, v9, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    invoke-virtual {v1}, Lantlr/collections/impl/Vector;->size()I

    move-result v10

    .line 3
    iget-object v11, v0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    .line 4
    iput-object v9, v0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    .line 5
    iget-boolean v1, v9, Lantlr/AlternativeBlock;->greedy:Z

    if-nez v1, :cond_1

    instance-of v1, v9, Lantlr/OneOrMoreBlock;

    if-nez v1, :cond_1

    instance-of v1, v9, Lantlr/ZeroOrMoreBlock;

    if-nez v1, :cond_1

    .line 6
    iget-object v1, v0, Lantlr/LLkAnalyzer;->tool:Lantlr/Tool;

    iget-object v2, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    invoke-virtual {v2}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v2

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarElement;->getLine()I

    move-result v3

    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarElement;->getColumn()I

    move-result v4

    const-string v5, "Being nongreedy only makes sense for (...)+ and (...)*"

    invoke-virtual {v1, v5, v2, v3, v4}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    :cond_1
    const/4 v12, 0x0

    const/4 v13, 0x1

    if-ne v10, v13, :cond_2

    .line 7
    invoke-virtual {v9, v12}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    move-result-object v1

    iget-object v1, v1, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 8
    iget-object v2, v0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    iput v12, v2, Lantlr/AlternativeBlock;->alti:I

    .line 9
    invoke-virtual {v9, v12}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    move-result-object v2

    iget-object v2, v2, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    invoke-virtual {v1, v13}, Lantlr/GrammarElement;->look(I)Lantlr/Lookahead;

    move-result-object v1

    aput-object v1, v2, v13

    .line 10
    invoke-virtual {v9, v12}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    move-result-object v1

    iput v13, v1, Lantlr/Alternative;->lookaheadDepth:I

    .line 11
    iput-object v11, v0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    return v13

    :cond_2
    const/4 v1, 0x1

    const/4 v14, 0x0

    :goto_0
    add-int/lit8 v2, v10, -0x1

    if-lt v14, v2, :cond_3

    .line 12
    iput-object v11, v0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    return v1

    .line 13
    :cond_3
    iget-object v2, v0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    iput v14, v2, Lantlr/AlternativeBlock;->alti:I

    .line 14
    iput v14, v2, Lantlr/AlternativeBlock;->analysisAlt:I

    add-int/lit8 v15, v14, 0x1

    .line 15
    iput v15, v2, Lantlr/AlternativeBlock;->altj:I

    move v8, v15

    :goto_1
    if-lt v8, v10, :cond_4

    move v14, v15

    goto :goto_0

    .line 16
    :cond_4
    iget-object v2, v0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    iput v8, v2, Lantlr/AlternativeBlock;->altj:I

    .line 17
    iget-boolean v2, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v2, :cond_5

    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, "comparing "

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v14}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v4, " against alt "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v8}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 18
    :cond_5
    iget-object v2, v0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    iput v8, v2, Lantlr/AlternativeBlock;->analysisAlt:I

    .line 19
    iget-object v2, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    iget v2, v2, Lantlr/Grammar;->maxk:I

    add-int/2addr v2, v13

    new-array v6, v2, [Lantlr/Lookahead;

    const/4 v2, 0x1

    .line 20
    :goto_2
    iget-boolean v3, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v3, :cond_6

    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v4, Ljava/lang/StringBuffer;

    const-string v5, "checking depth "

    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v5, "<="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v5, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    iget v5, v5, Lantlr/Grammar;->maxk:I

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 21
    :cond_6
    invoke-direct {v0, v9, v14, v2}, Lantlr/LLkAnalyzer;->getAltLookahead(Lantlr/AlternativeBlock;II)Lantlr/Lookahead;

    move-result-object v3

    .line 22
    invoke-direct {v0, v9, v8, v2}, Lantlr/LLkAnalyzer;->getAltLookahead(Lantlr/AlternativeBlock;II)Lantlr/Lookahead;

    move-result-object v4

    .line 23
    iget-boolean v5, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    const-string v7, ","

    if-eqz v5, :cond_7

    sget-object v5, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v12, Ljava/lang/StringBuffer;

    const-string v13, "p is "

    invoke-direct {v12, v13}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v13, v0, Lantlr/LLkAnalyzer;->charFormatter:Lantlr/CharFormatter;

    move/from16 v16, v1

    iget-object v1, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    invoke-virtual {v3, v7, v13, v1}, Lantlr/Lookahead;->toString(Ljava/lang/String;Lantlr/CharFormatter;Lantlr/Grammar;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v12, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v12}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v5, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    goto :goto_3

    :cond_7
    move/from16 v16, v1

    .line 24
    :goto_3
    iget-boolean v1, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v1, :cond_8

    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v5, Ljava/lang/StringBuffer;

    const-string v12, "q is "

    invoke-direct {v5, v12}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v12, v0, Lantlr/LLkAnalyzer;->charFormatter:Lantlr/CharFormatter;

    iget-object v13, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    invoke-virtual {v4, v7, v12, v13}, Lantlr/Lookahead;->toString(Ljava/lang/String;Lantlr/CharFormatter;Lantlr/Grammar;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v5, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 25
    :cond_8
    invoke-virtual {v3, v4}, Lantlr/Lookahead;->intersection(Lantlr/Lookahead;)Lantlr/Lookahead;

    move-result-object v1

    aput-object v1, v6, v2

    .line 26
    iget-boolean v1, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v1, :cond_9

    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v3, Ljava/lang/StringBuffer;

    const-string v4, "intersection at depth "

    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v4, " is "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    aget-object v4, v6, v2

    invoke-virtual {v4}, Lantlr/Lookahead;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 27
    :cond_9
    aget-object v1, v6, v2

    invoke-virtual {v1}, Lantlr/Lookahead;->nil()Z

    move-result v1

    if-nez v1, :cond_a

    add-int/lit8 v2, v2, 0x1

    const/4 v1, 0x1

    goto :goto_4

    :cond_a
    const/4 v1, 0x0

    :goto_4
    if-eqz v1, :cond_c

    .line 28
    iget-object v3, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    iget v3, v3, Lantlr/Grammar;->maxk:I

    if-le v2, v3, :cond_b

    goto :goto_5

    :cond_b
    move/from16 v1, v16

    const/4 v12, 0x0

    const/4 v13, 0x1

    goto/16 :goto_2

    .line 29
    :cond_c
    :goto_5
    invoke-virtual {v9, v14}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    move-result-object v3

    .line 30
    invoke-virtual {v9, v8}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    move-result-object v4

    if-eqz v1, :cond_14

    const v1, 0x7fffffff

    .line 31
    iput v1, v3, Lantlr/Alternative;->lookaheadDepth:I

    .line 32
    iput v1, v4, Lantlr/Alternative;->lookaheadDepth:I

    .line 33
    iget-object v1, v3, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    const-string v2, "alt "

    if-eqz v1, :cond_e

    .line 34
    iget-boolean v1, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v1, :cond_d

    .line 35
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v3, Ljava/lang/StringBuffer;

    invoke-direct {v3, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v14}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, " has a syn pred"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    :cond_d
    :goto_6
    move v12, v8

    goto/16 :goto_7

    .line 36
    :cond_e
    iget-object v1, v3, Lantlr/Alternative;->semPred:Ljava/lang/String;

    if-eqz v1, :cond_f

    .line 37
    iget-boolean v1, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v1, :cond_d

    .line 38
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v3, Ljava/lang/StringBuffer;

    invoke-direct {v3, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v14}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, " has a sem pred"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    goto :goto_6

    .line 39
    :cond_f
    invoke-virtual {v0, v4}, Lantlr/LLkAnalyzer;->altUsesWildcardDefault(Lantlr/Alternative;)Z

    move-result v1

    if-eqz v1, :cond_10

    goto :goto_6

    .line 40
    :cond_10
    iget-boolean v1, v9, Lantlr/AlternativeBlock;->warnWhenFollowAmbig:Z

    if-nez v1, :cond_11

    .line 41
    iget-object v1, v3, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    instance-of v1, v1, Lantlr/BlockEndElement;

    if-nez v1, :cond_d

    .line 42
    iget-object v1, v4, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    instance-of v1, v1, Lantlr/BlockEndElement;

    if-nez v1, :cond_d

    .line 43
    :cond_11
    iget-boolean v1, v9, Lantlr/AlternativeBlock;->generateAmbigWarnings:Z

    if-eqz v1, :cond_d

    .line 44
    iget-boolean v1, v9, Lantlr/AlternativeBlock;->greedySet:Z

    if-eqz v1, :cond_13

    iget-boolean v1, v9, Lantlr/AlternativeBlock;->greedy:Z

    if-eqz v1, :cond_13

    .line 45
    iget-object v1, v3, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    instance-of v2, v1, Lantlr/BlockEndElement;

    if-eqz v2, :cond_12

    .line 46
    iget-object v2, v4, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    instance-of v2, v2, Lantlr/BlockEndElement;

    if-eqz v2, :cond_d

    .line 47
    :cond_12
    iget-object v2, v4, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    instance-of v2, v2, Lantlr/BlockEndElement;

    if-eqz v2, :cond_13

    .line 48
    instance-of v1, v1, Lantlr/BlockEndElement;

    if-eqz v1, :cond_d

    .line 49
    :cond_13
    iget-object v1, v0, Lantlr/LLkAnalyzer;->tool:Lantlr/Tool;

    iget-object v1, v1, Lantlr/Tool;->errorHandler:Lantlr/ToolErrorHandler;

    .line 50
    iget-object v2, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    .line 51
    iget-boolean v4, v0, Lantlr/LLkAnalyzer;->lexicalAnalysis:Z

    .line 52
    iget v5, v2, Lantlr/Grammar;->maxk:I

    move-object/from16 v3, p1

    move v7, v14

    move v12, v8

    .line 53
    invoke-interface/range {v1 .. v8}, Lantlr/ToolErrorHandler;->warnAltAmbiguity(Lantlr/Grammar;Lantlr/AlternativeBlock;ZI[Lantlr/Lookahead;II)V

    :goto_7
    const/4 v1, 0x0

    goto :goto_8

    :cond_14
    move v12, v8

    .line 54
    iget v1, v3, Lantlr/Alternative;->lookaheadDepth:I

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v1

    iput v1, v3, Lantlr/Alternative;->lookaheadDepth:I

    .line 55
    iget v1, v4, Lantlr/Alternative;->lookaheadDepth:I

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v1

    iput v1, v4, Lantlr/Alternative;->lookaheadDepth:I

    move/from16 v1, v16

    :goto_8
    add-int/lit8 v8, v12, 0x1

    const/4 v12, 0x0

    const/4 v13, 0x1

    goto/16 :goto_1
.end method

.method public deterministic(Lantlr/OneOrMoreBlock;)Z
    .locals 3

    .line 56
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "deterministic(...)+("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 57
    :cond_0
    iget-object v0, p0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    .line 58
    iput-object p1, p0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    .line 59
    invoke-virtual {p0, p1}, Lantlr/LLkAnalyzer;->deterministic(Lantlr/AlternativeBlock;)Z

    move-result v1

    .line 60
    invoke-virtual {p0, p1}, Lantlr/LLkAnalyzer;->deterministicImpliedPath(Lantlr/BlockWithImpliedExitPath;)Z

    move-result p1

    .line 61
    iput-object v0, p0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    if-eqz p1, :cond_1

    if-eqz v1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public deterministic(Lantlr/ZeroOrMoreBlock;)Z
    .locals 3

    .line 62
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "deterministic(...)*("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 63
    :cond_0
    iget-object v0, p0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    .line 64
    iput-object p1, p0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    .line 65
    invoke-virtual {p0, p1}, Lantlr/LLkAnalyzer;->deterministic(Lantlr/AlternativeBlock;)Z

    move-result v1

    .line 66
    invoke-virtual {p0, p1}, Lantlr/LLkAnalyzer;->deterministicImpliedPath(Lantlr/BlockWithImpliedExitPath;)Z

    move-result p1

    .line 67
    iput-object v0, p0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    if-eqz p1, :cond_1

    if-eqz v1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public deterministicImpliedPath(Lantlr/BlockWithImpliedExitPath;)Z
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    invoke-virtual/range {p1 .. p1}, Lantlr/AlternativeBlock;->getAlternatives()Lantlr/collections/impl/Vector;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lantlr/collections/impl/Vector;->size()I

    .line 10
    .line 11
    .line 12
    move-result v9

    .line 13
    iget-object v1, v0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    .line 14
    .line 15
    const/4 v2, -0x1

    .line 16
    iput v2, v1, Lantlr/AlternativeBlock;->altj:I

    .line 17
    .line 18
    iget-boolean v1, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    .line 19
    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 23
    .line 24
    const-string v2, "deterministicImpliedPath"

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    const/4 v11, 0x1

    .line 30
    const/4 v1, 0x1

    .line 31
    const/4 v12, 0x0

    .line 32
    :goto_0
    if-lt v12, v9, :cond_1

    .line 33
    .line 34
    return v1

    .line 35
    :cond_1
    invoke-virtual {v8, v12}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    iget-object v3, v2, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 40
    .line 41
    instance-of v3, v3, Lantlr/BlockEndElement;

    .line 42
    .line 43
    if-eqz v3, :cond_2

    .line 44
    .line 45
    iget-object v3, v0, Lantlr/LLkAnalyzer;->tool:Lantlr/Tool;

    .line 46
    .line 47
    iget-object v4, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    .line 48
    .line 49
    invoke-virtual {v4}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarElement;->getLine()I

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarElement;->getColumn()I

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    const-string v7, "empty alternative makes no sense in (...)* or (...)+"

    .line 62
    .line 63
    invoke-virtual {v3, v7, v4, v5, v6}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 64
    .line 65
    .line 66
    :cond_2
    iget-object v3, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    .line 67
    .line 68
    iget v3, v3, Lantlr/Grammar;->maxk:I

    .line 69
    .line 70
    add-int/2addr v3, v11

    .line 71
    new-array v6, v3, [Lantlr/Lookahead;

    .line 72
    .line 73
    const/4 v3, 0x1

    .line 74
    :cond_3
    iget-boolean v4, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    .line 75
    .line 76
    if-eqz v4, :cond_4

    .line 77
    .line 78
    sget-object v4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 79
    .line 80
    new-instance v5, Ljava/lang/StringBuffer;

    .line 81
    .line 82
    const-string v7, "checking depth "

    .line 83
    .line 84
    invoke-direct {v5, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v5, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 88
    .line 89
    .line 90
    const-string v7, "<="

    .line 91
    .line 92
    invoke-virtual {v5, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 93
    .line 94
    .line 95
    iget-object v7, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    .line 96
    .line 97
    iget v7, v7, Lantlr/Grammar;->maxk:I

    .line 98
    .line 99
    invoke-virtual {v5, v7}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    invoke-virtual {v4, v5}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    :cond_4
    iget-object v4, v8, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    .line 110
    .line 111
    invoke-virtual {v4, v3}, Lantlr/GrammarElement;->look(I)Lantlr/Lookahead;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    iget-object v5, v8, Lantlr/BlockWithImpliedExitPath;->exitCache:[Lantlr/Lookahead;

    .line 116
    .line 117
    aput-object v4, v5, v3

    .line 118
    .line 119
    iget-object v5, v0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    .line 120
    .line 121
    iput v12, v5, Lantlr/AlternativeBlock;->alti:I

    .line 122
    .line 123
    invoke-direct {v0, v8, v12, v3}, Lantlr/LLkAnalyzer;->getAltLookahead(Lantlr/AlternativeBlock;II)Lantlr/Lookahead;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    iget-boolean v7, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    .line 128
    .line 129
    const-string v13, ","

    .line 130
    .line 131
    if-eqz v7, :cond_5

    .line 132
    .line 133
    sget-object v7, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 134
    .line 135
    new-instance v14, Ljava/lang/StringBuffer;

    .line 136
    .line 137
    const-string v15, "follow is "

    .line 138
    .line 139
    invoke-direct {v14, v15}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    iget-object v15, v0, Lantlr/LLkAnalyzer;->charFormatter:Lantlr/CharFormatter;

    .line 143
    .line 144
    iget-object v10, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    .line 145
    .line 146
    invoke-virtual {v4, v13, v15, v10}, Lantlr/Lookahead;->toString(Ljava/lang/String;Lantlr/CharFormatter;Lantlr/Grammar;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v10

    .line 150
    invoke-virtual {v14, v10}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v14}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v10

    .line 157
    invoke-virtual {v7, v10}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    :cond_5
    iget-boolean v7, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    .line 161
    .line 162
    if-eqz v7, :cond_6

    .line 163
    .line 164
    sget-object v7, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 165
    .line 166
    new-instance v10, Ljava/lang/StringBuffer;

    .line 167
    .line 168
    const-string v14, "p is "

    .line 169
    .line 170
    invoke-direct {v10, v14}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    iget-object v14, v0, Lantlr/LLkAnalyzer;->charFormatter:Lantlr/CharFormatter;

    .line 174
    .line 175
    iget-object v15, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    .line 176
    .line 177
    invoke-virtual {v5, v13, v14, v15}, Lantlr/Lookahead;->toString(Ljava/lang/String;Lantlr/CharFormatter;Lantlr/Grammar;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v13

    .line 181
    invoke-virtual {v10, v13}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v10}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v10

    .line 188
    invoke-virtual {v7, v10}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    :cond_6
    invoke-virtual {v4, v5}, Lantlr/Lookahead;->intersection(Lantlr/Lookahead;)Lantlr/Lookahead;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    aput-object v4, v6, v3

    .line 196
    .line 197
    iget-boolean v4, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    .line 198
    .line 199
    if-eqz v4, :cond_7

    .line 200
    .line 201
    sget-object v4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 202
    .line 203
    new-instance v5, Ljava/lang/StringBuffer;

    .line 204
    .line 205
    const-string v7, "intersection at depth "

    .line 206
    .line 207
    invoke-direct {v5, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v5, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 211
    .line 212
    .line 213
    const-string v7, " is "

    .line 214
    .line 215
    invoke-virtual {v5, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 216
    .line 217
    .line 218
    aget-object v7, v6, v3

    .line 219
    .line 220
    invoke-virtual {v5, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 221
    .line 222
    .line 223
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    invoke-virtual {v4, v5}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    :cond_7
    aget-object v4, v6, v3

    .line 231
    .line 232
    invoke-virtual {v4}, Lantlr/Lookahead;->nil()Z

    .line 233
    .line 234
    .line 235
    move-result v4

    .line 236
    if-nez v4, :cond_8

    .line 237
    .line 238
    add-int/lit8 v3, v3, 0x1

    .line 239
    .line 240
    const/4 v4, 0x1

    .line 241
    goto :goto_1

    .line 242
    :cond_8
    const/4 v4, 0x0

    .line 243
    :goto_1
    if-eqz v4, :cond_9

    .line 244
    .line 245
    iget-object v5, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    .line 246
    .line 247
    iget v5, v5, Lantlr/Grammar;->maxk:I

    .line 248
    .line 249
    if-le v3, v5, :cond_3

    .line 250
    .line 251
    :cond_9
    if-eqz v4, :cond_e

    .line 252
    .line 253
    const v1, 0x7fffffff

    .line 254
    .line 255
    .line 256
    iput v1, v2, Lantlr/Alternative;->lookaheadDepth:I

    .line 257
    .line 258
    iput v1, v8, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    .line 259
    .line 260
    iget-object v1, v0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    .line 261
    .line 262
    iget v1, v1, Lantlr/AlternativeBlock;->alti:I

    .line 263
    .line 264
    invoke-virtual {v8, v1}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    iget-boolean v2, v8, Lantlr/AlternativeBlock;->warnWhenFollowAmbig:Z

    .line 269
    .line 270
    if-eqz v2, :cond_d

    .line 271
    .line 272
    iget-boolean v2, v8, Lantlr/AlternativeBlock;->generateAmbigWarnings:Z

    .line 273
    .line 274
    if-eqz v2, :cond_d

    .line 275
    .line 276
    iget-boolean v2, v8, Lantlr/AlternativeBlock;->greedy:Z

    .line 277
    .line 278
    if-eqz v2, :cond_a

    .line 279
    .line 280
    iget-boolean v3, v8, Lantlr/AlternativeBlock;->greedySet:Z

    .line 281
    .line 282
    if-eqz v3, :cond_a

    .line 283
    .line 284
    iget-object v3, v1, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 285
    .line 286
    instance-of v3, v3, Lantlr/BlockEndElement;

    .line 287
    .line 288
    if-nez v3, :cond_a

    .line 289
    .line 290
    iget-boolean v1, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    .line 291
    .line 292
    if-eqz v1, :cond_d

    .line 293
    .line 294
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 295
    .line 296
    const-string v2, "greedy loop"

    .line 297
    .line 298
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    goto :goto_2

    .line 302
    :cond_a
    if-nez v2, :cond_c

    .line 303
    .line 304
    iget-object v1, v1, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 305
    .line 306
    instance-of v1, v1, Lantlr/BlockEndElement;

    .line 307
    .line 308
    if-nez v1, :cond_c

    .line 309
    .line 310
    iget-boolean v1, v0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    .line 311
    .line 312
    if-eqz v1, :cond_b

    .line 313
    .line 314
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 315
    .line 316
    const-string v2, "nongreedy loop"

    .line 317
    .line 318
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    :cond_b
    iget-object v1, v8, Lantlr/BlockWithImpliedExitPath;->exitCache:[Lantlr/Lookahead;

    .line 322
    .line 323
    iget-object v2, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    .line 324
    .line 325
    iget v2, v2, Lantlr/Grammar;->maxk:I

    .line 326
    .line 327
    invoke-static {v1, v2}, Lantlr/LLkAnalyzer;->lookaheadEquivForApproxAndFullAnalysis([Lantlr/Lookahead;I)Z

    .line 328
    .line 329
    .line 330
    move-result v1

    .line 331
    if-nez v1, :cond_d

    .line 332
    .line 333
    iget-object v1, v0, Lantlr/LLkAnalyzer;->tool:Lantlr/Tool;

    .line 334
    .line 335
    const-string v2, "\tto limitations of linear approximate lookahead (first k-1 sets"

    .line 336
    .line 337
    const-string v3, "\tin lookahead not singleton)."

    .line 338
    .line 339
    const-string v4, "nongreedy block may exit incorrectly due"

    .line 340
    .line 341
    filled-new-array {v4, v2, v3}, [Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v2

    .line 345
    iget-object v3, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    .line 346
    .line 347
    invoke-virtual {v3}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object v3

    .line 351
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarElement;->getLine()I

    .line 352
    .line 353
    .line 354
    move-result v4

    .line 355
    invoke-virtual/range {p1 .. p1}, Lantlr/GrammarElement;->getColumn()I

    .line 356
    .line 357
    .line 358
    move-result v5

    .line 359
    invoke-virtual {v1, v2, v3, v4, v5}, Lantlr/Tool;->warning([Ljava/lang/String;Ljava/lang/String;II)V

    .line 360
    .line 361
    .line 362
    goto :goto_2

    .line 363
    :cond_c
    iget-object v1, v0, Lantlr/LLkAnalyzer;->tool:Lantlr/Tool;

    .line 364
    .line 365
    iget-object v1, v1, Lantlr/Tool;->errorHandler:Lantlr/ToolErrorHandler;

    .line 366
    .line 367
    iget-object v2, v0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    .line 368
    .line 369
    iget-boolean v4, v0, Lantlr/LLkAnalyzer;->lexicalAnalysis:Z

    .line 370
    .line 371
    iget v5, v2, Lantlr/Grammar;->maxk:I

    .line 372
    .line 373
    move-object/from16 v3, p1

    .line 374
    .line 375
    move v7, v12

    .line 376
    invoke-interface/range {v1 .. v7}, Lantlr/ToolErrorHandler;->warnAltExitAmbiguity(Lantlr/Grammar;Lantlr/BlockWithImpliedExitPath;ZI[Lantlr/Lookahead;I)V

    .line 377
    .line 378
    .line 379
    :cond_d
    :goto_2
    const/4 v1, 0x0

    .line 380
    goto :goto_3

    .line 381
    :cond_e
    iget v4, v2, Lantlr/Alternative;->lookaheadDepth:I

    .line 382
    .line 383
    invoke-static {v4, v3}, Ljava/lang/Math;->max(II)I

    .line 384
    .line 385
    .line 386
    move-result v4

    .line 387
    iput v4, v2, Lantlr/Alternative;->lookaheadDepth:I

    .line 388
    .line 389
    iget v2, v8, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    .line 390
    .line 391
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 392
    .line 393
    .line 394
    move-result v2

    .line 395
    iput v2, v8, Lantlr/BlockWithImpliedExitPath;->exitLookaheadDepth:I

    .line 396
    .line 397
    :goto_3
    add-int/lit8 v12, v12, 0x1

    .line 398
    .line 399
    goto/16 :goto_0
.end method

.method public look(ILantlr/ActionElement;)Lantlr/Lookahead;
    .locals 3

    .line 1
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "lookAction("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, ","

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 2
    :cond_0
    iget-object p2, p2, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    invoke-virtual {p2, p1}, Lantlr/GrammarElement;->look(I)Lantlr/Lookahead;

    move-result-object p1

    return-object p1
.end method

.method public look(ILantlr/AlternativeBlock;)Lantlr/Lookahead;
    .locals 8

    .line 3
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "lookAltBlk("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, ","

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 4
    :cond_0
    iget-object v0, p0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    .line 5
    iput-object p2, p0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    .line 6
    new-instance v1, Lantlr/Lookahead;

    invoke-direct {v1}, Lantlr/Lookahead;-><init>()V

    const/4 v2, 0x0

    const/4 v3, 0x0

    .line 7
    :goto_0
    iget-object v4, p2, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    invoke-virtual {v4}, Lantlr/collections/impl/Vector;->size()I

    move-result v4

    if-lt v3, v4, :cond_4

    const/4 v3, 0x1

    if-ne p1, v3, :cond_3

    .line 8
    iget-boolean p1, p2, Lantlr/AlternativeBlock;->not:Z

    if-eqz p1, :cond_3

    iget-boolean p1, p0, Lantlr/LLkAnalyzer;->lexicalAnalysis:Z

    invoke-virtual {p0, p2, p1}, Lantlr/LLkAnalyzer;->subruleCanBeInverted(Lantlr/AlternativeBlock;Z)Z

    move-result p1

    if-eqz p1, :cond_3

    .line 9
    iget-boolean p1, p0, Lantlr/LLkAnalyzer;->lexicalAnalysis:Z

    if-eqz p1, :cond_2

    .line 10
    iget-object p1, p0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    check-cast p1, Lantlr/LexerGrammar;

    iget-object p1, p1, Lantlr/LexerGrammar;->charVocabulary:Lantlr/collections/impl/BitSet;

    invoke-virtual {p1}, Lantlr/collections/impl/BitSet;->clone()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lantlr/collections/impl/BitSet;

    .line 11
    iget-object p2, v1, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    invoke-virtual {p2}, Lantlr/collections/impl/BitSet;->toArray()[I

    move-result-object p2

    .line 12
    :goto_1
    array-length v3, p2

    if-lt v2, v3, :cond_1

    .line 13
    iput-object p1, v1, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    goto :goto_2

    .line 14
    :cond_1
    aget v3, p2, v2

    invoke-virtual {p1, v3}, Lantlr/collections/impl/BitSet;->remove(I)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    .line 15
    :cond_2
    iget-object p1, v1, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    iget-object p2, p0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    iget-object p2, p2, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {p2}, Lantlr/TokenManager;->maxTokenType()I

    move-result p2

    const/4 v2, 0x4

    invoke-virtual {p1, v2, p2}, Lantlr/collections/impl/BitSet;->notInPlace(II)V

    .line 16
    :cond_3
    :goto_2
    iput-object v0, p0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    return-object v1

    .line 17
    :cond_4
    iget-boolean v4, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    const-string v5, "alt "

    if-eqz v4, :cond_5

    sget-object v4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v6, Ljava/lang/StringBuffer;

    invoke-direct {v6, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v7, " of "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 18
    :cond_5
    iget-object v4, p0, Lantlr/LLkAnalyzer;->currentBlock:Lantlr/AlternativeBlock;

    iput v3, v4, Lantlr/AlternativeBlock;->analysisAlt:I

    .line 19
    invoke-virtual {p2, v3}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    move-result-object v4

    .line 20
    iget-object v6, v4, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 21
    iget-boolean v7, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v7, :cond_6

    .line 22
    iget-object v4, v4, Lantlr/Alternative;->tail:Lantlr/AlternativeElement;

    if-ne v6, v4, :cond_6

    .line 23
    sget-object v4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v7, Ljava/lang/StringBuffer;

    invoke-direct {v7, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v3}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v5, " is empty"

    invoke-virtual {v7, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 24
    :cond_6
    invoke-virtual {v6, p1}, Lantlr/GrammarElement;->look(I)Lantlr/Lookahead;

    move-result-object v4

    .line 25
    invoke-virtual {v1, v4}, Lantlr/Lookahead;->combineWith(Lantlr/Lookahead;)V

    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_0
.end method

.method public look(ILantlr/BlockEndElement;)Lantlr/Lookahead;
    .locals 3

    .line 26
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "lookBlockEnd("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, ", "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v2, p2, Lantlr/BlockEndElement;->block:Lantlr/AlternativeBlock;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, "); lock is "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v2, p2, Lantlr/BlockEndElement;->lock:[Z

    aget-boolean v2, v2, p1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Z)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 27
    :cond_0
    iget-object v0, p2, Lantlr/BlockEndElement;->lock:[Z

    aget-boolean v1, v0, p1

    if-eqz v1, :cond_1

    .line 28
    new-instance p1, Lantlr/Lookahead;

    invoke-direct {p1}, Lantlr/Lookahead;-><init>()V

    return-object p1

    .line 29
    :cond_1
    iget-object v1, p2, Lantlr/BlockEndElement;->block:Lantlr/AlternativeBlock;

    instance-of v2, v1, Lantlr/ZeroOrMoreBlock;

    if-nez v2, :cond_3

    .line 30
    instance-of v2, v1, Lantlr/OneOrMoreBlock;

    if-eqz v2, :cond_2

    goto :goto_0

    .line 31
    :cond_2
    new-instance v0, Lantlr/Lookahead;

    invoke-direct {v0}, Lantlr/Lookahead;-><init>()V

    goto :goto_1

    :cond_3
    :goto_0
    const/4 v2, 0x1

    .line 32
    aput-boolean v2, v0, p1

    .line 33
    invoke-virtual {p0, p1, v1}, Lantlr/LLkAnalyzer;->look(ILantlr/AlternativeBlock;)Lantlr/Lookahead;

    move-result-object v0

    .line 34
    iget-object v1, p2, Lantlr/BlockEndElement;->lock:[Z

    const/4 v2, 0x0

    aput-boolean v2, v1, p1

    .line 35
    :goto_1
    iget-object p2, p2, Lantlr/BlockEndElement;->block:Lantlr/AlternativeBlock;

    instance-of v1, p2, Lantlr/TreeElement;

    if-eqz v1, :cond_4

    const/4 p1, 0x3

    .line 36
    invoke-static {p1}, Lantlr/Lookahead;->of(I)Lantlr/Lookahead;

    move-result-object p1

    invoke-virtual {v0, p1}, Lantlr/Lookahead;->combineWith(Lantlr/Lookahead;)V

    goto :goto_2

    .line 37
    :cond_4
    instance-of v1, p2, Lantlr/SynPredBlock;

    if-eqz v1, :cond_5

    .line 38
    invoke-virtual {v0}, Lantlr/Lookahead;->setEpsilon()V

    goto :goto_2

    .line 39
    :cond_5
    iget-object p2, p2, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    invoke-virtual {p2, p1}, Lantlr/GrammarElement;->look(I)Lantlr/Lookahead;

    move-result-object p1

    .line 40
    invoke-virtual {v0, p1}, Lantlr/Lookahead;->combineWith(Lantlr/Lookahead;)V

    :goto_2
    return-object v0
.end method

.method public look(ILantlr/CharLiteralElement;)Lantlr/Lookahead;
    .locals 3

    .line 41
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "lookCharLiteral("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, ","

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    :cond_0
    const/4 v0, 0x1

    if-le p1, v0, :cond_1

    .line 42
    iget-object p2, p2, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    sub-int/2addr p1, v0

    invoke-virtual {p2, p1}, Lantlr/GrammarElement;->look(I)Lantlr/Lookahead;

    move-result-object p1

    return-object p1

    .line 43
    :cond_1
    iget-boolean p1, p0, Lantlr/LLkAnalyzer;->lexicalAnalysis:Z

    if-eqz p1, :cond_5

    .line 44
    iget-boolean p1, p2, Lantlr/GrammarAtom;->not:Z

    if-eqz p1, :cond_4

    .line 45
    iget-object p1, p0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    check-cast p1, Lantlr/LexerGrammar;

    iget-object p1, p1, Lantlr/LexerGrammar;->charVocabulary:Lantlr/collections/impl/BitSet;

    invoke-virtual {p1}, Lantlr/collections/impl/BitSet;->clone()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lantlr/collections/impl/BitSet;

    .line 46
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v0, :cond_2

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "charVocab is "

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lantlr/collections/impl/BitSet;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 47
    :cond_2
    invoke-direct {p0, p1, p2}, Lantlr/LLkAnalyzer;->removeCompetingPredictionSets(Lantlr/collections/impl/BitSet;Lantlr/AlternativeElement;)V

    .line 48
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v0, :cond_3

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "charVocab after removal of prior alt lookahead "

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lantlr/collections/impl/BitSet;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 49
    :cond_3
    invoke-virtual {p2}, Lantlr/GrammarAtom;->getType()I

    move-result p2

    invoke-virtual {p1, p2}, Lantlr/collections/impl/BitSet;->clear(I)V

    .line 50
    new-instance p2, Lantlr/Lookahead;

    invoke-direct {p2, p1}, Lantlr/Lookahead;-><init>(Lantlr/collections/impl/BitSet;)V

    return-object p2

    .line 51
    :cond_4
    invoke-virtual {p2}, Lantlr/GrammarAtom;->getType()I

    move-result p1

    invoke-static {p1}, Lantlr/Lookahead;->of(I)Lantlr/Lookahead;

    move-result-object p1

    return-object p1

    .line 52
    :cond_5
    iget-object p1, p0, Lantlr/LLkAnalyzer;->tool:Lantlr/Tool;

    const-string v0, "Character literal reference found in parser"

    invoke-virtual {p1, v0}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 53
    invoke-virtual {p2}, Lantlr/GrammarAtom;->getType()I

    move-result p1

    invoke-static {p1}, Lantlr/Lookahead;->of(I)Lantlr/Lookahead;

    move-result-object p1

    return-object p1
.end method

.method public look(ILantlr/CharRangeElement;)Lantlr/Lookahead;
    .locals 3

    .line 54
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "lookCharRange("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, ","

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    :cond_0
    const/4 v0, 0x1

    if-le p1, v0, :cond_1

    .line 55
    iget-object p2, p2, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    sub-int/2addr p1, v0

    invoke-virtual {p2, p1}, Lantlr/GrammarElement;->look(I)Lantlr/Lookahead;

    move-result-object p1

    return-object p1

    .line 56
    :cond_1
    iget-char p1, p2, Lantlr/CharRangeElement;->begin:C

    invoke-static {p1}, Lantlr/collections/impl/BitSet;->of(I)Lantlr/collections/impl/BitSet;

    move-result-object p1

    .line 57
    iget-char v1, p2, Lantlr/CharRangeElement;->begin:C

    add-int/2addr v1, v0

    :goto_0
    iget-char v0, p2, Lantlr/CharRangeElement;->end:C

    if-le v1, v0, :cond_2

    .line 58
    new-instance p2, Lantlr/Lookahead;

    invoke-direct {p2, p1}, Lantlr/Lookahead;-><init>(Lantlr/collections/impl/BitSet;)V

    return-object p2

    .line 59
    :cond_2
    invoke-virtual {p1, v1}, Lantlr/collections/impl/BitSet;->add(I)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0
.end method

.method public look(ILantlr/GrammarAtom;)Lantlr/Lookahead;
    .locals 3

    .line 60
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "look("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, ","

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, "["

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p2}, Lantlr/GrammarAtom;->getType()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, "])"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 61
    :cond_0
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->lexicalAnalysis:Z

    if-eqz v0, :cond_1

    .line 62
    iget-object v0, p0, Lantlr/LLkAnalyzer;->tool:Lantlr/Tool;

    const-string v1, "token reference found in lexer"

    invoke-virtual {v0, v1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    :cond_1
    const/4 v0, 0x1

    if-le p1, v0, :cond_2

    .line 63
    iget-object p2, p2, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    sub-int/2addr p1, v0

    invoke-virtual {p2, p1}, Lantlr/GrammarElement;->look(I)Lantlr/Lookahead;

    move-result-object p1

    return-object p1

    .line 64
    :cond_2
    invoke-virtual {p2}, Lantlr/GrammarAtom;->getType()I

    move-result p1

    invoke-static {p1}, Lantlr/Lookahead;->of(I)Lantlr/Lookahead;

    move-result-object p1

    .line 65
    iget-boolean v0, p2, Lantlr/GrammarAtom;->not:Z

    if-eqz v0, :cond_3

    .line 66
    iget-object v0, p0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    iget-object v0, v0, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v0}, Lantlr/TokenManager;->maxTokenType()I

    move-result v0

    .line 67
    iget-object v1, p1, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    const/4 v2, 0x4

    invoke-virtual {v1, v2, v0}, Lantlr/collections/impl/BitSet;->notInPlace(II)V

    .line 68
    iget-object v0, p1, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    invoke-direct {p0, v0, p2}, Lantlr/LLkAnalyzer;->removeCompetingPredictionSets(Lantlr/collections/impl/BitSet;Lantlr/AlternativeElement;)V

    :cond_3
    return-object p1
.end method

.method public look(ILantlr/OneOrMoreBlock;)Lantlr/Lookahead;
    .locals 3

    .line 69
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "look+"

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, ","

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 70
    :cond_0
    invoke-virtual {p0, p1, p2}, Lantlr/LLkAnalyzer;->look(ILantlr/AlternativeBlock;)Lantlr/Lookahead;

    move-result-object p1

    return-object p1
.end method

.method public look(ILantlr/RuleBlock;)Lantlr/Lookahead;
    .locals 3

    .line 71
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "lookRuleBlk("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, ","

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 72
    :cond_0
    invoke-virtual {p0, p1, p2}, Lantlr/LLkAnalyzer;->look(ILantlr/AlternativeBlock;)Lantlr/Lookahead;

    move-result-object p1

    return-object p1
.end method

.method public look(ILantlr/RuleEndElement;)Lantlr/Lookahead;
    .locals 3

    .line 73
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v0, :cond_0

    .line 74
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "lookRuleBlockEnd("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, "); noFOLLOW="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 75
    iget-boolean v2, p2, Lantlr/RuleEndElement;->noFOLLOW:Z

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Z)Ljava/lang/StringBuffer;

    const-string v2, "; lock is "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v2, p2, Lantlr/BlockEndElement;->lock:[Z

    aget-boolean v2, v2, p1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Z)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    .line 76
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 77
    :cond_0
    iget-boolean v0, p2, Lantlr/RuleEndElement;->noFOLLOW:Z

    if-eqz v0, :cond_1

    .line 78
    new-instance p2, Lantlr/Lookahead;

    invoke-direct {p2}, Lantlr/Lookahead;-><init>()V

    .line 79
    invoke-virtual {p2}, Lantlr/Lookahead;->setEpsilon()V

    .line 80
    invoke-static {p1}, Lantlr/collections/impl/BitSet;->of(I)Lantlr/collections/impl/BitSet;

    move-result-object p1

    iput-object p1, p2, Lantlr/Lookahead;->epsilonDepth:Lantlr/collections/impl/BitSet;

    return-object p2

    .line 81
    :cond_1
    invoke-virtual {p0, p1, p2}, Lantlr/LLkAnalyzer;->FOLLOW(ILantlr/RuleEndElement;)Lantlr/Lookahead;

    move-result-object p1

    return-object p1
.end method

.method public look(ILantlr/RuleRefElement;)Lantlr/Lookahead;
    .locals 6

    .line 82
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "lookRuleRef("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, ","

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 83
    :cond_0
    iget-object v0, p0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    iget-object v1, p2, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lantlr/Grammar;->getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;

    move-result-object v0

    check-cast v0, Lantlr/RuleSymbol;

    if-eqz v0, :cond_7

    .line 84
    iget-boolean v1, v0, Lantlr/RuleSymbol;->defined:Z

    if-nez v1, :cond_1

    goto/16 :goto_2

    .line 85
    :cond_1
    invoke-virtual {v0}, Lantlr/RuleSymbol;->getBlock()Lantlr/RuleBlock;

    move-result-object v0

    .line 86
    iget-object v0, v0, Lantlr/RuleBlock;->endNode:Lantlr/RuleEndElement;

    .line 87
    iget-boolean v1, v0, Lantlr/RuleEndElement;->noFOLLOW:Z

    const/4 v2, 0x1

    .line 88
    iput-boolean v2, v0, Lantlr/RuleEndElement;->noFOLLOW:Z

    .line 89
    iget-object v2, p2, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    invoke-virtual {p0, p1, v2}, Lantlr/LLkAnalyzer;->look(ILjava/lang/String;)Lantlr/Lookahead;

    move-result-object v2

    .line 90
    iget-boolean v3, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v3, :cond_2

    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v4, Ljava/lang/StringBuffer;

    const-string v5, "back from rule ref to "

    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v5, p2, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 91
    :cond_2
    iput-boolean v1, v0, Lantlr/RuleEndElement;->noFOLLOW:Z

    .line 92
    iget-object v0, v2, Lantlr/Lookahead;->cycle:Ljava/lang/String;

    if-eqz v0, :cond_3

    .line 93
    iget-object v0, p0, Lantlr/LLkAnalyzer;->tool:Lantlr/Tool;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v3, "infinite recursion to rule "

    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v3, v2, Lantlr/Lookahead;->cycle:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, " from rule "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 94
    iget-object v3, p2, Lantlr/AlternativeElement;->enclosingRuleName:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v3, p0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    invoke-virtual {v3}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p2}, Lantlr/GrammarElement;->getLine()I

    move-result v4

    invoke-virtual {p2}, Lantlr/GrammarElement;->getColumn()I

    move-result v5

    .line 95
    invoke-virtual {v0, v1, v3, v4, v5}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 96
    :cond_3
    invoke-virtual {v2}, Lantlr/Lookahead;->containsEpsilon()Z

    move-result v0

    if-eqz v0, :cond_6

    .line 97
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v0, :cond_4

    .line 98
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v3, "rule ref to "

    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 99
    iget-object v3, p2, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, " has eps, depth: "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v3, v2, Lantlr/Lookahead;->epsilonDepth:Lantlr/collections/impl/BitSet;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    .line 100
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 101
    :cond_4
    invoke-virtual {v2}, Lantlr/Lookahead;->resetEpsilon()V

    .line 102
    iget-object v0, v2, Lantlr/Lookahead;->epsilonDepth:Lantlr/collections/impl/BitSet;

    invoke-virtual {v0}, Lantlr/collections/impl/BitSet;->toArray()[I

    move-result-object v0

    const/4 v1, 0x0

    .line 103
    iput-object v1, v2, Lantlr/Lookahead;->epsilonDepth:Lantlr/collections/impl/BitSet;

    const/4 v1, 0x0

    .line 104
    :goto_0
    array-length v3, v0

    if-lt v1, v3, :cond_5

    goto :goto_1

    .line 105
    :cond_5
    aget v3, v0, v1

    sub-int v3, p1, v3

    sub-int v3, p1, v3

    .line 106
    iget-object v4, p2, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    invoke-virtual {v4, v3}, Lantlr/GrammarElement;->look(I)Lantlr/Lookahead;

    move-result-object v3

    .line 107
    invoke-virtual {v2, v3}, Lantlr/Lookahead;->combineWith(Lantlr/Lookahead;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_6
    :goto_1
    return-object v2

    .line 108
    :cond_7
    :goto_2
    iget-object p1, p0, Lantlr/LLkAnalyzer;->tool:Lantlr/Tool;

    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "no definition of rule "

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v1, p2, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2}, Lantlr/GrammarElement;->getLine()I

    move-result v2

    invoke-virtual {p2}, Lantlr/GrammarElement;->getColumn()I

    move-result p2

    invoke-virtual {p1, v0, v1, v2, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 109
    new-instance p1, Lantlr/Lookahead;

    invoke-direct {p1}, Lantlr/Lookahead;-><init>()V

    return-object p1
.end method

.method public look(ILantlr/StringLiteralElement;)Lantlr/Lookahead;
    .locals 3

    .line 110
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "lookStringLiteral("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, ","

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 111
    :cond_0
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->lexicalAnalysis:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    .line 112
    iget-object v0, p2, Lantlr/StringLiteralElement;->processedAtomText:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-le p1, v0, :cond_1

    .line 113
    iget-object v0, p2, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    iget-object p2, p2, Lantlr/StringLiteralElement;->processedAtomText:Ljava/lang/String;

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p2

    sub-int/2addr p1, p2

    invoke-virtual {v0, p1}, Lantlr/GrammarElement;->look(I)Lantlr/Lookahead;

    move-result-object p1

    return-object p1

    .line 114
    :cond_1
    iget-object p2, p2, Lantlr/StringLiteralElement;->processedAtomText:Ljava/lang/String;

    sub-int/2addr p1, v1

    invoke-virtual {p2, p1}, Ljava/lang/String;->charAt(I)C

    move-result p1

    invoke-static {p1}, Lantlr/Lookahead;->of(I)Lantlr/Lookahead;

    move-result-object p1

    return-object p1

    :cond_2
    if-le p1, v1, :cond_3

    .line 115
    iget-object p2, p2, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    sub-int/2addr p1, v1

    invoke-virtual {p2, p1}, Lantlr/GrammarElement;->look(I)Lantlr/Lookahead;

    move-result-object p1

    return-object p1

    .line 116
    :cond_3
    invoke-virtual {p2}, Lantlr/GrammarAtom;->getType()I

    move-result p1

    invoke-static {p1}, Lantlr/Lookahead;->of(I)Lantlr/Lookahead;

    move-result-object p1

    .line 117
    iget-boolean p2, p2, Lantlr/GrammarAtom;->not:Z

    if-eqz p2, :cond_4

    .line 118
    iget-object p2, p0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    iget-object p2, p2, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {p2}, Lantlr/TokenManager;->maxTokenType()I

    move-result p2

    .line 119
    iget-object v0, p1, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    const/4 v1, 0x4

    invoke-virtual {v0, v1, p2}, Lantlr/collections/impl/BitSet;->notInPlace(II)V

    :cond_4
    return-object p1
.end method

.method public look(ILantlr/SynPredBlock;)Lantlr/Lookahead;
    .locals 3

    .line 120
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "look=>("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, ","

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 121
    :cond_0
    iget-object p2, p2, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    invoke-virtual {p2, p1}, Lantlr/GrammarElement;->look(I)Lantlr/Lookahead;

    move-result-object p1

    return-object p1
.end method

.method public look(ILantlr/TokenRangeElement;)Lantlr/Lookahead;
    .locals 3

    .line 122
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "lookTokenRange("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, ","

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    :cond_0
    const/4 v0, 0x1

    if-le p1, v0, :cond_1

    .line 123
    iget-object p2, p2, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    sub-int/2addr p1, v0

    invoke-virtual {p2, p1}, Lantlr/GrammarElement;->look(I)Lantlr/Lookahead;

    move-result-object p1

    return-object p1

    .line 124
    :cond_1
    iget p1, p2, Lantlr/TokenRangeElement;->begin:I

    invoke-static {p1}, Lantlr/collections/impl/BitSet;->of(I)Lantlr/collections/impl/BitSet;

    move-result-object p1

    .line 125
    iget v1, p2, Lantlr/TokenRangeElement;->begin:I

    add-int/2addr v1, v0

    :goto_0
    iget v0, p2, Lantlr/TokenRangeElement;->end:I

    if-le v1, v0, :cond_2

    .line 126
    new-instance p2, Lantlr/Lookahead;

    invoke-direct {p2, p1}, Lantlr/Lookahead;-><init>(Lantlr/collections/impl/BitSet;)V

    return-object p2

    .line 127
    :cond_2
    invoke-virtual {p1, v1}, Lantlr/collections/impl/BitSet;->add(I)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0
.end method

.method public look(ILantlr/TreeElement;)Lantlr/Lookahead;
    .locals 3

    .line 128
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v0, :cond_0

    .line 129
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "look("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, ","

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v2, p2, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, "["

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    iget-object v2, p2, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    invoke-virtual {v2}, Lantlr/GrammarAtom;->getType()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, "])"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    :cond_0
    const/4 v0, 0x1

    if-le p1, v0, :cond_1

    .line 130
    iget-object p2, p2, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    sub-int/2addr p1, v0

    invoke-virtual {p2, p1}, Lantlr/GrammarElement;->look(I)Lantlr/Lookahead;

    move-result-object p1

    return-object p1

    .line 131
    :cond_1
    iget-object p1, p2, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    instance-of v1, p1, Lantlr/WildcardElement;

    if-eqz v1, :cond_2

    .line 132
    invoke-virtual {p1, v0}, Lantlr/GrammarElement;->look(I)Lantlr/Lookahead;

    move-result-object p1

    goto :goto_0

    .line 133
    :cond_2
    invoke-virtual {p1}, Lantlr/GrammarAtom;->getType()I

    move-result p1

    invoke-static {p1}, Lantlr/Lookahead;->of(I)Lantlr/Lookahead;

    move-result-object p1

    .line 134
    iget-object p2, p2, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    iget-boolean p2, p2, Lantlr/GrammarAtom;->not:Z

    if-eqz p2, :cond_3

    .line 135
    iget-object p2, p0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    iget-object p2, p2, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {p2}, Lantlr/TokenManager;->maxTokenType()I

    move-result p2

    .line 136
    iget-object v0, p1, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    const/4 v1, 0x4

    invoke-virtual {v0, v1, p2}, Lantlr/collections/impl/BitSet;->notInPlace(II)V

    :cond_3
    :goto_0
    return-object p1
.end method

.method public look(ILantlr/WildcardElement;)Lantlr/Lookahead;
    .locals 5

    .line 137
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    const-string v1, ","

    const-string v2, "look("

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v3, Ljava/lang/StringBuffer;

    invoke-direct {v3, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v4, ")"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    :cond_0
    const/4 v0, 0x1

    if-le p1, v0, :cond_1

    .line 138
    iget-object p2, p2, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    sub-int/2addr p1, v0

    invoke-virtual {p2, p1}, Lantlr/GrammarElement;->look(I)Lantlr/Lookahead;

    move-result-object p1

    return-object p1

    .line 139
    :cond_1
    iget-boolean v3, p0, Lantlr/LLkAnalyzer;->lexicalAnalysis:Z

    if-eqz v3, :cond_2

    .line 140
    iget-object p1, p0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    check-cast p1, Lantlr/LexerGrammar;

    iget-object p1, p1, Lantlr/LexerGrammar;->charVocabulary:Lantlr/collections/impl/BitSet;

    invoke-virtual {p1}, Lantlr/collections/impl/BitSet;->clone()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lantlr/collections/impl/BitSet;

    goto :goto_0

    .line 141
    :cond_2
    new-instance v3, Lantlr/collections/impl/BitSet;

    invoke-direct {v3, v0}, Lantlr/collections/impl/BitSet;-><init>(I)V

    .line 142
    iget-object v0, p0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    iget-object v0, v0, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {v0}, Lantlr/TokenManager;->maxTokenType()I

    move-result v0

    const/4 v4, 0x4

    .line 143
    invoke-virtual {v3, v4, v0}, Lantlr/collections/impl/BitSet;->notInPlace(II)V

    .line 144
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v0, :cond_3

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v4, Ljava/lang/StringBuffer;

    invoke-direct {v4, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string p1, ") after not: "

    invoke-virtual {v4, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    :cond_3
    move-object p1, v3

    .line 145
    :goto_0
    new-instance p2, Lantlr/Lookahead;

    invoke-direct {p2, p1}, Lantlr/Lookahead;-><init>(Lantlr/collections/impl/BitSet;)V

    return-object p2
.end method

.method public look(ILantlr/ZeroOrMoreBlock;)Lantlr/Lookahead;
    .locals 3

    .line 146
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "look*("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    const-string v2, ","

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 147
    :cond_0
    invoke-virtual {p0, p1, p2}, Lantlr/LLkAnalyzer;->look(ILantlr/AlternativeBlock;)Lantlr/Lookahead;

    move-result-object v0

    .line 148
    iget-object p2, p2, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    invoke-virtual {p2, p1}, Lantlr/GrammarElement;->look(I)Lantlr/Lookahead;

    move-result-object p1

    .line 149
    invoke-virtual {v0, p1}, Lantlr/Lookahead;->combineWith(Lantlr/Lookahead;)V

    return-object v0
.end method

.method public look(ILjava/lang/String;)Lantlr/Lookahead;
    .locals 8

    .line 150
    iget-boolean v0, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    const-string v1, ","

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v2, Ljava/lang/StringBuffer;

    const-string v3, "lookRuleName("

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v3, ")"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 151
    :cond_0
    iget-object v0, p0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    invoke-virtual {v0, p2}, Lantlr/Grammar;->getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;

    move-result-object v0

    check-cast v0, Lantlr/RuleSymbol;

    .line 152
    invoke-virtual {v0}, Lantlr/RuleSymbol;->getBlock()Lantlr/RuleBlock;

    move-result-object v0

    .line 153
    iget-object v2, v0, Lantlr/RuleBlock;->lock:[Z

    aget-boolean v3, v2, p1

    if-eqz v3, :cond_2

    .line 154
    iget-boolean p1, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz p1, :cond_1

    .line 155
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "infinite recursion to rule "

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 156
    :cond_1
    new-instance p1, Lantlr/Lookahead;

    invoke-direct {p1, p2}, Lantlr/Lookahead;-><init>(Ljava/lang/String;)V

    return-object p1

    .line 157
    :cond_2
    iget-object v3, v0, Lantlr/RuleBlock;->cache:[Lantlr/Lookahead;

    aget-object v3, v3, p1

    const-string v4, " cache: "

    const-string v5, " result in FIRST "

    if-eqz v3, :cond_4

    .line 158
    iget-boolean v2, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v2, :cond_3

    .line 159
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v3, Ljava/lang/StringBuffer;

    const-string v6, "found depth "

    invoke-direct {v3, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 160
    iget-object p2, v0, Lantlr/RuleBlock;->cache:[Lantlr/Lookahead;

    aget-object p2, p2, p1

    iget-object v4, p0, Lantlr/LLkAnalyzer;->charFormatter:Lantlr/CharFormatter;

    iget-object v5, p0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    invoke-virtual {p2, v1, v4, v5}, Lantlr/Lookahead;->toString(Ljava/lang/String;Lantlr/CharFormatter;Lantlr/Grammar;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v3, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p2

    .line 161
    invoke-virtual {v2, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 162
    :cond_3
    iget-object p2, v0, Lantlr/RuleBlock;->cache:[Lantlr/Lookahead;

    aget-object p1, p2, p1

    invoke-virtual {p1}, Lantlr/Lookahead;->clone()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lantlr/Lookahead;

    return-object p1

    :cond_4
    const/4 v3, 0x1

    .line 163
    aput-boolean v3, v2, p1

    .line 164
    invoke-virtual {p0, p1, v0}, Lantlr/LLkAnalyzer;->look(ILantlr/RuleBlock;)Lantlr/Lookahead;

    move-result-object v2

    .line 165
    iget-object v3, v0, Lantlr/RuleBlock;->lock:[Z

    const/4 v6, 0x0

    aput-boolean v6, v3, p1

    .line 166
    iget-object v3, v0, Lantlr/RuleBlock;->cache:[Lantlr/Lookahead;

    invoke-virtual {v2}, Lantlr/Lookahead;->clone()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lantlr/Lookahead;

    aput-object v6, v3, p1

    .line 167
    iget-boolean v3, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    if-eqz v3, :cond_5

    .line 168
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v6, Ljava/lang/StringBuffer;

    const-string v7, "saving depth "

    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, p1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 169
    iget-object p2, v0, Lantlr/RuleBlock;->cache:[Lantlr/Lookahead;

    aget-object p1, p2, p1

    iget-object p2, p0, Lantlr/LLkAnalyzer;->charFormatter:Lantlr/CharFormatter;

    iget-object v0, p0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    invoke-virtual {p1, v1, p2, v0}, Lantlr/Lookahead;->toString(Ljava/lang/String;Lantlr/CharFormatter;Lantlr/Grammar;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v6, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    .line 170
    invoke-virtual {v3, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    :cond_5
    return-object v2
.end method

.method public setGrammar(Lantlr/Grammar;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lantlr/LLkAnalyzer;->reset()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, Lantlr/LLkAnalyzer;->grammar:Lantlr/Grammar;

    .line 9
    .line 10
    instance-of v0, p1, Lantlr/LexerGrammar;

    .line 11
    .line 12
    iput-boolean v0, p0, Lantlr/LLkAnalyzer;->lexicalAnalysis:Z

    .line 13
    .line 14
    iget-boolean p1, p1, Lantlr/Grammar;->analyzerDebug:Z

    .line 15
    .line 16
    iput-boolean p1, p0, Lantlr/LLkAnalyzer;->DEBUG_ANALYZER:Z

    .line 17
    .line 18
    return-void
.end method

.method public subruleCanBeInverted(Lantlr/AlternativeBlock;Z)Z
    .locals 5

    .line 1
    instance-of v0, p1, Lantlr/ZeroOrMoreBlock;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_6

    .line 5
    .line 6
    instance-of v0, p1, Lantlr/OneOrMoreBlock;

    .line 7
    .line 8
    if-nez v0, :cond_6

    .line 9
    .line 10
    instance-of v0, p1, Lantlr/SynPredBlock;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    iget-object v0, p1, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    .line 16
    .line 17
    invoke-virtual {v0}, Lantlr/collections/impl/Vector;->size()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    return v1

    .line 24
    :cond_1
    const/4 v0, 0x0

    .line 25
    :goto_0
    iget-object v2, p1, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    .line 26
    .line 27
    invoke-virtual {v2}, Lantlr/collections/impl/Vector;->size()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    const/4 v3, 0x1

    .line 32
    if-lt v0, v2, :cond_2

    .line 33
    .line 34
    return v3

    .line 35
    :cond_2
    invoke-virtual {p1, v0}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    iget-object v4, v2, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 40
    .line 41
    if-nez v4, :cond_6

    .line 42
    .line 43
    iget-object v4, v2, Lantlr/Alternative;->semPred:Ljava/lang/String;

    .line 44
    .line 45
    if-nez v4, :cond_6

    .line 46
    .line 47
    iget-object v4, v2, Lantlr/Alternative;->exceptionSpec:Lantlr/ExceptionSpec;

    .line 48
    .line 49
    if-eqz v4, :cond_3

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_3
    iget-object v2, v2, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 53
    .line 54
    instance-of v4, v2, Lantlr/CharLiteralElement;

    .line 55
    .line 56
    if-nez v4, :cond_4

    .line 57
    .line 58
    instance-of v4, v2, Lantlr/TokenRefElement;

    .line 59
    .line 60
    if-nez v4, :cond_4

    .line 61
    .line 62
    instance-of v4, v2, Lantlr/CharRangeElement;

    .line 63
    .line 64
    if-nez v4, :cond_4

    .line 65
    .line 66
    instance-of v4, v2, Lantlr/TokenRangeElement;

    .line 67
    .line 68
    if-nez v4, :cond_4

    .line 69
    .line 70
    instance-of v4, v2, Lantlr/StringLiteralElement;

    .line 71
    .line 72
    if-eqz v4, :cond_6

    .line 73
    .line 74
    if-nez p2, :cond_6

    .line 75
    .line 76
    :cond_4
    iget-object v4, v2, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    .line 77
    .line 78
    instance-of v4, v4, Lantlr/BlockEndElement;

    .line 79
    .line 80
    if-eqz v4, :cond_6

    .line 81
    .line 82
    invoke-virtual {v2}, Lantlr/AlternativeElement;->getAutoGenType()I

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    if-eq v2, v3, :cond_5

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_5
    add-int/lit8 v0, v0, 0x1

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_6
    :goto_1
    return v1
.end method
