.class public Lcom/auraudio/music/smartplayer/userlogin/WeiboExtra;
.super Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyUserExtra;
.source "SourceFile"


# instance fields
.field access_token:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x2

    .line 1
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyUserExtra;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/userlogin/ThirdPartyUserExtra;-><init>(I)V

    .line 3
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/WeiboExtra;->access_token:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public getAccess_token()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/WeiboExtra;->access_token:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setAccess_token(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/WeiboExtra;->access_token:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
