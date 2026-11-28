.class public final Lru/rustore/sdk/pay/internal/fg;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/kh;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/fh$b;

.field public final synthetic c:Lru/rustore/sdk/pay/internal/lh;

.field public final synthetic d:Lru/rustore/sdk/pay/internal/kg;

.field public final synthetic e:Lru/rustore/sdk/pay/internal/t;

.field public final synthetic f:Lru/rustore/sdk/pay/model/InvoiceId;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/kh;Lru/rustore/sdk/pay/internal/fh$b;Lru/rustore/sdk/pay/internal/lh;Lru/rustore/sdk/pay/internal/kg;Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/fg;->a:Lru/rustore/sdk/pay/internal/kh;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/fg;->b:Lru/rustore/sdk/pay/internal/fh$b;

    .line 4
    .line 5
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/fg;->c:Lru/rustore/sdk/pay/internal/lh;

    .line 6
    .line 7
    iput-object p4, p0, Lru/rustore/sdk/pay/internal/fg;->d:Lru/rustore/sdk/pay/internal/kg;

    .line 8
    .line 9
    iput-object p5, p0, Lru/rustore/sdk/pay/internal/fg;->e:Lru/rustore/sdk/pay/internal/t;

    .line 10
    .line 11
    iput-object p6, p0, Lru/rustore/sdk/pay/internal/fg;->f:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    const-string v0, "error"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/fg;->a:Lru/rustore/sdk/pay/internal/kh;

    .line 9
    .line 10
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/fg;->b:Lru/rustore/sdk/pay/internal/fh$b;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/kh;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/fg;->c:Lru/rustore/sdk/pay/internal/lh;

    .line 16
    .line 17
    sget-object v1, Lru/rustore/sdk/pay/internal/x5;->a:Lru/rustore/sdk/pay/internal/x5;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lru/rustore/sdk/pay/internal/lh;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/fg;->d:Lru/rustore/sdk/pay/internal/kg;

    .line 23
    .line 24
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/kg;->c:Lru/rustore/sdk/pay/internal/sf;

    .line 25
    .line 26
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/fg;->e:Lru/rustore/sdk/pay/internal/t;

    .line 27
    .line 28
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/fg;->f:Lru/rustore/sdk/pay/model/InvoiceId;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v0, v1, v2, p1}, Lru/rustore/sdk/pay/internal/sf;->a(Lru/rustore/sdk/pay/internal/t;Lru/rustore/sdk/pay/model/InvoiceId;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p1
.end method
