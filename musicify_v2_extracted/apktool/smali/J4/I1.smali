.class public final synthetic LJ4/I1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/R1;

.field public final synthetic b:LJ4/q2$e;

.field public final synthetic c:Landroid/os/Bundle;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LJ4/R1;LJ4/q2$e;Landroid/os/Bundle;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/I1;->a:LJ4/R1;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/I1;->b:LJ4/q2$e;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/I1;->c:Landroid/os/Bundle;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/I1;->d:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/I1;->a:LJ4/R1;

    .line 2
    .line 3
    iget-object v1, v0, LJ4/n3;->l:LJ4/k;

    .line 4
    .line 5
    iget-object v2, p0, LJ4/I1;->b:LJ4/q2$e;

    .line 6
    .line 7
    const v3, 0xc351

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v2, v3}, LJ4/k;->m(LJ4/q2$e;I)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v0, v0, LJ4/R1;->x:LJ4/b2;

    .line 18
    .line 19
    iget-object v1, v0, LJ4/G2;->f:Landroid/content/Context;

    .line 20
    .line 21
    iget-object v3, p0, LJ4/I1;->c:Landroid/os/Bundle;

    .line 22
    .line 23
    invoke-static {v1, v3}, LJ4/t;->h(Landroid/content/Context;Landroid/os/Bundle;)LJ4/A1$a;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    iget-object p0, p0, LJ4/I1;->d:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v0, v2, p0, v1}, LJ4/b2;->H(LJ4/q2$e;Ljava/lang/String;LJ4/A1$a;)LZf/q;

    .line 30
    .line 31
    .line 32
    return-void
.end method
