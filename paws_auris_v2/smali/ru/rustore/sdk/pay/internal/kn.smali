.class public final Lru/rustore/sdk/pay/internal/kn;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/t6;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/an;Lru/rustore/sdk/pay/internal/t6;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/kn;->a:Lru/rustore/sdk/pay/internal/t6;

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
    .locals 3

    .line 1
    check-cast p1, Lׅ/c70;

    .line 2
    .line 3
    const-string v0, "transaction"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget v0, Lru/rustore/sdk/pay/R$anim;->sdk_pay_anim_fade_in:I

    .line 9
    .line 10
    sget v1, Lru/rustore/sdk/pay/R$anim;->sdk_pay_anim_fade_out:I

    .line 11
    .line 12
    iput v0, p1, Lׅ/c70;->B:I

    .line 13
    .line 14
    iput v1, p1, Lׅ/c70;->А:I

    .line 15
    .line 16
    iput v1, p1, Lׅ/c70;->A:I

    .line 17
    .line 18
    iput v1, p1, Lׅ/c70;->х:I

    .line 19
    .line 20
    sget v0, Lru/rustore/sdk/pay/R$id;->sdk_pay_pay_container:I

    .line 21
    .line 22
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/kn;->a:Lru/rustore/sdk/pay/internal/t6;

    .line 23
    .line 24
    const-string v2, "t6"

    .line 25
    .line 26
    invoke-virtual {p1, v0, v1, v2}, Lׅ/c70;->A(ILandroidx/fragment/app/B;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p1
.end method
