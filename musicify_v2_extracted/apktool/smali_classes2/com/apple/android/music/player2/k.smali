.class public final Lcom/apple/android/music/player2/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/util/Comparator;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player2/j;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player2/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player2/k;->a:Lcom/apple/android/music/player2/j;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)I"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/k;->a:Lcom/apple/android/music/player2/j;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player2/j;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    return p0

    .line 10
    :cond_0
    check-cast p2, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 11
    .line 12
    check-cast p1, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/apple/android/music/utils/ExtensionsKt;->r(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    invoke-static {p2}, Lcom/apple/android/music/utils/ExtensionsKt;->r(Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-static {p0, p1}, Ljava/lang/Boolean;->compare(ZZ)I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    return p0
.end method
