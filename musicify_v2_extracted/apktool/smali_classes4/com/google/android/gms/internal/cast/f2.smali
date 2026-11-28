.class public final Lcom/google/android/gms/internal/cast/f2;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final j:Lge/b;


# instance fields
.field public final a:Lcom/google/android/gms/internal/cast/v1;

.field public final b:Lcom/google/android/gms/internal/cast/F;

.field public final c:Lcom/google/android/gms/internal/cast/G2;

.field public final d:LRe/u0;

.field public final e:Lcom/google/android/gms/internal/cast/s0;

.field public final f:Landroid/content/SharedPreferences;

.field public g:Lcom/google/android/gms/internal/cast/t2;

.field public h:Lce/e;

.field public i:Z


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lge/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "ApplicationAnalytics"

    .line 5
    .line 6
    invoke-direct {v0, v2, v1}, Lge/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/google/android/gms/internal/cast/f2;->j:Lge/b;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Landroid/content/SharedPreferences;Lcom/google/android/gms/internal/cast/v1;Lcom/google/android/gms/internal/cast/F;Landroid/os/Bundle;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->f:Landroid/content/SharedPreferences;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/gms/internal/cast/f2;->a:Lcom/google/android/gms/internal/cast/v1;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/google/android/gms/internal/cast/f2;->b:Lcom/google/android/gms/internal/cast/F;

    .line 9
    .line 10
    new-instance p1, Lcom/google/android/gms/internal/cast/G2;

    .line 11
    .line 12
    invoke-direct {p1, p5, p4}, Lcom/google/android/gms/internal/cast/G2;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->c:Lcom/google/android/gms/internal/cast/G2;

    .line 16
    .line 17
    new-instance p1, Lcom/google/android/gms/internal/cast/s0;

    .line 18
    .line 19
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-direct {p1, p2}, Lcom/google/android/gms/internal/cast/s0;-><init>(Landroid/os/Looper;)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->e:Lcom/google/android/gms/internal/cast/s0;

    .line 27
    .line 28
    new-instance p1, LRe/u0;

    .line 29
    .line 30
    const/4 p2, 0x2

    .line 31
    invoke-direct {p1, p0, p2}, LRe/u0;-><init>(Ljava/lang/Object;I)V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->d:LRe/u0;

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/f2;->f:Landroid/content/SharedPreferences;

    .line 7
    .line 8
    if-nez p0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "Save the ApplicationAnalyticsSession to SharedPreferences %s"

    .line 16
    .line 17
    sget-object v3, Lcom/google/android/gms/internal/cast/t2;->q:Lge/b;

    .line 18
    .line 19
    invoke-virtual {v3, v2, v1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    iget-object v1, v0, Lcom/google/android/gms/internal/cast/t2;->b:Ljava/lang/String;

    .line 27
    .line 28
    const-string v2, "application_id"

    .line 29
    .line 30
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 31
    .line 32
    .line 33
    iget-object v1, v0, Lcom/google/android/gms/internal/cast/t2;->c:Ljava/lang/String;

    .line 34
    .line 35
    const-string v2, "receiver_metrics_id"

    .line 36
    .line 37
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 38
    .line 39
    .line 40
    iget-wide v1, v0, Lcom/google/android/gms/internal/cast/t2;->d:J

    .line 41
    .line 42
    const-string v3, "analytics_session_id"

    .line 43
    .line 44
    invoke-interface {p0, v3, v1, v2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 45
    .line 46
    .line 47
    iget v1, v0, Lcom/google/android/gms/internal/cast/t2;->e:I

    .line 48
    .line 49
    const-string v2, "event_sequence_number"

    .line 50
    .line 51
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 52
    .line 53
    .line 54
    iget-object v1, v0, Lcom/google/android/gms/internal/cast/t2;->f:Ljava/lang/String;

    .line 55
    .line 56
    const-string v2, "receiver_session_id"

    .line 57
    .line 58
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 59
    .line 60
    .line 61
    iget v1, v0, Lcom/google/android/gms/internal/cast/t2;->g:I

    .line 62
    .line 63
    const-string v2, "device_capabilities"

    .line 64
    .line 65
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 66
    .line 67
    .line 68
    iget-object v1, v0, Lcom/google/android/gms/internal/cast/t2;->h:Ljava/lang/String;

    .line 69
    .line 70
    const-string v2, "device_model_name"

    .line 71
    .line 72
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 73
    .line 74
    .line 75
    iget-object v1, v0, Lcom/google/android/gms/internal/cast/t2;->i:Ljava/lang/String;

    .line 76
    .line 77
    const-string v2, "manufacturer"

    .line 78
    .line 79
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 80
    .line 81
    .line 82
    iget-object v1, v0, Lcom/google/android/gms/internal/cast/t2;->j:Ljava/lang/String;

    .line 83
    .line 84
    const-string v2, "product_name"

    .line 85
    .line 86
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 87
    .line 88
    .line 89
    iget-object v1, v0, Lcom/google/android/gms/internal/cast/t2;->k:Ljava/lang/String;

    .line 90
    .line 91
    const-string v2, "build_type"

    .line 92
    .line 93
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 94
    .line 95
    .line 96
    iget-object v1, v0, Lcom/google/android/gms/internal/cast/t2;->l:Ljava/lang/String;

    .line 97
    .line 98
    const-string v2, "cast_build_version"

    .line 99
    .line 100
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 101
    .line 102
    .line 103
    iget-object v1, v0, Lcom/google/android/gms/internal/cast/t2;->m:Ljava/lang/String;

    .line 104
    .line 105
    const-string v2, "system_build_number"

    .line 106
    .line 107
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 108
    .line 109
    .line 110
    iget v1, v0, Lcom/google/android/gms/internal/cast/t2;->n:I

    .line 111
    .line 112
    const-string v2, "device_category"

    .line 113
    .line 114
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 115
    .line 116
    .line 117
    iget v1, v0, Lcom/google/android/gms/internal/cast/t2;->p:I

    .line 118
    .line 119
    const-string v2, "analytics_session_start_type"

    .line 120
    .line 121
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 122
    .line 123
    .line 124
    iget-boolean v0, v0, Lcom/google/android/gms/internal/cast/t2;->o:Z

    .line 125
    .line 126
    const-string v1, "is_output_switcher_enabled"

    .line 127
    .line 128
    invoke-interface {p0, v1, v0}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 129
    .line 130
    .line 131
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 132
    .line 133
    .line 134
    return-void
.end method

.method public final b(I)V
    .locals 3

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "log session ended with error = %d"

    .line 10
    .line 11
    sget-object v2, Lcom/google/android/gms/internal/cast/f2;->j:Lge/b;

    .line 12
    .line 13
    invoke-virtual {v2, v1, v0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/f2;->e()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/f2;->c:Lcom/google/android/gms/internal/cast/G2;

    .line 20
    .line 21
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 22
    .line 23
    invoke-virtual {v0, v1, p1}, Lcom/google/android/gms/internal/cast/G2;->a(Lcom/google/android/gms/internal/cast/t2;I)Lcom/google/android/gms/internal/cast/k3;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/f2;->a:Lcom/google/android/gms/internal/cast/v1;

    .line 28
    .line 29
    const/16 v1, 0xe4

    .line 30
    .line 31
    invoke-virtual {v0, p1, v1}, Lcom/google/android/gms/internal/cast/v1;->a(Lcom/google/android/gms/internal/cast/k3;I)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->e:Lcom/google/android/gms/internal/cast/s0;

    .line 35
    .line 36
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/f2;->d:LRe/u0;

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 39
    .line 40
    .line 41
    iget-boolean p1, p0, Lcom/google/android/gms/internal/cast/f2;->i:Z

    .line 42
    .line 43
    if-nez p1, :cond_0

    .line 44
    .line 45
    const/4 p1, 0x0

    .line 46
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 47
    .line 48
    :cond_0
    return-void
.end method

.method public final c()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/f2;->e:Lcom/google/android/gms/internal/cast/s0;

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/f2;->d:LRe/u0;

    .line 7
    .line 8
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    const-wide/32 v1, 0x493e0

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final d()V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    sget-object v2, Lcom/google/android/gms/internal/cast/f2;->j:Lge/b;

    .line 5
    .line 6
    const-string v3, "Create a new ApplicationAnalyticsSession based on CastSession"

    .line 7
    .line 8
    invoke-virtual {v2, v3, v1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/f2;->b:Lcom/google/android/gms/internal/cast/F;

    .line 12
    .line 13
    new-instance v2, Lcom/google/android/gms/internal/cast/t2;

    .line 14
    .line 15
    invoke-direct {v2, v1}, Lcom/google/android/gms/internal/cast/t2;-><init>(Lcom/google/android/gms/internal/cast/F;)V

    .line 16
    .line 17
    .line 18
    sget-wide v3, Lcom/google/android/gms/internal/cast/t2;->r:J

    .line 19
    .line 20
    const-wide/16 v5, 0x1

    .line 21
    .line 22
    add-long/2addr v3, v5

    .line 23
    sput-wide v3, Lcom/google/android/gms/internal/cast/t2;->r:J

    .line 24
    .line 25
    iput-object v2, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/f2;->h:Lce/e;

    .line 28
    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    iget-object v1, v1, Lce/e;->g:Lcom/google/android/gms/internal/cast/Z;

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/google/android/gms/internal/cast/Z;->A()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    const/4 v1, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move v1, v0

    .line 42
    :goto_0
    iput-boolean v1, v2, Lcom/google/android/gms/internal/cast/t2;->o:Z

    .line 43
    .line 44
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 45
    .line 46
    invoke-static {v1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    sget-object v2, Lce/b;->n:Lge/b;

    .line 50
    .line 51
    const-string v2, "Must be called from the main thread."

    .line 52
    .line 53
    invoke-static {v2}, Lne/m;->d(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    sget-object v3, Lce/b;->p:Lce/b;

    .line 57
    .line 58
    invoke-static {v3}, Lne/m;->h(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-static {v2}, Lne/m;->d(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iget-object v2, v3, Lce/b;->e:Lce/c;

    .line 65
    .line 66
    iget-object v2, v2, Lce/c;->a:Ljava/lang/String;

    .line 67
    .line 68
    iput-object v2, v1, Lcom/google/android/gms/internal/cast/t2;->b:Ljava/lang/String;

    .line 69
    .line 70
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/f2;->h:Lce/e;

    .line 71
    .line 72
    if-nez v1, :cond_1

    .line 73
    .line 74
    const/4 v1, 0x0

    .line 75
    goto :goto_1

    .line 76
    :cond_1
    invoke-virtual {v1}, Lce/e;->j()Lcom/google/android/gms/cast/CastDevice;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    :goto_1
    if-eqz v1, :cond_2

    .line 81
    .line 82
    invoke-virtual {p0, v1}, Lcom/google/android/gms/internal/cast/f2;->f(Lcom/google/android/gms/cast/CastDevice;)V

    .line 83
    .line 84
    .line 85
    :cond_2
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 86
    .line 87
    invoke-static {v1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    iget-object v2, p0, Lcom/google/android/gms/internal/cast/f2;->h:Lce/e;

    .line 91
    .line 92
    if-nez v2, :cond_3

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_3
    invoke-virtual {v2}, Lce/i;->i()I

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    :goto_2
    iput v0, v1, Lcom/google/android/gms/internal/cast/t2;->p:I

    .line 100
    .line 101
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 102
    .line 103
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    return-void
.end method

.method public final e()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/f2;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/f2;->h:Lce/e;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lce/e;->j()Lcom/google/android/gms/cast/CastDevice;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 20
    .line 21
    iget-object v1, v1, Lcom/google/android/gms/internal/cast/t2;->c:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v2, v0, Lcom/google/android/gms/cast/CastDevice;->x:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {v1, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/cast/f2;->f(Lcom/google/android/gms/cast/CastDevice;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 35
    .line 36
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_2
    const/4 v0, 0x0

    .line 41
    new-array v0, v0, [Ljava/lang/Object;

    .line 42
    .line 43
    sget-object v1, Lcom/google/android/gms/internal/cast/f2;->j:Lge/b;

    .line 44
    .line 45
    const-string v2, "The analyticsSession should not be null for logging. Create a dummy one."

    .line 46
    .line 47
    invoke-virtual {v1, v2, v0}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/f2;->d()V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final f(Lcom/google/android/gms/cast/CastDevice;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p1, Lcom/google/android/gms/cast/CastDevice;->x:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/t2;->c:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v0, p1, Lcom/google/android/gms/cast/CastDevice;->j:Lge/D;

    .line 11
    .line 12
    iget v0, v0, Lge/D;->a:I

    .line 13
    .line 14
    iput v0, p0, Lcom/google/android/gms/internal/cast/t2;->g:I

    .line 15
    .line 16
    iget-object v0, p1, Lcom/google/android/gms/cast/CastDevice;->e:Ljava/lang/String;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/t2;->h:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/google/android/gms/cast/CastDevice;->d0()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iput v0, p0, Lcom/google/android/gms/internal/cast/t2;->n:I

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/google/android/gms/cast/CastDevice;->b0()Lge/d;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-eqz p1, :cond_5

    .line 31
    .line 32
    iget-object v0, p1, Lge/d;->d:Ljava/lang/String;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/t2;->i:Ljava/lang/String;

    .line 37
    .line 38
    :cond_1
    iget-object v0, p1, Lge/d;->e:Ljava/lang/String;

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/t2;->j:Ljava/lang/String;

    .line 43
    .line 44
    :cond_2
    iget-object v0, p1, Lge/d;->f:Ljava/lang/String;

    .line 45
    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/t2;->k:Ljava/lang/String;

    .line 49
    .line 50
    :cond_3
    iget-object v0, p1, Lge/d;->g:Ljava/lang/String;

    .line 51
    .line 52
    if-eqz v0, :cond_4

    .line 53
    .line 54
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/t2;->l:Ljava/lang/String;

    .line 55
    .line 56
    :cond_4
    iget-object p1, p1, Lge/d;->h:Ljava/lang/String;

    .line 57
    .line 58
    if-eqz p1, :cond_5

    .line 59
    .line 60
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/t2;->m:Ljava/lang/String;

    .line 61
    .line 62
    :cond_5
    :goto_0
    return-void
.end method

.method public final g()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 2
    .line 3
    sget-object v1, Lcom/google/android/gms/internal/cast/f2;->j:Lge/b;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-array p0, v2, [Ljava/lang/Object;

    .line 9
    .line 10
    const-string v0, "The analytics session is null when matching with application ID."

    .line 11
    .line 12
    invoke-virtual {v1, v0, p0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return v2

    .line 16
    :cond_0
    sget-object v0, Lce/b;->n:Lge/b;

    .line 17
    .line 18
    const-string v0, "Must be called from the main thread."

    .line 19
    .line 20
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object v3, Lce/b;->p:Lce/b;

    .line 24
    .line 25
    invoke-static {v3}, Lne/m;->h(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, v3, Lce/b;->e:Lce/c;

    .line 32
    .line 33
    iget-object v0, v0, Lce/c;->a:Ljava/lang/String;

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    iget-object v3, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 38
    .line 39
    iget-object v3, v3, Lcom/google/android/gms/internal/cast/t2;->b:Ljava/lang/String;

    .line 40
    .line 41
    if-eqz v3, :cond_2

    .line 42
    .line 43
    invoke-static {v3, v0}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-nez v3, :cond_1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 51
    .line 52
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    const/4 p0, 0x1

    .line 56
    return p0

    .line 57
    :cond_2
    :goto_0
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    const-string v0, "The analytics session doesn\'t match the application ID %s"

    .line 62
    .line 63
    invoke-virtual {v1, v0, p0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    return v2
.end method

.method public final h(Ljava/lang/String;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/f2;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 10
    .line 11
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    if-eqz p1, :cond_2

    .line 15
    .line 16
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/f2;->g:Lcom/google/android/gms/internal/cast/t2;

    .line 17
    .line 18
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/t2;->f:Ljava/lang/String;

    .line 19
    .line 20
    if-eqz p0, :cond_2

    .line 21
    .line 22
    invoke-static {p0, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-nez p0, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_2
    :goto_0
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const-string p1, "The analytics session doesn\'t match the receiver session ID %s."

    .line 36
    .line 37
    sget-object v0, Lcom/google/android/gms/internal/cast/f2;->j:Lge/b;

    .line 38
    .line 39
    invoke-virtual {v0, p1, p0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return v1
.end method
