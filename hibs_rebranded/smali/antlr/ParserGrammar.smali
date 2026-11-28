.class Lantlr/ParserGrammar;
.super Lantlr/Grammar;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ljava/lang/String;Lantlr/Tool;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lantlr/Grammar;-><init>(Ljava/lang/String;Lantlr/Tool;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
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
    invoke-virtual {v0, p0}, Lantlr/CodeGenerator;->gen(Lantlr/ParserGrammar;)V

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
    const-string v0, "debug.LLkDebuggingParser"

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    const-string v0, "LLkParser"

    .line 9
    .line 10
    return-object v0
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
    const-string v3, "-traceParser"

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
    const-string v2, "false"

    .line 12
    .line 13
    const-string v3, "true"

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    const/4 v5, 0x1

    .line 17
    if-eqz v1, :cond_2

    .line 18
    .line 19
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    iput-boolean v5, p0, Lantlr/Grammar;->buildAST:Z

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    iput-boolean v4, p0, Lantlr/Grammar;->buildAST:Z

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    iget-object p1, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 38
    .line 39
    invoke-virtual {p0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    const-string v2, "buildAST option must be true or false"

    .line 52
    .line 53
    invoke-virtual {p1, v2, v0, v1, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 54
    .line 55
    .line 56
    :goto_0
    return v5

    .line 57
    :cond_2
    const-string v1, "interactive"

    .line 58
    .line 59
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_5

    .line 64
    .line 65
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-eqz p1, :cond_3

    .line 70
    .line 71
    iput-boolean v5, p0, Lantlr/Grammar;->interactive:Z

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_3
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_4

    .line 79
    .line 80
    iput-boolean v4, p0, Lantlr/Grammar;->interactive:Z

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_4
    iget-object p1, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 84
    .line 85
    invoke-virtual {p0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 94
    .line 95
    .line 96
    move-result p2

    .line 97
    const-string v2, "interactive option must be true or false"

    .line 98
    .line 99
    invoke-virtual {p1, v2, v0, v1, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 100
    .line 101
    .line 102
    :goto_1
    return v5

    .line 103
    :cond_5
    const-string v0, "ASTLabelType"

    .line 104
    .line 105
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-eqz v0, :cond_6

    .line 110
    .line 111
    invoke-super {p0, p1, p2}, Lantlr/Grammar;->setOption(Ljava/lang/String;Lantlr/Token;)Z

    .line 112
    .line 113
    .line 114
    return v5

    .line 115
    :cond_6
    const-string v0, "className"

    .line 116
    .line 117
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    if-eqz v0, :cond_7

    .line 122
    .line 123
    invoke-super {p0, p1, p2}, Lantlr/Grammar;->setOption(Ljava/lang/String;Lantlr/Token;)Z

    .line 124
    .line 125
    .line 126
    return v5

    .line 127
    :cond_7
    invoke-super {p0, p1, p2}, Lantlr/Grammar;->setOption(Ljava/lang/String;Lantlr/Token;)Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-eqz v0, :cond_8

    .line 132
    .line 133
    return v5

    .line 134
    :cond_8
    iget-object v0, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 135
    .line 136
    new-instance v1, Ljava/lang/StringBuffer;

    .line 137
    .line 138
    const-string v2, "Invalid option: "

    .line 139
    .line 140
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    invoke-virtual {p0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 159
    .line 160
    .line 161
    move-result p2

    .line 162
    invoke-virtual {v0, p1, v1, v2, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 163
    .line 164
    .line 165
    return v4
.end method
