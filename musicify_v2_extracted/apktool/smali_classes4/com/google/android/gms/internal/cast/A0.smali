.class public final Lcom/google/android/gms/internal/cast/A0;
.super Lcom/google/android/gms/internal/cast/R0;
.source "MusicApp"


# instance fields
.field public final synthetic f:LVe/l;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/cast/C0;LVe/l;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/google/android/gms/internal/cast/A0;->f:LVe/l;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/google/android/gms/internal/cast/R0;-><init>()V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final Q0(Lcom/google/android/gms/common/api/Status;Lcom/google/android/gms/internal/cast/K0;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/cast/D0;

    .line 2
    .line 3
    new-instance v1, Lcom/google/android/gms/internal/cast/Q0;

    .line 4
    .line 5
    sget-object v2, Lcom/google/android/gms/common/api/Status;->e:Lcom/google/android/gms/common/api/Status;

    .line 6
    .line 7
    invoke-direct {v1, v2, p2}, Lcom/google/android/gms/internal/cast/Q0;-><init>(Lcom/google/android/gms/common/api/Status;Lcom/google/android/gms/internal/cast/K0;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v1, v0, Lcom/google/android/gms/internal/cast/D0;->a:Lcom/google/android/gms/internal/cast/Q0;

    .line 14
    .line 15
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/A0;->f:LVe/l;

    .line 16
    .line 17
    invoke-static {p1, v0, p0}, LC3/b;->m(Lcom/google/android/gms/common/api/Status;Ljava/lang/Object;LVe/l;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
