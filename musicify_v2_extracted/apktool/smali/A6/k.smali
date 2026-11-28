.class public final synthetic LA6/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/c;
.implements LC3/w$a;
.implements LDh/e;
.implements Lcom/airbnb/epoxy/i0;
.implements Lcom/google/android/exoplayer2/extractor/BinarySearchSeeker$SeekTimestampConverter;
.implements Lrf/A$b;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA6/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LA6/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;

    .line 4
    .line 5
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->j(Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;Lcom/apple/android/medialibrary/results/l;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 4
    .line 5
    iget-object p0, p0, LA6/k;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->t:LXh/b;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, LXh/b;->c(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-object p2
.end method

.method public b(Landroid/view/View;Lx2/V;Lrf/A$c;)Lx2/V;
    .locals 3

    .line 1
    iget-object p0, p0, LA6/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/google/android/material/search/SearchView;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/google/android/material/search/SearchView;->g:Lcom/google/android/material/appbar/MaterialToolbar;

    .line 6
    .line 7
    invoke-static {p0}, Lrf/A;->d(Landroid/view/View;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget v0, p3, Lrf/A$c;->c:I

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget v0, p3, Lrf/A$c;->a:I

    .line 17
    .line 18
    :goto_0
    if-eqz p1, :cond_1

    .line 19
    .line 20
    iget p1, p3, Lrf/A$c;->a:I

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    iget p1, p3, Lrf/A$c;->c:I

    .line 24
    .line 25
    :goto_1
    invoke-virtual {p2}, Lx2/V;->b()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    add-int/2addr v1, v0

    .line 30
    iget v0, p3, Lrf/A$c;->b:I

    .line 31
    .line 32
    invoke-virtual {p2}, Lx2/V;->c()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    add-int/2addr v2, p1

    .line 37
    iget p1, p3, Lrf/A$c;->d:I

    .line 38
    .line 39
    invoke-virtual {p0, v1, v0, v2, p1}, Landroid/view/View;->setPadding(IIII)V

    .line 40
    .line 41
    .line 42
    return-object p2
.end method

.method public g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/l;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LA6/k;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->E(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/l;Lcom/airbnb/epoxy/l$a;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LA6/k;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LJ4/o1$c;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 8
    .line 9
    iget-object v0, p0, LJ4/m4;->j:Lz3/M;

    .line 10
    .line 11
    iget p0, p0, LJ4/m4;->k:I

    .line 12
    .line 13
    invoke-interface {p1, v0, p0}, Lz3/F$c;->onTimelineChanged(Lz3/M;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public timeUsToTargetTime(J)J
    .locals 0

    .line 1
    iget-object p0, p0, LA6/k;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/google/android/exoplayer2/util/FlacStreamMetadata;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/google/android/exoplayer2/util/FlacStreamMetadata;->getSampleNumber(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide p0

    .line 9
    return-wide p0
.end method
