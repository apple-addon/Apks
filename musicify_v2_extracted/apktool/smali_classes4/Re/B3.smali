.class public final LRe/B3;
.super LRe/j0;
.source "MusicApp"


# instance fields
.field public c:Lcom/google/android/gms/internal/measurement/j0;

.field public d:Z

.field public final e:LRe/J3;

.field public final f:LRe/H3;

.field public final g:LRe/C3;


# direct methods
.method public constructor <init>(LRe/R0;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LRe/j0;-><init>(LRe/R0;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, LRe/B3;->d:Z

    .line 6
    .line 7
    new-instance p1, LRe/J3;

    .line 8
    .line 9
    invoke-direct {p1, p0}, LRe/J3;-><init>(LRe/B3;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, LRe/B3;->e:LRe/J3;

    .line 13
    .line 14
    new-instance p1, LRe/H3;

    .line 15
    .line 16
    invoke-direct {p1, p0}, LRe/H3;-><init>(LRe/B3;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LRe/B3;->f:LRe/H3;

    .line 20
    .line 21
    new-instance p1, LRe/C3;

    .line 22
    .line 23
    invoke-direct {p1, p0}, LRe/C3;-><init>(LRe/B3;)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, LRe/B3;->g:LRe/C3;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final m()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final p()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LRe/O;->g()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LRe/B3;->c:Lcom/google/android/gms/internal/measurement/j0;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Lcom/google/android/gms/internal/measurement/j0;

    .line 9
    .line 10
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/measurement/j0;-><init>(Landroid/os/Looper;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LRe/B3;->c:Lcom/google/android/gms/internal/measurement/j0;

    .line 18
    .line 19
    :cond_0
    return-void
.end method
