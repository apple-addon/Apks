.class public final Le7/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/fairplay/IMescalProvider;


# instance fields
.field public final a:Lob/e;


# direct methods
.method public constructor <init>(Lob/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Le7/j;->a:Lob/e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final sign(Lcom/apple/mediaservices/amskit/fairplay/PrimeReason;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/fairplay/PrimeReason;",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
            "Lkotlin/coroutines/Continuation<",
            "-[B>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of p1, p4, Le7/j$b;

    if-eqz p1, :cond_0

    move-object p1, p4

    check-cast p1, Le7/j$b;

    iget p2, p1, Le7/j$b;->c:I

    const/high16 p3, -0x80000000

    and-int v0, p2, p3

    if-eqz v0, :cond_0

    sub-int/2addr p2, p3

    iput p2, p1, Le7/j$b;->c:I

    goto :goto_0

    :cond_0
    new-instance p1, Le7/j$b;

    invoke-direct {p1, p0, p4}, Le7/j$b;-><init>(Le7/j;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object p0, p1, Le7/j$b;->a:Ljava/lang/Object;

    .line 1
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    iget p3, p1, Le7/j$b;->c:I

    const/4 p4, 0x1

    if-eqz p3, :cond_2

    if-ne p3, p4, :cond_1

    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    const/4 p0, 0x0

    .line 3
    new-array p0, p0, [B

    .line 4
    new-instance p3, Lob/e;

    invoke-static {}, Lla/f0;->z()LP8/a;

    move-result-object v0

    const-string v1, "timeLimited"

    invoke-virtual {v0, v1}, LP8/a;->b(Ljava/lang/String;)Lcom/apple/android/music/foothill/impl/e;

    move-result-object v0

    sget-object v1, Lob/e$b;->TimeLimited:Lob/e$b;

    invoke-direct {p3, v0, v1}, Lob/e;-><init>(Lcom/apple/android/music/foothill/impl/e;Lob/e$b;)V

    .line 5
    sget-object v0, Lob/e$a;->AccountCreation:Lob/e$a;

    iput p4, p1, Le7/j$b;->c:I

    invoke-virtual {p3, v0, p0, p1}, Lob/e;->e(Lob/e$a;[BLgi/c;)Ljava/io/Serializable;

    move-result-object p0

    if-ne p0, p2, :cond_3

    return-object p2

    :cond_3
    :goto_1
    check-cast p0, [B

    if-eqz p0, :cond_4

    return-object p0

    :cond_4
    new-instance p0, Ljava/lang/RuntimeException;

    const-string p1, "Mescal sign failed"

    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public final sign([BLcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
            "Lkotlin/coroutines/Continuation<",
            "-[B>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of p2, p4, Le7/j$a;

    if-eqz p2, :cond_0

    move-object p2, p4

    check-cast p2, Le7/j$a;

    iget p3, p2, Le7/j$a;->c:I

    const/high16 v0, -0x80000000

    and-int v1, p3, v0

    if-eqz v1, :cond_0

    sub-int/2addr p3, v0

    iput p3, p2, Le7/j$a;->c:I

    goto :goto_0

    :cond_0
    new-instance p2, Le7/j$a;

    invoke-direct {p2, p0, p4}, Le7/j$a;-><init>(Le7/j;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object p3, p2, Le7/j$a;->a:Ljava/lang/Object;

    .line 6
    sget-object p4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 7
    iget v0, p2, Le7/j$a;->c:I

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    if-ne v0, v1, :cond_1

    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 8
    iput v1, p2, Le7/j$a;->c:I

    iget-object p0, p0, Le7/j;->a:Lob/e;

    invoke-virtual {p0, p1, p2}, Lob/e;->g([BLgi/c;)Ljava/io/Serializable;

    move-result-object p3

    if-ne p3, p4, :cond_3

    return-object p4

    :cond_3
    :goto_1
    check-cast p3, [B

    if-eqz p3, :cond_4

    return-object p3

    :cond_4
    new-instance p0, Ljava/lang/RuntimeException;

    const-string p1, "Mescal sign failed"

    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p0
.end method
