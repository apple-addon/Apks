.class public Lantlr/TokenBuffer;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected input:Lantlr/TokenStream;

.field markerOffset:I

.field nMarkers:I

.field numToConsume:I

.field queue:Lantlr/TokenQueue;


# direct methods
.method public constructor <init>(Lantlr/TokenStream;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lantlr/TokenBuffer;->nMarkers:I

    .line 6
    .line 7
    iput v0, p0, Lantlr/TokenBuffer;->markerOffset:I

    .line 8
    .line 9
    iput v0, p0, Lantlr/TokenBuffer;->numToConsume:I

    .line 10
    .line 11
    iput-object p1, p0, Lantlr/TokenBuffer;->input:Lantlr/TokenStream;

    .line 12
    .line 13
    new-instance p1, Lantlr/TokenQueue;

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    invoke-direct {p1, v0}, Lantlr/TokenQueue;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lantlr/TokenBuffer;->queue:Lantlr/TokenQueue;

    .line 20
    .line 21
    return-void
.end method

.method private final fill(I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lantlr/TokenBuffer;->syncConsume()V

    .line 2
    .line 3
    .line 4
    :goto_0
    iget-object v0, p0, Lantlr/TokenBuffer;->queue:Lantlr/TokenQueue;

    .line 5
    .line 6
    iget v1, v0, Lantlr/TokenQueue;->nbrEntries:I

    .line 7
    .line 8
    iget v2, p0, Lantlr/TokenBuffer;->markerOffset:I

    .line 9
    .line 10
    add-int/2addr v2, p1

    .line 11
    if-lt v1, v2, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v1, p0, Lantlr/TokenBuffer;->input:Lantlr/TokenStream;

    .line 15
    .line 16
    invoke-interface {v1}, Lantlr/TokenStream;->nextToken()Lantlr/Token;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Lantlr/TokenQueue;->append(Lantlr/Token;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0
.end method

.method private final syncConsume()V
    .locals 1

    .line 1
    :goto_0
    iget v0, p0, Lantlr/TokenBuffer;->numToConsume:I

    .line 2
    .line 3
    if-gtz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p0, Lantlr/TokenBuffer;->nMarkers:I

    .line 7
    .line 8
    if-lez v0, :cond_1

    .line 9
    .line 10
    iget v0, p0, Lantlr/TokenBuffer;->markerOffset:I

    .line 11
    .line 12
    add-int/lit8 v0, v0, 0x1

    .line 13
    .line 14
    iput v0, p0, Lantlr/TokenBuffer;->markerOffset:I

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    iget-object v0, p0, Lantlr/TokenBuffer;->queue:Lantlr/TokenQueue;

    .line 18
    .line 19
    invoke-virtual {v0}, Lantlr/TokenQueue;->removeFirst()V

    .line 20
    .line 21
    .line 22
    :goto_1
    iget v0, p0, Lantlr/TokenBuffer;->numToConsume:I

    .line 23
    .line 24
    add-int/lit8 v0, v0, -0x1

    .line 25
    .line 26
    iput v0, p0, Lantlr/TokenBuffer;->numToConsume:I

    .line 27
    .line 28
    goto :goto_0
.end method


# virtual methods
.method public final LA(I)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lantlr/TokenBuffer;->fill(I)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lantlr/TokenBuffer;->queue:Lantlr/TokenQueue;

    .line 5
    .line 6
    iget v1, p0, Lantlr/TokenBuffer;->markerOffset:I

    .line 7
    .line 8
    add-int/2addr v1, p1

    .line 9
    add-int/lit8 v1, v1, -0x1

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lantlr/TokenQueue;->elementAt(I)Lantlr/Token;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Lantlr/Token;->getType()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public final LT(I)Lantlr/Token;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lantlr/TokenBuffer;->fill(I)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lantlr/TokenBuffer;->queue:Lantlr/TokenQueue;

    .line 5
    .line 6
    iget v1, p0, Lantlr/TokenBuffer;->markerOffset:I

    .line 7
    .line 8
    add-int/2addr v1, p1

    .line 9
    add-int/lit8 v1, v1, -0x1

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lantlr/TokenQueue;->elementAt(I)Lantlr/Token;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final consume()V
    .locals 1

    .line 1
    iget v0, p0, Lantlr/TokenBuffer;->numToConsume:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lantlr/TokenBuffer;->numToConsume:I

    .line 6
    .line 7
    return-void
.end method

.method public getInput()Lantlr/TokenStream;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TokenBuffer;->input:Lantlr/TokenStream;

    .line 2
    .line 3
    return-object v0
.end method

.method public final mark()I
    .locals 1

    .line 1
    invoke-direct {p0}, Lantlr/TokenBuffer;->syncConsume()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lantlr/TokenBuffer;->nMarkers:I

    .line 5
    .line 6
    add-int/lit8 v0, v0, 0x1

    .line 7
    .line 8
    iput v0, p0, Lantlr/TokenBuffer;->nMarkers:I

    .line 9
    .line 10
    iget v0, p0, Lantlr/TokenBuffer;->markerOffset:I

    .line 11
    .line 12
    return v0
.end method

.method public final reset()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lantlr/TokenBuffer;->nMarkers:I

    .line 3
    .line 4
    iput v0, p0, Lantlr/TokenBuffer;->markerOffset:I

    .line 5
    .line 6
    iput v0, p0, Lantlr/TokenBuffer;->numToConsume:I

    .line 7
    .line 8
    iget-object v0, p0, Lantlr/TokenBuffer;->queue:Lantlr/TokenQueue;

    .line 9
    .line 10
    invoke-virtual {v0}, Lantlr/TokenQueue;->reset()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final rewind(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lantlr/TokenBuffer;->syncConsume()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lantlr/TokenBuffer;->markerOffset:I

    .line 5
    .line 6
    iget p1, p0, Lantlr/TokenBuffer;->nMarkers:I

    .line 7
    .line 8
    add-int/lit8 p1, p1, -0x1

    .line 9
    .line 10
    iput p1, p0, Lantlr/TokenBuffer;->nMarkers:I

    .line 11
    .line 12
    return-void
.end method
