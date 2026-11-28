.class Lcom/auraudio/music/tools/OptionMenuUtils$11;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/OptionMenuUtils;->showIsCoverOldPlaylistToCreateNewPlaylistDialog(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;Ljava/util/ArrayList;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$allSongPath:Ljava/util/ArrayList;

.field final synthetic val$commanDialog:LP6/A;

.field final synthetic val$m3ufile:Ljava/io/File;

.field final synthetic val$mActivity:Landroid/content/Context;


# direct methods
.method public constructor <init>(Ljava/io/File;Ljava/util/ArrayList;Landroid/content/Context;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$11;->val$m3ufile:Ljava/io/File;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/OptionMenuUtils$11;->val$allSongPath:Ljava/util/ArrayList;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/OptionMenuUtils$11;->val$mActivity:Landroid/content/Context;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/tools/OptionMenuUtils$11;->val$commanDialog:LP6/A;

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
    iget-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$11;->val$m3ufile:Ljava/io/File;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$11;->val$allSongPath:Ljava/util/ArrayList;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 14
    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v2, "tag-d  optionMenuUtils 1-18 create m3u file \uff1adelete old m3u file is success?:"

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$11;->val$mActivity:Landroid/content/Context;

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$11;->val$allSongPath:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/OptionMenuUtils;->createM3UFile(Landroid/content/Context;Ljava/util/ArrayList;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$11;->val$mActivity:Landroid/content/Context;

    .line 44
    .line 45
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->showCreateMessage(Landroid/content/Context;Z)V

    .line 46
    .line 47
    .line 48
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$11;->val$commanDialog:LP6/A;

    .line 49
    .line 50
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 51
    .line 52
    .line 53
    return-void
.end method
