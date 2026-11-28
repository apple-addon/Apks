.class public final LP6/a;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:Lcom/apple/android/medialibrary/results/l;


# virtual methods
.method public final finalize()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LP6/a;->a:Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, LP6/a;->a:Lcom/apple/android/medialibrary/results/l;

    .line 10
    .line 11
    :cond_0
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
