.class public final LRc/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LIc/k;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LRc/D$c;,
        LRc/D$e;,
        LRc/D$g;,
        LRc/D$d;,
        LRc/D$f;,
        LRc/D$h;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LIc/k<",
        "TT;",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# static fields
.field public static final d:LIc/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LIc/h<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public static final e:LIc/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LIc/h<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final f:LRc/D$f;

.field public static final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:LRc/D$e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LRc/D$e<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:LLc/b;

.field public final c:LRc/D$f;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LRc/D$a;

    .line 8
    .line 9
    invoke-direct {v1}, LRc/D$a;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v2, LIc/h;

    .line 13
    .line 14
    const-string v3, "com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame"

    .line 15
    .line 16
    invoke-direct {v2, v3, v0, v1}, LIc/h;-><init>(Ljava/lang/String;Ljava/lang/Object;LIc/h$b;)V

    .line 17
    .line 18
    .line 19
    sput-object v2, LRc/D;->d:LIc/h;

    .line 20
    .line 21
    const/4 v0, 0x2

    .line 22
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, LRc/D$b;

    .line 27
    .line 28
    invoke-direct {v1}, LRc/D$b;-><init>()V

    .line 29
    .line 30
    .line 31
    new-instance v2, LIc/h;

    .line 32
    .line 33
    const-string v3, "com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption"

    .line 34
    .line 35
    invoke-direct {v2, v3, v0, v1}, LIc/h;-><init>(Ljava/lang/String;Ljava/lang/Object;LIc/h$b;)V

    .line 36
    .line 37
    .line 38
    sput-object v2, LRc/D;->e:LIc/h;

    .line 39
    .line 40
    new-instance v0, LRc/D$f;

    .line 41
    .line 42
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 43
    .line 44
    .line 45
    sput-object v0, LRc/D;->f:LRc/D$f;

    .line 46
    .line 47
    const-string v0, "TP1A"

    .line 48
    .line 49
    const-string v1, "TD1A.220804.031"

    .line 50
    .line 51
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    sput-object v0, LRc/D;->g:Ljava/util/List;

    .line 64
    .line 65
    return-void
.end method

