.class public Lantlr/preprocessor/GrammarFile;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected expanded:Z

.field protected fileName:Ljava/lang/String;

.field protected grammars:Lantlr/collections/impl/IndexedVector;

.field protected headerAction:Ljava/lang/String;

.field protected options:Lantlr/collections/impl/IndexedVector;

.field protected tool:Lantlr/Tool;


# direct methods
.method public constructor <init>(Lantlr/Tool;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lantlr/preprocessor/GrammarFile;->headerAction:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lantlr/preprocessor/GrammarFile;->expanded:Z

    .line 10
    .line 11
    iput-object p2, p0, Lantlr/preprocessor/GrammarFile;->fileName:Ljava/lang/String;

    .line 12
    .line 13
    new-instance p2, Lantlr/collections/impl/IndexedVector;

    .line 14
    .line 15
    invoke-direct {p2}, Lantlr/collections/impl/IndexedVector;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p2, p0, Lantlr/preprocessor/GrammarFile;->grammars:Lantlr/collections/impl/IndexedVector;

    .line 19
    .line 20
    iput-object p1, p0, Lantlr/preprocessor/GrammarFile;->tool:Lantlr/Tool;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public addGrammar(Lantlr/preprocessor/Grammar;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/GrammarFile;->grammars:Lantlr/collections/impl/IndexedVector;

    .line 2
    .line 3
    invoke-virtual {p1}, Lantlr/preprocessor/Grammar;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1, p1}, Lantlr/collections/impl/IndexedVector;->appendElement(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public addHeaderAction(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/GrammarFile;->headerAction:Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuffer;

    .line 4
    .line 5
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-direct {v1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 13
    .line 14
    .line 15
    const-string p1, "line.separator"

    .line 16
    .line 17
    invoke-static {p1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lantlr/preprocessor/GrammarFile;->headerAction:Ljava/lang/String;

    .line 29
    .line 30
    return-void
.end method

.method public generateExpandedFile()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lantlr/preprocessor/GrammarFile;->expanded:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Lantlr/preprocessor/GrammarFile;->getName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Lantlr/preprocessor/GrammarFile;->nameForExpandedGrammarFile(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lantlr/preprocessor/GrammarFile;->tool:Lantlr/Tool;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Lantlr/Tool;->openOutputFile(Ljava/lang/String;)Ljava/io/PrintWriter;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p0}, Lantlr/preprocessor/GrammarFile;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/io/PrintWriter;->close()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public getGrammars()Lantlr/collections/impl/IndexedVector;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/GrammarFile;->grammars:Lantlr/collections/impl/IndexedVector;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/GrammarFile;->fileName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public nameForExpandedGrammarFile(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lantlr/preprocessor/GrammarFile;->expanded:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuffer;

    .line 6
    .line 7
    const-string v1, "expanded"

    .line 8
    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lantlr/preprocessor/GrammarFile;->tool:Lantlr/Tool;

    .line 13
    .line 14
    invoke-virtual {v1, p1}, Lantlr/Tool;->fileMinusPath(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    :cond_0
    return-object p1
.end method

.method public setExpanded(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lantlr/preprocessor/GrammarFile;->expanded:Z

    .line 2
    .line 3
    return-void
.end method

.method public setOptions(Lantlr/collections/impl/IndexedVector;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/preprocessor/GrammarFile;->options:Lantlr/collections/impl/IndexedVector;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/GrammarFile;->headerAction:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    move-object v0, v1

    .line 8
    :cond_0
    iget-object v2, p0, Lantlr/preprocessor/GrammarFile;->options:Lantlr/collections/impl/IndexedVector;

    .line 9
    .line 10
    if-nez v2, :cond_1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    invoke-static {v2}, Lantlr/preprocessor/Hierarchy;->optionsToString(Lantlr/collections/impl/IndexedVector;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    :goto_0
    new-instance v2, Ljava/lang/StringBuffer;

    .line 18
    .line 19
    const/16 v3, 0x2710

    .line 20
    .line 21
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lantlr/preprocessor/GrammarFile;->grammars:Lantlr/collections/impl/IndexedVector;

    .line 31
    .line 32
    invoke-virtual {v0}, Lantlr/collections/impl/IndexedVector;->elements()Ljava/util/Enumeration;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    :goto_1
    invoke-interface {v0}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_2

    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    return-object v0

    .line 47
    :cond_2
    invoke-interface {v0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Lantlr/preprocessor/Grammar;

    .line 52
    .line 53
    invoke-virtual {v1}, Lantlr/preprocessor/Grammar;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 58
    .line 59
    .line 60
    goto :goto_1
.end method
