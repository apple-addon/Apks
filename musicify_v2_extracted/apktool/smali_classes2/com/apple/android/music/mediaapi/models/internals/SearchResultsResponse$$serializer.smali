.class public final synthetic Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$$serializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "$serializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c7\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00100\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "com/apple/android/music/mediaapi/models/internals/SearchResultsResponse.$serializer",
        "Lfk/C;",
        "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;",
        "",
        "Lbk/c;",
        "childSerializers",
        "()[Lbk/c;",
        "Ldk/e;",
        "descriptor",
        "Ldk/e;",
        "getDescriptor",
        "()Ldk/e;",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$$serializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$$serializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$$serializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$$serializer;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.mediaapi.models.internals.SearchResultsResponse"

    .line 11
    .line 12
    const/16 v3, 0x1a

    .line 13
    .line 14
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 15
    .line 16
    .line 17
    const-string v0, "queryContext"

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 21
    .line 22
    .line 23
    const-string v0, "top"

    .line 24
    .line 25
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    const-string v0, "artist"

    .line 29
    .line 30
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 31
    .line 32
    .line 33
    const-string v0, "album"

    .line 34
    .line 35
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    const-string v0, "song"

    .line 39
    .line 40
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 41
    .line 42
    .line 43
    const-string v0, "playlist"

    .line 44
    .line 45
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 46
    .line 47
    .line 48
    const-string v0, "radio_show"

    .line 49
    .line 50
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 51
    .line 52
    .line 53
    const-string v0, "radio_episode"

    .line 54
    .line 55
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 56
    .line 57
    .line 58
    const-string v0, "station"

    .line 59
    .line 60
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 61
    .line 62
    .line 63
    const-string v0, "music_video"

    .line 64
    .line 65
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 66
    .line 67
    .line 68
    const-string v0, "category"

    .line 69
    .line 70
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 71
    .line 72
    .line 73
    const-string v0, "curator"

    .line 74
    .line 75
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 76
    .line 77
    .line 78
    const-string v0, "video_extra"

    .line 79
    .line 80
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 81
    .line 82
    .line 83
    const-string v0, "record_label"

    .line 84
    .line 85
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 86
    .line 87
    .line 88
    const-string v0, "profile"

    .line 89
    .line 90
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 91
    .line 92
    .line 93
    const-string v0, "shared_playlist"

    .line 94
    .line 95
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 96
    .line 97
    .line 98
    const-string v0, "shared_top"

    .line 99
    .line 100
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 101
    .line 102
    .line 103
    const-string v0, "composer"

    .line 104
    .line 105
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 106
    .line 107
    .line 108
    const-string v0, "genre"

    .line 109
    .line 110
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 111
    .line 112
    .line 113
    const-string v0, "episode"

    .line 114
    .line 115
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 116
    .line 117
    .line 118
    const-string v0, "seasons"

    .line 119
    .line 120
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 121
    .line 122
    .line 123
    const-string v0, "tv_movies"

    .line 124
    .line 125
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 126
    .line 127
    .line 128
    const-string v0, "library-playlists"

    .line 129
    .line 130
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 131
    .line 132
    .line 133
    const-string v0, "library-albums"

    .line 134
    .line 135
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 136
    .line 137
    .line 138
    const-string v0, "library-songs"

    .line 139
    .line 140
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 141
    .line 142
    .line 143
    const-string v0, "library-artists"

    .line 144
    .line 145
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 146
    .line 147
    .line 148
    sput-object v1, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$$serializer;->descriptor:Ldk/e;

    .line 149
    .line 150
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final childSerializers()[Lbk/c;
    .locals 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lbk/c<",
            "*>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/QueryContext$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/QueryContext$$serializer;

    .line 2
    .line 3
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 8
    .line 9
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 34
    .line 35
    .line 36
    move-result-object v8

    .line 37
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 38
    .line 39
    .line 40
    move-result-object v9

    .line 41
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 42
    .line 43
    .line 44
    move-result-object v10

    .line 45
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 46
    .line 47
    .line 48
    move-result-object v11

    .line 49
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 50
    .line 51
    .line 52
    move-result-object v12

    .line 53
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 54
    .line 55
    .line 56
    move-result-object v13

    .line 57
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 58
    .line 59
    .line 60
    move-result-object v14

    .line 61
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 62
    .line 63
    .line 64
    move-result-object v15

    .line 65
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 66
    .line 67
    .line 68
    move-result-object v16

    .line 69
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 70
    .line 71
    .line 72
    move-result-object v17

    .line 73
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 74
    .line 75
    .line 76
    move-result-object v18

    .line 77
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 78
    .line 79
    .line 80
    move-result-object v19

    .line 81
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 82
    .line 83
    .line 84
    move-result-object v20

    .line 85
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 86
    .line 87
    .line 88
    move-result-object v21

    .line 89
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 90
    .line 91
    .line 92
    move-result-object v22

    .line 93
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 94
    .line 95
    .line 96
    move-result-object v23

    .line 97
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 98
    .line 99
    .line 100
    move-result-object v24

    .line 101
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 102
    .line 103
    .line 104
    move-result-object v25

    .line 105
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    move-object/from16 p0, v0

    .line 110
    .line 111
    const/16 v0, 0x1a

    .line 112
    .line 113
    new-array v0, v0, [Lbk/c;

    .line 114
    .line 115
    const/16 v26, 0x0

    .line 116
    .line 117
    aput-object p0, v0, v26

    .line 118
    .line 119
    const/16 v26, 0x1

    .line 120
    .line 121
    aput-object v2, v0, v26

    .line 122
    .line 123
    const/4 v2, 0x2

    .line 124
    aput-object v3, v0, v2

    .line 125
    .line 126
    const/4 v2, 0x3

    .line 127
    aput-object v4, v0, v2

    .line 128
    .line 129
    const/4 v2, 0x4

    .line 130
    aput-object v5, v0, v2

    .line 131
    .line 132
    const/4 v2, 0x5

    .line 133
    aput-object v6, v0, v2

    .line 134
    .line 135
    const/4 v2, 0x6

    .line 136
    aput-object v7, v0, v2

    .line 137
    .line 138
    const/4 v2, 0x7

    .line 139
    aput-object v8, v0, v2

    .line 140
    .line 141
    const/16 v2, 0x8

    .line 142
    .line 143
    aput-object v9, v0, v2

    .line 144
    .line 145
    const/16 v2, 0x9

    .line 146
    .line 147
    aput-object v10, v0, v2

    .line 148
    .line 149
    const/16 v2, 0xa

    .line 150
    .line 151
    aput-object v11, v0, v2

    .line 152
    .line 153
    const/16 v2, 0xb

    .line 154
    .line 155
    aput-object v12, v0, v2

    .line 156
    .line 157
    const/16 v2, 0xc

    .line 158
    .line 159
    aput-object v13, v0, v2

    .line 160
    .line 161
    const/16 v2, 0xd

    .line 162
    .line 163
    aput-object v14, v0, v2

    .line 164
    .line 165
    const/16 v2, 0xe

    .line 166
    .line 167
    aput-object v15, v0, v2

    .line 168
    .line 169
    const/16 v2, 0xf

    .line 170
    .line 171
    aput-object v16, v0, v2

    .line 172
    .line 173
    const/16 v2, 0x10

    .line 174
    .line 175
    aput-object v17, v0, v2

    .line 176
    .line 177
    const/16 v2, 0x11

    .line 178
    .line 179
    aput-object v18, v0, v2

    .line 180
    .line 181
    const/16 v2, 0x12

    .line 182
    .line 183
    aput-object v19, v0, v2

    .line 184
    .line 185
    const/16 v2, 0x13

    .line 186
    .line 187
    aput-object v20, v0, v2

    .line 188
    .line 189
    const/16 v2, 0x14

    .line 190
    .line 191
    aput-object v21, v0, v2

    .line 192
    .line 193
    const/16 v2, 0x15

    .line 194
    .line 195
    aput-object v22, v0, v2

    .line 196
    .line 197
    const/16 v2, 0x16

    .line 198
    .line 199
    aput-object v23, v0, v2

    .line 200
    .line 201
    const/16 v2, 0x17

    .line 202
    .line 203
    aput-object v24, v0, v2

    .line 204
    .line 205
    const/16 v2, 0x18

    .line 206
    .line 207
    aput-object v25, v0, v2

    .line 208
    .line 209
    const/16 v2, 0x19

    .line 210
    .line 211
    aput-object v1, v0, v2

    .line 212
    .line 213
    return-object v0
.end method

.method public final deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;
    .locals 34

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$$serializer;->descriptor:Ldk/e;

    invoke-interface {v0, v1}, Lek/c;->e(Ldk/e;)Lek/a;

    move-result-object v0

    const/4 v4, 0x0

    move-object v2, v4

    move-object v5, v2

    move-object v6, v5

    move-object v7, v6

    move-object v8, v7

    move-object v9, v8

    move-object v10, v9

    move-object v11, v10

    move-object v12, v11

    move-object v13, v12

    move-object v14, v13

    move-object v15, v14

    move-object/from16 v16, v15

    move-object/from16 v17, v16

    move-object/from16 v18, v17

    move-object/from16 v19, v18

    move-object/from16 v20, v19

    move-object/from16 v21, v20

    move-object/from16 v22, v21

    move-object/from16 v23, v22

    move-object/from16 v24, v23

    move-object/from16 v25, v24

    move-object/from16 v26, v25

    move-object/from16 v27, v26

    move-object/from16 v29, v27

    const/4 v3, 0x0

    const/16 v28, 0x1

    :goto_0
    move-object/from16 v30, v2

    if-eqz v28, :cond_0

    invoke-interface {v0, v1}, Lek/a;->v0(Ldk/e;)I

    move-result v2

    packed-switch v2, :pswitch_data_0

    new-instance v0, Lbk/k;

    invoke-direct {v0, v2}, Lbk/k;-><init>(I)V

    throw v0

    :pswitch_0
    const/16 v2, 0x19

    move/from16 v31, v3

    sget-object v3, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    invoke-interface {v0, v1, v2, v3, v6}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v6, v2

    check-cast v6, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    const/high16 v2, 0x2000000

    :goto_1
    or-int v3, v31, v2

    :goto_2
    move-object/from16 v2, v30

    goto :goto_0

    :pswitch_1
    move/from16 v31, v3

    const/16 v2, 0x18

    sget-object v3, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    invoke-interface {v0, v1, v2, v3, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    const/high16 v2, 0x1000000

    goto :goto_1

    :pswitch_2
    move/from16 v31, v3

    const/16 v2, 0x17

    sget-object v3, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    invoke-interface {v0, v1, v2, v3, v4}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    const/high16 v2, 0x800000

    goto :goto_1

    :pswitch_3
    move/from16 v31, v3

    const/16 v2, 0x16

    sget-object v3, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    invoke-interface {v0, v1, v2, v3, v15}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v15, v2

    check-cast v15, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    const/high16 v2, 0x400000

    goto :goto_1

    :pswitch_4
    move/from16 v31, v3

    const/16 v2, 0x15

    sget-object v3, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    invoke-interface {v0, v1, v2, v3, v14}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v14, v2

    check-cast v14, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    const/high16 v2, 0x200000

    goto :goto_1

    :pswitch_5
    move/from16 v31, v3

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    const/16 v3, 0x14

    invoke-interface {v0, v1, v3, v2, v13}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v13, v2

    check-cast v13, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    const/high16 v2, 0x100000

    goto :goto_1

    :pswitch_6
    move/from16 v31, v3

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    const/16 v3, 0x13

    invoke-interface {v0, v1, v3, v2, v12}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v12, v2

    check-cast v12, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    const/high16 v2, 0x80000

    goto :goto_1

    :pswitch_7
    move/from16 v31, v3

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    const/16 v3, 0x12

    invoke-interface {v0, v1, v3, v2, v11}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v11, v2

    check-cast v11, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    const/high16 v2, 0x40000

    goto :goto_1

    :pswitch_8
    move/from16 v31, v3

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    const/16 v3, 0x11

    invoke-interface {v0, v1, v3, v2, v10}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v10, v2

    check-cast v10, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    const/high16 v2, 0x20000

    goto/16 :goto_1

    :pswitch_9
    move/from16 v31, v3

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    const/16 v3, 0x10

    invoke-interface {v0, v1, v3, v2, v9}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v9, v2

    check-cast v9, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    const/high16 v2, 0x10000

    goto/16 :goto_1

    :pswitch_a
    move/from16 v31, v3

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    const/16 v3, 0xf

    invoke-interface {v0, v1, v3, v2, v8}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    const v2, 0x8000

    goto/16 :goto_1

    :pswitch_b
    move/from16 v31, v3

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    const/16 v3, 0xe

    invoke-interface {v0, v1, v3, v2, v7}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v7, v2

    check-cast v7, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    move/from16 v3, v31

    or-int/lit16 v3, v3, 0x4000

    goto/16 :goto_2

    :pswitch_c
    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    move-object/from16 v31, v4

    const/16 v4, 0xd

    move-object/from16 v32, v5

    move-object/from16 v5, v30

    invoke-interface {v0, v1, v4, v2, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    or-int/lit16 v3, v3, 0x2000

    :goto_3
    move-object/from16 v4, v31

    :goto_4
    move-object/from16 v5, v32

    goto/16 :goto_0

    :pswitch_d
    move-object/from16 v31, v4

    move-object/from16 v32, v5

    move-object/from16 v5, v30

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    const/16 v4, 0xc

    move-object/from16 v5, v29

    invoke-interface {v0, v1, v4, v2, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v29, v2

    check-cast v29, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    or-int/lit16 v3, v3, 0x1000

    :goto_5
    move-object/from16 v2, v30

    goto :goto_3

    :pswitch_e
    move-object/from16 v31, v4

    move-object/from16 v32, v5

    move-object/from16 v5, v29

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    const/16 v4, 0xb

    move-object/from16 v5, v27

    invoke-interface {v0, v1, v4, v2, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v27, v2

    check-cast v27, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    or-int/lit16 v3, v3, 0x800

    goto :goto_5

    :pswitch_f
    move-object/from16 v31, v4

    move-object/from16 v32, v5

    move-object/from16 v5, v27

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    const/16 v4, 0xa

    move-object/from16 v5, v26

    invoke-interface {v0, v1, v4, v2, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v26, v2

    check-cast v26, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    or-int/lit16 v3, v3, 0x400

    goto :goto_5

    :pswitch_10
    move-object/from16 v31, v4

    move-object/from16 v32, v5

    move-object/from16 v5, v26

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    const/16 v4, 0x9

    move-object/from16 v5, v25

    invoke-interface {v0, v1, v4, v2, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v25, v2

    check-cast v25, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    or-int/lit16 v3, v3, 0x200

    goto :goto_5

    :pswitch_11
    move-object/from16 v31, v4

    move-object/from16 v32, v5

    move-object/from16 v5, v25

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    const/16 v4, 0x8

    move-object/from16 v5, v24

    invoke-interface {v0, v1, v4, v2, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v24, v2

    check-cast v24, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    or-int/lit16 v3, v3, 0x100

    goto :goto_5

    :pswitch_12
    move-object/from16 v31, v4

    move-object/from16 v32, v5

    move-object/from16 v5, v24

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    const/4 v4, 0x7

    move-object/from16 v5, v23

    invoke-interface {v0, v1, v4, v2, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v23, v2

    check-cast v23, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    or-int/lit16 v3, v3, 0x80

    goto :goto_5

    :pswitch_13
    move-object/from16 v31, v4

    move-object/from16 v32, v5

    move-object/from16 v5, v23

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    const/4 v4, 0x6

    move/from16 v23, v3

    move-object/from16 v3, v22

    invoke-interface {v0, v1, v4, v2, v3}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v22, v2

    check-cast v22, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    or-int/lit8 v3, v23, 0x40

    :goto_6
    move-object/from16 v23, v5

    goto/16 :goto_5

    :pswitch_14
    move-object/from16 v31, v4

    move-object/from16 v32, v5

    move-object/from16 v5, v23

    move/from16 v23, v3

    move-object/from16 v3, v22

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    const/4 v4, 0x5

    move-object/from16 v3, v21

    invoke-interface {v0, v1, v4, v2, v3}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v21, v2

    check-cast v21, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    or-int/lit8 v3, v23, 0x20

    goto :goto_6

    :pswitch_15
    move-object/from16 v31, v4

    move-object/from16 v32, v5

    move-object/from16 v5, v23

    move/from16 v23, v3

    move-object/from16 v3, v21

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    const/4 v4, 0x4

    move-object/from16 v3, v20

    invoke-interface {v0, v1, v4, v2, v3}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v20, v2

    check-cast v20, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    or-int/lit8 v3, v23, 0x10

    goto :goto_6

    :pswitch_16
    move-object/from16 v31, v4

    move-object/from16 v32, v5

    move-object/from16 v5, v23

    move/from16 v23, v3

    move-object/from16 v3, v20

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    const/4 v4, 0x3

    move-object/from16 v3, v19

    invoke-interface {v0, v1, v4, v2, v3}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v19, v2

    check-cast v19, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    or-int/lit8 v3, v23, 0x8

    goto :goto_6

    :pswitch_17
    move-object/from16 v31, v4

    move-object/from16 v32, v5

    move-object/from16 v5, v23

    move/from16 v23, v3

    move-object/from16 v3, v19

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    const/4 v4, 0x2

    move-object/from16 v3, v18

    invoke-interface {v0, v1, v4, v2, v3}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v18, v2

    check-cast v18, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    or-int/lit8 v3, v23, 0x4

    goto :goto_6

    :pswitch_18
    move-object/from16 v31, v4

    move-object/from16 v32, v5

    move-object/from16 v5, v23

    move/from16 v23, v3

    move-object/from16 v3, v18

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    move-object/from16 v18, v27

    const/4 v4, 0x1

    move-object/from16 v27, v13

    move-object/from16 v13, v22

    move-object/from16 v22, v8

    move-object/from16 v8, v17

    invoke-interface {v0, v1, v4, v2, v8}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v17, v2

    check-cast v17, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    or-int/lit8 v2, v23, 0x2

    move-object/from16 v23, v5

    move-object/from16 v8, v22

    move-object/from16 v4, v31

    move-object/from16 v5, v32

    :goto_7
    move-object/from16 v22, v13

    move-object/from16 v13, v27

    move-object/from16 v27, v18

    move-object/from16 v18, v3

    move v3, v2

    goto/16 :goto_2

    :pswitch_19
    move-object/from16 v31, v4

    move-object/from16 v32, v5

    move-object/from16 v5, v23

    const/4 v4, 0x1

    move/from16 v23, v3

    move-object/from16 v3, v18

    move-object/from16 v18, v27

    move-object/from16 v27, v13

    move-object/from16 v13, v22

    move-object/from16 v22, v8

    move-object/from16 v8, v17

    sget-object v2, Lcom/apple/android/music/mediaapi/models/QueryContext$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/QueryContext$$serializer;

    move-object/from16 v17, v26

    const/4 v4, 0x0

    move-object/from16 v26, v12

    move-object/from16 v12, v21

    move-object/from16 v21, v7

    move-object/from16 v7, v16

    invoke-interface {v0, v1, v4, v2, v7}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v16, v2

    check-cast v16, Lcom/apple/android/music/mediaapi/models/QueryContext;

    or-int/lit8 v2, v23, 0x1

    move-object/from16 v23, v5

    move-object/from16 v7, v21

    move-object/from16 v4, v31

    move-object/from16 v5, v32

    move-object/from16 v21, v12

    move-object/from16 v12, v26

    move-object/from16 v26, v17

    move-object/from16 v17, v8

    move-object/from16 v8, v22

    goto :goto_7

    :pswitch_1a
    move-object/from16 v31, v4

    move-object/from16 v32, v5

    move-object/from16 v5, v23

    const/4 v4, 0x0

    move/from16 v23, v3

    move-object/from16 v3, v18

    move-object/from16 v18, v27

    move-object/from16 v27, v13

    move-object/from16 v13, v22

    move-object/from16 v22, v8

    move-object/from16 v8, v17

    move-object/from16 v17, v26

    move-object/from16 v26, v12

    move-object/from16 v12, v21

    move-object/from16 v21, v7

    move-object/from16 v7, v16

    move/from16 v28, v4

    move-object/from16 v7, v21

    move-object/from16 v2, v30

    move-object/from16 v4, v31

    move-object/from16 v21, v12

    move-object/from16 v12, v26

    move-object/from16 v26, v17

    move-object/from16 v17, v8

    move-object/from16 v8, v22

    move-object/from16 v22, v13

    move-object/from16 v13, v27

    move-object/from16 v27, v18

    move-object/from16 v18, v3

    move/from16 v3, v23

    move-object/from16 v23, v5

    goto/16 :goto_4

    :cond_0
    move-object/from16 v31, v4

    move-object/from16 v32, v5

    move-object/from16 v5, v23

    move/from16 v23, v3

    move-object/from16 v3, v18

    move-object/from16 v18, v27

    move-object/from16 v27, v13

    move-object/from16 v13, v22

    move-object/from16 v22, v8

    move-object/from16 v8, v17

    move-object/from16 v17, v26

    move-object/from16 v26, v12

    move-object/from16 v12, v21

    move-object/from16 v21, v7

    move-object/from16 v7, v16

    invoke-interface {v0, v1}, Lek/a;->c(Ldk/e;)V

    move-object/from16 v28, v14

    move-object v14, v5

    new-instance v5, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    const/16 v33, 0x0

    move-object/from16 v16, v24

    move-object/from16 v24, v10

    move-object/from16 v10, v19

    move-object/from16 v19, v29

    move-object/from16 v29, v15

    move-object/from16 v15, v16

    move-object/from16 v16, v25

    move-object/from16 v25, v11

    move-object/from16 v11, v20

    move-object/from16 v20, v30

    move-object/from16 v30, v31

    move-object/from16 v31, v32

    move-object/from16 v32, v6

    move/from16 v6, v23

    move-object/from16 v23, v9

    move-object v9, v3

    invoke-direct/range {v5 .. v33}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;-><init>(ILcom/apple/android/music/mediaapi/models/QueryContext;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lfk/k0;)V

    return-object v5

    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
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

.method public bridge synthetic deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$$serializer;->deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    move-result-object p0

    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$$serializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$$serializer;->descriptor:Ldk/e;

    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    move-result-object p1

    invoke-static {p2, p1, p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->write$Self(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;Lek/b;Ldk/e;)V

    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    return-void
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$$serializer;->serialize(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;)V

    return-void
.end method

.method public bridge synthetic typeParametersSerializers()[Lbk/c;
    .locals 0

    .line 1
    sget-object p0, Lfk/c0;->a:[Lbk/c;

    .line 2
    .line 3
    return-object p0
.end method
