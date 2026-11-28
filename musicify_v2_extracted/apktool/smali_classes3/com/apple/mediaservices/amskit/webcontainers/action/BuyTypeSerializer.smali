.class public final Lcom/apple/mediaservices/amskit/webcontainers/action/BuyTypeSerializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lbk/c<",
        "Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c0\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/action/BuyTypeSerializer;",
        "Lbk/c;",
        "Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;",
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
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/webcontainers/action/BuyTypeSerializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/action/BuyTypeSerializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/webcontainers/action/BuyTypeSerializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/action/BuyTypeSerializer;->INSTANCE:Lcom/apple/mediaservices/amskit/webcontainers/action/BuyTypeSerializer;

    .line 7
    .line 8
    sget-object v0, Ldk/d$f;->a:Ldk/d$f;

    .line 9
    .line 10
    const-string v1, "type"

    .line 11
    .line 12
    invoke-static {v1, v0}, Ldk/h;->a(Ljava/lang/String;Ldk/d;)Lfk/g0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/action/BuyTypeSerializer;->descriptor:Ldk/e;

    .line 17
    .line 18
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
.method public deserialize(Lek/c;)Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;
    .locals 2

    const-string p0, "decoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-interface {p1}, Lek/c;->B()I

    move-result p0

    .line 3
    invoke-static {}, Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;->getEntries()Lhi/a;

    move-result-object p1

    .line 4
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;

    .line 5
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;->getValue()I

    move-result v1

    if-ne v1, p0, :cond_0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    .line 6
    :goto_0
    check-cast v0, Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;

    if-eqz v0, :cond_2

    return-object v0

    .line 7
    :cond_2
    new-instance p1, Lbk/i;

    const-string v0, "BuyType not found for "

    .line 8
    invoke-static {p0, v0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 9
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 10
    throw p1
.end method

.method public bridge synthetic deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/webcontainers/action/BuyTypeSerializer;->deserialize(Lek/c;)Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amskit/webcontainers/action/BuyTypeSerializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public serialize(Lek/d;Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;->getValue()I

    move-result p0

    invoke-interface {p1, p0}, Lek/d;->x0(I)V

    return-void
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/webcontainers/action/BuyTypeSerializer;->serialize(Lek/d;Lcom/apple/mediaservices/amskit/webcontainers/action/BuyType;)V

    return-void
.end method
