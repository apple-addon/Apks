.class public final Lru/rustore/sdk/imaging/internal/m$g;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/imaging/internal/m;-><init>(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lru/rustore/sdk/imaging/internal/m;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/imaging/internal/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/imaging/internal/m$g;->a:Lru/rustore/sdk/imaging/internal/m;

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
    new-instance v0, Lru/rustore/sdk/imaging/internal/h;

    .line 2
    .line 3
    iget-object v1, p0, Lru/rustore/sdk/imaging/internal/m$g;->a:Lru/rustore/sdk/imaging/internal/m;

    .line 4
    .line 5
    iget-object v1, v1, Lru/rustore/sdk/imaging/internal/m;->b:Lkotlin/Lazy;

    .line 6
    .line 7
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 12
    .line 13
    iget-object v2, p0, Lru/rustore/sdk/imaging/internal/m$g;->a:Lru/rustore/sdk/imaging/internal/m;

    .line 14
    .line 15
    iget-object v2, v2, Lru/rustore/sdk/imaging/internal/m;->c:Lkotlin/Lazy;

    .line 16
    .line 17
    invoke-interface {v2}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lru/rustore/sdk/imaging/internal/b;

    .line 22
    .line 23
    iget-object v3, p0, Lru/rustore/sdk/imaging/internal/m$g;->a:Lru/rustore/sdk/imaging/internal/m;

    .line 24
    .line 25
    iget-object v3, v3, Lru/rustore/sdk/imaging/internal/m;->g:Lkotlin/Lazy;

    .line 26
    .line 27
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Lru/rustore/sdk/imaging/internal/c;

    .line 32
    .line 33
    iget-object v4, p0, Lru/rustore/sdk/imaging/internal/m$g;->a:Lru/rustore/sdk/imaging/internal/m;

    .line 34
    .line 35
    iget-object v4, v4, Lru/rustore/sdk/imaging/internal/m;->h:Lkotlin/Lazy;

    .line 36
    .line 37
    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Lru/rustore/sdk/imaging/internal/i;

    .line 42
    .line 43
    iget-object v5, p0, Lru/rustore/sdk/imaging/internal/m$g;->a:Lru/rustore/sdk/imaging/internal/m;

    .line 44
    .line 45
    iget-object v5, v5, Lru/rustore/sdk/imaging/internal/m;->i:Lkotlin/Lazy;

    .line 46
    .line 47
    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    check-cast v5, Lru/rustore/sdk/imaging/internal/j;

    .line 52
    .line 53
    invoke-direct/range {v0 .. v5}, Lru/rustore/sdk/imaging/internal/h;-><init>(Ljava/util/concurrent/ThreadPoolExecutor;Lru/rustore/sdk/imaging/internal/b;Lru/rustore/sdk/imaging/internal/c;Lru/rustore/sdk/imaging/internal/i;Lru/rustore/sdk/imaging/internal/j;)V

    .line 54
    .line 55
    .line 56
    return-object v0
.end method
