.class public final Lcom/apple/android/music/library/LibraryDetailsViewModel$e$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/LibraryDetailsViewModel$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:Lcom/apple/android/music/library/LibraryDetailsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$e$a;->a:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->isCommandCompleted()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/4 v0, 0x1

    .line 10
    if-ne p2, v0, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryDetailsViewModel$e$a;->a:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 13
    .line 14
    invoke-static {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$isArtistFetchable(Lcom/apple/android/music/library/LibraryDetailsViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    invoke-static {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$setArtistFetchable$p(Lcom/apple/android/music/library/LibraryDetailsViewModel;Z)V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$isArtistFetchable$p(Lcom/apple/android/music/library/LibraryDetailsViewModel;)Z

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getDisableArtistDetailPageHeaderLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->access$isArtistFetchable$p(Lcom/apple/android/music/library/LibraryDetailsViewModel;)Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    xor-int/2addr p0, v0

    .line 36
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p1, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0
.end method
