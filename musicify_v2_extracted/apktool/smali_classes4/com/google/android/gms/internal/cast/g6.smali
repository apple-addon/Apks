.class public final Lcom/google/android/gms/internal/cast/g6;
.super Lcom/google/android/gms/internal/cast/Z5;
.source "MusicApp"


# instance fields
.field public final c:Ljava/util/concurrent/Callable;

.field public final synthetic d:Lcom/google/android/gms/internal/cast/h6;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/cast/h6;Ljava/util/concurrent/Callable;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/g6;->d:Lcom/google/android/gms/internal/cast/h6;

    .line 5
    .line 6
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, Lcom/google/android/gms/internal/cast/g6;->c:Ljava/util/concurrent/Callable;

    .line 13
    .line 14
    return-void
.end method
