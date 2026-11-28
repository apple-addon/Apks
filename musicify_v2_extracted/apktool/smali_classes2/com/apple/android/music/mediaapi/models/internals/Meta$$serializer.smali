.class public final synthetic Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/models/internals/Meta;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "$serializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/android/music/mediaapi/models/internals/Meta;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c7\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00100\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "com/apple/android/music/mediaapi/models/internals/Meta.$serializer",
        "Lfk/C;",
        "Lcom/apple/android/music/mediaapi/models/internals/Meta;",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Meta;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Meta;",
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
.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.mediaapi.models.internals.Meta"

    .line 11
    .line 12
    const/16 v3, 0x19

    .line 13
    .line 14
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 15
    .line 16
    .line 17
    const-string v0, "editorialCard"

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 21
    .line 22
    .line 23
    const-string v0, "reason"

    .line 24
    .line 25
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    const-string v0, "subtitle"

    .line 29
    .line 30
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 31
    .line 32
    .line 33
    const-string v0, "metrics"

    .line 34
    .line 35
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    const-string v0, "views"

    .line 39
    .line 40
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 41
    .line 42
    .line 43
    const-string v0, "inflectionPoints"

    .line 44
    .line 45
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 46
    .line 47
    .line 48
    const-string v0, "snippets"

    .line 49
    .line 50
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 51
    .line 52
    .line 53
    const-string v0, "formerIds"

    .line 54
    .line 55
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 56
    .line 57
    .line 58
    const-string v0, "redeliveryId"

    .line 59
    .line 60
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 61
    .line 62
    .line 63
    const-string v0, "account"

    .line 64
    .line 65
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 66
    .line 67
    .line 68
    const-string v0, "contributors"

    .line 69
    .line 70
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 71
    .line 72
    .line 73
    const-string v0, "results"

    .line 74
    .line 75
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 76
    .line 77
    .line 78
    const-string v0, "container"

    .line 79
    .line 80
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 81
    .line 82
    .line 83
    const-string v0, "role"

    .line 84
    .line 85
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 86
    .line 87
    .line 88
    const-string v0, "associations"

    .line 89
    .line 90
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 91
    .line 92
    .line 93
    const-string v0, "hasPendingCollaborators"

    .line 94
    .line 95
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 96
    .line 97
    .line 98
    const-string v0, "latestYear"

    .line 99
    .line 100
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 101
    .line 102
    .line 103
    const-string v0, "isEndOfYear"

    .line 104
    .line 105
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 106
    .line 107
    .line 108
    const-string v0, "highlightReel"

    .line 109
    .line 110
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 111
    .line 112
    .line 113
    const-string v0, "title"

    .line 114
    .line 115
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 116
    .line 117
    .line 118
    const-string v0, "months"

    .line 119
    .line 120
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 121
    .line 122
    .line 123
    const-string v0, "comparisonOrder"

    .line 124
    .line 125
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 126
    .line 127
    .line 128
    const-string v0, "catalogIds"

    .line 129
    .line 130
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 131
    .line 132
    .line 133
    const-string v0, "containers"

    .line 134
    .line 135
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 136
    .line 137
    .line 138
    const-string v0, "count"

    .line 139
    .line 140
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 141
    .line 142
    .line 143
    sput-object v1, Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;->descriptor:Ldk/e;

    .line 144
    .line 145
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
    .locals 33
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lbk/c<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->access$get$childSerializers$cp()[Lbk/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 6
    .line 7
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    sget-object v3, Lcom/apple/android/music/mediaapi/models/internals/Reason$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Reason$$serializer;

    .line 12
    .line 13
    invoke-static {v3}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    sget-object v4, Lcom/apple/android/music/mediaapi/models/internals/Subtitle$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Subtitle$$serializer;

    .line 18
    .line 19
    invoke-static {v4}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    sget-object v5, Lcom/apple/android/music/mediaapi/models/internals/Metrics$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Metrics$$serializer;

    .line 24
    .line 25
    invoke-static {v5}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    sget-object v6, Lcom/apple/android/music/mediaapi/models/internals/Views$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Views$$serializer;

    .line 30
    .line 31
    invoke-static {v6}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    sget-object v7, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints$$serializer;

    .line 36
    .line 37
    invoke-static {v7}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    const/4 v8, 0x6

    .line 42
    aget-object v9, v0, v8

    .line 43
    .line 44
    invoke-static {v9}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 45
    .line 46
    .line 47
    move-result-object v9

    .line 48
    const/4 v10, 0x7

    .line 49
    aget-object v11, v0, v10

    .line 50
    .line 51
    invoke-static {v11}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 52
    .line 53
    .line 54
    move-result-object v11

    .line 55
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 56
    .line 57
    .line 58
    move-result-object v12

    .line 59
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 60
    .line 61
    .line 62
    move-result-object v13

    .line 63
    sget-object v14, Lcom/apple/android/music/mediaapi/models/internals/Contributors$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Contributors$$serializer;

    .line 64
    .line 65
    invoke-static {v14}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 66
    .line 67
    .line 68
    move-result-object v14

    .line 69
    sget-object v15, Lcom/apple/android/music/mediaapi/models/internals/Results$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Results$$serializer;

    .line 70
    .line 71
    invoke-static {v15}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 72
    .line 73
    .line 74
    move-result-object v15

    .line 75
    const/16 v16, 0xc

    .line 76
    .line 77
    aget-object v17, v0, v16

    .line 78
    .line 79
    invoke-static/range {v17 .. v17}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 80
    .line 81
    .line 82
    move-result-object v17

    .line 83
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 84
    .line 85
    .line 86
    move-result-object v18

    .line 87
    const/16 v19, 0xe

    .line 88
    .line 89
    aget-object v20, v0, v19

    .line 90
    .line 91
    invoke-static/range {v20 .. v20}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 92
    .line 93
    .line 94
    move-result-object v20

    .line 95
    sget-object v21, Lfk/h;->a:Lfk/h;

    .line 96
    .line 97
    invoke-static/range {v21 .. v21}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 98
    .line 99
    .line 100
    move-result-object v22

    .line 101
    sget-object v23, Lfk/J;->a:Lfk/J;

    .line 102
    .line 103
    invoke-static/range {v23 .. v23}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 104
    .line 105
    .line 106
    move-result-object v24

    .line 107
    invoke-static/range {v21 .. v21}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 108
    .line 109
    .line 110
    move-result-object v21

    .line 111
    sget-object v25, Lcom/apple/android/music/mediaapi/models/internals/HighlightReel$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/HighlightReel$$serializer;

    .line 112
    .line 113
    invoke-static/range {v25 .. v25}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 114
    .line 115
    .line 116
    move-result-object v25

    .line 117
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    const/16 v26, 0x14

    .line 122
    .line 123
    aget-object v27, v0, v26

    .line 124
    .line 125
    invoke-static/range {v27 .. v27}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 126
    .line 127
    .line 128
    move-result-object v27

    .line 129
    const/16 v28, 0x15

    .line 130
    .line 131
    aget-object v29, v0, v28

    .line 132
    .line 133
    invoke-static/range {v29 .. v29}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 134
    .line 135
    .line 136
    move-result-object v29

    .line 137
    const/16 v30, 0x16

    .line 138
    .line 139
    aget-object v0, v0, v30

    .line 140
    .line 141
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    sget-object v31, Lcom/apple/android/music/mediaapi/models/internals/Containers$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Containers$$serializer;

    .line 146
    .line 147
    invoke-static/range {v31 .. v31}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 148
    .line 149
    .line 150
    move-result-object v31

    .line 151
    invoke-static/range {v23 .. v23}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 152
    .line 153
    .line 154
    move-result-object v23

    .line 155
    move/from16 p0, v8

    .line 156
    .line 157
    const/16 v8, 0x19

    .line 158
    .line 159
    new-array v8, v8, [Lbk/c;

    .line 160
    .line 161
    const/16 v32, 0x0

    .line 162
    .line 163
    aput-object v2, v8, v32

    .line 164
    .line 165
    const/4 v2, 0x1

    .line 166
    aput-object v3, v8, v2

    .line 167
    .line 168
    const/4 v2, 0x2

    .line 169
    aput-object v4, v8, v2

    .line 170
    .line 171
    const/4 v2, 0x3

    .line 172
    aput-object v5, v8, v2

    .line 173
    .line 174
    const/4 v2, 0x4

    .line 175
    aput-object v6, v8, v2

    .line 176
    .line 177
    const/4 v2, 0x5

    .line 178
    aput-object v7, v8, v2

    .line 179
    .line 180
    aput-object v9, v8, p0

    .line 181
    .line 182
    aput-object v11, v8, v10

    .line 183
    .line 184
    const/16 v2, 0x8

    .line 185
    .line 186
    aput-object v12, v8, v2

    .line 187
    .line 188
    const/16 v2, 0x9

    .line 189
    .line 190
    aput-object v13, v8, v2

    .line 191
    .line 192
    const/16 v2, 0xa

    .line 193
    .line 194
    aput-object v14, v8, v2

    .line 195
    .line 196
    const/16 v2, 0xb

    .line 197
    .line 198
    aput-object v15, v8, v2

    .line 199
    .line 200
    aput-object v17, v8, v16

    .line 201
    .line 202
    const/16 v2, 0xd

    .line 203
    .line 204
    aput-object v18, v8, v2

    .line 205
    .line 206
    aput-object v20, v8, v19

    .line 207
    .line 208
    const/16 v2, 0xf

    .line 209
    .line 210
    aput-object v22, v8, v2

    .line 211
    .line 212
    const/16 v2, 0x10

    .line 213
    .line 214
    aput-object v24, v8, v2

    .line 215
    .line 216
    const/16 v2, 0x11

    .line 217
    .line 218
    aput-object v21, v8, v2

    .line 219
    .line 220
    const/16 v2, 0x12

    .line 221
    .line 222
    aput-object v25, v8, v2

    .line 223
    .line 224
    const/16 v2, 0x13

    .line 225
    .line 226
    aput-object v1, v8, v2

    .line 227
    .line 228
    aput-object v27, v8, v26

    .line 229
    .line 230
    aput-object v29, v8, v28

    .line 231
    .line 232
    aput-object v0, v8, v30

    .line 233
    .line 234
    const/16 v0, 0x17

    .line 235
    .line 236
    aput-object v31, v8, v0

    .line 237
    .line 238
    const/16 v0, 0x18

    .line 239
    .line 240
    aput-object v23, v8, v0

    .line 241
    .line 242
    return-object v8
.end method

.method public final deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Meta;
    .locals 34

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;->descriptor:Ldk/e;

    invoke-interface {v0, v1}, Lek/c;->e(Ldk/e;)Lek/a;

    move-result-object v0

    invoke-static {}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->access$get$childSerializers$cp()[Lbk/c;

    move-result-object v2

    const/4 v5, 0x0

    move-object/from16 v16, v2

    move-object v2, v5

    move-object v3, v2

    move-object v6, v3

    move-object v7, v6

    move-object v8, v7

    move-object v9, v8

    move-object v10, v9

    move-object v11, v10

    move-object v12, v11

    move-object v13, v12

    move-object v14, v13

    move-object v15, v14

    move-object/from16 v17, v15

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

    const/4 v4, 0x0

    const/16 v28, 0x1

    :goto_0
    if-eqz v28, :cond_0

    move-object/from16 v30, v3

    invoke-interface {v0, v1}, Lek/a;->v0(Ldk/e;)I

    move-result v3

    packed-switch v3, :pswitch_data_0

    new-instance v0, Lbk/k;

    invoke-direct {v0, v3}, Lbk/k;-><init>(I)V

    throw v0

    :pswitch_0
    sget-object v3, Lfk/J;->a:Lfk/J;

    move-object/from16 v31, v2

    const/16 v2, 0x18

    invoke-interface {v0, v1, v2, v3, v7}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v7, v2

    check-cast v7, Ljava/lang/Integer;

    const/high16 v2, 0x1000000

    :goto_1
    or-int/2addr v4, v2

    :goto_2
    move-object/from16 v3, v30

    :goto_3
    move-object/from16 v2, v31

    goto :goto_0

    :pswitch_1
    move-object/from16 v31, v2

    const/16 v2, 0x17

    sget-object v3, Lcom/apple/android/music/mediaapi/models/internals/Containers$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Containers$$serializer;

    invoke-interface {v0, v1, v2, v3, v6}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v6, v2

    check-cast v6, Lcom/apple/android/music/mediaapi/models/internals/Containers;

    const/high16 v2, 0x800000

    goto :goto_1

    :pswitch_2
    move-object/from16 v31, v2

    const/16 v2, 0x16

    aget-object v3, v16, v2

    invoke-interface {v0, v1, v2, v3, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v5, v2

    check-cast v5, [Ljava/lang/String;

    const/high16 v2, 0x400000

    goto :goto_1

    :pswitch_3
    move-object/from16 v31, v2

    const/16 v2, 0x15

    aget-object v3, v16, v2

    invoke-interface {v0, v1, v2, v3, v15}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v15, v2

    check-cast v15, [Lcom/apple/android/music/mediaapi/models/internals/Comparison;

    const/high16 v2, 0x200000

    goto :goto_1

    :pswitch_4
    move-object/from16 v31, v2

    const/16 v2, 0x14

    aget-object v3, v16, v2

    invoke-interface {v0, v1, v2, v3, v14}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v14, v2

    check-cast v14, [Ljava/lang/Integer;

    const/high16 v2, 0x100000

    goto :goto_1

    :pswitch_5
    move-object/from16 v31, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/16 v3, 0x13

    invoke-interface {v0, v1, v3, v2, v13}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v13, v2

    check-cast v13, Ljava/lang/String;

    const/high16 v2, 0x80000

    goto :goto_1

    :pswitch_6
    move-object/from16 v31, v2

    const/16 v2, 0x12

    sget-object v3, Lcom/apple/android/music/mediaapi/models/internals/HighlightReel$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/HighlightReel$$serializer;

    invoke-interface {v0, v1, v2, v3, v12}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v12, v2

    check-cast v12, Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;

    const/high16 v2, 0x40000

    goto :goto_1

    :pswitch_7
    move-object/from16 v31, v2

    sget-object v2, Lfk/h;->a:Lfk/h;

    const/16 v3, 0x11

    invoke-interface {v0, v1, v3, v2, v11}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v11, v2

    check-cast v11, Ljava/lang/Boolean;

    const/high16 v2, 0x20000

    goto :goto_1

    :pswitch_8
    move-object/from16 v31, v2

    sget-object v2, Lfk/J;->a:Lfk/J;

    const/16 v3, 0x10

    invoke-interface {v0, v1, v3, v2, v10}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v10, v2

    check-cast v10, Ljava/lang/Integer;

    const/high16 v2, 0x10000

    goto/16 :goto_1

    :pswitch_9
    move-object/from16 v31, v2

    sget-object v2, Lfk/h;->a:Lfk/h;

    const/16 v3, 0xf

    invoke-interface {v0, v1, v3, v2, v9}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v9, v2

    check-cast v9, Ljava/lang/Boolean;

    const v2, 0x8000

    goto/16 :goto_1

    :pswitch_a
    move-object/from16 v31, v2

    const/16 v2, 0xe

    aget-object v3, v16, v2

    invoke-interface {v0, v1, v2, v3, v8}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Ljava/util/Map;

    or-int/lit16 v4, v4, 0x4000

    goto/16 :goto_2

    :pswitch_b
    move-object/from16 v31, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/16 v3, 0xd

    move-object/from16 v32, v5

    move-object/from16 v5, v31

    invoke-interface {v0, v1, v3, v2, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    or-int/lit16 v4, v4, 0x2000

    move-object/from16 v3, v30

    :goto_4
    move-object/from16 v5, v32

    goto/16 :goto_0

    :pswitch_c
    move-object/from16 v32, v5

    move-object v5, v2

    const/16 v2, 0xc

    aget-object v3, v16, v2

    move-object/from16 v31, v5

    move-object/from16 v5, v30

    invoke-interface {v0, v1, v2, v3, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    or-int/lit16 v4, v4, 0x1000

    :goto_5
    move-object/from16 v2, v31

    goto :goto_4

    :pswitch_d
    move-object/from16 v31, v2

    move-object/from16 v32, v5

    move-object/from16 v5, v30

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/Results$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Results$$serializer;

    const/16 v3, 0xb

    move-object/from16 v5, v29

    invoke-interface {v0, v1, v3, v2, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v29, v2

    check-cast v29, Lcom/apple/android/music/mediaapi/models/internals/Results;

    or-int/lit16 v4, v4, 0x800

    :goto_6
    move-object/from16 v3, v30

    goto :goto_5

    :pswitch_e
    move-object/from16 v31, v2

    move-object/from16 v32, v5

    move-object/from16 v5, v29

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/Contributors$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Contributors$$serializer;

    const/16 v3, 0xa

    move-object/from16 v5, v27

    invoke-interface {v0, v1, v3, v2, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v27, v2

    check-cast v27, Lcom/apple/android/music/mediaapi/models/internals/Contributors;

    or-int/lit16 v4, v4, 0x400

    goto :goto_6

    :pswitch_f
    move-object/from16 v31, v2

    move-object/from16 v32, v5

    move-object/from16 v5, v27

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/16 v3, 0x9

    move-object/from16 v5, v26

    invoke-interface {v0, v1, v3, v2, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v26, v2

    check-cast v26, Ljava/lang/String;

    or-int/lit16 v4, v4, 0x200

    goto :goto_6

    :pswitch_10
    move-object/from16 v31, v2

    move-object/from16 v32, v5

    move-object/from16 v5, v26

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/16 v3, 0x8

    move-object/from16 v5, v25

    invoke-interface {v0, v1, v3, v2, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v25, v2

    check-cast v25, Ljava/lang/String;

    or-int/lit16 v4, v4, 0x100

    goto :goto_6

    :pswitch_11
    move-object/from16 v31, v2

    move-object/from16 v32, v5

    move-object/from16 v5, v25

    const/4 v2, 0x7

    aget-object v3, v16, v2

    move-object/from16 v5, v24

    invoke-interface {v0, v1, v2, v3, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v24, v2

    check-cast v24, [Ljava/lang/String;

    or-int/lit16 v4, v4, 0x80

    goto :goto_6

    :pswitch_12
    move-object/from16 v31, v2

    move-object/from16 v32, v5

    move-object/from16 v5, v24

    const/4 v2, 0x6

    aget-object v3, v16, v2

    move/from16 v24, v4

    move-object/from16 v4, v23

    invoke-interface {v0, v1, v2, v3, v4}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v23, v2

    check-cast v23, Ljava/util/List;

    or-int/lit8 v4, v24, 0x40

    :goto_7
    move-object/from16 v24, v5

    goto :goto_6

    :pswitch_13
    move-object/from16 v31, v2

    move-object/from16 v32, v5

    move-object/from16 v5, v24

    move/from16 v24, v4

    move-object/from16 v4, v23

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints$$serializer;

    const/4 v3, 0x5

    move-object/from16 v4, v22

    invoke-interface {v0, v1, v3, v2, v4}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v22, v2

    check-cast v22, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;

    or-int/lit8 v4, v24, 0x20

    goto :goto_7

    :pswitch_14
    move-object/from16 v31, v2

    move-object/from16 v32, v5

    move-object/from16 v5, v24

    move/from16 v24, v4

    move-object/from16 v4, v22

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/Views$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Views$$serializer;

    const/4 v3, 0x4

    move-object/from16 v4, v21

    invoke-interface {v0, v1, v3, v2, v4}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v21, v2

    check-cast v21, Lcom/apple/android/music/mediaapi/models/internals/Views;

    or-int/lit8 v4, v24, 0x10

    goto :goto_7

    :pswitch_15
    move-object/from16 v31, v2

    move-object/from16 v32, v5

    move-object/from16 v5, v24

    move/from16 v24, v4

    move-object/from16 v4, v21

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/Metrics$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Metrics$$serializer;

    const/4 v3, 0x3

    move-object/from16 v4, v20

    invoke-interface {v0, v1, v3, v2, v4}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v20, v2

    check-cast v20, Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    or-int/lit8 v4, v24, 0x8

    goto :goto_7

    :pswitch_16
    move-object/from16 v31, v2

    move-object/from16 v32, v5

    move-object/from16 v5, v24

    move/from16 v24, v4

    move-object/from16 v4, v20

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/Subtitle$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Subtitle$$serializer;

    const/4 v3, 0x2

    move-object/from16 v4, v19

    invoke-interface {v0, v1, v3, v2, v4}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v19, v2

    check-cast v19, Lcom/apple/android/music/mediaapi/models/internals/Subtitle;

    or-int/lit8 v4, v24, 0x4

    goto :goto_7

    :pswitch_17
    move-object/from16 v31, v2

    move-object/from16 v32, v5

    move-object/from16 v5, v24

    move/from16 v24, v4

    move-object/from16 v4, v19

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/Reason$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Reason$$serializer;

    move-object/from16 v3, v23

    move-object/from16 v23, v9

    move-object/from16 v9, v18

    move/from16 v18, v28

    move-object/from16 v28, v14

    move-object v14, v3

    const/4 v3, 0x1

    invoke-interface {v0, v1, v3, v2, v9}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Reason;

    or-int/lit8 v9, v24, 0x2

    move-object/from16 v24, v5

    move v4, v9

    move-object/from16 v9, v23

    move-object/from16 v3, v30

    move-object/from16 v5, v32

    move-object/from16 v23, v14

    move-object/from16 v14, v28

    move/from16 v28, v18

    move-object/from16 v18, v2

    goto/16 :goto_3

    :pswitch_18
    move-object/from16 v3, v23

    move-object/from16 v23, v9

    move-object/from16 v9, v18

    move/from16 v18, v28

    move-object/from16 v28, v14

    move-object v14, v3

    move-object/from16 v31, v2

    move-object/from16 v32, v5

    move-object/from16 v5, v24

    const/4 v3, 0x1

    move/from16 v24, v4

    move-object/from16 v4, v19

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    move-object/from16 v3, v22

    move-object/from16 v22, v8

    move-object/from16 v8, v17

    move/from16 v17, v18

    move-object/from16 v18, v27

    move-object/from16 v27, v13

    move-object v13, v3

    const/4 v3, 0x0

    invoke-interface {v0, v1, v3, v2, v8}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    or-int/lit8 v8, v24, 0x1

    move-object/from16 v24, v5

    move v4, v8

    move-object/from16 v8, v22

    move-object/from16 v3, v30

    move-object/from16 v5, v32

    move-object/from16 v22, v13

    move-object/from16 v13, v27

    move-object/from16 v27, v18

    move-object/from16 v18, v9

    move-object/from16 v9, v23

    move-object/from16 v23, v14

    move-object/from16 v14, v28

    move/from16 v28, v17

    move-object/from16 v17, v2

    goto/16 :goto_3

    :pswitch_19
    move-object/from16 v31, v2

    move-object/from16 v32, v5

    move-object/from16 v28, v14

    move-object/from16 v14, v23

    move-object/from16 v5, v24

    const/4 v3, 0x0

    move/from16 v24, v4

    move-object/from16 v23, v9

    move-object/from16 v9, v18

    move-object/from16 v4, v19

    move-object/from16 v18, v27

    move-object/from16 v27, v13

    move-object/from16 v13, v22

    move-object/from16 v22, v8

    move-object/from16 v8, v17

    move-object/from16 v8, v22

    move/from16 v4, v24

    move-object/from16 v24, v5

    move-object/from16 v22, v13

    move-object/from16 v13, v27

    move-object/from16 v5, v32

    move-object/from16 v27, v18

    move-object/from16 v18, v9

    move-object/from16 v9, v23

    move-object/from16 v23, v14

    move-object/from16 v14, v28

    move/from16 v28, v3

    move-object/from16 v3, v30

    goto/16 :goto_0

    :cond_0
    move-object/from16 v31, v2

    move-object/from16 v30, v3

    move-object/from16 v32, v5

    move-object/from16 v28, v14

    move-object/from16 v14, v23

    move-object/from16 v5, v24

    move/from16 v24, v4

    move-object/from16 v23, v9

    move-object/from16 v9, v18

    move-object/from16 v4, v19

    move-object/from16 v18, v27

    move-object/from16 v27, v13

    move-object/from16 v13, v22

    move-object/from16 v22, v8

    move-object/from16 v8, v17

    invoke-interface {v0, v1}, Lek/a;->c(Ldk/e;)V

    move-object/from16 v17, v26

    move-object/from16 v26, v12

    move-object/from16 v12, v21

    move-object/from16 v21, v31

    move-object/from16 v31, v6

    new-instance v6, Lcom/apple/android/music/mediaapi/models/internals/Meta;

    const/16 v33, 0x0

    move-object/from16 v16, v25

    move-object/from16 v19, v29

    move-object/from16 v25, v11

    move-object/from16 v29, v15

    move-object/from16 v11, v20

    move-object/from16 v20, v30

    move-object/from16 v30, v32

    move-object v15, v5

    move-object/from16 v32, v7

    move/from16 v7, v24

    move-object/from16 v24, v10

    move-object v10, v4

    invoke-direct/range {v6 .. v33}, Lcom/apple/android/music/mediaapi/models/internals/Meta;-><init>(ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Subtitle;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lcom/apple/android/music/mediaapi/models/internals/Views;Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Contributors;Lcom/apple/android/music/mediaapi/models/internals/Results;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;Ljava/lang/String;[Ljava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/internals/Comparison;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Containers;Ljava/lang/Integer;Lfk/k0;)V

    return-object v6

    :pswitch_data_0
    .packed-switch -0x1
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
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;->deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Meta;

    move-result-object p0

    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Meta;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;->descriptor:Ldk/e;

    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    move-result-object p1

    invoke-static {p2, p1, p0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/internals/Meta;Lek/b;Ldk/e;)V

    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    return-void
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/Meta;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;->serialize(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Meta;)V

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
