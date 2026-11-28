.class final Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/reactive/single/SingleDelayKt;->delay(Lru/rustore/sdk/reactive/single/Single;JLru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic A:J

.field public final synthetic B:Lru/rustore/sdk/reactive/core/Dispatcher;


# direct methods
.method public constructor <init>(JLru/rustore/sdk/reactive/core/Dispatcher;)V
    .locals 0

    .line 1
    iput-object p3, p0, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1;->B:Lru/rustore/sdk/reactive/core/Dispatcher;

    .line 2
    .line 3
    iput-wide p1, p0, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1;->A:J

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1;->invoke(Ljava/lang/Object;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;)Lru/rustore/sdk/reactive/single/Single;
    .locals 7

    .line 2
    new-instance v1, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v6, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    new-instance v0, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$1;

    iget-object v2, p0, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1;->B:Lru/rustore/sdk/reactive/core/Dispatcher;

    iget-wide v3, p0, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1;->A:J

    move-object v5, p1

    invoke-direct/range {v0 .. v5}, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$1;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lru/rustore/sdk/reactive/core/Dispatcher;JLjava/lang/Object;)V

    invoke-virtual {v6, v0}, Lru/rustore/sdk/reactive/single/Single$Companion;->create(Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    .line 5
    new-instance v0, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$2;

    invoke-direct {v0, v1}, Lru/rustore/sdk/reactive/single/SingleDelayKt$delay$1$2;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;)V

    invoke-static {p1, v0}, Lru/rustore/sdk/reactive/single/SingleDoOnDisposeKt;->doOnDispose(Lru/rustore/sdk/reactive/single/Single;Lkotlin/jvm/functions/Function0;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    return-object p1
.end method
