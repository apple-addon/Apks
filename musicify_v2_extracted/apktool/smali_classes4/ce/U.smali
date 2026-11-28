.class public final Lce/U;
.super Lde/h$a;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lce/e;


# direct methods
.method public constructor <init>(Lce/e;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lce/U;->a:Lce/e;

    .line 5
    .line 6
    invoke-direct {p0}, Lde/h$a;-><init>()V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final onStatusUpdated()V
    .locals 3

    .line 1
    iget-object p0, p0, Lce/U;->a:Lce/e;

    .line 2
    .line 3
    iget-object v0, p0, Lce/e;->j:Lde/h;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lde/h;->g()Lbe/p;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    iget-object p0, p0, Lce/e;->m:Lcom/google/android/gms/internal/cast/n5;

    .line 14
    .line 15
    if-eqz p0, :cond_3

    .line 16
    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_1
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/n5;->a:Lcom/google/android/gms/internal/cast/G6;

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/G6;->b()Lcom/google/android/gms/internal/cast/b;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    new-instance v1, Lcom/google/android/gms/internal/cast/R3;

    .line 27
    .line 28
    invoke-direct {v1, v0}, Lcom/google/android/gms/internal/cast/R3;-><init>(Lbe/p;)V

    .line 29
    .line 30
    .line 31
    new-instance v0, Lcom/google/android/gms/internal/cast/o4;

    .line 32
    .line 33
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/cast/o4;-><init>(Lcom/google/android/gms/internal/cast/R3;)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/b;->m:Lcom/google/android/gms/internal/cast/o4;

    .line 37
    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    iget v1, v1, Lcom/google/android/gms/internal/cast/o4;->a:I

    .line 41
    .line 42
    const/4 v2, 0x2

    .line 43
    if-ne v1, v2, :cond_2

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    iget-wide v1, p0, Lcom/google/android/gms/internal/cast/b;->h:J

    .line 47
    .line 48
    iput-wide v1, v0, Lcom/google/android/gms/internal/cast/o4;->c:J

    .line 49
    .line 50
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/b;->m:Lcom/google/android/gms/internal/cast/o4;

    .line 51
    .line 52
    :cond_3
    :goto_1
    return-void
.end method

.method public final zza(Ljava/lang/String;JIJJ)V
    .locals 1

    .line 1
    iget-object p0, p0, Lce/U;->a:Lce/e;

    .line 2
    .line 3
    iget-object p0, p0, Lce/e;->m:Lcom/google/android/gms/internal/cast/n5;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/n5;->a:Lcom/google/android/gms/internal/cast/G6;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/G6;->b()Lcom/google/android/gms/internal/cast/b;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    new-instance v0, Lcom/google/android/gms/internal/cast/j0;

    .line 14
    .line 15
    invoke-direct {v0, p1}, Lcom/google/android/gms/internal/cast/j0;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iput-wide p2, v0, Lcom/google/android/gms/internal/cast/j0;->b:J

    .line 19
    .line 20
    iput p4, v0, Lcom/google/android/gms/internal/cast/j0;->c:I

    .line 21
    .line 22
    iput-wide p5, v0, Lcom/google/android/gms/internal/cast/j0;->d:J

    .line 23
    .line 24
    iput-wide p7, v0, Lcom/google/android/gms/internal/cast/j0;->e:J

    .line 25
    .line 26
    new-instance p1, Lcom/google/android/gms/internal/cast/k0;

    .line 27
    .line 28
    invoke-direct {p1, v0}, Lcom/google/android/gms/internal/cast/k0;-><init>(Lcom/google/android/gms/internal/cast/j0;)V

    .line 29
    .line 30
    .line 31
    iget-wide p2, p0, Lcom/google/android/gms/internal/cast/b;->h:J

    .line 32
    .line 33
    iput-wide p2, p1, Lcom/google/android/gms/internal/cast/k0;->f:J

    .line 34
    .line 35
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/b;->d:Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method
