.class Lcom/auraudio/music/tools/OptionMenuUtils$26;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/OptionMenuUtils;->showDeleteTypeLists(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$dialog:LP6/A;

.field final synthetic val$indexes:Ljava/util/List;

.field final synthetic val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$26;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/OptionMenuUtils$26;->val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/OptionMenuUtils$26;->val$indexes:Ljava/util/List;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/tools/OptionMenuUtils$26;->val$dialog:LP6/A;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$26;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$26;->val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$26;->val$indexes:Ljava/util/List;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {p1, v0, v1, v2}, Lcom/auraudio/music/tools/AudioOptionTool;->removeFromList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Z)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$26;->val$dialog:LP6/A;

    .line 12
    .line 13
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 14
    .line 15
    .line 16
    return-void
.end method
