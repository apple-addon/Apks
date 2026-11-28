.class public final LH6/a;
.super LSh/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LSh/b;"
    }
.end annotation


# virtual methods
.method public final onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onSuccess(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->b:Lcom/apple/android/music/AppleMusicApplication$d;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    new-instance p0, LI8/b;

    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    new-instance p1, LMh/j;

    .line 20
    .line 21
    invoke-direct {p1, p0}, LMh/j;-><init>(Ljava/util/concurrent/Callable;)V

    .line 22
    .line 23
    .line 24
    sget-object p0, LFh/a;->d:LFh/a$e;

    .line 25
    .line 26
    sget-object v0, LFh/a;->e:LFh/a$j;

    .line 27
    .line 28
    invoke-virtual {p1, p0, v0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 29
    .line 30
    .line 31
    return-void
.end method
