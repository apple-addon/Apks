.class public abstract Lantlr/InputBuffer;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected markerOffset:I

.field protected nMarkers:I

.field protected numToConsume:I

.field protected queue:Lantlr/CharQueue;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lantlr/InputBuffer;->nMarkers:I

    .line 6
    .line 7
    iput v0, p0, Lantlr/InputBuffer;->markerOffset:I

    .line 8
    .line 9
    iput v0, p0, Lantlr/InputBuffer;->numToConsume:I

    .line 10
    .line 11
    new-instance v0, Lantlr/CharQueue;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-direct {v0, v1}, Lantlr/CharQueue;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lantlr/InputBuffer;->queue:Lantlr/CharQueue;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public LA(I)C
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/CharStreamException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lantlr/InputBuffer;->fill(I)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lantlr/InputBuffer;->queue:Lantlr/CharQueue;

    .line 5
    .line 6
    iget v1, p0, Lantlr/InputBuffer;->markerOffset:I

    .line 7
    .line 8
    add-int/2addr v1, p1

    .line 9
    add-int/lit8 v1, v1, -0x1

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lantlr/CharQueue;->elementAt(I)C

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public commit()V
    .locals 1

    .line 1
    iget v0, p0, Lantlr/InputBuffer;->nMarkers:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    iput v0, p0, Lantlr/InputBuffer;->nMarkers:I

    .line 6
    .line 7
    return-void
.end method

.method public consume()V
    .locals 1

    .line 1
    iget v0, p0, Lantlr/InputBuffer;->numToConsume:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lantlr/InputBuffer;->numToConsume:I

    .line 6
    .line 7
    return-void
.end method

.method public abstract fill(I)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/CharStreamException;
        }
    .end annotation
.end method

.method public getLAChars()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lantlr/InputBuffer;->markerOffset:I

    .line 7
    .line 8
    :goto_0
    iget-object v2, p0, Lantlr/InputBuffer;->queue:Lantlr/CharQueue;

    .line 9
    .line 10
    iget v3, v2, Lantlr/CharQueue;->nbrEntries:I

    .line 11
    .line 12
    if-lt v1, v3, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0

    .line 19
    :cond_0
    invoke-virtual {v2, v1}, Lantlr/CharQueue;->elementAt(I)C

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 24
    .line 25
    .line 26
    add-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    goto :goto_0
.end method

.method public getMarkedChars()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    iget v2, p0, Lantlr/InputBuffer;->markerOffset:I

    .line 8
    .line 9
    if-lt v1, v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object v2, p0, Lantlr/InputBuffer;->queue:Lantlr/CharQueue;

    .line 17
    .line 18
    invoke-virtual {v2, v1}, Lantlr/CharQueue;->elementAt(I)C

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 23
    .line 24
    .line 25
    add-int/lit8 v1, v1, 0x1

    .line 26
    .line 27
    goto :goto_0
.end method

.method public isMarked()Z
    .locals 1

    .line 1
    iget v0, p0, Lantlr/InputBuffer;->nMarkers:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public mark()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lantlr/InputBuffer;->syncConsume()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lantlr/InputBuffer;->nMarkers:I

    .line 5
    .line 6
    add-int/lit8 v0, v0, 0x1

    .line 7
    .line 8
    iput v0, p0, Lantlr/InputBuffer;->nMarkers:I

    .line 9
    .line 10
    iget v0, p0, Lantlr/InputBuffer;->markerOffset:I

    .line 11
    .line 12
    return v0
.end method

.method public reset()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lantlr/InputBuffer;->nMarkers:I

    .line 3
    .line 4
    iput v0, p0, Lantlr/InputBuffer;->markerOffset:I

    .line 5
    .line 6
    iput v0, p0, Lantlr/InputBuffer;->numToConsume:I

    .line 7
    .line 8
    iget-object v0, p0, Lantlr/InputBuffer;->queue:Lantlr/CharQueue;

    .line 9
    .line 10
    invoke-virtual {v0}, Lantlr/CharQueue;->reset()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public rewind(I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lantlr/InputBuffer;->syncConsume()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lantlr/InputBuffer;->markerOffset:I

    .line 5
    .line 6
    iget p1, p0, Lantlr/InputBuffer;->nMarkers:I

    .line 7
    .line 8
    add-int/lit8 p1, p1, -0x1

    .line 9
    .line 10
    iput p1, p0, Lantlr/InputBuffer;->nMarkers:I

    .line 11
    .line 12
    return-void
.end method

.method public syncConsume()V
    .locals 1

    .line 1
    :goto_0
    iget v0, p0, Lantlr/InputBuffer;->numToConsume:I

    .line 2
    .line 3
    if-gtz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p0, Lantlr/InputBuffer;->nMarkers:I

    .line 7
    .line 8
    if-lez v0, :cond_1

    .line 9
    .line 10
    iget v0, p0, Lantlr/InputBuffer;->markerOffset:I

    .line 11
    .line 12
    add-int/lit8 v0, v0, 0x1

    .line 13
    .line 14
    iput v0, p0, Lantlr/InputBuffer;->markerOffset:I

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    iget-object v0, p0, Lantlr/InputBuffer;->queue:Lantlr/CharQueue;

    .line 18
    .line 19
    invoke-virtual {v0}, Lantlr/CharQueue;->removeFirst()V

    .line 20
    .line 21
    .line 22
    :goto_1
    iget v0, p0, Lantlr/InputBuffer;->numToConsume:I

    .line 23
    .line 24
    add-int/lit8 v0, v0, -0x1

    .line 25
    .line 26
    iput v0, p0, Lantlr/InputBuffer;->numToConsume:I

    .line 27
    .line 28
    goto :goto_0
.end method
