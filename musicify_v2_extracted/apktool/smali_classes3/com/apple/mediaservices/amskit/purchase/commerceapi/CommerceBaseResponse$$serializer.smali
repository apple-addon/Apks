.class public final synthetic Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$$serializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "$serializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c7\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00100\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "com/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse.$serializer",
        "Lfk/C;",
        "Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;",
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
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$$serializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$$serializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$$serializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$$serializer;->INSTANCE:Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$$serializer;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse"

    .line 11
    .line 12
    const/4 v3, 0x4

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
    sput-object v1, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$$serializer;->descriptor:Ldk/e;

    .line 38
    .line 39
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
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lbk/c<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;->access$get$childSerializers$cp()[Lai/k;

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
    aget-object p0, p0, v1

    .line 13
    .line 14
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lbk/c;

    .line 19
    .line 20
    invoke-static {p0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    sget-object v2, Lfk/o0;->a:Lfk/o0;

    .line 25
    .line 26
    invoke-static {v2}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    sget-object v3, Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog$$serializer;->INSTANCE:Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog$$serializer;

    .line 31
    .line 32
    invoke-static {v3}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    const/4 v4, 0x4

    .line 37
    new-array v4, v4, [Lbk/c;

    .line 38
    .line 39
    const/4 v5, 0x0

    .line 40
    aput-object v0, v4, v5

    .line 41
    .line 42
    aput-object p0, v4, v1

    .line 43
    .line 44
    const/4 p0, 0x2

    .line 45
    aput-object v2, v4, p0

    .line 46
    .line 47
    const/4 p0, 0x3

    .line 48
    aput-object v3, v4, p0

    .line 49
    .line 50
    return-object v4
.end method

.method public final deserialize(Lek/c;)Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;
    .locals 11

    const-string p0, "decoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$$serializer;->descriptor:Ldk/e;

    invoke-interface {p1, p0}, Lek/c;->e(Ldk/e;)Lek/a;

    move-result-object p1

    invoke-static {}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;->access$get$childSerializers$cp()[Lai/k;

    move-result-object v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x0

    move v5, v2

    move-object v6, v3

    move-object v7, v6

    move-object v8, v7

    move-object v9, v8

    move v3, v1

    :goto_0
    if-eqz v3, :cond_5

    invoke-interface {p1, p0}, Lek/a;->v0(Ldk/e;)I

    move-result v4

    const/4 v10, -0x1

    if-eq v4, v10, :cond_4

    if-eqz v4, :cond_3

    if-eq v4, v1, :cond_2

    const/4 v10, 0x2

    if-eq v4, v10, :cond_1

    const/4 v10, 0x3

    if-ne v4, v10, :cond_0

    sget-object v4, Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog$$serializer;->INSTANCE:Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog$$serializer;

    invoke-interface {p1, p0, v10, v4, v9}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v9, v4

    check-cast v9, Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;

    or-int/lit8 v5, v5, 0x8

    goto :goto_0

    :cond_0
    new-instance p0, Lbk/k;

    invoke-direct {p0, v4}, Lbk/k;-><init>(I)V

    throw p0

    :cond_1
    sget-object v4, Lfk/o0;->a:Lfk/o0;

    invoke-interface {p1, p0, v10, v4, v8}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v8, v4

    check-cast v8, Ljava/lang/String;

    or-int/lit8 v5, v5, 0x4

    goto :goto_0

    :cond_2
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

    :cond_3
    sget-object v4, Lfk/J;->a:Lfk/J;

    invoke-interface {p1, p0, v2, v4, v6}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v6, v4

    check-cast v6, Ljava/lang/Integer;

    or-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_4
    move v3, v2

    goto :goto_0

    :cond_5
    invoke-interface {p1, p0}, Lek/a;->c(Ldk/e;)V

    new-instance v4, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;

    const/4 v10, 0x0

    invoke-direct/range {v4 .. v10}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;-><init>(ILjava/lang/Integer;[Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceError;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/commerceapi/ErrorDialog;Lfk/k0;)V

    return-object v4
.end method

.method public bridge synthetic deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$$serializer;->deserialize(Lek/c;)Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;

    move-result-object p0

    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$$serializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$$serializer;->descriptor:Ldk/e;

    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    move-result-object p1

    invoke-static {p2, p1, p0}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;->write$Self(Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;Lek/b;Ldk/e;)V

    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    return-void
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse$$serializer;->serialize(Lek/d;Lcom/apple/mediaservices/amskit/purchase/commerceapi/CommerceBaseResponse;)V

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
