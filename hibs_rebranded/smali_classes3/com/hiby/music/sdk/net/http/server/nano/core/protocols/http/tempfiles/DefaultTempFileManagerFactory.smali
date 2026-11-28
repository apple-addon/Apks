.class public Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/DefaultTempFileManagerFactory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/net/http/server/nano/core/util/IFactory;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hiby/music/sdk/net/http/server/nano/core/util/IFactory<",
        "Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFileManager;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public create()Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFileManager;
    .locals 1

    .line 2
    new-instance v0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/DefaultTempFileManager;

    invoke-direct {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/DefaultTempFileManager;-><init>()V

    return-object v0
.end method

.method public bridge synthetic create()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/DefaultTempFileManagerFactory;->create()Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFileManager;

    move-result-object v0

    return-object v0
.end method
