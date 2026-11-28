.class Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$ErrListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/o$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ErrListener"
.end annotation


# instance fields
.field private isExectOnError:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$ErrListener;->isExectOnError:Z

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onErrorResponse(LG2/t;)V
    .locals 3

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Exception connect to Advertisement server : "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$202(Z)Z

    .line 29
    .line 30
    .line 31
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$1300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementAsyncInterface;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$ErrListener;->isExectOnError:Z

    .line 38
    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$1300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementAsyncInterface;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementAsyncInterface;->onError()V

    .line 46
    .line 47
    .line 48
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$1100()Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-eqz p1, :cond_1

    .line 59
    .line 60
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;->getImageError()V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-eqz p1, :cond_2

    .line 73
    .line 74
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils;->access$300()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$RequestAdvertisementInterface;->onError()V

    .line 79
    .line 80
    .line 81
    :cond_2
    :goto_0
    return-void
.end method
