.class public abstract Lcom/sun/jersey/api/client/filter/Filterable;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private head:Lcom/sun/jersey/api/client/ClientHandler;

.field private final root:Lcom/sun/jersey/api/client/ClientHandler;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/ClientHandler;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/sun/jersey/api/client/filter/Filterable;->head:Lcom/sun/jersey/api/client/ClientHandler;

    iput-object p1, p0, Lcom/sun/jersey/api/client/filter/Filterable;->root:Lcom/sun/jersey/api/client/ClientHandler;

    return-void
.end method

.method public constructor <init>(Lcom/sun/jersey/api/client/filter/Filterable;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iget-object v0, p1, Lcom/sun/jersey/api/client/filter/Filterable;->root:Lcom/sun/jersey/api/client/ClientHandler;

    iput-object v0, p0, Lcom/sun/jersey/api/client/filter/Filterable;->root:Lcom/sun/jersey/api/client/ClientHandler;

    .line 5
    iget-object p1, p1, Lcom/sun/jersey/api/client/filter/Filterable;->head:Lcom/sun/jersey/api/client/ClientHandler;

    iput-object p1, p0, Lcom/sun/jersey/api/client/filter/Filterable;->head:Lcom/sun/jersey/api/client/ClientHandler;

    return-void
.end method


# virtual methods
.method public addFilter(Lcom/sun/jersey/api/client/filter/ClientFilter;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/Filterable;->head:Lcom/sun/jersey/api/client/ClientHandler;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/sun/jersey/api/client/filter/ClientFilter;->setNext(Lcom/sun/jersey/api/client/ClientHandler;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/sun/jersey/api/client/filter/Filterable;->head:Lcom/sun/jersey/api/client/ClientHandler;

    .line 7
    .line 8
    return-void
.end method

.method public getHeadHandler()Lcom/sun/jersey/api/client/ClientHandler;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/Filterable;->head:Lcom/sun/jersey/api/client/ClientHandler;

    .line 2
    .line 3
    return-object v0
.end method

.method public isFilterPreset(Lcom/sun/jersey/api/client/filter/ClientFilter;)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/Filterable;->head:Lcom/sun/jersey/api/client/ClientHandler;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/sun/jersey/api/client/filter/Filterable;->root:Lcom/sun/jersey/api/client/ClientHandler;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    return v2

    .line 9
    :cond_0
    const/4 v1, 0x1

    .line 10
    if-ne v0, p1, :cond_1

    .line 11
    .line 12
    return v1

    .line 13
    :cond_1
    check-cast v0, Lcom/sun/jersey/api/client/filter/ClientFilter;

    .line 14
    .line 15
    :goto_0
    invoke-virtual {v0}, Lcom/sun/jersey/api/client/filter/ClientFilter;->getNext()Lcom/sun/jersey/api/client/ClientHandler;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    if-eq v3, p1, :cond_3

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/sun/jersey/api/client/filter/ClientFilter;->getNext()Lcom/sun/jersey/api/client/ClientHandler;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    iget-object v4, p0, Lcom/sun/jersey/api/client/filter/Filterable;->root:Lcom/sun/jersey/api/client/ClientHandler;

    .line 26
    .line 27
    if-ne v3, v4, :cond_2

    .line 28
    .line 29
    return v2

    .line 30
    :cond_2
    invoke-virtual {v0}, Lcom/sun/jersey/api/client/filter/ClientFilter;->getNext()Lcom/sun/jersey/api/client/ClientHandler;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lcom/sun/jersey/api/client/filter/ClientFilter;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_3
    return v1
.end method

.method public removeAllFilters()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/Filterable;->root:Lcom/sun/jersey/api/client/ClientHandler;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/sun/jersey/api/client/filter/Filterable;->head:Lcom/sun/jersey/api/client/ClientHandler;

    .line 4
    .line 5
    return-void
.end method

.method public removeFilter(Lcom/sun/jersey/api/client/filter/ClientFilter;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/filter/Filterable;->head:Lcom/sun/jersey/api/client/ClientHandler;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/sun/jersey/api/client/filter/Filterable;->root:Lcom/sun/jersey/api/client/ClientHandler;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    if-ne v0, p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/filter/ClientFilter;->getNext()Lcom/sun/jersey/api/client/ClientHandler;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Lcom/sun/jersey/api/client/filter/Filterable;->head:Lcom/sun/jersey/api/client/ClientHandler;

    .line 15
    .line 16
    return-void

    .line 17
    :cond_1
    check-cast v0, Lcom/sun/jersey/api/client/filter/ClientFilter;

    .line 18
    .line 19
    :goto_0
    invoke-virtual {v0}, Lcom/sun/jersey/api/client/filter/ClientFilter;->getNext()Lcom/sun/jersey/api/client/ClientHandler;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eq v1, p1, :cond_3

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/sun/jersey/api/client/filter/ClientFilter;->getNext()Lcom/sun/jersey/api/client/ClientHandler;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v2, p0, Lcom/sun/jersey/api/client/filter/Filterable;->root:Lcom/sun/jersey/api/client/ClientHandler;

    .line 30
    .line 31
    if-ne v1, v2, :cond_2

    .line 32
    .line 33
    return-void

    .line 34
    :cond_2
    invoke-virtual {v0}, Lcom/sun/jersey/api/client/filter/ClientFilter;->getNext()Lcom/sun/jersey/api/client/ClientHandler;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lcom/sun/jersey/api/client/filter/ClientFilter;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_3
    invoke-virtual {p1}, Lcom/sun/jersey/api/client/filter/ClientFilter;->getNext()Lcom/sun/jersey/api/client/ClientHandler;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {v0, p1}, Lcom/sun/jersey/api/client/filter/ClientFilter;->setNext(Lcom/sun/jersey/api/client/ClientHandler;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method
