.class public Lcom/auraudio/music/smartplayer/event/OnScanningEvent;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/event/OnScanningEvent$OnScanDoneEvent;,
        Lcom/auraudio/music/smartplayer/event/OnScanningEvent$OnScanStartEvent;
    }
.end annotation


# instance fields
.field private filePath:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/event/OnScanningEvent;->filePath:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getFilePath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/event/OnScanningEvent;->filePath:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setFilePath(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/event/OnScanningEvent;->filePath:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
