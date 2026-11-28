.class public final Landroidx/paging/z;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Landroidx/paging/C$b<",
        "Ljava/lang/Object;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LT4/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT4/G<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LT4/G;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT4/G<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/paging/z;->a:LT4/G;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object p0, p0, Landroidx/paging/z;->a:LT4/G;

    .line 2
    .line 3
    iget-object p0, p0, LT4/G;->b:Landroidx/paging/e;

    .line 4
    .line 5
    iget-object p0, p0, Landroidx/paging/e;->a:Landroidx/paging/k;

    .line 6
    .line 7
    iget-object p0, p0, Landroidx/paging/k;->a:Landroidx/paging/l;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/paging/l;->b()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Landroidx/paging/C;

    .line 18
    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    instance-of v0, p0, Landroidx/paging/C$b;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    check-cast p0, Landroidx/paging/C$b;

    .line 26
    .line 27
    sget-object v0, LT4/D;->REFRESH:LT4/D;

    .line 28
    .line 29
    iget-object v1, p0, Landroidx/paging/C$b;->a:LT4/D;

    .line 30
    .line 31
    if-ne v1, v0, :cond_0

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_0
    const/4 p0, 0x0

    .line 35
    return-object p0
.end method
