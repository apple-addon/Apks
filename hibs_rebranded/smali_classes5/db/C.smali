.class public interface abstract Ldb/C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;


# virtual methods
.method public abstract K2()Ldb/D;
.end method

.method public abstract a(Ljava/lang/Class;)Ldb/C;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ldb/C;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation
.end method

.method public abstract close()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation
.end method

.method public abstract getInput()Ljava/io/InputStream;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation
.end method

.method public abstract getOutput()Ljava/io/OutputStream;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation
.end method

.method public abstract isOpen()Z
.end method

.method public abstract isStale()Z
.end method
