.class public Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/libdownload/Downloader;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Response"
.end annotation


# instance fields
.field private error:Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;

.field private isCancelled:Z

.field private isPaused:Z

.field private isSuccessful:Z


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
.method public getError()Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->error:Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;

    .line 2
    .line 3
    return-object v0
.end method

.method public isCancelled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->isCancelled:Z

    .line 2
    .line 3
    return v0
.end method

.method public isPaused()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->isPaused:Z

    .line 2
    .line 3
    return v0
.end method

.method public isSuccessful()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->isSuccessful:Z

    .line 2
    .line 3
    return v0
.end method

.method public setCancelled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->isCancelled:Z

    .line 2
    .line 3
    return-void
.end method

.method public setError(Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->error:Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;

    .line 2
    .line 3
    return-void
.end method

.method public setPaused(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->isPaused:Z

    .line 2
    .line 3
    return-void
.end method

.method public setSuccessful(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$Response;->isSuccessful:Z

    .line 2
    .line 3
    return-void
.end method
