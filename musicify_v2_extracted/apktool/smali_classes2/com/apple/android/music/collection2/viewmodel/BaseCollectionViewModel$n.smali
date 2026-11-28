.class public final Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LQj/g<",
        "Ljava/util/List<",
        "+",
        "LD7/h;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LQj/e;

.field public final synthetic b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;


# direct methods
.method public constructor <init>(LQj/e;Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n;->a:LQj/e;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n$a;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n$a;-><init>(LQj/h;Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n;->a:LQj/e;

    .line 9
    .line 10
    invoke-virtual {p0, v0, p2}, LQj/e;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 15
    .line 16
    if-ne p0, p1, :cond_0

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0
.end method
