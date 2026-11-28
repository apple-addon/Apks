.class public Lantlr/TokenStreamHiddenTokenFilter;
.super Lantlr/TokenStreamBasicFilter;
.source "SourceFile"

# interfaces
.implements Lantlr/TokenStream;


# instance fields
.field protected firstHidden:Lantlr/CommonHiddenStreamToken;

.field protected hideMask:Lantlr/collections/impl/BitSet;

.field protected lastHiddenToken:Lantlr/CommonHiddenStreamToken;

.field protected nextMonitoredToken:Lantlr/CommonHiddenStreamToken;


# direct methods
.method public constructor <init>(Lantlr/TokenStream;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lantlr/TokenStreamBasicFilter;-><init>(Lantlr/TokenStream;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Lantlr/TokenStreamHiddenTokenFilter;->firstHidden:Lantlr/CommonHiddenStreamToken;

    .line 6
    .line 7
    new-instance p1, Lantlr/collections/impl/BitSet;

    .line 8
    .line 9
    invoke-direct {p1}, Lantlr/collections/impl/BitSet;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lantlr/TokenStreamHiddenTokenFilter;->hideMask:Lantlr/collections/impl/BitSet;

    .line 13
    .line 14
    return-void
.end method

.method private consumeFirst()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lantlr/TokenStreamHiddenTokenFilter;->consume()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :goto_0
    iget-object v1, p0, Lantlr/TokenStreamHiddenTokenFilter;->hideMask:Lantlr/collections/impl/BitSet;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-virtual {p0, v2}, Lantlr/TokenStreamHiddenTokenFilter;->LA(I)Lantlr/CommonHiddenStreamToken;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    invoke-virtual {v3}, Lantlr/Token;->getType()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    invoke-virtual {v1, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    iget-object v1, p0, Lantlr/TokenStreamBasicFilter;->discardMask:Lantlr/collections/impl/BitSet;

    .line 23
    .line 24
    invoke-virtual {p0, v2}, Lantlr/TokenStreamHiddenTokenFilter;->LA(I)Lantlr/CommonHiddenStreamToken;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v3}, Lantlr/Token;->getType()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    invoke-virtual {v1, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_0

    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    iget-object v1, p0, Lantlr/TokenStreamHiddenTokenFilter;->hideMask:Lantlr/collections/impl/BitSet;

    .line 40
    .line 41
    invoke-virtual {p0, v2}, Lantlr/TokenStreamHiddenTokenFilter;->LA(I)Lantlr/CommonHiddenStreamToken;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3}, Lantlr/Token;->getType()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    invoke-virtual {v1, v3}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    if-nez v0, :cond_1

    .line 56
    .line 57
    invoke-virtual {p0, v2}, Lantlr/TokenStreamHiddenTokenFilter;->LA(I)Lantlr/CommonHiddenStreamToken;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    invoke-virtual {p0, v2}, Lantlr/TokenStreamHiddenTokenFilter;->LA(I)Lantlr/CommonHiddenStreamToken;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v0, v1}, Lantlr/CommonHiddenStreamToken;->setHiddenAfter(Lantlr/CommonHiddenStreamToken;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v2}, Lantlr/TokenStreamHiddenTokenFilter;->LA(I)Lantlr/CommonHiddenStreamToken;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v1, v0}, Lantlr/CommonHiddenStreamToken;->setHiddenBefore(Lantlr/CommonHiddenStreamToken;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, v2}, Lantlr/TokenStreamHiddenTokenFilter;->LA(I)Lantlr/CommonHiddenStreamToken;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    :goto_1
    iput-object v0, p0, Lantlr/TokenStreamHiddenTokenFilter;->lastHiddenToken:Lantlr/CommonHiddenStreamToken;

    .line 81
    .line 82
    iget-object v1, p0, Lantlr/TokenStreamHiddenTokenFilter;->firstHidden:Lantlr/CommonHiddenStreamToken;

    .line 83
    .line 84
    if-nez v1, :cond_2

    .line 85
    .line 86
    iput-object v0, p0, Lantlr/TokenStreamHiddenTokenFilter;->firstHidden:Lantlr/CommonHiddenStreamToken;

    .line 87
    .line 88
    :cond_2
    invoke-virtual {p0}, Lantlr/TokenStreamHiddenTokenFilter;->consume()V

    .line 89
    .line 90
    .line 91
    goto :goto_0
.end method


# virtual methods
.method public LA(I)Lantlr/CommonHiddenStreamToken;
    .locals 0

    .line 1
    iget-object p1, p0, Lantlr/TokenStreamHiddenTokenFilter;->nextMonitoredToken:Lantlr/CommonHiddenStreamToken;

    .line 2
    .line 3
    return-object p1
.end method

.method public consume()V
    .locals 1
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
    check-cast v0, Lantlr/CommonHiddenStreamToken;

    .line 8
    .line 9
    iput-object v0, p0, Lantlr/TokenStreamHiddenTokenFilter;->nextMonitoredToken:Lantlr/CommonHiddenStreamToken;

    .line 10
    .line 11
    return-void
.end method

