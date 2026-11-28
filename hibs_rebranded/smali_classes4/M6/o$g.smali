.class public LM6/o$g;
.super LH4/v;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM6/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "g"
.end annotation


# static fields
.field public static final b:Ljava/lang/String; = "WaitPlayPlayerStateList"


# instance fields
.field public final synthetic a:LM6/o;


# direct methods
.method public constructor <init>(LM6/o;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/o$g;->a:LM6/o;

    .line 2
    .line 3
    invoke-direct {p0}, LH4/v;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAudioStarted(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    iget-object p1, p0, LM6/o$g;->a:LM6/o;

    .line 2
    .line 3
    invoke-static {p1}, LM6/o;->t1(LM6/o;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onError(Lcom/auraudio/music/smartplayer/player/IPlayer;I)V
    .locals 0

    .line 1
    iget-object p1, p0, LM6/o$g;->a:LM6/o;

    .line 2
    .line 3
    invoke-static {p1}, LM6/o;->t1(LM6/o;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onLyricAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "onLyricAvailable: "

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string p2, "--"

    .line 15
    .line 16
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const-string p2, "WaitPlayPlayerStateList"

    .line 31
    .line 32
    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    const/4 p2, 0x5

    .line 40
    if-ge p1, p2, :cond_0

    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    iget-object p1, p0, LM6/o$g;->a:LM6/o;

    .line 44
    .line 45
    invoke-static {p1}, LM6/o;->t1(LM6/o;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, LM6/o$g;->a:LM6/o;

    .line 49
    .line 50
    invoke-static {p1}, LM6/o;->w1(LM6/o;)Landroid/app/Activity;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    new-instance p2, LM6/o$g$a;

    .line 55
    .line 56
    invoke-direct {p2, p0, p3}, LM6/o$g$a;-><init>(LM6/o$g;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public onMetaAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    iget-object p1, p0, LM6/o$g;->a:LM6/o;

    .line 2
    .line 3
    invoke-static {p1}, LM6/o;->t1(LM6/o;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LM6/o$g;->a:LM6/o;

    .line 7
    .line 8
    invoke-static {p1}, LM6/o;->u1(LM6/o;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onPause(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    iget-object p1, p0, LM6/o$g;->a:LM6/o;

    .line 2
    .line 3
    invoke-static {p1}, LM6/o;->t1(LM6/o;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onResume(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    iget-object p1, p0, LM6/o$g;->a:LM6/o;

    .line 2
    .line 3
    invoke-static {p1}, LM6/o;->t1(LM6/o;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onStop(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    iget-object p1, p0, LM6/o$g;->a:LM6/o;

    .line 2
    .line 3
    invoke-static {p1}, LM6/o;->t1(LM6/o;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
