.class final Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$1$1;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$1;->invoke(Lru/rustore/sdk/reactive/single/SingleEmitter;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:Lru/rustore/sdk/reactive/single/SingleEmitter;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/reactive/single/SingleEmitter;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$1$1;->B:Lru/rustore/sdk/reactive/single/SingleEmitter;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$1$1;->A:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$1$1;->invoke()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$1$1;->B:Lru/rustore/sdk/reactive/single/SingleEmitter;

    iget-object v1, p0, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$1$1;->A:Ljava/lang/Object;

    invoke-interface {v0, v1}, Lru/rustore/sdk/reactive/single/SingleEmitter;->success(Ljava/lang/Object;)V

    return-void
.end method
