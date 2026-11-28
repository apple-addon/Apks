.class public abstract Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;
.implements Lcom/auraudio/music/smartplayer/xmodule/IXModule;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;,
        Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$OnStateChangedListener;
    }
.end annotation


# instance fields
.field protected mFeatureMaps:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/Feature;",
            ">;"
        }
    .end annotation
.end field

.field protected mState:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->mFeatureMaps:Ljava/util/HashMap;

    .line 10
    .line 11
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;->Disconnected:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->mState:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public addFeature(Lcom/auraudio/music/smartplayer/mediaprovider/Feature;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->mFeatureMaps:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/Feature;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public delete(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public feature(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/Feature;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->mFeatureMaps:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/Feature;

    .line 8
    .line 9
    return-object p1
.end method

.method public features()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/Feature;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->mFeatureMaps:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object v0
.end method

.method public hasFeature(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->mFeatureMaps:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public onMoveToBackground()V
    .locals 0

    return-void
.end method

.method public onMoveToForeground()V
    .locals 0

    return-void
.end method

.method public state()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->mState:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;

    .line 2
    .line 3
    return-object v0
.end method
