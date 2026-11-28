.class Lcom/auraudio/music/soundeffect/ServerConfigManager$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/soundeffect/ServerConfigManager;->savePluginConfigToServer(Ljava/lang/String;Ljava/lang/Object;Lcom/auraudio/music/smartplayer/user/Callback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/soundeffect/ServerConfigManager;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/user/Callback;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/soundeffect/ServerConfigManager;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/soundeffect/ServerConfigManager$1;->this$0:Lcom/auraudio/music/soundeffect/ServerConfigManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/soundeffect/ServerConfigManager$1;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/soundeffect/ServerConfigManager$1;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/soundeffect/ServerConfigManager$1;->onSuccess(Ljava/lang/String;)V

    return-void
.end method

.method public onSuccess(Ljava/lang/String;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/soundeffect/ServerConfigManager$1;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method
