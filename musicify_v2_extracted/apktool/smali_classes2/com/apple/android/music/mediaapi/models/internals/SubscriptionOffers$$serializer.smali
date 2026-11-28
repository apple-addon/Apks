.class public final synthetic Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$$serializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "$serializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c7\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00100\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "com/apple/android/music/mediaapi/models/internals/SubscriptionOffers.$serializer",
        "Lfk/C;",
        "Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;",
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
.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$$serializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$$serializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$$serializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$$serializer;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.mediaapi.models.internals.SubscriptionOffers"

    .line 11
    .line 12
    const/16 v3, 0xb

    .line 13
    .line 14
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 15
    .line 16
    .line 17
    const-string v0, "offers"

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 21
    .line 22
    .line 23
    const-string v0, "detailText"

    .line 24
    .line 25
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    const-string v0, "buttonText"

    .line 29
    .line 30
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 31
    .line 32
    .line 33
    const-string v0, "promoText"

    .line 34
    .line 35
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    const-string v0, "freeTrialPeriodUnit"

    .line 39
    .line 40
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 41
    .line 42
    .line 43
    const-string v0, "freeTrialPeriod"

    .line 44
    .line 45
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 46
    .line 47
    .line 48
    const-string v0, "studentPriceForDisplay"

    .line 49
    .line 50
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 51
    .line 52
    .line 53
    const-string v0, "isStudentOfferIsYearly"

    .line 54
    .line 55
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 56
    .line 57
    .line 58
    const-string v0, "studentVerificationUrl"

    .line 59
    .line 60
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 61
    .line 62
    .line 63
    const-string v0, "eligibleOffer"

    .line 64
    .line 65
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 66
    .line 67
    .line 68
    const-string v0, "formattedPriceDiff"

    .line 69
    .line 70
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 71
    .line 72
    .line 73
    sput-object v1, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$$serializer;->descriptor:Ldk/e;

    .line 74
    .line 75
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
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lbk/c<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->access$get$childSerializers$cp()[Lbk/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    aget-object p0, p0, v0

    .line 7
    .line 8
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 9
    .line 10
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 31
    .line 32
    .line 33
    move-result-object v7

    .line 34
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 35
    .line 36
    .line 37
    move-result-object v8

    .line 38
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 39
    .line 40
    .line 41
    move-result-object v9

    .line 42
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const/16 v10, 0xb

    .line 47
    .line 48
    new-array v10, v10, [Lbk/c;

    .line 49
    .line 50
    aput-object p0, v10, v0

    .line 51
    .line 52
    const/4 p0, 0x1

    .line 53
    aput-object v2, v10, p0

    .line 54
    .line 55
    const/4 p0, 0x2

    .line 56
    aput-object v3, v10, p0

    .line 57
    .line 58
    const/4 p0, 0x3

    .line 59
    aput-object v4, v10, p0

    .line 60
    .line 61
    const/4 p0, 0x4

    .line 62
    aput-object v5, v10, p0

    .line 63
    .line 64
    const/4 p0, 0x5

    .line 65
    aput-object v6, v10, p0

    .line 66
    .line 67
    const/4 p0, 0x6

    .line 68
    aput-object v7, v10, p0

    .line 69
    .line 70
    sget-object p0, Lfk/h;->a:Lfk/h;

    .line 71
    .line 72
    const/4 v0, 0x7

    .line 73
    aput-object p0, v10, v0

    .line 74
    .line 75
    const/16 p0, 0x8

    .line 76
    .line 77
    aput-object v8, v10, p0

    .line 78
    .line 79
    const/16 p0, 0x9

    .line 80
    .line 81
    aput-object v9, v10, p0

    .line 82
    .line 83
    const/16 p0, 0xa

    .line 84
    .line 85
    aput-object v1, v10, p0

    .line 86
    .line 87
    return-object v10
.end method

.method public final deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;
    .locals 20

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$$serializer;->descriptor:Ldk/e;

    invoke-interface {v0, v1}, Lek/c;->e(Ldk/e;)Lek/a;

    move-result-object v0

    invoke-static {}, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->access$get$childSerializers$cp()[Lbk/c;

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

    const/16 p0, 0x0

    const/4 v4, 0x0

    const/4 v15, 0x1

    const/16 v16, 0x0

    :goto_0
    if-eqz v15, :cond_0

    invoke-interface {v0, v1}, Lek/a;->v0(Ldk/e;)I

    move-result v3

    packed-switch v3, :pswitch_data_0

    new-instance v0, Lbk/k;

    invoke-direct {v0, v3}, Lbk/k;-><init>(I)V

    throw v0

    :pswitch_0
    sget-object v3, Lfk/o0;->a:Lfk/o0;

    move-object/from16 v17, v2

    const/16 v2, 0xa

    invoke-interface {v0, v1, v2, v3, v7}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v7, v2

    check-cast v7, Ljava/lang/String;

    or-int/lit16 v4, v4, 0x400

    :goto_1
    move-object/from16 v2, v17

    goto :goto_0

    :pswitch_1
    move-object/from16 v17, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/16 v3, 0x9

    invoke-interface {v0, v1, v3, v2, v6}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v6, v2

    check-cast v6, Ljava/lang/String;

    or-int/lit16 v4, v4, 0x200

    goto :goto_1

    :pswitch_2
    move-object/from16 v17, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/16 v3, 0x8

    invoke-interface {v0, v1, v3, v2, v5}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Ljava/lang/String;

    or-int/lit16 v4, v4, 0x100

    goto :goto_1

    :pswitch_3
    move-object/from16 v17, v2

    const/4 v2, 0x7

    invoke-interface {v0, v1, v2}, Lek/a;->K(Ldk/e;I)Z

    move-result v16

    or-int/lit16 v4, v4, 0x80

    goto :goto_1

    :pswitch_4
    move-object/from16 v17, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x6

    invoke-interface {v0, v1, v3, v2, v14}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v14, v2

    check-cast v14, Ljava/lang/String;

    or-int/lit8 v4, v4, 0x40

    goto :goto_1

    :pswitch_5
    move-object/from16 v17, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x5

    invoke-interface {v0, v1, v3, v2, v13}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v13, v2

    check-cast v13, Ljava/lang/String;

    or-int/lit8 v4, v4, 0x20

    goto :goto_1

    :pswitch_6
    move-object/from16 v17, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x4

    invoke-interface {v0, v1, v3, v2, v12}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v12, v2

    check-cast v12, Ljava/lang/String;

    or-int/lit8 v4, v4, 0x10

    goto :goto_1

    :pswitch_7
    move-object/from16 v17, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x3

    invoke-interface {v0, v1, v3, v2, v11}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v11, v2

    check-cast v11, Ljava/lang/String;

    or-int/lit8 v4, v4, 0x8

    goto :goto_1

    :pswitch_8
    move-object/from16 v17, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x2

    invoke-interface {v0, v1, v3, v2, v10}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v10, v2

    check-cast v10, Ljava/lang/String;

    or-int/lit8 v4, v4, 0x4

    goto :goto_1

    :pswitch_9
    move-object/from16 v17, v2

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x1

    invoke-interface {v0, v1, v3, v2, v9}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v9, v2

    check-cast v9, Ljava/lang/String;

    or-int/lit8 v4, v4, 0x2

    goto/16 :goto_1

    :pswitch_a
    move-object/from16 v17, v2

    const/4 v3, 0x1

    aget-object v2, v17, p0

    move/from16 v3, p0

    invoke-interface {v0, v1, v3, v2, v8}, Lek/a;->i0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Ljava/util/List;

    or-int/lit8 v4, v4, 0x1

    goto/16 :goto_1

    :pswitch_b
    move/from16 v3, p0

    move/from16 v15, p0

    goto/16 :goto_0

    :cond_0
    invoke-interface {v0, v1}, Lek/a;->c(Ldk/e;)V

    move-object/from16 v17, v6

    new-instance v6, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;

    const/16 v19, 0x0

    move-object/from16 v18, v7

    move/from16 v15, v16

    move v7, v4

    move-object/from16 v16, v5

    invoke-direct/range {v6 .. v19}, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;-><init>(ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V

    return-object v6

    nop

    :pswitch_data_0
    .packed-switch -0x1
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
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$$serializer;->deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;

    move-result-object p0

    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$$serializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$$serializer;->descriptor:Ldk/e;

    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    move-result-object p1

    invoke-static {p2, p1, p0}, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;Lek/b;Ldk/e;)V

    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    return-void
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$$serializer;->serialize(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;)V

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
