.class public final synthetic Ls8/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Ls8/j$b;

.field public final synthetic c:I

.field public final synthetic d:J


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Ls8/j$b;IJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/i;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/i;->b:Ls8/j$b;

    .line 7
    .line 8
    iput p3, p0, Ls8/i;->c:I

    .line 9
    .line 10
    iput-wide p4, p0, Ls8/i;->d:J

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 10

    .line 1
    check-cast p1, Lcom/apple/android/mediaservices/utils/b;

    .line 2
    .line 3
    if-eqz p1, :cond_7

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/utils/b;->b()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_7

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/utils/b;->a()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string v0, "null cannot be cast to non-null type com.apple.android.medialibrary.results.SVQueryResults"

    .line 16
    .line 17
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 21
    .line 22
    sget-object v0, Ls8/j;->a:Ls8/j;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/4 v1, 0x1

    .line 35
    const/4 v2, 0x0

    .line 36
    move v4, v1

    .line 37
    move v3, v2

    .line 38
    :goto_0
    if-ge v3, v0, :cond_3

    .line 39
    .line 40
    invoke-virtual {p1, v3}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    instance-of v6, v5, Lcom/apple/android/music/model/PlaybackItem;

    .line 45
    .line 46
    if-eqz v6, :cond_2

    .line 47
    .line 48
    move-object v6, v5

    .line 49
    check-cast v6, Lcom/apple/android/music/model/PlaybackItem;

    .line 50
    .line 51
    const-string v7, "deleteTrackAssetsFromDevice"

    .line 52
    .line 53
    iget-object v8, p0, Ls8/i;->a:Landroid/content/Context;

    .line 54
    .line 55
    invoke-static {v8, v6, v2, v7}, Lcom/apple/android/music/download/a;->c(Landroid/content/Context;Lcom/apple/android/music/model/PlaybackItem;ZLjava/lang/String;)Z

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    if-eqz v7, :cond_0

    .line 60
    .line 61
    if-eqz v4, :cond_0

    .line 62
    .line 63
    move v4, v1

    .line 64
    goto :goto_1

    .line 65
    :cond_0
    move v4, v2

    .line 66
    :goto_1
    sget-object v7, Lt8/e;->b:Lt8/e$a;

    .line 67
    .line 68
    invoke-virtual {v7}, Lt8/e$a;->a()Lt8/e;

    .line 69
    .line 70
    .line 71
    move-result-object v7

    .line 72
    invoke-interface {v6}, Lcom/apple/android/music/model/PlaybackItem;->getPersistentId()J

    .line 73
    .line 74
    .line 75
    move-result-wide v8

    .line 76
    invoke-static {v8, v9}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v6

    .line 80
    const-string v8, "toString(...)"

    .line 81
    .line 82
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v7, v6}, Lt8/e;->d(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    sget-object v6, Ln9/d;->d:Ln9/d;

    .line 89
    .line 90
    if-nez v6, :cond_1

    .line 91
    .line 92
    new-instance v6, Ln9/d;

    .line 93
    .line 94
    invoke-direct {v6}, Ln9/d;-><init>()V

    .line 95
    .line 96
    .line 97
    sput-object v6, Ln9/d;->d:Ln9/d;

    .line 98
    .line 99
    :cond_1
    sget-object v6, Ln9/d;->d:Ln9/d;

    .line 100
    .line 101
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    invoke-static {v5}, Ln9/d;->a(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 105
    .line 106
    .line 107
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 111
    .line 112
    .line 113
    iget-object p1, p0, Ls8/i;->b:Ls8/j$b;

    .line 114
    .line 115
    if-eqz v4, :cond_4

    .line 116
    .line 117
    invoke-interface {p1}, Ls8/j$b;->a()V

    .line 118
    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_4
    invoke-interface {p1}, Ls8/j$b;->b()V

    .line 122
    .line 123
    .line 124
    :goto_2
    const/4 p1, 0x3

    .line 125
    iget v0, p0, Ls8/i;->c:I

    .line 126
    .line 127
    iget-wide v1, p0, Ls8/i;->d:J

    .line 128
    .line 129
    if-eq v0, p1, :cond_6

    .line 130
    .line 131
    const/4 p0, 0x4

    .line 132
    if-eq v0, p0, :cond_5

    .line 133
    .line 134
    const/4 p0, 0x5

    .line 135
    if-eq v0, p0, :cond_6

    .line 136
    .line 137
    goto :goto_3

    .line 138
    :cond_5
    sget-object p0, Lt8/e;->b:Lt8/e$a;

    .line 139
    .line 140
    invoke-virtual {p0}, Lt8/e$a;->a()Lt8/e;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-virtual {p0, p1}, Lt8/e;->d(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    :cond_6
    invoke-static {}, Li7/h;->b()Li7/h;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 157
    .line 158
    .line 159
    new-instance p1, Li7/g;

    .line 160
    .line 161
    invoke-direct {p1, v1, v2}, Li7/g;-><init>(J)V

    .line 162
    .line 163
    .line 164
    iget-object p0, p0, Li7/h;->a:Ljava/util/concurrent/ExecutorService;

    .line 165
    .line 166
    invoke-interface {p0, p1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 167
    .line 168
    .line 169
    sget-object p0, Lt8/e;->b:Lt8/e$a;

    .line 170
    .line 171
    invoke-virtual {p0}, Lt8/e$a;->a()Lt8/e;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-virtual {p0, p1}, Lt8/e;->d(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    :cond_7
    :goto_3
    return-void
.end method
