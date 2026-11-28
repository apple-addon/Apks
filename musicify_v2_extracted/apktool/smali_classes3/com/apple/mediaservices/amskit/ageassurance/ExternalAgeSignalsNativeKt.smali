.class public final Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsNativeKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002H\u0000\u00a8\u0006\u0003"
    }
    d2 = {
        "toNativeExternalSignals",
        "Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;",
        "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;",
        "AMSKit_fullRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final toNativeExternalSignals(Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;)Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/ageassurance/ExternalAgeSignalsHelpers;->none()Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;->getAgeLower()Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignals;->getAgeUpper()Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    int-to-byte v0, v0

    .line 29
    int-to-byte p0, p0

    .line 30
    invoke-static {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/ageassurance/ExternalAgeSignalsHelpers;->make(BB)Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0

    .line 35
    :cond_1
    int-to-byte p0, v0

    .line 36
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/ageassurance/ExternalAgeSignalsHelpers;->make(B)Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :cond_2
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/ageassurance/ExternalAgeSignalsHelpers;->none()Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0
.end method
