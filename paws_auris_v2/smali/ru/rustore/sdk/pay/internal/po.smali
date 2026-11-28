.class public final Lru/rustore/sdk/pay/internal/po;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Lru/rustore/sdk/pay/internal/oo;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/oo;)V
    .locals 1

    .line 1
    const-string v0, "dataSource"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/po;->a:Lru/rustore/sdk/pay/internal/oo;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Lru/rustore/sdk/pay/model/SdkTheme;
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/po;->a:Lru/rustore/sdk/pay/internal/oo;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/oo;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lru/rustore/sdk/pay/model/SdkTheme;

    .line 10
    .line 11
    return-object v0
.end method
