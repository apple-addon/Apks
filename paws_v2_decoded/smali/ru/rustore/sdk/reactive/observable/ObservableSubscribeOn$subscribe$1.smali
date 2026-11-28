.class final Lru/rustore/sdk/reactive/observable/ObservableSubscribeOn$subscribe$1;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lru/rustore/sdk/reactive/observable/ObservableSubscribeOn;->subscribe(Lru/rustore/sdk/reactive/observable/ObservableObserver;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic A:Lru/rustore/sdk/reactive/observable/ObservableObserver;

.field public final synthetic B:Lru/rustore/sdk/reactive/observable/ObservableSubscribeOn;


# direct methods
.method public constructor <init>(Lru/rustore/sdk/reactive/observable/ObservableSubscribeOn;Lru/rustore/sdk/reactive/observable/ObservableObserver;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lru/rustore/sdk/reactive/observable/ObservableSubscribeOn$subscribe$1;->B:Lru/rustore/sdk/reactive/observable/ObservableSubscribeOn;

    .line 2
    .line 3
    iput-object p2, p0, Lru/rustore/sdk/reactive/observable/ObservableSubscribeOn$subscribe$1;->A:Lru/rustore/sdk/reactive/observable/ObservableObserver;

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
    invoke-virtual {p0}, Lru/rustore/sdk/reactive/observable/ObservableSubscribeOn$subscribe$1;->invoke()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, Lru/rustore/sdk/reactive/observable/ObservableSubscribeOn$subscribe$1;->B:Lru/rustore/sdk/reactive/observable/ObservableSubscribeOn;

    .line 3
    iget-object v0, v0, Lru/rustore/sdk/reactive/observable/ObservableSubscribeOn;->В:Lru/rustore/sdk/reactive/observable/Observable;

    .line 4
    iget-object v1, p0, Lru/rustore/sdk/reactive/observable/ObservableSubscribeOn$subscribe$1;->A:Lru/rustore/sdk/reactive/observable/ObservableObserver;

    invoke-virtual {v0, v1}, Lru/rustore/sdk/reactive/observable/Observable;->subscribe(Lru/rustore/sdk/reactive/observable/ObservableObserver;)V

    return-void
.end method
