.class public final synthetic Lcom/auraudio/music/media/api/protocol/core/base/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;

.field public final synthetic b:Ljava/io/InputStream;

.field public final synthetic c:Ljava/io/OutputStream;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;Ljava/io/InputStream;Ljava/io/OutputStream;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/base/e;->a:Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;

    iput-object p2, p0, Lcom/auraudio/music/media/api/protocol/core/base/e;->b:Ljava/io/InputStream;

    iput-object p3, p0, Lcom/auraudio/music/media/api/protocol/core/base/e;->c:Ljava/io/OutputStream;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/e;->a:Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;

    iget-object v1, p0, Lcom/auraudio/music/media/api/protocol/core/base/e;->b:Ljava/io/InputStream;

    iget-object v2, p0, Lcom/auraudio/music/media/api/protocol/core/base/e;->c:Ljava/io/OutputStream;

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->d(Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;Ljava/io/InputStream;Ljava/io/OutputStream;)Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
