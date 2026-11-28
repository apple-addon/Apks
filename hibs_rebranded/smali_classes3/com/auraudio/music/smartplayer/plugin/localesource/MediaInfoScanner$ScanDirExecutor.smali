.class Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$ScanDirExecutor;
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
    name = "ScanDirExecutor"
.end annotation


# instance fields
.field file:Ljava/io/File;

.field provider:Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;Ljava/io/File;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$ScanDirExecutor;->this$0:Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$ScanDirExecutor;->file:Ljava/io/File;

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/plugin/localesource/MediaInfoScanner$ScanDirExecutor;->provider:Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public run()V
    .locals 0

    return-void
.end method
