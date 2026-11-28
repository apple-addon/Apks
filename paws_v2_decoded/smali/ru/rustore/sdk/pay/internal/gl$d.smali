.class public final Lru/rustore/sdk/pay/internal/gl$d;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/gl;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/gl;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/gl;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/gl$d;->a:Lru/rustore/sdk/pay/internal/gl;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/gl$d;->a:Lru/rustore/sdk/pay/internal/gl;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/B;->requireArguments()Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const-string v3, "bindingId"

    .line 11
    .line 12
    const/16 v4, 0x21

    .line 13
    .line 14
    if-lt v1, v4, :cond_0

    .line 15
    .line 16
    const-class v5, Lru/rustore/sdk/pay/internal/l3;

    .line 17
    .line 18
    invoke-virtual {v0, v3, v5}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;Ljava/lang/Class;)Ljava/io/Serializable;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {v0, v3}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    instance-of v3, v0, Lru/rustore/sdk/pay/internal/l3;

    .line 28
    .line 29
    if-nez v3, :cond_1

    .line 30
    .line 31
    move-object v0, v2

    .line 32
    :cond_1
    check-cast v0, Lru/rustore/sdk/pay/internal/l3;

    .line 33
    .line 34
    :goto_0
    const-string v3, "Required value was null."

    .line 35
    .line 36
    if-eqz v0, :cond_5

    .line 37
    .line 38
    check-cast v0, Lru/rustore/sdk/pay/internal/l3;

    .line 39
    .line 40
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/l3;->a:Ljava/lang/String;

    .line 41
    .line 42
    iget-object v5, p0, Lru/rustore/sdk/pay/internal/gl$d;->a:Lru/rustore/sdk/pay/internal/gl;

    .line 43
    .line 44
    invoke-virtual {v5}, Landroidx/fragment/app/B;->requireArguments()Landroid/os/Bundle;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    const-string v6, "purchaseId"

    .line 49
    .line 50
    if-lt v1, v4, :cond_2

    .line 51
    .line 52
    const-class v1, Lru/rustore/sdk/pay/model/PurchaseId;

    .line 53
    .line 54
    invoke-virtual {v5, v6, v1}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;Ljava/lang/Class;)Ljava/io/Serializable;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    goto :goto_2

    .line 59
    :cond_2
    invoke-virtual {v5, v6}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    instance-of v4, v1, Lru/rustore/sdk/pay/model/PurchaseId;

    .line 64
    .line 65
    if-nez v4, :cond_3

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    move-object v2, v1

    .line 69
    :goto_1
    move-object v1, v2

    .line 70
    check-cast v1, Lru/rustore/sdk/pay/model/PurchaseId;

    .line 71
    .line 72
    :goto_2
    if-eqz v1, :cond_4

    .line 73
    .line 74
    check-cast v1, Lru/rustore/sdk/pay/model/PurchaseId;

    .line 75
    .line 76
    new-instance v2, Lru/rustore/sdk/pay/internal/nl;

    .line 77
    .line 78
    invoke-direct {v2, v0, v1}, Lru/rustore/sdk/pay/internal/nl;-><init>(Ljava/lang/String;Lru/rustore/sdk/pay/model/PurchaseId;)V

    .line 79
    .line 80
    .line 81
    return-object v2

    .line 82
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 83
    .line 84
    invoke-direct {v0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw v0

    .line 88
    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 89
    .line 90
    invoke-direct {v0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    throw v0
.end method
