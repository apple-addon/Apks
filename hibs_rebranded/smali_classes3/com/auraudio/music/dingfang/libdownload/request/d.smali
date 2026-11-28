.class public final synthetic Lcom/auraudio/music/dingfang/libdownload/request/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/request/d;->a:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownload/request/d;->a:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    invoke-static {v0}, Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;->d(Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    return-void
.end method
