.class public final LJ4/a3$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZf/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ4/a3;->I(Lz3/w;ZZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LZf/l<",
        "LJ4/q2$f;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LJ4/q2$e;

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:LJ4/a3;


# direct methods
.method public constructor <init>(LJ4/a3;LJ4/q2$e;ZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/a3$a;->d:LJ4/a3;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/a3$a;->a:LJ4/q2$e;

    .line 7
    .line 8
    iput-boolean p3, p0, LJ4/a3$a;->b:Z

    .line 9
    .line 10
    iput-boolean p4, p0, LJ4/a3$a;->c:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onSuccess(Ljava/lang/Object;)V
    .locals 7

    .line 1
    move-object v2, p1

    .line 2
    check-cast v2, LJ4/q2$f;

    .line 3
    .line 4
    iget-object p1, p0, LJ4/a3$a;->d:LJ4/a3;

    .line 5
    .line 6
    iget-object p1, p1, LJ4/a3;->f:LJ4/G2;

    .line 7
    .line 8
    iget-object v6, p1, LJ4/G2;->l:Landroid/os/Handler;

    .line 9
    .line 10
    new-instance v0, LJ4/Z2;

    .line 11
    .line 12
    iget-object v5, p0, LJ4/a3$a;->a:LJ4/q2$e;

    .line 13
    .line 14
    iget-boolean v3, p0, LJ4/a3$a;->b:Z

    .line 15
    .line 16
    iget-boolean v4, p0, LJ4/a3$a;->c:Z

    .line 17
    .line 18
    move-object v1, p0

    .line 19
    invoke-direct/range {v0 .. v5}, LJ4/Z2;-><init>(LJ4/a3$a;LJ4/q2$f;ZZLJ4/q2$e;)V

    .line 20
    .line 21
    .line 22
    new-instance p0, LJ4/A2;

    .line 23
    .line 24
    invoke-direct {p0, p1, v5, v0}, LJ4/A2;-><init>(LJ4/G2;LJ4/q2$e;Ljava/lang/Runnable;)V

    .line 25
    .line 26
    .line 27
    invoke-static {v6, p0}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
