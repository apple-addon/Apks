.class public final Lb7/H;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final synthetic c:I


# instance fields
.field public final a:Lcom/apple/android/music/player/MediaPlaybackService;

.field public final b:Lw9/a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/MediaPlaybackService;Lw9/a;)V
    .locals 1

    .line 1
    const-string v0, "mediaApi"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lb7/H;->a:Lcom/apple/android/music/player/MediaPlaybackService;

    .line 10
    .line 11
    iput-object p2, p0, Lb7/H;->b:Lw9/a;

    .line 12
    .line 13
    return-void
.end method

.method public static a(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, "/"

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    const-string p1, "toString(...)"

    .line 44
    .line 45
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    return-object p0
.end method

.method public static b(IILjava/lang/String;)Landroid/net/Uri;
    .locals 2

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {p0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const-string v0, "toString(...)"

    .line 15
    .line 16
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v1, "{w}"

    .line 20
    .line 21
    invoke-static {p2, v1, p0}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string p2, "{h}"

    .line 33
    .line 34
    invoke-static {p0, p2, p1}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    const-string p1, "{c}"

    .line 39
    .line 40
    const-string p2, "cc"

    .line 41
    .line 42
    invoke-static {p0, p1, p2}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    const-string p1, "{f}"

    .line 47
    .line 48
    const-string p2, "jpg"

    .line 49
    .line 50
    invoke-static {p0, p1, p2}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0

    .line 59
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 60
    return-object p0
.end method

.method public static e(Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lz3/w;
    .locals 8

    .line 1
    const-string v0, "idParts"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Landroid/os/Bundle;

    .line 7
    .line 8
    if-nez p0, :cond_0

    .line 9
    .line 10
    new-instance p0, Landroid/os/Bundle;

    .line 11
    .line 12
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-direct {v0, p0}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    const-string p0, "android.media.browse.CONTENT_STYLE_BROWSABLE_HINT"

    .line 19
    .line 20
    invoke-virtual {v0, p0, p5}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 21
    .line 22
    .line 23
    const-string p0, "android.media.browse.CONTENT_STYLE_PLAYABLE_HINT"

    .line 24
    .line 25
    invoke-virtual {v0, p0, p4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    if-eqz p6, :cond_1

    .line 29
    .line 30
    new-instance p0, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    const-string p4, "android.resource://com.apple.android.music/"

    .line 33
    .line 34
    invoke-direct {p0, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, p6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    if-eqz p7, :cond_2

    .line 50
    .line 51
    invoke-static {p7}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    goto :goto_0

    .line 56
    :cond_2
    const/4 p0, 0x0

    .line 57
    :goto_0
    new-instance p4, Lz3/y$a;

    .line 58
    .line 59
    invoke-direct {p4}, Lz3/y$a;-><init>()V

    .line 60
    .line 61
    .line 62
    iput-object p3, p4, Lz3/y$a;->a:Ljava/lang/CharSequence;

    .line 63
    .line 64
    const/16 p3, 0x14

    .line 65
    .line 66
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    iput-object p3, p4, Lz3/y$a;->H:Ljava/lang/Integer;

    .line 71
    .line 72
    sget-object p3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 73
    .line 74
    iput-object p3, p4, Lz3/y$a;->r:Ljava/lang/Boolean;

    .line 75
    .line 76
    sget-object p3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 77
    .line 78
    iput-object p3, p4, Lz3/y$a;->s:Ljava/lang/Boolean;

    .line 79
    .line 80
    iput-object p0, p4, Lz3/y$a;->n:Landroid/net/Uri;

    .line 81
    .line 82
    iput-object v0, p4, Lz3/y$a;->I:Landroid/os/Bundle;

    .line 83
    .line 84
    new-instance v6, Lz3/y;

    .line 85
    .line 86
    invoke-direct {v6, p4}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 87
    .line 88
    .line 89
    new-instance p0, Lz3/w$c$a;

    .line 90
    .line 91
    invoke-direct {p0}, Lz3/w$c$a;-><init>()V

    .line 92
    .line 93
    .line 94
    sget-object p3, LUf/m0;->g:LUf/m0;

    .line 95
    .line 96
    sget-object p3, LUf/E;->b:LUf/E$b;

    .line 97
    .line 98
    sget-object p3, LUf/l0;->e:LUf/l0;

    .line 99
    .line 100
    sget-object p3, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 101
    .line 102
    sget-object p3, LUf/l0;->e:LUf/l0;

    .line 103
    .line 104
    new-instance p3, Lz3/w$f$a;

    .line 105
    .line 106
    invoke-direct {p3}, Lz3/w$f$a;-><init>()V

    .line 107
    .line 108
    .line 109
    sget-object v7, Lz3/w$h;->d:Lz3/w$h;

    .line 110
    .line 111
    invoke-static {p2, p1}, Lb7/H;->a(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    new-instance v1, Lz3/w;

    .line 116
    .line 117
    new-instance v3, Lz3/w$d;

    .line 118
    .line 119
    invoke-direct {v3, p0}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 120
    .line 121
    .line 122
    new-instance v5, Lz3/w$f;

    .line 123
    .line 124
    invoke-direct {v5, p3}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 125
    .line 126
    .line 127
    const/4 v4, 0x0

    .line 128
    invoke-direct/range {v1 .. v7}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 129
    .line 130
    .line 131
    return-object v1
.end method

.method public static f(Lb7/H;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;I)Lz3/w;
    .locals 8

    .line 1
    and-int/lit8 p5, p5, 0x40

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p5, :cond_0

    .line 5
    .line 6
    move-object p4, v0

    .line 7
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const-string p5, "idParts"

    .line 11
    .line 12
    invoke-static {p1, p5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string p5, "id"

    .line 16
    .line 17
    invoke-static {p2, p5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    new-instance p5, Landroid/os/Bundle;

    .line 21
    .line 22
    const/4 v1, 0x4

    .line 23
    invoke-direct {p5, v1}, Landroid/os/Bundle;-><init>(I)V

    .line 24
    .line 25
    .line 26
    const-string v1, "android.media.browse.CONTENT_STYLE_GROUP_TITLE_HINT"

    .line 27
    .line 28
    const-string v2, ""

    .line 29
    .line 30
    invoke-virtual {p5, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v1, "android.media.browse.CONTENT_STYLE_PLAYABLE_HINT"

    .line 34
    .line 35
    const/4 v2, 0x2

    .line 36
    invoke-virtual {p5, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    const-string v1, "android.media.browse.CONTENT_STYLE_BROWSABLE_HINT"

    .line 40
    .line 41
    invoke-virtual {p5, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 42
    .line 43
    .line 44
    const-string v1, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"

    .line 45
    .line 46
    const/4 v2, 0x5

    .line 47
    invoke-virtual {p5, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 48
    .line 49
    .line 50
    if-eqz p4, :cond_1

    .line 51
    .line 52
    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_1

    .line 57
    .line 58
    iget-object p0, p0, Lb7/H;->a:Lcom/apple/android/music/player/MediaPlaybackService;

    .line 59
    .line 60
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    .line 65
    .line 66
    .line 67
    move-result p4

    .line 68
    invoke-virtual {p0, p4}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    new-instance p4, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    const-string v0, "android.resource://com.apple.android.music/drawable/"

    .line 75
    .line 76
    invoke-direct {p4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    :cond_1
    new-instance p0, Lz3/y$a;

    .line 91
    .line 92
    invoke-direct {p0}, Lz3/y$a;-><init>()V

    .line 93
    .line 94
    .line 95
    iput-object p3, p0, Lz3/y$a;->a:Ljava/lang/CharSequence;

    .line 96
    .line 97
    sget-object p3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 98
    .line 99
    iput-object p3, p0, Lz3/y$a;->s:Ljava/lang/Boolean;

    .line 100
    .line 101
    sget-object p3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 102
    .line 103
    iput-object p3, p0, Lz3/y$a;->r:Ljava/lang/Boolean;

    .line 104
    .line 105
    iput-object v0, p0, Lz3/y$a;->n:Landroid/net/Uri;

    .line 106
    .line 107
    iput-object p5, p0, Lz3/y$a;->I:Landroid/os/Bundle;

    .line 108
    .line 109
    new-instance v6, Lz3/y;

    .line 110
    .line 111
    invoke-direct {v6, p0}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 112
    .line 113
    .line 114
    new-instance p0, Lz3/w$c$a;

    .line 115
    .line 116
    invoke-direct {p0}, Lz3/w$c$a;-><init>()V

    .line 117
    .line 118
    .line 119
    sget-object p3, LUf/m0;->g:LUf/m0;

    .line 120
    .line 121
    sget-object p3, LUf/E;->b:LUf/E$b;

    .line 122
    .line 123
    sget-object p3, LUf/l0;->e:LUf/l0;

    .line 124
    .line 125
    sget-object p3, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 126
    .line 127
    new-instance p3, Lz3/w$f$a;

    .line 128
    .line 129
    invoke-direct {p3}, Lz3/w$f$a;-><init>()V

    .line 130
    .line 131
    .line 132
    sget-object v7, Lz3/w$h;->d:Lz3/w$h;

    .line 133
    .line 134
    invoke-static {p2, p1}, Lb7/H;->a(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    new-instance v1, Lz3/w;

    .line 139
    .line 140
    new-instance v3, Lz3/w$d;

    .line 141
    .line 142
    invoke-direct {v3, p0}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 143
    .line 144
    .line 145
    new-instance v5, Lz3/w$f;

    .line 146
    .line 147
    invoke-direct {v5, p3}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 148
    .line 149
    .line 150
    const/4 v4, 0x0

    .line 151
    invoke-direct/range {v1 .. v7}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 152
    .line 153
    .line 154
    return-object v1
.end method

.method public static i(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const-string v2, "catalog"

    .line 9
    .line 10
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-static {v0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move-object v0, v1

    .line 32
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    if-nez v2, :cond_1

    .line 37
    .line 38
    const-string v2, "NA"

    .line 39
    .line 40
    :cond_1
    invoke-static {v2}, Lb7/H;->j(Ljava/lang/String;)Z

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    const-string v4, ""

    .line 45
    .line 46
    if-eqz v3, :cond_3

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    if-nez v0, :cond_2

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    move-object v4, v0

    .line 56
    goto :goto_1

    .line 57
    :cond_3
    if-eqz v0, :cond_4

    .line 58
    .line 59
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    :cond_4
    if-eqz v1, :cond_5

    .line 64
    .line 65
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    if-nez v0, :cond_2

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-nez v0, :cond_2

    .line 77
    .line 78
    :goto_1
    invoke-static {v2}, Lb7/H;->j(Ljava/lang/String;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    const-string v1, "-"

    .line 83
    .line 84
    if-eqz v0, :cond_9

    .line 85
    .line 86
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Type;->LIBRARY_PLAYLISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 87
    .line 88
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_6

    .line 97
    .line 98
    const-string p0, "non_catalog_library_playlists-"

    .line 99
    .line 100
    invoke-virtual {p0, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    return-object p0

    .line 105
    :cond_6
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Type;->LIBRARY_ALBUM:Lcom/apple/android/music/mediaapi/models/Type;

    .line 106
    .line 107
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_7

    .line 116
    .line 117
    const-string p0, "non_catalog_library_albums-"

    .line 118
    .line 119
    invoke-virtual {p0, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    return-object p0

    .line 124
    :cond_7
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Type;->LIBRARY_SONGS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 125
    .line 126
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-virtual {v2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-eqz v0, :cond_8

    .line 135
    .line 136
    const-string p0, "non_catalog_library_songs-"

    .line 137
    .line 138
    invoke-virtual {p0, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    return-object p0

    .line 143
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 144
    .line 145
    .line 146
    move-result p0

    .line 147
    new-instance v0, Ljava/lang/StringBuilder;

    .line 148
    .line 149
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    return-object p0

    .line 166
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 167
    .line 168
    .line 169
    move-result p0

    .line 170
    new-instance v0, Ljava/lang/StringBuilder;

    .line 171
    .line 172
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    return-object p0
.end method

.method public static j(Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Type;->LIBRARY_PLAYLISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    const-string v0, "non_catalog_library_playlists"

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Type;->LIBRARY_ALBUM:Lcom/apple/android/music/mediaapi/models/Type;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    const-string v0, "non_catalog_library_albums"

    .line 39
    .line 40
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_1

    .line 45
    .line 46
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Type;->LIBRARY_SONGS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-nez v0, :cond_1

    .line 57
    .line 58
    const-string v0, "non_catalog_library_songs"

    .line 59
    .line 60
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    if-eqz p0, :cond_0

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    const/4 p0, 0x0

    .line 68
    return p0

    .line 69
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 70
    return p0
.end method

.method public static k(Ljava/lang/String;)Z
    .locals 2

    .line 1
    const-string v0, "non_catalog_library_playlists"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    sget-object v0, Lcom/apple/android/music/mediaapi/models/Type;->LIBRARY_PLAYLISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 p0, 0x0

    .line 37
    return p0

    .line 38
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 39
    return p0
.end method


# virtual methods
.method public final c(Ljava/util/ArrayList;Landroid/os/Bundle;Ljava/util/List;Lgi/c;)Ljava/io/Serializable;
    .locals 6

    .line 1
    instance-of v0, p4, Lb7/C;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lb7/C;

    .line 7
    .line 8
    iget v1, v0, Lb7/C;->h:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/C;->h:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/C;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lb7/C;-><init>(Lb7/H;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Lb7/C;->f:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lb7/C;->h:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lb7/C;->e:Ljava/util/Iterator;

    .line 37
    .line 38
    iget-object p1, v0, Lb7/C;->d:Ljava/util/ArrayList;

    .line 39
    .line 40
    iget-object p2, v0, Lb7/C;->c:Ljava/util/List;

    .line 41
    .line 42
    check-cast p2, Ljava/util/List;

    .line 43
    .line 44
    iget-object p3, v0, Lb7/C;->b:Landroid/os/Bundle;

    .line 45
    .line 46
    iget-object v2, v0, Lb7/C;->a:Lb7/H;

    .line 47
    .line 48
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    move-object v5, v0

    .line 52
    move-object v0, p1

    .line 53
    move-object p1, v2

    .line 54
    move-object v2, v5

    .line 55
    move-object v5, p3

    .line 56
    move-object p3, p2

    .line 57
    move-object p2, v5

    .line 58
    goto :goto_2

    .line 59
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 60
    .line 61
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 62
    .line 63
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p0

    .line 67
    :cond_2
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    new-instance p4, Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-direct {p4}, Ljava/util/ArrayList;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    const-string v2, "iterator(...)"

    .line 80
    .line 81
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    move-object v5, p1

    .line 85
    move-object p1, p0

    .line 86
    move-object p0, v5

    .line 87
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    if-eqz v2, :cond_5

    .line 92
    .line 93
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    const-string v4, "next(...)"

    .line 98
    .line 99
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 103
    .line 104
    iput-object p1, v0, Lb7/C;->a:Lb7/H;

    .line 105
    .line 106
    iput-object p2, v0, Lb7/C;->b:Landroid/os/Bundle;

    .line 107
    .line 108
    move-object v4, p3

    .line 109
    check-cast v4, Ljava/util/List;

    .line 110
    .line 111
    iput-object v4, v0, Lb7/C;->c:Ljava/util/List;

    .line 112
    .line 113
    iput-object p4, v0, Lb7/C;->d:Ljava/util/ArrayList;

    .line 114
    .line 115
    iput-object p0, v0, Lb7/C;->e:Ljava/util/Iterator;

    .line 116
    .line 117
    iput v3, v0, Lb7/C;->h:I

    .line 118
    .line 119
    invoke-virtual {p1, v2, p2, p3, v0}, Lb7/H;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    if-ne v2, v1, :cond_3

    .line 124
    .line 125
    return-object v1

    .line 126
    :cond_3
    move-object v5, v0

    .line 127
    move-object v0, p4

    .line 128
    move-object p4, v2

    .line 129
    move-object v2, v5

    .line 130
    :goto_2
    check-cast p4, Lz3/w;

    .line 131
    .line 132
    if-eqz p4, :cond_4

    .line 133
    .line 134
    invoke-virtual {v0, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    :cond_4
    move-object p4, v0

    .line 138
    move-object v0, v2

    .line 139
    goto :goto_1

    .line 140
    :cond_5
    return-object p4
.end method

.method public final d(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Ljava/util/List;Lgi/c;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    instance-of v4, v2, Lb7/D;

    .line 9
    .line 10
    if-eqz v4, :cond_0

    .line 11
    .line 12
    move-object v4, v2

    .line 13
    check-cast v4, Lb7/D;

    .line 14
    .line 15
    iget v5, v4, Lb7/D;->h:I

    .line 16
    .line 17
    const/high16 v6, -0x80000000

    .line 18
    .line 19
    and-int v7, v5, v6

    .line 20
    .line 21
    if-eqz v7, :cond_0

    .line 22
    .line 23
    sub-int/2addr v5, v6

    .line 24
    iput v5, v4, Lb7/D;->h:I

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v4, Lb7/D;

    .line 28
    .line 29
    invoke-direct {v4, v0, v2}, Lb7/D;-><init>(Lb7/H;Lgi/c;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    iget-object v2, v4, Lb7/D;->f:Ljava/lang/Object;

    .line 33
    .line 34
    sget-object v5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 35
    .line 36
    iget v6, v4, Lb7/D;->h:I

    .line 37
    .line 38
    const/4 v7, 0x0

    .line 39
    const/4 v8, 0x2

    .line 40
    if-eqz v6, :cond_3

    .line 41
    .line 42
    if-eq v6, v3, :cond_2

    .line 43
    .line 44
    if-ne v6, v8, :cond_1

    .line 45
    .line 46
    iget-object v0, v4, Lb7/D;->e:Ljava/lang/String;

    .line 47
    .line 48
    iget-object v1, v4, Lb7/D;->d:Ljava/util/List;

    .line 49
    .line 50
    check-cast v1, Ljava/util/List;

    .line 51
    .line 52
    iget-object v5, v4, Lb7/D;->c:Landroid/os/Bundle;

    .line 53
    .line 54
    iget-object v6, v4, Lb7/D;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 55
    .line 56
    iget-object v4, v4, Lb7/D;->a:Lb7/H;

    .line 57
    .line 58
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    goto/16 :goto_5

    .line 62
    .line 63
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 64
    .line 65
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 66
    .line 67
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw v0

    .line 71
    :cond_2
    iget-object v0, v4, Lb7/D;->e:Ljava/lang/String;

    .line 72
    .line 73
    iget-object v1, v4, Lb7/D;->d:Ljava/util/List;

    .line 74
    .line 75
    check-cast v1, Ljava/util/List;

    .line 76
    .line 77
    iget-object v6, v4, Lb7/D;->c:Landroid/os/Bundle;

    .line 78
    .line 79
    iget-object v9, v4, Lb7/D;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 80
    .line 81
    iget-object v10, v4, Lb7/D;->a:Lb7/H;

    .line 82
    .line 83
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    move-object/from16 v16, v9

    .line 87
    .line 88
    move-object v9, v0

    .line 89
    move-object v0, v10

    .line 90
    move-object v10, v2

    .line 91
    move-object v2, v1

    .line 92
    move-object/from16 v1, v16

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_3
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    if-nez v1, :cond_4

    .line 99
    .line 100
    return-object v7

    .line 101
    :cond_4
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    if-eqz v6, :cond_6

    .line 110
    .line 111
    move-object v9, v6

    .line 112
    check-cast v9, Lcom/apple/android/medialibrary/library/a;

    .line 113
    .line 114
    invoke-virtual {v9}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 115
    .line 116
    .line 117
    move-result v9

    .line 118
    if-eqz v9, :cond_6

    .line 119
    .line 120
    if-eqz v2, :cond_6

    .line 121
    .line 122
    invoke-static {v2}, Lb7/H;->j(Ljava/lang/String;)Z

    .line 123
    .line 124
    .line 125
    move-result v9

    .line 126
    if-eqz v9, :cond_6

    .line 127
    .line 128
    iput-object v0, v4, Lb7/D;->a:Lb7/H;

    .line 129
    .line 130
    iput-object v1, v4, Lb7/D;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 131
    .line 132
    move-object/from16 v9, p2

    .line 133
    .line 134
    iput-object v9, v4, Lb7/D;->c:Landroid/os/Bundle;

    .line 135
    .line 136
    move-object/from16 v10, p3

    .line 137
    .line 138
    check-cast v10, Ljava/util/List;

    .line 139
    .line 140
    iput-object v10, v4, Lb7/D;->d:Ljava/util/List;

    .line 141
    .line 142
    iput-object v2, v4, Lb7/D;->e:Ljava/lang/String;

    .line 143
    .line 144
    iput v3, v4, Lb7/D;->h:I

    .line 145
    .line 146
    invoke-virtual {v0, v6, v1, v4}, Lb7/H;->h(Lcom/apple/android/medialibrary/library/MediaLibrary;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v6

    .line 150
    if-ne v6, v5, :cond_5

    .line 151
    .line 152
    goto :goto_4

    .line 153
    :cond_5
    move-object v10, v6

    .line 154
    move-object v6, v9

    .line 155
    move-object v9, v2

    .line 156
    move-object/from16 v2, p3

    .line 157
    .line 158
    :goto_1
    check-cast v10, Ljava/lang/String;

    .line 159
    .line 160
    if-nez v10, :cond_7

    .line 161
    .line 162
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v10

    .line 166
    goto :goto_2

    .line 167
    :cond_6
    move-object/from16 v9, p2

    .line 168
    .line 169
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v6

    .line 173
    move-object v10, v6

    .line 174
    move-object v6, v9

    .line 175
    move-object v9, v2

    .line 176
    move-object/from16 v2, p3

    .line 177
    .line 178
    :cond_7
    :goto_2
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v11

    .line 182
    iput-object v0, v4, Lb7/D;->a:Lb7/H;

    .line 183
    .line 184
    iput-object v1, v4, Lb7/D;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 185
    .line 186
    iput-object v6, v4, Lb7/D;->c:Landroid/os/Bundle;

    .line 187
    .line 188
    move-object v12, v2

    .line 189
    check-cast v12, Ljava/util/List;

    .line 190
    .line 191
    iput-object v12, v4, Lb7/D;->d:Ljava/util/List;

    .line 192
    .line 193
    iput-object v10, v4, Lb7/D;->e:Ljava/lang/String;

    .line 194
    .line 195
    iput v8, v4, Lb7/D;->h:I

    .line 196
    .line 197
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 198
    .line 199
    .line 200
    invoke-static {v9}, Lb7/H;->k(Ljava/lang/String;)Z

    .line 201
    .line 202
    .line 203
    move-result v8

    .line 204
    if-nez v8, :cond_8

    .line 205
    .line 206
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 207
    .line 208
    goto :goto_3

    .line 209
    :cond_8
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 210
    .line 211
    .line 212
    move-result-object v8

    .line 213
    if-nez v8, :cond_9

    .line 214
    .line 215
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 216
    .line 217
    goto :goto_3

    .line 218
    :cond_9
    sget-object v9, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 219
    .line 220
    invoke-static {v9, v11}, LM6/d;->b(Lcom/apple/android/medialibrary/library/MediaLibrary$e;Ljava/lang/String;)LM6/d;

    .line 221
    .line 222
    .line 223
    move-result-object v9

    .line 224
    check-cast v8, Lcom/apple/android/medialibrary/library/a;

    .line 225
    .line 226
    invoke-virtual {v8, v9, v7}, Lcom/apple/android/medialibrary/library/a;->C(LM6/d;LN6/g;)Lzh/m;

    .line 227
    .line 228
    .line 229
    move-result-object v7

    .line 230
    sget-object v8, Lb7/G;->a:Lb7/G;

    .line 231
    .line 232
    invoke-virtual {v7, v8}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 233
    .line 234
    .line 235
    move-result-object v7

    .line 236
    invoke-static {v7, v4}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v4

    .line 240
    :goto_3
    if-ne v4, v5, :cond_a

    .line 241
    .line 242
    :goto_4
    return-object v5

    .line 243
    :cond_a
    move-object v5, v6

    .line 244
    move-object v6, v1

    .line 245
    move-object v1, v2

    .line 246
    move-object v2, v4

    .line 247
    move-object v4, v0

    .line 248
    move-object v0, v10

    .line 249
    :goto_5
    check-cast v2, Ljava/lang/Boolean;

    .line 250
    .line 251
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 252
    .line 253
    .line 254
    move-result v7

    .line 255
    new-instance v8, Landroid/os/Bundle;

    .line 256
    .line 257
    if-nez v5, :cond_b

    .line 258
    .line 259
    new-instance v5, Landroid/os/Bundle;

    .line 260
    .line 261
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 262
    .line 263
    .line 264
    :cond_b
    invoke-direct {v8, v5}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 265
    .line 266
    .line 267
    const-string v5, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"

    .line 268
    .line 269
    const/4 v9, 0x5

    .line 270
    invoke-virtual {v8, v5, v9}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 271
    .line 272
    .line 273
    new-instance v5, Lz3/y$a;

    .line 274
    .line 275
    invoke-direct {v5}, Lz3/y$a;-><init>()V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v9

    .line 282
    iput-object v9, v5, Lz3/y$a;->a:Ljava/lang/CharSequence;

    .line 283
    .line 284
    iput-object v2, v5, Lz3/y$a;->r:Ljava/lang/Boolean;

    .line 285
    .line 286
    xor-int/lit8 v2, v7, 0x1

    .line 287
    .line 288
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 289
    .line 290
    .line 291
    move-result-object v2

    .line 292
    iput-object v2, v5, Lz3/y$a;->s:Ljava/lang/Boolean;

    .line 293
    .line 294
    if-eqz v7, :cond_c

    .line 295
    .line 296
    const/16 v3, 0x14

    .line 297
    .line 298
    :cond_c
    new-instance v2, Ljava/lang/Integer;

    .line 299
    .line 300
    invoke-direct {v2, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 301
    .line 302
    .line 303
    iput-object v2, v5, Lz3/y$a;->H:Ljava/lang/Integer;

    .line 304
    .line 305
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 306
    .line 307
    .line 308
    const/16 v2, 0x100

    .line 309
    .line 310
    invoke-static {v2, v2, v0}, Lb7/H;->b(IILjava/lang/String;)Landroid/net/Uri;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    iput-object v0, v5, Lz3/y$a;->n:Landroid/net/Uri;

    .line 315
    .line 316
    iput-object v8, v5, Lz3/y$a;->I:Landroid/os/Bundle;

    .line 317
    .line 318
    new-instance v14, Lz3/y;

    .line 319
    .line 320
    invoke-direct {v14, v5}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 321
    .line 322
    .line 323
    new-instance v0, Lz3/w$c$a;

    .line 324
    .line 325
    invoke-direct {v0}, Lz3/w$c$a;-><init>()V

    .line 326
    .line 327
    .line 328
    sget-object v2, LUf/m0;->g:LUf/m0;

    .line 329
    .line 330
    sget-object v2, LUf/E;->b:LUf/E$b;

    .line 331
    .line 332
    sget-object v2, LUf/l0;->e:LUf/l0;

    .line 333
    .line 334
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 335
    .line 336
    sget-object v2, LUf/l0;->e:LUf/l0;

    .line 337
    .line 338
    new-instance v2, Lz3/w$f$a;

    .line 339
    .line 340
    invoke-direct {v2}, Lz3/w$f$a;-><init>()V

    .line 341
    .line 342
    .line 343
    sget-object v15, Lz3/w$h;->d:Lz3/w$h;

    .line 344
    .line 345
    invoke-static {v6}, Lb7/H;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v3

    .line 349
    invoke-static {v3, v1}, Lb7/H;->a(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v10

    .line 353
    new-instance v9, Lz3/w;

    .line 354
    .line 355
    new-instance v11, Lz3/w$d;

    .line 356
    .line 357
    invoke-direct {v11, v0}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 358
    .line 359
    .line 360
    new-instance v13, Lz3/w$f;

    .line 361
    .line 362
    invoke-direct {v13, v2}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 363
    .line 364
    .line 365
    const/4 v12, 0x0

    .line 366
    invoke-direct/range {v9 .. v15}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 367
    .line 368
    .line 369
    return-object v9
.end method

.method public final g(Ljava/lang/String;Lgi/c;)Ljava/io/Serializable;
    .locals 4

    .line 1
    instance-of v0, p2, Lb7/E;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lb7/E;

    .line 7
    .line 8
    iget v1, v0, Lb7/E;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/E;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/E;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lb7/E;-><init>(Lb7/H;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lb7/E;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lb7/E;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lb7/E;->a:Lb7/H;

    .line 37
    .line 38
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    new-instance p2, Ljava/util/LinkedHashMap;

    .line 54
    .line 55
    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object p0, v0, Lb7/E;->a:Lb7/H;

    .line 59
    .line 60
    iput v3, v0, Lb7/E;->d:I

    .line 61
    .line 62
    iget-object v2, p0, Lb7/H;->b:Lw9/a;

    .line 63
    .line 64
    const-string v3, "auto"

    .line 65
    .line 66
    invoke-interface {v2, p1, v3, p2, v0}, Lw9/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    if-ne p2, v1, :cond_3

    .line 71
    .line 72
    return-object v1

    .line 73
    :cond_3
    :goto_1
    check-cast p2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 74
    .line 75
    if-eqz p2, :cond_4

    .line 76
    .line 77
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-eqz p1, :cond_4

    .line 82
    .line 83
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_4
    const/4 p1, 0x0

    .line 91
    :goto_2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    .line 93
    .line 94
    new-instance p0, Ljava/util/ArrayList;

    .line 95
    .line 96
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 97
    .line 98
    .line 99
    if-eqz p1, :cond_6

    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    if-eqz p1, :cond_6

    .line 106
    .line 107
    const-string p2, "tabs"

    .line 108
    .line 109
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 114
    .line 115
    if-eqz p1, :cond_6

    .line 116
    .line 117
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    if-eqz p1, :cond_6

    .line 122
    .line 123
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 128
    .line 129
    if-eqz p1, :cond_6

    .line 130
    .line 131
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    if-eqz p1, :cond_6

    .line 136
    .line 137
    const-string p2, "children"

    .line 138
    .line 139
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 144
    .line 145
    if-eqz p1, :cond_6

    .line 146
    .line 147
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    if-eqz p1, :cond_6

    .line 152
    .line 153
    array-length p2, p1

    .line 154
    const/4 v0, 0x0

    .line 155
    :goto_3
    if-ge v0, p2, :cond_6

    .line 156
    .line 157
    aget-object v1, p1, v0

    .line 158
    .line 159
    instance-of v2, v1, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 160
    .line 161
    if-eqz v2, :cond_5

    .line 162
    .line 163
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    goto :goto_4

    .line 167
    :cond_5
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 168
    .line 169
    const-class v3, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 170
    .line 171
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    invoke-interface {v2}, Lvi/d;->i()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    :goto_4
    add-int/lit8 v0, v0, 0x1

    .line 182
    .line 183
    goto :goto_3

    .line 184
    :cond_6
    return-object p0
.end method

.method public final h(Lcom/apple/android/medialibrary/library/MediaLibrary;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p3, Lb7/F;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lb7/F;

    .line 7
    .line 8
    iget v1, v0, Lb7/F;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/F;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/F;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lb7/F;-><init>(Lb7/H;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lb7/F;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lb7/F;->d:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, Lb7/F;->a:LM6/d;

    .line 37
    .line 38
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 54
    .line 55
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-static {p0, p2}, LM6/d;->b(Lcom/apple/android/medialibrary/library/MediaLibrary$e;Ljava/lang/String;)LM6/d;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-static {p0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-interface {p1, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->q(Ljava/util/List;)Lzh/m;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iput-object p0, v0, Lb7/F;->a:LM6/d;

    .line 72
    .line 73
    iput v2, v0, Lb7/F;->d:I

    .line 74
    .line 75
    invoke-static {p1, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-ne p1, p3, :cond_3

    .line 80
    .line 81
    return-object p3

    .line 82
    :cond_3
    move-object v4, p1

    .line 83
    move-object p1, p0

    .line 84
    move-object p0, v4

    .line 85
    :goto_1
    const-string p2, "toSuspendable(...)"

    .line 86
    .line 87
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    check-cast p0, Lv6/a;

    .line 91
    .line 92
    invoke-virtual {p0, p1}, Lv6/a;->a(LM6/d;)Ljava/util/Vector;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    const-string p1, "artworkForItemInfo(...)"

    .line 97
    .line 98
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    check-cast p0, Lv6/a$a;

    .line 106
    .line 107
    if-eqz p0, :cond_4

    .line 108
    .line 109
    iget-object p0, p0, Lv6/a$a;->b:Ljava/lang/String;

    .line 110
    .line 111
    return-object p0

    .line 112
    :cond_4
    const/4 p0, 0x0

    .line 113
    return-object p0
.end method
