.class Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$PostCovreCommand;
.super Lcom/auraudio/music/smartplayer/meta/playlist/Command;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "PostCovreCommand"
.end annotation


# instance fields
.field private email:Ljava/lang/String;

.field private path:Ljava/lang/String;

.field private token:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "postcover"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Command;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$PostCovreCommand;->email:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$PostCovreCommand;->path:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$PostCovreCommand;->token:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$PostCovreCommand;->path:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$PostCovreCommand;->email:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$PostCovreCommand;->token:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/smartplayer/userlogin/HibyServiceApi;->UploadImage(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;

    .line 8
    .line 9
    .line 10
    return-void
.end method
