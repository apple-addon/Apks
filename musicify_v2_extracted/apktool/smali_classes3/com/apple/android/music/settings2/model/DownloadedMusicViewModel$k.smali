.class public final Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$k;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->resolveArtwork()V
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
    c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel$resolveArtwork$2"
    f = "DownloadedMusicViewModel.kt"
    l = {
        0x1d7
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;


# direct methods
.method public constructor <init>(Ljava/util/Map;Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;",
            "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$k;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$k;->b:Ljava/util/Map;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$k;->c:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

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
    new-instance p1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$k;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$k;->b:Ljava/util/Map;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$k;->c:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$k;-><init>(Ljava/util/Map;Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$k;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$k;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$k;->a:I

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
    goto/16 :goto_1

    .line 14
    .line 15
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 18
    .line 19
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p0

    .line 23
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    new-instance p1, Ljava/util/ArrayList;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$k;->b:Ljava/util/Map;

    .line 29
    .line 30
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    invoke-direct {p1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 35
    .line 36
    .line 37
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    iget-object v4, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$k;->c:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 50
    .line 51
    if-eqz v3, :cond_2

    .line 52
    .line 53
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    check-cast v3, Ljava/util/Map$Entry;

    .line 58
    .line 59
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    check-cast v5, Ljava/lang/String;

    .line 64
    .line 65
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    check-cast v3, Lcom/apple/android/music/model/CollectionItemView;

    .line 70
    .line 71
    new-instance v6, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 72
    .line 73
    new-instance v7, Landroidx/lifecycle/MutableLiveData;

    .line 74
    .line 75
    invoke-direct {v7}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-direct {v6, v3, v7, v2}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroidx/lifecycle/MutableLiveData;Z)V

    .line 79
    .line 80
    .line 81
    sget-object v7, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 82
    .line 83
    invoke-static {v4, v3}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->access$artworkVariantOf(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/model/ArtworkVariantType;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-virtual {v7, v6, v3}, Lcom/apple/android/music/common/N;->x(Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v6}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->notifyInitialImageUrl()V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v6}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;->getLiveImageUrls()Landroidx/lifecycle/H;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    invoke-static {v3}, Landroidx/lifecycle/n;->a(Landroidx/lifecycle/H;)LQj/g;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    new-instance v4, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$k$b;

    .line 102
    .line 103
    invoke-direct {v4, v3, v5}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$k$b;-><init>(LQj/g;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_2
    sget v1, LQj/O;->a:I

    .line 111
    .line 112
    new-instance v1, LRj/l;

    .line 113
    .line 114
    sget-object v3, Lei/f;->a:Lei/f;

    .line 115
    .line 116
    sget-object v5, LPj/a;->SUSPEND:LPj/a;

    .line 117
    .line 118
    const/4 v6, -0x2

    .line 119
    invoke-direct {v1, p1, v3, v6, v5}, LRj/l;-><init>(Ljava/lang/Iterable;Lei/e;ILPj/a;)V

    .line 120
    .line 121
    .line 122
    new-instance p1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$k$a;

    .line 123
    .line 124
    invoke-direct {p1, v4}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$k$a;-><init>(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)V

    .line 125
    .line 126
    .line 127
    iput v2, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$k;->a:I

    .line 128
    .line 129
    invoke-virtual {v1, p1, p0}, LRj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    if-ne p0, v0, :cond_3

    .line 134
    .line 135
    return-object v0

    .line 136
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 137
    .line 138
    return-object p0
.end method
