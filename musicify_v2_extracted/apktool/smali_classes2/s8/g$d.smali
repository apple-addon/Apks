.class public final Ls8/g$d;
.super LSh/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls8/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LSh/a<",
        "Lcom/apple/android/mediaservices/utils/b<",
        "Lcom/apple/android/music/model/BaseContentItem;",
        ">;>;"
    }
.end annotation


# instance fields
.field public b:Lt8/c;


# virtual methods
.method public final b()V
    .locals 0

    .line 1
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/mediaservices/utils/b;

    .line 2
    .line 3
    iget-object p0, p0, Ls8/g$d;->b:Lt8/c;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-interface {p0}, Lt8/c;->onCollectionsDownloadedRefresh()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    return-void
.end method
