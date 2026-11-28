.class public final Lru/rustore/sdk/pay/internal/hp$v2;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/pay/internal/hp;-><init>(Landroid/content/Context;Lru/rustore/sdk/pay/model/ConsoleApplicationId;Ljava/util/Map;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/pay/internal/hp;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/pay/internal/hp;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/pay/internal/hp$v2;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, Lru/rustore/sdk/pay/internal/m8;

    .line 2
    .line 3
    new-instance v1, Lru/rustore/sdk/install/identifier/InstallIdentifierClientProvider;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, Lru/rustore/sdk/pay/internal/hp$v2;->a:Lru/rustore/sdk/pay/internal/hp;

    .line 9
    .line 10
    iget-object v2, v2, Lru/rustore/sdk/pay/internal/hp;->a:Landroid/content/Context;

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Lru/rustore/sdk/install/identifier/InstallIdentifierClientProvider;->provide(Landroid/content/Context;)Lru/rustore/sdk/install/identifier/InstallIdentifierClient;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-direct {v0, v1}, Lru/rustore/sdk/pay/internal/m8;-><init>(Lru/rustore/sdk/install/identifier/InstallIdentifierClient;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method
