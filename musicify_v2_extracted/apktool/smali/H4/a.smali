.class public final synthetic LH4/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/r;
.implements LTf/e;
.implements LC3/w$a;
.implements LC3/o;
.implements Lcom/google/android/exoplayer2/util/Predicate;
.implements Lcom/airbnb/epoxy/g0;


# direct methods
.method public static b(ILandroid/content/Context;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public static c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/n;
    .locals 1

    .line 1
    new-instance v0, Lkotlin/jvm/internal/x;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lkotlin/jvm/internal/x;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p4, v0}, Lkotlin/jvm/internal/H;->g(Lkotlin/jvm/internal/w;)Lvi/n;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJ4/n4;

    .line 2
    .line 3
    invoke-virtual {p1}, LJ4/n4;->h0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, LJ3/K;

    .line 2
    .line 3
    check-cast p1, LC3/j;

    .line 4
    .line 5
    invoke-direct {p0, p1}, LJ3/K;-><init>(LC3/j;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public createExtractors()[LZ3/n;
    .locals 2

    .line 1
    new-instance p0, LH4/c;

    .line 2
    .line 3
    invoke-direct {p0}, LH4/c;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    new-array v0, v0, [LZ3/n;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    aput-object p0, v0, v1

    .line 11
    .line 12
    return-object v0
.end method

.method public d(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lq7/e;

    .line 2
    .line 3
    check-cast p2, Lq7/d$a;

    .line 4
    .line 5
    invoke-static {p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AddMusicSuggestionsEpoxyController;->c(Lq7/e;Lq7/d$a;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public evaluate(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Lcom/google/android/exoplayer2/Format;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->c(Lcom/google/android/exoplayer2/Format;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJ3/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method
