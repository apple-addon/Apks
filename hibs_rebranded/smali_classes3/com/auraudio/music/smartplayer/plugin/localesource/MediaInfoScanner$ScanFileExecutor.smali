.class Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$ScanFileExecutor;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ScanFileExecutor"
.end annotation


# instance fields
.field file:Ljava/io/File;

.field provider:Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;Ljava/io/File;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$ScanFileExecutor;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$ScanFileExecutor;->file:Ljava/io/File;

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$ScanFileExecutor;->provider:Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$ScanFileExecutor;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$ScanFileExecutor;->file:Ljava/io/File;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$ScanFileExecutor;->provider:Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;->access$000(Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;Ljava/io/File;Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method
