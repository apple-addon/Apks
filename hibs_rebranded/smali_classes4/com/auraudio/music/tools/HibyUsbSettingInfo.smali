.class public Lcom/auraudio/music/tools/HibyUsbSettingInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;
    }
.end annotation


# instance fields
.field private describes:Ljava/lang/String;

.field private name:Ljava/lang/String;

.field private pid:I

.field private setting:Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;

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
.method public getDescribes()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->describes:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPid()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->pid:I

    .line 2
    .line 3
    return v0
.end method

.method public getSetting()Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->setting:Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVid()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->vid:I

    .line 2
    .line 3
    return v0
.end method

.method public setDescribes(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->describes:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPid(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->pid:I

    .line 2
    .line 3
    return-void
.end method

.method public setSetting(Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->setting:Lcom/auraudio/music/tools/HibyUsbSettingInfo$Setting;

    .line 2
    .line 3
    return-void
.end method

.method public setVid(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/tools/HibyUsbSettingInfo;->vid:I

    .line 2
    .line 3
    return-void
.end method
