.class public final synthetic Lu7/A;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Lu7/B;Ljava/util/concurrent/Executor;)Lu7/B;
    .locals 2

    .line 1
    new-instance v0, Lu7/Y;

    .line 2
    .line 3
    invoke-direct {v0}, Lu7/Y;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lu7/z;

    .line 7
    .line 8
    invoke-direct {v1, p0, v0}, Lu7/z;-><init>(Lu7/B;Lu7/Y;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public static synthetic b(Lu7/B;Lu7/Y;)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Lu7/Y;->M(Lu7/B;)Lu7/B;

    .line 2
    .line 3
    .line 4
    return-void
.end method
