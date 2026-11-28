.class public Lr1/z$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr1/z;->z()Landroidx/lifecycle/LiveData;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Ljava/util/List<",
        "Ljava/lang/String;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LS0/F0;

.field public final synthetic b:Lr1/z;


# direct methods
.method public constructor <init>(Lr1/z;LS0/F0;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
            "this$0",
            "val$_statement"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lr1/z$i;->b:Lr1/z;

    .line 2
    .line 3
    iput-object p2, p0, Lr1/z$i;->a:LS0/F0;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lr1/z$i;->call()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public call()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lr1/z$i;->b:Lr1/z;

    invoke-static {v0}, Lr1/z;->U(Lr1/z;)LS0/B0;

    move-result-object v0

    invoke-virtual {v0}, LS0/B0;->e()V

    .line 3
    :try_start_0
    iget-object v0, p0, Lr1/z$i;->b:Lr1/z;

    invoke-static {v0}, Lr1/z;->U(Lr1/z;)LS0/B0;

    move-result-object v0

    iget-object v1, p0, Lr1/z$i;->a:LS0/F0;

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static {v0, v1, v3, v2}, LW0/b;->f(LS0/B0;LY0/h;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 4
    :try_start_1
    new-instance v1, Ljava/util/ArrayList;

    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    move-result v4

    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    :goto_0
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    move-result v4

    if-eqz v4, :cond_1

    .line 6
    invoke-interface {v0, v3}, Landroid/database/Cursor;->isNull(I)Z

    move-result v4

    if-eqz v4, :cond_0

    move-object v4, v2

    goto :goto_1

    .line 7
    :cond_0
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v4

    .line 8
    :goto_1
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_2

    .line 9
    :cond_1
    iget-object v2, p0, Lr1/z$i;->b:Lr1/z;

    invoke-static {v2}, Lr1/z;->U(Lr1/z;)LS0/B0;

    move-result-object v2

    invoke-virtual {v2}, LS0/B0;->O()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 10
    :try_start_2
    invoke-interface {v0}, Landroid/database/Cursor;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 11
    iget-object v0, p0, Lr1/z$i;->b:Lr1/z;

    invoke-static {v0}, Lr1/z;->U(Lr1/z;)LS0/B0;

    move-result-object v0

    invoke-virtual {v0}, LS0/B0;->k()V

    return-object v1

    :catchall_1
    move-exception v0

    goto :goto_3

    .line 12
    :goto_2
    :try_start_3
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 13
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 14
    :goto_3
    iget-object v1, p0, Lr1/z$i;->b:Lr1/z;

    invoke-static {v1}, Lr1/z;->U(Lr1/z;)LS0/B0;

    move-result-object v1

    invoke-virtual {v1}, LS0/B0;->k()V

    .line 15
    throw v0
.end method

.method public finalize()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr1/z$i;->a:LS0/F0;

    .line 2
    .line 3
    invoke-virtual {v0}, LS0/F0;->release()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
