.class public final Lcom/apple/android/music/connect/activity/UserFollowViewModel$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/connect/activity/UserFollowViewModel;->loadDataFromServer()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "Ljava/util/List<",
        "Lcom/apple/android/music/model/CollectionItemView;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/connect/activity/UserFollowViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/connect/activity/UserFollowViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/connect/activity/UserFollowViewModel$a;->a:Lcom/apple/android/music/connect/activity/UserFollowViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/connect/activity/UserFollowViewModel$a;->a:Lcom/apple/android/music/connect/activity/UserFollowViewModel;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/connect/activity/UserFollowViewModel;->setCollectionItemViewsList(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 13
    .line 14
    sget-object v1, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct {v0, v1, p1, v2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
