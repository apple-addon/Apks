.class public LR4/e$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR4/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public a:LR4/e$f;

.field public b:[Ljava/lang/String;

.field public final synthetic c:LR4/e;


# direct methods
.method public constructor <init>(LR4/e;[Ljava/lang/String;LR4/e$f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR4/e$d;->c:LR4/e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LR4/e$d;->b:[Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LR4/e$d;->a:LR4/e$f;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onChangeStart(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LR4/e$d;->b:[Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    const-string v2, "album_"

    .line 7
    .line 8
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const-string v2, "_"

    .line 13
    .line 14
    const/4 v3, 0x2

    .line 15
    if-nez v0, :cond_2

    .line 16
    .line 17
    iget-object v0, p0, LR4/e$d;->b:[Ljava/lang/String;

    .line 18
    .line 19
    aget-object v0, v0, v1

    .line 20
    .line 21
    const-string v4, "artist_"

    .line 22
    .line 23
    invoke-virtual {v0, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    iget-object v0, p0, LR4/e$d;->b:[Ljava/lang/String;

    .line 30
    .line 31
    aget-object v0, v0, v1

    .line 32
    .line 33
    const-string v4, "style_"

    .line 34
    .line 35
    invoke-virtual {v0, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    iget-object v0, p0, LR4/e$d;->b:[Ljava/lang/String;

    .line 43
    .line 44
    aget-object v0, v0, v1

    .line 45
    .line 46
    const-string v4, "playlist_"

    .line 47
    .line 48
    invoke-virtual {v0, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_1

    .line 53
    .line 54
    iget-object v0, p0, LR4/e$d;->b:[Ljava/lang/String;

    .line 55
    .line 56
    aget-object v0, v0, v3

    .line 57
    .line 58
    invoke-virtual {v0, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    add-int/2addr v2, v1

    .line 63
    invoke-virtual {v0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 76
    .line 77
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->play()V

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, LR4/e$d;->a:LR4/e$f;

    .line 81
    .line 82
    invoke-interface {v0, v1}, LR4/e$f;->a(Z)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    const-string v2, "onChanged: "

    .line 92
    .line 93
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    iget-object v2, p0, LR4/e$d;->b:[Ljava/lang/String;

    .line 97
    .line 98
    invoke-static {v2}, Lcom/alibaba/fastjson/JSON;->toJSONString(Ljava/lang/Object;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    const-string v2, "MusicProvider"

    .line 110
    .line 111
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_2
    :goto_0
    iget-object v0, p0, LR4/e$d;->b:[Ljava/lang/String;

    .line 116
    .line 117
    aget-object v0, v0, v3

    .line 118
    .line 119
    invoke-virtual {v0, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    add-int/2addr v2, v1

    .line 124
    invoke-virtual {v0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 137
    .line 138
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->play()V

    .line 139
    .line 140
    .line 141
    iget-object v0, p0, LR4/e$d;->a:LR4/e$f;

    .line 142
    .line 143
    invoke-interface {v0, v1}, LR4/e$f;->a(Z)V

    .line 144
    .line 145
    .line 146
    :goto_1
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 147
    .line 148
    .line 149
    iget-object p1, p0, LR4/e$d;->a:LR4/e$f;

    .line 150
    .line 151
    invoke-interface {p1, v1}, LR4/e$f;->a(Z)V

    .line 152
    .line 153
    .line 154
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    return-void
.end method
