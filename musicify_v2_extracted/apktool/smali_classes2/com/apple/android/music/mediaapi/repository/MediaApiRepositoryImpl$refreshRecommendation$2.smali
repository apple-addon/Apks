.class final Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->refreshRecommendation(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$refreshRecommendation$2"
    f = "MediaApiRepositoryImpl.kt"
    l = {
        0x276
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "<anonymous>",
        "(LNj/G;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $recommendation:Lcom/apple/android/music/mediaapi/models/Recommendation;

.field final synthetic $urlQueryParams:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;


# direct methods
.method public constructor <init>(Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/models/Recommendation;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;",
            "Lcom/apple/android/music/mediaapi/models/Recommendation;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;->$urlQueryParams:Ljava/util/Map;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;->$recommendation:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;->$urlQueryParams:Ljava/util/Map;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;->$recommendation:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;-><init>(Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/models/Recommendation;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;->label:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;->$urlQueryParams:Ljava/util/Map;

    .line 26
    .line 27
    const-string v1, "action"

    .line 28
    .line 29
    const-string v3, "refresh"

    .line 30
    .line 31
    invoke-interface {p1, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 35
    .line 36
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$getMediaApi(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Lw9/a;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;->$recommendation:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;->$urlQueryParams:Ljava/util/Map;

    .line 50
    .line 51
    iput v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;->label:I

    .line 52
    .line 53
    invoke-interface {p1, p0, v1, v3}, Lw9/a;->P(Lgi/c;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-ne p1, v0, :cond_2

    .line 58
    .line 59
    return-object v0

    .line 60
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 61
    .line 62
    const/4 v0, 0x0

    .line 63
    if-eqz p1, :cond_3

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    move-object v1, v0

    .line 71
    :goto_1
    if-eqz v1, :cond_8

    .line 72
    .line 73
    array-length v1, v1

    .line 74
    if-nez v1, :cond_4

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 78
    .line 79
    invoke-static {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$getCache$p(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Lcom/apple/android/music/mediaapi/cache/MediaApiCache;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/cache/MediaApiCache;->c()Lp9/k;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;->$recommendation:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 88
    .line 89
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;->$recommendation:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 97
    .line 98
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getParentId()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    invoke-interface {v1, v2, v3}, Lp9/k;->c(Ljava/lang/String;Ljava/lang/String;)Lp9/b;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    const/4 v3, 0x0

    .line 110
    if-eqz p1, :cond_5

    .line 111
    .line 112
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    if-eqz v4, :cond_5

    .line 117
    .line 118
    aget-object v0, v4, v3

    .line 119
    .line 120
    :cond_5
    const-string v4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Recommendation"

    .line 121
    .line 122
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 126
    .line 127
    if-eqz v2, :cond_6

    .line 128
    .line 129
    iget v3, v2, Lp9/b;->d:I

    .line 130
    .line 131
    new-instance v4, Ljava/lang/Integer;

    .line 132
    .line 133
    invoke-direct {v4, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 134
    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_6
    new-instance v4, Ljava/lang/Integer;

    .line 138
    .line 139
    invoke-direct {v4, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 140
    .line 141
    .line 142
    :goto_2
    invoke-virtual {v0, v4}, Lcom/apple/android/music/mediaapi/models/Recommendation;->setIndex(Ljava/lang/Integer;)V

    .line 143
    .line 144
    .line 145
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 146
    .line 147
    invoke-static {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$getTAG$p(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;->$recommendation:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 151
    .line 152
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;->$recommendation:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 156
    .line 157
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getParentId()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    if-eqz v2, :cond_7

    .line 161
    .line 162
    iget v0, v2, Lp9/b;->d:I

    .line 163
    .line 164
    new-instance v2, Ljava/lang/Integer;

    .line 165
    .line 166
    invoke-direct {v2, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 167
    .line 168
    .line 169
    :cond_7
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$refreshRecommendation$2;->$recommendation:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 170
    .line 171
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    invoke-interface {v1, p0}, Lp9/k;->a(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    :cond_8
    :goto_3
    return-object p1
.end method
