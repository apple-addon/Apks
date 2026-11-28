.class public abstract Lcom/auraudio/music/smartplayer/meta/playlist/Command;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/Command$State;
    }
.end annotation


# instance fields
.field protected mState:Lcom/auraudio/music/smartplayer/meta/playlist/Command$State;

.field protected mTag:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Command$State;->CMD_STATE_INITED:Lcom/auraudio/music/smartplayer/meta/playlist/Command$State;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Command;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Command$State;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Command;->mTag:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getState()Lcom/auraudio/music/smartplayer/meta/playlist/Command$State;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Command;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Command$State;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTag()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Command;->mTag:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public onCancel()V
    .locals 0

    return-void
.end method

.method public setState(Lcom/auraudio/music/smartplayer/meta/playlist/Command$State;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Command;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Command$State;

    .line 2
    .line 3
    return-void
.end method
