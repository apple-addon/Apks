.class public final synthetic Lcom/apple/android/music/model/notifications/PUPayload$$serializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/model/notifications/PUPayload;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "$serializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/android/music/model/notifications/PUPayload;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c7\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00100\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "com/apple/android/music/model/notifications/PUPayload.$serializer",
        "Lfk/C;",
        "Lcom/apple/android/music/model/notifications/PUPayload;",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/model/notifications/PUPayload;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/model/notifications/PUPayload;",
        "",
        "Lbk/c;",
        "childSerializers",
        "()[Lbk/c;",
        "Ldk/e;",
        "descriptor",
        "Ldk/e;",
        "getDescriptor",
        "()Ldk/e;",
        "SV_DataModel_release"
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
.field public static final INSTANCE:Lcom/apple/android/music/model/notifications/PUPayload$$serializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/model/notifications/PUPayload$$serializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/model/notifications/PUPayload$$serializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/model/notifications/PUPayload$$serializer;->INSTANCE:Lcom/apple/android/music/model/notifications/PUPayload$$serializer;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.model.notifications.PUPayload"

    .line 11
    .line 12
    const/16 v3, 0xd

    .line 13
    .line 14
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 15
    .line 16
    .line 17
    const-string v0, "version"

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 21
    .line 22
    .line 23
    const-string v0, "category"

    .line 24
    .line 25
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    const-string v0, "title"

    .line 29
    .line 30
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 31
    .line 32
    .line 33
    const-string v0, "text"

    .line 34
    .line 35
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    const-string v0, "artworkUrl"

    .line 39
    .line 40
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 41
    .line 42
    .line 43
    const-string v0, "metrics"

    .line 44
    .line 45
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 46
    .line 47
    .line 48
    const-string v0, "isExplicit"

    .line 49
    .line 50
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 51
    .line 52
    .line 53
    const-string v0, "buttons"

    .line 54
    .line 55
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 56
    .line 57
    .line 58
    const-string v0, "additionalProperties"

    .line 59
    .line 60
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 61
    .line 62
    .line 63
    const-string v0, "notAfter"

    .line 64
    .line 65
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 66
    .line 67
    .line 68
    const-string v0, "payloadType"

    .line 69
    .line 70
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 71
    .line 72
    .line 73
    const-string v0, "shouldInvokePriceChangeFlow"

    .line 74
    .line 75
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 76
    .line 77
    .line 78
    const-string v0, "priceChangeSkuId"

    .line 79
    .line 80
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 81
    .line 82
    .line 83
    sput-object v1, Lcom/apple/android/music/model/notifications/PUPayload$$serializer;->descriptor:Ldk/e;

    .line 84
    .line 85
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
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lbk/c<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/music/model/notifications/PUPayload;->access$get$childSerializers$cp()[Lbk/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    aget-object v2, v0, v1

    .line 7
    .line 8
    invoke-static {v2}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    sget-object v3, Lfk/o0;->a:Lfk/o0;

    .line 13
    .line 14
    invoke-static {v3}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    invoke-static {v3}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    invoke-static {v3}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    sget-object v7, Lgk/n;->a:Lgk/n;

    .line 27
    .line 28
    invoke-static {v7}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 29
    .line 30
    .line 31
    move-result-object v7

    .line 32
    const/4 v8, 0x7

    .line 33
    aget-object v9, v0, v8

    .line 34
    .line 35
    invoke-static {v9}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 36
    .line 37
    .line 38
    move-result-object v9

    .line 39
    const/16 v10, 0x8

    .line 40
    .line 41
    aget-object v11, v0, v10

    .line 42
    .line 43
    invoke-static {v11}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 44
    .line 45
    .line 46
    move-result-object v11

    .line 47
    invoke-static {v3}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 48
    .line 49
    .line 50
    move-result-object v12

    .line 51
    const/16 v13, 0xa

    .line 52
    .line 53
    aget-object v0, v0, v13

    .line 54
    .line 55
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-static {v3}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 60
    .line 61
    .line 62
    move-result-object v14

    .line 63
    invoke-static {v3}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    const/16 v15, 0xd

    .line 68
    .line 69
    new-array v15, v15, [Lbk/c;

    .line 70
    .line 71
    sget-object v16, Lfk/J;->a:Lfk/J;

    .line 72
    .line 73
    const/16 v17, 0x0

    .line 74
    .line 75
    aput-object v16, v15, v17

    .line 76
    .line 77
    aput-object v2, v15, v1

    .line 78
    .line 79
    const/4 v1, 0x2

    .line 80
    aput-object v4, v15, v1

    .line 81
    .line 82
    const/4 v1, 0x3

    .line 83
    aput-object v5, v15, v1

    .line 84
    .line 85
    const/4 v1, 0x4

    .line 86
    aput-object v6, v15, v1

    .line 87
    .line 88
    const/4 v1, 0x5

    .line 89
    aput-object v7, v15, v1

    .line 90
    .line 91
    sget-object v1, Lfk/h;->a:Lfk/h;

    .line 92
    .line 93
    const/4 v2, 0x6

    .line 94
    aput-object v1, v15, v2

    .line 95
    .line 96
    aput-object v9, v15, v8

    .line 97
    .line 98
    aput-object v11, v15, v10

    .line 99
    .line 100
    const/16 v1, 0x9

    .line 101
    .line 102
    aput-object v12, v15, v1

    .line 103
    .line 104
    aput-object v0, v15, v13

    .line 105
    .line 106
    const/16 v0, 0xb

    .line 107
    .line 108
    aput-object v14, v15, v0

    .line 109
    .line 110
    const/16 v0, 0xc

    .line 111
    .line 112
    aput-object v3, v15, v0

    .line 113
    .line 114
    return-object v15
.end method

.method public final deserialize(Lek/c;)Lcom/apple/android/music/model/notifications/PUPayload;
    .locals 22

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Lcom/apple/android/music/model/notifications/PUPayload$$serializer;->descriptor:Ldk/e;

    invoke-interface {v0, v1}, Lek/c;->e(Ldk/e;)Lek/a;

    move-result-object v0

    invoke-static {}, Lcom/apple/android/music/model/notifications/PUPayload;->access$get$childSerializers$cp()[Lbk/c;

    move-result-object v2

    const/4 v5, 0x0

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

    const/4 v4, 0x0

    const/16 v16, 0x1

    const/16 v17, 0x0

    const/16 v18, 0x0

    :goto_0
    if-eqz v16, :cond_0

    const/16 p1, 0x1

    invoke-interface {v0, v1}, Lek/a;->v0(Ldk/e;)I

    move-result v3

    packed-switch v3, :pswitch_data_0

    new-instance v0, Lbk/k;

    invoke-direct {v0, v3}, Lbk/k;-><init>(I)V

    throw v0

    :pswitch_0
    sget-object v3, Lfk/o0;->a:Lfk/o0;

    move-object/from16 v19, v2

    const/16 v2, 0xc

    invoke-interface {v0, v1, v2, v3, v14}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v14, v2

    check-cast v14, Ljava/lang/String;

    or-int/lit16 v4, v4, 0x1000

    :goto_1
    move-object/from16 v2, v19

    goto :goto_0

    :pswitch_1
    move-object/from16 v19, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/16 v3, 0xb

    invoke-interface {v0, v1, v3, v2, v8}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Ljava/lang/String;

    or-int/lit16 v4, v4, 0x800

    goto :goto_1

    :pswitch_2
    move-object/from16 v19, v2

    const/16 v2, 0xa

    aget-object v3, v19, v2

    invoke-interface {v0, v1, v2, v3, v7}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v7, v2

    check-cast v7, Lcom/apple/android/music/model/notifications/Payload$PayloadType;

    or-int/lit16 v4, v4, 0x400

    goto :goto_1

    :pswitch_3
    move-object/from16 v19, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/16 v3, 0x9

    invoke-interface {v0, v1, v3, v2, v6}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v6, v2

    check-cast v6, Ljava/lang/String;

    or-int/lit16 v4, v4, 0x200

    goto :goto_1

    :pswitch_4
    move-object/from16 v19, v2

    const/16 v2, 0x8

    aget-object v3, v19, v2

    invoke-interface {v0, v1, v2, v3, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Ljava/util/HashMap;

    or-int/lit16 v4, v4, 0x100

    goto :goto_1

    :pswitch_5
    move-object/from16 v19, v2

    const/4 v2, 0x7

    aget-object v3, v19, v2

    invoke-interface {v0, v1, v2, v3, v15}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v15, v2

    check-cast v15, Ljava/util/List;

    or-int/lit16 v4, v4, 0x80

    goto :goto_1

    :pswitch_6
    move-object/from16 v19, v2

    const/4 v2, 0x6

    invoke-interface {v0, v1, v2}, Lek/a;->K(Ldk/e;I)Z

    move-result v18

    or-int/lit8 v4, v4, 0x40

    goto :goto_1

    :pswitch_7
    move-object/from16 v19, v2

    sget-object v2, Lgk/n;->a:Lgk/n;

    const/4 v3, 0x5

    invoke-interface {v0, v1, v3, v2, v13}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v13, v2

    check-cast v13, Lgk/l;

    or-int/lit8 v4, v4, 0x20

    goto :goto_1

    :pswitch_8
    move-object/from16 v19, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x4

    invoke-interface {v0, v1, v3, v2, v12}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v12, v2

    check-cast v12, Ljava/lang/String;

    or-int/lit8 v4, v4, 0x10

    goto :goto_1

    :pswitch_9
    move-object/from16 v19, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x3

    invoke-interface {v0, v1, v3, v2, v11}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v11, v2

    check-cast v11, Ljava/lang/String;

    or-int/lit8 v4, v4, 0x8

    goto/16 :goto_1

    :pswitch_a
    move-object/from16 v19, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x2

    invoke-interface {v0, v1, v3, v2, v10}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v10, v2

    check-cast v10, Ljava/lang/String;

    or-int/lit8 v4, v4, 0x4

    goto/16 :goto_1

    :pswitch_b
    move-object/from16 v19, v2

    aget-object v2, v19, p1

    move/from16 v3, p1

    invoke-interface {v0, v1, v3, v2, v9}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v9, v2

    check-cast v9, Lcom/apple/android/music/model/notifications/Payload$NotificationType;

    or-int/lit8 v4, v4, 0x2

    goto/16 :goto_1

    :pswitch_c
    move/from16 v3, p1

    move-object/from16 v19, v2

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Lek/a;->C(Ldk/e;I)I

    move-result v17

    or-int/lit8 v4, v4, 0x1

    goto/16 :goto_1

    :pswitch_d
    move-object/from16 v19, v2

    const/4 v2, 0x0

    move/from16 v16, v2

    goto/16 :goto_1

    :cond_0
    invoke-interface {v0, v1}, Lek/a;->c(Ldk/e;)V

    move-object/from16 v19, v8

    move/from16 v8, v17

    move-object/from16 v17, v6

    new-instance v6, Lcom/apple/android/music/model/notifications/PUPayload;

    const/16 v21, 0x0

    move-object/from16 v16, v5

    move-object/from16 v20, v14

    move/from16 v14, v18

    move-object/from16 v18, v7

    move v7, v4

    invoke-direct/range {v6 .. v21}, Lcom/apple/android/music/model/notifications/PUPayload;-><init>(IILcom/apple/android/music/model/notifications/Payload$NotificationType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgk/l;ZLjava/util/List;Ljava/util/HashMap;Ljava/lang/String;Lcom/apple/android/music/model/notifications/Payload$PayloadType;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V

    return-object v6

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
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/notifications/PUPayload$$serializer;->deserialize(Lek/c;)Lcom/apple/android/music/model/notifications/PUPayload;

    move-result-object p0

    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/model/notifications/PUPayload$$serializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Lcom/apple/android/music/model/notifications/PUPayload;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/android/music/model/notifications/PUPayload$$serializer;->descriptor:Ldk/e;

    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    move-result-object p1

    invoke-static {p2, p1, p0}, Lcom/apple/android/music/model/notifications/PUPayload;->write$Self$SV_DataModel_release(Lcom/apple/android/music/model/notifications/PUPayload;Lek/b;Ldk/e;)V

    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    return-void
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/apple/android/music/model/notifications/PUPayload;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/model/notifications/PUPayload$$serializer;->serialize(Lek/d;Lcom/apple/android/music/model/notifications/PUPayload;)V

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
