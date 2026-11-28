.class public Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper$OnPlayPositionUpdateByUserListener;
    }
.end annotation


# static fields
.field private static mInstance:Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper;


# instance fields
.field mListener:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper$OnPlayPositionUpdateByUserListener;",
            ">;"
        }
    .end annotation
.end field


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
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper;->mListener:Ljava/util/Map;

    .line 10
    .line 11
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper;->mInstance:Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper;->mInstance:Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper;->mInstance:Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public notifyPositionUpdateByUser(J)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper;->mListener:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper$OnPlayPositionUpdateByUserListener;

    .line 28
    .line 29
    invoke-interface {v1, p1, p2}, Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper$OnPlayPositionUpdateByUserListener;->onPositionUpdateByUser(J)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void
.end method

.method public removeOnPositionUpdateByUserListener(Ljava/lang/Object;)V
    .locals 0

    if-eqz p1, :cond_0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper;->removeOnPositionUpdateByUserListener(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public removeOnPositionUpdateByUserListener(Ljava/lang/String;)V
    .locals 1

    .line 2
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper;->mListener:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper;->mListener:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public setOnPositionUpdateByUserListener(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper$OnPlayPositionUpdateByUserListener;)V
    .locals 0

    if-eqz p1, :cond_0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper;->setOnPositionUpdateByUserListener(Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper$OnPlayPositionUpdateByUserListener;)V

    :cond_0
    return-void
.end method

.method public setOnPositionUpdateByUserListener(Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper$OnPlayPositionUpdateByUserListener;)V
    .locals 1

    .line 2
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    if-eqz p2, :cond_0

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/PlayPositionUpdateByUserHelper;->mListener:Ljava/util/Map;

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method
