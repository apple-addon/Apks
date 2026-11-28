.class public final Lru/rustore/sdk/pay/internal/h1$a;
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
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/h1$a;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/h1$a;->b:Lru/rustore/sdk/pay/internal/ym;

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
    .locals 5

    .line 1
    check-cast p1, Lru/rustore/sdk/pay/internal/jp;

    .line 2
    .line 3
    const-string v0, "session"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/h1$a;->a:Lru/rustore/sdk/pay/internal/h1;

    .line 9
    .line 10
    iget-object v1, p0, Lru/rustore/sdk/pay/internal/h1$a;->b:Lru/rustore/sdk/pay/internal/ym;

    .line 11
    .line 12
    iget-object v2, v0, Lru/rustore/sdk/pay/internal/h1;->i:Lru/rustore/sdk/pay/internal/e7;

    .line 13
    .line 14
    invoke-interface {p1}, Lru/rustore/sdk/pay/internal/jp;->b()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    new-instance v4, Lru/rustore/sdk/pay/internal/n1;

    .line 19
    .line 20
    invoke-direct {v4, v0, v1, p1}, Lru/rustore/sdk/pay/internal/n1;-><init>(Lru/rustore/sdk/pay/internal/h1;Lru/rustore/sdk/pay/internal/ym;Lru/rustore/sdk/pay/internal/jp;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2, v3, v4}, Lru/rustore/sdk/pay/internal/e7;->a(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/pay/internal/n9;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method
