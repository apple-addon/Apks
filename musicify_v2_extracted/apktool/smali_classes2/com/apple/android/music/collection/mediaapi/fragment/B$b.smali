.class public final Lcom/apple/android/music/collection/mediaapi/fragment/B$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/fragment/B;->d(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V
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
    c = "com.apple.android.music.collection.mediaapi.fragment.CollectionFragmentHelper$onAddToLibrarySuccessMLEvent$2"
    f = "CollectionFragmentHelper.kt"
    l = {
        0x46
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/util/Set;

.field public b:Lcom/apple/android/music/collection/mediaapi/fragment/B;

.field public c:Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

.field public d:Ljava/util/Iterator;

.field public e:I

.field public final synthetic f:Lcom/apple/android/music/collection/mediaapi/fragment/B;

.field public final synthetic g:Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/B;Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/fragment/B;",
            "Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/fragment/B$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;->f:Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;->g:Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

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
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;->f:Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;->g:Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/B;Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;->e:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;->f:Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;->d:Ljava/util/Iterator;

    .line 13
    .line 14
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;->c:Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 15
    .line 16
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;->b:Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 17
    .line 18
    iget-object v6, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;->a:Ljava/util/Set;

    .line 19
    .line 20
    check-cast v6, Ljava/util/Set;

    .line 21
    .line 22
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_3

    .line 26
    .line 27
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 30
    .line 31
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p0

    .line 35
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, v3, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 39
    .line 40
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;->g:Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 41
    .line 42
    iget-object v4, v1, LE9/b;->a:Ljava/lang/String;

    .line 43
    .line 44
    invoke-interface {p1, v4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getItemIndexesById(Ljava/lang/String;)Ljava/util/Set;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-eqz p1, :cond_a

    .line 49
    .line 50
    move-object v4, p1

    .line 51
    check-cast v4, Ljava/lang/Iterable;

    .line 52
    .line 53
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    move-object v5, v4

    .line 58
    move-object v4, v1

    .line 59
    move-object v1, v5

    .line 60
    move-object v6, p1

    .line 61
    move-object v5, v3

    .line 62
    :cond_2
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-eqz p1, :cond_9

    .line 67
    .line 68
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    check-cast p1, Ljava/lang/Number;

    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    iget-object v7, v5, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 79
    .line 80
    invoke-interface {v7, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getItemAtPos(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 81
    .line 82
    .line 83
    move-result-object v7

    .line 84
    if-eqz v7, :cond_2

    .line 85
    .line 86
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 87
    .line 88
    .line 89
    move-result-object v8

    .line 90
    if-nez v8, :cond_4

    .line 91
    .line 92
    new-instance v8, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 93
    .line 94
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 95
    .line 96
    .line 97
    move-result-object v9

    .line 98
    if-eqz v9, :cond_3

    .line 99
    .line 100
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 101
    .line 102
    .line 103
    move-result-wide v9

    .line 104
    goto :goto_1

    .line 105
    :cond_3
    iget-wide v9, v4, LE9/b;->b:J

    .line 106
    .line 107
    :goto_1
    invoke-direct {v8, v9, v10}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;-><init>(J)V

    .line 108
    .line 109
    .line 110
    :cond_4
    invoke-virtual {v8, v2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 114
    .line 115
    .line 116
    move-result v9

    .line 117
    if-eqz v9, :cond_5

    .line 118
    .line 119
    const/4 v9, 0x3

    .line 120
    goto :goto_2

    .line 121
    :cond_5
    move v9, v2

    .line 122
    :goto_2
    invoke-virtual {v8, v9}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v7, v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setLibraryAttributes(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V

    .line 126
    .line 127
    .line 128
    move-object v8, v6

    .line 129
    check-cast v8, Ljava/util/Set;

    .line 130
    .line 131
    iput-object v8, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;->a:Ljava/util/Set;

    .line 132
    .line 133
    iput-object v5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;->b:Lcom/apple/android/music/collection/mediaapi/fragment/B;

    .line 134
    .line 135
    iput-object v4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;->c:Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 136
    .line 137
    iput-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;->d:Ljava/util/Iterator;

    .line 138
    .line 139
    iput v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/B$b;->e:I

    .line 140
    .line 141
    iget-object v8, v5, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 142
    .line 143
    invoke-interface {v8, v7, p1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->onTrackAddedToLibrary(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    if-ne p1, v0, :cond_6

    .line 148
    .line 149
    return-object v0

    .line 150
    :cond_6
    :goto_3
    iget-object p1, v5, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 151
    .line 152
    invoke-interface {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    const/4 v7, 0x0

    .line 157
    if-eqz p1, :cond_7

    .line 158
    .line 159
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    goto :goto_4

    .line 164
    :cond_7
    move-object p1, v7

    .line 165
    :goto_4
    instance-of v8, p1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 166
    .line 167
    if-eqz v8, :cond_8

    .line 168
    .line 169
    move-object v7, p1

    .line 170
    check-cast v7, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 171
    .line 172
    :cond_8
    if-eqz v7, :cond_2

    .line 173
    .line 174
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLibraryItemCount()I

    .line 175
    .line 176
    .line 177
    move-result p1

    .line 178
    add-int/lit8 v8, p1, 0x1

    .line 179
    .line 180
    invoke-virtual {v7, v8}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->setLibraryItemCount(I)V

    .line 181
    .line 182
    .line 183
    invoke-static {p1}, LNj/K;->c(I)V

    .line 184
    .line 185
    .line 186
    goto :goto_0

    .line 187
    :cond_9
    move-object p1, v6

    .line 188
    :cond_a
    check-cast p1, Ljava/util/Collection;

    .line 189
    .line 190
    if-eqz p1, :cond_b

    .line 191
    .line 192
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 193
    .line 194
    .line 195
    move-result p0

    .line 196
    if-eqz p0, :cond_c

    .line 197
    .line 198
    :cond_b
    iget-object p0, v3, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 199
    .line 200
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->invalidateOptionsMenu()V

    .line 201
    .line 202
    .line 203
    iget-object p0, v3, Lcom/apple/android/music/collection/mediaapi/fragment/B;->a:Lcom/apple/android/music/common/BaseViewModel;

    .line 204
    .line 205
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->refreshData()V

    .line 206
    .line 207
    .line 208
    :cond_c
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 209
    .line 210
    return-object p0
.end method
