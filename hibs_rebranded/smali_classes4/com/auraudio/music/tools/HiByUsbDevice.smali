.class public Lcom/auraudio/music/tools/HiByUsbDevice;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private describes:Ljava/lang/String;

.field private name:Ljava/lang/String;

.field private pid:I

.field private upload:Z

.field private userName:Ljava/lang/String;

.field private versionName:Ljava/lang/String;

.field private vid:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-eq v1, v2, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    check-cast p1, Lcom/auraudio/music/tools/HiByUsbDevice;

    .line 16
    .line 17
    iget v1, p0, Lcom/auraudio/music/tools/HiByUsbDevice;->vid:I

    .line 18
    .line 19
    iget v2, p1, Lcom/auraudio/music/tools/HiByUsbDevice;->vid:I

    .line 20
    .line 21
    if-ne v1, v2, :cond_1

    .line 22
    .line 23
    iget v1, p0, Lcom/auraudio/music/tools/HiByUsbDevice;->pid:I

    .line 24
    .line 25
    iget v2, p1, Lcom/auraudio/music/tools/HiByUsbDevice;->pid:I

    .line 26
    .line 27
    if-ne v1, v2, :cond_1

    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByUsbDevice;->name:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v2, p1, Lcom/auraudio/music/tools/HiByUsbDevice;->name:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {v1, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    iget-object v1, p0, Lcom/auraudio/music/tools/HiByUsbDevice;->versionName:Ljava/lang/String;

    .line 40
    .line 41
    iget-object p1, p1, Lcom/auraudio/music/tools/HiByUsbDevice;->versionName:Ljava/lang/String;

    .line 42
    .line 43
    invoke-static {v1, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/auraudio/music/tools/HiByUsbDevice;->isUpload()Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_1

    .line 54
    .line 55
    const/4 v0, 0x1

    .line 56
    :cond_1
    :goto_0
    return v0
.end method

.method public getDescribes()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByUsbDevice;->describes:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByUsbDevice;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPid()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/HiByUsbDevice;->pid:I

    .line 2
    .line 3
    return v0
.end method

.method public getUserName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByUsbDevice;->userName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVersionName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HiByUsbDevice;->versionName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVid()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/HiByUsbDevice;->vid:I

    .line 2
    .line 3
    return v0
.end method

.method public isUpload()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/HiByUsbDevice;->upload:Z

    .line 2
    .line 3
    return v0
.end method

.method public setDescribes(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HiByUsbDevice;->describes:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HiByUsbDevice;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPid(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/tools/HiByUsbDevice;->pid:I

    .line 2
    .line 3
    return-void
.end method

.method public setUpload(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/HiByUsbDevice;->upload:Z

    .line 2
    .line 3
    return-void
.end method

.method public setUserName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HiByUsbDevice;->userName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setVersionName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HiByUsbDevice;->versionName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setVid(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/tools/HiByUsbDevice;->vid:I

    .line 2
    .line 3
    return-void
.end method
