.class public final Lcom/apple/android/music/utils/f;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Landroidx/fragment/app/H;

.field public c:I

.field public final d:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/android/music/utils/f;->a:Landroid/content/Context;

    const/4 p1, 0x1

    .line 3
    iput-boolean p1, p0, Lcom/apple/android/music/utils/f;->d:Z

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/common/activity/TopNavigationActivity;Landroidx/fragment/app/H;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/utils/f;->a:Landroid/content/Context;

    const/4 p1, 0x0

    .line 6
    iput-boolean p1, p0, Lcom/apple/android/music/utils/f;->d:Z

    .line 7
    iput-object p2, p0, Lcom/apple/android/music/utils/f;->b:Landroidx/fragment/app/H;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 9

    .line 1
    const-string v0, "0"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    sget-object v2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v3, v2, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iget v2, v2, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 23
    .line 24
    iput v2, p0, Lcom/apple/android/music/utils/f;->c:I
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catch_0
    iput v1, p0, Lcom/apple/android/music/utils/f;->c:I

    .line 28
    .line 29
    :goto_0
    :try_start_1
    sget-object v1, Lja/c;->a:Lja/c;

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    sget-object v2, Lja/c;->j:LO2/e$a;

    .line 39
    .line 40
    invoke-virtual {v1, v2, v0}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Ljava/lang/String;

    .line 45
    .line 46
    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 47
    .line 48
    .line 49
    move-result-wide v1
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 50
    goto :goto_1

    .line 51
    :catch_1
    const-wide/16 v1, 0x0

    .line 52
    .line 53
    :goto_1
    sget-object v3, Lja/c;->a:Lja/c;

    .line 54
    .line 55
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 63
    .line 64
    sget-object v6, Lja/c;->l:LO2/e$a;

    .line 65
    .line 66
    invoke-virtual {v4, v6, v5}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    check-cast v4, Ljava/lang/Boolean;

    .line 71
    .line 72
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    if-eqz v4, :cond_0

    .line 77
    .line 78
    iget v4, p0, Lcom/apple/android/music/utils/f;->c:I

    .line 79
    .line 80
    int-to-double v7, v4

    .line 81
    cmpg-double v1, v7, v1

    .line 82
    .line 83
    if-gez v1, :cond_0

    .line 84
    .line 85
    invoke-virtual {p0}, Lcom/apple/android/music/utils/f;->c()V

    .line 86
    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 90
    .line 91
    .line 92
    move-result-wide v1

    .line 93
    iget-boolean v4, p0, Lcom/apple/android/music/utils/f;->d:Z

    .line 94
    .line 95
    const-string v7, "value"

    .line 96
    .line 97
    if-eqz v4, :cond_1

    .line 98
    .line 99
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-static {v0, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    sget-object v2, Lja/c;->k:LO2/e$a;

    .line 114
    .line 115
    invoke-virtual {v1, v2, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0}, Lcom/apple/android/music/utils/f;->b()V

    .line 119
    .line 120
    .line 121
    goto :goto_3

    .line 122
    :cond_1
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-virtual {v3, v6, v5}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    :try_start_2
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    sget-object v4, Lja/c;->k:LO2/e$a;

    .line 134
    .line 135
    invoke-virtual {v3, v4, v0}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    check-cast v0, Ljava/lang/String;

    .line 140
    .line 141
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 142
    .line 143
    .line 144
    move-result-wide v3
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_2

    .line 145
    goto :goto_2

    .line 146
    :catch_2
    const-wide/16 v3, 0x0

    .line 147
    .line 148
    :goto_2
    sub-long v3, v1, v3

    .line 149
    .line 150
    const-wide/32 v5, 0x5265c00

    .line 151
    .line 152
    .line 153
    cmp-long v0, v3, v5

    .line 154
    .line 155
    if-lez v0, :cond_2

    .line 156
    .line 157
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-static {v0, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    sget-object v1, Lja/c;->a:Lja/c;

    .line 165
    .line 166
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    .line 168
    .line 169
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    sget-object v2, Lja/c;->k:LO2/e$a;

    .line 174
    .line 175
    invoke-virtual {v1, v2, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p0}, Lcom/apple/android/music/utils/f;->b()V

    .line 179
    .line 180
    .line 181
    :cond_2
    :goto_3
    return-void
.end method

.method public final b()V
    .locals 5

    .line 1
    sget-object v0, Lkb/f;->a:Lcom/google/gson/Gson;

    .line 2
    .line 3
    new-instance v0, Lkb/a;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v1, LMh/a;

    .line 9
    .line 10
    invoke-direct {v1, v0}, LMh/a;-><init>(Lzh/p;)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v1, v0}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Lcom/apple/android/music/utils/f$a;

    .line 22
    .line 23
    invoke-direct {v1, p0}, Lcom/apple/android/music/utils/f$a;-><init>(Lcom/apple/android/music/utils/f;)V

    .line 24
    .line 25
    .line 26
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 27
    .line 28
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    new-instance v3, LG8/i;

    .line 32
    .line 33
    const/4 v4, 0x6

    .line 34
    invoke-direct {v3, p0, v4}, LG8/i;-><init>(Ljava/lang/Object;I)V

    .line 35
    .line 36
    .line 37
    iput-object v3, v2, Lcom/apple/android/music/common/D0;->a:LDh/e;

    .line 38
    .line 39
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {v0, v1, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final c()V
    .locals 3

    .line 1
    const-class v0, Lcc/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Lcom/apple/android/music/utils/f;->b:Landroidx/fragment/app/H;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lcc/a;

    .line 14
    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    new-instance v1, Lcc/a;

    .line 18
    .line 19
    invoke-direct {v1}, Lcc/a;-><init>()V

    .line 20
    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-virtual {v1, v2}, Landroidx/fragment/app/DialogFragment;->setCancelable(Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, p0, v0}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method
