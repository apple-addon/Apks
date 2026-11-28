.class public interface abstract LN9/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Map;
.implements LN9/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "Ljava/lang/Object;",
        ">;",
        "LN9/c<",
        "LN9/b;",
        ">;"
    }
.end annotation


# static fields
.field public static final L1:Ljava/lang/String; = "iss"

.field public static final M1:Ljava/lang/String; = "sub"

.field public static final N1:Ljava/lang/String; = "aud"

.field public static final O1:Ljava/lang/String; = "exp"

.field public static final P1:Ljava/lang/String; = "nbf"

.field public static final Q1:Ljava/lang/String; = "iat"

.field public static final R1:Ljava/lang/String; = "jti"


# virtual methods
.method public abstract W1(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation
.end method

.method public abstract c(Ljava/lang/String;)LN9/b;
.end method

.method public abstract d0()Ljava/util/Date;
.end method

.method public abstract e(Ljava/util/Date;)LN9/b;
.end method

.method public abstract f(Ljava/util/Date;)LN9/b;
.end method

.method public abstract g(Ljava/lang/String;)LN9/b;
.end method

.method public abstract getId()Ljava/lang/String;
.end method

.method public abstract getIssuer()Ljava/lang/String;
.end method

.method public abstract getNotBefore()Ljava/util/Date;
.end method

.method public abstract i(Ljava/util/Date;)LN9/b;
.end method

.method public abstract j()Ljava/util/Date;
.end method

.method public abstract k(Ljava/lang/String;)LN9/b;
.end method

.method public abstract l1()Ljava/lang/String;
.end method

.method public abstract m(Ljava/lang/String;)LN9/b;
.end method

.method public abstract p()Ljava/lang/String;
.end method
