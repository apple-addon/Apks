.class public final Lcom/apple/android/music/library/LibraryDetailsViewModel$f;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/LibraryDetailsViewModel;->loadData()V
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
    c = "com.apple.android.music.library.LibraryDetailsViewModel$loadData$1"
    f = "LibraryDetailsViewModel.kt"
    l = {
        0x13c,
        0x13d
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/medialibrary/library/MediaLibrary;

.field public b:I

.field public final synthetic c:Lcom/apple/android/music/library/LibraryDetailsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library/LibraryDetailsViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/library/LibraryDetailsViewModel$f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$f;->c:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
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
    new-instance p1, Lcom/apple/android/music/library/LibraryDetailsViewModel$f;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$f;->c:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel$f;-><init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel$f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$f;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$f;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$f;->c:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v5, :cond_1

    .line 13
    .line 14
    if-ne v1, v4, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$f;->a:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 17
    .line 18
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto :goto_3

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$f;->a:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 31
    .line 32
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    move-object p1, v1

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-eqz p1, :cond_8

    .line 45
    .line 46
    move-object v1, p1

    .line 47
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 48
    .line 49
    iget-object v1, v1, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 50
    .line 51
    sget-object v6, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ITEMS_INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 52
    .line 53
    if-ne v1, v6, :cond_3

    .line 54
    .line 55
    iget-object v1, v2, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->detailTypeSection:Lcom/apple/android/music/library/model/LibrarySections;

    .line 56
    .line 57
    sget-object v6, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 58
    .line 59
    if-ne v1, v6, :cond_3

    .line 60
    .line 61
    invoke-virtual {v2, v5}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->showError(I)V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_4

    .line 65
    .line 66
    :cond_3
    invoke-static {v2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$shouldLoadData(Lcom/apple/android/music/library/LibraryDetailsViewModel;)Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_9

    .line 71
    .line 72
    invoke-static {v2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$hideProgressLoader(Lcom/apple/android/music/library/LibraryDetailsViewModel;)V

    .line 73
    .line 74
    .line 75
    invoke-static {v2, v5}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$setLoadInProgress$p(Lcom/apple/android/music/library/LibraryDetailsViewModel;Z)V

    .line 76
    .line 77
    .line 78
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$f;->a:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 79
    .line 80
    iput v5, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$f;->b:I

    .line 81
    .line 82
    invoke-static {v2, p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$setupDetailPage(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    if-ne v1, v0, :cond_4

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_4
    :goto_0
    iget-object v1, v2, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->detailTypeSection:Lcom/apple/android/music/library/model/LibrarySections;

    .line 90
    .line 91
    invoke-virtual {v2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddItemToPlaylistMode()Z

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    if-nez v6, :cond_5

    .line 96
    .line 97
    invoke-virtual {v2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDownloadedMusicMode()Z

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    if-eqz v6, :cond_5

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_5
    const/4 v5, 0x0

    .line 105
    :goto_1
    invoke-static {v1, v5}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->isEntityEmpty(Lcom/apple/android/music/library/model/LibrarySections;Z)Lzh/m;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$f;->a:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 110
    .line 111
    iput v4, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$f;->b:I

    .line 112
    .line 113
    invoke-static {v1, p0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    if-ne p0, v0, :cond_6

    .line 118
    .line 119
    :goto_2
    return-object v0

    .line 120
    :cond_6
    move-object v7, p1

    .line 121
    move-object p1, p0

    .line 122
    move-object p0, v7

    .line 123
    :goto_3
    const-string v0, "toSuspendable(...)"

    .line 124
    .line 125
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    check-cast p1, Ljava/lang/Boolean;

    .line 129
    .line 130
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    if-eqz p1, :cond_9

    .line 135
    .line 136
    iget-object p1, v2, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->detailTypeSection:Lcom/apple/android/music/library/model/LibrarySections;

    .line 137
    .line 138
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 139
    .line 140
    if-ne p1, v0, :cond_7

    .line 141
    .line 142
    invoke-interface {p0}, Lcom/apple/android/medialibrary/library/MediaLibrary;->state()Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-interface {p0}, Lcom/apple/android/medialibrary/library/MediaLibrary;->c()Lcom/apple/android/medialibrary/results/h;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 151
    .line 152
    if-ne p1, v0, :cond_7

    .line 153
    .line 154
    if-eqz p0, :cond_7

    .line 155
    .line 156
    sget-object p1, Lcom/apple/android/medialibrary/results/h$a;->InitialLoadContainersFailed:Lcom/apple/android/medialibrary/results/h$a;

    .line 157
    .line 158
    iget-object p0, p0, Lcom/apple/android/medialibrary/results/h;->a:Lcom/apple/android/medialibrary/results/h$a;

    .line 159
    .line 160
    if-ne p0, p1, :cond_7

    .line 161
    .line 162
    const/4 p0, 0x4

    .line 163
    invoke-virtual {v2, p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->showError(I)V

    .line 164
    .line 165
    .line 166
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 167
    .line 168
    return-object p0

    .line 169
    :cond_7
    invoke-virtual {v2, v3}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->showError(I)V

    .line 170
    .line 171
    .line 172
    goto :goto_4

    .line 173
    :cond_8
    invoke-virtual {v2, v3}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->showError(I)V

    .line 174
    .line 175
    .line 176
    :cond_9
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 177
    .line 178
    return-object p0
.end method
