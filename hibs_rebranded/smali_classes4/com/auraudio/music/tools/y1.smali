.class public final synthetic Lcom/auraudio/music/tools/y1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Z

.field public final synthetic g:LP6/A;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;IIZLP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/tools/y1;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/tools/y1;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/tools/y1;->c:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    iput p4, p0, Lcom/auraudio/music/tools/y1;->d:I

    .line 11
    .line 12
    iput p5, p0, Lcom/auraudio/music/tools/y1;->e:I

    .line 13
    .line 14
    iput-boolean p6, p0, Lcom/auraudio/music/tools/y1;->f:Z

    .line 15
    .line 16
    iput-object p7, p0, Lcom/auraudio/music/tools/y1;->g:LP6/A;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 13

    .line 1
    move-object v0, p0

    iget-object v1, v0, Lcom/auraudio/music/tools/y1;->a:Ljava/util/List;

    iget-object v2, v0, Lcom/auraudio/music/tools/y1;->b:Landroid/content/Context;

    iget-object v3, v0, Lcom/auraudio/music/tools/y1;->c:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iget v4, v0, Lcom/auraudio/music/tools/y1;->d:I

    iget v5, v0, Lcom/auraudio/music/tools/y1;->e:I

    iget-boolean v6, v0, Lcom/auraudio/music/tools/y1;->f:Z

    iget-object v7, v0, Lcom/auraudio/music/tools/y1;->g:LP6/A;

    move-object v8, p1

    move-object v9, p2

    move/from16 v10, p3

    move-wide/from16 v11, p4

    invoke-static/range {v1 .. v12}, Lcom/auraudio/music/tools/OptionMenuUtils;->u(Ljava/util/List;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;IIZLP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    return-void
.end method
