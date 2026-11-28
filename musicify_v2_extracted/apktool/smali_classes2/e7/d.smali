.class public final Le7/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/fairplay/IAnisetteProvider;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le7/d$a;
    }
.end annotation


# direct methods
.method public static a(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;)Lwb/f;
    .locals 1

    .line 1
    sget-object v0, Le7/d$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p0, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p0, v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-ne p0, v0, :cond_0

    .line 17
    .line 18
    sget-object p0, Lwb/f;->V1_5_Allways:Lwb/f;

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    new-instance p0, Lai/n;

    .line 22
    .line 23
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    sget-object p0, Lwb/f;->V1_5_Allways:Lwb/f;

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_2
    sget-object p0, Lwb/f;->V1:Lwb/f;

    .line 31
    .line 32
    return-object p0
.end method


# virtual methods
.method public final eraseProvisioning-4PLdz1A(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/16 p0, 0xa

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, LE1/M;->u(IJ)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    sget-wide v0, Lcom/apple/android/music/foothill/javanative/ADIInterface;->g:J

    .line 12
    .line 13
    cmp-long p0, p1, v0

    .line 14
    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    sget-object p0, Lwb/f;->V3:Lwb/f;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    sget-object p0, Lwb/f;->V1_5_Allways:Lwb/f;

    .line 21
    .line 22
    :goto_0
    new-instance p1, Lwb/b;

    .line 23
    .line 24
    const/4 p2, 0x0

    .line 25
    new-array p2, p2, [B

    .line 26
    .line 27
    const-string p3, "RP"

    .line 28
    .line 29
    invoke-direct {p1, p3, p2, p0}, Lwb/b;-><init>(Ljava/lang/String;[BLwb/f;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, Lwb/b;->b()V

    .line 33
    .line 34
    .line 35
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 36
    .line 37
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method public final provisioning([BLcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of p2, p6, Le7/d$b;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    move-object p2, p6

    .line 6
    check-cast p2, Le7/d$b;

    .line 7
    .line 8
    iget p4, p2, Le7/d$b;->d:I

    .line 9
    .line 10
    const/high16 p5, -0x80000000

    .line 11
    .line 12
    and-int v0, p4, p5

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    sub-int/2addr p4, p5

    .line 17
    iput p4, p2, Le7/d$b;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p2, Le7/d$b;

    .line 21
    .line 22
    invoke-direct {p2, p0, p6}, Le7/d$b;-><init>(Le7/d;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, p2, Le7/d$b;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget p6, p2, Le7/d$b;->d:I

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    if-eqz p6, :cond_2

    .line 33
    .line 34
    if-ne p6, v0, :cond_1

    .line 35
    .line 36
    iget-object p0, p2, Le7/d$b;->a:Le7/d;

    .line 37
    .line 38
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    array-length p4, p1

    .line 54
    new-instance p4, Lwb/b;

    .line 55
    .line 56
    const-string p6, "SP"

    .line 57
    .line 58
    invoke-static {p3}, Le7/d;->a(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;)Lwb/f;

    .line 59
    .line 60
    .line 61
    move-result-object p3

    .line 62
    invoke-direct {p4, p6, p1, p3}, Lwb/b;-><init>(Ljava/lang/String;[BLwb/f;)V

    .line 63
    .line 64
    .line 65
    iput-object p0, p2, Le7/d$b;->a:Le7/d;

    .line 66
    .line 67
    iput v0, p2, Le7/d$b;->d:I

    .line 68
    .line 69
    invoke-virtual {p4, p2}, Lwb/b;->c(Lgi/c;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-ne p1, p5, :cond_3

    .line 74
    .line 75
    return-object p5

    .line 76
    :cond_3
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 80
    .line 81
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    return-object p0
.end method

.method public final request-4PLdz1A(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/16 p0, 0xa

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, LE1/M;->u(IJ)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Llb/b;->h()Llb/b$b;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    iget-object p0, p0, Llb/b$b;->c:Lcom/apple/android/music/foothill/impl/a;

    .line 15
    .line 16
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/foothill/impl/a;->a(J)LS8/a;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    iget-object p1, p0, LS8/a;->a:[B

    .line 21
    .line 22
    iget-object p0, p0, LS8/a;->b:[B

    .line 23
    .line 24
    sget-object p2, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 25
    .line 26
    new-instance p3, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;

    .line 27
    .line 28
    invoke-direct {p3, p1, p0}, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;-><init>([B[B)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2, p3}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public final synchronize([BLcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;",
            "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of p2, p6, Le7/d$c;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    move-object p2, p6

    .line 6
    check-cast p2, Le7/d$c;

    .line 7
    .line 8
    iget p4, p2, Le7/d$c;->d:I

    .line 9
    .line 10
    const/high16 p5, -0x80000000

    .line 11
    .line 12
    and-int v0, p4, p5

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    sub-int/2addr p4, p5

    .line 17
    iput p4, p2, Le7/d$c;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p2, Le7/d$c;

    .line 21
    .line 22
    invoke-direct {p2, p0, p6}, Le7/d$c;-><init>(Le7/d;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, p2, Le7/d$c;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget p6, p2, Le7/d$c;->d:I

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    if-eqz p6, :cond_2

    .line 33
    .line 34
    if-ne p6, v0, :cond_1

    .line 35
    .line 36
    iget-object p0, p2, Le7/d$c;->a:Le7/d;

    .line 37
    .line 38
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    array-length p4, p1

    .line 54
    new-instance p4, Lwb/b;

    .line 55
    .line 56
    const-string p6, "SM"

    .line 57
    .line 58
    invoke-static {p3}, Le7/d;->a(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;)Lwb/f;

    .line 59
    .line 60
    .line 61
    move-result-object p3

    .line 62
    invoke-direct {p4, p6, p1, p3}, Lwb/b;-><init>(Ljava/lang/String;[BLwb/f;)V

    .line 63
    .line 64
    .line 65
    iput-object p0, p2, Le7/d$c;->a:Le7/d;

    .line 66
    .line 67
    iput v0, p2, Le7/d$c;->d:I

    .line 68
    .line 69
    invoke-virtual {p4, p2}, Lwb/b;->d(Lgi/c;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-ne p1, p5, :cond_3

    .line 74
    .line 75
    return-object p5

    .line 76
    :cond_3
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 80
    .line 81
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    return-object p0
.end method
