.class public final synthetic Lcom/auraudio/music/tools/e0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Landroid/util/SparseArray;

.field public final synthetic c:Lcom/auraudio/music/smartplayer/medialist/MediaList;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Landroid/util/SparseArray;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/e0;->a:Ljava/util/List;

    iput-object p2, p0, Lcom/auraudio/music/tools/e0;->b:Landroid/util/SparseArray;

    iput-object p3, p0, Lcom/auraudio/music/tools/e0;->c:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/e0;->a:Ljava/util/List;

    iget-object v1, p0, Lcom/auraudio/music/tools/e0;->b:Landroid/util/SparseArray;

    iget-object v2, p0, Lcom/auraudio/music/tools/e0;->c:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/tools/AudioOptionTool$16;->a(Ljava/util/List;Landroid/util/SparseArray;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    return-void
.end method
