.class public final LVc/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LIc/k;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LVc/a$b;,
        LVc/a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LIc/k<",
        "Ljava/nio/ByteBuffer;",
        "LVc/c;",
        ">;"
    }
.end annotation


# static fields
.field public static final f:LVc/a$a;

.field public static final g:LVc/a$b;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/util/ArrayList;

.field public final c:LVc/a$b;

.field public final d:LVc/a$a;

.field public final e:LVc/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LVc/a$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LVc/a;->f:LVc/a$a;

    .line 7
    .line 8
    new-instance v0, LVc/a$b;

    .line 9
    .line 10
    invoke-direct {v0}, LVc/a$b;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LVc/a;->g:LVc/a$b;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/util/ArrayList;LLc/b;LLc/g;)V
    .locals 1

    .line 1
    sget-object v0, LVc/a;->f:LVc/a$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, LVc/a;->a:Landroid/content/Context;

    .line 11
    .line 12
    iput-object p2, p0, LVc/a;->b:Ljava/util/ArrayList;

    .line 13
    .line 14
    iput-object v0, p0, LVc/a;->d:LVc/a$a;

    .line 15
    .line 16
    new-instance p1, LVc/b;

    .line 17
    .line 18
    invoke-direct {p1, p3, p4}, LVc/b;-><init>(LLc/b;LLc/g;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, LVc/a;->e:LVc/b;

    .line 22
    .line 23
    sget-object p1, LVc/a;->g:LVc/a$b;

    .line 24
    .line 25
    iput-object p1, p0, LVc/a;->c:LVc/a$b;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;LIc/i;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    sget-object v0, LVc/h;->b:LIc/h;

    .line 4
    .line 5
    invoke-virtual {p2, v0}, LIc/i;->c(LIc/h;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    check-cast p2, Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-nez p2, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, LVc/a;->b:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-static {p0, p1}, Lcom/bumptech/glide/load/a;->c(Ljava/util/ArrayList;Ljava/nio/ByteBuffer;)Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    sget-object p1, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->GIF:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 24
    .line 25
    if-ne p0, p1, :cond_0

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    return p0

    .line 29
    :cond_0
    const/4 p0, 0x0

    .line 30
    return p0
.end method

.method public final b(Ljava/lang/Object;IILIc/i;)LKc/v;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object v2, p1

    .line 2
    check-cast v2, Ljava/nio/ByteBuffer;

    .line 3
    .line 4
    iget-object p1, p0, LVc/a;->c:LVc/a$b;

    .line 5
    .line 6
    monitor-enter p1

    .line 7
    :try_start_0
    iget-object v0, p1, LVc/a$b;->a:Ljava/util/ArrayDeque;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, LGc/d;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    new-instance v0, LGc/d;

    .line 18
    .line 19
    invoke-direct {v0}, LGc/d;-><init>()V

    .line 20
    .line 21
    .line 22
    :cond_0
    move-object v5, v0

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    move-object p0, v0

    .line 26
    goto :goto_1

    .line 27
    :goto_0
    const/4 v0, 0x0

    .line 28
    iput-object v0, v5, LGc/d;->b:Ljava/nio/ByteBuffer;

    .line 29
    .line 30
    iget-object v0, v5, LGc/d;->a:[B

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([BB)V

    .line 34
    .line 35
    .line 36
    new-instance v0, LGc/c;

    .line 37
    .line 38
    invoke-direct {v0}, LGc/c;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object v0, v5, LGc/d;->c:LGc/c;

    .line 42
    .line 43
    iput v1, v5, LGc/d;->d:I

    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iput-object v0, v5, LGc/d;->b:Ljava/nio/ByteBuffer;

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 52
    .line 53
    .line 54
    iget-object v0, v5, LGc/d;->b:Ljava/nio/ByteBuffer;

    .line 55
    .line 56
    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    .line 61
    monitor-exit p1

    .line 62
    move-object v1, p0

    .line 63
    move v3, p2

    .line 64
    move v4, p3

    .line 65
    move-object v6, p4

    .line 66
    :try_start_1
    invoke-virtual/range {v1 .. v6}, LVc/a;->c(Ljava/nio/ByteBuffer;IILGc/d;LIc/i;)LVc/d;

    .line 67
    .line 68
    .line 69
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 70
    iget-object p1, v1, LVc/a;->c:LVc/a$b;

    .line 71
    .line 72
    invoke-virtual {p1, v5}, LVc/a$b;->a(LGc/d;)V

    .line 73
    .line 74
    .line 75
    return-object p0

    .line 76
    :catchall_1
    move-exception v0

    .line 77
    move-object p0, v0

    .line 78
    iget-object p1, v1, LVc/a;->c:LVc/a$b;

    .line 79
    .line 80
    invoke-virtual {p1, v5}, LVc/a$b;->a(LGc/d;)V

    .line 81
    .line 82
    .line 83
    throw p0

    .line 84
    :goto_1
    :try_start_2
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 85
    throw p0
.end method

.method public final c(Ljava/nio/ByteBuffer;IILGc/d;LIc/i;)LVc/d;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "BufferGifDecoder"

    .line 4
    .line 5
    sget v2, Led/h;->a:I

    .line 6
    .line 7
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    :try_start_0
    invoke-virtual/range {p4 .. p4}, LGc/d;->b()LGc/c;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    iget v4, v3, LGc/c;->c:I

    .line 16
    .line 17
    const/4 v5, 0x0

    .line 18
    if-lez v4, :cond_5

    .line 19
    .line 20
    iget v4, v3, LGc/c;->b:I

    .line 21
    .line 22
    if-eqz v4, :cond_0

    .line 23
    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_0
    sget-object v4, LVc/h;->a:LIc/h;

    .line 27
    .line 28
    move-object/from16 v6, p5

    .line 29
    .line 30
    invoke-virtual {v6, v4}, LIc/i;->c(LIc/h;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    sget-object v6, LIc/b;->PREFER_RGB_565:LIc/b;

    .line 35
    .line 36
    if-ne v4, v6, :cond_1

    .line 37
    .line 38
    sget-object v4, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    goto/16 :goto_3

    .line 43
    .line 44
    :cond_1
    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 45
    .line 46
    :goto_0
    iget v6, v3, LGc/c;->g:I

    .line 47
    .line 48
    div-int v6, v6, p3

    .line 49
    .line 50
    iget v7, v3, LGc/c;->f:I

    .line 51
    .line 52
    div-int v7, v7, p2

    .line 53
    .line 54
    invoke-static {v6, v7}, Ljava/lang/Math;->min(II)I

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    if-nez v6, :cond_2

    .line 59
    .line 60
    const/4 v6, 0x0

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    invoke-static {v6}, Ljava/lang/Integer;->highestOneBit(I)I

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    :goto_1
    const/4 v7, 0x1

    .line 67
    invoke-static {v7, v6}, Ljava/lang/Math;->max(II)I

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    invoke-static {v1, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 72
    .line 73
    .line 74
    iget-object v7, v0, LVc/a;->d:LVc/a$a;

    .line 75
    .line 76
    iget-object v8, v0, LVc/a;->e:LVc/b;

    .line 77
    .line 78
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    new-instance v11, LGc/e;

    .line 82
    .line 83
    move-object/from16 v7, p1

    .line 84
    .line 85
    invoke-direct {v11, v8, v3, v7, v6}, LGc/e;-><init>(LGc/a$a;LGc/c;Ljava/nio/ByteBuffer;I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v11, v4}, LGc/e;->d(Landroid/graphics/Bitmap$Config;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v11}, LGc/e;->b()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v11}, LGc/e;->a()Landroid/graphics/Bitmap;

    .line 95
    .line 96
    .line 97
    move-result-object v15
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 98
    if-nez v15, :cond_3

    .line 99
    .line 100
    invoke-static {v1, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-eqz v0, :cond_6

    .line 105
    .line 106
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 107
    .line 108
    .line 109
    return-object v5

    .line 110
    :cond_3
    :try_start_1
    sget-object v14, LQc/b;->b:LQc/b;

    .line 111
    .line 112
    new-instance v3, LVc/c;

    .line 113
    .line 114
    iget-object v0, v0, LVc/a;->a:Landroid/content/Context;

    .line 115
    .line 116
    new-instance v4, LVc/c$a;

    .line 117
    .line 118
    new-instance v9, LVc/f;

    .line 119
    .line 120
    invoke-static {v0}, Lcom/bumptech/glide/c;->a(Landroid/content/Context;)Lcom/bumptech/glide/c;

    .line 121
    .line 122
    .line 123
    move-result-object v10

    .line 124
    move/from16 v12, p2

    .line 125
    .line 126
    move/from16 v13, p3

    .line 127
    .line 128
    invoke-direct/range {v9 .. v15}, LVc/f;-><init>(Lcom/bumptech/glide/c;LGc/e;IILQc/b;Landroid/graphics/Bitmap;)V

    .line 129
    .line 130
    .line 131
    invoke-direct {v4, v9}, LVc/c$a;-><init>(LVc/f;)V

    .line 132
    .line 133
    .line 134
    invoke-direct {v3, v4}, LVc/c;-><init>(LVc/c$a;)V

    .line 135
    .line 136
    .line 137
    new-instance v0, LVc/d;

    .line 138
    .line 139
    invoke-direct {v0, v3}, LTc/c;-><init>(Landroid/graphics/drawable/Drawable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 140
    .line 141
    .line 142
    invoke-static {v1, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    if-eqz v1, :cond_4

    .line 147
    .line 148
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 149
    .line 150
    .line 151
    :cond_4
    return-object v0

    .line 152
    :cond_5
    :goto_2
    invoke-static {v1, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-eqz v0, :cond_6

    .line 157
    .line 158
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 159
    .line 160
    .line 161
    :cond_6
    return-object v5

    .line 162
    :goto_3
    invoke-static {v1, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    if-eqz v1, :cond_7

    .line 167
    .line 168
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 169
    .line 170
    .line 171
    :cond_7
    throw v0
.end method
