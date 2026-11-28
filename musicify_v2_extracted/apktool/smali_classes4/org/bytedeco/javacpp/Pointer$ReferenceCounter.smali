.class public interface abstract Lorg/bytedeco/javacpp/Pointer$ReferenceCounter;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/bytedeco/javacpp/Pointer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "ReferenceCounter"
.end annotation


# virtual methods
.method public abstract count()I
.end method

.method public abstract release()Z
.end method

.method public abstract retain()V
.end method
