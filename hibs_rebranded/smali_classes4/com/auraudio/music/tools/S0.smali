.class public final synthetic Lcom/auraudio/music/tools/S0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Lcom/auraudio/music/tools/OptionMenuUtils$MediaPathListCallback;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/tools/OptionMenuUtils$MediaPathListCallback;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/S0;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iput-object p2, p0, Lcom/auraudio/music/tools/S0;->b:Ljava/util/List;

    iput-object p3, p0, Lcom/auraudio/music/tools/S0;->c:Lcom/auraudio/music/tools/OptionMenuUtils$MediaPathListCallback;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/S0;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iget-object v1, p0, Lcom/auraudio/music/tools/S0;->b:Ljava/util/List;

    iget-object v2, p0, Lcom/auraudio/music/tools/S0;->c:Lcom/auraudio/music/tools/OptionMenuUtils$MediaPathListCallback;

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/tools/OptionMenuUtils;->w(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/tools/OptionMenuUtils$MediaPathListCallback;)V

    return-void
.end method
