.class Lantlr/preprocessor/Grammar;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected alreadyExpanded:Z

.field protected antlrTool:Lantlr/Tool;

.field protected exportVocab:Ljava/lang/String;

.field protected fileName:Ljava/lang/String;

.field protected hier:Lantlr/preprocessor/Hierarchy;

.field protected importVocab:Ljava/lang/String;

.field protected memberAction:Ljava/lang/String;

.field protected name:Ljava/lang/String;

.field protected options:Lantlr/collections/impl/IndexedVector;

.field protected preambleAction:Ljava/lang/String;

.field protected predefined:Z

.field protected rules:Lantlr/collections/impl/IndexedVector;

.field protected specifiedVocabulary:Z

.field protected superClass:Ljava/lang/String;

.field protected superGrammar:Ljava/lang/String;

.field protected tokenSection:Ljava/lang/String;

.field protected type:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lantlr/Tool;Ljava/lang/String;Ljava/lang/String;Lantlr/collections/impl/IndexedVector;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lantlr/preprocessor/Grammar;->predefined:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lantlr/preprocessor/Grammar;->alreadyExpanded:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lantlr/preprocessor/Grammar;->specifiedVocabulary:Z

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lantlr/preprocessor/Grammar;->superClass:Ljava/lang/String;

    .line 13
    .line 14
    iput-object v0, p0, Lantlr/preprocessor/Grammar;->importVocab:Ljava/lang/String;

    .line 15
    .line 16
    iput-object v0, p0, Lantlr/preprocessor/Grammar;->exportVocab:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p2, p0, Lantlr/preprocessor/Grammar;->name:Ljava/lang/String;

    .line 19
    .line 20
    iput-object p3, p0, Lantlr/preprocessor/Grammar;->superGrammar:Ljava/lang/String;

    .line 21
    .line 22
    iput-object p4, p0, Lantlr/preprocessor/Grammar;->rules:Lantlr/collections/impl/IndexedVector;

    .line 23
    .line 24
    iput-object p1, p0, Lantlr/preprocessor/Grammar;->antlrTool:Lantlr/Tool;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public addOption(Lantlr/preprocessor/Option;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/Grammar;->options:Lantlr/collections/impl/IndexedVector;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lantlr/collections/impl/IndexedVector;

    .line 6
    .line 7
    invoke-direct {v0}, Lantlr/collections/impl/IndexedVector;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lantlr/preprocessor/Grammar;->options:Lantlr/collections/impl/IndexedVector;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lantlr/preprocessor/Grammar;->options:Lantlr/collections/impl/IndexedVector;

    .line 13
    .line 14
    invoke-virtual {p1}, Lantlr/preprocessor/Option;->getName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1, p1}, Lantlr/collections/impl/IndexedVector;->appendElement(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public addRule(Lantlr/preprocessor/Rule;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/Grammar;->rules:Lantlr/collections/impl/IndexedVector;

    .line 2
    .line 3
    invoke-virtual {p1}, Lantlr/preprocessor/Rule;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1, p1}, Lantlr/collections/impl/IndexedVector;->appendElement(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public expandInPlace()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lantlr/preprocessor/Grammar;->alreadyExpanded:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Lantlr/preprocessor/Grammar;->getSuperGrammar()Lantlr/preprocessor/Grammar;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    iget-object v1, p0, Lantlr/preprocessor/Grammar;->exportVocab:Ljava/lang/String;

    .line 14
    .line 15
    if-nez v1, :cond_2

    .line 16
    .line 17
    invoke-virtual {p0}, Lantlr/preprocessor/Grammar;->getName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iput-object v1, p0, Lantlr/preprocessor/Grammar;->exportVocab:Ljava/lang/String;

    .line 22
    .line 23
    :cond_2
    invoke-virtual {v0}, Lantlr/preprocessor/Grammar;->isPredefined()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_3

    .line 28
    .line 29
    return-void

    .line 30
    :cond_3
    invoke-virtual {v0}, Lantlr/preprocessor/Grammar;->expandInPlace()V

    .line 31
    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    iput-boolean v1, p0, Lantlr/preprocessor/Grammar;->alreadyExpanded:Z

    .line 35
    .line 36
    iget-object v2, p0, Lantlr/preprocessor/Grammar;->hier:Lantlr/preprocessor/Hierarchy;

    .line 37
    .line 38
    invoke-virtual {p0}, Lantlr/preprocessor/Grammar;->getFileName()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v2, v3}, Lantlr/preprocessor/Hierarchy;->getFile(Ljava/lang/String;)Lantlr/preprocessor/GrammarFile;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v2, v1}, Lantlr/preprocessor/GrammarFile;->setExpanded(Z)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Lantlr/preprocessor/Grammar;->getRules()Lantlr/collections/impl/IndexedVector;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v1}, Lantlr/collections/impl/IndexedVector;->elements()Ljava/util/Enumeration;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    :goto_0
    invoke-interface {v1}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-nez v2, :cond_9

    .line 62
    .line 63
    invoke-virtual {v0}, Lantlr/preprocessor/Grammar;->getOptions()Lantlr/collections/impl/IndexedVector;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    if-eqz v1, :cond_5

    .line 68
    .line 69
    invoke-virtual {v1}, Lantlr/collections/impl/IndexedVector;->elements()Ljava/util/Enumeration;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    :goto_1
    invoke-interface {v1}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    if-nez v2, :cond_4

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_4
    invoke-interface {v1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    check-cast v2, Lantlr/preprocessor/Option;

    .line 85
    .line 86
    invoke-virtual {p0, v2, v0}, Lantlr/preprocessor/Grammar;->inherit(Lantlr/preprocessor/Option;Lantlr/preprocessor/Grammar;)V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_5
    :goto_2
    iget-object v1, p0, Lantlr/preprocessor/Grammar;->options:Lantlr/collections/impl/IndexedVector;

    .line 91
    .line 92
    const-string v2, "importVocab"

    .line 93
    .line 94
    if-eqz v1, :cond_6

    .line 95
    .line 96
    invoke-virtual {v1, v2}, Lantlr/collections/impl/IndexedVector;->getElement(Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    if-eqz v1, :cond_7

    .line 101
    .line 102
    :cond_6
    iget-object v1, p0, Lantlr/preprocessor/Grammar;->options:Lantlr/collections/impl/IndexedVector;

    .line 103
    .line 104
    if-nez v1, :cond_8

    .line 105
    .line 106
    :cond_7
    new-instance v1, Lantlr/preprocessor/Option;

    .line 107
    .line 108
    new-instance v3, Ljava/lang/StringBuffer;

    .line 109
    .line 110
    iget-object v4, v0, Lantlr/preprocessor/Grammar;->exportVocab:Ljava/lang/String;

    .line 111
    .line 112
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    const-string v4, ";"

    .line 120
    .line 121
    invoke-virtual {v3, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    invoke-direct {v1, v2, v3, p0}, Lantlr/preprocessor/Option;-><init>(Ljava/lang/String;Ljava/lang/String;Lantlr/preprocessor/Grammar;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p0, v1}, Lantlr/preprocessor/Grammar;->addOption(Lantlr/preprocessor/Option;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0}, Lantlr/preprocessor/Grammar;->getFileName()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    iget-object v2, p0, Lantlr/preprocessor/Grammar;->antlrTool:Lantlr/Tool;

    .line 139
    .line 140
    invoke-virtual {v2, v1}, Lantlr/Tool;->pathToFile(Ljava/lang/String;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    new-instance v2, Ljava/lang/StringBuffer;

    .line 145
    .line 146
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    iget-object v3, v0, Lantlr/preprocessor/Grammar;->exportVocab:Ljava/lang/String;

    .line 154
    .line 155
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 156
    .line 157
    .line 158
    sget-object v3, Lantlr/CodeGenerator;->TokenTypesFileSuffix:Ljava/lang/String;

    .line 159
    .line 160
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 161
    .line 162
    .line 163
    sget-object v3, Lantlr/CodeGenerator;->TokenTypesFileExt:Ljava/lang/String;

    .line 164
    .line 165
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 166
    .line 167
    .line 168
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    iget-object v3, p0, Lantlr/preprocessor/Grammar;->antlrTool:Lantlr/Tool;

    .line 173
    .line 174
    invoke-virtual {v3, v2}, Lantlr/Tool;->fileMinusPath(Ljava/lang/String;)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    new-instance v4, Ljava/lang/StringBuffer;

    .line 179
    .line 180
    const-string v5, "."

    .line 181
    .line 182
    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    const-string v5, "file.separator"

    .line 186
    .line 187
    invoke-static {v5}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    if-nez v1, :cond_8

    .line 203
    .line 204
    :try_start_0
    iget-object v1, p0, Lantlr/preprocessor/Grammar;->antlrTool:Lantlr/Tool;

    .line 205
    .line 206
    invoke-virtual {v1, v2, v3}, Lantlr/Tool;->copyFile(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 207
    .line 208
    .line 209
    goto :goto_3

    .line 210
    :catch_0
    iget-object v0, p0, Lantlr/preprocessor/Grammar;->antlrTool:Lantlr/Tool;

    .line 211
    .line 212
    new-instance v1, Ljava/lang/StringBuffer;

    .line 213
    .line 214
    const-string v3, "cannot find/copy importVocab file "

    .line 215
    .line 216
    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 220
    .line 221
    .line 222
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    invoke-virtual {v0, v1}, Lantlr/Tool;->toolError(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    return-void

    .line 230
    :cond_8
    :goto_3
    iget-object v1, v0, Lantlr/preprocessor/Grammar;->memberAction:Ljava/lang/String;

    .line 231
    .line 232
    invoke-virtual {p0, v1, v0}, Lantlr/preprocessor/Grammar;->inherit(Ljava/lang/String;Lantlr/preprocessor/Grammar;)V

    .line 233
    .line 234
    .line 235
    return-void

    .line 236
    :cond_9
    invoke-interface {v1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    check-cast v2, Lantlr/preprocessor/Rule;

    .line 241
    .line 242
    invoke-virtual {p0, v2, v0}, Lantlr/preprocessor/Grammar;->inherit(Lantlr/preprocessor/Rule;Lantlr/preprocessor/Grammar;)V

    .line 243
    .line 244
    .line 245
    goto/16 :goto_0
.end method

.method public getFileName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/Grammar;->fileName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/Grammar;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOptions()Lantlr/collections/impl/IndexedVector;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/Grammar;->options:Lantlr/collections/impl/IndexedVector;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRules()Lantlr/collections/impl/IndexedVector;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/Grammar;->rules:Lantlr/collections/impl/IndexedVector;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSuperGrammar()Lantlr/preprocessor/Grammar;
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/Grammar;->superGrammar:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    iget-object v1, p0, Lantlr/preprocessor/Grammar;->hier:Lantlr/preprocessor/Hierarchy;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Lantlr/preprocessor/Hierarchy;->getGrammar(Ljava/lang/String;)Lantlr/preprocessor/Grammar;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public getSuperGrammarName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/Grammar;->superGrammar:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/Grammar;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public inherit(Lantlr/preprocessor/Option;Lantlr/preprocessor/Grammar;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lantlr/preprocessor/Option;->getName()Ljava/lang/String;

    move-result-object p2

    const-string v0, "importVocab"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_2

    .line 2
    invoke-virtual {p1}, Lantlr/preprocessor/Option;->getName()Ljava/lang/String;

    move-result-object p2

    const-string v0, "exportVocab"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    goto :goto_1

    .line 3
    :cond_0
    iget-object p2, p0, Lantlr/preprocessor/Grammar;->options:Lantlr/collections/impl/IndexedVector;

    if-eqz p2, :cond_1

    .line 4
    invoke-virtual {p1}, Lantlr/preprocessor/Option;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Lantlr/collections/impl/IndexedVector;->getElement(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lantlr/preprocessor/Option;

    goto :goto_0

    :cond_1
    const/4 p2, 0x0

    :goto_0
    if-nez p2, :cond_2

    .line 5
    invoke-virtual {p0, p1}, Lantlr/preprocessor/Grammar;->addOption(Lantlr/preprocessor/Option;)V

    :cond_2
    :goto_1
    return-void
.end method

.method public inherit(Lantlr/preprocessor/Rule;Lantlr/preprocessor/Grammar;)V
    .locals 4

    .line 6
    iget-object v0, p0, Lantlr/preprocessor/Grammar;->rules:Lantlr/collections/impl/IndexedVector;

    invoke-virtual {p1}, Lantlr/preprocessor/Rule;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lantlr/collections/impl/IndexedVector;->getElement(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lantlr/preprocessor/Rule;

    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0, p1}, Lantlr/preprocessor/Rule;->sameSignature(Lantlr/preprocessor/Rule;)Z

    move-result p1

    if-nez p1, :cond_1

    .line 8
    iget-object p1, p0, Lantlr/preprocessor/Grammar;->antlrTool:Lantlr/Tool;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "rule "

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Lantlr/preprocessor/Grammar;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, "."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Lantlr/preprocessor/Rule;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 9
    const-string v3, " has different signature than "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 10
    invoke-virtual {p2}, Lantlr/preprocessor/Grammar;->getName()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Lantlr/preprocessor/Rule;->getName()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p2

    .line 11
    invoke-virtual {p1, p2}, Lantlr/Tool;->warning(Ljava/lang/String;)V

    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0, p1}, Lantlr/preprocessor/Grammar;->addRule(Lantlr/preprocessor/Rule;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public inherit(Ljava/lang/String;Lantlr/preprocessor/Grammar;)V
    .locals 0

    .line 13
    iget-object p2, p0, Lantlr/preprocessor/Grammar;->memberAction:Ljava/lang/String;

    if-eqz p2, :cond_0

    return-void

    :cond_0
    if-eqz p1, :cond_1

    .line 14
    iput-object p1, p0, Lantlr/preprocessor/Grammar;->memberAction:Ljava/lang/String;

    :cond_1
    return-void
.end method

.method public isPredefined()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/preprocessor/Grammar;->predefined:Z

    .line 2
    .line 3
    return v0
.end method

.method public setFileName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/preprocessor/Grammar;->fileName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setHierarchy(Lantlr/preprocessor/Hierarchy;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/preprocessor/Grammar;->hier:Lantlr/preprocessor/Hierarchy;

    .line 2
    .line 3
    return-void
.end method

.method public setMemberAction(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/preprocessor/Grammar;->memberAction:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setOptions(Lantlr/collections/impl/IndexedVector;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/preprocessor/Grammar;->options:Lantlr/collections/impl/IndexedVector;

    .line 2
    .line 3
    return-void
.end method

.method public setPreambleAction(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/preprocessor/Grammar;->preambleAction:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPredefined(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lantlr/preprocessor/Grammar;->predefined:Z

    .line 2
    .line 3
    return-void
.end method

.method public setTokenSection(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/preprocessor/Grammar;->tokenSection:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/preprocessor/Grammar;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    const/16 v1, 0x2710

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(I)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lantlr/preprocessor/Grammar;->preambleAction:Ljava/lang/String;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v1, p0, Lantlr/preprocessor/Grammar;->superGrammar:Ljava/lang/String;

    .line 16
    .line 17
    const-string v2, ";"

    .line 18
    .line 19
    const-string v3, "class "

    .line 20
    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    new-instance v0, Ljava/lang/StringBuffer;

    .line 24
    .line 25
    invoke-direct {v0, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lantlr/preprocessor/Grammar;->name:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0

    .line 41
    :cond_1
    iget-object v1, p0, Lantlr/preprocessor/Grammar;->superClass:Ljava/lang/String;

    .line 42
    .line 43
    const-string v4, " extends "

    .line 44
    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    new-instance v1, Ljava/lang/StringBuffer;

    .line 48
    .line 49
    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    iget-object v3, p0, Lantlr/preprocessor/Grammar;->name:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 58
    .line 59
    .line 60
    iget-object v3, p0, Lantlr/preprocessor/Grammar;->superClass:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    new-instance v1, Ljava/lang/StringBuffer;

    .line 77
    .line 78
    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iget-object v3, p0, Lantlr/preprocessor/Grammar;->name:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 87
    .line 88
    .line 89
    iget-object v3, p0, Lantlr/preprocessor/Grammar;->type:Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 102
    .line 103
    .line 104
    :goto_0
    new-instance v1, Ljava/lang/StringBuffer;

    .line 105
    .line 106
    const-string v2, "line.separator"

    .line 107
    .line 108
    invoke-static {v2}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-static {v2}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 131
    .line 132
    .line 133
    iget-object v1, p0, Lantlr/preprocessor/Grammar;->options:Lantlr/collections/impl/IndexedVector;

    .line 134
    .line 135
    if-eqz v1, :cond_3

    .line 136
    .line 137
    invoke-static {v1}, Lantlr/preprocessor/Hierarchy;->optionsToString(Lantlr/collections/impl/IndexedVector;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 142
    .line 143
    .line 144
    :cond_3
    iget-object v1, p0, Lantlr/preprocessor/Grammar;->tokenSection:Ljava/lang/String;

    .line 145
    .line 146
    if-eqz v1, :cond_4

    .line 147
    .line 148
    new-instance v3, Ljava/lang/StringBuffer;

    .line 149
    .line 150
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-direct {v3, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    const-string v1, "\n"

    .line 158
    .line 159
    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 160
    .line 161
    .line 162
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 167
    .line 168
    .line 169
    :cond_4
    iget-object v1, p0, Lantlr/preprocessor/Grammar;->memberAction:Ljava/lang/String;

    .line 170
    .line 171
    if-eqz v1, :cond_5

    .line 172
    .line 173
    new-instance v3, Ljava/lang/StringBuffer;

    .line 174
    .line 175
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    invoke-direct {v3, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    invoke-static {v2}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 194
    .line 195
    .line 196
    :cond_5
    const/4 v1, 0x0

    .line 197
    :goto_1
    iget-object v3, p0, Lantlr/preprocessor/Grammar;->rules:Lantlr/collections/impl/IndexedVector;

    .line 198
    .line 199
    invoke-virtual {v3}, Lantlr/collections/impl/IndexedVector;->size()I

    .line 200
    .line 201
    .line 202
    move-result v3

    .line 203
    if-lt v1, v3, :cond_6

    .line 204
    .line 205
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    return-object v0

    .line 210
    :cond_6
    iget-object v3, p0, Lantlr/preprocessor/Grammar;->rules:Lantlr/collections/impl/IndexedVector;

    .line 211
    .line 212
    invoke-virtual {v3, v1}, Lantlr/collections/impl/IndexedVector;->elementAt(I)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v3

    .line 216
    check-cast v3, Lantlr/preprocessor/Rule;

    .line 217
    .line 218
    invoke-virtual {p0}, Lantlr/preprocessor/Grammar;->getName()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v4

    .line 222
    iget-object v5, v3, Lantlr/preprocessor/Rule;->enclosingGrammar:Lantlr/preprocessor/Grammar;

    .line 223
    .line 224
    invoke-virtual {v5}, Lantlr/preprocessor/Grammar;->getName()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v5

    .line 228
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v4

    .line 232
    if-nez v4, :cond_7

    .line 233
    .line 234
    new-instance v4, Ljava/lang/StringBuffer;

    .line 235
    .line 236
    const-string v5, "// inherited from grammar "

    .line 237
    .line 238
    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    iget-object v5, v3, Lantlr/preprocessor/Rule;->enclosingGrammar:Lantlr/preprocessor/Grammar;

    .line 242
    .line 243
    invoke-virtual {v5}, Lantlr/preprocessor/Grammar;->getName()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v5

    .line 247
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 248
    .line 249
    .line 250
    invoke-static {v2}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v5

    .line 254
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 255
    .line 256
    .line 257
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v4

    .line 261
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 262
    .line 263
    .line 264
    :cond_7
    new-instance v4, Ljava/lang/StringBuffer;

    .line 265
    .line 266
    invoke-direct {v4}, Ljava/lang/StringBuffer;-><init>()V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 270
    .line 271
    .line 272
    invoke-static {v2}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v3

    .line 276
    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 277
    .line 278
    .line 279
    invoke-static {v2}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v3

    .line 283
    invoke-virtual {v4, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 284
    .line 285
    .line 286
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v3

    .line 290
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 291
    .line 292
    .line 293
    add-int/lit8 v1, v1, 0x1

    .line 294
    .line 295
    goto :goto_1
.end method
