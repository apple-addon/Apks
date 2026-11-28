.class public final Lea/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field public a:Lio/objectbox/BoxStore;

.field public final b:Lea/g;

.field public c:Lio/objectbox/BoxStore;

.field public final d:Lha/e;


# direct methods
.method public constructor <init>(Lio/objectbox/BoxStore;Lea/g;Lio/objectbox/BoxStore;Lha/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lea/l;->a:Lio/objectbox/BoxStore;

    .line 5
    .line 6
    iput-object p2, p0, Lea/l;->b:Lea/g;

    .line 7
    .line 8
    iput-object p3, p0, Lea/l;->c:Lio/objectbox/BoxStore;

    .line 9
    .line 10
    iput-object p4, p0, Lea/l;->d:Lha/e;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public c()Lea/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lea/l;->b:Lea/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public close()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lea/l;->a:Lio/objectbox/BoxStore;

    .line 3
    .line 4
    iget-object v1, p0, Lea/l;->b:Lea/g;

    .line 5
    .line 6
    invoke-interface {v1}, Lea/g;->close()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lea/l;->d:Lha/e;

    .line 10
    .line 11
    invoke-interface {v1}, Lha/e;->close()V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lea/l;->c:Lio/objectbox/BoxStore;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v1}, Lio/objectbox/BoxStore;->close()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lea/l;->c:Lio/objectbox/BoxStore;

    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public e()Lha/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lea/l;->d:Lha/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Lio/objectbox/BoxStore;
    .locals 1

    .line 1
    iget-object v0, p0, Lea/l;->a:Lio/objectbox/BoxStore;

    .line 2
    .line 3
    return-object v0
.end method

.method public finalize()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lea/l;->close()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public stop()V
    .locals 1

    .line 1
    iget-object v0, p0, Lea/l;->b:Lea/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lea/g;->stop()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lea/l;->d:Lha/e;

    .line 7
    .line 8
    invoke-interface {v0}, Lha/e;->stop()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
