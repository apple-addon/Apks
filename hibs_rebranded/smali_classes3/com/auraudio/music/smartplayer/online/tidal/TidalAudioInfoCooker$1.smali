.class Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker;->cookAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/a<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

.field final synthetic val$info:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker$1;->this$0:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker$1;->val$info:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker$1;->val$info:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/16 v2, -0xb

    .line 7
    .line 8
    invoke-interface {p1, v2, v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onSuccess(Ljava/lang/Boolean;)V
    .locals 2

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker$1;->this$0:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker$1;->val$callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker$1;->val$info:Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    invoke-static {p1, v0, v1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker;->access$000(Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;)V

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfoCooker$1;->onSuccess(Ljava/lang/Boolean;)V

    return-void
.end method
