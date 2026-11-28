.class public final synthetic Lcom/auraudio/music/tools/B;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Landroid/widget/EditText;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Z

.field public final synthetic d:Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;

.field public final synthetic e:LP6/A;


# direct methods
.method public synthetic constructor <init>(Landroid/widget/EditText;Landroid/content/Context;ZLcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;LP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/tools/B;->a:Landroid/widget/EditText;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/tools/B;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/auraudio/music/tools/B;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/tools/B;->d:Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/auraudio/music/tools/B;->e:LP6/A;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/B;->a:Landroid/widget/EditText;

    iget-object v1, p0, Lcom/auraudio/music/tools/B;->b:Landroid/content/Context;

    iget-boolean v2, p0, Lcom/auraudio/music/tools/B;->c:Z

    iget-object v3, p0, Lcom/auraudio/music/tools/B;->d:Lcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;

    iget-object v4, p0, Lcom/auraudio/music/tools/B;->e:LP6/A;

    move-object v5, p1

    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/tools/AudioOptionTool;->r(Landroid/widget/EditText;Landroid/content/Context;ZLcom/auraudio/music/tools/AudioOptionTool$AddToPlaylistOfCreate;LP6/A;Landroid/view/View;)V

    return-void
.end method
