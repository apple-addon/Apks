.class public final Lru/rustore/sdk/pay/internal/je$a;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/je;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/je;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/je;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/je$a;->a:Lru/rustore/sdk/pay/internal/je;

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
    check-cast p1, Lru/rustore/sdk/pay/internal/te;

    .line 2
    .line 3
    const-string v0, "state"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/te$a;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/16 v2, 0x8

    .line 12
    .line 13
    if-eqz v0, :cond_3

    .line 14
    .line 15
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/je$a;->a:Lru/rustore/sdk/pay/internal/je;

    .line 16
    .line 17
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/je;->j:Landroid/view/View;

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/je;->d:Landroid/view/View;

    .line 26
    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 31
    .line 32
    .line 33
    :goto_1
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/je;->c:Landroid/view/View;

    .line 34
    .line 35
    if-nez p1, :cond_2

    .line 36
    .line 37
    goto :goto_6

    .line 38
    :cond_2
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    goto :goto_6

    .line 42
    :cond_3
    instance-of v0, p1, Lru/rustore/sdk/pay/internal/te$c;

    .line 43
    .line 44
    if-eqz v0, :cond_7

    .line 45
    .line 46
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/je$a;->a:Lru/rustore/sdk/pay/internal/je;

    .line 47
    .line 48
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/je;->c:Landroid/view/View;

    .line 49
    .line 50
    if-nez v0, :cond_4

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_4
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 54
    .line 55
    .line 56
    :goto_2
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/je;->d:Landroid/view/View;

    .line 57
    .line 58
    if-nez v0, :cond_5

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_5
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 62
    .line 63
    .line 64
    :goto_3
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/je;->j:Landroid/view/View;

    .line 65
    .line 66
    if-nez p1, :cond_6

    .line 67
    .line 68
    goto :goto_6

    .line 69
    :cond_6
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 70
    .line 71
    .line 72
    goto :goto_6

    .line 73
    :cond_7
    instance-of p1, p1, Lru/rustore/sdk/pay/internal/te$b;

    .line 74
    .line 75
    if-eqz p1, :cond_b

    .line 76
    .line 77
    iget-object p1, p0, Lru/rustore/sdk/pay/internal/je$a;->a:Lru/rustore/sdk/pay/internal/je;

    .line 78
    .line 79
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/je;->c:Landroid/view/View;

    .line 80
    .line 81
    if-nez v0, :cond_8

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_8
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 85
    .line 86
    .line 87
    :goto_4
    iget-object v0, p1, Lru/rustore/sdk/pay/internal/je;->j:Landroid/view/View;

    .line 88
    .line 89
    if-nez v0, :cond_9

    .line 90
    .line 91
    goto :goto_5

    .line 92
    :cond_9
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 93
    .line 94
    .line 95
    :goto_5
    iget-object p1, p1, Lru/rustore/sdk/pay/internal/je;->d:Landroid/view/View;

    .line 96
    .line 97
    if-nez p1, :cond_a

    .line 98
    .line 99
    goto :goto_6

    .line 100
    :cond_a
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 101
    .line 102
    .line 103
    :cond_b
    :goto_6
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 104
    .line 105
    return-object p1
.end method
