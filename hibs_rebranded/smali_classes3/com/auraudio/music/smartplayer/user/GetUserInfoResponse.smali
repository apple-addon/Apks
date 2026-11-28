.class public Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field result:Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

.field resultCode:I


# direct methods
.method public constructor <init>(ILcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;->resultCode:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;->result:Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getResult()Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;->result:Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    .line 2
    .line 3
    return-object v0
.end method

.method public getResultCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;->resultCode:I

    .line 2
    .line 3
    return v0
.end method
