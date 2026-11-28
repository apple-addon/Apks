.class public interface abstract LTc/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LTc/G;


# annotations
.annotation build LRc/d1;
.end annotation

.annotation runtime Lac/k;
    level = .enum Lac/m;->a:Lac/m;
    message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LTc/d$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LTc/G<",
        "TE;>;"
    }
.end annotation


# virtual methods
.method public abstract synthetic c(Ljava/lang/Throwable;)Z
    .annotation runtime Lac/k;
        level = .enum Lac/m;->c:Lac/m;
        message = "Binary compatibility only"
    .end annotation
.end method

.method public abstract e(Ljava/util/concurrent/CancellationException;)V
    .param p1    # Ljava/util/concurrent/CancellationException;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
.end method

.method public abstract o()LTc/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LTc/F<",
            "TE;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end method
