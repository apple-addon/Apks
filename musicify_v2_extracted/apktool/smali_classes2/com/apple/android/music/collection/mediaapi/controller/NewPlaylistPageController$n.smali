.class public final Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$n;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->registerTitleChangesListener(Lcom/apple/android/music/common/views/CustomEditText;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Ljava/lang/String;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$registerTitleChangesListener$2"
    f = "NewPlaylistPageController.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

.field public final synthetic c:Lcom/apple/android/music/common/views/CustomEditText;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/apple/android/music/common/views/CustomEditText;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;",
            "Lcom/apple/android/music/common/views/CustomEditText;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$n;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$n;->b:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$n;->c:Lcom/apple/android/music/common/views/CustomEditText;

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
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$n;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$n;->b:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$n;->c:Lcom/apple/android/music/common/views/CustomEditText;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$n;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/apple/android/music/common/views/CustomEditText;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$n;->a:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$n;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$n;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$n;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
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
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$n;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getTAG$cp()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$n;->b:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getViewModel$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getUserPlaylistTitle()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getViewModel$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getUserPlaylistTitle()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_0

    .line 35
    .line 36
    invoke-static {v0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getViewModel$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$n;->c:Lcom/apple/android/music/common/views/CustomEditText;

    .line 41
    .line 42
    invoke-virtual {p0}, Lq/k;->getText()Landroid/text/Editable;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {p1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->setUserPlaylistTitle(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-static {v0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getCallbacks$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Lo7/J;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-static {v0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getViewModel$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getUserPlaylistTitle()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-interface {p0, p1}, Lo7/J;->titleWasChanged(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getSelectedItems()Ljava/util/Set;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-static {v0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getViewModel$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getUserPlaylistTitle()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {v0, p0, p1}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    .line 85
    return-object p0
.end method
