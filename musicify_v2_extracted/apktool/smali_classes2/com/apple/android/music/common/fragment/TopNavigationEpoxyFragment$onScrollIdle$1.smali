.class public final Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$onScrollIdle$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->t1(Loi/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/apple/android/music/common/fragment/TopNavigationEpoxyFragment$onScrollIdle$1",
        "Landroidx/lifecycle/K;",
        "",
        "isScrolling",
        "",
        "onChanged",
        "(Ljava/lang/Boolean;)V",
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
.field final synthetic $action:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$onScrollIdle$1;->this$0:Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$onScrollIdle$1;->$action:Loi/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onChanged(Ljava/lang/Boolean;)V
    .locals 1

    .line 2
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$onScrollIdle$1;->this$0:Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;

    .line 4
    iget-object p1, p1, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->a:Landroidx/lifecycle/MutableLiveData;

    .line 5
    invoke-virtual {p1, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 6
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$onScrollIdle$1;->$action:Loi/a;

    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$onScrollIdle$1;->onChanged(Ljava/lang/Boolean;)V

    return-void
.end method
