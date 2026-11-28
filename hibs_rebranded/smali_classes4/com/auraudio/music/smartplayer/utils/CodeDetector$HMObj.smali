.class Lcom/auraudio/music/smartplayer/utils/CodeDetector$HMObj;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/utils/CodeDetector;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "HMObj"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lcom/auraudio/music/smartplayer/utils/CodeDetector$HMObj;",
        ">;"
    }
.end annotation


# instance fields
.field strKey:Ljava/lang/String;

.field value:D


# direct methods
.method public constructor <init>(Ljava/lang/String;D)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/CodeDetector$HMObj;->strKey:Ljava/lang/String;

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/auraudio/music/smartplayer/utils/CodeDetector$HMObj;->value:D

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public compareTo(Lcom/auraudio/music/smartplayer/utils/CodeDetector$HMObj;)I
    .locals 5

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/utils/CodeDetector$HMObj;->getValue()D

    move-result-wide v0

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/utils/CodeDetector$HMObj;->getValue()D

    move-result-wide v2

    cmpl-double v4, v0, v2

    if-nez v4, :cond_0

    const/4 p1, 0x0

    return p1

    .line 3
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/utils/CodeDetector$HMObj;->getValue()D

    move-result-wide v0

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/utils/CodeDetector$HMObj;->getValue()D

    move-result-wide v2

    cmpl-double p1, v0, v2

    if-lez p1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, -0x1

    return p1
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/utils/CodeDetector$HMObj;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/utils/CodeDetector$HMObj;->compareTo(Lcom/auraudio/music/smartplayer/utils/CodeDetector$HMObj;)I

    move-result p1

    return p1
.end method

.method public getStrKey()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/CodeDetector$HMObj;->strKey:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getValue()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/utils/CodeDetector$HMObj;->value:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public setStrKey(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/CodeDetector$HMObj;->strKey:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setValue(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/utils/CodeDetector$HMObj;->value:D

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/utils/CodeDetector$HMObj;->strKey:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, "####"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-wide v1, p0, Lcom/auraudio/music/smartplayer/utils/CodeDetector$HMObj;->value:D

    .line 17
    .line 18
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method
