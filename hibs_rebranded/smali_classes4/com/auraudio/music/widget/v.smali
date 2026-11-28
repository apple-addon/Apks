.class public final synthetic Lcom/auraudio/music/widget/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

.field public final synthetic c:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/widget/v;->a:Landroid/content/Context;

    iput-object p2, p0, Lcom/auraudio/music/widget/v;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    iput-object p3, p0, Lcom/auraudio/music/widget/v;->c:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/v;->a:Landroid/content/Context;

    iget-object v1, p0, Lcom/auraudio/music/widget/v;->b:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    iget-object v2, p0, Lcom/auraudio/music/widget/v;->c:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/widget/x;->a(Landroid/content/Context;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    return-void
.end method
