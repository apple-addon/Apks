.class public final Lcom/apple/android/music/player2/j;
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
.field public final synthetic a:Lcom/apple/android/music/player2/i;

.field public final synthetic b:Ljava/text/Collator;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player2/i;Ljava/text/Collator;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player2/j;->a:Lcom/apple/android/music/player2/i;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player2/j;->b:Ljava/text/Collator;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)I"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player2/j;->a:Lcom/apple/android/music/player2/i;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/apple/android/music/player2/i;->compare(Ljava/lang/Object;Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return v0

    .line 10
    :cond_0
    check-cast p2, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 11
    .line 12
    check-cast p1, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getDisplayName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string v0, ""

    .line 19
    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    move-object p1, v0

    .line 23
    :cond_1
    const/16 v1, 0x28

    .line 24
    .line 25
    const v2, 0xffff

    .line 26
    .line 27
    .line 28
    invoke-static {p1, v1, v2}, LGj/w;->C(Ljava/lang/String;CC)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p2}, Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;->getDisplayName()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    if-nez p2, :cond_2

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    move-object v0, p2

    .line 40
    :goto_0
    invoke-static {v0, v1, v2}, LGj/w;->C(Ljava/lang/String;CC)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    iget-object p0, p0, Lcom/apple/android/music/player2/j;->b:Ljava/text/Collator;

    .line 45
    .line 46
    invoke-virtual {p0, p1, p2}, Ljava/text/Collator;->compare(Ljava/lang/String;Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    return p0
.end method
