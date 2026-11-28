.class public final LEa/n;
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
    c = "com.apple.android.music.search.google.VoiceSearchHelper$searchTopResult$2"
    f = "VoiceSearchHelper.kt"
    l = {
        0x207
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchData;

.field public final synthetic c:LEa/b$b;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchData;LEa/b$b;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchData;",
            "LEa/b$b;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LEa/n;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LEa/n;->b:Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchData;

    .line 2
    .line 3
    iput-object p2, p0, LEa/n;->c:LEa/b$b;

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
    new-instance p1, LEa/n;

    .line 2
    .line 3
    iget-object v0, p0, LEa/n;->b:Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchData;

    .line 4
    .line 5
    iget-object p0, p0, LEa/n;->c:LEa/b$b;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, LEa/n;-><init>(Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchData;LEa/b$b;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, LEa/n;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LEa/n;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LEa/n;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v6, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 3
    .line 4
    iget v1, p0, LEa/n;->a:I

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    if-ne v1, v2, :cond_0

    .line 10
    .line 11
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 18
    .line 19
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw v0

    .line 23
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, LEa/n;->b:Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchData;

    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchData;->getType()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/responses/search/VoiceSearchData;->getId()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    sget-object v4, LEa/b;->a:LEa/b;

    .line 37
    .line 38
    sget-object v4, LEa/b$c;->ARTIST:LEa/b$c;

    .line 39
    .line 40
    invoke-virtual {v4}, LEa/b$c;->g()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_3

    .line 49
    .line 50
    sget-object v0, LEa/b;->a:LEa/b;

    .line 51
    .line 52
    new-instance v7, LEa/n$a;

    .line 53
    .line 54
    invoke-static {v0}, LEa/b;->b(LEa/b;)Lw9/a;

    .line 55
    .line 56
    .line 57
    move-result-object v9

    .line 58
    const-string v12, "getArtistDefaultPlayableContent(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"

    .line 59
    .line 60
    const/4 v13, 0x0

    .line 61
    const/4 v8, 0x3

    .line 62
    const-class v10, Lw9/a;

    .line 63
    .line 64
    const-string v11, "getArtistDefaultPlayableContent"

    .line 65
    .line 66
    invoke-direct/range {v7 .. v13}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    new-instance v4, Ljava/util/HashMap;

    .line 70
    .line 71
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 72
    .line 73
    .line 74
    iput v2, p0, LEa/n;->a:I

    .line 75
    .line 76
    move-object v3, v1

    .line 77
    iget-object v1, p0, LEa/n;->c:LEa/b$b;

    .line 78
    .line 79
    move-object v5, p0

    .line 80
    move-object v2, v7

    .line 81
    invoke-static/range {v0 .. v5}, LEa/b;->c(LEa/b;LEa/b$b;LEa/n$a;Ljava/lang/String;Ljava/util/HashMap;Lgi/c;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    if-ne v0, v6, :cond_2

    .line 86
    .line 87
    return-object v6

    .line 88
    :cond_2
    :goto_0
    sget-object v0, LEa/b;->b:Ljava/lang/String;

    .line 89
    .line 90
    const-string v1, "Artist"

    .line 91
    .line 92
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    invoke-static {v0}, LNj/K;->c(I)V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_3
    move-object v3, v1

    .line 101
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    check-cast v1, Ljava/util/Collection;

    .line 106
    .line 107
    invoke-static {v1}, Lkb/l;->b(Ljava/util/Collection;)LMh/a;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    new-instance v2, LEa/l;

    .line 112
    .line 113
    iget-object v4, p0, LEa/n;->c:LEa/b$b;

    .line 114
    .line 115
    invoke-direct {v2, v3, v0, v4}, LEa/l;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    new-instance v3, LEa/m;

    .line 119
    .line 120
    invoke-direct {v3, v4, v0}, LEa/m;-><init>(Ljava/lang/Object;I)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1, v2, v3}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 124
    .line 125
    .line 126
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 127
    .line 128
    return-object v0
.end method
