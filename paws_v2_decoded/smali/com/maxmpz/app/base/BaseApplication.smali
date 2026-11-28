.class public abstract Lcom/maxmpz/app/base/BaseApplication;
.super Lcom/maxmpz/widget/app/BasePowerWidgetApplication;
.source "_"


# static fields
.field public static r:Lcom/maxmpz/app/base/BaseApplication;

.field public static s:Z

.field public static t:I


# instance fields
.field public C:Lׅ/yq;

.field public O:Lׅ/e10;

.field public final a:Ljava/lang/Object;

.field public b:Lׅ/z42;

.field public c:Lcom/maxmpz/milk/data/MilkRestProvider;

.field public d:Lׅ/sv1;

.field public e:Landroid/content/res/Resources;

.field public f:Landroid/content/res/Resources$Theme;

.field public g:Z

.field public h:Ljava/io/File;

.field public i:Lׅ/l00;

.field public final j:Lׅ/s8;

.field public final k:Lׅ/br;

.field public final l:Lׅ/ir;

.field public final m:Lׅ/t0;

.field public final n:Lׅ/rc;

.field public o:Z

.field public p:Lׅ/bf1;

.field public final q:Lׅ/rc;

.field public О:Lׅ/g31;

.field public С:Lcom/maxmpz/audioplayer/rest/RestProvider;

.field public о:Z

.field public р:I

