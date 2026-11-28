.class public final synthetic Lcom/auraudio/music/tools/X;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/X;->a:Landroid/content/Context;

    iput-object p2, p0, Lcom/auraudio/music/tools/X;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/X;->a:Landroid/content/Context;

    iget-object v1, p0, Lcom/auraudio/music/tools/X;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->u(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/view/View;)V

    return-void
.end method
