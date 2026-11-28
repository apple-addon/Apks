.class public final Ls8/g$c;
.super LSh/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls8/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LSh/b;"
    }
.end annotation


# instance fields
.field public c:Lt8/c;


# virtual methods
.method public final b()V
    .locals 0

    .line 1
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lw2/b;

    .line 2
    .line 3
    iget-object v0, p1, Lw2/b;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lt8/b;

    .line 6
    .line 7
    iget-object p1, p1, Lw2/b;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p1, Lt8/d;

    .line 10
    .line 11
    iget-object p0, p0, Ls8/g$c;->c:Lt8/c;

    .line 12
    .line 13
    invoke-interface {p0, v0, p1}, Lt8/c;->onDownloadStateChanged(Lt8/b;Lt8/d;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    return-void
.end method
