.class public final Lru/rustore/sdk/imaging/internal/m$j;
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
    iput-object p1, p0, Lru/rustore/sdk/imaging/internal/m$j;->a:Lru/rustore/sdk/imaging/internal/m;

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
    new-instance v0, Lru/rustore/sdk/imaging/internal/k;

    .line 2
    .line 3
    iget-object v1, p0, Lru/rustore/sdk/imaging/internal/m$j;->a:Lru/rustore/sdk/imaging/internal/m;

    .line 4
    .line 5
    invoke-static {v1}, Lru/rustore/sdk/imaging/internal/m;->a(Lru/rustore/sdk/imaging/internal/m;)Landroid/util/LruCache;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, Lru/rustore/sdk/imaging/internal/k;-><init>(Landroid/util/LruCache;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method
