.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getPlaylistContainersWithItemToAdd()Landroidx/lifecycle/MutableLiveData;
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
    c = "com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$getPlaylistContainersWithItemToAdd$1"
    f = "SelectPlaylistViewModel.kt"
    l = {
        0x126
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:LN6/i;

.field public final synthetic d:Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;


# direct methods
.method public constructor <init>(LN6/i;Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$d;->c:LN6/i;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$d;->d:Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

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
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$d;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$d;->c:LN6/i;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$d;->d:Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$d;-><init>(LN6/i;Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$d;->b:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$d;->a:I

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
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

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
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$d;->b:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, LNj/G;

    .line 28
    .line 29
    :try_start_1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-nez p1, :cond_2

    .line 34
    .line 35
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$d;->c:LN6/i;

    .line 42
    .line 43
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 44
    .line 45
    invoke-virtual {p1, v1}, Lcom/apple/android/medialibrary/library/a;->R(LN6/g;)Lzh/m;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$d;->a:I

    .line 50
    .line 51
    invoke-static {p1, p0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-ne p1, v0, :cond_3

    .line 56
    .line 57
    return-object v0

    .line 58
    :cond_3
    :goto_0
    const-string v0, "toSuspendable(...)"

    .line 59
    .line 60
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    check-cast p1, Lcom/apple/android/medialibrary/results/l;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 64
    .line 65
    :try_start_2
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-lez v0, :cond_5

    .line 70
    .line 71
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 72
    .line 73
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    const/4 v2, 0x0

    .line 84
    :goto_1
    if-ge v2, v1, :cond_4

    .line 85
    .line 86
    invoke-virtual {p1, v2}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 91
    .line 92
    .line 93
    move-result-wide v3

    .line 94
    new-instance v5, Ljava/lang/Long;

    .line 95
    .line 96
    invoke-direct {v5, v3, v4}, Ljava/lang/Long;-><init>(J)V

    .line 97
    .line 98
    .line 99
    invoke-interface {v0, v5}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    add-int/lit8 v2, v2, 0x1

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :catchall_0
    move-exception p0

    .line 106
    goto :goto_2

    .line 107
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$d;->d:Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 108
    .line 109
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->access$getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 114
    .line 115
    .line 116
    :cond_5
    :try_start_3
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 117
    .line 118
    .line 119
    goto :goto_3

    .line 120
    :goto_2
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 121
    .line 122
    .line 123
    throw p0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 124
    :catch_0
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 128
    .line 129
    return-object p0
.end method
