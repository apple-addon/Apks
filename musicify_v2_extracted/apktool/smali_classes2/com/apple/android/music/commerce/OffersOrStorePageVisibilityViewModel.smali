.class public final Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0010\u0002\n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u0006*\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0019\u0010\t\u001a\u00020\u0006*\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u0002\u00a2\u0006\u0004\u0008\t\u0010\u0008J\r\u0010\n\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000b\u0010\u0003J\r\u0010\u000c\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000c\u0010\u0003J\r\u0010\r\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\r\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u0006H\u0086@\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0014\u0010\u0012J\r\u0010\u0015\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0015\u0010\u0003J\r\u0010\u0016\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0016\u0010\u0003J\r\u0010\u0017\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0017\u0010\u0003J\r\u0010\u0018\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0018\u0010\u0003R\u001a\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001aR\u001a\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001aR\u001a\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001aR\u001d\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u001e8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008!\u0010\"R\u001d\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u001e8\u0006\u00a2\u0006\u000c\n\u0004\u0008#\u0010 \u001a\u0004\u0008$\u0010\"\u00a8\u0006%"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;",
        "Landroidx/lifecycle/b0;",
        "<init>",
        "()V",
        "LQj/j0;",
        "",
        "",
        "increment",
        "(LQj/j0;)V",
        "decrement",
        "onPrivacyPageStarted",
        "onPrivacyPageStopped",
        "onPrivacyPagePending",
        "onPrivacyPageSettled",
        "awaitPrivacyPageStarted",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "isOffersOrStorePagesVisible",
        "()Z",
        "isAnyOffersPageVisible",
        "isAnyStorePageVisible",
        "onOffersPageStarted",
        "onOffersPageStopped",
        "onStorePageStarted",
        "onStorePageStopped",
        "startedOffersPages",
        "LQj/j0;",
        "startedStorePages",
        "startedPrivacyPages",
        "pendingPrivacyPages",
        "LQj/g;",
        "offersOrStorePagesVisible",
        "LQj/g;",
        "getOffersOrStorePagesVisible",
        "()LQj/g;",
        "privacyPageVisible",
        "getPrivacyPageVisible",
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


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final offersOrStorePagesVisible:LQj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/g<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final pendingPrivacyPages:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final privacyPageVisible:LQj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/g<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final startedOffersPages:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final startedPrivacyPages:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final startedStorePages:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 8

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iput-object v1, p0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->startedOffersPages:LQj/j0;

    .line 14
    .line 15
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iput-object v2, p0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->startedStorePages:LQj/j0;

    .line 20
    .line 21
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    iput-object v3, p0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->startedPrivacyPages:LQj/j0;

    .line 26
    .line 27
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->pendingPrivacyPages:LQj/j0;

    .line 32
    .line 33
    new-instance v4, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel$b;

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    const/4 v6, 0x0

    .line 37
    invoke-direct {v4, v5, v6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 38
    .line 39
    .line 40
    new-instance v7, LQj/f0;

    .line 41
    .line 42
    invoke-direct {v7, v1, v2, v4}, LQj/f0;-><init>(LQj/g;LQj/g;Loi/q;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v7}, Lcom/apple/android/music/library3/Q0;->o(LQj/g;)LQj/g;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    iput-object v1, p0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->offersOrStorePagesVisible:LQj/g;

    .line 50
    .line 51
    new-instance v1, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel$c;

    .line 52
    .line 53
    invoke-direct {v1, v5, v6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 54
    .line 55
    .line 56
    new-instance v2, LQj/f0;

    .line 57
    .line 58
    invoke-direct {v2, v3, v0, v1}, LQj/f0;-><init>(LQj/g;LQj/g;Loi/q;)V

    .line 59
    .line 60
    .line 61
    invoke-static {v2}, Lcom/apple/android/music/library3/Q0;->o(LQj/g;)LQj/g;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iput-object v0, p0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->privacyPageVisible:LQj/g;

    .line 66
    .line 67
    return-void
.end method

.method private final decrement(LQj/j0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQj/j0<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    :cond_0
    invoke-interface {p1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    add-int/lit8 v0, v0, -0x1

    .line 13
    .line 14
    if-gez v0, :cond_1

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    :cond_1
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {p1, p0, v0}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    return-void
.end method

.method private final increment(LQj/j0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQj/j0<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    :cond_0
    invoke-interface {p1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    add-int/lit8 v0, v0, 0x1

    .line 13
    .line 14
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {p1, p0, v0}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final awaitPrivacyPageStarted(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->startedPrivacyPages:LQj/j0;

    .line 2
    .line 3
    new-instance v0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel$a;

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-direct {v0, v1, v2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p0, v0, p1}, Lcom/apple/android/music/library3/Q0;->w(LQj/g;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 15
    .line 16
    if-ne p0, p1, :cond_0

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0
.end method

.method public final getOffersOrStorePagesVisible()LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->offersOrStorePagesVisible:LQj/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPrivacyPageVisible()LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->privacyPageVisible:LQj/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isAnyOffersPageVisible()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->startedOffersPages:LQj/j0;

    .line 2
    .line 3
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-lez p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public final isAnyStorePageVisible()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->startedStorePages:LQj/j0;

    .line 2
    .line 3
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-lez p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public final isOffersOrStorePagesVisible()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->isAnyOffersPageVisible()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->isAnyStorePageVisible()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public final onOffersPageStarted()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->startedOffersPages:LQj/j0;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->increment(LQj/j0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onOffersPageStopped()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->startedOffersPages:LQj/j0;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->decrement(LQj/j0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onPrivacyPagePending()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->pendingPrivacyPages:LQj/j0;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->increment(LQj/j0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onPrivacyPageSettled()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->pendingPrivacyPages:LQj/j0;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->decrement(LQj/j0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onPrivacyPageStarted()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->startedPrivacyPages:LQj/j0;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->increment(LQj/j0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onPrivacyPageStopped()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->startedPrivacyPages:LQj/j0;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->decrement(LQj/j0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onStorePageStarted()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->startedStorePages:LQj/j0;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->increment(LQj/j0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onStorePageStopped()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->startedStorePages:LQj/j0;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->decrement(LQj/j0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
