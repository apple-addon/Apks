.class public final Lׅ/o21;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Z

.field public final B:Lׅ/k21;

.field public K:Z

.field public X:Ljava/lang/String;

.field public x:Ljava/lang/String;

.field public y:Ljava/lang/String;

.field public А:Lׅ/n21;

.field public final В:Landroid/media/AudioManager;

.field public К:Z

.field public Н:Z

.field public Х:I

.field public у:Z

.field public х:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/media/AudioManager;Lׅ/k21;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/o21;->В:Landroid/media/AudioManager;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/o21;->B:Lׅ/k21;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final B()Lׅ/n21;
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/o21;->А:Lׅ/n21;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    :try_start_0
    new-instance v0, Lׅ/n21;

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/o21;->В:Landroid/media/AudioManager;

    .line 8
    .line 9
    iget-object v2, p0, Lׅ/o21;->B:Lׅ/k21;

    .line 10
    .line 11
    new-instance v3, Lׅ/a60;

    .line 12
    .line 13
    const-class v6, Lׅ/o21;

    .line 14
    .line 15
    const-string v8, "onBackendFailure"

    .line 16
    .line 17
    const-string v9, "onBackendFailure(Ljava/lang/String;Ljava/lang/Throwable;)V"
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 18
    .line 19
    const/4 v5, 0x1

    .line 20
    const/4 v4, 0x2

    .line 21
    move-object v7, p0

    .line 22
    :try_start_1
    invoke-direct/range {v3 .. v9}, Lׅ/a60;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {v0, v1, v2, v3}, Lׅ/n21;-><init>(Landroid/media/AudioManager;Lׅ/k21;Lׅ/a60;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, v7, Lׅ/o21;->А:Lׅ/n21;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    .line 30
    return-object v0

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    goto :goto_0

    .line 33
    :catchall_1
    move-exception v0

    .line 34
    move-object v7, p0

    .line 35
    :goto_0
    iget-boolean v1, v7, Lׅ/o21;->K:Z

    .line 36
    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_0
    const/4 v1, 0x1

    .line 41
    iput-boolean v1, v7, Lׅ/o21;->K:Z

    .line 42
    .line 43
    const-string v1, "PSSilentMediaTrack"

    .line 44
    .line 45
    const-string v2, "Failed to prepare silent media AudioTrack"

    .line 46
    .line 47
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Lׅ/o21;->А()V

    .line 51
    .line 52
    .line 53
    :goto_1
    const/4 v0, 0x0

    .line 54
    return-object v0

    .line 55
    :cond_1
    move-object v7, p0

    .line 56
    return-object v0
.end method

.method public final А()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/o21;->А:Lׅ/n21;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    iput-object v1, p0, Lׅ/o21;->А:Lׅ/n21;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    iput-boolean v2, v0, Lׅ/n21;->х:Z

    .line 11
    .line 12
    iget v2, v0, Lׅ/n21;->X:I

    .line 13
    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 15
    .line 16
    iput v2, v0, Lׅ/n21;->X:I

    .line 17
    .line 18
    iget-object v2, v0, Lׅ/n21;->у:Lׅ/m21;

    .line 19
    .line 20
    if-nez v2, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    iput-object v1, v0, Lׅ/n21;->у:Lׅ/m21;

    .line 24
    .line 25
    iget-object v1, v0, Lׅ/n21;->B:Lׅ/k21;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    invoke-virtual {v0}, Lׅ/n21;->X()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final В()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/o21;->A:Z

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iput-object v1, p0, Lׅ/o21;->х:Ljava/lang/String;

    .line 6
    .line 7
    iput v0, p0, Lׅ/o21;->Х:I

    .line 8
    .line 9
    iput-object v1, p0, Lׅ/o21;->X:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v1, p0, Lׅ/o21;->x:Ljava/lang/String;

    .line 12
    .line 13
    iput-object v1, p0, Lׅ/o21;->y:Ljava/lang/String;

    .line 14
    .line 15
    iput-boolean v0, p0, Lׅ/o21;->у:Z

    .line 16
    .line 17
    return-void
.end method
