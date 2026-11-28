.class Lantlr/SimpleTokenManager;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lantlr/TokenManager;
.implements Ljava/lang/Cloneable;


# instance fields
.field protected antlrTool:Lantlr/Tool;

.field protected maxToken:I

.field protected name:Ljava/lang/String;

.field protected readOnly:Z

.field private table:Ljava/util/Hashtable;

.field protected vocabulary:Lantlr/collections/impl/Vector;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lantlr/Tool;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x4

    .line 5
    iput v0, p0, Lantlr/SimpleTokenManager;->maxToken:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lantlr/SimpleTokenManager;->readOnly:Z

    .line 9
    .line 10
    iput-object p2, p0, Lantlr/SimpleTokenManager;->antlrTool:Lantlr/Tool;

    .line 11
    .line 12
    iput-object p1, p0, Lantlr/SimpleTokenManager;->name:Ljava/lang/String;

    .line 13
    .line 14
    new-instance p1, Lantlr/collections/impl/Vector;

    .line 15
    .line 16
    const/4 p2, 0x1

    .line 17
    invoke-direct {p1, p2}, Lantlr/collections/impl/Vector;-><init>(I)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lantlr/SimpleTokenManager;->vocabulary:Lantlr/collections/impl/Vector;

    .line 21
    .line 22
    new-instance p1, Ljava/util/Hashtable;

    .line 23
    .line 24
    invoke-direct {p1}, Ljava/util/Hashtable;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lantlr/SimpleTokenManager;->table:Ljava/util/Hashtable;

    .line 28
    .line 29
    new-instance p1, Lantlr/TokenSymbol;

    .line 30
    .line 31
    const-string v0, "EOF"

    .line 32
    .line 33
    invoke-direct {p1, v0}, Lantlr/TokenSymbol;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, p2}, Lantlr/TokenSymbol;->setTokenType(I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p1}, Lantlr/SimpleTokenManager;->define(Lantlr/TokenSymbol;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lantlr/SimpleTokenManager;->vocabulary:Lantlr/collections/impl/Vector;

    .line 43
    .line 44
    const/4 p2, 0x3

    .line 45
    invoke-virtual {p1, p2}, Lantlr/collections/impl/Vector;->ensureCapacity(I)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lantlr/SimpleTokenManager;->vocabulary:Lantlr/collections/impl/Vector;

    .line 49
    .line 50
    const-string v0, "NULL_TREE_LOOKAHEAD"

    .line 51
    .line 52
    invoke-virtual {p1, v0, p2}, Lantlr/collections/impl/Vector;->setElementAt(Ljava/lang/Object;I)V

    .line 53
    .line 54
    .line 55
    return-void
.end method


# virtual methods
.method public clone()Ljava/lang/Object;
    .locals 2

    .line 1
    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lantlr/SimpleTokenManager;

    .line 6
    .line 7
    iget-object v1, p0, Lantlr/SimpleTokenManager;->vocabulary:Lantlr/collections/impl/Vector;

    .line 8
    .line 9
    invoke-virtual {v1}, Lantlr/collections/impl/Vector;->clone()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lantlr/collections/impl/Vector;

    .line 14
    .line 15
    iput-object v1, v0, Lantlr/SimpleTokenManager;->vocabulary:Lantlr/collections/impl/Vector;

    .line 16
    .line 17
    iget-object v1, p0, Lantlr/SimpleTokenManager;->table:Ljava/util/Hashtable;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/util/Hashtable;->clone()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Ljava/util/Hashtable;

    .line 24
    .line 25
    iput-object v1, v0, Lantlr/SimpleTokenManager;->table:Ljava/util/Hashtable;

    .line 26
    .line 27
    iget v1, p0, Lantlr/SimpleTokenManager;->maxToken:I

    .line 28
    .line 29
    iput v1, v0, Lantlr/SimpleTokenManager;->maxToken:I

    .line 30
    .line 31
    iget-object v1, p0, Lantlr/SimpleTokenManager;->antlrTool:Lantlr/Tool;

    .line 32
    .line 33
    iput-object v1, v0, Lantlr/SimpleTokenManager;->antlrTool:Lantlr/Tool;

    .line 34
    .line 35
    iget-object v1, p0, Lantlr/SimpleTokenManager;->name:Ljava/lang/String;

    .line 36
    .line 37
    iput-object v1, v0, Lantlr/SimpleTokenManager;->name:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    return-object v0

    .line 40
    :catch_0
    iget-object v0, p0, Lantlr/SimpleTokenManager;->antlrTool:Lantlr/Tool;

    .line 41
    .line 42
    const-string v1, "cannot clone token manager"

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    return-object v0
.end method

.method public define(Lantlr/TokenSymbol;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lantlr/SimpleTokenManager;->vocabulary:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    invoke-virtual {p1}, Lantlr/TokenSymbol;->getTokenType()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0, v1}, Lantlr/collections/impl/Vector;->ensureCapacity(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lantlr/SimpleTokenManager;->vocabulary:Lantlr/collections/impl/Vector;

    .line 11
    .line 12
    invoke-virtual {p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p1}, Lantlr/TokenSymbol;->getTokenType()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    invoke-virtual {v0, v1, v2}, Lantlr/collections/impl/Vector;->setElementAt(Ljava/lang/Object;I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Lantlr/GrammarSymbol;->getId()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p0, v0, p1}, Lantlr/SimpleTokenManager;->mapToTokenSymbol(Ljava/lang/String;Lantlr/TokenSymbol;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/SimpleTokenManager;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTokenStringAt(I)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/SimpleTokenManager;->vocabulary:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/String;

    .line 8
    .line 9
    return-object p1
.end method

.method public getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/SimpleTokenManager;->table:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lantlr/TokenSymbol;

    .line 8
    .line 9
    return-object p1
.end method

.method public getTokenSymbolAt(I)Lantlr/TokenSymbol;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lantlr/SimpleTokenManager;->getTokenStringAt(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lantlr/SimpleTokenManager;->getTokenSymbol(Ljava/lang/String;)Lantlr/TokenSymbol;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public getTokenSymbolElements()Ljava/util/Enumeration;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/SimpleTokenManager;->table:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/Hashtable;->elements()Ljava/util/Enumeration;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getTokenSymbolKeys()Ljava/util/Enumeration;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/SimpleTokenManager;->table:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/Hashtable;->keys()Ljava/util/Enumeration;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getVocabulary()Lantlr/collections/impl/Vector;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/SimpleTokenManager;->vocabulary:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    return-object v0
.end method

.method public isReadOnly()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public mapToTokenSymbol(Ljava/lang/String;Lantlr/TokenSymbol;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/SimpleTokenManager;->table:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public maxTokenType()I
    .locals 1

    .line 1
    iget v0, p0, Lantlr/SimpleTokenManager;->maxToken:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    return v0
.end method

.method public nextTokenType()I
    .locals 2

    .line 1
    iget v0, p0, Lantlr/SimpleTokenManager;->maxToken:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    iput v1, p0, Lantlr/SimpleTokenManager;->maxToken:I

    .line 6
    .line 7
    return v0
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/SimpleTokenManager;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setReadOnly(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lantlr/SimpleTokenManager;->readOnly:Z

    .line 2
    .line 3
    return-void
.end method

.method public tokenDefined(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/SimpleTokenManager;->table:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
