.class Lcom/auraudio/music/dingfang/libdownload/Downloader$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/libdownload/Downloader;->downloadTest(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/libdownload/Downloader;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/libdownload/Downloader;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownload/Downloader$3;->this$0:Lcom/auraudio/music/dingfang/libdownload/Downloader;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCancel(I)V
    .locals 0

    return-void
.end method

.method public onDownloadComplete(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public onError(ILcom/auraudio/music/dingfang/libdownload/Downloader$Error;)V
    .locals 0

    return-void
.end method

.method public onPause(I)V
    .locals 0

    return-void
.end method

.method public onProgress(Lcom/auraudio/music/dingfang/libdownload/Downloader$Progress;)V
    .locals 0

    return-void
.end method

.method public onStartOrResume(I)V
    .locals 0

    return-void
.end method
