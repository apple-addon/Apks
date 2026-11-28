.class public final LF7/B;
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
    c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$onAddToLibrarySuccess$2"
    f = "CollectionLibraryStateMachine.kt"
    l = {
        0x29a
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LF7/x;

.field public b:Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

.field public c:Ljava/util/Iterator;

.field public d:I

.field public final synthetic e:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:LF7/x;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;


# direct methods
.method public constructor <init>(Ljava/util/Set;LF7/x;Ljava/lang/String;Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;",
            "LF7/x;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LF7/B;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LF7/B;->e:Ljava/util/Set;

    .line 2
    .line 3
    iput-object p2, p0, LF7/B;->f:LF7/x;

    .line 4
    .line 5
    iput-object p3, p0, LF7/B;->g:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, LF7/B;->h:Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, LF7/B;

    .line 2
    .line 3
    iget-object v3, p0, LF7/B;->g:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v4, p0, LF7/B;->h:Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 6
    .line 7
    iget-object v1, p0, LF7/B;->e:Ljava/util/Set;

    .line 8
    .line 9
    iget-object v2, p0, LF7/B;->f:LF7/x;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LF7/B;-><init>(Ljava/util/Set;LF7/x;Ljava/lang/String;Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    invoke-virtual {p0, p1, p2}, LF7/B;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LF7/B;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LF7/B;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LF7/B;->d:I

    .line 4
    .line 5
    iget-object v2, p0, LF7/B;->f:LF7/x;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, LF7/B;->c:Ljava/util/Iterator;

    .line 13
    .line 14
    iget-object v4, p0, LF7/B;->b:Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 15
    .line 16
    iget-object v5, p0, LF7/B;->a:LF7/x;

    .line 17
    .line 18
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, LF7/B;->e:Ljava/util/Set;

    .line 34
    .line 35
    check-cast p1, Ljava/lang/Iterable;

    .line 36
    .line 37
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget-object v1, p0, LF7/B;->h:Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 42
    .line 43
    move-object v4, v1

    .line 44
    move-object v5, v2

    .line 45
    move-object v1, p1

    .line 46
    :catch_0
    :cond_2
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_6

    .line 51
    .line 52
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Ljava/lang/Number;

    .line 57
    .line 58
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    iget-object v6, v5, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 63
    .line 64
    invoke-interface {v6, p1}, LF7/q;->getItemAtPos(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    if-eqz v6, :cond_2

    .line 69
    .line 70
    sget-object v7, LE7/s;->a:LE7/s;

    .line 71
    .line 72
    iget-wide v8, v4, LE9/b;->b:J

    .line 73
    .line 74
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 78
    .line 79
    .line 80
    move-result-object v7

    .line 81
    if-nez v7, :cond_4

    .line 82
    .line 83
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    new-instance v10, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 88
    .line 89
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 90
    .line 91
    .line 92
    move-result-object v11

    .line 93
    if-eqz v11, :cond_3

    .line 94
    .line 95
    invoke-virtual {v11}, Ljava/lang/Long;->longValue()J

    .line 96
    .line 97
    .line 98
    move-result-wide v8

    .line 99
    :cond_3
    invoke-direct {v10, v8, v9}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;-><init>(J)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v10, v7}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->setAvailable(Z)V

    .line 103
    .line 104
    .line 105
    move-object v7, v10

    .line 106
    :cond_4
    invoke-virtual {v7, v3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setInMyLibrary(Z)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    if-eqz v8, :cond_5

    .line 114
    .line 115
    const/4 v8, 0x3

    .line 116
    goto :goto_1

    .line 117
    :cond_5
    move v8, v3

    .line 118
    :goto_1
    invoke-virtual {v7, v8}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setActionButtonState(I)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v6, v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setLibraryAttributes(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V

    .line 122
    .line 123
    .line 124
    :try_start_1
    iget-object v7, v5, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 125
    .line 126
    iput-object v5, p0, LF7/B;->a:LF7/x;

    .line 127
    .line 128
    iput-object v4, p0, LF7/B;->b:Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;

    .line 129
    .line 130
    iput-object v1, p0, LF7/B;->c:Ljava/util/Iterator;

    .line 131
    .line 132
    iput v3, p0, LF7/B;->d:I

    .line 133
    .line 134
    invoke-interface {v7, v6, p1, p0}, LF7/q;->onTrackAddedToLibrary(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 138
    if-ne p1, v0, :cond_2

    .line 139
    .line 140
    return-object v0

    .line 141
    :catch_1
    move-exception p0

    .line 142
    throw p0

    .line 143
    :cond_6
    iget-object p1, v2, LF7/x;->d:LE7/r;

    .line 144
    .line 145
    invoke-virtual {p1}, LE7/r;->a()LNj/J0;

    .line 146
    .line 147
    .line 148
    iget-object p0, p0, LF7/B;->g:Ljava/lang/String;

    .line 149
    .line 150
    invoke-virtual {v2, p0}, LF7/x;->d(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 154
    .line 155
    return-object p0
.end method
