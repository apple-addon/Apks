.class Lcom/auraudio/music/dingfang/download/DownloadClient$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/dingfang/download/DownloadList$DownoadListNotifyListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/download/DownloadClient;->startDownloadClientService()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/download/DownloadClient;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/download/DownloadClient;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/download/DownloadClient$2;->this$0:Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public canStartDownload(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJZ)V
    .locals 11

    .line 1
    move-object v0, p0

    .line 2
    iget-object v1, v0, Lcom/auraudio/music/dingfang/download/DownloadClient$2;->this$0:Lcom/auraudio/music/dingfang/download/DownloadClient;

    .line 3
    .line 4
    move-object v2, p1

    .line 5
    move-object v3, p2

    .line 6
    move-object v4, p3

    .line 7
    move-object v5, p4

    .line 8
    move-object/from16 v6, p5

    .line 9
    .line 10
    move/from16 v7, p6

    .line 11
    .line 12
    move-wide/from16 v8, p7

    .line 13
    .line 14
    move/from16 v10, p9

    .line 15
    .line 16
    invoke-static/range {v1 .. v10}, Lcom/auraudio/music/dingfang/download/DownloadClient;->access$000(Lcom/auraudio/music/dingfang/download/DownloadClient;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJZ)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
