.class public final Lp1/n1;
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
.field public final synthetic a:Landroidx/lifecycle/u;

.field public final synthetic b:Lp1/m1;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/u;Lp1/m1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp1/n1;->a:Landroidx/lifecycle/u;

    .line 2
    .line 3
    iput-object p2, p0, Lp1/n1;->b:Lp1/m1;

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
    iget-object v0, p0, Lp1/n1;->b:Lp1/m1;

    .line 2
    .line 3
    iget-object p0, p0, Lp1/n1;->a:Landroidx/lifecycle/u;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method
