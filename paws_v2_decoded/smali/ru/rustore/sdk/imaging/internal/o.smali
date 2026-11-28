.class public final Lru/rustore/sdk/imaging/internal/o;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lru/rustore/sdk/imaging/internal/m;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/imaging/internal/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/imaging/internal/o;->a:Lru/rustore/sdk/imaging/internal/m;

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
    .locals 1

    .line 1
    iget-object v0, p0, Lru/rustore/sdk/imaging/internal/o;->a:Lru/rustore/sdk/imaging/internal/m;

    .line 2
    .line 3
    iget-object v0, v0, Lru/rustore/sdk/imaging/internal/m;->m:Lkotlin/Lazy;

    .line 4
    .line 5
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljavax/net/ssl/SSLSocketFactory;

    .line 10
    .line 11
    return-object v0
.end method
