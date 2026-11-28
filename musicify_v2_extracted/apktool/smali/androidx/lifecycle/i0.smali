.class public final Landroidx/lifecycle/i0;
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
.field public final synthetic a:LOj/e;

.field public final synthetic b:Landroidx/lifecycle/u;

.field public final synthetic c:Landroidx/lifecycle/j0;


# direct methods
.method public constructor <init>(LOj/e;Landroidx/lifecycle/u;Landroidx/lifecycle/j0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/lifecycle/i0;->a:LOj/e;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/lifecycle/i0;->b:Landroidx/lifecycle/u;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/lifecycle/i0;->c:Landroidx/lifecycle/j0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    sget-object p1, Lei/f;->a:Lei/f;

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/lifecycle/i0;->a:LOj/e;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, LNj/C;->o0(Lei/e;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    iget-object v2, p0, Landroidx/lifecycle/i0;->c:Landroidx/lifecycle/j0;

    .line 12
    .line 13
    iget-object p0, p0, Landroidx/lifecycle/i0;->b:Landroidx/lifecycle/u;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    new-instance v1, LRe/m3;

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    invoke-direct {v1, p0, v3, v2}, LRe/m3;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p1, v1}, LNj/C;->c0(Lei/e;Ljava/lang/Runnable;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {p0, v2}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0
.end method
