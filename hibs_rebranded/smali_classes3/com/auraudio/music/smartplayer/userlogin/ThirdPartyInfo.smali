.class public Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field img_url:Ljava/lang/String;

.field name:Ljava/lang/String;

.field sex:Ljava/lang/Integer;

.field type:Ljava/lang/Integer;

.field uid:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;->type:Ljava/lang/Integer;

    .line 4
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;->uid:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;->img_url:Ljava/lang/String;

    .line 6
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;->name:Ljava/lang/String;

    .line 7
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;->sex:Ljava/lang/Integer;

    return-void
.end method


# virtual methods
.method public getImg_url()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;->img_url:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSex()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;->sex:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getType()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;->type:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUid()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;->uid:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setImg_url(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;->img_url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSex(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;->sex:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setType(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;->type:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setUid(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyInfo;->uid:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
