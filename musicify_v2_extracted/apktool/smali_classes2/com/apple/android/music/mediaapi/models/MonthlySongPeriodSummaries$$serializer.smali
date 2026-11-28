.class public final synthetic Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries$$serializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "$serializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c7\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00100\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "com/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries.$serializer",
        "Lfk/C;",
        "Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries;",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries;",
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
.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries$$serializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries$$serializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries$$serializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries$$serializer;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.mediaapi.models.MonthlySongPeriodSummaries"

    .line 11
    .line 12
    const/16 v3, 0xe

    .line 13
    .line 14
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 15
    .line 16
    .line 17
    const-string v0, "id"

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 21
    .line 22
    .line 23
    const-string v0, "type"

    .line 24
    .line 25
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    const-string v0, "href"

    .line 29
    .line 30
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 31
    .line 32
    .line 33
    const-string v0, "next"

    .line 34
    .line 35
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    const-string v0, "attributes"

    .line 39
    .line 40
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 41
    .line 42
    .line 43
    const-string v0, "relationships"

    .line 44
    .line 45
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 46
    .line 47
    .line 48
    const-string v0, "views"

    .line 49
    .line 50
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 51
    .line 52
    .line 53
    const-string v0, "meta"

    .line 54
    .line 55
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 56
    .line 57
    .line 58
    const-string v0, "libraryAttributes"

    .line 59
    .line 60
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 61
    .line 62
    .line 63
    const-string v0, "continuousPlayback"

    .line 64
    .line 65
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 66
    .line 67
    .line 68
    const-string v0, "isFromLibrary"

    .line 69
    .line 70
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 71
    .line 72
    .line 73
    const-string v0, "searchPrefix"

    .line 74
    .line 75
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 76
    .line 77
    .line 78
    const-string v0, "associatedMonth"

    .line 79
    .line 80
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 81
    .line 82
    .line 83
    const-string v0, "keyToUnwrapEntity"

    .line 84
    .line 85
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 86
    .line 87
    .line 88
    sput-object v1, Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries$$serializer;->descriptor:Ldk/e;

    .line 89
    .line 90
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
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lbk/c<",
            "*>;"
        }
    .end annotation

    .line 1
    sget-object p0, Lfk/o0;->a:Lfk/o0;

    .line 2
    .line 3
    invoke-static {p0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {p0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-static {p0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    sget-object v4, Lcom/apple/android/music/mediaapi/models/internals/Attributes$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Attributes$$serializer;

    .line 20
    .line 21
    invoke-static {v4}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    sget-object v5, Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;

    .line 26
    .line 27
    invoke-static {v5}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    invoke-static {v5}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    sget-object v7, Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;

    .line 36
    .line 37
    invoke-static {v7}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    sget-object v8, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;

    .line 42
    .line 43
    invoke-static {v8}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 44
    .line 45
    .line 46
    move-result-object v8

    .line 47
    sget-object v9, Lfk/h;->a:Lfk/h;

    .line 48
    .line 49
    invoke-static {v9}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 50
    .line 51
    .line 52
    move-result-object v10

    .line 53
    invoke-static {v9}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 54
    .line 55
    .line 56
    move-result-object v9

    .line 57
    invoke-static {p0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 58
    .line 59
    .line 60
    move-result-object v11

    .line 61
    sget-object v12, Lfk/J;->a:Lfk/J;

    .line 62
    .line 63
    invoke-static {v12}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 64
    .line 65
    .line 66
    move-result-object v12

    .line 67
    invoke-static {p0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    const/16 v13, 0xe

    .line 72
    .line 73
    new-array v13, v13, [Lbk/c;

    .line 74
    .line 75
    const/4 v14, 0x0

    .line 76
    aput-object v0, v13, v14

    .line 77
    .line 78
    const/4 v0, 0x1

    .line 79
    aput-object v1, v13, v0

    .line 80
    .line 81
    const/4 v0, 0x2

    .line 82
    aput-object v2, v13, v0

    .line 83
    .line 84
    const/4 v0, 0x3

    .line 85
    aput-object v3, v13, v0

    .line 86
    .line 87
    const/4 v0, 0x4

    .line 88
    aput-object v4, v13, v0

    .line 89
    .line 90
    const/4 v0, 0x5

    .line 91
    aput-object v6, v13, v0

    .line 92
    .line 93
    const/4 v0, 0x6

    .line 94
    aput-object v5, v13, v0

    .line 95
    .line 96
    const/4 v0, 0x7

    .line 97
    aput-object v7, v13, v0

    .line 98
    .line 99
    const/16 v0, 0x8

    .line 100
    .line 101
    aput-object v8, v13, v0

    .line 102
    .line 103
    const/16 v0, 0x9

    .line 104
    .line 105
    aput-object v10, v13, v0

    .line 106
    .line 107
    const/16 v0, 0xa

    .line 108
    .line 109
    aput-object v9, v13, v0

    .line 110
    .line 111
    const/16 v0, 0xb

    .line 112
    .line 113
    aput-object v11, v13, v0

    .line 114
    .line 115
    const/16 v0, 0xc

    .line 116
    .line 117
    aput-object v12, v13, v0

    .line 118
    .line 119
    const/16 v0, 0xd

    .line 120
    .line 121
    aput-object p0, v13, v0

    .line 122
    .line 123
    return-object v13
.end method

.method public final deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries;
    .locals 22

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries$$serializer;->descriptor:Ldk/e;

    invoke-interface {v0, v1}, Lek/c;->e(Ldk/e;)Lek/a;

    move-result-object v0

    const/4 v4, 0x0

    move-object v2, v4

    move-object v3, v2

    move-object v5, v3

    move-object v6, v5

    move-object v8, v6

    move-object v9, v8

    move-object v10, v9

    move-object v11, v10

    move-object v12, v11

    move-object v13, v12

    move-object v14, v13

    move-object v15, v14

    move-object/from16 v17, v15

    const/4 v7, 0x0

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
    sget-object v8, Lfk/o0;->a:Lfk/o0;

    move-object/from16 v19, v9

    const/16 v9, 0xd

    invoke-interface {v0, v1, v9, v8, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    or-int/lit16 v7, v7, 0x2000

    :goto_1
    move-object/from16 v8, v18

    move-object/from16 v9, v19

    goto :goto_0

    :pswitch_1
    move-object/from16 v19, v9

    sget-object v8, Lfk/J;->a:Lfk/J;

    const/16 v9, 0xc

    invoke-interface {v0, v1, v9, v8, v3}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    or-int/lit16 v7, v7, 0x1000

    goto :goto_1

    :pswitch_2
    move-object/from16 v19, v9

    sget-object v8, Lfk/o0;->a:Lfk/o0;

    const/16 v9, 0xb

    invoke-interface {v0, v1, v9, v8, v6}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    or-int/lit16 v7, v7, 0x800

    goto :goto_1

    :pswitch_3
    move-object/from16 v19, v9

    sget-object v8, Lfk/h;->a:Lfk/h;

    const/16 v9, 0xa

    invoke-interface {v0, v1, v9, v8, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    or-int/lit16 v7, v7, 0x400

    goto :goto_1

    :pswitch_4
    move-object/from16 v19, v9

    sget-object v8, Lfk/h;->a:Lfk/h;

    const/16 v9, 0x9

    invoke-interface {v0, v1, v9, v8, v4}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    or-int/lit16 v7, v7, 0x200

    goto :goto_1

    :pswitch_5
    move-object/from16 v19, v9

    sget-object v8, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;

    const/16 v9, 0x8

    invoke-interface {v0, v1, v9, v8, v15}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    move-object v15, v8

    check-cast v15, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    or-int/lit16 v7, v7, 0x100

    goto :goto_1

    :pswitch_6
    move-object/from16 v19, v9

    sget-object v8, Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;

    const/4 v9, 0x7

    invoke-interface {v0, v1, v9, v8, v14}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    move-object v14, v8

    check-cast v14, Lcom/apple/android/music/mediaapi/models/internals/Meta;

    or-int/lit16 v7, v7, 0x80

    goto :goto_1

    :pswitch_7
    move-object/from16 v19, v9

    sget-object v8, Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;

    const/4 v9, 0x6

    invoke-interface {v0, v1, v9, v8, v13}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    move-object v13, v8

    check-cast v13, Ljava/util/Map;

    or-int/lit8 v7, v7, 0x40

    goto :goto_1

    :pswitch_8
    move-object/from16 v19, v9

    sget-object v8, Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;

    const/4 v9, 0x5

    invoke-interface {v0, v1, v9, v8, v12}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    move-object v12, v8

    check-cast v12, Ljava/util/Map;

    or-int/lit8 v7, v7, 0x20

    goto :goto_1

    :pswitch_9
    move-object/from16 v19, v9

    sget-object v8, Lcom/apple/android/music/mediaapi/models/internals/Attributes$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Attributes$$serializer;

    const/4 v9, 0x4

    invoke-interface {v0, v1, v9, v8, v11}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    move-object v11, v8

    check-cast v11, Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    or-int/lit8 v7, v7, 0x10

    goto/16 :goto_1

    :pswitch_a
    move-object/from16 v19, v9

    sget-object v8, Lfk/o0;->a:Lfk/o0;

    const/4 v9, 0x3

    invoke-interface {v0, v1, v9, v8, v10}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    move-object v10, v8

    check-cast v10, Ljava/lang/String;

    or-int/lit8 v7, v7, 0x8

    goto/16 :goto_1

    :pswitch_b
    move-object/from16 v19, v9

    sget-object v8, Lfk/o0;->a:Lfk/o0;

    const/4 v9, 0x2

    move-object/from16 v20, v2

    move-object/from16 v2, v19

    invoke-interface {v0, v1, v9, v8, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v9, v2

    check-cast v9, Ljava/lang/String;

    or-int/lit8 v7, v7, 0x4

    move-object/from16 v8, v18

    :goto_2
    move-object/from16 v2, v20

    goto/16 :goto_0

    :pswitch_c
    move-object/from16 v20, v2

    move-object v2, v9

    sget-object v8, Lfk/o0;->a:Lfk/o0;

    move-object/from16 v19, v2

    move-object/from16 v2, v18

    const/4 v9, 0x1

    invoke-interface {v0, v1, v9, v8, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Ljava/lang/String;

    or-int/lit8 v7, v7, 0x2

    :goto_3
    move-object/from16 v9, v19

    goto :goto_2

    :pswitch_d
    move-object/from16 v20, v2

    move-object/from16 v19, v9

    move-object/from16 v2, v18

    const/4 v9, 0x1

    sget-object v8, Lfk/o0;->a:Lfk/o0;

    move-object/from16 v18, v6

    move v6, v7

    move-object/from16 v7, v17

    const/4 v9, 0x0

    invoke-interface {v0, v1, v9, v8, v7}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    move-object/from16 v17, v7

    check-cast v17, Ljava/lang/String;

    or-int/lit8 v7, v6, 0x1

    move-object v8, v2

    move-object/from16 v6, v18

    goto :goto_3

    :pswitch_e
    move-object/from16 v20, v2

    move-object/from16 v19, v9

    move-object/from16 v2, v18

    const/4 v9, 0x0

    move-object/from16 v18, v6

    move v6, v7

    move-object/from16 v7, v17

    move-object v8, v2

    move/from16 v16, v9

    move-object/from16 v9, v19

    move-object/from16 v2, v20

    move v7, v6

    move-object/from16 v6, v18

    goto/16 :goto_0

    :cond_0
    move-object/from16 v20, v2

    move-object/from16 v18, v6

    move v6, v7

    move-object v2, v8

    move-object/from16 v19, v9

    move-object/from16 v7, v17

    invoke-interface {v0, v1}, Lek/a;->c(Ldk/e;)V

    move-object/from16 v17, v5

    new-instance v5, Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries;

    const/16 v21, 0x0

    move-object/from16 v16, v4

    move-object/from16 v19, v3

    invoke-direct/range {v5 .. v21}, Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lfk/k0;)V

    return-object v5

    :pswitch_data_0
    .packed-switch -0x1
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
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries$$serializer;->deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries;

    move-result-object p0

    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries$$serializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries$$serializer;->descriptor:Ldk/e;

    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    move-result-object p1

    invoke-static {p2, p1, p0}, Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries;->write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries;Lek/b;Ldk/e;)V

    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    return-void
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries$$serializer;->serialize(Lek/d;Lcom/apple/android/music/mediaapi/models/MonthlySongPeriodSummaries;)V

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
