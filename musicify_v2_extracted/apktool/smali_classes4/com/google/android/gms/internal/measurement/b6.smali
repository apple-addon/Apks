.class public final Lcom/google/android/gms/internal/measurement/b6;
.super Lcom/google/android/gms/internal/measurement/m;
.source "MusicApp"


# instance fields
.field public final c:Z

.field public final d:Z

.field public final synthetic e:Lcom/google/android/gms/internal/measurement/Z5;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/measurement/Z5;ZZ)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/gms/internal/measurement/b6;->e:Lcom/google/android/gms/internal/measurement/Z5;

    .line 2
    .line 3
    const-string p1, "log"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/measurement/m;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iput-boolean p2, p0, Lcom/google/android/gms/internal/measurement/b6;->c:Z

    .line 9
    .line 10
    iput-boolean p3, p0, Lcom/google/android/gms/internal/measurement/b6;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Lcom/google/android/gms/internal/measurement/m2;Ljava/util/List;)Lcom/google/android/gms/internal/measurement/q;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/gms/internal/measurement/m2;",
            "Ljava/util/List<",
            "Lcom/google/android/gms/internal/measurement/q;",
            ">;)",
            "Lcom/google/android/gms/internal/measurement/q;"
        }
    .end annotation

    .line 1
    const-string v0, "log"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v1, v0, p2}, Lcom/google/android/gms/internal/measurement/z1;->j(ILjava/lang/String;Ljava/util/List;)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    sget-object v2, Lcom/google/android/gms/internal/measurement/q;->v:Lcom/google/android/gms/internal/measurement/x;

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    iget-object v4, p0, Lcom/google/android/gms/internal/measurement/b6;->e:Lcom/google/android/gms/internal/measurement/Z5;

    .line 15
    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    iget-object v5, v4, Lcom/google/android/gms/internal/measurement/Z5;->c:LJi/d;

    .line 19
    .line 20
    sget-object v6, Lcom/google/android/gms/internal/measurement/a6;->zzc:Lcom/google/android/gms/internal/measurement/a6;

    .line 21
    .line 22
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    check-cast p2, Lcom/google/android/gms/internal/measurement/q;

    .line 27
    .line 28
    iget-object v0, p1, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 29
    .line 30
    invoke-virtual {v0, p1, p2}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-interface {p1}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v7

    .line 38
    sget-object v8, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 39
    .line 40
    iget-boolean v9, p0, Lcom/google/android/gms/internal/measurement/b6;->c:Z

    .line 41
    .line 42
    iget-boolean v10, p0, Lcom/google/android/gms/internal/measurement/b6;->d:Z

    .line 43
    .line 44
    invoke-virtual/range {v5 .. v10}, LJi/d;->e(Lcom/google/android/gms/internal/measurement/a6;Ljava/lang/String;Ljava/util/List;ZZ)V

    .line 45
    .line 46
    .line 47
    return-object v2

    .line 48
    :cond_0
    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Lcom/google/android/gms/internal/measurement/q;

    .line 53
    .line 54
    iget-object v3, p1, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 55
    .line 56
    invoke-virtual {v3, p1, v0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/q;->d()Ljava/lang/Double;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 65
    .line 66
    .line 67
    move-result-wide v5

    .line 68
    invoke-static {v5, v6}, Lcom/google/android/gms/internal/measurement/z1;->i(D)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    const/4 v3, 0x5

    .line 73
    const/4 v5, 0x2

    .line 74
    if-eq v0, v5, :cond_4

    .line 75
    .line 76
    const/4 v6, 0x3

    .line 77
    if-eq v0, v6, :cond_3

    .line 78
    .line 79
    if-eq v0, v3, :cond_2

    .line 80
    .line 81
    const/4 v6, 0x6

    .line 82
    if-eq v0, v6, :cond_1

    .line 83
    .line 84
    sget-object v0, Lcom/google/android/gms/internal/measurement/a6;->zzc:Lcom/google/android/gms/internal/measurement/a6;

    .line 85
    .line 86
    :goto_0
    move-object v7, v0

    .line 87
    goto :goto_1

    .line 88
    :cond_1
    sget-object v0, Lcom/google/android/gms/internal/measurement/a6;->zzb:Lcom/google/android/gms/internal/measurement/a6;

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_2
    sget-object v0, Lcom/google/android/gms/internal/measurement/a6;->zze:Lcom/google/android/gms/internal/measurement/a6;

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_3
    sget-object v0, Lcom/google/android/gms/internal/measurement/a6;->zza:Lcom/google/android/gms/internal/measurement/a6;

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_4
    sget-object v0, Lcom/google/android/gms/internal/measurement/a6;->zzd:Lcom/google/android/gms/internal/measurement/a6;

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :goto_1
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, Lcom/google/android/gms/internal/measurement/q;

    .line 105
    .line 106
    iget-object v1, p1, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 107
    .line 108
    invoke-virtual {v1, p1, v0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v8

    .line 116
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-ne v0, v5, :cond_5

    .line 121
    .line 122
    iget-object v6, v4, Lcom/google/android/gms/internal/measurement/Z5;->c:LJi/d;

    .line 123
    .line 124
    sget-object v9, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 125
    .line 126
    iget-boolean v10, p0, Lcom/google/android/gms/internal/measurement/b6;->c:Z

    .line 127
    .line 128
    iget-boolean v11, p0, Lcom/google/android/gms/internal/measurement/b6;->d:Z

    .line 129
    .line 130
    invoke-virtual/range {v6 .. v11}, LJi/d;->e(Lcom/google/android/gms/internal/measurement/a6;Ljava/lang/String;Ljava/util/List;ZZ)V

    .line 131
    .line 132
    .line 133
    return-object v2

    .line 134
    :cond_5
    new-instance v9, Ljava/util/ArrayList;

    .line 135
    .line 136
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 137
    .line 138
    .line 139
    :goto_2
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    invoke-static {v0, v3}, Ljava/lang/Math;->min(II)I

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    if-ge v5, v0, :cond_6

    .line 148
    .line 149
    invoke-interface {p2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    check-cast v0, Lcom/google/android/gms/internal/measurement/q;

    .line 154
    .line 155
    iget-object v1, p1, Lcom/google/android/gms/internal/measurement/m2;->b:Lcom/google/android/gms/internal/measurement/C;

    .line 156
    .line 157
    invoke-virtual {v1, p1, v0}, Lcom/google/android/gms/internal/measurement/C;->a(Lcom/google/android/gms/internal/measurement/m2;Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/q;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/q;->e()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    add-int/lit8 v5, v5, 0x1

    .line 169
    .line 170
    goto :goto_2

    .line 171
    :cond_6
    iget-object v6, v4, Lcom/google/android/gms/internal/measurement/Z5;->c:LJi/d;

    .line 172
    .line 173
    iget-boolean v10, p0, Lcom/google/android/gms/internal/measurement/b6;->c:Z

    .line 174
    .line 175
    iget-boolean v11, p0, Lcom/google/android/gms/internal/measurement/b6;->d:Z

    .line 176
    .line 177
    invoke-virtual/range {v6 .. v11}, LJi/d;->e(Lcom/google/android/gms/internal/measurement/a6;Ljava/lang/String;Ljava/util/List;ZZ)V

    .line 178
    .line 179
    .line 180
    return-object v2
.end method
