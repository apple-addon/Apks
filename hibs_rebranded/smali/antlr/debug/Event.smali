.class public abstract Lantlr/debug/Event;
.super Ljava/util/EventObject;
.source "SourceFile"


# instance fields
.field private type:I


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ljava/util/EventObject;-><init>(Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Ljava/util/EventObject;-><init>(Ljava/lang/Object;)V

    .line 3
    invoke-virtual {p0, p2}, Lantlr/debug/Event;->setType(I)V

    return-void
.end method


# virtual methods
.method public getType()I
    .locals 1

    .line 1
    iget v0, p0, Lantlr/debug/Event;->type:I

    .line 2
    .line 3
    return v0
.end method

.method public setType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lantlr/debug/Event;->type:I

    .line 2
    .line 3
    return-void
.end method

.method public setValues(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lantlr/debug/Event;->setType(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
