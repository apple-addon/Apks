.class Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ContentParser"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser$ParserCallback;
    }
.end annotation


# instance fields
.field final STATE_INIT:I

.field final STATE_PRASE_ARGS:I

.field final STATE_PRASE_SOURCE:I

.field content:Ljava/lang/String;

.field state:I


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser;->STATE_INIT:I

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser;->STATE_PRASE_SOURCE:I

    .line 9
    .line 10
    const/4 v1, 0x3

    .line 11
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser;->STATE_PRASE_ARGS:I

    .line 12
    .line 13
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser;->state:I

    .line 14
    .line 15
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser;->content:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public parse(Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser$ParserCallback;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser;->content:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v1, v0, :cond_4

    .line 10
    .line 11
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser;->content:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v3, v1}, Ljava/lang/String;->charAt(I)C

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    iget v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser;->state:I

    .line 18
    .line 19
    const/4 v5, 0x2

    .line 20
    const/4 v6, 0x1

    .line 21
    if-eq v4, v6, :cond_2

    .line 22
    .line 23
    const/16 v6, 0x2c

    .line 24
    .line 25
    const/4 v7, 0x3

    .line 26
    if-eq v4, v5, :cond_1

    .line 27
    .line 28
    if-eq v4, v7, :cond_0

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    if-ne v3, v6, :cond_3

    .line 32
    .line 33
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser;->content:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v3, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-interface {p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser$ParserCallback;->onArg(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    add-int/lit8 v2, v1, 0x1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    if-ne v3, v6, :cond_3

    .line 46
    .line 47
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser;->content:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {v3, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-interface {p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser$ParserCallback;->onSource(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    add-int/lit8 v2, v1, 0x1

    .line 57
    .line 58
    iput v7, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser;->state:I

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    iput v5, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser;->state:I

    .line 62
    .line 63
    :cond_3
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser;->content:Ljava/lang/String;

    .line 67
    .line 68
    invoke-virtual {v0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI$Project$Alpha$ContentParser$ParserCallback;->onArg(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    return-void
.end method
