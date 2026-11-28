.class public final Lׅ/np2;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final y:Lׅ/zm0;


# instance fields
.field public final A:Lׅ/ig2;

.field public final B:Lׅ/ie2;

.field public X:Lׅ/qp2;

.field public x:Lׅ/rj;

.field public final А:Lׅ/wp2;

.field public final В:Lׅ/dn2;

.field public final Х:Landroid/content/SharedPreferences;

.field public final х:Lׅ/fd;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/zm0;

    .line 2
    .line 3
    const-string v1, "ApplicationAnalytics"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/zm0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/np2;->y:Lׅ/zm0;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Landroid/content/SharedPreferences;Lׅ/dn2;Lׅ/ie2;Landroid/os/Bundle;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/np2;->Х:Landroid/content/SharedPreferences;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/np2;->В:Lׅ/dn2;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/np2;->B:Lׅ/ie2;

    .line 9
    .line 10
    new-instance p1, Lׅ/wp2;

    .line 11
    .line 12
    invoke-direct {p1, p5, p4}, Lׅ/wp2;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lׅ/np2;->А:Lׅ/wp2;

    .line 16
    .line 17
    new-instance p1, Lׅ/fd;

    .line 18
    .line 19
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    const/4 p3, 0x5

    .line 24
    invoke-direct {p1, p2, p3}, Lׅ/fd;-><init>(Landroid/os/Looper;I)V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lׅ/np2;->х:Lׅ/fd;

    .line 28
    .line 29
    new-instance p1, Lׅ/ig2;

    .line 30
    .line 31
    const/4 p2, 0x4

    .line 32
    invoke-direct {p1, p2, p0}, Lׅ/ig2;-><init>(ILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Lׅ/np2;->A:Lׅ/ig2;

    .line 36
    .line 37
    return-void
.end method

.method public static B(Lׅ/np2;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/np2;->X:Lׅ/qp2;

    .line 2
    .line 3
    iget-object p0, p0, Lׅ/np2;->Х:Landroid/content/SharedPreferences;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    if-nez p0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    sget-object v1, Lׅ/qp2;->р:Lׅ/zm0;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    new-array v2, v2, [Ljava/lang/Object;

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    aput-object p0, v2, v3

    .line 18
    .line 19
    const-string v3, "Save the ApplicationAnalyticsSession to SharedPreferences %s"

    .line 20
    .line 21
    invoke-virtual {v1, v3, v2}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iget-object v1, v0, Lׅ/qp2;->B:Ljava/lang/String;

    .line 29
    .line 30
    const-string v2, "application_id"

    .line 31
    .line 32
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 33
    .line 34
    .line 35
    iget-object v1, v0, Lׅ/qp2;->А:Ljava/lang/String;

    .line 36
    .line 37
    const-string v2, "receiver_metrics_id"

    .line 38
    .line 39
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 40
    .line 41
    .line 42
    iget-wide v1, v0, Lׅ/qp2;->A:J

    .line 43
    .line 44
    const-string v3, "analytics_session_id"

    .line 45
    .line 46
    invoke-interface {p0, v3, v1, v2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 47
    .line 48
    .line 49
    iget v1, v0, Lׅ/qp2;->х:I

    .line 50
    .line 51
    const-string v2, "event_sequence_number"

    .line 52
    .line 53
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 54
    .line 55
    .line 56
    iget-object v1, v0, Lׅ/qp2;->Х:Ljava/lang/String;

    .line 57
    .line 58
    const-string v2, "receiver_session_id"

    .line 59
    .line 60
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 61
    .line 62
    .line 63
    iget v1, v0, Lׅ/qp2;->X:I

    .line 64
    .line 65
    const-string v2, "device_capabilities"

    .line 66
    .line 67
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 68
    .line 69
    .line 70
    iget-object v1, v0, Lׅ/qp2;->x:Ljava/lang/String;

    .line 71
    .line 72
    const-string v2, "device_model_name"

    .line 73
    .line 74
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 75
    .line 76
    .line 77
    iget-object v1, v0, Lׅ/qp2;->y:Ljava/lang/String;

    .line 78
    .line 79
    const-string v2, "manufacturer"

    .line 80
    .line 81
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 82
    .line 83
    .line 84
    iget-object v1, v0, Lׅ/qp2;->у:Ljava/lang/String;

    .line 85
    .line 86
    const-string v2, "product_name"

    .line 87
    .line 88
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 89
    .line 90
    .line 91
    iget-object v1, v0, Lׅ/qp2;->К:Ljava/lang/String;

    .line 92
    .line 93
    const-string v2, "build_type"

    .line 94
    .line 95
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 96
    .line 97
    .line 98
    iget-object v1, v0, Lׅ/qp2;->K:Ljava/lang/String;

    .line 99
    .line 100
    const-string v2, "cast_build_version"

    .line 101
    .line 102
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 103
    .line 104
    .line 105
    iget-object v1, v0, Lׅ/qp2;->Н:Ljava/lang/String;

    .line 106
    .line 107
    const-string v2, "system_build_number"

    .line 108
    .line 109
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 110
    .line 111
    .line 112
    iget v1, v0, Lׅ/qp2;->H:I

    .line 113
    .line 114
    const-string v2, "device_category"

    .line 115
    .line 116
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 117
    .line 118
    .line 119
    iget v1, v0, Lׅ/qp2;->P:I

    .line 120
    .line 121
    const-string v2, "analytics_session_start_type"

    .line 122
    .line 123
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 124
    .line 125
    .line 126
    iget-boolean v0, v0, Lׅ/qp2;->Р:Z

    .line 127
    .line 128
    const-string v1, "is_output_switcher_enabled"

    .line 129
    .line 130
    invoke-interface {p0, v1, v0}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 131
    .line 132
    .line 133
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 134
    .line 135
    .line 136
    return-void
.end method

.method public static В(Lׅ/np2;I)V
    .locals 3

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    new-array v1, v1, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    aput-object v0, v1, v2

    .line 10
    .line 11
    const-string v0, "log session ended with error = %d"

    .line 12
    .line 13
    sget-object v2, Lׅ/np2;->y:Lׅ/zm0;

    .line 14
    .line 15
    invoke-virtual {v2, v0, v1}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lׅ/np2;->А()V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lׅ/np2;->А:Lׅ/wp2;

    .line 22
    .line 23
    iget-object v1, p0, Lׅ/np2;->X:Lׅ/qp2;

    .line 24
    .line 25
    invoke-virtual {v0, v1, p1}, Lׅ/wp2;->В(Lׅ/qp2;I)Lׅ/vq2;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object v0, p0, Lׅ/np2;->В:Lׅ/dn2;

    .line 30
    .line 31
    const/16 v1, 0xe4

    .line 32
    .line 33
    invoke-virtual {v0, p1, v1}, Lׅ/dn2;->В(Lׅ/vq2;I)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lׅ/np2;->х:Lׅ/fd;

    .line 37
    .line 38
    iget-object v0, p0, Lׅ/np2;->A:Lׅ/ig2;

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 41
    .line 42
    .line 43
    const/4 p1, 0x0

    .line 44
    iput-object p1, p0, Lׅ/np2;->X:Lׅ/qp2;

    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 7

    .line 1
    sget-object v0, Lׅ/np2;->y:Lׅ/zm0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v2, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const-string v3, "Create a new ApplicationAnalyticsSession based on CastSession"

    .line 7
    .line 8
    invoke-virtual {v0, v3, v2}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lׅ/np2;->B:Lׅ/ie2;

    .line 12
    .line 13
    new-instance v2, Lׅ/qp2;

    .line 14
    .line 15
    invoke-direct {v2, v0}, Lׅ/qp2;-><init>(Lׅ/ie2;)V

    .line 16
    .line 17
    .line 18
    sget-wide v3, Lׅ/qp2;->p:J

    .line 19
    .line 20
    const-wide/16 v5, 0x1

    .line 21
    .line 22
    add-long/2addr v3, v5

    .line 23
    sput-wide v3, Lׅ/qp2;->p:J

    .line 24
    .line 25
    iput-object v2, p0, Lׅ/np2;->X:Lׅ/qp2;

    .line 26
    .line 27
    iget-object v0, p0, Lׅ/np2;->x:Lׅ/rj;

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    iget-object v0, v0, Lׅ/rj;->X:Lׅ/qh2;

    .line 32
    .line 33
    invoke-virtual {v0}, Lׅ/qh2;->m0()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    const/4 v0, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 v0, 0x0

    .line 42
    :goto_0
    iput-boolean v0, v2, Lׅ/qp2;->Р:Z

    .line 43
    .line 44
    iget-object v0, p0, Lׅ/np2;->X:Lׅ/qp2;

    .line 45
    .line 46
    invoke-static {v0}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    sget-object v2, Lׅ/qj;->К:Lׅ/zm0;

    .line 50
    .line 51
    invoke-static {}, Lׅ/vp0;->x()V

    .line 52
    .line 53
    .line 54
    sget-object v2, Lׅ/qj;->Н:Lׅ/qj;

    .line 55
    .line 56
    invoke-static {v2}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-static {}, Lׅ/vp0;->x()V

    .line 60
    .line 61
    .line 62
    iget-object v2, v2, Lׅ/qj;->х:Lcom/google/android/gms/cast/framework/CastOptions;

    .line 63
    .line 64
    iget-object v2, v2, Lcom/google/android/gms/cast/framework/CastOptions;->B:Ljava/lang/String;

    .line 65
    .line 66
    iput-object v2, v0, Lׅ/qp2;->B:Ljava/lang/String;

    .line 67
    .line 68
    iget-object v0, p0, Lׅ/np2;->x:Lׅ/rj;

    .line 69
    .line 70
    if-nez v0, :cond_1

    .line 71
    .line 72
    const/4 v0, 0x0

    .line 73
    goto :goto_1

    .line 74
    :cond_1
    invoke-static {}, Lׅ/vp0;->x()V

    .line 75
    .line 76
    .line 77
    iget-object v0, v0, Lׅ/rj;->К:Lcom/google/android/gms/cast/CastDevice;

    .line 78
    .line 79
    :goto_1
    if-eqz v0, :cond_2

    .line 80
    .line 81
    invoke-virtual {p0, v0}, Lׅ/np2;->Х(Lcom/google/android/gms/cast/CastDevice;)V

    .line 82
    .line 83
    .line 84
    :cond_2
    iget-object v0, p0, Lׅ/np2;->X:Lׅ/qp2;

    .line 85
    .line 86
    invoke-static {v0}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iget-object v2, p0, Lׅ/np2;->x:Lׅ/rj;

    .line 90
    .line 91
    if-nez v2, :cond_3

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_3
    invoke-virtual {v2}, Lׅ/zn1;->А()I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    :goto_2
    iput v1, v0, Lׅ/qp2;->P:I

    .line 99
    .line 100
    iget-object v0, p0, Lׅ/np2;->X:Lׅ/qp2;

    .line 101
    .line 102
    invoke-static {v0}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method public final X()Z
    .locals 5

    .line 1
    sget-object v0, Lׅ/np2;->y:Lׅ/zm0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/np2;->X:Lׅ/qp2;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    new-array v1, v2, [Ljava/lang/Object;

    .line 9
    .line 10
    const-string v3, "The analytics session is null when matching with application ID."

    .line 11
    .line 12
    invoke-virtual {v0, v3, v1}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return v2

    .line 16
    :cond_0
    sget-object v1, Lׅ/qj;->К:Lׅ/zm0;

    .line 17
    .line 18
    invoke-static {}, Lׅ/vp0;->x()V

    .line 19
    .line 20
    .line 21
    sget-object v1, Lׅ/qj;->Н:Lׅ/qj;

    .line 22
    .line 23
    invoke-static {v1}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lׅ/vp0;->x()V

    .line 27
    .line 28
    .line 29
    iget-object v1, v1, Lׅ/qj;->х:Lcom/google/android/gms/cast/framework/CastOptions;

    .line 30
    .line 31
    iget-object v1, v1, Lcom/google/android/gms/cast/framework/CastOptions;->B:Ljava/lang/String;

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    iget-object v4, p0, Lׅ/np2;->X:Lׅ/qp2;

    .line 37
    .line 38
    iget-object v4, v4, Lׅ/qp2;->B:Ljava/lang/String;

    .line 39
    .line 40
    if-eqz v4, :cond_2

    .line 41
    .line 42
    invoke-static {v4, v1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-nez v4, :cond_1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    iget-object v0, p0, Lׅ/np2;->X:Lׅ/qp2;

    .line 50
    .line 51
    invoke-static {v0}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    return v3

    .line 55
    :cond_2
    :goto_0
    new-array v3, v3, [Ljava/lang/Object;

    .line 56
    .line 57
    aput-object v1, v3, v2

    .line 58
    .line 59
    const-string v1, "The analytics session doesn\'t match the application ID %s"

    .line 60
    .line 61
    invoke-virtual {v0, v1, v3}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    return v2
.end method

.method public final x(Ljava/lang/String;)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Lׅ/np2;->X()Z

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
    iget-object v0, p0, Lׅ/np2;->X:Lׅ/qp2;

    .line 10
    .line 11
    invoke-static {v0}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    iget-object v2, p0, Lׅ/np2;->X:Lׅ/qp2;

    .line 18
    .line 19
    iget-object v2, v2, Lׅ/qp2;->Х:Ljava/lang/String;

    .line 20
    .line 21
    if-eqz v2, :cond_2

    .line 22
    .line 23
    invoke-static {v2, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return v0

    .line 31
    :cond_2
    :goto_0
    new-array v0, v0, [Ljava/lang/Object;

    .line 32
    .line 33
    aput-object p1, v0, v1

    .line 34
    .line 35
    const-string p1, "The analytics session doesn\'t match the receiver session ID %s."

    .line 36
    .line 37
    sget-object v2, Lׅ/np2;->y:Lׅ/zm0;

    .line 38
    .line 39
    invoke-virtual {v2, p1, v0}, Lׅ/zm0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return v1
.end method

.method public final А()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lׅ/np2;->X()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/np2;->x:Lׅ/rj;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lׅ/vp0;->x()V

    .line 12
    .line 13
    .line 14
    iget-object v0, v0, Lׅ/rj;->К:Lcom/google/android/gms/cast/CastDevice;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v1, p0, Lׅ/np2;->X:Lׅ/qp2;

    .line 21
    .line 22
    iget-object v1, v1, Lׅ/qp2;->А:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v2, v0, Lcom/google/android/gms/cast/CastDevice;->О:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {v1, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Lׅ/np2;->Х(Lcom/google/android/gms/cast/CastDevice;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    iget-object v0, p0, Lׅ/np2;->X:Lׅ/qp2;

    .line 36
    .line 37
    invoke-static {v0}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    const/4 v0, 0x0

    .line 42
    new-array v0, v0, [Ljava/lang/Object;

    .line 43
    .line 44
    sget-object v1, Lׅ/np2;->y:Lׅ/zm0;

    .line 45
    .line 46
    iget-object v2, v1, Lׅ/zm0;->В:Ljava/lang/String;

    .line 47
    .line 48
    const-string v3, "The analyticsSession should not be null for logging. Create a dummy one."

    .line 49
    .line 50
    invoke-virtual {v1, v3, v0}, Lׅ/zm0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-static {v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lׅ/np2;->A()V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public final Х(Lcom/google/android/gms/cast/CastDevice;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/np2;->X:Lׅ/qp2;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v1, p1, Lcom/google/android/gms/cast/CastDevice;->О:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v1, v0, Lׅ/qp2;->А:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v1, p1, Lcom/google/android/gms/cast/CastDevice;->P:Lׅ/y10;

    .line 11
    .line 12
    iget v1, v1, Lׅ/y10;->B:I

    .line 13
    .line 14
    iput v1, v0, Lׅ/qp2;->X:I

    .line 15
    .line 16
    iget-object v1, p1, Lcom/google/android/gms/cast/CastDevice;->y:Ljava/lang/String;

    .line 17
    .line 18
    iput-object v1, v0, Lׅ/qp2;->x:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/google/android/gms/cast/CastDevice;->А()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    iput v1, v0, Lׅ/qp2;->H:I

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/google/android/gms/cast/CastDevice;->A()Lcom/google/android/gms/cast/internal/zzaa;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-eqz p1, :cond_5

    .line 31
    .line 32
    iget-object v1, p1, Lcom/google/android/gms/cast/internal/zzaa;->x:Ljava/lang/String;

    .line 33
    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    iput-object v1, v0, Lׅ/qp2;->y:Ljava/lang/String;

    .line 37
    .line 38
    :cond_1
    iget-object v1, p1, Lcom/google/android/gms/cast/internal/zzaa;->y:Ljava/lang/String;

    .line 39
    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    iput-object v1, v0, Lׅ/qp2;->у:Ljava/lang/String;

    .line 43
    .line 44
    :cond_2
    iget-object v1, p1, Lcom/google/android/gms/cast/internal/zzaa;->K:Ljava/lang/String;

    .line 45
    .line 46
    if-eqz v1, :cond_3

    .line 47
    .line 48
    iput-object v1, v0, Lׅ/qp2;->К:Ljava/lang/String;

    .line 49
    .line 50
    :cond_3
    iget-object v1, p1, Lcom/google/android/gms/cast/internal/zzaa;->H:Ljava/lang/String;

    .line 51
    .line 52
    if-eqz v1, :cond_4

    .line 53
    .line 54
    iput-object v1, v0, Lׅ/qp2;->K:Ljava/lang/String;

    .line 55
    .line 56
    :cond_4
    iget-object p1, p1, Lcom/google/android/gms/cast/internal/zzaa;->Р:Ljava/lang/String;

    .line 57
    .line 58
    if-eqz p1, :cond_5

    .line 59
    .line 60
    iput-object p1, v0, Lׅ/qp2;->Н:Ljava/lang/String;

    .line 61
    .line 62
    :cond_5
    :goto_0
    return-void
.end method

.method public final х()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/np2;->х:Lׅ/fd;

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lׅ/np2;->A:Lׅ/ig2;

    .line 7
    .line 8
    invoke-static {v1}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    const-wide/32 v2, 0x493e0

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method
