.class public final synthetic Lcom/auraudio/music/tools/a0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Lcom/auraudio/music/smartplayer/event/ComeFrom;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/a0;->a:Landroid/content/Context;

    iput-object p2, p0, Lcom/auraudio/music/tools/a0;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iput-object p3, p0, Lcom/auraudio/music/tools/a0;->c:Ljava/util/List;

    iput-object p4, p0, Lcom/auraudio/music/tools/a0;->d:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/a0;->a:Landroid/content/Context;

    iget-object v1, p0, Lcom/auraudio/music/tools/a0;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iget-object v2, p0, Lcom/auraudio/music/tools/a0;->c:Ljava/util/List;

    iget-object v3, p0, Lcom/auraudio/music/tools/a0;->d:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/tools/AudioOptionTool;->t(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    return-void
.end method
