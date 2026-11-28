.class public Lantlr/debug/InputBufferEvent;
.super Lantlr/debug/Event;
.source "SourceFile"


# static fields
.field public static final CONSUME:I = 0x0

.field public static final LA:I = 0x1

.field public static final MARK:I = 0x2

.field public static final REWIND:I = 0x3


# instance fields
.field c:C

.field lookaheadAmount:I


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lantlr/debug/Event;-><init>(Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;ICI)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lantlr/debug/Event;-><init>(Ljava/lang/Object;)V

    .line 3
    invoke-virtual {p0, p2, p3, p4}, Lantlr/debug/InputBufferEvent;->setValues(ICI)V

    return-void
.end method


# virtual methods
.method public getChar()C
    .locals 1

    .line 1
    iget-char v0, p0, Lantlr/debug/InputBufferEvent;->c:C

    .line 2
    .line 3
    return v0
.end method

.method public getLookaheadAmount()I
    .locals 1

    .line 1
    iget v0, p0, Lantlr/debug/InputBufferEvent;->lookaheadAmount:I

    .line 2
    .line 3
    return v0
.end method

.method public setChar(C)V
    .locals 0

    .line 1
    iput-char p1, p0, Lantlr/debug/InputBufferEvent;->c:C

    .line 2
    .line 3
    return-void
.end method

.method public setLookaheadAmount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lantlr/debug/InputBufferEvent;->lookaheadAmount:I

    .line 2
    .line 3
    return-void
.end method

.method public setValues(ICI)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lantlr/debug/Event;->setValues(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Lantlr/debug/InputBufferEvent;->setChar(C)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p3}, Lantlr/debug/InputBufferEvent;->setLookaheadAmount(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    const-string v1, "CharBufferEvent ["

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
    if-nez v1, :cond_0

    .line 13
    .line 14
    const-string v1, "CONSUME, "

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const-string v1, "LA, "

    .line 18
    .line 19
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lantlr/debug/InputBufferEvent;->getChar()C

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 27
    .line 28
    .line 29
    const-string v1, ","

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lantlr/debug/InputBufferEvent;->getLookaheadAmount()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 39
    .line 40
    .line 41
    const-string v1, "]"

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    return-object v0
.end method
