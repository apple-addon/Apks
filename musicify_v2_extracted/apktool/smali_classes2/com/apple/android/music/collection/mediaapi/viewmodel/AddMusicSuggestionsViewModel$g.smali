.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$g;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->getUserFavoriteTracks()Landroidx/lifecycle/MutableLiveData;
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
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel$getUserFavoriteTracks$2"
    f = "AddMusicSuggestionsViewModel.kt"
    l = {
        0x154,
        0x163
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LN6/f$a;

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;


# direct methods
.method public constructor <init>(LN6/f$a;Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN6/f$a;",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$g;->b:LN6/f$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$g;->c:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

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
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$g;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$g;->b:LN6/f$a;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$g;->c:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$g;-><init>(LN6/f$a;Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$g;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$g;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$g;->c:Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$g;->b:LN6/f$a;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x1

    .line 11
    const/4 v6, 0x2

    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    if-eq v1, v5, :cond_1

    .line 15
    .line 16
    if-ne v1, v6, :cond_0

    .line 17
    .line 18
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto/16 :goto_3

    .line 22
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
    goto :goto_0

    .line 35
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-nez p1, :cond_4

    .line 43
    .line 44
    iget-object p0, v3, LN6/h$a;->a:LN6/l;

    .line 45
    .line 46
    iget-object p1, p0, LN6/l;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;

    .line 47
    .line 48
    if-eqz p1, :cond_3

    .line 49
    .line 50
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 51
    .line 52
    .line 53
    iput-object v4, p0, LN6/l;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;

    .line 54
    .line 55
    :cond_3
    iput-object v4, v3, LN6/h$a;->a:LN6/l;

    .line 56
    .line 57
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    .line 59
    return-object p0

    .line 60
    :cond_4
    new-instance v1, LN6/f;

    .line 61
    .line 62
    invoke-direct {v1, v3}, LN6/f;-><init>(LN6/f$a;)V

    .line 63
    .line 64
    .line 65
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 66
    .line 67
    invoke-virtual {p1, v1}, Lcom/apple/android/medialibrary/library/a;->g(LN6/g;)Lzh/m;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iput v5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$g;->a:I

    .line 72
    .line 73
    invoke-static {p1, p0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    if-ne p1, v0, :cond_5

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_5
    :goto_0
    const-string v1, "toSuspendable(...)"

    .line 81
    .line 82
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 86
    .line 87
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 88
    .line 89
    const/4 v5, 0x0

    .line 90
    const/16 v7, 0x14

    .line 91
    .line 92
    invoke-direct {v1, v5, v7}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;-><init>(II)V

    .line 93
    .line 94
    .line 95
    invoke-static {p1, v5, v1, v6}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 100
    .line 101
    .line 102
    iget-object p1, v3, LN6/h$a;->a:LN6/l;

    .line 103
    .line 104
    iget-object v5, p1, LN6/l;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;

    .line 105
    .line 106
    if-eqz v5, :cond_6

    .line 107
    .line 108
    invoke-virtual {v5}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 109
    .line 110
    .line 111
    iput-object v4, p1, LN6/l;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVSortDescriptor;

    .line 112
    .line 113
    :cond_6
    iput-object v4, v3, LN6/h$a;->a:LN6/l;

    .line 114
    .line 115
    if-eqz v1, :cond_b

    .line 116
    .line 117
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    if-eqz p1, :cond_b

    .line 125
    .line 126
    array-length p1, p1

    .line 127
    if-nez p1, :cond_7

    .line 128
    .line 129
    goto :goto_4

    .line 130
    :cond_7
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    if-eqz p1, :cond_8

    .line 135
    .line 136
    array-length p1, p1

    .line 137
    new-instance v3, Ljava/lang/Integer;

    .line 138
    .line 139
    invoke-direct {v3, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_8
    move-object v3, v4

    .line 144
    :goto_1
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 148
    .line 149
    .line 150
    move-result p1

    .line 151
    const/4 v3, 0x4

    .line 152
    if-le p1, v3, :cond_b

    .line 153
    .line 154
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->access$getMLikedTracksResult(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    if-eqz v3, :cond_9

    .line 163
    .line 164
    invoke-static {v3}, Lbi/n;->p0([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    :cond_9
    invoke-virtual {p1, v4}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    iput v6, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel$g;->a:I

    .line 176
    .line 177
    invoke-static {v2, p1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->access$queryEntitiesFromServer(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    if-ne p1, v0, :cond_a

    .line 182
    .line 183
    :goto_2
    return-object v0

    .line 184
    :cond_a
    :goto_3
    check-cast p1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 185
    .line 186
    if-eqz p1, :cond_b

    .line 187
    .line 188
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->access$getMLikedTracksResult(Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    invoke-static {p1}, Lbi/n;->p0([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    :cond_b
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 200
    .line 201
    return-object p0
.end method
