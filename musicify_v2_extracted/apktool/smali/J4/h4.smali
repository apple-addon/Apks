.class public final synthetic LJ4/h4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/G2;

.field public final synthetic b:LJ4/i4$c;

.field public final synthetic c:LJ4/q2$e;

.field public final synthetic d:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(LJ4/G2;LJ4/i4$c;LJ4/q2$e;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/h4;->a:LJ4/G2;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/h4;->b:LJ4/i4$c;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/h4;->c:LJ4/q2$e;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/h4;->d:Ljava/util/List;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/h4;->a:LJ4/G2;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ4/G2;->p()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    iget-object v0, v0, LJ4/G2;->t:LJ4/n4;

    .line 10
    .line 11
    iget-object v1, p0, LJ4/h4;->b:LJ4/i4$c;

    .line 12
    .line 13
    iget-object v2, p0, LJ4/h4;->c:LJ4/q2$e;

    .line 14
    .line 15
    iget-object p0, p0, LJ4/h4;->d:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v1, v0, v2, p0}, LJ4/i4$c;->b(LJ4/n4;LJ4/q2$e;Ljava/util/List;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method
