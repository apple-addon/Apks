.class public Lcom/auraudio/music/smartplayer/userlogin/OpResponse;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field result:Ljava/lang/String;

.field resultCode:Ljava/lang/Integer;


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
.method public getResult()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/OpResponse;->result:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getResultCode()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/OpResponse;->resultCode:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public setResult(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/OpResponse;->result:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setResultCode(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/OpResponse;->resultCode:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method
