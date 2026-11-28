.class public final Lru/rustore/sdk/pay/internal/y9$a;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/y9;->a(Ljava/lang/String;Lru/rustore/sdk/pay/internal/ym;)Lru/rustore/sdk/reactive/single/Single;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/y9;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lru/rustore/sdk/pay/internal/ym;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/y9;Ljava/lang/String;Lru/rustore/sdk/pay/internal/ym;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/y9$a;->a:Lru/rustore/sdk/pay/internal/y9;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/pay/internal/y9$a;->b:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lru/rustore/sdk/pay/internal/y9$a;->c:Lru/rustore/sdk/pay/internal/ym;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/pay/internal/y9$a;->a:Lru/rustore/sdk/pay/internal/y9;

    .line 2
    .line 3
    iget-object v1, v0, Lru/rustore/sdk/pay/internal/y9;->g:Lru/rustore/sdk/pay/internal/e7;

    .line 4
    .line 5
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/y9$a;->b:Ljava/lang/String;

    .line 6
    .line 7
    new-instance v3, Lru/rustore/sdk/pay/internal/x9;

    .line 8
    .line 9
    iget-object v4, p0, Lru/rustore/sdk/pay/internal/y9$a;->c:Lru/rustore/sdk/pay/internal/ym;

    .line 10
    .line 11
    invoke-direct {v3, v0, v4}, Lru/rustore/sdk/pay/internal/x9;-><init>(Lru/rustore/sdk/pay/internal/y9;Lru/rustore/sdk/pay/internal/ym;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v2, v3}, Lru/rustore/sdk/pay/internal/e7;->a(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/pay/internal/n9;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method
