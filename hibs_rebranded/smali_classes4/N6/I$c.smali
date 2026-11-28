.class public LN6/I$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN6/I;->E()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/lang/Long;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LN6/I;


# direct methods
.method public constructor <init>(LN6/I;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN6/I$c;->a:LN6/I;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Long;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p0, LN6/I$c;->a:LN6/I;

    .line 2
    .line 3
    invoke-static {p1}, LN6/I;->r(LN6/I;)Lf7/k;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, LN6/I$c;->a:LN6/I;

    .line 10
    .line 11
    invoke-static {p1}, LN6/I;->s(LN6/I;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const-string v0, ""

    .line 23
    .line 24
    if-nez p1, :cond_1

    .line 25
    .line 26
    iget-object p1, p0, LN6/I$c;->a:LN6/I;

    .line 27
    .line 28
    invoke-static {p1, v0, v0}, LN6/I;->t(LN6/I;Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    iget-object v1, p0, LN6/I$c;->a:LN6/I;

    .line 33
    .line 34
    invoke-virtual {v1}, LN6/I;->u0()V

    .line 35
    .line 36
    .line 37
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlaying()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_3

    .line 46
    .line 47
    iget-object v0, p0, LN6/I$c;->a:LN6/I;

    .line 48
    .line 49
    invoke-static {v0}, LN6/I;->u(LN6/I;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    if-eq v0, p1, :cond_2

    .line 54
    .line 55
    iget-object v0, p0, LN6/I$c;->a:LN6/I;

    .line 56
    .line 57
    invoke-static {v0, p1}, LN6/I;->v(LN6/I;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 58
    .line 59
    .line 60
    invoke-static {}, LN6/S;->p()LN6/S;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iget-object v0, p0, LN6/I$c;->a:LN6/I;

    .line 65
    .line 66
    invoke-static {v0}, LN6/I;->u(LN6/I;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {p1, v0}, LN6/S;->z(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 71
    .line 72
    .line 73
    :cond_2
    iget-object p1, p0, LN6/I$c;->a:LN6/I;

    .line 74
    .line 75
    invoke-static {p1}, LN6/I;->w(LN6/I;)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_3
    iget-object p1, p0, LN6/I$c;->a:LN6/I;

    .line 80
    .line 81
    invoke-virtual {p1}, LN6/I;->N()Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-eqz p1, :cond_4

    .line 86
    .line 87
    iget-object p1, p0, LN6/I$c;->a:LN6/I;

    .line 88
    .line 89
    invoke-static {p1, v0, v0}, LN6/I;->t(LN6/I;Ljava/lang/String;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    :cond_4
    :goto_0
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Long;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN6/I$c;->a(Ljava/lang/Long;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
