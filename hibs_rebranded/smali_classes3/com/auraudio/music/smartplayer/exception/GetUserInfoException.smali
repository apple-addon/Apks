.class public Lcom/auraudio/music/smartplayer/exception/GetUserInfoException;
.super Ljava/lang/Exception;
.source "SourceFile"


# instance fields
.field resp:Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/exception/GetUserInfoException;->resp:Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getResp()Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/exception/GetUserInfoException;->resp:Lcom/auraudio/music/smartplayer/user/GetUserInfoResponse;

    .line 2
    .line 3
    return-object v0
.end method
