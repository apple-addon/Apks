.class public final Lcom/apple/android/music/playback/lease/UpdateAccountFlagRequestKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0012\n\u0002\u0008\u0005\u001a(\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0086@\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a#\u0010\t\u001a\u00020\u00082\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0002\u00a2\u0006\u0004\u0008\t\u0010\n\"\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Llb/b;",
        "",
        "",
        "",
        "flagsToUpdate",
        "Lcom/apple/android/music/playback/lease/model/AccountFlagsStatus;",
        "updateAccountFlags",
        "(Llb/b;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "createRequestBody",
        "(Ljava/util/Map;)[B",
        "TAG",
        "Ljava/lang/String;",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "UpdateAccountFlagRequest"


# direct methods
.method private static final createRequestBody(Ljava/util/Map;)[B
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;)[B"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlin/Pair;

    .line 2
    .line 3
    const-string v1, "flags"

    .line 4
    .line 5
    invoke-direct {v0, v1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v0}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    new-instance v0, Lcom/google/gson/Gson;

    .line 13
    .line 14
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p0}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v0, "toJson(...)"

    .line 22
    .line 23
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sget-object v0, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const-string v0, "getBytes(...)"

    .line 33
    .line 34
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-object p0
.end method

.method public static final updateAccountFlags(Llb/b;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llb/b;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/lease/model/AccountFlagsStatus;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of p0, p2, Lcom/apple/android/music/playback/lease/UpdateAccountFlagRequestKt$updateAccountFlags$1;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    move-object p0, p2

    .line 6
    check-cast p0, Lcom/apple/android/music/playback/lease/UpdateAccountFlagRequestKt$updateAccountFlags$1;

    .line 7
    .line 8
    iget v0, p0, Lcom/apple/android/music/playback/lease/UpdateAccountFlagRequestKt$updateAccountFlags$1;->label:I

    .line 9
    .line 10
    const/high16 v1, -0x80000000

    .line 11
    .line 12
    and-int v2, v0, v1

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    sub-int/2addr v0, v1

    .line 17
    iput v0, p0, Lcom/apple/android/music/playback/lease/UpdateAccountFlagRequestKt$updateAccountFlags$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p0, Lcom/apple/android/music/playback/lease/UpdateAccountFlagRequestKt$updateAccountFlags$1;

    .line 21
    .line 22
    invoke-direct {p0, p2}, Lcom/apple/android/music/playback/lease/UpdateAccountFlagRequestKt$updateAccountFlags$1;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, p0, Lcom/apple/android/music/playback/lease/UpdateAccountFlagRequestKt$updateAccountFlags$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, p0, Lcom/apple/android/music/playback/lease/UpdateAccountFlagRequestKt$updateAccountFlags$1;->label:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/playback/lease/UpdateAccountFlagRequestKt$updateAccountFlags$1;->L$0:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Lcom/apple/android/music/playback/lease/model/AccountFlagsStatus$Companion;

    .line 39
    .line 40
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    sget-object p2, Lcom/apple/android/music/playback/lease/model/AccountFlagsStatus;->Companion:Lcom/apple/android/music/playback/lease/model/AccountFlagsStatus$Companion;

    .line 59
    .line 60
    new-instance v1, Ltb/c$a;

    .line 61
    .line 62
    invoke-direct {v1}, Ltb/c$a;-><init>()V

    .line 63
    .line 64
    .line 65
    sget-object v3, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 66
    .line 67
    invoke-virtual {v1, v3}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 68
    .line 69
    .line 70
    const-string v3, "account-flags"

    .line 71
    .line 72
    iput-object v3, v1, Ltb/c$a;->a:Ljava/lang/String;

    .line 73
    .line 74
    const-string v3, "Content-Type"

    .line 75
    .line 76
    const-string v4, "application/json; charset=UTF-8"

    .line 77
    .line 78
    invoke-virtual {v1, v3, v4}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-static {p1}, Lcom/apple/android/music/playback/lease/UpdateAccountFlagRequestKt;->createRequestBody(Ljava/util/Map;)[B

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {v1, p1}, Ltb/c$a;->b([B)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1}, Ltb/c$a;->a()Ltb/b;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    iput-object p2, p0, Lcom/apple/android/music/playback/lease/UpdateAccountFlagRequestKt$updateAccountFlags$1;->L$0:Ljava/lang/Object;

    .line 93
    .line 94
    iput v2, p0, Lcom/apple/android/music/playback/lease/UpdateAccountFlagRequestKt$updateAccountFlags$1;->label:I

    .line 95
    .line 96
    invoke-static {p1, p0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    if-ne p0, v0, :cond_3

    .line 101
    .line 102
    return-object v0

    .line 103
    :cond_3
    move-object v5, p2

    .line 104
    move-object p2, p0

    .line 105
    move-object p0, v5

    .line 106
    :goto_1
    check-cast p2, Ltb/f;

    .line 107
    .line 108
    invoke-static {p2}, LH1/n;->i(Ltb/f;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0, p2}, Lcom/apple/android/music/playback/lease/model/AccountFlagsStatus$Companion;->toAccountFlagsStatus(Ltb/f;)Lcom/apple/android/music/playback/lease/model/AccountFlagsStatus;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    return-object p0
.end method
