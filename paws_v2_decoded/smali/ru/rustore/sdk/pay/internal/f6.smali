.class public final Lru/rustore/sdk/pay/internal/f6;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/h6;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/h6;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/f6;->a:Lru/rustore/sdk/pay/internal/h6;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/s5;

    .line 2
    .line 3
    const-string v0, "dto"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/f6;->a:Lru/rustore/sdk/pay/internal/h6;

    .line 9
    .line 10
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/h6;->c:Lru/rustore/sdk/pay/internal/i6;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lru/rustore/sdk/pay/internal/i6;->a(Lru/rustore/sdk/pay/internal/s5;)Lru/rustore/sdk/pay/internal/q5;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
