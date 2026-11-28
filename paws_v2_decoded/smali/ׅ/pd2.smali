.class public abstract Lׅ/pd2;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:I

.field public B:Z

.field public final synthetic А:Lׅ/ed;

.field public В:Ljava/lang/Boolean;

.field public final synthetic Х:Lׅ/ed;

.field public final х:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Lׅ/ed;ILandroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/pd2;->Х:Lׅ/ed;

    .line 5
    .line 6
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 7
    .line 8
    iput-object p1, p0, Lׅ/pd2;->А:Lׅ/ed;

    .line 9
    .line 10
    iput-object v0, p0, Lׅ/pd2;->В:Ljava/lang/Boolean;

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    iput-boolean p1, p0, Lׅ/pd2;->B:Z

    .line 14
    .line 15
    iput p2, p0, Lׅ/pd2;->A:I

    .line 16
    .line 17
    iput-object p3, p0, Lׅ/pd2;->х:Landroid/os/Bundle;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    iput-object v0, p0, Lׅ/pd2;->В:Ljava/lang/Boolean;

    .line 4
    .line 5
    monitor-exit p0

    .line 6
    return-void

    .line 7
    :catchall_0
    move-exception v0

    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    throw v0
.end method

.method public abstract B(Lcom/google/android/gms/common/ConnectionResult;)V
.end method

.method public final А()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lׅ/pd2;->A()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/pd2;->А:Lׅ/ed;

    .line 5
    .line 6
    iget-object v1, v0, Lׅ/ed;->K:Ljava/util/ArrayList;

    .line 7
    .line 8
    monitor-enter v1

    .line 9
    :try_start_0
    iget-object v0, v0, Lׅ/ed;->K:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    monitor-exit v1

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    throw v0
.end method

.method public abstract В()Z
.end method
