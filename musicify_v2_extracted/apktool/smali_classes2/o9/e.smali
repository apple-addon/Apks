.class public final Lo9/e;
.super Landroidx/room/x;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache_Impl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache_Impl;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lo9/e;->a:Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache_Impl;

    .line 2
    .line 3
    const-string p1, "b1fbb3de5661bc1d2f66d8d51d4fdb39"

    .line 4
    .line 5
    const/4 v0, 0x4

    .line 6
    const-string v1, "b2a7fe596d5e4aba7fc9ea344ce36302"

    .line 7
    .line 8
    invoke-direct {p0, v0, v1, p1}, Landroidx/room/x;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final createAllTables(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "CREATE TABLE IF NOT EXISTS `CachedAudioAnalysis` (`id` TEXT NOT NULL, `json_value` TEXT NOT NULL, `source` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `hasFades` INTEGER NOT NULL, PRIMARY KEY(`id`))"

    .line 7
    .line 8
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"

    .line 12
    .line 13
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'b2a7fe596d5e4aba7fc9ea344ce36302\')"

    .line 17
    .line 18
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final dropAllTables(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "DROP TABLE IF EXISTS `CachedAudioAnalysis`"

    .line 7
    .line 8
    invoke-static {p0, p1}, LH1/a;->j(Ljava/lang/String;Lo5/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onCreate(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onOpen(Lo5/a;)V
    .locals 1

    .line 1
    const-string v0, "connection"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lo9/e;->a:Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache_Impl;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroidx/room/w;->internalInitInvalidationTracker(Lo5/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onPostMigrate(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onPreMigrate(Lo5/a;)V
    .locals 0

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lue/a;->g(Lo5/a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onValidateSchema(Lo5/a;)Landroidx/room/x$a;
    .locals 12

    .line 1
    const-string p0, "connection"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Ljava/util/LinkedHashMap;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lj5/j$a;

    .line 12
    .line 13
    const/4 v5, 0x1

    .line 14
    const/4 v1, 0x1

    .line 15
    const-string v2, "id"

    .line 16
    .line 17
    const-string v3, "TEXT"

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    const/4 v6, 0x1

    .line 21
    invoke-direct/range {v0 .. v6}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 22
    .line 23
    .line 24
    const-string v1, "id"

    .line 25
    .line 26
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    new-instance v2, Lj5/j$a;

    .line 30
    .line 31
    const/4 v7, 0x1

    .line 32
    const/4 v3, 0x0

    .line 33
    const-string v4, "json_value"

    .line 34
    .line 35
    const-string v5, "TEXT"

    .line 36
    .line 37
    const/4 v6, 0x0

    .line 38
    const/4 v8, 0x1

    .line 39
    invoke-direct/range {v2 .. v8}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 40
    .line 41
    .line 42
    const-string v0, "json_value"

    .line 43
    .line 44
    invoke-interface {p0, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    new-instance v3, Lj5/j$a;

    .line 48
    .line 49
    const/4 v4, 0x0

    .line 50
    const-string v5, "source"

    .line 51
    .line 52
    const-string v6, "INTEGER"

    .line 53
    .line 54
    const/4 v7, 0x0

    .line 55
    const/4 v9, 0x1

    .line 56
    invoke-direct/range {v3 .. v9}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 57
    .line 58
    .line 59
    const-string v0, "source"

    .line 60
    .line 61
    invoke-interface {p0, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    new-instance v4, Lj5/j$a;

    .line 65
    .line 66
    const/4 v5, 0x0

    .line 67
    const-string v6, "timestamp"

    .line 68
    .line 69
    const-string v7, "INTEGER"

    .line 70
    .line 71
    const/4 v8, 0x0

    .line 72
    const/4 v10, 0x1

    .line 73
    invoke-direct/range {v4 .. v10}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 74
    .line 75
    .line 76
    const-string v0, "timestamp"

    .line 77
    .line 78
    invoke-interface {p0, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    new-instance v5, Lj5/j$a;

    .line 82
    .line 83
    const/4 v6, 0x0

    .line 84
    const-string v7, "hasFades"

    .line 85
    .line 86
    const-string v8, "INTEGER"

    .line 87
    .line 88
    const/4 v9, 0x0

    .line 89
    const/4 v11, 0x1

    .line 90
    invoke-direct/range {v5 .. v11}, Lj5/j$a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 91
    .line 92
    .line 93
    const-string v0, "hasFades"

    .line 94
    .line 95
    invoke-interface {p0, v0, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 99
    .line 100
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 101
    .line 102
    .line 103
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 104
    .line 105
    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    .line 106
    .line 107
    .line 108
    new-instance v2, Lj5/j;

    .line 109
    .line 110
    const-string v3, "CachedAudioAnalysis"

    .line 111
    .line 112
    invoke-direct {v2, v3, p0, v0, v1}, Lj5/j;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/AbstractSet;Ljava/util/AbstractSet;)V

    .line 113
    .line 114
    .line 115
    invoke-static {v3, p1}, Lj5/j$b;->a(Ljava/lang/String;Lo5/a;)Lj5/j;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    invoke-virtual {v2, p0}, Lj5/j;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    if-nez p1, :cond_0

    .line 124
    .line 125
    new-instance p1, Landroidx/room/x$a;

    .line 126
    .line 127
    new-instance v0, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    const-string v1, "CachedAudioAnalysis(com.apple.android.music.mediaapi.audioanalysis.cache.CachedAudioAnalysis).\n Expected:\n"

    .line 130
    .line 131
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    const-string v1, "\n Found:\n"

    .line 138
    .line 139
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    const/4 v0, 0x0

    .line 150
    invoke-direct {p1, v0, p0}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 151
    .line 152
    .line 153
    return-object p1

    .line 154
    :cond_0
    new-instance p0, Landroidx/room/x$a;

    .line 155
    .line 156
    const/4 p1, 0x1

    .line 157
    const/4 v0, 0x0

    .line 158
    invoke-direct {p0, p1, v0}, Landroidx/room/x$a;-><init>(ZLjava/lang/String;)V

    .line 159
    .line 160
    .line 161
    return-object p0
.end method
