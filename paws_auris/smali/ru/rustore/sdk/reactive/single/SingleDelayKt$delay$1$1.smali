.class final Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$1;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1;->invoke(Ljava/lang/Object;)Lru/rustore/sdk/reactive/single/Single;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic A:Lru/rustore/sdk/reactive/core/Dispatcher;

.field public final synthetic B:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public final synthetic X:J

.field public final synthetic x:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lru/rustore/sdk/reactive/core/Dispatcher;JLjava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$1;->B:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$1;->A:Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 4
    .line 5
    iput-wide p3, p0, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$1;->X:J

    .line 6
    .line 7
    iput-object p5, p0, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$1;->x:Ljava/lang/Object;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lru/rustore/sdk/reactive/single/SingleEmitter;

    invoke-virtual {p0, p1}, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$1;->invoke(Lru/rustore/sdk/reactive/single/SingleEmitter;)V

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p1
.end method

.method public final invoke(Lru/rustore/sdk/reactive/single/SingleEmitter;)V
    .locals 4

    const-string v0, "emitter"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    new-instance v1, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$1$1;

    iget-object v2, p0, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$1;->x:Ljava/lang/Object;

    invoke-direct {v1, p1, v2}, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$1$1;-><init>(Lru/rustore/sdk/reactive/single/SingleEmitter;Ljava/lang/Object;)V

    iget-object p1, p0, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$1;->A:Lru/rustore/sdk/reactive/core/Dispatcher;

    iget-wide v2, p0, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$1;->X:J

    invoke-interface {p1, v2, v3, v0, v1}, Lru/rustore/sdk/reactive/core/Dispatcher;->executeDelayed(JLjava/util/concurrent/TimeUnit;Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/core/Disposable;

    move-result-object p1

    iget-object v0, p0, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$1;->B:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object p1, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    return-void
.end method
