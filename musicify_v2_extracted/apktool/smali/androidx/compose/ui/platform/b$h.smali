.class public final Landroidx/compose/ui/platform/b$h;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/b;-><init>(Landroidx/compose/ui/platform/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Lp1/W0;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroidx/compose/ui/platform/b;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/platform/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/b$h;->a:Landroidx/compose/ui/platform/b;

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
    check-cast p1, Lp1/W0;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/compose/ui/platform/b$h;->a:Landroidx/compose/ui/platform/b;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object v0, p1, Lp1/W0;->b:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/b;->d:Landroidx/compose/ui/platform/a;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroidx/compose/ui/platform/a;->getSnapshotObserver()Lo1/A0;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, Lp1/u;

    .line 24
    .line 25
    invoke-direct {v1, p1, p0}, Lp1/u;-><init>(Lp1/W0;Landroidx/compose/ui/platform/b;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, v0, Lo1/A0;->a:LM0/t;

    .line 29
    .line 30
    iget-object p0, p0, Landroidx/compose/ui/platform/b;->p0:Landroidx/compose/ui/platform/b$h;

    .line 31
    .line 32
    invoke-virtual {v0, p1, p0, v1}, LM0/t;->c(Ljava/lang/Object;Loi/l;Loi/a;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0
.end method
