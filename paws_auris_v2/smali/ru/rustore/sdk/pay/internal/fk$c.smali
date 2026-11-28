.class public final Lru/rustore/sdk/pay/internal/fk$c;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/fk;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/fk;

.field public final synthetic b:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/fk;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/fk$c;->a:Lru/rustore/sdk/pay/internal/fk;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/fk$c;->b:Landroid/os/Bundle;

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
    .locals 3

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/e9;

    .line 2
    .line 3
    const-string v0, "state"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/e9$a;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/16 v2, 0x8

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/fk$c;->a:Lru/rustore/sdk/pay/internal/fk;

    .line 16
    .line 17
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/fk;->d:Landroid/view/View;

    .line 18
    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/fk$c;->a:Lru/rustore/sdk/pay/internal/fk;

    .line 26
    .line 27
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/fk;->c:Landroid/webkit/WebView;

    .line 28
    .line 29
    if-nez p1, :cond_1

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 33
    .line 34
    .line 35
    :goto_1
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/fk$c;->a:Lru/rustore/sdk/pay/internal/fk;

    .line 36
    .line 37
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/fk$c;->b:Landroid/os/Bundle;

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Lru/rustore/sdk/pay/internal/fk;->a(Landroid/os/Bundle;)V

    .line 40
    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_2
    sget-object v0, Lru/rustore/sdk/pay/internal/e9$b;->a:Lru/rustore/sdk/pay/internal/e9$b;

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_5

    .line 50
    .line 51
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/fk$c;->a:Lru/rustore/sdk/pay/internal/fk;

    .line 52
    .line 53
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/fk;->c:Landroid/webkit/WebView;

    .line 54
    .line 55
    if-nez p1, :cond_3

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_3
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 59
    .line 60
    .line 61
    :goto_2
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/fk$c;->a:Lru/rustore/sdk/pay/internal/fk;

    .line 62
    .line 63
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/fk;->d:Landroid/view/View;

    .line 64
    .line 65
    if-nez p1, :cond_4

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_4
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 69
    .line 70
    .line 71
    :cond_5
    :goto_3
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 72
    .line 73
    return-object p1
.end method
