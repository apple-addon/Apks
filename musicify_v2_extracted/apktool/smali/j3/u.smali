.class public final Lj3/u;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# instance fields
.field public final synthetic a:Lj3/G;

.field public final synthetic b:Lj3/j;

.field public final synthetic c:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lj3/G;Lj3/j;Landroid/content/Context;)V
    .locals 1

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-object p1, p0, Lj3/u;->a:Lj3/G;

    .line 4
    .line 5
    iput-object p2, p0, Lj3/u;->b:Lj3/j;

    .line 6
    .line 7
    iput-object p3, p0, Lj3/u;->c:Landroid/content/Context;

    .line 8
    .line 9
    invoke-direct {p0, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final handleException(Lei/e;Ljava/lang/Throwable;)V
    .locals 6

    .line 1
    new-instance v0, Lj3/A;

    .line 2
    .line 3
    iget-object v1, p0, Lj3/u;->b:Lj3/j;

    .line 4
    .line 5
    iget-object v2, p0, Lj3/u;->c:Landroid/content/Context;

    .line 6
    .line 7
    iget-object v4, p0, Lj3/u;->a:Lj3/G;

    .line 8
    .line 9
    const/4 v5, 0x0

    .line 10
    move-object v3, p2

    .line 11
    invoke-direct/range {v0 .. v5}, Lj3/A;-><init>(Lj3/j;Landroid/content/Context;Ljava/lang/Throwable;Lj3/G;Lkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x3

    .line 15
    const/4 p1, 0x0

    .line 16
    invoke-static {v4, p1, p1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 17
    .line 18
    .line 19
    return-void
.end method
