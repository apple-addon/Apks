.class public LX4/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX4/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LX4/a$b;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LX4/a$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LX4/a;-><init>()V

    return-void
.end method

.method public static d()LX4/a;
    .locals 1

    .line 1
    invoke-static {}, LX4/a$b;->a()LX4/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public a(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/database/entity/local/AudioModel;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/local/AudioModel;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, v0, Lcom/auraudio/music/database/entity/local/AudioModel;->uri:Ljava/lang/String;

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    :try_start_0
    invoke-static {}, La5/d;->c()La5/d;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1, v0}, La5/d;->f(Lcom/auraudio/music/database/entity/local/AudioModel;)Lcom/auraudio/music/database/entity/local/AudioModel;

    .line 14
    .line 15
    .line 16
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    move-object v0, p1

    .line 23
    :goto_0
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object v0, v0, Lcom/auraudio/music/database/entity/local/AudioModel;->metaEncoding:Ljava/lang/String;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_0
    return-object p1
.end method

.method public b(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/database/entity/local/AudioModel;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/local/AudioModel;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, ".lrc"

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object p1, v0, Lcom/auraudio/music/database/entity/local/AudioModel;->lrcUri:Ljava/lang/String;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iput-object p1, v0, Lcom/auraudio/music/database/entity/local/AudioModel;->uri:Ljava/lang/String;

    .line 18
    .line 19
    :goto_0
    const/4 p1, 0x0

    .line 20
    :try_start_0
    invoke-static {}, La5/d;->c()La5/d;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1, v0}, La5/d;->f(Lcom/auraudio/music/database/entity/local/AudioModel;)Lcom/auraudio/music/database/entity/local/AudioModel;

    .line 25
    .line 26
    .line 27
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    goto :goto_1

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    move-object v0, p1

    .line 34
    :goto_1
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iget-object v0, v0, Lcom/auraudio/music/database/entity/local/AudioModel;->lrcEncoding:Ljava/lang/String;

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    return-object v0

    .line 41
    :cond_1
    return-object p1
.end method

.method public final c(Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .line 1
    invoke-virtual {p0, p1}, LX4/a;->e(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    :try_start_0
    new-instance v0, Ljava/io/FileInputStream;

    .line 10
    .line 11
    invoke-direct {v0, p1}, Ljava/io/FileInputStream;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance v2, Lorg/mozilla/universalchardet/UniversalDetector;

    .line 15
    .line 16
    invoke-direct {v2, v1}, Lorg/mozilla/universalchardet/UniversalDetector;-><init>(Lorg/mozilla/universalchardet/CharsetListener;)V

    .line 17
    .line 18
    .line 19
    const/16 v3, 0x400

    .line 20
    .line 21
    new-array v3, v3, [B

    .line 22
    .line 23
    :goto_0
    invoke-virtual {v0, v3}, Ljava/io/FileInputStream;->read([B)I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-lez v4, :cond_1

    .line 28
    .line 29
    invoke-virtual {v2}, Lorg/mozilla/universalchardet/UniversalDetector;->isDone()Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    if-nez v5, :cond_1

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    invoke-virtual {v2, v3, v5, v4}, Lorg/mozilla/universalchardet/UniversalDetector;->handleData([BII)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    invoke-virtual {v2}, Lorg/mozilla/universalchardet/UniversalDetector;->dataEnd()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2}, Lorg/mozilla/universalchardet/UniversalDetector;->getDetectedCharset()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-nez v0, :cond_2

    .line 50
    .line 51
    invoke-static {}, Lxd/a;->f()Lxd/a;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0, p1}, Lxd/a;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    :cond_2
    return-object v0

    .line 60
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    return-object v1
.end method

.method public final e(Ljava/lang/String;)Z
    .locals 1

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    xor-int/lit8 p1, p1, 0x1

    .line 11
    .line 12
    return p1
.end method
