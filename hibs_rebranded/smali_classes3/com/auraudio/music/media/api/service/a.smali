.class public final synthetic Lcom/auraudio/music/media/api/service/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RootStoragePathCallBack;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Ljava/util/concurrent/CountDownLatch;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Ljava/util/concurrent/CountDownLatch;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/media/api/service/a;->a:Ljava/util/List;

    iput-object p2, p0, Lcom/auraudio/music/media/api/service/a;->b:Ljava/util/concurrent/CountDownLatch;

    return-void
.end method


# virtual methods
.method public final callback(Ljava/util/List;Ljava/util/List;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/service/a;->a:Ljava/util/List;

    iget-object v1, p0, Lcom/auraudio/music/media/api/service/a;->b:Ljava/util/concurrent/CountDownLatch;

    invoke-static {v0, v1, p1, p2, p3}, Lcom/auraudio/music/media/api/service/FileService;->a(Ljava/util/List;Ljava/util/concurrent/CountDownLatch;Ljava/util/List;Ljava/util/List;Z)V

    return-void
.end method
