.class public final LJ4/H2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZf/l;


# annotations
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

.field public final synthetic c:Lz3/F$a;

.field public final synthetic d:LJ4/G2;


# direct methods
.method public constructor <init>(LJ4/G2;LJ4/q2$e;ZLz3/F$a;)V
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
    iput-object p1, p0, LJ4/H2;->d:LJ4/G2;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/H2;->a:LJ4/q2$e;

    .line 7
    .line 8
    iput-boolean p3, p0, LJ4/H2;->b:Z

    .line 9
    .line 10
    iput-object p4, p0, LJ4/H2;->c:Lz3/F$a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    instance-of v0, p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v0, "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService."

    .line 6
    .line 7
    invoke-static {v0, p1}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v1, "Failure calling MediaSession.Callback.onPlaybackResumption(): "

    .line 14
    .line 15
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0, p1}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    iget-object p1, p0, LJ4/H2;->d:LJ4/G2;

    .line 33
    .line 34
    iget-object v0, p1, LJ4/G2;->t:LJ4/n4;

    .line 35
    .line 36
    invoke-static {v0}, LC3/d0;->E(Lz3/F;)Z

    .line 37
    .line 38
    .line 39
    iget-boolean v0, p0, LJ4/H2;->b:Z

    .line 40
    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    iget-object v0, p0, LJ4/H2;->c:Lz3/F$a;

    .line 44
    .line 45
    iget-object p0, p0, LJ4/H2;->a:LJ4/q2$e;

    .line 46
    .line 47
    invoke-virtual {p1, p0, v0}, LJ4/G2;->w(LJ4/q2$e;Lz3/F$a;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    return-void
.end method

.method public final onSuccess(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, LJ4/q2$f;

    .line 2
    .line 3
    iget-object v0, p0, LJ4/H2;->c:Lz3/F$a;

    .line 4
    .line 5
    iget-object v1, p0, LJ4/H2;->d:LJ4/G2;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v2, v1, LJ4/G2;->t:LJ4/n4;

    .line 11
    .line 12
    invoke-static {v2, p1}, LJ4/k4;->f(Lz3/F;LJ4/q2$f;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, v1, LJ4/G2;->t:LJ4/n4;

    .line 16
    .line 17
    invoke-static {p1}, LC3/d0;->E(Lz3/F;)Z

    .line 18
    .line 19
    .line 20
    iget-boolean p1, p0, LJ4/H2;->b:Z

    .line 21
    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    iget-object p0, p0, LJ4/H2;->a:LJ4/q2$e;

    .line 25
    .line 26
    invoke-virtual {v1, p0, v0}, LJ4/G2;->w(LJ4/q2$e;Lz3/F$a;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method
