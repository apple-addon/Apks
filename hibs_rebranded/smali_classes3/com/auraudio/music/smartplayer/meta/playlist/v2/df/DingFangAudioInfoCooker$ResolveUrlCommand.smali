.class Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$ResolveUrlCommand;
.super Lcom/auraudio/music/smartplayer/meta/playlist/Command;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ResolveUrlCommand"
.end annotation


# instance fields
.field callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$ResolveUrlCallback;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$ResolveUrlCallback;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$ResolveUrlCommand;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;

    .line 2
    .line 3
    const-string p1, "resolve_url"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Command;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$ResolveUrlCommand;->callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$ResolveUrlCallback;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$ResolveUrlCommand;->callback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$ResolveUrlCallback;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$ResolveUrlCallback;->onExcute()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
