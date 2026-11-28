.class Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;
.super Lcom/sun/jersey/core/header/reader/HttpHeaderReader;
.source "SourceFile"


# instance fields
.field isTerminated:Z

.field private reader:Lcom/sun/jersey/core/header/reader/HttpHeaderReader;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/header/reader/HttpHeaderReader;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->reader:Lcom/sun/jersey/core/header/reader/HttpHeaderReader;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getEvent()Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->reader:Lcom/sun/jersey/core/header/reader/HttpHeaderReader;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getEvent()Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getEventValue()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->reader:Lcom/sun/jersey/core/header/reader/HttpHeaderReader;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getEventValue()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getIndex()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->reader:Lcom/sun/jersey/core/header/reader/HttpHeaderReader;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getIndex()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getRemainder()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->reader:Lcom/sun/jersey/core/header/reader/HttpHeaderReader;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->getRemainder()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public hasNext()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->isTerminated:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->reader:Lcom/sun/jersey/core/header/reader/HttpHeaderReader;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    iget-object v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->reader:Lcom/sun/jersey/core/header/reader/HttpHeaderReader;

    .line 16
    .line 17
    const/16 v2, 0x2c

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    invoke-virtual {v0, v2, v3}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNextSeparator(CZ)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iput-boolean v3, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->isTerminated:Z

    .line 27
    .line 28
    return v1

    .line 29
    :cond_1
    return v3

    .line 30
    :cond_2
    return v1
.end method

.method public hasNextSeparator(CZ)Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->isTerminated:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->reader:Lcom/sun/jersey/core/header/reader/HttpHeaderReader;

    .line 8
    .line 9
    const/16 v2, 0x2c

    .line 10
    .line 11
    invoke-virtual {v0, v2, p2}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNextSeparator(CZ)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    iput-boolean p1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->isTerminated:Z

    .line 19
    .line 20
    return v1

    .line 21
    :cond_1
    iget-object v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->reader:Lcom/sun/jersey/core/header/reader/HttpHeaderReader;

    .line 22
    .line 23
    invoke-virtual {v0, p1, p2}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNextSeparator(CZ)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1
.end method

.method public next()Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->next(Z)Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    move-result-object v0

    return-object v0
.end method

.method public next(Z)Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 2
    iget-boolean v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->isTerminated:Z

    const-string v1, "End of header"

    if-nez v0, :cond_1

    .line 3
    iget-object v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->reader:Lcom/sun/jersey/core/header/reader/HttpHeaderReader;

    const/16 v2, 0x2c

    invoke-virtual {v0, v2, p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNextSeparator(CZ)Z

    move-result v0

    if-nez v0, :cond_0

    .line 4
    iget-object v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->reader:Lcom/sun/jersey/core/header/reader/HttpHeaderReader;

    invoke-virtual {v0, p1}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->next(Z)Lcom/sun/jersey/core/header/reader/HttpHeaderReader$Event;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->isTerminated:Z

    .line 6
    new-instance p1, Ljava/text/ParseException;

    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->getIndex()I

    move-result v0

    invoke-direct {p1, v1, v0}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p1

    .line 7
    :cond_1
    new-instance p1, Ljava/text/ParseException;

    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->getIndex()I

    move-result v0

    invoke-direct {p1, v1, v0}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    throw p1
.end method

.method public nextSeparatedString(CC)Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->isTerminated:Z

    .line 2
    .line 3
    const-string v1, "End of header"

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->reader:Lcom/sun/jersey/core/header/reader/HttpHeaderReader;

    .line 8
    .line 9
    const/16 v2, 0x2c

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    invoke-virtual {v0, v2, v3}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->hasNextSeparator(CZ)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->reader:Lcom/sun/jersey/core/header/reader/HttpHeaderReader;

    .line 19
    .line 20
    invoke-virtual {v0, p1, p2}, Lcom/sun/jersey/core/header/reader/HttpHeaderReader;->nextSeparatedString(CC)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :cond_0
    iput-boolean v3, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->isTerminated:Z

    .line 26
    .line 27
    new-instance p1, Ljava/text/ParseException;

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->getIndex()I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    invoke-direct {p1, v1, p2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 34
    .line 35
    .line 36
    throw p1

    .line 37
    :cond_1
    new-instance p1, Ljava/text/ParseException;

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->getIndex()I

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    invoke-direct {p1, v1, p2}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 44
    .line 45
    .line 46
    throw p1
.end method

.method public reset()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/sun/jersey/core/header/reader/HttpHeaderListAdapter;->isTerminated:Z

    .line 3
    .line 4
    return-void
.end method
