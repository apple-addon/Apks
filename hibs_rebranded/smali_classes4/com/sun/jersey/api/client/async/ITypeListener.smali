.class public interface abstract Lcom/sun/jersey/api/client/async/ITypeListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/api/client/async/FutureListener;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/sun/jersey/api/client/async/FutureListener<",
        "TT;>;"
    }
.end annotation


# virtual methods
.method public abstract getGenericType()Lcom/sun/jersey/api/client/GenericType;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/sun/jersey/api/client/GenericType<",
            "TT;>;"
        }
    .end annotation
.end method

.method public abstract getType()Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation
.end method