.method public getDiscardMask()Lantlr/collections/impl/BitSet;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TokenStreamBasicFilter;->discardMask:Lantlr/collections/impl/BitSet;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHiddenAfter(Lantlr/CommonHiddenStreamToken;)Lantlr/CommonHiddenStreamToken;
    .locals 0

    .line 1
    invoke-virtual {p1}, Lantlr/CommonHiddenStreamToken;->getHiddenAfter()Lantlr/CommonHiddenStreamToken;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getHiddenBefore(Lantlr/CommonHiddenStreamToken;)Lantlr/CommonHiddenStreamToken;
    .locals 0

    .line 1
    invoke-virtual {p1}, Lantlr/CommonHiddenStreamToken;->getHiddenBefore()Lantlr/CommonHiddenStreamToken;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getHideMask()Lantlr/collections/impl/BitSet;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TokenStreamHiddenTokenFilter;->hideMask:Lantlr/collections/impl/BitSet;

    .line 2
    .line 3
    return-object v0
.end method

.method public getInitialHiddenToken()Lantlr/CommonHiddenStreamToken;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TokenStreamHiddenTokenFilter;->firstHidden:Lantlr/CommonHiddenStreamToken;

    .line 2
    .line 3
    return-object v0
.end method

.method public hide(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/TokenStreamHiddenTokenFilter;->hideMask:Lantlr/collections/impl/BitSet;

    invoke-virtual {v0, p1}, Lantlr/collections/impl/BitSet;->add(I)V

    return-void
.end method

.method public hide(Lantlr/collections/impl/BitSet;)V
    .locals 0

    .line 2
    iput-object p1, p0, Lantlr/TokenStreamHiddenTokenFilter;->hideMask:Lantlr/collections/impl/BitSet;

    return-void
.end method

.method public nextToken()Lantlr/Token;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lantlr/TokenStreamException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lantlr/TokenStreamHiddenTokenFilter;->LA(I)Lantlr/CommonHiddenStreamToken;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    invoke-direct {p0}, Lantlr/TokenStreamHiddenTokenFilter;->consumeFirst()V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0, v0}, Lantlr/TokenStreamHiddenTokenFilter;->LA(I)Lantlr/CommonHiddenStreamToken;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Lantlr/TokenStreamHiddenTokenFilter;->lastHiddenToken:Lantlr/CommonHiddenStreamToken;

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Lantlr/CommonHiddenStreamToken;->setHiddenBefore(Lantlr/CommonHiddenStreamToken;)V

    .line 18
    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    iput-object v2, p0, Lantlr/TokenStreamHiddenTokenFilter;->lastHiddenToken:Lantlr/CommonHiddenStreamToken;

    .line 22
    .line 23
    invoke-virtual {p0}, Lantlr/TokenStreamHiddenTokenFilter;->consume()V

    .line 24
    .line 25
    .line 26
    move-object v2, v1

    .line 27
    :goto_0
    iget-object v3, p0, Lantlr/TokenStreamHiddenTokenFilter;->hideMask:Lantlr/collections/impl/BitSet;

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Lantlr/TokenStreamHiddenTokenFilter;->LA(I)Lantlr/CommonHiddenStreamToken;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v4}, Lantlr/Token;->getType()I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    invoke-virtual {v3, v4}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-nez v3, :cond_1

    .line 42
    .line 43
    iget-object v3, p0, Lantlr/TokenStreamBasicFilter;->discardMask:Lantlr/collections/impl/BitSet;

    .line 44
    .line 45
    invoke-virtual {p0, v0}, Lantlr/TokenStreamHiddenTokenFilter;->LA(I)Lantlr/CommonHiddenStreamToken;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-virtual {v4}, Lantlr/Token;->getType()I

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    invoke-virtual {v3, v4}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-nez v3, :cond_1

    .line 58
    .line 59
    return-object v1

    .line 60
    :cond_1
    iget-object v3, p0, Lantlr/TokenStreamHiddenTokenFilter;->hideMask:Lantlr/collections/impl/BitSet;

    .line 61
    .line 62
    invoke-virtual {p0, v0}, Lantlr/TokenStreamHiddenTokenFilter;->LA(I)Lantlr/CommonHiddenStreamToken;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-virtual {v4}, Lantlr/Token;->getType()I

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    invoke-virtual {v3, v4}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    if-eqz v3, :cond_3

    .line 75
    .line 76
    invoke-virtual {p0, v0}, Lantlr/TokenStreamHiddenTokenFilter;->LA(I)Lantlr/CommonHiddenStreamToken;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-virtual {v2, v3}, Lantlr/CommonHiddenStreamToken;->setHiddenAfter(Lantlr/CommonHiddenStreamToken;)V

    .line 81
    .line 82
    .line 83
    if-eq v2, v1, :cond_2

    .line 84
    .line 85
    invoke-virtual {p0, v0}, Lantlr/TokenStreamHiddenTokenFilter;->LA(I)Lantlr/CommonHiddenStreamToken;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    invoke-virtual {v3, v2}, Lantlr/CommonHiddenStreamToken;->setHiddenBefore(Lantlr/CommonHiddenStreamToken;)V

    .line 90
    .line 91
    .line 92
    :cond_2
    invoke-virtual {p0, v0}, Lantlr/TokenStreamHiddenTokenFilter;->LA(I)Lantlr/CommonHiddenStreamToken;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    iput-object v2, p0, Lantlr/TokenStreamHiddenTokenFilter;->lastHiddenToken:Lantlr/CommonHiddenStreamToken;

    .line 97
    .line 98
    :cond_3
    invoke-virtual {p0}, Lantlr/TokenStreamHiddenTokenFilter;->consume()V

    .line 99
    .line 100
    .line 101
    goto :goto_0
.end method
