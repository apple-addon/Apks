.class public final Lru/rustore/sdk/pay/internal/ve$c;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/ve;->a(Lru/rustore/sdk/pay/internal/ue;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/ve;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/ve;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ve$c;->a:Lru/rustore/sdk/pay/internal/ve;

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
    check-cast p1, Lru/rustore/sdk/pay/internal/sa;

    .line 2
    .line 3
    const-string v0, "it"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ve$c;->a:Lru/rustore/sdk/pay/internal/ve;

    .line 9
    .line 10
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ve;->f:Lru/rustore/sdk/pay/internal/se;

    .line 11
    .line 12
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/se;->a:Lru/rustore/sdk/pay/internal/an;

    .line 13
    .line 14
    invoke-virtual {p1}, Lru/rustore/sdk/pay/internal/an;->a()Landroidx/fragment/app/A;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, Landroidx/fragment/app/A;->u()V

    .line 21
    .line 22
    .line 23
    :cond_0
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p1
.end method
