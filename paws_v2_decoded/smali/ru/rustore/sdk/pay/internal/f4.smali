.class public final Lru/rustore/sdk/pay/internal/f4;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/mc;

.field public final b:Lru/rustore/sdk/pay/internal/h6;

.field public final c:Lru/rustore/sdk/pay/internal/ec;

.field public final d:Lru/rustore/sdk/pay/internal/t8;

.field public final e:Lru/rustore/sdk/pay/internal/cb;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/mc;Lru/rustore/sdk/pay/internal/h6;Lru/rustore/sdk/pay/internal/ec;Lru/rustore/sdk/pay/internal/t8;Lru/rustore/sdk/pay/internal/cb;)V
    .locals 1

    .line 1
    const-string v0, "paymentOperationIdRepository"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "discountRepository"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "paymentMethodsRepository"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "lastUsedPaymentMethodRepository"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "paymentExtrasRepository"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/f4;->a:Lru/rustore/sdk/pay/internal/mc;

    .line 30
    .line 31
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/f4;->b:Lru/rustore/sdk/pay/internal/h6;

    .line 32
    .line 33
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/f4;->c:Lru/rustore/sdk/pay/internal/ec;

    .line 34
    .line 35
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/f4;->d:Lru/rustore/sdk/pay/internal/t8;

    .line 36
    .line 37
    iput-object p5, p0, Lru/rustore/sdk/pay/internal/f4;->e:Lru/rustore/sdk/pay/internal/cb;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/f4;->a:Lru/rustore/sdk/pay/internal/mc;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/mc;->a:Lru/rustore/sdk/pay/internal/lc;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    const/4 v1, 0x0

    .line 7
    :try_start_0
    iput-object v1, v0, Lru/rustore/sdk/pay/internal/lc;->a:Ljava/lang/String;

    .line 8
    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/f4;->b:Lru/rustore/sdk/pay/internal/h6;

    .line 11
    .line 12
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h6;->a:Lru/rustore/sdk/pay/internal/x3;

    .line 13
    .line 14
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/x3;->a:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/f4;->c:Lru/rustore/sdk/pay/internal/ec;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    sget-object v2, Lkotlin/collections/EmptyList;->INSTANCE:Lkotlin/collections/EmptyList;

    .line 25
    .line 26
    iput-object v2, v0, Lru/rustore/sdk/pay/internal/ec;->a:Ljava/util/List;

    .line 27
    .line 28
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/f4;->d:Lru/rustore/sdk/pay/internal/t8;

    .line 29
    .line 30
    iput-object v1, v0, Lru/rustore/sdk/pay/internal/t8;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 31
    .line 32
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/t8;->b:Lru/rustore/sdk/reactive/subject/MutableSubject;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lru/rustore/sdk/reactive/subject/MutableSubject;->emit(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/f4;->e:Lru/rustore/sdk/pay/internal/cb;

    .line 38
    .line 39
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/cb;->b:Lru/rustore/sdk/pay/internal/y3;

    .line 40
    .line 41
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/y3;->a:Lru/rustore/sdk/reactive/subject/MutableStateSubject;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Lru/rustore/sdk/reactive/subject/MutableStateSubject;->В(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :catchall_0
    move-exception v1

    .line 48
    monitor-exit v0

    .line 49
    throw v1
.end method
