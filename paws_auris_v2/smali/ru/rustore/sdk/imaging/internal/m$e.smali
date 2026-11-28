.class public final Lru/rustore/sdk/imaging/internal/m$e;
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
    iput-object p1, p0, Lru/rustore/sdk/imaging/internal/m$e;->a:Lru/rustore/sdk/imaging/internal/m;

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
    new-instance v0, Lru/rustore/sdk/imaging/internal/g;

    .line 2
    .line 3
    iget-object v1, p0, Lru/rustore/sdk/imaging/internal/m$e;->a:Lru/rustore/sdk/imaging/internal/m;

    .line 4
    .line 5
    iget-object v1, v1, Lru/rustore/sdk/imaging/internal/m;->e:Lkotlin/Lazy;

    .line 6
    .line 7
    invoke-interface {v1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Lru/rustore/sdk/imaging/internal/d;

    .line 12
    .line 13
    invoke-direct {v0, v1}, Lru/rustore/sdk/imaging/internal/g;-><init>(Lru/rustore/sdk/imaging/internal/d;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method
