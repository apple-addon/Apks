.class public final LJ4/o2$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/B$a;
.implements Lz3/F$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/o2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public final a:LJ4/k3;

.field public final b:LJ4/q2;

.field public final synthetic c:LJ4/o2;


# direct methods
.method public constructor <init>(LJ4/o2;LJ4/k3;LJ4/q2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/o2$b;->c:LJ4/o2;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/o2$b;->a:LJ4/k3;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/o2$b;->b:LJ4/q2;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final i(LJ4/B;LJ4/r4;Landroid/os/Bundle;)LZf/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/B;",
            "LJ4/r4;",
            "Landroid/os/Bundle;",
            ")",
            "LZf/q<",
            "LJ4/v4;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p1, p2, LJ4/r4;->b:Ljava/lang/String;

    .line 2
    .line 3
    const-string p2, "androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY"

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    iget-object p1, p0, LJ4/o2$b;->c:LJ4/o2;

    .line 12
    .line 13
    iget-object p1, p1, LJ4/o2;->h:Ljava/util/HashMap;

    .line 14
    .line 15
    iget-object p0, p0, LJ4/o2$b;->b:LJ4/q2;

    .line 16
    .line 17
    invoke-virtual {p1, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, LJ4/o2$a;

    .line 22
    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    iput-boolean p1, p0, LJ4/o2$a;->b:Z

    .line 27
    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 p0, -0x6

    .line 31
    :goto_0
    invoke-static {p0}, LF9/i;->e(I)LZf/o;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public final j()V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/o2$b;->b:LJ4/q2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object p0, p0, LJ4/o2$b;->a:LJ4/k3;

    .line 5
    .line 6
    invoke-virtual {p0, v0, v1}, LJ4/k3;->g(LJ4/q2;Z)LZf/a$a;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final l(LJ4/B;)V
    .locals 1

    .line 1
    iget-object p1, p0, LJ4/o2$b;->b:LJ4/q2;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/o2$b;->a:LJ4/k3;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LJ4/k3;->e(LJ4/q2;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1}, LJ4/k3;->h(LJ4/q2;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p0, p1, v0}, LJ4/k3;->g(LJ4/q2;Z)LZf/a$a;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onEvents(Lz3/F;Lz3/F$b;)V
    .locals 3

    .line 1
    const/4 p1, 0x4

    .line 2
    const/4 v0, 0x5

    .line 3
    const/16 v1, 0xe

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    filled-new-array {p1, v0, v1, v2}, [I

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object p2, p2, Lz3/F$b;->a:Lz3/q;

    .line 11
    .line 12
    invoke-virtual {p2, p1}, Lz3/q;->a([I)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, LJ4/o2$b;->b:LJ4/q2;

    .line 19
    .line 20
    iget-object p0, p0, LJ4/o2$b;->a:LJ4/k3;

    .line 21
    .line 22
    invoke-virtual {p0, p1, v2}, LJ4/k3;->g(LJ4/q2;Z)LZf/a$a;

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final y()V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/o2$b;->b:LJ4/q2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object p0, p0, LJ4/o2$b;->a:LJ4/k3;

    .line 5
    .line 6
    invoke-virtual {p0, v0, v1}, LJ4/k3;->g(LJ4/q2;Z)LZf/a$a;

    .line 7
    .line 8
    .line 9
    return-void
.end method
