.class public final Lׅ/ou;
.super Lokio/ForwardingSource;
.source "_"


# instance fields
.field public A:Z

.field public final synthetic X:Lׅ/uu;

.field public final synthetic x:Lׅ/pu;


# direct methods
.method public constructor <init>(Lokio/Source;Lׅ/uu;Lׅ/pu;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lׅ/ou;->X:Lׅ/uu;

    .line 2
    .line 3
    iput-object p3, p0, Lׅ/ou;->x:Lׅ/pu;

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lokio/ForwardingSource;-><init>(Lokio/Source;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 3

    .line 1
    invoke-super {p0}, Lokio/ForwardingSource;->close()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lׅ/ou;->A:Z

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Lׅ/ou;->A:Z

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/ou;->X:Lׅ/uu;

    .line 12
    .line 13
    iget-object v1, p0, Lׅ/ou;->x:Lׅ/pu;

    .line 14
    .line 15
    monitor-enter v0

    .line 16
    :try_start_0
    iget v2, v1, Lׅ/pu;->x:I

    .line 17
    .line 18
    add-int/lit8 v2, v2, -0x1

    .line 19
    .line 20
    iput v2, v1, Lׅ/pu;->x:I

    .line 21
    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    iget-boolean v2, v1, Lׅ/pu;->Х:Z

    .line 25
    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lׅ/uu;->K(Lׅ/pu;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception v1

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    :goto_0
    monitor-exit v0

    .line 35
    return-void

    .line 36
    :goto_1
    monitor-exit v0

    .line 37
    throw v1

    .line 38
    :cond_1
    return-void
.end method
