.class public Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field args:[Ljava/lang/Object;

.field errorCode:I


# direct methods
.method public varargs constructor <init>(I[Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;->errorCode:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;->args:[Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getArgs()[Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;->args:[Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getErrorCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;->errorCode:I

    .line 2
    .line 3
    return v0
.end method
