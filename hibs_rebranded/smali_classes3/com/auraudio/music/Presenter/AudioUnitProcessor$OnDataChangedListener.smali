.class public interface abstract Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/AudioUnitProcessor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "OnDataChangedListener"
.end annotation


# virtual methods
.method public abstract onUpdated(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;",
            ">;)V"
        }
    .end annotation
.end method
