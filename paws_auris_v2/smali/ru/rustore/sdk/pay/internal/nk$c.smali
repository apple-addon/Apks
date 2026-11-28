.class public final Lru/rustore/sdk/pay/internal/nk$c;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/nk;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/nk;

.field public final synthetic b:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/nk;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/nk$c;->a:Lru/rustore/sdk/pay/internal/nk;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/nk$c;->b:Landroid/os/Bundle;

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
    check-cast p1, Lru/rustore/sdk/pay/internal/nm;

    .line 2
    .line 3
    const-string v0, "state"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lru/rustore/sdk/pay/internal/nm$a;->a:Lru/rustore/sdk/pay/internal/nm$a;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    const/16 v2, 0x8

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/nk$c;->a:Lru/rustore/sdk/pay/internal/nk;

    .line 20
    .line 21
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/nk;->d:Landroid/view/View;

    .line 22
    .line 23
    if-nez p1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/nk$c;->a:Lru/rustore/sdk/pay/internal/nk;

    .line 30
    .line 31
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/nk;->c:Landroid/webkit/WebView;

    .line 32
    .line 33
    if-nez p1, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    :goto_1
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/nk$c;->a:Lru/rustore/sdk/pay/internal/nk;

    .line 40
    .line 41
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/nk$c;->b:Landroid/os/Bundle;

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Lru/rustore/sdk/pay/internal/nk;->a(Landroid/os/Bundle;)V

    .line 44
    .line 45
    .line 46
    goto :goto_3

    .line 47
    :cond_2
    sget-object v0, Lru/rustore/sdk/pay/internal/nm$b;->a:Lru/rustore/sdk/pay/internal/nm$b;

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_5

    .line 54
    .line 55
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/nk$c;->a:Lru/rustore/sdk/pay/internal/nk;

    .line 56
    .line 57
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/nk;->c:Landroid/webkit/WebView;

    .line 58
    .line 59
    if-nez p1, :cond_3

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_3
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 63
    .line 64
    .line 65
    :goto_2
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/nk$c;->a:Lru/rustore/sdk/pay/internal/nk;

    .line 66
    .line 67
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/nk;->d:Landroid/view/View;

    .line 68
    .line 69
    if-nez p1, :cond_4

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_4
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 73
    .line 74
    .line 75
    :cond_5
    :goto_3
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 76
    .line 77
    return-object p1
.end method
