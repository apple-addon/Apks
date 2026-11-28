.class public Lcom/maxmpz/audioplayer/plugin/NativePluginManager;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final K:Ljava/util/HashMap;

.field public static final Н:[Ljava/lang/Class;


# instance fields
.field public A:[Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

.field public final B:Ljava/lang/String;

.field public volatile X:Z

.field public final x:Ljava/lang/Object;

.field public volatile y:[Lׅ/b51;

.field public А:Ljava/util/HashMap;

.field public final В:Lcom/maxmpz/audioplayer/Application;

.field public final К:Lׅ/cy0;

.field public final Х:Lcom/maxmpz/audioplayer/plugin/InternalPluginService$NullPluginService;

.field public final у:[Ljava/lang/Object;

.field public final х:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->K:Ljava/util/HashMap;

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    new-array v0, v0, [Ljava/lang/Class;

    .line 10
    .line 11
    const-class v1, Landroid/content/Context;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    aput-object v1, v0, v2

    .line 15
    .line 16
    const-class v1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    aput-object v1, v0, v2

    .line 20
    .line 21
    sput-object v0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->Н:[Ljava/lang/Class;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lcom/maxmpz/audioplayer/Application;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->А:Ljava/util/HashMap;

    .line 11
    .line 12
    new-array v0, v1, [Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->A:[Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 15
    .line 16
    new-instance v0, Ljava/lang/Object;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->х:Ljava/lang/Object;

    .line 22
    .line 23
    new-instance v0, Ljava/lang/Object;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->x:Ljava/lang/Object;

    .line 29
    .line 30
    const/4 v0, 0x2

    .line 31
    new-array v0, v0, [Ljava/lang/Object;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->у:[Ljava/lang/Object;

    .line 34
    .line 35
    new-instance v0, Lׅ/cy0;

    .line 36
    .line 37
    const/16 v2, 0x8

    .line 38
    .line 39
    invoke-direct {v0, v2, v1}, Lׅ/cy0;-><init>(II)V

    .line 40
    .line 41
    .line 42
    iput-object v0, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->К:Lׅ/cy0;

    .line 43
    .line 44
    iput-object p1, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->В:Lcom/maxmpz/audioplayer/Application;

    .line 45
    .line 46
    const-string v0, "com.maxmpz.audioplayer"

    .line 47
    .line 48
    iput-object v0, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->B:Ljava/lang/String;

    .line 49
    .line 50
    new-instance v0, Lcom/maxmpz/audioplayer/plugin/InternalPluginService$NullPluginService;

    .line 51
    .line 52
    new-instance v2, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 53
    .line 54
    const-string v3, "null"

    .line 55
    .line 56
    const/4 v4, -0x1

    .line 57
    invoke-direct {v2, v3, v4, v1, v3}, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-direct {v0, p1, v2}, Lcom/maxmpz/audioplayer/plugin/InternalPluginService$NullPluginService;-><init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V

    .line 61
    .line 62
    .line 63
    iput-object v0, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->Х:Lcom/maxmpz/audioplayer/plugin/InternalPluginService$NullPluginService;

    .line 64
    .line 65
    return-void
.end method

.method public static X(Ljava/lang/String;Z)I
    .locals 1

    .line 1
    const-string v0, "PA_PLUGIN_TYPE_DECODER"

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const-string v0, "PA_PLUGIN_TYPE_DSP"

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    const/4 p0, 0x2

    .line 20
    return p0

    .line 21
    :cond_1
    const-string v0, "PA_PLUGIN_TYPE_OUTPUT"

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    const/4 p0, 0x3

    .line 30
    return p0

    .line 31
    :cond_2
    if-eqz p1, :cond_8

    .line 32
    .line 33
    const-string p1, "PA_PLUGIN_TYPE_INTERNAL_SUBSYSTEM"

    .line 34
    .line 35
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_3

    .line 40
    .line 41
    const/high16 p0, -0x80000000

    .line 42
    .line 43
    return p0

    .line 44
    :cond_3
    const-string p1, "PA_PLUGIN_TYPE_INTERNAL_DSP"

    .line 45
    .line 46
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_4

    .line 51
    .line 52
    const p0, -0x7ffffffe

    .line 53
    .line 54
    .line 55
    return p0

    .line 56
    :cond_4
    const-string p1, "PA_PLUGIN_TYPE_INTERNAL_DSPI"

    .line 57
    .line 58
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-eqz p1, :cond_5

    .line 63
    .line 64
    const p0, -0x7ffffff8

    .line 65
    .line 66
    .line 67
    return p0

    .line 68
    :cond_5
    const-string p1, "PA_PLUGIN_TYPE_INTERNAL_OUTPUT"

    .line 69
    .line 70
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_6

    .line 75
    .line 76
    const p0, -0x7ffffffd

    .line 77
    .line 78
    .line 79
    return p0

    .line 80
    :cond_6
    const-string p1, "PA_PLUGIN_TYPE_INTERNAL_RESAMPLER"

    .line 81
    .line 82
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-eqz p1, :cond_7

    .line 87
    .line 88
    const p0, -0x7ffffff9

    .line 89
    .line 90
    .line 91
    return p0

    .line 92
    :cond_7
    const-string p1, "PA_PLUGIN_TYPE_INTERNAL_DECODER"

    .line 93
    .line 94
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    if-eqz p0, :cond_8

    .line 99
    .line 100
    const p0, -0x7fffffff

    .line 101
    .line 102
    .line 103
    return p0

    .line 104
    :cond_8
    const/4 p0, -0x1

    .line 105
    return p0
.end method

.method private static native native_get_plugins()[Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;
.end method


# virtual methods
.method public final A(I)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->X:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "NativePluginManager"

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    const-string p1, "not loaded yet"

    .line 9
    .line 10
    invoke-static {v2, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-object v1

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->A:[Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 15
    .line 16
    if-ltz p1, :cond_2

    .line 17
    .line 18
    array-length v3, v0

    .line 19
    if-lt p1, v3, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    aget-object p1, v0, p1

    .line 23
    .line 24
    return-object p1

    .line 25
    :cond_2
    :goto_0
    const-string v0, "getNativePlugin() bad pluginID="

    .line 26
    .line 27
    invoke-static {p1, v0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {v2, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    return-object v1
.end method

.method public final B(Ljava/lang/String;)Lׅ/jg0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->х(Ljava/lang/String;)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->В(Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)Lׅ/jg0;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final x()[Lׅ/b51;
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->y:[Lׅ/b51;

    .line 4
    .line 5
    if-nez v0, :cond_b

    .line 6
    .line 7
    iget-object v2, v1, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->x:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v2

    .line 10
    :try_start_0
    iget-object v0, v1, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->y:[Lׅ/b51;

    .line 11
    .line 12
    if-nez v0, :cond_a

    .line 13
    .line 14
    iget-object v0, v1, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->B:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v3, v1, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->В:Lcom/maxmpz/audioplayer/Application;

    .line 17
    .line 18
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    iget-object v4, v1, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->В:Lcom/maxmpz/audioplayer/Application;

    .line 23
    .line 24
    invoke-virtual {v4}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    iget-object v5, v1, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->A:[Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 29
    .line 30
    new-instance v6, Ljava/util/HashSet;

    .line 31
    .line 32
    invoke-direct {v6}, Ljava/util/HashSet;-><init>()V

    .line 33
    .line 34
    .line 35
    new-instance v7, Ljava/util/HashMap;

    .line 36
    .line 37
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 38
    .line 39
    .line 40
    const/4 v8, 0x0

    .line 41
    const/4 v9, 0x0

    .line 42
    :goto_0
    array-length v10, v5

    .line 43
    if-ge v9, v10, :cond_2

    .line 44
    .line 45
    aget-object v10, v5, v9

    .line 46
    .line 47
    invoke-virtual {v10}, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->getPackage()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v11

    .line 51
    iget v12, v10, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->flags:I

    .line 52
    .line 53
    const/high16 v13, -0x80000000

    .line 54
    .line 55
    and-int/2addr v12, v13

    .line 56
    if-eqz v12, :cond_1

    .line 57
    .line 58
    invoke-virtual {v0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v12

    .line 62
    if-eqz v12, :cond_0

    .line 63
    .line 64
    move-object v11, v3

    .line 65
    goto :goto_1

    .line 66
    :cond_0
    new-instance v3, Ljava/lang/RuntimeException;

    .line 67
    .line 68
    new-instance v4, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    const-string v5, "bad pak="

    .line 74
    .line 75
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    const-string v5, " plugin="

    .line 82
    .line 83
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    iget-object v5, v10, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    const-string v5, " paPak="

    .line 92
    .line 93
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-direct {v3, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    throw v3

    .line 107
    :catchall_0
    move-exception v0

    .line 108
    goto/16 :goto_7

    .line 109
    .line 110
    :cond_1
    :goto_1
    invoke-virtual {v6, v11}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    iget-object v11, v10, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 114
    .line 115
    invoke-virtual {v7, v11, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    add-int/lit8 v9, v9, 0x1

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_2
    array-length v3, v5

    .line 122
    new-array v9, v3, [Lׅ/b51;

    .line 123
    .line 124
    new-instance v10, Ljava/util/ArrayList;

    .line 125
    .line 126
    const/16 v0, 0x20

    .line 127
    .line 128
    invoke-direct {v10, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v6}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    :cond_3
    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-eqz v0, :cond_7

    .line 140
    .line 141
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    check-cast v0, Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 146
    .line 147
    const/16 v11, 0x80

    .line 148
    .line 149
    :try_start_1
    invoke-virtual {v4, v0, v11}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 154
    .line 155
    .line 156
    move-result v11

    .line 157
    const v12, 0x7f160021

    .line 158
    .line 159
    .line 160
    const/4 v13, 0x1

    .line 161
    invoke-static {v4, v0, v12, v13, v10}, Lׅ/tt0;->K(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;IZLjava/util/ArrayList;)Z

    .line 162
    .line 163
    .line 164
    move-result v12

    .line 165
    if-eqz v12, :cond_3

    .line 166
    .line 167
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 168
    .line 169
    .line 170
    move-result v12

    .line 171
    sub-int/2addr v12, v13

    .line 172
    if-gt v12, v11, :cond_4

    .line 173
    .line 174
    const-string v13, "NativePluginManager"

    .line 175
    .line 176
    new-instance v14, Ljava/lang/StringBuilder;

    .line 177
    .line 178
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 179
    .line 180
    .line 181
    const-string v15, "bad result from PluginDiscovery.findAPKPlugins, startIx="

    .line 182
    .line 183
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    const-string v15, " endIx="

    .line 190
    .line 191
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    const-string v15, " app="

    .line 198
    .line 199
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    iget-object v0, v0, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 203
    .line 204
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    new-instance v14, Ljava/lang/Exception;

    .line 212
    .line 213
    invoke-direct {v14}, Ljava/lang/Exception;-><init>()V

    .line 214
    .line 215
    .line 216
    invoke-static {v13, v0, v14}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 217
    .line 218
    .line 219
    goto :goto_3

    .line 220
    :catchall_1
    move-exception v0

    .line 221
    goto :goto_5

    .line 222
    :cond_4
    :goto_3
    if-gt v11, v12, :cond_3

    .line 223
    .line 224
    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    check-cast v0, Lׅ/b51;

    .line 229
    .line 230
    iget-object v13, v0, Lׅ/b51;->B:Ljava/lang/String;

    .line 231
    .line 232
    invoke-virtual {v7, v13}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v13

    .line 236
    check-cast v13, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 237
    .line 238
    if-nez v13, :cond_5

    .line 239
    .line 240
    goto :goto_4

    .line 241
    :cond_5
    iget v14, v13, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 242
    .line 243
    aget-object v15, v9, v14

    .line 244
    .line 245
    if-eqz v15, :cond_6

    .line 246
    .line 247
    const-string v0, "NativePluginManager"

    .line 248
    .line 249
    new-instance v14, Ljava/lang/StringBuilder;

    .line 250
    .line 251
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 252
    .line 253
    .line 254
    const-string v15, "already has id="

    .line 255
    .line 256
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    iget v15, v13, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 260
    .line 261
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    const-string v15, " in cache, plugin="

    .line 265
    .line 266
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    iget-object v13, v13, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 270
    .line 271
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v13

    .line 278
    invoke-static {v0, v13}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 279
    .line 280
    .line 281
    goto :goto_4

    .line 282
    :cond_6
    aput-object v0, v9, v14
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 283
    .line 284
    :goto_4
    add-int/lit8 v11, v11, 0x1

    .line 285
    .line 286
    goto :goto_3

    .line 287
    :goto_5
    :try_start_2
    const-string v11, "NativePluginManager"

    .line 288
    .line 289
    const-string v12, ""

    .line 290
    .line 291
    invoke-static {v11, v12, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 292
    .line 293
    .line 294
    goto/16 :goto_2

    .line 295
    .line 296
    :cond_7
    :goto_6
    if-ge v8, v3, :cond_9

    .line 297
    .line 298
    aget-object v0, v9, v8

    .line 299
    .line 300
    if-nez v0, :cond_8

    .line 301
    .line 302
    const-string v0, "NativePluginManager"

    .line 303
    .line 304
    const-string v4, ""

    .line 305
    .line 306
    new-instance v6, Ljava/lang/RuntimeException;

    .line 307
    .line 308
    new-instance v7, Ljava/lang/StringBuilder;

    .line 309
    .line 310
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 311
    .line 312
    .line 313
    const-string v10, "No pluginInfo xml defined for id="

    .line 314
    .line 315
    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    const-string v10, " plugin="

    .line 322
    .line 323
    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    aget-object v10, v5, v8

    .line 327
    .line 328
    iget-object v10, v10, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 329
    .line 330
    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 331
    .line 332
    .line 333
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object v7

    .line 337
    invoke-direct {v6, v7}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 338
    .line 339
    .line 340
    invoke-static {v0, v4, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 341
    .line 342
    .line 343
    aget-object v0, v5, v8

    .line 344
    .line 345
    new-instance v10, Lׅ/b51;

    .line 346
    .line 347
    iget-object v11, v0, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 348
    .line 349
    iget v4, v0, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->flags:I

    .line 350
    .line 351
    const v6, -0x7fffff01

    .line 352
    .line 353
    .line 354
    and-int v12, v4, v6

    .line 355
    .line 356
    iget-object v13, v0, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->name:Ljava/lang/String;

    .line 357
    .line 358
    const-string v16, "<unknown>"

    .line 359
    .line 360
    const/16 v25, 0x0

    .line 361
    .line 362
    const/16 v26, 0x0

    .line 363
    .line 364
    const/4 v14, 0x0

    .line 365
    const/4 v15, 0x0

    .line 366
    const/16 v18, 0x0

    .line 367
    .line 368
    const/16 v19, 0x0

    .line 369
    .line 370
    const/16 v20, 0x0

    .line 371
    .line 372
    const/16 v21, 0x0

    .line 373
    .line 374
    const/16 v22, 0x0

    .line 375
    .line 376
    const/16 v23, 0x0

    .line 377
    .line 378
    const/16 v24, 0x0

    .line 379
    .line 380
    move-object/from16 v17, v11

    .line 381
    .line 382
    invoke-direct/range {v10 .. v26}, Lׅ/b51;-><init>(Ljava/lang/String;ILjava/lang/String;IILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 383
    .line 384
    .line 385
    aput-object v10, v9, v8

    .line 386
    .line 387
    :cond_8
    add-int/lit8 v8, v8, 0x1

    .line 388
    .line 389
    goto :goto_6

    .line 390
    :cond_9
    iput-object v9, v1, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->y:[Lׅ/b51;

    .line 391
    .line 392
    move-object v0, v9

    .line 393
    :cond_a
    monitor-exit v2

    .line 394
    return-object v0

    .line 395
    :goto_7
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 396
    throw v0

    .line 397
    :cond_b
    return-object v0
.end method

.method public final y()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->х:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->X:Z

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    const-string v1, "NativePluginManager"

    .line 9
    .line 10
    const-string v2, "already loaded"

    .line 11
    .line 12
    new-instance v3, Ljava/lang/Exception;

    .line 13
    .line 14
    invoke-direct {v3}, Ljava/lang/Exception;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-static {v1, v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 18
    .line 19
    .line 20
    monitor-exit v0

    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception v1

    .line 23
    goto :goto_2

    .line 24
    :cond_0
    new-instance v1, Ljava/util/HashMap;

    .line 25
    .line 26
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->native_get_plugins()[Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_4

    .line 35
    .line 36
    const/4 v4, 0x0

    .line 37
    :goto_0
    array-length v5, v2

    .line 38
    if-ge v4, v5, :cond_4

    .line 39
    .line 40
    aget-object v5, v2, v4

    .line 41
    .line 42
    if-eqz v5, :cond_3

    .line 43
    .line 44
    iget v6, v5, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->flags:I

    .line 45
    .line 46
    and-int/lit16 v6, v6, 0xff

    .line 47
    .line 48
    iget-object v7, v5, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v7}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    if-nez v7, :cond_2

    .line 55
    .line 56
    iget v7, v5, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 57
    .line 58
    if-ltz v7, :cond_2

    .line 59
    .line 60
    if-ge v6, v3, :cond_1

    .line 61
    .line 62
    if-nez v6, :cond_2

    .line 63
    .line 64
    iget v7, v5, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->flags:I

    .line 65
    .line 66
    const/high16 v8, -0x80000000

    .line 67
    .line 68
    and-int/2addr v7, v8

    .line 69
    if-eqz v7, :cond_2

    .line 70
    .line 71
    :cond_1
    iget-object v6, v5, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v1, v6, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_2
    const-string v7, "NativePluginManager"

    .line 78
    .line 79
    new-instance v8, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 82
    .line 83
    .line 84
    const-string v9, "Bad native plugin="

    .line 85
    .line 86
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const-string v5, " type="

    .line 93
    .line 94
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-static {v6}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    invoke-static {v7, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 109
    .line 110
    .line 111
    :cond_3
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_4
    iput-object v1, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->А:Ljava/util/HashMap;

    .line 115
    .line 116
    iput-object v2, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->A:[Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 117
    .line 118
    iput-boolean v3, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->X:Z

    .line 119
    .line 120
    monitor-exit v0

    .line 121
    return-void

    .line 122
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 123
    throw v1
.end method

.method public final А(Ljava/util/ArrayList;[I)V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->X:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_2

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->x()[Lׅ/b51;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    array-length v3, v0

    .line 13
    if-ge v2, v3, :cond_3

    .line 14
    .line 15
    aget-object v3, v0, v2

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    :goto_1
    array-length v5, p2

    .line 19
    if-ge v4, v5, :cond_2

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    aget v5, p2, v4

    .line 24
    .line 25
    iget v6, v3, Lׅ/b51;->A:I

    .line 26
    .line 27
    if-ne v5, v6, :cond_1

    .line 28
    .line 29
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_3
    :goto_2
    return-void
.end method

.method public final В(Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)Lׅ/jg0;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->К:Lׅ/cy0;

    .line 6
    .line 7
    monitor-enter v1

    .line 8
    :try_start_0
    iget-object v2, p1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Lׅ/cy0;->А(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    check-cast v2, Lׅ/jg0;

    .line 15
    .line 16
    iget-object v3, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->Х:Lcom/maxmpz/audioplayer/plugin/InternalPluginService$NullPluginService;

    .line 17
    .line 18
    if-ne v2, v3, :cond_1

    .line 19
    .line 20
    monitor-exit v1

    .line 21
    return-object v0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto/16 :goto_5

    .line 24
    .line 25
    :cond_1
    if-eqz v2, :cond_2

    .line 26
    .line 27
    monitor-exit v1

    .line 28
    return-object v2

    .line 29
    :cond_2
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    :try_start_1
    iget-object v3, p1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 31
    .line 32
    const/16 v4, 0x2e

    .line 33
    .line 34
    invoke-virtual {v3, v4}, Ljava/lang/String;->lastIndexOf(I)I

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    if-ltz v5, :cond_3

    .line 39
    .line 40
    invoke-virtual {v3, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    goto :goto_0

    .line 45
    :cond_3
    const-string v3, ""

    .line 46
    .line 47
    :goto_0
    new-instance v5, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    iget-object v6, p1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 53
    .line 54
    const/16 v7, 0x2f

    .line 55
    .line 56
    invoke-virtual {v6, v7, v4}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v4, "."

    .line 64
    .line 65
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const/4 v4, 0x1

    .line 69
    invoke-virtual {v3, v4}, Ljava/lang/String;->charAt(I)C

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    invoke-static {v6}, Ljava/lang/Character;->toUpperCase(C)C

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const/4 v6, 0x2

    .line 81
    invoke-virtual {v3, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const-string v3, "PluginService"

    .line 89
    .line 90
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    sget-object v5, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->K:Ljava/util/HashMap;

    .line 98
    .line 99
    invoke-virtual {v5, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    check-cast v6, Ljava/lang/reflect/Constructor;

    .line 104
    .line 105
    if-nez v6, :cond_4

    .line 106
    .line 107
    iget-object v7, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->В:Lcom/maxmpz/audioplayer/Application;

    .line 108
    .line 109
    invoke-virtual {v7}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 110
    .line 111
    .line 112
    move-result-object v7

    .line 113
    invoke-virtual {v7, v3}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    if-eqz v7, :cond_4

    .line 118
    .line 119
    sget-object v6, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->Н:[Ljava/lang/Class;

    .line 120
    .line 121
    invoke-virtual {v7, v6}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    invoke-virtual {v6, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v5, v3, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :catchall_1
    move-exception v2

    .line 133
    goto :goto_2

    .line 134
    :cond_4
    :goto_1
    if-eqz v6, :cond_5

    .line 135
    .line 136
    iget-object v2, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->у:[Ljava/lang/Object;

    .line 137
    .line 138
    iget-object v3, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->В:Lcom/maxmpz/audioplayer/Application;

    .line 139
    .line 140
    const/4 v5, 0x0

    .line 141
    aput-object v3, v2, v5

    .line 142
    .line 143
    aput-object p1, v2, v4

    .line 144
    .line 145
    invoke-virtual {v6, v2}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    check-cast v2, Lׅ/jg0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 150
    .line 151
    goto :goto_3

    .line 152
    :goto_2
    const-string v3, "NativePluginManager"

    .line 153
    .line 154
    new-instance v4, Ljava/lang/StringBuilder;

    .line 155
    .line 156
    const-string v5, "getInternalPluginService="

    .line 157
    .line 158
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    iget-object v5, p1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 162
    .line 163
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    invoke-static {v3, v4, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 171
    .line 172
    .line 173
    iget-object v2, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->Х:Lcom/maxmpz/audioplayer/plugin/InternalPluginService$NullPluginService;

    .line 174
    .line 175
    :cond_5
    :goto_3
    monitor-enter v1

    .line 176
    :try_start_2
    iget-object p1, p1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 177
    .line 178
    invoke-virtual {v1, p1, v2}, Lׅ/cy0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 182
    iget-object p1, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->Х:Lcom/maxmpz/audioplayer/plugin/InternalPluginService$NullPluginService;

    .line 183
    .line 184
    if-ne v2, p1, :cond_6

    .line 185
    .line 186
    goto :goto_4

    .line 187
    :cond_6
    move-object v0, v2

    .line 188
    :goto_4
    return-object v0

    .line 189
    :catchall_2
    move-exception p1

    .line 190
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 191
    throw p1

    .line 192
    :goto_5
    :try_start_4
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 193
    throw p1
.end method

.method public final К(I)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->X:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "NativePluginManager"

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    const-string p1, "not loaded yet"

    .line 9
    .line 10
    invoke-static {v2, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-object v1

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->A:[Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 15
    .line 16
    if-ltz p1, :cond_3

    .line 17
    .line 18
    array-length v3, v0

    .line 19
    if-lt p1, v3, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    aget-object v0, v0, p1

    .line 23
    .line 24
    if-nez v0, :cond_2

    .line 25
    .line 26
    const-string v0, "null plugin for pluginID="

    .line 27
    .line 28
    invoke-static {p1, v0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {v2, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return-object v1

    .line 36
    :cond_2
    return-object v0

    .line 37
    :cond_3
    :goto_0
    const-string v0, "bad pluginID="

    .line 38
    .line 39
    invoke-static {p1, v0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-static {v2, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    return-object v1
.end method

.method public final Х(I)Lׅ/b51;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->x()[Lׅ/b51;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-ltz p1, :cond_1

    .line 6
    .line 7
    array-length v1, v0

    .line 8
    if-lt p1, v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    aget-object p1, v0, p1

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_1
    :goto_0
    const-string v0, "getPluginInfo() bad pluginID="

    .line 15
    .line 16
    invoke-static {p1, v0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string v0, "NativePluginManager"

    .line 21
    .line 22
    invoke-static {v0, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    return-object p1
.end method

.method public final у(ILׅ/d51;)V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->X:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string p1, "NativePluginManager"

    .line 6
    .line 7
    const-string p2, "not loaded yet"

    .line 8
    .line 9
    invoke-static {p1, p2}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->A:[Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    :goto_0
    array-length v2, v0

    .line 17
    if-ge v1, v2, :cond_3

    .line 18
    .line 19
    aget-object v2, v0, v1

    .line 20
    .line 21
    iget v3, v2, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->flags:I

    .line 22
    .line 23
    and-int/lit16 v4, v3, 0x200

    .line 24
    .line 25
    if-eqz v4, :cond_2

    .line 26
    .line 27
    const/high16 v4, -0x80000000

    .line 28
    .line 29
    and-int/2addr v3, v4

    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0, v2}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->В(Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)Lׅ/jg0;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    monitor-enter v2

    .line 39
    :try_start_0
    invoke-virtual {v2, p1, p2}, Lׅ/jg0;->Х(ILׅ/d51;)V

    .line 40
    .line 41
    .line 42
    monitor-exit v2

    .line 43
    goto :goto_1

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    throw p1

    .line 47
    :cond_1
    new-instance p1, Ljava/lang/RuntimeException;

    .line 48
    .line 49
    const-string p2, "TODO"

    .line 50
    .line 51
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p1

    .line 55
    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_3
    return-void
.end method

.method public final х(Ljava/lang/String;)Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->X:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string p1, "NativePluginManager"

    .line 6
    .line 7
    const-string v0, "not loaded yet"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    return-object p1

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->А:Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 21
    .line 22
    return-object p1
.end method
