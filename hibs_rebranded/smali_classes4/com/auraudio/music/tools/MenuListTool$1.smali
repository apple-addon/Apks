.class Lcom/auraudio/music/tools/MenuListTool$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/MenuListTool;->getLocalAudioMenuStringList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/MenuListTool;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/MenuListTool;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/MenuListTool$1;->this$0:Lcom/auraudio/music/tools/MenuListTool;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/MenuListTool$1;->val$callback:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public callback(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const-string p1, "PrivateCloud"

    .line 17
    .line 18
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    const-string p1, "AlbumArtist"

    .line 22
    .line 23
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/tools/MenuListTool$1;->this$0:Lcom/auraudio/music/tools/MenuListTool;

    .line 27
    .line 28
    iput-object v0, p1, Lcom/auraudio/music/tools/MenuListTool;->mList_LocalMenuString:Ljava/util/List;

    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/tools/MenuListTool$1;->val$callback:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;

    .line 31
    .line 32
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;->callback(Ljava/util/List;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
