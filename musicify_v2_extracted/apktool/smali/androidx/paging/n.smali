.class public final Landroidx/paging/n;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Landroidx/paging/m$a;",
        "Landroidx/paging/m$a;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LT4/D;

.field public final synthetic b:Landroidx/paging/o0;


# direct methods
.method public constructor <init>(LT4/D;Landroidx/paging/o0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/paging/n;->a:LT4/D;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/paging/n;->b:Landroidx/paging/o0;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Landroidx/paging/m$a;

    .line 2
    .line 3
    check-cast p2, Landroidx/paging/m$a;

    .line 4
    .line 5
    const-string v0, "prependHint"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v0, "appendHint"

    .line 11
    .line 12
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v0, LT4/D;->PREPEND:LT4/D;

    .line 16
    .line 17
    iget-object v1, p0, Landroidx/paging/n;->a:LT4/D;

    .line 18
    .line 19
    iget-object p0, p0, Landroidx/paging/n;->b:Landroidx/paging/o0;

    .line 20
    .line 21
    if-ne v1, v0, :cond_0

    .line 22
    .line 23
    iput-object p0, p1, Landroidx/paging/m$a;->a:Landroidx/paging/o0;

    .line 24
    .line 25
    if-eqz p0, :cond_1

    .line 26
    .line 27
    iget-object p1, p1, Landroidx/paging/m$a;->b:LQj/o0;

    .line 28
    .line 29
    invoke-virtual {p1, p0}, LQj/o0;->a(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iput-object p0, p2, Landroidx/paging/m$a;->a:Landroidx/paging/o0;

    .line 34
    .line 35
    if-eqz p0, :cond_1

    .line 36
    .line 37
    iget-object p1, p2, Landroidx/paging/m$a;->b:LQj/o0;

    .line 38
    .line 39
    invoke-virtual {p1, p0}, LQj/o0;->a(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0
.end method
