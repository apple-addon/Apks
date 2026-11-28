.class public abstract Lׅ/vv0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x68929dc81c4e557dL


# instance fields
.field public B:Ljava/lang/String;


# virtual methods
.method public A()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/vv0;->B:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract B(Ljava/lang/String;Ljava/lang/Exception;)V
.end method

.method public readResolve()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/vv0;->A()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lׅ/an0;->B(Ljava/lang/String;)Lׅ/vv0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public abstract А(Ljava/lang/String;Ljava/lang/Throwable;)V
.end method

.method public abstract В(Ljava/lang/String;)V
.end method
