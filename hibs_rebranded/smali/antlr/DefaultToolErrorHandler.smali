.class Lantlr/DefaultToolErrorHandler;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lantlr/ToolErrorHandler;


# instance fields
.field private final antlrTool:Lantlr/Tool;

.field javaCharFormatter:Lantlr/CharFormatter;


# direct methods
.method public constructor <init>(Lantlr/Tool;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lantlr/JavaCharFormatter;

    .line 5
    .line 6
    invoke-direct {v0}, Lantlr/JavaCharFormatter;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lantlr/DefaultToolErrorHandler;->javaCharFormatter:Lantlr/CharFormatter;

    .line 10
    .line 11
    iput-object p1, p0, Lantlr/DefaultToolErrorHandler;->antlrTool:Lantlr/Tool;

    .line 12
    .line 13
    return-void
.end method

.method private dumpSets([Ljava/lang/String;ILantlr/Grammar;ZI[Lantlr/Lookahead;)V
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    const/16 v1, 0x64

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(I)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    :goto_0
    if-le v1, p5, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const-string v2, "k=="

    .line 13
    .line 14
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 18
    .line 19
    .line 20
    const/16 v2, 0x3a

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 23
    .line 24
    .line 25
    const-string v2, ","

    .line 26
    .line 27
    if-eqz p4, :cond_2

    .line 28
    .line 29
    aget-object v3, p6, v1

    .line 30
    .line 31
    iget-object v3, v3, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 32
    .line 33
    iget-object v4, p0, Lantlr/DefaultToolErrorHandler;->javaCharFormatter:Lantlr/CharFormatter;

    .line 34
    .line 35
    invoke-virtual {v3, v2, v4}, Lantlr/collections/impl/BitSet;->toStringWithRanges(Ljava/lang/String;Lantlr/CharFormatter;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    aget-object v3, p6, v1

    .line 40
    .line 41
    invoke-virtual {v3}, Lantlr/Lookahead;->containsEpsilon()Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_1

    .line 46
    .line 47
    const-string v3, "<end-of-token>"

    .line 48
    .line 49
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-lez v3, :cond_1

    .line 57
    .line 58
    const/16 v3, 0x2c

    .line 59
    .line 60
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 61
    .line 62
    .line 63
    :cond_1
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    aget-object v3, p6, v1

    .line 68
    .line 69
    iget-object v3, v3, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 70
    .line 71
    iget-object v4, p3, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 72
    .line 73
    invoke-interface {v4}, Lantlr/TokenManager;->getVocabulary()Lantlr/collections/impl/Vector;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {v3, v2, v4}, Lantlr/collections/impl/BitSet;->toString(Ljava/lang/String;Lantlr/collections/impl/Vector;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 82
    .line 83
    .line 84
    :goto_1
    add-int/lit8 v2, p2, 0x1

    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    aput-object v3, p1, p2

    .line 91
    .line 92
    const/4 p2, 0x0

    .line 93
    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->setLength(I)V

    .line 94
    .line 95
    .line 96
    add-int/lit8 v1, v1, 0x1

    .line 97
    .line 98
    move p2, v2

    .line 99
    goto :goto_0
.end method


# virtual methods
.method public warnAltAmbiguity(Lantlr/Grammar;Lantlr/AlternativeBlock;ZI[Lantlr/Lookahead;II)V
    .locals 8

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    const/16 v1, 0x64

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(I)V

    .line 6
    .line 7
    .line 8
    instance-of v1, p2, Lantlr/RuleBlock;

    .line 9
    .line 10
    const-string v2, " and "

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    move-object v1, p2

    .line 15
    check-cast v1, Lantlr/RuleBlock;

    .line 16
    .line 17
    invoke-virtual {v1}, Lantlr/RuleBlock;->isLexerAutoGenRule()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p2, p6}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 24
    .line 25
    .line 26
    move-result-object p6

    .line 27
    invoke-virtual {p2, p7}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 28
    .line 29
    .line 30
    move-result-object p7

    .line 31
    iget-object p6, p6, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 32
    .line 33
    check-cast p6, Lantlr/RuleRefElement;

    .line 34
    .line 35
    iget-object p7, p7, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 36
    .line 37
    check-cast p7, Lantlr/RuleRefElement;

    .line 38
    .line 39
    iget-object p6, p6, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {p6}, Lantlr/CodeGenerator;->reverseLexerRuleName(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p6

    .line 45
    iget-object p7, p7, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {p7}, Lantlr/CodeGenerator;->reverseLexerRuleName(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p7

    .line 51
    const-string v1, "lexical nondeterminism between rules "

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, p6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, p7}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 63
    .line 64
    .line 65
    const-string p6, " upon"

    .line 66
    .line 67
    invoke-virtual {v0, p6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    if-eqz p3, :cond_1

    .line 72
    .line 73
    const-string v1, "lexical "

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 76
    .line 77
    .line 78
    :cond_1
    const-string v1, "nondeterminism between alts "

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 81
    .line 82
    .line 83
    add-int/lit8 p6, p6, 0x1

    .line 84
    .line 85
    invoke-virtual {v0, p6}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 89
    .line 90
    .line 91
    add-int/lit8 p7, p7, 0x1

    .line 92
    .line 93
    invoke-virtual {v0, p7}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 94
    .line 95
    .line 96
    const-string p6, " of block upon"

    .line 97
    .line 98
    invoke-virtual {v0, p6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 99
    .line 100
    .line 101
    :goto_0
    add-int/lit8 p6, p4, 0x1

    .line 102
    .line 103
    new-array p6, p6, [Ljava/lang/String;

    .line 104
    .line 105
    const/4 p7, 0x0

    .line 106
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    aput-object v0, p6, p7

    .line 111
    .line 112
    const/4 v3, 0x1

    .line 113
    move-object v1, p0

    .line 114
    move-object v2, p6

    .line 115
    move-object v4, p1

    .line 116
    move v5, p3

    .line 117
    move v6, p4

    .line 118
    move-object v7, p5

    .line 119
    invoke-direct/range {v1 .. v7}, Lantlr/DefaultToolErrorHandler;->dumpSets([Ljava/lang/String;ILantlr/Grammar;ZI[Lantlr/Lookahead;)V

    .line 120
    .line 121
    .line 122
    iget-object p3, p0, Lantlr/DefaultToolErrorHandler;->antlrTool:Lantlr/Tool;

    .line 123
    .line 124
    invoke-virtual {p1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-virtual {p2}, Lantlr/GrammarElement;->getLine()I

    .line 129
    .line 130
    .line 131
    move-result p4

    .line 132
    invoke-virtual {p2}, Lantlr/GrammarElement;->getColumn()I

    .line 133
    .line 134
    .line 135
    move-result p2

    .line 136
    invoke-virtual {p3, p6, p1, p4, p2}, Lantlr/Tool;->warning([Ljava/lang/String;Ljava/lang/String;II)V

    .line 137
    .line 138
    .line 139
    return-void
.end method

.method public warnAltExitAmbiguity(Lantlr/Grammar;Lantlr/BlockWithImpliedExitPath;ZI[Lantlr/Lookahead;I)V
    .locals 8

    .line 1
    add-int/lit8 v0, p4, 0x2

    .line 2
    .line 3
    new-array v0, v0, [Ljava/lang/String;

    .line 4
    .line 5
    new-instance v1, Ljava/lang/StringBuffer;

    .line 6
    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    const-string v2, "lexical "

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-string v2, ""

    .line 13
    .line 14
    :goto_0
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v2, "nondeterminism upon"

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
    const/4 v2, 0x0

    .line 27
    aput-object v1, v0, v2

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    move-object v1, p0

    .line 31
    move-object v2, v0

    .line 32
    move-object v4, p1

    .line 33
    move v5, p3

    .line 34
    move v6, p4

    .line 35
    move-object v7, p5

    .line 36
    invoke-direct/range {v1 .. v7}, Lantlr/DefaultToolErrorHandler;->dumpSets([Ljava/lang/String;ILantlr/Grammar;ZI[Lantlr/Lookahead;)V

    .line 37
    .line 38
    .line 39
    add-int/lit8 p4, p4, 0x1

    .line 40
    .line 41
    new-instance p3, Ljava/lang/StringBuffer;

    .line 42
    .line 43
    const-string p5, "between alt "

    .line 44
    .line 45
    invoke-direct {p3, p5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    add-int/lit8 p6, p6, 0x1

    .line 49
    .line 50
    invoke-virtual {p3, p6}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 51
    .line 52
    .line 53
    const-string p5, " and exit branch of block"

    .line 54
    .line 55
    invoke-virtual {p3, p5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p3

    .line 62
    aput-object p3, v0, p4

    .line 63
    .line 64
    iget-object p3, p0, Lantlr/DefaultToolErrorHandler;->antlrTool:Lantlr/Tool;

    .line 65
    .line 66
    invoke-virtual {p1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p2}, Lantlr/GrammarElement;->getLine()I

    .line 71
    .line 72
    .line 73
    move-result p4

    .line 74
    invoke-virtual {p2}, Lantlr/GrammarElement;->getColumn()I

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    invoke-virtual {p3, v0, p1, p4, p2}, Lantlr/Tool;->warning([Ljava/lang/String;Ljava/lang/String;II)V

    .line 79
    .line 80
    .line 81
    return-void
.end method
