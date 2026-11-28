.class public final Lkb/j;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.adapters.LookupRxBridge$lookupItemUrlsById$1$1"
    f = "LookupRxBridge.kt"
    l = {
        0x4e
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/model/UrlVariants;

.field public b:I

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:LMh/a$a;


# direct methods
.method public constructor <init>(LMh/a$a;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lkb/j;->c:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p1, p0, Lkb/j;->d:LMh/a$a;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lkb/j;

    .line 2
    .line 3
    iget-object v0, p0, Lkb/j;->c:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lkb/j;->d:LMh/a$a;

    .line 6
    .line 7
    invoke-direct {p1, p0, v0, p2}, Lkb/j;-><init>(LMh/a$a;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lkb/j;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lkb/j;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lkb/j;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lkb/j;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lkb/j;->c:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lkb/j;->d:LMh/a$a;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v4, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, Lkb/j;->a:Lcom/apple/android/music/model/UrlVariants;

    .line 15
    .line 16
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_0
    move-exception v0

    .line 21
    move-object p0, v0

    .line 22
    goto/16 :goto_3

    .line 23
    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    new-instance v5, Lcom/apple/android/music/model/UrlVariants;

    .line 36
    .line 37
    const/4 v8, 0x0

    .line 38
    const/4 v9, 0x0

    .line 39
    const/4 v6, 0x0

    .line 40
    const/4 v7, 0x0

    .line 41
    const/16 v10, 0xf

    .line 42
    .line 43
    const/4 v11, 0x0

    .line 44
    invoke-direct/range {v5 .. v11}, Lcom/apple/android/music/model/UrlVariants;-><init>(Lcom/apple/android/music/model/AssetUrls;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 45
    .line 46
    .line 47
    :try_start_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 48
    .line 49
    .line 50
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    const-string v1, "url"

    .line 55
    .line 56
    iput-object v5, p0, Lkb/j;->a:Lcom/apple/android/music/model/UrlVariants;

    .line 57
    .line 58
    iput v4, p0, Lkb/j;->b:I

    .line 59
    .line 60
    const/16 v4, 0x8

    .line 61
    .line 62
    invoke-static {p1, v1, p0, v4}, Lzb/j;->b(Ljava/util/List;Ljava/lang/String;Lgi/i;I)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    if-ne p1, v0, :cond_2

    .line 67
    .line 68
    return-object v0

    .line 69
    :cond_2
    move-object p0, v5

    .line 70
    :goto_0
    check-cast p1, Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 71
    .line 72
    if-eqz p1, :cond_3

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsInputStream()Ljava/io/InputStream;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    const/4 p1, 0x0

    .line 80
    :goto_1
    if-nez p1, :cond_5

    .line 81
    .line 82
    invoke-virtual {v3}, LMh/a$a;->e()Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-nez p1, :cond_4

    .line 87
    .line 88
    invoke-virtual {v3, p0}, LMh/a$a;->a(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    .line 93
    return-object p0

    .line 94
    :cond_5
    new-instance v0, LBc/b;

    .line 95
    .line 96
    const/16 v1, 0x8

    .line 97
    .line 98
    invoke-direct {v0, v1}, LBc/b;-><init>(I)V

    .line 99
    .line 100
    .line 101
    invoke-static {v0}, Lgk/s;->a(Loi/l;)Lgk/r;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    sget-object v1, Lcom/apple/android/music/model/LookupUrlsResponse;->Companion:Lcom/apple/android/music/model/LookupUrlsResponse$Companion;

    .line 106
    .line 107
    invoke-virtual {v1}, Lcom/apple/android/music/model/LookupUrlsResponse$Companion;->serializer()Lbk/c;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-static {v0, v1, p1}, LFd/d;->e(Lgk/r;Lbk/c;Ljava/io/InputStream;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    check-cast p1, Lcom/apple/android/music/model/LookupUrlsResponse;

    .line 116
    .line 117
    invoke-virtual {p1}, Lcom/apple/android/music/model/LookupUrlsResponse;->getResults()Ljava/util/Map;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    check-cast p1, Lcom/apple/android/music/model/UrlVariants;

    .line 126
    .line 127
    if-nez p1, :cond_6

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_6
    move-object p0, p1

    .line 131
    :goto_2
    invoke-virtual {v3}, LMh/a$a;->e()Z

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    if-nez p1, :cond_7

    .line 136
    .line 137
    invoke-virtual {v3, p0}, LMh/a$a;->a(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 138
    .line 139
    .line 140
    goto :goto_4

    .line 141
    :goto_3
    invoke-virtual {v3}, LMh/a$a;->e()Z

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    if-nez p1, :cond_7

    .line 146
    .line 147
    invoke-virtual {v3, p0}, LMh/a$a;->c(Ljava/lang/Throwable;)Z

    .line 148
    .line 149
    .line 150
    move-result p1

    .line 151
    if-nez p1, :cond_7

    .line 152
    .line 153
    invoke-static {p0}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 154
    .line 155
    .line 156
    :cond_7
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 157
    .line 158
    return-object p0
.end method
