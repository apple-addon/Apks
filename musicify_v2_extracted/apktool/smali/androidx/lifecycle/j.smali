.class public final Landroidx/lifecycle/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LNj/a0;


# instance fields
.field public final a:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "*>;"
        }
    .end annotation
.end field

.field public final b:Landroidx/lifecycle/CoroutineLiveData;

.field public c:Z


# direct methods
.method public constructor <init>(Landroidx/lifecycle/H;Landroidx/lifecycle/CoroutineLiveData;)V
    .locals 1

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Landroidx/lifecycle/j;->a:Landroidx/lifecycle/H;

    .line 10
    .line 11
    iput-object p2, p0, Landroidx/lifecycle/j;->b:Landroidx/lifecycle/CoroutineLiveData;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 3

    .line 1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object v0, LUj/q;->a:LOj/e;

    .line 4
    .line 5
    invoke-virtual {v0}, LOj/e;->z0()LOj/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Landroidx/lifecycle/j$a;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-direct {v1, p0, v2}, Landroidx/lifecycle/j$a;-><init>(Landroidx/lifecycle/j;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    const/4 p0, 0x3

    .line 20
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 21
    .line 22
    .line 23
    return-void
.end method
