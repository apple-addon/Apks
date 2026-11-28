.class public final synthetic Lcom/apple/mediaservices/amskit/fairplay/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/fairplay/AnisetteProviderAdaptor$request$1;->c(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$OTPResponse;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
