.class public final Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$h;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/q<",
        "Lcom/apple/android/music/player/a;",
        "Ljava/util/List<",
        "+",
        "LD7/h;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "LD7/e;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$nowPlaying$2$1"
    f = "BaseCollectionViewModel.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:Lcom/apple/android/music/player/a;

.field public synthetic b:Ljava/util/List;

.field public final synthetic c:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel<",
            "TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$h;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$h;->c:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/player/a;

    .line 2
    .line 3
    check-cast p2, Ljava/util/List;

    .line 4
    .line 5
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$h;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$h;->c:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 10
    .line 11
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$h;-><init>(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$h;->a:Lcom/apple/android/music/player/a;

    .line 15
    .line 16
    check-cast p2, Ljava/util/List;

    .line 17
    .line 18
    iput-object p2, v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$h;->b:Ljava/util/List;

    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    invoke-virtual {v0, p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$h;->a:Lcom/apple/android/music/player/a;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$h;->b:Ljava/util/List;

    .line 9
    .line 10
    check-cast v0, Ljava/util/List;

    .line 11
    .line 12
    iget-boolean v1, p1, Lcom/apple/android/music/player/a;->b:Z

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$h;->c:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-static {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->access$isPlayingFromThisCollection(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lcom/apple/android/music/player/a;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v1, 0x0

    .line 27
    :goto_0
    if-eqz v1, :cond_1

    .line 28
    .line 29
    invoke-static {p0, v0, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->access$findMatchingRowIds(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Ljava/util/List;Lcom/apple/android/music/player/a;)Ljava/util/Set;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    new-instance p1, LD7/e;

    .line 34
    .line 35
    invoke-direct {p1, p0}, LD7/e;-><init>(Ljava/util/Set;)V

    .line 36
    .line 37
    .line 38
    return-object p1

    .line 39
    :cond_1
    const/4 p0, 0x0

    .line 40
    return-object p0
.end method
