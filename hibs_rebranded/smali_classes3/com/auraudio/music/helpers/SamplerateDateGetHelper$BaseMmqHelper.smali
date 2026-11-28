.class public interface abstract Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/helpers/SamplerateDateGetHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "BaseMmqHelper"
.end annotation


# virtual methods
.method public abstract closeHelper()V
.end method

.method public abstract onActivityPause()V
.end method

.method public abstract onActivityResume()V
.end method

.method public abstract removeOnMmqUIUpdateListener(Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;)V
.end method

.method public abstract setOnMmqUIUpdateListener(Lcom/auraudio/music/helpers/SamplerateDateGetHelper$OnSampleRateUpdateListener;)V
.end method

.method public abstract startUpdateMmqInfo()V
.end method

.method public abstract updateMmqInfoOnceTime()V
.end method
