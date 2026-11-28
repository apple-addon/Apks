.class public final Lcom/apple/android/music/listennow/ListenNowFragment$observeChangesForNavigationFragment$1$1;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowFragment;->observeChangesForNavigationFragment()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002*\u0001\u0000\u0008\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016\u00a8\u0006\u0006"
    }
    d2 = {
        "com/apple/android/music/listennow/ListenNowFragment$observeChangesForNavigationFragment$1$1",
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;",
        "",
        "onUpdate",
        "",
        "payload",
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
.field final synthetic this$0:Lcom/apple/android/music/listennow/ListenNowFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/listennow/ListenNowFragment$a;Lcom/apple/android/music/listennow/ListenNowFragment;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowFragment$observeChangesForNavigationFragment$1$1;->this$0:Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;-><init>(Landroidx/lifecycle/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onUpdate(Ljava/lang/Object;)V
    .locals 0

    .line 1
    sget-object p1, Lcom/apple/android/music/listennow/ListenNowFragment;->d0:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowFragment$observeChangesForNavigationFragment$1$1;->this$0:Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->reload(Z)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
