.class public Lcom/auraudio/music/ui/view/PointerTable$b;
.super Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/view/PointerTable;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/view/PointerTable;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/view/PointerTable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/PointerTable$b;->a:Lcom/auraudio/music/ui/view/PointerTable;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAudioComplete()V
    .locals 0

    return-void
.end method

.method public onAudioStarted(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public onError(I)V
    .locals 0

    return-void
.end method

.method public onMetaAvailable(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/PointerTable$b;->a:Lcom/auraudio/music/ui/view/PointerTable;

    .line 2
    .line 3
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq p1, v1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    :goto_0
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/view/PointerTable;->c(Lcom/auraudio/music/ui/view/PointerTable;Z)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method
