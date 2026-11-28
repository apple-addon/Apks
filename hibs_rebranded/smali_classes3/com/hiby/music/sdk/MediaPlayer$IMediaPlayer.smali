.class interface abstract Lcom/hiby/music/sdk/MediaPlayer$IMediaPlayer;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/MediaPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "IMediaPlayer"
.end annotation


# virtual methods
.method public abstract error(I)V
.end method

.method public abstract pause()V
.end method

.method public abstract play(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)I
.end method

.method public abstract prepared()V
.end method

.method public abstract resume()V
.end method

.method public abstract seek(I)V
.end method

.method public abstract stop()V
.end method

.method public abstract stopNow()V
.end method
