.class public Lcom/auraudio/music/Activity/AudioPlayN6Activity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/AudioPlayN6Activity;->E3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AudioPlayN6Activity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/AudioPlayN6Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity$b;->a:Lcom/auraudio/music/Activity/AudioPlayN6Activity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public isMmqMusic(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity$b;->a:Lcom/auraudio/music/Activity/AudioPlayN6Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->w3(Lcom/auraudio/music/Activity/AudioPlayN6Activity;)Lt5/l$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Lt5/l$b;->isMmqMusic(Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onMmqUIUpdateForMeta(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity$b;->a:Lcom/auraudio/music/Activity/AudioPlayN6Activity;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->x3(Lcom/auraudio/music/Activity/AudioPlayN6Activity;I)I

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity$b;->a:Lcom/auraudio/music/Activity/AudioPlayN6Activity;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->w3(Lcom/auraudio/music/Activity/AudioPlayN6Activity;)Lt5/l$b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0, p1}, Lt5/l$b;->onMmqUIUpdateForMeta(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onMmqUIUpdateForPathWhenCurrentMusicNotPlaying()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity$b;->a:Lcom/auraudio/music/Activity/AudioPlayN6Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->w3(Lcom/auraudio/music/Activity/AudioPlayN6Activity;)Lt5/l$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lt5/l$b;->onMmqUIUpdateForPathWhenCurrentMusicNotPlaying()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onSampleRateUpdate(ZFLjava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity$b;->a:Lcom/auraudio/music/Activity/AudioPlayN6Activity;

    .line 2
    .line 3
    invoke-static {v0, p2}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->y3(Lcom/auraudio/music/Activity/AudioPlayN6Activity;F)F

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity$b;->a:Lcom/auraudio/music/Activity/AudioPlayN6Activity;

    .line 7
    .line 8
    invoke-static {v0, p3}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->z3(Lcom/auraudio/music/Activity/AudioPlayN6Activity;Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayN6Activity$b;->a:Lcom/auraudio/music/Activity/AudioPlayN6Activity;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayN6Activity;->w3(Lcom/auraudio/music/Activity/AudioPlayN6Activity;)Lt5/l$b;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0, p1, p2, p3}, Lt5/l$b;->onSampleRateUpdate(ZFLjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
