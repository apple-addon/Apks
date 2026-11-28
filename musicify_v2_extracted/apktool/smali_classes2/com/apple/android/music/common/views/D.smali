.class public final Lcom/apple/android/music/common/views/D;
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
.field public final synthetic a:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitValue$2$observer$1;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/H;Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitValue$2$observer$1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitValue$2$observer$1;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/D;->a:Landroidx/lifecycle/H;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/views/D;->b:Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitValue$2$observer$1;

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
    iget-object p1, p0, Lcom/apple/android/music/common/views/D;->a:Landroidx/lifecycle/H;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/common/views/D;->b:Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitValue$2$observer$1;

    .line 6
    .line 7
    invoke-virtual {p1, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method
