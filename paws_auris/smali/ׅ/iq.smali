.class public final Lׅ/iq;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/coroutines/CoroutineContext$Key;


# instance fields
.field private final safeCast:Lkotlin/jvm/internal/Lambda;

.field private final topmostKey:Lkotlin/coroutines/CoroutineContext$Key;


# direct methods
.method public constructor <init>(Lkotlin/coroutines/CoroutineContext$Key;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    .line 1
    const-string v0, "baseKey"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    check-cast p2, Lkotlin/jvm/internal/Lambda;

    .line 10
    .line 11
    iput-object p2, p0, Lׅ/iq;->safeCast:Lkotlin/jvm/internal/Lambda;

    .line 12
    .line 13
    instance-of p2, p1, Lׅ/iq;

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    check-cast p1, Lׅ/iq;

    .line 18
    .line 19
    iget-object p1, p1, Lׅ/iq;->topmostKey:Lkotlin/coroutines/CoroutineContext$Key;

    .line 20
    .line 21
    :cond_0
    iput-object p1, p0, Lׅ/iq;->topmostKey:Lkotlin/coroutines/CoroutineContext$Key;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final isSubKey$kotlin_stdlib(Lkotlin/coroutines/CoroutineContext$Key;)Z
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eq p1, p0, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/iq;->topmostKey:Lkotlin/coroutines/CoroutineContext$Key;

    .line 9
    .line 10
    if-ne v0, p1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1

    .line 15
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 16
    return p1
.end method

.method public final tryCast$kotlin_stdlib(Lׅ/jq;)Lkotlin/coroutines/CoroutineContext$Element;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/iq;->safeCast:Lkotlin/jvm/internal/Lambda;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lkotlin/coroutines/CoroutineContext$Element;

    .line 8
    .line 9
    return-object p1
.end method
