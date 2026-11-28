.class public final Lcom/google/android/gms/internal/cast/t3;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final i:Lge/b;

.field public static final j:Ljava/lang/String;

.field public static k:Lcom/google/android/gms/internal/cast/t3;


# instance fields
.field public final a:Lcom/google/android/gms/internal/cast/v1;

.field public final b:Landroid/content/SharedPreferences;

.field public final c:Ljava/lang/String;

.field public final d:Lcom/google/android/gms/internal/cast/W2;

.field public final e:Lcom/google/android/gms/internal/cast/s0;

.field public final f:Ljava/util/HashSet;

.field public final g:Ljava/util/HashSet;

.field public h:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lge/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "FeatureUsageAnalytics"

    .line 5
    .line 6
    invoke-direct {v0, v2, v1}, Lge/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/google/android/gms/internal/cast/t3;->i:Lge/b;

    .line 10
    .line 11
    const-string v0, "22.2.0"

    .line 12
    .line 13
    sput-object v0, Lcom/google/android/gms/internal/cast/t3;->j:Ljava/lang/String;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Landroid/content/SharedPreferences;Lcom/google/android/gms/internal/cast/v1;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/t3;->b:Landroid/content/SharedPreferences;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/gms/internal/cast/t3;->a:Lcom/google/android/gms/internal/cast/v1;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/google/android/gms/internal/cast/t3;->c:Ljava/lang/String;

    .line 9
    .line 10
    new-instance p1, Ljava/util/HashSet;

    .line 11
    .line 12
    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/t3;->f:Ljava/util/HashSet;

    .line 16
    .line 17
    new-instance p1, Ljava/util/HashSet;

    .line 18
    .line 19
    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/t3;->g:Ljava/util/HashSet;

    .line 23
    .line 24
    new-instance p1, Lcom/google/android/gms/internal/cast/s0;

    .line 25
    .line 26
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-direct {p1, p2}, Lcom/google/android/gms/internal/cast/s0;-><init>(Landroid/os/Looper;)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/t3;->e:Lcom/google/android/gms/internal/cast/s0;

    .line 34
    .line 35
    new-instance p1, Lcom/google/android/gms/internal/cast/W2;

    .line 36
    .line 37
    invoke-direct {p1, p0}, Lcom/google/android/gms/internal/cast/W2;-><init>(Lcom/google/android/gms/internal/cast/t3;)V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/t3;->d:Lcom/google/android/gms/internal/cast/W2;

    .line 41
    .line 42
    return-void
.end method

