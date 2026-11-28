.class public final Lp1/s;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "LNj/G;",
        "Lp1/P;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroidx/compose/ui/platform/a;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/platform/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp1/s;->a:Landroidx/compose/ui/platform/a;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    new-instance v0, Lp1/P;

    .line 4
    .line 5
    iget-object p0, p0, Lp1/s;->a:Landroidx/compose/ui/platform/a;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/platform/a;->getTextInputService()LE1/N;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-direct {v0, p0, v1, p1}, Lp1/P;-><init>(Landroid/view/View;LE1/N;LNj/G;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method
