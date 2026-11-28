.class Lantlr/LexerGrammar;
.super Lantlr/Grammar;
.source "SourceFile"


# instance fields
.field protected caseSensitive:Z

.field protected caseSensitiveLiterals:Z

.field protected charVocabulary:Lantlr/collections/impl/BitSet;

.field protected filterMode:Z

.field protected filterRule:Ljava/lang/String;

.field protected testLiterals:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Lantlr/Tool;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lantlr/Grammar;-><init>(Ljava/lang/String;Lantlr/Tool;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lantlr/LexerGrammar;->testLiterals:Z

    .line 6
    .line 7
    iput-boolean p1, p0, Lantlr/LexerGrammar;->caseSensitiveLiterals:Z

    .line 8
    .line 9
    iput-boolean p1, p0, Lantlr/LexerGrammar;->caseSensitive:Z

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    iput-boolean p1, p0, Lantlr/LexerGrammar;->filterMode:Z

    .line 13
    .line 14
    const/4 p2, 0x0

    .line 15
    iput-object p2, p0, Lantlr/LexerGrammar;->filterRule:Ljava/lang/String;

    .line 16
    .line 17
    new-instance p2, Lantlr/collections/impl/BitSet;

    .line 18
    .line 19
    invoke-direct {p2}, Lantlr/collections/impl/BitSet;-><init>()V

    .line 20
    .line 21
    .line 22
    const/4 p3, 0x0

    .line 23
    :goto_0
    const/16 v0, 0x7f

    .line 24
    .line 25
    if-le p3, v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0, p2}, Lantlr/LexerGrammar;->setCharVocabulary(Lantlr/collections/impl/BitSet;)V

    .line 28
    .line 29
    .line 30
    iput-boolean p1, p0, Lantlr/Grammar;->defaultErrorHandler:Z

    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    invoke-virtual {p2, p3}, Lantlr/collections/impl/BitSet;->add(I)V

    .line 34
    .line 35
    .line 36
    add-int/lit8 p3, p3, 0x1

    .line 37
    .line 38
    goto :goto_0
.end method


