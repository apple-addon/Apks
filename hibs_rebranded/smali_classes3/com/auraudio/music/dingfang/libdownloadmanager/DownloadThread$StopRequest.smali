.class Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;
.super Ljava/lang/Throwable;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "StopRequest"
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public mFinalStatus:I

.field final synthetic this$0:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;ILjava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;->this$0:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;

    .line 2
    invoke-direct {p0, p3}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 3
    iput p2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;->mFinalStatus:I

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;ILjava/lang/String;Ljava/lang/Throwable;)V
    .locals 0

    .line 4
    iput-object p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;->this$0:Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread;

    .line 5
    invoke-direct {p0, p3, p4}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    iput p2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/DownloadThread$StopRequest;->mFinalStatus:I

    return-void
.end method
