.class public Lantlr/LLkParser;
.super Lantlr/Parser;
.source "SourceFile"


# instance fields
.field k:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lantlr/Parser;-><init>()V

    .line 2
    iput p1, p0, Lantlr/LLkParser;->k:I

    return-void
.end method

.method public constructor <init>(Lantlr/ParserSharedInputState;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lantlr/Parser;-><init>(Lantlr/ParserSharedInputState;)V

    .line 4
    iput p2, p0, Lantlr/LLkParser;->k:I

    return-void
.end method

.method public constructor <init>(Lantlr/TokenBuffer;I)V
    .locals 0

    .line 5
    invoke-direct {p0}, Lantlr/Parser;-><init>()V

    .line 6
    iput p2, p0, Lantlr/LLkParser;->k:I

    .line 7
    invoke-virtual {p0, p1}, Lantlr/Parser;->setTokenBuffer(Lantlr/TokenBuffer;)V

    return-void
.end method

.method public constructor <init>(Lantlr/TokenStream;I)V
    .locals 0

    .line 8
    invoke-direct {p0}, Lantlr/Parser;-><init>()V

    .line 9
    iput p2, p0, Lantlr/LLkParser;->k:I

    .line 10
    new-instance p2, Lantlr/TokenBuffer;

    invoke-direct {p2, p1}, Lantlr/TokenBuffer;-><init>(Lantlr/TokenStream;)V

    .line 11
    invoke-virtual {p0, p2}, Lantlr/Parser;->setTokenBuffer(Lantlr/TokenBuffer;)V

    return-void
.end method

.method private trace(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lantlr/Parser;->traceIndent()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 5
    .line 6
    new-instance v1, Ljava/lang/StringBuffer;

    .line 7
    .line 8
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-direct {v1, p1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 19
    .line 20
    iget p1, p1, Lantlr/ParserSharedInputState;->guessing:I

    .line 21
    .line 22
    if-lez p1, :cond_0

    .line 23
    .line 24
    const-string p1, "; [guessing]"

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const-string p1, "; "

    .line 28
    .line 29
    :goto_0
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const/4 p1, 0x1

    .line 40
    const/4 p2, 0x1

    .line 41
    :goto_1
    iget v0, p0, Lantlr/LLkParser;->k:I

    .line 42
    .line 43
    if-le p2, v0, :cond_1

    .line 44
    .line 45
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 46
    .line 47
    const-string p2, ""

    .line 48
    .line 49
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    if-eq p2, p1, :cond_2

    .line 54
    .line 55
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 56
    .line 57
    const-string v1, ", "

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    :cond_2
    invoke-virtual {p0, p2}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    const-string v1, "LA("

    .line 67
    .line 68
    if-eqz v0, :cond_3

    .line 69
    .line 70
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 71
    .line 72
    new-instance v2, Ljava/lang/StringBuffer;

    .line 73
    .line 74
    invoke-direct {v2, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2, p2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 78
    .line 79
    .line 80
    const-string v1, ")=="

    .line 81
    .line 82
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0, p2}, Lantlr/LLkParser;->LT(I)Lantlr/Token;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v1}, Lantlr/Token;->getText()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_3
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 105
    .line 106
    new-instance v2, Ljava/lang/StringBuffer;

    .line 107
    .line 108
    invoke-direct {v2, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v2, p2}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 112
    .line 113
    .line 114
    const-string v1, ")==null"

    .line 115
    .line 116
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->print(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    :goto_2
    add-int/lit8 p2, p2, 0x1

    .line 127
    .line 128
    goto :goto_1
.end method


# virtual methods
.method public LA(I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/ParserSharedInputState;->input:Lantlr/TokenBuffer;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lantlr/TokenBuffer;->LA(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public LT(I)Lantlr/Token;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/ParserSharedInputState;->input:Lantlr/TokenBuffer;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lantlr/TokenBuffer;->LT(I)Lantlr/Token;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public consume()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/Parser;->inputState:Lantlr/ParserSharedInputState;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/ParserSharedInputState;->input:Lantlr/TokenBuffer;

    .line 4
    .line 5
    invoke-virtual {v0}, Lantlr/TokenBuffer;->consume()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public traceIn(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lantlr/Parser;->traceDepth:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lantlr/Parser;->traceDepth:I

    .line 6
    .line 7
    const-string v0, "> "

    .line 8
    .line 9
    invoke-direct {p0, v0, p1}, Lantlr/LLkParser;->trace(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public traceOut(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    const-string v0, "< "

    .line 2
    .line 3
    invoke-direct {p0, v0, p1}, Lantlr/LLkParser;->trace(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget p1, p0, Lantlr/Parser;->traceDepth:I

    .line 7
    .line 8
    add-int/lit8 p1, p1, -0x1

    .line 9
    .line 10
    iput p1, p0, Lantlr/Parser;->traceDepth:I

    .line 11
    .line 12
    return-void
.end method