# virtual methods
.method public generate()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/Grammar;->generator:Lantlr/CodeGenerator;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lantlr/CodeGenerator;->gen(Lantlr/LexerGrammar;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getSuperClass()Ljava/lang/String;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/Grammar;->debuggingOutput:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "debug.DebuggingCharScanner"

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    const-string v0, "CharScanner"

    .line 9
    .line 10
    return-object v0
.end method

.method public getTestLiterals()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/LexerGrammar;->testLiterals:Z

    .line 2
    .line 3
    return v0
.end method

.method public processArguments([Ljava/lang/String;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p1

    .line 3
    if-lt v0, v1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    aget-object v1, p1, v0

    .line 7
    .line 8
    const-string v2, "-trace"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    iput-boolean v2, p0, Lantlr/Grammar;->traceRules:Z

    .line 18
    .line 19
    iget-object v1, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Lantlr/Tool;->setArgOK(I)V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    aget-object v1, p1, v0

    .line 26
    .line 27
    const-string v3, "-traceLexer"

    .line 28
    .line 29
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    iput-boolean v2, p0, Lantlr/Grammar;->traceRules:Z

    .line 36
    .line 37
    iget-object v1, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Lantlr/Tool;->setArgOK(I)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    aget-object v1, p1, v0

    .line 44
    .line 45
    const-string v3, "-debug"

    .line 46
    .line 47
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_3

    .line 52
    .line 53
    iput-boolean v2, p0, Lantlr/Grammar;->debuggingOutput:Z

    .line 54
    .line 55
    iget-object v1, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Lantlr/Tool;->setArgOK(I)V

    .line 58
    .line 59
    .line 60
    :cond_3
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 61
    .line 62
    goto :goto_0
.end method

.method public setCharVocabulary(Lantlr/collections/impl/BitSet;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/LexerGrammar;->charVocabulary:Lantlr/collections/impl/BitSet;

    .line 2
    .line 3
    return-void
.end method

.method public setOption(Ljava/lang/String;Lantlr/Token;)Z
    .locals 6

    .line 1
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "buildAST"

    .line 6
    .line 7
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 15
    .line 16
    invoke-virtual {p0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    const-string v3, "buildAST option is not valid for lexer"

    .line 29
    .line 30
    invoke-virtual {p1, v3, v0, v1, p2}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 31
    .line 32
    .line 33
    return v2

    .line 34
    :cond_0
    const-string v1, "testLiterals"

    .line 35
    .line 36
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    const-string v3, "false"

    .line 41
    .line 42
    const-string v4, "true"

    .line 43
    .line 44
    const/4 v5, 0x0

    .line 45
    if-eqz v1, :cond_3

    .line 46
    .line 47
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_1

    .line 52
    .line 53
    iput-boolean v2, p0, Lantlr/LexerGrammar;->testLiterals:Z

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_2

    .line 61
    .line 62
    iput-boolean v5, p0, Lantlr/LexerGrammar;->testLiterals:Z

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    iget-object p1, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 66
    .line 67
    invoke-virtual {p0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    const-string v3, "testLiterals option must be true or false"

    .line 80
    .line 81
    invoke-virtual {p1, v3, v0, v1, p2}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 82
    .line 83
    .line 84
    :goto_0
    return v2

    .line 85
    :cond_3
    const-string v1, "interactive"

    .line 86
    .line 87
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    if-eqz v1, :cond_6

    .line 92
    .line 93
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-eqz p1, :cond_4

    .line 98
    .line 99
    iput-boolean v2, p0, Lantlr/Grammar;->interactive:Z

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_4
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    if-eqz p1, :cond_5

    .line 107
    .line 108
    iput-boolean v5, p0, Lantlr/Grammar;->interactive:Z

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_5
    iget-object p1, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 112
    .line 113
    invoke-virtual {p0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 122
    .line 123
    .line 124
    move-result p2

    .line 125
    const-string v3, "interactive option must be true or false"

    .line 126
    .line 127
    invoke-virtual {p1, v3, v0, v1, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 128
    .line 129
    .line 130
    :goto_1
    return v2

    .line 131
    :cond_6
    const-string v1, "caseSensitive"

    .line 132
    .line 133
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    if-eqz v1, :cond_9

    .line 138
    .line 139
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    if-eqz p1, :cond_7

    .line 144
    .line 145
    iput-boolean v2, p0, Lantlr/LexerGrammar;->caseSensitive:Z

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_7
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    if-eqz p1, :cond_8

    .line 153
    .line 154
    iput-boolean v5, p0, Lantlr/LexerGrammar;->caseSensitive:Z

    .line 155
    .line 156
    goto :goto_2

    .line 157
    :cond_8
    iget-object p1, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 158
    .line 159
    invoke-virtual {p0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 168
    .line 169
    .line 170
    move-result p2

    .line 171
    const-string v3, "caseSensitive option must be true or false"

    .line 172
    .line 173
    invoke-virtual {p1, v3, v0, v1, p2}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 174
    .line 175
    .line 176
    :goto_2
    return v2

    .line 177
    :cond_9
    const-string v1, "caseSensitiveLiterals"

    .line 178
    .line 179
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    if-eqz v1, :cond_c

    .line 184
    .line 185
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result p1

    .line 189
    if-eqz p1, :cond_a

    .line 190
    .line 191
    iput-boolean v2, p0, Lantlr/LexerGrammar;->caseSensitiveLiterals:Z

    .line 192
    .line 193
    goto :goto_3

    .line 194
    :cond_a
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result p1

    .line 198
    if-eqz p1, :cond_b

    .line 199
    .line 200
    iput-boolean v5, p0, Lantlr/LexerGrammar;->caseSensitiveLiterals:Z

    .line 201
    .line 202
    goto :goto_3

    .line 203
    :cond_b
    iget-object p1, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 204
    .line 205
    invoke-virtual {p0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 214
    .line 215
    .line 216
    move-result p2

    .line 217
    const-string v3, "caseSensitiveLiterals option must be true or false"

    .line 218
    .line 219
    invoke-virtual {p1, v3, v0, v1, p2}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 220
    .line 221
    .line 222
    :goto_3
    return v2

    .line 223
    :cond_c
    const-string v1, "filter"

    .line 224
    .line 225
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v1

    .line 229
    if-eqz v1, :cond_10

    .line 230
    .line 231
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result p1

    .line 235
    if-eqz p1, :cond_d

    .line 236
    .line 237
    iput-boolean v2, p0, Lantlr/LexerGrammar;->filterMode:Z

    .line 238
    .line 239
    goto :goto_4

    .line 240
    :cond_d
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result p1

    .line 244
    if-eqz p1, :cond_e

    .line 245
    .line 246
    iput-boolean v5, p0, Lantlr/LexerGrammar;->filterMode:Z

    .line 247
    .line 248
    goto :goto_4

    .line 249
    :cond_e
    invoke-virtual {p2}, Lantlr/Token;->getType()I

    .line 250
    .line 251
    .line 252
    move-result p1

    .line 253
    const/16 v1, 0x18

    .line 254
    .line 255
    if-ne p1, v1, :cond_f

    .line 256
    .line 257
    iput-boolean v2, p0, Lantlr/LexerGrammar;->filterMode:Z

    .line 258
    .line 259
    iput-object v0, p0, Lantlr/LexerGrammar;->filterRule:Ljava/lang/String;

    .line 260
    .line 261
    goto :goto_4

    .line 262
    :cond_f
    iget-object p1, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 263
    .line 264
    invoke-virtual {p0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 269
    .line 270
    .line 271
    move-result v1

    .line 272
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 273
    .line 274
    .line 275
    move-result p2

    .line 276
    const-string v3, "filter option must be true, false, or a lexer rule name"

    .line 277
    .line 278
    invoke-virtual {p1, v3, v0, v1, p2}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 279
    .line 280
    .line 281
    :goto_4
    return v2

    .line 282
    :cond_10
    const-string v0, "longestPossible"

    .line 283
    .line 284
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    move-result v0

    .line 288
    if-eqz v0, :cond_11

    .line 289
    .line 290
    iget-object p1, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 291
    .line 292
    invoke-virtual {p0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 297
    .line 298
    .line 299
    move-result v1

    .line 300
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 301
    .line 302
    .line 303
    move-result p2

    .line 304
    const-string v3, "longestPossible option has been deprecated; ignoring it..."

    .line 305
    .line 306
    invoke-virtual {p1, v3, v0, v1, p2}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 307
    .line 308
    .line 309
    return v2

    .line 310
    :cond_11
    const-string v0, "className"

    .line 311
    .line 312
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    move-result v0

    .line 316
    if-eqz v0, :cond_12

    .line 317
    .line 318
    invoke-super {p0, p1, p2}, Lantlr/Grammar;->setOption(Ljava/lang/String;Lantlr/Token;)Z

    .line 319
    .line 320
    .line 321
    return v2

    .line 322
    :cond_12
    invoke-super {p0, p1, p2}, Lantlr/Grammar;->setOption(Ljava/lang/String;Lantlr/Token;)Z

    .line 323
    .line 324
    .line 325
    move-result v0

    .line 326
    if-eqz v0, :cond_13

    .line 327
    .line 328
    return v2

    .line 329
    :cond_13
    iget-object v0, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 330
    .line 331
    new-instance v1, Ljava/lang/StringBuffer;

    .line 332
    .line 333
    const-string v2, "Invalid option: "

    .line 334
    .line 335
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 339
    .line 340
    .line 341
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object p1

    .line 345
    invoke-virtual {p0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v1

    .line 349
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 350
    .line 351
    .line 352
    move-result v2

    .line 353
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 354
    .line 355
    .line 356
    move-result p2

    .line 357
    invoke-virtual {v0, p1, v1, v2, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 358
    .line 359
    .line 360
    return v5
.end method
