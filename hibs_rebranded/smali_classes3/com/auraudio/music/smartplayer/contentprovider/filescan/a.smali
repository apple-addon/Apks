.class public final synthetic Lcom/auraudio/music/smartplayer/contentprovider/filescan/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/a;->a:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    iput-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/a;->b:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;

    iput-boolean p3, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/a;->c:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/a;->a:Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/a;->b:Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;

    iget-boolean v2, p0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/a;->c:Z

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->a(Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;Z)V

    return-void
.end method
