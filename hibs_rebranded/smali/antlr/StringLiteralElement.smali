.class Lantlr/StringLiteralElement;
.super Lantlr/GrammarAtom;
.source "SourceFile"


# instance fields
.field protected processedAtomText:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lantlr/Grammar;Lantlr/Token;I)V
    .locals 5

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lantlr/GrammarAtom;-><init>(Lantlr/Grammar;Lantlr/Token;I)V

    .line 2
    .line 3
    .line 4
    instance-of p3, p1, Lantlr/LexerGrammar;

    .line 5
    .line 6
    if-nez p3, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 9
    .line 10
    iget-object v0, v0, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    .line 11
    .line 12
    iget-object v1, p0, Lantlr/GrammarAtom;->atomText:Ljava/lang/String;

    .line 13
    .line 14
    invoke-interface {v0, v1}, Lantlr/TokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    iget-object v0, p1, Lantlr/Grammar;->antlrTool:Lantlr/Tool;

    .line 21
    .line 22
    new-instance v1, Ljava/lang/StringBuffer;

    .line 23
    .line 24
    const-string v2, "Undefined literal: "

    .line 25
    .line 26
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v2, p0, Lantlr/GrammarAtom;->atomText:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iget-object v2, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 39
    .line 40
    invoke-virtual {v2}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    invoke-virtual {v0, v1, v2, v3, v4}, Lantlr/Tool;->error(Ljava/lang/String;Ljava/lang/String;II)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    invoke-virtual {v0}, Lantlr/TokenSymbol;->getTokenType()I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    iput v0, p0, Lantlr/GrammarAtom;->tokenType:I

    .line 61
    .line 62
    :cond_1
    :goto_0
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    iput p2, p0, Lantlr/GrammarElement;->line:I

    .line 67
    .line 68
    new-instance p2, Ljava/lang/String;

    .line 69
    .line 70
    invoke-direct {p2}, Ljava/lang/String;-><init>()V

    .line 71
    .line 72
    .line 73
    iput-object p2, p0, Lantlr/StringLiteralElement;->processedAtomText:Ljava/lang/String;

    .line 74
    .line 75
    const/4 p2, 0x1

    .line 76
    const/4 v0, 0x1

    .line 77
    :goto_1
    iget-object v1, p0, Lantlr/GrammarAtom;->atomText:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    sub-int/2addr v1, p2

    .line 84
    if-lt v0, v1, :cond_2

    .line 85
    .line 86
    return-void

    .line 87
    :cond_2
    iget-object v1, p0, Lantlr/GrammarAtom;->atomText:Ljava/lang/String;

    .line 88
    .line 89
    invoke-virtual {v1, v0}, Ljava/lang/String;->charAt(I)C

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    const/16 v2, 0x5c

    .line 94
    .line 95
    if-ne v1, v2, :cond_6

    .line 96
    .line 97
    add-int/lit8 v2, v0, 0x1

    .line 98
    .line 99
    iget-object v3, p0, Lantlr/GrammarAtom;->atomText:Ljava/lang/String;

    .line 100
    .line 101
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    sub-int/2addr v3, p2

    .line 106
    if-ge v2, v3, :cond_6

    .line 107
    .line 108
    iget-object v0, p0, Lantlr/GrammarAtom;->atomText:Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    const/16 v0, 0x6e

    .line 115
    .line 116
    if-eq v1, v0, :cond_5

    .line 117
    .line 118
    const/16 v0, 0x72

    .line 119
    .line 120
    if-eq v1, v0, :cond_4

    .line 121
    .line 122
    const/16 v0, 0x74

    .line 123
    .line 124
    if-eq v1, v0, :cond_3

    .line 125
    .line 126
    :goto_2
    move v0, v2

    .line 127
    goto :goto_3

    .line 128
    :cond_3
    const/16 v1, 0x9

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_4
    const/16 v1, 0xd

    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_5
    const/16 v1, 0xa

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_6
    :goto_3
    if-eqz p3, :cond_7

    .line 138
    .line 139
    move-object v2, p1

    .line 140
    check-cast v2, Lantlr/LexerGrammar;

    .line 141
    .line 142
    iget-object v2, v2, Lantlr/LexerGrammar;->charVocabulary:Lantlr/collections/impl/BitSet;

    .line 143
    .line 144
    invoke-virtual {v2, v1}, Lantlr/collections/impl/BitSet;->add(I)V

    .line 145
    .line 146
    .line 147
    :cond_7
    iget-object v2, p0, Lantlr/StringLiteralElement;->processedAtomText:Ljava/lang/String;

    .line 148
    .line 149
    new-instance v3, Ljava/lang/StringBuffer;

    .line 150
    .line 151
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-direct {v3, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    iput-object v1, p0, Lantlr/StringLiteralElement;->processedAtomText:Ljava/lang/String;

    .line 166
    .line 167
    add-int/2addr v0, p2

    .line 168
    goto :goto_1
.end method


# virtual methods
.method public generate()V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/Grammar;->generator:Lantlr/CodeGenerator;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lantlr/CodeGenerator;->gen(Lantlr/StringLiteralElement;)V

    .line 6
    .line 7
    .line 8
    return-void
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
    invoke-interface {v0, p1, p0}, Lantlr/LLkGrammarAnalyzer;->look(ILantlr/StringLiteralElement;)Lantlr/Lookahead;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
