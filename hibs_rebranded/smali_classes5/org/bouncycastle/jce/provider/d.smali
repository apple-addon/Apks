.class public final synthetic Lorg/bouncycastle/jce/provider/d;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static bridge synthetic a(Ljava/security/cert/Extension;)Z
    .locals 0

    .line 1
    invoke-interface {p0}, Ljava/security/cert/Extension;->isCritical()Z

    move-result p0

    return p0
.end method
