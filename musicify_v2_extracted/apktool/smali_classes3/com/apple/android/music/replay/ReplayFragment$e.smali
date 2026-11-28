.class public final Lcom/apple/android/music/replay/ReplayFragment$e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/replay/ReplayFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/view/View;

.field public final synthetic b:Lcom/apple/android/music/replay/ReplayFragment;


# direct methods
.method public constructor <init>(Landroid/view/View;Lcom/apple/android/music/replay/ReplayFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/replay/ReplayFragment$e;->a:Landroid/view/View;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/replay/ReplayFragment$e;->b:Lcom/apple/android/music/replay/ReplayFragment;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    new-instance v0, Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lkotlin/jvm/internal/F;

    .line 7
    .line 8
    invoke-direct {v1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/replay/ReplayFragment$e;->b:Lcom/apple/android/music/replay/ReplayFragment;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const-string v3, "getViewLifecycleOwner(...)"

    .line 18
    .line 19
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v2}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    new-instance v3, Lcom/apple/android/music/replay/ReplayFragment$f;

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    invoke-direct {v3, v0, p0, v1, v4}, Lcom/apple/android/music/replay/ReplayFragment$f;-><init>(Lkotlin/jvm/internal/F;Lcom/apple/android/music/replay/ReplayFragment;Lkotlin/jvm/internal/F;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    const/4 p0, 0x3

    .line 33
    invoke-static {v2, v4, v4, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 34
    .line 35
    .line 36
    return-void
.end method
