.class public final synthetic Lcom/google/android/exoplayer2/upstream/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/upstream/DataSource$Factory;


# virtual methods
.method public final createDataSource()Lcom/google/android/exoplayer2/upstream/DataSource;
    .locals 0

    .line 1
    invoke-static {}, Lcom/google/android/exoplayer2/upstream/DummyDataSource;->b()Lcom/google/android/exoplayer2/upstream/DummyDataSource;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
