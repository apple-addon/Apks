.class Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$2;
.super Lbe/e$c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$2;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 2
    .line 3
    invoke-direct {p0}, Lbe/e$c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onVolumeChanged()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->MUSIC_USER_TOKEN_KEY:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient$2;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 4
    .line 5
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->y(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
