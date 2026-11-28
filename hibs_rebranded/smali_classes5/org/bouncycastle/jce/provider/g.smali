.class public final synthetic Lorg/bouncycastle/jce/provider/g;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static bridge synthetic a(Lorg/bouncycastle/jce/provider/ProvRevocationChecker;)Ljava/net/URI;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/security/cert/PKIXRevocationChecker;->getOcspResponder()Ljava/net/URI;

    move-result-object p0

    return-object p0
.end method
