.class public final synthetic LJ4/f2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/o2;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroid/os/Bundle;

.field public final synthetic d:LJ4/B;


# direct methods
.method public synthetic constructor <init>(LJ4/o2;LJ4/q2;Ljava/lang/String;Landroid/os/Bundle;LJ4/B;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/f2;->a:LJ4/o2;

    .line 5
    .line 6
    iput-object p3, p0, LJ4/f2;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p4, p0, LJ4/f2;->c:Landroid/os/Bundle;

    .line 9
    .line 10
    iput-object p5, p0, LJ4/f2;->d:LJ4/B;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/f2;->a:LJ4/o2;

    .line 2
    .line 3
    new-instance v1, LJ4/i2;

    .line 4
    .line 5
    iget-object v2, p0, LJ4/f2;->d:LJ4/B;

    .line 6
    .line 7
    iget-object v3, p0, LJ4/f2;->b:Ljava/lang/String;

    .line 8
    .line 9
    iget-object p0, p0, LJ4/f2;->c:Landroid/os/Bundle;

    .line 10
    .line 11
    invoke-direct {v1, v0, v2, v3, p0}, LJ4/i2;-><init>(LJ4/o2;LJ4/B;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, v0, LJ4/o2;->e:LJ4/e2;

    .line 15
    .line 16
    invoke-virtual {p0, v1}, LJ4/e2;->execute(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
