.class Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Parser"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser$ParserCallback;
    }
.end annotation


# instance fields
.field final STATE_INIT:I

.field final STATE_PRASE_CONTENT:I

.field final STATE_PRASE_ENCRYPTION:I

.field final STATE_PRASE_PROJECT:I

.field final STATE_PRASE_PROTOCOL:I

.field state:I

.field uri:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser;->STATE_INIT:I

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser;->STATE_PRASE_PROTOCOL:I

    .line 9
    .line 10
    const/4 v1, 0x3

    .line 11
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser;->STATE_PRASE_PROJECT:I

    .line 12
    .line 13
    const/4 v1, 0x4

    .line 14
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser;->STATE_PRASE_ENCRYPTION:I

    .line 15
    .line 16
    const/4 v1, 0x5

    .line 17
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser;->STATE_PRASE_CONTENT:I

    .line 18
    .line 19
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser;->state:I

    .line 20
    .line 21
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser;->uri:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public parse(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser$ParserCallback;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser;->uri:Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->getUri()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    :goto_0
    if-ge v2, v1, :cond_6

    .line 15
    .line 16
    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    iget v6, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser;->state:I

    .line 21
    .line 22
    const/4 v7, 0x2

    .line 23
    const/4 v8, 0x1

    .line 24
    if-eq v6, v8, :cond_4

    .line 25
    .line 26
    const/4 v9, 0x3

    .line 27
    const/16 v10, 0x3a

    .line 28
    .line 29
    if-eq v6, v7, :cond_2

    .line 30
    .line 31
    const/4 v7, 0x4

    .line 32
    if-eq v6, v9, :cond_1

    .line 33
    .line 34
    if-eq v6, v7, :cond_0

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_0
    if-ne v5, v10, :cond_5

    .line 38
    .line 39
    invoke-virtual {v0, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-interface {p1, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser$ParserCallback;->onEncryptMethod(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    add-int/lit8 v3, v2, 0x1

    .line 47
    .line 48
    const/4 v5, 0x5

    .line 49
    iput v5, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser;->state:I

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    if-ne v5, v10, :cond_5

    .line 53
    .line 54
    invoke-virtual {v0, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-interface {p1, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser$ParserCallback;->onProject(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    add-int/lit8 v3, v2, 0x1

    .line 62
    .line 63
    iput v7, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser;->state:I

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    if-ne v5, v10, :cond_3

    .line 67
    .line 68
    const/4 v4, 0x1

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    const/16 v6, 0x3f

    .line 71
    .line 72
    if-ne v5, v6, :cond_5

    .line 73
    .line 74
    if-eqz v4, :cond_5

    .line 75
    .line 76
    add-int/lit8 v5, v2, -0x1

    .line 77
    .line 78
    invoke-virtual {v0, v3, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-interface {p1, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser$ParserCallback;->onProtocol(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    add-int/lit8 v3, v2, 0x1

    .line 86
    .line 87
    iput v9, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser;->state:I

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_4
    iput v7, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser;->state:I

    .line 91
    .line 92
    :cond_5
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_6
    invoke-virtual {v0, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Parser$ParserCallback;->onContent(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    return-void
.end method
