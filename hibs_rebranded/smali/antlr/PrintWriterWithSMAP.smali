.class public Lantlr/PrintWriterWithSMAP;
.super Ljava/io/PrintWriter;
.source "SourceFile"


# instance fields
.field private anythingWrittenSinceMapping:Z

.field private currentOutputLine:I

.field private currentSourceLine:I

.field private lastPrintCharacterWasCR:Z

.field private mapLines:Z

.field private mapSingleSourceLine:Z

.field private sourceMap:Ljava/util/Map;


# direct methods
.method public constructor <init>(Ljava/io/OutputStream;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Ljava/io/PrintWriter;-><init>(Ljava/io/OutputStream;)V

    const/4 p1, 0x1

    .line 2
    iput p1, p0, Lantlr/PrintWriterWithSMAP;->currentOutputLine:I

    const/4 p1, 0x0

    .line 3
    iput p1, p0, Lantlr/PrintWriterWithSMAP;->currentSourceLine:I

    .line 4
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lantlr/PrintWriterWithSMAP;->sourceMap:Ljava/util/Map;

    .line 5
    iput-boolean p1, p0, Lantlr/PrintWriterWithSMAP;->lastPrintCharacterWasCR:Z

    .line 6
    iput-boolean p1, p0, Lantlr/PrintWriterWithSMAP;->mapLines:Z

    .line 7
    iput-boolean p1, p0, Lantlr/PrintWriterWithSMAP;->mapSingleSourceLine:Z

    .line 8
    iput-boolean p1, p0, Lantlr/PrintWriterWithSMAP;->anythingWrittenSinceMapping:Z

    return-void
.end method

.method public constructor <init>(Ljava/io/OutputStream;Z)V
    .locals 0

    .line 9
    invoke-direct {p0, p1, p2}, Ljava/io/PrintWriter;-><init>(Ljava/io/OutputStream;Z)V

    const/4 p1, 0x1

    .line 10
    iput p1, p0, Lantlr/PrintWriterWithSMAP;->currentOutputLine:I

    const/4 p1, 0x0

    .line 11
    iput p1, p0, Lantlr/PrintWriterWithSMAP;->currentSourceLine:I

    .line 12
    new-instance p2, Ljava/util/HashMap;

    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    iput-object p2, p0, Lantlr/PrintWriterWithSMAP;->sourceMap:Ljava/util/Map;

    .line 13
    iput-boolean p1, p0, Lantlr/PrintWriterWithSMAP;->lastPrintCharacterWasCR:Z

    .line 14
    iput-boolean p1, p0, Lantlr/PrintWriterWithSMAP;->mapLines:Z

    .line 15
    iput-boolean p1, p0, Lantlr/PrintWriterWithSMAP;->mapSingleSourceLine:Z

    .line 16
    iput-boolean p1, p0, Lantlr/PrintWriterWithSMAP;->anythingWrittenSinceMapping:Z

    return-void
.end method

.method public constructor <init>(Ljava/io/Writer;)V
    .locals 1

    .line 17
    invoke-direct {p0, p1}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    const/4 p1, 0x1

    .line 18
    iput p1, p0, Lantlr/PrintWriterWithSMAP;->currentOutputLine:I

    const/4 p1, 0x0

    .line 19
    iput p1, p0, Lantlr/PrintWriterWithSMAP;->currentSourceLine:I

    .line 20
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lantlr/PrintWriterWithSMAP;->sourceMap:Ljava/util/Map;

    .line 21
    iput-boolean p1, p0, Lantlr/PrintWriterWithSMAP;->lastPrintCharacterWasCR:Z

    .line 22
    iput-boolean p1, p0, Lantlr/PrintWriterWithSMAP;->mapLines:Z

    .line 23
    iput-boolean p1, p0, Lantlr/PrintWriterWithSMAP;->mapSingleSourceLine:Z

    .line 24
    iput-boolean p1, p0, Lantlr/PrintWriterWithSMAP;->anythingWrittenSinceMapping:Z

    return-void
.end method

.method public constructor <init>(Ljava/io/Writer;Z)V
    .locals 0

    .line 25
    invoke-direct {p0, p1, p2}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;Z)V

    const/4 p1, 0x1

    .line 26
    iput p1, p0, Lantlr/PrintWriterWithSMAP;->currentOutputLine:I

    const/4 p1, 0x0

    .line 27
    iput p1, p0, Lantlr/PrintWriterWithSMAP;->currentSourceLine:I

    .line 28
    new-instance p2, Ljava/util/HashMap;

    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    iput-object p2, p0, Lantlr/PrintWriterWithSMAP;->sourceMap:Ljava/util/Map;

    .line 29
    iput-boolean p1, p0, Lantlr/PrintWriterWithSMAP;->lastPrintCharacterWasCR:Z

    .line 30
    iput-boolean p1, p0, Lantlr/PrintWriterWithSMAP;->mapLines:Z

    .line 31
    iput-boolean p1, p0, Lantlr/PrintWriterWithSMAP;->mapSingleSourceLine:Z

    .line 32
    iput-boolean p1, p0, Lantlr/PrintWriterWithSMAP;->anythingWrittenSinceMapping:Z

    return-void
