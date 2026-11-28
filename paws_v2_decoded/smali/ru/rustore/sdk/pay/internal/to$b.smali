.class public final synthetic Lru/rustore/sdk/pay/internal/to$b;
.super Lkotlin/jvm/internal/FunctionReferenceImpl;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/to;->a(Lru/rustore/sdk/pay/model/Url;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/yo;)V
    .locals 6

    .line 1
    const-string v4, "close"

    .line 2
    .line 3
    const-string v5, "close()V"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const-class v2, Lru/rustore/sdk/pay/internal/yo;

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
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lkotlin/jvm/internal/CallableReference;->receiver:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lru/rustore/sdk/pay/internal/yo;

    .line 4
    .line 5
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/yo;->e:Lru/rustore/sdk/pay/internal/so;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    new-instance v2, Lkotlin/collections/builders/MapBuilder;

    .line 11
    .line 12
    invoke-direct {v2}, Lkotlin/collections/builders/MapBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    iget-object v3, v1, Lru/rustore/sdk/pay/internal/so;->a:Lru/rustore/sdk/pay/internal/g7;

    .line 16
    .line 17
    invoke-virtual {v3}, Lru/rustore/sdk/pay/internal/g7;->a()Ljava/util/Map;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {v2, v3}, Lkotlin/collections/builders/MapBuilder;->putAll(Ljava/util/Map;)V

    .line 22
    .line 23
    .line 24
    const-string v3, "captcha_result"

    .line 25
    .line 26
    const-string v4, "0"

    .line 27
    .line 28
    invoke-virtual {v2, v3, v4}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    const-string v3, "error_message"

    .line 32
    .line 33
    const-string v4, "User could not pass captcha."

    .line 34
    .line 35
    invoke-virtual {v2, v3, v4}, Lkotlin/collections/builders/MapBuilder;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2}, Lkotlin/collections/builders/MapBuilder;->build()Lkotlin/collections/builders/MapBuilder;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    iget-object v1, v1, Lru/rustore/sdk/pay/internal/so;->b:Lru/rustore/sdk/pay/internal/v;

    .line 43
    .line 44
    const-string v3, "paySheetCaptcha.result"

    .line 45
    .line 46
    invoke-virtual {v1, v3, v2}, Lru/rustore/sdk/pay/internal/v;->a(Ljava/lang/String;Ljava/util/Map;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/yo;->a:Lru/rustore/sdk/pay/internal/wo;

    .line 50
    .line 51
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/wo;->a:Lru/rustore/sdk/pay/internal/an;

    .line 52
    .line 53
    iget-object v0, v0, Lru/rustore/sdk/pay/internal/an;->b:Lru/rustore/sdk/pay/internal/g8;

    .line 54
    .line 55
    if-eqz v0, :cond_0

    .line 56
    .line 57
    invoke-virtual {v0}, Lׅ/qh;->dismissAllowingStateLoss()V

    .line 58
    .line 59
    .line 60
    :cond_0
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 61
    .line 62
    return-object v0
.end method
