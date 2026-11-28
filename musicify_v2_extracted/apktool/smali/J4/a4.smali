.class public final synthetic LJ4/a4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZf/g;


# instance fields
.field public final synthetic a:LJ4/G2;

.field public final synthetic b:LJ4/q2$e;

.field public final synthetic c:LJ4/i4$d;


# direct methods
.method public synthetic constructor <init>(LJ4/G2;LJ4/q2$e;LJ4/i4$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/a4;->a:LJ4/G2;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/a4;->b:LJ4/q2$e;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/a4;->c:LJ4/i4$d;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)LZf/q;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    check-cast p1, LJ4/q2$f;

    .line 3
    .line 4
    iget-object v1, p0, LJ4/a4;->a:LJ4/G2;

    .line 5
    .line 6
    iget-object v2, v1, LJ4/G2;->l:Landroid/os/Handler;

    .line 7
    .line 8
    new-instance v3, LJ4/g4;

    .line 9
    .line 10
    iget-object v4, p0, LJ4/a4;->c:LJ4/i4$d;

    .line 11
    .line 12
    invoke-direct {v3, v1, v4, p1, v0}, LJ4/g4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 13
    .line 14
    .line 15
    new-instance p1, LJ4/A2;

    .line 16
    .line 17
    iget-object p0, p0, LJ4/a4;->b:LJ4/q2$e;

    .line 18
    .line 19
    invoke-direct {p1, v1, p0, v3}, LJ4/A2;-><init>(LJ4/G2;LJ4/q2$e;Ljava/lang/Runnable;)V

    .line 20
    .line 21
    .line 22
    new-instance p0, LJ4/v4;

    .line 23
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
    new-instance v1, LC3/b0;

    .line 35
    .line 36
    invoke-direct {v1, v0, p1, p0}, LC3/b0;-><init>(LZf/v;LJ4/A2;LJ4/v4;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v2, v1}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 40
    .line 41
    .line 42
    return-object v0
.end method
