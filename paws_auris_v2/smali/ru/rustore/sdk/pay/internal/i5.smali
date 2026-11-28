.class public final Lru/rustore/sdk/pay/internal/i5;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/o5;

.field public final b:Lru/rustore/sdk/pay/internal/y4;

.field public final c:Lru/rustore/sdk/pay/internal/u4;

.field public final d:Lru/rustore/sdk/pay/internal/c5;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/o5;Lru/rustore/sdk/pay/internal/y4;Lru/rustore/sdk/pay/internal/u4;Lru/rustore/sdk/pay/internal/c5;)V
    .locals 1

    .line 1
    const-string v0, "dateTimeMapper"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "statusMapper"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "segmentMapper"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "couponUseConditionTypeMapper"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/i5;->a:Lru/rustore/sdk/pay/internal/o5;

    .line 25
    .line 26
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/i5;->b:Lru/rustore/sdk/pay/internal/y4;

    .line 27
    .line 28
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/i5;->c:Lru/rustore/sdk/pay/internal/u4;

    .line 29
    .line 30
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/i5;->d:Lru/rustore/sdk/pay/internal/c5;

    .line 31
    .line 32
    return-void
.end method
