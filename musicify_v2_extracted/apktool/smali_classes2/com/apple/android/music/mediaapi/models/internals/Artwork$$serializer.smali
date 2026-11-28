.class public final synthetic Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/models/internals/Artwork;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "$serializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c7\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00100\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "com/apple/android/music/mediaapi/models/internals/Artwork.$serializer",
        "Lfk/C;",
        "Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Artwork;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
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
.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.mediaapi.models.internals.Artwork"

    .line 11
    .line 12
    const/16 v3, 0xf

    .line 13
    .line 14
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 15
    .line 16
    .line 17
    const-string v0, "width"

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 21
    .line 22
    .line 23
    const-string v0, "height"

    .line 24
    .line 25
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    const-string v0, "url"

    .line 29
    .line 30
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 31
    .line 32
    .line 33
    const-string v0, "bgColor"

    .line 34
    .line 35
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    const-string v0, "textColor1"

    .line 39
    .line 40
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 41
    .line 42
    .line 43
    const-string v0, "textColor2"

    .line 44
    .line 45
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 46
    .line 47
    .line 48
    const-string v0, "textColor3"

    .line 49
    .line 50
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 51
    .line 52
    .line 53
    const-string v0, "textColor4"

    .line 54
    .line 55
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 56
    .line 57
    .line 58
    const-string v0, "imageTraits"

    .line 59
    .line 60
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 61
    .line 62
    .line 63
    const-string v0, "textGradient"

    .line 64
    .line 65
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 66
    .line 67
    .line 68
    const-string v0, "gradient"

    .line 69
    .line 70
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 71
    .line 72
    .line 73
    const-string v0, "darkFlavor"

    .line 74
    .line 75
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 76
    .line 77
    .line 78
    const-string v0, "lightFlavor"

    .line 79
    .line 80
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 81
    .line 82
    .line 83
    const-string v0, "hasP3"

    .line 84
    .line 85
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 86
    .line 87
    .line 88
    const-string v0, "recommendedCropCodes"

    .line 89
    .line 90
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 91
    .line 92
    .line 93
    sput-object v1, Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;->descriptor:Ldk/e;

    .line 94
    .line 95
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
    invoke-static {}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->access$get$childSerializers$cp()[Lbk/c;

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
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    sget-object v3, Lfk/o0;->a:Lfk/o0;

    .line 16
    .line 17
    invoke-static {v3}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-static {v3}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    invoke-static {v3}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    invoke-static {v3}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    invoke-static {v3}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 34
    .line 35
    .line 36
    move-result-object v8

    .line 37
    invoke-static {v3}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    const/16 v9, 0x8

    .line 42
    .line 43
    aget-object v10, v0, v9

    .line 44
    .line 45
    invoke-static {v10}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 46
    .line 47
    .line 48
    move-result-object v10

    .line 49
    const/16 v11, 0x9

    .line 50
    .line 51
    aget-object v12, v0, v11

    .line 52
    .line 53
    invoke-static {v12}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 54
    .line 55
    .line 56
    move-result-object v12

    .line 57
    sget-object v13, Lcom/apple/android/music/mediaapi/models/internals/Gradient$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Gradient$$serializer;

    .line 58
    .line 59
    invoke-static {v13}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 60
    .line 61
    .line 62
    move-result-object v13

    .line 63
    sget-object v14, Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;

    .line 64
    .line 65
    invoke-static {v14}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 66
    .line 67
    .line 68
    move-result-object v15

    .line 69
    invoke-static {v14}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 70
    .line 71
    .line 72
    move-result-object v14

    .line 73
    sget-object v16, Lfk/h;->a:Lfk/h;

    .line 74
    .line 75
    invoke-static/range {v16 .. v16}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 76
    .line 77
    .line 78
    move-result-object v16

    .line 79
    const/16 v17, 0xe

    .line 80
    .line 81
    aget-object v0, v0, v17

    .line 82
    .line 83
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    move/from16 p0, v9

    .line 88
    .line 89
    const/16 v9, 0xf

    .line 90
    .line 91
    new-array v9, v9, [Lbk/c;

    .line 92
    .line 93
    const/16 v18, 0x0

    .line 94
    .line 95
    aput-object v2, v9, v18

    .line 96
    .line 97
    const/4 v2, 0x1

    .line 98
    aput-object v1, v9, v2

    .line 99
    .line 100
    const/4 v1, 0x2

    .line 101
    aput-object v4, v9, v1

    .line 102
    .line 103
    const/4 v1, 0x3

    .line 104
    aput-object v5, v9, v1

    .line 105
    .line 106
    const/4 v1, 0x4

    .line 107
    aput-object v6, v9, v1

    .line 108
    .line 109
    const/4 v1, 0x5

    .line 110
    aput-object v7, v9, v1

    .line 111
    .line 112
    const/4 v1, 0x6

    .line 113
    aput-object v8, v9, v1

    .line 114
    .line 115
    const/4 v1, 0x7

    .line 116
    aput-object v3, v9, v1

    .line 117
    .line 118
    aput-object v10, v9, p0

    .line 119
    .line 120
    aput-object v12, v9, v11

    .line 121
    .line 122
    const/16 v1, 0xa

    .line 123
    .line 124
    aput-object v13, v9, v1

    .line 125
    .line 126
    const/16 v1, 0xb

    .line 127
    .line 128
    aput-object v15, v9, v1

    .line 129
    .line 130
    const/16 v1, 0xc

    .line 131
    .line 132
    aput-object v14, v9, v1

    .line 133
    .line 134
    const/16 v1, 0xd

    .line 135
    .line 136
    aput-object v16, v9, v1

    .line 137
    .line 138
    aput-object v0, v9, v17

    .line 139
    .line 140
    return-object v9
.end method

.method public final deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;
    .locals 24

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;->descriptor:Ldk/e;

    invoke-interface {v0, v1}, Lek/c;->e(Ldk/e;)Lek/a;

    move-result-object v0

    invoke-static {}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->access$get$childSerializers$cp()[Lbk/c;

    move-result-object v2

    const/4 v5, 0x0

    move-object/from16 v16, v2

    move-object v2, v5

    move-object v3, v2

    move-object v4, v3

    move-object v6, v4

    move-object v7, v6

    move-object v8, v7

    move-object v10, v8

    move-object v11, v10

    move-object v12, v11

    move-object v13, v12

    move-object v14, v13

    move-object v15, v14

    move-object/from16 v17, v15

    move-object/from16 v19, v17

    const/4 v9, 0x0

    const/16 v18, 0x1

    :goto_0
    if-eqz v18, :cond_0

    move-object/from16 v20, v10

    invoke-interface {v0, v1}, Lek/a;->v0(Ldk/e;)I

    move-result v10

    packed-switch v10, :pswitch_data_0

    new-instance v0, Lbk/k;

    invoke-direct {v0, v10}, Lbk/k;-><init>(I)V

    throw v0

    :pswitch_0
    const/16 v10, 0xe

    move-object/from16 v21, v11

    aget-object v11, v16, v10

    invoke-interface {v0, v1, v10, v11, v8}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, [Ljava/lang/String;

    or-int/lit16 v9, v9, 0x4000

    :goto_1
    move-object/from16 v10, v20

    move-object/from16 v11, v21

    goto :goto_0

    :pswitch_1
    move-object/from16 v21, v11

    sget-object v10, Lfk/h;->a:Lfk/h;

    const/16 v11, 0xd

    invoke-interface {v0, v1, v11, v10, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    or-int/lit16 v9, v9, 0x2000

    goto :goto_1

    :pswitch_2
    move-object/from16 v21, v11

    sget-object v10, Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;

    const/16 v11, 0xc

    invoke-interface {v0, v1, v11, v10, v3}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    or-int/lit16 v9, v9, 0x1000

    goto :goto_1

    :pswitch_3
    move-object/from16 v21, v11

    sget-object v10, Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;

    const/16 v11, 0xb

    invoke-interface {v0, v1, v11, v10, v4}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    or-int/lit16 v9, v9, 0x800

    goto :goto_1

    :pswitch_4
    move-object/from16 v21, v11

    sget-object v10, Lcom/apple/android/music/mediaapi/models/internals/Gradient$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Gradient$$serializer;

    const/16 v11, 0xa

    invoke-interface {v0, v1, v11, v10, v7}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    or-int/lit16 v9, v9, 0x400

    goto :goto_1

    :pswitch_5
    move-object/from16 v21, v11

    const/16 v10, 0x9

    aget-object v11, v16, v10

    invoke-interface {v0, v1, v10, v11, v6}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, [Ljava/lang/String;

    or-int/lit16 v9, v9, 0x200

    goto :goto_1

    :pswitch_6
    move-object/from16 v21, v11

    const/16 v10, 0x8

    aget-object v11, v16, v10

    invoke-interface {v0, v1, v10, v11, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, [Ljava/lang/String;

    or-int/lit16 v9, v9, 0x100

    goto :goto_1

    :pswitch_7
    move-object/from16 v21, v11

    sget-object v10, Lfk/o0;->a:Lfk/o0;

    const/4 v11, 0x7

    invoke-interface {v0, v1, v11, v10, v15}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    move-object v15, v10

    check-cast v15, Ljava/lang/String;

    or-int/lit16 v9, v9, 0x80

    goto :goto_1

    :pswitch_8
    move-object/from16 v21, v11

    sget-object v10, Lfk/o0;->a:Lfk/o0;

    const/4 v11, 0x6

    invoke-interface {v0, v1, v11, v10, v14}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    move-object v14, v10

    check-cast v14, Ljava/lang/String;

    or-int/lit8 v9, v9, 0x40

    goto :goto_1

    :pswitch_9
    move-object/from16 v21, v11

    sget-object v10, Lfk/o0;->a:Lfk/o0;

    const/4 v11, 0x5

    invoke-interface {v0, v1, v11, v10, v13}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    move-object v13, v10

    check-cast v13, Ljava/lang/String;

    or-int/lit8 v9, v9, 0x20

    goto/16 :goto_1

    :pswitch_a
    move-object/from16 v21, v11

    sget-object v10, Lfk/o0;->a:Lfk/o0;

    const/4 v11, 0x4

    invoke-interface {v0, v1, v11, v10, v12}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    move-object v12, v10

    check-cast v12, Ljava/lang/String;

    or-int/lit8 v9, v9, 0x10

    goto/16 :goto_1

    :pswitch_b
    move-object/from16 v21, v11

    sget-object v10, Lfk/o0;->a:Lfk/o0;

    const/4 v11, 0x3

    move-object/from16 v22, v2

    move-object/from16 v2, v21

    invoke-interface {v0, v1, v11, v10, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v11, v2

    check-cast v11, Ljava/lang/String;

    or-int/lit8 v9, v9, 0x8

    move-object/from16 v10, v20

    :goto_2
    move-object/from16 v2, v22

    goto/16 :goto_0

    :pswitch_c
    move-object/from16 v22, v2

    move-object v2, v11

    sget-object v10, Lfk/o0;->a:Lfk/o0;

    const/4 v11, 0x2

    move-object/from16 v21, v2

    move-object/from16 v2, v20

    invoke-interface {v0, v1, v11, v10, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v10, v2

    check-cast v10, Ljava/lang/String;

    or-int/lit8 v9, v9, 0x4

    :goto_3
    move-object/from16 v11, v21

    goto :goto_2

    :pswitch_d
    move-object/from16 v22, v2

    move-object/from16 v21, v11

    move-object/from16 v2, v20

    sget-object v10, Lfk/J;->a:Lfk/J;

    move/from16 v11, v18

    move-object/from16 v18, v7

    move v7, v9

    move-object/from16 v9, v19

    move/from16 v19, v11

    const/4 v11, 0x1

    invoke-interface {v0, v1, v11, v10, v9}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    or-int/lit8 v7, v7, 0x2

    move-object v10, v9

    move v9, v7

    move-object/from16 v7, v18

    move/from16 v18, v19

    move-object/from16 v19, v10

    move-object v10, v2

    goto :goto_3

    :pswitch_e
    move/from16 v21, v18

    move-object/from16 v18, v7

    move v7, v9

    move-object/from16 v9, v19

    move/from16 v19, v21

    move-object/from16 v22, v2

    move-object/from16 v21, v11

    move-object/from16 v2, v20

    const/4 v11, 0x1

    sget-object v10, Lfk/J;->a:Lfk/J;

    move-object/from16 v11, v22

    move-object/from16 v22, v8

    move-object/from16 v8, v17

    move-object/from16 v17, v21

    move-object/from16 v21, v11

    const/4 v11, 0x0

    invoke-interface {v0, v1, v11, v10, v8}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Integer;

    or-int/lit8 v7, v7, 0x1

    move-object v10, v9

    move v9, v7

    move-object/from16 v7, v18

    move/from16 v18, v19

    move-object/from16 v19, v10

    move-object v10, v2

    move-object/from16 v11, v17

    move-object/from16 v2, v21

    :goto_4
    move-object/from16 v17, v8

    move-object/from16 v8, v22

    goto/16 :goto_0

    :pswitch_f
    move-object/from16 v21, v2

    move-object/from16 v18, v7

    move-object/from16 v22, v8

    move v7, v9

    move-object/from16 v8, v17

    move-object/from16 v9, v19

    move-object/from16 v2, v20

    move-object/from16 v17, v11

    const/4 v11, 0x0

    move-object v10, v2

    move-object/from16 v2, v21

    move v9, v7

    move-object/from16 v7, v18

    move/from16 v18, v11

    move-object/from16 v11, v17

    goto :goto_4

    :cond_0
    move-object/from16 v21, v2

    move-object/from16 v18, v7

    move-object/from16 v22, v8

    move v7, v9

    move-object v2, v10

    move-object/from16 v8, v17

    move-object/from16 v9, v19

    move-object/from16 v17, v11

    invoke-interface {v0, v1}, Lek/a;->c(Ldk/e;)V

    move-object/from16 v17, v6

    new-instance v6, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    const/16 v23, 0x0

    move-object/from16 v20, v3

    move-object/from16 v19, v4

    move-object/from16 v16, v5

    invoke-direct/range {v6 .. v23}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;-><init>(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;Lfk/k0;)V

    return-object v6

    nop

    :pswitch_data_0
    .packed-switch -0x1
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
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;->deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    move-result-object p0

    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Artwork;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;->descriptor:Ldk/e;

    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    move-result-object p1

    invoke-static {p2, p1, p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lek/b;Ldk/e;)V

    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    return-void
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;->serialize(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Artwork;)V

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
