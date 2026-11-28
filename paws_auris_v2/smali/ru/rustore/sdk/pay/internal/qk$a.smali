.class public final synthetic Lru/rustore/sdk/pay/internal/qk$a;
.super Lkotlin/jvm/internal/FunctionReferenceImpl;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/qk;->a(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/wk;)V
    .locals 6

    .line 1
    const-string v4, "proceedPostMessage"

    .line 2
    .line 3
    const-string v5, "proceedPostMessage(Ljava/lang/String;)V"

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const-class v2, Lru/rustore/sdk/pay/internal/wk;

    .line 7
    .line 8
    move-object v0, p0

    .line 9
    move-object v3, p1

    .line 10
    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/FunctionReference;-><init>(ILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "p0"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lkotlin/jvm/internal/CallableReference;->receiver:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lru/rustore/sdk/pay/internal/wk;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/wk;->a:Lru/rustore/sdk/pay/internal/cp;

    .line 16
    .line 17
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/hp;->L3:Lkotlin/Lazy;

    .line 18
    .line 19
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lru/rustore/sdk/pay/internal/lm;

    .line 24
    .line 25
    new-instance v1, Lru/rustore/sdk/pay/internal/jm;

    .line 26
    .line 27
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/lm;->a:Lru/rustore/sdk/pay/internal/es;

    .line 28
    .line 29
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/lm;->b:Lru/rustore/sdk/pay/internal/b7;

    .line 30
    .line 31
    iget-object v4, v0, Lru/rustore/sdk/pay/internal/lm;->c:Lru/rustore/sdk/pay/internal/n;

    .line 32
    .line 33
    iget-object v5, v0, Lru/rustore/sdk/pay/internal/lm;->d:Lru/rustore/sdk/pay/internal/h7;

    .line 34
    .line 35
    iget-object v6, v0, Lru/rustore/sdk/pay/internal/lm;->e:Lru/rustore/sdk/pay/internal/u7;

    .line 36
    .line 37
    iget-object v7, v0, Lru/rustore/sdk/pay/internal/lm;->f:Lru/rustore/sdk/pay/internal/n7;

    .line 38
    .line 39
    iget-object v8, v0, Lru/rustore/sdk/pay/internal/lm;->g:Lru/rustore/sdk/pay/internal/om;

    .line 40
    .line 41
    iget-object v9, v0, Lru/rustore/sdk/pay/internal/lm;->h:Lru/rustore/sdk/pay/internal/mm;

    .line 42
    .line 43
    iget-object v10, v0, Lru/rustore/sdk/pay/internal/lm;->i:Lru/rustore/sdk/pay/internal/km;

    .line 44
    .line 45
    iget-object v11, v0, Lru/rustore/sdk/pay/internal/lm;->j:Lru/rustore/sdk/pay/internal/cd;

    .line 46
    .line 47
    iget-object v12, v0, Lru/rustore/sdk/pay/internal/lm;->k:Lru/rustore/sdk/pay/internal/r9;

    .line 48
    .line 49
    invoke-direct/range {v1 .. v12}, Lru/rustore/sdk/pay/internal/jm;-><init>(Lru/rustore/sdk/pay/internal/es;Lru/rustore/sdk/pay/internal/b7;Lru/rustore/sdk/pay/internal/n;Lru/rustore/sdk/pay/internal/h7;Lru/rustore/sdk/pay/internal/u7;Lru/rustore/sdk/pay/internal/n7;Lru/rustore/sdk/pay/internal/om;Lru/rustore/sdk/pay/internal/mm;Lru/rustore/sdk/pay/internal/km;Lru/rustore/sdk/pay/internal/cd;Lru/rustore/sdk/pay/internal/r9;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, p1}, Lru/rustore/sdk/pay/internal/jm;->c(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p1
.end method
