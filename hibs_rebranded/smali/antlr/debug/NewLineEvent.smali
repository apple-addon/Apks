.class public Lantlr/debug/NewLineEvent;
.super Lantlr/debug/Event;
.source "SourceFile"


# instance fields
.field private line:I


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lantlr/debug/Event;-><init>(Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lantlr/debug/Event;-><init>(Ljava/lang/Object;)V

    .line 3
    invoke-virtual {p0, p2}, Lantlr/debug/NewLineEvent;->setValues(I)V

    return-void
.end method


# virtual methods
.method public getLine()I
    .locals 1

    .line 1
    iget v0, p0, Lantlr/debug/NewLineEvent;->line:I

    .line 2
    .line 3
    return v0
.end method

.method public setLine(I)V
    .locals 0

    .line 1
    iput p1, p0, Lantlr/debug/NewLineEvent;->line:I

    .line 2
    .line 3
    return-void
.end method

.method public setValues(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lantlr/debug/NewLineEvent;->setLine(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    const-string v1, "NewLineEvent ["

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, Lantlr/debug/NewLineEvent;->line:I

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 11
    .line 12
    .line 13
    const-string v1, "]"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method
