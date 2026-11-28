.class public final synthetic Lcom/auraudio/music/media/api/protocol/core/base/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;

.field public final synthetic b:[B

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;[BII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/base/b;->a:Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;

    iput-object p2, p0, Lcom/auraudio/music/media/api/protocol/core/base/b;->b:[B

    iput p3, p0, Lcom/auraudio/music/media/api/protocol/core/base/b;->c:I

    iput p4, p0, Lcom/auraudio/music/media/api/protocol/core/base/b;->d:I

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/base/b;->a:Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;

    iget-object v1, p0, Lcom/auraudio/music/media/api/protocol/core/base/b;->b:[B

    iget v2, p0, Lcom/auraudio/music/media/api/protocol/core/base/b;->c:I

    iget v3, p0, Lcom/auraudio/music/media/api/protocol/core/base/b;->d:I

    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;->e(Lcom/auraudio/music/media/api/protocol/core/base/BaseSerialWorker;[BII)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
