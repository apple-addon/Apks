.class public final Lj6/i;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Ljava/lang/Throwable;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lj6/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lj6/k<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Landroid/view/ViewTreeObserver;

.field public final synthetic c:Lj6/j;


# direct methods
.method public constructor <init>(Lj6/k;Landroid/view/ViewTreeObserver;Lj6/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lj6/i;->a:Lj6/k;

    .line 2
    .line 3
    iput-object p2, p0, Lj6/i;->b:Landroid/view/ViewTreeObserver;

    .line 4
    .line 5
    iput-object p3, p0, Lj6/i;->c:Lj6/j;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    iget-object p1, p0, Lj6/i;->b:Landroid/view/ViewTreeObserver;

    .line 4
    .line 5
    iget-object v0, p0, Lj6/i;->c:Lj6/j;

    .line 6
    .line 7
    iget-object p0, p0, Lj6/i;->a:Lj6/k;

    .line 8
    .line 9
    invoke-interface {p0, p1, v0}, Lj6/k;->p(Landroid/view/ViewTreeObserver;Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 10
    .line 11
    .line 12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    .line 14
    return-object p0
.end method
