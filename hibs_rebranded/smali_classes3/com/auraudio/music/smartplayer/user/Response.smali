.class public Lcom/auraudio/music/smartplayer/user/Response;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field result:Ljava/lang/String;

.field resultCode:I


# direct methods
.method public constructor <init>(ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/auraudio/music/smartplayer/user/Response;->resultCode:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/user/Response;->result:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getResult()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/Response;->result:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getResultCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/user/Response;->resultCode:I

    .line 2
    .line 3
    return v0
.end method

.method public setResult(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/Response;->result:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setResultCode(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/user/Response;->resultCode:I

    .line 2
    .line 3
    return-void
.end method
