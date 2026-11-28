.class public Lcom/auraudio/music/tools/AudioOption$AudioOptionCallback;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/AudioOption$OnResult;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/tools/AudioOption;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "AudioOptionCallback"
.end annotation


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
.method public onCancle()V
    .locals 0

    return-void
.end method

.method public removeFromDB(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 0

    return-void
.end method

.method public updateBottomView()V
    .locals 0

    return-void
.end method

.method public updateNum(I)V
    .locals 0

    return-void
.end method

.method public updateView()V
    .locals 0

    return-void
.end method
