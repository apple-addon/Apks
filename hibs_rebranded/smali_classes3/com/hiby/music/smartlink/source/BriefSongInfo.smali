.class public Lcom/hiby/music/smartlink/source/BriefSongInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private artist:Ljava/lang/String;

.field private duration:J

.field private index:I

.field private quality:I

.field private sampleBits:I

.field private sampleRate:J

.field private songName:Ljava/lang/String;

.field private uuid:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;JI)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->index:I

    .line 4
    iput-object p2, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->songName:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->artist:Ljava/lang/String;

    .line 6
    iput-wide p4, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->duration:J

    .line 7
    iput p6, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->quality:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IJI)V
    .locals 0

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->uuid:Ljava/lang/String;

    .line 10
    iput p2, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->index:I

    .line 11
    iput-object p3, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->songName:Ljava/lang/String;

    .line 12
    iput-object p4, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->artist:Ljava/lang/String;

    .line 13
    iput p5, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->quality:I

    .line 14
    iput-wide p6, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->sampleRate:J

    .line 15
    iput p8, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->sampleBits:I

    return-void
.end method


# virtual methods
.method public getArtist()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->artist:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDuration()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->duration:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->index:I

    .line 2
    .line 3
    return v0
.end method

.method public getQuality()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->quality:I

    .line 2
    .line 3
    return v0
.end method

.method public getSampleBits()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->sampleBits:I

    .line 2
    .line 3
    return v0
.end method

.method public getSampleRate()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->sampleRate:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getSongName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->songName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUuid()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->uuid:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setArtist(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->artist:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDuration(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->duration:J

    .line 2
    .line 3
    return-void
.end method

.method public setIndex(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->index:I

    .line 2
    .line 3
    return-void
.end method

.method public setQuality(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->quality:I

    .line 2
    .line 3
    return-void
.end method

.method public setSampleBits(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->sampleBits:I

    .line 2
    .line 3
    return-void
.end method

.method public setSampleRate(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->sampleRate:J

    .line 2
    .line 3
    return-void
.end method

.method public setSongName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->songName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUuid(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/BriefSongInfo;->uuid:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