.method public constructor <init>(LLc/b;LRc/D$e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LLc/b;",
            "LRc/D$e<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRc/D;->b:LLc/b;

    .line 5
    .line 6
    iput-object p2, p0, LRc/D;->a:LRc/D$e;

    .line 7
    .line 8
    sget-object p1, LRc/D;->f:LRc/D$f;

    .line 9
    .line 10
    iput-object p1, p0, LRc/D;->c:LRc/D$f;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;LIc/i;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "LIc/i;",
            ")Z"
        }
    .end annotation

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final b(Ljava/lang/Object;IILIc/i;)LKc/v;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;II",
            "LIc/i;",
            ")",
            "LKc/v<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, LRc/D;->d:LIc/h;

    .line 2
    .line 3
    invoke-virtual {p4, v0}, LIc/i;->c(LIc/h;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Long;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 10
    .line 11
    .line 12
    move-result-wide v4

    .line 13
    const-wide/16 v0, 0x0

    .line 14
    .line 15
    cmp-long v0, v4, v0

    .line 16
    .line 17
    if-gez v0, :cond_1

    .line 18
    .line 19
    const-wide/16 v0, -0x1

    .line 20
    .line 21
    cmp-long v0, v4, v0

    .line 22
    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 27
    .line 28
    const-string p1, "Requested frame must be non-negative, or DEFAULT_FRAME, given: "

    .line 29
    .line 30
    invoke-static {v4, v5, p1}, LC3/J;->b(JLjava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p0

    .line 38
    :cond_1
    :goto_0
    sget-object v0, LRc/D;->e:LIc/h;

    .line 39
    .line 40
    invoke-virtual {p4, v0}, LIc/i;->c(LIc/h;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Ljava/lang/Integer;

    .line 45
    .line 46
    if-nez v0, :cond_2

    .line 47
    .line 48
    const/4 v0, 0x2

    .line 49
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    :cond_2
    sget-object v1, LRc/m;->f:LIc/h;

    .line 54
    .line 55
    invoke-virtual {p4, v1}, LIc/i;->c(LIc/h;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p4

    .line 59
    check-cast p4, LRc/m;

    .line 60
    .line 61
    if-nez p4, :cond_3

    .line 62
    .line 63
    sget-object p4, LRc/m;->e:LRc/m$d;

    .line 64
    .line 65
    :cond_3
    move-object v9, p4

    .line 66
    iget-object p4, p0, LRc/D;->c:LRc/D$f;

    .line 67
    .line 68
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    new-instance v3, Landroid/media/MediaMetadataRetriever;

    .line 72
    .line 73
    invoke-direct {v3}, Landroid/media/MediaMetadataRetriever;-><init>()V

    .line 74
    .line 75
    .line 76
    :try_start_0
    iget-object p4, p0, LRc/D;->a:LRc/D$e;

    .line 77
    .line 78
    invoke-interface {p4, v3, p1}, LRc/D$e;->b(Landroid/media/MediaMetadataRetriever;Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    move-object v1, p0

    .line 86
    move-object v2, p1

    .line 87
    move v7, p2

    .line 88
    move v8, p3

    .line 89
    invoke-virtual/range {v1 .. v9}, LRc/D;->c(Ljava/lang/Object;Landroid/media/MediaMetadataRetriever;JIIILRc/m;)Landroid/graphics/Bitmap;

    .line 90
    .line 91
    .line 92
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    invoke-virtual {v3}, Landroid/media/MediaMetadataRetriever;->close()V

    .line 94
    .line 95
    .line 96
    iget-object p1, v1, LRc/D;->b:LLc/b;

    .line 97
    .line 98
    invoke-static {p1, p0}, LRc/e;->d(LLc/b;Landroid/graphics/Bitmap;)LRc/e;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    return-object p0

    .line 103
    :catchall_0
    move-exception v0

    .line 104
    move-object p0, v0

    .line 105
    invoke-virtual {v3}, Landroid/media/MediaMetadataRetriever;->close()V

    .line 106
    .line 107
    .line 108
    throw p0
.end method

.method public final c(Ljava/lang/Object;Landroid/media/MediaMetadataRetriever;JIIILRc/m;)Landroid/graphics/Bitmap;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Landroid/media/MediaMetadataRetriever;",
            "JIII",
            "LRc/m;",
            ")",
            "Landroid/graphics/Bitmap;"
        }
    .end annotation

    .line 1
    move/from16 v1, p6

    .line 2
    .line 3
    move/from16 v2, p7

    .line 4
    .line 5
    move-object/from16 v3, p8

    .line 6
    .line 7
    sget-object v4, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 8
    .line 9
    const/4 v6, 0x3

    .line 10
    const-string v7, "VideoDecoder"

    .line 11
    .line 12
    const/4 v8, 0x0

    .line 13
    if-eqz v4, :cond_4

    .line 14
    .line 15
    const-string v5, ".+_cheets|cheets_.+"

    .line 16
    .line 17
    invoke-virtual {v4, v5}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-eqz v4, :cond_4

    .line 22
    .line 23
    const/16 v4, 0xc

    .line 24
    .line 25
    :try_start_0
    invoke-virtual {p2, v4}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    const-string v5, "video/webm"

    .line 30
    .line 31
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-nez v4, :cond_0

    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_0
    new-instance v4, Landroid/media/MediaExtractor;

    .line 39
    .line 40
    invoke-direct {v4}, Landroid/media/MediaExtractor;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    :try_start_1
    iget-object v5, p0, LRc/D;->a:LRc/D$e;

    .line 44
    .line 45
    invoke-interface {v5, v4, p1}, LRc/D$e;->a(Landroid/media/MediaExtractor;Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4}, Landroid/media/MediaExtractor;->getTrackCount()I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    const/4 v9, 0x0

    .line 53
    :goto_0
    if-ge v9, v5, :cond_2

    .line 54
    .line 55
    invoke-virtual {v4, v9}, Landroid/media/MediaExtractor;->getTrackFormat(I)Landroid/media/MediaFormat;

    .line 56
    .line 57
    .line 58
    move-result-object v10

    .line 59
    const-string v11, "mime"

    .line 60
    .line 61
    invoke-virtual {v10, v11}, Landroid/media/MediaFormat;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v10

    .line 65
    const-string v11, "video/x-vnd.on2.vp8"

    .line 66
    .line 67
    invoke-virtual {v11, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v10
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 71
    if-nez v10, :cond_1

    .line 72
    .line 73
    add-int/lit8 v9, v9, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    invoke-virtual {v4}, Landroid/media/MediaExtractor;->release()V

    .line 77
    .line 78
    .line 79
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 80
    .line 81
    const-string v1, "Cannot decode VP8 video on CrOS."

    .line 82
    .line 83
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw v0

    .line 87
    :cond_2
    :goto_1
    invoke-virtual {v4}, Landroid/media/MediaExtractor;->release()V

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :catchall_0
    move-object v4, v8

    .line 92
    :catchall_1
    :try_start_2
    invoke-static {v7, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 93
    .line 94
    .line 95
    if-eqz v4, :cond_4

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :catchall_2
    move-exception v0

    .line 99
    if-eqz v4, :cond_3

    .line 100
    .line 101
    invoke-virtual {v4}, Landroid/media/MediaExtractor;->release()V

    .line 102
    .line 103
    .line 104
    :cond_3
    throw v0

    .line 105
    :cond_4
    :goto_2
    const/16 v9, 0x18

    .line 106
    .line 107
    const/high16 v4, -0x80000000

    .line 108
    .line 109
    if-eq v1, v4, :cond_7

    .line 110
    .line 111
    if-eq v2, v4, :cond_7

    .line 112
    .line 113
    sget-object v4, LRc/m;->d:LRc/m$f;

    .line 114
    .line 115
    if-eq v3, v4, :cond_7

    .line 116
    .line 117
    const/16 v4, 0x12

    .line 118
    .line 119
    :try_start_3
    invoke-virtual {p2, v4}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 124
    .line 125
    .line 126
    move-result v4

    .line 127
    const/16 v5, 0x13

    .line 128
    .line 129
    invoke-virtual {p2, v5}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    invoke-virtual {p2, v9}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v10

    .line 141
    invoke-static {v10}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 142
    .line 143
    .line 144
    move-result v10

    .line 145
    const/16 v11, 0x5a

    .line 146
    .line 147
    if-eq v10, v11, :cond_5

    .line 148
    .line 149
    const/16 v11, 0x10e

    .line 150
    .line 151
    if-ne v10, v11, :cond_6

    .line 152
    .line 153
    :cond_5
    move v12, v5

    .line 154
    move v5, v4

    .line 155
    move v4, v12

    .line 156
    :cond_6
    invoke-virtual {v3, v4, v5, v1, v2}, LRc/m;->b(IIII)F

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    int-to-float v2, v4

    .line 161
    mul-float/2addr v2, v1

    .line 162
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 163
    .line 164
    .line 165
    move-result v4

    .line 166
    int-to-float v2, v5

    .line 167
    mul-float/2addr v1, v2

    .line 168
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 169
    .line 170
    .line 171
    move-result v5

    .line 172
    move-object v0, p2

    .line 173
    move-wide/from16 v1, p3

    .line 174
    .line 175
    move/from16 v3, p5

    .line 176
    .line 177
    invoke-virtual/range {v0 .. v5}, Landroid/media/MediaMetadataRetriever;->getScaledFrameAtTime(JIII)Landroid/graphics/Bitmap;

    .line 178
    .line 179
    .line 180
    move-result-object v8
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 181
    goto :goto_3

    .line 182
    :catchall_3
    invoke-static {v7, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 183
    .line 184
    .line 185
    :cond_7
    :goto_3
    if-nez v8, :cond_8

    .line 186
    .line 187
    invoke-virtual/range {p2 .. p5}, Landroid/media/MediaMetadataRetriever;->getFrameAtTime(JI)Landroid/graphics/Bitmap;

    .line 188
    .line 189
    .line 190
    move-result-object v8

    .line 191
    :cond_8
    sget-object v1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 192
    .line 193
    const-string v2, "Pixel"

    .line 194
    .line 195
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    const/16 v2, 0x21

    .line 200
    .line 201
    if-eqz v1, :cond_a

    .line 202
    .line 203
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 204
    .line 205
    if-ne v1, v2, :cond_a

    .line 206
    .line 207
    sget-object v1, LRc/D;->g:Ljava/util/List;

    .line 208
    .line 209
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    :cond_9
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 214
    .line 215
    .line 216
    move-result v2

    .line 217
    if-eqz v2, :cond_c

    .line 218
    .line 219
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    check-cast v2, Ljava/lang/String;

    .line 224
    .line 225
    sget-object v3, Landroid/os/Build;->ID:Ljava/lang/String;

    .line 226
    .line 227
    invoke-virtual {v3, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 228
    .line 229
    .line 230
    move-result v2

    .line 231
    if-eqz v2, :cond_9

    .line 232
    .line 233
    goto :goto_4

    .line 234
    :cond_a
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 235
    .line 236
    if-ge v1, v2, :cond_c

    .line 237
    .line 238
    :goto_4
    const/16 v1, 0x24

    .line 239
    .line 240
    :try_start_4
    invoke-virtual {p2, v1}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    const/16 v2, 0x23

    .line 245
    .line 246
    invoke-virtual {p2, v2}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 251
    .line 252
    .line 253
    move-result v1

    .line 254
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 255
    .line 256
    .line 257
    move-result v2

    .line 258
    const/4 v3, 0x7

    .line 259
    const/4 v4, 0x6

    .line 260
    if-eq v1, v3, :cond_b

    .line 261
    .line 262
    if-ne v1, v4, :cond_c

    .line 263
    .line 264
    :cond_b
    if-ne v2, v4, :cond_c

    .line 265
    .line 266
    invoke-virtual {p2, v9}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 271
    .line 272
    .line 273
    move-result v0

    .line 274
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 275
    .line 276
    .line 277
    move-result v0
    :try_end_4
    .catch Ljava/lang/NumberFormatException; {:try_start_4 .. :try_end_4} :catch_0

    .line 278
    const/16 v1, 0xb4

    .line 279
    .line 280
    if-ne v0, v1, :cond_c

    .line 281
    .line 282
    invoke-static {v7, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 283
    .line 284
    .line 285
    new-instance v0, Landroid/graphics/Matrix;

    .line 286
    .line 287
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->getWidth()I

    .line 291
    .line 292
    .line 293
    move-result v1

    .line 294
    int-to-float v1, v1

    .line 295
    const/high16 v2, 0x40000000    # 2.0f

    .line 296
    .line 297
    div-float/2addr v1, v2

    .line 298
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->getHeight()I

    .line 299
    .line 300
    .line 301
    move-result v3

    .line 302
    int-to-float v3, v3

    .line 303
    div-float/2addr v3, v2

    .line 304
    const/high16 v2, 0x43340000    # 180.0f

    .line 305
    .line 306
    invoke-virtual {v0, v2, v1, v3}, Landroid/graphics/Matrix;->postRotate(FFF)Z

    .line 307
    .line 308
    .line 309
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->getWidth()I

    .line 310
    .line 311
    .line 312
    move-result v1

    .line 313
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->getHeight()I

    .line 314
    .line 315
    .line 316
    move-result v2

    .line 317
    const/4 v3, 0x0

    .line 318
    const/4 v4, 0x1

    .line 319
    const/4 v5, 0x0

    .line 320
    move-object/from16 p5, v0

    .line 321
    .line 322
    move/from16 p3, v1

    .line 323
    .line 324
    move/from16 p4, v2

    .line 325
    .line 326
    move p2, v3

    .line 327
    move/from16 p6, v4

    .line 328
    .line 329
    move p1, v5

    .line 330
    move-object p0, v8

    .line 331
    invoke-static/range {p0 .. p6}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    .line 332
    .line 333
    .line 334
    move-result-object v8

    .line 335
    goto :goto_5

    .line 336
    :catch_0
    invoke-static {v7, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 337
    .line 338
    .line 339
    :cond_c
    :goto_5
    if-eqz v8, :cond_d

    .line 340
    .line 341
    return-object v8

    .line 342
    :cond_d
    new-instance v0, LRc/D$h;

    .line 343
    .line 344
    const-string v1, "MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details"

    .line 345
    .line 346
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    throw v0
.end method
