.class public final LY9/m;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.player.mediaremote.WranglerPlayerController"
    f = "WranglerPlayerController.kt"
    l = {
        0x19f,
        0x1bf,
        0x1c5,
        0x1ca
    }
    m = "fetchRemoteQueueAndResolveDependencies"
.end annotation


# instance fields
.field public a:LY9/f;

.field public b:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

.field public c:Lcom/apple/android/music/remoteclient/generated/PlayerClientParticipantsUpdateMessageProtobuf;

.field public d:Ljava/util/List;

.field public e:Ljava/util/Map;

.field public f:Ljava/util/Map;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LY9/f;

.field public j:I


# direct methods
.method public constructor <init>(LY9/f;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY9/m;->h:LY9/f;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, LY9/m;->g:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LY9/m;->j:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LY9/m;->j:I

    .line 9
    .line 10
    iget-object p1, p0, LY9/m;->h:LY9/f;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, LY9/f;->d(ILgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
