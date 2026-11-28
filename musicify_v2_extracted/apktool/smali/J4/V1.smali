.class public final synthetic LJ4/V1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/b2;

.field public final synthetic b:LZf/q;

.field public final synthetic c:LJ4/q2$e;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LJ4/b2;LZf/q;LJ4/q2$e;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/V1;->a:LJ4/b2;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/V1;->b:LZf/q;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/V1;->c:LJ4/q2$e;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/V1;->d:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/V1;->a:LJ4/b2;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LJ4/V1;->b:LZf/q;

    .line 7
    .line 8
    invoke-static {v1}, LJ4/b2;->J(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, LJ4/u;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    iget v1, v1, LJ4/u;->a:I

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    return-void

    .line 22
    :cond_1
    :goto_0
    iget-object v1, p0, LJ4/V1;->c:LJ4/q2$e;

    .line 23
    .line 24
    iget-object p0, p0, LJ4/V1;->d:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v0, v1, p0}, LJ4/b2;->I(LJ4/q2$e;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
