.class public final Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$m;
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
        "Lkotlin/Pair<",
        "+TT;+[",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LQj/g;


# direct methods
.method public constructor <init>(LQj/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$m;->a:LQj/g;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$m$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$m$a;-><init>(LQj/h;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$m;->a:LQj/g;

    .line 7
    .line 8
    invoke-interface {p0, v0, p2}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 13
    .line 14
    if-ne p0, p1, :cond_0

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0
.end method
