.class public final synthetic LJ4/x1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/z1$a;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:I

.field public final synthetic c:LJ4/A1$a;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;ILJ4/A1$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/x1;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput p2, p0, LJ4/x1;->b:I

    .line 7
    .line 8
    iput-object p3, p0, LJ4/x1;->c:LJ4/A1$a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final f(LJ4/e1;)V
    .locals 3

    .line 1
    check-cast p1, LJ4/y;

    .line 2
    .line 3
    invoke-virtual {p1}, LJ4/e1;->k()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v0, LF9/h;

    .line 11
    .line 12
    iget v1, p0, LJ4/x1;->b:I

    .line 13
    .line 14
    iget-object v2, p0, LJ4/x1;->c:LJ4/A1$a;

    .line 15
    .line 16
    iget-object p0, p0, LJ4/x1;->a:Ljava/lang/String;

    .line 17
    .line 18
    invoke-direct {v0, p1, p0, v1, v2}, LF9/h;-><init>(LJ4/y;Ljava/lang/String;ILJ4/A1$a;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p1, LJ4/y;->J:LJ4/x;

    .line 22
    .line 23
    iget-object p1, p0, LJ4/B;->d:LJ4/B$a;

    .line 24
    .line 25
    check-cast p1, LJ4/x$a;

    .line 26
    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    iget-object p0, p0, LJ4/B;->e:Landroid/os/Handler;

    .line 30
    .line 31
    new-instance v1, LJ4/v;

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-direct {v1, v0, v2, p1}, LJ4/v;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-static {p0, v1}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    :goto_0
    return-void
.end method
