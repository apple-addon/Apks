.class public final Lub/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lub/f;


# virtual methods
.method public final a(Lcom/apple/android/music/storeapi/modelprivate/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/modelprivate/Request;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_4

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getExternalAppIntegrity()Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    goto :goto_2

    .line 14
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getUri()Landroid/net/Uri;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    const-string v0, "paths"

    .line 26
    .line 27
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    instance-of v0, p0, Ljava/util/List;

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    check-cast p0, Ljava/util/List;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 p0, 0x0

    .line 39
    :goto_0
    if-eqz p0, :cond_3

    .line 40
    .line 41
    check-cast p0, Ljava/lang/Iterable;

    .line 42
    .line 43
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    :cond_2
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Ljava/lang/String;

    .line 58
    .line 59
    const/4 v1, 0x0

    .line 60
    invoke-static {p2, v0, v1}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_2

    .line 65
    .line 66
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iget-object v0, v0, Llb/b;->p:Lai/t;

    .line 71
    .line 72
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    check-cast v0, Ljb/s;

    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v0}, Llb/b;->g()Lcom/apple/android/music/storeapi/stores/interfaces/EncryptedKeyStoreInterface;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const-string v1, "appIntegrityToken"

    .line 90
    .line 91
    invoke-interface {v0, v1}, Lcom/apple/android/music/storeapi/stores/interfaces/EncryptedKeyStoreInterface;->getKey(Ljava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    if-eqz v0, :cond_2

    .line 96
    .line 97
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    const-string v2, "x-apple-client-app-verification"

    .line 102
    .line 103
    invoke-virtual {v1, v2, v0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-virtual {v1}, Llb/a;->a()LCk/b0;

    .line 115
    .line 116
    .line 117
    const-string v1, "com.apple.android.music"

    .line 118
    .line 119
    const-string v2, "app-context"

    .line 120
    .line 121
    invoke-virtual {v0, v2, v1}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 126
    .line 127
    return-object p0

    .line 128
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
    .line 130
    return-object p0
.end method

.method public final b(Lcom/apple/android/music/storeapi/modelprivate/Request;)V
    .locals 0

    .line 1
    return-void
.end method
