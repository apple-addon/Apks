.class public final Lru/rustore/sdk/metrics/internal/b1$d;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/metrics/internal/b1;-><init>(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/metrics/internal/b1;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/metrics/internal/b1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/metrics/internal/b1$d;->a:Lru/rustore/sdk/metrics/internal/b1;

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
    .locals 6

    .line 1
    new-instance v0, Lru/rustore/sdk/metrics/internal/s0;

    .line 2
    .line 3
    new-instance v1, Lru/rustore/sdk/metrics/internal/w;

    .line 4
    .line 5
    new-instance v2, Lru/rustore/sdk/metrics/internal/b;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v3, Lru/rustore/sdk/metrics/internal/u0;

    .line 11
    .line 12
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    iget-object v4, p0, Lru/rustore/sdk/metrics/internal/b1$d;->a:Lru/rustore/sdk/metrics/internal/b1;

    .line 16
    .line 17
    iget-object v5, v4, Lru/rustore/sdk/metrics/internal/b1;->b:Lru/rustore/sdk/metrics/internal/b1$b;

    .line 18
    .line 19
    iget-object v4, v4, Lru/rustore/sdk/metrics/internal/b1;->e:Lkotlin/Lazy;

    .line 20
    .line 21
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    check-cast v4, Ljavax/net/ssl/SSLSocketFactory;

    .line 26
    .line 27
    invoke-direct {v1, v2, v3, v5, v4}, Lru/rustore/sdk/metrics/internal/w;-><init>(Lru/rustore/sdk/metrics/internal/b;Lru/rustore/sdk/metrics/internal/u0;Lru/rustore/sdk/metrics/internal/b1$b;Ljavax/net/ssl/SSLSocketFactory;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {v0, v1}, Lru/rustore/sdk/metrics/internal/s0;-><init>(Lru/rustore/sdk/metrics/internal/w;)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method
