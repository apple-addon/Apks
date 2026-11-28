.class public interface abstract Ld/a;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract addOnContextAvailableListener(Ld/d;)V
    .param p1    # Ld/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
.end method

.method public abstract peekAvailableContext()Landroid/content/Context;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end method

.method public abstract removeOnContextAvailableListener(Ld/d;)V
    .param p1    # Ld/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
.end method
