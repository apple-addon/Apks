.class public final synthetic Lorg/bouncycastle/jce/provider/f;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static bridge synthetic a(Lorg/bouncycastle/jce/provider/ProvRevocationChecker;)Ljava/util/Map;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/security/cert/PKIXRevocationChecker;->getOcspResponses()Ljava/util/Map;

    move-result-object p0

    return-object p0
.end method
