.class public final Lcom/apple/android/music/download/e;
.super Lcom/apple/android/music/common/w0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/download/e$a;
    }
.end annotation


# instance fields
.field public c:Lcom/apple/android/music/download/d;

.field public d:Lcom/apple/android/music/download/e$a;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final clone()Lcom/apple/android/music/model/CollectionItemView;
    .locals 2

    .line 2
    invoke-super {p0}, Lcom/apple/android/music/common/w0;->clone()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/download/e;

    .line 3
    iget-object v1, p0, Lcom/apple/android/music/download/e;->d:Lcom/apple/android/music/download/e$a;

    invoke-virtual {v1}, Lcom/apple/android/music/download/e$a;->clone()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/download/e$a;

    iput-object v1, v0, Lcom/apple/android/music/download/e;->d:Lcom/apple/android/music/download/e$a;

    .line 4
    iget-object p0, p0, Lcom/apple/android/music/download/e;->c:Lcom/apple/android/music/download/d;

    invoke-virtual {p0}, Lcom/apple/android/music/download/d;->clone()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/download/d;

    iput-object p0, v0, Lcom/apple/android/music/download/e;->c:Lcom/apple/android/music/download/d;

    return-object v0
.end method

.method public final bridge synthetic clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/download/e;->clone()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p0

    return-object p0
.end method

.method public final f(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/download/e;->c:Lcom/apple/android/music/download/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    if-ge p1, v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/download/e;->c:Lcom/apple/android/music/download/d;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x2

    .line 15
    return p0

    .line 16
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/download/e;->d:Lcom/apple/android/music/download/e$a;

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/download/e;->c:Lcom/apple/android/music/download/d;

    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    return v0
.end method

.method public final getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/download/e;->c:Lcom/apple/android/music/download/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    if-ge p1, v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/download/e;->c:Lcom/apple/android/music/download/d;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/download/d;->d:Lcom/apple/android/music/download/c;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/download/e;->d:Lcom/apple/android/music/download/e$a;

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/download/e;->c:Lcom/apple/android/music/download/d;

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    sub-int/2addr p1, v0

    .line 22
    invoke-virtual {v1, p1}, Lcom/apple/android/music/download/e$a;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-interface {p0, v0}, Lcom/apple/android/music/model/CollectionItemView;->setInLibrary(Z)V

    .line 27
    .line 28
    .line 29
    return-object p0
.end method

.method public final getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/download/e;->c:Lcom/apple/android/music/download/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/download/e;->d:Lcom/apple/android/music/download/e$a;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/download/e$a;->getItemCount()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    add-int/lit8 p0, p0, 0x1

    .line 13
    .line 14
    return p0
.end method

.method public final declared-synchronized n(IJ)Lcom/apple/android/music/model/BaseContentItem;
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/download/e;->c:Lcom/apple/android/music/download/d;

    .line 3
    .line 4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    add-int/lit8 p1, p1, -0x1

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    if-ltz p1, :cond_1

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/download/e;->d:Lcom/apple/android/music/download/e$a;

    .line 13
    .line 14
    invoke-virtual {v1}, Lcom/apple/android/music/download/e$a;->getItemCount()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-ge p1, v1, :cond_1

    .line 19
    .line 20
    iget-object v1, p0, Lcom/apple/android/music/download/e;->d:Lcom/apple/android/music/download/e$a;

    .line 21
    .line 22
    invoke-virtual {v1, p1}, Lcom/apple/android/music/download/e$a;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lcom/apple/android/music/model/BaseContentItem;

    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 29
    .line 30
    .line 31
    move-result-wide v2

    .line 32
    cmp-long p2, v2, p2

    .line 33
    .line 34
    if-nez p2, :cond_0

    .line 35
    .line 36
    iget-object p2, p0, Lcom/apple/android/music/download/e;->d:Lcom/apple/android/music/download/e$a;

    .line 37
    .line 38
    invoke-virtual {p2, p1}, Lcom/apple/android/music/download/e$a;->removeItemAt(I)V

    .line 39
    .line 40
    .line 41
    move-object v0, v1

    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 46
    .line 47
    .line 48
    new-instance p1, Ljava/lang/Throwable;

    .line 49
    .line 50
    invoke-direct {p1}, Ljava/lang/Throwable;-><init>()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    .line 55
    .line 56
    :goto_0
    monitor-exit p0

    .line 57
    return-object v0

    .line 58
    :cond_1
    :try_start_1
    new-instance p1, Ljava/lang/Throwable;

    .line 59
    .line 60
    invoke-direct {p1}, Ljava/lang/Throwable;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 64
    .line 65
    .line 66
    monitor-exit p0

    .line 67
    return-object v0

    .line 68
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 69
    throw p1
.end method
