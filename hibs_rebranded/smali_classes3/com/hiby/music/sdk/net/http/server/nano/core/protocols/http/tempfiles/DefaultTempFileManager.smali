.class public Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/DefaultTempFileManager;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFileManager;


# instance fields
.field private final tempFiles:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFile;",
            ">;"
        }
    .end annotation
.end field

.field private final tmpdir:Ljava/io/File;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/io/File;

    .line 5
    .line 6
    const-string v1, "java.io.tmpdir"

    .line 7
    .line 8
    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/DefaultTempFileManager;->tmpdir:Ljava/io/File;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 24
    .line 25
    .line 26
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/DefaultTempFileManager;->tempFiles:Ljava/util/List;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public clear()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/DefaultTempFileManager;->tempFiles:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFile;

    .line 18
    .line 19
    :try_start_0
    invoke-interface {v1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFile;->delete()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception v1

    .line 24
    sget-object v2, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->LOG:Ljava/util/logging/Logger;

    .line 25
    .line 26
    sget-object v3, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    .line 27
    .line 28
    const-string v4, "could not delete file "

    .line 29
    .line 30
    invoke-virtual {v2, v3, v4, v1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/DefaultTempFileManager;->tempFiles:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public createTempFile(Ljava/lang/String;)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFile;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/DefaultTempFile;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/DefaultTempFileManager;->tmpdir:Ljava/io/File;

    .line 4
    .line 5
    invoke-direct {p1, v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/DefaultTempFile;-><init>(Ljava/io/File;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/DefaultTempFileManager;->tempFiles:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    return-object p1
.end method
