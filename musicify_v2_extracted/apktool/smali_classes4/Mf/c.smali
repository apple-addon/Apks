.class public final LMf/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lce/k;


# instance fields
.field public a:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Llh/f;

    invoke-direct {v0, p1}, Llh/f;-><init>(Ljava/lang/Object;)V

    .line 4
    sget-object p1, LMf/h;->a:LFd/d;

    invoke-static {p1}, LRf/p;->a(LRf/q;)LRf/p;

    move-result-object p1

    .line 5
    new-instance v1, LI/k1;

    invoke-direct {v1, v0}, LI/k1;-><init>(Ljava/lang/Object;)V

    .line 6
    new-instance v2, LKc/s;

    invoke-direct {v2, v0, p1, v1}, LKc/s;-><init>(Llh/f;LRf/p;LI/k1;)V

    .line 7
    invoke-static {v2}, LRf/p;->a(LRf/q;)LRf/p;

    move-result-object p1

    .line 8
    new-instance v0, LCk/b0;

    invoke-direct {v0, p1}, LCk/b0;-><init>(Ljava/lang/Object;)V

    .line 9
    invoke-static {v0}, LRf/p;->a(LRf/q;)LRf/p;

    move-result-object v0

    .line 10
    new-instance v1, LL0/u;

    invoke-direct {v1, p1, v0}, LL0/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 11
    invoke-static {v1}, LRf/p;->a(LRf/q;)LRf/p;

    move-result-object p1

    iput-object p1, p0, LMf/c;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LMf/c;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()I
    .locals 4

    .line 1
    iget-object p0, p0, LMf/c;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, [Ljava/lang/Enum;

    .line 4
    .line 5
    array-length p0, p0

    .line 6
    int-to-double v0, p0

    .line 7
    invoke-static {v0, v1}, Ljava/lang/Math;->log(D)D

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const-wide/high16 v2, 0x4000000000000000L    # 2.0

    .line 12
    .line 13
    invoke-static {v2, v3}, Ljava/lang/Math;->log(D)D

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    div-double/2addr v0, v2

    .line 18
    double-to-int p0, v0

    .line 19
    rsub-int/lit8 p0, p0, 0x1f

    .line 20
    .line 21
    return p0
.end method

.method public onSessionEnded(Lce/i;I)V
    .locals 1

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    new-instance p1, Lcom/google/android/gms/internal/cast/l0;

    .line 4
    .line 5
    const/16 v0, 0x9

    .line 6
    .line 7
    invoke-direct {p1, v0}, Lcom/google/android/gms/internal/cast/l0;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    iput-object p2, p1, Lcom/google/android/gms/internal/cast/l0;->a:Ljava/lang/Integer;

    .line 15
    .line 16
    iget-object p0, p0, LMf/c;->a:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, Lcom/google/android/gms/internal/cast/G6;

    .line 19
    .line 20
    iget-object p2, p0, Lcom/google/android/gms/internal/cast/G6;->b:Lcom/google/android/gms/internal/cast/F;

    .line 21
    .line 22
    iget p2, p2, Lcom/google/android/gms/internal/cast/F;->g:I

    .line 23
    .line 24
    const/4 v0, 0x2

    .line 25
    if-ne p2, v0, :cond_0

    .line 26
    .line 27
    const/4 p2, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p2, 0x0

    .line 30
    :goto_0
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    iput-object p2, p1, Lcom/google/android/gms/internal/cast/l0;->b:Ljava/lang/Boolean;

    .line 35
    .line 36
    new-instance p2, Lcom/google/android/gms/internal/cast/m0;

    .line 37
    .line 38
    invoke-direct {p2, p1}, Lcom/google/android/gms/internal/cast/m0;-><init>(Lcom/google/android/gms/internal/cast/l0;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/cast/G6;->a(Lcom/google/android/gms/internal/cast/m0;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/G6;->c()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public bridge synthetic onSessionEnding(Lce/i;)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    return-void
.end method

.method public onSessionResumeFailed(Lce/i;I)V
    .locals 1

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    new-instance p1, Lcom/google/android/gms/internal/cast/l0;

    .line 4
    .line 5
    const/16 v0, 0x8

    .line 6
    .line 7
    invoke-direct {p1, v0}, Lcom/google/android/gms/internal/cast/l0;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    iput-object p2, p1, Lcom/google/android/gms/internal/cast/l0;->a:Ljava/lang/Integer;

    .line 15
    .line 16
    new-instance p2, Lcom/google/android/gms/internal/cast/m0;

    .line 17
    .line 18
    invoke-direct {p2, p1}, Lcom/google/android/gms/internal/cast/m0;-><init>(Lcom/google/android/gms/internal/cast/l0;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, LMf/c;->a:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p0, Lcom/google/android/gms/internal/cast/G6;

    .line 24
    .line 25
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/cast/G6;->a(Lcom/google/android/gms/internal/cast/m0;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/G6;->c()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public synthetic onSessionResumed(Lce/i;Z)V
    .locals 1

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    new-instance p2, Lcom/google/android/gms/internal/cast/l0;

    .line 4
    .line 5
    const/4 v0, 0x4

    .line 6
    invoke-direct {p2, v0}, Lcom/google/android/gms/internal/cast/l0;-><init>(I)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lcom/google/android/gms/internal/cast/m0;

    .line 10
    .line 11
    invoke-direct {v0, p2}, Lcom/google/android/gms/internal/cast/m0;-><init>(Lcom/google/android/gms/internal/cast/l0;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, LMf/c;->a:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Lcom/google/android/gms/internal/cast/G6;

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/cast/G6;->a(Lcom/google/android/gms/internal/cast/m0;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/G6;->d:Lcom/google/android/gms/internal/cast/b;

    .line 22
    .line 23
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/cast/b;->a(Lce/e;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public onSessionResuming(Lce/i;Ljava/lang/String;)V
    .locals 2

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    new-instance v0, Lcom/google/android/gms/internal/cast/l0;

    .line 4
    .line 5
    const/4 v1, 0x7

    .line 6
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/cast/l0;-><init>(I)V

    .line 7
    .line 8
    .line 9
    new-instance v1, Lcom/google/android/gms/internal/cast/m0;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Lcom/google/android/gms/internal/cast/m0;-><init>(Lcom/google/android/gms/internal/cast/l0;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, LMf/c;->a:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Lcom/google/android/gms/internal/cast/G6;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lcom/google/android/gms/internal/cast/G6;->a(Lcom/google/android/gms/internal/cast/m0;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/G6;->d:Lcom/google/android/gms/internal/cast/b;

    .line 22
    .line 23
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/cast/b;->a(Lce/e;)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/G6;->d:Lcom/google/android/gms/internal/cast/b;

    .line 30
    .line 31
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/b;->k:Ljava/lang/String;

    .line 35
    .line 36
    if-nez p1, :cond_0

    .line 37
    .line 38
    iput-object p2, p0, Lcom/google/android/gms/internal/cast/b;->k:Ljava/lang/String;

    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    invoke-static {p2, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-nez p1, :cond_1

    .line 46
    .line 47
    const/4 p1, 0x4

    .line 48
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/cast/b;->b(I)V

    .line 49
    .line 50
    .line 51
    :cond_1
    return-void
.end method

.method public onSessionStartFailed(Lce/i;I)V
    .locals 1

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    new-instance p1, Lcom/google/android/gms/internal/cast/l0;

    .line 4
    .line 5
    const/4 v0, 0x5

    .line 6
    invoke-direct {p1, v0}, Lcom/google/android/gms/internal/cast/l0;-><init>(I)V

    .line 7
    .line 8
    .line 9
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    iput-object p2, p1, Lcom/google/android/gms/internal/cast/l0;->a:Ljava/lang/Integer;

    .line 14
    .line 15
    new-instance p2, Lcom/google/android/gms/internal/cast/m0;

    .line 16
    .line 17
    invoke-direct {p2, p1}, Lcom/google/android/gms/internal/cast/m0;-><init>(Lcom/google/android/gms/internal/cast/l0;)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, LMf/c;->a:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Lcom/google/android/gms/internal/cast/G6;

    .line 23
    .line 24
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/cast/G6;->a(Lcom/google/android/gms/internal/cast/m0;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/G6;->c()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public onSessionStarted(Lce/i;Ljava/lang/String;)V
    .locals 3

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    new-instance v0, Lcom/google/android/gms/internal/cast/l0;

    .line 4
    .line 5
    const/4 v1, 0x4

    .line 6
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/cast/l0;-><init>(I)V

    .line 7
    .line 8
    .line 9
    new-instance v2, Lcom/google/android/gms/internal/cast/m0;

    .line 10
    .line 11
    invoke-direct {v2, v0}, Lcom/google/android/gms/internal/cast/m0;-><init>(Lcom/google/android/gms/internal/cast/l0;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, LMf/c;->a:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Lcom/google/android/gms/internal/cast/G6;

    .line 17
    .line 18
    invoke-virtual {p0, v2}, Lcom/google/android/gms/internal/cast/G6;->a(Lcom/google/android/gms/internal/cast/m0;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/G6;->d:Lcom/google/android/gms/internal/cast/b;

    .line 22
    .line 23
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/cast/b;->a(Lce/e;)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/G6;->d:Lcom/google/android/gms/internal/cast/b;

    .line 30
    .line 31
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/b;->k:Ljava/lang/String;

    .line 35
    .line 36
    if-nez p1, :cond_0

    .line 37
    .line 38
    iput-object p2, p0, Lcom/google/android/gms/internal/cast/b;->k:Ljava/lang/String;

    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    invoke-static {p2, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-nez p1, :cond_1

    .line 46
    .line 47
    invoke-virtual {p0, v1}, Lcom/google/android/gms/internal/cast/b;->b(I)V

    .line 48
    .line 49
    .line 50
    :cond_1
    return-void
.end method

.method public onSessionStarting(Lce/i;)V
    .locals 3

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    new-instance v0, Lcom/google/android/gms/internal/cast/l0;

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/cast/l0;-><init>(I)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, LMf/c;->a:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Lcom/google/android/gms/internal/cast/G6;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/google/android/gms/internal/cast/G6;->b:Lcom/google/android/gms/internal/cast/F;

    .line 14
    .line 15
    iget v2, v2, Lcom/google/android/gms/internal/cast/F;->g:I

    .line 16
    .line 17
    if-ne v2, v1, :cond_0

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v1, 0x0

    .line 22
    :goto_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iput-object v1, v0, Lcom/google/android/gms/internal/cast/l0;->b:Ljava/lang/Boolean;

    .line 27
    .line 28
    new-instance v1, Lcom/google/android/gms/internal/cast/m0;

    .line 29
    .line 30
    invoke-direct {v1, v0}, Lcom/google/android/gms/internal/cast/m0;-><init>(Lcom/google/android/gms/internal/cast/l0;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v1}, Lcom/google/android/gms/internal/cast/G6;->a(Lcom/google/android/gms/internal/cast/m0;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/G6;->d:Lcom/google/android/gms/internal/cast/b;

    .line 37
    .line 38
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/cast/b;->a(Lce/e;)V

    .line 42
    .line 43
    .line 44
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/G6;->e:Lcom/google/android/gms/internal/cast/n5;

    .line 45
    .line 46
    iput-object p0, p1, Lce/e;->m:Lcom/google/android/gms/internal/cast/n5;

    .line 47
    .line 48
    return-void
.end method

.method public onSessionSuspended(Lce/i;I)V
    .locals 2

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    new-instance v0, Lcom/google/android/gms/internal/cast/l0;

    .line 4
    .line 5
    const/4 v1, 0x6

    .line 6
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/cast/l0;-><init>(I)V

    .line 7
    .line 8
    .line 9
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    iput-object p2, v0, Lcom/google/android/gms/internal/cast/l0;->a:Ljava/lang/Integer;

    .line 14
    .line 15
    new-instance p2, Lcom/google/android/gms/internal/cast/m0;

    .line 16
    .line 17
    invoke-direct {p2, v0}, Lcom/google/android/gms/internal/cast/m0;-><init>(Lcom/google/android/gms/internal/cast/l0;)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, LMf/c;->a:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Lcom/google/android/gms/internal/cast/G6;

    .line 23
    .line 24
    invoke-virtual {p0, p2}, Lcom/google/android/gms/internal/cast/G6;->a(Lcom/google/android/gms/internal/cast/m0;)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/G6;->d:Lcom/google/android/gms/internal/cast/b;

    .line 28
    .line 29
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/cast/b;->a(Lce/e;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
