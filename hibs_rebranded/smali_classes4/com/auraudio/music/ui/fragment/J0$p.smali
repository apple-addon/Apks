.class public Lcom/auraudio/music/ui/fragment/J0$p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/widgets/CircularSeekBar$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/J0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "p"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/J0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/J0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$p;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/ui/widgets/CircularSeekBar;IZ)V
    .locals 2

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$p;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->M1(Lcom/auraudio/music/ui/fragment/J0;)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    int-to-long p2, p2

    .line 11
    mul-long v0, v0, p2

    .line 12
    .line 13
    const-wide/16 p2, 0x3e8

    .line 14
    .line 15
    div-long/2addr v0, p2

    .line 16
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/ui/fragment/J0;->i2(Lcom/auraudio/music/ui/fragment/J0;J)J

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$p;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->h2(Lcom/auraudio/music/ui/fragment/J0;)J

    .line 22
    .line 23
    .line 24
    move-result-wide p2

    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0$p;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/J0;->W1(Lcom/auraudio/music/ui/fragment/J0;)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    int-to-long v0, v0

    .line 32
    add-long/2addr p2, v0

    .line 33
    iput-wide p2, p1, Lcom/auraudio/music/ui/fragment/J0;->z:J

    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$p;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->z1(Lcom/auraudio/music/ui/fragment/J0;)Lcom/auraudio/music/ui/widgets/CircularSeekBar;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/J0$p;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 42
    .line 43
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/J0;->h2(Lcom/auraudio/music/ui/fragment/J0;)J

    .line 44
    .line 45
    .line 46
    move-result-wide p2

    .line 47
    invoke-static {p2, p3}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    iget-object p3, p0, Lcom/auraudio/music/ui/fragment/J0$p;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 52
    .line 53
    invoke-static {p3}, Lcom/auraudio/music/ui/fragment/J0;->O1(Lcom/auraudio/music/ui/fragment/J0;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p3

    .line 57
    invoke-virtual {p1, p2, p3}, Lcom/auraudio/music/ui/widgets/CircularSeekBar;->m(Ljava/lang/String;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$p;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 61
    .line 62
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->X1(Lcom/auraudio/music/ui/fragment/J0;)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-nez p1, :cond_1

    .line 67
    .line 68
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$p;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 69
    .line 70
    const-wide/16 p2, -0x1

    .line 71
    .line 72
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/ui/fragment/J0;->i2(Lcom/auraudio/music/ui/fragment/J0;J)J

    .line 73
    .line 74
    .line 75
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$p;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 76
    .line 77
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->G1(Lcom/auraudio/music/ui/fragment/J0;)Lcom/auraudio/music/ui/lyric/b;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/J0$p;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 82
    .line 83
    iget-wide p2, p2, Lcom/auraudio/music/ui/fragment/J0;->z:J

    .line 84
    .line 85
    long-to-int p3, p2

    .line 86
    invoke-virtual {p1, p3}, Lcom/auraudio/music/ui/lyric/b;->w0(I)V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public b(Lcom/auraudio/music/ui/widgets/CircularSeekBar;)V
    .locals 7

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isPlaying()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/4 v0, 0x1

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$p;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 13
    .line 14
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/J0;->g2(Lcom/auraudio/music/ui/fragment/J0;Z)Z

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$p;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->h2(Lcom/auraudio/music/ui/fragment/J0;)J

    .line 20
    .line 21
    .line 22
    move-result-wide v1

    .line 23
    const-wide/16 v3, -0x1

    .line 24
    .line 25
    cmp-long p1, v1, v3

    .line 26
    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/J0$p;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 34
    .line 35
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/J0;->W1(Lcom/auraudio/music/ui/fragment/J0;)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    int-to-long v1, v1

    .line 40
    iget-object v5, p0, Lcom/auraudio/music/ui/fragment/J0$p;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 41
    .line 42
    invoke-static {v5}, Lcom/auraudio/music/ui/fragment/J0;->h2(Lcom/auraudio/music/ui/fragment/J0;)J

    .line 43
    .line 44
    .line 45
    move-result-wide v5

    .line 46
    add-long/2addr v1, v5

    .line 47
    long-to-int v2, v1

    .line 48
    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->seek(I)V

    .line 49
    .line 50
    .line 51
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$p;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 52
    .line 53
    invoke-static {p1, v3, v4}, Lcom/auraudio/music/ui/fragment/J0;->i2(Lcom/auraudio/music/ui/fragment/J0;J)J

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$p;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    invoke-static {p1, v1}, Lcom/auraudio/music/ui/fragment/J0;->Z1(Lcom/auraudio/music/ui/fragment/J0;Z)Z

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$p;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 63
    .line 64
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1, v0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/J0$p;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 73
    .line 74
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    const-wide/16 v1, 0x1f4

    .line 79
    .line 80
    invoke-virtual {v0, p1, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public c(Lcom/auraudio/music/ui/widgets/CircularSeekBar;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$p;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 2
    .line 3
    const-wide/16 v0, 0x0

    .line 4
    .line 5
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/ui/fragment/J0;->a2(Lcom/auraudio/music/ui/fragment/J0;J)J

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$p;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/J0;->Z1(Lcom/auraudio/music/ui/fragment/J0;Z)Z

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/J0$p;->a:Lcom/auraudio/music/ui/fragment/J0;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/J0;->s1(Lcom/auraudio/music/ui/fragment/J0;)Landroid/os/Handler;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
