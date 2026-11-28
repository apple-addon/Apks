.class public final Lnk/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljk/v;


# static fields
.field public static final a:Lnk/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lnk/a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lnk/a;->a:Lnk/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lok/f;)Ljk/D;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v1, p1, Lok/f;->a:Lnk/e;

    .line 2
    .line 3
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    monitor-enter v1

    .line 7
    :try_start_0
    iget-boolean v2, v1, Lnk/e;->y:Z

    .line 8
    .line 9
    if-eqz v2, :cond_3

    .line 10
    .line 11
    iget-boolean v2, v1, Lnk/e;->x:Z

    .line 12
    .line 13
    if-nez v2, :cond_2

    .line 14
    .line 15
    iget-boolean v2, v1, Lnk/e;->l:Z

    .line 16
    .line 17
    if-nez v2, :cond_1

    .line 18
    .line 19
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 20
    .line 21
    monitor-exit v1

    .line 22
    iget-object v3, v1, Lnk/e;->h:Lnk/d;

    .line 23
    .line 24
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object v2, v1, Lnk/e;->a:Ljk/y;

    .line 28
    .line 29
    const-string v4, "client"

    .line 30
    .line 31
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :try_start_1
    iget v4, p1, Lok/f;->f:I

    .line 35
    .line 36
    iget v5, p1, Lok/f;->g:I

    .line 37
    .line 38
    iget v6, p1, Lok/f;->h:I

    .line 39
    .line 40
    iget-boolean v7, v2, Ljk/y;->f:Z

    .line 41
    .line 42
    iget-object v8, p1, Lok/f;->e:Ljk/A;

    .line 43
    .line 44
    iget-object v8, v8, Ljk/A;->b:Ljava/lang/String;

    .line 45
    .line 46
    const-string v9, "GET"

    .line 47
    .line 48
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v8

    .line 52
    const/4 v9, 0x1

    .line 53
    xor-int/2addr v8, v9

    .line 54
    invoke-virtual/range {v3 .. v8}, Lnk/d;->a(IIIZZ)Lnk/g;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {v4, v2, p1}, Lnk/g;->j(Ljk/y;Lok/f;)Lok/d;

    .line 59
    .line 60
    .line 61
    move-result-object v2
    :try_end_1
    .catch Lnk/l; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 62
    new-instance v4, Lnk/c;

    .line 63
    .line 64
    iget-object v5, v1, Lnk/e;->d:Ljk/p;

    .line 65
    .line 66
    invoke-direct {v4, v1, v5, v3, v2}, Lnk/c;-><init>(Lnk/e;Ljk/p;Lnk/d;Lok/d;)V

    .line 67
    .line 68
    .line 69
    iput-object v4, v1, Lnk/e;->k:Lnk/c;

    .line 70
    .line 71
    iput-object v4, v1, Lnk/e;->L:Lnk/c;

    .line 72
    .line 73
    monitor-enter v1

    .line 74
    :try_start_2
    iput-boolean v9, v1, Lnk/e;->l:Z

    .line 75
    .line 76
    iput-boolean v9, v1, Lnk/e;->x:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 77
    .line 78
    monitor-exit v1

    .line 79
    iget-boolean v1, v1, Lnk/e;->H:Z

    .line 80
    .line 81
    if-nez v1, :cond_0

    .line 82
    .line 83
    const/4 v5, 0x0

    .line 84
    const/4 v6, 0x0

    .line 85
    const/4 v1, 0x0

    .line 86
    const/4 v3, 0x0

    .line 87
    move-object v2, v4

    .line 88
    const/4 v4, 0x0

    .line 89
    const/16 v7, 0x3d

    .line 90
    .line 91
    move-object v0, p1

    .line 92
    invoke-static/range {v0 .. v7}, Lok/f;->e(Lok/f;ILnk/c;Ljk/A;IIII)Lok/f;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    iget-object v0, p1, Lok/f;->e:Ljk/A;

    .line 97
    .line 98
    invoke-virtual {v1, v0}, Lok/f;->b(Ljk/A;)Ljk/D;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    return-object v0

    .line 103
    :cond_0
    new-instance v0, Ljava/io/IOException;

    .line 104
    .line 105
    const-string v1, "Canceled"

    .line 106
    .line 107
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw v0

    .line 111
    :catchall_0
    move-exception v0

    .line 112
    monitor-exit v1

    .line 113
    throw v0

    .line 114
    :catch_0
    move-exception v0

    .line 115
    goto :goto_0

    .line 116
    :catch_1
    move-exception v0

    .line 117
    goto :goto_1

    .line 118
    :goto_0
    invoke-virtual {v3, v0}, Lnk/d;->c(Ljava/io/IOException;)V

    .line 119
    .line 120
    .line 121
    new-instance v1, Lnk/l;

    .line 122
    .line 123
    invoke-direct {v1, v0}, Lnk/l;-><init>(Ljava/io/IOException;)V

    .line 124
    .line 125
    .line 126
    throw v1

    .line 127
    :goto_1
    iget-object v1, v0, Lnk/l;->b:Ljava/io/IOException;

    .line 128
    .line 129
    invoke-virtual {v3, v1}, Lnk/d;->c(Ljava/io/IOException;)V

    .line 130
    .line 131
    .line 132
    throw v0

    .line 133
    :catchall_1
    move-exception v0

    .line 134
    goto :goto_2

    .line 135
    :cond_1
    :try_start_3
    const-string v0, "Check failed."

    .line 136
    .line 137
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 138
    .line 139
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw v2

    .line 143
    :cond_2
    const-string v0, "Check failed."

    .line 144
    .line 145
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 146
    .line 147
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    throw v2

    .line 151
    :cond_3
    const-string v0, "released"

    .line 152
    .line 153
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 154
    .line 155
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 159
    :goto_2
    monitor-exit v1

    .line 160
    throw v0
.end method
