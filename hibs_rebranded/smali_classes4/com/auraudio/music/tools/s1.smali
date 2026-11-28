.class public final synthetic Lcom/auraudio/music/tools/s1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:LP6/A;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;LP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/tools/s1;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/tools/s1;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/tools/s1;->c:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/tools/s1;->d:LP6/A;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/s1;->a:Landroid/content/Context;

    iget-object v1, p0, Lcom/auraudio/music/tools/s1;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iget-object v2, p0, Lcom/auraudio/music/tools/s1;->c:Ljava/util/List;

    iget-object v3, p0, Lcom/auraudio/music/tools/s1;->d:LP6/A;

    invoke-static {v0, v1, v2, v3, p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->t(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;LP6/A;Landroid/view/View;)V

    return-void
.end method
