.class public final Lp1/k1;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lp1/a;

.field public final synthetic b:Lp1/l1;

.field public final synthetic c:Lp1/j1;


# direct methods
.method public constructor <init>(Lp1/a;Lp1/l1;Lp1/j1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp1/k1;->a:Lp1/a;

    .line 2
    .line 3
    iput-object p2, p0, Lp1/k1;->b:Lp1/l1;

    .line 4
    .line 5
    iput-object p3, p0, Lp1/k1;->c:Lp1/j1;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lp1/k1;->a:Lp1/a;

    .line 2
    .line 3
    iget-object v1, p0, Lp1/k1;->b:Lp1/l1;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lp1/k1;->c:Lp1/j1;

    .line 9
    .line 10
    invoke-static {v0}, LF2/a;->h(Landroid/view/View;)LF2/c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v0, v0, LF2/c;->a:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0
.end method
