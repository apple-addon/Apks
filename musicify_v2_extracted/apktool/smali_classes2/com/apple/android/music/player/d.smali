.class public final synthetic Lcom/apple/android/music/player/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/apple/android/music/player/d;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/player/d;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/player/d;->b:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/apple/android/music/player/d;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/player/d;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/d;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/replay/ReplayFragment;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/replay/ReplayFragment;->d1()Lcom/apple/android/music/replay/ReplayViewModel;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/apple/android/music/player/d;->b:Ljava/lang/String;

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/player/d;->d:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v1, p0}, Lcom/apple/android/music/replay/ReplayViewModel;->fetchPageData(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_0
    iget-object v0, p0, Lcom/apple/android/music/player/d;->c:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Lcom/apple/android/music/model/Song;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/model/Song;->getEditorialVideos()Ljava/util/Map;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    if-eqz v1, :cond_4

    .line 33
    .line 34
    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    const/4 v2, 0x1

    .line 39
    xor-int/2addr v1, v2

    .line 40
    if-ne v1, v2, :cond_4

    .line 41
    .line 42
    sget-object v1, Lcom/apple/android/music/player/e;->e:Lcom/apple/android/music/player/e$a;

    .line 43
    .line 44
    if-eqz v1, :cond_0

    .line 45
    .line 46
    iget-object v1, v1, Lcom/apple/android/music/player/e$a;->a:Ljava/lang/String;

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 v1, 0x0

    .line 50
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/player/d;->b:Ljava/lang/String;

    .line 51
    .line 52
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/apple/android/music/model/Song;->getEditorialVideos()Ljava/util/Map;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-static {v0}, Lcom/apple/android/music/playback/util/SerializationUtils;->serializeStringObjectMap(Ljava/util/Map;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iget-object p0, p0, Lcom/apple/android/music/player/d;->d:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast p0, Lz3/y;

    .line 69
    .line 70
    invoke-virtual {p0}, Lz3/y;->a()Lz3/y$a;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    new-instance v2, Landroid/os/Bundle;

    .line 75
    .line 76
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 77
    .line 78
    .line 79
    iget-object p0, p0, Lz3/y;->J:Landroid/os/Bundle;

    .line 80
    .line 81
    if-nez p0, :cond_1

    .line 82
    .line 83
    new-instance p0, Landroid/os/Bundle;

    .line 84
    .line 85
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 86
    .line 87
    .line 88
    :cond_1
    invoke-virtual {v2, p0}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 89
    .line 90
    .line 91
    const-string p0, "com.apple.android.music.playback.metadata.ALBUM_EDITORIAL_VIDEOS"

    .line 92
    .line 93
    invoke-virtual {v2, p0, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    iput-object v2, v1, Lz3/y$a;->I:Landroid/os/Bundle;

    .line 97
    .line 98
    new-instance p0, Lz3/y;

    .line 99
    .line 100
    invoke-direct {p0, v1}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 101
    .line 102
    .line 103
    sget-object v0, Lcom/apple/android/music/player/e;->a:Lcom/apple/android/music/player/e;

    .line 104
    .line 105
    invoke-virtual {v0, p0}, Lcom/apple/android/music/player/e;->D(Lz3/y;)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_2
    sget-object p0, Lcom/apple/android/music/player/e;->e:Lcom/apple/android/music/player/e$a;

    .line 110
    .line 111
    if-eqz p0, :cond_3

    .line 112
    .line 113
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_3
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    :cond_4
    :goto_1
    return-void

    .line 121
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
