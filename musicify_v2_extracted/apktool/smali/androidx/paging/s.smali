.class public final Landroidx/paging/s;
.super Landroidx/paging/T$e;
.source "MusicApp"


# instance fields
.field public final synthetic d:Landroidx/paging/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/r<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/paging/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/r<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/paging/s;->d:Landroidx/paging/r;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/paging/T$e;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LT4/D;Landroidx/paging/x;)V
    .locals 2

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "state"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Landroidx/paging/s;->d:Landroidx/paging/r;

    .line 12
    .line 13
    iget-object p0, p0, Landroidx/paging/r;->f:Landroidx/paging/g;

    .line 14
    .line 15
    new-instance v0, LT4/W;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-direct {v0, p0, p1, p2, v1}, LT4/W;-><init>(Landroidx/paging/g;LT4/D;Landroidx/paging/x;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x2

    .line 22
    iget-object p2, p0, Landroidx/paging/T;->c:LNj/C;

    .line 23
    .line 24
    iget-object p0, p0, Landroidx/paging/T;->b:LNj/G;

    .line 25
    .line 26
    invoke-static {p0, p2, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 27
    .line 28
    .line 29
    return-void
.end method
