.class public final Lcom/google/android/gms/internal/measurement/y2;
.super Landroid/database/ContentObserver;
.source "MusicApp"


# virtual methods
.method public final onChange(Z)V
    .locals 0

    .line 1
    sget-object p0, Lcom/google/android/gms/internal/measurement/C2;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 4
    .line 5
    .line 6
    return-void
.end method
