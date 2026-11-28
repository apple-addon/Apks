.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->changeInvitationType(Z)LNj/r0;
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
    c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$changeInvitationType$changeInvitationTypeJob$1"
    f = "ManageCollabViewModel.kt"
    l = {
        0xdb
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

.field public final synthetic c:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;ZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$e;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$e;->c:Z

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
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$e;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$e;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$e;->c:Z

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$e;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;ZLkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$e;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$e;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 6
    .line 7
    iget-boolean v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$e;->c:Z

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v4, :cond_0

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getCollabActionsLiveData()Landroidx/lifecycle/H;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    new-instance v1, Ljava/lang/Integer;

    .line 34
    .line 35
    invoke-direct {v1, v4}, Ljava/lang/Integer;-><init>(I)V

    .line 36
    .line 37
    .line 38
    invoke-static {v2, p1, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->access$post(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->access$getCollaborationImpl$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;)Lq9/l;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 50
    .line 51
    .line 52
    move-result-wide v5

    .line 53
    iput v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$e;->a:I

    .line 54
    .line 55
    invoke-virtual {p1, v5, v6, v3, p0}, Lq9/l;->c(JZLgi/c;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-ne p1, v0, :cond_2

    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_2
    :goto_0
    check-cast p1, Lr9/e;

    .line 63
    .line 64
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    iget-object p0, p1, Lr9/e;->a:Lcom/apple/android/music/mediaapi/models/Error;

    .line 71
    .line 72
    if-nez p0, :cond_4

    .line 73
    .line 74
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    if-eqz v3, :cond_3

    .line 82
    .line 83
    sget-object p1, Lq9/m;->AnyoneWithLink:Lq9/m;

    .line 84
    .line 85
    invoke-virtual {p1}, Lq9/m;->a()I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    goto :goto_1

    .line 90
    :cond_3
    sget-object p1, Lq9/m;->InviteOnly:Lq9/m;

    .line 91
    .line 92
    invoke-virtual {p1}, Lq9/m;->a()I

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    :goto_1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setCollaborationInviteType(I)V

    .line 97
    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Error;->getCode()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    const-string p1, "COLLABORATION_MAX_ACTIVE_COLLABORATORS"

    .line 105
    .line 106
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result p0

    .line 110
    if-eqz p0, :cond_5

    .line 111
    .line 112
    const/16 p0, 0xc

    .line 113
    .line 114
    invoke-virtual {v2, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->postCollabEvent(I)V

    .line 115
    .line 116
    .line 117
    :cond_5
    :goto_2
    if-nez v3, :cond_6

    .line 118
    .line 119
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getCollabActionsLiveData()Landroidx/lifecycle/H;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    new-instance p1, Ljava/lang/Integer;

    .line 124
    .line 125
    const/4 v0, 0x7

    .line 126
    invoke-direct {p1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 127
    .line 128
    .line 129
    invoke-static {v2, p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->access$post(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 133
    .line 134
    return-object p0
.end method
