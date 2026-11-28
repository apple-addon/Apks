.class public Lantlr/ASTFactory;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field static synthetic class$0:Ljava/lang/Class;

.field static synthetic class$1:Ljava/lang/Class;


# instance fields
.field protected theASTNodeType:Ljava/lang/String;

.field protected theASTNodeTypeClass:Ljava/lang/Class;

.field protected tokenTypeToASTClassMap:Ljava/util/Hashtable;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lantlr/ASTFactory;->theASTNodeType:Ljava/lang/String;

    .line 3
    iput-object v0, p0, Lantlr/ASTFactory;->theASTNodeTypeClass:Ljava/lang/Class;

    .line 4
    iput-object v0, p0, Lantlr/ASTFactory;->tokenTypeToASTClassMap:Ljava/util/Hashtable;

    return-void
.end method

.method public constructor <init>(Ljava/util/Hashtable;)V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lantlr/ASTFactory;->theASTNodeType:Ljava/lang/String;

    .line 7
    iput-object v0, p0, Lantlr/ASTFactory;->theASTNodeTypeClass:Ljava/lang/Class;

    .line 8
    iput-object v0, p0, Lantlr/ASTFactory;->tokenTypeToASTClassMap:Ljava/util/Hashtable;

    .line 9
    invoke-virtual {p0, p1}, Lantlr/ASTFactory;->setTokenTypeToASTClassMap(Ljava/util/Hashtable;)V

    return-void
.end method


