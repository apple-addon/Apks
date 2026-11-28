.class public final Lru/rustore/sdk/pay/internal/vp;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/kp;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/kp;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/vp;->a:Lru/rustore/sdk/pay/internal/kp;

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
    check-cast p1, Lru/rustore/sdk/pay/internal/jp$a;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    sget-object v0, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 6
    .line 7
    new-instance v1, Lru/rustore/sdk/pay/internal/up;

    .line 8
    .line 9
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/up;-><init>(Lru/rustore/sdk/pay/internal/jp$a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_0
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/vp;->a:Lru/rustore/sdk/pay/internal/kp;

    .line 18
    .line 19
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/kp;->f:Lru/rustore/sdk/pay/internal/g0;

    .line 20
    .line 21
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/g0;->c:Lru/rustore/sdk/pay/internal/u8;

    .line 22
    .line 23
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/u8;->a:Landroid/content/SharedPreferences;

    .line 24
    .line 25
    const-string v1, "localUserId"

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v1, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    .line 33
    .line 34
    new-instance v2, Lru/rustore/sdk/pay/internal/c0;

    .line 35
    .line 36
    invoke-direct {v2, v0, p1}, Lru/rustore/sdk/pay/internal/c0;-><init>(Ljava/lang/String;Lru/rustore/sdk/pay/internal/g0;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v2}, Lru/rustore/sdk/reactive/single/Single$Companion;->from(Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v1, Lru/rustore/sdk/pay/internal/d0;

    .line 44
    .line 45
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/d0;-><init>(Lru/rustore/sdk/pay/internal/g0;)V

    .line 46
    .line 47
    .line 48
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleFlatMapKt;->flatMap(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    new-instance v1, Lru/rustore/sdk/pay/internal/e0;

    .line 53
    .line 54
    invoke-direct {v1, p1}, Lru/rustore/sdk/pay/internal/e0;-><init>(Lru/rustore/sdk/pay/internal/g0;)V

    .line 55
    .line 56
    .line 57
    invoke-static {v0, v1}, Lru/rustore/sdk/reactive/single/SingleDoOnSuccessKt;->doOnSuccess(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    sget-object v0, Lru/rustore/sdk/pay/internal/f0;->a:Lru/rustore/sdk/pay/internal/f0;

    .line 62
    .line 63
    invoke-static {p1, v0}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    sget-object v0, Lru/rustore/sdk/pay/internal/xp;->a:Lru/rustore/sdk/pay/internal/xp;

    .line 68
    .line 69
    invoke-static {p1, v0}, Lru/rustore/sdk/reactive/single/SingleMapKt;->map(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    return-object p1
.end method
