.class public Lantlr/Tool;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static version:Ljava/lang/String; = ""


# instance fields
.field private cmdLineArgValid:Lantlr/collections/impl/BitSet;

.field errorHandler:Lantlr/ToolErrorHandler;

.field transient f:Ljava/io/Reader;

.field genDiagnostics:Z

.field genDocBook:Z

.field genHTML:Z

.field protected genHashLines:Z

.field protected grammarFile:Ljava/lang/String;

.field protected hasError:Z

.field protected literalsPrefix:Ljava/lang/String;

.field protected nameSpace:Lantlr/NameSpace;

.field protected namespaceAntlr:Ljava/lang/String;

.field protected namespaceStd:Ljava/lang/String;

.field protected noConstructors:Z

.field protected outputDir:Ljava/lang/String;

.field protected upperCaseMangledLiterals:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lantlr/Tool;->hasError:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lantlr/Tool;->genDiagnostics:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lantlr/Tool;->genDocBook:Z

    .line 10
    .line 11
    iput-boolean v0, p0, Lantlr/Tool;->genHTML:Z

    .line 12
    .line 13
    const-string v1, "."

    .line 14
    .line 15
    iput-object v1, p0, Lantlr/Tool;->outputDir:Ljava/lang/String;

    .line 16
    .line 17
    new-instance v1, Ljava/io/InputStreamReader;

    .line 18
    .line 19
    sget-object v2, Ljava/lang/System;->in:Ljava/io/InputStream;

    .line 20
    .line 21
    invoke-direct {v1, v2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 22
    .line 23
    .line 24
    iput-object v1, p0, Lantlr/Tool;->f:Ljava/io/Reader;

    .line 25
    .line 26
    const-string v1, "LITERAL_"

    .line 27
    .line 28
    iput-object v1, p0, Lantlr/Tool;->literalsPrefix:Ljava/lang/String;

    .line 29
    .line 30
    iput-boolean v0, p0, Lantlr/Tool;->upperCaseMangledLiterals:Z

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    iput-object v1, p0, Lantlr/Tool;->nameSpace:Lantlr/NameSpace;

    .line 34
    .line 35
    iput-object v1, p0, Lantlr/Tool;->namespaceAntlr:Ljava/lang/String;

    .line 36
    .line 37
    iput-object v1, p0, Lantlr/Tool;->namespaceStd:Ljava/lang/String;

    .line 38
    .line 39
    const/4 v1, 0x1

    .line 40
    iput-boolean v1, p0, Lantlr/Tool;->genHashLines:Z

    .line 41
    .line 42
    iput-boolean v0, p0, Lantlr/Tool;->noConstructors:Z

    .line 43
    .line 44
    new-instance v0, Lantlr/collections/impl/BitSet;

    .line 45
    .line 46
    invoke-direct {v0}, Lantlr/collections/impl/BitSet;-><init>()V

    .line 47
    .line 48
    .line 49
    iput-object v0, p0, Lantlr/Tool;->cmdLineArgValid:Lantlr/collections/impl/BitSet;

    .line 50
    .line 51
    new-instance v0, Lantlr/DefaultToolErrorHandler;

    .line 52
    .line 53
    invoke-direct {v0, p0}, Lantlr/DefaultToolErrorHandler;-><init>(Lantlr/Tool;)V

    .line 54
    .line 55
    .line 56
    iput-object v0, p0, Lantlr/Tool;->errorHandler:Lantlr/ToolErrorHandler;

    .line 57
    .line 58
    return-void
.end method

.method private static help()V
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v1, "usage: java antlr.Tool [args] file.g"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "  -o outputDir       specify output directory where all output generated."

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v1, "  -glib superGrammar specify location of supergrammar file."

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v1, "  -debug             launch the ParseView debugger upon parser invocation."

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v1, "  -html              generate a html file from your grammar."

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v1, "  -docbook           generate a docbook sgml file from your grammar."

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v1, "  -diagnostic        generate a textfile with diagnostics."

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v1, "  -trace             have all rules call traceIn/traceOut."

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const-string v1, "  -traceLexer        have lexer rules call traceIn/traceOut."

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const-string v1, "  -traceParser       have parser rules call traceIn/traceOut."

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const-string v1, "  -traceTreeParser   have tree parser rules call traceIn/traceOut."

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const-string v1, "  -h|-help|--help    this message"

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public static main([Ljava/lang/String;)V
    .locals 4

    .line 1
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v1, "ANTLR Parser Generator   Version 2.7.6 (2005-12-22)   1989-2005"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "2.7.6 (2005-12-22)"

    .line 9
    .line 10
    sput-object v0, Lantlr/Tool;->version:Ljava/lang/String;

    .line 11
    .line 12
    :try_start_0
    array-length v0, p0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    array-length v1, p0

    .line 18
    if-lt v0, v1, :cond_1

    .line 19
    .line 20
    new-instance v0, Lantlr/Tool;

    .line 21
    .line 22
    invoke-direct {v0}, Lantlr/Tool;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p0}, Lantlr/Tool;->doEverything([Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    goto/16 :goto_3

    .line 29
    .line 30
    :catch_0
    move-exception p0

    .line 31
    goto :goto_2

    .line 32
    :cond_1
    aget-object v1, p0, v0

    .line 33
    .line 34
    const-string v2, "-h"

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_3

    .line 41
    .line 42
    aget-object v1, p0, v0

    .line 43
    .line 44
    const-string v2, "-help"

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_3

    .line 51
    .line 52
    aget-object v1, p0, v0

    .line 53
    .line 54
    const-string v2, "--help"

    .line 55
    .line 56
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_2

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_3
    :goto_1
    invoke-static {}, Lantlr/Tool;->help()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    .line 68
    .line 69
    goto :goto_3

    .line 70
    :goto_2
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 71
    .line 72
    new-instance v1, Ljava/lang/StringBuffer;

    .line 73
    .line 74
    const-string v2, "line.separator"

    .line 75
    .line 76
    invoke-static {v2}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-static {v2}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    new-instance v1, Ljava/lang/StringBuffer;

    .line 102
    .line 103
    const-string v3, "#$%%*&@# internal error: "

    .line 104
    .line 105
    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    const-string v1, "[complain to nearest government official"

    .line 123
    .line 124
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    const-string v1, " or send hate-mail to parrt@antlr.org;"

    .line 128
    .line 129
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    new-instance v1, Ljava/lang/StringBuffer;

    .line 133
    .line 134
    const-string v3, " please send stack trace with report.]"

    .line 135
    .line 136
    invoke-direct {v1, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-static {v2}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 154
    .line 155
    .line 156
    :goto_3
    return-void
.end method

.method public static parseSeparatedList(Ljava/lang/String;C)Lantlr/collections/impl/Vector;
    .locals 1

    .line 1
    new-instance v0, Ljava/util/StringTokenizer;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p0, p1}, Ljava/util/StringTokenizer;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance p0, Lantlr/collections/impl/Vector;

    .line 11
    .line 12
    const/16 p1, 0xa

    .line 13
    .line 14
    invoke-direct {p0, p1}, Lantlr/collections/impl/Vector;-><init>(I)V

    .line 15
    .line 16
    .line 17
    :goto_0
    invoke-virtual {v0}, Ljava/util/StringTokenizer;->hasMoreTokens()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Lantlr/collections/impl/Vector;->size()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    const/4 p0, 0x0

    .line 30
    :cond_0
    return-object p0

    .line 31
    :cond_1
    invoke-virtual {v0}, Ljava/util/StringTokenizer;->nextToken()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1}, Lantlr/collections/impl/Vector;->appendElement(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0
.end method


# virtual methods
.method public checkForInvalidArguments([Ljava/lang/String;Lantlr/collections/impl/BitSet;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p1

    .line 3
    if-lt v0, v1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p2, v0}, Lantlr/collections/impl/BitSet;->member(I)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    new-instance v1, Ljava/lang/StringBuffer;

    .line 13
    .line 14
    const-string v2, "invalid command-line argument: "

    .line 15
    .line 16
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    aget-object v2, p1, v0

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 22
    .line 23
    .line 24
    const-string v2, "; ignored"

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {p0, v1}, Lantlr/Tool;->warning(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 37
    .line 38
    goto :goto_0
.end method

.method public copyFile(Ljava/lang/String;Ljava/lang/String;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/io/File;

    .line 7
    .line 8
    invoke-direct {v1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    :try_start_0
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_7

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_7

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/io/File;->canRead()Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_6

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/io/File;->isFile()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    new-instance p1, Ljava/io/DataInputStream;

    .line 43
    .line 44
    sget-object v3, Ljava/lang/System;->in:Ljava/io/InputStream;

    .line 45
    .line 46
    invoke-direct {p1, v3}, Ljava/io/DataInputStream;-><init>(Ljava/io/InputStream;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/io/File;->canWrite()Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_0

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    new-instance p1, Lantlr/FileCopyException;

    .line 57
    .line 58
    new-instance v0, Ljava/lang/StringBuffer;

    .line 59
    .line 60
    const-string v1, "FileCopy: destination file is unwriteable: "

    .line 61
    .line 62
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-direct {p1, p2}, Lantlr/FileCopyException;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    throw p1

    .line 76
    :catchall_0
    move-exception p1

    .line 77
    move-object p2, v2

    .line 78
    goto/16 :goto_2

    .line 79
    .line 80
    :cond_1
    new-instance p1, Lantlr/FileCopyException;

    .line 81
    .line 82
    new-instance v0, Ljava/lang/StringBuffer;

    .line 83
    .line 84
    const-string v1, "FileCopy: destination is not a file: "

    .line 85
    .line 86
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    invoke-direct {p1, p2}, Lantlr/FileCopyException;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    throw p1

    .line 100
    :cond_2
    invoke-virtual {p0, v1}, Lantlr/Tool;->parent(Ljava/io/File;)Ljava/io/File;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    if-eqz v3, :cond_5

    .line 109
    .line 110
    invoke-virtual {p1}, Ljava/io/File;->canWrite()Z

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    if-eqz p1, :cond_4

    .line 115
    .line 116
    :goto_0
    new-instance p1, Ljava/io/BufferedReader;

    .line 117
    .line 118
    new-instance p2, Ljava/io/FileReader;

    .line 119
    .line 120
    invoke-direct {p2, v0}, Ljava/io/FileReader;-><init>(Ljava/io/File;)V

    .line 121
    .line 122
    .line 123
    invoke-direct {p1, p2}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 124
    .line 125
    .line 126
    :try_start_1
    new-instance p2, Ljava/io/BufferedWriter;

    .line 127
    .line 128
    new-instance v0, Ljava/io/FileWriter;

    .line 129
    .line 130
    invoke-direct {v0, v1}, Ljava/io/FileWriter;-><init>(Ljava/io/File;)V

    .line 131
    .line 132
    .line 133
    invoke-direct {p2, v0}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 134
    .line 135
    .line 136
    const/16 v0, 0x400

    .line 137
    .line 138
    :try_start_2
    new-array v1, v0, [C

    .line 139
    .line 140
    :goto_1
    const/4 v2, 0x0

    .line 141
    invoke-virtual {p1, v1, v2, v0}, Ljava/io/Reader;->read([CII)I

    .line 142
    .line 143
    .line 144
    move-result v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 145
    const/4 v4, -0x1

    .line 146
    if-ne v3, v4, :cond_3

    .line 147
    .line 148
    :try_start_3
    invoke-virtual {p1}, Ljava/io/Reader;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    .line 149
    .line 150
    .line 151
    :catch_0
    :try_start_4
    invoke-virtual {p2}, Ljava/io/Writer;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1

    .line 152
    .line 153
    .line 154
    :catch_1
    return-void

    .line 155
    :cond_3
    :try_start_5
    invoke-virtual {p2, v1, v2, v3}, Ljava/io/Writer;->write([CII)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 156
    .line 157
    .line 158
    goto :goto_1

    .line 159
    :catchall_1
    move-exception v0

    .line 160
    move-object v2, p1

    .line 161
    move-object p1, v0

    .line 162
    goto :goto_2

    .line 163
    :catchall_2
    move-exception p2

    .line 164
    move-object v5, v2

    .line 165
    move-object v2, p1

    .line 166
    move-object p1, p2

    .line 167
    move-object p2, v5

    .line 168
    goto :goto_2

    .line 169
    :cond_4
    :try_start_6
    new-instance p1, Lantlr/FileCopyException;

    .line 170
    .line 171
    new-instance v0, Ljava/lang/StringBuffer;

    .line 172
    .line 173
    const-string v1, "FileCopy: destination directory is unwriteable: "

    .line 174
    .line 175
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object p2

    .line 185
    invoke-direct {p1, p2}, Lantlr/FileCopyException;-><init>(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    throw p1

    .line 189
    :cond_5
    new-instance p1, Lantlr/FileCopyException;

    .line 190
    .line 191
    new-instance v0, Ljava/lang/StringBuffer;

    .line 192
    .line 193
    const-string v1, "FileCopy: destination directory doesn\'t exist: "

    .line 194
    .line 195
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object p2

    .line 205
    invoke-direct {p1, p2}, Lantlr/FileCopyException;-><init>(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    throw p1

    .line 209
    :cond_6
    new-instance p2, Lantlr/FileCopyException;

    .line 210
    .line 211
    new-instance v0, Ljava/lang/StringBuffer;

    .line 212
    .line 213
    const-string v1, "FileCopy: source file is unreadable: "

    .line 214
    .line 215
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 219
    .line 220
    .line 221
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    invoke-direct {p2, p1}, Lantlr/FileCopyException;-><init>(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    throw p2

    .line 229
    :cond_7
    new-instance p2, Lantlr/FileCopyException;

    .line 230
    .line 231
    new-instance v0, Ljava/lang/StringBuffer;

    .line 232
    .line 233
    const-string v1, "FileCopy: no such source file: "

    .line 234
    .line 235
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    invoke-direct {p2, p1}, Lantlr/FileCopyException;-><init>(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    throw p2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 249
    :goto_2
    if-eqz v2, :cond_8

    .line 250
    .line 251
    :try_start_7
    invoke-virtual {v2}, Ljava/io/Reader;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_2

    .line 252
    .line 253
    .line 254
    goto :goto_3

    .line 255
    :catch_2
    nop

    .line 256
    :cond_8
    :goto_3
    if-eqz p2, :cond_9

    .line 257
    .line 258
    :try_start_8
    invoke-virtual {p2}, Ljava/io/Writer;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_3

    .line 259
    .line 260
    .line 261
    :catch_3
    :cond_9
    throw p1
.end method

.method public doEverything([Ljava/lang/String;)I
    .locals 5

    .line 1
    const-string v0, "Cannot instantiate code-generator: "

    .line 2
    .line 3
    new-instance v1, Lantlr/preprocessor/Tool;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lantlr/preprocessor/Tool;-><init>(Lantlr/Tool;[Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1}, Lantlr/preprocessor/Tool;->preprocess()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    invoke-virtual {v1}, Lantlr/preprocessor/Tool;->preprocessedArgList()[Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p0, v1}, Lantlr/Tool;->processArguments([Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    return p1

    .line 23
    :cond_0
    invoke-virtual {p0}, Lantlr/Tool;->getGrammarReader()Ljava/io/Reader;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    iput-object v2, p0, Lantlr/Tool;->f:Ljava/io/Reader;

    .line 28
    .line 29
    new-instance v2, Lantlr/ANTLRLexer;

    .line 30
    .line 31
    iget-object v3, p0, Lantlr/Tool;->f:Ljava/io/Reader;

    .line 32
    .line 33
    invoke-direct {v2, v3}, Lantlr/ANTLRLexer;-><init>(Ljava/io/Reader;)V

    .line 34
    .line 35
    .line 36
    new-instance v3, Lantlr/TokenBuffer;

    .line 37
    .line 38
    invoke-direct {v3, v2}, Lantlr/TokenBuffer;-><init>(Lantlr/TokenStream;)V

    .line 39
    .line 40
    .line 41
    new-instance v2, Lantlr/LLkAnalyzer;

    .line 42
    .line 43
    invoke-direct {v2, p0}, Lantlr/LLkAnalyzer;-><init>(Lantlr/Tool;)V

    .line 44
    .line 45
    .line 46
    new-instance v4, Lantlr/MakeGrammar;

    .line 47
    .line 48
    invoke-direct {v4, p0, p1, v2}, Lantlr/MakeGrammar;-><init>(Lantlr/Tool;[Ljava/lang/String;Lantlr/LLkAnalyzer;)V

    .line 49
    .line 50
    .line 51
    :try_start_0
    new-instance p1, Lantlr/ANTLRParser;

    .line 52
    .line 53
    invoke-direct {p1, v3, v4, p0}, Lantlr/ANTLRParser;-><init>(Lantlr/TokenBuffer;Lantlr/ANTLRGrammarParseBehavior;Lantlr/Tool;)V

    .line 54
    .line 55
    .line 56
    iget-object v3, p0, Lantlr/Tool;->grammarFile:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {p1, v3}, Lantlr/Parser;->setFilename(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, Lantlr/ANTLRParser;->grammar()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, Lantlr/Tool;->hasError()Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_1

    .line 69
    .line 70
    const-string p1, "Exiting due to errors."

    .line 71
    .line 72
    invoke-virtual {p0, p1}, Lantlr/Tool;->fatalError(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :catch_0
    move-exception p1

    .line 77
    goto/16 :goto_1

    .line 78
    .line 79
    :catch_1
    move-exception p1

    .line 80
    goto/16 :goto_2

    .line 81
    .line 82
    :cond_1
    :goto_0
    iget-object p1, p0, Lantlr/Tool;->cmdLineArgValid:Lantlr/collections/impl/BitSet;

    .line 83
    .line 84
    invoke-virtual {p0, v1, p1}, Lantlr/Tool;->checkForInvalidArguments([Ljava/lang/String;Lantlr/collections/impl/BitSet;)V

    .line 85
    .line 86
    .line 87
    new-instance p1, Ljava/lang/StringBuffer;

    .line 88
    .line 89
    const-string v1, "antlr."

    .line 90
    .line 91
    invoke-direct {p1, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, v4}, Lantlr/Tool;->getLanguage(Lantlr/MakeGrammar;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 99
    .line 100
    .line 101
    const-string v1, "CodeGenerator"

    .line 102
    .line 103
    invoke-virtual {p1, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1
    :try_end_0
    .catch Lantlr/RecognitionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lantlr/TokenStreamException; {:try_start_0 .. :try_end_0} :catch_0

    .line 110
    :try_start_1
    invoke-static {p1}, Lantlr/Utils;->createInstanceOf(Ljava/lang/String;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    check-cast v1, Lantlr/CodeGenerator;

    .line 115
    .line 116
    invoke-virtual {v1, v4}, Lantlr/CodeGenerator;->setBehavior(Lantlr/DefineGrammarSymbols;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v1, v2}, Lantlr/CodeGenerator;->setAnalyzer(Lantlr/LLkGrammarAnalyzer;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v1, p0}, Lantlr/CodeGenerator;->setTool(Lantlr/Tool;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v1}, Lantlr/CodeGenerator;->gen()V
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_5
    .catch Ljava/lang/InstantiationException; {:try_start_1 .. :try_end_1} :catch_4
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lantlr/RecognitionException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lantlr/TokenStreamException; {:try_start_1 .. :try_end_1} :catch_0

    .line 126
    .line 127
    .line 128
    goto :goto_3

    .line 129
    :catch_2
    :try_start_2
    new-instance v0, Ljava/lang/StringBuffer;

    .line 130
    .line 131
    const-string v1, "code-generator class \'"

    .line 132
    .line 133
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 137
    .line 138
    .line 139
    const-string p1, "\' is not accessible"

    .line 140
    .line 141
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-virtual {p0, p1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    goto :goto_3

    .line 152
    :catch_3
    new-instance v1, Ljava/lang/StringBuffer;

    .line 153
    .line 154
    invoke-direct {v1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    invoke-virtual {p0, p1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    goto :goto_3

    .line 168
    :catch_4
    new-instance v1, Ljava/lang/StringBuffer;

    .line 169
    .line 170
    invoke-direct {v1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    invoke-virtual {p0, p1}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    goto :goto_3

    .line 184
    :catch_5
    new-instance v1, Ljava/lang/StringBuffer;

    .line 185
    .line 186
    invoke-direct {v1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    invoke-virtual {p0, p1}, Lantlr/Tool;->panic(Ljava/lang/String;)V
    :try_end_2
    .catch Lantlr/RecognitionException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Lantlr/TokenStreamException; {:try_start_2 .. :try_end_2} :catch_0

    .line 197
    .line 198
    .line 199
    goto :goto_3

    .line 200
    :goto_1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 201
    .line 202
    const-string v1, "TokenStreamException: "

    .line 203
    .line 204
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    invoke-virtual {p0, p1}, Lantlr/Tool;->fatalError(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    goto :goto_3

    .line 222
    :goto_2
    new-instance v0, Ljava/lang/StringBuffer;

    .line 223
    .line 224
    const-string v1, "Unhandled parser error: "

    .line 225
    .line 226
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    invoke-virtual {p0, p1}, Lantlr/Tool;->fatalError(Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    :goto_3
    const/4 p1, 0x0

    .line 244
    return p1
.end method

.method public doEverythingWrapper([Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lantlr/Tool;->doEverything([Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p1}, Ljava/lang/System;->exit(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public error(Ljava/lang/String;)V
    .locals 3

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lantlr/Tool;->hasError:Z

    .line 2
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "error: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    return-void
.end method

.method public error(Ljava/lang/String;Ljava/lang/String;II)V
    .locals 3

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Lantlr/Tool;->hasError:Z

    .line 4
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    .line 5
    invoke-static {}, Lantlr/FileLineFormatter;->getFormatter()Lantlr/FileLineFormatter;

    move-result-object v2

    invoke-virtual {v2, p2, p3, p4}, Lantlr/FileLineFormatter;->getFormatString(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {v1, p2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    .line 6
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    return-void
.end method

.method public fatalError(Ljava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lantlr/Utils;->error(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public fileMinusPath(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "file.separator"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, -0x1

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public getGenHashLines()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/Tool;->genHashLines:Z

    .line 2
    .line 3
    return v0
.end method

.method public getGrammarFile()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Tool;->grammarFile:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getGrammarReader()Ljava/io/Reader;
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lantlr/Tool;->grammarFile:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/io/BufferedReader;

    .line 6
    .line 7
    new-instance v1, Ljava/io/FileReader;

    .line 8
    .line 9
    iget-object v2, p0, Lantlr/Tool;->grammarFile:Ljava/lang/String;

    .line 10
    .line 11
    invoke-direct {v1, v2}, Ljava/io/FileReader;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catch_0
    new-instance v0, Ljava/lang/StringBuffer;

    .line 19
    .line 20
    const-string v1, "cannot open grammar file "

    .line 21
    .line 22
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lantlr/Tool;->grammarFile:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p0, v0}, Lantlr/Tool;->fatalError(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    const/4 v0, 0x0

    .line 38
    :goto_0
    return-object v0
.end method

.method public getLanguage(Lantlr/MakeGrammar;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/Tool;->genDiagnostics:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string p1, "Diagnostic"

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    iget-boolean v0, p0, Lantlr/Tool;->genHTML:Z

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    const-string p1, "HTML"

    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_1
    iget-boolean v0, p0, Lantlr/Tool;->genDocBook:Z

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    const-string p1, "DocBook"

    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_2
    iget-object p1, p1, Lantlr/DefineGrammarSymbols;->language:Ljava/lang/String;

    .line 23
    .line 24
    return-object p1
.end method

.method public getLiteralsPrefix()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Tool;->literalsPrefix:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNameSpace()Lantlr/NameSpace;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Tool;->nameSpace:Lantlr/NameSpace;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNamespaceAntlr()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Tool;->namespaceAntlr:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNamespaceStd()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Tool;->namespaceStd:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOutputDirectory()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Tool;->outputDir:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUpperCaseMangledLiterals()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/Tool;->upperCaseMangledLiterals:Z

    .line 2
    .line 3
    return v0
.end method

.method public hasError()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/Tool;->hasError:Z

    .line 2
    .line 3
    return v0
.end method

.method public openOutputFile(Ljava/lang/String;)Ljava/io/PrintWriter;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lantlr/Tool;->outputDir:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "."

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/io/File;

    .line 8
    .line 9
    iget-object v1, p0, Lantlr/Tool;->outputDir:Ljava/lang/String;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 21
    .line 22
    .line 23
    :cond_0
    new-instance v0, Ljava/io/PrintWriter;

    .line 24
    .line 25
    new-instance v1, Lantlr/PreservingFileWriter;

    .line 26
    .line 27
    new-instance v2, Ljava/lang/StringBuffer;

    .line 28
    .line 29
    iget-object v3, p0, Lantlr/Tool;->outputDir:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v3, "file.separator"

    .line 39
    .line 40
    invoke-static {v3}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-direct {v1, p1}, Lantlr/PreservingFileWriter;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-direct {v0, v1}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    .line 58
    .line 59
    .line 60
    return-object v0
.end method

.method public panic()V
    .locals 1

    .line 1
    const-string v0, "panic"

    invoke-virtual {p0, v0}, Lantlr/Tool;->fatalError(Ljava/lang/String;)V

    return-void
.end method

.method public panic(Ljava/lang/String;)V
    .locals 2

    .line 2
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "panic: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lantlr/Tool;->fatalError(Ljava/lang/String;)V

    return-void
.end method

.method public parent(Ljava/io/File;)Ljava/io/File;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/io/File;->isAbsolute()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    new-instance p1, Ljava/io/File;

    .line 14
    .line 15
    sget-object v0, Ljava/io/File;->separator:Ljava/lang/String;

    .line 16
    .line 17
    invoke-direct {p1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_0
    new-instance p1, Ljava/io/File;

    .line 22
    .line 23
    const-string v0, "user.dir"

    .line 24
    .line 25
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-direct {p1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-object p1

    .line 33
    :cond_1
    new-instance p1, Ljava/io/File;

    .line 34
    .line 35
    invoke-direct {p1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-object p1
.end method

.method public pathToFile(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, "file.separator"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1, v1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, -0x1

    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    new-instance p1, Ljava/lang/StringBuffer;

    .line 15
    .line 16
    const-string v1, "."

    .line 17
    .line 18
    invoke-direct {p1, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1
.end method

.method public processArguments([Ljava/lang/String;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    array-length v2, p1

    .line 4
    if-lt v1, v2, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    aget-object v2, p1, v1

    .line 8
    .line 9
    const-string v3, "-diagnostic"

    .line 10
    .line 11
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x1

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    iput-boolean v3, p0, Lantlr/Tool;->genDiagnostics:Z

    .line 19
    .line 20
    iput-boolean v0, p0, Lantlr/Tool;->genHTML:Z

    .line 21
    .line 22
    invoke-virtual {p0, v1}, Lantlr/Tool;->setArgOK(I)V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    aget-object v2, p1, v1

    .line 27
    .line 28
    const-string v4, "-o"

    .line 29
    .line 30
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    invoke-virtual {p0, v1}, Lantlr/Tool;->setArgOK(I)V

    .line 37
    .line 38
    .line 39
    add-int/lit8 v2, v1, 0x1

    .line 40
    .line 41
    array-length v4, p1

    .line 42
    if-lt v2, v4, :cond_2

    .line 43
    .line 44
    const-string v2, "missing output directory with -o option; ignoring"

    .line 45
    .line 46
    invoke-virtual {p0, v2}, Lantlr/Tool;->error(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    aget-object v1, p1, v2

    .line 51
    .line 52
    invoke-virtual {p0, v1}, Lantlr/Tool;->setOutputDirectory(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v2}, Lantlr/Tool;->setArgOK(I)V

    .line 56
    .line 57
    .line 58
    move v1, v2

    .line 59
    goto :goto_1

    .line 60
    :cond_3
    aget-object v2, p1, v1

    .line 61
    .line 62
    const-string v4, "-html"

    .line 63
    .line 64
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-eqz v2, :cond_4

    .line 69
    .line 70
    iput-boolean v3, p0, Lantlr/Tool;->genHTML:Z

    .line 71
    .line 72
    iput-boolean v0, p0, Lantlr/Tool;->genDiagnostics:Z

    .line 73
    .line 74
    invoke-virtual {p0, v1}, Lantlr/Tool;->setArgOK(I)V

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_4
    aget-object v2, p1, v1

    .line 79
    .line 80
    const-string v4, "-docbook"

    .line 81
    .line 82
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    if-eqz v2, :cond_5

    .line 87
    .line 88
    iput-boolean v3, p0, Lantlr/Tool;->genDocBook:Z

    .line 89
    .line 90
    iput-boolean v0, p0, Lantlr/Tool;->genDiagnostics:Z

    .line 91
    .line 92
    invoke-virtual {p0, v1}, Lantlr/Tool;->setArgOK(I)V

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_5
    aget-object v2, p1, v1

    .line 97
    .line 98
    invoke-virtual {v2, v0}, Ljava/lang/String;->charAt(I)C

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    const/16 v4, 0x2d

    .line 103
    .line 104
    if-eq v2, v4, :cond_6

    .line 105
    .line 106
    aget-object v2, p1, v1

    .line 107
    .line 108
    iput-object v2, p0, Lantlr/Tool;->grammarFile:Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {p0, v1}, Lantlr/Tool;->setArgOK(I)V

    .line 111
    .line 112
    .line 113
    :cond_6
    :goto_1
    add-int/2addr v1, v3

    .line 114
    goto :goto_0
.end method

.method public reportException(Ljava/lang/Exception;Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v1, Ljava/lang/StringBuffer;

    .line 11
    .line 12
    invoke-direct {v1, p2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string p2, ": "

    .line 16
    .line 17
    invoke-virtual {v1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    :goto_0
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public reportProgress(Ljava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setArgOK(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Tool;->cmdLineArgValid:Lantlr/collections/impl/BitSet;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/collections/impl/BitSet;->add(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setFileLineFormatter(Lantlr/FileLineFormatter;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lantlr/FileLineFormatter;->setFormatter(Lantlr/FileLineFormatter;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setNameSpace(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/Tool;->nameSpace:Lantlr/NameSpace;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lantlr/NameSpace;

    .line 6
    .line 7
    const-string v1, "\""

    .line 8
    .line 9
    invoke-static {p1, v1, v1}, Lantlr/StringUtils;->stripFrontBack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {v0, p1}, Lantlr/NameSpace;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lantlr/Tool;->nameSpace:Lantlr/NameSpace;

    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public setOutputDirectory(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/Tool;->outputDir:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public toolError(Ljava/lang/String;)V
    .locals 3

    .line 1
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuffer;

    .line 4
    .line 5
    const-string v2, "error: "

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public warning(Ljava/lang/String;)V
    .locals 3

    .line 1
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "warning: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    return-void
.end method

.method public warning(Ljava/lang/String;Ljava/lang/String;II)V
    .locals 3

    .line 2
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    .line 3
    invoke-static {}, Lantlr/FileLineFormatter;->getFormatter()Lantlr/FileLineFormatter;

    move-result-object v2

    invoke-virtual {v2, p2, p3, p4}, Lantlr/FileLineFormatter;->getFormatString(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {v1, p2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string p2, "warning:"

    invoke-virtual {v1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    .line 4
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    return-void
.end method

.method public warning([Ljava/lang/String;Ljava/lang/String;II)V
    .locals 4

    if-eqz p1, :cond_0

    .line 5
    array-length v0, p1

    if-nez v0, :cond_1

    .line 6
    :cond_0
    const-string v0, "bad multi-line message to Tool.warning"

    invoke-virtual {p0, v0}, Lantlr/Tool;->panic(Ljava/lang/String;)V

    .line 7
    :cond_1
    sget-object v0, Ljava/lang/System;->err:Ljava/io/PrintStream;

    new-instance v1, Ljava/lang/StringBuffer;

    .line 8
    invoke-static {}, Lantlr/FileLineFormatter;->getFormatter()Lantlr/FileLineFormatter;

    move-result-object v2

    invoke-virtual {v2, p2, p3, p4}, Lantlr/FileLineFormatter;->getFormatString(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v2, "warning:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const/4 v2, 0x0

    aget-object v2, p1, v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    const/4 v0, 0x1

    .line 10
    :goto_0
    array-length v1, p1

    if-lt v0, v1, :cond_2

    return-void

    .line 11
    :cond_2
    sget-object v1, Ljava/lang/System;->err:Ljava/io/PrintStream;

    new-instance v2, Ljava/lang/StringBuffer;

    .line 12
    invoke-static {}, Lantlr/FileLineFormatter;->getFormatter()Lantlr/FileLineFormatter;

    move-result-object v3

    invoke-virtual {v3, p2, p3, p4}, Lantlr/FileLineFormatter;->getFormatString(Ljava/lang/String;II)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    const-string v3, "    "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    aget-object v3, p1, v0

    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v2

    .line 13
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0
.end method
