.class public final Lcom/apple/android/music/listennow/ListenNowViewModel$c;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowViewModel;->loadRecommendations(Z)Landroidx/lifecycle/H;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/listennow/ListenNowViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/listennow/ListenNowViewModel;)V
    .locals 1

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowViewModel$c;->a:Lcom/apple/android/music/listennow/ListenNowViewModel;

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
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowViewModel$c;->a:Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 5
    .line 6
    invoke-static {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->access$getMRecommendationsResult(Lcom/apple/android/music/listennow/ListenNowViewModel;)Landroidx/lifecycle/MediatorLiveData;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 11
    .line 12
    invoke-static {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->access$canLoadContent(Lcom/apple/android/music/listennow/ListenNowViewModel;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    sget-object p0, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    sget-object p0, Lcom/apple/android/music/common/U0;->NETWORK_FAIL:Lcom/apple/android/music/common/U0;

    .line 22
    .line 23
    :goto_0
    const/4 v1, 0x0

    .line 24
    invoke-direct {v0, p0, v1, p2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
