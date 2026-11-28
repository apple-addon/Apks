.class public abstract Lantlr/debug/GuessingEvent;
.super Lantlr/debug/Event;
.source "SourceFile"


# instance fields
.field private guessing:I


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
    invoke-direct {p0, p1, p2}, Lantlr/debug/Event;-><init>(Ljava/lang/Object;I)V

    return-void
.end method


# virtual methods
.method public getGuessing()I
    .locals 1

    .line 1
    iget v0, p0, Lantlr/debug/GuessingEvent;->guessing:I

    .line 2
    .line 3
    return v0
.end method

.method public setGuessing(I)V
    .locals 0

    .line 1
    iput p1, p0, Lantlr/debug/GuessingEvent;->guessing:I

    .line 2
    .line 3
    return-void
.end method

.method public setValues(II)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lantlr/debug/Event;->setValues(I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Lantlr/debug/GuessingEvent;->setGuessing(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
