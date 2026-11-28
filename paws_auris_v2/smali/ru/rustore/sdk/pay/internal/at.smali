.class public final Lru/rustore/sdk/pay/internal/at;
.super Lׅ/st;
.source "_"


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
.method public final areContentsTheSame(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/zs;

    .line 2
    .line 3
    check-cast p2, Lru/rustore/sdk/pay/internal/zs;

    .line 4
    .line 5
    const-string v0, "oldItem"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v0, "newItem"

    .line 11
    .line 12
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/zs$a;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    instance-of v0, p2, Lru/rustore/sdk/pay/internal/zs$a;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1

    .line 28
    :cond_0
    instance-of p1, p1, Lru/rustore/sdk/pay/internal/zs$b;

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    instance-of p1, p2, Lru/rustore/sdk/pay/internal/zs$b;

    .line 33
    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    return p1

    .line 38
    :cond_1
    const/4 p1, 0x0

    .line 39
    return p1
.end method

.method public final areItemsTheSame(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/zs;

    .line 2
    .line 3
    check-cast p2, Lru/rustore/sdk/pay/internal/zs;

    .line 4
    .line 5
    const-string v0, "oldItem"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v0, "newItem"

    .line 11
    .line 12
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/zs$a;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    instance-of v0, p2, Lru/rustore/sdk/pay/internal/zs$a;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    check-cast p1, Lru/rustore/sdk/pay/internal/zs$a;

    .line 24
    .line 25
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/zs$a;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 26
    .line 27
    check-cast p2, Lru/rustore/sdk/pay/internal/zs$a;

    .line 28
    .line 29
    iget-object p2, p2, Lru/rustore/sdk/pay/internal/zs$a;->a:Lru/rustore/sdk/pay/internal/qb;

    .line 30
    .line 31
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    return p1

    .line 36
    :cond_0
    instance-of p1, p1, Lru/rustore/sdk/pay/internal/zs$b;

    .line 37
    .line 38
    if-eqz p1, :cond_1

    .line 39
    .line 40
    instance-of p1, p2, Lru/rustore/sdk/pay/internal/zs$b;

    .line 41
    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    const/4 p1, 0x1

    .line 45
    return p1

    .line 46
    :cond_1
    const/4 p1, 0x0

    .line 47
    return p1
.end method
