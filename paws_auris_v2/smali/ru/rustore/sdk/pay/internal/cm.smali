.class public final Lru/rustore/sdk/pay/internal/cm;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/dm;

.field public final synthetic b:Lru/rustore/sdk/pay/model/AppUserEmail;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/dm;Lru/rustore/sdk/pay/model/AppUserEmail;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/cm;->a:Lru/rustore/sdk/pay/internal/dm;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/cm;->b:Lru/rustore/sdk/pay/model/AppUserEmail;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lkotlin/Unit;

    .line 2
    .line 3
    const-string v0, "it"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/cm;->a:Lru/rustore/sdk/pay/internal/dm;

    .line 9
    .line 10
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/dm;->d:Lru/rustore/sdk/pay/internal/zl;

    .line 11
    .line 12
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/cm;->b:Lru/rustore/sdk/pay/model/AppUserEmail;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    const-string v1, "appUserEmail"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/zl;->a:Lru/rustore/sdk/pay/internal/an;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Lru/rustore/sdk/pay/model/AppUserEmail;->getValue()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v1, "emailValue"

    .line 32
    .line 33
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    new-instance v2, Lru/rustore/sdk/pay/internal/wr;

    .line 37
    .line 38
    invoke-direct {v2}, Lru/rustore/sdk/pay/internal/wr;-><init>()V

    .line 39
    .line 40
    .line 41
    new-instance v3, Lkotlin/Pair;

    .line 42
    .line 43
    invoke-direct {v3, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    const/4 v0, 0x1

    .line 47
    new-array v0, v0, [Lkotlin/Pair;

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    aput-object v3, v0, v1

    .line 51
    .line 52
    invoke-static {v0}, Lׅ/yn1;->х([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v2, v0}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 57
    .line 58
    .line 59
    new-instance v0, Lru/rustore/sdk/pay/internal/jn;

    .line 60
    .line 61
    invoke-direct {v0, p1, v2}, Lru/rustore/sdk/pay/internal/jn;-><init>(Lru/rustore/sdk/pay/internal/an;Lru/rustore/sdk/pay/internal/wr;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v2, v0}, Lru/rustore/sdk/pay/internal/an;->a(Landroidx/fragment/app/B;Lkotlin/jvm/functions/Function1;)V

    .line 65
    .line 66
    .line 67
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 68
    .line 69
    return-object p1
.end method
