.class public Lantlr/debug/TraceEvent;
.super Lantlr/debug/GuessingEvent;
.source "SourceFile"


# static fields
.field public static DONE_PARSING:I = 0x2

.field public static ENTER:I = 0x0

.field public static EXIT:I = 0x1


# instance fields
.field private data:I

.field private ruleNum:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lantlr/debug/GuessingEvent;-><init>(Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;IIII)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lantlr/debug/GuessingEvent;-><init>(Ljava/lang/Object;)V

    .line 3
    invoke-virtual {p0, p2, p3, p4, p5}, Lantlr/debug/TraceEvent;->setValues(IIII)V

    return-void
.end method


# virtual methods
.method public getData()I
    .locals 1

    .line 1
    iget v0, p0, Lantlr/debug/TraceEvent;->data:I

    .line 2
    .line 3
    return v0
.end method

.method public getRuleNum()I
    .locals 1

    .line 1
    iget v0, p0, Lantlr/debug/TraceEvent;->ruleNum:I

    .line 2
    .line 3
    return v0
.end method

.method public setData(I)V
    .locals 0

    .line 1
    iput p1, p0, Lantlr/debug/TraceEvent;->data:I

    .line 2
    .line 3
    return-void
.end method

.method public setRuleNum(I)V
    .locals 0

    .line 1
    iput p1, p0, Lantlr/debug/TraceEvent;->ruleNum:I

    .line 2
    .line 3
    return-void
.end method

.method public setValues(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p3}, Lantlr/debug/GuessingEvent;->setValues(II)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Lantlr/debug/TraceEvent;->setRuleNum(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p4}, Lantlr/debug/TraceEvent;->setData(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    const-string v1, "ParserTraceEvent ["

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lantlr/debug/Event;->getType()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    sget v2, Lantlr/debug/TraceEvent;->ENTER:I

    .line 13
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    const-string v1, "enter,"

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const-string v1, "exit,"

    .line 20
    .line 21
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lantlr/debug/TraceEvent;->getRuleNum()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 29
    .line 30
    .line 31
    const-string v1, ","

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lantlr/debug/GuessingEvent;->getGuessing()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 41
    .line 42
    .line 43
    const-string v1, "]"

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    return-object v0
.end method
