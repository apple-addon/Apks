.class public final Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$i;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->PageContent(Lz0/n;I)V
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
    c = "com.apple.android.music.collection2.fragment.AlbumPageFragment$PageContent$3$1"
    f = "AlbumPageFragment.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

.field public final synthetic b:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;ZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$i;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$i;->a:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$i;->b:Z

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
    new-instance p1, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$i;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$i;->a:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$i;->b:Z

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$i;-><init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;ZLkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$i;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$i;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$i;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    sget p1, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 7
    .line 8
    iget-object p1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$i;->a:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-boolean p0, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$i;->b:Z

    .line 15
    .line 16
    invoke-virtual {p1, p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->onTabletChanged(Z)V

    .line 17
    .line 18
    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0
.end method
