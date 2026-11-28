.class public final Lׅ/y31;
.super Lׅ/kd;
.source "_"


# static fields
.field public static final k:Lׅ/y31;

.field public static final l:Landroid/os/Handler;

.field public static final m:Lׅ/n3;

.field public static n:I

.field public static q:I

.field public static r:J

.field public static s:Z


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lׅ/y31;

    .line 2
    .line 3
    const-string v1, "fv0"

    .line 4
    .line 5
    const/16 v2, 0x9

    .line 6
    .line 7
    const v3, 0xf0d0148

    .line 8
    .line 9
    .line 10
    const-string v4, "ppIS"

    .line 11
    .line 12
    invoke-direct {v0, v3, v4, v2, v1}, Lׅ/kd;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lׅ/y31;->k:Lׅ/y31;

    .line 16
    .line 17
    new-instance v0, Landroid/os/Handler;

    .line 18
    .line 19
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lׅ/y31;->l:Landroid/os/Handler;

    .line 27
    .line 28
    new-instance v0, Lׅ/n3;

    .line 29
    .line 30
    const/4 v1, 0x3

    .line 31
    invoke-direct {v0, v1}, Lׅ/n3;-><init>(I)V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lׅ/y31;->m:Lׅ/n3;

    .line 35
    .line 36
    return-void
.end method

.method public static у()V
    .locals 5

    .line 1
    sget v0, Lׅ/y31;->n:I

    .line 2
    .line 3
    if-lez v0, :cond_1

    .line 4
    .line 5
    sget-wide v0, Lׅ/y31;->r:J

    .line 6
    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    cmp-long v4, v0, v2

    .line 10
    .line 11
    if-eqz v4, :cond_1

    .line 12
    .line 13
    sget-boolean v0, Lׅ/y31;->s:Z

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object v0, Lׅ/y31;->l:Landroid/os/Handler;

    .line 19
    .line 20
    sget-object v1, Lׅ/y31;->m:Lׅ/n3;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 23
    .line 24
    .line 25
    sget-wide v2, Lׅ/y31;->r:J

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postAtTime(Ljava/lang/Runnable;J)Z

    .line 28
    .line 29
    .line 30
    :cond_1
    :goto_0
    return-void
.end method


# virtual methods
.method public final A(Z)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lׅ/kd;->c:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    if-nez v0, :cond_5

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    goto :goto_2

    .line 11
    :cond_0
    sget-boolean p1, Lׅ/y31;->s:Z

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    sput-boolean v1, Lׅ/y31;->s:Z

    .line 16
    .line 17
    sget p1, Lׅ/y31;->q:I

    .line 18
    .line 19
    add-int/lit8 p1, p1, 0x1

    .line 20
    .line 21
    sput p1, Lׅ/y31;->q:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    sget-wide v0, Lׅ/y31;->r:J

    .line 25
    .line 26
    cmp-long p1, v0, v2

    .line 27
    .line 28
    if-nez p1, :cond_4

    .line 29
    .line 30
    sget p1, Lׅ/y31;->q:I

    .line 31
    .line 32
    if-lez p1, :cond_2

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    :goto_0
    sget p1, Lׅ/y31;->q:I

    .line 36
    .line 37
    const/4 v0, 0x4

    .line 38
    if-lt p1, v0, :cond_3

    .line 39
    .line 40
    sput-wide v2, Lׅ/y31;->r:J

    .line 41
    .line 42
    return-void

    .line 43
    :cond_3
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 44
    .line 45
    .line 46
    move-result-wide v0

    .line 47
    const-wide/16 v2, 0x7d0

    .line 48
    .line 49
    sget p1, Lׅ/y31;->q:I

    .line 50
    .line 51
    shl-long/2addr v2, p1

    .line 52
    add-long/2addr v0, v2

    .line 53
    sput-wide v0, Lׅ/y31;->r:J

    .line 54
    .line 55
    invoke-static {}, Lׅ/y31;->у()V

    .line 56
    .line 57
    .line 58
    :cond_4
    :goto_1
    return-void

    .line 59
    :cond_5
    :goto_2
    sget-object p1, Lׅ/y31;->l:Landroid/os/Handler;

    .line 60
    .line 61
    sget-object v0, Lׅ/y31;->m:Lׅ/n3;

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 64
    .line 65
    .line 66
    sput-wide v2, Lׅ/y31;->r:J

    .line 67
    .line 68
    sput-boolean v1, Lׅ/y31;->s:Z

    .line 69
    .line 70
    return-void
.end method

.method public final X()V
    .locals 2

    .line 1
    sget v0, Lׅ/y31;->n:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    sput v0, Lׅ/y31;->n:I

    .line 6
    .line 7
    if-gtz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    sput v0, Lׅ/y31;->n:I

    .line 11
    .line 12
    sget-object v0, Lׅ/y31;->l:Landroid/os/Handler;

    .line 13
    .line 14
    sget-object v1, Lׅ/y31;->m:Lׅ/n3;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final x()V
    .locals 2

    .line 1
    sget v0, Lׅ/y31;->n:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    sput v0, Lׅ/y31;->n:I

    .line 6
    .line 7
    iget v0, p0, Lׅ/kd;->h:I

    .line 8
    .line 9
    const/4 v1, 0x4

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    invoke-static {}, Lׅ/y31;->у()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-super {p0}, Lׅ/kd;->x()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final Х()V
    .locals 2

    .line 1
    sget-object v0, Lׅ/y31;->l:Landroid/os/Handler;

    .line 2
    .line 3
    sget-object v1, Lׅ/y31;->m:Lׅ/n3;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    const-wide/16 v0, 0x0

    .line 9
    .line 10
    sput-wide v0, Lׅ/y31;->r:J

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    sput-boolean v0, Lׅ/y31;->s:Z

    .line 14
    .line 15
    sput v0, Lׅ/y31;->q:I

    .line 16
    .line 17
    return-void
.end method

.method public final х()V
    .locals 2

    .line 1
    sget-object v0, Lׅ/y31;->l:Landroid/os/Handler;

    .line 2
    .line 3
    sget-object v1, Lׅ/y31;->m:Lׅ/n3;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    const-wide/16 v0, 0x0

    .line 9
    .line 10
    sput-wide v0, Lׅ/y31;->r:J

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    sput-boolean v0, Lׅ/y31;->s:Z

    .line 14
    .line 15
    sput v0, Lׅ/y31;->q:I

    .line 16
    .line 17
    return-void
.end method
