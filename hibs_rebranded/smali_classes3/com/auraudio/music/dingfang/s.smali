.class public final synthetic Lcom/auraudio/music/dingfang/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/dingfang/DownloadingFragment3;

.field public final synthetic b:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/dingfang/DownloadingFragment3;Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/dingfang/s;->a:Lcom/auraudio/music/dingfang/DownloadingFragment3;

    iput-object p2, p0, Lcom/auraudio/music/dingfang/s;->b:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/s;->a:Lcom/auraudio/music/dingfang/DownloadingFragment3;

    iget-object v1, p0, Lcom/auraudio/music/dingfang/s;->b:Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;

    invoke-static {v0, v1}, Lcom/auraudio/music/dingfang/DownloadingFragment3;->t1(Lcom/auraudio/music/dingfang/DownloadingFragment3;Lcom/auraudio/music/dingfang/libdownload/request/DownloadRequest;)V

    return-void
.end method
