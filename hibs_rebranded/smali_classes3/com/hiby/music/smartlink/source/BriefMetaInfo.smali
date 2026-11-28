.class public Lcom/hiby/music/smartlink/source/BriefMetaInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private Album:Ljava/lang/String;

.field private Artist:Ljava/lang/String;

.field private BitRate:J

.field private Channels:I

.field private Duration:J

.field private FilePath:Ljava/lang/String;

.field private FileSize:J

.field private Note:Ljava/lang/String;

.field private Quality:I

.field private SampleBits:I

.field private SampleRate:J

.field private SongFormat:I

.field private SongName:Ljava/lang/String;

.field private Style:Ljava/lang/String;

.field private Year:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    const-string v0, ""

    iput-object v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->SongName:Ljava/lang/String;

    .line 3
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Artist:Ljava/lang/String;

    .line 4
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Album:Ljava/lang/String;

    .line 5
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Year:Ljava/lang/String;

    .line 6
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Style:Ljava/lang/String;

    .line 7
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->FilePath:Ljava/lang/String;

    .line 8
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Note:Ljava/lang/String;

    const-wide/16 v0, 0x0

    .line 9
    iput-wide v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Duration:J

    .line 10
    iput-wide v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->FileSize:J

    .line 11
    iput-wide v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->BitRate:J

    .line 12
    iput-wide v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->SampleRate:J

    const/4 v0, 0x0

    .line 13
    iput v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->SampleBits:I

    .line 14
    iput v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Channels:I

    .line 15
    iput v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->SongFormat:I

    .line 16
    iput v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Quality:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJJIILjava/lang/String;Ljava/lang/String;II)V
    .locals 3

    move-object v0, p0

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    move-object v1, p1

    .line 18
    iput-object v1, v0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->SongName:Ljava/lang/String;

    move-object v1, p2

    .line 19
    iput-object v1, v0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Artist:Ljava/lang/String;

    move-object v1, p3

    .line 20
    iput-object v1, v0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Album:Ljava/lang/String;

    move-object v1, p4

    .line 21
    iput-object v1, v0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Year:Ljava/lang/String;

    move-object v1, p5

    .line 22
    iput-object v1, v0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Style:Ljava/lang/String;

    move-wide v1, p6

    .line 23
    iput-wide v1, v0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Duration:J

    move-wide v1, p8

    .line 24
    iput-wide v1, v0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->FileSize:J

    move-wide v1, p10

    .line 25
    iput-wide v1, v0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->BitRate:J

    move-wide v1, p12

    .line 26
    iput-wide v1, v0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->SampleRate:J

    move/from16 v1, p14

    .line 27
    iput v1, v0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->SampleBits:I

    move/from16 v1, p15

    .line 28
    iput v1, v0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Channels:I

    move-object/from16 v1, p16

    .line 29
    iput-object v1, v0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->FilePath:Ljava/lang/String;

    move-object/from16 v1, p17

    .line 30
    iput-object v1, v0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Note:Ljava/lang/String;

    move/from16 v1, p18

    .line 31
    iput v1, v0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->SongFormat:I

    move/from16 v1, p19

    .line 32
    iput v1, v0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Quality:I

    return-void
.end method


# virtual methods
.method public getAlbum()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Album:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getArtist()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Artist:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBitRate()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->BitRate:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getChannels()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Channels:I

    .line 2
    .line 3
    return v0
.end method

.method public getDuration()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Duration:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getFilePath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->FilePath:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFileSize()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->FileSize:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getNote()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Note:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getQuality()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Quality:I

    .line 2
    .line 3
    return v0
.end method

.method public getSampleBits()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->SampleBits:I

    .line 2
    .line 3
    return v0
.end method

.method public getSampleRate()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->SampleRate:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSongFormat()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->SongFormat:I

    .line 2
    .line 3
    return v0
.end method

.method public getSongName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->SongName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStyle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Style:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getYear()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Year:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public reset()V
    .locals 3

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->SongName:Ljava/lang/String;

    .line 4
    .line 5
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Artist:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Album:Ljava/lang/String;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Year:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Style:Ljava/lang/String;

    .line 12
    .line 13
    const-wide/16 v1, 0x0

    .line 14
    .line 15
    iput-wide v1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Duration:J

    .line 16
    .line 17
    iput-wide v1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->FileSize:J

    .line 18
    .line 19
    iput-wide v1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->BitRate:J

    .line 20
    .line 21
    iput-wide v1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->SampleRate:J

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    iput v1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->SampleBits:I

    .line 25
    .line 26
    iput v1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Channels:I

    .line 27
    .line 28
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->FilePath:Ljava/lang/String;

    .line 29
    .line 30
    iput-object v0, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Note:Ljava/lang/String;

    .line 31
    .line 32
    iput v1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->SongFormat:I

    .line 33
    .line 34
    iput v1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Quality:I

    .line 35
    .line 36
    return-void
.end method

.method public setAlbum(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Album:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setArtist(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Artist:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setBitRate(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->BitRate:J

    .line 2
    .line 3
    return-void
.end method

.method public setChannels(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Channels:I

    .line 2
    .line 3
    return-void
.end method

.method public setDuration(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Duration:J

    .line 2
    .line 3
    return-void
.end method

.method public setFilePath(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->FilePath:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setFileSize(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->FileSize:J

    .line 2
    .line 3
    return-void
.end method

.method public setNote(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Note:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setQuality(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Quality:I

    .line 2
    .line 3
    return-void
.end method

.method public setSampleBits(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->SampleBits:I

    .line 2
    .line 3
    return-void
.end method

.method public setSampleRate(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->SampleRate:J

    .line 2
    .line 3
    return-void
.end method

.method public setSongName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->SongName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSongformat(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->SongFormat:I

    .line 2
    .line 3
    return-void
.end method

.method public setStyle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Style:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setYear(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->Year:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
