.class public final Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u000e\u0010\u0008J\r\u0010\u000f\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000f\u0010\u0003J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001b\u0010\u0017\u001a\u00020\u00062\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u0014\u00a2\u0006\u0004\u0008\u0017\u0010\u0018JC\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\t2\u001a\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u0014\u0018\u00010\u001a2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001d\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u001e\u0010\u001fR\u001a\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#R\u001d\u0010%\u001a\u0008\u0012\u0004\u0012\u00020!0$8\u0006\u00a2\u0006\u000c\n\u0004\u0008%\u0010&\u001a\u0004\u0008\'\u0010(R\u001c\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040 8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010#R\u001f\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040$8\u0006\u00a2\u0006\u000c\n\u0004\u0008*\u0010&\u001a\u0004\u0008+\u0010(R\u0016\u0010,\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008,\u0010-\u00a8\u0006."
    }
    d2 = {
        "Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;",
        "Landroidx/lifecycle/b0;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/settings2/model/c;",
        "change",
        "",
        "setPendingChange",
        "(Lcom/apple/android/music/settings2/model/c;)V",
        "LK7/a;",
        "offer",
        "LSa/O;",
        "toRenewalOptionUIItem",
        "(LK7/a;)LSa/O;",
        "onChangeHandled",
        "observeSubscriptionChanges",
        "",
        "isLoading",
        "setLoading",
        "(Z)V",
        "",
        "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;",
        "subscriptions",
        "showSubscriptionList",
        "(Ljava/util/List;)V",
        "currentSubscription",
        "Lkotlin/Pair;",
        "offers",
        "cancellation",
        "showRenewalOptions",
        "showSubscriptionDetails",
        "(LK7/a;Lkotlin/Pair;LK7/a;Z)V",
        "LQj/j0;",
        "LSa/g0;",
        "_state",
        "LQj/j0;",
        "LQj/x0;",
        "state",
        "LQj/x0;",
        "getState",
        "()LQj/x0;",
        "_pendingChange",
        "pendingChange",
        "getPendingChange",
        "isObservingSubscriptionChanges",
        "Z",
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
.field private final _pendingChange:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/settings2/model/c;",
            ">;"
        }
    .end annotation
.end field

.field private final _state:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "LSa/g0;",
            ">;"
        }
    .end annotation
.end field

.field private isObservingSubscriptionChanges:Z

.field private final pendingChange:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/settings2/model/c;",
            ">;"
        }
    .end annotation
.end field

