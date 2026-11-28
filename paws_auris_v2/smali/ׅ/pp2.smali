.class public final Lׅ/pp2;
.super Ljava/util/TimerTask;
.source "_"


# instance fields
.field public final synthetic B:Lׅ/pq0;


# direct methods
.method public constructor <init>(Lׅ/pq0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/pp2;->B:Lׅ/pq0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/pp2;->B:Lׅ/pq0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/pq0;->x:Ljava/util/ArrayDeque;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object v2, v0, Lׅ/pq0;->К:Lcom/google/android/gms/common/api/internal/BasePendingResult;

    .line 13
    .line 14
    if-nez v2, :cond_2

    .line 15
    .line 16
    iget-wide v2, v0, Lׅ/pq0;->B:J

    .line 17
    .line 18
    const-wide/16 v4, 0x0

    .line 19
    .line 20
    cmp-long v6, v2, v4

    .line 21
    .line 22
    if-eqz v6, :cond_2

    .line 23
    .line 24
    iget-object v2, v0, Lׅ/pq0;->А:Lׅ/vb1;

    .line 25
    .line 26
    invoke-static {v1}, Lׅ/sj;->х(Ljava/util/AbstractCollection;)[I

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lׅ/vp0;->x()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2}, Lׅ/vb1;->o()Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-nez v4, :cond_1

    .line 41
    .line 42
    invoke-static {}, Lׅ/vb1;->О()Lׅ/ox1;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    new-instance v4, Lׅ/tf2;

    .line 48
    .line 49
    invoke-direct {v4, v2, v3}, Lׅ/tf2;-><init>(Lׅ/vb1;[I)V

    .line 50
    .line 51
    .line 52
    invoke-static {v4}, Lׅ/vb1;->C(Lׅ/rh2;)V

    .line 53
    .line 54
    .line 55
    move-object v2, v4

    .line 56
    :goto_0
    iput-object v2, v0, Lׅ/pq0;->К:Lcom/google/android/gms/common/api/internal/BasePendingResult;

    .line 57
    .line 58
    new-instance v3, Lׅ/fp2;

    .line 59
    .line 60
    const/4 v4, 0x1

    .line 61
    invoke-direct {v3, v0, v4}, Lׅ/fp2;-><init>(Lׅ/pq0;I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2, v3}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->t(Lׅ/fp2;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->clear()V

    .line 68
    .line 69
    .line 70
    :cond_2
    :goto_1
    return-void
.end method
