.class public final LKh/m;
.super Lzh/i;
.source "MusicApp"

# interfaces
.implements LDh/i;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lzh/i<",
        "TT;>;",
        "LDh/i<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Lcom/apple/android/music/library/a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lzh/i;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKh/m;->a:Lcom/apple/android/music/library/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LKh/m;->a:Lcom/apple/android/music/library/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/library/a;->call()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    sget-object v0, LRh/f;->a:LRh/f$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public final k(Lzh/k;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/k<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LHh/g;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LHh/g;-><init>(Lzh/k;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lzh/k;->a(LAh/b;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, LHh/g;->e()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    :try_start_0
    iget-object p0, p0, LKh/m;->a:Lcom/apple/android/music/library/a;

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/library/a;->call()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    sget-object p1, LRh/f;->a:LRh/f$a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    invoke-virtual {v0, p0}, LHh/g;->d(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :catchall_0
    move-exception p0

    .line 29
    invoke-static {p0}, LBh/b;->j(Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, LHh/g;->e()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    invoke-interface {p1, p0}, Lzh/k;->onError(Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-static {p0}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    :goto_0
    return-void
.end method
