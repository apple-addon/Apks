.class public final Lru/rustore/sdk/pay/internal/kp;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lru/rustore/sdk/pay/internal/kp$a;
    }
.end annotation


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/sm;

.field public final b:Lru/rustore/sdk/pay/internal/xm;

.field public final c:Lru/rustore/sdk/pay/internal/q;

.field public final d:Lru/rustore/sdk/pay/internal/v3;

.field public final e:Lru/rustore/sdk/pay/internal/b4;

.field public final f:Lru/rustore/sdk/pay/internal/g0;

.field public final g:Lru/rustore/sdk/pay/internal/lf;

.field public final h:Lru/rustore/sdk/reactive/single/Single;

.field public final i:Ljava/util/concurrent/atomic/AtomicReference;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/sm;Lru/rustore/sdk/pay/internal/xm;Lru/rustore/sdk/pay/internal/q;Lru/rustore/sdk/pay/internal/v3;Lru/rustore/sdk/pay/internal/b4;Lru/rustore/sdk/pay/internal/g0;Lru/rustore/sdk/pay/internal/lf;)V
    .locals 1

    .line 1
    const-string v0, "remoteAuthorizedSessionDataSource"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "remoteUserProfileDataSource"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "activeSessionDataSource"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "cachedAnonymousSessionDataSource"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "cachedWebSessionDataSource"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "anonymousSessionRepository"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "purchaseBrandingDataSource"

    .line 32
    .line 33
    invoke-static {p7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/kp;->a:Lru/rustore/sdk/pay/internal/sm;

    .line 40
    .line 41
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/kp;->b:Lru/rustore/sdk/pay/internal/xm;

    .line 42
    .line 43
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/kp;->c:Lru/rustore/sdk/pay/internal/q;

    .line 44
    .line 45
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/kp;->d:Lru/rustore/sdk/pay/internal/v3;

    .line 46
    .line 47
    iput-object p5, p0, Lru/rustore/sdk/pay/internal/kp;->e:Lru/rustore/sdk/pay/internal/b4;

    .line 48
    .line 49
    iput-object p6, p0, Lru/rustore/sdk/pay/internal/kp;->f:Lru/rustore/sdk/pay/internal/g0;

    .line 50
    .line 51
    iput-object p7, p0, Lru/rustore/sdk/pay/internal/kp;->g:Lru/rustore/sdk/pay/internal/lf;

    .line 52
    .line 53
    sget-object p1, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 54
    .line 55
    sget-object p2, Lru/rustore/sdk/pay/internal/kp$b;->a:Lru/rustore/sdk/pay/internal/kp$b;

    .line 56
    .line 57
    invoke-virtual {p1, p2}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/kp;->h:Lru/rustore/sdk/reactive/single/Single;

    .line 62
    .line 63
    new-instance p2, Ljava/util/concurrent/atomic/AtomicReference;

    .line 64
    .line 65
    invoke-direct {p2, p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/kp;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 69
    .line 70
    return-void
.end method


# virtual methods
.method public final a(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;
    .locals 4

    .line 1
    :goto_0
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/kp;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lru/rustore/sdk/reactive/single/Single;

    .line 8
    .line 9
    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v2, Lru/rustore/sdk/pay/internal/kp$d;

    .line 15
    .line 16
    invoke-direct {v2, p1}, Lru/rustore/sdk/pay/internal/kp$d;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0, v2}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    new-instance v3, Lru/rustore/sdk/pay/internal/kp$e;

    .line 24
    .line 25
    invoke-direct {v3, p0, v1}, Lru/rustore/sdk/pay/internal/kp$e;-><init>(Lru/rustore/sdk/pay/internal/kp;Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v2, v3}, Lru/rustore/sdk/reactive/single/SingleDoOnSuccessKt;->doOnSuccess(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    new-instance v3, Lru/rustore/sdk/pay/internal/kp$f;

    .line 33
    .line 34
    invoke-direct {v3, p0, v1}, Lru/rustore/sdk/pay/internal/kp$f;-><init>(Lru/rustore/sdk/pay/internal/kp;Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v2, v3}, Lru/rustore/sdk/reactive/single/SingleDoOnErrorKt;->doOnError(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/kp;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 45
    .line 46
    :cond_0
    invoke-virtual {v1, v0, v2}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_1

    .line 51
    .line 52
    sget-object p1, Lru/rustore/sdk/pay/internal/kp$c;->a:Lru/rustore/sdk/pay/internal/kp$c;

    .line 53
    .line 54
    invoke-static {v2, p1}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    return-object p1

    .line 59
    :cond_1
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    if-eq v3, v0, :cond_0

    .line 64
    .line 65
    goto :goto_0
.end method
