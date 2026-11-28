.class public final Lcom/apple/android/music/common/views/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Ljava/lang/Throwable;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroidx/fragment/app/o;

.field public final synthetic b:Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/o;Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/F;->a:Landroidx/fragment/app/o;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/views/F;->b:Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/common/views/F;->a:Landroidx/fragment/app/o;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getViewLifecycleOwnerLiveData()Landroidx/lifecycle/H;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object p0, p0, Lcom/apple/android/music/common/views/F;->b:Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1;

    .line 10
    .line 11
    invoke-virtual {p1, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method
