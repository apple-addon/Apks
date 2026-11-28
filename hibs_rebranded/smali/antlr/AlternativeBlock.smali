.class Lantlr/AlternativeBlock;
.super Lantlr/AlternativeElement;
.source "SourceFile"


# static fields
.field protected static nblks:I


# instance fields
.field protected ID:I

.field protected alternatives:Lantlr/collections/impl/Vector;

.field protected alti:I

.field protected altj:I

.field protected analysisAlt:I

.field protected doAutoGen:Z

.field protected generateAmbigWarnings:Z

.field greedy:Z

.field greedySet:Z

.field protected hasASynPred:Z

.field protected hasAnAction:Z

.field protected initAction:Ljava/lang/String;

.field protected label:Ljava/lang/String;

.field not:Z

.field protected warnWhenFollowAmbig:Z


# direct methods
.method public constructor <init>(Lantlr/Grammar;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1}, Lantlr/AlternativeElement;-><init>(Lantlr/Grammar;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lantlr/AlternativeBlock;->initAction:Ljava/lang/String;

    const/4 p1, 0x0

    .line 3
    iput-boolean p1, p0, Lantlr/AlternativeBlock;->hasAnAction:Z

    .line 4
    iput-boolean p1, p0, Lantlr/AlternativeBlock;->hasASynPred:Z

    .line 5
    iput p1, p0, Lantlr/AlternativeBlock;->ID:I

    .line 6
    iput-boolean p1, p0, Lantlr/AlternativeBlock;->not:Z

    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lantlr/AlternativeBlock;->greedy:Z

    .line 8
    iput-boolean p1, p0, Lantlr/AlternativeBlock;->greedySet:Z

    .line 9
    iput-boolean v0, p0, Lantlr/AlternativeBlock;->doAutoGen:Z

    .line 10
    iput-boolean v0, p0, Lantlr/AlternativeBlock;->warnWhenFollowAmbig:Z

    .line 11
    iput-boolean v0, p0, Lantlr/AlternativeBlock;->generateAmbigWarnings:Z

    .line 12
    new-instance v1, Lantlr/collections/impl/Vector;

    const/4 v2, 0x5

    invoke-direct {v1, v2}, Lantlr/collections/impl/Vector;-><init>(I)V

    iput-object v1, p0, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    .line 13
    iput-boolean p1, p0, Lantlr/AlternativeBlock;->not:Z

    .line 14
    sget p1, Lantlr/AlternativeBlock;->nblks:I

    add-int/2addr p1, v0

    sput p1, Lantlr/AlternativeBlock;->nblks:I

    .line 15
    iput p1, p0, Lantlr/AlternativeBlock;->ID:I

    return-void
.end method

.method public constructor <init>(Lantlr/Grammar;Lantlr/Token;Z)V
    .locals 1

    .line 16
    invoke-direct {p0, p1, p2}, Lantlr/AlternativeElement;-><init>(Lantlr/Grammar;Lantlr/Token;)V

    const/4 p1, 0x0

    .line 17
    iput-object p1, p0, Lantlr/AlternativeBlock;->initAction:Ljava/lang/String;

    const/4 p1, 0x0

    .line 18
    iput-boolean p1, p0, Lantlr/AlternativeBlock;->hasAnAction:Z

    .line 19
    iput-boolean p1, p0, Lantlr/AlternativeBlock;->hasASynPred:Z

    .line 20
    iput p1, p0, Lantlr/AlternativeBlock;->ID:I

    .line 21
    iput-boolean p1, p0, Lantlr/AlternativeBlock;->not:Z

    const/4 p2, 0x1

    .line 22
    iput-boolean p2, p0, Lantlr/AlternativeBlock;->greedy:Z

    .line 23
    iput-boolean p1, p0, Lantlr/AlternativeBlock;->greedySet:Z

    .line 24
    iput-boolean p2, p0, Lantlr/AlternativeBlock;->doAutoGen:Z

    .line 25
    iput-boolean p2, p0, Lantlr/AlternativeBlock;->warnWhenFollowAmbig:Z

    .line 26
    iput-boolean p2, p0, Lantlr/AlternativeBlock;->generateAmbigWarnings:Z

    .line 27
    new-instance p1, Lantlr/collections/impl/Vector;

    const/4 v0, 0x5

    invoke-direct {p1, v0}, Lantlr/collections/impl/Vector;-><init>(I)V

    iput-object p1, p0, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    .line 28
    iput-boolean p3, p0, Lantlr/AlternativeBlock;->not:Z

    .line 29
    sget p1, Lantlr/AlternativeBlock;->nblks:I

    add-int/2addr p1, p2

    sput p1, Lantlr/AlternativeBlock;->nblks:I

    .line 30
    iput p1, p0, Lantlr/AlternativeBlock;->ID:I

    return-void
.end method


# virtual methods
.method public addAlternative(Lantlr/Alternative;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/collections/impl/Vector;->appendElement(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public generate()V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/Grammar;->generator:Lantlr/CodeGenerator;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lantlr/CodeGenerator;->gen(Lantlr/AlternativeBlock;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public getAlternativeAt(I)Lantlr/Alternative;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lantlr/Alternative;

    .line 8
    .line 9
    return-object p1
.end method

.method public getAlternatives()Lantlr/collections/impl/Vector;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAutoGen()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/AlternativeBlock;->doAutoGen:Z

    .line 2
    .line 3
    return v0
.end method

.method public getInitAction()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/AlternativeBlock;->initAction:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLabel()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/AlternativeBlock;->label:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public look(I)Lantlr/Lookahead;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/Grammar;->theLLkAnalyzer:Lantlr/LLkGrammarAnalyzer;

    .line 4
    .line 5
    invoke-interface {v0, p1, p0}, Lantlr/LLkGrammarAnalyzer;->look(ILantlr/AlternativeBlock;)Lantlr/Lookahead;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public prepareForAnalysis()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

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
    iget-object v1, p0, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lantlr/Alternative;

    .line 18
    .line 19
    iget-object v2, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 20
    .line 21
    iget v2, v2, Lantlr/Grammar;->maxk:I

    .line 22
    .line 23
    add-int/lit8 v2, v2, 0x1

    .line 24
    .line 25
    new-array v2, v2, [Lantlr/Lookahead;

    .line 26
    .line 27
    iput-object v2, v1, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    .line 28
    .line 29
    const/4 v2, -0x1

    .line 30
    iput v2, v1, Lantlr/Alternative;->lookaheadDepth:I

    .line 31
    .line 32
    add-int/lit8 v0, v0, 0x1

    .line 33
    .line 34
    goto :goto_0
.end method

.method public removeTrackingOfRuleRefs(Lantlr/Grammar;)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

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
    invoke-virtual {p0, v0}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v1, v1, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 16
    .line 17
    :goto_1
    if-nez v1, :cond_1

    .line 18
    .line 19
    add-int/lit8 v0, v0, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    instance-of v2, v1, Lantlr/RuleRefElement;

    .line 23
    .line 24
    if-eqz v2, :cond_3

    .line 25
    .line 26
    move-object v2, v1

    .line 27
    check-cast v2, Lantlr/RuleRefElement;

    .line 28
    .line 29
    iget-object v3, v2, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {p1, v3}, Lantlr/Grammar;->getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Lantlr/RuleSymbol;

    .line 36
    .line 37
    if-nez v3, :cond_2

    .line 38
    .line 39
    iget-object v3, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 40
    .line 41
    iget-object v3, v3, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 42
    .line 43
    new-instance v4, Ljava/lang/StringBuffer;

    .line 44
    .line 45
    const-string v5, "rule "

    .line 46
    .line 47
    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    iget-object v2, v2, Lantlr/RuleRefElement;->targetRule:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 53
    .line 54
    .line 55
    const-string v2, " referenced in (...)=>, but not defined"

    .line 56
    .line 57
    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {v3, v2}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_2
    iget-object v3, v3, Lantlr/RuleSymbol;->references:Lantlr/collections/impl/Vector;

    .line 69
    .line 70
    invoke-virtual {v3, v2}, Lantlr/collections/impl/Vector;->removeElement(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_3
    instance-of v2, v1, Lantlr/AlternativeBlock;

    .line 75
    .line 76
    if-eqz v2, :cond_4

    .line 77
    .line 78
    move-object v2, v1

    .line 79
    check-cast v2, Lantlr/AlternativeBlock;

    .line 80
    .line 81
    invoke-virtual {v2, p1}, Lantlr/AlternativeBlock;->removeTrackingOfRuleRefs(Lantlr/Grammar;)V

    .line 82
    .line 83
    .line 84
    :cond_4
    :goto_2
    iget-object v1, v1, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    .line 85
    .line 86
    goto :goto_1
.end method

.method public setAlternatives(Lantlr/collections/impl/Vector;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    return-void
.end method

.method public setAutoGen(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lantlr/AlternativeBlock;->doAutoGen:Z

    .line 2
    .line 3
    return-void
.end method

.method public setInitAction(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/AlternativeBlock;->initAction:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLabel(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/AlternativeBlock;->label:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setOption(Lantlr/Token;Lantlr/Token;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "warnWhenFollowAmbig"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    const-string v2, "false"

    .line 13
    .line 14
    const-string v3, "true"

    .line 15
    .line 16
    const/4 v4, 0x1

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    iput-boolean v4, p0, Lantlr/AlternativeBlock;->warnWhenFollowAmbig:Z

    .line 30
    .line 31
    goto/16 :goto_0

    .line 32
    .line 33
    :cond_0
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-eqz p2, :cond_1

    .line 42
    .line 43
    iput-boolean v1, p0, Lantlr/AlternativeBlock;->warnWhenFollowAmbig:Z

    .line 44
    .line 45
    goto/16 :goto_0

    .line 46
    .line 47
    :cond_1
    iget-object p2, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 48
    .line 49
    iget-object v0, p2, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 50
    .line 51
    invoke-virtual {p2}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    const-string v2, "Value for warnWhenFollowAmbig must be true or false"

    .line 64
    .line 65
    invoke-virtual {v0, v2, p2, v1, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 66
    .line 67
    .line 68
    goto/16 :goto_0

    .line 69
    .line 70
    :cond_2
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const-string v5, "generateAmbigWarnings"

    .line 75
    .line 76
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-eqz v0, :cond_5

    .line 81
    .line 82
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_3

    .line 91
    .line 92
    iput-boolean v4, p0, Lantlr/AlternativeBlock;->generateAmbigWarnings:Z

    .line 93
    .line 94
    goto/16 :goto_0

    .line 95
    .line 96
    :cond_3
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p2

    .line 104
    if-eqz p2, :cond_4

    .line 105
    .line 106
    iput-boolean v1, p0, Lantlr/AlternativeBlock;->generateAmbigWarnings:Z

    .line 107
    .line 108
    goto/16 :goto_0

    .line 109
    .line 110
    :cond_4
    iget-object p2, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 111
    .line 112
    iget-object v0, p2, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 113
    .line 114
    invoke-virtual {p2}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    const-string v2, "Value for generateAmbigWarnings must be true or false"

    .line 127
    .line 128
    invoke-virtual {v0, v2, p2, v1, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 129
    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_5
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    const-string v5, "greedy"

    .line 137
    .line 138
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-eqz v0, :cond_8

    .line 143
    .line 144
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    if-eqz v0, :cond_6

    .line 153
    .line 154
    iput-boolean v4, p0, Lantlr/AlternativeBlock;->greedy:Z

    .line 155
    .line 156
    iput-boolean v4, p0, Lantlr/AlternativeBlock;->greedySet:Z

    .line 157
    .line 158
    goto :goto_0

    .line 159
    :cond_6
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p2

    .line 163
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result p2

    .line 167
    if-eqz p2, :cond_7

    .line 168
    .line 169
    iput-boolean v1, p0, Lantlr/AlternativeBlock;->greedy:Z

    .line 170
    .line 171
    iput-boolean v4, p0, Lantlr/AlternativeBlock;->greedySet:Z

    .line 172
    .line 173
    goto :goto_0

    .line 174
    :cond_7
    iget-object p2, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 175
    .line 176
    iget-object v0, p2, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 177
    .line 178
    invoke-virtual {p2}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object p2

    .line 182
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 187
    .line 188
    .line 189
    move-result p1

    .line 190
    const-string v2, "Value for greedy must be true or false"

    .line 191
    .line 192
    invoke-virtual {v0, v2, p2, v1, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 193
    .line 194
    .line 195
    goto :goto_0

    .line 196
    :cond_8
    iget-object p2, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 197
    .line 198
    iget-object p2, p2, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 199
    .line 200
    new-instance v0, Ljava/lang/StringBuffer;

    .line 201
    .line 202
    const-string v1, "Invalid subrule option: "

    .line 203
    .line 204
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    iget-object v1, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 219
    .line 220
    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 225
    .line 226
    .line 227
    move-result v2

    .line 228
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 229
    .line 230
    .line 231
    move-result p1

    .line 232
    invoke-virtual {p2, v0, v1, v2, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 233
    .line 234
    .line 235
    :goto_0
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 10

    .line 1
    iget-object v0, p0, Lantlr/AlternativeBlock;->initAction:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, " ("

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuffer;

    .line 8
    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lantlr/AlternativeBlock;->initAction:Ljava/lang/String;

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
    move-result-object v1

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    iget-object v2, p0, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    .line 23
    .line 24
    invoke-virtual {v2}, Lantlr/collections/impl/Vector;->size()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-lt v0, v2, :cond_1

    .line 29
    .line 30
    new-instance v0, Ljava/lang/StringBuffer;

    .line 31
    .line 32
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string v1, " )"

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    return-object v0

    .line 49
    :cond_1
    invoke-virtual {p0, v0}, Lantlr/AlternativeBlock;->getAlternativeAt(I)Lantlr/Alternative;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    iget-object v3, v2, Lantlr/Alternative;->cache:[Lantlr/Lookahead;

    .line 54
    .line 55
    iget v4, v2, Lantlr/Alternative;->lookaheadDepth:I

    .line 56
    .line 57
    const/4 v5, -0x1

    .line 58
    const/4 v6, 0x1

    .line 59
    if-eq v4, v5, :cond_5

    .line 60
    .line 61
    const v5, 0x7fffffff

    .line 62
    .line 63
    .line 64
    if-ne v4, v5, :cond_2

    .line 65
    .line 66
    new-instance v3, Ljava/lang/StringBuffer;

    .line 67
    .line 68
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-direct {v3, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    const-string v1, "{?}:"

    .line 76
    .line 77
    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    goto :goto_2

    .line 85
    :cond_2
    new-instance v5, Ljava/lang/StringBuffer;

    .line 86
    .line 87
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-direct {v5, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    const-string v1, " {"

    .line 95
    .line 96
    invoke-virtual {v5, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    const/4 v5, 0x1

    .line 104
    :goto_1
    if-le v5, v4, :cond_3

    .line 105
    .line 106
    new-instance v3, Ljava/lang/StringBuffer;

    .line 107
    .line 108
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-direct {v3, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    const-string v1, "}:"

    .line 116
    .line 117
    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    goto :goto_2

    .line 125
    :cond_3
    new-instance v7, Ljava/lang/StringBuffer;

    .line 126
    .line 127
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-direct {v7, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    aget-object v1, v3, v5

    .line 135
    .line 136
    iget-object v8, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 137
    .line 138
    iget-object v8, v8, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 139
    .line 140
    invoke-interface {v8}, Lantlr/TokenManager;->getVocabulary()Lantlr/collections/impl/Vector;

    .line 141
    .line 142
    .line 143
    move-result-object v8

    .line 144
    const-string v9, ","

    .line 145
    .line 146
    invoke-virtual {v1, v9, v8}, Lantlr/Lookahead;->toString(Ljava/lang/String;Lantlr/collections/impl/Vector;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-virtual {v7, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    if-ge v5, v4, :cond_4

    .line 158
    .line 159
    add-int/lit8 v7, v5, 0x1

    .line 160
    .line 161
    aget-object v7, v3, v7

    .line 162
    .line 163
    if-eqz v7, :cond_4

    .line 164
    .line 165
    new-instance v7, Ljava/lang/StringBuffer;

    .line 166
    .line 167
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-direct {v7, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    const-string v1, ";"

    .line 175
    .line 176
    invoke-virtual {v7, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    :cond_4
    add-int/lit8 v5, v5, 0x1

    .line 184
    .line 185
    goto :goto_1

    .line 186
    :cond_5
    :goto_2
    iget-object v3, v2, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 187
    .line 188
    iget-object v2, v2, Lantlr/Alternative;->semPred:Ljava/lang/String;

    .line 189
    .line 190
    if-eqz v2, :cond_6

    .line 191
    .line 192
    new-instance v4, Ljava/lang/StringBuffer;

    .line 193
    .line 194
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    invoke-direct {v4, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v4, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    :cond_6
    :goto_3
    if-nez v3, :cond_8

    .line 209
    .line 210
    iget-object v2, p0, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    .line 211
    .line 212
    invoke-virtual {v2}, Lantlr/collections/impl/Vector;->size()I

    .line 213
    .line 214
    .line 215
    move-result v2

    .line 216
    sub-int/2addr v2, v6

    .line 217
    if-ge v0, v2, :cond_7

    .line 218
    .line 219
    new-instance v2, Ljava/lang/StringBuffer;

    .line 220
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
    const-string v1, " |"

    .line 229
    .line 230
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    :cond_7
    add-int/lit8 v0, v0, 0x1

    .line 238
    .line 239
    goto/16 :goto_0

    .line 240
    .line 241
    :cond_8
    new-instance v2, Ljava/lang/StringBuffer;

    .line 242
    .line 243
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    invoke-direct {v2, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 251
    .line 252
    .line 253
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    iget-object v3, v3, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    .line 258
    .line 259
    goto :goto_3
.end method
