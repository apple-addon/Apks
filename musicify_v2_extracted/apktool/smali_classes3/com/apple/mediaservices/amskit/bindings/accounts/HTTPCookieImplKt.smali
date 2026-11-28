.class public final Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImplKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u001a\u000c\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u000c\u0010\u0003\u001a\u00020\u0002*\u00020\u0001H\u0000\u00a8\u0006\u0004"
    }
    d2 = {
        "toJavaCookie",
        "Lcom/apple/mediaservices/amskit/accounts/Cookie;",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;",
        "toHTTPCookieImpl",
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
.method public static final toHTTPCookieImpl(Lcom/apple/mediaservices/amskit/accounts/Cookie;)Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;
    .locals 5

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;->Companion:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl$Companion;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/accounts/Cookie;->getName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/accounts/Cookie;->getValue()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/accounts/Cookie;->getDomain()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/accounts/Cookie;->getPath()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl$Companion;->make(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/accounts/Cookie;->isSessionOnly()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;->setIsSessionOnly(Z)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/accounts/Cookie;->isSecureOnly()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;->setIsSecureOnly(Z)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/accounts/Cookie;->getExpirationTimePoint()Ljava/lang/Long;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    if-eqz p0, :cond_0

    .line 47
    .line 48
    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    .line 49
    .line 50
    .line 51
    move-result-wide v1

    .line 52
    sget-object p0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;

    .line 53
    .line 54
    invoke-virtual {p0, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;->fromSeconds(J)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;->toOptional$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;->setExpirationTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)V

    .line 63
    .line 64
    .line 65
    return-object v0

    .line 66
    :cond_0
    new-instance p0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 67
    .line 68
    const/4 v1, 0x0

    .line 69
    invoke-direct {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;-><init>(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;->setExpirationTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)V

    .line 73
    .line 74
    .line 75
    return-object v0
.end method

.method public static final toJavaCookie(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)Lcom/apple/mediaservices/amskit/accounts/Cookie;
    .locals 9

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;->getDomain()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v4

    .line 10
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;->getExpirationTimePoint()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;->get()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->toSeconds()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :goto_0
    move-object v6, v0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    goto :goto_0

    .line 32
    :goto_1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;->getIsSecureOnly()Z

    .line 33
    .line 34
    .line 35
    move-result v7

    .line 36
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;->getIsSessionOnly()Z

    .line 37
    .line 38
    .line 39
    move-result v8

    .line 40
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;->getName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;->getPath()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;->getValue()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    new-instance v1, Lcom/apple/mediaservices/amskit/accounts/Cookie;

    .line 53
    .line 54
    invoke-direct/range {v1 .. v8}, Lcom/apple/mediaservices/amskit/accounts/Cookie;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;ZZ)V

    .line 55
    .line 56
    .line 57
    return-object v1
.end method
