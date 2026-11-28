.class final Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchCatalogue(Ljava/lang/String;Lz9/f;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Ljava/util/Map;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1$WhenMappings;
    }
.end annotation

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
    c = "com.apple.android.music.mediaapi.repository.MediaApiSearchSessionImpl$searchCatalogue$1"
    f = "MediaApiSearchSessionImpl.kt"
    l = {
        0xc6,
        0xc7,
        0xca,
        0xcd
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $catalogueType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;

.field final synthetic $queryParams:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $searchTerm:Ljava/lang/String;

.field final synthetic $sectionType:Lz9/f;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Ljava/lang/String;Ljava/util/Map;Lz9/f;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lz9/f;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->$catalogueType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->$searchTerm:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->$queryParams:Ljava/util/Map;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->$sectionType:Lz9/f;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->$catalogueType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->$searchTerm:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->$queryParams:Ljava/util/Map;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->$sectionType:Lz9/f;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Ljava/lang/String;Ljava/util/Map;Lz9/f;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x4

    .line 6
    const/4 v3, 0x3

    .line 7
    const/4 v4, 0x2

    .line 8
    const/4 v5, 0x1

    .line 9
    if-eqz v1, :cond_4

    .line 10
    .line 11
    if-eq v1, v5, :cond_3

    .line 12
    .line 13
    if-eq v1, v4, :cond_2

    .line 14
    .line 15
    if-eq v1, v3, :cond_1

    .line 16
    .line 17
    if-ne v1, v2, :cond_0

    .line 18
    .line 19
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    .line 27
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p0

    .line 31
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto/16 :goto_5

    .line 39
    .line 40
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto/16 :goto_3

    .line 44
    .line 45
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->$catalogueType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;

    .line 49
    .line 50
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    aget p1, v1, p1

    .line 57
    .line 58
    if-eq p1, v5, :cond_9

    .line 59
    .line 60
    if-eq p1, v4, :cond_7

    .line 61
    .line 62
    if-ne p1, v3, :cond_6

    .line 63
    .line 64
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 65
    .line 66
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getMediaApi$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)Lw9/a;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->$searchTerm:Ljava/lang/String;

    .line 71
    .line 72
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->$queryParams:Ljava/util/Map;

    .line 73
    .line 74
    iput v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->label:I

    .line 75
    .line 76
    invoke-interface {p1, p0, v1, v3}, Lw9/a;->l(Lgi/c;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    if-ne p1, v0, :cond_5

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_5
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 84
    .line 85
    :goto_1
    move-object v1, p1

    .line 86
    goto :goto_6

    .line 87
    :cond_6
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getTAG$cp()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->$catalogueType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;

    .line 91
    .line 92
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    new-instance p1, Ljava/lang/RuntimeException;

    .line 96
    .line 97
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->$catalogueType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;

    .line 98
    .line 99
    new-instance v0, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    const-string v1, "Search Catalogue type not found or incorrect API "

    .line 102
    .line 103
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw p1

    .line 117
    :cond_7
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 118
    .line 119
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getMediaApi$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)Lw9/a;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->$searchTerm:Ljava/lang/String;

    .line 124
    .line 125
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->$queryParams:Ljava/util/Map;

    .line 126
    .line 127
    iput v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->label:I

    .line 128
    .line 129
    invoke-interface {p1, p0, v1, v2}, Lw9/a;->e0(Lgi/c;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    if-ne p1, v0, :cond_8

    .line 134
    .line 135
    goto :goto_4

    .line 136
    :cond_8
    :goto_2
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_9
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 140
    .line 141
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->access$getMediaApi$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)Lw9/a;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->$searchTerm:Ljava/lang/String;

    .line 146
    .line 147
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->$queryParams:Ljava/util/Map;

    .line 148
    .line 149
    iput v5, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->label:I

    .line 150
    .line 151
    invoke-interface {p1, p0, v1, v2}, Lw9/a;->k0(Lgi/c;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    if-ne p1, v0, :cond_a

    .line 156
    .line 157
    goto :goto_4

    .line 158
    :cond_a
    :goto_3
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 159
    .line 160
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/Search2Utils;->Companion:Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;

    .line 161
    .line 162
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 163
    .line 164
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->getScope()LNj/G;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    iput v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->label:I

    .line 169
    .line 170
    invoke-virtual {v1, p1, v2, p0}, Lcom/apple/android/music/mediaapi/repository/Search2Utils$Companion;->mergeStoreResultsWithLibrary(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    if-ne p1, v0, :cond_b

    .line 175
    .line 176
    :goto_4
    return-object v0

    .line 177
    :cond_b
    :goto_5
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 178
    .line 179
    goto :goto_1

    .line 180
    :goto_6
    if-eqz v1, :cond_c

    .line 181
    .line 182
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;

    .line 183
    .line 184
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->$sectionType:Lz9/f;

    .line 185
    .line 186
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;->$catalogueType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;

    .line 187
    .line 188
    const/4 v6, 0x0

    .line 189
    const/4 v4, 0x0

    .line 190
    const/16 v5, 0x8

    .line 191
    .line 192
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->postSearchCatalogueResults$default(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lz9/f;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;ILjava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    :cond_c
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 196
    .line 197
    return-object p0
.end method
