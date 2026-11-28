.class public final Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$k$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$resolveLibraryArtworkIfNeeded$1$1$1"
    f = "BaseCollectionViewModel.kt"
    l = {
        0x1e8
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public final synthetic d:Lcom/apple/android/music/model/ArtworkVariantType;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/model/ArtworkVariantType;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel<",
            "TT;>;TT;",
            "Lcom/apple/android/music/model/ArtworkVariantType;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$k$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$k$a;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$k$a;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$k$a;->d:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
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
    new-instance p1, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$k$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$k$a;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$k$a;->d:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$k$a;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$k$a;-><init>(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/model/ArtworkVariantType;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$k$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$k$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$k$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$k$a;->a:I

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
    iget-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$k$a;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 26
    .line 27
    invoke-static {p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->access$getArtworkResolver$p(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LE7/c;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput v2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$k$a;->a:I

    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$k$a;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 34
    .line 35
    iget-object v2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$k$a;->d:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 36
    .line 37
    invoke-virtual {p1, v1, v2, p0}, LE7/c;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/model/ArtworkVariantType;Lgi/c;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    if-ne p0, v0, :cond_2

    .line 42
    .line 43
    return-object v0

    .line 44
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0
.end method
