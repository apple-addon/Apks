.class Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PathBaseAudio"
.end annotation


# static fields
.field private static final serialVersionUID:J = -0x29c0b2dd277c9a8fL


# instance fields
.field private aliaName:Ljava/lang/String;

.field private transient audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

.field private audioName:Ljava/lang/String;

.field private cueInfo_LastAudio:Z

.field private cuePath:Ljava/lang/String;

.field private flags:I

.field private index:I

.field private m3uPath:Ljava/lang/String;

.field private origIndex:I

.field private played:Z

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;

.field private uri:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 12
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    .line 14
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->cueInfo_LastAudio:Z

    .line 15
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->uri:Ljava/lang/String;

    .line 16
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->index:I

    .line 17
    iput p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->origIndex:I

    .line 18
    iput p5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->flags:I

    .line 19
    iput-object p6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->cuePath:Ljava/lang/String;

    .line 20
    iput-object p7, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audioName:Ljava/lang/String;

    .line 21
    iput-object p8, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->m3uPath:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 22
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    .line 24
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->cueInfo_LastAudio:Z

    .line 25
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->uri:Ljava/lang/String;

    .line 26
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->index:I

    .line 27
    iput p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->origIndex:I

    .line 28
    iput p5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->flags:I

    .line 29
    iput-object p6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->cuePath:Ljava/lang/String;

    .line 30
    iput-object p7, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audioName:Ljava/lang/String;

    .line 31
    iput-object p8, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->m3uPath:Ljava/lang/String;

    .line 32
    iput-object p9, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->aliaName:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/AudioItem;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    .line 3
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->cueInfo_LastAudio:Z

    .line 4
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->uri:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 6
    iput p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->index:I

    .line 7
    iput p5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->origIndex:I

    .line 8
    iput p6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->flags:I

    .line 9
    iput-object p7, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->cuePath:Ljava/lang/String;

    .line 10
    iput-object p8, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audioName:Ljava/lang/String;

    .line 11
    iput-object p9, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->m3uPath:Ljava/lang/String;

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->index:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$002(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->index:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->origIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$102(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->origIndex:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->flags:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->cuePath:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->flags:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    and-int/lit8 v1, v0, 0x10

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_1
    and-int/lit16 v0, v0, 0x100

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->M3U:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_2
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 25
    .line 26
    return-object v0
.end method

.method public getAudio()Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAudioDirect()Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCuePath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->cuePath:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$2;->$SwitchMap$com$hiby$music$smartplayer$meta$playlist$IPlaylist$PlaylistItemInfo$MetaKey:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    packed-switch p1, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    return-object p1

    .line 14
    :pswitch_0
    const-string p1, "alia_name"

    .line 15
    .line 16
    return-object p1

    .line 17
    :pswitch_1
    const-string p1, "audio_album"

    .line 18
    .line 19
    return-object p1

    .line 20
    :pswitch_2
    const-string p1, "audio_artist"

    .line 21
    .line 22
    return-object p1

    .line 23
    :pswitch_3
    const-string p1, "cover_uri"

    .line 24
    .line 25
    return-object p1

    .line 26
    :pswitch_4
    const-string p1, "m3u_path"

    .line 27
    .line 28
    return-object p1

    .line 29
    :pswitch_5
    const-string p1, "audio_name"

    .line 30
    .line 31
    return-object p1

    .line 32
    :pswitch_6
    const-string p1, "duration"

    .line 33
    .line 34
    return-object p1

    .line 35
    :pswitch_7
    const-string p1, "startLocation"

    .line 36
    .line 37
    return-object p1

    .line 38
    :pswitch_8
    const-string p1, "audio_path"

    .line 39
    .line 40
    return-object p1

    .line 41
    :pswitch_9
    const-string p1, "iso_path"

    .line 42
    .line 43
    return-object p1

    .line 44
    :pswitch_a
    const-string p1, "cue_path"

    .line 45
    .line 46
    return-object p1

    .line 47
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public getM3uPath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->m3uPath:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$2;->$SwitchMap$com$hiby$music$smartplayer$meta$playlist$IPlaylist$PlaylistItemInfo$MetaKey:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v0, p1

    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/4 v1, 0x0

    packed-switch p1, :pswitch_data_0

    return-object v1

    .line 3
    :pswitch_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    if-eqz p1, :cond_0

    .line 4
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    return-object p1

    .line 5
    :cond_0
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    if-eqz p1, :cond_1

    .line 6
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    return-object p1

    .line 7
    :cond_1
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->aliaName:Ljava/lang/String;

    return-object p1

    .line 8
    :pswitch_3
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "audio-meta-file://"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->uri:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 9
    :pswitch_4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->m3uPath:Ljava/lang/String;

    return-object p1

    .line 10
    :pswitch_5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audioName:Ljava/lang/String;

    return-object p1

    .line 11
    :pswitch_6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    if-eqz p1, :cond_2

    .line 12
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :cond_2
    return-object v0

    .line 13
    :pswitch_7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    if-eqz p1, :cond_3

    .line 14
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :cond_3
    return-object v0

    .line 15
    :pswitch_8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->uri:Ljava/lang/String;

    return-object p1

    .line 16
    :pswitch_9
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->flags:I

    and-int/lit8 p1, p1, 0x10

    if-eqz p1, :cond_4

    .line 17
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->uri:Ljava/lang/String;

    return-object p1

    :cond_4
    return-object v1

    .line 18
    :pswitch_a
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->flags:I

    and-int/lit8 p1, p1, 0x1

    if-eqz p1, :cond_5

    .line 19
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->cuePath:Ljava/lang/String;

    return-object p1

    :cond_5
    return-object v1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_1
        :pswitch_2
    .end packed-switch
.end method

.method public getMeta(Ljava/lang/String;)Ljava/lang/Object;
    .locals 3

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return-object v0

    .line 20
    :cond_0
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->CUE_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->flags:I

    and-int/lit8 v1, v1, 0x1

    if-eqz v1, :cond_1

    .line 21
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->cuePath:Ljava/lang/String;

    return-object p1

    .line 22
    :cond_1
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->ISO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->flags:I

    and-int/lit8 v1, v1, 0x10

    if-eqz v1, :cond_2

    .line 23
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->uri:Ljava/lang/String;

    return-object p1

    .line 24
    :cond_2
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    .line 25
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->uri:Ljava/lang/String;

    return-object p1

    .line 26
    :cond_3
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->START_LOCATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_5

    .line 27
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    if-eqz p1, :cond_4

    .line 28
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 29
    :cond_4
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 30
    :cond_5
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->DURATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    .line 31
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    if-eqz p1, :cond_6

    .line 32
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 33
    :cond_6
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 34
    :cond_7
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_NAME:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_8

    .line 35
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audioName:Ljava/lang/String;

    return-object p1

    .line 36
    :cond_8
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->M3U_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_9

    .line 37
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->m3uPath:Ljava/lang/String;

    return-object p1

    .line 38
    :cond_9
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->COVER_URI:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a

    .line 39
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "audio-meta-file://"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->uri:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 40
    :cond_a
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ARTIST:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_b

    .line 41
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    if-eqz p1, :cond_d

    .line 42
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    return-object p1

    .line 43
    :cond_b
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ALBUM:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_c

    .line 44
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    if-eqz p1, :cond_d

    .line 45
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    return-object p1

    .line 46
    :cond_c
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->ALIA_NAME:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_d

    .line 47
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->aliaName:Ljava/lang/String;

    return-object p1

    :cond_d
    return-object v0
.end method

.method public getOriginalFile()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->uri:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public index()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->index:I

    .line 2
    .line 3
    return v0
.end method

.method public isPlayed()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->played:Z

    .line 2
    .line 3
    return v0
.end method

.method public origIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->origIndex:I

    .line 2
    .line 3
    return v0
.end method

.method public setAudio(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 6

    .line 1
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audioName:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->flags:I

    .line 13
    .line 14
    and-int/lit8 v1, v1, 0x1

    .line 15
    .line 16
    if-eqz v1, :cond_2

    .line 17
    .line 18
    iget-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J

    .line 19
    .line 20
    const-wide/16 v3, 0x0

    .line 21
    .line 22
    cmp-long v5, v1, v3

    .line 23
    .line 24
    if-eqz v5, :cond_1

    .line 25
    .line 26
    iget-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    .line 27
    .line 28
    cmp-long v5, v1, v3

    .line 29
    .line 30
    if-eqz v5, :cond_1

    .line 31
    .line 32
    iget v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    .line 33
    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    iget v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->channel:I

    .line 37
    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    :cond_1
    iget-wide v1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J

    .line 41
    .line 42
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J

    .line 43
    .line 44
    iget-wide v1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    .line 45
    .line 46
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    .line 47
    .line 48
    iget v1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    .line 49
    .line 50
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    .line 51
    .line 52
    iget v1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->channel:I

    .line 53
    .line 54
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->channel:I

    .line 55
    .line 56
    iget v1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->quality:I

    .line 57
    .line 58
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->quality:I

    .line 59
    .line 60
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->style:Ljava/lang/String;

    .line 61
    .line 62
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->style:Ljava/lang/String;

    .line 63
    .line 64
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->year:Ljava/lang/String;

    .line 65
    .line 66
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->year:Ljava/lang/String;

    .line 67
    .line 68
    iget-boolean v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->cueInfo_LastAudio:Z

    .line 69
    .line 70
    if-eqz v1, :cond_2

    .line 71
    .line 72
    if-eqz v0, :cond_2

    .line 73
    .line 74
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 75
    .line 76
    iget v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    .line 77
    .line 78
    sub-int/2addr p1, v1

    .line 79
    iput p1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 80
    .line 81
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 82
    .line 83
    if-eqz p1, :cond_4

    .line 84
    .line 85
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 86
    .line 87
    if-eqz p1, :cond_4

    .line 88
    .line 89
    const-string v0, "http"

    .line 90
    .line 91
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-nez p1, :cond_3

    .line 96
    .line 97
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 98
    .line 99
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 100
    .line 101
    const-string v0, "smb"

    .line 102
    .line 103
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    if-eqz p1, :cond_4

    .line 108
    .line 109
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 110
    .line 111
    new-instance v0, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    .line 115
    .line 116
    const-string v1, "[common]"

    .line 117
    .line 118
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 122
    .line 123
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    iput-object v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 133
    .line 134
    :cond_4
    return-void
.end method

.method public setCueInfo(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->cueInfo_LastAudio:Z

    .line 2
    .line 3
    return-void
.end method

.method public setCuePath(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->cuePath:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setM3uPath(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->m3uPath:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPlayed(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->played:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->played:Z

    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;

    .line 9
    .line 10
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPlayedAudioCount:I

    .line 11
    .line 12
    add-int/lit8 v0, v0, 0x1

    .line 13
    .line 14
    iput v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPlayedAudioCount:I

    .line 15
    .line 16
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "PathBasePlaylist : \n"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v2, "    uri = "

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->uri:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v2, "\n"

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    new-instance v1, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    .line 42
    .line 43
    const-string v3, "    index = "

    .line 44
    .line 45
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->index:I

    .line 49
    .line 50
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    new-instance v1, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 66
    .line 67
    .line 68
    const-string v3, "    origIndex = "

    .line 69
    .line 70
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    iget v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->origIndex:I

    .line 74
    .line 75
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    new-instance v1, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    .line 93
    const-string v3, "    length = "

    .line 94
    .line 95
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 99
    .line 100
    const-string v4, "null"

    .line 101
    .line 102
    if-nez v3, :cond_0

    .line 103
    .line 104
    move-object v3, v4

    .line 105
    goto :goto_0

    .line 106
    :cond_0
    iget v3, v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 107
    .line 108
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    :goto_0
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    new-instance v1, Ljava/lang/StringBuilder;

    .line 126
    .line 127
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 128
    .line 129
    .line 130
    const-string v3, "    size = "

    .line 131
    .line 132
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 136
    .line 137
    if-nez v3, :cond_1

    .line 138
    .line 139
    move-object v3, v4

    .line 140
    goto :goto_1

    .line 141
    :cond_1
    iget-wide v5, v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;->size:J

    .line 142
    .line 143
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    :goto_1
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    new-instance v1, Ljava/lang/StringBuilder;

    .line 161
    .line 162
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 163
    .line 164
    .line 165
    const-string v3, "    bitrate = "

    .line 166
    .line 167
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$PathBaseAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 171
    .line 172
    if-nez v3, :cond_2

    .line 173
    .line 174
    goto :goto_2

    .line 175
    :cond_2
    iget-wide v3, v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J

    .line 176
    .line 177
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    :goto_2
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    return-object v0
.end method
