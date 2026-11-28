.class public final synthetic Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$$serializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "$serializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c7\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00100\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "com/apple/android/music/mediaapi/repository/MediaApiResponse.$serializer",
        "Lfk/C;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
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
.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$$serializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$$serializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$$serializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$$serializer;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.mediaapi.repository.MediaApiResponse"

    .line 11
    .line 12
    const/16 v3, 0xd

    .line 13
    .line 14
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 15
    .line 16
    .line 17
    const-string v0, "queryCmdStatus"

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 21
    .line 22
    .line 23
    const-string v0, "sources"

    .line 24
    .line 25
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    const-string v0, "mergeStrategy"

    .line 29
    .line 30
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 31
    .line 32
    .line 33
    const-string v0, "meta"

    .line 34
    .line 35
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    const-string v0, "data"

    .line 39
    .line 40
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 41
    .line 42
    .line 43
    new-instance v3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$$serializer$annotationImpl$kotlinx_serialization_json_JsonNames$0;

    .line 44
    .line 45
    const-string v4, "topTracks"

    .line 46
    .line 47
    const-string v5, "suggested"

    .line 48
    .line 49
    filled-new-array {v0, v4, v5}, [Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-direct {v3, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$$serializer$annotationImpl$kotlinx_serialization_json_JsonNames$0;-><init>([Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v3}, Lfk/b0;->k(Ljava/lang/annotation/Annotation;)V

    .line 57
    .line 58
    .line 59
    const-string v0, "next"

    .line 60
    .line 61
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 62
    .line 63
    .line 64
    const-string v0, "idsToIndex"

    .line 65
    .line 66
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 67
    .line 68
    .line 69
    const-string v0, "errors"

    .line 70
    .line 71
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 72
    .line 73
    .line 74
    const-string v0, "expiration"

    .line 75
    .line 76
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 77
    .line 78
    .line 79
    const-string v0, "httpStatusCode"

    .line 80
    .line 81
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 82
    .line 83
    .line 84
    const-string v0, "fromCache"

    .line 85
    .line 86
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 87
    .line 88
    .line 89
    const-string v0, "results"

    .line 90
    .line 91
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 92
    .line 93
    .line 94
    const-string v0, "attributes"

    .line 95
    .line 96
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 97
    .line 98
    .line 99
    sput-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$$serializer;->descriptor:Ldk/e;

    .line 100
    .line 101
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
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lbk/c<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->access$get$childSerializers$cp()[Lbk/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lfk/J;->a:Lfk/J;

    .line 6
    .line 7
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v3, 0x1

    .line 12
    aget-object v4, v0, v3

    .line 13
    .line 14
    invoke-static {v4}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    const/4 v5, 0x2

    .line 19
    aget-object v6, v0, v5

    .line 20
    .line 21
    invoke-static {v6}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    sget-object v7, Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;

    .line 26
    .line 27
    invoke-static {v7}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 28
    .line 29
    .line 30
    move-result-object v7

    .line 31
    const/4 v8, 0x4

    .line 32
    aget-object v9, v0, v8

    .line 33
    .line 34
    invoke-static {v9}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 35
    .line 36
    .line 37
    move-result-object v9

    .line 38
    sget-object v10, Lfk/o0;->a:Lfk/o0;

    .line 39
    .line 40
    invoke-static {v10}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 41
    .line 42
    .line 43
    move-result-object v10

    .line 44
    const/4 v11, 0x6

    .line 45
    aget-object v12, v0, v11

    .line 46
    .line 47
    invoke-static {v12}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 48
    .line 49
    .line 50
    move-result-object v12

    .line 51
    const/4 v13, 0x7

    .line 52
    aget-object v0, v0, v13

    .line 53
    .line 54
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    sget-object v14, Lfk/S;->a:Lfk/S;

    .line 59
    .line 60
    invoke-static {v14}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 61
    .line 62
    .line 63
    move-result-object v14

    .line 64
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    sget-object v15, Lfk/h;->a:Lfk/h;

    .line 69
    .line 70
    invoke-static {v15}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 71
    .line 72
    .line 73
    move-result-object v15

    .line 74
    sget-object v16, Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults$$serializer;

    .line 75
    .line 76
    invoke-static/range {v16 .. v16}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 77
    .line 78
    .line 79
    move-result-object v16

    .line 80
    sget-object v17, Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes$$serializer;

    .line 81
    .line 82
    invoke-static/range {v17 .. v17}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 83
    .line 84
    .line 85
    move-result-object v17

    .line 86
    move/from16 p0, v3

    .line 87
    .line 88
    const/16 v3, 0xd

    .line 89
    .line 90
    new-array v3, v3, [Lbk/c;

    .line 91
    .line 92
    const/16 v18, 0x0

    .line 93
    .line 94
    aput-object v2, v3, v18

    .line 95
    .line 96
    aput-object v4, v3, p0

    .line 97
    .line 98
    aput-object v6, v3, v5

    .line 99
    .line 100
    const/4 v2, 0x3

    .line 101
    aput-object v7, v3, v2

    .line 102
    .line 103
    aput-object v9, v3, v8

    .line 104
    .line 105
    const/4 v2, 0x5

    .line 106
    aput-object v10, v3, v2

    .line 107
    .line 108
    aput-object v12, v3, v11

    .line 109
    .line 110
    aput-object v0, v3, v13

    .line 111
    .line 112
    const/16 v0, 0x8

    .line 113
    .line 114
    aput-object v14, v3, v0

    .line 115
    .line 116
    const/16 v0, 0x9

    .line 117
    .line 118
    aput-object v1, v3, v0

    .line 119
    .line 120
    const/16 v0, 0xa

    .line 121
    .line 122
    aput-object v15, v3, v0

    .line 123
    .line 124
    const/16 v0, 0xb

    .line 125
    .line 126
    aput-object v16, v3, v0

    .line 127
    .line 128
    const/16 v0, 0xc

    .line 129
    .line 130
    aput-object v17, v3, v0

    .line 131
    .line 132
    return-object v3
.end method

.method public final deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    .locals 22

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$$serializer;->descriptor:Ldk/e;

    invoke-interface {v0, v1}, Lek/c;->e(Ldk/e;)Lek/a;

    move-result-object v0

    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->access$get$childSerializers$cp()[Lbk/c;

    move-result-object v2

    const/4 v5, 0x0

    move-object/from16 v17, v2

    move-object v3, v5

    move-object v4, v3

    move-object v6, v4

    move-object v7, v6

    move-object v8, v7

    move-object v9, v8

    move-object v10, v9

    move-object v11, v10

    move-object v12, v11

    move-object v13, v12

    move-object v14, v13

    move-object v15, v14

    const/16 p1, 0x1

    const/4 v2, 0x0

    const/16 v16, 0x1

    :goto_0
    if-eqz v16, :cond_0

    move-object/from16 v18, v8

    invoke-interface {v0, v1}, Lek/a;->v0(Ldk/e;)I

    move-result v8

    packed-switch v8, :pswitch_data_0

    new-instance v0, Lbk/k;

    invoke-direct {v0, v8}, Lbk/k;-><init>(I)V

    throw v0

    :pswitch_0
    sget-object v8, Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes$$serializer;

    move-object/from16 v19, v9

    const/16 v9, 0xc

    invoke-interface {v0, v1, v9, v8, v3}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;

    or-int/lit16 v2, v2, 0x1000

    :goto_1
    move-object/from16 v8, v18

    move-object/from16 v9, v19

    goto :goto_0

    :pswitch_1
    move-object/from16 v19, v9

    sget-object v8, Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults$$serializer;

    const/16 v9, 0xb

    invoke-interface {v0, v1, v9, v8, v4}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;

    or-int/lit16 v2, v2, 0x800

    goto :goto_1

    :pswitch_2
    move-object/from16 v19, v9

    sget-object v8, Lfk/h;->a:Lfk/h;

    const/16 v9, 0xa

    invoke-interface {v0, v1, v9, v8, v7}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Boolean;

    or-int/lit16 v2, v2, 0x400

    goto :goto_1

    :pswitch_3
    move-object/from16 v19, v9

    sget-object v8, Lfk/J;->a:Lfk/J;

    const/16 v9, 0x9

    invoke-interface {v0, v1, v9, v8, v6}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    or-int/lit16 v2, v2, 0x200

    goto :goto_1

    :pswitch_4
    move-object/from16 v19, v9

    sget-object v8, Lfk/S;->a:Lfk/S;

    const/16 v9, 0x8

    invoke-interface {v0, v1, v9, v8, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Long;

    or-int/lit16 v2, v2, 0x100

    goto :goto_1

    :pswitch_5
    move-object/from16 v19, v9

    const/4 v8, 0x7

    aget-object v9, v17, v8

    invoke-interface {v0, v1, v8, v9, v15}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    move-object v15, v8

    check-cast v15, [Lcom/apple/android/music/mediaapi/models/Error;

    or-int/lit16 v2, v2, 0x80

    goto :goto_1

    :pswitch_6
    move-object/from16 v19, v9

    const/4 v8, 0x6

    aget-object v9, v17, v8

    invoke-interface {v0, v1, v8, v9, v14}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    move-object v14, v8

    check-cast v14, Ljava/util/Map;

    or-int/lit8 v2, v2, 0x40

    goto :goto_1

    :pswitch_7
    move-object/from16 v19, v9

    sget-object v8, Lfk/o0;->a:Lfk/o0;

    const/4 v9, 0x5

    invoke-interface {v0, v1, v9, v8, v13}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    move-object v13, v8

    check-cast v13, Ljava/lang/String;

    or-int/lit8 v2, v2, 0x20

    goto :goto_1

    :pswitch_8
    move-object/from16 v19, v9

    const/4 v8, 0x4

    aget-object v9, v17, v8

    invoke-interface {v0, v1, v8, v9, v12}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    move-object v12, v8

    check-cast v12, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    or-int/lit8 v2, v2, 0x10

    goto :goto_1

    :pswitch_9
    move-object/from16 v19, v9

    sget-object v8, Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;

    const/4 v9, 0x3

    invoke-interface {v0, v1, v9, v8, v11}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    move-object v11, v8

    check-cast v11, Lcom/apple/android/music/mediaapi/models/internals/Meta;

    or-int/lit8 v2, v2, 0x8

    goto/16 :goto_1

    :pswitch_a
    move-object/from16 v19, v9

    const/4 v8, 0x2

    aget-object v9, v17, v8

    invoke-interface {v0, v1, v8, v9, v10}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    move-object v10, v8

    check-cast v10, Ljava/util/Set;

    or-int/lit8 v2, v2, 0x4

    goto/16 :goto_1

    :pswitch_b
    move-object/from16 v19, v9

    aget-object v8, v17, p1

    move/from16 v19, v2

    move-object v2, v9

    move/from16 v9, p1

    invoke-interface {v0, v1, v9, v8, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Set;

    or-int/lit8 v8, v19, 0x2

    move-object v9, v2

    move v2, v8

    move-object/from16 v8, v18

    goto/16 :goto_0

    :pswitch_c
    move/from16 v19, v2

    move-object v2, v9

    move/from16 v9, p1

    sget-object v8, Lfk/J;->a:Lfk/J;

    move-object/from16 v9, v18

    move-object/from16 v18, v2

    move-object v2, v9

    const/4 v9, 0x0

    invoke-interface {v0, v1, v9, v8, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Ljava/lang/Integer;

    or-int/lit8 v2, v19, 0x1

    move-object/from16 v9, v18

    :goto_2
    const/16 p1, 0x1

    goto/16 :goto_0

    :pswitch_d
    move/from16 v19, v2

    move-object/from16 v2, v18

    move-object/from16 v18, v9

    const/4 v9, 0x0

    move-object v8, v2

    move/from16 v16, v9

    move-object/from16 v9, v18

    move/from16 v2, v19

    goto :goto_2

    :cond_0
    move/from16 v19, v2

    move-object v2, v8

    move-object/from16 v18, v9

    invoke-interface {v0, v1}, Lek/a;->c(Ldk/e;)V

    move-object/from16 v17, v6

    new-instance v6, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    const/16 v21, 0x0

    move-object/from16 v20, v3

    move-object/from16 v16, v5

    move-object/from16 v18, v7

    move/from16 v7, v19

    move-object/from16 v19, v4

    invoke-direct/range {v6 .. v21}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;-><init>(ILjava/lang/Integer;Ljava/util/Set;Ljava/util/Set;Lcom/apple/android/music/mediaapi/models/internals/Meta;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;[Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;Lfk/k0;)V

    return-object v6

    nop

    :pswitch_data_0
    .packed-switch -0x1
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
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$$serializer;->deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    move-result-object p0

    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$$serializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$$serializer;->descriptor:Ldk/e;

    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    move-result-object p1

    invoke-static {p2, p1, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lek/b;Ldk/e;)V

    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    return-void
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$$serializer;->serialize(Lek/d;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V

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
