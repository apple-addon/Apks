.class public final Lׅ/ia2;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static A:Z

.field public static X:Landroid/content/SharedPreferences;

.field public static final Х:Landroid/content/IntentFilter;

.field public static final х:Landroid/content/IntentFilter;


# instance fields
.field public final B:Ljava/lang/Object;

.field public final А:Ljava/util/ArrayList;

.field public final В:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/IntentFilter;

    .line 2
    .line 3
    const-string v1, "com.auris.audioplayer.TRACK_CHANGED"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lׅ/ia2;->х:Landroid/content/IntentFilter;

    .line 9
    .line 10
    new-instance v0, Landroid/content/IntentFilter;

    .line 11
    .line 12
    const-string v1, "com.auris.audioplayer.STATUS_CHANGED"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lׅ/ia2;->Х:Landroid/content/IntentFilter;

    .line 18
    .line 19
    new-instance v0, Landroid/content/IntentFilter;

    .line 20
    .line 21
    const-string v1, "com.auris.audioplayer.PLAYING_MODE_CHANGED"

    .line 22
    .line 23
    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lׅ/ia2;->B:Ljava/lang/Object;

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v0, p0, Lׅ/ia2;->А:Ljava/util/ArrayList;

    .line 4
    const-string v0, "power"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/PowerManager;

    if-eqz v0, :cond_0

    .line 5
    iput-object p1, p0, Lׅ/ia2;->В:Landroid/content/Context;

    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    throw p1
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/auris/audioplayer/widgetpackcommon/В;)V
    .locals 1

    .line 7
    invoke-direct {p0, p1}, Lׅ/ia2;-><init>(Landroid/content/Context;)V

    .line 8
    iget-object p1, p0, Lׅ/ia2;->B:Ljava/lang/Object;

    monitor-enter p1

    .line 9
    :try_start_0
    iget-object v0, p0, Lׅ/ia2;->А:Ljava/util/ArrayList;

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 10
    monitor-exit p1

    return-void

    :catchall_0
    move-exception p2

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public static B(Landroid/content/Context;)Landroid/content/SharedPreferences;
    .locals 2

    .line 1
    sget-object v0, Lׅ/ia2;->X:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "appwidgets"

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sput-object p0, Lׅ/ia2;->X:Landroid/content/SharedPreferences;

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    return-object v0
.end method


