.class public Lcom/apple/android/music/commerce/jsinterface/account/SubscriptionStatusCoordinator;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public invalidateLastKnownStatus()V
    .locals 3
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    .line 1
    sget-object v0, LQb/a;->a:LQb/a;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/commerce/jsinterface/account/SubscriptionStatusCoordinator$1;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/apple/android/music/commerce/jsinterface/account/SubscriptionStatusCoordinator$1;-><init>(Lcom/apple/android/music/commerce/jsinterface/account/SubscriptionStatusCoordinator;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x2

    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-static {v0, v2, v1, p0}, LQb/a;->d(LQb/a;ZLkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method
