.class public final Lru/rustore/sdk/pay/internal/to$e;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/to;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/to;

.field public final synthetic b:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/to;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/to$e;->a:Lru/rustore/sdk/pay/internal/to;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/to$e;->b:Landroid/os/Bundle;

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
    .locals 2

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/xo;

    .line 2
    .line 3
    const-string v0, "state"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/to$e;->a:Lru/rustore/sdk/pay/internal/to;

    .line 9
    .line 10
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/xo;->a:Lru/rustore/sdk/pay/model/Url;

    .line 11
    .line 12
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/to$e;->b:Landroid/os/Bundle;

    .line 13
    .line 14
    invoke-virtual {v0, p1, v1}, Lru/rustore/sdk/pay/internal/to;->a(Lru/rustore/sdk/pay/model/Url;Landroid/os/Bundle;)V

    .line 15
    .line 16
    .line 17
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p1
.end method
