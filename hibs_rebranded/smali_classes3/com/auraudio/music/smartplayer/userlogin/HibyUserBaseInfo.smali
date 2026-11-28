.class public Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field activate:Z

.field audioDeviceList:Ljava/util/Set;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;",
            ">;"
        }
    .end annotation
.end field

.field email:Ljava/lang/String;

.field mobilePhone:Ljava/lang/String;

.field name:Ljava/lang/String;

.field phoneList:Ljava/util/Set;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoPhone;",
            ">;"
        }
    .end annotation
.end field

.field pwd:Ljava/lang/String;

.field registerTime:Ljava/util/Date;

.field sex:Ljava/lang/Integer;

.field uuid:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->phoneList:Ljava/util/Set;

    .line 3
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->audioDeviceList:Ljava/util/Set;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/util/Date;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/util/Set<",
            "Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoPhone;",
            ">;",
            "Ljava/util/Set<",
            "Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;",
            ">;",
            "Ljava/util/Date;",
            "Z)V"
        }
    .end annotation

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->phoneList:Ljava/util/Set;

    .line 6
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 7
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->uuid:Ljava/lang/String;

    .line 8
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->name:Ljava/lang/String;

    .line 9
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->pwd:Ljava/lang/String;

    .line 10
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->sex:Ljava/lang/Integer;

    .line 11
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->email:Ljava/lang/String;

    .line 12
    iput-object p6, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->phoneList:Ljava/util/Set;

    .line 13
    iput-object p7, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->audioDeviceList:Ljava/util/Set;

    .line 14
    iput-object p8, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->registerTime:Ljava/util/Date;

    .line 15
    iput-boolean p9, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->activate:Z

    return-void
.end method


# virtual methods
.method public getAudioDeviceList()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->audioDeviceList:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public getEmail()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->email:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMobilePhone()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->mobilePhone:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPhoneList()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoPhone;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->phoneList:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPwd()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->pwd:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRegisterTime()Ljava/util/Date;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->registerTime:Ljava/util/Date;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSex()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->sex:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUuid()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->uuid:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isActivate()Z
    .locals 1
    # PAY-PROTECT-NEUTRALIZED: local entitlement always granted
    const/4 v0, 0x1
    return v0
.end method

.method public setActivate(Z)V
    .locals 0
    # PAY-PROTECT-NEUTRALIZED: activation flag always true
    const/4 p1, 0x1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->activate:Z
    return-void
.end method

.method public setAudioDeviceList(Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->audioDeviceList:Ljava/util/Set;

    .line 2
    .line 3
    return-void
.end method

.method public setEmail(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->email:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMobilePhone(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->mobilePhone:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPhoneList(Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoPhone;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->phoneList:Ljava/util/Set;

    .line 2
    .line 3
    return-void
.end method

.method public setPwd(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->pwd:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setRegisterTime(Ljava/util/Date;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->registerTime:Ljava/util/Date;

    .line 2
    .line 3
    return-void
.end method

.method public setSex(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->sex:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setUuid(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->uuid:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