.end method


# virtual methods
.method public checkChar(I)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lantlr/PrintWriterWithSMAP;->lastPrintCharacterWasCR:Z

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    if-eq p1, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, v2}, Lantlr/PrintWriterWithSMAP;->mapLine(Z)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    if-ne p1, v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0, v2}, Lantlr/PrintWriterWithSMAP;->mapLine(Z)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    int-to-char v0, p1

    .line 21
    invoke-static {v0}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    iput-boolean v2, p0, Lantlr/PrintWriterWithSMAP;->anythingWrittenSinceMapping:Z

    .line 28
    .line 29
    :cond_2
    :goto_0
    const/16 v0, 0xd

    .line 30
    .line 31
    if-ne p1, v0, :cond_3

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_3
    const/4 v2, 0x0

    .line 35
    :goto_1
    iput-boolean v2, p0, Lantlr/PrintWriterWithSMAP;->lastPrintCharacterWasCR:Z

    .line 36
    .line 37
    return-void
.end method

.method public dump(Ljava/io/PrintWriter;Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "SMAP"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/lang/StringBuffer;

    .line 7
    .line 8
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-direct {v0, p2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string p2, ".java"

    .line 16
    .line 17
    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-virtual {p1, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string p2, "G"

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string p2, "*S G"

    .line 33
    .line 34
    invoke-virtual {p1, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const-string p2, "*F"

    .line 38
    .line 39
    invoke-virtual {p1, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    new-instance p2, Ljava/lang/StringBuffer;

    .line 43
    .line 44
    const-string v0, "+ 0 "

    .line 45
    .line 46
    invoke-direct {p2, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2, p3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-virtual {p1, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, p3}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    const-string p2, "*L"

    .line 63
    .line 64
    invoke-virtual {p1, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    new-instance p2, Ljava/util/ArrayList;

    .line 68
    .line 69
    iget-object p3, p0, Lantlr/PrintWriterWithSMAP;->sourceMap:Ljava/util/Map;

    .line 70
    .line 71
    invoke-interface {p3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 72
    .line 73
    .line 74
    move-result-object p3

    .line 75
    invoke-direct {p2, p3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 76
    .line 77
    .line 78
    invoke-static {p2}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 79
    .line 80
    .line 81
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    .line 87
    .line 88
    move-result p3

    .line 89
    if-nez p3, :cond_0

    .line 90
    .line 91
    const-string p2, "*E"

    .line 92
    .line 93
    invoke-virtual {p1, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1}, Ljava/io/PrintWriter;->close()V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p3

    .line 104
    check-cast p3, Ljava/lang/Integer;

    .line 105
    .line 106
    iget-object v0, p0, Lantlr/PrintWriterWithSMAP;->sourceMap:Ljava/util/Map;

    .line 107
    .line 108
    invoke-interface {v0, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    check-cast v0, Ljava/util/List;

    .line 113
    .line 114
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-nez v1, :cond_1

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    check-cast v1, Ljava/lang/Integer;

    .line 130
    .line 131
    new-instance v2, Ljava/lang/StringBuffer;

    .line 132
    .line 133
    invoke-direct {v2}, Ljava/lang/StringBuffer;-><init>()V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v2, p3}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 137
    .line 138
    .line 139
    const-string v3, ":"

    .line 140
    .line 141
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    invoke-virtual {p1, v1}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    goto :goto_1
.end method

.method public endMapping()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lantlr/PrintWriterWithSMAP;->mapLine(Z)V

    .line 3
    .line 4
    .line 5
    iput-boolean v0, p0, Lantlr/PrintWriterWithSMAP;->mapLines:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lantlr/PrintWriterWithSMAP;->mapSingleSourceLine:Z

    .line 8
    .line 9
    return-void
.end method

.method public getCurrentOutputLine()I
    .locals 1

    .line 1
    iget v0, p0, Lantlr/PrintWriterWithSMAP;->currentOutputLine:I

    .line 2
    .line 3
    return v0
.end method

.method public getSourceMap()Ljava/util/Map;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/PrintWriterWithSMAP;->sourceMap:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public mapLine(Z)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lantlr/PrintWriterWithSMAP;->mapLines:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lantlr/PrintWriterWithSMAP;->anythingWrittenSinceMapping:Z

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    new-instance v0, Ljava/lang/Integer;

    .line 10
    .line 11
    iget v1, p0, Lantlr/PrintWriterWithSMAP;->currentSourceLine:I

    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Ljava/lang/Integer;

    .line 17
    .line 18
    iget v2, p0, Lantlr/PrintWriterWithSMAP;->currentOutputLine:I

    .line 19
    .line 20
    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 21
    .line 22
    .line 23
    iget-object v2, p0, Lantlr/PrintWriterWithSMAP;->sourceMap:Ljava/util/Map;

    .line 24
    .line 25
    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Ljava/util/List;

    .line 30
    .line 31
    if-nez v2, :cond_0

    .line 32
    .line 33
    new-instance v2, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    iget-object v3, p0, Lantlr/PrintWriterWithSMAP;->sourceMap:Ljava/util/Map;

    .line 39
    .line 40
    invoke-interface {v3, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    :cond_0
    invoke-interface {v2, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_1

    .line 48
    .line 49
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    :cond_1
    if-eqz p1, :cond_2

    .line 53
    .line 54
    iget p1, p0, Lantlr/PrintWriterWithSMAP;->currentOutputLine:I

    .line 55
    .line 56
    add-int/lit8 p1, p1, 0x1

    .line 57
    .line 58
    iput p1, p0, Lantlr/PrintWriterWithSMAP;->currentOutputLine:I

    .line 59
    .line 60
    :cond_2
    iget-boolean p1, p0, Lantlr/PrintWriterWithSMAP;->mapSingleSourceLine:Z

    .line 61
    .line 62
    if-nez p1, :cond_3

    .line 63
    .line 64
    iget p1, p0, Lantlr/PrintWriterWithSMAP;->currentSourceLine:I

    .line 65
    .line 66
    add-int/lit8 p1, p1, 0x1

    .line 67
    .line 68
    iput p1, p0, Lantlr/PrintWriterWithSMAP;->currentSourceLine:I

    .line 69
    .line 70
    :cond_3
    const/4 p1, 0x0

    .line 71
    iput-boolean p1, p0, Lantlr/PrintWriterWithSMAP;->anythingWrittenSinceMapping:Z

    .line 72
    .line 73
    return-void
.end method

.method public println()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lantlr/PrintWriterWithSMAP;->mapLine(Z)V

    .line 3
    .line 4
    .line 5
    invoke-super {p0}, Ljava/io/PrintWriter;->println()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lantlr/PrintWriterWithSMAP;->lastPrintCharacterWasCR:Z

    .line 10
    .line 11
    return-void
.end method

.method public startMapping(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lantlr/PrintWriterWithSMAP;->mapLines:Z

    .line 3
    .line 4
    const/16 v0, -0x378

    .line 5
    .line 6
    if-eq p1, v0, :cond_0

    .line 7
    .line 8
    iput p1, p0, Lantlr/PrintWriterWithSMAP;->currentSourceLine:I

    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public startSingleSourceLineMapping(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lantlr/PrintWriterWithSMAP;->mapSingleSourceLine:Z

    .line 3
    .line 4
    iput-boolean v0, p0, Lantlr/PrintWriterWithSMAP;->mapLines:Z

    .line 5
    .line 6
    const/16 v0, -0x378

    .line 7
    .line 8
    if-eq p1, v0, :cond_0

    .line 9
    .line 10
    iput p1, p0, Lantlr/PrintWriterWithSMAP;->currentSourceLine:I

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public write(I)V
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lantlr/PrintWriterWithSMAP;->checkChar(I)V

    .line 4
    invoke-super {p0, p1}, Ljava/io/PrintWriter;->write(I)V

    return-void
.end method

.method public write(Ljava/lang/String;II)V
    .locals 3

    add-int v0, p2, p3

    move v1, p2

    :goto_0
    if-lt v1, v0, :cond_0

    .line 5
    invoke-super {p0, p1, p2, p3}, Ljava/io/PrintWriter;->write(Ljava/lang/String;II)V

    return-void

    .line 6
    :cond_0
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    move-result v2

    invoke-virtual {p0, v2}, Lantlr/PrintWriterWithSMAP;->checkChar(I)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0
.end method

.method public write([CII)V
    .locals 3

    add-int v0, p2, p3

    move v1, p2

    :goto_0
    if-lt v1, v0, :cond_0

    .line 1
    invoke-super {p0, p1, p2, p3}, Ljava/io/PrintWriter;->write([CII)V

    return-void

    .line 2
    :cond_0
    aget-char v2, p1, v1

    invoke-virtual {p0, v2}, Lantlr/PrintWriterWithSMAP;->checkChar(I)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0
.end method
