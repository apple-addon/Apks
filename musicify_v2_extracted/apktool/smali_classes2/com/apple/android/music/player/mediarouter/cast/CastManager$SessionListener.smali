.class public final Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lce/k;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "SessionListener"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lce/k<",
        "Lce/e;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u000c\u0008\u0086\u0004\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001b\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001f\u0010\r\u001a\u00020\u000c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u000c2\u0006\u0010\n\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u000c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u000c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u000c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u000eJ\u001f\u0010\u001b\u001a\u00020\u000c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u000c2\u0006\u0010\n\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u0010J\u001f\u0010\u001d\u001a\u00020\u000c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u000e\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;",
        "Lce/k;",
        "Lce/e;",
        "<init>",
        "(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)V",
        "",
        "reason",
        "",
        "reasonString",
        "(Ljava/lang/Integer;)Ljava/lang/String;",
        "session",
        "error",
        "",
        "onSessionEnded",
        "(Lce/e;I)V",
        "onSessionEnding",
        "(Lce/e;)V",
        "onSessionResumeFailed",
        "",
        "wasSuspended",
        "onSessionResumed",
        "(Lce/e;Z)V",
        "sesionId",
        "onSessionResuming",
        "(Lce/e;Ljava/lang/String;)V",
        "onSessionStartFailed",
        "sessionId",
        "onSessionStarted",
        "onSessionStarting",
        "onSessionSuspended",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final reasonString(Ljava/lang/Integer;)Ljava/lang/String;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    if-nez p0, :cond_1

    .line 9
    .line 10
    const-string p0, "UNKNOWN_REASON"

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_1
    :goto_0
    if-nez p1, :cond_2

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    const/4 v0, 0x1

    .line 21
    if-ne p0, v0, :cond_3

    .line 22
    .line 23
    const-string p0, "CAST_INTERNAL_ERROR"

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_3
    :goto_1
    if-nez p1, :cond_4

    .line 27
    .line 28
    goto :goto_2

    .line 29
    :cond_4
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    const/4 v0, 0x2

    .line 34
    if-ne p0, v0, :cond_5

    .line 35
    .line 36
    const-string p0, "CASTING_STOPPED"

    .line 37
    .line 38
    return-object p0

    .line 39
    :cond_5
    :goto_2
    if-nez p1, :cond_6

    .line 40
    .line 41
    goto :goto_3

    .line 42
    :cond_6
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    const/4 v0, 0x3

    .line 47
    if-ne p0, v0, :cond_7

    .line 48
    .line 49
    const-string p0, "RECEIVER_APP_NOT_RUNNING"

    .line 50
    .line 51
    return-object p0

    .line 52
    :cond_7
    :goto_3
    if-nez p1, :cond_8

    .line 53
    .line 54
    goto :goto_4

    .line 55
    :cond_8
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    const/4 v0, 0x4

    .line 60
    if-ne p0, v0, :cond_9

    .line 61
    .line 62
    const-string p0, "SESSION_START_FAILED"

    .line 63
    .line 64
    return-object p0

    .line 65
    :cond_9
    :goto_4
    if-nez p1, :cond_a

    .line 66
    .line 67
    goto :goto_5

    .line 68
    :cond_a
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    const/4 v0, 0x5

    .line 73
    if-ne p0, v0, :cond_b

    .line 74
    .line 75
    const-string p0, "SESSION_RESUME_FAILED"

    .line 76
    .line 77
    return-object p0

    .line 78
    :cond_b
    :goto_5
    if-nez p1, :cond_c

    .line 79
    .line 80
    goto :goto_6

    .line 81
    :cond_c
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    const/4 v0, 0x6

    .line 86
    if-ne p0, v0, :cond_d

    .line 87
    .line 88
    const-string p0, "CAST_SOCKET_ERROR"

    .line 89
    .line 90
    return-object p0

    .line 91
    :cond_d
    :goto_6
    if-nez p1, :cond_e

    .line 92
    .line 93
    goto :goto_7

    .line 94
    :cond_e
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    const/4 v0, 0x7

    .line 99
    if-ne p0, v0, :cond_f

    .line 100
    .line 101
    const-string p0, "CAST_TIMEOUT"

    .line 102
    .line 103
    return-object p0

    .line 104
    :cond_f
    :goto_7
    if-nez p1, :cond_10

    .line 105
    .line 106
    goto :goto_8

    .line 107
    :cond_10
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 108
    .line 109
    .line 110
    move-result p0

    .line 111
    const/16 v0, 0x8

    .line 112
    .line 113
    if-ne p0, v0, :cond_11

    .line 114
    .line 115
    const-string p0, "NETWORK_ERROR"

    .line 116
    .line 117
    return-object p0

    .line 118
    :cond_11
    :goto_8
    if-nez p1, :cond_12

    .line 119
    .line 120
    goto :goto_9

    .line 121
    :cond_12
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 122
    .line 123
    .line 124
    move-result p0

    .line 125
    const/16 v0, 0x9

    .line 126
    .line 127
    if-ne p0, v0, :cond_13

    .line 128
    .line 129
    const-string p0, "CASTING_ROUTE_CHANGED"

    .line 130
    .line 131
    return-object p0

    .line 132
    :cond_13
    :goto_9
    if-nez p1, :cond_14

    .line 133
    .line 134
    goto :goto_a

    .line 135
    :cond_14
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 136
    .line 137
    .line 138
    move-result p0

    .line 139
    const/16 v0, 0xa

    .line 140
    .line 141
    if-ne p0, v0, :cond_15

    .line 142
    .line 143
    const-string p0, "APPLICATION_LAUNCH_ERROR"

    .line 144
    .line 145
    return-object p0

    .line 146
    :cond_15
    :goto_a
    if-nez p1, :cond_16

    .line 147
    .line 148
    goto :goto_b

    .line 149
    :cond_16
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 150
    .line 151
    .line 152
    move-result p0

    .line 153
    const/16 p1, 0xb

    .line 154
    .line 155
    if-ne p0, p1, :cond_17

    .line 156
    .line 157
    const-string p0, "CAST_CANCELLED"

    .line 158
    .line 159
    return-object p0

    .line 160
    :cond_17
    :goto_b
    const/4 p0, 0x0

    .line 161
    return-object p0
