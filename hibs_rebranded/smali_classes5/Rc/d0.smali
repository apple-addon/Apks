.class public interface abstract LRc/d0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build LRc/H0;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LRc/d0$a;
    }
.end annotation


# virtual methods
.method public abstract B0(JLjc/d;)Ljava/lang/Object;
    .param p3    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation runtime Lac/k;
        level = .enum Lac/m;->b:Lac/m;
        message = "Deprecated without replacement as an internal method never intended for public use"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end method

.method public abstract J(JLRc/p;)V
    .param p3    # LRc/p;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "LRc/p<",
            "-",
            "Lac/T0;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract Y0(JLjava/lang/Runnable;Ljc/g;)LRc/o0;
    .param p3    # Ljava/lang/Runnable;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Ljc/g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end method
