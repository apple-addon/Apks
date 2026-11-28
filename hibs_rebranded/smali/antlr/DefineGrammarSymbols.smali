.class public Lantlr/DefineGrammarSymbols;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lantlr/ANTLRGrammarParseBehavior;


# static fields
.field static final DEFAULT_TOKENMANAGER_NAME:Ljava/lang/String; = "*default"


# instance fields
.field analyzer:Lantlr/LLkAnalyzer;

.field args:[Ljava/lang/String;

.field protected grammar:Lantlr/Grammar;

.field protected grammars:Ljava/util/Hashtable;

.field protected headerActions:Ljava/util/Hashtable;

.field language:Ljava/lang/String;

.field protected numLexers:I

.field protected numParsers:I

.field protected numTreeParsers:I

.field thePreambleAction:Lantlr/Token;

.field protected tokenManagers:Ljava/util/Hashtable;

.field protected tool:Lantlr/Tool;


# direct methods
.method public constructor <init>(Lantlr/Tool;[Ljava/lang/String;Lantlr/LLkAnalyzer;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/Hashtable;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/Hashtable;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lantlr/DefineGrammarSymbols;->grammars:Ljava/util/Hashtable;

    .line 10
    .line 11
    new-instance v0, Ljava/util/Hashtable;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/Hashtable;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 17
    .line 18
    new-instance v0, Ljava/util/Hashtable;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/Hashtable;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lantlr/DefineGrammarSymbols;->headerActions:Ljava/util/Hashtable;

    .line 24
    .line 25
    new-instance v0, Lantlr/CommonToken;

    .line 26
    .line 27
    const-string v1, ""

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-direct {v0, v2, v1}, Lantlr/CommonToken;-><init>(ILjava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lantlr/DefineGrammarSymbols;->thePreambleAction:Lantlr/Token;

    .line 34
    .line 35
    const-string v0, "Java"

    .line 36
    .line 37
    iput-object v0, p0, Lantlr/DefineGrammarSymbols;->language:Ljava/lang/String;

    .line 38
    .line 39
    iput v2, p0, Lantlr/DefineGrammarSymbols;->numLexers:I

    .line 40
    .line 41
    iput v2, p0, Lantlr/DefineGrammarSymbols;->numParsers:I

    .line 42
    .line 43
    iput v2, p0, Lantlr/DefineGrammarSymbols;->numTreeParsers:I

    .line 44
    .line 45
    iput-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 46
    .line 47
    iput-object p2, p0, Lantlr/DefineGrammarSymbols;->args:[Ljava/lang/String;

    .line 48
    .line 49
    iput-object p3, p0, Lantlr/DefineGrammarSymbols;->analyzer:Lantlr/LLkAnalyzer;

    .line 50
    .line 51
    return-void
.end method


# virtual methods
.method public _refStringLiteral(Lantlr/Token;Lantlr/Token;IZ)V
    .locals 0

    .line 1
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    instance-of p2, p2, Lantlr/LexerGrammar;

    .line 4
    .line 5
    if-nez p2, :cond_1

    .line 6
    .line 7
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 12
    .line 13
    iget-object p2, p2, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 14
    .line 15
    invoke-interface {p2, p1}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    new-instance p2, Lantlr/StringLiteralSymbol;

    .line 23
    .line 24
    invoke-direct {p2, p1}, Lantlr/StringLiteralSymbol;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 28
    .line 29
    iget-object p1, p1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 30
    .line 31
    invoke-interface {p1}, Lantlr/TokenManager;->nextTokenType()I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    invoke-virtual {p2, p1}, Lantlr/TokenSymbol;->setTokenType(I)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 39
    .line 40
    iget-object p1, p1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 41
    .line 42
    invoke-interface {p1, p2}, Lantlr/TokenManager;->define(Lantlr/TokenSymbol;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method public _refToken(Lantlr/Token;Lantlr/Token;Lantlr/Token;Lantlr/Token;ZIZ)V
    .locals 0

    .line 1
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 6
    .line 7
    iget-object p2, p2, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 8
    .line 9
    invoke-interface {p2, p1}, Lantlr/TokenManager;->tokenDefined(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-nez p2, :cond_0

    .line 14
    .line 15
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 16
    .line 17
    iget-object p2, p2, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 18
    .line 19
    invoke-interface {p2}, Lantlr/TokenManager;->nextTokenType()I

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    new-instance p3, Lantlr/TokenSymbol;

    .line 24
    .line 25
    invoke-direct {p3, p1}, Lantlr/TokenSymbol;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p3, p2}, Lantlr/TokenSymbol;->setTokenType(I)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 32
    .line 33
    iget-object p1, p1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 34
    .line 35
    invoke-interface {p1, p3}, Lantlr/TokenManager;->define(Lantlr/TokenSymbol;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public abortGrammar()V
    .locals 2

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
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammars:Ljava/util/Hashtable;

    .line 12
    .line 13
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 14
    .line 15
    invoke-virtual {v1}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/util/Hashtable;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    iput-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 24
    .line 25
    return-void
.end method

.method public beginAlt(Z)V
    .locals 0

    return-void
.end method

.method public beginChildList()V
    .locals 0

    return-void
.end method

.method public beginExceptionGroup()V
    .locals 0

    return-void
.end method

.method public beginExceptionSpec(Lantlr/Token;)V
    .locals 0

    return-void
.end method

.method public beginSubRule(Lantlr/Token;Lantlr/Token;Z)V
    .locals 0

    return-void
.end method

.method public beginTree(Lantlr/Token;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/SemanticException;
        }
    .end annotation

    return-void
.end method

.method public defineRuleName(Lantlr/Token;Ljava/lang/String;ZLjava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/SemanticException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    iget v0, p1, Lantlr/Token;->type:I

    .line 6
    .line 7
    const/16 v1, 0x18

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    invoke-static {p3}, Lantlr/CodeGenerator;->encodeLexerRuleName(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 16
    .line 17
    iget-object v0, v0, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 18
    .line 19
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v0, v1}, Lantlr/TokenManager;->tokenDefined(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 30
    .line 31
    iget-object v0, v0, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 32
    .line 33
    invoke-interface {v0}, Lantlr/TokenManager;->nextTokenType()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    new-instance v1, Lantlr/TokenSymbol;

    .line 38
    .line 39
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-direct {v1, v2}, Lantlr/TokenSymbol;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v0}, Lantlr/TokenSymbol;->setTokenType(I)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 50
    .line 51
    iget-object v0, v0, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 52
    .line 53
    invoke-interface {v0, v1}, Lantlr/TokenManager;->define(Lantlr/TokenSymbol;)V

    .line 54
    .line 55
    .line 56
    :cond_0
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 57
    .line 58
    invoke-virtual {v0, p3}, Lantlr/Grammar;->isDefined(Ljava/lang/String;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_1

    .line 63
    .line 64
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 65
    .line 66
    invoke-virtual {v0, p3}, Lantlr/Grammar;->getSymbol(Ljava/lang/String;)Lantlr/GrammarSymbol;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Lantlr/RuleSymbol;

    .line 71
    .line 72
    invoke-virtual {v0}, Lantlr/RuleSymbol;->isDefined()Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_2

    .line 77
    .line 78
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 79
    .line 80
    new-instance v2, Ljava/lang/StringBuffer;

    .line 81
    .line 82
    const-string v3, "redefinition of rule "

    .line 83
    .line 84
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2, p3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p3

    .line 94
    iget-object v2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 95
    .line 96
    invoke-virtual {v2}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    invoke-virtual {v1, p3, v2, v3, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 109
    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_1
    new-instance v0, Lantlr/RuleSymbol;

    .line 113
    .line 114
    invoke-direct {v0, p3}, Lantlr/RuleSymbol;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 118
    .line 119
    invoke-virtual {p1, v0}, Lantlr/Grammar;->define(Lantlr/RuleSymbol;)V

    .line 120
    .line 121
    .line 122
    :cond_2
    :goto_0
    invoke-virtual {v0}, Lantlr/RuleSymbol;->setDefined()V

    .line 123
    .line 124
    .line 125
    iput-object p2, v0, Lantlr/RuleSymbol;->access:Ljava/lang/String;

    .line 126
    .line 127
    iput-object p4, v0, Lantlr/RuleSymbol;->comment:Ljava/lang/String;

    .line 128
    .line 129
    return-void
.end method

.method public defineToken(Lantlr/Token;Lantlr/Token;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object v1, v0

    .line 10
    :goto_0
    if-eqz p2, :cond_1

    .line 11
    .line 12
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_1
    const-string v2, "Redefinition of token in tokens {...}: "

    .line 17
    .line 18
    if-eqz v0, :cond_7

    .line 19
    .line 20
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 21
    .line 22
    iget-object p1, p1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 23
    .line 24
    invoke-interface {p1, v0}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lantlr/StringLiteralSymbol;

    .line 29
    .line 30
    if-eqz p1, :cond_4

    .line 31
    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {p1}, Lantlr/StringLiteralSymbol;->getLabel()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    if-eqz v3, :cond_2

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    invoke-virtual {p1, v1}, Lantlr/StringLiteralSymbol;->setLabel(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget-object v3, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 45
    .line 46
    iget-object v3, v3, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 47
    .line 48
    invoke-interface {v3, v1, p1}, Lantlr/TokenManager;->mapToTokenSymbol(Ljava/lang/String;Lantlr/TokenSymbol;)V

    .line 49
    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_3
    :goto_1
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 53
    .line 54
    new-instance v1, Ljava/lang/StringBuffer;

    .line 55
    .line 56
    const-string v2, "Redefinition of literal in tokens {...}: "

    .line 57
    .line 58
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 69
    .line 70
    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 79
    .line 80
    .line 81
    move-result p2

    .line 82
    invoke-virtual {p1, v0, v1, v2, p2}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_4
    :goto_2
    if-eqz v1, :cond_6

    .line 87
    .line 88
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 89
    .line 90
    iget-object p1, p1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 91
    .line 92
    invoke-interface {p1, v1}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    if-eqz p1, :cond_6

    .line 97
    .line 98
    instance-of v3, p1, Lantlr/StringLiteralSymbol;

    .line 99
    .line 100
    if-eqz v3, :cond_5

    .line 101
    .line 102
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 103
    .line 104
    new-instance v0, Ljava/lang/StringBuffer;

    .line 105
    .line 106
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 117
    .line 118
    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 127
    .line 128
    .line 129
    move-result p2

    .line 130
    invoke-virtual {p1, v0, v1, v2, p2}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :cond_5
    invoke-virtual {p1}, Lantlr/TokenSymbol;->getTokenType()I

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    new-instance p2, Lantlr/StringLiteralSymbol;

    .line 139
    .line 140
    invoke-direct {p2, v0}, Lantlr/StringLiteralSymbol;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p2, p1}, Lantlr/TokenSymbol;->setTokenType(I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p2, v1}, Lantlr/StringLiteralSymbol;->setLabel(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 150
    .line 151
    iget-object p1, p1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 152
    .line 153
    invoke-interface {p1, p2}, Lantlr/TokenManager;->define(Lantlr/TokenSymbol;)V

    .line 154
    .line 155
    .line 156
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 157
    .line 158
    iget-object p1, p1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 159
    .line 160
    invoke-interface {p1, v1, p2}, Lantlr/TokenManager;->mapToTokenSymbol(Ljava/lang/String;Lantlr/TokenSymbol;)V

    .line 161
    .line 162
    .line 163
    return-void

    .line 164
    :cond_6
    new-instance p1, Lantlr/StringLiteralSymbol;

    .line 165
    .line 166
    invoke-direct {p1, v0}, Lantlr/StringLiteralSymbol;-><init>(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 170
    .line 171
    iget-object p2, p2, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 172
    .line 173
    invoke-interface {p2}, Lantlr/TokenManager;->nextTokenType()I

    .line 174
    .line 175
    .line 176
    move-result p2

    .line 177
    invoke-virtual {p1, p2}, Lantlr/TokenSymbol;->setTokenType(I)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p1, v1}, Lantlr/StringLiteralSymbol;->setLabel(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 184
    .line 185
    iget-object p2, p2, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 186
    .line 187
    invoke-interface {p2, p1}, Lantlr/TokenManager;->define(Lantlr/TokenSymbol;)V

    .line 188
    .line 189
    .line 190
    if-eqz v1, :cond_9

    .line 191
    .line 192
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 193
    .line 194
    iget-object p2, p2, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 195
    .line 196
    invoke-interface {p2, v1, p1}, Lantlr/TokenManager;->mapToTokenSymbol(Ljava/lang/String;Lantlr/TokenSymbol;)V

    .line 197
    .line 198
    .line 199
    goto :goto_3

    .line 200
    :cond_7
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 201
    .line 202
    iget-object p2, p2, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 203
    .line 204
    invoke-interface {p2, v1}, Lantlr/TokenManager;->tokenDefined(Ljava/lang/String;)Z

    .line 205
    .line 206
    .line 207
    move-result p2

    .line 208
    if-eqz p2, :cond_8

    .line 209
    .line 210
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 211
    .line 212
    new-instance v0, Ljava/lang/StringBuffer;

    .line 213
    .line 214
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 218
    .line 219
    .line 220
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 225
    .line 226
    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 231
    .line 232
    .line 233
    move-result v2

    .line 234
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 235
    .line 236
    .line 237
    move-result p1

    .line 238
    invoke-virtual {p2, v0, v1, v2, p1}, Lantlr/Tool;->warning(Ljava/lang/String;Ljava/lang/String;II)V

    .line 239
    .line 240
    .line 241
    return-void

    .line 242
    :cond_8
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 243
    .line 244
    iget-object p1, p1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 245
    .line 246
    invoke-interface {p1}, Lantlr/TokenManager;->nextTokenType()I

    .line 247
    .line 248
    .line 249
    move-result p1

    .line 250
    new-instance p2, Lantlr/TokenSymbol;

    .line 251
    .line 252
    invoke-direct {p2, v1}, Lantlr/TokenSymbol;-><init>(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {p2, p1}, Lantlr/TokenSymbol;->setTokenType(I)V

    .line 256
    .line 257
    .line 258
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 259
    .line 260
    iget-object p1, p1, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 261
    .line 262
    invoke-interface {p1, p2}, Lantlr/TokenManager;->define(Lantlr/TokenSymbol;)V

    .line 263
    .line 264
    .line 265
    :cond_9
    :goto_3
    return-void
.end method

.method public endAlt()V
    .locals 0

    return-void
.end method

.method public endChildList()V
    .locals 0

    return-void
.end method

.method public endExceptionGroup()V
    .locals 0

    return-void
.end method

.method public endExceptionSpec()V
    .locals 0

    return-void
.end method

.method public endGrammar()V
    .locals 0

    return-void
.end method

.method public endOptions()V
    .locals 7

    .line 1
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    iget-object v1, v0, Lantlr/Grammar;->exportVocab:Ljava/lang/String;

    .line 4
    .line 5
    const-string v2, "*default"

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    iget-object v3, v0, Lantlr/Grammar;->importVocab:Ljava/lang/String;

    .line 10
    .line 11
    if-nez v3, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iput-object v1, v0, Lantlr/Grammar;->exportVocab:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Ljava/util/Hashtable;->containsKey(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 28
    .line 29
    iput-object v2, v0, Lantlr/Grammar;->exportVocab:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Lantlr/TokenManager;

    .line 38
    .line 39
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 40
    .line 41
    invoke-virtual {v1, v0}, Lantlr/Grammar;->setTokenManager(Lantlr/TokenManager;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_0
    new-instance v0, Lantlr/SimpleTokenManager;

    .line 46
    .line 47
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 48
    .line 49
    iget-object v1, v1, Lantlr/Grammar;->exportVocab:Ljava/lang/String;

    .line 50
    .line 51
    iget-object v3, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 52
    .line 53
    invoke-direct {v0, v1, v3}, Lantlr/SimpleTokenManager;-><init>(Ljava/lang/String;Lantlr/Tool;)V

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 57
    .line 58
    invoke-virtual {v1, v0}, Lantlr/Grammar;->setTokenManager(Lantlr/TokenManager;)V

    .line 59
    .line 60
    .line 61
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 62
    .line 63
    iget-object v3, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 64
    .line 65
    iget-object v3, v3, Lantlr/Grammar;->exportVocab:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v1, v3, v0}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 71
    .line 72
    invoke-virtual {v1, v2, v0}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_1
    const/4 v3, 0x0

    .line 77
    if-nez v1, :cond_5

    .line 78
    .line 79
    iget-object v4, v0, Lantlr/Grammar;->importVocab:Ljava/lang/String;

    .line 80
    .line 81
    if-eqz v4, :cond_5

    .line 82
    .line 83
    invoke-virtual {v0}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    iput-object v1, v0, Lantlr/Grammar;->exportVocab:Ljava/lang/String;

    .line 88
    .line 89
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 90
    .line 91
    iget-object v1, v0, Lantlr/Grammar;->importVocab:Ljava/lang/String;

    .line 92
    .line 93
    iget-object v0, v0, Lantlr/Grammar;->exportVocab:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_2

    .line 100
    .line 101
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 102
    .line 103
    new-instance v1, Ljava/lang/StringBuffer;

    .line 104
    .line 105
    const-string v2, "Grammar "

    .line 106
    .line 107
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    iget-object v2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 111
    .line 112
    invoke-virtual {v2}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 117
    .line 118
    .line 119
    const-string v2, " cannot have importVocab same as default output vocab (grammar name); ignored."

    .line 120
    .line 121
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {v0, v1}, Lantlr/Tool;->warning(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 132
    .line 133
    const/4 v1, 0x0

    .line 134
    iput-object v1, v0, Lantlr/Grammar;->importVocab:Ljava/lang/String;

    .line 135
    .line 136
    invoke-virtual {p0}, Lantlr/DefineGrammarSymbols;->endOptions()V

    .line 137
    .line 138
    .line 139
    return-void

    .line 140
    :cond_2
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 141
    .line 142
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 143
    .line 144
    iget-object v1, v1, Lantlr/Grammar;->importVocab:Ljava/lang/String;

    .line 145
    .line 146
    invoke-virtual {v0, v1}, Ljava/util/Hashtable;->containsKey(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    if-eqz v0, :cond_3

    .line 151
    .line 152
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 153
    .line 154
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 155
    .line 156
    iget-object v1, v1, Lantlr/Grammar;->importVocab:Ljava/lang/String;

    .line 157
    .line 158
    invoke-virtual {v0, v1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    check-cast v0, Lantlr/TokenManager;

    .line 163
    .line 164
    invoke-interface {v0}, Lantlr/TokenManager;->clone()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    check-cast v0, Lantlr/TokenManager;

    .line 169
    .line 170
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 171
    .line 172
    iget-object v1, v1, Lantlr/Grammar;->exportVocab:Ljava/lang/String;

    .line 173
    .line 174
    invoke-interface {v0, v1}, Lantlr/TokenManager;->setName(Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    invoke-interface {v0, v3}, Lantlr/TokenManager;->setReadOnly(Z)V

    .line 178
    .line 179
    .line 180
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 181
    .line 182
    invoke-virtual {v1, v0}, Lantlr/Grammar;->setTokenManager(Lantlr/TokenManager;)V

    .line 183
    .line 184
    .line 185
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 186
    .line 187
    iget-object v2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 188
    .line 189
    iget-object v2, v2, Lantlr/Grammar;->exportVocab:Ljava/lang/String;

    .line 190
    .line 191
    invoke-virtual {v1, v2, v0}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    return-void

    .line 195
    :cond_3
    new-instance v0, Lantlr/ImportVocabTokenManager;

    .line 196
    .line 197
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 198
    .line 199
    new-instance v4, Ljava/lang/StringBuffer;

    .line 200
    .line 201
    iget-object v5, v1, Lantlr/Grammar;->importVocab:Ljava/lang/String;

    .line 202
    .line 203
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v5

    .line 207
    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    sget-object v5, Lantlr/CodeGenerator;->TokenTypesFileSuffix:Ljava/lang/String;

    .line 211
    .line 212
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 213
    .line 214
    .line 215
    sget-object v5, Lantlr/CodeGenerator;->TokenTypesFileExt:Ljava/lang/String;

    .line 216
    .line 217
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 218
    .line 219
    .line 220
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v4

    .line 224
    iget-object v5, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 225
    .line 226
    iget-object v5, v5, Lantlr/Grammar;->exportVocab:Ljava/lang/String;

    .line 227
    .line 228
    iget-object v6, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 229
    .line 230
    invoke-direct {v0, v1, v4, v5, v6}, Lantlr/ImportVocabTokenManager;-><init>(Lantlr/Grammar;Ljava/lang/String;Ljava/lang/String;Lantlr/Tool;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v0, v3}, Lantlr/SimpleTokenManager;->setReadOnly(Z)V

    .line 234
    .line 235
    .line 236
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 237
    .line 238
    iget-object v3, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 239
    .line 240
    iget-object v3, v3, Lantlr/Grammar;->exportVocab:Ljava/lang/String;

    .line 241
    .line 242
    invoke-virtual {v1, v3, v0}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 246
    .line 247
    invoke-virtual {v1, v0}, Lantlr/Grammar;->setTokenManager(Lantlr/TokenManager;)V

    .line 248
    .line 249
    .line 250
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 251
    .line 252
    invoke-virtual {v1, v2}, Ljava/util/Hashtable;->containsKey(Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    move-result v1

    .line 256
    if-nez v1, :cond_4

    .line 257
    .line 258
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 259
    .line 260
    invoke-virtual {v1, v2, v0}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    :cond_4
    return-void

    .line 264
    :cond_5
    if-eqz v1, :cond_8

    .line 265
    .line 266
    iget-object v4, v0, Lantlr/Grammar;->importVocab:Ljava/lang/String;

    .line 267
    .line 268
    if-nez v4, :cond_8

    .line 269
    .line 270
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 271
    .line 272
    invoke-virtual {v0, v1}, Ljava/util/Hashtable;->containsKey(Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    move-result v0

    .line 276
    if-eqz v0, :cond_6

    .line 277
    .line 278
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 279
    .line 280
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 281
    .line 282
    iget-object v1, v1, Lantlr/Grammar;->exportVocab:Ljava/lang/String;

    .line 283
    .line 284
    invoke-virtual {v0, v1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    check-cast v0, Lantlr/TokenManager;

    .line 289
    .line 290
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 291
    .line 292
    invoke-virtual {v1, v0}, Lantlr/Grammar;->setTokenManager(Lantlr/TokenManager;)V

    .line 293
    .line 294
    .line 295
    return-void

    .line 296
    :cond_6
    new-instance v0, Lantlr/SimpleTokenManager;

    .line 297
    .line 298
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 299
    .line 300
    iget-object v1, v1, Lantlr/Grammar;->exportVocab:Ljava/lang/String;

    .line 301
    .line 302
    iget-object v3, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 303
    .line 304
    invoke-direct {v0, v1, v3}, Lantlr/SimpleTokenManager;-><init>(Ljava/lang/String;Lantlr/Tool;)V

    .line 305
    .line 306
    .line 307
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 308
    .line 309
    invoke-virtual {v1, v0}, Lantlr/Grammar;->setTokenManager(Lantlr/TokenManager;)V

    .line 310
    .line 311
    .line 312
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 313
    .line 314
    iget-object v3, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 315
    .line 316
    iget-object v3, v3, Lantlr/Grammar;->exportVocab:Ljava/lang/String;

    .line 317
    .line 318
    invoke-virtual {v1, v3, v0}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 322
    .line 323
    invoke-virtual {v1, v2}, Ljava/util/Hashtable;->containsKey(Ljava/lang/Object;)Z

    .line 324
    .line 325
    .line 326
    move-result v1

    .line 327
    if-nez v1, :cond_7

    .line 328
    .line 329
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 330
    .line 331
    invoke-virtual {v1, v2, v0}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    :cond_7
    return-void

    .line 335
    :cond_8
    if-eqz v1, :cond_b

    .line 336
    .line 337
    iget-object v0, v0, Lantlr/Grammar;->importVocab:Ljava/lang/String;

    .line 338
    .line 339
    if-eqz v0, :cond_b

    .line 340
    .line 341
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    move-result v0

    .line 345
    if-eqz v0, :cond_9

    .line 346
    .line 347
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 348
    .line 349
    new-instance v1, Ljava/lang/StringBuffer;

    .line 350
    .line 351
    const-string v4, "exportVocab of "

    .line 352
    .line 353
    invoke-direct {v1, v4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    iget-object v4, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 357
    .line 358
    iget-object v4, v4, Lantlr/Grammar;->exportVocab:Ljava/lang/String;

    .line 359
    .line 360
    invoke-virtual {v1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 361
    .line 362
    .line 363
    const-string v4, " same as importVocab; probably not what you want"

    .line 364
    .line 365
    invoke-virtual {v1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 366
    .line 367
    .line 368
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object v1

    .line 372
    invoke-virtual {v0, v1}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    :cond_9
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 376
    .line 377
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 378
    .line 379
    iget-object v1, v1, Lantlr/Grammar;->importVocab:Ljava/lang/String;

    .line 380
    .line 381
    invoke-virtual {v0, v1}, Ljava/util/Hashtable;->containsKey(Ljava/lang/Object;)Z

    .line 382
    .line 383
    .line 384
    move-result v0

    .line 385
    if-eqz v0, :cond_a

    .line 386
    .line 387
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 388
    .line 389
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 390
    .line 391
    iget-object v1, v1, Lantlr/Grammar;->importVocab:Ljava/lang/String;

    .line 392
    .line 393
    invoke-virtual {v0, v1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    check-cast v0, Lantlr/TokenManager;

    .line 398
    .line 399
    invoke-interface {v0}, Lantlr/TokenManager;->clone()Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object v0

    .line 403
    check-cast v0, Lantlr/TokenManager;

    .line 404
    .line 405
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 406
    .line 407
    iget-object v1, v1, Lantlr/Grammar;->exportVocab:Ljava/lang/String;

    .line 408
    .line 409
    invoke-interface {v0, v1}, Lantlr/TokenManager;->setName(Ljava/lang/String;)V

    .line 410
    .line 411
    .line 412
    invoke-interface {v0, v3}, Lantlr/TokenManager;->setReadOnly(Z)V

    .line 413
    .line 414
    .line 415
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 416
    .line 417
    invoke-virtual {v1, v0}, Lantlr/Grammar;->setTokenManager(Lantlr/TokenManager;)V

    .line 418
    .line 419
    .line 420
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 421
    .line 422
    iget-object v2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 423
    .line 424
    iget-object v2, v2, Lantlr/Grammar;->exportVocab:Ljava/lang/String;

    .line 425
    .line 426
    invoke-virtual {v1, v2, v0}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 427
    .line 428
    .line 429
    return-void

    .line 430
    :cond_a
    new-instance v0, Lantlr/ImportVocabTokenManager;

    .line 431
    .line 432
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 433
    .line 434
    new-instance v4, Ljava/lang/StringBuffer;

    .line 435
    .line 436
    iget-object v5, v1, Lantlr/Grammar;->importVocab:Ljava/lang/String;

    .line 437
    .line 438
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 439
    .line 440
    .line 441
    move-result-object v5

    .line 442
    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 443
    .line 444
    .line 445
    sget-object v5, Lantlr/CodeGenerator;->TokenTypesFileSuffix:Ljava/lang/String;

    .line 446
    .line 447
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 448
    .line 449
    .line 450
    sget-object v5, Lantlr/CodeGenerator;->TokenTypesFileExt:Ljava/lang/String;

    .line 451
    .line 452
    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 453
    .line 454
    .line 455
    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v4

    .line 459
    iget-object v5, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 460
    .line 461
    iget-object v5, v5, Lantlr/Grammar;->exportVocab:Ljava/lang/String;

    .line 462
    .line 463
    iget-object v6, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 464
    .line 465
    invoke-direct {v0, v1, v4, v5, v6}, Lantlr/ImportVocabTokenManager;-><init>(Lantlr/Grammar;Ljava/lang/String;Ljava/lang/String;Lantlr/Tool;)V

    .line 466
    .line 467
    .line 468
    invoke-virtual {v0, v3}, Lantlr/SimpleTokenManager;->setReadOnly(Z)V

    .line 469
    .line 470
    .line 471
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 472
    .line 473
    iget-object v3, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 474
    .line 475
    iget-object v3, v3, Lantlr/Grammar;->exportVocab:Ljava/lang/String;

    .line 476
    .line 477
    invoke-virtual {v1, v3, v0}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 478
    .line 479
    .line 480
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 481
    .line 482
    invoke-virtual {v1, v0}, Lantlr/Grammar;->setTokenManager(Lantlr/TokenManager;)V

    .line 483
    .line 484
    .line 485
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 486
    .line 487
    invoke-virtual {v1, v2}, Ljava/util/Hashtable;->containsKey(Ljava/lang/Object;)Z

    .line 488
    .line 489
    .line 490
    move-result v1

    .line 491
    if-nez v1, :cond_b

    .line 492
    .line 493
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tokenManagers:Ljava/util/Hashtable;

    .line 494
    .line 495
    invoke-virtual {v1, v2, v0}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 496
    .line 497
    .line 498
    :cond_b
    return-void
.end method

.method public endRule(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public endSubRule()V
    .locals 0

    return-void
.end method

.method public endTree()V
    .locals 0

    return-void
.end method

.method public getHeaderAction(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->headerActions:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lantlr/Token;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    const-string p1, ""

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public getHeaderActionLine(Ljava/lang/String;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->headerActions:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lantlr/Token;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return p1

    .line 13
    :cond_0
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public hasError()V
    .locals 0

    return-void
.end method

.method public noASTSubRule()V
    .locals 0

    return-void
.end method

.method public oneOrMoreSubRule()V
    .locals 0

    return-void
.end method

.method public optionalSubRule()V
    .locals 0

    return-void
.end method

.method public refAction(Lantlr/Token;)V
    .locals 0

    return-void
.end method

.method public refArgAction(Lantlr/Token;)V
    .locals 0

    return-void
.end method

.method public refCharLiteral(Lantlr/Token;Lantlr/Token;ZIZ)V
    .locals 0

    return-void
.end method

.method public refCharRange(Lantlr/Token;Lantlr/Token;Lantlr/Token;IZ)V
    .locals 0

    return-void
.end method

.method public refElementOption(Lantlr/Token;Lantlr/Token;)V
    .locals 0

    return-void
.end method

.method public refExceptionHandler(Lantlr/Token;Lantlr/Token;)V
    .locals 0

    return-void
.end method

.method public refHeaderAction(Lantlr/Token;Lantlr/Token;)V
    .locals 3

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    move-object p1, v0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v1, "\""

    .line 12
    .line 13
    invoke-static {p1, v1, v1}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    :goto_0
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->headerActions:Ljava/util/Hashtable;

    .line 18
    .line 19
    invoke-virtual {v1, p1}, Ljava/util/Hashtable;->containsKey(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 32
    .line 33
    new-instance v1, Ljava/lang/StringBuffer;

    .line 34
    .line 35
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string v2, ": header action already defined"

    .line 47
    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0, v1}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 60
    .line 61
    new-instance v1, Ljava/lang/StringBuffer;

    .line 62
    .line 63
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const-string v2, ": header action \'"

    .line 75
    .line 76
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 80
    .line 81
    .line 82
    const-string v2, "\' already defined"

    .line 83
    .line 84
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-virtual {v0, v1}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    :cond_2
    :goto_1
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->headerActions:Ljava/util/Hashtable;

    .line 95
    .line 96
    invoke-virtual {v0, p1, p2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    return-void
.end method

.method public refInitAction(Lantlr/Token;)V
    .locals 0

    return-void
.end method

.method public refMemberAction(Lantlr/Token;)V
    .locals 0

    return-void
.end method

.method public refPreambleAction(Lantlr/Token;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/DefineGrammarSymbols;->thePreambleAction:Lantlr/Token;

    .line 2
    .line 3
    return-void
.end method

.method public refReturnAction(Lantlr/Token;)V
    .locals 0

    return-void
.end method

.method public refRule(Lantlr/Token;Lantlr/Token;Lantlr/Token;Lantlr/Token;I)V
    .locals 0

    .line 1
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget p2, p2, Lantlr/Token;->type:I

    .line 6
    .line 7
    const/16 p3, 0x18

    .line 8
    .line 9
    if-ne p2, p3, :cond_0

    .line 10
    .line 11
    invoke-static {p1}, Lantlr/CodeGenerator;->encodeLexerRuleName(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :cond_0
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 16
    .line 17
    invoke-virtual {p2, p1}, Lantlr/Grammar;->isDefined(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    if-nez p2, :cond_1

    .line 22
    .line 23
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 24
    .line 25
    new-instance p3, Lantlr/RuleSymbol;

    .line 26
    .line 27
    invoke-direct {p3, p1}, Lantlr/RuleSymbol;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2, p3}, Lantlr/Grammar;->define(Lantlr/RuleSymbol;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method public refSemPred(Lantlr/Token;)V
    .locals 0

    return-void
.end method

.method public refStringLiteral(Lantlr/Token;Lantlr/Token;IZ)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lantlr/DefineGrammarSymbols;->_refStringLiteral(Lantlr/Token;Lantlr/Token;IZ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public refToken(Lantlr/Token;Lantlr/Token;Lantlr/Token;Lantlr/Token;ZIZ)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p7}, Lantlr/DefineGrammarSymbols;->_refToken(Lantlr/Token;Lantlr/Token;Lantlr/Token;Lantlr/Token;ZIZ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public refTokenRange(Lantlr/Token;Lantlr/Token;Lantlr/Token;IZ)V
    .locals 14

    .line 1
    move-object v8, p0

    .line 2
    move/from16 v9, p5

    .line 3
    .line 4
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v10, 0x0

    .line 9
    invoke-virtual {v0, v10}, Ljava/lang/String;->charAt(I)C

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v11, 0x1

    .line 14
    const/4 v12, 0x0

    .line 15
    const/16 v13, 0x22

    .line 16
    .line 17
    if-ne v0, v13, :cond_0

    .line 18
    .line 19
    move-object v2, p1

    .line 20
    invoke-virtual {p0, p1, v12, v11, v9}, Lantlr/DefineGrammarSymbols;->refStringLiteral(Lantlr/Token;Lantlr/Token;IZ)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object v2, p1

    .line 25
    const/4 v5, 0x0

    .line 26
    const/4 v6, 0x1

    .line 27
    const/4 v1, 0x0

    .line 28
    const/4 v3, 0x0

    .line 29
    const/4 v4, 0x0

    .line 30
    move-object v0, p0

    .line 31
    move/from16 v7, p5

    .line 32
    .line 33
    invoke-virtual/range {v0 .. v7}, Lantlr/DefineGrammarSymbols;->_refToken(Lantlr/Token;Lantlr/Token;Lantlr/Token;Lantlr/Token;ZIZ)V

    .line 34
    .line 35
    .line 36
    :goto_0
    invoke-virtual/range {p2 .. p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0, v10}, Ljava/lang/String;->charAt(I)C

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-ne v0, v13, :cond_1

    .line 45
    .line 46
    move-object/from16 v2, p2

    .line 47
    .line 48
    invoke-virtual {p0, v2, v12, v11, v9}, Lantlr/DefineGrammarSymbols;->_refStringLiteral(Lantlr/Token;Lantlr/Token;IZ)V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    move-object/from16 v2, p2

    .line 53
    .line 54
    const/4 v5, 0x0

    .line 55
    const/4 v6, 0x1

    .line 56
    const/4 v1, 0x0

    .line 57
    const/4 v3, 0x0

    .line 58
    const/4 v4, 0x0

    .line 59
    move-object v0, p0

    .line 60
    move/from16 v7, p5

    .line 61
    .line 62
    invoke-virtual/range {v0 .. v7}, Lantlr/DefineGrammarSymbols;->_refToken(Lantlr/Token;Lantlr/Token;Lantlr/Token;Lantlr/Token;ZIZ)V

    .line 63
    .line 64
    .line 65
    :goto_1
    return-void
.end method

.method public refTokensSpecElementOption(Lantlr/Token;Lantlr/Token;Lantlr/Token;)V
    .locals 0

    return-void
.end method

.method public refTreeSpecifier(Lantlr/Token;)V
    .locals 0

    return-void
.end method

.method public refWildcard(Lantlr/Token;Lantlr/Token;I)V
    .locals 0

    return-void
.end method

.method public reset()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 3
    .line 4
    return-void
.end method

.method public setArgOfRuleRef(Lantlr/Token;)V
    .locals 0

    return-void
.end method

.method public setCharVocabulary(Lantlr/collections/impl/BitSet;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    check-cast v0, Lantlr/LexerGrammar;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lantlr/LexerGrammar;->setCharVocabulary(Lantlr/collections/impl/BitSet;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setFileOption(Lantlr/Token;Lantlr/Token;Ljava/lang/String;)V
    .locals 9

    .line 1
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "language"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x6

    .line 12
    if-eqz v0, :cond_3

    .line 13
    .line 14
    invoke-virtual {p2}, Lantlr/Token;->getType()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-ne p1, v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const/16 p2, 0x22

    .line 25
    .line 26
    invoke-static {p1, p2}, Lantlr/StringUtils;->stripFront(Ljava/lang/String;C)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {p1, p2}, Lantlr/StringUtils;->stripBack(Ljava/lang/String;C)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lantlr/DefineGrammarSymbols;->language:Ljava/lang/String;

    .line 35
    .line 36
    goto/16 :goto_2

    .line 37
    .line 38
    :cond_0
    invoke-virtual {p2}, Lantlr/Token;->getType()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    const/16 v0, 0x18

    .line 43
    .line 44
    if-eq p1, v0, :cond_2

    .line 45
    .line 46
    invoke-virtual {p2}, Lantlr/Token;->getType()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    const/16 v0, 0x29

    .line 51
    .line 52
    if-ne p1, v0, :cond_1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 56
    .line 57
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    const-string v1, "language option must be string or identifier"

    .line 66
    .line 67
    invoke-virtual {p1, v1, p3, v0, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 68
    .line 69
    .line 70
    goto/16 :goto_2

    .line 71
    .line 72
    :cond_2
    :goto_0
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iput-object p1, p0, Lantlr/DefineGrammarSymbols;->language:Ljava/lang/String;

    .line 77
    .line 78
    goto/16 :goto_2

    .line 79
    .line 80
    :cond_3
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    const-string v2, "mangleLiteralPrefix"

    .line 85
    .line 86
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_5

    .line 91
    .line 92
    invoke-virtual {p2}, Lantlr/Token;->getType()I

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    if-ne p1, v1, :cond_4

    .line 97
    .line 98
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 99
    .line 100
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    const-string p3, "\""

    .line 105
    .line 106
    invoke-static {p2, p3, p3}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    iput-object p2, p1, Lantlr/Tool;->literalsPrefix:Ljava/lang/String;

    .line 111
    .line 112
    goto/16 :goto_2

    .line 113
    .line 114
    :cond_4
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 115
    .line 116
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 121
    .line 122
    .line 123
    move-result p2

    .line 124
    const-string v1, "mangleLiteralPrefix option must be string"

    .line 125
    .line 126
    invoke-virtual {p1, v1, p3, v0, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 127
    .line 128
    .line 129
    goto/16 :goto_2

    .line 130
    .line 131
    :cond_5
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    const-string v2, "upperCaseMangledLiterals"

    .line 136
    .line 137
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    const-string v2, "false"

    .line 142
    .line 143
    const-string v3, "true"

    .line 144
    .line 145
    if-eqz v0, :cond_8

    .line 146
    .line 147
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    if-eqz v0, :cond_6

    .line 156
    .line 157
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 158
    .line 159
    const/4 p2, 0x1

    .line 160
    iput-boolean p2, p1, Lantlr/Tool;->upperCaseMangledLiterals:Z

    .line 161
    .line 162
    goto/16 :goto_2

    .line 163
    .line 164
    :cond_6
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object p2

    .line 168
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result p2

    .line 172
    if-eqz p2, :cond_7

    .line 173
    .line 174
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 175
    .line 176
    const/4 p2, 0x0

    .line 177
    iput-boolean p2, p1, Lantlr/Tool;->upperCaseMangledLiterals:Z

    .line 178
    .line 179
    goto/16 :goto_2

    .line 180
    .line 181
    :cond_7
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 182
    .line 183
    iget-object p2, p2, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 184
    .line 185
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 190
    .line 191
    .line 192
    move-result p1

    .line 193
    const-string v1, "Value for upperCaseMangledLiterals must be true or false"

    .line 194
    .line 195
    invoke-virtual {p2, v1, p3, v0, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 196
    .line 197
    .line 198
    goto/16 :goto_2

    .line 199
    .line 200
    :cond_8
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    const-string v4, "namespaceStd"

    .line 205
    .line 206
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v0

    .line 210
    const-string v5, " option must be a string"

    .line 211
    .line 212
    const-string v6, "Cpp"

    .line 213
    .line 214
    const-string v7, "genHashLines"

    .line 215
    .line 216
    const-string v8, "namespaceAntlr"

    .line 217
    .line 218
    if-nez v0, :cond_d

    .line 219
    .line 220
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    if-nez v0, :cond_d

    .line 229
    .line 230
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    if-eqz v0, :cond_9

    .line 239
    .line 240
    goto/16 :goto_1

    .line 241
    .line 242
    :cond_9
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    const-string v2, "namespace"

    .line 247
    .line 248
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v0

    .line 252
    if-eqz v0, :cond_c

    .line 253
    .line 254
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->language:Ljava/lang/String;

    .line 255
    .line 256
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v0

    .line 260
    if-nez v0, :cond_a

    .line 261
    .line 262
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->language:Ljava/lang/String;

    .line 263
    .line 264
    const-string v3, "CSharp"

    .line 265
    .line 266
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    move-result v0

    .line 270
    if-nez v0, :cond_a

    .line 271
    .line 272
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 273
    .line 274
    new-instance v0, Ljava/lang/StringBuffer;

    .line 275
    .line 276
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v1

    .line 280
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    const-string v1, " option only valid for C++ and C# (a.k.a CSharp)"

    .line 288
    .line 289
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 290
    .line 291
    .line 292
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 297
    .line 298
    .line 299
    move-result v1

    .line 300
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 301
    .line 302
    .line 303
    move-result p1

    .line 304
    invoke-virtual {p2, v0, p3, v1, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 305
    .line 306
    .line 307
    goto/16 :goto_2

    .line 308
    .line 309
    :cond_a
    invoke-virtual {p2}, Lantlr/Token;->getType()I

    .line 310
    .line 311
    .line 312
    move-result v0

    .line 313
    if-eq v0, v1, :cond_b

    .line 314
    .line 315
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 316
    .line 317
    new-instance v1, Ljava/lang/StringBuffer;

    .line 318
    .line 319
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object p1

    .line 323
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object p1

    .line 327
    invoke-direct {v1, p1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v1, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 331
    .line 332
    .line 333
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object p1

    .line 337
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 338
    .line 339
    .line 340
    move-result v1

    .line 341
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 342
    .line 343
    .line 344
    move-result p2

    .line 345
    invoke-virtual {v0, p1, p3, v1, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 346
    .line 347
    .line 348
    goto/16 :goto_2

    .line 349
    .line 350
    :cond_b
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object p1

    .line 354
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result p1

    .line 358
    if-eqz p1, :cond_15

    .line 359
    .line 360
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 361
    .line 362
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object p2

    .line 366
    invoke-virtual {p1, p2}, Lantlr/Tool;->setNameSpace(Ljava/lang/String;)V

    .line 367
    .line 368
    .line 369
    goto/16 :goto_2

    .line 370
    .line 371
    :cond_c
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 372
    .line 373
    new-instance v1, Ljava/lang/StringBuffer;

    .line 374
    .line 375
    const-string v2, "Invalid file-level option: "

    .line 376
    .line 377
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 378
    .line 379
    .line 380
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v2

    .line 384
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 385
    .line 386
    .line 387
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v1

    .line 391
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 392
    .line 393
    .line 394
    move-result p1

    .line 395
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 396
    .line 397
    .line 398
    move-result p2

    .line 399
    invoke-virtual {v0, v1, p3, p1, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 400
    .line 401
    .line 402
    goto/16 :goto_2

    .line 403
    .line 404
    :cond_d
    :goto_1
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->language:Ljava/lang/String;

    .line 405
    .line 406
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 407
    .line 408
    .line 409
    move-result v0

    .line 410
    if-nez v0, :cond_e

    .line 411
    .line 412
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 413
    .line 414
    new-instance v0, Ljava/lang/StringBuffer;

    .line 415
    .line 416
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v1

    .line 420
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v1

    .line 424
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 425
    .line 426
    .line 427
    const-string v1, " option only valid for C++"

    .line 428
    .line 429
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 430
    .line 431
    .line 432
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v0

    .line 436
    invoke-virtual {p1}, Lantlr/Token;->getLine()I

    .line 437
    .line 438
    .line 439
    move-result v1

    .line 440
    invoke-virtual {p1}, Lantlr/Token;->getColumn()I

    .line 441
    .line 442
    .line 443
    move-result p1

    .line 444
    invoke-virtual {p2, v0, p3, v1, p1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 445
    .line 446
    .line 447
    goto/16 :goto_2

    .line 448
    .line 449
    :cond_e
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object v0

    .line 453
    const-string v6, "noConstructors"

    .line 454
    .line 455
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 456
    .line 457
    .line 458
    move-result v0

    .line 459
    if-eqz v0, :cond_10

    .line 460
    .line 461
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object p1

    .line 465
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 466
    .line 467
    .line 468
    move-result p1

    .line 469
    if-nez p1, :cond_f

    .line 470
    .line 471
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object p1

    .line 475
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 476
    .line 477
    .line 478
    move-result p1

    .line 479
    if-nez p1, :cond_f

    .line 480
    .line 481
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 482
    .line 483
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 484
    .line 485
    .line 486
    move-result v0

    .line 487
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 488
    .line 489
    .line 490
    move-result v1

    .line 491
    const-string v2, "noConstructors option must be true or false"

    .line 492
    .line 493
    invoke-virtual {p1, v2, p3, v0, v1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 494
    .line 495
    .line 496
    :cond_f
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 497
    .line 498
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 499
    .line 500
    .line 501
    move-result-object p2

    .line 502
    invoke-virtual {p2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 503
    .line 504
    .line 505
    move-result p2

    .line 506
    iput-boolean p2, p1, Lantlr/Tool;->noConstructors:Z

    .line 507
    .line 508
    goto/16 :goto_2

    .line 509
    .line 510
    :cond_10
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 511
    .line 512
    .line 513
    move-result-object v0

    .line 514
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 515
    .line 516
    .line 517
    move-result v0

    .line 518
    if-eqz v0, :cond_12

    .line 519
    .line 520
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 521
    .line 522
    .line 523
    move-result-object p1

    .line 524
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 525
    .line 526
    .line 527
    move-result p1

    .line 528
    if-nez p1, :cond_11

    .line 529
    .line 530
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object p1

    .line 534
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 535
    .line 536
    .line 537
    move-result p1

    .line 538
    if-nez p1, :cond_11

    .line 539
    .line 540
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 541
    .line 542
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 543
    .line 544
    .line 545
    move-result v0

    .line 546
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 547
    .line 548
    .line 549
    move-result v1

    .line 550
    const-string v2, "genHashLines option must be true or false"

    .line 551
    .line 552
    invoke-virtual {p1, v2, p3, v0, v1}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 553
    .line 554
    .line 555
    :cond_11
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 556
    .line 557
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 558
    .line 559
    .line 560
    move-result-object p2

    .line 561
    invoke-virtual {p2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 562
    .line 563
    .line 564
    move-result p2

    .line 565
    iput-boolean p2, p1, Lantlr/Tool;->genHashLines:Z

    .line 566
    .line 567
    goto :goto_2

    .line 568
    :cond_12
    invoke-virtual {p2}, Lantlr/Token;->getType()I

    .line 569
    .line 570
    .line 571
    move-result v0

    .line 572
    if-eq v0, v1, :cond_13

    .line 573
    .line 574
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 575
    .line 576
    new-instance v1, Ljava/lang/StringBuffer;

    .line 577
    .line 578
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 579
    .line 580
    .line 581
    move-result-object p1

    .line 582
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 583
    .line 584
    .line 585
    move-result-object p1

    .line 586
    invoke-direct {v1, p1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 587
    .line 588
    .line 589
    invoke-virtual {v1, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 590
    .line 591
    .line 592
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 593
    .line 594
    .line 595
    move-result-object p1

    .line 596
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 597
    .line 598
    .line 599
    move-result v1

    .line 600
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 601
    .line 602
    .line 603
    move-result p2

    .line 604
    invoke-virtual {v0, p1, p3, v1, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 605
    .line 606
    .line 607
    goto :goto_2

    .line 608
    :cond_13
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 609
    .line 610
    .line 611
    move-result-object p3

    .line 612
    invoke-virtual {p3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 613
    .line 614
    .line 615
    move-result p3

    .line 616
    if-eqz p3, :cond_14

    .line 617
    .line 618
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 619
    .line 620
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 621
    .line 622
    .line 623
    move-result-object p2

    .line 624
    iput-object p2, p1, Lantlr/Tool;->namespaceStd:Ljava/lang/String;

    .line 625
    .line 626
    goto :goto_2

    .line 627
    :cond_14
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 628
    .line 629
    .line 630
    move-result-object p1

    .line 631
    invoke-virtual {p1, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 632
    .line 633
    .line 634
    move-result p1

    .line 635
    if-eqz p1, :cond_15

    .line 636
    .line 637
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 638
    .line 639
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 640
    .line 641
    .line 642
    move-result-object p2

    .line 643
    iput-object p2, p1, Lantlr/Tool;->namespaceAntlr:Ljava/lang/String;

    .line 644
    .line 645
    :cond_15
    :goto_2
    return-void
.end method

.method public setGrammarOption(Lantlr/Token;Lantlr/Token;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "tokdef"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_a

    .line 12
    .line 13
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "tokenVocabulary"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    goto/16 :goto_2

    .line 26
    .line 27
    :cond_0
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v1, "literal"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 40
    .line 41
    instance-of v1, v0, Lantlr/LexerGrammar;

    .line 42
    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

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
    move-result v1

    .line 55
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    const-string v2, "the literal option is invalid >= ANTLR 2.6.0.\n  Use the \"tokens {...}\" mechanism instead."

    .line 60
    .line 61
    invoke-virtual {p1, v2, v0, v1, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_3

    .line 65
    .line 66
    :cond_1
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    const-string v1, "exportVocab"

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    const/16 v1, 0x18

    .line 77
    .line 78
    const/16 v2, 0x29

    .line 79
    .line 80
    if-eqz v0, :cond_4

    .line 81
    .line 82
    invoke-virtual {p2}, Lantlr/Token;->getType()I

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-eq p1, v2, :cond_3

    .line 87
    .line 88
    invoke-virtual {p2}, Lantlr/Token;->getType()I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    if-ne p1, v1, :cond_2

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_2
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 96
    .line 97
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 98
    .line 99
    invoke-virtual {v0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 108
    .line 109
    .line 110
    move-result p2

    .line 111
    const-string v2, "exportVocab must be an identifier"

    .line 112
    .line 113
    invoke-virtual {p1, v2, v0, v1, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 114
    .line 115
    .line 116
    goto/16 :goto_3

    .line 117
    .line 118
    :cond_3
    :goto_0
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 119
    .line 120
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    iput-object p2, p1, Lantlr/Grammar;->exportVocab:Ljava/lang/String;

    .line 125
    .line 126
    goto/16 :goto_3

    .line 127
    .line 128
    :cond_4
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    const-string v3, "importVocab"

    .line 133
    .line 134
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-eqz v0, :cond_7

    .line 139
    .line 140
    invoke-virtual {p2}, Lantlr/Token;->getType()I

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    if-eq p1, v2, :cond_6

    .line 145
    .line 146
    invoke-virtual {p2}, Lantlr/Token;->getType()I

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    if-ne p1, v1, :cond_5

    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_5
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 154
    .line 155
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 156
    .line 157
    invoke-virtual {v0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 166
    .line 167
    .line 168
    move-result p2

    .line 169
    const-string v2, "importVocab must be an identifier"

    .line 170
    .line 171
    invoke-virtual {p1, v2, v0, v1, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 172
    .line 173
    .line 174
    goto :goto_3

    .line 175
    :cond_6
    :goto_1
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 176
    .line 177
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p2

    .line 181
    iput-object p2, p1, Lantlr/Grammar;->importVocab:Ljava/lang/String;

    .line 182
    .line 183
    goto :goto_3

    .line 184
    :cond_7
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    const-string v1, "k"

    .line 189
    .line 190
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    if-eqz v0, :cond_9

    .line 195
    .line 196
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 197
    .line 198
    instance-of v0, v0, Lantlr/TreeWalkerGrammar;

    .line 199
    .line 200
    if-eqz v0, :cond_8

    .line 201
    .line 202
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    const-string v1, "1"

    .line 207
    .line 208
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    if-nez v0, :cond_8

    .line 213
    .line 214
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 215
    .line 216
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 217
    .line 218
    invoke-virtual {v0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 227
    .line 228
    .line 229
    move-result p2

    .line 230
    const-string v2, "Treewalkers only support k=1"

    .line 231
    .line 232
    invoke-virtual {p1, v2, v0, v1, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 233
    .line 234
    .line 235
    goto :goto_3

    .line 236
    :cond_8
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 237
    .line 238
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    invoke-virtual {v0, p1, p2}, Lantlr/Grammar;->setOption(Ljava/lang/String;Lantlr/Token;)Z

    .line 243
    .line 244
    .line 245
    goto :goto_3

    .line 246
    :cond_9
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 247
    .line 248
    invoke-virtual {p1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object p1

    .line 252
    invoke-virtual {v0, p1, p2}, Lantlr/Grammar;->setOption(Ljava/lang/String;Lantlr/Token;)Z

    .line 253
    .line 254
    .line 255
    goto :goto_3

    .line 256
    :cond_a
    :goto_2
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 257
    .line 258
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 259
    .line 260
    invoke-virtual {v0}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 265
    .line 266
    .line 267
    move-result v1

    .line 268
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 269
    .line 270
    .line 271
    move-result p2

    .line 272
    const-string v2, "tokdef/tokenVocabulary options are invalid >= ANTLR 2.6.0.\n  Use importVocab/exportVocab instead.  Please see the documentation.\n  The previous options were so heinous that Terence changed the whole\n  vocabulary mechanism; it was better to change the names rather than\n  subtly change the functionality of the known options.  Sorry!"

    .line 273
    .line 274
    invoke-virtual {p1, v2, v0, v1, p2}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 275
    .line 276
    .line 277
    :goto_3
    return-void
.end method

.method public setRuleOption(Lantlr/Token;Lantlr/Token;)V
    .locals 0

    return-void
.end method

.method public setSubruleOption(Lantlr/Token;Lantlr/Token;)V
    .locals 0

    return-void
.end method

.method public setUserExceptions(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public startLexer(Ljava/lang/String;Lantlr/Token;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    iget v0, p0, Lantlr/DefineGrammarSymbols;->numLexers:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 6
    .line 7
    new-instance v1, Ljava/lang/StringBuffer;

    .line 8
    .line 9
    const-string v2, "You may only have one lexer per grammar file: class "

    .line 10
    .line 11
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget v0, p0, Lantlr/DefineGrammarSymbols;->numLexers:I

    .line 29
    .line 30
    add-int/lit8 v0, v0, 0x1

    .line 31
    .line 32
    iput v0, p0, Lantlr/DefineGrammarSymbols;->numLexers:I

    .line 33
    .line 34
    invoke-virtual {p0}, Lantlr/DefineGrammarSymbols;->reset()V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammars:Ljava/util/Hashtable;

    .line 38
    .line 39
    invoke-virtual {v0, p2}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lantlr/Grammar;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    instance-of p1, v0, Lantlr/LexerGrammar;

    .line 48
    .line 49
    if-nez p1, :cond_1

    .line 50
    .line 51
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 52
    .line 53
    new-instance p3, Ljava/lang/StringBuffer;

    .line 54
    .line 55
    const-string p4, "\'"

    .line 56
    .line 57
    invoke-direct {p3, p4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-virtual {p3, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 65
    .line 66
    .line 67
    const-string p2, "\' is already defined as a non-lexer"

    .line 68
    .line 69
    invoke-virtual {p3, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    invoke-virtual {p1, p2}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 81
    .line 82
    new-instance p3, Ljava/lang/StringBuffer;

    .line 83
    .line 84
    const-string p4, "Lexer \'"

    .line 85
    .line 86
    invoke-direct {p3, p4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    invoke-virtual {p3, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 94
    .line 95
    .line 96
    const-string p2, "\' is already defined"

    .line 97
    .line 98
    invoke-virtual {p3, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    invoke-virtual {p1, p2}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_2
    new-instance v0, Lantlr/LexerGrammar;

    .line 110
    .line 111
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 116
    .line 117
    invoke-direct {v0, p2, v1, p3}, Lantlr/LexerGrammar;-><init>(Ljava/lang/String;Lantlr/Tool;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    iput-object p4, v0, Lantlr/Grammar;->comment:Ljava/lang/String;

    .line 121
    .line 122
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->args:[Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {v0, p2}, Lantlr/LexerGrammar;->processArguments([Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, p1}, Lantlr/Grammar;->setFilename(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->grammars:Ljava/util/Hashtable;

    .line 131
    .line 132
    invoke-virtual {v0}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    invoke-virtual {p1, p2, v0}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->thePreambleAction:Lantlr/Token;

    .line 140
    .line 141
    iput-object p1, v0, Lantlr/Grammar;->preambleAction:Lantlr/Token;

    .line 142
    .line 143
    new-instance p1, Lantlr/CommonToken;

    .line 144
    .line 145
    const/4 p2, 0x0

    .line 146
    const-string p3, ""

    .line 147
    .line 148
    invoke-direct {p1, p2, p3}, Lantlr/CommonToken;-><init>(ILjava/lang/String;)V

    .line 149
    .line 150
    .line 151
    iput-object p1, p0, Lantlr/DefineGrammarSymbols;->thePreambleAction:Lantlr/Token;

    .line 152
    .line 153
    iput-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 154
    .line 155
    :goto_0
    return-void
.end method

.method public startParser(Ljava/lang/String;Lantlr/Token;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    iget v0, p0, Lantlr/DefineGrammarSymbols;->numParsers:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 6
    .line 7
    new-instance v1, Ljava/lang/StringBuffer;

    .line 8
    .line 9
    const-string v2, "You may only have one parser per grammar file: class "

    .line 10
    .line 11
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget v0, p0, Lantlr/DefineGrammarSymbols;->numParsers:I

    .line 29
    .line 30
    add-int/lit8 v0, v0, 0x1

    .line 31
    .line 32
    iput v0, p0, Lantlr/DefineGrammarSymbols;->numParsers:I

    .line 33
    .line 34
    invoke-virtual {p0}, Lantlr/DefineGrammarSymbols;->reset()V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammars:Ljava/util/Hashtable;

    .line 38
    .line 39
    invoke-virtual {v0, p2}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lantlr/Grammar;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    instance-of p1, v0, Lantlr/ParserGrammar;

    .line 48
    .line 49
    if-nez p1, :cond_1

    .line 50
    .line 51
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 52
    .line 53
    new-instance p3, Ljava/lang/StringBuffer;

    .line 54
    .line 55
    const-string p4, "\'"

    .line 56
    .line 57
    invoke-direct {p3, p4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-virtual {p3, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 65
    .line 66
    .line 67
    const-string p2, "\' is already defined as a non-parser"

    .line 68
    .line 69
    invoke-virtual {p3, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    invoke-virtual {p1, p2}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 81
    .line 82
    new-instance p3, Ljava/lang/StringBuffer;

    .line 83
    .line 84
    const-string p4, "Parser \'"

    .line 85
    .line 86
    invoke-direct {p3, p4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    invoke-virtual {p3, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 94
    .line 95
    .line 96
    const-string p2, "\' is already defined"

    .line 97
    .line 98
    invoke-virtual {p3, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    invoke-virtual {p1, p2}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_2
    new-instance v0, Lantlr/ParserGrammar;

    .line 110
    .line 111
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 116
    .line 117
    invoke-direct {v0, p2, v1, p3}, Lantlr/ParserGrammar;-><init>(Ljava/lang/String;Lantlr/Tool;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    iput-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 121
    .line 122
    iput-object p4, v0, Lantlr/Grammar;->comment:Ljava/lang/String;

    .line 123
    .line 124
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->args:[Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {v0, p2}, Lantlr/Grammar;->processArguments([Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 130
    .line 131
    invoke-virtual {p2, p1}, Lantlr/Grammar;->setFilename(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->grammars:Ljava/util/Hashtable;

    .line 135
    .line 136
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 137
    .line 138
    invoke-virtual {p2}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    iget-object p3, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 143
    .line 144
    invoke-virtual {p1, p2, p3}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 148
    .line 149
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->thePreambleAction:Lantlr/Token;

    .line 150
    .line 151
    iput-object p2, p1, Lantlr/Grammar;->preambleAction:Lantlr/Token;

    .line 152
    .line 153
    new-instance p1, Lantlr/CommonToken;

    .line 154
    .line 155
    const/4 p2, 0x0

    .line 156
    const-string p3, ""

    .line 157
    .line 158
    invoke-direct {p1, p2, p3}, Lantlr/CommonToken;-><init>(ILjava/lang/String;)V

    .line 159
    .line 160
    .line 161
    iput-object p1, p0, Lantlr/DefineGrammarSymbols;->thePreambleAction:Lantlr/Token;

    .line 162
    .line 163
    :goto_0
    return-void
.end method

.method public startTreeWalker(Ljava/lang/String;Lantlr/Token;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    iget v0, p0, Lantlr/DefineGrammarSymbols;->numTreeParsers:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 6
    .line 7
    new-instance v1, Ljava/lang/StringBuffer;

    .line 8
    .line 9
    const-string v2, "You may only have one tree parser per grammar file: class "

    .line 10
    .line 11
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget v0, p0, Lantlr/DefineGrammarSymbols;->numTreeParsers:I

    .line 29
    .line 30
    add-int/lit8 v0, v0, 0x1

    .line 31
    .line 32
    iput v0, p0, Lantlr/DefineGrammarSymbols;->numTreeParsers:I

    .line 33
    .line 34
    invoke-virtual {p0}, Lantlr/DefineGrammarSymbols;->reset()V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lantlr/DefineGrammarSymbols;->grammars:Ljava/util/Hashtable;

    .line 38
    .line 39
    invoke-virtual {v0, p2}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lantlr/Grammar;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    instance-of p1, v0, Lantlr/TreeWalkerGrammar;

    .line 48
    .line 49
    if-nez p1, :cond_1

    .line 50
    .line 51
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 52
    .line 53
    new-instance p3, Ljava/lang/StringBuffer;

    .line 54
    .line 55
    const-string p4, "\'"

    .line 56
    .line 57
    invoke-direct {p3, p4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-virtual {p3, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 65
    .line 66
    .line 67
    const-string p2, "\' is already defined as a non-tree-walker"

    .line 68
    .line 69
    invoke-virtual {p3, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    invoke-virtual {p1, p2}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 81
    .line 82
    new-instance p3, Ljava/lang/StringBuffer;

    .line 83
    .line 84
    const-string p4, "Tree-walker \'"

    .line 85
    .line 86
    invoke-direct {p3, p4}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    invoke-virtual {p3, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 94
    .line 95
    .line 96
    const-string p2, "\' is already defined"

    .line 97
    .line 98
    invoke-virtual {p3, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    invoke-virtual {p1, p2}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_2
    new-instance v0, Lantlr/TreeWalkerGrammar;

    .line 110
    .line 111
    invoke-virtual {p2}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    iget-object v1, p0, Lantlr/DefineGrammarSymbols;->tool:Lantlr/Tool;

    .line 116
    .line 117
    invoke-direct {v0, p2, v1, p3}, Lantlr/TreeWalkerGrammar;-><init>(Ljava/lang/String;Lantlr/Tool;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    iput-object v0, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 121
    .line 122
    iput-object p4, v0, Lantlr/Grammar;->comment:Ljava/lang/String;

    .line 123
    .line 124
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->args:[Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {v0, p2}, Lantlr/Grammar;->processArguments([Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 130
    .line 131
    invoke-virtual {p2, p1}, Lantlr/Grammar;->setFilename(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->grammars:Ljava/util/Hashtable;

    .line 135
    .line 136
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 137
    .line 138
    invoke-virtual {p2}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    iget-object p3, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 143
    .line 144
    invoke-virtual {p1, p2, p3}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    iget-object p1, p0, Lantlr/DefineGrammarSymbols;->grammar:Lantlr/Grammar;

    .line 148
    .line 149
    iget-object p2, p0, Lantlr/DefineGrammarSymbols;->thePreambleAction:Lantlr/Token;

    .line 150
    .line 151
    iput-object p2, p1, Lantlr/Grammar;->preambleAction:Lantlr/Token;

    .line 152
    .line 153
    new-instance p1, Lantlr/CommonToken;

    .line 154
    .line 155
    const/4 p2, 0x0

    .line 156
    const-string p3, ""

    .line 157
    .line 158
    invoke-direct {p1, p2, p3}, Lantlr/CommonToken;-><init>(ILjava/lang/String;)V

    .line 159
    .line 160
    .line 161
    iput-object p1, p0, Lantlr/DefineGrammarSymbols;->thePreambleAction:Lantlr/Token;

    .line 162
    .line 163
    :goto_0
    return-void
.end method

.method public synPred()V
    .locals 0

    return-void
.end method

.method public zeroOrMoreSubRule()V
    .locals 0

    return-void
.end method
