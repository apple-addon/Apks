.class public Lantlr/MakeGrammar;
.super Lantlr/DefineGrammarSymbols;
.source "SourceFile"


# instance fields
.field protected blocks:Lantlr/collections/Stack;

.field currentExceptionSpec:Lantlr/ExceptionSpec;

.field protected grammarError:Z

.field protected lastRuleRef:Lantlr/RuleRefElement;

.field protected nested:I

.field protected ruleBlock:Lantlr/RuleBlock;

.field protected ruleEnd:Lantlr/RuleEndElement;


# direct methods
.method public constructor <init>(Lantlr/Tool;[Ljava/lang/String;Lantlr/LLkAnalyzer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lantlr/DefineGrammarSymbols;-><init>(Lantlr/Tool;[Ljava/lang/String;Lantlr/LLkAnalyzer;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lantlr/collections/impl/LList;

    .line 5
    .line 6
    invoke-direct {p1}, Lantlr/collections/impl/LList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lantlr/MakeGrammar;->blocks:Lantlr/collections/Stack;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    iput p1, p0, Lantlr/MakeGrammar;->nested:I

    .line 13
    .line 14
    iput-boolean p1, p0, Lantlr/MakeGrammar;->grammarError:Z

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    iput-object p1, p0, Lantlr/MakeGrammar;->currentExceptionSpec:Lantlr/ExceptionSpec;

    .line 18
    .line 19
    return-void
.end method

.method public static createNextTokenRule(Lantlr/Grammar;Lantlr/collections/impl/Vector;Ljava/lang/String;)Lantlr/RuleBlock;
    .locals 10

    .line 1
    new-instance v0, Lantlr/RuleBlock;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lantlr/RuleBlock;-><init>(Lantlr/Grammar;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lantlr/Grammar;->getDefaultErrorHandler()Z

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    invoke-virtual {v0, p2}, Lantlr/RuleBlock;->setDefaultErrorHandler(Z)V

    .line 11
    .line 12
    .line 13
    new-instance p2, Lantlr/RuleEndElement;

    .line 14
    .line 15
    invoke-direct {p2, p0}, Lantlr/RuleEndElement;-><init>(Lantlr/Grammar;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p2}, Lantlr/RuleBlock;->setEndElement(Lantlr/RuleEndElement;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p2, Lantlr/BlockEndElement;->block:Lantlr/AlternativeBlock;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    const/4 v2, 0x0

    .line 25
    :goto_0
    invoke-virtual {p1}, Lantlr/collections/impl/Vector;->size()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    const/4 v4, 0x1

    .line 30
    if-lt v2, v3, :cond_0

    .line 31
    .line 32
    invoke-virtual {v0, v4}, Lantlr/AlternativeBlock;->setAutoGen(Z)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Lantlr/RuleBlock;->prepareForAnalysis()V

    .line 36
    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_0
    invoke-virtual {p1, v2}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Lantlr/RuleSymbol;

    .line 44
    .line 45
    invoke-virtual {v3}, Lantlr/RuleSymbol;->isDefined()Z

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    if-nez v5, :cond_1

    .line 50
    .line 51
    iget-object v5, p0, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 52
    .line 53
    new-instance v6, Ljava/lang/StringBuffer;

    .line 54
    .line 55
    const-string v7, "Lexer rule "

    .line 56
    .line 57
    invoke-direct {v6, v7}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    iget-object v3, v3, Lantlr/GrammarSymbol;->id:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v3, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-virtual {v6, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 67
    .line 68
    .line 69
    const-string v3, " is not defined"

    .line 70
    .line 71
    invoke-virtual {v6, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v6}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v5, v3}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_1
    iget-object v5, v3, Lantlr/RuleSymbol;->access:Ljava/lang/String;

    .line 83
    .line 84
    const-string v6, "public"

    .line 85
    .line 86
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    if-eqz v5, :cond_3

    .line 91
    .line 92
    new-instance v5, Lantlr/Alternative;

    .line 93
    .line 94
    invoke-direct {v5}, Lantlr/Alternative;-><init>()V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v3}, Lantlr/RuleSymbol;->getBlock()Lantlr/RuleBlock;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    invoke-virtual {v6}, Lantlr/AlternativeBlock;->getAlternatives()Lantlr/collections/impl/Vector;

    .line 102
    .line 103
    .line 104
    move-result-object v6

    .line 105
    if-eqz v6, :cond_2

    .line 106
    .line 107
    invoke-virtual {v6}, Lantlr/collections/impl/Vector;->size()I

    .line 108
    .line 109
    .line 110
    move-result v7

    .line 111
    if-ne v7, v4, :cond_2

    .line 112
    .line 113
    invoke-virtual {v6, v1}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v6

    .line 117
    check-cast v6, Lantlr/Alternative;

    .line 118
    .line 119
    iget-object v6, v6, Lantlr/Alternative;->semPred:Ljava/lang/String;

    .line 120
    .line 121
    if-eqz v6, :cond_2

    .line 122
    .line 123
    iput-object v6, v5, Lantlr/Alternative;->semPred:Ljava/lang/String;

    .line 124
    .line 125
    :cond_2
    new-instance v6, Lantlr/RuleRefElement;

    .line 126
    .line 127
    new-instance v7, Lantlr/CommonToken;

    .line 128
    .line 129
    const/16 v8, 0x29

    .line 130
    .line 131
    invoke-virtual {v3}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v9

    .line 135
    invoke-direct {v7, v8, v9}, Lantlr/CommonToken;-><init>(ILjava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-direct {v6, p0, v7, v4}, Lantlr/RuleRefElement;-><init>(Lantlr/Grammar;Lantlr/Token;I)V

    .line 139
    .line 140
    .line 141
    const-string v7, "theRetToken"

    .line 142
    .line 143
    invoke-virtual {v6, v7}, Lantlr/RuleRefElement;->setLabel(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    const-string v7, "nextToken"

    .line 147
    .line 148
    iput-object v7, v6, Lantlr/AlternativeElement;->enclosingRuleName:Ljava/lang/String;

    .line 149
    .line 150
    iput-object p2, v6, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    .line 151
    .line 152
    invoke-virtual {v5, v6}, Lantlr/Alternative;->addElement(Lantlr/AlternativeElement;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v5, v4}, Lantlr/Alternative;->setAutoGen(Z)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v0, v5}, Lantlr/AlternativeBlock;->addAlternative(Lantlr/Alternative;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v3, v6}, Lantlr/RuleSymbol;->addReference(Lantlr/RuleRefElement;)V

    .line 162
    .line 163
    .line 164
    :cond_3
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 165
    .line 166
    goto/16 :goto_0
.end method

.method private createOptionalRuleRef(Ljava/lang/String;Lantlr/Token;)Lantlr/AlternativeBlock;
    .locals 4

    .line 1
    new-instance v0, Lantlr/AlternativeBlock;

    .line 2
    .line 3
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, p2, v2}, Lantlr/AlternativeBlock;-><init>(Lantlr/Grammar;Lantlr/Token;Z)V

    .line 7
    .line 8
    .line 9
    invoke-static {p1}, Lantlr/CodeGenerator;->encodeLexerRuleName(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Lantlr/Grammar;->isDefined(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    iget-object v2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 22
    .line 23
    new-instance v3, Lantlr/RuleSymbol;

    .line 24
    .line 25
    invoke-direct {v3, v1}, Lantlr/RuleSymbol;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, v3}, Lantlr/Grammar;->define(Lantlr/RuleSymbol;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    new-instance v1, Lantlr/CommonToken;

    .line 32
    .line 33
    const/16 v2, 0x18

    .line 34
    .line 35
    invoke-direct {v1, v2, p1}, Lantlr/CommonToken;-><init>(ILjava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    invoke-virtual {v1, p1}, Lantlr/Token;->setLine(I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    invoke-virtual {v1, p1}, Lantlr/Token;->setLine(I)V

    .line 50
    .line 51
    .line 52
    new-instance p1, Lantlr/RuleRefElement;

    .line 53
    .line 54
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 55
    .line 56
    const/4 v2, 0x1

    .line 57
    invoke-direct {p1, p2, v1, v2}, Lantlr/RuleRefElement;-><init>(Lantlr/Grammar;Lantlr/Token;I)V

    .line 58
    .line 59
    .line 60
    iget-object p2, p0, Lantlr/MakeGrammar;->ruleBlock:Lantlr/RuleBlock;

    .line 61
    .line 62
    iget-object p2, p2, Lantlr/RuleBlock;->ruleName:Ljava/lang/String;

    .line 63
    .line 64
    iput-object p2, p1, Lantlr/AlternativeElement;->enclosingRuleName:Ljava/lang/String;

    .line 65
    .line 66
    new-instance p2, Lantlr/BlockEndElement;

    .line 67
    .line 68
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 69
    .line 70
    invoke-direct {p2, v1}, Lantlr/BlockEndElement;-><init>(Lantlr/Grammar;)V

    .line 71
    .line 72
    .line 73
    iput-object v0, p2, Lantlr/BlockEndElement;->block:Lantlr/AlternativeBlock;

    .line 74
    .line 75
    new-instance v1, Lantlr/Alternative;

    .line 76
    .line 77
    invoke-direct {v1, p1}, Lantlr/Alternative;-><init>(Lantlr/AlternativeElement;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1, p2}, Lantlr/Alternative;->addElement(Lantlr/AlternativeElement;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v1}, Lantlr/AlternativeBlock;->addAlternative(Lantlr/Alternative;)V

    .line 84
    .line 85
    .line 86
    new-instance p1, Lantlr/Alternative;

    .line 87
    .line 88
    invoke-direct {p1}, Lantlr/Alternative;-><init>()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, p2}, Lantlr/Alternative;->addElement(Lantlr/AlternativeElement;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, p1}, Lantlr/AlternativeBlock;->addAlternative(Lantlr/Alternative;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0}, Lantlr/AlternativeBlock;->prepareForAnalysis()V

    .line 98
    .line 99
    .line 100
    return-object v0
.end method

.method private labelElement(Lantlr/AlternativeElement;Lantlr/Token;)V
    .locals 3

    .line 1
    if-eqz p2, :cond_2

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    :goto_0
    iget-object v1, p0, Lantlr/MakeGrammar;->ruleBlock:Lantlr/RuleBlock;

    .line 5
    .line 6
    iget-object v1, v1, Lantlr/RuleBlock;->labeledElements:Lantlr/collections/impl/Vector;

    .line 7
    .line 8
    invoke-virtual {v1}, Lantlr/collections/impl/Vector;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-lt v0, v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p1, p2}, Lantlr/AlternativeElement;->setLabel(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Lantlr/MakeGrammar;->ruleBlock:Lantlr/RuleBlock;

    .line 22
    .line 23
    iget-object p2, p2, Lantlr/RuleBlock;->labeledElements:Lantlr/collections/impl/Vector;

    .line 24
    .line 25
    invoke-virtual {p2, p1}, Lantlr/collections/impl/Vector;->appendElement(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    iget-object v1, p0, Lantlr/MakeGrammar;->ruleBlock:Lantlr/RuleBlock;

    .line 30
    .line 31
    iget-object v1, v1, Lantlr/RuleBlock;->labeledElements:Lantlr/collections/impl/Vector;

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Lantlr/AlternativeElement;

    .line 38
    .line 39
    invoke-virtual {v1}, Lantlr/AlternativeElement;->getLabel()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_1

    .line 54
    .line 55
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 56
    .line 57
    new-instance v0, Ljava/lang/StringBuffer;

    .line 58
    .line 59
    const-string v1, "Label \'"

    .line 60
    .line 61
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 69
    .line 70
    .line 71
    const-string v1, "\' has already been defined"

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 81
    .line 82
    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 91
    .line 92
    .line 93
    move-result p2

    .line 94
    invoke-virtual {p1, v0, v1, v2, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_2
    :goto_1
    return-void
.end method

.method public static setBlock(Lantlr/AlternativeBlock;Lantlr/AlternativeBlock;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->getAlternatives()Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lantlr/AlternativeBlock;->setAlternatives(Lantlr/collections/impl/Vector;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p1, Lantlr/AlternativeBlock;->initAction:Ljava/lang/String;

    .line 9
    .line 10
    iput-object v0, p0, Lantlr/AlternativeBlock;->initAction:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v0, p1, Lantlr/AlternativeBlock;->label:Ljava/lang/String;

    .line 13
    .line 14
    iput-object v0, p0, Lantlr/AlternativeBlock;->label:Ljava/lang/String;

    .line 15
    .line 16
    iget-boolean v0, p1, Lantlr/AlternativeBlock;->hasASynPred:Z

    .line 17
    .line 18
    iput-boolean v0, p0, Lantlr/AlternativeBlock;->hasASynPred:Z

    .line 19
    .line 20
    iget-boolean v0, p1, Lantlr/AlternativeBlock;->hasAnAction:Z

    .line 21
    .line 22
    iput-boolean v0, p0, Lantlr/AlternativeBlock;->hasAnAction:Z

    .line 23
    .line 24
    iget-boolean v0, p1, Lantlr/AlternativeBlock;->warnWhenFollowAmbig:Z

    .line 25
    .line 26
    iput-boolean v0, p0, Lantlr/AlternativeBlock;->warnWhenFollowAmbig:Z

    .line 27
    .line 28
    iget-boolean v0, p1, Lantlr/AlternativeBlock;->generateAmbigWarnings:Z

    .line 29
    .line 30
    iput-boolean v0, p0, Lantlr/AlternativeBlock;->generateAmbigWarnings:Z

    .line 31
    .line 32
    iget v0, p1, Lantlr/GrammarElement;->line:I

    .line 33
    .line 34
    iput v0, p0, Lantlr/GrammarElement;->line:I

    .line 35
    .line 36
    iget-boolean v0, p1, Lantlr/AlternativeBlock;->greedy:Z

    .line 37
    .line 38
    iput-boolean v0, p0, Lantlr/AlternativeBlock;->greedy:Z

    .line 39
    .line 40
    iget-boolean p1, p1, Lantlr/AlternativeBlock;->greedySet:Z

    .line 41
    .line 42
    iput-boolean p1, p0, Lantlr/AlternativeBlock;->greedySet:Z

    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public abortGrammar()V
    .locals 4

    .line 1
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v0, "unknown grammar"

    .line 11
    .line 12
    :goto_0
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 13
    .line 14
    new-instance v2, Ljava/lang/StringBuffer;

    .line 15
    .line 16
    const-string v3, "aborting grammar \'"

    .line 17
    .line 18
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 22
    .line 23
    .line 24
    const-string v0, "\' due to errors"

    .line 25
    .line 26
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v1, v0}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-super {p0}, Lantlr/DefineGrammarSymbols;->abortGrammar()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public addElementToCurrentAlt(Lantlr/AlternativeElement;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/MakeGrammar;->ruleBlock:Lantlr/RuleBlock;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/RuleBlock;->ruleName:Ljava/lang/String;

    .line 4
    .line 5
    iput-object v0, p1, Lantlr/AlternativeElement;->enclosingRuleName:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p1}, Lantlr/BlockContext;->addAlternativeElement(Lantlr/AlternativeElement;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public beginAlt(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lantlr/DefineGrammarSymbols;->beginAlt(Z)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lantlr/Alternative;

    .line 5
    .line 6
    invoke-direct {v0}, Lantlr/Alternative;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lantlr/Alternative;->setAutoGen(Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object p1, p1, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lantlr/AlternativeBlock;->addAlternative(Lantlr/Alternative;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public beginChildList()V
    .locals 2

    .line 1
    invoke-super {p0}, Lantlr/DefineGrammarSymbols;->beginChildList()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v0, v0, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 9
    .line 10
    new-instance v1, Lantlr/Alternative;

    .line 11
    .line 12
    invoke-direct {v1}, Lantlr/Alternative;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lantlr/AlternativeBlock;->addAlternative(Lantlr/Alternative;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public beginExceptionGroup()V
    .locals 2

    .line 1
    invoke-super {p0}, Lantlr/DefineGrammarSymbols;->beginExceptionGroup()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v0, v0, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 9
    .line 10
    instance-of v0, v0, Lantlr/RuleBlock;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 15
    .line 16
    const-string v1, "beginExceptionGroup called outside of rule block"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public beginExceptionSpec(Lantlr/Token;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, " \n\r\t"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lantlr/StringUtils;->stripBack(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0, v1}, Lantlr/StringUtils;->stripFront(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p1, v0}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-super {p0, p1}, Lantlr/DefineGrammarSymbols;->beginExceptionSpec(Lantlr/Token;)V

    .line 21
    .line 22
    .line 23
    new-instance v0, Lantlr/ExceptionSpec;

    .line 24
    .line 25
    invoke-direct {v0, p1}, Lantlr/ExceptionSpec;-><init>(Lantlr/Token;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lantlr/MakeGrammar;->currentExceptionSpec:Lantlr/ExceptionSpec;

    .line 29
    .line 30
    return-void
.end method

.method public beginSubRule(Lantlr/Token;Lantlr/Token;Z)V
    .locals 3

    .line 1
    invoke-super {p0, p1, p2, p3}, Lantlr/DefineGrammarSymbols;->beginSubRule(Lantlr/Token;Lantlr/Token;Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lantlr/MakeGrammar;->blocks:Lantlr/collections/Stack;

    .line 5
    .line 6
    new-instance v1, Lantlr/BlockContext;

    .line 7
    .line 8
    invoke-direct {v1}, Lantlr/BlockContext;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, v1}, Lantlr/collections/Stack;->push(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lantlr/AlternativeBlock;

    .line 19
    .line 20
    iget-object v2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 21
    .line 22
    invoke-direct {v1, v2, p2, p3}, Lantlr/AlternativeBlock;-><init>(Lantlr/Grammar;Lantlr/Token;Z)V

    .line 23
    .line 24
    .line 25
    iput-object v1, v0, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 26
    .line 27
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    const/4 p3, 0x0

    .line 32
    iput p3, p2, Lantlr/BlockContext;->altNum:I

    .line 33
    .line 34
    iget p2, p0, Lantlr/MakeGrammar;->nested:I

    .line 35
    .line 36
    add-int/lit8 p2, p2, 0x1

    .line 37
    .line 38
    iput p2, p0, Lantlr/MakeGrammar;->nested:I

    .line 39
    .line 40
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    new-instance p3, Lantlr/BlockEndElement;

    .line 45
    .line 46
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 47
    .line 48
    invoke-direct {p3, v0}, Lantlr/BlockEndElement;-><init>(Lantlr/Grammar;)V

    .line 49
    .line 50
    .line 51
    iput-object p3, p2, Lantlr/BlockContext;->blockEnd:Lantlr/BlockEndElement;

    .line 52
    .line 53
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    iget-object p2, p2, Lantlr/BlockContext;->blockEnd:Lantlr/BlockEndElement;

    .line 58
    .line 59
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 60
    .line 61
    .line 62
    move-result-object p3

    .line 63
    iget-object p3, p3, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 64
    .line 65
    iput-object p3, p2, Lantlr/BlockEndElement;->block:Lantlr/AlternativeBlock;

    .line 66
    .line 67
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    iget-object p2, p2, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 72
    .line 73
    invoke-direct {p0, p2, p1}, Lantlr/MakeGrammar;->labelElement(Lantlr/AlternativeElement;Lantlr/Token;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public beginTree(Lantlr/Token;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/SemanticException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    instance-of v1, v0, Lantlr/TreeWalkerGrammar;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-super {p0, p1}, Lantlr/DefineGrammarSymbols;->beginTree(Lantlr/Token;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lantlr/MakeGrammar;->blocks:Lantlr/collections/Stack;

    .line 11
    .line 12
    new-instance v1, Lantlr/TreeBlockContext;

    .line 13
    .line 14
    invoke-direct {v1}, Lantlr/TreeBlockContext;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-interface {v0, v1}, Lantlr/collections/Stack;->push(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v1, Lantlr/TreeElement;

    .line 25
    .line 26
    iget-object v2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 27
    .line 28
    invoke-direct {v1, v2, p1}, Lantlr/TreeElement;-><init>(Lantlr/Grammar;Lantlr/Token;)V

    .line 29
    .line 30
    .line 31
    iput-object v1, v0, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 32
    .line 33
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const/4 v0, 0x0

    .line 38
    iput v0, p1, Lantlr/BlockContext;->altNum:I

    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 42
    .line 43
    invoke-virtual {v0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    const-string v3, "Trees only allowed in TreeParser"

    .line 56
    .line 57
    invoke-virtual {v1, v3, v0, v2, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 58
    .line 59
    .line 60
    new-instance p1, Lantlr/SemanticException;

    .line 61
    .line 62
    invoke-direct {p1, v3}, Lantlr/SemanticException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p1
.end method

.method public context()Lantlr/BlockContext;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/MakeGrammar;->blocks:Lantlr/collections/Stack;

    .line 2
    .line 3
    invoke-interface {v0}, Lantlr/collections/Stack;->height()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return-object v0

    .line 11
    :cond_0
    iget-object v0, p0, Lantlr/MakeGrammar;->blocks:Lantlr/collections/Stack;

    .line 12
    .line 13
    invoke-interface {v0}, Lantlr/collections/Stack;->top()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lantlr/BlockContext;

    .line 18
    .line 19
    return-object v0
.end method

.method public defineRuleName(Lantlr/Token;Ljava/lang/String;ZLjava/lang/String;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/SemanticException;
        }
    .end annotation

    .line 1
    iget v0, p1, Lantlr/Token;->type:I

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 8
    .line 9
    instance-of v0, v0, Lantlr/LexerGrammar;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 14
    .line 15
    new-instance v2, Ljava/lang/StringBuffer;

    .line 16
    .line 17
    const-string v3, "Lexical rule "

    .line 18
    .line 19
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 27
    .line 28
    .line 29
    const-string v3, " defined outside of lexer"

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    iget-object v3, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 39
    .line 40
    invoke-virtual {v3}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    invoke-virtual {v0, v2, v3, v4, v5}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {p1, v0}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 68
    .line 69
    instance-of v0, v0, Lantlr/LexerGrammar;

    .line 70
    .line 71
    if-eqz v0, :cond_1

    .line 72
    .line 73
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 74
    .line 75
    new-instance v2, Ljava/lang/StringBuffer;

    .line 76
    .line 77
    const-string v3, "Lexical rule names must be upper case, \'"

    .line 78
    .line 79
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 87
    .line 88
    .line 89
    const-string v3, "\' is not"

    .line 90
    .line 91
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    iget-object v3, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 99
    .line 100
    invoke-virtual {v3}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 109
    .line 110
    .line 111
    move-result v5

    .line 112
    invoke-virtual {v0, v2, v3, v4, v5}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {p1, v0}, Lantlr/Token;->setText(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    :cond_1
    :goto_0
    invoke-super {p0, p1, p2, p3, p4}, Lantlr/DefineGrammarSymbols;->defineRuleName(Lantlr/Token;Ljava/lang/String;ZLjava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    iget p4, p1, Lantlr/Token;->type:I

    .line 134
    .line 135
    if-ne p4, v1, :cond_2

    .line 136
    .line 137
    invoke-static {p2}, Lantlr/CodeGenerator;->encodeLexerRuleName(Ljava/lang/String;)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p2

    .line 141
    :cond_2
    iget-object p4, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 142
    .line 143
    invoke-virtual {p4, p2}, Lantlr/Grammar;->getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    check-cast p2, Lantlr/RuleSymbol;

    .line 148
    .line 149
    new-instance p4, Lantlr/RuleBlock;

    .line 150
    .line 151
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 152
    .line 153
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 158
    .line 159
    .line 160
    move-result p1

    .line 161
    invoke-direct {p4, v0, v1, p1, p3}, Lantlr/RuleBlock;-><init>(Lantlr/Grammar;Ljava/lang/String;IZ)V

    .line 162
    .line 163
    .line 164
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 165
    .line 166
    invoke-virtual {p1}, Lantlr/Grammar;->getDefaultErrorHandler()Z

    .line 167
    .line 168
    .line 169
    move-result p1

    .line 170
    invoke-virtual {p4, p1}, Lantlr/RuleBlock;->setDefaultErrorHandler(Z)V

    .line 171
    .line 172
    .line 173
    iput-object p4, p0, Lantlr/MakeGrammar;->ruleBlock:Lantlr/RuleBlock;

    .line 174
    .line 175
    iget-object p1, p0, Lantlr/MakeGrammar;->blocks:Lantlr/collections/Stack;

    .line 176
    .line 177
    new-instance p3, Lantlr/BlockContext;

    .line 178
    .line 179
    invoke-direct {p3}, Lantlr/BlockContext;-><init>()V

    .line 180
    .line 181
    .line 182
    invoke-interface {p1, p3}, Lantlr/collections/Stack;->push(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    iput-object p4, p1, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 190
    .line 191
    invoke-virtual {p2, p4}, Lantlr/RuleSymbol;->setBlock(Lantlr/RuleBlock;)V

    .line 192
    .line 193
    .line 194
    new-instance p1, Lantlr/RuleEndElement;

    .line 195
    .line 196
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 197
    .line 198
    invoke-direct {p1, p2}, Lantlr/RuleEndElement;-><init>(Lantlr/Grammar;)V

    .line 199
    .line 200
    .line 201
    iput-object p1, p0, Lantlr/MakeGrammar;->ruleEnd:Lantlr/RuleEndElement;

    .line 202
    .line 203
    invoke-virtual {p4, p1}, Lantlr/RuleBlock;->setEndElement(Lantlr/RuleEndElement;)V

    .line 204
    .line 205
    .line 206
    const/4 p1, 0x0

    .line 207
    iput p1, p0, Lantlr/MakeGrammar;->nested:I

    .line 208
    .line 209
    return-void
.end method

.method public endAlt()V
    .locals 2

    .line 1
    invoke-super {p0}, Lantlr/DefineGrammarSymbols;->endAlt()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lantlr/MakeGrammar;->nested:I

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lantlr/MakeGrammar;->ruleEnd:Lantlr/RuleEndElement;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lantlr/MakeGrammar;->addElementToCurrentAlt(Lantlr/AlternativeElement;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v0, v0, Lantlr/BlockContext;->blockEnd:Lantlr/BlockEndElement;

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Lantlr/MakeGrammar;->addElementToCurrentAlt(Lantlr/AlternativeElement;)V

    .line 21
    .line 22
    .line 23
    :goto_0
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget v1, v0, Lantlr/BlockContext;->altNum:I

    .line 28
    .line 29
    add-int/lit8 v1, v1, 0x1

    .line 30
    .line 31
    iput v1, v0, Lantlr/BlockContext;->altNum:I

    .line 32
    .line 33
    return-void
.end method

.method public endChildList()V
    .locals 2

    .line 1
    invoke-super {p0}, Lantlr/DefineGrammarSymbols;->endChildList()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lantlr/BlockEndElement;

    .line 5
    .line 6
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 7
    .line 8
    invoke-direct {v0, v1}, Lantlr/BlockEndElement;-><init>(Lantlr/Grammar;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v1, v1, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 16
    .line 17
    iput-object v1, v0, Lantlr/BlockEndElement;->block:Lantlr/AlternativeBlock;

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Lantlr/MakeGrammar;->addElementToCurrentAlt(Lantlr/AlternativeElement;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public endExceptionGroup()V
    .locals 0

    .line 1
    invoke-super {p0}, Lantlr/DefineGrammarSymbols;->endExceptionGroup()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public endExceptionSpec()V
    .locals 5

    .line 1
    invoke-super {p0}, Lantlr/DefineGrammarSymbols;->endExceptionSpec()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lantlr/MakeGrammar;->currentExceptionSpec:Lantlr/ExceptionSpec;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 9
    .line 10
    const-string v1, "exception processing internal error -- no active exception spec"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v0, v0, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 20
    .line 21
    instance-of v0, v0, Lantlr/RuleBlock;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v0, v0, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 30
    .line 31
    check-cast v0, Lantlr/RuleBlock;

    .line 32
    .line 33
    iget-object v1, p0, Lantlr/MakeGrammar;->currentExceptionSpec:Lantlr/ExceptionSpec;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lantlr/RuleBlock;->addExceptionSpec(Lantlr/ExceptionSpec;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Lantlr/BlockContext;->currentAlt()Lantlr/Alternative;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object v0, v0, Lantlr/Alternative;->exceptionSpec:Lantlr/ExceptionSpec;

    .line 48
    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 52
    .line 53
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 54
    .line 55
    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    iget-object v2, v2, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 64
    .line 65
    invoke-virtual {v2}, Lantlr/GrammarElement;->getLine()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    iget-object v3, v3, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 74
    .line 75
    invoke-virtual {v3}, Lantlr/GrammarElement;->getColumn()I

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    const-string v4, "Alternative already has an exception specification"

    .line 80
    .line 81
    invoke-virtual {v0, v4, v1, v2, v3}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0}, Lantlr/BlockContext;->currentAlt()Lantlr/Alternative;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iget-object v1, p0, Lantlr/MakeGrammar;->currentExceptionSpec:Lantlr/ExceptionSpec;

    .line 94
    .line 95
    iput-object v1, v0, Lantlr/Alternative;->exceptionSpec:Lantlr/ExceptionSpec;

    .line 96
    .line 97
    :goto_0
    const/4 v0, 0x0

    .line 98
    iput-object v0, p0, Lantlr/MakeGrammar;->currentExceptionSpec:Lantlr/ExceptionSpec;

    .line 99
    .line 100
    return-void
.end method

.method public endGrammar()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/MakeGrammar;->grammarError:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lantlr/MakeGrammar;->abortGrammar()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-super {p0}, Lantlr/DefineGrammarSymbols;->endGrammar()V

    .line 10
    .line 11
    .line 12
    :goto_0
    return-void
.end method

.method public endRule(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lantlr/DefineGrammarSymbols;->endRule(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lantlr/MakeGrammar;->blocks:Lantlr/collections/Stack;

    .line 5
    .line 6
    invoke-interface {p1}, Lantlr/collections/Stack;->pop()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Lantlr/BlockContext;

    .line 11
    .line 12
    iget-object v0, p0, Lantlr/MakeGrammar;->ruleEnd:Lantlr/RuleEndElement;

    .line 13
    .line 14
    iget-object p1, p1, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 15
    .line 16
    iput-object p1, v0, Lantlr/BlockEndElement;->block:Lantlr/AlternativeBlock;

    .line 17
    .line 18
    invoke-virtual {p1}, Lantlr/AlternativeBlock;->prepareForAnalysis()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public endSubRule()V
    .locals 8

    .line 1
    invoke-super {p0}, Lantlr/DefineGrammarSymbols;->endSubRule()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lantlr/MakeGrammar;->nested:I

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    sub-int/2addr v0, v1

    .line 8
    iput v0, p0, Lantlr/MakeGrammar;->nested:I

    .line 9
    .line 10
    iget-object v0, p0, Lantlr/MakeGrammar;->blocks:Lantlr/collections/Stack;

    .line 11
    .line 12
    invoke-interface {v0}, Lantlr/collections/Stack;->pop()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lantlr/BlockContext;

    .line 17
    .line 18
    iget-object v2, v0, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 19
    .line 20
    iget-boolean v3, v2, Lantlr/AlternativeBlock;->not:Z

    .line 21
    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    instance-of v3, v2, Lantlr/SynPredBlock;

    .line 25
    .line 26
    if-nez v3, :cond_0

    .line 27
    .line 28
    instance-of v3, v2, Lantlr/ZeroOrMoreBlock;

    .line 29
    .line 30
    if-nez v3, :cond_0

    .line 31
    .line 32
    instance-of v3, v2, Lantlr/OneOrMoreBlock;

    .line 33
    .line 34
    if-nez v3, :cond_0

    .line 35
    .line 36
    iget-object v3, p0, Lantlr/DefineGrammarSymbols;->analyzer:Lantlr/LLkAnalyzer;

    .line 37
    .line 38
    iget-object v4, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 39
    .line 40
    instance-of v4, v4, Lantlr/LexerGrammar;

    .line 41
    .line 42
    invoke-virtual {v3, v2, v4}, Lantlr/LLkAnalyzer;->subruleCanBeInverted(Lantlr/AlternativeBlock;Z)Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-nez v3, :cond_0

    .line 47
    .line 48
    const-string v3, "line.separator"

    .line 49
    .line 50
    invoke-static {v3}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    iget-object v4, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 55
    .line 56
    new-instance v5, Ljava/lang/StringBuffer;

    .line 57
    .line 58
    const-string v6, "This subrule cannot be inverted.  Only subrules of the form:"

    .line 59
    .line 60
    invoke-direct {v5, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v5, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 64
    .line 65
    .line 66
    const-string v6, "    (T1|T2|T3...) or"

    .line 67
    .line 68
    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v5, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 72
    .line 73
    .line 74
    const-string v6, "    (\'c1\'|\'c2\'|\'c3\'...)"

    .line 75
    .line 76
    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v5, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 80
    .line 81
    .line 82
    const-string v3, "may be inverted (ranges are also allowed)."

    .line 83
    .line 84
    invoke-virtual {v5, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    iget-object v5, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 92
    .line 93
    invoke-virtual {v5}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    invoke-virtual {v2}, Lantlr/GrammarElement;->getLine()I

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    invoke-virtual {v2}, Lantlr/GrammarElement;->getColumn()I

    .line 102
    .line 103
    .line 104
    move-result v7

    .line 105
    invoke-virtual {v4, v3, v5, v6, v7}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 106
    .line 107
    .line 108
    :cond_0
    instance-of v3, v2, Lantlr/SynPredBlock;

    .line 109
    .line 110
    if-eqz v3, :cond_1

    .line 111
    .line 112
    check-cast v2, Lantlr/SynPredBlock;

    .line 113
    .line 114
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    iget-object v3, v3, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 119
    .line 120
    iput-boolean v1, v3, Lantlr/AlternativeBlock;->hasASynPred:Z

    .line 121
    .line 122
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-virtual {v3}, Lantlr/BlockContext;->currentAlt()Lantlr/Alternative;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    iput-object v2, v3, Lantlr/Alternative;->synPred:Lantlr/SynPredBlock;

    .line 131
    .line 132
    iget-object v3, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 133
    .line 134
    iput-boolean v1, v3, Lantlr/Grammar;->hasSyntacticPredicate:Z

    .line 135
    .line 136
    invoke-virtual {v2, v3}, Lantlr/AlternativeBlock;->removeTrackingOfRuleRefs(Lantlr/Grammar;)V

    .line 137
    .line 138
    .line 139
    goto :goto_0

    .line 140
    :cond_1
    invoke-virtual {p0, v2}, Lantlr/MakeGrammar;->addElementToCurrentAlt(Lantlr/AlternativeElement;)V

    .line 141
    .line 142
    .line 143
    :goto_0
    iget-object v0, v0, Lantlr/BlockContext;->blockEnd:Lantlr/BlockEndElement;

    .line 144
    .line 145
    iget-object v0, v0, Lantlr/BlockEndElement;->block:Lantlr/AlternativeBlock;

    .line 146
    .line 147
    invoke-virtual {v0}, Lantlr/AlternativeBlock;->prepareForAnalysis()V

    .line 148
    .line 149
    .line 150
    return-void
.end method

.method public endTree()V
    .locals 1

    .line 1
    invoke-super {p0}, Lantlr/DefineGrammarSymbols;->endTree()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lantlr/MakeGrammar;->blocks:Lantlr/collections/Stack;

    .line 5
    .line 6
    invoke-interface {v0}, Lantlr/collections/Stack;->pop()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lantlr/BlockContext;

    .line 11
    .line 12
    iget-object v0, v0, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lantlr/MakeGrammar;->addElementToCurrentAlt(Lantlr/AlternativeElement;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public hasError()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lantlr/MakeGrammar;->grammarError:Z

    .line 3
    .line 4
    return-void
.end method

.method public noAutoGenSubRule()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Lantlr/AlternativeBlock;->setAutoGen(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public oneOrMoreSubRule()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 6
    .line 7
    iget-boolean v0, v0, Lantlr/AlternativeBlock;->not:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 12
    .line 13
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 14
    .line 15
    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    iget-object v2, v2, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 24
    .line 25
    invoke-virtual {v2}, Lantlr/GrammarElement;->getLine()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    iget-object v3, v3, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 34
    .line 35
    invoke-virtual {v3}, Lantlr/GrammarElement;->getColumn()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    const-string v4, "\'~\' cannot be applied to (...)* subrule"

    .line 40
    .line 41
    invoke-virtual {v0, v4, v1, v2, v3}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 42
    .line 43
    .line 44
    :cond_0
    new-instance v0, Lantlr/OneOrMoreBlock;

    .line 45
    .line 46
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 47
    .line 48
    invoke-direct {v0, v1}, Lantlr/OneOrMoreBlock;-><init>(Lantlr/Grammar;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    iget-object v1, v1, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 56
    .line 57
    invoke-static {v0, v1}, Lantlr/MakeGrammar;->setBlock(Lantlr/AlternativeBlock;Lantlr/AlternativeBlock;)V

    .line 58
    .line 59
    .line 60
    iget-object v1, p0, Lantlr/MakeGrammar;->blocks:Lantlr/collections/Stack;

    .line 61
    .line 62
    invoke-interface {v1}, Lantlr/collections/Stack;->pop()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Lantlr/BlockContext;

    .line 67
    .line 68
    iget-object v2, p0, Lantlr/MakeGrammar;->blocks:Lantlr/collections/Stack;

    .line 69
    .line 70
    new-instance v3, Lantlr/BlockContext;

    .line 71
    .line 72
    invoke-direct {v3}, Lantlr/BlockContext;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-interface {v2, v3}, Lantlr/collections/Stack;->push(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    iput-object v0, v2, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 83
    .line 84
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    iget-object v1, v1, Lantlr/BlockContext;->blockEnd:Lantlr/BlockEndElement;

    .line 89
    .line 90
    iput-object v1, v2, Lantlr/BlockContext;->blockEnd:Lantlr/BlockEndElement;

    .line 91
    .line 92
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    iget-object v1, v1, Lantlr/BlockContext;->blockEnd:Lantlr/BlockEndElement;

    .line 97
    .line 98
    iput-object v0, v1, Lantlr/BlockEndElement;->block:Lantlr/AlternativeBlock;

    .line 99
    .line 100
    return-void
.end method

.method public optionalSubRule()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 6
    .line 7
    iget-boolean v0, v0, Lantlr/AlternativeBlock;->not:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 12
    .line 13
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 14
    .line 15
    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    iget-object v2, v2, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 24
    .line 25
    invoke-virtual {v2}, Lantlr/GrammarElement;->getLine()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    iget-object v3, v3, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 34
    .line 35
    invoke-virtual {v3}, Lantlr/GrammarElement;->getColumn()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    const-string v4, "\'~\' cannot be applied to (...)? subrule"

    .line 40
    .line 41
    invoke-virtual {v0, v4, v1, v2, v3}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 42
    .line 43
    .line 44
    :cond_0
    const/4 v0, 0x0

    .line 45
    invoke-virtual {p0, v0}, Lantlr/MakeGrammar;->beginAlt(Z)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lantlr/MakeGrammar;->endAlt()V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public refAction(Lantlr/Token;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lantlr/DefineGrammarSymbols;->refAction(Lantlr/Token;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v0, v0, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    iput-boolean v1, v0, Lantlr/AlternativeBlock;->hasAnAction:Z

    .line 12
    .line 13
    new-instance v0, Lantlr/ActionElement;

    .line 14
    .line 15
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 16
    .line 17
    invoke-direct {v0, v1, p1}, Lantlr/ActionElement;-><init>(Lantlr/Grammar;Lantlr/Token;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v0}, Lantlr/MakeGrammar;->addElementToCurrentAlt(Lantlr/AlternativeElement;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public refArgAction(Lantlr/Token;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 6
    .line 7
    check-cast v0, Lantlr/RuleBlock;

    .line 8
    .line 9
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, v0, Lantlr/RuleBlock;->argAction:Ljava/lang/String;

    .line 14
    .line 15
    return-void
.end method

.method public refCharLiteral(Lantlr/Token;Lantlr/Token;ZIZ)V
    .locals 4

    .line 1
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    instance-of v1, v0, Lantlr/LexerGrammar;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 8
    .line 9
    invoke-virtual {v0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 14
    .line 15
    .line 16
    move-result p4

    .line 17
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const-string p5, "Character literal only valid in lexer"

    .line 22
    .line 23
    invoke-virtual {p2, p5, p3, p4, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-super/range {p0 .. p5}, Lantlr/DefineGrammarSymbols;->refCharLiteral(Lantlr/Token;Lantlr/Token;ZIZ)V

    .line 28
    .line 29
    .line 30
    new-instance v0, Lantlr/CharLiteralElement;

    .line 31
    .line 32
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 33
    .line 34
    check-cast v1, Lantlr/LexerGrammar;

    .line 35
    .line 36
    invoke-direct {v0, v1, p1, p3, p4}, Lantlr/CharLiteralElement;-><init>(Lantlr/LexerGrammar;Lantlr/Token;ZI)V

    .line 37
    .line 38
    .line 39
    iget-object p3, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 40
    .line 41
    check-cast p3, Lantlr/LexerGrammar;

    .line 42
    .line 43
    iget-boolean p3, p3, Lantlr/LexerGrammar;->caseSensitive:Z

    .line 44
    .line 45
    if-nez p3, :cond_1

    .line 46
    .line 47
    invoke-virtual {v0}, Lantlr/GrammarAtom;->getType()I

    .line 48
    .line 49
    .line 50
    move-result p3

    .line 51
    const/16 p4, 0x80

    .line 52
    .line 53
    if-ge p3, p4, :cond_1

    .line 54
    .line 55
    invoke-virtual {v0}, Lantlr/GrammarAtom;->getType()I

    .line 56
    .line 57
    .line 58
    move-result p3

    .line 59
    int-to-char p3, p3

    .line 60
    invoke-static {p3}, Ljava/lang/Character;->toLowerCase(C)C

    .line 61
    .line 62
    .line 63
    move-result p3

    .line 64
    invoke-virtual {v0}, Lantlr/GrammarAtom;->getType()I

    .line 65
    .line 66
    .line 67
    move-result p4

    .line 68
    int-to-char p4, p4

    .line 69
    if-eq p3, p4, :cond_1

    .line 70
    .line 71
    iget-object p3, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 72
    .line 73
    iget-object p4, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 74
    .line 75
    invoke-virtual {p4}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p4

    .line 79
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    const-string v3, "Character literal must be lowercase when caseSensitive=false"

    .line 88
    .line 89
    invoke-virtual {p3, v3, p4, v1, v2}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 90
    .line 91
    .line 92
    :cond_1
    invoke-virtual {p0, v0}, Lantlr/MakeGrammar;->addElementToCurrentAlt(Lantlr/AlternativeElement;)V

    .line 93
    .line 94
    .line 95
    invoke-direct {p0, v0, p2}, Lantlr/MakeGrammar;->labelElement(Lantlr/AlternativeElement;Lantlr/Token;)V

    .line 96
    .line 97
    .line 98
    iget-object p2, p0, Lantlr/MakeGrammar;->ruleBlock:Lantlr/RuleBlock;

    .line 99
    .line 100
    invoke-virtual {p2}, Lantlr/RuleBlock;->getIgnoreRule()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    if-nez p5, :cond_2

    .line 105
    .line 106
    if-eqz p2, :cond_2

    .line 107
    .line 108
    invoke-direct {p0, p2, p1}, Lantlr/MakeGrammar;->createOptionalRuleRef(Ljava/lang/String;Lantlr/Token;)Lantlr/AlternativeBlock;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {p0, p1}, Lantlr/MakeGrammar;->addElementToCurrentAlt(Lantlr/AlternativeElement;)V

    .line 113
    .line 114
    .line 115
    :cond_2
    return-void
.end method

.method public refCharRange(Lantlr/Token;Lantlr/Token;Lantlr/Token;IZ)V
    .locals 7

    .line 1
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    instance-of v1, v0, Lantlr/LexerGrammar;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 8
    .line 9
    invoke-virtual {v0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 14
    .line 15
    .line 16
    move-result p4

    .line 17
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const-string p5, "Character range only valid in lexer"

    .line 22
    .line 23
    invoke-virtual {p2, p5, p3, p4, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, Lantlr/ANTLRLexer;->tokenTypeForCharLiteral(Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-static {v1}, Lantlr/ANTLRLexer;->tokenTypeForCharLiteral(Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-ge v1, v0, :cond_1

    .line 44
    .line 45
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 46
    .line 47
    iget-object p3, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 48
    .line 49
    invoke-virtual {p3}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 54
    .line 55
    .line 56
    move-result p4

    .line 57
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    const-string p5, "Malformed range."

    .line 62
    .line 63
    invoke-virtual {p2, p5, p3, p4, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_1
    iget-object v2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 68
    .line 69
    check-cast v2, Lantlr/LexerGrammar;

    .line 70
    .line 71
    iget-boolean v2, v2, Lantlr/LexerGrammar;->caseSensitive:Z

    .line 72
    .line 73
    if-nez v2, :cond_3

    .line 74
    .line 75
    const-string v2, "Character literal must be lowercase when caseSensitive=false"

    .line 76
    .line 77
    const/16 v3, 0x80

    .line 78
    .line 79
    if-ge v0, v3, :cond_2

    .line 80
    .line 81
    int-to-char v0, v0

    .line 82
    invoke-static {v0}, Ljava/lang/Character;->toLowerCase(C)C

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    if-eq v4, v0, :cond_2

    .line 87
    .line 88
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 89
    .line 90
    iget-object v4, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 91
    .line 92
    invoke-virtual {v4}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    invoke-virtual {v0, v2, v4, v5, v6}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 105
    .line 106
    .line 107
    :cond_2
    if-ge v1, v3, :cond_3

    .line 108
    .line 109
    int-to-char v0, v1

    .line 110
    invoke-static {v0}, Ljava/lang/Character;->toLowerCase(C)C

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    if-eq v1, v0, :cond_3

    .line 115
    .line 116
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 117
    .line 118
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 119
    .line 120
    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 129
    .line 130
    .line 131
    move-result v4

    .line 132
    invoke-virtual {v0, v2, v1, v3, v4}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 133
    .line 134
    .line 135
    :cond_3
    invoke-super/range {p0 .. p5}, Lantlr/DefineGrammarSymbols;->refCharRange(Lantlr/Token;Lantlr/Token;Lantlr/Token;IZ)V

    .line 136
    .line 137
    .line 138
    new-instance v0, Lantlr/CharRangeElement;

    .line 139
    .line 140
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 141
    .line 142
    check-cast v1, Lantlr/LexerGrammar;

    .line 143
    .line 144
    invoke-direct {v0, v1, p1, p2, p4}, Lantlr/CharRangeElement;-><init>(Lantlr/LexerGrammar;Lantlr/Token;Lantlr/Token;I)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p0, v0}, Lantlr/MakeGrammar;->addElementToCurrentAlt(Lantlr/AlternativeElement;)V

    .line 148
    .line 149
    .line 150
    invoke-direct {p0, v0, p3}, Lantlr/MakeGrammar;->labelElement(Lantlr/AlternativeElement;Lantlr/Token;)V

    .line 151
    .line 152
    .line 153
    iget-object p2, p0, Lantlr/MakeGrammar;->ruleBlock:Lantlr/RuleBlock;

    .line 154
    .line 155
    invoke-virtual {p2}, Lantlr/RuleBlock;->getIgnoreRule()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    if-nez p5, :cond_4

    .line 160
    .line 161
    if-eqz p2, :cond_4

    .line 162
    .line 163
    invoke-direct {p0, p2, p1}, Lantlr/MakeGrammar;->createOptionalRuleRef(Ljava/lang/String;Lantlr/Token;)Lantlr/AlternativeBlock;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-virtual {p0, p1}, Lantlr/MakeGrammar;->addElementToCurrentAlt(Lantlr/AlternativeElement;)V

    .line 168
    .line 169
    .line 170
    :cond_4
    return-void
.end method

.method public refElementOption(Lantlr/Token;Lantlr/Token;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lantlr/BlockContext;->currentElement()Lantlr/AlternativeElement;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, Lantlr/StringLiteralElement;

    .line 10
    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    instance-of v1, v0, Lantlr/TokenRefElement;

    .line 14
    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    instance-of v1, v0, Lantlr/WildcardElement;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 23
    .line 24
    new-instance v0, Ljava/lang/StringBuffer;

    .line 25
    .line 26
    const-string v1, "cannot use element option ("

    .line 27
    .line 28
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 36
    .line 37
    .line 38
    const-string v1, ") for this kind of element"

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
    move-result-object v0

    .line 47
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 48
    .line 49
    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    invoke-virtual {p2, v0, v1, v2, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    :goto_0
    check-cast v0, Lantlr/GrammarAtom;

    .line 66
    .line 67
    invoke-virtual {v0, p1, p2}, Lantlr/GrammarAtom;->setOption(Lantlr/Token;Lantlr/Token;)V

    .line 68
    .line 69
    .line 70
    :goto_1
    return-void
.end method

.method public refExceptionHandler(Lantlr/Token;Lantlr/Token;)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Lantlr/DefineGrammarSymbols;->refExceptionHandler(Lantlr/Token;Lantlr/Token;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lantlr/MakeGrammar;->currentExceptionSpec:Lantlr/ExceptionSpec;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 9
    .line 10
    const-string v1, "exception handler processing internal error"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lantlr/MakeGrammar;->currentExceptionSpec:Lantlr/ExceptionSpec;

    .line 16
    .line 17
    new-instance v1, Lantlr/ExceptionHandler;

    .line 18
    .line 19
    invoke-direct {v1, p1, p2}, Lantlr/ExceptionHandler;-><init>(Lantlr/Token;Lantlr/Token;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lantlr/ExceptionSpec;->addHandler(Lantlr/ExceptionHandler;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public refInitAction(Lantlr/Token;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lantlr/DefineGrammarSymbols;->refAction(Lantlr/Token;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v0, v0, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 9
    .line 10
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {v0, p1}, Lantlr/AlternativeBlock;->setInitAction(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public refMemberAction(Lantlr/Token;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    iput-object p1, v0, Lantlr/Grammar;->classMemberAction:Lantlr/Token;

    .line 4
    .line 5
    return-void
.end method

.method public refPreambleAction(Lantlr/Token;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lantlr/DefineGrammarSymbols;->refPreambleAction(Lantlr/Token;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public refReturnAction(Lantlr/Token;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    instance-of v0, v0, Lantlr/LexerGrammar;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v0, v0, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 12
    .line 13
    check-cast v0, Lantlr/RuleBlock;

    .line 14
    .line 15
    invoke-virtual {v0}, Lantlr/RuleBlock;->getRuleName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, Lantlr/CodeGenerator;->encodeLexerRuleName(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Lantlr/Grammar;->getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lantlr/RuleSymbol;

    .line 30
    .line 31
    iget-object v0, v0, Lantlr/RuleSymbol;->access:Ljava/lang/String;

    .line 32
    .line 33
    const-string v1, "public"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 42
    .line 43
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 44
    .line 45
    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    const-string v3, "public Lexical rules cannot specify return type"

    .line 58
    .line 59
    invoke-virtual {v0, v3, v1, v2, p1}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_0
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iget-object v0, v0, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 68
    .line 69
    check-cast v0, Lantlr/RuleBlock;

    .line 70
    .line 71
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iput-object p1, v0, Lantlr/RuleBlock;->returnAction:Ljava/lang/String;

    .line 76
    .line 77
    return-void
.end method

.method public refRule(Lantlr/Token;Lantlr/Token;Lantlr/Token;Lantlr/Token;I)V
    .locals 6

    .line 1
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    instance-of v1, v0, Lantlr/LexerGrammar;

    .line 4
    .line 5
    const/16 v2, 0x18

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    iget v1, p2, Lantlr/Token;->type:I

    .line 10
    .line 11
    if-eq v1, v2, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 14
    .line 15
    new-instance p3, Ljava/lang/StringBuffer;

    .line 16
    .line 17
    const-string p4, "Parser rule "

    .line 18
    .line 19
    invoke-direct {p3, p4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-virtual {p3, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 27
    .line 28
    .line 29
    const-string p2, " referenced in lexer"

    .line 30
    .line 31
    invoke-virtual {p3, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-virtual {p1, p2}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_0
    const/4 v1, 0x2

    .line 43
    if-ne p5, v1, :cond_1

    .line 44
    .line 45
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 46
    .line 47
    invoke-virtual {v0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    const-string v5, "AST specification ^ not allowed in lexer"

    .line 60
    .line 61
    invoke-virtual {v1, v5, v0, v3, v4}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 62
    .line 63
    .line 64
    :cond_1
    invoke-super/range {p0 .. p5}, Lantlr/DefineGrammarSymbols;->refRule(Lantlr/Token;Lantlr/Token;Lantlr/Token;Lantlr/Token;I)V

    .line 65
    .line 66
    .line 67
    new-instance v0, Lantlr/RuleRefElement;

    .line 68
    .line 69
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 70
    .line 71
    invoke-direct {v0, v1, p2, p5}, Lantlr/RuleRefElement;-><init>(Lantlr/Grammar;Lantlr/Token;I)V

    .line 72
    .line 73
    .line 74
    iput-object v0, p0, Lantlr/MakeGrammar;->lastRuleRef:Lantlr/RuleRefElement;

    .line 75
    .line 76
    if-eqz p4, :cond_2

    .line 77
    .line 78
    invoke-virtual {p4}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p4

    .line 82
    invoke-virtual {v0, p4}, Lantlr/RuleRefElement;->setArgs(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    :cond_2
    if-eqz p1, :cond_3

    .line 86
    .line 87
    iget-object p4, p0, Lantlr/MakeGrammar;->lastRuleRef:Lantlr/RuleRefElement;

    .line 88
    .line 89
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {p4, p1}, Lantlr/RuleRefElement;->setIdAssign(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    :cond_3
    iget-object p1, p0, Lantlr/MakeGrammar;->lastRuleRef:Lantlr/RuleRefElement;

    .line 97
    .line 98
    invoke-virtual {p0, p1}, Lantlr/MakeGrammar;->addElementToCurrentAlt(Lantlr/AlternativeElement;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    iget p2, p2, Lantlr/Token;->type:I

    .line 106
    .line 107
    if-ne p2, v2, :cond_4

    .line 108
    .line 109
    invoke-static {p1}, Lantlr/CodeGenerator;->encodeLexerRuleName(Ljava/lang/String;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    :cond_4
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 114
    .line 115
    invoke-virtual {p2, p1}, Lantlr/Grammar;->getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    check-cast p1, Lantlr/RuleSymbol;

    .line 120
    .line 121
    iget-object p2, p0, Lantlr/MakeGrammar;->lastRuleRef:Lantlr/RuleRefElement;

    .line 122
    .line 123
    invoke-virtual {p1, p2}, Lantlr/RuleSymbol;->addReference(Lantlr/RuleRefElement;)V

    .line 124
    .line 125
    .line 126
    iget-object p1, p0, Lantlr/MakeGrammar;->lastRuleRef:Lantlr/RuleRefElement;

    .line 127
    .line 128
    invoke-direct {p0, p1, p3}, Lantlr/MakeGrammar;->labelElement(Lantlr/AlternativeElement;Lantlr/Token;)V

    .line 129
    .line 130
    .line 131
    return-void
.end method

.method public refSemPred(Lantlr/Token;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lantlr/DefineGrammarSymbols;->refSemPred(Lantlr/Token;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lantlr/BlockContext;->currentAlt()Lantlr/Alternative;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lantlr/Alternative;->atStart()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lantlr/BlockContext;->currentAlt()Lantlr/Alternative;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, v0, Lantlr/Alternative;->semPred:Ljava/lang/String;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance v0, Lantlr/ActionElement;

    .line 34
    .line 35
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 36
    .line 37
    invoke-direct {v0, v1, p1}, Lantlr/ActionElement;-><init>(Lantlr/Grammar;Lantlr/Token;)V

    .line 38
    .line 39
    .line 40
    const/4 p1, 0x1

    .line 41
    iput-boolean p1, v0, Lantlr/ActionElement;->isSemPred:Z

    .line 42
    .line 43
    invoke-virtual {p0, v0}, Lantlr/MakeGrammar;->addElementToCurrentAlt(Lantlr/AlternativeElement;)V

    .line 44
    .line 45
    .line 46
    :goto_0
    return-void
.end method

.method public refStringLiteral(Lantlr/Token;Lantlr/Token;IZ)V
    .locals 5

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lantlr/DefineGrammarSymbols;->refStringLiteral(Lantlr/Token;Lantlr/Token;IZ)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 5
    .line 6
    instance-of v1, v0, Lantlr/TreeWalkerGrammar;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-ne p3, v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 14
    .line 15
    invoke-virtual {v0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    const-string v4, "^ not allowed in here for tree-walker"

    .line 28
    .line 29
    invoke-virtual {v1, v4, v0, v2, v3}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 30
    .line 31
    .line 32
    :cond_0
    new-instance v0, Lantlr/StringLiteralElement;

    .line 33
    .line 34
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 35
    .line 36
    invoke-direct {v0, v1, p1, p3}, Lantlr/StringLiteralElement;-><init>(Lantlr/Grammar;Lantlr/Token;I)V

    .line 37
    .line 38
    .line 39
    iget-object p3, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 40
    .line 41
    instance-of v1, p3, Lantlr/LexerGrammar;

    .line 42
    .line 43
    if-eqz v1, :cond_3

    .line 44
    .line 45
    check-cast p3, Lantlr/LexerGrammar;

    .line 46
    .line 47
    iget-boolean p3, p3, Lantlr/LexerGrammar;->caseSensitive:Z

    .line 48
    .line 49
    if-nez p3, :cond_3

    .line 50
    .line 51
    const/4 p3, 0x1

    .line 52
    const/4 v1, 0x1

    .line 53
    :goto_0
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    sub-int/2addr v2, p3

    .line 62
    if-lt v1, v2, :cond_1

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v2, v1}, Ljava/lang/String;->charAt(I)C

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    const/16 v3, 0x80

    .line 74
    .line 75
    if-ge v2, v3, :cond_2

    .line 76
    .line 77
    invoke-static {v2}, Ljava/lang/Character;->toLowerCase(C)C

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-eq v3, v2, :cond_2

    .line 82
    .line 83
    iget-object p3, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 84
    .line 85
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 86
    .line 87
    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    const-string v4, "Characters of string literal must be lowercase when caseSensitive=false"

    .line 100
    .line 101
    invoke-virtual {p3, v4, v1, v2, v3}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_3
    :goto_1
    invoke-virtual {p0, v0}, Lantlr/MakeGrammar;->addElementToCurrentAlt(Lantlr/AlternativeElement;)V

    .line 109
    .line 110
    .line 111
    invoke-direct {p0, v0, p2}, Lantlr/MakeGrammar;->labelElement(Lantlr/AlternativeElement;Lantlr/Token;)V

    .line 112
    .line 113
    .line 114
    iget-object p2, p0, Lantlr/MakeGrammar;->ruleBlock:Lantlr/RuleBlock;

    .line 115
    .line 116
    invoke-virtual {p2}, Lantlr/RuleBlock;->getIgnoreRule()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    if-nez p4, :cond_4

    .line 121
    .line 122
    if-eqz p2, :cond_4

    .line 123
    .line 124
    invoke-direct {p0, p2, p1}, Lantlr/MakeGrammar;->createOptionalRuleRef(Ljava/lang/String;Lantlr/Token;)Lantlr/AlternativeBlock;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-virtual {p0, p1}, Lantlr/MakeGrammar;->addElementToCurrentAlt(Lantlr/AlternativeElement;)V

    .line 129
    .line 130
    .line 131
    :cond_4
    return-void
.end method

.method public refToken(Lantlr/Token;Lantlr/Token;Lantlr/Token;Lantlr/Token;ZIZ)V
    .locals 6

    .line 1
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    instance-of v1, v0, Lantlr/LexerGrammar;

    .line 4
    .line 5
    if-eqz v1, :cond_2

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    if-ne p6, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 11
    .line 12
    invoke-virtual {v0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    const-string v4, "AST specification ^ not allowed in lexer"

    .line 25
    .line 26
    invoke-virtual {v1, v4, v0, v2, v3}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    :cond_0
    if-eqz p5, :cond_1

    .line 30
    .line 31
    iget-object p5, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 32
    .line 33
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 34
    .line 35
    invoke-virtual {v0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    const-string v3, "~TOKEN is not allowed in lexer"

    .line 48
    .line 49
    invoke-virtual {p5, v3, v0, v1, v2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 50
    .line 51
    .line 52
    :cond_1
    move-object v0, p0

    .line 53
    move-object v1, p1

    .line 54
    move-object v2, p2

    .line 55
    move-object v3, p3

    .line 56
    move-object v4, p4

    .line 57
    move v5, p6

    .line 58
    invoke-virtual/range {v0 .. v5}, Lantlr/MakeGrammar;->refRule(Lantlr/Token;Lantlr/Token;Lantlr/Token;Lantlr/Token;I)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lantlr/MakeGrammar;->ruleBlock:Lantlr/RuleBlock;

    .line 62
    .line 63
    invoke-virtual {p1}, Lantlr/RuleBlock;->getIgnoreRule()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    if-nez p7, :cond_5

    .line 68
    .line 69
    if-eqz p1, :cond_5

    .line 70
    .line 71
    invoke-direct {p0, p1, p2}, Lantlr/MakeGrammar;->createOptionalRuleRef(Ljava/lang/String;Lantlr/Token;)Lantlr/AlternativeBlock;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p0, p1}, Lantlr/MakeGrammar;->addElementToCurrentAlt(Lantlr/AlternativeElement;)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_2
    if-eqz p1, :cond_3

    .line 80
    .line 81
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 82
    .line 83
    invoke-virtual {v0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    const-string v4, "Assignment from token reference only allowed in lexer"

    .line 96
    .line 97
    invoke-virtual {v1, v4, v0, v2, v3}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 98
    .line 99
    .line 100
    :cond_3
    if-eqz p4, :cond_4

    .line 101
    .line 102
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 103
    .line 104
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 105
    .line 106
    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-virtual {p4}, Lantlr/Token;->getLine()I

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    invoke-virtual {p4}, Lantlr/Token;->getColumn()I

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    const-string v4, "Token reference arguments only allowed in lexer"

    .line 119
    .line 120
    invoke-virtual {v0, v4, v1, v2, v3}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 121
    .line 122
    .line 123
    :cond_4
    invoke-super/range {p0 .. p7}, Lantlr/DefineGrammarSymbols;->refToken(Lantlr/Token;Lantlr/Token;Lantlr/Token;Lantlr/Token;ZIZ)V

    .line 124
    .line 125
    .line 126
    new-instance p1, Lantlr/TokenRefElement;

    .line 127
    .line 128
    iget-object p4, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 129
    .line 130
    invoke-direct {p1, p4, p2, p5, p6}, Lantlr/TokenRefElement;-><init>(Lantlr/Grammar;Lantlr/Token;ZI)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0, p1}, Lantlr/MakeGrammar;->addElementToCurrentAlt(Lantlr/AlternativeElement;)V

    .line 134
    .line 135
    .line 136
    invoke-direct {p0, p1, p3}, Lantlr/MakeGrammar;->labelElement(Lantlr/AlternativeElement;Lantlr/Token;)V

    .line 137
    .line 138
    .line 139
    :cond_5
    :goto_0
    return-void
.end method

.method public refTokenRange(Lantlr/Token;Lantlr/Token;Lantlr/Token;IZ)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    instance-of v1, v0, Lantlr/LexerGrammar;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 8
    .line 9
    invoke-virtual {v0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 14
    .line 15
    .line 16
    move-result p4

    .line 17
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const-string p5, "Token range not allowed in lexer"

    .line 22
    .line 23
    invoke-virtual {p2, p5, p3, p4, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-super/range {p0 .. p5}, Lantlr/DefineGrammarSymbols;->refTokenRange(Lantlr/Token;Lantlr/Token;Lantlr/Token;IZ)V

    .line 28
    .line 29
    .line 30
    new-instance p5, Lantlr/TokenRangeElement;

    .line 31
    .line 32
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 33
    .line 34
    invoke-direct {p5, v0, p1, p2, p4}, Lantlr/TokenRangeElement;-><init>(Lantlr/Grammar;Lantlr/Token;Lantlr/Token;I)V

    .line 35
    .line 36
    .line 37
    iget p2, p5, Lantlr/TokenRangeElement;->end:I

    .line 38
    .line 39
    iget p4, p5, Lantlr/TokenRangeElement;->begin:I

    .line 40
    .line 41
    if-ge p2, p4, :cond_1

    .line 42
    .line 43
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 44
    .line 45
    iget-object p3, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 46
    .line 47
    invoke-virtual {p3}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p3

    .line 51
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 52
    .line 53
    .line 54
    move-result p4

    .line 55
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    const-string p5, "Malformed range."

    .line 60
    .line 61
    invoke-virtual {p2, p5, p3, p4, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_1
    invoke-virtual {p0, p5}, Lantlr/MakeGrammar;->addElementToCurrentAlt(Lantlr/AlternativeElement;)V

    .line 66
    .line 67
    .line 68
    invoke-direct {p0, p5, p3}, Lantlr/MakeGrammar;->labelElement(Lantlr/AlternativeElement;Lantlr/Token;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public refTokensSpecElementOption(Lantlr/Token;Lantlr/Token;Lantlr/Token;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 4
    .line 5
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v0, v1}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 16
    .line 17
    new-instance v2, Ljava/lang/StringBuffer;

    .line 18
    .line 19
    const-string v3, "cannot find "

    .line 20
    .line 21
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 29
    .line 30
    .line 31
    const-string p1, "in tokens {...}"

    .line 32
    .line 33
    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {v1, p1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const-string v1, "AST"

    .line 48
    .line 49
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_1

    .line 54
    .line 55
    invoke-virtual {p3}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {v0, p1}, Lantlr/TokenSymbol;->setASTNodeType(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 64
    .line 65
    iget-object p1, p1, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 66
    .line 67
    new-instance p3, Ljava/lang/StringBuffer;

    .line 68
    .line 69
    const-string v0, "invalid tokens {...} element option:"

    .line 70
    .line 71
    invoke-direct {p3, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {p3, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p3

    .line 85
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 86
    .line 87
    invoke-virtual {v0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 96
    .line 97
    .line 98
    move-result p2

    .line 99
    invoke-virtual {p1, p3, v0, v1, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 100
    .line 101
    .line 102
    :goto_0
    return-void
.end method

.method public refTreeSpecifier(Lantlr/Token;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lantlr/BlockContext;->currentAlt()Lantlr/Alternative;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object p1, v0, Lantlr/Alternative;->treeSpecifier:Lantlr/Token;

    .line 10
    .line 11
    return-void
.end method

.method public refWildcard(Lantlr/Token;Lantlr/Token;I)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2, p3}, Lantlr/DefineGrammarSymbols;->refWildcard(Lantlr/Token;Lantlr/Token;I)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lantlr/WildcardElement;

    .line 5
    .line 6
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 7
    .line 8
    invoke-direct {v0, v1, p1, p3}, Lantlr/WildcardElement;-><init>(Lantlr/Grammar;Lantlr/Token;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lantlr/MakeGrammar;->addElementToCurrentAlt(Lantlr/AlternativeElement;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0, v0, p2}, Lantlr/MakeGrammar;->labelElement(Lantlr/AlternativeElement;Lantlr/Token;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public reset()V
    .locals 2

    .line 1
    invoke-super {p0}, Lantlr/DefineGrammarSymbols;->reset()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lantlr/collections/impl/LList;

    .line 5
    .line 6
    invoke-direct {v0}, Lantlr/collections/impl/LList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lantlr/MakeGrammar;->blocks:Lantlr/collections/Stack;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lantlr/MakeGrammar;->lastRuleRef:Lantlr/RuleRefElement;

    .line 13
    .line 14
    iput-object v0, p0, Lantlr/MakeGrammar;->ruleEnd:Lantlr/RuleEndElement;

    .line 15
    .line 16
    iput-object v0, p0, Lantlr/MakeGrammar;->ruleBlock:Lantlr/RuleBlock;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    iput v1, p0, Lantlr/MakeGrammar;->nested:I

    .line 20
    .line 21
    iput-object v0, p0, Lantlr/MakeGrammar;->currentExceptionSpec:Lantlr/ExceptionSpec;

    .line 22
    .line 23
    iput-boolean v1, p0, Lantlr/MakeGrammar;->grammarError:Z

    .line 24
    .line 25
    return-void
.end method

.method public setArgOfRuleRef(Lantlr/Token;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lantlr/DefineGrammarSymbols;->setArgOfRuleRef(Lantlr/Token;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lantlr/MakeGrammar;->lastRuleRef:Lantlr/RuleRefElement;

    .line 5
    .line 6
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {v0, p1}, Lantlr/RuleRefElement;->setArgs(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public setRuleOption(Lantlr/Token;Lantlr/Token;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/MakeGrammar;->ruleBlock:Lantlr/RuleBlock;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lantlr/RuleBlock;->setOption(Lantlr/Token;Lantlr/Token;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setSubruleOption(Lantlr/Token;Lantlr/Token;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, Lantlr/AlternativeBlock;->setOption(Lantlr/Token;Lantlr/Token;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public setUserExceptions(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 6
    .line 7
    check-cast v0, Lantlr/RuleBlock;

    .line 8
    .line 9
    iput-object p1, v0, Lantlr/RuleBlock;->throwsSpec:Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method

.method public synPred()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 6
    .line 7
    iget-boolean v0, v0, Lantlr/AlternativeBlock;->not:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 12
    .line 13
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 14
    .line 15
    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    iget-object v2, v2, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 24
    .line 25
    invoke-virtual {v2}, Lantlr/GrammarElement;->getLine()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    iget-object v3, v3, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 34
    .line 35
    invoke-virtual {v3}, Lantlr/GrammarElement;->getColumn()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    const-string v4, "\'~\' cannot be applied to syntactic predicate"

    .line 40
    .line 41
    invoke-virtual {v0, v4, v1, v2, v3}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 42
    .line 43
    .line 44
    :cond_0
    new-instance v0, Lantlr/SynPredBlock;

    .line 45
    .line 46
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 47
    .line 48
    invoke-direct {v0, v1}, Lantlr/SynPredBlock;-><init>(Lantlr/Grammar;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    iget-object v1, v1, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 56
    .line 57
    invoke-static {v0, v1}, Lantlr/MakeGrammar;->setBlock(Lantlr/AlternativeBlock;Lantlr/AlternativeBlock;)V

    .line 58
    .line 59
    .line 60
    iget-object v1, p0, Lantlr/MakeGrammar;->blocks:Lantlr/collections/Stack;

    .line 61
    .line 62
    invoke-interface {v1}, Lantlr/collections/Stack;->pop()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Lantlr/BlockContext;

    .line 67
    .line 68
    iget-object v2, p0, Lantlr/MakeGrammar;->blocks:Lantlr/collections/Stack;

    .line 69
    .line 70
    new-instance v3, Lantlr/BlockContext;

    .line 71
    .line 72
    invoke-direct {v3}, Lantlr/BlockContext;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-interface {v2, v3}, Lantlr/collections/Stack;->push(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    iput-object v0, v2, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 83
    .line 84
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    iget-object v1, v1, Lantlr/BlockContext;->blockEnd:Lantlr/BlockEndElement;

    .line 89
    .line 90
    iput-object v1, v2, Lantlr/BlockContext;->blockEnd:Lantlr/BlockEndElement;

    .line 91
    .line 92
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    iget-object v1, v1, Lantlr/BlockContext;->blockEnd:Lantlr/BlockEndElement;

    .line 97
    .line 98
    iput-object v0, v1, Lantlr/BlockEndElement;->block:Lantlr/AlternativeBlock;

    .line 99
    .line 100
    return-void
.end method

.method public zeroOrMoreSubRule()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 6
    .line 7
    iget-boolean v0, v0, Lantlr/AlternativeBlock;->not:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 12
    .line 13
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 14
    .line 15
    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    iget-object v2, v2, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 24
    .line 25
    invoke-virtual {v2}, Lantlr/GrammarElement;->getLine()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    iget-object v3, v3, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 34
    .line 35
    invoke-virtual {v3}, Lantlr/GrammarElement;->getColumn()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    const-string v4, "\'~\' cannot be applied to (...)+ subrule"

    .line 40
    .line 41
    invoke-virtual {v0, v4, v1, v2, v3}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 42
    .line 43
    .line 44
    :cond_0
    new-instance v0, Lantlr/ZeroOrMoreBlock;

    .line 45
    .line 46
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 47
    .line 48
    invoke-direct {v0, v1}, Lantlr/ZeroOrMoreBlock;-><init>(Lantlr/Grammar;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    iget-object v1, v1, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 56
    .line 57
    invoke-static {v0, v1}, Lantlr/MakeGrammar;->setBlock(Lantlr/AlternativeBlock;Lantlr/AlternativeBlock;)V

    .line 58
    .line 59
    .line 60
    iget-object v1, p0, Lantlr/MakeGrammar;->blocks:Lantlr/collections/Stack;

    .line 61
    .line 62
    invoke-interface {v1}, Lantlr/collections/Stack;->pop()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Lantlr/BlockContext;

    .line 67
    .line 68
    iget-object v2, p0, Lantlr/MakeGrammar;->blocks:Lantlr/collections/Stack;

    .line 69
    .line 70
    new-instance v3, Lantlr/BlockContext;

    .line 71
    .line 72
    invoke-direct {v3}, Lantlr/BlockContext;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-interface {v2, v3}, Lantlr/collections/Stack;->push(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    iput-object v0, v2, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 83
    .line 84
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    iget-object v1, v1, Lantlr/BlockContext;->blockEnd:Lantlr/BlockEndElement;

    .line 89
    .line 90
    iput-object v1, v2, Lantlr/BlockContext;->blockEnd:Lantlr/BlockEndElement;

    .line 91
    .line 92
    invoke-virtual {p0}, Lantlr/MakeGrammar;->context()Lantlr/BlockContext;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    iget-object v1, v1, Lantlr/BlockContext;->blockEnd:Lantlr/BlockEndElement;

    .line 97
    .line 98
    iput-object v0, v1, Lantlr/BlockEndElement;->block:Lantlr/AlternativeBlock;

    .line 99
    .line 100
    return-void
.end method
