.class public final Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$j;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->reloadFromCloudServiceEvent()V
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
    c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$reloadFromCloudServiceEvent$1"
    f = "BaseCollectionViewModel.kt"
    l = {
        0x381
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

.field public final synthetic c:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
            "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel<",
            "TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$j;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$j;->b:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$j;->c:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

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
    new-instance p1, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$j;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$j;->b:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$j;->c:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$j;-><init>(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$j;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$j;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$j;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$j;->c:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$j;->a:I

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v2, :cond_1

    .line 9
    .line 10
    if-ne v2, v3, :cond_0

    .line 11
    .line 12
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :try_start_1
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iget-object v2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$j;->b:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 34
    .line 35
    invoke-interface {p1, v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntityWithFlow(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)LQj/g;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance v2, LQj/a0;

    .line 40
    .line 41
    invoke-direct {v2, p1}, LQj/a0;-><init>(LQj/g;)V

    .line 42
    .line 43
    .line 44
    iput v3, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$j;->a:I

    .line 45
    .line 46
    new-instance p1, Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-static {v2, p1, p0}, Lcom/apple/android/music/library3/Q0;->G(LQj/a0;Ljava/util/Collection;Lgi/c;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-ne p1, v1, :cond_2

    .line 56
    .line 57
    return-object v1

    .line 58
    :cond_2
    :goto_0
    check-cast p1, Ljava/util/List;

    .line 59
    .line 60
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    invoke-interface {p1, p0}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    :cond_3
    :goto_1
    invoke-interface {p0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    const/4 v2, 0x0

    .line 73
    if-eqz v1, :cond_4

    .line 74
    .line 75
    invoke-interface {p0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    move-object v4, v1

    .line 80
    check-cast v4, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 81
    .line 82
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getSources()Ljava/util/Set;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    if-eqz v5, :cond_3

    .line 87
    .line 88
    new-instance v6, Ljava/lang/Integer;

    .line 89
    .line 90
    invoke-direct {v6, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 91
    .line 92
    .line 93
    invoke-interface {v5, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    if-ne v5, v3, :cond_3

    .line 98
    .line 99
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    if-eqz v4, :cond_3

    .line 104
    .line 105
    array-length v4, v4

    .line 106
    if-nez v4, :cond_5

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_4
    move-object v1, v2

    .line 110
    :cond_5
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 111
    .line 112
    if-nez v1, :cond_9

    .line 113
    .line 114
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    invoke-interface {p1, p0}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    :cond_6
    :goto_2
    invoke-interface {p0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    if-eqz p1, :cond_7

    .line 127
    .line 128
    invoke-interface {p0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    move-object v1, p1

    .line 133
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 134
    .line 135
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    if-eqz v1, :cond_6

    .line 140
    .line 141
    array-length v1, v1

    .line 142
    if-nez v1, :cond_8

    .line 143
    .line 144
    goto :goto_2

    .line 145
    :cond_7
    move-object p1, v2

    .line 146
    :cond_8
    move-object v1, p1

    .line 147
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 148
    .line 149
    :cond_9
    if-eqz v1, :cond_a

    .line 150
    .line 151
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    if-eqz p0, :cond_a

    .line 156
    .line 157
    invoke-static {p0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_a
    move-object p0, v2

    .line 165
    :goto_3
    if-eqz p0, :cond_b

    .line 166
    .line 167
    move-object v2, p0

    .line 168
    :cond_b
    if-nez v2, :cond_c

    .line 169
    .line 170
    invoke-static {}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 174
    .line 175
    return-object p0

    .line 176
    :cond_c
    invoke-virtual {v0, v2}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->reconcileFromResync(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 177
    .line 178
    .line 179
    invoke-static {v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->access$getLibraryStateMachine$p(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LF7/x;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    iget-object p1, p0, LF7/x;->d:LE7/r;

    .line 184
    .line 185
    invoke-virtual {p1}, LE7/r;->a()LNj/J0;

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0}, LF7/x;->e()V

    .line 189
    .line 190
    .line 191
    invoke-static {v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->access$getLoadTrigger$p(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    sget-object p1, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g$a;->a:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$g$a;

    .line 196
    .line 197
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    invoke-static {v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->access$publishContainerState(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)V

    .line 201
    .line 202
    .line 203
    invoke-static {}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 207
    .line 208
    .line 209
    goto :goto_4

    .line 210
    :catch_0
    invoke-static {}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 214
    .line 215
    return-object p0

    .line 216
    :catch_1
    move-exception p0

    .line 217
    throw p0
.end method
