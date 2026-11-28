.class public final synthetic LJ4/d4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZf/g;


# instance fields
.field public final synthetic a:LJ4/G2;

.field public final synthetic b:LJ4/q2$e;

.field public final synthetic c:LJ4/i4$c;


# direct methods
.method public synthetic constructor <init>(LJ4/G2;LJ4/q2$e;LJ4/i4$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/d4;->a:LJ4/G2;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/d4;->b:LJ4/q2$e;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/d4;->c:LJ4/i4$c;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)LZf/q;
    .locals 4

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    iget-object v0, p0, LJ4/d4;->a:LJ4/G2;

    .line 4
    .line 5
    iget-object v1, v0, LJ4/G2;->l:Landroid/os/Handler;

    .line 6
    .line 7
    new-instance v2, LJ4/h4;

    .line 8
    .line 9
    iget-object v3, p0, LJ4/d4;->c:LJ4/i4$c;

    .line 10
    .line 11
    iget-object p0, p0, LJ4/d4;->b:LJ4/q2$e;

    .line 12
    .line 13
    invoke-direct {v2, v0, v3, p0, p1}, LJ4/h4;-><init>(LJ4/G2;LJ4/i4$c;LJ4/q2$e;Ljava/util/List;)V

    .line 14
    .line 15
    .line 16
    new-instance p1, LJ4/A2;

    .line 17
    .line 18
    invoke-direct {p1, v0, p0, v2}, LJ4/A2;-><init>(LJ4/G2;LJ4/q2$e;Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    new-instance p0, LJ4/v4;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-direct {p0, v0}, LJ4/v4;-><init>(I)V

    .line 25
    .line 26
    .line 27
    sget v0, LC3/d0;->a:I

    .line 28
    .line 29
    new-instance v0, LZf/v;

    .line 30
    .line 31
    invoke-direct {v0}, LZf/b;-><init>()V

    .line 32
    .line 33
    .line 34
    new-instance v2, LC3/b0;

    .line 35
    .line 36
    invoke-direct {v2, v0, p1, p0}, LC3/b0;-><init>(LZf/v;LJ4/A2;LJ4/v4;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v1, v2}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 40
    .line 41
    .line 42
    return-object v0
.end method
