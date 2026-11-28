.class public Lcom/auraudio/music/smartplayer/userlogin/LoginResponse;
.super Lcom/auraudio/music/smartplayer/userlogin/OpResponse;
.source "SourceFile"


# instance fields
.field token:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/userlogin/OpResponse;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getToken()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginResponse;->token:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setToken(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginResponse;->token:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
