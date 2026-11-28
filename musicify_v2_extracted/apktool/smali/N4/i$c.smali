.class public final LN4/i$c;
.super Landroid/os/Handler;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN4/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:LN4/i;


# direct methods
.method public constructor <init>(LN4/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN4/i$c;->a:LN4/i;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 2

    .line 1
    iget p1, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const/4 v1, 0x0

    .line 5
    iget-object p0, p0, LN4/i$c;->a:LN4/i;

    .line 6
    .line 7
    if-eq p1, v0, :cond_1

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    if-eq p1, v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iput-boolean v1, p0, LN4/i;->f:Z

    .line 14
    .line 15
    iget-object p1, p0, LN4/i;->e:LN4/h;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, LN4/i;->e(LN4/h;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    iput-boolean v1, p0, LN4/i;->h:Z

    .line 22
    .line 23
    iget-object p1, p0, LN4/i;->d:LN4/i$a;

    .line 24
    .line 25
    if-eqz p1, :cond_2

    .line 26
    .line 27
    iget-object v0, p0, LN4/i;->g:LN4/k;

    .line 28
    .line 29
    check-cast p1, LN4/a$e;

    .line 30
    .line 31
    iget-object p1, p1, LN4/a$e;->a:LN4/a;

    .line 32
    .line 33
    invoke-virtual {p1, p0}, LN4/a;->d(LN4/i;)LN4/m$f;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    if-eqz p0, :cond_2

    .line 38
    .line 39
    invoke-virtual {p1, p0, v0}, LN4/a;->p(LN4/m$f;LN4/k;)V

    .line 40
    .line 41
    .line 42
    :cond_2
    :goto_0
    return-void
.end method
