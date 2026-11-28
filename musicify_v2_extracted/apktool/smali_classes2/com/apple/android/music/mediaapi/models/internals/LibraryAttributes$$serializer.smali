.class public final synthetic Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "$serializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c7\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00100\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "com/apple/android/music/mediaapi/models/internals/LibraryAttributes.$serializer",
        "Lfk/C;",
        "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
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
.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.mediaapi.models.internals.LibraryAttributes"

    .line 11
    .line 12
    const/16 v3, 0xf

    .line 13
    .line 14
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 15
    .line 16
    .line 17
    const-string v0, "persistentId"

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 21
    .line 22
    .line 23
    const-string v0, "cloudId"

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 27
    .line 28
    .line 29
    const-string v0, "universalCloudId"

    .line 30
    .line 31
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 32
    .line 33
    .line 34
    const-string v0, "inMyLibrary"

    .line 35
    .line 36
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 37
    .line 38
    .line 39
    const-string v0, "isDownloaded"

    .line 40
    .line 41
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 42
    .line 43
    .line 44
    const-string v0, "fileSize"

    .line 45
    .line 46
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 47
    .line 48
    .line 49
    const-string v0, "likeState"

    .line 50
    .line 51
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 52
    .line 53
    .line 54
    const-string v0, "pinAction"

    .line 55
    .line 56
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 57
    .line 58
    .line 59
    const-string v0, "fetchableArtworkToken"

    .line 60
    .line 61
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 62
    .line 63
    .line 64
    const-string v0, "allArtworkTokens"

    .line 65
    .line 66
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 67
    .line 68
    .line 69
    const-string v0, "artworkVariants"

    .line 70
    .line 71
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 72
    .line 73
    .line 74
    const-string v0, "isPublic"

    .line 75
    .line 76
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 77
    .line 78
    .line 79
    const-string v0, "isSubscribed"

    .line 80
    .line 81
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 82
    .line 83
    .line 84
    const-string v0, "actionButtonState"

    .line 85
    .line 86
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 87
    .line 88
    .line 89
    const-string v0, "relevanceScore"

    .line 90
    .line 91
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 92
    .line 93
    .line 94
    sput-object v1, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;->descriptor:Ldk/e;

    .line 95
    .line 96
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
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lbk/c<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->access$get$childSerializers$cp()[Lbk/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 6
    .line 7
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/16 v3, 0x9

    .line 20
    .line 21
    aget-object p0, p0, v3

    .line 22
    .line 23
    sget-object v4, Lcom/apple/android/music/model/ArtworkVariantsInfo$$serializer;->INSTANCE:Lcom/apple/android/music/model/ArtworkVariantsInfo$$serializer;

    .line 24
    .line 25
    invoke-static {v4}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    const/16 v5, 0xf

    .line 30
    .line 31
    new-array v5, v5, [Lbk/c;

    .line 32
    .line 33
    sget-object v6, Lfk/S;->a:Lfk/S;

    .line 34
    .line 35
    const/4 v7, 0x0

    .line 36
    aput-object v6, v5, v7

    .line 37
    .line 38
    const/4 v7, 0x1

    .line 39
    aput-object v1, v5, v7

    .line 40
    .line 41
    const/4 v1, 0x2

    .line 42
    aput-object v2, v5, v1

    .line 43
    .line 44
    sget-object v1, Lfk/h;->a:Lfk/h;

    .line 45
    .line 46
    const/4 v2, 0x3

    .line 47
    aput-object v1, v5, v2

    .line 48
    .line 49
    const/4 v2, 0x4

    .line 50
    aput-object v1, v5, v2

    .line 51
    .line 52
    const/4 v2, 0x5

    .line 53
    aput-object v6, v5, v2

    .line 54
    .line 55
    sget-object v2, Lfk/J;->a:Lfk/J;

    .line 56
    .line 57
    const/4 v6, 0x6

    .line 58
    aput-object v2, v5, v6

    .line 59
    .line 60
    const/4 v6, 0x7

    .line 61
    aput-object v2, v5, v6

    .line 62
    .line 63
    const/16 v6, 0x8

    .line 64
    .line 65
    aput-object v0, v5, v6

    .line 66
    .line 67
    aput-object p0, v5, v3

    .line 68
    .line 69
    const/16 p0, 0xa

    .line 70
    .line 71
    aput-object v4, v5, p0

    .line 72
    .line 73
    const/16 p0, 0xb

    .line 74
    .line 75
    aput-object v1, v5, p0

    .line 76
    .line 77
    const/16 p0, 0xc

    .line 78
    .line 79
    aput-object v1, v5, p0

    .line 80
    .line 81
    const/16 p0, 0xd

    .line 82
    .line 83
    aput-object v2, v5, p0

    .line 84
    .line 85
    sget-object p0, Lfk/t;->a:Lfk/t;

    .line 86
    .line 87
    const/16 v0, 0xe

    .line 88
    .line 89
    aput-object p0, v5, v0

    .line 90
    .line 91
    return-object v5
.end method

.method public final deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;
    .locals 31

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;->descriptor:Ldk/e;

    invoke-interface {v0, v1}, Lek/c;->e(Ldk/e;)Lek/a;

    move-result-object v0

    invoke-static {}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->access$get$childSerializers$cp()[Lbk/c;

    move-result-object v2

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    const-wide/16 v6, 0x0

    const-wide/16 v8, 0x0

    move v11, v4

    move/from16 v16, v11

    move/from16 v17, v16

    move/from16 v20, v17

    move/from16 v21, v20

    move/from16 v25, v21

    move/from16 v26, v25

    move/from16 v27, v26

    move-object v14, v5

    move-object v15, v14

    move-wide v12, v6

    move-wide/from16 v18, v12

    move-wide/from16 v28, v8

    move v8, v3

    move-object v6, v15

    move-object v7, v6

    :goto_0
    if-eqz v8, :cond_0

    invoke-interface {v0, v1}, Lek/a;->v0(Ldk/e;)I

    move-result v9

    packed-switch v9, :pswitch_data_0

    new-instance v0, Lbk/k;

    invoke-direct {v0, v9}, Lbk/k;-><init>(I)V

    throw v0

    :pswitch_0
    const/16 v9, 0xe

    invoke-interface {v0, v1, v9}, Lek/a;->Q(Ldk/e;I)D

    move-result-wide v28

    or-int/lit16 v11, v11, 0x4000

    goto :goto_0

    :pswitch_1
    const/16 v9, 0xd

    invoke-interface {v0, v1, v9}, Lek/a;->C(Ldk/e;I)I

    move-result v27

    or-int/lit16 v11, v11, 0x2000

    goto :goto_0

    :pswitch_2
    const/16 v9, 0xc

    invoke-interface {v0, v1, v9}, Lek/a;->K(Ldk/e;I)Z

    move-result v26

    or-int/lit16 v11, v11, 0x1000

    goto :goto_0

    :pswitch_3
    const/16 v9, 0xb

    invoke-interface {v0, v1, v9}, Lek/a;->K(Ldk/e;I)Z

    move-result v25

    or-int/lit16 v11, v11, 0x800

    goto :goto_0

    :pswitch_4
    sget-object v9, Lcom/apple/android/music/model/ArtworkVariantsInfo$$serializer;->INSTANCE:Lcom/apple/android/music/model/ArtworkVariantsInfo$$serializer;

    const/16 v10, 0xa

    invoke-interface {v0, v1, v10, v9, v7}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/apple/android/music/model/ArtworkVariantsInfo;

    or-int/lit16 v11, v11, 0x400

    goto :goto_0

    :pswitch_5
    const/16 v9, 0x9

    aget-object v10, v2, v9

    invoke-interface {v0, v1, v9, v10, v6}, Lek/a;->i0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map;

    or-int/lit16 v11, v11, 0x200

    goto :goto_0

    :pswitch_6
    sget-object v9, Lfk/o0;->a:Lfk/o0;

    const/16 v10, 0x8

    invoke-interface {v0, v1, v10, v9, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    or-int/lit16 v11, v11, 0x100

    goto :goto_0

    :pswitch_7
    const/4 v9, 0x7

    invoke-interface {v0, v1, v9}, Lek/a;->C(Ldk/e;I)I

    move-result v21

    or-int/lit16 v11, v11, 0x80

    goto :goto_0

    :pswitch_8
    const/4 v9, 0x6

    invoke-interface {v0, v1, v9}, Lek/a;->C(Ldk/e;I)I

    move-result v20

    or-int/lit8 v11, v11, 0x40

    goto :goto_0

    :pswitch_9
    const/4 v9, 0x5

    invoke-interface {v0, v1, v9}, Lek/a;->C0(Ldk/e;I)J

    move-result-wide v18

    or-int/lit8 v11, v11, 0x20

    goto :goto_0

    :pswitch_a
    const/4 v9, 0x4

    invoke-interface {v0, v1, v9}, Lek/a;->K(Ldk/e;I)Z

    move-result v17

    or-int/lit8 v11, v11, 0x10

    goto :goto_0

    :pswitch_b
    const/4 v9, 0x3

    invoke-interface {v0, v1, v9}, Lek/a;->K(Ldk/e;I)Z

    move-result v16

    or-int/lit8 v11, v11, 0x8

    goto/16 :goto_0

    :pswitch_c
    sget-object v9, Lfk/o0;->a:Lfk/o0;

    const/4 v10, 0x2

    invoke-interface {v0, v1, v10, v9, v15}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    move-object v15, v9

    check-cast v15, Ljava/lang/String;

    or-int/lit8 v11, v11, 0x4

    goto/16 :goto_0

    :pswitch_d
    sget-object v9, Lfk/o0;->a:Lfk/o0;

    invoke-interface {v0, v1, v3, v9, v14}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    move-object v14, v9

    check-cast v14, Ljava/lang/String;

    or-int/lit8 v11, v11, 0x2

    goto/16 :goto_0

    :pswitch_e
    invoke-interface {v0, v1, v4}, Lek/a;->C0(Ldk/e;I)J

    move-result-wide v12

    or-int/lit8 v11, v11, 0x1

    goto/16 :goto_0

    :pswitch_f
    move v8, v4

    goto/16 :goto_0

    :cond_0
    invoke-interface {v0, v1}, Lek/a;->c(Ldk/e;)V

    new-instance v10, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    const/16 v30, 0x0

    move-object/from16 v22, v5

    move-object/from16 v23, v6

    move-object/from16 v24, v7

    invoke-direct/range {v10 .. v30}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;-><init>(IJLjava/lang/String;Ljava/lang/String;ZZJIILjava/lang/String;Ljava/util/Map;Lcom/apple/android/music/model/ArtworkVariantsInfo;ZZIDLfk/k0;)V

    return-object v10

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
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;->deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p0

    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;->descriptor:Ldk/e;

    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    move-result-object p1

    invoke-static {p2, p1, p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->write$Self(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Lek/b;Ldk/e;)V

    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    return-void
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;->serialize(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V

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
