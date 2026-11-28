.class public Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;
.super Lcom/auraudio/music/smartplayer/user/Response;
.source "SourceFile"


# instance fields
.field private path:Ljava/lang/String;


# direct methods
.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/user/Response;-><init>(ILjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;->path:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getPath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/GetUserCoverResponse;->path:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
