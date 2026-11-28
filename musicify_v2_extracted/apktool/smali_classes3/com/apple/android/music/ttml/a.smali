.class public final synthetic Lcom/apple/android/music/ttml/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/ttml/f;

.field public final synthetic b:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/ttml/f;Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ttml/a;->a:Lcom/apple/android/music/ttml/f;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/ttml/a;->b:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, Ljava/lang/Long;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    check-cast p2, Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;

    .line 7
    .line 8
    check-cast p3, Ljava/lang/Long;

    .line 9
    .line 10
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const-string v0, "lyricLines"

    .line 14
    .line 15
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/ttml/a;->a:Lcom/apple/android/music/ttml/f;

    .line 19
    .line 20
    iget-object v1, v0, Lcom/apple/android/music/ttml/f;->a:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {p2}, Lcom/apple/android/music/ttml/javanative/model/LyricsLineVector;->size()J

    .line 23
    .line 24
    .line 25
    move-result-wide v1

    .line 26
    invoke-static {v1, v2}, Lui/j;->o(J)Lui/i;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    new-instance v7, LAa/a;

    .line 31
    .line 32
    const/16 v1, 0xb

    .line 33
    .line 34
    invoke-direct {v7, p2, v1}, LAa/a;-><init>(Ljava/lang/Object;I)V

    .line 35
    .line 36
    .line 37
    const/4 v5, 0x0

    .line 38
    const/4 v6, 0x0

    .line 39
    const/4 v4, 0x0

    .line 40
    const/16 v8, 0x1f

    .line 41
    .line 42
    invoke-static/range {v3 .. v8}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    iget-object v0, v0, Lcom/apple/android/music/ttml/f;->c:Ljava/util/ArrayList;

    .line 46
    .line 47
    if-eqz v0, :cond_0

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_0

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    check-cast v1, Lcom/apple/android/music/ttml/h;

    .line 71
    .line 72
    new-instance v2, Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;

    .line 73
    .line 74
    invoke-direct {v2}, Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;-><init>()V

    .line 75
    .line 76
    .line 77
    new-instance v2, Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;

    .line 78
    .line 79
    invoke-direct {v2}, Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-interface {v1}, Lcom/apple/android/music/ttml/h;->a()Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-eqz v1, :cond_1

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_2
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/ttml/a;->b:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;

    .line 90
    .line 91
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 95
    .line 96
    return-object p0
.end method