.field public с:Lׅ/a42;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, -0x80000000

    .line 5
    .line 6
    iput v0, p0, Lcom/maxmpz/app/base/BaseApplication;->р:I

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Lcom/maxmpz/app/base/BaseApplication;->о:Z

    .line 10
    .line 11
    new-instance v0, Ljava/lang/Object;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->a:Ljava/lang/Object;

    .line 17
    .line 18
    new-instance v0, Lׅ/s8;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lׅ/s8;-><init>(Lcom/maxmpz/app/base/BaseApplication;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->j:Lׅ/s8;

    .line 24
    .line 25
    new-instance v0, Lׅ/br;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->k:Lׅ/br;

    .line 31
    .line 32
    new-instance v0, Lׅ/ir;

    .line 33
    .line 34
    invoke-direct {v0, p0}, Lׅ/ir;-><init>(Lcom/maxmpz/app/base/BaseApplication;)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->l:Lׅ/ir;

    .line 38
    .line 39
    new-instance v0, Lׅ/t0;

    .line 40
    .line 41
    new-instance v1, Lׅ/y0;

    .line 42
    .line 43
    const/4 v2, 0x1

    .line 44
    invoke-direct {v1, v2, p0}, Lׅ/y0;-><init>(ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    const/16 v2, 0xc

    .line 48
    .line 49
    invoke-direct {v0, v2, v1}, Lׅ/t0;-><init>(ILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->m:Lׅ/t0;

    .line 53
    .line 54
    new-instance v0, Lׅ/rc;

    .line 55
    .line 56
    const/4 v1, 0x0

    .line 57
    invoke-direct {v0, p0, v1}, Lׅ/rc;-><init>(Lcom/maxmpz/app/base/BaseApplication;I)V

    .line 58
    .line 59
    .line 60
    iput-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->n:Lׅ/rc;

    .line 61
    .line 62
    new-instance v0, Lׅ/rc;

    .line 63
    .line 64
    const/4 v1, 0x1

    .line 65
    invoke-direct {v0, p0, v1}, Lׅ/rc;-><init>(Lcom/maxmpz/app/base/BaseApplication;I)V

    .line 66
    .line 67
    .line 68
    iput-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->q:Lׅ/rc;

    .line 69
    .line 70
    sput-object p0, Lcom/maxmpz/app/base/BaseApplication;->r:Lcom/maxmpz/app/base/BaseApplication;

    .line 71
    .line 72
    return-void
.end method

.method public static getInstance()Landroid/app/Application;
    .locals 1

    .line 1
    sget-object v0, Lcom/maxmpz/app/base/BaseApplication;->r:Lcom/maxmpz/app/base/BaseApplication;

    .line 2
    .line 3
    return-object v0
.end method

.method public static О(Landroid/content/Context;)I
    .locals 3

    .line 1
    sget v0, Lcom/maxmpz/app/base/BaseApplication;->t:I

    .line 2
    .line 3
    const-string v1, "BaseApplication"

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {v2, p0, v0}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    iget v0, p0, Landroid/content/pm/PackageInfo;->versionCode:I
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception p0

    .line 24
    const-string v2, "can\'t get package info"

    .line 25
    .line 26
    invoke-static {v1, v2, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 27
    .line 28
    .line 29
    :goto_0
    sput v0, Lcom/maxmpz/app/base/BaseApplication;->t:I

    .line 30
    .line 31
    :cond_0
    sget p0, Lcom/maxmpz/app/base/BaseApplication;->t:I

    .line 32
    .line 33
    const/16 v0, 0x3e7

    .line 34
    .line 35
    if-ge p0, v0, :cond_1

    .line 36
    .line 37
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    const-string v2, "getBuildNumber raw buildNum="

    .line 40
    .line 41
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    return p0

    .line 55
    :cond_1
    div-int/lit16 p0, p0, 0x3e8

    .line 56
    .line 57
    return p0
.end method


# virtual methods
.method public abstract C(Z)V
.end method

.method public final H(Landroid/content/Context;Landroid/content/res/Configuration;Z)I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->d:Lׅ/sv1;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/sv1;->Р:Lׅ/sx1;

    .line 6
    .line 7
    iget-object v1, v0, Lׅ/sx1;->x:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lׅ/l42;

    .line 10
    .line 11
    invoke-virtual {v1}, Lׅ/l42;->B()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    invoke-static {}, Lׅ/my1;->X()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    const/16 v4, 0x64

    .line 22
    .line 23
    if-ne v3, v4, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-static {p1}, Lׅ/h0;->р(Landroid/content/Context;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    iput-boolean p1, v0, Lׅ/sx1;->B:Z

    .line 31
    .line 32
    iget-object p1, v0, Lׅ/sx1;->y:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p1, Lׅ/l42;

    .line 35
    .line 36
    invoke-virtual {p1, p2}, Lׅ/l42;->A(Landroid/content/res/Configuration;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, p1}, Lׅ/sx1;->B(Lׅ/l42;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1}, Lׅ/l42;->B()Z

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    if-nez p2, :cond_1

    .line 47
    .line 48
    if-nez v2, :cond_1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    invoke-virtual {p1, v1, p3}, Lׅ/l42;->А(Lׅ/l42;Z)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_2

    .line 56
    .line 57
    const/4 p1, 0x1

    .line 58
    return p1

    .line 59
    :cond_2
    const/4 p1, 0x2

    .line 60
    return p1

    .line 61
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 62
    return p1
.end method

.method public final K()V
    .locals 7

    .line 1
    invoke-super {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->K()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Landroid/app/Application;->getFilesDir()Ljava/io/File;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->h:Ljava/io/File;

    .line 9
    .line 10
    new-instance v0, Lׅ/l00;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Lׅ/l00;-><init>(Lcom/maxmpz/app/base/BaseApplication;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->i:Lׅ/l00;

    .line 16
    .line 17
    sget v0, Lׅ/y70;->В:I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/maxmpz/app/base/BaseApplication;->С()V

    .line 20
    .line 21
    .line 22
    new-instance v0, Ljava/io/File;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/maxmpz/app/base/BaseApplication;->getFilesDir()Ljava/io/File;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-string v2, "fsprefs"

    .line 29
    .line 30
    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sput-object v0, Lׅ/c20;->K:Ljava/io/File;

    .line 34
    .line 35
    sget-object v0, Lׅ/o8;->B:Lׅ/o8;

    .line 36
    .line 37
    sget-object v1, Lׅ/a42;->x:Lׅ/xz1;

    .line 38
    .line 39
    const/4 v2, 0x5

    .line 40
    if-nez v1, :cond_0

    .line 41
    .line 42
    new-instance v1, Lׅ/xz1;

    .line 43
    .line 44
    invoke-direct {v1, v2, p0}, Lׅ/xz1;-><init>(ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    sput-object v1, Lׅ/a42;->x:Lׅ/xz1;

    .line 48
    .line 49
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    sput-object v1, Lׅ/o8;->А:Lׅ/ot0;

    .line 53
    .line 54
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 55
    .line 56
    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lׅ/m30;->K:Ljava/lang/ref/WeakReference;

    .line 60
    .line 61
    new-instance v0, Ljava/io/File;

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/maxmpz/app/base/BaseApplication;->getFilesDir()Ljava/io/File;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    const-string v3, "fsp"

    .line 68
    .line 69
    invoke-direct {v0, v1, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    sput-object v0, Lׅ/m30;->у:Ljava/io/File;

    .line 73
    .line 74
    sget-object v0, Lׅ/e51;->B:Lׅ/e51;

    .line 75
    .line 76
    sget-object v1, Lׅ/a42;->x:Lׅ/xz1;

    .line 77
    .line 78
    if-nez v1, :cond_1

    .line 79
    .line 80
    new-instance v1, Lׅ/xz1;

    .line 81
    .line 82
    invoke-direct {v1, v2, p0}, Lׅ/xz1;-><init>(ILjava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    sput-object v1, Lׅ/a42;->x:Lׅ/xz1;

    .line 86
    .line 87
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    sput-object v1, Lׅ/e51;->А:Lׅ/ot0;

    .line 91
    .line 92
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 93
    .line 94
    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    sput-object v0, Lׅ/uy;->X:Ljava/lang/ref/WeakReference;

    .line 98
    .line 99
    iget-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->h:Ljava/io/File;

    .line 100
    .line 101
    sget-object v1, Lׅ/yn1;->y:Ljava/lang/Object;

    .line 102
    .line 103
    monitor-enter v1

    .line 104
    :try_start_0
    sget v2, Lׅ/yn1;->x:I

    .line 105
    .line 106
    const/4 v3, 0x0

    .line 107
    const/4 v4, 0x2

    .line 108
    const/4 v5, 0x1

    .line 109
    if-eqz v2, :cond_3

    .line 110
    .line 111
    if-ne v2, v4, :cond_2

    .line 112
    .line 113
    const/4 v3, 0x1

    .line 114
    :cond_2
    monitor-exit v1

    .line 115
    goto :goto_3

    .line 116
    :catchall_0
    move-exception v0

    .line 117
    goto/16 :goto_5

    .line 118
    .line 119
    :cond_3
    if-eqz v2, :cond_5

    .line 120
    .line 121
    if-ne v2, v4, :cond_4

    .line 122
    .line 123
    const/4 v3, 0x1

    .line 124
    :cond_4
    monitor-exit v1

    .line 125
    goto :goto_3

    .line 126
    :cond_5
    sput v5, Lׅ/yn1;->x:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 127
    .line 128
    :try_start_1
    new-instance v2, Lׅ/ls0;

    .line 129
    .line 130
    const/16 v6, 0x16

    .line 131
    .line 132
    invoke-direct {v2, v6}, Lׅ/ls0;-><init>(I)V

    .line 133
    .line 134
    .line 135
    invoke-static {p0, v0}, Lׅ/yn1;->a(Lcom/maxmpz/app/base/BaseApplication;Ljava/io/File;)Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-nez v0, :cond_6

    .line 140
    .line 141
    const-string v0, "ffmpeg_neon"

    .line 142
    .line 143
    invoke-virtual {v2, p0, v0}, Lׅ/ls0;->z(Lcom/maxmpz/app/base/BaseApplication;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    goto :goto_0

    .line 147
    :catchall_1
    move-exception v0

    .line 148
    goto :goto_1

    .line 149
    :cond_6
    :goto_0
    sget-boolean v0, Lׅ/y70;->А:Z

    .line 150
    .line 151
    if-eqz v0, :cond_7

    .line 152
    .line 153
    invoke-static {}, Landroid/opengl/EGL14;->eglQueryAPI()I

    .line 154
    .line 155
    .line 156
    :cond_7
    const-string v0, "powerampcore"

    .line 157
    .line 158
    invoke-virtual {v2, p0, v0}, Lׅ/ls0;->z(Lcom/maxmpz/app/base/BaseApplication;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    sput v4, Lׅ/yn1;->x:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 162
    .line 163
    const/4 v3, 0x1

    .line 164
    goto :goto_2

    .line 165
    :goto_1
    :try_start_2
    const-string v2, "SoLoader"

    .line 166
    .line 167
    const-string v4, "Failed to load native lib"

    .line 168
    .line 169
    invoke-static {v2, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 170
    .line 171
    .line 172
    const/4 v0, -0x1

    .line 173
    sput v0, Lׅ/yn1;->x:I

    .line 174
    .line 175
    :goto_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 176
    :goto_3
    if-eqz v3, :cond_9

    .line 177
    .line 178
    invoke-virtual {p0}, Lcom/maxmpz/app/base/BaseApplication;->с()V

    .line 179
    .line 180
    .line 181
    sget v0, Lׅ/ty1;->A:I

    .line 182
    .line 183
    if-nez v0, :cond_8

    .line 184
    .line 185
    sput-object p0, Lׅ/ty1;->B:Lcom/maxmpz/app/base/BaseApplication;

    .line 186
    .line 187
    sput-object p0, Lׅ/ty1;->А:Lcom/maxmpz/app/base/BaseApplication;

    .line 188
    .line 189
    goto :goto_4

    .line 190
    :cond_8
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 191
    .line 192
    const-string v1, "VM initialization already attempted"

    .line 193
    .line 194
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    throw v0

    .line 198
    :cond_9
    :goto_4
    invoke-virtual {p0}, Lcom/maxmpz/app/base/BaseApplication;->р()Lׅ/h41;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    iget-object v1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->A:Lׅ/ex1;

    .line 203
    .line 204
    iget-object v1, v1, Lׅ/ex1;->y:Lׅ/bx1;

    .line 205
    .line 206
    check-cast v1, Lׅ/dx1;

    .line 207
    .line 208
    invoke-virtual {v1, v0}, Lׅ/dx1;->А(Lcom/maxmpz/widget/StateBus;)V

    .line 209
    .line 210
    .line 211
    iget-object v1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->A:Lׅ/ex1;

    .line 212
    .line 213
    invoke-virtual {v1, v0}, Lׅ/ex1;->А(Lcom/maxmpz/widget/StateBus;)V

    .line 214
    .line 215
    .line 216
    new-instance v0, Lׅ/fx1;

    .line 217
    .line 218
    invoke-direct {v0, p0}, Lׅ/fx1;-><init>(Lcom/maxmpz/app/base/BaseApplication;)V

    .line 219
    .line 220
    .line 221
    iget-object v1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->A:Lׅ/ex1;

    .line 222
    .line 223
    iget-object v1, v1, Lׅ/ex1;->y:Lׅ/bx1;

    .line 224
    .line 225
    check-cast v1, Lׅ/dx1;

    .line 226
    .line 227
    invoke-virtual {v1, v0}, Lׅ/dx1;->А(Lcom/maxmpz/widget/StateBus;)V

    .line 228
    .line 229
    .line 230
    iget-object v1, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->A:Lׅ/ex1;

    .line 231
    .line 232
    invoke-virtual {v1, v0}, Lׅ/ex1;->А(Lcom/maxmpz/widget/StateBus;)V

    .line 233
    .line 234
    .line 235
    return-void

    .line 236
    :goto_5
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 237
    throw v0
.end method

.method public final O()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/app/base/BaseApplication;->р:I

    .line 2
    .line 3
    const/high16 v1, -0x80000000

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public abstract P()[Lׅ/j3;
.end method

.method public final X()I
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/maxmpz/app/base/BaseApplication;->О(Landroid/content/Context;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public a(Lׅ/sv1;Ljava/lang/String;ILandroid/content/res/Resources$Theme;)V
    .locals 0

    .line 1
    iget-object p1, p1, Lׅ/sv1;->А:Landroid/content/res/Resources;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->e:Landroid/content/res/Resources;

    .line 4
    .line 5
    iput-object p4, p0, Lcom/maxmpz/app/base/BaseApplication;->f:Landroid/content/res/Resources$Theme;

    .line 6
    .line 7
    sput-object p4, Lׅ/ra0;->X:Landroid/content/res/Resources$Theme;

    .line 8
    .line 9
    invoke-virtual {p4}, Landroid/content/res/Resources$Theme;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    sput-object p1, Lׅ/ra0;->A:Landroid/content/res/Resources;

    .line 14
    .line 15
    return-void
.end method

.method public abstract b(II)V
.end method

.method public abstract c(I)V
.end method

.method public getBooleanState(I)Z
    .locals 2

    .line 1
    const v0, 0x7f0d0308

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iget-boolean p1, p0, Lcom/maxmpz/app/base/BaseApplication;->о:Z

    .line 7
    .line 8
    return p1

    .line 9
    :cond_0
    const v0, 0x7f0d03f8

    .line 10
    .line 11
    .line 12
    if-ne p1, v0, :cond_1

    .line 13
    .line 14
    iget-boolean p1, p0, Lcom/maxmpz/app/base/BaseApplication;->o:Z

    .line 15
    .line 16
    return p1

    .line 17
    :cond_1
    const v0, 0x7f0d022c

    .line 18
    .line 19
    .line 20
    if-ne p1, v0, :cond_2

    .line 21
    .line 22
    iget-boolean p1, p0, Lcom/maxmpz/app/base/BaseApplication;->g:Z

    .line 23
    .line 24
    return p1

    .line 25
    :cond_2
    const v0, 0xf0d0157

    .line 26
    .line 27
    .line 28
    const/16 v1, 0xe5

    .line 29
    .line 30
    if-ne p1, v0, :cond_3

    .line 31
    .line 32
    sget-object p1, Lׅ/ji0;->Р:Lׅ/yf0;

    .line 33
    .line 34
    iget p1, p1, Lׅ/zf0;->А:I

    .line 35
    .line 36
    if-lt p1, v1, :cond_8

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_3
    const v0, 0xf0d0158

    .line 40
    .line 41
    .line 42
    if-ne p1, v0, :cond_5

    .line 43
    .line 44
    sget-object p1, Lׅ/ji0;->Р:Lׅ/yf0;

    .line 45
    .line 46
    iget p1, p1, Lׅ/zf0;->А:I

    .line 47
    .line 48
    if-gt p1, v1, :cond_4

    .line 49
    .line 50
    const/4 v0, 0x3

    .line 51
    if-lt p1, v0, :cond_8

    .line 52
    .line 53
    :cond_4
    :goto_0
    const/4 p1, 0x1

    .line 54
    return p1

    .line 55
    :cond_5
    const v0, 0x7f0d043d

    .line 56
    .line 57
    .line 58
    if-ne p1, v0, :cond_6

    .line 59
    .line 60
    const-class p1, Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 61
    .line 62
    invoke-static {p1}, Lcom/maxmpz/audioplayer/common/BaseActivity;->hasStartedNonTempActivity(Ljava/lang/Class;)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    return p1

    .line 67
    :cond_6
    const v0, 0x7f0d071f

    .line 68
    .line 69
    .line 70
    if-ne p1, v0, :cond_7

    .line 71
    .line 72
    invoke-static {p0}, Lׅ/jp;->A(Landroid/content/Context;)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    return p1

    .line 77
    :cond_7
    const v0, 0x7f0d072d

    .line 78
    .line 79
    .line 80
    if-ne p1, v0, :cond_8

    .line 81
    .line 82
    invoke-static {p0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->isProbablyADarkTheme(Landroid/content/Context;)Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    return p1

    .line 87
    :cond_8
    const/4 p1, 0x0

    .line 88
    return p1
.end method

.method public final getFilesDir()Ljava/io/File;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->h:Ljava/io/File;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-super {p0}, Landroid/app/Application;->getFilesDir()Ljava/io/File;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public getIntState(I)I
    .locals 1

    .line 1
    const v0, 0xf0d0157

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    sget-object p1, Lׅ/ji0;->Р:Lׅ/yf0;

    .line 7
    .line 8
    iget p1, p1, Lׅ/zf0;->А:I

    .line 9
    .line 10
    return p1

    .line 11
    :cond_0
    const v0, 0x7f0d043c

    .line 12
    .line 13
    .line 14
    if-ne p1, v0, :cond_3

    .line 15
    .line 16
    iget-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->j:Lׅ/s8;

    .line 17
    .line 18
    if-eqz p1, :cond_2

    .line 19
    .line 20
    sget-object p1, Lׅ/ji0;->Н:Lׅ/ji0;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lׅ/ji0;->e()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    const/4 v0, 0x5

    .line 30
    if-lt p1, v0, :cond_1

    .line 31
    .line 32
    const p1, 0x7f020441

    .line 33
    .line 34
    .line 35
    return p1

    .line 36
    :cond_1
    invoke-static {}, Lׅ/ji0;->e()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-lez p1, :cond_2

    .line 41
    .line 42
    const p1, 0x7f020410

    .line 43
    .line 44
    .line 45
    return p1

    .line 46
    :cond_2
    const/4 p1, 0x0

    .line 47
    return p1

    .line 48
    :cond_3
    const v0, 0xf0d0163

    .line 49
    .line 50
    .line 51
    if-ne p1, v0, :cond_4

    .line 52
    .line 53
    sget-object p1, Lׅ/ji0;->P:Lׅ/yf0;

    .line 54
    .line 55
    iget p1, p1, Lׅ/zf0;->А:I

    .line 56
    .line 57
    return p1

    .line 58
    :cond_4
    invoke-super {p0, p1}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->getIntState(I)I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    return p1
.end method

.method public getObjectState(I)Ljava/lang/Object;
    .locals 1

    .line 1
    const v0, 0x7f0d030a

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1

    .line 11
    :cond_0
    const v0, 0x7f0d030b

    .line 12
    .line 13
    .line 14
    if-ne p1, v0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedActivity()Landroid/app/Activity;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1

    .line 21
    :cond_1
    const v0, 0x7f0d03ec

    .line 22
    .line 23
    .line 24
    if-ne p1, v0, :cond_2

    .line 25
    .line 26
    invoke-static {}, Lcom/maxmpz/widget/app/AlertDialogActivity;->getLastStarted()Lcom/maxmpz/widget/app/AlertDialogActivity;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :cond_2
    const/4 p1, 0x0

    .line 32
    return-object p1
.end method

.method public final getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;
    .locals 0

    .line 1
    const-string p2, "global"

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->с:Lׅ/a42;

    .line 10
    .line 11
    iget-object p1, p1, Lׅ/a42;->B:Lkotlin/Lazy;

    .line 12
    .line 13
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lׅ/m3;

    .line 18
    .line 19
    iget-object p1, p1, Lׅ/m3;->B:Lkotlin/Lazy;

    .line 20
    .line 21
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Landroid/content/SharedPreferences;

    .line 26
    .line 27
    return-object p1

    .line 28
    :cond_0
    sget-object p2, Lׅ/o8;->B:Lׅ/o8;

    .line 29
    .line 30
    invoke-virtual {p2, p1}, Lׅ/ps;->А(Ljava/lang/String;)Lׅ/c20;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method public getStringState(I)Ljava/lang/String;
    .locals 2

    .line 1
    const v0, 0x7f0d0420

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_3

    .line 5
    .line 6
    iget-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->j:Lׅ/s8;

    .line 7
    .line 8
    if-eqz p1, :cond_2

    .line 9
    .line 10
    iget-object p1, p1, Lׅ/s8;->В:Lcom/maxmpz/app/base/BaseApplication;

    .line 11
    .line 12
    sget-object v0, Lׅ/ji0;->Н:Lׅ/ji0;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lׅ/ji0;->e()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x1

    .line 22
    if-lt v0, v1, :cond_0

    .line 23
    .line 24
    invoke-static {}, Lׅ/ji0;->e()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    const-string v0, "x"

    .line 29
    .line 30
    invoke-static {p1, v0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1

    .line 35
    :cond_0
    sget-object v0, Lׅ/ji0;->Р:Lׅ/yf0;

    .line 36
    .line 37
    iget v0, v0, Lׅ/zf0;->А:I

    .line 38
    .line 39
    const/16 v1, 0xe5

    .line 40
    .line 41
    if-lt v0, v1, :cond_1

    .line 42
    .line 43
    const v0, 0x7f0802ec

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    return-object p1

    .line 51
    :cond_1
    const v0, 0x7f0802ea

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    return-object p1

    .line 59
    :cond_2
    const-string p1, ""

    .line 60
    .line 61
    return-object p1

    .line 62
    :cond_3
    const/4 p1, 0x0

    .line 63
    return-object p1
.end method

.method public getSystemService(Ljava/lang/String;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, -0x1

    .line 9
    sparse-switch v0, :sswitch_data_0

    .line 10
    .line 11
    .line 12
    goto/16 :goto_0

    .line 13
    .line 14
    :sswitch_0
    const-string v0, "__PerfBoost"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    goto/16 :goto_0

    .line 23
    .line 24
    :cond_0
    const/16 v1, 0xe

    .line 25
    .line 26
    goto/16 :goto_0

    .line 27
    .line 28
    :sswitch_1
    const-string v0, "__ThemeManager"

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_1

    .line 35
    .line 36
    goto/16 :goto_0

    .line 37
    .line 38
    :cond_1
    const/16 v1, 0xd

    .line 39
    .line 40
    goto/16 :goto_0

    .line 41
    .line 42
    :sswitch_2
    const-string v0, "__DataAPI"

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-nez v0, :cond_2

    .line 49
    .line 50
    goto/16 :goto_0

    .line 51
    .line 52
    :cond_2
    const/16 v1, 0xc

    .line 53
    .line 54
    goto/16 :goto_0

    .line 55
    .line 56
    :sswitch_3
    const-string v0, "__prefs"

    .line 57
    .line 58
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-nez v0, :cond_3

    .line 63
    .line 64
    goto/16 :goto_0

    .line 65
    .line 66
    :cond_3
    const/16 v1, 0xb

    .line 67
    .line 68
    goto/16 :goto_0

    .line 69
    .line 70
    :sswitch_4
    const-string v0, "__DbAPI"

    .line 71
    .line 72
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-nez v0, :cond_4

    .line 77
    .line 78
    goto/16 :goto_0

    .line 79
    .line 80
    :cond_4
    const/16 v1, 0xa

    .line 81
    .line 82
    goto/16 :goto_0

    .line 83
    .line 84
    :sswitch_5
    const-string v0, "__RestProvider"

    .line 85
    .line 86
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-nez v0, :cond_5

    .line 91
    .line 92
    goto/16 :goto_0

    .line 93
    .line 94
    :cond_5
    const/16 v1, 0x9

    .line 95
    .line 96
    goto/16 :goto_0

    .line 97
    .line 98
    :sswitch_6
    const-string v0, "RestLibrary"

    .line 99
    .line 100
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-nez v0, :cond_6

    .line 105
    .line 106
    goto/16 :goto_0

    .line 107
    .line 108
    :cond_6
    const/16 v1, 0x8

    .line 109
    .line 110
    goto/16 :goto_0

    .line 111
    .line 112
    :sswitch_7
    const-string v0, "__Executors"

    .line 113
    .line 114
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-nez v0, :cond_7

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_7
    const/4 v1, 0x7

    .line 122
    goto :goto_0

    .line 123
    :sswitch_8
    const-string v0, "TypedPrefsManager"

    .line 124
    .line 125
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-nez v0, :cond_8

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_8
    const/4 v1, 0x6

    .line 133
    goto :goto_0

    .line 134
    :sswitch_9
    const-string v0, "AppLSHelper"

    .line 135
    .line 136
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-nez v0, :cond_9

    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_9
    const/4 v1, 0x5

    .line 144
    goto :goto_0

    .line 145
    :sswitch_a
    const-string v0, "__agg"

    .line 146
    .line 147
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    if-nez v0, :cond_a

    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_a
    const/4 v1, 0x4

    .line 155
    goto :goto_0

    .line 156
    :sswitch_b
    const-string v0, "ErrorReporter"

    .line 157
    .line 158
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    if-nez v0, :cond_b

    .line 163
    .line 164
    goto :goto_0

    .line 165
    :cond_b
    const/4 v1, 0x3

    .line 166
    goto :goto_0

    .line 167
    :sswitch_c
    const-string v0, "UpdateCheckHelper"

    .line 168
    .line 169
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    if-nez v0, :cond_c

    .line 174
    .line 175
    goto :goto_0

    .line 176
    :cond_c
    const/4 v1, 0x2

    .line 177
    goto :goto_0

    .line 178
    :sswitch_d
    const-string v0, "DataHostUtils"

    .line 179
    .line 180
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    if-nez v0, :cond_d

    .line 185
    .line 186
    goto :goto_0

    .line 187
    :cond_d
    const/4 v1, 0x1

    .line 188
    goto :goto_0

    .line 189
    :sswitch_e
    const-string v0, "MilkRestProvider"

    .line 190
    .line 191
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v0

    .line 195
    if-nez v0, :cond_e

    .line 196
    .line 197
    goto :goto_0

    .line 198
    :cond_e
    const/4 v1, 0x0

    .line 199
    :goto_0
    packed-switch v1, :pswitch_data_0

    .line 200
    .line 201
    .line 202
    invoke-super {p0, p1}, Landroid/app/Application;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    return-object p1

    .line 207
    :pswitch_0
    iget-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->О:Lׅ/g31;

    .line 208
    .line 209
    return-object p1

    .line 210
    :pswitch_1
    iget-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->d:Lׅ/sv1;

    .line 211
    .line 212
    return-object p1

    .line 213
    :pswitch_2
    iget-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->C:Lׅ/yq;

    .line 214
    .line 215
    return-object p1

    .line 216
    :pswitch_3
    iget-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->с:Lׅ/a42;

    .line 217
    .line 218
    iget-object p1, p1, Lׅ/a42;->B:Lkotlin/Lazy;

    .line 219
    .line 220
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    check-cast p1, Lׅ/m3;

    .line 225
    .line 226
    iget-object p1, p1, Lׅ/m3;->B:Lkotlin/Lazy;

    .line 227
    .line 228
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    check-cast p1, Landroid/content/SharedPreferences;

    .line 233
    .line 234
    return-object p1

    .line 235
    :pswitch_4
    iget-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->l:Lׅ/ir;

    .line 236
    .line 237
    return-object p1

    .line 238
    :pswitch_5
    iget-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->С:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 239
    .line 240
    return-object p1

    .line 241
    :pswitch_6
    iget-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->p:Lׅ/bf1;

    .line 242
    .line 243
    return-object p1

    .line 244
    :pswitch_7
    iget-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->O:Lׅ/e10;

    .line 245
    .line 246
    return-object p1

    .line 247
    :pswitch_8
    iget-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->с:Lׅ/a42;

    .line 248
    .line 249
    return-object p1

    .line 250
    :pswitch_9
    iget-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->j:Lׅ/s8;

    .line 251
    .line 252
    return-object p1

    .line 253
    :pswitch_a
    iget-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->с:Lׅ/a42;

    .line 254
    .line 255
    iget-object p1, p1, Lׅ/a42;->B:Lkotlin/Lazy;

    .line 256
    .line 257
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object p1

    .line 261
    check-cast p1, Lׅ/m3;

    .line 262
    .line 263
    return-object p1

    .line 264
    :pswitch_b
    iget-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->i:Lׅ/l00;

    .line 265
    .line 266
    return-object p1

    .line 267
    :pswitch_c
    iget-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->b:Lׅ/z42;

    .line 268
    .line 269
    if-nez p1, :cond_f

    .line 270
    .line 271
    new-instance p1, Lׅ/z42;

    .line 272
    .line 273
    invoke-direct {p1, p0}, Lׅ/z42;-><init>(Lcom/maxmpz/app/base/BaseApplication;)V

    .line 274
    .line 275
    .line 276
    iput-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->b:Lׅ/z42;

    .line 277
    .line 278
    :cond_f
    return-object p1

    .line 279
    :pswitch_d
    iget-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->k:Lׅ/br;

    .line 280
    .line 281
    return-object p1

    .line 282
    :pswitch_e
    iget-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->c:Lcom/maxmpz/milk/data/MilkRestProvider;

    .line 283
    .line 284
    return-object p1

    .line 285
    :sswitch_data_0
    .sparse-switch
        -0x67ace240 -> :sswitch_e
        -0x67492cc1 -> :sswitch_d
        -0x3ef57dd3 -> :sswitch_c
        -0x1f043d17 -> :sswitch_b
        0x5676121 -> :sswitch_a
        0xa40f516 -> :sswitch_9
        0x161e3c47 -> :sswitch_8
        0x1e8a9200 -> :sswitch_7
        0x2c21d227 -> :sswitch_6
        0x3e0d41e5 -> :sswitch_5
        0x477828bc -> :sswitch_4
        0x49ec02d0 -> :sswitch_3
        0x4b326610 -> :sswitch_2
        0x6a155da4 -> :sswitch_1
        0x79c39a3a -> :sswitch_0
    .end sparse-switch

    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    :pswitch_data_0
    .packed-switch 0x0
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

.method public final getTheme()Landroid/content/res/Resources$Theme;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->f:Landroid/content/res/Resources$Theme;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-super {p0}, Landroid/app/Application;->getTheme()Landroid/content/res/Resources$Theme;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public o(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->С:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/maxmpz/audioplayer/rest/RestProvider;->А(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return p1
.end method

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 12

    .line 1
    move-object/from16 v4, p5

    .line 2
    .line 3
    const v0, 0x7f0d03c4

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    if-ne p2, v0, :cond_1

    .line 9
    .line 10
    instance-of p1, v4, Ljava/lang/String;

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    move-object v1, v4

    .line 15
    check-cast v1, Ljava/lang/String;

    .line 16
    .line 17
    :cond_0
    move-object v8, v1

    .line 18
    iput-boolean v2, p0, Lcom/maxmpz/app/base/BaseApplication;->o:Z

    .line 19
    .line 20
    const/4 v6, 0x0

    .line 21
    const/4 v7, 0x0

    .line 22
    iget-object v3, p0, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->X:Lcom/maxmpz/widget/MsgBus;

    .line 23
    .line 24
    const v5, 0x7f0d03c4

    .line 25
    .line 26
    .line 27
    move-object v4, p0

    .line 28
    invoke-interface/range {v3 .. v8}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    const v0, 0x7f0d03be

    .line 33
    .line 34
    .line 35
    if-ne p2, v0, :cond_3

    .line 36
    .line 37
    instance-of p1, v4, Ljava/lang/CharSequence;

    .line 38
    .line 39
    if-eqz p1, :cond_2f

    .line 40
    .line 41
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedNonTempOrTempActivity()Landroid/app/Activity;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-nez p1, :cond_2

    .line 46
    .line 47
    move-object p1, p0

    .line 48
    :cond_2
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    move/from16 v3, p4

    .line 57
    .line 58
    invoke-static {p1, p2, v3}, Lcom/maxmpz/widget/app/В;->x(Landroid/content/Context;Landroid/net/Uri;I)Z

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_3
    move/from16 v3, p4

    .line 63
    .line 64
    const v0, 0x7f0d003e

    .line 65
    .line 66
    .line 67
    if-ne p2, v0, :cond_5

    .line 68
    .line 69
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-nez p1, :cond_4

    .line 74
    .line 75
    move-object v0, p0

    .line 76
    goto :goto_0

    .line 77
    :cond_4
    move-object v0, p1

    .line 78
    :goto_0
    const/4 v5, 0x0

    .line 79
    const/4 v6, 0x0

    .line 80
    const-string v1, ".preference.SettingsActivity"

    .line 81
    .line 82
    move v2, p3

    .line 83
    invoke-static/range {v0 .. v6}, Lcom/maxmpz/widget/app/В;->К(Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_5
    const v0, 0x7f0d03b1

    .line 88
    .line 89
    .line 90
    if-ne p2, v0, :cond_7

    .line 91
    .line 92
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    if-nez p1, :cond_6

    .line 97
    .line 98
    move-object v0, p0

    .line 99
    goto :goto_1

    .line 100
    :cond_6
    move-object v0, p1

    .line 101
    :goto_1
    const/4 v5, 0x0

    .line 102
    const/4 v6, 0x0

    .line 103
    const-string v1, ".preference.SettingsActivity"

    .line 104
    .line 105
    const-string v4, "__search"

    .line 106
    .line 107
    move v2, p3

    .line 108
    move/from16 v3, p4

    .line 109
    .line 110
    invoke-static/range {v0 .. v6}, Lcom/maxmpz/widget/app/В;->К(Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :cond_7
    const v3, 0x7f0d003f

    .line 115
    .line 116
    .line 117
    if-ne p2, v3, :cond_9

    .line 118
    .line 119
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    if-nez p1, :cond_8

    .line 124
    .line 125
    move-object p1, p0

    .line 126
    :cond_8
    new-instance p2, Ljava/lang/StringBuilder;

    .line 127
    .line 128
    const-string v0, "https://forum.powerampapp.com/kb/"

    .line 129
    .line 130
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-static {p1}, Lׅ/my1;->A(Landroid/content/Context;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    const-string v0, "/faq/"

    .line 141
    .line 142
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    invoke-static {p1, p2}, Lcom/maxmpz/utils/AUtils;->q(Landroid/content/Context;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :cond_9
    const v3, 0x7f0d0041

    .line 154
    .line 155
    .line 156
    const/4 v5, 0x0

    .line 157
    if-ne p2, v3, :cond_c

    .line 158
    .line 159
    if-ne p3, v2, :cond_a

    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_a
    const/4 v2, 0x0

    .line 163
    :goto_2
    instance-of p1, v4, Ljava/lang/String;

    .line 164
    .line 165
    if-eqz p1, :cond_b

    .line 166
    .line 167
    move-object p1, v4

    .line 168
    check-cast p1, Ljava/lang/String;

    .line 169
    .line 170
    goto :goto_3

    .line 171
    :cond_b
    const-string p1, "unknown"

    .line 172
    .line 173
    :goto_3
    invoke-static {p0, p1, v2}, Lcom/maxmpz/milk/scanner/MilkScanService;->B(Landroid/content/Context;Ljava/lang/String;Z)V

    .line 174
    .line 175
    .line 176
    return-void

    .line 177
    :cond_c
    const v3, 0x7f0d0042

    .line 178
    .line 179
    .line 180
    if-ne p2, v3, :cond_e

    .line 181
    .line 182
    instance-of p1, v4, Lׅ/h31;

    .line 183
    .line 184
    if-eqz p1, :cond_2f

    .line 185
    .line 186
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    instance-of p2, p1, Lcom/maxmpz/audioplayer/common/BaseActivity;

    .line 191
    .line 192
    if-eqz p2, :cond_d

    .line 193
    .line 194
    check-cast p1, Lcom/maxmpz/audioplayer/common/BaseActivity;

    .line 195
    .line 196
    move-object p2, v4

    .line 197
    check-cast p2, Lׅ/h31;

    .line 198
    .line 199
    invoke-static {p1, p2}, Lcom/maxmpz/audioplayer/common/BaseActivity;->askForWriteAccess(Landroid/app/Activity;Lׅ/h31;)V

    .line 200
    .line 201
    .line 202
    return-void

    .line 203
    :cond_d
    instance-of p2, p1, Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 204
    .line 205
    if-eqz p2, :cond_2f

    .line 206
    .line 207
    check-cast p1, Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 208
    .line 209
    move-object p2, v4

    .line 210
    check-cast p2, Lׅ/h31;

    .line 211
    .line 212
    invoke-static {p1, p2}, Lcom/maxmpz/audioplayer/common/BaseActivity;->askForWriteAccess(Landroid/app/Activity;Lׅ/h31;)V

    .line 213
    .line 214
    .line 215
    return-void

    .line 216
    :cond_e
    const v3, 0x7f0d03e7

    .line 217
    .line 218
    .line 219
    if-ne p2, v3, :cond_f

    .line 220
    .line 221
    instance-of p1, v4, Lׅ/kp;

    .line 222
    .line 223
    if-eqz p1, :cond_2f

    .line 224
    .line 225
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    if-eqz p1, :cond_2f

    .line 230
    .line 231
    move-object p2, v4

    .line 232
    check-cast p2, Lׅ/kp;

    .line 233
    .line 234
    invoke-static {p1, p2}, Lcom/maxmpz/audioplayer/common/BaseActivity;->askToCreateFile(Landroid/app/Activity;Lׅ/kp;)V

    .line 235
    .line 236
    .line 237
    return-void

    .line 238
    :cond_f
    const v3, 0x7f0d03e9

    .line 239
    .line 240
    .line 241
    if-ne p2, v3, :cond_10

    .line 242
    .line 243
    instance-of p1, v4, Lׅ/dz0;

    .line 244
    .line 245
    if-eqz p1, :cond_2f

    .line 246
    .line 247
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    if-eqz p1, :cond_2f

    .line 252
    .line 253
    move-object p2, v4

    .line 254
    check-cast p2, Lׅ/dz0;

    .line 255
    .line 256
    invoke-static {p1, p2}, Lcom/maxmpz/audioplayer/common/BaseActivity;->askToOpenFile(Landroid/app/Activity;Lׅ/dz0;)Z

    .line 257
    .line 258
    .line 259
    return-void

    .line 260
    :cond_10
    const v3, 0xf0d0150

    .line 261
    .line 262
    .line 263
    if-ne p2, v3, :cond_28

    .line 264
    .line 265
    iget-object p1, p0, Lcom/maxmpz/app/base/BaseApplication;->j:Lׅ/s8;

    .line 266
    .line 267
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 268
    .line 269
    .line 270
    instance-of p2, v4, Landroid/os/Bundle;

    .line 271
    .line 272
    if-nez p2, :cond_11

    .line 273
    .line 274
    goto/16 :goto_13

    .line 275
    .line 276
    :cond_11
    move-object p2, v4

    .line 277
    check-cast p2, Landroid/os/Bundle;

    .line 278
    .line 279
    const-string v0, "res"

    .line 280
    .line 281
    const/high16 v3, -0x80000000

    .line 282
    .line 283
    invoke-virtual {p2, v0, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    const-string v6, "store"

    .line 288
    .line 289
    invoke-virtual {p2, v6, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 290
    .line 291
    .line 292
    move-result p2

    .line 293
    iget-object v6, p1, Lׅ/s8;->В:Lcom/maxmpz/app/base/BaseApplication;

    .line 294
    .line 295
    const v8, 0x7f0d015b

    .line 296
    .line 297
    .line 298
    invoke-static {v6, v8}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 299
    .line 300
    .line 301
    move-result-object v6

    .line 302
    const/4 v8, 0x7

    .line 303
    const/4 v9, 0x2

    .line 304
    if-ne v0, v3, :cond_16

    .line 305
    .line 306
    :try_start_0
    move-object v0, v4

    .line 307
    check-cast v0, Landroid/os/Bundle;

    .line 308
    .line 309
    invoke-virtual {p1, v0}, Lׅ/s8;->B(Landroid/os/Bundle;)V

    .line 310
    .line 311
    .line 312
    move-object v0, v4

    .line 313
    check-cast v0, Landroid/os/Bundle;

    .line 314
    .line 315
    if-eq p2, v9, :cond_12

    .line 316
    .line 317
    if-eq p2, v8, :cond_12

    .line 318
    .line 319
    const/16 v1, 0x8

    .line 320
    .line 321
    if-eq p2, v1, :cond_12

    .line 322
    .line 323
    const/4 p2, 0x0

    .line 324
    goto :goto_4

    .line 325
    :cond_12
    const/4 p2, 0x1

    .line 326
    :goto_4
    invoke-static {v0, p2}, Lׅ/s8;->А(Landroid/os/Bundle;Z)V

    .line 327
    .line 328
    .line 329
    move-object p2, v4

    .line 330
    check-cast p2, Landroid/os/Bundle;

    .line 331
    .line 332
    invoke-virtual {p1, v6, p2}, Lׅ/s8;->В(Lcom/maxmpz/widget/MsgBus;Landroid/os/Bundle;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 333
    .line 334
    .line 335
    sget-object p1, Lׅ/ji0;->Н:Lׅ/ji0;

    .line 336
    .line 337
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 338
    .line 339
    .line 340
    sget p2, Lׅ/ji0;->c:I

    .line 341
    .line 342
    sget-object v0, Lׅ/ji0;->С:Lׅ/oi;

    .line 343
    .line 344
    sget-object v1, Lׅ/ji0;->H:[Lkotlin/reflect/KProperty;

    .line 345
    .line 346
    aget-object v1, v1, v5

    .line 347
    .line 348
    iget-object v0, v0, Lׅ/oi;->A:Ljava/nio/ByteBuffer;

    .line 349
    .line 350
    if-eqz v0, :cond_13

    .line 351
    .line 352
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 353
    .line 354
    .line 355
    move-result v0

    .line 356
    goto :goto_5

    .line 357
    :cond_13
    const/4 v0, 0x0

    .line 358
    :goto_5
    if-eq p2, v0, :cond_14

    .line 359
    .line 360
    goto :goto_6

    .line 361
    :cond_14
    const/4 v2, 0x0

    .line 362
    :goto_6
    if-eqz v2, :cond_15

    .line 363
    .line 364
    sput v0, Lׅ/ji0;->c:I

    .line 365
    .line 366
    :cond_15
    invoke-virtual {p1, v2}, Lׅ/m30;->c(Z)V

    .line 367
    .line 368
    .line 369
    return-void

    .line 370
    :catchall_0
    move-exception v0

    .line 371
    move-object p1, v0

    .line 372
    goto/16 :goto_e

    .line 373
    .line 374
    :cond_16
    const/4 v3, 0x4

    .line 375
    if-ne v0, v3, :cond_17

    .line 376
    .line 377
    :try_start_1
    move-object v3, v4

    .line 378
    check-cast v3, Landroid/os/Bundle;

    .line 379
    .line 380
    invoke-static {v3, v2}, Lׅ/s8;->А(Landroid/os/Bundle;Z)V

    .line 381
    .line 382
    .line 383
    :goto_7
    const/4 v3, 0x0

    .line 384
    goto :goto_9

    .line 385
    :cond_17
    if-nez v0, :cond_18

    .line 386
    .line 387
    move-object v3, v4

    .line 388
    check-cast v3, Landroid/os/Bundle;

    .line 389
    .line 390
    invoke-static {v3, v5}, Lׅ/s8;->А(Landroid/os/Bundle;Z)V

    .line 391
    .line 392
    .line 393
    :goto_8
    const/4 v3, 0x1

    .line 394
    goto :goto_9

    .line 395
    :cond_18
    const/16 v3, 0xe5

    .line 396
    .line 397
    if-lt v0, v3, :cond_1a

    .line 398
    .line 399
    const/16 v3, 0x110

    .line 400
    .line 401
    if-eq v0, v3, :cond_19

    .line 402
    .line 403
    const/16 v3, 0x111

    .line 404
    .line 405
    if-eq v0, v3, :cond_19

    .line 406
    .line 407
    move-object v3, v4

    .line 408
    check-cast v3, Landroid/os/Bundle;

    .line 409
    .line 410
    invoke-static {v3, v5}, Lׅ/s8;->А(Landroid/os/Bundle;Z)V

    .line 411
    .line 412
    .line 413
    goto :goto_7

    .line 414
    :cond_19
    invoke-static {v1, v5}, Lׅ/s8;->А(Landroid/os/Bundle;Z)V

    .line 415
    .line 416
    .line 417
    goto :goto_7

    .line 418
    :cond_1a
    const/4 v3, 0x3

    .line 419
    if-ne v0, v3, :cond_1b

    .line 420
    .line 421
    move-object v3, v4

    .line 422
    check-cast v3, Landroid/os/Bundle;

    .line 423
    .line 424
    invoke-static {v3, v2}, Lׅ/s8;->А(Landroid/os/Bundle;Z)V

    .line 425
    .line 426
    .line 427
    goto :goto_7

    .line 428
    :cond_1b
    move-object v3, v4

    .line 429
    check-cast v3, Landroid/os/Bundle;

    .line 430
    .line 431
    invoke-static {v3, v2}, Lׅ/s8;->А(Landroid/os/Bundle;Z)V

    .line 432
    .line 433
    .line 434
    goto :goto_8

    .line 435
    :goto_9
    const/16 v10, 0x100

    .line 436
    .line 437
    if-eq v0, v10, :cond_1c

    .line 438
    .line 439
    if-eqz v0, :cond_1c

    .line 440
    .line 441
    move-object v10, v4

    .line 442
    check-cast v10, Landroid/os/Bundle;

    .line 443
    .line 444
    invoke-virtual {p1, v10}, Lׅ/s8;->B(Landroid/os/Bundle;)V

    .line 445
    .line 446
    .line 447
    :cond_1c
    sget-object v10, Lׅ/ji0;->Р:Lׅ/yf0;

    .line 448
    .line 449
    iget v11, v10, Lׅ/zf0;->А:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 450
    .line 451
    if-eq v0, v11, :cond_1d

    .line 452
    .line 453
    const/4 v11, 0x1

    .line 454
    goto :goto_a

    .line 455
    :cond_1d
    const/4 v11, 0x0

    .line 456
    :goto_a
    if-eqz v11, :cond_20

    .line 457
    .line 458
    :try_start_2
    invoke-virtual {v10, v0}, Lׅ/zf0;->у(I)V

    .line 459
    .line 460
    .line 461
    invoke-static {p2}, Lׅ/sa0;->B(I)V

    .line 462
    .line 463
    .line 464
    move-object v0, v4

    .line 465
    check-cast v0, Landroid/os/Bundle;

    .line 466
    .line 467
    const-string v10, "purchased"

    .line 468
    .line 469
    invoke-virtual {v0, v10, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 470
    .line 471
    .line 472
    move-result v0

    .line 473
    if-ne v0, v2, :cond_20

    .line 474
    .line 475
    if-eq p2, v9, :cond_1f

    .line 476
    .line 477
    if-eq p2, v8, :cond_1e

    .line 478
    .line 479
    goto :goto_b

    .line 480
    :cond_1e
    sget-object p2, Lׅ/ji0;->C:Lׅ/gh;

    .line 481
    .line 482
    invoke-virtual {p2, v2}, Lׅ/hh;->у(Z)V

    .line 483
    .line 484
    .line 485
    goto :goto_b

    .line 486
    :cond_1f
    move-object p2, v4

    .line 487
    check-cast p2, Landroid/os/Bundle;

    .line 488
    .line 489
    const-string v0, "apm_email"

    .line 490
    .line 491
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 492
    .line 493
    .line 494
    move-result-object p2

    .line 495
    sget-object v0, Lׅ/ji0;->О:Lׅ/yx1;

    .line 496
    .line 497
    invoke-virtual {v0, p2}, Lׅ/zx1;->у(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 498
    .line 499
    .line 500
    goto :goto_b

    .line 501
    :catch_0
    move-exception v0

    .line 502
    move-object p2, v0

    .line 503
    :try_start_3
    const-string v0, "AppLSHelper"

    .line 504
    .line 505
    const-string v8, ""

    .line 506
    .line 507
    invoke-static {v0, v8, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 508
    .line 509
    .line 510
    :cond_20
    :goto_b
    sput-boolean v3, Lׅ/s8;->A:Z

    .line 511
    .line 512
    move-object p2, v4

    .line 513
    check-cast p2, Landroid/os/Bundle;

    .line 514
    .line 515
    invoke-virtual {p1, v6, p2}, Lׅ/s8;->В(Lcom/maxmpz/widget/MsgBus;Landroid/os/Bundle;)V

    .line 516
    .line 517
    .line 518
    if-eqz v11, :cond_21

    .line 519
    .line 520
    const p1, 0x7f0d018b

    .line 521
    .line 522
    .line 523
    invoke-interface {v6, p1, v5, v5, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 524
    .line 525
    .line 526
    :cond_21
    sget-object p1, Lׅ/ji0;->Н:Lׅ/ji0;

    .line 527
    .line 528
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 529
    .line 530
    .line 531
    sget p2, Lׅ/ji0;->c:I

    .line 532
    .line 533
    sget-object v0, Lׅ/ji0;->С:Lׅ/oi;

    .line 534
    .line 535
    sget-object v1, Lׅ/ji0;->H:[Lkotlin/reflect/KProperty;

    .line 536
    .line 537
    aget-object v1, v1, v5

    .line 538
    .line 539
    iget-object v0, v0, Lׅ/oi;->A:Ljava/nio/ByteBuffer;

    .line 540
    .line 541
    if-eqz v0, :cond_22

    .line 542
    .line 543
    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 544
    .line 545
    .line 546
    move-result v0

    .line 547
    goto :goto_c

    .line 548
    :cond_22
    const/4 v0, 0x0

    .line 549
    :goto_c
    if-eq p2, v0, :cond_23

    .line 550
    .line 551
    goto :goto_d

    .line 552
    :cond_23
    const/4 v2, 0x0

    .line 553
    :goto_d
    if-eqz v2, :cond_24

    .line 554
    .line 555
    sput v0, Lׅ/ji0;->c:I

    .line 556
    .line 557
    :cond_24
    invoke-virtual {p1, v2}, Lׅ/m30;->c(Z)V

    .line 558
    .line 559
    .line 560
    return-void

    .line 561
    :goto_e
    sget-object p2, Lׅ/ji0;->Н:Lׅ/ji0;

    .line 562
    .line 563
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 564
    .line 565
    .line 566
    sget v0, Lׅ/ji0;->c:I

    .line 567
    .line 568
    sget-object v1, Lׅ/ji0;->С:Lׅ/oi;

    .line 569
    .line 570
    sget-object v3, Lׅ/ji0;->H:[Lkotlin/reflect/KProperty;

    .line 571
    .line 572
    aget-object v3, v3, v5

    .line 573
    .line 574
    iget-object v1, v1, Lׅ/oi;->A:Ljava/nio/ByteBuffer;

    .line 575
    .line 576
    if-eqz v1, :cond_25

    .line 577
    .line 578
    invoke-virtual {v1, v5}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 579
    .line 580
    .line 581
    move-result v1

    .line 582
    goto :goto_f

    .line 583
    :cond_25
    const/4 v1, 0x0

    .line 584
    :goto_f
    if-eq v0, v1, :cond_26

    .line 585
    .line 586
    goto :goto_10

    .line 587
    :cond_26
    const/4 v2, 0x0

    .line 588
    :goto_10
    if-eqz v2, :cond_27

    .line 589
    .line 590
    sput v1, Lׅ/ji0;->c:I

    .line 591
    .line 592
    :cond_27
    invoke-virtual {p2, v2}, Lׅ/m30;->c(Z)V

    .line 593
    .line 594
    .line 595
    throw p1

    .line 596
    :cond_28
    const v1, 0xf0d0153

    .line 597
    .line 598
    .line 599
    if-ne p2, v1, :cond_29

    .line 600
    .line 601
    invoke-virtual {p0, v5}, Lcom/maxmpz/app/base/BaseApplication;->p(Z)V

    .line 602
    .line 603
    .line 604
    return-void

    .line 605
    :cond_29
    const v1, 0x7f0d022b

    .line 606
    .line 607
    .line 608
    if-ne p2, v1, :cond_2b

    .line 609
    .line 610
    if-ne p3, v2, :cond_2a

    .line 611
    .line 612
    goto :goto_11

    .line 613
    :cond_2a
    const/4 v2, 0x0

    .line 614
    :goto_11
    iput-boolean v2, p0, Lcom/maxmpz/app/base/BaseApplication;->g:Z

    .line 615
    .line 616
    return-void

    .line 617
    :cond_2b
    const v1, 0x7f0d043b

    .line 618
    .line 619
    .line 620
    if-ne p2, v1, :cond_2d

    .line 621
    .line 622
    if-ne p3, v2, :cond_2c

    .line 623
    .line 624
    goto :goto_12

    .line 625
    :cond_2c
    const/4 v2, 0x0

    .line 626
    :goto_12
    invoke-static {v2}, Lcom/maxmpz/audioplayer/common/BaseActivity;->closeActivities(Z)V

    .line 627
    .line 628
    .line 629
    return-void

    .line 630
    :cond_2d
    const v1, 0x7f0d0538

    .line 631
    .line 632
    .line 633
    if-ne p2, v1, :cond_2e

    .line 634
    .line 635
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 636
    .line 637
    .line 638
    move-result-object p1

    .line 639
    if-eqz p1, :cond_2f

    .line 640
    .line 641
    new-instance p2, Ljava/lang/StringBuilder;

    .line 642
    .line 643
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 644
    .line 645
    .line 646
    const v0, 0x7f080a9d

    .line 647
    .line 648
    .line 649
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 650
    .line 651
    .line 652
    move-result-object v0

    .line 653
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 654
    .line 655
    .line 656
    const-string v0, ":\n\n"

    .line 657
    .line 658
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 659
    .line 660
    .line 661
    const-string v0, "Poweramp In-app Support"

    .line 662
    .line 663
    invoke-static {p1, v0, p2, v5, v2}, Lׅ/vp0;->Y(Landroid/content/Context;Ljava/lang/String;Ljava/lang/StringBuilder;ZZ)V

    .line 664
    .line 665
    .line 666
    return-void

    .line 667
    :cond_2e
    const v1, 0x7f0d0539

    .line 668
    .line 669
    .line 670
    if-ne p2, v1, :cond_30

    .line 671
    .line 672
    invoke-static {}, Lcom/maxmpz/audioplayer/common/BaseActivity;->getLastStartedNonTempActivity()Landroid/app/Activity;

    .line 673
    .line 674
    .line 675
    move-result-object p1

    .line 676
    if-eqz p1, :cond_2f

    .line 677
    .line 678
    sget-object p2, Lׅ/ji0;->o:Lׅ/yx1;

    .line 679
    .line 680
    iget-object p2, p2, Lׅ/zx1;->А:Ljava/lang/String;

    .line 681
    .line 682
    invoke-static {p2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 683
    .line 684
    .line 685
    move-result v0

    .line 686
    if-nez v0, :cond_2f

    .line 687
    .line 688
    invoke-static {p1, p2}, Lׅ/my1;->К(Landroid/content/Context;Ljava/lang/String;)V

    .line 689
    .line 690
    .line 691
    :cond_2f
    :goto_13
    return-void

    .line 692
    :cond_30
    invoke-super/range {p0 .. p5}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 693
    .line 694
    .line 695
    return-void
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->d:Lׅ/sv1;

    .line 2
    .line 3
    if-eqz v0, :cond_b

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/sv1;->Р:Lׅ/sx1;

    .line 6
    .line 7
    iget-object v2, v0, Lׅ/sv1;->у:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x1

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    iget-object v2, p1, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 18
    .line 19
    iget-object v5, v0, Lׅ/sv1;->X:Ljava/util/Locale;

    .line 20
    .line 21
    invoke-virtual {v2, v5}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-nez v2, :cond_0

    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v2, 0x0

    .line 30
    :goto_0
    iget-object v5, p1, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 31
    .line 32
    iput-object v5, v0, Lׅ/sv1;->X:Ljava/util/Locale;

    .line 33
    .line 34
    iget-object v5, v1, Lׅ/sx1;->y:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v5, Lׅ/l42;

    .line 37
    .line 38
    invoke-virtual {v5, p1}, Lׅ/l42;->A(Landroid/content/res/Configuration;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, v5}, Lׅ/sx1;->B(Lׅ/l42;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v5, v3}, Lׅ/sx1;->х(Lׅ/l42;Z)Landroid/content/res/Resources;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v0, v5}, Lׅ/sv1;->О(Landroid/content/res/Resources;)Z

    .line 49
    .line 50
    .line 51
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 52
    .line 53
    const/16 v6, 0x1d

    .line 54
    .line 55
    if-lt v5, v6, :cond_1

    .line 56
    .line 57
    iget-object v6, v0, Lׅ/sv1;->у:Ljava/lang/String;

    .line 58
    .line 59
    invoke-static {v6}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    if-nez v6, :cond_1

    .line 64
    .line 65
    iget-object v6, v0, Lׅ/sv1;->х:Ljava/util/Locale;

    .line 66
    .line 67
    if-eqz v6, :cond_1

    .line 68
    .line 69
    iget-object v7, p1, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 70
    .line 71
    if-eqz v7, :cond_1

    .line 72
    .line 73
    invoke-virtual {v6, v7}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    if-nez v6, :cond_1

    .line 78
    .line 79
    iget-object v6, v0, Lׅ/sv1;->х:Ljava/util/Locale;

    .line 80
    .line 81
    invoke-static {v6}, Ljava/util/Locale;->setDefault(Ljava/util/Locale;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, v6}, Landroid/content/res/Configuration;->setLocale(Ljava/util/Locale;)V

    .line 85
    .line 86
    .line 87
    invoke-static {}, Lׅ/z70;->В()Ljava/util/Formatter;

    .line 88
    .line 89
    .line 90
    const/4 v6, 0x1

    .line 91
    goto :goto_1

    .line 92
    :cond_1
    const/4 v6, 0x0

    .line 93
    :goto_1
    iget-object v7, v0, Lׅ/v02;->В:Lcom/maxmpz/audioplayer/Application;

    .line 94
    .line 95
    invoke-virtual {v7}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 100
    .line 101
    .line 102
    move-result-object v7

    .line 103
    invoke-virtual {v7}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 104
    .line 105
    .line 106
    move-result-object v7

    .line 107
    iget-object v8, v0, Lׅ/sv1;->А:Landroid/content/res/Resources;

    .line 108
    .line 109
    invoke-virtual {v1, p1, v7, v8}, Lׅ/sx1;->Х(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;Landroid/content/res/Resources;)V

    .line 110
    .line 111
    .line 112
    const/16 v1, 0x1c

    .line 113
    .line 114
    if-gt v5, v1, :cond_2

    .line 115
    .line 116
    iget-object v1, v0, Lׅ/sv1;->х:Ljava/util/Locale;

    .line 117
    .line 118
    if-eqz v1, :cond_2

    .line 119
    .line 120
    iget-object v1, v0, Lׅ/sv1;->у:Ljava/lang/String;

    .line 121
    .line 122
    invoke-virtual {v0, v1}, Lׅ/sv1;->o(Ljava/lang/String;)Z

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    or-int/2addr v6, v1

    .line 127
    :cond_2
    iget v1, p1, Landroid/content/res/Configuration;->uiMode:I

    .line 128
    .line 129
    and-int/lit8 v1, v1, 0x30

    .line 130
    .line 131
    iget v5, v0, Lׅ/sv1;->Н:I

    .line 132
    .line 133
    if-eq v1, v5, :cond_3

    .line 134
    .line 135
    iput v1, v0, Lׅ/sv1;->Н:I

    .line 136
    .line 137
    const/4 v3, 0x1

    .line 138
    :cond_3
    iget-object v1, v0, Lׅ/sv1;->y:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 139
    .line 140
    if-eqz v1, :cond_9

    .line 141
    .line 142
    if-eqz v3, :cond_7

    .line 143
    .line 144
    sget-object v3, Lׅ/q20;->W:Lׅ/mt1;

    .line 145
    .line 146
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 147
    .line 148
    if-eqz v3, :cond_7

    .line 149
    .line 150
    iget v3, v0, Lׅ/sv1;->Н:I

    .line 151
    .line 152
    const/16 v5, 0x20

    .line 153
    .line 154
    if-ne v3, v5, :cond_4

    .line 155
    .line 156
    iget-boolean v5, v1, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->g:Z

    .line 157
    .line 158
    if-nez v5, :cond_5

    .line 159
    .line 160
    :cond_4
    const/16 v5, 0x10

    .line 161
    .line 162
    if-ne v3, v5, :cond_6

    .line 163
    .line 164
    iget-boolean v3, v1, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->g:Z

    .line 165
    .line 166
    if-nez v3, :cond_6

    .line 167
    .line 168
    :cond_5
    iget-object v3, v1, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->f:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 169
    .line 170
    goto :goto_2

    .line 171
    :cond_6
    const/4 v3, 0x0

    .line 172
    :goto_2
    if-eqz v3, :cond_7

    .line 173
    .line 174
    iput-object v3, v0, Lׅ/sv1;->y:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 175
    .line 176
    iget v1, v3, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 177
    .line 178
    sget-object v2, Lׅ/q20;->Р:Lׅ/ci0;

    .line 179
    .line 180
    invoke-virtual {v2, v1}, Lׅ/zf0;->у(I)V

    .line 181
    .line 182
    .line 183
    iget-object v1, v3, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 184
    .line 185
    sget-object v2, Lׅ/q20;->H:Lׅ/fi0;

    .line 186
    .line 187
    invoke-virtual {v2, v1}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    move-object v1, v3

    .line 191
    goto :goto_3

    .line 192
    :cond_7
    move v4, v2

    .line 193
    :goto_3
    iget-object v2, v0, Lׅ/sv1;->А:Landroid/content/res/Resources;

    .line 194
    .line 195
    invoke-virtual {v0, v2, v1}, Lׅ/sv1;->К(Landroid/content/res/Resources;Lcom/maxmpz/audioplayer/plugin/SkinInfo;)Landroid/content/res/Resources$Theme;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    iput-object v2, v0, Lׅ/sv1;->A:Landroid/content/res/Resources$Theme;

    .line 200
    .line 201
    iget-object v3, v0, Lׅ/sv1;->К:Lcom/maxmpz/audioplayer/Application;

    .line 202
    .line 203
    if-eqz v3, :cond_8

    .line 204
    .line 205
    iget-object v5, v1, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 206
    .line 207
    iget v1, v1, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 208
    .line 209
    invoke-virtual {v3, v0, v5, v1, v2}, Lcom/maxmpz/audioplayer/Application;->a(Lׅ/sv1;Ljava/lang/String;ILandroid/content/res/Resources$Theme;)V

    .line 210
    .line 211
    .line 212
    :cond_8
    move v2, v4

    .line 213
    :cond_9
    if-eqz v2, :cond_b

    .line 214
    .line 215
    if-nez v6, :cond_a

    .line 216
    .line 217
    invoke-static {}, Lׅ/z70;->В()Ljava/util/Formatter;

    .line 218
    .line 219
    .line 220
    :cond_a
    invoke-virtual {v0}, Lׅ/sv1;->х()V

    .line 221
    .line 222
    .line 223
    sget-boolean v0, Lׅ/sv1;->P:Z

    .line 224
    .line 225
    :cond_b
    invoke-super {p0, p1}, Landroid/app/Application;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 226
    .line 227
    .line 228
    return-void
.end method

.method public onCreate()V
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->m:Lׅ/t0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v1, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Lׅ/u90;->В(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget v0, v0, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 16
    .line 17
    and-int/lit8 v0, v0, 0x2

    .line 18
    .line 19
    const-string v1, "BaseApplication"

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const-string v0, ":("

    .line 24
    .line 25
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    invoke-static {v0}, Landroid/os/Process;->killProcess(I)V

    .line 33
    .line 34
    .line 35
    :cond_0
    const/4 v0, 0x0

    .line 36
    const/4 v2, 0x1

    .line 37
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    const/16 v5, 0x40

    .line 46
    .line 47
    invoke-virtual {v3, v4, v5}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    iget-object v3, v3, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    .line 52
    .line 53
    if-eqz v3, :cond_3

    .line 54
    .line 55
    array-length v4, v3

    .line 56
    if-lez v4, :cond_3

    .line 57
    .line 58
    aget-object v3, v3, v0

    .line 59
    .line 60
    invoke-virtual {v3}, Landroid/content/pm/Signature;->toByteArray()[B

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    if-nez v3, :cond_1

    .line 65
    .line 66
    :goto_0
    const/4 v3, 0x0

    .line 67
    goto :goto_2

    .line 68
    :cond_1
    const/4 v4, 0x5

    .line 69
    const/4 v5, 0x0

    .line 70
    :goto_1
    const/16 v6, 0x60

    .line 71
    .line 72
    if-ge v5, v6, :cond_3

    .line 73
    .line 74
    add-int/lit8 v6, v4, 0x1

    .line 75
    .line 76
    aget-byte v4, v3, v4

    .line 77
    .line 78
    sget-object v7, Lׅ/s8;->Х:[B

    .line 79
    .line 80
    aget-byte v7, v7, v5
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 81
    .line 82
    if-eq v4, v7, :cond_2

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 86
    .line 87
    move v4, v6

    .line 88
    goto :goto_1

    .line 89
    :catch_0
    nop

    .line 90
    :cond_3
    const/4 v3, 0x1

    .line 91
    :goto_2
    if-nez v3, :cond_4

    .line 92
    .line 93
    sput-boolean v2, Lׅ/s8;->А:Z

    .line 94
    .line 95
    sget-object v4, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 96
    .line 97
    new-instance v5, Lׅ/q8;

    .line 98
    .line 99
    const/4 v6, 0x0

    .line 100
    invoke-direct {v5, p0, v6}, Lׅ/q8;-><init>(Lcom/maxmpz/app/base/BaseApplication;I)V

    .line 101
    .line 102
    .line 103
    const-wide/16 v6, 0x3e8

    .line 104
    .line 105
    invoke-virtual {v4, v5, v6, v7}, Lׅ/u90;->B(Ljava/lang/Runnable;J)V

    .line 106
    .line 107
    .line 108
    :cond_4
    xor-int/2addr v3, v2

    .line 109
    sput-boolean v3, Lׅ/s8;->А:Z

    .line 110
    .line 111
    new-instance v3, Lׅ/a42;

    .line 112
    .line 113
    new-instance v4, Lׅ/О;

    .line 114
    .line 115
    const/4 v5, 0x3

    .line 116
    invoke-direct {v4, v5, p0}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    invoke-direct {v3, v4}, Lׅ/a42;-><init>(Lׅ/О;)V

    .line 120
    .line 121
    .line 122
    iput-object v3, p0, Lcom/maxmpz/app/base/BaseApplication;->с:Lׅ/a42;

    .line 123
    .line 124
    sget-object v3, Lׅ/p20;->I1:Lׅ/yf0;

    .line 125
    .line 126
    iget v4, v3, Lׅ/zf0;->А:I

    .line 127
    .line 128
    const/4 v5, -0x1

    .line 129
    invoke-static {v5, v4}, Ljava/lang/Math;->max(II)I

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    invoke-static {p0}, Lcom/maxmpz/app/base/BaseApplication;->О(Landroid/content/Context;)I

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    iput v4, p0, Lcom/maxmpz/app/base/BaseApplication;->р:I

    .line 138
    .line 139
    const/4 v6, 0x0

    .line 140
    if-ne v4, v5, :cond_5

    .line 141
    .line 142
    goto :goto_6

    .line 143
    :cond_5
    new-instance v7, Ljava/lang/StringBuilder;

    .line 144
    .line 145
    const-string v8, "Detected version change, from="

    .line 146
    .line 147
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string v8, " to="

    .line 154
    .line 155
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v7

    .line 165
    const-string v8, "BaseApplication"

    .line 166
    .line 167
    invoke-static {v8, v7}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 168
    .line 169
    .line 170
    iget-object v7, p0, Lcom/maxmpz/app/base/BaseApplication;->i:Lׅ/l00;

    .line 171
    .line 172
    if-eqz v7, :cond_7

    .line 173
    .line 174
    invoke-virtual {v7}, Lׅ/l00;->B()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v8

    .line 178
    if-nez v8, :cond_6

    .line 179
    .line 180
    goto :goto_4

    .line 181
    :cond_6
    invoke-virtual {v7}, Lׅ/l00;->В()[Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v7

    .line 185
    array-length v9, v7

    .line 186
    const/4 v10, 0x0

    .line 187
    :goto_3
    if-ge v10, v9, :cond_7

    .line 188
    .line 189
    aget-object v11, v7, v10

    .line 190
    .line 191
    new-instance v12, Ljava/io/File;

    .line 192
    .line 193
    invoke-direct {v12, v8, v11}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v12}, Ljava/io/File;->delete()Z

    .line 197
    .line 198
    .line 199
    add-int/lit8 v10, v10, 0x1

    .line 200
    .line 201
    goto :goto_3

    .line 202
    :cond_7
    :goto_4
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 203
    .line 204
    .line 205
    move-result-object v7

    .line 206
    invoke-virtual {v7}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 207
    .line 208
    .line 209
    move-result-object v7

    .line 210
    if-eqz v7, :cond_8

    .line 211
    .line 212
    const-string v8, "milk_shaders"

    .line 213
    .line 214
    invoke-static {v7, v8}, Lׅ/ww0;->X(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;

    .line 215
    .line 216
    .line 217
    move-result-object v7

    .line 218
    goto :goto_5

    .line 219
    :cond_8
    const/4 v7, 0x0

    .line 220
    :goto_5
    if-eqz v7, :cond_9

    .line 221
    .line 222
    new-instance v8, Lׅ/a6;

    .line 223
    .line 224
    const/4 v9, 0x1

    .line 225
    invoke-direct {v8, v9}, Lׅ/a6;-><init>(I)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v7, v8}, Ljava/io/File;->listFiles(Ljava/io/FileFilter;)[Ljava/io/File;

    .line 229
    .line 230
    .line 231
    :cond_9
    sget-object v7, Lׅ/p20;->t2:Lׅ/yf0;

    .line 232
    .line 233
    invoke-virtual {v7, v4}, Lׅ/zf0;->у(I)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v3, v5}, Lׅ/zf0;->у(I)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {p0, v4, v5}, Lcom/maxmpz/app/base/BaseApplication;->b(II)V

    .line 240
    .line 241
    .line 242
    :goto_6
    sget-object v3, Lׅ/p20;->J1:Lׅ/yf0;

    .line 243
    .line 244
    iget v4, v3, Lׅ/zf0;->А:I

    .line 245
    .line 246
    if-lez v4, :cond_a

    .line 247
    .line 248
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 249
    .line 250
    if-eq v4, v5, :cond_a

    .line 251
    .line 252
    sget-object v3, Lׅ/p20;->S1:Lׅ/yf0;

    .line 253
    .line 254
    invoke-virtual {v3, v6}, Lׅ/zf0;->у(I)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {p0, v4}, Lcom/maxmpz/app/base/BaseApplication;->c(I)V

    .line 258
    .line 259
    .line 260
    goto :goto_7

    .line 261
    :cond_a
    if-nez v4, :cond_b

    .line 262
    .line 263
    sget-object v4, Lׅ/p20;->S1:Lׅ/yf0;

    .line 264
    .line 265
    invoke-virtual {v4, v6}, Lׅ/zf0;->у(I)V

    .line 266
    .line 267
    .line 268
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 269
    .line 270
    invoke-virtual {v3, v4}, Lׅ/zf0;->у(I)V

    .line 271
    .line 272
    .line 273
    sget-object v3, Lׅ/p20;->Н:Lׅ/p20;

    .line 274
    .line 275
    invoke-virtual {v3, v6}, Lׅ/m30;->c(Z)V

    .line 276
    .line 277
    .line 278
    :cond_b
    :goto_7
    iget v3, p0, Lcom/maxmpz/app/base/BaseApplication;->р:I

    .line 279
    .line 280
    invoke-static {p0}, Lcom/maxmpz/app/base/BaseApplication;->О(Landroid/content/Context;)I

    .line 281
    .line 282
    .line 283
    move-result v4

    .line 284
    if-eq v3, v4, :cond_c

    .line 285
    .line 286
    const/4 v0, 0x1

    .line 287
    :cond_c
    invoke-virtual {p0, v0}, Lcom/maxmpz/app/base/BaseApplication;->C(Z)V

    .line 288
    .line 289
    .line 290
    sput-boolean v2, Lcom/maxmpz/app/base/BaseApplication;->s:Z

    .line 291
    .line 292
    new-instance v0, Lׅ/g31;

    .line 293
    .line 294
    invoke-direct {v0, p0}, Lׅ/g31;-><init>(Lcom/maxmpz/app/base/BaseApplication;)V

    .line 295
    .line 296
    .line 297
    iput-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->О:Lׅ/g31;

    .line 298
    .line 299
    new-instance v0, Lׅ/e10;

    .line 300
    .line 301
    invoke-direct {v0}, Lׅ/e10;-><init>()V

    .line 302
    .line 303
    .line 304
    iput-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->O:Lׅ/e10;

    .line 305
    .line 306
    invoke-super {p0}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->onCreate()V

    .line 307
    .line 308
    .line 309
    :try_start_1
    const-string v0, "power"

    .line 310
    .line 311
    invoke-virtual {p0, v0}, Lcom/maxmpz/app/base/BaseApplication;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    check-cast v0, Landroid/os/PowerManager;

    .line 316
    .line 317
    invoke-virtual {v0}, Landroid/os/PowerManager;->isInteractive()Z

    .line 318
    .line 319
    .line 320
    move-result v0

    .line 321
    iput-boolean v0, p0, Lcom/maxmpz/app/base/BaseApplication;->о:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 322
    .line 323
    goto :goto_8

    .line 324
    :catchall_0
    move-exception v0

    .line 325
    const-string v2, ""

    .line 326
    .line 327
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 328
    .line 329
    .line 330
    :goto_8
    return-void
.end method

.method public onLowMemory()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/app/Application;->onLowMemory()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Landroid/database/sqlite/SQLiteDatabase;->releaseMemory()I

    .line 5
    .line 6
    .line 7
    invoke-static {}, Ljava/lang/System;->gc()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onTrimMemory(I)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/app/Application;->onTrimMemory(I)V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0xa

    .line 5
    .line 6
    if-eq p1, v0, :cond_1

    .line 7
    .line 8
    const/16 v0, 0xf

    .line 9
    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/16 v0, 0x3c

    .line 13
    .line 14
    if-lt p1, v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return-void

    .line 18
    :cond_1
    :goto_0
    invoke-static {}, Landroid/database/sqlite/SQLiteDatabase;->releaseMemory()I

    .line 19
    .line 20
    .line 21
    invoke-static {}, Ljava/lang/System;->gc()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final p(Z)V
    .locals 3

    .line 1
    sget-object v0, Lׅ/m90;->INSTANCE:Lׅ/u90;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    new-instance p1, Lׅ/q8;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {p1, p0, v1}, Lׅ/q8;-><init>(Lcom/maxmpz/app/base/BaseApplication;I)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance p1, Lׅ/q8;

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    invoke-direct {p1, p0, v1}, Lׅ/q8;-><init>(Lcom/maxmpz/app/base/BaseApplication;I)V

    .line 16
    .line 17
    .line 18
    :goto_0
    const-wide/16 v1, 0xfa

    .line 19
    .line 20
    invoke-virtual {v0, p1, v1, v2}, Lׅ/u90;->B(Ljava/lang/Runnable;J)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final y()Landroid/content/res/Resources;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->e:Landroid/content/res/Resources;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-super {p0}, Landroid/app/Application;->getResources()Landroid/content/res/Resources;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final К(Landroid/content/res/Configuration;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->d:Lׅ/sv1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v2, v0, Lׅ/sv1;->у:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    iget-object v0, v0, Lׅ/sv1;->х:Ljava/util/Locale;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object p1, p1, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    return p1

    .line 30
    :cond_0
    return v1
.end method

.method public final Н(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 5

    .line 1
    sget-wide v0, Lׅ/s8;->х:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    sget-object v0, Lׅ/ty1;->В:Ljava/lang/Class;

    .line 11
    .line 12
    monitor-enter v0

    .line 13
    :try_start_0
    const-string v1, "sac"

    .line 14
    .line 15
    invoke-static {v1}, Lׅ/ty1;->B(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-static {p1, p2, v1}, Lׅ/fxC6;->fL(Ljava/lang/Object;Ljava/lang/Object;I)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_2

    .line 24
    .line 25
    sget p1, Lׅ/ty1;->A:I

    .line 26
    .line 27
    const/4 p2, 0x3

    .line 28
    if-ne p1, p2, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 p1, 0x1

    .line 32
    invoke-static {p1}, Lׅ/fxC6;->E(I)V

    .line 33
    .line 34
    .line 35
    :cond_2
    :goto_0
    monitor-exit v0

    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    throw p1
.end method

.method public Р(Z)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->j:Lׅ/s8;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    sget-wide v1, Lׅ/s8;->х:J

    .line 9
    .line 10
    const-wide/16 v3, 0x0

    .line 11
    .line 12
    cmp-long p1, v1, v3

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-static {}, Lׅ/yn1;->С()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    :goto_0
    return-void

    .line 24
    :cond_1
    new-instance p1, Lׅ/r8;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-direct {p1, v1, v0}, Lׅ/r8;-><init>(ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    sget-object v0, Lׅ/ty1;->А:Lcom/maxmpz/app/base/BaseApplication;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const-string v1, "__Executors"

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v1, "null cannot be cast to non-null type com.maxmpz.async.Executors"

    .line 45
    .line 46
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    check-cast v0, Lׅ/e10;

    .line 50
    .line 51
    invoke-virtual {v0}, Lׅ/e10;->A()Lׅ/hd;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p1, Lׅ/ez0;->X:Lׅ/a10;

    .line 56
    .line 57
    new-instance v0, Lׅ/sy1;

    .line 58
    .line 59
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v0}, Lׅ/ez0;->х(Ljava/lang/Object;)Lׅ/ez0;

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_2
    const-string p1, "app"

    .line 67
    .line 68
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->throwUninitializedPropertyAccessException(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const/4 p1, 0x0

    .line 72
    throw p1
.end method

.method public abstract С()V
.end method

.method public Х()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/app/base/BaseApplication;->getPackageName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public abstract о(Z)[Ljava/lang/String;
.end method

.method public abstract р()Lׅ/h41;
.end method

.method public abstract с()V
.end method

.method public final у()Landroid/content/res/Resources;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->d:Lׅ/sv1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/sv1;->Р:Lׅ/sx1;

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/sx1;->X:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Landroid/content/res/Resources;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-super {p0}, Landroid/app/Application;->getResources()Landroid/content/res/Resources;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method public final х(Landroid/content/res/Configuration;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/app/base/BaseApplication;->d:Lׅ/sv1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v2, v0, Lׅ/sv1;->у:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_1

    .line 13
    .line 14
    iget-object v2, v0, Lׅ/sv1;->х:Ljava/util/Locale;

    .line 15
    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    iget-object v3, p1, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 19
    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    invoke-virtual {v2, v3}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    iget-object v1, v0, Lׅ/sv1;->х:Ljava/util/Locale;

    .line 29
    .line 30
    invoke-static {v1}, Ljava/util/Locale;->setDefault(Ljava/util/Locale;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v1}, Landroid/content/res/Configuration;->setLocale(Ljava/util/Locale;)V

    .line 34
    .line 35
    .line 36
    invoke-static {}, Lׅ/z70;->В()Ljava/util/Formatter;

    .line 37
    .line 38
    .line 39
    iget-object v1, v0, Lׅ/sv1;->А:Landroid/content/res/Resources;

    .line 40
    .line 41
    if-eqz v1, :cond_0

    .line 42
    .line 43
    iget-object v0, v0, Lׅ/sv1;->Р:Lׅ/sx1;

    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    invoke-virtual {v0, p1, v2, v1}, Lׅ/sx1;->Х(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;Landroid/content/res/Resources;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    const/4 p1, 0x1

    .line 50
    return p1

    .line 51
    :cond_1
    return v1
.end method
