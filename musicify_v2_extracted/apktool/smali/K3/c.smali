.class public final LK3/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK3/c$a;,
        LK3/c$c;,
        LK3/c$b;
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LJ4/j1;

.field public final c:Landroid/os/Handler;

.field public final d:LK3/c$a;

.field public final e:LK3/c$c;

.field public final f:LK3/c$b;

.field public g:LW3/j;

.field public h:LK3/a;

.field public i:Landroid/media/AudioDeviceInfo;

.field public j:Lz3/f;

.field public k:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;LJ4/j1;Lz3/f;Landroid/media/AudioDeviceInfo;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, LK3/c;->a:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p2, p0, LK3/c;->b:LJ4/j1;

    .line 11
    .line 12
    iput-object p3, p0, LK3/c;->j:Lz3/f;

    .line 13
    .line 14
    iput-object p4, p0, LK3/c;->i:Landroid/media/AudioDeviceInfo;

    .line 15
    .line 16
    sget p2, LC3/d0;->a:I

    .line 17
    .line 18
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    if-eqz p2, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    :goto_0
    new-instance p3, Landroid/os/Handler;

    .line 30
    .line 31
    const/4 p4, 0x0

    .line 32
    invoke-direct {p3, p2, p4}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 33
    .line 34
    .line 35
    iput-object p3, p0, LK3/c;->c:Landroid/os/Handler;

    .line 36
    .line 37
    new-instance p2, LK3/c$a;

    .line 38
    .line 39
    invoke-direct {p2, p0}, LK3/c$a;-><init>(LK3/c;)V

    .line 40
    .line 41
    .line 42
    iput-object p2, p0, LK3/c;->d:LK3/c$a;

    .line 43
    .line 44
    new-instance p2, LK3/c$c;

    .line 45
    .line 46
    invoke-direct {p2, p0}, LK3/c$c;-><init>(LK3/c;)V

    .line 47
    .line 48
    .line 49
    iput-object p2, p0, LK3/c;->e:LK3/c$c;

    .line 50
    .line 51
    sget-object p2, LK3/a;->e:LUf/l0;

    .line 52
    .line 53
    sget-object p2, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 54
    .line 55
    const-string v0, "Amazon"

    .line 56
    .line 57
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_2

    .line 62
    .line 63
    const-string v0, "Xiaomi"

    .line 64
    .line 65
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result p2

    .line 69
    if-eqz p2, :cond_1

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_1
    move-object p2, p4

    .line 73
    goto :goto_2

    .line 74
    :cond_2
    :goto_1
    const-string p2, "external_surround_sound_enabled"

    .line 75
    .line 76
    invoke-static {p2}, Landroid/provider/Settings$Global;->getUriFor(Ljava/lang/String;)Landroid/net/Uri;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    :goto_2
    if-eqz p2, :cond_3

    .line 81
    .line 82
    new-instance p4, LK3/c$b;

    .line 83
    .line 84
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-direct {p4, p0, p3, p1, p2}, LK3/c$b;-><init>(LK3/c;Landroid/os/Handler;Landroid/content/ContentResolver;Landroid/net/Uri;)V

    .line 89
    .line 90
    .line 91
    :cond_3
    iput-object p4, p0, LK3/c;->f:LK3/c$b;

    .line 92
    .line 93
    return-void
.end method


# virtual methods
.method public final a()LUf/l0;
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x20

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    iget-object p0, p0, LK3/c;->g:LW3/j;

    .line 8
    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, LW3/j;->a:Landroid/media/Spatializer;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-boolean v1, p0, LW3/j;->b:Z

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-static {v0}, LW3/e;->a(Landroid/media/Spatializer;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object p0, p0, LW3/j;->a:Landroid/media/Spatializer;

    .line 26
    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    invoke-static {p0}, LW3/f;->a(Landroid/media/Spatializer;)Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_0

    .line 34
    .line 35
    const/16 p0, 0xfc

    .line 36
    .line 37
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-static {p0}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :cond_0
    sget-object p0, LUf/E;->b:LUf/E$b;

    .line 47
    .line 48
    sget-object p0, LUf/l0;->e:LUf/l0;

    .line 49
    .line 50
    return-object p0

    .line 51
    :cond_1
    sget-object p0, LUf/E;->b:LUf/E$b;

    .line 52
    .line 53
    sget-object p0, LUf/l0;->e:LUf/l0;

    .line 54
    .line 55
    return-object p0
.end method

.method public final b(LK3/a;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LK3/c;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LK3/c;->h:LK3/a;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, LK3/a;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iput-object p1, p0, LK3/c;->h:LK3/a;

    .line 14
    .line 15
    iget-object p0, p0, LK3/c;->b:LJ4/j1;

    .line 16
    .line 17
    iget-object p0, p0, LJ4/j1;->a:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p0, LK3/E;

    .line 20
    .line 21
    invoke-virtual {p0}, LK3/E;->g()V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, LK3/E;->h:LK3/a;

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p1, v0}, LK3/a;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    iput-object p1, p0, LK3/E;->h:LK3/a;

    .line 35
    .line 36
    iget-object p0, p0, LK3/E;->f:LC3/w;

    .line 37
    .line 38
    if-eqz p0, :cond_0

    .line 39
    .line 40
    new-instance p1, LJ3/G;

    .line 41
    .line 42
    const/4 v0, 0x2

    .line 43
    invoke-direct {p1, v0}, LJ3/G;-><init>(I)V

    .line 44
    .line 45
    .line 46
    const/4 v0, -0x1

    .line 47
    invoke-virtual {p0, v0, p1}, LC3/w;->f(ILC3/w$a;)V

    .line 48
    .line 49
    .line 50
    :cond_0
    return-void
.end method

.method public final c()V
    .locals 6

    .line 1
    invoke-virtual {p0}, LK3/c;->a()LUf/l0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LK3/c;->j:Lz3/f;

    .line 6
    .line 7
    iget-object v2, p0, LK3/c;->i:Landroid/media/AudioDeviceInfo;

    .line 8
    .line 9
    sget-object v3, LK3/a;->e:LUf/l0;

    .line 10
    .line 11
    new-instance v3, Landroid/content/IntentFilter;

    .line 12
    .line 13
    const-string v4, "android.media.action.HDMI_AUDIO_PLUG"

    .line 14
    .line 15
    invoke-direct {v3, v4}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    iget-object v5, p0, LK3/c;->a:Landroid/content/Context;

    .line 20
    .line 21
    invoke-virtual {v5, v4, v3}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v5, v3, v1, v2, v0}, LK3/a;->b(Landroid/content/Context;Landroid/content/Intent;Lz3/f;Landroid/media/AudioDeviceInfo;LUf/l0;)LK3/a;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p0, v0}, LK3/c;->b(LK3/a;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method
