.class public final Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$RedeemCodeDetailsResponseSerializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "RedeemCodeDetailsResponseSerializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lbk/c<",
        "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c6\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0019\u0010\u0008\u001a\u00020\u00072\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000c\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$RedeemCodeDetailsResponseSerializer;",
        "Lbk/c;",
        "Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;",
        "<init>",
        "()V",
        "",
        "actionLowercase",
        "Lcom/apple/android/music/commerce/model/RedeemActionType;",
        "parseRedeemActionType",
        "(Ljava/lang/String;)Lcom/apple/android/music/commerce/model/RedeemActionType;",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;)V",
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
.field public static final INSTANCE:Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$RedeemCodeDetailsResponseSerializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$RedeemCodeDetailsResponseSerializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$RedeemCodeDetailsResponseSerializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$RedeemCodeDetailsResponseSerializer;->INSTANCE:Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$RedeemCodeDetailsResponseSerializer;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    new-array v0, v0, [Ldk/e;

    .line 10
    .line 11
    const-string v1, "RedeemCodeDetailsResponse"

    .line 12
    .line 13
    invoke-static {v1, v0}, Ldk/h;->b(Ljava/lang/String;[Ldk/e;)Ldk/f;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$RedeemCodeDetailsResponseSerializer;->descriptor:Ldk/e;

    .line 18
    .line 19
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

.method private final parseRedeemActionType(Ljava/lang/String;)Lcom/apple/android/music/commerce/model/RedeemActionType;
    .locals 0

    .line 1
    const-string p0, "buyproduct"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/commerce/model/RedeemActionType;->BUY_PRODUCT:Lcom/apple/android/music/commerce/model/RedeemActionType;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const-string p0, "redeemcodesrv"

    .line 13
    .line 14
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    sget-object p0, Lcom/apple/android/music/commerce/model/RedeemActionType;->REDEEM_CODE_SRV:Lcom/apple/android/music/commerce/model/RedeemActionType;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    if-nez p1, :cond_2

    .line 24
    .line 25
    sget-object p0, Lcom/apple/android/music/commerce/model/RedeemActionType;->REDEEM_CODE_SRV:Lcom/apple/android/music/commerce/model/RedeemActionType;

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_2
    sget-object p0, Lcom/apple/android/music/commerce/model/RedeemActionType;->REDEEM_CODE_SRV:Lcom/apple/android/music/commerce/model/RedeemActionType;

    .line 29
    .line 30
    return-object p0
.end method


# virtual methods
.method public deserialize(Lek/c;)Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;
    .locals 4

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of v0, p1, Lgk/k;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Lgk/k;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_9

    .line 3
    sget-object v0, Lcom/apple/android/music/commerce/model/RedeemActionType;->REDEEM_CODE_SRV:Lcom/apple/android/music/commerce/model/RedeemActionType;

    .line 4
    invoke-interface {p1}, Lgk/k;->A()Lgk/l;

    move-result-object p1

    .line 5
    instance-of v0, p1, Lgk/y;

    if-eqz v0, :cond_8

    .line 6
    invoke-static {p1}, Lgk/m;->k(Lgk/l;)Lgk/y;

    move-result-object p1

    .line 7
    const-string v0, "hasError"

    invoke-virtual {p1, v0}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lgk/l;

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v0, :cond_1

    invoke-static {v0}, Lgk/m;->l(Lgk/l;)Lgk/B;

    move-result-object v0

    invoke-static {v0}, Lgk/m;->e(Lgk/B;)Z

    move-result v0

    if-nez v0, :cond_1

    move v2, v3

    :cond_1
    xor-int/lit8 v0, v2, 0x1

    .line 8
    const-string v2, "redeemableOptions"

    invoke-virtual {p1, v2}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lgk/l;

    if-eqz p1, :cond_2

    invoke-static {p1}, Lgk/m;->j(Lgk/l;)Lgk/d;

    move-result-object p1

    invoke-static {p1}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lgk/l;

    goto :goto_1

    :cond_2
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_3

    .line 9
    invoke-static {p1}, Lgk/m;->k(Lgk/l;)Lgk/y;

    move-result-object v2

    const-string v3, "redeemActionType"

    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lgk/l;

    if-eqz v2, :cond_3

    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    move-result-object v2

    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    move-result-object v2

    goto :goto_2

    :cond_3
    move-object v2, v1

    :goto_2
    if-eqz p1, :cond_4

    .line 10
    invoke-static {p1}, Lgk/m;->k(Lgk/l;)Lgk/y;

    move-result-object p1

    const-string v3, "codeMetadata"

    invoke-virtual {p1, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lgk/l;

    goto :goto_3

    :cond_4
    move-object p1, v1

    :goto_3
    if-eqz v2, :cond_5

    .line 11
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v2, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "toLowerCase(...)"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_4

    :cond_5
    move-object v2, v1

    :goto_4
    invoke-direct {p0, v2}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$RedeemCodeDetailsResponseSerializer;->parseRedeemActionType(Ljava/lang/String;)Lcom/apple/android/music/commerce/model/RedeemActionType;

    move-result-object p0

    if-eqz p1, :cond_6

    .line 12
    invoke-static {p1}, Lgk/m;->k(Lgk/l;)Lgk/y;

    move-result-object v2

    const-string v3, "salableDetails"

    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lgk/l;

    if-eqz v2, :cond_6

    invoke-static {v2}, Lgk/m;->k(Lgk/l;)Lgk/y;

    move-result-object v2

    const-string v3, "buyParams"

    invoke-virtual {v2, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lgk/l;

    if-eqz v2, :cond_6

    invoke-static {v2}, Lgk/m;->l(Lgk/l;)Lgk/B;

    move-result-object v2

    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    move-result-object v2

    goto :goto_5

    :cond_6
    move-object v2, v1

    :goto_5
    if-eqz p1, :cond_7

    .line 13
    invoke-static {p1}, Lgk/m;->k(Lgk/l;)Lgk/y;

    move-result-object p1

    const-string v3, "code"

    invoke-virtual {p1, v3}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lgk/l;

    if-eqz p1, :cond_7

    invoke-static {p1}, Lgk/m;->l(Lgk/l;)Lgk/B;

    move-result-object p1

    invoke-virtual {p1}, Lgk/B;->d()Ljava/lang/String;

    move-result-object v1

    .line 14
    :cond_7
    new-instance p1, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;

    invoke-direct {p1}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;-><init>()V

    .line 15
    invoke-virtual {p1, v2}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->setBuyParams(Ljava/lang/String;)V

    .line 16
    invoke-virtual {p1, p0}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->setRedeemActionType(Lcom/apple/android/music/commerce/model/RedeemActionType;)V

    .line 17
    invoke-virtual {p1, v0}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->setHasError(Z)V

    .line 18
    invoke-virtual {p1, v1}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->setCode(Ljava/lang/String;)V

    return-object p1

    .line 19
    :cond_8
    new-instance p0, Lbk/i;

    .line 20
    const-string p1, " Expected string or object"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    throw p0

    .line 22
    :cond_9
    new-instance p0, Lbk/i;

    .line 23
    const-string p1, "Expected JSON decoder"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 24
    throw p0
.end method

.method public bridge synthetic deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$RedeemCodeDetailsResponseSerializer;->deserialize(Lek/c;)Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$RedeemCodeDetailsResponseSerializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public serialize(Lek/d;Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;)V
    .locals 2

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of p0, p1, Lgk/p;

    if-eqz p0, :cond_0

    check-cast p1, Lgk/p;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_1

    .line 3
    new-instance p0, Lgk/z;

    invoke-direct {p0}, Lgk/z;-><init>()V

    .line 4
    const-string v0, "buyParams"

    invoke-virtual {p2}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->getBuyParams()Ljava/lang/String;

    move-result-object v1

    invoke-static {p0, v0, v1}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->getRedeemActionType()Lcom/apple/android/music/commerce/model/RedeemActionType;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    const-string v1, "redeemActionType"

    invoke-static {p0, v1, v0}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->getHasError()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const-string v1, "hasError"

    invoke-static {p0, v1, v0}, LE1/M;->p(Lgk/z;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 7
    const-string v0, "code"

    invoke-virtual {p2}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;->getCode()Ljava/lang/String;

    move-result-object p2

    invoke-static {p0, v0, p2}, LE1/M;->q(Lgk/z;Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    invoke-virtual {p0}, Lgk/z;->a()Lgk/y;

    move-result-object p0

    .line 9
    invoke-interface {p1, p0}, Lgk/p;->E(Lgk/l;)V

    return-void

    .line 10
    :cond_1
    new-instance p0, Lbk/i;

    .line 11
    const-string p1, "This serializer can only be used with JSON"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 12
    throw p0
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse$RedeemCodeDetailsResponseSerializer;->serialize(Lek/d;Lcom/apple/android/music/commerce/model/RedeemCodeDetailsResponse;)V

    return-void
.end method
