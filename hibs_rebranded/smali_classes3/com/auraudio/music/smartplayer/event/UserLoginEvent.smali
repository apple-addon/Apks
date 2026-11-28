.class public Lcom/auraudio/music/smartplayer/event/UserLoginEvent;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field isLogin:Z

.field user:Lcom/auraudio/music/smartplayer/user/HibyUser;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/user/HibyUser;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/event/UserLoginEvent;->user:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/auraudio/music/smartplayer/event/UserLoginEvent;->isLogin:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getUser()Lcom/auraudio/music/smartplayer/user/HibyUser;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/event/UserLoginEvent;->user:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 2
    .line 3
    return-object v0
.end method

.method public isLogin()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/event/UserLoginEvent;->isLogin:Z

    .line 2
    .line 3
    return v0
.end method
