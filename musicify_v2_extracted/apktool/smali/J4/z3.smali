.class public final synthetic LJ4/z3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/i4$f;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:LJ4/r4;

.field public final synthetic c:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(ZLJ4/r4;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LJ4/z3;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, LJ4/z3;->b:LJ4/r4;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/z3;->c:Landroid/os/Bundle;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-boolean p3, p0, LJ4/z3;->a:Z

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    new-instance p3, LJ4/i4$e;

    .line 6
    .line 7
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p3, 0x0

    .line 12
    :goto_0
    iget-object v0, p0, LJ4/z3;->b:LJ4/r4;

    .line 13
    .line 14
    iget-object p0, p0, LJ4/z3;->c:Landroid/os/Bundle;

    .line 15
    .line 16
    invoke-virtual {p1, p2, v0, p0}, LJ4/G2;->t(LJ4/q2$e;LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    if-eqz p3, :cond_1

    .line 21
    .line 22
    iput-object p0, p3, LJ4/i4$e;->a:LZf/q;

    .line 23
    .line 24
    :cond_1
    return-object p0
.end method
