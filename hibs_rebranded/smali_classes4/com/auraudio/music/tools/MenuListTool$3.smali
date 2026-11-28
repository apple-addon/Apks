.class Lcom/auraudio/music/tools/MenuListTool$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/MenuListTool;->getOnlineSourceMenuStringList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V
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
    iput-object p1, p0, Lcom/auraudio/music/tools/MenuListTool$3;->this$0:Lcom/auraudio/music/tools/MenuListTool;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/MenuListTool$3;->val$callback:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;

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
    iget-object v0, p0, Lcom/auraudio/music/tools/MenuListTool$3;->this$0:Lcom/auraudio/music/tools/MenuListTool;

    .line 2
    .line 3
    iput-object p1, v0, Lcom/auraudio/music/tools/MenuListTool;->mLIst_OnlineSourceMenuString:Ljava/util/List;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/tools/MenuListTool$3;->val$callback:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;

    .line 6
    .line 7
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;->callback(Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
