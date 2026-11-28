.class public Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lantlr/JavaCodeGeneratorPrintWriterManager;


# instance fields
.field private currentFileName:Ljava/lang/String;

.field private currentOutput:Ljava/io/PrintWriter;

.field private grammar:Lantlr/Grammar;

.field private smapOutput:Lantlr/PrintWriterWithSMAP;

.field private sourceMaps:Ljava/util/Map;

.field private tool:Lantlr/Tool;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->sourceMaps:Ljava/util/Map;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public endMapping()V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->smapOutput:Lantlr/PrintWriterWithSMAP;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/PrintWriterWithSMAP;->endMapping()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public finishOutput()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->currentOutput:Ljava/io/PrintWriter;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/PrintWriter;->close()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->grammar:Lantlr/Grammar;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->tool:Lantlr/Tool;

    .line 11
    .line 12
    new-instance v2, Ljava/lang/StringBuffer;

    .line 13
    .line 14
    invoke-virtual {v0}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-direct {v2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v0, ".smap"

    .line 26
    .line 27
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v1, v0}, Lantlr/Tool;->openOutputFile(Ljava/lang/String;)Ljava/io/PrintWriter;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v1, p0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->grammar:Lantlr/Grammar;

    .line 39
    .line 40
    invoke-virtual {v1}, Lantlr/Grammar;->getFilename()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    const/16 v2, 0x5c

    .line 45
    .line 46
    const/16 v3, 0x2f

    .line 47
    .line 48
    invoke-virtual {v1, v2, v3}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v1, v3}, Ljava/lang/String;->lastIndexOf(I)I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    const/4 v3, -0x1

    .line 57
    if-eq v2, v3, :cond_0

    .line 58
    .line 59
    add-int/lit8 v2, v2, 0x1

    .line 60
    .line 61
    invoke-virtual {v1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    :cond_0
    iget-object v2, p0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->smapOutput:Lantlr/PrintWriterWithSMAP;

    .line 66
    .line 67
    iget-object v3, p0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->grammar:Lantlr/Grammar;

    .line 68
    .line 69
    invoke-virtual {v3}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    invoke-virtual {v2, v0, v3, v1}, Lantlr/PrintWriterWithSMAP;->dump(Ljava/io/PrintWriter;Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->sourceMaps:Ljava/util/Map;

    .line 77
    .line 78
    iget-object v1, p0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->currentFileName:Ljava/lang/String;

    .line 79
    .line 80
    iget-object v2, p0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->smapOutput:Lantlr/PrintWriterWithSMAP;

    .line 81
    .line 82
    invoke-virtual {v2}, Lantlr/PrintWriterWithSMAP;->getSourceMap()Ljava/util/Map;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    :cond_1
    const/4 v0, 0x0

    .line 90
    iput-object v0, p0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->currentOutput:Ljava/io/PrintWriter;

    .line 91
    .line 92
    return-void
.end method

.method public getCurrentOutputLine()I
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->smapOutput:Lantlr/PrintWriterWithSMAP;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/PrintWriterWithSMAP;->getCurrentOutputLine()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getSourceMaps()Ljava/util/Map;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->sourceMaps:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public setupOutput(Lantlr/Tool;Lantlr/Grammar;)Ljava/io/PrintWriter;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, v0}, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->setupOutput(Lantlr/Tool;Lantlr/Grammar;Ljava/lang/String;)Ljava/io/PrintWriter;

    move-result-object p1

    return-object p1
.end method

.method public setupOutput(Lantlr/Tool;Lantlr/Grammar;Ljava/lang/String;)Ljava/io/PrintWriter;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    iput-object p1, p0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->tool:Lantlr/Tool;

    .line 4
    iput-object p2, p0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->grammar:Lantlr/Grammar;

    if-nez p3, :cond_0

    .line 5
    invoke-virtual {p2}, Lantlr/Grammar;->getClassName()Ljava/lang/String;

    move-result-object p3

    .line 6
    :cond_0
    new-instance p2, Lantlr/PrintWriterWithSMAP;

    new-instance v0, Ljava/lang/StringBuffer;

    invoke-static {p3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v1, ".java"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lantlr/Tool;->openOutputFile(Ljava/lang/String;)Ljava/io/PrintWriter;

    move-result-object p1

    invoke-direct {p2, p1}, Lantlr/PrintWriterWithSMAP;-><init>(Ljava/io/Writer;)V

    iput-object p2, p0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->smapOutput:Lantlr/PrintWriterWithSMAP;

    .line 7
    new-instance p1, Ljava/lang/StringBuffer;

    invoke-static {p3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->currentFileName:Ljava/lang/String;

    .line 8
    iget-object p1, p0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->smapOutput:Lantlr/PrintWriterWithSMAP;

    iput-object p1, p0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->currentOutput:Ljava/io/PrintWriter;

    return-object p1
.end method

.method public setupOutput(Lantlr/Tool;Ljava/lang/String;)Ljava/io/PrintWriter;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, p2}, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->setupOutput(Lantlr/Tool;Lantlr/Grammar;Ljava/lang/String;)Ljava/io/PrintWriter;

    move-result-object p1

    return-object p1
.end method

.method public startMapping(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->smapOutput:Lantlr/PrintWriterWithSMAP;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/PrintWriterWithSMAP;->startMapping(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public startSingleSourceLineMapping(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/DefaultJavaCodeGeneratorPrintWriterManager;->smapOutput:Lantlr/PrintWriterWithSMAP;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/PrintWriterWithSMAP;->startSingleSourceLineMapping(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
