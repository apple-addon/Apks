.class public final synthetic Lcom/auraudio/music/dingfang/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/dingfang/DownloadingFragment3$3;

.field public final synthetic b:I

.field public final synthetic c:Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/dingfang/DownloadingFragment3$3;ILcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/dingfang/t;->a:Lcom/auraudio/music/dingfang/DownloadingFragment3$3;

    iput p2, p0, Lcom/auraudio/music/dingfang/t;->b:I

    iput-object p3, p0, Lcom/auraudio/music/dingfang/t;->c:Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/t;->a:Lcom/auraudio/music/dingfang/DownloadingFragment3$3;

    iget v1, p0, Lcom/auraudio/music/dingfang/t;->b:I

    iget-object v2, p0, Lcom/auraudio/music/dingfang/t;->c:Lcom/auraudio/music/dingfang/libdownload/Downloader$Error;

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/dingfang/DownloadingFragment3$3;->b(Lcom/auraudio/music/dingfang/DownloadingFragment3$3;ILcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V

    return-void
.end method
