.class public final LC8/a;
.super LC8/c;
.source "MusicApp"


# instance fields
.field public final c:Lcom/apple/android/music/playback/model/AudioQuality;


# direct methods
.method public constructor <init>(LH8/b;Ljava/util/ArrayList;)V
    .locals 2

    .line 1
    const-string v0, "downloadQueueItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LC8/c$a;->DOWNLOAD_COMPLETE:LC8/c$a;

    .line 7
    .line 8
    invoke-direct {p0, v0, p1}, LC8/c;-><init>(LC8/c$a;LH8/b;)V

    .line 9
    .line 10
    .line 11
    new-instance p1, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    instance-of v1, v0, Lz8/d;

    .line 31
    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    if-eqz p2, :cond_3

    .line 47
    .line 48
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    check-cast p2, Lz8/d;

    .line 53
    .line 54
    iget-object p2, p2, Lz8/d;->y:Lz8/a;

    .line 55
    .line 56
    iget-object p2, p2, Lz8/a;->l:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 57
    .line 58
    if-eqz p2, :cond_2

    .line 59
    .line 60
    sget-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->NONE:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 61
    .line 62
    if-eq p2, v0, :cond_2

    .line 63
    .line 64
    iput-object p2, p0, LC8/a;->c:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 65
    .line 66
    return-void

    .line 67
    :cond_3
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 68
    .line 69
    const-string p1, "Collection contains no element matching the predicate."

    .line 70
    .line 71
    invoke-direct {p0, p1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw p0
.end method
