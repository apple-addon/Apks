.class public final synthetic Lcom/auraudio/music/tools/w1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

.field public final synthetic b:Z

.field public final synthetic c:Landroid/content/Context;

.field public final synthetic d:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public final synthetic e:Ljava/util/List;

.field public final synthetic f:Z

.field public final synthetic g:LP6/A;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;ZLandroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;ZLP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/tools/w1;->a:Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/auraudio/music/tools/w1;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/tools/w1;->c:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/tools/w1;->d:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/auraudio/music/tools/w1;->e:Ljava/util/List;

    .line 13
    .line 14
    iput-boolean p6, p0, Lcom/auraudio/music/tools/w1;->f:Z

    .line 15
    .line 16
    iput-object p7, p0, Lcom/auraudio/music/tools/w1;->g:LP6/A;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/w1;->a:Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    iget-boolean v1, p0, Lcom/auraudio/music/tools/w1;->b:Z

    iget-object v2, p0, Lcom/auraudio/music/tools/w1;->c:Landroid/content/Context;

    iget-object v3, p0, Lcom/auraudio/music/tools/w1;->d:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iget-object v4, p0, Lcom/auraudio/music/tools/w1;->e:Ljava/util/List;

    iget-boolean v5, p0, Lcom/auraudio/music/tools/w1;->f:Z

    iget-object v6, p0, Lcom/auraudio/music/tools/w1;->g:LP6/A;

    move-object v7, p1

    invoke-static/range {v0 .. v7}, Lcom/auraudio/music/tools/OptionMenuUtils;->A(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;ZLandroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;ZLP6/A;Landroid/view/View;)V

    return-void
.end method
