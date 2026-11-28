.class Lcom/hiby/music/sdk/meta/MetaGetter$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/sdk/meta/MetaGetter;->put(Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/sdk/meta/MetaGetter;

.field final synthetic val$metaGetCallback:Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/meta/MetaGetter;Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/meta/MetaGetter$2;->this$0:Lcom/hiby/music/sdk/meta/MetaGetter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/hiby/music/sdk/meta/MetaGetter$2;->val$metaGetCallback:Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onFailed(Ljava/lang/Throwable;Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter$2;->val$metaGetCallback:Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;->onFailed(Ljava/lang/Throwable;Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public onSuccess(Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter$2;->this$0:Lcom/hiby/music/sdk/meta/MetaGetter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/hiby/music/sdk/meta/MetaGetter;->access$900(Lcom/hiby/music/sdk/meta/MetaGetter;)Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p1, Lcom/hiby/music/sdk/MediaInfo;->uri:Ljava/lang/String;

    .line 8
    .line 9
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter$2;->this$0:Lcom/hiby/music/sdk/meta/MetaGetter;

    .line 13
    .line 14
    invoke-static {v0, p1}, Lcom/hiby/music/sdk/meta/MetaGetter;->access$1002(Lcom/hiby/music/sdk/meta/MetaGetter;Lcom/hiby/music/sdk/MediaInfo;)Lcom/hiby/music/sdk/MediaInfo;

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/hiby/music/sdk/meta/MetaGetter$2;->val$metaGetCallback:Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-interface {v0, p1}, Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;->onSuccess(Lcom/hiby/music/sdk/MediaInfo;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method
