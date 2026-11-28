.class public final Lcom/apple/android/music/sdk/SDKAuthViewModel$a;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/sdk/SDKAuthViewModel;->fetchMusicUserTokenAndStoreFront(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/sdk/SDKAuthViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/sdk/SDKAuthViewModel;)V
    .locals 1

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/sdk/SDKAuthViewModel$a;->a:Lcom/apple/android/music/sdk/SDKAuthViewModel;

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final handleException(Lei/e;Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/sdk/SDKAuthViewModel$a;->a:Lcom/apple/android/music/sdk/SDKAuthViewModel;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/sdk/SDKAuthViewModel;->access$getTAG$p(Lcom/apple/android/music/sdk/SDKAuthViewModel;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-static {p0}, Lcom/apple/android/music/sdk/SDKAuthViewModel;->access$getResult$p(Lcom/apple/android/music/sdk/SDKAuthViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance p2, Lkotlin/Pair;

    .line 14
    .line 15
    invoke-static {p0}, Lcom/apple/android/music/sdk/SDKAuthViewModel;->access$getToken$p(Lcom/apple/android/music/sdk/SDKAuthViewModel;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {p0}, Lcom/apple/android/music/sdk/SDKAuthViewModel;->access$getUserStoreFront$p(Lcom/apple/android/music/sdk/SDKAuthViewModel;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-direct {p2, v0, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
