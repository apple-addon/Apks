.class public final synthetic Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse$$serializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "$serializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c7\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00100\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "com/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse.$serializer",
        "Lfk/C;",
        "Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;",
        "",
        "Lbk/c;",
        "childSerializers",
        "()[Lbk/c;",
        "Ldk/e;",
        "descriptor",
        "Ldk/e;",
        "getDescriptor",
        "()Ldk/e;",
        "AMSKit_fullRelease"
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
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse$$serializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse$$serializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse$$serializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse$$serializer;->INSTANCE:Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse$$serializer;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.mediaservices.amskit.purchase.commerceapi.UpdateTokenResponse"

    .line 11
    .line 12
    const/4 v3, 0x7

    .line 13
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 14
    .line 15
    .line 16
    const-string v0, "responseCode"

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 20
    .line 21
    .line 22
    const-string v0, "errors"

    .line 23
    .line 24
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 25
    .line 26
    .line 27
    const-string v0, "error"

    .line 28
    .line 29
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 30
    .line 31
    .line 32
    const-string v0, "dialog"

    .line 33
    .line 34
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 35
    .line 36
    .line 37
    const-string v0, "eventType"

    .line 38
    .line 39
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 40
    .line 41
    .line 42
    const-string v0, "skuType"

    .line 43
    .line 44
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 45
    .line 46
    .line 47
    const-string v0, "metrics"

    .line 48
    .line 49
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 50
    .line 51
    .line 52
    sput-object v1, Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse$$serializer;->descriptor:Ldk/e;

    .line 53
    .line 54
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
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lbk/c<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;->access$get$childSerializers$cp()[Lai/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lfk/J;->a:Lfk/J;

    .line 6
    .line 7
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x1

    .line 12
    aget-object v2, p0, v1

    .line 13
    .line 14
    invoke-interface {v2}, Lai/k;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Lbk/c;

    .line 19
    .line 20
    invoke-static {v2}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    sget-object v3, Lfk/o0;->a:Lfk/o0;

    .line 25
    .line 26
    invoke-static {v3}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    sget-object v5, Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog$$serializer;->INSTANCE:Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog$$serializer;

    .line 31
    .line 32
    invoke-static {v5}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    invoke-static {v3}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    invoke-static {v3}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    const/4 v7, 0x6

    .line 45
    aget-object p0, p0, v7

    .line 46
    .line 47
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Lbk/c;

    .line 52
    .line 53
    invoke-static {p0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    const/4 v8, 0x7

    .line 58
    new-array v8, v8, [Lbk/c;

    .line 59
    .line 60
    const/4 v9, 0x0

    .line 61
    aput-object v0, v8, v9

    .line 62
    .line 63
    aput-object v2, v8, v1

    .line 64
    .line 65
    const/4 v0, 0x2

    .line 66
    aput-object v4, v8, v0

    .line 67
    .line 68
    const/4 v0, 0x3

    .line 69
    aput-object v5, v8, v0

    .line 70
    .line 71
    const/4 v0, 0x4

    .line 72
    aput-object v6, v8, v0

    .line 73
    .line 74
    const/4 v0, 0x5

    .line 75
    aput-object v3, v8, v0

    .line 76
    .line 77
    aput-object p0, v8, v7

    .line 78
    .line 79
    return-object v8
.end method

.method public final deserialize(Lek/c;)Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;
    .locals 14

    const-string p0, "decoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse$$serializer;->descriptor:Ldk/e;

    invoke-interface {p1, p0}, Lek/c;->e(Ldk/e;)Lek/a;

    move-result-object p1

    invoke-static {}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;->access$get$childSerializers$cp()[Lai/k;

    move-result-object v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x0

    move v5, v2

    move-object v6, v3

    move-object v7, v6

    move-object v8, v7

    move-object v9, v8

    move-object v10, v9

    move-object v11, v10

    move-object v12, v11

    move v3, v1

    :goto_0
    if-eqz v3, :cond_0

    invoke-interface {p1, p0}, Lek/a;->v0(Ldk/e;)I

    move-result v4

    packed-switch v4, :pswitch_data_0

    new-instance p0, Lbk/k;

    invoke-direct {p0, v4}, Lbk/k;-><init>(I)V

    throw p0

    :pswitch_0
    const/4 v4, 0x6

    aget-object v13, v0, v4

    invoke-interface {v13}, Lai/k;->getValue()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lbk/b;

    invoke-interface {p1, p0, v4, v13, v12}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v12, v4

    check-cast v12, Ljava/util/HashMap;

    or-int/lit8 v5, v5, 0x40

    goto :goto_0

    :pswitch_1
    sget-object v4, Lfk/o0;->a:Lfk/o0;

    const/4 v13, 0x5

    invoke-interface {p1, p0, v13, v4, v11}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v11, v4

    check-cast v11, Ljava/lang/String;

    or-int/lit8 v5, v5, 0x20

    goto :goto_0

    :pswitch_2
    sget-object v4, Lfk/o0;->a:Lfk/o0;

    const/4 v13, 0x4

    invoke-interface {p1, p0, v13, v4, v10}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v10, v4

    check-cast v10, Ljava/lang/String;

    or-int/lit8 v5, v5, 0x10

    goto :goto_0

    :pswitch_3
    sget-object v4, Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog$$serializer;->INSTANCE:Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog$$serializer;

    const/4 v13, 0x3

    invoke-interface {p1, p0, v13, v4, v9}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v9, v4

    check-cast v9, Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;

    or-int/lit8 v5, v5, 0x8

    goto :goto_0

    :pswitch_4
    sget-object v4, Lfk/o0;->a:Lfk/o0;

    const/4 v13, 0x2

    invoke-interface {p1, p0, v13, v4, v8}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v8, v4

    check-cast v8, Ljava/lang/String;

    or-int/lit8 v5, v5, 0x4

    goto :goto_0

    :pswitch_5
    aget-object v4, v0, v1

    invoke-interface {v4}, Lai/k;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lbk/b;

    invoke-interface {p1, p0, v1, v4, v7}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v7, v4

    check-cast v7, [Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;

    or-int/lit8 v5, v5, 0x2

    goto :goto_0

    :pswitch_6
    sget-object v4, Lfk/J;->a:Lfk/J;

    invoke-interface {p1, p0, v2, v4, v6}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, Ljava/lang/Integer;

    or-int/lit8 v5, v5, 0x1

    goto :goto_0

    :pswitch_7
    move v3, v2

    goto :goto_0

    :cond_0
    invoke-interface {p1, p0}, Lek/a;->c(Ldk/e;)V

    new-instance v4, Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;

    const/4 v13, 0x0

    invoke-direct/range {v4 .. v13}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;-><init>(ILjava/lang/Integer;[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Lfk/k0;)V

    return-object v4

    nop

    :pswitch_data_0
    .packed-switch -0x1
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
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse$$serializer;->deserialize(Lek/c;)Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;

    move-result-object p0

    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse$$serializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse$$serializer;->descriptor:Ldk/e;

    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    move-result-object p1

    invoke-static {p2, p1, p0}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;->write$Self$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;Lek/b;Ldk/e;)V

    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    return-void
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse$$serializer;->serialize(Lek/d;Lcom/apple/mediaservices/amskit/purchase/commerceapi/UpdateTokenResponse;)V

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
