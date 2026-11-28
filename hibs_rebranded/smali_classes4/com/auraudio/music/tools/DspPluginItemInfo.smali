.class public Lcom/auraudio/music/tools/DspPluginItemInfo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln4/f;
.implements Ln4/g;


# instance fields
.field private channelType:Ljava/lang/String;

.field private cpuBit:Ljava/lang/String;

.field private create_time:J

.field private describes:Ljava/lang/String;

.field private id:Ljava/lang/String;

.field private isCanChangeRecycler:Z

.field private isCanDrag:Z

.field private isCanMove:Z

.field private isCanReDrag:Z

.field private isCanSlideRemove:Z

.field private isFromLocalCopy:Z

.field private language:Ljava/lang/String;

.field private md5_code:Ljava/lang/String;

.field private plugin_name:Ljava/lang/String;

.field private real_name:Ljava/lang/String;

.field private show_name:Ljava/lang/String;

.field private sort:Ljava/lang/String;

.field private status:Ljava/lang/String;

.field private update_time:J

.field private url:Ljava/lang/String;

.field private version_number:Ljava/lang/String;

.field private visibility:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanChangeRecycler:Z

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput-boolean v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanSlideRemove:Z

    .line 9
    .line 10
    iput-boolean v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanDrag:Z

    .line 11
    .line 12
    iput-boolean v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanReDrag:Z

    .line 13
    .line 14
    iput-boolean v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanMove:Z

    .line 15
    .line 16
    iput v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->visibility:I

    .line 17
    .line 18
    iput-boolean v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isFromLocalCopy:Z

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public cloneInfo()Lcom/auraudio/music/tools/DspPluginItemInfo;
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/tools/DspPluginItemInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->id:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v1, v0, Lcom/auraudio/music/tools/DspPluginItemInfo;->id:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->sort:Ljava/lang/String;

    .line 11
    .line 12
    iput-object v1, v0, Lcom/auraudio/music/tools/DspPluginItemInfo;->sort:Ljava/lang/String;

    .line 13
    .line 14
    iget-wide v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->update_time:J

    .line 15
    .line 16
    iput-wide v1, v0, Lcom/auraudio/music/tools/DspPluginItemInfo;->update_time:J

    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->status:Ljava/lang/String;

    .line 19
    .line 20
    iput-object v1, v0, Lcom/auraudio/music/tools/DspPluginItemInfo;->status:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->real_name:Ljava/lang/String;

    .line 23
    .line 24
    iput-object v1, v0, Lcom/auraudio/music/tools/DspPluginItemInfo;->real_name:Ljava/lang/String;

    .line 25
    .line 26
    iget-wide v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->create_time:J

    .line 27
    .line 28
    iput-wide v1, v0, Lcom/auraudio/music/tools/DspPluginItemInfo;->create_time:J

    .line 29
    .line 30
    iget-object v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->version_number:Ljava/lang/String;

    .line 31
    .line 32
    iput-object v1, v0, Lcom/auraudio/music/tools/DspPluginItemInfo;->version_number:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->url:Ljava/lang/String;

    .line 35
    .line 36
    iput-object v1, v0, Lcom/auraudio/music/tools/DspPluginItemInfo;->url:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->show_name:Ljava/lang/String;

    .line 39
    .line 40
    iput-object v1, v0, Lcom/auraudio/music/tools/DspPluginItemInfo;->show_name:Ljava/lang/String;

    .line 41
    .line 42
    iget-object v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->describes:Ljava/lang/String;

    .line 43
    .line 44
    iput-object v1, v0, Lcom/auraudio/music/tools/DspPluginItemInfo;->describes:Ljava/lang/String;

    .line 45
    .line 46
    iget-object v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->language:Ljava/lang/String;

    .line 47
    .line 48
    iput-object v1, v0, Lcom/auraudio/music/tools/DspPluginItemInfo;->language:Ljava/lang/String;

    .line 49
    .line 50
    iget-object v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->plugin_name:Ljava/lang/String;

    .line 51
    .line 52
    iput-object v1, v0, Lcom/auraudio/music/tools/DspPluginItemInfo;->plugin_name:Ljava/lang/String;

    .line 53
    .line 54
    iget-object v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->cpuBit:Ljava/lang/String;

    .line 55
    .line 56
    iput-object v1, v0, Lcom/auraudio/music/tools/DspPluginItemInfo;->cpuBit:Ljava/lang/String;

    .line 57
    .line 58
    iget-object v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->channelType:Ljava/lang/String;

    .line 59
    .line 60
    iput-object v1, v0, Lcom/auraudio/music/tools/DspPluginItemInfo;->channelType:Ljava/lang/String;

    .line 61
    .line 62
    iget-object v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->md5_code:Ljava/lang/String;

    .line 63
    .line 64
    iput-object v1, v0, Lcom/auraudio/music/tools/DspPluginItemInfo;->md5_code:Ljava/lang/String;

    .line 65
    .line 66
    iget v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->visibility:I

    .line 67
    .line 68
    iput v1, v0, Lcom/auraudio/music/tools/DspPluginItemInfo;->visibility:I

    .line 69
    .line 70
    iget-boolean v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanSlideRemove:Z

    .line 71
    .line 72
    iput-boolean v1, v0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanSlideRemove:Z

    .line 73
    .line 74
    iget-boolean v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanReDrag:Z

    .line 75
    .line 76
    iput-boolean v1, v0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanReDrag:Z

    .line 77
    .line 78
    iget-boolean v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanMove:Z

    .line 79
    .line 80
    iput-boolean v1, v0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanMove:Z

    .line 81
    .line 82
    iget-boolean v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanChangeRecycler:Z

    .line 83
    .line 84
    iput-boolean v1, v0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanChangeRecycler:Z

    .line 85
    .line 86
    return-object v0
