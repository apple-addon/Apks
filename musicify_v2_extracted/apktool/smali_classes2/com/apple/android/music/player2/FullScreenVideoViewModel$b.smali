.class public final Lcom/apple/android/music/player2/FullScreenVideoViewModel$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player2/FullScreenVideoViewModel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field public static final c:Ljava/lang/Object;


# instance fields
.field public a:Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

.field public b:Ljava/util/Locale;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, Lkotlin/Pair;

    .line 12
    .line 13
    invoke-direct {v2, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x3

    .line 17
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v1, 0x2

    .line 22
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    new-instance v3, Lkotlin/Pair;

    .line 27
    .line 28
    invoke-direct {v3, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    filled-new-array {v2, v3}, [Lkotlin/Pair;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sput-object v0, Lcom/apple/android/music/player2/FullScreenVideoViewModel$b;->c:Ljava/lang/Object;

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public final a()Lcom/apple/android/music/player2/l;
    .locals 7

    .line 1
    invoke-static {}, Ljava/text/Collator;->getInstance()Ljava/text/Collator;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel$b;->b:Ljava/util/Locale;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel$b;->b:Ljava/util/Locale;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel$b;->a:Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 18
    .line 19
    if-nez p0, :cond_4

    .line 20
    .line 21
    sget-object v3, Lja/l;->j:Ljava/util/concurrent/atomic/AtomicReference;

    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Lja/l$a;

    .line 28
    .line 29
    if-eqz p0, :cond_0

    .line 30
    .line 31
    iget-object p0, p0, Lja/l$a;->a:Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 35
    .line 36
    sget-object p0, LXj/b;->b:LXj/b;

    .line 37
    .line 38
    new-instance v4, Lja/m;

    .line 39
    .line 40
    const/4 v5, 0x2

    .line 41
    const/4 v6, 0x0

    .line 42
    invoke-direct {v4, v5, v6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p0, v4}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    move-object v4, p0

    .line 50
    check-cast v4, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 51
    .line 52
    new-instance v5, Lja/l$a;

    .line 53
    .line 54
    invoke-direct {v5, v4}, Lja/l$a;-><init>(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V

    .line 55
    .line 56
    .line 57
    :cond_1
    invoke-virtual {v3, v6, v5}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    if-eqz p0, :cond_2

    .line 62
    .line 63
    move-object p0, v4

    .line 64
    goto :goto_0

    .line 65
    :cond_2
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    if-eqz p0, :cond_1

    .line 70
    .line 71
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    check-cast p0, Lja/l$a;

    .line 76
    .line 77
    if-eqz p0, :cond_3

    .line 78
    .line 79
    iget-object p0, p0, Lja/l$a;->a:Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_3
    move-object p0, v6

    .line 83
    :cond_4
    :goto_0
    new-instance v3, Lcom/apple/android/music/player2/g;

    .line 84
    .line 85
    invoke-direct {v3, v1}, Lcom/apple/android/music/player2/g;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    new-instance v1, Lcom/apple/android/music/player2/h;

    .line 89
    .line 90
    invoke-direct {v1, v3, v2}, Lcom/apple/android/music/player2/h;-><init>(Lcom/apple/android/music/player2/g;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    new-instance v2, Lcom/apple/android/music/player2/i;

    .line 94
    .line 95
    invoke-direct {v2, v1, p0}, Lcom/apple/android/music/player2/i;-><init>(Lcom/apple/android/music/player2/h;Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V

    .line 96
    .line 97
    .line 98
    new-instance p0, Lcom/apple/android/music/player2/j;

    .line 99
    .line 100
    invoke-direct {p0, v2, v0}, Lcom/apple/android/music/player2/j;-><init>(Lcom/apple/android/music/player2/i;Ljava/text/Collator;)V

    .line 101
    .line 102
    .line 103
    new-instance v0, Lcom/apple/android/music/player2/k;

    .line 104
    .line 105
    invoke-direct {v0, p0}, Lcom/apple/android/music/player2/k;-><init>(Lcom/apple/android/music/player2/j;)V

    .line 106
    .line 107
    .line 108
    new-instance p0, Lcom/apple/android/music/player2/l;

    .line 109
    .line 110
    invoke-direct {p0, v0}, Lcom/apple/android/music/player2/l;-><init>(Lcom/apple/android/music/player2/k;)V

    .line 111
    .line 112
    .line 113
    return-object p0
.end method