.end method


# virtual methods
.method public onSessionEnded(Lce/e;I)V
    .locals 1

    const-string v0, "session"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    invoke-static {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getCastContext$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Lce/b;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0, p2}, Lce/b;->a(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-direct {p0, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->reasonString(Ljava/lang/Integer;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 3
    :cond_1
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 4
    iget-object p2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    invoke-static {p2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getCastListener$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Lbe/e$c;

    move-result-object p2

    invoke-virtual {p1, p2}, Lce/e;->m(Lbe/e$c;)V

    .line 5
    invoke-virtual {p1}, Lce/e;->k()Lde/h;

    move-result-object p1

    if-eqz p1, :cond_2

    iget-object p2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    invoke-static {p2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getRemoteMediaClientCallback$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Lcom/apple/android/music/player/mediarouter/cast/CastManager$RemoteMediaClientCallback;

    move-result-object p2

    .line 6
    const-string v0, "Must be called from the main thread."

    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    if-eqz p2, :cond_2

    iget-object p1, p1, Lde/h;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 7
    invoke-virtual {p1, p2}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 8
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getConnectionState$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)LQj/j0;

    move-result-object p0

    sget-object p1, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnected;->INSTANCE:Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnected;

    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic onSessionEnded(Lce/i;I)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->onSessionEnded(Lce/e;I)V

    return-void
.end method

.method public onSessionEnding(Lce/e;)V
    .locals 1

    const-string v0, "session"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getConnectionState$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)LQj/j0;

    move-result-object p0

    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnecting;

    invoke-direct {v0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnecting;-><init>(Lce/e;)V

    invoke-interface {p0, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic onSessionEnding(Lce/i;)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->onSessionEnding(Lce/e;)V

    return-void
.end method

.method public onSessionResumeFailed(Lce/e;I)V
    .locals 1

    const-string v0, "session"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    invoke-static {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getCastContext$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Lce/b;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1, p2}, Lce/b;->a(I)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->reasonString(Ljava/lang/Integer;)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_1

    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 3
    :cond_1
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 4
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getConnectionState$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)LQj/j0;

    move-result-object p0

    sget-object p1, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnected;->INSTANCE:Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnected;

    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic onSessionResumeFailed(Lce/i;I)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->onSessionResumeFailed(Lce/e;I)V

    return-void
.end method

.method public onSessionResumed(Lce/e;Z)V
    .locals 1

    const-string p2, "session"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 3
    invoke-virtual {p1}, Lce/e;->k()Lde/h;

    move-result-object p2

    if-eqz p2, :cond_0

    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    invoke-static {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getRemoteMediaClientCallback$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Lcom/apple/android/music/player/mediarouter/cast/CastManager$RemoteMediaClientCallback;

    move-result-object v0

    invoke-virtual {p2, v0}, Lde/h;->t(Lde/h$a;)V

    .line 4
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getConnectionState$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)LQj/j0;

    move-result-object p0

    new-instance p2, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connected;

    invoke-direct {p2, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connected;-><init>(Lce/e;)V

    invoke-interface {p0, p2}, LQj/j0;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic onSessionResumed(Lce/i;Z)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->onSessionResumed(Lce/e;Z)V

    return-void
.end method

.method public onSessionResuming(Lce/e;Ljava/lang/String;)V
    .locals 1

    const-string v0, "session"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sesionId"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getConnectionState$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)LQj/j0;

    move-result-object p0

    new-instance p2, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connecting;

    invoke-direct {p2, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connecting;-><init>(Lce/e;)V

    invoke-interface {p0, p2}, LQj/j0;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic onSessionResuming(Lce/i;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->onSessionResuming(Lce/e;Ljava/lang/String;)V

    return-void
.end method

.method public onSessionStartFailed(Lce/e;I)V
    .locals 1

    const-string v0, "session"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    invoke-static {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getCastContext$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Lce/b;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1, p2}, Lce/b;->a(I)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->reasonString(Ljava/lang/Integer;)Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_1

    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 3
    :cond_1
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 4
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getConnectionState$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)LQj/j0;

    move-result-object p0

    sget-object p1, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnected;->INSTANCE:Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnected;

    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic onSessionStartFailed(Lce/i;I)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->onSessionStartFailed(Lce/e;I)V

    return-void
.end method

.method public onSessionStarted(Lce/e;Ljava/lang/String;)V
    .locals 1

    const-string v0, "session"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sessionId"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 3
    iget-object p2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    invoke-static {p2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getCastListener$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Lbe/e$c;

    move-result-object p2

    .line 4
    const-string v0, "Must be called from the main thread."

    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    if-eqz p2, :cond_0

    iget-object v0, p1, Lce/e;->d:Ljava/util/HashSet;

    .line 5
    invoke-virtual {v0, p2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 6
    :cond_0
    invoke-virtual {p1}, Lce/e;->k()Lde/h;

    move-result-object p2

    if-eqz p2, :cond_1

    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    invoke-static {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getRemoteMediaClientCallback$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Lcom/apple/android/music/player/mediarouter/cast/CastManager$RemoteMediaClientCallback;

    move-result-object v0

    invoke-virtual {p2, v0}, Lde/h;->t(Lde/h$a;)V

    .line 7
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getConnectionState$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)LQj/j0;

    move-result-object p0

    new-instance p2, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connected;

    invoke-direct {p2, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connected;-><init>(Lce/e;)V

    invoke-interface {p0, p2}, LQj/j0;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic onSessionStarted(Lce/i;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->onSessionStarted(Lce/e;Ljava/lang/String;)V

    return-void
.end method

.method public onSessionStarting(Lce/e;)V
    .locals 1

    const-string v0, "session"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getConnectionState$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)LQj/j0;

    move-result-object p0

    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connecting;

    invoke-direct {v0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connecting;-><init>(Lce/e;)V

    invoke-interface {p0, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic onSessionStarting(Lce/i;)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->onSessionStarting(Lce/e;)V

    return-void
.end method

.method public onSessionSuspended(Lce/e;I)V
    .locals 1

    const-string v0, "session"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-direct {p0, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->reasonString(Ljava/lang/Integer;)Ljava/lang/String;

    .line 3
    invoke-virtual {p1}, Lce/e;->k()Lde/h;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    invoke-static {p2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getRemoteMediaClientCallback$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Lcom/apple/android/music/player/mediarouter/cast/CastManager$RemoteMediaClientCallback;

    move-result-object p2

    .line 4
    const-string v0, "Must be called from the main thread."

    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    if-eqz p2, :cond_0

    iget-object p1, p1, Lde/h;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 5
    invoke-virtual {p1, p2}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 6
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getConnectionState$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)LQj/j0;

    move-result-object p0

    sget-object p1, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnected;->INSTANCE:Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnected;

    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic onSessionSuspended(Lce/i;I)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->onSessionSuspended(Lce/e;I)V

    return-void
.end method
