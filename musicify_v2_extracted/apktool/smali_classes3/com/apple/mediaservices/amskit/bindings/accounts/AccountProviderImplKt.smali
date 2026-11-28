.class public final Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a3\u0010\u0007\u001a\u000c\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0014\u0008\u0004\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0080\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\t"
    }
    d2 = {
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderObserverCallback;",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;",
        "observe",
        "LQj/g;",
        "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountFlow;",
        "observeAsFlow",
        "(Loi/l;)LQj/g;",
        "AMSKit_fullRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final observeAsFlow(Loi/l;)LQj/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderObserverCallback;",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;",
            ">;)",
            "LQj/g<",
            "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "observe"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, v1}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1;-><init>(Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->h(Loi/p;)LQj/b;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
