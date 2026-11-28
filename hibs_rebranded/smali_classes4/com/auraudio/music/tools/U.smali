.class public final synthetic Lcom/auraudio/music/tools/U;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Z

.field public final synthetic c:Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;

.field public final synthetic d:Landroid/content/Context;

.field public final synthetic e:LP6/A;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;ZLcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;Landroid/content/Context;LP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/tools/U;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/auraudio/music/tools/U;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/tools/U;->c:Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/tools/U;->d:Landroid/content/Context;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/auraudio/music/tools/U;->e:LP6/A;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/U;->a:Ljava/lang/String;

    iget-boolean v1, p0, Lcom/auraudio/music/tools/U;->b:Z

    iget-object v2, p0, Lcom/auraudio/music/tools/U;->c:Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;

    iget-object v3, p0, Lcom/auraudio/music/tools/U;->d:Landroid/content/Context;

    iget-object v4, p0, Lcom/auraudio/music/tools/U;->e:LP6/A;

    invoke-static {v0, v1, v2, v3, v4}, Lcom/auraudio/music/tools/AudioOptionTool;->s(Ljava/lang/String;ZLcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;Landroid/content/Context;LP6/A;)V

    return-void
.end method
