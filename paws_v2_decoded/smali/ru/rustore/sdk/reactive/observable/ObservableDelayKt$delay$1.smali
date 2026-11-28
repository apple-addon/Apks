.class final Lru/rustore/sdk/reactive/observable/ObservableDelayKt$delay$1;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/reactive/observable/ObservableDelayKt;->delay(Lru/rustore/sdk/reactive/observable/Observable;JLru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/observable/Observable;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic A:Lru/rustore/sdk/reactive/core/Dispatcher;

.field public final synthetic B:J


# direct methods
.method public constructor <init>(JLru/rustore/sdk/reactive/core/Dispatcher;)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lru/rustore/sdk/reactive/observable/ObservableDelayKt$delay$1;->B:J

    .line 2
    .line 3
    iput-object p3, p0, Lru/rustore/sdk/reactive/observable/ObservableDelayKt$delay$1;->A:Lru/rustore/sdk/reactive/core/Dispatcher;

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
    invoke-virtual {p0, p1}, Lru/rustore/sdk/reactive/observable/ObservableDelayKt$delay$1;->invoke(Ljava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;)Lru/rustore/sdk/reactive/observable/Observable;
    .locals 3

    .line 2
    sget-object v0, Lru/rustore/sdk/reactive/single/Single;->Companion:Lru/rustore/sdk/reactive/single/Single$Companion;

    new-instance v1, Lru/rustore/sdk/reactive/observable/ObservableDelayKt$delay$1$1;

    invoke-direct {v1, p1}, Lru/rustore/sdk/reactive/observable/ObservableDelayKt$delay$1$1;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Lru/rustore/sdk/reactive/single/Single$Companion;->create(Lkotlin/jvm/functions/Function1;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    .line 3
    iget-wide v0, p0, Lru/rustore/sdk/reactive/observable/ObservableDelayKt$delay$1;->B:J

    iget-object v2, p0, Lru/rustore/sdk/reactive/observable/ObservableDelayKt$delay$1;->A:Lru/rustore/sdk/reactive/core/Dispatcher;

    invoke-static {p1, v0, v1, v2}, Lru/rustore/sdk/reactive/single/SingleDelayKt;->delay(Lru/rustore/sdk/reactive/single/Single;JLru/rustore/sdk/reactive/core/Dispatcher;)Lru/rustore/sdk/reactive/single/Single;

    move-result-object p1

    .line 4
    invoke-static {p1}, Lru/rustore/sdk/reactive/single/SingleToObservableKt;->toObservable(Lru/rustore/sdk/reactive/single/Single;)Lru/rustore/sdk/reactive/observable/Observable;

    move-result-object p1

    return-object p1
.end method
