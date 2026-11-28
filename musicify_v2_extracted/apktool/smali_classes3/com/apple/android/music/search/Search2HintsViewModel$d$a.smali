.class public final Lcom/apple/android/music/search/Search2HintsViewModel$d$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/search/Search2HintsViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/search/Search2HintsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/search/Search2HintsViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/search/Search2HintsViewModel$d$a;->a:Lcom/apple/android/music/search/Search2HintsViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/search/Search2HintsViewModel$d$a;->a:Lcom/apple/android/music/search/Search2HintsViewModel;

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    invoke-virtual {p0, p2}, Lcom/apple/android/music/search/Search2ViewModel;->setForceRequery(Z)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;->getError()Lcom/apple/android/music/mediaapi/models/Error;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;->getError()Lcom/apple/android/music/mediaapi/models/Error;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {p0, p1}, Lcom/apple/android/music/search/Search2HintsViewModel;->access$notifyError(Lcom/apple/android/music/search/Search2HintsViewModel;Lcom/apple/android/music/mediaapi/models/Error;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-static {p0, p1}, Lcom/apple/android/music/search/Search2HintsViewModel;->access$notifyResults(Lcom/apple/android/music/search/Search2HintsViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method
