.class public final synthetic LJ4/j3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/G2;

.field public final synthetic b:Landroid/content/Intent;


# direct methods
.method public synthetic constructor <init>(LJ4/G2;Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/j3;->a:LJ4/G2;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/j3;->b:Landroid/content/Intent;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    sget v0, LJ4/k3;->k:I

    .line 2
    .line 3
    iget-object v0, p0, LJ4/j3;->a:LJ4/G2;

    .line 4
    .line 5
    invoke-virtual {v0}, LJ4/G2;->i()LJ4/q2$e;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object p0, p0, LJ4/j3;->b:Landroid/content/Intent;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, LJ4/k3;->b(Landroid/content/Intent;)LJ4/q2$e;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    :cond_0
    invoke-virtual {v0, v1, p0}, LJ4/G2;->v(LJ4/q2$e;Landroid/content/Intent;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_1

    .line 22
    .line 23
    const-string p0, "Ignored unrecognized media button intent."

    .line 24
    .line 25
    invoke-static {p0}, LC3/x;->b(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method
