.class public final Lru/rustore/sdk/metrics/internal/s;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/metrics/internal/w;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/metrics/internal/w;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/metrics/internal/s;->a:Lru/rustore/sdk/metrics/internal/w;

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
    .locals 2

    .line 1
    new-instance v0, Ljava/net/URI;

    .line 2
    .line 3
    iget-object v1, p0, Lru/rustore/sdk/metrics/internal/s;->a:Lru/rustore/sdk/metrics/internal/w;

    .line 4
    .line 5
    iget-object v1, v1, Lru/rustore/sdk/metrics/internal/w;->a:Lru/rustore/sdk/metrics/internal/b;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const-string v1, "https://stats-dg.rustore.ru"

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/net/URI;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v1, "/v1/send_custom_event_batch"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/net/URI;->resolve(Ljava/lang/String;)Ljava/net/URI;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Ljava/net/URI;->toURL()Ljava/net/URL;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method
