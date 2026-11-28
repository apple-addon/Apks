.class public final Lp1/n;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroidx/compose/ui/platform/a;

.field public final synthetic b:Landroid/view/MotionEvent;


# direct methods
.method public constructor <init>(Landroid/view/MotionEvent;Landroidx/compose/ui/platform/a;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lp1/n;->a:Landroidx/compose/ui/platform/a;

    .line 2
    .line 3
    iput-object p1, p0, Lp1/n;->b:Landroid/view/MotionEvent;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lp1/n;->a:Landroidx/compose/ui/platform/a;

    .line 2
    .line 3
    iget-object p0, p0, Lp1/n;->b:Landroid/view/MotionEvent;

    .line 4
    .line 5
    invoke-static {p0, v0}, Landroidx/compose/ui/platform/a;->g(Landroid/view/MotionEvent;Landroidx/compose/ui/platform/a;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
