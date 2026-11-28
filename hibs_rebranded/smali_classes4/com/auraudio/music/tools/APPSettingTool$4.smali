.class Lcom/auraudio/music/tools/APPSettingTool$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/APPSettingTool;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onFailed(Ljava/lang/Throwable;Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)V
    .locals 0

    return-void
.end method

.method public onSuccess(Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 2

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ln5/f;

    .line 6
    .line 7
    invoke-direct {v1, p1}, Ln5/f;-><init>(Lcom/hiby/music/sdk/MediaInfo;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