.field private final state:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "LSa/g0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LSa/g0;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x7

    .line 8
    invoke-direct {v0, v1, v1, v2}, LSa/g0;-><init>(Ljava/util/ArrayList;LSa/d0;I)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->_state:LQj/j0;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->state:LQj/x0;

    .line 22
    .line 23
    invoke-static {v1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->_pendingChange:LQj/j0;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->pendingChange:LQj/x0;

    .line 34
    .line 35
    return-void
.end method

.method public static final synthetic access$get_pendingChange$p(Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->_pendingChange:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$setPendingChange(Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;Lcom/apple/android/music/settings2/model/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->setPendingChange(Lcom/apple/android/music/settings2/model/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final setPendingChange(Lcom/apple/android/music/settings2/model/c;)V
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->_pendingChange:LQj/j0;

    .line 2
    .line 3
    :cond_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/apple/android/music/settings2/model/c;

    .line 9
    .line 10
    instance-of v2, v1, Lcom/apple/android/music/settings2/model/c$b;

    .line 11
    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    move-object v1, p1

    .line 16
    :goto_0
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    return-void
.end method

.method private final toRenewalOptionUIItem(LK7/a;)LSa/O;
    .locals 7

    .line 1
    iget-object v1, p1, LK7/a;->h:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p0, p1, LK7/a;->a:Ljava/lang/String;

    .line 4
    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const-string p0, ""

    .line 8
    .line 9
    :cond_0
    move-object v2, p0

    .line 10
    iget-object p0, p1, LK7/a;->b:Ljava/lang/String;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-lez v3, :cond_1

    .line 20
    .line 21
    move-object v3, p0

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    move-object v3, v0

    .line 24
    :goto_0
    iget p0, p1, LK7/a;->i:I

    .line 25
    .line 26
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    if-eqz p0, :cond_2

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    move-object v4, v0

    .line 34
    :goto_1
    iget-object v5, p1, LK7/a;->e:Ljava/lang/String;

    .line 35
    .line 36
    iget-boolean v6, p1, LK7/a;->g:Z

    .line 37
    .line 38
    new-instance v0, LSa/O;

    .line 39
    .line 40
    invoke-direct/range {v0 .. v6}, LSa/O;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Z)V

    .line 41
    .line 42
    .line 43
    return-object v0
.end method


# virtual methods
.method public final getPendingChange()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/settings2/model/c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->pendingChange:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "LSa/g0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->state:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final observeSubscriptionChanges()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->isObservingSubscriptionChanges:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->isObservingSubscriptionChanges:Z

    .line 8
    .line 9
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$a;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$a;-><init>(Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    const/4 v3, 0x3

    .line 20
    invoke-static {v0, v2, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 21
    .line 22
    .line 23
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$b;

    .line 28
    .line 29
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$b;-><init>(Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0, v2, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 33
    .line 34
    .line 35
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    new-instance v1, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$c;

    .line 40
    .line 41
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$c;-><init>(Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;Lkotlin/coroutines/Continuation;)V

    .line 42
    .line 43
    .line 44
    invoke-static {v0, v2, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final onChangeHandled(Lcom/apple/android/music/settings2/model/c;)V
    .locals 3

    .line 1
    const-string v0, "change"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->_pendingChange:LQj/j0;

    .line 7
    .line 8
    :cond_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    move-object v1, v0

    .line 13
    check-cast v1, Lcom/apple/android/music/settings2/model/c;

    .line 14
    .line 15
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    :cond_1
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    return-void
.end method

.method public final setLoading(Z)V
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    :cond_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, LSa/g0;

    .line 9
    .line 10
    iget-object v2, v1, LSa/g0;->b:Ljava/util/List;

    .line 11
    .line 12
    iget-object v3, v1, LSa/g0;->c:LSa/d0;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    const-string v1, "subscriptions"

    .line 18
    .line 19
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    new-instance v1, LSa/g0;

    .line 23
    .line 24
    invoke-direct {v1, p1, v2, v3}, LSa/g0;-><init>(ZLjava/util/List;LSa/d0;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    return-void
.end method

.method public final showSubscriptionDetails(LK7/a;Lkotlin/Pair;LK7/a;Z)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK7/a;",
            "Lkotlin/Pair<",
            "LK7/a;",
            "+",
            "Ljava/util/List<",
            "LK7/a;",
            ">;>;",
            "LK7/a;",
            "Z)V"
        }
    .end annotation

    .line 1
    const-string v0, "currentSubscription"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->_state:LQj/j0;

    .line 7
    .line 8
    iget-object v2, p1, LK7/a;->b:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v3, p1, LK7/a;->d:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v4, p1, LK7/a;->c:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v5, p1, LK7/a;->f:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v6, p1, LK7/a;->e:Ljava/lang/String;

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    if-eqz p4, :cond_0

    .line 20
    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    invoke-virtual {p2}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, LK7/a;

    .line 28
    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    iget-object v1, v1, LK7/a;->a:Ljava/lang/String;

    .line 32
    .line 33
    move-object v7, v1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object v7, p1

    .line 36
    :goto_0
    sget-object v1, Lbi/x;->a:Lbi/x;

    .line 37
    .line 38
    if-eqz p4, :cond_3

    .line 39
    .line 40
    if-eqz p2, :cond_1

    .line 41
    .line 42
    invoke-virtual {p2}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    check-cast p2, Ljava/util/List;

    .line 47
    .line 48
    if-eqz p2, :cond_1

    .line 49
    .line 50
    check-cast p2, Ljava/lang/Iterable;

    .line 51
    .line 52
    new-instance p4, Ljava/util/ArrayList;

    .line 53
    .line 54
    const/16 v8, 0xa

    .line 55
    .line 56
    invoke-static {p2, v8}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 57
    .line 58
    .line 59
    move-result v8

    .line 60
    invoke-direct {p4, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 61
    .line 62
    .line 63
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 68
    .line 69
    .line 70
    move-result v8

    .line 71
    if-eqz v8, :cond_2

    .line 72
    .line 73
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v8

    .line 77
    check-cast v8, LK7/a;

    .line 78
    .line 79
    invoke-direct {p0, v8}, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->toRenewalOptionUIItem(LK7/a;)LSa/O;

    .line 80
    .line 81
    .line 82
    move-result-object v8

    .line 83
    invoke-virtual {p4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_1
    move-object p4, p1

    .line 88
    :cond_2
    if-nez p4, :cond_4

    .line 89
    .line 90
    :cond_3
    move-object v8, v1

    .line 91
    goto :goto_2

    .line 92
    :cond_4
    move-object v8, p4

    .line 93
    :goto_2
    if-eqz p3, :cond_5

    .line 94
    .line 95
    iget-object p0, p3, LK7/a;->a:Ljava/lang/String;

    .line 96
    .line 97
    move-object v9, p0

    .line 98
    goto :goto_3

    .line 99
    :cond_5
    move-object v9, p1

    .line 100
    :goto_3
    if-eqz p3, :cond_6

    .line 101
    .line 102
    iget-object p0, p3, LK7/a;->a:Ljava/lang/String;

    .line 103
    .line 104
    goto :goto_4

    .line 105
    :cond_6
    move-object p0, p1

    .line 106
    :goto_4
    if-nez p0, :cond_7

    .line 107
    .line 108
    if-eqz p3, :cond_7

    .line 109
    .line 110
    iget-object p0, p3, LK7/a;->b:Ljava/lang/String;

    .line 111
    .line 112
    move-object v10, p0

    .line 113
    goto :goto_5

    .line 114
    :cond_7
    move-object v10, p1

    .line 115
    :goto_5
    new-instance v1, LSa/d0;

    .line 116
    .line 117
    invoke-direct/range {v1 .. v10}, LSa/d0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    new-instance p0, LSa/g0;

    .line 121
    .line 122
    const/4 p2, 0x2

    .line 123
    invoke-direct {p0, p1, v1, p2}, LSa/g0;-><init>(Ljava/util/ArrayList;LSa/d0;I)V

    .line 124
    .line 125
    .line 126
    invoke-interface {v0, p0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    return-void
.end method

.method public final showSubscriptionList(Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "subscriptions"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->_state:LQj/j0;

    .line 7
    .line 8
    check-cast p1, Ljava/lang/Iterable;

    .line 9
    .line 10
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    .line 12
    const/16 v1, 0xa

    .line 13
    .line 14
    invoke-static {p1, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    const/4 v2, 0x0

    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 37
    .line 38
    new-instance v3, LSa/e0;

    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getSubscriptionId()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    if-eqz v5, :cond_0

    .line 49
    .line 50
    invoke-virtual {v5}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getDisplayName()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    :cond_0
    if-nez v2, :cond_1

    .line 55
    .line 56
    const-string v2, ""

    .line 57
    .line 58
    :cond_1
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->getServiceType()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-direct {v3, v4, v2, v1}, LSa/e0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    new-instance p1, LSa/g0;

    .line 70
    .line 71
    const/4 v1, 0x4

    .line 72
    invoke-direct {p1, v0, v2, v1}, LSa/g0;-><init>(Ljava/util/ArrayList;LSa/d0;I)V

    .line 73
    .line 74
    .line 75
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method
