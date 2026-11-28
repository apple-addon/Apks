.class public final Lru/rustore/sdk/pay/internal/q2;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/r2;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/r2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/q2;->a:Lru/rustore/sdk/pay/internal/r2;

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
    .locals 8

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    const-string v0, "list"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/q2;->a:Lru/rustore/sdk/pay/internal/r2;

    .line 9
    .line 10
    new-instance v1, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->x(Ljava/lang/Iterable;)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Lru/rustore/sdk/pay/internal/b2;

    .line 34
    .line 35
    iget-object v3, v0, Lru/rustore/sdk/pay/internal/r2;->b:Lru/rustore/sdk/pay/internal/c2;

    .line 36
    .line 37
    const-string v3, "dto"

    .line 38
    .line 39
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    new-instance v3, Lru/rustore/sdk/pay/internal/y1;

    .line 43
    .line 44
    new-instance v4, Lru/rustore/sdk/pay/internal/l0;

    .line 45
    .line 46
    iget-object v5, v2, Lru/rustore/sdk/pay/internal/b2;->a:Ljava/lang/String;

    .line 47
    .line 48
    invoke-direct {v4, v5}, Lru/rustore/sdk/pay/internal/l0;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    new-instance v5, Lru/rustore/sdk/pay/model/Url;

    .line 52
    .line 53
    iget-object v6, v2, Lru/rustore/sdk/pay/internal/b2;->b:Ljava/lang/String;

    .line 54
    .line 55
    invoke-direct {v5, v6}, Lru/rustore/sdk/pay/model/Url;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    new-instance v6, Lru/rustore/sdk/pay/model/PackageName;

    .line 59
    .line 60
    iget-object v7, v2, Lru/rustore/sdk/pay/internal/b2;->c:Ljava/lang/String;

    .line 61
    .line 62
    invoke-direct {v6, v7}, Lru/rustore/sdk/pay/model/PackageName;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    new-instance v7, Lru/rustore/sdk/pay/internal/a3;

    .line 66
    .line 67
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/b2;->d:Ljava/lang/String;

    .line 68
    .line 69
    invoke-direct {v7, v2}, Lru/rustore/sdk/pay/internal/a3;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-direct {v3, v4, v5, v6, v7}, Lru/rustore/sdk/pay/internal/y1;-><init>(Lru/rustore/sdk/pay/internal/l0;Lru/rustore/sdk/pay/model/Url;Lru/rustore/sdk/pay/model/PackageName;Lru/rustore/sdk/pay/internal/a3;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    return-object v1
.end method
