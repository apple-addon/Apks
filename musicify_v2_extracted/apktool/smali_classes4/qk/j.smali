.class public final Lqk/j;
.super Lmk/a;
.source "MusicApp"


# instance fields
.field public final synthetic e:Lqk/f$c;

.field public final synthetic f:Lqk/v;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lqk/f$c;Lqk/v;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lqk/j;->e:Lqk/f$c;

    .line 2
    .line 3
    iput-object p3, p0, Lqk/j;->f:Lqk/v;

    .line 4
    .line 5
    const/4 p2, 0x1

    .line 6
    invoke-direct {p0, p1, p2}, Lmk/a;-><init>(Ljava/lang/String;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 12

    .line 1
    iget-object v0, p0, Lqk/j;->e:Lqk/f$c;

    .line 2
    .line 3
    iget-object p0, p0, Lqk/j;->f:Lqk/v;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    new-instance v1, Lkotlin/jvm/internal/F;

    .line 9
    .line 10
    invoke-direct {v1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 11
    .line 12
    .line 13
    iget-object v0, v0, Lqk/f$c;->b:Lqk/f;

    .line 14
    .line 15
    iget-object v2, v0, Lqk/f;->Y:Lqk/s;

    .line 16
    .line 17
    monitor-enter v2

    .line 18
    :try_start_0
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 19
    :try_start_1
    iget-object v3, v0, Lqk/f;->Q:Lqk/v;

    .line 20
    .line 21
    new-instance v4, Lqk/v;

    .line 22
    .line 23
    invoke-direct {v4}, Lqk/v;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v4, v3}, Lqk/v;->b(Lqk/v;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v4, p0}, Lqk/v;->b(Lqk/v;)V

    .line 30
    .line 31
    .line 32
    iput-object v4, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 33
    .line 34
    invoke-virtual {v4}, Lqk/v;->a()I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    int-to-long v4, p0

    .line 39
    invoke-virtual {v3}, Lqk/v;->a()I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    int-to-long v6, p0

    .line 44
    sub-long/2addr v4, v6

    .line 45
    const-wide/16 v6, 0x0

    .line 46
    .line 47
    cmp-long p0, v4, v6

    .line 48
    .line 49
    const/4 v3, 0x0

    .line 50
    if-eqz p0, :cond_1

    .line 51
    .line 52
    iget-object v8, v0, Lqk/f;->b:Ljava/util/LinkedHashMap;

    .line 53
    .line 54
    invoke-interface {v8}, Ljava/util/Map;->isEmpty()Z

    .line 55
    .line 56
    .line 57
    move-result v8

    .line 58
    if-eqz v8, :cond_0

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    iget-object v8, v0, Lqk/f;->b:Ljava/util/LinkedHashMap;

    .line 62
    .line 63
    invoke-virtual {v8}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 64
    .line 65
    .line 66
    move-result-object v8

    .line 67
    new-array v9, v3, [Lqk/r;

    .line 68
    .line 69
    invoke-interface {v8, v9}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v8

    .line 73
    check-cast v8, [Lqk/r;

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :catchall_0
    move-exception p0

    .line 77
    goto :goto_4

    .line 78
    :cond_1
    :goto_0
    const/4 v8, 0x0

    .line 79
    :goto_1
    iget-object v9, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v9, Lqk/v;

    .line 82
    .line 83
    const-string v10, "<set-?>"

    .line 84
    .line 85
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    iput-object v9, v0, Lqk/f;->Q:Lqk/v;

    .line 89
    .line 90
    iget-object v9, v0, Lqk/f;->k:Lmk/c;

    .line 91
    .line 92
    new-instance v10, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 95
    .line 96
    .line 97
    iget-object v11, v0, Lqk/f;->c:Ljava/lang/String;

    .line 98
    .line 99
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    const-string v11, " onSettings"

    .line 103
    .line 104
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v10

    .line 111
    new-instance v11, Lqk/g;

    .line 112
    .line 113
    invoke-direct {v11, v10, v0, v1}, Lqk/g;-><init>(Ljava/lang/String;Lqk/f;Lkotlin/jvm/internal/F;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v9, v11, v6, v7}, Lmk/c;->c(Lmk/a;J)V

    .line 117
    .line 118
    .line 119
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 120
    .line 121
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 122
    :try_start_3
    iget-object v6, v0, Lqk/f;->Y:Lqk/s;

    .line 123
    .line 124
    iget-object v1, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast v1, Lqk/v;

    .line 127
    .line 128
    invoke-virtual {v6, v1}, Lqk/s;->a(Lqk/v;)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 129
    .line 130
    .line 131
    goto :goto_2

    .line 132
    :catchall_1
    move-exception p0

    .line 133
    goto :goto_5

    .line 134
    :catch_0
    move-exception v1

    .line 135
    :try_start_4
    invoke-virtual {v0, v1}, Lqk/f;->b(Ljava/io/IOException;)V

    .line 136
    .line 137
    .line 138
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 139
    .line 140
    monitor-exit v2

    .line 141
    if-eqz v8, :cond_3

    .line 142
    .line 143
    array-length v0, v8

    .line 144
    :goto_3
    if-ge v3, v0, :cond_3

    .line 145
    .line 146
    aget-object v1, v8, v3

    .line 147
    .line 148
    monitor-enter v1

    .line 149
    :try_start_5
    iget-wide v6, v1, Lqk/r;->f:J

    .line 150
    .line 151
    add-long/2addr v6, v4

    .line 152
    iput-wide v6, v1, Lqk/r;->f:J

    .line 153
    .line 154
    if-lez p0, :cond_2

    .line 155
    .line 156
    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 157
    .line 158
    .line 159
    :cond_2
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 160
    .line 161
    monitor-exit v1

    .line 162
    add-int/lit8 v3, v3, 0x1

    .line 163
    .line 164
    goto :goto_3

    .line 165
    :catchall_2
    move-exception p0

    .line 166
    monitor-exit v1

    .line 167
    throw p0

    .line 168
    :cond_3
    const-wide/16 v0, -0x1

    .line 169
    .line 170
    return-wide v0

    .line 171
    :goto_4
    :try_start_6
    monitor-exit v0

    .line 172
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 173
    :goto_5
    monitor-exit v2

    .line 174
    throw p0
.end method
