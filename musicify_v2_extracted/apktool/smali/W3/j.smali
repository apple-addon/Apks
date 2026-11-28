.class public final LW3/j;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Landroid/media/Spatializer;

.field public final b:Z

.field public final c:Landroid/os/Handler;

.field public final d:LW3/j$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/Runnable;Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    move-object p1, v0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-static {p1}, LA3/j;->a(Landroid/content/Context;)Landroid/media/AudioManager;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :goto_0
    const/4 v1, 0x0

    .line 14
    if-eqz p1, :cond_3

    .line 15
    .line 16
    if-eqz p3, :cond_1

    .line 17
    .line 18
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result p3

    .line 22
    if-eqz p3, :cond_1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    invoke-static {p1}, LW3/b;->a(Landroid/media/AudioManager;)Landroid/media/Spatializer;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, LW3/j;->a:Landroid/media/Spatializer;

    .line 30
    .line 31
    invoke-static {p1}, LW3/c;->a(Landroid/media/Spatializer;)I

    .line 32
    .line 33
    .line 34
    move-result p3

    .line 35
    if-eqz p3, :cond_2

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    :cond_2
    iput-boolean v1, p0, LW3/j;->b:Z

    .line 39
    .line 40
    invoke-static {p1}, LW3/c;->a(Landroid/media/Spatializer;)I

    .line 41
    .line 42
    .line 43
    move-result p3

    .line 44
    new-instance v0, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    const-string v1, "SpatializerWrapper() immersiveAudioLevel: "

    .line 47
    .line 48
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p3

    .line 58
    invoke-static {p3}, LC3/x;->b(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    new-instance p3, Landroid/os/Handler;

    .line 62
    .line 63
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    invoke-direct {p3, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 71
    .line 72
    .line 73
    iput-object p3, p0, LW3/j;->c:Landroid/os/Handler;

    .line 74
    .line 75
    new-instance v0, LW3/j$a;

    .line 76
    .line 77
    invoke-direct {v0, p2}, LW3/j$a;-><init>(Ljava/lang/Runnable;)V

    .line 78
    .line 79
    .line 80
    iput-object v0, p0, LW3/j;->d:LW3/j$a;

    .line 81
    .line 82
    new-instance p0, LK3/A;

    .line 83
    .line 84
    invoke-direct {p0, p3}, LK3/A;-><init>(Landroid/os/Handler;)V

    .line 85
    .line 86
    .line 87
    invoke-static {p1, p0, v0}, LW3/d;->a(Landroid/media/Spatializer;LK3/A;LW3/j$a;)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :cond_3
    :goto_1
    iput-object v0, p0, LW3/j;->a:Landroid/media/Spatializer;

    .line 92
    .line 93
    iput-boolean v1, p0, LW3/j;->b:Z

    .line 94
    .line 95
    iput-object v0, p0, LW3/j;->c:Landroid/os/Handler;

    .line 96
    .line 97
    iput-object v0, p0, LW3/j;->d:LW3/j$a;

    .line 98
    .line 99
    return-void
.end method