.end method

.method public getChannelType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->channelType:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCpuBit()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->cpuBit:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCreateTime()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->create_time:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getDescribes()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->describes:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLanguage()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->language:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMd5_code()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->md5_code:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPlugin_name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->plugin_name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRealName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->real_name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getShowName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->show_name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSort()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->sort:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStatus()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->status:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUpdateTime()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->update_time:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVersionNumber()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->version_number:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVisibility()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->visibility:I

    .line 2
    .line 3
    return v0
.end method

.method public isCanChangeRecycler()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanChangeRecycler:Z

    .line 2
    .line 3
    return v0
.end method

.method public isCanDrag()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanDrag:Z

    .line 2
    .line 3
    return v0
.end method

.method public isCanMove()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanMove:Z

    .line 2
    .line 3
    return v0
.end method

.method public isCanReDrag()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanReDrag:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanChangeRecycler:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method public isCanSlideRemove()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanSlideRemove:Z

    .line 2
    .line 3
    return v0
.end method

.method public isFromLocalCopy()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isFromLocalCopy:Z

    .line 2
    .line 3
    return v0
.end method

.method public setCanChangeRecycler(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanChangeRecycler:Z

    .line 2
    .line 3
    return-void
.end method

.method public setCanDrag(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanDrag:Z

    .line 2
    .line 3
    return-void
.end method

.method public setCanMove(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanMove:Z

    .line 2
    .line 3
    return-void
.end method

.method public setCanReDrag(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanReDrag:Z

    .line 2
    .line 3
    return-void
.end method

.method public setCanSlideRemove(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isCanSlideRemove:Z

    .line 2
    .line 3
    return-void
.end method

.method public setChannelType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->channelType:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCpuBit(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->cpuBit:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCreateTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->create_time:J

    .line 2
    .line 3
    return-void
.end method

.method public setDescribes(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->describes:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setFromLocalCopy(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->isFromLocalCopy:Z

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLanguage(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->language:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMd5_code(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->md5_code:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPlugin_name(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->plugin_name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setRealName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->real_name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setShowName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->show_name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSort(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->sort:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setStatus(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->status:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUpdateTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->update_time:J

    .line 2
    .line 3
    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setVersionNumber(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->version_number:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setVisibility(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->visibility:I

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "DspPluginItemInfo{id=\'"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->id:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const/16 v1, 0x27

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v2, ", sort=\'"

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->sort:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v2, ", update_time="

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget-wide v2, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->update_time:J

    .line 40
    .line 41
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v2, ", status=\'"

    .line 45
    .line 46
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget-object v2, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->status:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v2, ", real_name=\'"

    .line 58
    .line 59
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget-object v2, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->real_name:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v2, ", create_time="

    .line 71
    .line 72
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    iget-wide v2, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->create_time:J

    .line 76
    .line 77
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v2, ", version_number=\'"

    .line 81
    .line 82
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    iget-object v2, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->version_number:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v2, ", url=\'"

    .line 94
    .line 95
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-object v2, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->url:Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string v2, ", show_name=\'"

    .line 107
    .line 108
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    iget-object v2, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->show_name:Ljava/lang/String;

    .line 112
    .line 113
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const-string v2, ", describes=\'"

    .line 120
    .line 121
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    iget-object v2, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->describes:Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    const-string v2, ", language=\'"

    .line 133
    .line 134
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    iget-object v2, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->language:Ljava/lang/String;

    .line 138
    .line 139
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    const-string v2, ", plugin_name=\'"

    .line 146
    .line 147
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    iget-object v2, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->plugin_name:Ljava/lang/String;

    .line 151
    .line 152
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    const-string v2, ", cpuBit=\'"

    .line 159
    .line 160
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    iget-object v2, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->cpuBit:Ljava/lang/String;

    .line 164
    .line 165
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    const-string v2, ", channelType=\'"

    .line 172
    .line 173
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    iget-object v2, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->channelType:Ljava/lang/String;

    .line 177
    .line 178
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    const-string v2, ", md5_code=\'"

    .line 185
    .line 186
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    iget-object v2, p0, Lcom/auraudio/music/tools/DspPluginItemInfo;->md5_code:Ljava/lang/String;

    .line 190
    .line 191
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    const/16 v1, 0x7d

    .line 198
    .line 199
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    return-object v0
.end method
