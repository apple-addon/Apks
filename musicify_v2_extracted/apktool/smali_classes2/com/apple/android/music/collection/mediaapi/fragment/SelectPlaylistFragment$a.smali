.class public final Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->s(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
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
    c = "com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment$addSelectedItemToPlaylist$2"
    f = "SelectPlaylistFragment.kt"
    l = {
        0xdc
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/MediaEntity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a;->c:Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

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
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a;->c:Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a;->c:Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, LNj/G;

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a;->b:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p1, LNj/G;

    .line 34
    .line 35
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 36
    .line 37
    sget-object v1, LXj/b;->b:LXj/b;

    .line 38
    .line 39
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a$a;

    .line 40
    .line 41
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 42
    .line 43
    const/4 v6, 0x0

    .line 44
    invoke-direct {v4, v3, v5, v6}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a$a;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a;->b:Ljava/lang/Object;

    .line 48
    .line 49
    iput v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment$a;->a:I

    .line 50
    .line 51
    invoke-static {v1, v4, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-ne p1, v0, :cond_2

    .line 56
    .line 57
    return-object v0

    .line 58
    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    if-eqz p0, :cond_5

    .line 65
    .line 66
    invoke-virtual {v3}, Landroidx/fragment/app/o;->isAdded()Z

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    if-nez p0, :cond_3

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_3
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    if-eqz p0, :cond_4

    .line 78
    .line 79
    const-string p1, "intent_key_fragments_to_pop"

    .line 80
    .line 81
    const/4 v0, 0x0

    .line 82
    invoke-virtual {p0, p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {v3, p1, p0}, Lcom/apple/android/music/common/BaseActivityFragment;->popFragmentsInAddToPlaylist(Landroid/content/Context;I)V

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_4
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->x:Ljava/util/HashMap;

    .line 95
    .line 96
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 97
    .line 98
    return-object p0

    .line 99
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
    .line 101
    return-object p0
.end method
