.class public final Lmg/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lmg/a;


# static fields
.field public static volatile c:Lmg/b;


# instance fields
.field public final a:LQe/a;

.field public final b:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method public constructor <init>(LQe/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lmg/b;->a:LQe/a;

    .line 8
    .line 9
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 10
    .line 11
    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lmg/b;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    sget-object v2, Lng/a;->c:LUf/l0;

    .line 4
    .line 5
    invoke-virtual {v2, p1}, LUf/E;->contains(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    goto/16 :goto_5

    .line 12
    .line 13
    :cond_0
    sget-object v2, Lng/a;->b:LUf/l0;

    .line 14
    .line 15
    invoke-virtual {v2, p2}, LUf/E;->contains(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    sget-object v2, Lng/a;->d:LUf/l0;

    .line 23
    .line 24
    iget v3, v2, LUf/l0;->d:I

    .line 25
    .line 26
    move v4, v0

    .line 27
    :cond_2
    if-ge v4, v3, :cond_3

    .line 28
    .line 29
    invoke-virtual {v2, v4}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    add-int/2addr v4, v1

    .line 34
    check-cast v5, Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {p3, v5}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-eqz v5, :cond_2

    .line 41
    .line 42
    :goto_0
    move v2, v0

    .line 43
    goto :goto_1

    .line 44
    :cond_3
    move v2, v1

    .line 45
    :goto_1
    if-nez v2, :cond_4

    .line 46
    .line 47
    goto/16 :goto_5

    .line 48
    .line 49
    :cond_4
    const-string v2, "_cmp"

    .line 50
    .line 51
    invoke-virtual {v2, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-nez v2, :cond_5

    .line 56
    .line 57
    :goto_2
    move v0, v1

    .line 58
    goto/16 :goto_4

    .line 59
    .line 60
    :cond_5
    sget-object v2, Lng/a;->c:LUf/l0;

    .line 61
    .line 62
    invoke-virtual {v2, p1}, LUf/E;->contains(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_6

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_6
    sget-object v2, Lng/a;->d:LUf/l0;

    .line 70
    .line 71
    iget v3, v2, LUf/l0;->d:I

    .line 72
    .line 73
    move v4, v0

    .line 74
    :cond_7
    if-ge v4, v3, :cond_8

    .line 75
    .line 76
    invoke-virtual {v2, v4}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    add-int/2addr v4, v1

    .line 81
    check-cast v5, Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {p3, v5}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    if-eqz v5, :cond_7

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const-string v2, "_cis"

    .line 91
    .line 92
    const/4 v3, -0x1

    .line 93
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    sparse-switch v4, :sswitch_data_0

    .line 98
    .line 99
    .line 100
    goto :goto_3

    .line 101
    :sswitch_0
    const-string v4, "fiam"

    .line 102
    .line 103
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    if-nez v4, :cond_9

    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_9
    const/4 v3, 0x2

    .line 111
    goto :goto_3

    .line 112
    :sswitch_1
    const-string v4, "fdl"

    .line 113
    .line 114
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    if-nez v4, :cond_a

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_a
    move v3, v1

    .line 122
    goto :goto_3

    .line 123
    :sswitch_2
    const-string v4, "fcm"

    .line 124
    .line 125
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v4

    .line 129
    if-nez v4, :cond_b

    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_b
    move v3, v0

    .line 133
    :goto_3
    packed-switch v3, :pswitch_data_0

    .line 134
    .line 135
    .line 136
    goto :goto_4

    .line 137
    :pswitch_0
    const-string v0, "fiam_integration"

    .line 138
    .line 139
    invoke-virtual {p3, v2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    goto :goto_2

    .line 143
    :pswitch_1
    const-string v0, "fdl_integration"

    .line 144
    .line 145
    invoke-virtual {p3, v2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    goto :goto_2

    .line 149
    :pswitch_2
    const-string v0, "fcm_integration"

    .line 150
    .line 151
    invoke-virtual {p3, v2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :goto_4
    if-nez v0, :cond_c

    .line 156
    .line 157
    :goto_5
    return-void

    .line 158
    :cond_c
    const-string v0, "clx"

    .line 159
    .line 160
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    if-eqz v0, :cond_d

    .line 165
    .line 166
    const-string v0, "_ae"

    .line 167
    .line 168
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    if-eqz v0, :cond_d

    .line 173
    .line 174
    const-string v0, "_r"

    .line 175
    .line 176
    const-wide/16 v1, 0x1

    .line 177
    .line 178
    invoke-virtual {p3, v0, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 179
    .line 180
    .line 181
    :cond_d
    iget-object p0, p0, Lmg/b;->a:LQe/a;

    .line 182
    .line 183
    iget-object p0, p0, LQe/a;->a:Lcom/google/android/gms/internal/measurement/C0;

    .line 184
    .line 185
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 186
    .line 187
    .line 188
    new-instance v0, Lcom/google/android/gms/internal/measurement/Z0;

    .line 189
    .line 190
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/google/android/gms/internal/measurement/Z0;-><init>(Lcom/google/android/gms/internal/measurement/C0;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/measurement/C0;->b(Lcom/google/android/gms/internal/measurement/C0$a;)V

    .line 194
    .line 195
    .line 196
    return-void

    .line 197
    :sswitch_data_0
    .sparse-switch
        0x18b50 -> :sswitch_2
        0x18b6e -> :sswitch_1
        0x2ff42f -> :sswitch_0
    .end sparse-switch

    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final b(Ljava/lang/String;LB1/e;)LG4/L;
    .locals 3

    .line 1
    sget-object v0, Lng/a;->c:LUf/l0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LUf/E;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iget-object v2, p0, Lmg/b;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {v2, p1}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v2, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    const-string v0, "fiam"

    .line 33
    .line 34
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    iget-object p0, p0, Lmg/b;->a:LQe/a;

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    new-instance v0, Lng/c;

    .line 43
    .line 44
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object p2, v0, Lng/c;->b:LB1/e;

    .line 48
    .line 49
    new-instance p2, Lng/b;

    .line 50
    .line 51
    invoke-direct {p2, v0}, Lng/b;-><init>(Lng/c;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, p2}, LQe/a;->a(LQe/a$a;)V

    .line 55
    .line 56
    .line 57
    new-instance p0, Ljava/util/HashSet;

    .line 58
    .line 59
    invoke-direct {p0}, Ljava/util/HashSet;-><init>()V

    .line 60
    .line 61
    .line 62
    iput-object p0, v0, Lng/c;->a:Ljava/util/HashSet;

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    const-string v0, "clx"

    .line 66
    .line 67
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    new-instance v0, Lng/e;

    .line 74
    .line 75
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 76
    .line 77
    .line 78
    iput-object p2, v0, Lng/e;->a:LB1/e;

    .line 79
    .line 80
    new-instance p2, Lng/d;

    .line 81
    .line 82
    invoke-direct {p2, v0}, Lng/d;-><init>(Lng/e;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0, p2}, LQe/a;->a(LQe/a$a;)V

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_3
    move-object v0, v1

    .line 90
    :goto_0
    if-eqz v0, :cond_4

    .line 91
    .line 92
    invoke-virtual {v2, p1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    new-instance p0, LG4/L;

    .line 96
    .line 97
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 98
    .line 99
    .line 100
    return-object p0

    .line 101
    :cond_4
    :goto_1
    return-object v1
.end method

.method public final c(Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Lng/a;->c:LUf/l0;

    .line 2
    .line 3
    const-string v1, "fcm"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LUf/E;->contains(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object p0, p0, Lmg/b;->a:LQe/a;

    .line 13
    .line 14
    iget-object p0, p0, LQe/a;->a:Lcom/google/android/gms/internal/measurement/C0;

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    new-instance v0, Lcom/google/android/gms/internal/measurement/E0;

    .line 20
    .line 21
    invoke-direct {v0, p0, p1}, Lcom/google/android/gms/internal/measurement/E0;-><init>(Lcom/google/android/gms/internal/measurement/C0;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/measurement/C0;->b(Lcom/google/android/gms/internal/measurement/C0$a;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
