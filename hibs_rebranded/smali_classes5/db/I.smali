.class public interface abstract Ldb/I;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;


# virtual methods
.method public abstract a(Ljava/lang/Class;)Ldb/I;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ldb/I;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation
.end method

.method public abstract close()V
.end method

.method public abstract getContext()Ldb/d;
.end method

.method public abstract getRemoteAddress()Ldb/b;
.end method

.method public abstract z()Ljava/lang/String;
.end method
