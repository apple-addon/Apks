.class public Lio/objectbox/sync/SyncClientImpl$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lea/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/objectbox/sync/SyncClientImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public a:Z

.field public final b:J

.field public final c:Lio/objectbox/sync/SyncClientImpl;


# direct methods
.method public constructor <init>(Lio/objectbox/sync/SyncClientImpl;JLjava/lang/String;)V
    .locals 0
    .param p4    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lio/objectbox/sync/SyncClientImpl$b;->c:Lio/objectbox/sync/SyncClientImpl;

    .line 4
    invoke-static {p1, p2, p3, p4}, Lio/objectbox/sync/SyncClientImpl;->m(Lio/objectbox/sync/SyncClientImpl;JLjava/lang/String;)J

    move-result-wide p1

    iput-wide p1, p0, Lio/objectbox/sync/SyncClientImpl$b;->b:J

    return-void
.end method

.method public synthetic constructor <init>(Lio/objectbox/sync/SyncClientImpl;JLjava/lang/String;Lio/objectbox/sync/SyncClientImpl$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lio/objectbox/sync/SyncClientImpl$b;-><init>(Lio/objectbox/sync/SyncClientImpl;JLjava/lang/String;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(JLjava/lang/String;)Lea/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lio/objectbox/sync/SyncClientImpl$b;->e(JLjava/lang/String;)Lio/objectbox/sync/SyncClientImpl$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lio/objectbox/sync/SyncClientImpl$b;->c:Lio/objectbox/sync/SyncClientImpl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lio/objectbox/sync/SyncClientImpl;->isStarted()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_0
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl$b;->f()V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Lio/objectbox/sync/SyncClientImpl$b;->a:Z

    .line 16
    .line 17
    iget-object v0, p0, Lio/objectbox/sync/SyncClientImpl$b;->c:Lio/objectbox/sync/SyncClientImpl;

    .line 18
    .line 19
    invoke-static {v0}, Lio/objectbox/sync/SyncClientImpl;->c(Lio/objectbox/sync/SyncClientImpl;)J

    .line 20
    .line 21
    .line 22
    move-result-wide v1

    .line 23
    iget-wide v3, p0, Lio/objectbox/sync/SyncClientImpl$b;->b:J

    .line 24
    .line 25
    invoke-static {v0, v1, v2, v3, v4}, Lio/objectbox/sync/SyncClientImpl;->e(Lio/objectbox/sync/SyncClientImpl;JJ)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    return v0
.end method

.method public bridge synthetic c(J[BZ)Lea/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lio/objectbox/sync/SyncClientImpl$b;->d(J[BZ)Lio/objectbox/sync/SyncClientImpl$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public d(J[BZ)Lio/objectbox/sync/SyncClientImpl$b;
    .locals 7

    .line 1
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl$b;->f()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lio/objectbox/sync/SyncClientImpl$b;->c:Lio/objectbox/sync/SyncClientImpl;

    .line 5
    .line 6
    iget-wide v1, p0, Lio/objectbox/sync/SyncClientImpl$b;->b:J

    .line 7
    .line 8
    move-wide v3, p1

    .line 9
    move-object v5, p3

    .line 10
    move v6, p4

    .line 11
    invoke-static/range {v0 .. v6}, Lio/objectbox/sync/SyncClientImpl;->s(Lio/objectbox/sync/SyncClientImpl;JJ[BZ)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public e(JLjava/lang/String;)Lio/objectbox/sync/SyncClientImpl$b;
    .locals 6

    .line 1
    invoke-virtual {p0}, Lio/objectbox/sync/SyncClientImpl$b;->f()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lio/objectbox/sync/SyncClientImpl$b;->c:Lio/objectbox/sync/SyncClientImpl;

    .line 5
    .line 6
    iget-wide v1, p0, Lio/objectbox/sync/SyncClientImpl$b;->b:J

    .line 7
    .line 8
    move-wide v3, p1

    .line 9
    move-object v5, p3

    .line 10
    invoke-static/range {v0 .. v5}, Lio/objectbox/sync/SyncClientImpl;->p(Lio/objectbox/sync/SyncClientImpl;JJLjava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public final f()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lio/objectbox/sync/SyncClientImpl$b;->a:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v1, "Already sent this message, start a new one instead."

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method
