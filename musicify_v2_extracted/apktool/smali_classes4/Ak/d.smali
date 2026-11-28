.class public interface abstract LAk/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/lang/Cloneable;"
    }
.end annotation


# virtual methods
.method public abstract L()Z
.end method

.method public abstract cancel()V
.end method

.method public abstract clone()LAk/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LAk/d<",
            "TT;>;"
        }
    .end annotation
.end method

.method public abstract d()LAk/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LAk/E<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract isCanceled()Z
.end method

.method public abstract l0(LAk/f;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAk/f<",
            "TT;>;)V"
        }
    .end annotation
.end method

.method public abstract u()Ljk/A;
.end method
