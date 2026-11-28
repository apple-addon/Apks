.class public Lantlr/preprocessor/Hierarchy;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected LexerRoot:Lantlr/preprocessor/Grammar;

.field protected ParserRoot:Lantlr/preprocessor/Grammar;

.field protected TreeParserRoot:Lantlr/preprocessor/Grammar;

.field protected antlrTool:Lantlr/Tool;

.field protected files:Ljava/util/Hashtable;

.field protected symbols:Ljava/util/Hashtable;


# direct methods
.method public constructor <init>(Lantlr/Tool;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lantlr/preprocessor/Hierarchy;->LexerRoot:Lantlr/preprocessor/Grammar;

    .line 6
    .line 7
    iput-object v0, p0, Lantlr/preprocessor/Hierarchy;->ParserRoot:Lantlr/preprocessor/Grammar;

    .line 8
    .line 9
    iput-object v0, p0, Lantlr/preprocessor/Hierarchy;->TreeParserRoot:Lantlr/preprocessor/Grammar;

    .line 10
    .line 11
    iput-object p1, p0, Lantlr/preprocessor/Hierarchy;->antlrTool:Lantlr/Tool;

    .line 12
    .line 13
    new-instance v1, Lantlr/preprocessor/Grammar;

    .line 14
    .line 15
    const-string v2, "Lexer"

    .line 16
    .line 17
    invoke-direct {v1, p1, v2, v0, v0}, Lantlr/preprocessor/Grammar;-><init>(Lantlr/Tool;Ljava/lang/String;Ljava/lang/String;Lantlr/collections/impl/IndexedVector;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lantlr/preprocessor/Hierarchy;->LexerRoot:Lantlr/preprocessor/Grammar;

    .line 21
    .line 22
    new-instance v1, Lantlr/preprocessor/Grammar;

    .line 23
    .line 24
    const-string v2, "Parser"

    .line 25
    .line 26
    invoke-direct {v1, p1, v2, v0, v0}, Lantlr/preprocessor/Grammar;-><init>(Lantlr/Tool;Ljava/lang/String;Ljava/lang/String;Lantlr/collections/impl/IndexedVector;)V

    .line 27
    .line 28
    .line 29
    iput-object v1, p0, Lantlr/preprocessor/Hierarchy;->ParserRoot:Lantlr/preprocessor/Grammar;

    .line 30
    .line 31
    new-instance v1, Lantlr/preprocessor/Grammar;

    .line 32
    .line 33
    const-string v2, "TreeParser"

    .line 34
    .line 35
    invoke-direct {v1, p1, v2, v0, v0}, Lantlr/preprocessor/Grammar;-><init>(Lantlr/Tool;Ljava/lang/String;Ljava/lang/String;Lantlr/collections/impl/IndexedVector;)V

    .line 36
    .line 37
    .line 38
    iput-object v1, p0, Lantlr/preprocessor/Hierarchy;->TreeParserRoot:Lantlr/preprocessor/Grammar;

    .line 39
    .line 40
    new-instance p1, Ljava/util/Hashtable;

    .line 41
    .line 42
    const/16 v0, 0xa

    .line 43
    .line 44
    invoke-direct {p1, v0}, Ljava/util/Hashtable;-><init>(I)V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, Lantlr/preprocessor/Hierarchy;->symbols:Ljava/util/Hashtable;

    .line 48
    .line 49
    new-instance p1, Ljava/util/Hashtable;

    .line 50
    .line 51
    invoke-direct {p1, v0}, Ljava/util/Hashtable;-><init>(I)V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, Lantlr/preprocessor/Hierarchy;->files:Ljava/util/Hashtable;

    .line 55
    .line 56
    iget-object p1, p0, Lantlr/preprocessor/Hierarchy;->LexerRoot:Lantlr/preprocessor/Grammar;

    .line 57
    .line 58
    const/4 v0, 0x1

    .line 59
    invoke-virtual {p1, v0}, Lantlr/preprocessor/Grammar;->setPredefined(Z)V

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, Lantlr/preprocessor/Hierarchy;->ParserRoot:Lantlr/preprocessor/Grammar;

    .line 63
    .line 64
    invoke-virtual {p1, v0}, Lantlr/preprocessor/Grammar;->setPredefined(Z)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Lantlr/preprocessor/Hierarchy;->TreeParserRoot:Lantlr/preprocessor/Grammar;

    .line 68
    .line 69
    invoke-virtual {p1, v0}, Lantlr/preprocessor/Grammar;->setPredefined(Z)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lantlr/preprocessor/Hierarchy;->symbols:Ljava/util/Hashtable;

    .line 73
    .line 74
    iget-object v0, p0, Lantlr/preprocessor/Hierarchy;->LexerRoot:Lantlr/preprocessor/Grammar;

    .line 75
    .line 76
    invoke-virtual {v0}, Lantlr/preprocessor/Grammar;->getName()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    iget-object v1, p0, Lantlr/preprocessor/Hierarchy;->LexerRoot:Lantlr/preprocessor/Grammar;

    .line 81
    .line 82
    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, Lantlr/preprocessor/Hierarchy;->symbols:Ljava/util/Hashtable;

    .line 86
    .line 87
    iget-object v0, p0, Lantlr/preprocessor/Hierarchy;->ParserRoot:Lantlr/preprocessor/Grammar;

    .line 88
    .line 89
    invoke-virtual {v0}, Lantlr/preprocessor/Grammar;->getName()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iget-object v1, p0, Lantlr/preprocessor/Hierarchy;->ParserRoot:Lantlr/preprocessor/Grammar;

    .line 94
    .line 95
    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    iget-object p1, p0, Lantlr/preprocessor/Hierarchy;->symbols:Ljava/util/Hashtable;

    .line 99
    .line 100
    iget-object v0, p0, Lantlr/preprocessor/Hierarchy;->TreeParserRoot:Lantlr/preprocessor/Grammar;

    .line 101
    .line 102
    invoke-virtual {v0}, Lantlr/preprocessor/Grammar;->getName()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    iget-object v1, p0, Lantlr/preprocessor/Hierarchy;->TreeParserRoot:Lantlr/preprocessor/Grammar;

    .line 107
    .line 108
    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    return-void
.end method

.method public static optionsToString(Lantlr/collections/impl/IndexedVector;)Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    const-string v1, "options {"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "line.separator"

    .line 9
    .line 10
    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0}, Lantlr/collections/impl/IndexedVector;->elements()Ljava/util/Enumeration;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    :goto_0
    invoke-interface {p0}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-nez v2, :cond_0

    .line 30
    .line 31
    new-instance p0, Ljava/lang/StringBuffer;

    .line 32
    .line 33
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-direct {p0, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const-string v0, "}"

    .line 41
    .line 42
    invoke-virtual {p0, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 43
    .line 44
    .line 45
    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p0, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 50
    .line 51
    .line 52
    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {p0, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0

    .line 64
    :cond_0
    new-instance v2, Ljava/lang/StringBuffer;

    .line 65
    .line 66
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-direct {v2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {p0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Lantlr/preprocessor/Option;

    .line 78
    .line 79
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 80
    .line 81
    .line 82
    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    goto :goto_0
.end method


# virtual methods
.method public addGrammar(Lantlr/preprocessor/Grammar;)V
    .locals 2

    .line 1
    invoke-virtual {p1, p0}, Lantlr/preprocessor/Grammar;->setHierarchy(Lantlr/preprocessor/Hierarchy;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lantlr/preprocessor/Hierarchy;->symbols:Ljava/util/Hashtable;

    .line 5
    .line 6
    invoke-virtual {p1}, Lantlr/preprocessor/Grammar;->getName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1, p1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Lantlr/preprocessor/Grammar;->getFileName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0, v0}, Lantlr/preprocessor/Hierarchy;->getFile(Ljava/lang/String;)Lantlr/preprocessor/GrammarFile;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, p1}, Lantlr/preprocessor/GrammarFile;->addGrammar(Lantlr/preprocessor/Grammar;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public addGrammarFile(Lantlr/preprocessor/GrammarFile;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/Hierarchy;->files:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {p1}, Lantlr/preprocessor/GrammarFile;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1, p1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public expandGrammarsInFile(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lantlr/preprocessor/Hierarchy;->getFile(Ljava/lang/String;)Lantlr/preprocessor/GrammarFile;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lantlr/preprocessor/GrammarFile;->getGrammars()Lantlr/collections/impl/IndexedVector;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Lantlr/collections/impl/IndexedVector;->elements()Ljava/util/Enumeration;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :goto_0
    invoke-interface {p1}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-interface {p1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lantlr/preprocessor/Grammar;

    .line 25
    .line 26
    invoke-virtual {v0}, Lantlr/preprocessor/Grammar;->expandInPlace()V

    .line 27
    .line 28
    .line 29
    goto :goto_0
.end method

.method public findRoot(Lantlr/preprocessor/Grammar;)Lantlr/preprocessor/Grammar;
    .locals 1

    .line 1
    invoke-virtual {p1}, Lantlr/preprocessor/Grammar;->getSuperGrammarName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    invoke-virtual {p1}, Lantlr/preprocessor/Grammar;->getSuperGrammar()Lantlr/preprocessor/Grammar;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_1
    invoke-virtual {p0, v0}, Lantlr/preprocessor/Hierarchy;->findRoot(Lantlr/preprocessor/Grammar;)Lantlr/preprocessor/Grammar;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public getFile(Ljava/lang/String;)Lantlr/preprocessor/GrammarFile;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/Hierarchy;->files:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lantlr/preprocessor/GrammarFile;

    .line 8
    .line 9
    return-object p1
.end method

.method public getGrammar(Ljava/lang/String;)Lantlr/preprocessor/Grammar;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/Hierarchy;->symbols:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lantlr/preprocessor/Grammar;

    .line 8
    .line 9
    return-object p1
.end method

.method public getTool()Lantlr/Tool;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/Hierarchy;->antlrTool:Lantlr/Tool;

    .line 2
    .line 3
    return-object v0
.end method

.method public readGrammarFile(Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/FileNotFoundException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/BufferedReader;

    .line 2
    .line 3
    new-instance v1, Ljava/io/FileReader;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Ljava/io/FileReader;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lantlr/preprocessor/GrammarFile;

    .line 12
    .line 13
    iget-object v2, p0, Lantlr/preprocessor/Hierarchy;->antlrTool:Lantlr/Tool;

    .line 14
    .line 15
    invoke-direct {v1, v2, p1}, Lantlr/preprocessor/GrammarFile;-><init>(Lantlr/Tool;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lantlr/preprocessor/Hierarchy;->addGrammarFile(Lantlr/preprocessor/GrammarFile;)V

    .line 19
    .line 20
    .line 21
    new-instance v1, Lantlr/preprocessor/PreprocessorLexer;

    .line 22
    .line 23
    invoke-direct {v1, v0}, Lantlr/preprocessor/PreprocessorLexer;-><init>(Ljava/io/Reader;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, p1}, Lantlr/CharScanner;->setFilename(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    new-instance v0, Lantlr/preprocessor/Preprocessor;

    .line 30
    .line 31
    invoke-direct {v0, v1}, Lantlr/preprocessor/Preprocessor;-><init>(Lantlr/TokenStream;)V

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, Lantlr/preprocessor/Hierarchy;->antlrTool:Lantlr/Tool;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lantlr/preprocessor/Preprocessor;->setTool(Lantlr/Tool;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, p1}, Lantlr/Parser;->setFilename(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :try_start_0
    invoke-virtual {v0, p0, p1}, Lantlr/preprocessor/Preprocessor;->grammarFile(Lantlr/preprocessor/Hierarchy;Ljava/lang/String;)V
    :try_end_0
    .catch Lantlr/TokenStreamException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lantlr/ANTLRException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catch_0
    move-exception p1

    .line 47
    iget-object v0, p0, Lantlr/preprocessor/Hierarchy;->antlrTool:Lantlr/Tool;

    .line 48
    .line 49
    new-instance v1, Ljava/lang/StringBuffer;

    .line 50
    .line 51
    const-string v2, "error reading grammar(s):\n"

    .line 52
    .line 53
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {v0, p1}, Lantlr/Tool;->toolError(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :catch_1
    move-exception p1

    .line 68
    iget-object v0, p0, Lantlr/preprocessor/Hierarchy;->antlrTool:Lantlr/Tool;

    .line 69
    .line 70
    new-instance v1, Ljava/lang/StringBuffer;

    .line 71
    .line 72
    const-string v2, "Token stream error reading grammar(s):\n"

    .line 73
    .line 74
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {v0, p1}, Lantlr/Tool;->toolError(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    :goto_0
    return-void
.end method

.method public setTool(Lantlr/Tool;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/preprocessor/Hierarchy;->antlrTool:Lantlr/Tool;

    .line 2
    .line 3
    return-void
.end method

.method public verifyThatHierarchyIsComplete()Z
    .locals 7

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/Hierarchy;->symbols:Ljava/util/Hashtable;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/Hashtable;->elements()Ljava/util/Enumeration;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x1

    .line 9
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    const/4 v4, 0x0

    .line 14
    if-nez v3, :cond_4

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    return v4

    .line 19
    :cond_1
    iget-object v0, p0, Lantlr/preprocessor/Hierarchy;->symbols:Ljava/util/Hashtable;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/util/Hashtable;->elements()Ljava/util/Enumeration;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    :goto_1
    invoke-interface {v3}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_2

    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    invoke-interface {v3}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lantlr/preprocessor/Grammar;

    .line 37
    .line 38
    invoke-virtual {v0}, Lantlr/preprocessor/Grammar;->getSuperGrammarName()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    if-nez v2, :cond_3

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    invoke-virtual {p0, v0}, Lantlr/preprocessor/Hierarchy;->findRoot(Lantlr/preprocessor/Grammar;)Lantlr/preprocessor/Grammar;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v2}, Lantlr/preprocessor/Grammar;->getName()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v0, v2}, Lantlr/preprocessor/Grammar;->setType(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_4
    invoke-interface {v0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    check-cast v3, Lantlr/preprocessor/Grammar;

    .line 62
    .line 63
    invoke-virtual {v3}, Lantlr/preprocessor/Grammar;->getSuperGrammarName()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    if-nez v5, :cond_5

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_5
    invoke-virtual {v3}, Lantlr/preprocessor/Grammar;->getSuperGrammar()Lantlr/preprocessor/Grammar;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    if-nez v5, :cond_0

    .line 75
    .line 76
    iget-object v2, p0, Lantlr/preprocessor/Hierarchy;->antlrTool:Lantlr/Tool;

    .line 77
    .line 78
    new-instance v5, Ljava/lang/StringBuffer;

    .line 79
    .line 80
    const-string v6, "grammar "

    .line 81
    .line 82
    invoke-direct {v5, v6}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3}, Lantlr/preprocessor/Grammar;->getSuperGrammarName()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 90
    .line 91
    .line 92
    const-string v6, " not defined"

    .line 93
    .line 94
    invoke-virtual {v5, v6}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v5}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    invoke-virtual {v2, v5}, Lantlr/Tool;->toolError(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    iget-object v2, p0, Lantlr/preprocessor/Hierarchy;->symbols:Ljava/util/Hashtable;

    .line 105
    .line 106
    invoke-virtual {v3}, Lantlr/preprocessor/Grammar;->getName()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    invoke-virtual {v2, v3}, Ljava/util/Hashtable;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    const/4 v2, 0x0

    .line 114
    goto :goto_0
.end method
