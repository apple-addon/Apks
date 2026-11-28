.class public final synthetic Lcom/apple/android/music/commerce/model/CommerceOffer$$serializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/commerce/model/CommerceOffer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "$serializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/android/music/commerce/model/CommerceOffer;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c7\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00100\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "com/apple/android/music/commerce/model/CommerceOffer.$serializer",
        "Lfk/C;",
        "Lcom/apple/android/music/commerce/model/CommerceOffer;",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/commerce/model/CommerceOffer;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/commerce/model/CommerceOffer;",
        "",
        "Lbk/c;",
        "childSerializers",
        "()[Lbk/c;",
        "Ldk/e;",
        "descriptor",
        "Ldk/e;",
        "getDescriptor",
        "()Ldk/e;",
        "StoreApi_musicRelease"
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
.field public static final INSTANCE:Lcom/apple/android/music/commerce/model/CommerceOffer$$serializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/model/CommerceOffer$$serializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/commerce/model/CommerceOffer$$serializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/commerce/model/CommerceOffer$$serializer;->INSTANCE:Lcom/apple/android/music/commerce/model/CommerceOffer$$serializer;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.commerce.model.CommerceOffer"

    .line 11
    .line 12
    const/16 v3, 0xc

    .line 13
    .line 14
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 15
    .line 16
    .line 17
    const-string v0, "title"

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 21
    .line 22
    .line 23
    const-string v0, "skuId"

    .line 24
    .line 25
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    const-string v0, "priceForDisplay"

    .line 29
    .line 30
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 31
    .line 32
    .line 33
    const-string v0, "isFamily"

    .line 34
    .line 35
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    const-string v0, "isStudent"

    .line 39
    .line 40
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 41
    .line 42
    .line 43
    const-string v0, "prorationMode"

    .line 44
    .line 45
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 46
    .line 47
    .line 48
    const-string v0, "localizedIntroOfferPeriod"

    .line 49
    .line 50
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 51
    .line 52
    .line 53
    const-string v0, "priceForDisplayTemplate"

    .line 54
    .line 55
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 56
    .line 57
    .line 58
    const-string v0, "id"

    .line 59
    .line 60
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 61
    .line 62
    .line 63
    const-string v0, "buyParams"

    .line 64
    .line 65
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 66
    .line 67
    .line 68
    const-string v0, "offerType"

    .line 69
    .line 70
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 71
    .line 72
    .line 73
    const-string v0, "replacementMode"

    .line 74
    .line 75
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 76
    .line 77
    .line 78
    sput-object v1, Lcom/apple/android/music/commerce/model/CommerceOffer$$serializer;->descriptor:Ldk/e;

    .line 79
    .line 80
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
    invoke-static {p0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    invoke-static {p0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    invoke-static {p0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    const/16 v6, 0xc

    .line 32
    .line 33
    new-array v6, v6, [Lbk/c;

    .line 34
    .line 35
    const/4 v7, 0x0

    .line 36
    aput-object v0, v6, v7

    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    aput-object v1, v6, v0

    .line 40
    .line 41
    const/4 v0, 0x2

    .line 42
    aput-object v2, v6, v0

    .line 43
    .line 44
    sget-object v0, Lfk/h;->a:Lfk/h;

    .line 45
    .line 46
    const/4 v1, 0x3

    .line 47
    aput-object v0, v6, v1

    .line 48
    .line 49
    const/4 v1, 0x4

    .line 50
    aput-object v0, v6, v1

    .line 51
    .line 52
    sget-object v0, Lfk/J;->a:Lfk/J;

    .line 53
    .line 54
    const/4 v1, 0x5

    .line 55
    aput-object v0, v6, v1

    .line 56
    .line 57
    const/4 v1, 0x6

    .line 58
    aput-object v3, v6, v1

    .line 59
    .line 60
    const/4 v1, 0x7

    .line 61
    aput-object v4, v6, v1

    .line 62
    .line 63
    const/16 v1, 0x8

    .line 64
    .line 65
    aput-object v5, v6, v1

    .line 66
    .line 67
    const/16 v1, 0x9

    .line 68
    .line 69
    aput-object p0, v6, v1

    .line 70
    .line 71
    const/16 p0, 0xa

    .line 72
    .line 73
    aput-object v0, v6, p0

    .line 74
    .line 75
    const/16 p0, 0xb

    .line 76
    .line 77
    aput-object v0, v6, p0

    .line 78
    .line 79
    return-object v6
.end method

.method public final deserialize(Lek/c;)Lcom/apple/android/music/commerce/model/CommerceOffer;
    .locals 20

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Lcom/apple/android/music/commerce/model/CommerceOffer$$serializer;->descriptor:Ldk/e;

    invoke-interface {v0, v1}, Lek/c;->e(Ldk/e;)Lek/a;

    move-result-object v0

    const/4 v4, 0x0

    move-object v7, v4

    move-object v8, v7

    move-object v9, v8

    move-object v13, v9

    move-object v14, v13

    move-object v15, v14

    const/4 v5, 0x1

    const/4 v6, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    :goto_0
    if-eqz v5, :cond_0

    invoke-interface {v0, v1}, Lek/a;->v0(Ldk/e;)I

    move-result v3

    packed-switch v3, :pswitch_data_0

    new-instance v0, Lbk/k;

    invoke-direct {v0, v3}, Lbk/k;-><init>(I)V

    throw v0

    :pswitch_0
    const/16 v3, 0xb

    invoke-interface {v0, v1, v3}, Lek/a;->C(Ldk/e;I)I

    move-result v18

    or-int/lit16 v6, v6, 0x800

    goto :goto_0

    :pswitch_1
    const/16 v3, 0xa

    invoke-interface {v0, v1, v3}, Lek/a;->C(Ldk/e;I)I

    move-result v17

    or-int/lit16 v6, v6, 0x400

    goto :goto_0

    :pswitch_2
    sget-object v3, Lfk/o0;->a:Lfk/o0;

    const/16 v2, 0x9

    invoke-interface {v0, v1, v2, v3, v4}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, Ljava/lang/String;

    or-int/lit16 v6, v6, 0x200

    goto :goto_0

    :pswitch_3
    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/16 v3, 0x8

    invoke-interface {v0, v1, v3, v2, v15}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v15, v2

    check-cast v15, Ljava/lang/String;

    or-int/lit16 v6, v6, 0x100

    goto :goto_0

    :pswitch_4
    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x7

    invoke-interface {v0, v1, v3, v2, v14}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v14, v2

    check-cast v14, Ljava/lang/String;

    or-int/lit16 v6, v6, 0x80

    goto :goto_0

    :pswitch_5
    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x6

    invoke-interface {v0, v1, v3, v2, v13}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v13, v2

    check-cast v13, Ljava/lang/String;

    or-int/lit8 v6, v6, 0x40

    goto :goto_0

    :pswitch_6
    const/4 v2, 0x5

    invoke-interface {v0, v1, v2}, Lek/a;->C(Ldk/e;I)I

    move-result v12

    or-int/lit8 v6, v6, 0x20

    goto :goto_0

    :pswitch_7
    const/4 v2, 0x4

    invoke-interface {v0, v1, v2}, Lek/a;->K(Ldk/e;I)Z

    move-result v11

    or-int/lit8 v6, v6, 0x10

    goto :goto_0

    :pswitch_8
    const/4 v2, 0x3

    invoke-interface {v0, v1, v2}, Lek/a;->K(Ldk/e;I)Z

    move-result v10

    or-int/lit8 v6, v6, 0x8

    goto :goto_0

    :pswitch_9
    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x2

    invoke-interface {v0, v1, v3, v2, v9}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v9, v2

    check-cast v9, Ljava/lang/String;

    or-int/lit8 v6, v6, 0x4

    goto :goto_0

    :pswitch_a
    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x1

    invoke-interface {v0, v1, v3, v2, v8}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Ljava/lang/String;

    or-int/lit8 v6, v6, 0x2

    goto/16 :goto_0

    :pswitch_b
    const/4 v3, 0x1

    sget-object v2, Lfk/o0;->a:Lfk/o0;

    const/4 v3, 0x0

    invoke-interface {v0, v1, v3, v2, v7}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v7, v2

    check-cast v7, Ljava/lang/String;

    or-int/lit8 v6, v6, 0x1

    goto/16 :goto_0

    :pswitch_c
    const/4 v3, 0x0

    move v5, v3

    goto/16 :goto_0

    :cond_0
    invoke-interface {v0, v1}, Lek/a;->c(Ldk/e;)V

    new-instance v5, Lcom/apple/android/music/commerce/model/CommerceOffer;

    const/16 v19, 0x0

    move-object/from16 v16, v4

    invoke-direct/range {v5 .. v19}, Lcom/apple/android/music/commerce/model/CommerceOffer;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILfk/k0;)V

    return-object v5

    nop

    :pswitch_data_0
    .packed-switch -0x1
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
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/CommerceOffer$$serializer;->deserialize(Lek/c;)Lcom/apple/android/music/commerce/model/CommerceOffer;

    move-result-object p0

    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/commerce/model/CommerceOffer$$serializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Lcom/apple/android/music/commerce/model/CommerceOffer;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/android/music/commerce/model/CommerceOffer$$serializer;->descriptor:Ldk/e;

    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    move-result-object p1

    invoke-static {p2, p1, p0}, Lcom/apple/android/music/commerce/model/CommerceOffer;->write$Self(Lcom/apple/android/music/commerce/model/CommerceOffer;Lek/b;Ldk/e;)V

    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    return-void
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/apple/android/music/commerce/model/CommerceOffer;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/model/CommerceOffer$$serializer;->serialize(Lek/d;Lcom/apple/android/music/commerce/model/CommerceOffer;)V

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
