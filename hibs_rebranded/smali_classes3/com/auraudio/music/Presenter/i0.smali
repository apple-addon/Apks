.class public final synthetic Lcom/auraudio/music/Presenter/i0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/Presenter/AudioUnitProcessor$ICurrentPlayingAudioServiceName;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final getCurrentPlayingAudioServiceName()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->o()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
