.class public final synthetic Lorg/bouncycastle/jce/provider/c;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static bridge synthetic a(Ljava/security/cert/Extension;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-interface {p0}, Ljava/security/cert/Extension;->getId()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