.method public static a(Lcom/google/android/gms/internal/cast/N2;)V
    .locals 5

    .line 1
    sget-boolean v0, Lcom/google/android/gms/internal/cast/v1;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    sget-object v0, Lcom/google/android/gms/internal/cast/t3;->k:Lcom/google/android/gms/internal/cast/t3;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/N2;->a()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-static {v1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-object v2, v0, Lcom/google/android/gms/internal/cast/t3;->b:Landroid/content/SharedPreferences;

    .line 19
    .line 20
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    const-string v4, "feature_usage_timestamp_reported_feature_"

    .line 25
    .line 26
    invoke-static {v4, v1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-interface {v2, v4}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const-string v2, "feature_usage_timestamp_detected_feature_"

    .line 38
    .line 39
    invoke-static {v2, v1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 44
    .line 45
    .line 46
    move-result-wide v1

    .line 47
    invoke-interface {v3, v4, v1, v2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 52
    .line 53
    .line 54
    iget-object v1, v0, Lcom/google/android/gms/internal/cast/t3;->f:Ljava/util/HashSet;

    .line 55
    .line 56
    invoke-virtual {v1, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    iget-object p0, v0, Lcom/google/android/gms/internal/cast/t3;->e:Lcom/google/android/gms/internal/cast/s0;

    .line 60
    .line 61
    iget-object v0, v0, Lcom/google/android/gms/internal/cast/t3;->d:Lcom/google/android/gms/internal/cast/W2;

    .line 62
    .line 63
    invoke-virtual {p0, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 64
    .line 65
    .line 66
    :cond_2
    :goto_1
    return-void
.end method

.method public static c(Ljava/lang/String;)Lcom/google/android/gms/internal/cast/N2;
    .locals 0

    .line 1
    :try_start_0
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return-object p0

    .line 10
    :pswitch_0
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzaf:Lcom/google/android/gms/internal/cast/N2;

    .line 11
    .line 12
    return-object p0

    .line 13
    :pswitch_1
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzae:Lcom/google/android/gms/internal/cast/N2;

    .line 14
    .line 15
    return-object p0

    .line 16
    :pswitch_2
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzad:Lcom/google/android/gms/internal/cast/N2;

    .line 17
    .line 18
    return-object p0

    .line 19
    :pswitch_3
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzac:Lcom/google/android/gms/internal/cast/N2;

    .line 20
    .line 21
    return-object p0

    .line 22
    :pswitch_4
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzab:Lcom/google/android/gms/internal/cast/N2;

    .line 23
    .line 24
    return-object p0

    .line 25
    :pswitch_5
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzaa:Lcom/google/android/gms/internal/cast/N2;

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_6
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzZ:Lcom/google/android/gms/internal/cast/N2;

    .line 29
    .line 30
    return-object p0

    .line 31
    :pswitch_7
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzY:Lcom/google/android/gms/internal/cast/N2;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_8
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzX:Lcom/google/android/gms/internal/cast/N2;

    .line 35
    .line 36
    return-object p0

    .line 37
    :pswitch_9
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzW:Lcom/google/android/gms/internal/cast/N2;

    .line 38
    .line 39
    return-object p0

    .line 40
    :pswitch_a
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzV:Lcom/google/android/gms/internal/cast/N2;

    .line 41
    .line 42
    return-object p0

    .line 43
    :pswitch_b
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzU:Lcom/google/android/gms/internal/cast/N2;

    .line 44
    .line 45
    return-object p0

    .line 46
    :pswitch_c
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzT:Lcom/google/android/gms/internal/cast/N2;

    .line 47
    .line 48
    return-object p0

    .line 49
    :pswitch_d
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzS:Lcom/google/android/gms/internal/cast/N2;

    .line 50
    .line 51
    return-object p0

    .line 52
    :pswitch_e
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzR:Lcom/google/android/gms/internal/cast/N2;

    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_f
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzQ:Lcom/google/android/gms/internal/cast/N2;

    .line 56
    .line 57
    return-object p0

    .line 58
    :pswitch_10
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzP:Lcom/google/android/gms/internal/cast/N2;

    .line 59
    .line 60
    return-object p0

    .line 61
    :pswitch_11
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzO:Lcom/google/android/gms/internal/cast/N2;

    .line 62
    .line 63
    return-object p0

    .line 64
    :pswitch_12
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzN:Lcom/google/android/gms/internal/cast/N2;

    .line 65
    .line 66
    return-object p0

    .line 67
    :pswitch_13
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzM:Lcom/google/android/gms/internal/cast/N2;

    .line 68
    .line 69
    return-object p0

    .line 70
    :pswitch_14
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzL:Lcom/google/android/gms/internal/cast/N2;

    .line 71
    .line 72
    return-object p0

    .line 73
    :pswitch_15
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzK:Lcom/google/android/gms/internal/cast/N2;

    .line 74
    .line 75
    return-object p0

    .line 76
    :pswitch_16
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzJ:Lcom/google/android/gms/internal/cast/N2;

    .line 77
    .line 78
    return-object p0

    .line 79
    :pswitch_17
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzI:Lcom/google/android/gms/internal/cast/N2;

    .line 80
    .line 81
    return-object p0

    .line 82
    :pswitch_18
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzH:Lcom/google/android/gms/internal/cast/N2;

    .line 83
    .line 84
    return-object p0

    .line 85
    :pswitch_19
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzG:Lcom/google/android/gms/internal/cast/N2;

    .line 86
    .line 87
    return-object p0

    .line 88
    :pswitch_1a
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzF:Lcom/google/android/gms/internal/cast/N2;

    .line 89
    .line 90
    return-object p0

    .line 91
    :pswitch_1b
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzE:Lcom/google/android/gms/internal/cast/N2;

    .line 92
    .line 93
    return-object p0

    .line 94
    :pswitch_1c
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzD:Lcom/google/android/gms/internal/cast/N2;

    .line 95
    .line 96
    return-object p0

    .line 97
    :pswitch_1d
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzC:Lcom/google/android/gms/internal/cast/N2;

    .line 98
    .line 99
    return-object p0

    .line 100
    :pswitch_1e
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzB:Lcom/google/android/gms/internal/cast/N2;

    .line 101
    .line 102
    return-object p0

    .line 103
    :pswitch_1f
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzA:Lcom/google/android/gms/internal/cast/N2;

    .line 104
    .line 105
    return-object p0

    .line 106
    :pswitch_20
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzz:Lcom/google/android/gms/internal/cast/N2;

    .line 107
    .line 108
    return-object p0

    .line 109
    :pswitch_21
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzy:Lcom/google/android/gms/internal/cast/N2;

    .line 110
    .line 111
    return-object p0

    .line 112
    :pswitch_22
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzx:Lcom/google/android/gms/internal/cast/N2;

    .line 113
    .line 114
    return-object p0

    .line 115
    :pswitch_23
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzw:Lcom/google/android/gms/internal/cast/N2;

    .line 116
    .line 117
    return-object p0

    .line 118
    :pswitch_24
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzv:Lcom/google/android/gms/internal/cast/N2;

    .line 119
    .line 120
    return-object p0

    .line 121
    :pswitch_25
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzu:Lcom/google/android/gms/internal/cast/N2;

    .line 122
    .line 123
    return-object p0

    .line 124
    :pswitch_26
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzt:Lcom/google/android/gms/internal/cast/N2;

    .line 125
    .line 126
    return-object p0

    .line 127
    :pswitch_27
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzs:Lcom/google/android/gms/internal/cast/N2;

    .line 128
    .line 129
    return-object p0

    .line 130
    :pswitch_28
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzr:Lcom/google/android/gms/internal/cast/N2;

    .line 131
    .line 132
    return-object p0

    .line 133
    :pswitch_29
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzq:Lcom/google/android/gms/internal/cast/N2;

    .line 134
    .line 135
    return-object p0

    .line 136
    :pswitch_2a
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzp:Lcom/google/android/gms/internal/cast/N2;

    .line 137
    .line 138
    return-object p0

    .line 139
    :pswitch_2b
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzo:Lcom/google/android/gms/internal/cast/N2;

    .line 140
    .line 141
    return-object p0

    .line 142
    :pswitch_2c
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzn:Lcom/google/android/gms/internal/cast/N2;

    .line 143
    .line 144
    return-object p0

    .line 145
    :pswitch_2d
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzm:Lcom/google/android/gms/internal/cast/N2;

    .line 146
    .line 147
    return-object p0

    .line 148
    :pswitch_2e
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzl:Lcom/google/android/gms/internal/cast/N2;

    .line 149
    .line 150
    return-object p0

    .line 151
    :pswitch_2f
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzk:Lcom/google/android/gms/internal/cast/N2;

    .line 152
    .line 153
    return-object p0

    .line 154
    :pswitch_30
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzj:Lcom/google/android/gms/internal/cast/N2;

    .line 155
    .line 156
    return-object p0

    .line 157
    :pswitch_31
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzi:Lcom/google/android/gms/internal/cast/N2;

    .line 158
    .line 159
    return-object p0

    .line 160
    :pswitch_32
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzh:Lcom/google/android/gms/internal/cast/N2;

    .line 161
    .line 162
    return-object p0

    .line 163
    :pswitch_33
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzg:Lcom/google/android/gms/internal/cast/N2;

    .line 164
    .line 165
    return-object p0

    .line 166
    :pswitch_34
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzf:Lcom/google/android/gms/internal/cast/N2;

    .line 167
    .line 168
    return-object p0

    .line 169
    :pswitch_35
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zze:Lcom/google/android/gms/internal/cast/N2;

    .line 170
    .line 171
    return-object p0

    .line 172
    :pswitch_36
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzd:Lcom/google/android/gms/internal/cast/N2;

    .line 173
    .line 174
    return-object p0

    .line 175
    :pswitch_37
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzc:Lcom/google/android/gms/internal/cast/N2;

    .line 176
    .line 177
    return-object p0

    .line 178
    :pswitch_38
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zzb:Lcom/google/android/gms/internal/cast/N2;

    .line 179
    .line 180
    return-object p0

    .line 181
    :pswitch_39
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zza:Lcom/google/android/gms/internal/cast/N2;
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 182
    .line 183
    return-object p0

    .line 184
    :catch_0
    sget-object p0, Lcom/google/android/gms/internal/cast/N2;->zza:Lcom/google/android/gms/internal/cast/N2;

    .line 185
    .line 186
    return-object p0

    .line 187
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_39
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final b(Ljava/util/HashSet;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/util/HashSet;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/t3;->b:Landroid/content/SharedPreferences;

    .line 9
    .line 10
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Ljava/lang/String;

    .line 29
    .line 30
    invoke-interface {p0, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 35
    .line 36
    .line 37
    return-void
.end method
