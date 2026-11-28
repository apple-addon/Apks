.class public Lantlr/preprocessor/Tool;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected antlrTool:Lantlr/Tool;

.field protected args:[Ljava/lang/String;

.field protected grammarFileName:Ljava/lang/String;

.field protected grammars:Lantlr/collections/impl/Vector;

.field protected nargs:I

.field protected theHierarchy:Lantlr/preprocessor/Hierarchy;


# direct methods
.method public constructor <init>(Lantlr/Tool;[Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lantlr/preprocessor/Tool;->antlrTool:Lantlr/Tool;

    .line 5
    .line 6
    invoke-direct {p0, p2}, Lantlr/preprocessor/Tool;->processArguments([Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static main([Ljava/lang/String;)V
    .locals 4

    .line 1
    new-instance v0, Lantlr/Tool;

    .line 2
    .line 3
    invoke-direct {v0}, Lantlr/Tool;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lantlr/preprocessor/Tool;

    .line 7
    .line 8
    invoke-direct {v1, v0, p0}, Lantlr/preprocessor/Tool;-><init>(Lantlr/Tool;[Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1}, Lantlr/preprocessor/Tool;->preprocess()Z

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1}, Lantlr/preprocessor/Tool;->preprocessedArgList()[Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const/4 v0, 0x0

    .line 19
    :goto_0
    array-length v1, p0

    .line 20
    if-lt v0, v1, :cond_0

    .line 21
    .line 22
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/io/PrintStream;->println()V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 29
    .line 30
    new-instance v2, Ljava/lang/StringBuffer;

    .line 31
    .line 32
    const-string v3, " "

    .line 33
    .line 34
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    aget-object v3, p0, v0

    .line 38
    .line 39
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    add-int/lit8 v0, v0, 0x1

    .line 50
    .line 51
    goto :goto_0
.end method

.method private processArguments([Ljava/lang/String;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lantlr/preprocessor/Tool;->nargs:I

    .line 3
    .line 4
    array-length v1, p1

    .line 5
    new-array v1, v1, [Ljava/lang/String;

    .line 6
    .line 7
    iput-object v1, p0, Lantlr/preprocessor/Tool;->args:[Ljava/lang/String;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    array-length v2, p1

    .line 11
    if-lt v1, v2, :cond_0

    .line 12
    .line 13
    goto/16 :goto_1

    .line 14
    .line 15
    :cond_0
    aget-object v2, p1, v1

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_1

    .line 22
    .line 23
    iget-object v2, p0, Lantlr/preprocessor/Tool;->antlrTool:Lantlr/Tool;

    .line 24
    .line 25
    const-string v3, "Zero length argument ignoring..."

    .line 26
    .line 27
    invoke-virtual {v2, v3}, Lantlr/Tool;->warning(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_2

    .line 31
    .line 32
    :cond_1
    aget-object v2, p1, v1

    .line 33
    .line 34
    const-string v3, "-glib"

    .line 35
    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_3

    .line 41
    .line 42
    sget-object v2, Ljava/io/File;->separator:Ljava/lang/String;

    .line 43
    .line 44
    const-string v3, "\\"

    .line 45
    .line 46
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_2

    .line 51
    .line 52
    aget-object v2, p1, v1

    .line 53
    .line 54
    const/16 v3, 0x2f

    .line 55
    .line 56
    invoke-virtual {v2, v3}, Ljava/lang/String;->indexOf(I)I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    const/4 v3, -0x1

    .line 61
    if-eq v2, v3, :cond_2

    .line 62
    .line 63
    iget-object v2, p0, Lantlr/preprocessor/Tool;->antlrTool:Lantlr/Tool;

    .line 64
    .line 65
    const-string v3, "-glib cannot deal with \'/\' on a PC: use \'\\\'; ignoring..."

    .line 66
    .line 67
    invoke-virtual {v2, v3}, Lantlr/Tool;->warning(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    goto/16 :goto_2

    .line 71
    .line 72
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 73
    .line 74
    aget-object v2, p1, v1

    .line 75
    .line 76
    const/16 v3, 0x3b

    .line 77
    .line 78
    invoke-static {v2, v3}, Lantlr/Tool;->parseSeparatedList(Ljava/lang/String;C)Lantlr/collections/impl/Vector;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    iput-object v2, p0, Lantlr/preprocessor/Tool;->grammars:Lantlr/collections/impl/Vector;

    .line 83
    .line 84
    goto/16 :goto_2

    .line 85
    .line 86
    :cond_3
    aget-object v2, p1, v1

    .line 87
    .line 88
    const-string v3, "-o"

    .line 89
    .line 90
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-eqz v2, :cond_5

    .line 95
    .line 96
    iget-object v2, p0, Lantlr/preprocessor/Tool;->args:[Ljava/lang/String;

    .line 97
    .line 98
    iget v3, p0, Lantlr/preprocessor/Tool;->nargs:I

    .line 99
    .line 100
    add-int/lit8 v4, v3, 0x1

    .line 101
    .line 102
    iput v4, p0, Lantlr/preprocessor/Tool;->nargs:I

    .line 103
    .line 104
    aget-object v5, p1, v1

    .line 105
    .line 106
    aput-object v5, v2, v3

    .line 107
    .line 108
    add-int/lit8 v5, v1, 0x1

    .line 109
    .line 110
    array-length v6, p1

    .line 111
    if-lt v5, v6, :cond_4

    .line 112
    .line 113
    iget-object v2, p0, Lantlr/preprocessor/Tool;->antlrTool:Lantlr/Tool;

    .line 114
    .line 115
    const-string v3, "missing output directory with -o option; ignoring"

    .line 116
    .line 117
    invoke-virtual {v2, v3}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_4
    add-int/lit8 v3, v3, 0x2

    .line 122
    .line 123
    iput v3, p0, Lantlr/preprocessor/Tool;->nargs:I

    .line 124
    .line 125
    aget-object v1, p1, v5

    .line 126
    .line 127
    aput-object v1, v2, v4

    .line 128
    .line 129
    iget-object v1, p0, Lantlr/preprocessor/Tool;->antlrTool:Lantlr/Tool;

    .line 130
    .line 131
    aget-object v2, p1, v5

    .line 132
    .line 133
    invoke-virtual {v1, v2}, Lantlr/Tool;->setOutputDirectory(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    move v1, v5

    .line 137
    goto :goto_2

    .line 138
    :cond_5
    aget-object v2, p1, v1

    .line 139
    .line 140
    invoke-virtual {v2, v0}, Ljava/lang/String;->charAt(I)C

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    const/16 v3, 0x2d

    .line 145
    .line 146
    if-ne v2, v3, :cond_6

    .line 147
    .line 148
    iget-object v2, p0, Lantlr/preprocessor/Tool;->args:[Ljava/lang/String;

    .line 149
    .line 150
    iget v3, p0, Lantlr/preprocessor/Tool;->nargs:I

    .line 151
    .line 152
    add-int/lit8 v4, v3, 0x1

    .line 153
    .line 154
    iput v4, p0, Lantlr/preprocessor/Tool;->nargs:I

    .line 155
    .line 156
    aget-object v4, p1, v1

    .line 157
    .line 158
    aput-object v4, v2, v3

    .line 159
    .line 160
    goto :goto_2

    .line 161
    :cond_6
    aget-object v2, p1, v1

    .line 162
    .line 163
    iput-object v2, p0, Lantlr/preprocessor/Tool;->grammarFileName:Ljava/lang/String;

    .line 164
    .line 165
    iget-object v2, p0, Lantlr/preprocessor/Tool;->grammars:Lantlr/collections/impl/Vector;

    .line 166
    .line 167
    if-nez v2, :cond_7

    .line 168
    .line 169
    new-instance v2, Lantlr/collections/impl/Vector;

    .line 170
    .line 171
    const/16 v3, 0xa

    .line 172
    .line 173
    invoke-direct {v2, v3}, Lantlr/collections/impl/Vector;-><init>(I)V

    .line 174
    .line 175
    .line 176
    iput-object v2, p0, Lantlr/preprocessor/Tool;->grammars:Lantlr/collections/impl/Vector;

    .line 177
    .line 178
    :cond_7
    iget-object v2, p0, Lantlr/preprocessor/Tool;->grammars:Lantlr/collections/impl/Vector;

    .line 179
    .line 180
    iget-object v3, p0, Lantlr/preprocessor/Tool;->grammarFileName:Ljava/lang/String;

    .line 181
    .line 182
    invoke-virtual {v2, v3}, Lantlr/collections/impl/Vector;->appendElement(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    add-int/lit8 v2, v1, 0x1

    .line 186
    .line 187
    array-length v3, p1

    .line 188
    if-ge v2, v3, :cond_8

    .line 189
    .line 190
    iget-object p1, p0, Lantlr/preprocessor/Tool;->antlrTool:Lantlr/Tool;

    .line 191
    .line 192
    const-string v0, "grammar file must be last; ignoring other arguments..."

    .line 193
    .line 194
    invoke-virtual {p1, v0}, Lantlr/Tool;->warning(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    :goto_1
    return-void

    .line 198
    :cond_8
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 199
    .line 200
    goto/16 :goto_0
.end method


# virtual methods
.method public preprocess()Z
    .locals 6

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/Tool;->grammarFileName:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lantlr/preprocessor/Tool;->antlrTool:Lantlr/Tool;

    .line 7
    .line 8
    const-string v2, "no grammar file specified"

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Lantlr/Tool;->toolError(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    iget-object v0, p0, Lantlr/preprocessor/Tool;->grammars:Lantlr/collections/impl/Vector;

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    new-instance v0, Lantlr/preprocessor/Hierarchy;

    .line 19
    .line 20
    iget-object v2, p0, Lantlr/preprocessor/Tool;->antlrTool:Lantlr/Tool;

    .line 21
    .line 22
    invoke-direct {v0, v2}, Lantlr/preprocessor/Hierarchy;-><init>(Lantlr/Tool;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lantlr/preprocessor/Tool;->theHierarchy:Lantlr/preprocessor/Hierarchy;

    .line 26
    .line 27
    iget-object v0, p0, Lantlr/preprocessor/Tool;->grammars:Lantlr/collections/impl/Vector;

    .line 28
    .line 29
    invoke-virtual {v0}, Lantlr/collections/impl/Vector;->elements()Ljava/util/Enumeration;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    :goto_0
    invoke-interface {v0}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-interface {v0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Ljava/lang/String;

    .line 45
    .line 46
    :try_start_0
    iget-object v3, p0, Lantlr/preprocessor/Tool;->theHierarchy:Lantlr/preprocessor/Hierarchy;

    .line 47
    .line 48
    invoke-virtual {v3, v2}, Lantlr/preprocessor/Hierarchy;->readGrammarFile(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :catch_0
    iget-object v0, p0, Lantlr/preprocessor/Tool;->antlrTool:Lantlr/Tool;

    .line 53
    .line 54
    new-instance v3, Ljava/lang/StringBuffer;

    .line 55
    .line 56
    const-string v4, "file "

    .line 57
    .line 58
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 62
    .line 63
    .line 64
    const-string v2, " not found"

    .line 65
    .line 66
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v0, v2}, Lantlr/Tool;->toolError(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    return v1

    .line 77
    :cond_2
    :goto_1
    iget-object v0, p0, Lantlr/preprocessor/Tool;->theHierarchy:Lantlr/preprocessor/Hierarchy;

    .line 78
    .line 79
    invoke-virtual {v0}, Lantlr/preprocessor/Hierarchy;->verifyThatHierarchyIsComplete()Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-nez v0, :cond_3

    .line 84
    .line 85
    return v1

    .line 86
    :cond_3
    iget-object v0, p0, Lantlr/preprocessor/Tool;->theHierarchy:Lantlr/preprocessor/Hierarchy;

    .line 87
    .line 88
    iget-object v2, p0, Lantlr/preprocessor/Tool;->grammarFileName:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {v0, v2}, Lantlr/preprocessor/Hierarchy;->expandGrammarsInFile(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lantlr/preprocessor/Tool;->theHierarchy:Lantlr/preprocessor/Hierarchy;

    .line 94
    .line 95
    iget-object v2, p0, Lantlr/preprocessor/Tool;->grammarFileName:Ljava/lang/String;

    .line 96
    .line 97
    invoke-virtual {v0, v2}, Lantlr/preprocessor/Hierarchy;->getFile(Ljava/lang/String;)Lantlr/preprocessor/GrammarFile;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    iget-object v2, p0, Lantlr/preprocessor/Tool;->grammarFileName:Ljava/lang/String;

    .line 102
    .line 103
    invoke-virtual {v0, v2}, Lantlr/preprocessor/GrammarFile;->nameForExpandedGrammarFile(Ljava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    iget-object v3, p0, Lantlr/preprocessor/Tool;->grammarFileName:Ljava/lang/String;

    .line 108
    .line 109
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    if-eqz v3, :cond_4

    .line 114
    .line 115
    iget-object v0, p0, Lantlr/preprocessor/Tool;->args:[Ljava/lang/String;

    .line 116
    .line 117
    iget v1, p0, Lantlr/preprocessor/Tool;->nargs:I

    .line 118
    .line 119
    add-int/lit8 v2, v1, 0x1

    .line 120
    .line 121
    iput v2, p0, Lantlr/preprocessor/Tool;->nargs:I

    .line 122
    .line 123
    iget-object v2, p0, Lantlr/preprocessor/Tool;->grammarFileName:Ljava/lang/String;

    .line 124
    .line 125
    aput-object v2, v0, v1

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_4
    :try_start_1
    invoke-virtual {v0}, Lantlr/preprocessor/GrammarFile;->generateExpandedFile()V

    .line 129
    .line 130
    .line 131
    iget-object v0, p0, Lantlr/preprocessor/Tool;->args:[Ljava/lang/String;

    .line 132
    .line 133
    iget v3, p0, Lantlr/preprocessor/Tool;->nargs:I

    .line 134
    .line 135
    add-int/lit8 v4, v3, 0x1

    .line 136
    .line 137
    iput v4, p0, Lantlr/preprocessor/Tool;->nargs:I

    .line 138
    .line 139
    new-instance v4, Ljava/lang/StringBuffer;

    .line 140
    .line 141
    iget-object v5, p0, Lantlr/preprocessor/Tool;->antlrTool:Lantlr/Tool;

    .line 142
    .line 143
    invoke-virtual {v5}, Lantlr/Tool;->getOutputDirectory()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v5

    .line 151
    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    const-string v5, "file.separator"

    .line 155
    .line 156
    invoke-static {v5}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    aput-object v4, v0, v3
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 171
    .line 172
    :goto_2
    const/4 v0, 0x1

    .line 173
    return v0

    .line 174
    :catch_1
    iget-object v0, p0, Lantlr/preprocessor/Tool;->antlrTool:Lantlr/Tool;

    .line 175
    .line 176
    new-instance v3, Ljava/lang/StringBuffer;

    .line 177
    .line 178
    const-string v4, "cannot write expanded grammar file "

    .line 179
    .line 180
    invoke-direct {v3, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v3, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    invoke-virtual {v0, v2}, Lantlr/Tool;->toolError(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    return v1
.end method

.method public preprocessedArgList()[Ljava/lang/String;
    .locals 4

    .line 1
    iget v0, p0, Lantlr/preprocessor/Tool;->nargs:I

    .line 2
    .line 3
    new-array v1, v0, [Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lantlr/preprocessor/Tool;->args:[Ljava/lang/String;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-static {v2, v3, v1, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 9
    .line 10
    .line 11
    iput-object v1, p0, Lantlr/preprocessor/Tool;->args:[Ljava/lang/String;

    .line 12
    .line 13
    return-object v1
.end method
