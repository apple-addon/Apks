.class public final Lru/rustore/sdk/pay/internal/ul$a;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/ul;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/ul;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/ul;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/ul$a;->a:Lru/rustore/sdk/pay/internal/ul;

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
    .locals 2

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/am;

    .line 2
    .line 3
    const-string v0, "state"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/am$a;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/ul$a;->a:Lru/rustore/sdk/pay/internal/ul;

    .line 13
    .line 14
    check-cast p1, Lru/rustore/sdk/pay/internal/am$a;

    .line 15
    .line 16
    invoke-static {v0, p1}, Lru/rustore/sdk/pay/internal/ul;->a(Lru/rustore/sdk/pay/internal/ul;Lru/rustore/sdk/pay/internal/am$a;)V

    .line 17
    .line 18
    .line 19
    goto :goto_4

    .line 20
    :cond_0
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/am$c;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ul$a;->a:Lru/rustore/sdk/pay/internal/ul;

    .line 25
    .line 26
    invoke-static {p1}, Lru/rustore/sdk/pay/internal/ul;->a(Lru/rustore/sdk/pay/internal/ul;)V

    .line 27
    .line 28
    .line 29
    goto :goto_4

    .line 30
    :cond_1
    instance-of p1, p1, Lru/rustore/sdk/pay/internal/am$b;

    .line 31
    .line 32
    if-eqz p1, :cond_7

    .line 33
    .line 34
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/ul$a;->a:Lru/rustore/sdk/pay/internal/ul;

    .line 35
    .line 36
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/ul;->c:Landroid/widget/LinearLayout;

    .line 37
    .line 38
    const/16 v1, 0x8

    .line 39
    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 44
    .line 45
    .line 46
    :goto_0
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/ul;->f:Landroid/widget/Button;

    .line 47
    .line 48
    if-nez v0, :cond_3

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_3
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 52
    .line 53
    .line 54
    :goto_1
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/ul;->h:Landroid/view/View;

    .line 55
    .line 56
    if-nez v0, :cond_4

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 60
    .line 61
    .line 62
    :goto_2
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/ul;->i:Landroid/widget/LinearLayout;

    .line 63
    .line 64
    const/4 v1, 0x0

    .line 65
    if-nez v0, :cond_5

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 69
    .line 70
    .line 71
    :goto_3
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/ul;->j:Landroid/widget/LinearLayout;

    .line 72
    .line 73
    if-nez p1, :cond_6

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_6
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 77
    .line 78
    .line 79
    :cond_7
    :goto_4
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 80
    .line 81
    return-object p1
.end method
