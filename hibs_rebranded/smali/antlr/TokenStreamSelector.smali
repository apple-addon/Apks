.class public Lantlr/TokenStreamSelector;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lantlr/TokenStream;
.implements Lantlr/ASdebug/IASDebugStream;


# instance fields
.field protected input:Lantlr/TokenStream;

.field protected inputStreamNames:Ljava/util/Hashtable;

.field protected streamStack:Lantlr/collections/Stack;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lantlr/collections/impl/LList;

    .line 5
    .line 6
    invoke-direct {v0}, Lantlr/collections/impl/LList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lantlr/TokenStreamSelector;->streamStack:Lantlr/collections/Stack;

    .line 10
    .line 11
    new-instance v0, Ljava/util/Hashtable;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/Hashtable;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lantlr/TokenStreamSelector;->inputStreamNames:Ljava/util/Hashtable;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public addInputStream(Lantlr/TokenStream;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TokenStreamSelector;->inputStreamNames:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {v0, p2, p1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getCurrentStream()Lantlr/TokenStream;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TokenStreamSelector;->input:Lantlr/TokenStream;

    .line 2
    .line 3
    return-object v0
.end method

.method public getEntireText()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TokenStreamSelector;->input:Lantlr/TokenStream;

    .line 2
    .line 3
    invoke-static {v0}, Lantlr/ASdebug/ASDebugStream;->getEntireText(Lantlr/TokenStream;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getOffsetInfo(Lantlr/Token;)Lantlr/ASdebug/TokenOffsetInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TokenStreamSelector;->input:Lantlr/TokenStream;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lantlr/ASdebug/ASDebugStream;->getOffsetInfo(Lantlr/TokenStream;Lantlr/Token;)Lantlr/ASdebug/TokenOffsetInfo;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getStream(Ljava/lang/String;)Lantlr/TokenStream;
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/TokenStreamSelector;->inputStreamNames:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lantlr/TokenStream;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 13
    .line 14
    new-instance v1, Ljava/lang/StringBuffer;

    .line 15
    .line 16
    const-string v2, "TokenStream "

    .line 17
    .line 18
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 22
    .line 23
    .line 24
    const-string p1, " not found"

    .line 25
    .line 26
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw v0
.end method

.method public nextToken()Lantlr/Token;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    :catch_0
    :try_start_0
    iget-object v0, p0, Lantlr/TokenStreamSelector;->input:Lantlr/TokenStream;

    .line 2
    .line 3
    invoke-interface {v0}, Lantlr/TokenStream;->nextToken()Lantlr/Token;

    .line 4
    .line 5
    .line 6
    move-result-object v0
    :try_end_0
    .catch Lantlr/TokenStreamRetryException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-object v0
.end method

.method public pop()Lantlr/TokenStream;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TokenStreamSelector;->streamStack:Lantlr/collections/Stack;

    .line 2
    .line 3
    invoke-interface {v0}, Lantlr/collections/Stack;->pop()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lantlr/TokenStream;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lantlr/TokenStreamSelector;->select(Lantlr/TokenStream;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public push(Lantlr/TokenStream;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/TokenStreamSelector;->streamStack:Lantlr/collections/Stack;

    iget-object v1, p0, Lantlr/TokenStreamSelector;->input:Lantlr/TokenStream;

    invoke-interface {v0, v1}, Lantlr/collections/Stack;->push(Ljava/lang/Object;)V

    .line 2
    invoke-virtual {p0, p1}, Lantlr/TokenStreamSelector;->select(Lantlr/TokenStream;)V

    return-void
.end method

.method public push(Ljava/lang/String;)V
    .locals 2

    .line 3
    iget-object v0, p0, Lantlr/TokenStreamSelector;->streamStack:Lantlr/collections/Stack;

    iget-object v1, p0, Lantlr/TokenStreamSelector;->input:Lantlr/TokenStream;

    invoke-interface {v0, v1}, Lantlr/collections/Stack;->push(Ljava/lang/Object;)V

    .line 4
    invoke-virtual {p0, p1}, Lantlr/TokenStreamSelector;->select(Ljava/lang/String;)V

    return-void
.end method

.method public retry()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamRetryException;
        }
    .end annotation

    .line 1
    new-instance v0, Lantlr/TokenStreamRetryException;

    .line 2
    .line 3
    invoke-direct {v0}, Lantlr/TokenStreamRetryException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public select(Lantlr/TokenStream;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/TokenStreamSelector;->input:Lantlr/TokenStream;

    return-void
.end method

.method public select(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1}, Lantlr/TokenStreamSelector;->getStream(Ljava/lang/String;)Lantlr/TokenStream;

    move-result-object p1

    iput-object p1, p0, Lantlr/TokenStreamSelector;->input:Lantlr/TokenStream;

    return-void
.end method
