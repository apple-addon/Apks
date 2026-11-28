.class public interface abstract LN9/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Map;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "LN9/j<",
        "TT;>;>",
        "Ljava/lang/Object;",
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# static fields
.field public static final S1:Ljava/lang/String; = "JWT"

.field public static final U1:Ljava/lang/String; = "typ"

.field public static final W1:Ljava/lang/String; = "cty"

.field public static final X1:Ljava/lang/String; = "zip"

.field public static final Y1:Ljava/lang/String; = "calg"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# virtual methods
.method public abstract C()Ljava/lang/String;
.end method

.method public abstract H2(Ljava/lang/String;)LN9/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation
.end method

.method public abstract e3(Ljava/lang/String;)LN9/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation
.end method

.method public abstract getContentType()Ljava/lang/String;
.end method

.method public abstract getType()Ljava/lang/String;
.end method

.method public abstract setContentType(Ljava/lang/String;)LN9/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation
.end method
