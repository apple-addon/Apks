.class public Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;
.super Lcom/hiby/music/sdk/HibySdkConfiguration;
.source "SourceFile"


# instance fields
.field public isListenerOrderPlayModeLastSong:Z

.field public resDefault:I

.field public resFail:I

.field public resLoading:I


# direct methods
.method public constructor <init>(ZIIIZI)V
    .locals 0

    .line 1
    invoke-direct {p0, p5, p6}, Lcom/hiby/music/sdk/HibySdkConfiguration;-><init>(ZI)V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;->isListenerOrderPlayModeLastSong:Z

    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;->resDefault:I

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;->resLoading:I

    .line 9
    .line 10
    iput p4, p0, Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;->resFail:I

    .line 11
    .line 12
    return-void
.end method
