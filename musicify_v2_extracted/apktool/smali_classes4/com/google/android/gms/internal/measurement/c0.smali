.class public abstract Lcom/google/android/gms/internal/measurement/c0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final synthetic a:I


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    or-int/2addr v0, v1

    .line 4
    int-to-byte v0, v0

    .line 5
    sget-object v2, Lcom/google/android/gms/internal/measurement/e0;->zza:Lcom/google/android/gms/internal/measurement/e0;

    .line 6
    .line 7
    const-string v3, "Null fileChecks"

    .line 8
    .line 9
    if-eqz v2, :cond_9

    .line 10
    .line 11
    sget-object v4, Lcom/google/android/gms/internal/measurement/d0;->zza:Lcom/google/android/gms/internal/measurement/d0;

    .line 12
    .line 13
    if-eqz v4, :cond_8

    .line 14
    .line 15
    const-string v5, "Missing required properties:"

    .line 16
    .line 17
    const-string v6, " hasDifferentDmaOwner"

    .line 18
    .line 19
    if-ne v0, v1, :cond_6

    .line 20
    .line 21
    new-instance v0, Lcom/google/android/gms/internal/measurement/a0;

    .line 22
    .line 23
    invoke-direct {v0, v2, v4}, Lcom/google/android/gms/internal/measurement/a0;-><init>(Lcom/google/android/gms/internal/measurement/e0;Lcom/google/android/gms/internal/measurement/d0;)V

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    or-int/2addr v0, v1

    .line 28
    int-to-byte v0, v0

    .line 29
    sget-object v2, Lcom/google/android/gms/internal/measurement/e0;->zzc:Lcom/google/android/gms/internal/measurement/e0;

    .line 30
    .line 31
    if-eqz v2, :cond_5

    .line 32
    .line 33
    if-ne v0, v1, :cond_3

    .line 34
    .line 35
    new-instance v0, Lcom/google/android/gms/internal/measurement/a0;

    .line 36
    .line 37
    invoke-direct {v0, v2, v4}, Lcom/google/android/gms/internal/measurement/a0;-><init>(Lcom/google/android/gms/internal/measurement/e0;Lcom/google/android/gms/internal/measurement/d0;)V

    .line 38
    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    or-int/2addr v0, v1

    .line 42
    int-to-byte v0, v0

    .line 43
    sget-object v2, Lcom/google/android/gms/internal/measurement/e0;->zzb:Lcom/google/android/gms/internal/measurement/e0;

    .line 44
    .line 45
    if-eqz v2, :cond_2

    .line 46
    .line 47
    if-ne v0, v1, :cond_0

    .line 48
    .line 49
    new-instance v0, Lcom/google/android/gms/internal/measurement/a0;

    .line 50
    .line 51
    invoke-direct {v0, v2, v4}, Lcom/google/android/gms/internal/measurement/a0;-><init>(Lcom/google/android/gms/internal/measurement/e0;Lcom/google/android/gms/internal/measurement/d0;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    and-int/2addr v0, v1

    .line 61
    if-nez v0, :cond_1

    .line 62
    .line 63
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 67
    .line 68
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v5, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw v0

    .line 80
    :cond_2
    new-instance v0, Ljava/lang/NullPointerException;

    .line 81
    .line 82
    invoke-direct {v0, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw v0

    .line 86
    :cond_3
    new-instance v2, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    and-int/2addr v0, v1

    .line 92
    if-nez v0, :cond_4

    .line 93
    .line 94
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 98
    .line 99
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {v5, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw v0

    .line 111
    :cond_5
    new-instance v0, Ljava/lang/NullPointerException;

    .line 112
    .line 113
    invoke-direct {v0, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw v0

    .line 117
    :cond_6
    new-instance v2, Ljava/lang/StringBuilder;

    .line 118
    .line 119
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 120
    .line 121
    .line 122
    and-int/2addr v0, v1

    .line 123
    if-nez v0, :cond_7

    .line 124
    .line 125
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 129
    .line 130
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-virtual {v5, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    throw v0

    .line 142
    :cond_8
    new-instance v0, Ljava/lang/NullPointerException;

    .line 143
    .line 144
    const-string v1, "Null filePurpose"

    .line 145
    .line 146
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    throw v0

    .line 150
    :cond_9
    new-instance v0, Ljava/lang/NullPointerException;

    .line 151
    .line 152
    invoke-direct {v0, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    throw v0
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract a()Lcom/google/android/gms/internal/measurement/e0;
.end method

.method public abstract b()Lcom/google/android/gms/internal/measurement/d0;
.end method

.method public abstract c()Ljava/lang/String;
.end method

.method public abstract d()Z
.end method
