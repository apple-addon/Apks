.class public final Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$onStoreConfigurationAvailable$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Landroidx/lifecycle/C;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/apple/android/music/common/fragment/TopNavigationEpoxyFragment$onStoreConfigurationAvailable$1",
        "Landroidx/lifecycle/K;",
        "Landroidx/lifecycle/C;",
        "viewLcOwner",
        "",
        "onChanged",
        "(Landroidx/lifecycle/C;)V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $action:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/android/music/storeapi/model/BagConfig;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/storeapi/model/BagConfig;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$onStoreConfigurationAvailable$1;->this$0:Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$onStoreConfigurationAvailable$1;->$action:Loi/l;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onChanged(Landroidx/lifecycle/C;)V
    .locals 9

    const-string v0, "viewLcOwner"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$onStoreConfigurationAvailable$1;->this$0:Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;

    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwnerLiveData()Landroidx/lifecycle/H;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$onStoreConfigurationAvailable$1;->this$0:Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;

    iget-object v3, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$onStoreConfigurationAvailable$1;->$action:Loi/l;

    sget p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->e:I

    .line 4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    invoke-static {}, LD1/v;->e()Llb/b;

    move-result-object p0

    invoke-virtual {p0}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    move-result-object v1

    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    move-result-object v2

    new-instance v4, LAa/o;

    const/4 p0, 0x2

    invoke-direct {v4, v0, p0}, LAa/o;-><init>(Ljava/lang/Object;I)V

    const-wide/16 v5, 0x0

    const/16 v7, 0x8

    const/4 v8, 0x0

    invoke-static/range {v1 .. v8}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->awaitBagConfigWithTimeout$default(Lcom/apple/android/music/storeapi/stores/ConfigurationStore;LNj/G;Loi/l;Loi/p;JILjava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroidx/lifecycle/C;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$onStoreConfigurationAvailable$1;->onChanged(Landroidx/lifecycle/C;)V

    return-void
.end method
