.class public Lantlr/TokenStreamBasicFilter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lantlr/TokenStream;
.implements Lantlr/ASdebug/IASDebugStream;


# instance fields
.field protected discardMask:Lantlr/collections/impl/BitSet;

.field protected input:Lantlr/TokenStream;


# direct methods
.method public constructor <init>(Lantlr/TokenStream;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lantlr/TokenStreamBasicFilter;->input:Lantlr/TokenStream;

    .line 5
    .line 6
    new-instance p1, Lantlr/collections/impl/BitSet;

    .line 7
    .line 8
    invoke-direct {p1}, Lantlr/collections/impl/BitSet;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lantlr/TokenStreamBasicFilter;->discardMask:Lantlr/collections/impl/BitSet;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public discard(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TokenStreamBasicFilter;->discardMask:Lantlr/collections/impl/BitSet;

    invoke-virtual {v0, p1}, Lantlr/collections/impl/BitSet;->add(I)V

    return-void
.end method

.method public discard(Lantlr/collections/impl/BitSet;)V
    .locals 0

    .line 2
    iput-object p1, p0, Lantlr/TokenStreamBasicFilter;->discardMask:Lantlr/collections/impl/BitSet;

    return-void
.end method

.method public getEntireText()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TokenStreamBasicFilter;->input:Lantlr/TokenStream;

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
    iget-object v0, p0, Lantlr/TokenStreamBasicFilter;->input:Lantlr/TokenStream;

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

.method public nextToken()Lantlr/Token;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/TokenStreamBasicFilter;->input:Lantlr/TokenStream;

    .line 2
    .line 3
    invoke-interface {v0}, Lantlr/TokenStream;->nextToken()Lantlr/Token;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v1, p0, Lantlr/TokenStreamBasicFilter;->discardMask:Lantlr/collections/impl/BitSet;

    .line 10
    .line 11
    invoke-virtual {v0}, Lantlr/Token;->getType()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-virtual {v1, v2}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    iget-object v0, p0, Lantlr/TokenStreamBasicFilter;->input:Lantlr/TokenStream;

    .line 23
    .line 24
    invoke-interface {v0}, Lantlr/TokenStream;->nextToken()Lantlr/Token;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    :goto_1
    return-object v0
.end method
