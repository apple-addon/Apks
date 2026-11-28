.class public final Landroidx/paging/o;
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
.field public final synthetic a:Landroidx/paging/o0;


# direct methods
.method public constructor <init>(Landroidx/paging/o0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/paging/o;->a:Landroidx/paging/o0;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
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
    iget-object v0, p1, Landroidx/paging/m$a;->a:Landroidx/paging/o0;

    .line 16
    .line 17
    sget-object v1, LT4/D;->PREPEND:LT4/D;

    .line 18
    .line 19
    iget-object p0, p0, Landroidx/paging/o;->a:Landroidx/paging/o0;

    .line 20
    .line 21
    invoke-static {p0, v0, v1}, Lcom/apple/android/music/library3/librarypin/p;->o(Landroidx/paging/o0;Landroidx/paging/o0;LT4/D;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    iput-object p0, p1, Landroidx/paging/m$a;->a:Landroidx/paging/o0;

    .line 28
    .line 29
    iget-object p1, p1, Landroidx/paging/m$a;->b:LQj/o0;

    .line 30
    .line 31
    invoke-virtual {p1, p0}, LQj/o0;->a(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object p1, p2, Landroidx/paging/m$a;->a:Landroidx/paging/o0;

    .line 35
    .line 36
    sget-object v0, LT4/D;->APPEND:LT4/D;

    .line 37
    .line 38
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/library3/librarypin/p;->o(Landroidx/paging/o0;Landroidx/paging/o0;LT4/D;)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    iput-object p0, p2, Landroidx/paging/m$a;->a:Landroidx/paging/o0;

    .line 45
    .line 46
    iget-object p1, p2, Landroidx/paging/m$a;->b:LQj/o0;

    .line 47
    .line 48
    invoke-virtual {p1, p0}, LQj/o0;->a(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    .line 53
    return-object p0
.end method
