.class public final Lru/rustore/sdk/pay/internal/eq;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/fq;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/xe;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/fq;Lru/rustore/sdk/pay/internal/xe;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/eq;->a:Lru/rustore/sdk/pay/internal/fq;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/eq;->b:Lru/rustore/sdk/pay/internal/xe;

    .line 4
    .line 5
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/eq;->c:Ljava/lang/String;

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
    .locals 3

    .line 1
    check-cast p1, Lru/rustore/sdk/reactive/single/SingleEmitter;

    .line 2
    .line 3
    const-string v0, "emitter"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/eq;->a:Lru/rustore/sdk/pay/internal/fq;

    .line 9
    .line 10
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/eq;->b:Lru/rustore/sdk/pay/internal/xe;

    .line 11
    .line 12
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/eq;->c:Ljava/lang/String;

    .line 13
    .line 14
    :try_start_0
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/fq;->b:Lru/rustore/sdk/pay/internal/s8;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {v1}, Lru/rustore/sdk/pay/internal/s8;->a(Lru/rustore/sdk/pay/internal/xe;)Ljava/security/PublicKey;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v1, "SHA256withRSA"

    .line 24
    .line 25
    invoke-static {v1}, Ljava/security/Signature;->getInstance(Ljava/lang/String;)Ljava/security/Signature;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1, v0}, Ljava/security/Signature;->initVerify(Ljava/security/PublicKey;)V

    .line 30
    .line 31
    .line 32
    sget-object v0, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 33
    .line 34
    invoke-virtual {v2, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v1, v0}, Ljava/security/Signature;->update([B)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    invoke-static {v0}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    :goto_0
    invoke-static {v1}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    if-eqz v0, :cond_0

    .line 52
    .line 53
    invoke-interface {p1, v0}, Lru/rustore/sdk/reactive/single/SingleEmitter;->error(Ljava/lang/Throwable;)V

    .line 54
    .line 55
    .line 56
    :cond_0
    instance-of v0, v1, Lkotlin/Result$Failure;

    .line 57
    .line 58
    if-nez v0, :cond_1

    .line 59
    .line 60
    check-cast v1, Ljava/security/Signature;

    .line 61
    .line 62
    invoke-interface {p1, v1}, Lru/rustore/sdk/reactive/single/SingleEmitter;->success(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 66
    .line 67
    return-object p1
.end method
