.class public final Lru/rustore/sdk/pay/internal/p7;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/t7;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/t7;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/p7;->a:Lru/rustore/sdk/pay/internal/t7;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/p7;->b:Ljava/lang/String;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/p7;->a:Lru/rustore/sdk/pay/internal/t7;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/t7;->a:Lru/rustore/sdk/pay/internal/jf;

    .line 4
    .line 5
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/p7;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const-string v2, "keyId"

    .line 11
    .line 12
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/jf;->b:Lru/rustore/sdk/pay/internal/z3;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/z3;->a:Landroid/content/SharedPreferences;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    new-instance v2, Lru/rustore/sdk/pay/internal/xe;

    .line 30
    .line 31
    invoke-direct {v2, v1, v0}, Lru/rustore/sdk/pay/internal/xe;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-object v2
.end method
