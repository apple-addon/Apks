.class public final synthetic LJ4/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/k$a;


# instance fields
.field public final synthetic a:LJ4/k;

.field public final synthetic b:LJ4/q2$e;

.field public final synthetic c:Lz3/F$a;


# direct methods
.method public synthetic constructor <init>(LJ4/k;LJ4/q2$e;Lz3/F$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/h;->a:LJ4/k;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/h;->b:LJ4/q2$e;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/h;->c:Lz3/F$a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()LZf/q;
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/h;->a:LJ4/k;

    .line 2
    .line 3
    iget-object v0, v0, LJ4/k;->d:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, LJ4/G2;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, LJ4/h;->b:LJ4/q2$e;

    .line 14
    .line 15
    iget-object p0, p0, LJ4/h;->c:Lz3/F$a;

    .line 16
    .line 17
    invoke-virtual {v0, v1, p0}, LJ4/G2;->w(LJ4/q2$e;Lz3/F$a;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    sget-object p0, LZf/o;->b:LZf/o;

    .line 21
    .line 22
    return-object p0
.end method
