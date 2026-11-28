.class Lcom/auraudio/music/tools/OptionMenuUtils$22$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/OptionMenuUtils$22;->onResult(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/OptionMenuUtils$22;

.field final synthetic val$list_MediaPath:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/OptionMenuUtils$22;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$22$1;->this$0:Lcom/auraudio/music/tools/OptionMenuUtils$22;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/OptionMenuUtils$22$1;->val$list_MediaPath:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v1, "tag-n debug 7-10 onClickDeletedButton() onComplete()"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$22$1;->val$list_MediaPath:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-ge v0, v1, :cond_1

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$22$1;->val$list_MediaPath:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {v1}, Lcom/auraudio/music/tools/OptionMenuUtils;->access$900(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 36
    .line 37
    const-string v1, "tag-n debug 2-1 deleteAndPlayPathAreEqual..."

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-static {}, Lcom/auraudio/music/tools/OptionMenuUtils;->access$1000()V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    :goto_1
    new-instance v0, Lcom/auraudio/music/tools/H1;

    .line 50
    .line 51
    invoke-direct {v0}, Lcom/auraudio/music/tools/H1;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$22$1;->this$0:Lcom/auraudio/music/tools/OptionMenuUtils$22;

    .line 58
    .line 59
    iget-object v0, v0, Lcom/auraudio/music/tools/OptionMenuUtils$22;->val$resultCallback:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;

    .line 60
    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;->onComplete()V

    .line 64
    .line 65
    .line 66
    :cond_2
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/tools/H1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/tools/H1;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$22$1;->this$0:Lcom/auraudio/music/tools/OptionMenuUtils$22;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/auraudio/music/tools/OptionMenuUtils$22;->val$resultCallback:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;->onError(Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onItem(Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;)V
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v1, "tag-n debug 7-10 onClickDeletedButton() onItem()"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$22$1;->this$0:Lcom/auraudio/music/tools/OptionMenuUtils$22;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/auraudio/music/tools/OptionMenuUtils$22;->val$resultCallback:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;->onItem(Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public onStart(I)V
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v1, "tag-n debug 7-10 onClickDeletedButton() onStart()"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$22$1;->this$0:Lcom/auraudio/music/tools/OptionMenuUtils$22;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/auraudio/music/tools/OptionMenuUtils$22;->val$resultCallback:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;->onStart(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
