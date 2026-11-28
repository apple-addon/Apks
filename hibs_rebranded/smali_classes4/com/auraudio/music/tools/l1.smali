.class public final synthetic Lcom/auraudio/music/tools/l1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:LP6/A;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;Landroid/content/Context;LP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/tools/l1;->a:Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/tools/l1;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/tools/l1;->c:LP6/A;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/l1;->a:Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    iget-object v1, p0, Lcom/auraudio/music/tools/l1;->b:Landroid/content/Context;

    iget-object v2, p0, Lcom/auraudio/music/tools/l1;->c:LP6/A;

    invoke-static {v0, v1, v2, p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->x(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;Landroid/content/Context;LP6/A;Landroid/view/View;)V

    return-void
.end method