# virtual methods
.method public addASTChild(Lantlr/ASTPair;Lantlr/collections/AST;)V
    .locals 2

    .line 1
    if-eqz p2, :cond_2

    .line 2
    .line 3
    iget-object v0, p1, Lantlr/ASTPair;->root:Lantlr/collections/AST;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iput-object p2, p1, Lantlr/ASTPair;->root:Lantlr/collections/AST;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v1, p1, Lantlr/ASTPair;->child:Lantlr/collections/AST;

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    invoke-interface {v0, p2}, Lantlr/collections/AST;->setFirstChild(Lantlr/collections/AST;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    invoke-interface {v1, p2}, Lantlr/collections/AST;->setNextSibling(Lantlr/collections/AST;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    iput-object p2, p1, Lantlr/ASTPair;->child:Lantlr/collections/AST;

    .line 22
    .line 23
    invoke-virtual {p1}, Lantlr/ASTPair;->advanceChildToEnd()V

    .line 24
    .line 25
    .line 26
    :cond_2
    return-void
.end method

.method public create()Lantlr/collections/AST;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, Lantlr/ASTFactory;->create(I)Lantlr/collections/AST;

    move-result-object v0

    return-object v0
.end method

.method public create(I)Lantlr/collections/AST;
    .locals 2

    .line 2
    invoke-virtual {p0, p1}, Lantlr/ASTFactory;->getASTNodeType(I)Ljava/lang/Class;

    move-result-object v0

    .line 3
    invoke-virtual {p0, v0}, Lantlr/ASTFactory;->create(Ljava/lang/Class;)Lantlr/collections/AST;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 4
    const-string v1, ""

    invoke-interface {v0, p1, v1}, Lantlr/collections/AST;->initialize(ILjava/lang/String;)V

    :cond_0
    return-object v0
.end method

.method public create(ILjava/lang/String;)Lantlr/collections/AST;
    .locals 1

    .line 5
    invoke-virtual {p0, p1}, Lantlr/ASTFactory;->create(I)Lantlr/collections/AST;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 6
    invoke-interface {v0, p1, p2}, Lantlr/collections/AST;->initialize(ILjava/lang/String;)V

    :cond_0
    return-object v0
.end method

.method public create(ILjava/lang/String;Ljava/lang/String;)Lantlr/collections/AST;
    .locals 0

    .line 7
    invoke-virtual {p0, p3}, Lantlr/ASTFactory;->create(Ljava/lang/String;)Lantlr/collections/AST;

    move-result-object p3

    if-eqz p3, :cond_0

    .line 8
    invoke-interface {p3, p1, p2}, Lantlr/collections/AST;->initialize(ILjava/lang/String;)V

    :cond_0
    return-object p3
.end method

.method public create(Lantlr/Token;)Lantlr/collections/AST;
    .locals 1

    .line 11
    invoke-virtual {p1}, Lantlr/Token;->getType()I

    move-result v0

    invoke-virtual {p0, v0}, Lantlr/ASTFactory;->create(I)Lantlr/collections/AST;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 12
    invoke-interface {v0, p1}, Lantlr/collections/AST;->initialize(Lantlr/Token;)V

    :cond_0
    return-object v0
.end method

.method public create(Lantlr/Token;Ljava/lang/String;)Lantlr/collections/AST;
    .locals 0

    .line 13
    invoke-virtual {p0, p1, p2}, Lantlr/ASTFactory;->createUsingCtor(Lantlr/Token;Ljava/lang/String;)Lantlr/collections/AST;

    move-result-object p1

    return-object p1
.end method

.method public create(Lantlr/collections/AST;)Lantlr/collections/AST;
    .locals 1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 9
    :cond_0
    invoke-interface {p1}, Lantlr/collections/AST;->getType()I

    move-result v0

    invoke-virtual {p0, v0}, Lantlr/ASTFactory;->create(I)Lantlr/collections/AST;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 10
    invoke-interface {v0, p1}, Lantlr/collections/AST;->initialize(Lantlr/collections/AST;)V

    :cond_1
    return-object v0
.end method

.method public create(Ljava/lang/Class;)Lantlr/collections/AST;
    .locals 2

    .line 17
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lantlr/collections/AST;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    .line 18
    :catch_0
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "Can\'t create AST Node "

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/ASTFactory;->error(Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public create(Ljava/lang/String;)Lantlr/collections/AST;
    .locals 3

    .line 14
    :try_start_0
    invoke-static {p1}, Lantlr/Utils;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    invoke-virtual {p0, p1}, Lantlr/ASTFactory;->create(Ljava/lang/Class;)Lantlr/collections/AST;

    move-result-object p1

    return-object p1

    .line 16
    :catch_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "Invalid class, "

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public createUsingCtor(Lantlr/Token;Ljava/lang/String;)Lantlr/collections/AST;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    :try_start_0
    invoke-static {p2}, Lantlr/Utils;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    new-array v3, v1, [Ljava/lang/Class;

    .line 8
    .line 9
    sget-object v4, Lantlr/ASTFactory;->class$1:Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    .line 10
    .line 11
    if-nez v4, :cond_0

    .line 12
    .line 13
    :try_start_1
    const-string v4, "antlr.Token"

    .line 14
    .line 15
    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-result-object v4
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 19
    :try_start_2
    sput-object v4, Lantlr/ASTFactory;->class$1:Ljava/lang/Class;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception p1

    .line 23
    new-instance v0, Ljava/lang/NoClassDefFoundError;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-direct {v0, p1}, Ljava/lang/NoClassDefFoundError;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw v0

    .line 33
    :cond_0
    :goto_0
    aput-object v4, v3, v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 34
    .line 35
    :try_start_3
    invoke-virtual {v2, v3}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    new-array v1, v1, [Ljava/lang/Object;

    .line 40
    .line 41
    aput-object p1, v1, v0

    .line 42
    .line 43
    invoke-virtual {v3, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lantlr/collections/AST;
    :try_end_3
    .catch Ljava/lang/NoSuchMethodException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :catch_1
    :try_start_4
    invoke-virtual {p0, v2}, Lantlr/ASTFactory;->create(Ljava/lang/Class;)Lantlr/collections/AST;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    invoke-interface {v0, p1}, Lantlr/collections/AST;->initialize(Lantlr/Token;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    .line 57
    .line 58
    .line 59
    :cond_1
    :goto_1
    return-object v0

    .line 60
    :catch_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 61
    .line 62
    new-instance v0, Ljava/lang/StringBuffer;

    .line 63
    .line 64
    const-string v1, "Invalid class or can\'t make instance, "

    .line 65
    .line 66
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw p1
.end method

.method public dup(Lantlr/collections/AST;)Lantlr/collections/AST;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Lantlr/ASTFactory;->create(Ljava/lang/Class;)Lantlr/collections/AST;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0, p1}, Lantlr/collections/AST;->initialize(Lantlr/collections/AST;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public dupList(Lantlr/collections/AST;)Lantlr/collections/AST;
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lantlr/ASTFactory;->dupTree(Lantlr/collections/AST;)Lantlr/collections/AST;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    move-object v1, v0

    .line 6
    :goto_0
    if-nez p1, :cond_0

    .line 7
    .line 8
    return-object v0

    .line 9
    :cond_0
    invoke-interface {p1}, Lantlr/collections/AST;->getNextSibling()Lantlr/collections/AST;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Lantlr/ASTFactory;->dupTree(Lantlr/collections/AST;)Lantlr/collections/AST;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-interface {v1, v2}, Lantlr/collections/AST;->setNextSibling(Lantlr/collections/AST;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {v1}, Lantlr/collections/AST;->getNextSibling()Lantlr/collections/AST;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    goto :goto_0
.end method

.method public dupTree(Lantlr/collections/AST;)Lantlr/collections/AST;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lantlr/ASTFactory;->dup(Lantlr/collections/AST;)Lantlr/collections/AST;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {p1}, Lantlr/collections/AST;->getFirstChild()Lantlr/collections/AST;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lantlr/ASTFactory;->dupList(Lantlr/collections/AST;)Lantlr/collections/AST;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {v0, p1}, Lantlr/collections/AST;->setFirstChild(Lantlr/collections/AST;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-object v0
.end method

.method public error(Ljava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getASTNodeType(I)Ljava/lang/Class;
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/ASTFactory;->tokenTypeToASTClassMap:Ljava/util/Hashtable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-direct {v1, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Ljava/lang/Class;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    iget-object p1, p0, Lantlr/ASTFactory;->theASTNodeTypeClass:Ljava/lang/Class;

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_1
    sget-object p1, Lantlr/ASTFactory;->class$0:Ljava/lang/Class;

    .line 25
    .line 26
    if-nez p1, :cond_2

    .line 27
    .line 28
    :try_start_0
    const-string p1, "antlr.CommonAST"

    .line 29
    .line 30
    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    sput-object p1, Lantlr/ASTFactory;->class$0:Ljava/lang/Class;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catch_0
    move-exception p1

    .line 38
    new-instance v0, Ljava/lang/NoClassDefFoundError;

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-direct {v0, p1}, Ljava/lang/NoClassDefFoundError;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw v0

    .line 48
    :cond_2
    :goto_0
    return-object p1
.end method

.method public getTokenTypeToASTClassMap()Ljava/util/Hashtable;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/ASTFactory;->tokenTypeToASTClassMap:Ljava/util/Hashtable;

    .line 2
    .line 3
    return-object v0
.end method

.method public make(Lantlr/collections/impl/ASTArray;)Lantlr/collections/AST;
    .locals 0

    .line 12
    iget-object p1, p1, Lantlr/collections/impl/ASTArray;->array:[Lantlr/collections/AST;

    invoke-virtual {p0, p1}, Lantlr/ASTFactory;->make([Lantlr/collections/AST;)Lantlr/collections/AST;

    move-result-object p1

    return-object p1
.end method

.method public make([Lantlr/collections/AST;)Lantlr/collections/AST;
    .locals 4

    const/4 v0, 0x0

    if-eqz p1, :cond_7

    .line 1
    array-length v1, p1

    if-nez v1, :cond_0

    goto :goto_3

    :cond_0
    const/4 v1, 0x0

    .line 2
    aget-object v1, p1, v1

    if-eqz v1, :cond_1

    .line 3
    invoke-interface {v1, v0}, Lantlr/collections/AST;->setFirstChild(Lantlr/collections/AST;)V

    :cond_1
    const/4 v2, 0x1

    .line 4
    :goto_0
    array-length v3, p1

    if-lt v2, v3, :cond_2

    return-object v1

    .line 5
    :cond_2
    aget-object v3, p1, v2

    if-nez v3, :cond_3

    goto :goto_2

    :cond_3
    if-nez v1, :cond_4

    move-object v1, v3

    goto :goto_1

    :cond_4
    if-nez v0, :cond_5

    .line 6
    invoke-interface {v1, v3}, Lantlr/collections/AST;->setFirstChild(Lantlr/collections/AST;)V

    .line 7
    invoke-interface {v1}, Lantlr/collections/AST;->getFirstChild()Lantlr/collections/AST;

    move-result-object v3

    goto :goto_1

    .line 8
    :cond_5
    invoke-interface {v0, v3}, Lantlr/collections/AST;->setNextSibling(Lantlr/collections/AST;)V

    .line 9
    invoke-interface {v0}, Lantlr/collections/AST;->getNextSibling()Lantlr/collections/AST;

    move-result-object v3

    .line 10
    :goto_1
    invoke-interface {v3}, Lantlr/collections/AST;->getNextSibling()Lantlr/collections/AST;

    move-result-object v0

    if-nez v0, :cond_6

    move-object v0, v3

    :goto_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 11
    :cond_6
    invoke-interface {v3}, Lantlr/collections/AST;->getNextSibling()Lantlr/collections/AST;

    move-result-object v3

    goto :goto_1

    :cond_7
    :goto_3
    return-object v0
.end method

.method public makeASTRoot(Lantlr/ASTPair;Lantlr/collections/AST;)V
    .locals 1

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object v0, p1, Lantlr/ASTPair;->root:Lantlr/collections/AST;

    .line 4
    .line 5
    invoke-interface {p2, v0}, Lantlr/collections/AST;->addChild(Lantlr/collections/AST;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p1, Lantlr/ASTPair;->root:Lantlr/collections/AST;

    .line 9
    .line 10
    iput-object v0, p1, Lantlr/ASTPair;->child:Lantlr/collections/AST;

    .line 11
    .line 12
    invoke-virtual {p1}, Lantlr/ASTPair;->advanceChildToEnd()V

    .line 13
    .line 14
    .line 15
    iput-object p2, p1, Lantlr/ASTPair;->root:Lantlr/collections/AST;

    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public setASTNodeClass(Ljava/lang/Class;)V
    .locals 0

    if-eqz p1, :cond_0

    .line 1
    iput-object p1, p0, Lantlr/ASTFactory;->theASTNodeTypeClass:Ljava/lang/Class;

    .line 2
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lantlr/ASTFactory;->theASTNodeType:Ljava/lang/String;

    :cond_0
    return-void
.end method

.method public setASTNodeClass(Ljava/lang/String;)V
    .locals 2

    .line 3
    iput-object p1, p0, Lantlr/ASTFactory;->theASTNodeType:Ljava/lang/String;

    .line 4
    :try_start_0
    invoke-static {p1}, Lantlr/Utils;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    iput-object v0, p0, Lantlr/ASTFactory;->theASTNodeTypeClass:Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 5
    :catch_0
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "Can\'t find/access AST Node type"

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/ASTFactory;->error(Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public setASTNodeType(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lantlr/ASTFactory;->setASTNodeClass(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setTokenTypeASTNodeType(ILjava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/ASTFactory;->tokenTypeToASTClassMap:Ljava/util/Hashtable;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/Hashtable;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/Hashtable;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lantlr/ASTFactory;->tokenTypeToASTClassMap:Ljava/util/Hashtable;

    .line 11
    .line 12
    :cond_0
    if-nez p2, :cond_1

    .line 13
    .line 14
    iget-object p2, p0, Lantlr/ASTFactory;->tokenTypeToASTClassMap:Ljava/util/Hashtable;

    .line 15
    .line 16
    new-instance v0, Ljava/lang/Integer;

    .line 17
    .line 18
    invoke-direct {v0, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, v0}, Ljava/util/Hashtable;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    :try_start_0
    invoke-static {p2}, Lantlr/Utils;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lantlr/ASTFactory;->tokenTypeToASTClassMap:Ljava/util/Hashtable;

    .line 30
    .line 31
    new-instance v2, Ljava/lang/Integer;

    .line 32
    .line 33
    invoke-direct {v2, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v2, v0}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :catch_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 41
    .line 42
    new-instance v0, Ljava/lang/StringBuffer;

    .line 43
    .line 44
    const-string v1, "Invalid class, "

    .line 45
    .line 46
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p1
.end method

.method public setTokenTypeToASTClassMap(Ljava/util/Hashtable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/ASTFactory;->tokenTypeToASTClassMap:Ljava/util/Hashtable;

    .line 2
    .line 3
    return-void
.end method
