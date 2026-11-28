.class public final Lru/rustore/sdk/pay/internal/h1$b;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/h1;->a(Lru/rustore/sdk/pay/internal/ym;)Lru/rustore/sdk/reactive/single/Single;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/h1;

.field public final synthetic b:Lru/rustore/sdk/pay/internal/ym;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/h1;Lru/rustore/sdk/pay/internal/ym;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/h1$b;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/h1$b;->b:Lru/rustore/sdk/pay/internal/ym;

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
    check-cast p1, Lru/rustore/sdk/pay/internal/n9;

    .line 2
    .line 3
    const-string v0, "response"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/h1$b;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 9
    .line 10
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/h1$b;->b:Lru/rustore/sdk/pay/internal/ym;

    .line 11
    .line 12
    iget v2, p1, Lru/rustore/sdk/pay/internal/n9;->b:I

    .line 13
    .line 14
    const/16 v3, 0x191

    .line 15
    .line 16
    if-eq v2, v3, :cond_0

    .line 17
    .line 18
    sget-object v0, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 19
    .line 20
    new-instance v1, Lru/rustore/sdk/pay/internal/m1;

    .line 21
    .line 22
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/m1;-><init>(Lru/rustore/sdk/pay/internal/n9;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1

    .line 30
    :cond_0
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/h1;->b:Lru/rustore/sdk/pay/internal/kp;

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    new-instance v3, Lru/rustore/sdk/pay/internal/sp;

    .line 36
    .line 37
    invoke-direct {v3, v2}, Lru/rustore/sdk/pay/internal/sp;-><init>(Lru/rustore/sdk/pay/internal/kp;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2, v3}, Lru/rustore/sdk/pay/internal/kp;->a(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    new-instance v3, Lru/rustore/sdk/pay/internal/k1;

    .line 45
    .line 46
    invoke-direct {v3, v0, p1, v0, v1}, Lru/rustore/sdk/pay/internal/k1;-><init>(Lru/rustore/sdk/pay/internal/h1;Lru/rustore/sdk/pay/internal/n9;Lru/rustore/sdk/pay/internal/h1;Lru/rustore/sdk/pay/internal/ym;)V

    .line 47
    .line 48
    .line 49
    invoke-static {v2, v3}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    return-object p1
.end method
