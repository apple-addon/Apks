.class public final Lru/rustore/sdk/pay/internal/c1;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/e1;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/e1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/c1;->a:Lru/rustore/sdk/pay/internal/e1;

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
    .locals 12

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/w0;

    .line 2
    .line 3
    const-string v0, "dto"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/c1;->a:Lru/rustore/sdk/pay/internal/e1;

    .line 9
    .line 10
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/e1;->c:Lru/rustore/sdk/pay/internal/b1;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    new-instance v1, Lru/rustore/sdk/pay/internal/v0;

    .line 16
    .line 17
    new-instance v2, Lru/rustore/sdk/pay/model/PurchaseId;

    .line 18
    .line 19
    iget-object v3, p1, Lru/rustore/sdk/pay/internal/w0;->a:Ljava/lang/String;

    .line 20
    .line 21
    invoke-direct {v2, v3}, Lru/rustore/sdk/pay/model/PurchaseId;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    new-instance v3, Lru/rustore/sdk/pay/model/InvoiceId;

    .line 25
    .line 26
    iget-object v4, p1, Lru/rustore/sdk/pay/internal/w0;->b:Ljava/lang/String;

    .line 27
    .line 28
    invoke-direct {v3, v4}, Lru/rustore/sdk/pay/model/InvoiceId;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/b1;->a:Lru/rustore/sdk/pay/internal/f1;

    .line 32
    .line 33
    iget-object v5, p1, Lru/rustore/sdk/pay/internal/w0;->f:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    invoke-static {v5}, Lru/rustore/sdk/pay/internal/f1;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/ApplicationPurchaseStatus;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/b1;->b:Lru/rustore/sdk/pay/internal/uj;

    .line 43
    .line 44
    iget-object v5, p1, Lru/rustore/sdk/pay/internal/w0;->h:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v0, v5}, Lru/rustore/sdk/pay/internal/uj;->a(Ljava/lang/String;)Lru/rustore/sdk/pay/model/PurchaseType;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    new-instance v7, Lru/rustore/sdk/pay/model/Url;

    .line 51
    .line 52
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/w0;->j:Lru/rustore/sdk/pay/internal/pd;

    .line 53
    .line 54
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/pd;->c:Ljava/lang/String;

    .line 55
    .line 56
    invoke-direct {v7, v0}, Lru/rustore/sdk/pay/model/Url;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    new-instance v8, Lru/rustore/sdk/pay/model/Description;

    .line 60
    .line 61
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/w0;->j:Lru/rustore/sdk/pay/internal/pd;

    .line 62
    .line 63
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/pd;->b:Ljava/lang/String;

    .line 64
    .line 65
    invoke-direct {v8, v0}, Lru/rustore/sdk/pay/model/Description;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    new-instance v10, Lru/rustore/sdk/pay/model/Price;

    .line 69
    .line 70
    iget v0, p1, Lru/rustore/sdk/pay/internal/w0;->d:I

    .line 71
    .line 72
    invoke-direct {v10, v0}, Lru/rustore/sdk/pay/model/Price;-><init>(I)V

    .line 73
    .line 74
    .line 75
    new-instance v11, Lru/rustore/sdk/pay/model/Price;

    .line 76
    .line 77
    iget v0, p1, Lru/rustore/sdk/pay/internal/w0;->d:I

    .line 78
    .line 79
    invoke-direct {v11, v0}, Lru/rustore/sdk/pay/model/Price;-><init>(I)V

    .line 80
    .line 81
    .line 82
    new-instance v9, Lru/rustore/sdk/pay/model/AmountLabel;

    .line 83
    .line 84
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/w0;->e:Ljava/lang/String;

    .line 85
    .line 86
    invoke-direct {v9, p1}, Lru/rustore/sdk/pay/model/AmountLabel;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    new-instance v6, Lru/rustore/sdk/pay/internal/u0;

    .line 90
    .line 91
    invoke-direct/range {v6 .. v11}, Lru/rustore/sdk/pay/internal/u0;-><init>(Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/Description;Lru/rustore/sdk/pay/model/AmountLabel;Lru/rustore/sdk/pay/model/Price;Lru/rustore/sdk/pay/model/Price;)V

    .line 92
    .line 93
    .line 94
    invoke-direct/range {v1 .. v6}, Lru/rustore/sdk/pay/internal/v0;-><init>(Lru/rustore/sdk/pay/model/PurchaseId;Lru/rustore/sdk/pay/model/InvoiceId;Lru/rustore/sdk/pay/model/ApplicationPurchaseStatus;Lru/rustore/sdk/pay/model/PurchaseType;Lru/rustore/sdk/pay/internal/u0;)V

    .line 95
    .line 96
    .line 97
    return-object v1
.end method
