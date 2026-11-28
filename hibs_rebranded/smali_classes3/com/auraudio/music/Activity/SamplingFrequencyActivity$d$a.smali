.class public Lcom/auraudio/music/Activity/SamplingFrequencyActivity$d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/SamplingFrequencyActivity$d;->onRenderChange(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/SamplingFrequencyActivity$d;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/SamplingFrequencyActivity$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$d$a;->a:Lcom/auraudio/music/Activity/SamplingFrequencyActivity$d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->isForceRateEnable()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$d$a;->a:Lcom/auraudio/music/Activity/SamplingFrequencyActivity$d;

    .line 16
    .line 17
    iget-object v1, v1, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$d;->a:Lcom/auraudio/music/Activity/SamplingFrequencyActivity;

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->C3(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$d$a;->a:Lcom/auraudio/music/Activity/SamplingFrequencyActivity$d;

    .line 24
    .line 25
    iget-object v0, v0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$d;->a:Lcom/auraudio/music/Activity/SamplingFrequencyActivity;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->z3()V

    .line 28
    .line 29
    .line 30
    :goto_0
    return-void
.end method
