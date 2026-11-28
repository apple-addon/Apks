.class public final Lcom/apple/android/music/library2/n;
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
    c = "com.apple.android.music.library2.LibraryMediaEntityViewController$playRepresentativeAlbumContent$1"
    f = "LibraryMediaEntityViewController.kt"
    l = {
        0x71
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/library2/m;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/Album;

.field public final synthetic d:Lcom/apple/android/music/library2/l;

.field public final synthetic e:Lcom/apple/android/music/common/activity/BaseActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library2/m;Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/library2/l;Lcom/apple/android/music/common/activity/BaseActivity;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/n;->b:Lcom/apple/android/music/library2/m;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library2/n;->c:Lcom/apple/android/music/mediaapi/models/Album;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/library2/n;->d:Lcom/apple/android/music/library2/l;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/library2/n;->e:Lcom/apple/android/music/common/activity/BaseActivity;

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
    new-instance v0, Lcom/apple/android/music/library2/n;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/library2/n;->d:Lcom/apple/android/music/library2/l;

    .line 4
    .line 5
    iget-object v4, p0, Lcom/apple/android/music/library2/n;->e:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/library2/n;->b:Lcom/apple/android/music/library2/m;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/library2/n;->c:Lcom/apple/android/music/mediaapi/models/Album;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/library2/n;-><init>(Lcom/apple/android/music/library2/m;Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/library2/l;Lcom/apple/android/music/common/activity/BaseActivity;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/library2/n;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/library2/n;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library2/n;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/library2/n;->a:I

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
    iget-object p1, p0, Lcom/apple/android/music/library2/n;->b:Lcom/apple/android/music/library2/m;

    .line 26
    .line 27
    iget-object p1, p1, Lcom/apple/android/music/library2/m;->a0:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 28
    .line 29
    iput v2, p0, Lcom/apple/android/music/library2/n;->a:I

    .line 30
    .line 31
    iget-object v1, p0, Lcom/apple/android/music/library2/n;->c:Lcom/apple/android/music/mediaapi/models/Album;

    .line 32
    .line 33
    invoke-virtual {p1, v1, p0}, Lcom/apple/android/music/library2/LibraryViewModel;->queryRepresentativeAlbumContent$app_fuseRelease(Lcom/apple/android/music/mediaapi/models/Album;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-ne p1, v0, :cond_2

    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/android/music/model/CollectionItemView;

    .line 41
    .line 42
    iget-object v0, p0, Lcom/apple/android/music/library2/n;->d:Lcom/apple/android/music/library2/l;

    .line 43
    .line 44
    if-nez p1, :cond_3

    .line 45
    .line 46
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 47
    .line 48
    invoke-virtual {v0, p0}, Lcom/apple/android/music/library2/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_3
    invoke-static {p1}, Lcom/apple/android/music/common/r;->h0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 53
    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    new-array v2, v1, [Landroid/util/Pair;

    .line 57
    .line 58
    iget-object p0, p0, Lcom/apple/android/music/library2/n;->e:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 59
    .line 60
    const/4 v3, 0x0

    .line 61
    invoke-static {p1, p0, v1, v3, v2}, Lcom/apple/android/music/player/L0;->t(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;ZLjava/util/List;[Landroid/util/Pair;)V

    .line 62
    .line 63
    .line 64
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 65
    .line 66
    invoke-virtual {v0, p0}, Lcom/apple/android/music/library2/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object p0
.end method
