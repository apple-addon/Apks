.class public Lwd/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/logging/Logger;

.field public static b:Ljava/io/FileFilter;

.field public static c:Ljava/io/FileFilter;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lwd/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lwd/a;->a:Ljava/util/logging/Logger;

    .line 12
    .line 13
    new-instance v0, Lwd/a$a;

    .line 14
    .line 15
    invoke-direct {v0}, Lwd/a$a;-><init>()V

    .line 16
    .line 17
    .line 18
    sput-object v0, Lwd/a;->b:Ljava/io/FileFilter;

    .line 19
    .line 20
    new-instance v0, Lwd/a$b;

    .line 21
    .line 22
    invoke-direct {v0}, Lwd/a$b;-><init>()V

    .line 23
    .line 24
    .line 25
    sput-object v0, Lwd/a;->c:Ljava/io/FileFilter;

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lwd/a;->a:Ljava/util/logging/Logger;

    .line 5
    .line 6
    const-class v1, Lwd/a;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const-string v3, "FileSelector(File)"

    .line 13
    .line 14
    invoke-virtual {v0, v2, v3}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v2, "jwbroek.io.FileSelector should not be instantiated."

    .line 18
    .line 19
    invoke-virtual {v0, v2}, Ljava/util/logging/Logger;->warning(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1, v3}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public static synthetic a()Ljava/util/logging/Logger;
    .locals 1

    .line 1
    sget-object v0, Lwd/a;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static b(Ljava/lang/Iterable;)Ljava/io/FileFilter;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Ljava/io/FileFilter;",
            ">;)",
            "Ljava/io/FileFilter;"
        }
    .end annotation

    .line 1
    sget-object v0, Lwd/a;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lwd/a;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "getCombinedFileFilter(Iterable<FileFilter>)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    new-instance v2, Lwd/a$e;

    .line 15
    .line 16
    invoke-direct {v2, p0}, Lwd/a$e;-><init>(Ljava/lang/Iterable;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {v0, p0, v3, v2}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-object v2
.end method

.method public static varargs c([Ljava/io/FileFilter;)Ljava/io/FileFilter;
    .locals 4

    .line 1
    sget-object v0, Lwd/a;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lwd/a;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "getCombinedFileFilter(FileFilter[])"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-static {p0}, Lwd/a;->c([Ljava/io/FileFilter;)Ljava/io/FileFilter;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1, v3, p0}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-object p0
.end method

.method public static d()Ljava/io/FileFilter;
    .locals 4

    .line 1
    sget-object v0, Lwd/a;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lwd/a;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "getDirsFilter()"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    sget-object v2, Lwd/a;->b:Ljava/io/FileFilter;

    .line 19
    .line 20
    invoke-virtual {v0, v1, v3, v2}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    sget-object v0, Lwd/a;->b:Ljava/io/FileFilter;

    .line 24
    .line 25
    return-object v0
.end method

.method public static e(Ljava/util/regex/Pattern;)Ljava/io/FileFilter;
    .locals 4

    .line 1
    sget-object v0, Lwd/a;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lwd/a;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "getFileNamePatternFilter(Pattern)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    new-instance v2, Lwd/a$d;

    .line 15
    .line 16
    invoke-direct {v2, p0}, Lwd/a$d;-><init>(Ljava/util/regex/Pattern;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {v0, p0, v3, v2}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-object v2
.end method

.method public static f()Ljava/io/FileFilter;
    .locals 4

    .line 1
    sget-object v0, Lwd/a;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lwd/a;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "getFilesFilter()"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    sget-object v2, Lwd/a;->c:Ljava/io/FileFilter;

    .line 19
    .line 20
    invoke-virtual {v0, v1, v3, v2}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    sget-object v0, Lwd/a;->c:Ljava/io/FileFilter;

    .line 24
    .line 25
    return-object v0
.end method

.method public static g(Ljava/util/regex/Pattern;)Ljava/io/FileFilter;
    .locals 4

    .line 1
    sget-object v0, Lwd/a;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lwd/a;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "getPathPatternFilter(Pattern)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    new-instance v2, Lwd/a$c;

    .line 15
    .line 16
    invoke-direct {v2, p0}, Lwd/a$c;-><init>(Ljava/util/regex/Pattern;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {v0, p0, v3, v2}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-object v2
.end method

.method public static h(Ljava/io/File;Ljava/util/regex/Pattern;JZZ)Ljava/util/List;
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            "Ljava/util/regex/Pattern;",
            "JZZ)",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lwd/a;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lwd/a;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-static/range {p2 .. p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-static/range {p4 .. p4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-static/range {p5 .. p5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    const/4 v6, 0x5

    .line 22
    new-array v6, v6, [Ljava/lang/Object;

    .line 23
    .line 24
    const/4 v7, 0x0

    .line 25
    aput-object p0, v6, v7

    .line 26
    .line 27
    const/4 v7, 0x1

    .line 28
    aput-object p1, v6, v7

    .line 29
    .line 30
    const/4 v7, 0x2

    .line 31
    aput-object v3, v6, v7

    .line 32
    .line 33
    const/4 v3, 0x3

    .line 34
    aput-object v4, v6, v3

    .line 35
    .line 36
    const/4 v3, 0x4

    .line 37
    aput-object v5, v6, v3

    .line 38
    .line 39
    const-string v3, "selectFiles(File,Pattern,long,boolean,boolean)"

    .line 40
    .line 41
    invoke-virtual {v0, v2, v3, v6}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    new-instance v2, Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-static/range {p1 .. p1}, Lwd/a;->g(Ljava/util/regex/Pattern;)Ljava/io/FileFilter;

    .line 50
    .line 51
    .line 52
    move-result-object v9

    .line 53
    move-object v8, p0

    .line 54
    move-object v10, v2

    .line 55
    move-wide/from16 v11, p2

    .line 56
    .line 57
    move/from16 v13, p4

    .line 58
    .line 59
    move/from16 v14, p5

    .line 60
    .line 61
    invoke-static/range {v8 .. v14}, Lwd/a;->i(Ljava/io/File;Ljava/io/FileFilter;Ljava/util/List;JZZ)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v0, v1, v3, v2}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    return-object v2
.end method

.method public static i(Ljava/io/File;Ljava/io/FileFilter;Ljava/util/List;JZZ)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            "Ljava/io/FileFilter;",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;JZZ)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    move-object/from16 v9, p2

    .line 6
    .line 7
    sget-object v0, Lwd/a;->a:Ljava/util/logging/Logger;

    .line 8
    .line 9
    const-class v10, Lwd/a;

    .line 10
    .line 11
    invoke-virtual {v10}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-static/range {p3 .. p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-static/range {p5 .. p5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    invoke-static/range {p6 .. p6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    const/4 v6, 0x6

    .line 28
    new-array v6, v6, [Ljava/lang/Object;

    .line 29
    .line 30
    const/4 v7, 0x0

    .line 31
    aput-object v1, v6, v7

    .line 32
    .line 33
    const/4 v11, 0x1

    .line 34
    aput-object v8, v6, v11

    .line 35
    .line 36
    const/4 v12, 0x2

    .line 37
    aput-object v9, v6, v12

    .line 38
    .line 39
    const/4 v12, 0x3

    .line 40
    aput-object v3, v6, v12

    .line 41
    .line 42
    const/4 v3, 0x4

    .line 43
    aput-object v4, v6, v3

    .line 44
    .line 45
    const/4 v3, 0x5

    .line 46
    aput-object v5, v6, v3

    .line 47
    .line 48
    const-string v12, "selectFiles(File,FileFilter,List<File>,long,boolean,boolean)"

    .line 49
    .line 50
    invoke-virtual {v0, v2, v12, v6}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    const-wide/16 v2, 0x0

    .line 54
    .line 55
    cmp-long v4, p3, v2

    .line 56
    .line 57
    if-gez v4, :cond_0

    .line 58
    .line 59
    invoke-virtual {v10}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v0, v1, v12}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_0
    if-eqz p5, :cond_2

    .line 68
    .line 69
    :try_start_0
    invoke-interface {v8, v1}, Ljava/io/FileFilter;->accept(Ljava/io/File;)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_2

    .line 74
    .line 75
    invoke-interface {v9, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :catch_0
    move-exception v0

    .line 80
    if-eqz p6, :cond_1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    sget-object v1, Lwd/a;->a:Ljava/util/logging/Logger;

    .line 84
    .line 85
    invoke-virtual {v10}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v1, v2, v12, v0}, Ljava/util/logging/Logger;->throwing(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 90
    .line 91
    .line 92
    throw v0

    .line 93
    :cond_2
    :goto_0
    invoke-virtual/range {p0 .. p0}, Ljava/io/File;->isDirectory()Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-eqz v0, :cond_5

    .line 98
    .line 99
    :try_start_1
    invoke-virtual/range {p0 .. p0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    if-eqz v0, :cond_5

    .line 104
    .line 105
    const-wide v1, 0x7fffffffffffffffL

    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    cmp-long v3, p3, v1

    .line 111
    .line 112
    if-nez v3, :cond_3

    .line 113
    .line 114
    move-wide/from16 v13, p3

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_3
    const-wide/16 v1, 0x1

    .line 118
    .line 119
    sub-long v1, p3, v1

    .line 120
    .line 121
    move-wide v13, v1

    .line 122
    :goto_1
    array-length v15, v0

    .line 123
    :goto_2
    if-ge v7, v15, :cond_5

    .line 124
    .line 125
    aget-object v1, v0, v7

    .line 126
    .line 127
    const/4 v6, 0x1

    .line 128
    move-object/from16 v2, p1

    .line 129
    .line 130
    move-object/from16 v3, p2

    .line 131
    .line 132
    move-wide v4, v13

    .line 133
    move/from16 v16, v7

    .line 134
    .line 135
    move/from16 v7, p6

    .line 136
    .line 137
    invoke-static/range {v1 .. v7}, Lwd/a;->i(Ljava/io/File;Ljava/io/FileFilter;Ljava/util/List;JZZ)V
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_1

    .line 138
    .line 139
    .line 140
    add-int/lit8 v7, v16, 0x1

    .line 141
    .line 142
    goto :goto_2

    .line 143
    :catch_1
    move-exception v0

    .line 144
    if-eqz p6, :cond_4

    .line 145
    .line 146
    goto :goto_3

    .line 147
    :cond_4
    sget-object v1, Lwd/a;->a:Ljava/util/logging/Logger;

    .line 148
    .line 149
    invoke-virtual {v10}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    invoke-virtual {v1, v2, v12, v0}, Ljava/util/logging/Logger;->throwing(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 154
    .line 155
    .line 156
    throw v0

    .line 157
    :cond_5
    :goto_3
    sget-object v0, Lwd/a;->a:Ljava/util/logging/Logger;

    .line 158
    .line 159
    invoke-virtual {v10}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-virtual {v0, v1, v12}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    return-void
.end method
