.class public Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private content:Lorg/teleal/cling/support/model/DIDLObject;

.field private embeddedCueString:Ljava/lang/String;

.field public id:Ljava/lang/String;

.field private isContainer:Z

.field private parentItem:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

.field private service:Lorg/teleal/cling/model/meta/Service;


# direct methods
.method public constructor <init>(Lorg/teleal/cling/support/model/container/Container;Lorg/teleal/cling/model/meta/Service;Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->service:Lorg/teleal/cling/model/meta/Service;

    .line 3
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->content:Lorg/teleal/cling/support/model/DIDLObject;

    .line 4
    invoke-virtual {p1}, Lorg/teleal/cling/support/model/DIDLObject;->getId()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->id:Ljava/lang/String;

    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->isContainer:Z

    .line 6
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->parentItem:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    return-void
.end method

.method public constructor <init>(Lorg/teleal/cling/support/model/item/Item;Lorg/teleal/cling/model/meta/Service;Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;)V
    .locals 0

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->service:Lorg/teleal/cling/model/meta/Service;

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->content:Lorg/teleal/cling/support/model/DIDLObject;

    .line 10
    invoke-virtual {p1}, Lorg/teleal/cling/support/model/DIDLObject;->getId()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->id:Ljava/lang/String;

    const/4 p1, 0x0

    .line 11
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->isContainer:Z

    .line 12
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->parentItem:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-eq v2, v3, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->id:Ljava/lang/String;

    .line 22
    .line 23
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->id:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-nez p1, :cond_2

    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    return v0

    .line 33
    :cond_3
    :goto_0
    return v1
.end method

.method public fileUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->content:Lorg/teleal/cling/support/model/DIDLObject;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/teleal/cling/support/model/DIDLObject;->getFirstResource()Lorg/teleal/cling/support/model/Res;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lorg/teleal/cling/support/model/Res;->getValue()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string v0, "null"

    .line 15
    .line 16
    :goto_0
    return-object v0
.end method

.method public getContainer()Lorg/teleal/cling/support/model/container/Container;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->isContainer:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->content:Lorg/teleal/cling/support/model/DIDLObject;

    .line 6
    .line 7
    check-cast v0, Lorg/teleal/cling/support/model/container/Container;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method

.method public getEmbeddedCueString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->embeddedCueString:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getItem()Lorg/teleal/cling/support/model/item/Item;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->isContainer:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->content:Lorg/teleal/cling/support/model/DIDLObject;

    .line 8
    .line 9
    check-cast v0, Lorg/teleal/cling/support/model/item/Item;

    .line 10
    .line 11
    return-object v0
.end method

.method public getParentItem()Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->parentItem:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 2
    .line 3
    return-object v0
.end method

.method public getService()Lorg/teleal/cling/model/meta/Service;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->service:Lorg/teleal/cling/model/meta/Service;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->content:Lorg/teleal/cling/support/model/DIDLObject;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/teleal/cling/support/model/DIDLObject;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isDir()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->isContainer:Z

    .line 2
    .line 3
    return v0
.end method

.method public name()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->content:Lorg/teleal/cling/support/model/DIDLObject;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/teleal/cling/support/model/DIDLObject;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-boolean v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->isContainer:Z

    .line 8
    .line 9
    if-nez v1, :cond_3

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->content:Lorg/teleal/cling/support/model/DIDLObject;

    .line 12
    .line 13
    invoke-virtual {v1}, Lorg/teleal/cling/support/model/DIDLObject;->getFirstResource()Lorg/teleal/cling/support/model/Res;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_3

    .line 18
    .line 19
    invoke-static {}, Landroid/webkit/MimeTypeMap;->getSingleton()Landroid/webkit/MimeTypeMap;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1}, Lorg/teleal/cling/support/model/Res;->getProtocolInfo()Lorg/teleal/cling/support/model/ProtocolInfo;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v3}, Lorg/teleal/cling/support/model/ProtocolInfo;->getContentFormat()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v2, v3}, Landroid/webkit/MimeTypeMap;->getExtensionFromMimeType(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_0

    .line 40
    .line 41
    invoke-virtual {v1}, Lorg/teleal/cling/support/model/Res;->getProtocolInfo()Lorg/teleal/cling/support/model/ProtocolInfo;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v2}, Lorg/teleal/cling/support/model/ProtocolInfo;->getContentFormat()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v1}, Lorg/teleal/cling/support/model/Res;->getProtocolInfo()Lorg/teleal/cling/support/model/ProtocolInfo;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v3}, Lorg/teleal/cling/support/model/ProtocolInfo;->getAdditionalInfo()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/RecorderL;->getExtensionForMineType(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    :cond_0
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-nez v3, :cond_1

    .line 66
    .line 67
    const-string v3, "unknown"

    .line 68
    .line 69
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_2

    .line 74
    .line 75
    :cond_1
    invoke-virtual {v1}, Lorg/teleal/cling/support/model/Res;->getValue()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    :cond_2
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-nez v1, :cond_3

    .line 88
    .line 89
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/RecorderL;->isSupportExtension(Ljava/lang/String;)Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-nez v1, :cond_3

    .line 98
    .line 99
    new-instance v1, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    const-string v0, "."

    .line 108
    .line 109
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    :cond_3
    return-object v0
.end method

.method public path()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->parentItem:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 2
    .line 3
    const-string v1, "/"

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->name()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    return-object v0

    .line 27
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->parentItem:Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;

    .line 33
    .line 34
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->path()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->name()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    return-object v0
.end method

.method public setEmbeddedCueString(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->embeddedCueString:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaItem;->content:Lorg/teleal/cling/support/model/DIDLObject;

    .line 2
    .line 3
    invoke-virtual {v0}, Lorg/teleal/cling/support/model/DIDLObject;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
