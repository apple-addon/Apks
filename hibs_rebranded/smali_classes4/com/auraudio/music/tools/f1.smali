.class public final synthetic Lcom/auraudio/music/tools/f1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Landroid/widget/CheckBox;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public final synthetic d:I

.field public final synthetic e:LP6/A;


# direct methods
.method public synthetic constructor <init>(Landroid/widget/CheckBox;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;ILP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/tools/f1;->a:Landroid/widget/CheckBox;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/tools/f1;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/tools/f1;->c:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    iput p4, p0, Lcom/auraudio/music/tools/f1;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lcom/auraudio/music/tools/f1;->e:LP6/A;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/f1;->a:Landroid/widget/CheckBox;

    iget-object v1, p0, Lcom/auraudio/music/tools/f1;->b:Landroid/content/Context;

    iget-object v2, p0, Lcom/auraudio/music/tools/f1;->c:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iget v3, p0, Lcom/auraudio/music/tools/f1;->d:I

    iget-object v4, p0, Lcom/auraudio/music/tools/f1;->e:LP6/A;

    move-object v5, p1

    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/tools/OptionMenuUtils;->l(Landroid/widget/CheckBox;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;ILP6/A;Landroid/view/View;)V

    return-void
.end method
