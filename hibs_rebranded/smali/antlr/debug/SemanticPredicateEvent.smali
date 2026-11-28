.class public Lantlr/debug/SemanticPredicateEvent;
.super Lantlr/debug/GuessingEvent;
.source "SourceFile"


# static fields
.field public static final PREDICTING:I = 0x1

.field public static final VALIDATING:I


# instance fields
.field private condition:I

.field private result:Z


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lantlr/debug/GuessingEvent;-><init>(Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lantlr/debug/GuessingEvent;-><init>(Ljava/lang/Object;I)V

    return-void
.end method


# virtual methods
.method public getCondition()I
    .locals 1

    .line 1
    iget v0, p0, Lantlr/debug/SemanticPredicateEvent;->condition:I

    .line 2
    .line 3
    return v0
.end method

.method public getResult()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/debug/SemanticPredicateEvent;->result:Z

    .line 2
    .line 3
    return v0
.end method

.method public setCondition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lantlr/debug/SemanticPredicateEvent;->condition:I

    .line 2
    .line 3
    return-void
.end method

.method public setResult(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lantlr/debug/SemanticPredicateEvent;->result:Z

    .line 2
    .line 3
    return-void
.end method

.method public setValues(IIZI)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p4}, Lantlr/debug/GuessingEvent;->setValues(II)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Lantlr/debug/SemanticPredicateEvent;->setCondition(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p3}, Lantlr/debug/SemanticPredicateEvent;->setResult(Z)V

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
    const-string v1, "SemanticPredicateEvent ["

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lantlr/debug/SemanticPredicateEvent;->getCondition()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 13
    .line 14
    .line 15
    const-string v1, ","

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lantlr/debug/SemanticPredicateEvent;->getResult()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Z)Ljava/lang/StringBuffer;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lantlr/debug/GuessingEvent;->getGuessing()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 35
    .line 36
    .line 37
    const-string v1, "]"

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    return-object v0
.end method
