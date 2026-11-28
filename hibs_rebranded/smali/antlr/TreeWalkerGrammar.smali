.class Lantlr/TreeWalkerGrammar;
.super Lantlr/Grammar;
.source "SourceFile"


# instance fields
.field protected transform:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Lantlr/Tool;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lantlr/Grammar;-><init>(Ljava/lang/String;Lantlr/Tool;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lantlr/TreeWalkerGrammar;->transform:Z

    .line 6
    .line 7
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
    invoke-virtual {v0, p0}, Lantlr/CodeGenerator;->gen(Lantlr/TreeWalkerGrammar;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getSuperClass()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "TreeParser"

    .line 2
    .line 3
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
    const-string v3, "-traceTreeParser"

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
    :cond_2
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 43
    .line 44
    goto :goto_0
.end method

.method public setOption(Ljava/lang/String;Lantlr/Token;)Z
    .locals 4

    .line 1
    const-string v0, "buildAST"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x1

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string v0, "true"

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    iput-boolean v2, p0, Lantlr/Grammar;->buildAST:Z

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const-string v0, "false"

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_1

    .line 37
    .line 38
    iput-boolean v1, p0, Lantlr/Grammar;->buildAST:Z

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    iget-object p1, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 42
    .line 43
    invoke-virtual {p0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    const-string v3, "buildAST option must be true or false"

    .line 56
    .line 57
    invoke-virtual {p1, v3, v0, v1, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 58
    .line 59
    .line 60
    :goto_0
    return v2

    .line 61
    :cond_2
    const-string v0, "ASTLabelType"

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_3

    .line 68
    .line 69
    invoke-super {p0, p1, p2}, Lantlr/Grammar;->setOption(Ljava/lang/String;Lantlr/Token;)Z

    .line 70
    .line 71
    .line 72
    return v2

    .line 73
    :cond_3
    const-string v0, "className"

    .line 74
    .line 75
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    invoke-super {p0, p1, p2}, Lantlr/Grammar;->setOption(Ljava/lang/String;Lantlr/Token;)Z

    .line 82
    .line 83
    .line 84
    return v2

    .line 85
    :cond_4
    invoke-super {p0, p1, p2}, Lantlr/Grammar;->setOption(Ljava/lang/String;Lantlr/Token;)Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-eqz v0, :cond_5

    .line 90
    .line 91
    return v2

    .line 92
    :cond_5
    iget-object v0, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 93
    .line 94
    new-instance v2, Ljava/lang/StringBuffer;

    .line 95
    .line 96
    const-string v3, "Invalid option: "

    .line 97
    .line 98
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 117
    .line 118
    .line 119
    move-result p2

    .line 120
    invoke-virtual {v0, p1, v2, v3, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 121
    .line 122
    .line 123
    return v1
.end method
