.class public final Lcom/apple/android/music/library/LibraryPinsViewModel$h;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/LibraryPinsViewModel;->updatePinItemNewPositions()V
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
    c = "com.apple.android.music.library.LibraryPinsViewModel$updatePinItemNewPositions$2"
    f = "LibraryPinsViewModel.kt"
    l = {
        0x157
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/library/LibraryPinsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/LibraryPinsViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library/LibraryPinsViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/library/LibraryPinsViewModel$h;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel$h;->b:Lcom/apple/android/music/library/LibraryPinsViewModel;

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
    new-instance p1, Lcom/apple/android/music/library/LibraryPinsViewModel$h;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel$h;->b:Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/library/LibraryPinsViewModel$h;-><init>(Lcom/apple/android/music/library/LibraryPinsViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/library/LibraryPinsViewModel$h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/library/LibraryPinsViewModel$h;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryPinsViewModel$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel$h;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/library/LibraryPinsViewModel$h;->b:Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-ne v1, v3, :cond_0

    .line 12
    .line 13
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    goto/16 :goto_1

    .line 17
    .line 18
    :catchall_0
    move-exception p0

    .line 19
    goto/16 :goto_2

    .line 20
    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v2}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$isCommitingEditChanges$p(Lcom/apple/android/music/library/LibraryPinsViewModel;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 37
    .line 38
    .line 39
    :try_start_1
    invoke-static {}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    invoke-static {}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    invoke-static {}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    invoke-static {v2}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$get_pinItems$p(Lcom/apple/android/music/library/LibraryPinsViewModel;)LQj/j0;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-interface {p1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Ljava/lang/Iterable;

    .line 57
    .line 58
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    move v1, v4

    .line 63
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    if-eqz v5, :cond_3

    .line 68
    .line 69
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    add-int/lit8 v6, v1, 0x1

    .line 74
    .line 75
    if-ltz v1, :cond_2

    .line 76
    .line 77
    check-cast v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 78
    .line 79
    invoke-static {}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move v1, v6

    .line 92
    goto :goto_0

    .line 93
    :cond_2
    invoke-static {}, Lbi/o;->z()V

    .line 94
    .line 95
    .line 96
    const/4 p0, 0x0

    .line 97
    throw p0

    .line 98
    :cond_3
    invoke-static {}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    invoke-static {v2}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$getOriginalPinnedItemList$p(Lcom/apple/android/music/library/LibraryPinsViewModel;)Ljava/util/ArrayList;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 106
    .line 107
    .line 108
    invoke-static {v2}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$getOriginalPinnedItemList$p(Lcom/apple/android/music/library/LibraryPinsViewModel;)Ljava/util/ArrayList;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    sget-object p1, LF9/q;->a:LF9/q;

    .line 116
    .line 117
    invoke-static {v2}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$getOriginalPinnedItemList$p(Lcom/apple/android/music/library/LibraryPinsViewModel;)Ljava/util/ArrayList;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-static {v2}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$get_pinItems$p(Lcom/apple/android/music/library/LibraryPinsViewModel;)LQj/j0;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    invoke-interface {v5}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    check-cast v5, Ljava/util/List;

    .line 130
    .line 131
    iput v3, p0, Lcom/apple/android/music/library/LibraryPinsViewModel$h;->a:I

    .line 132
    .line 133
    invoke-virtual {p1, v1, v5, p0}, LF9/q;->b(Ljava/util/ArrayList;Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    if-ne p0, v0, :cond_4

    .line 138
    .line 139
    return-object v0

    .line 140
    :cond_4
    :goto_1
    invoke-static {}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    invoke-static {v2}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$getOriginalPinnedItemList$p(Lcom/apple/android/music/library/LibraryPinsViewModel;)Ljava/util/ArrayList;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 148
    .line 149
    .line 150
    invoke-static {v2}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$getOriginalPinnedItemList$p(Lcom/apple/android/music/library/LibraryPinsViewModel;)Ljava/util/ArrayList;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    invoke-static {v2}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$getOriginalPinnedItemList$p(Lcom/apple/android/music/library/LibraryPinsViewModel;)Ljava/util/ArrayList;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 162
    .line 163
    .line 164
    invoke-static {v2}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$isCommitingEditChanges$p(Lcom/apple/android/music/library/LibraryPinsViewModel;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    invoke-virtual {p0, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 169
    .line 170
    .line 171
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 172
    .line 173
    return-object p0

    .line 174
    :goto_2
    invoke-static {v2}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$isCommitingEditChanges$p(Lcom/apple/android/music/library/LibraryPinsViewModel;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    invoke-virtual {p1, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 179
    .line 180
    .line 181
    throw p0
.end method
