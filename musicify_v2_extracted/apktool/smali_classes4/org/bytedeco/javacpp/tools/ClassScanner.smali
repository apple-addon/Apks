.class Lorg/bytedeco/javacpp/tools/ClassScanner;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field final classFilter:Lorg/bytedeco/javacpp/tools/ClassFilter;

.field final classes:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "Ljava/lang/Class;",
            ">;"
        }
    .end annotation
.end field

.field final loader:Lorg/bytedeco/javacpp/tools/UserClassLoader;

.field final logger:Lorg/bytedeco/javacpp/tools/Logger;


# direct methods
.method public constructor <init>(Lorg/bytedeco/javacpp/tools/Logger;Ljava/util/Collection;Lorg/bytedeco/javacpp/tools/UserClassLoader;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/bytedeco/javacpp/tools/Logger;",
            "Ljava/util/Collection<",
            "Ljava/lang/Class;",
            ">;",
            "Lorg/bytedeco/javacpp/tools/UserClassLoader;",
            ")V"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, p3, v0}, Lorg/bytedeco/javacpp/tools/ClassScanner;-><init>(Lorg/bytedeco/javacpp/tools/Logger;Ljava/util/Collection;Lorg/bytedeco/javacpp/tools/UserClassLoader;Lorg/bytedeco/javacpp/tools/ClassFilter;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/tools/Logger;Ljava/util/Collection;Lorg/bytedeco/javacpp/tools/UserClassLoader;Lorg/bytedeco/javacpp/tools/ClassFilter;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/bytedeco/javacpp/tools/Logger;",
            "Ljava/util/Collection<",
            "Ljava/lang/Class;",
            ">;",
            "Lorg/bytedeco/javacpp/tools/UserClassLoader;",
            "Lorg/bytedeco/javacpp/tools/ClassFilter;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/ClassScanner;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 4
    iput-object p2, p0, Lorg/bytedeco/javacpp/tools/ClassScanner;->classes:Ljava/util/Collection;

    .line 5
    iput-object p3, p0, Lorg/bytedeco/javacpp/tools/ClassScanner;->loader:Lorg/bytedeco/javacpp/tools/UserClassLoader;

    .line 6
    iput-object p4, p0, Lorg/bytedeco/javacpp/tools/ClassScanner;->classFilter:Lorg/bytedeco/javacpp/tools/ClassFilter;

    return-void
.end method


# virtual methods
.method public addClass(Ljava/lang/Class;)V
    .locals 1

    .line 7
    iget-object v0, p0, Lorg/bytedeco/javacpp/tools/ClassScanner;->classes:Ljava/util/Collection;

    invoke-interface {v0, p1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 8
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/ClassScanner;->classes:Ljava/util/Collection;

    invoke-interface {p0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_0
    return-void
.end method

.method public addClass(Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ClassNotFoundException;,
            Ljava/lang/NoClassDefFoundError;
        }
    .end annotation

    if-nez p1, :cond_0

    return-void

    .line 1
    :cond_0
    const-string v0, ".class"

    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    const/4 v0, 0x6

    .line 2
    invoke-static {v0, v1, p1}, LJ3/F;->c(IILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 3
    :cond_1
    iget-object v0, p0, Lorg/bytedeco/javacpp/tools/ClassScanner;->loader:Lorg/bytedeco/javacpp/tools/UserClassLoader;

    invoke-static {p1, v1, v0}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object p1

    .line 4
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/ClassScanner;->addClass(Ljava/lang/Class;)V

    return-void
.end method

.method public addClassOrPackage(Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/ClassNotFoundException;,
            Ljava/lang/NoClassDefFoundError;
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const/16 v0, 0x2f

    .line 5
    .line 6
    const/16 v1, 0x2e

    .line 7
    .line 8
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const-string v0, ".**"

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x3

    .line 22
    invoke-static {v0, v1, p1}, LJ3/F;->c(IILjava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const/4 v0, 0x1

    .line 27
    invoke-virtual {p0, p1, v0}, Lorg/bytedeco/javacpp/tools/ClassScanner;->addPackage(Ljava/lang/String;Z)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    const-string v0, ".*"

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    const/4 v0, 0x2

    .line 40
    invoke-static {v0, v1, p1}, LJ3/F;->c(IILjava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p0, p1, v1}, Lorg/bytedeco/javacpp/tools/ClassScanner;->addPackage(Ljava/lang/String;Z)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_2
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/ClassScanner;->addClass(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public addMatchingDir(Ljava/lang/String;Ljava/io/File;Ljava/lang/String;Z)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ClassNotFoundException;,
            Ljava/io/IOException;,
            Ljava/lang/NoClassDefFoundError;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-static {p2}, Ljava/util/Arrays;->sort([Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    array-length v0, p2

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v1, v0, :cond_2

    .line 11
    .line 12
    aget-object v2, p2, v1

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    invoke-static {p1}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    :goto_1
    invoke-virtual {v2}, Ljava/io/File;->isDirectory()Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_1

    .line 41
    .line 42
    const-string v4, "/"

    .line 43
    .line 44
    invoke-static {v3, v4}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {p0, v3, v2, p3, p4}, Lorg/bytedeco/javacpp/tools/ClassScanner;->addMatchingDir(Ljava/lang/String;Ljava/io/File;Ljava/lang/String;Z)V

    .line 49
    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_1
    invoke-virtual {v2}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-static {v2}, Ljava/nio/file/Files;->readAllBytes(Ljava/nio/file/Path;)[B

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {p0, v3, p3, p4, v2}, Lorg/bytedeco/javacpp/tools/ClassScanner;->addMatchingFile(Ljava/lang/String;Ljava/lang/String;Z[B)V

    .line 61
    .line 62
    .line 63
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    return-void
.end method

.method public varargs addMatchingFile(Ljava/lang/String;Ljava/lang/String;Z[B)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ClassNotFoundException;,
            Ljava/lang/NoClassDefFoundError;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    const-string v0, ".class"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    const-string v0, "-"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_3

    .line 18
    .line 19
    iget-object v0, p0, Lorg/bytedeco/javacpp/tools/ClassScanner;->classFilter:Lorg/bytedeco/javacpp/tools/ClassFilter;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-interface {v0, p1, p4}, Lorg/bytedeco/javacpp/tools/ClassFilter;->keep(Ljava/lang/String;[B)Z

    .line 24
    .line 25
    .line 26
    move-result p4

    .line 27
    if-eqz p4, :cond_3

    .line 28
    .line 29
    :cond_0
    const/16 p4, 0x2f

    .line 30
    .line 31
    if-eqz p2, :cond_2

    .line 32
    .line 33
    if-eqz p3, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result p3

    .line 39
    if-nez p3, :cond_2

    .line 40
    .line 41
    :cond_1
    invoke-virtual {p1, p4}, Ljava/lang/String;->lastIndexOf(I)I

    .line 42
    .line 43
    .line 44
    move-result p3

    .line 45
    invoke-virtual {p2, p4}, Ljava/lang/String;->lastIndexOf(I)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    invoke-static {p3, v0}, Ljava/lang/Math;->max(II)I

    .line 50
    .line 51
    .line 52
    move-result p3

    .line 53
    const/4 v0, 0x0

    .line 54
    invoke-virtual {p1, v0, p2, v0, p3}, Ljava/lang/String;->regionMatches(ILjava/lang/String;II)Z

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    if-eqz p2, :cond_3

    .line 59
    .line 60
    :cond_2
    const/16 p2, 0x2e

    .line 61
    .line 62
    invoke-virtual {p1, p4, p2}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/ClassScanner;->addClass(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :cond_3
    return-void
.end method

.method public addPackage(Ljava/lang/String;Z)V
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/ClassNotFoundException;,
            Ljava/lang/NoClassDefFoundError;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/ClassScanner;->loader:Lorg/bytedeco/javacpp/tools/UserClassLoader;

    .line 8
    .line 9
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/tools/UserClassLoader;->getPaths()[Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-lez v4, :cond_0

    .line 20
    .line 21
    new-instance v4, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const/16 v5, 0x2e

    .line 27
    .line 28
    const/16 v6, 0x2f

    .line 29
    .line 30
    invoke-virtual {v1, v5, v6}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v5, "/"

    .line 38
    .line 39
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    move-object v4, v1

    .line 48
    :goto_0
    iget-object v5, v0, Lorg/bytedeco/javacpp/tools/ClassScanner;->classes:Ljava/util/Collection;

    .line 49
    .line 50
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    array-length v6, v3

    .line 55
    const/4 v8, 0x0

    .line 56
    :goto_1
    if-ge v8, v6, :cond_7

    .line 57
    .line 58
    aget-object v9, v3, v8

    .line 59
    .line 60
    new-instance v10, Ljava/io/File;

    .line 61
    .line 62
    invoke-direct {v10, v9}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v10}, Ljava/io/File;->isDirectory()Z

    .line 66
    .line 67
    .line 68
    move-result v9

    .line 69
    if-eqz v9, :cond_1

    .line 70
    .line 71
    const/4 v9, 0x0

    .line 72
    invoke-virtual {v0, v9, v10, v4, v2}, Lorg/bytedeco/javacpp/tools/ClassScanner;->addMatchingDir(Ljava/lang/String;Ljava/io/File;Ljava/lang/String;Z)V

    .line 73
    .line 74
    .line 75
    goto :goto_7

    .line 76
    :cond_1
    new-instance v9, Ljava/util/jar/JarFile;

    .line 77
    .line 78
    invoke-direct {v9, v10}, Ljava/util/jar/JarFile;-><init>(Ljava/io/File;)V

    .line 79
    .line 80
    .line 81
    :try_start_0
    invoke-virtual {v9}, Ljava/util/jar/JarFile;->entries()Ljava/util/Enumeration;

    .line 82
    .line 83
    .line 84
    move-result-object v10

    .line 85
    :cond_2
    :goto_2
    invoke-interface {v10}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 86
    .line 87
    .line 88
    move-result v11

    .line 89
    if-eqz v11, :cond_6

    .line 90
    .line 91
    invoke-interface {v10}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v11

    .line 95
    check-cast v11, Ljava/util/jar/JarEntry;

    .line 96
    .line 97
    invoke-virtual {v11}, Ljava/util/zip/ZipEntry;->getName()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v12

    .line 101
    invoke-virtual {v11}, Ljava/util/zip/ZipEntry;->getSize()J

    .line 102
    .line 103
    .line 104
    move-result-wide v13

    .line 105
    invoke-virtual {v11}, Ljava/util/zip/ZipEntry;->getTime()J

    .line 106
    .line 107
    .line 108
    const-wide/16 v15, 0x0

    .line 109
    .line 110
    cmp-long v15, v13, v15

    .line 111
    .line 112
    if-lez v15, :cond_2

    .line 113
    .line 114
    invoke-virtual {v9, v11}, Ljava/util/jar/JarFile;->getInputStream(Ljava/util/zip/ZipEntry;)Ljava/io/InputStream;

    .line 115
    .line 116
    .line 117
    move-result-object v11
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 118
    long-to-int v13, v13

    .line 119
    :try_start_1
    new-array v14, v13, [B

    .line 120
    .line 121
    const/4 v15, 0x0

    .line 122
    :goto_3
    if-ge v15, v13, :cond_4

    .line 123
    .line 124
    sub-int v7, v13, v15

    .line 125
    .line 126
    invoke-virtual {v11, v14, v15, v7}, Ljava/io/InputStream;->read([BII)I

    .line 127
    .line 128
    .line 129
    move-result v7

    .line 130
    if-gez v7, :cond_3

    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_3
    add-int/2addr v15, v7

    .line 134
    goto :goto_3

    .line 135
    :catchall_0
    move-exception v0

    .line 136
    move-object v1, v0

    .line 137
    goto :goto_5

    .line 138
    :cond_4
    :goto_4
    invoke-virtual {v0, v12, v4, v2, v14}, Lorg/bytedeco/javacpp/tools/ClassScanner;->addMatchingFile(Ljava/lang/String;Ljava/lang/String;Z[B)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 139
    .line 140
    .line 141
    if-eqz v11, :cond_2

    .line 142
    .line 143
    :try_start_2
    invoke-virtual {v11}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 144
    .line 145
    .line 146
    goto :goto_2

    .line 147
    :catchall_1
    move-exception v0

    .line 148
    move-object v1, v0

    .line 149
    goto :goto_8

    .line 150
    :goto_5
    if-eqz v11, :cond_5

    .line 151
    .line 152
    :try_start_3
    invoke-virtual {v11}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 153
    .line 154
    .line 155
    goto :goto_6

    .line 156
    :catchall_2
    move-exception v0

    .line 157
    :try_start_4
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 158
    .line 159
    .line 160
    :cond_5
    :goto_6
    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 161
    :cond_6
    invoke-virtual {v9}, Ljava/util/zip/ZipFile;->close()V

    .line 162
    .line 163
    .line 164
    :goto_7
    add-int/lit8 v8, v8, 0x1

    .line 165
    .line 166
    goto :goto_1

    .line 167
    :goto_8
    :try_start_5
    invoke-virtual {v9}, Ljava/util/zip/ZipFile;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 168
    .line 169
    .line 170
    goto :goto_9

    .line 171
    :catchall_3
    move-exception v0

    .line 172
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 173
    .line 174
    .line 175
    :goto_9
    throw v1

    .line 176
    :cond_7
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/ClassScanner;->classes:Ljava/util/Collection;

    .line 177
    .line 178
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 179
    .line 180
    .line 181
    move-result v2

    .line 182
    if-nez v2, :cond_9

    .line 183
    .line 184
    if-eqz v1, :cond_8

    .line 185
    .line 186
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    if-nez v2, :cond_9

    .line 191
    .line 192
    :cond_8
    iget-object v0, v0, Lorg/bytedeco/javacpp/tools/ClassScanner;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 193
    .line 194
    const-string v1, "No classes found in the unnamed package"

    .line 195
    .line 196
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    :cond_9
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/ClassScanner;->classes:Ljava/util/Collection;

    .line 201
    .line 202
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 203
    .line 204
    .line 205
    move-result v2

    .line 206
    if-ne v5, v2, :cond_a

    .line 207
    .line 208
    if-eqz v1, :cond_a

    .line 209
    .line 210
    iget-object v0, v0, Lorg/bytedeco/javacpp/tools/ClassScanner;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 211
    .line 212
    const-string v2, "No classes found in package "

    .line 213
    .line 214
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    :cond_a
    return-void
.end method

.method public getClassLoader()Lorg/bytedeco/javacpp/tools/UserClassLoader;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/ClassScanner;->loader:Lorg/bytedeco/javacpp/tools/UserClassLoader;

    .line 2
    .line 3
    return-object p0
.end method

.method public getClasses()Ljava/util/Collection;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Ljava/lang/Class;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/ClassScanner;->classes:Ljava/util/Collection;

    .line 2
    .line 3
    return-object p0
.end method
