.class public final Lru/rustore/sdk/pay/internal/kq;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/hq;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/n9;

.field public final synthetic c:Lru/rustore/sdk/pay/internal/lq;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/hq;Lru/rustore/sdk/pay/internal/n9;Lru/rustore/sdk/pay/internal/lq;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/kq;->a:Lru/rustore/sdk/pay/internal/hq;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/kq;->b:Lru/rustore/sdk/pay/internal/n9;

    .line 4
    .line 5
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/kq;->c:Lru/rustore/sdk/pay/internal/lq;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Ljava/security/Signature;

    .line 2
    .line 3
    const-string v0, "localSignature"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/kq;->a:Lru/rustore/sdk/pay/internal/hq;

    .line 9
    .line 10
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hq;->b:Ljava/lang/String;

    .line 11
    .line 12
    sget-object v1, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-static {v0, v1}, Landroid/util/Base64;->decode([BI)[B

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p1, v0}, Ljava/security/Signature;->verify([B)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/kq;->b:Lru/rustore/sdk/pay/internal/n9;

    .line 30
    .line 31
    return-object p1

    .line 32
    :cond_0
    new-instance p1, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaySignatureException;

    .line 33
    .line 34
    const/4 v0, 0x3

    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-direct {p1, v1, v1, v0, v1}, Lru/rustore/sdk/pay/model/RuStorePaymentException$RuStorePaySignatureException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/kq;->c:Lru/rustore/sdk/pay/internal/lq;

    .line 40
    .line 41
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/lq;->c:Lru/rustore/sdk/pay/internal/r9;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/r9;->a:Lׅ/f22;

    .line 47
    .line 48
    invoke-static {v0, p1}, Lׅ/f22;->В(Lׅ/f22;Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    throw p1
.end method