# virtual methods
.method public final A(Lׅ/ga2;ZZ)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ia2;->B:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    if-nez p3, :cond_0

    .line 7
    .line 8
    :try_start_0
    sget-boolean p2, Lׅ/ia2;->A:Z

    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    monitor-exit v0

    .line 14
    return p1

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p2, 0x0

    .line 18
    invoke-virtual {p0, p1, p2}, Lׅ/ia2;->А(Lׅ/ga2;[I)V

    .line 19
    .line 20
    .line 21
    monitor-exit v0

    .line 22
    const/4 p1, 0x1

    .line 23
    return p1

    .line 24
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw p1
.end method

.method public final А(Lׅ/ga2;[I)V
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/ia2;->В:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/ia2;->B(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    iget-object v0, p0, Lׅ/ia2;->А:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v7

    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    if-ge v1, v7, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    add-int/lit8 v8, v1, 0x1

    .line 21
    .line 22
    check-cast v2, Lׅ/xe0;

    .line 23
    .line 24
    const/4 v5, 0x0

    .line 25
    move-object v1, v2

    .line 26
    check-cast v1, Lcom/auris/audioplayer/widgetpackcommon/В;

    .line 27
    .line 28
    iget-object v2, p0, Lׅ/ia2;->В:Landroid/content/Context;

    .line 29
    .line 30
    move-object v6, p1

    .line 31
    move-object v4, p2

    .line 32
    invoke-virtual/range {v1 .. v6}, Lcom/auris/audioplayer/widgetpackcommon/В;->А(Landroid/content/Context;Landroid/content/SharedPreferences;[IZLׅ/ga2;)Lׅ/ga2;

    .line 33
    .line 34
    .line 35
    move v1, v8

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move-object v6, p1

    .line 38
    iget-boolean p1, v6, Lׅ/ga2;->B:Z

    .line 39
    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    sget-boolean p1, Lׅ/ia2;->A:Z

    .line 43
    .line 44
    if-nez p1, :cond_1

    .line 45
    .line 46
    const/4 p1, 0x1

    .line 47
    sput-boolean p1, Lׅ/ia2;->A:Z

    .line 48
    .line 49
    :cond_1
    return-void
.end method

.method public final В(Landroid/content/Context;)Lׅ/ga2;
    .locals 13

    .line 1
    new-instance v0, Lׅ/ga2;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/ga2;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    sget-object v2, Lׅ/ia2;->Х:Landroid/content/IntentFilter;

    .line 8
    .line 9
    invoke-virtual {p1, v1, v2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    const-string v4, "paused"

    .line 18
    .line 19
    invoke-virtual {v1, v4, v3}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    xor-int/2addr v4, v3

    .line 24
    iput-boolean v4, v0, Lׅ/ga2;->H:Z

    .line 25
    .line 26
    const-string v4, "api"

    .line 27
    .line 28
    invoke-virtual {v1, v4, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    iput v1, v0, Lׅ/ga2;->В:I

    .line 33
    .line 34
    :cond_0
    sget-object v1, Lׅ/x11;->О:Lׅ/ey1;

    .line 35
    .line 36
    iget-object v1, v1, Lׅ/fy1;->А:Ljava/lang/String;

    .line 37
    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-lez v1, :cond_2

    .line 45
    .line 46
    iput-boolean v3, v0, Lׅ/ga2;->B:Z

    .line 47
    .line 48
    sget-object v1, Lׅ/x11;->O:Lׅ/ey1;

    .line 49
    .line 50
    iget-object v1, v1, Lׅ/fy1;->А:Ljava/lang/String;

    .line 51
    .line 52
    iput-object v1, v0, Lׅ/ga2;->А:Ljava/lang/String;

    .line 53
    .line 54
    sget-object v1, Lׅ/x11;->о:Lׅ/ey1;

    .line 55
    .line 56
    iget-object v1, v1, Lׅ/fy1;->А:Ljava/lang/String;

    .line 57
    .line 58
    iput-object v1, v0, Lׅ/ga2;->A:Ljava/lang/String;

    .line 59
    .line 60
    sget-object v1, Lׅ/x11;->o:Lׅ/ey1;

    .line 61
    .line 62
    iget-object v1, v1, Lׅ/fy1;->А:Ljava/lang/String;

    .line 63
    .line 64
    iput-object v1, v0, Lׅ/ga2;->х:Ljava/lang/String;

    .line 65
    .line 66
    sget-object v1, Lׅ/x11;->C:Lׅ/pg0;

    .line 67
    .line 68
    iget v1, v1, Lׅ/qg0;->А:I

    .line 69
    .line 70
    iput v1, v0, Lׅ/ga2;->x:I

    .line 71
    .line 72
    sget-object v1, Lׅ/x11;->P:Lׅ/pg0;

    .line 73
    .line 74
    iget v1, v1, Lׅ/qg0;->А:I

    .line 75
    .line 76
    iput v1, v0, Lׅ/ga2;->X:I

    .line 77
    .line 78
    sget-object v1, Lׅ/x11;->С:Lׅ/hh;

    .line 79
    .line 80
    iget-boolean v1, v1, Lׅ/ih;->А:Z

    .line 81
    .line 82
    iput-boolean v1, v0, Lׅ/ga2;->Х:Z

    .line 83
    .line 84
    const/16 v1, 0x40

    .line 85
    .line 86
    iput v1, v0, Lׅ/ga2;->y:I

    .line 87
    .line 88
    sget-object v1, Lׅ/x11;->p:Lׅ/pg0;

    .line 89
    .line 90
    iget v1, v1, Lׅ/qg0;->А:I

    .line 91
    .line 92
    iput v1, v0, Lׅ/ga2;->Р:I

    .line 93
    .line 94
    sget-object v1, Lׅ/x11;->р:Lׅ/pg0;

    .line 95
    .line 96
    iget v1, v1, Lׅ/qg0;->А:I

    .line 97
    .line 98
    iput v1, v0, Lׅ/ga2;->P:I

    .line 99
    .line 100
    sget-object v1, Lׅ/x11;->c:Lׅ/yn0;

    .line 101
    .line 102
    iget-wide v7, v1, Lׅ/zn0;->B:J

    .line 103
    .line 104
    const-wide/16 v1, 0x0

    .line 105
    .line 106
    cmp-long v4, v7, v1

    .line 107
    .line 108
    if-eqz v4, :cond_3

    .line 109
    .line 110
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    const-string v1, "__AAProvider"

    .line 115
    .line 116
    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    check-cast p1, Lׅ/q3;

    .line 121
    .line 122
    move-object v4, p1

    .line 123
    check-cast v4, Lׅ/i;

    .line 124
    .line 125
    invoke-virtual {v4}, Lׅ/i;->B()V

    .line 126
    .line 127
    .line 128
    const-wide/16 v1, -0x2

    .line 129
    .line 130
    cmp-long p1, v7, v1

    .line 131
    .line 132
    if-nez p1, :cond_1

    .line 133
    .line 134
    const/4 v3, 0x2

    .line 135
    const/4 v9, 0x2

    .line 136
    goto :goto_0

    .line 137
    :cond_1
    const/4 v9, 0x1

    .line 138
    :goto_0
    new-instance v11, Lׅ/ha2;

    .line 139
    .line 140
    invoke-direct {v11, p0, v0, v4}, Lׅ/ha2;-><init>(Lׅ/ia2;Lׅ/ga2;Lׅ/i;)V

    .line 141
    .line 142
    .line 143
    const/4 v12, 0x0

    .line 144
    const/high16 v5, -0x80000000

    .line 145
    .line 146
    const/16 v6, 0x24

    .line 147
    .line 148
    const/4 v10, 0x0

    .line 149
    invoke-virtual/range {v4 .. v12}, Lׅ/i;->O(IIJIILׅ/t;Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    new-instance p1, Landroid/os/Handler;

    .line 153
    .line 154
    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    .line 155
    .line 156
    .line 157
    new-instance v1, Lׅ/zp1;

    .line 158
    .line 159
    const/16 v2, 0x15

    .line 160
    .line 161
    invoke-direct {v1, v2, v4}, Lׅ/zp1;-><init>(ILjava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    const-wide/16 v2, 0x1388

    .line 165
    .line 166
    invoke-virtual {p1, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 167
    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_2
    iput-boolean v2, v0, Lׅ/ga2;->B:Z

    .line 171
    .line 172
    iput v2, v0, Lׅ/ga2;->Р:I

    .line 173
    .line 174
    iput v2, v0, Lׅ/ga2;->P:I

    .line 175
    .line 176
    :cond_3
    :goto_1
    const/16 p1, 0xc8

    .line 177
    .line 178
    iput p1, v0, Lׅ/ga2;->В:I

    .line 179
    .line 180
    return-object v0
.end method
