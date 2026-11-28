.class public final Lcom/apple/mediaservices/amskit/network/HTTPMetricsKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u001a\u0013\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0002\u00a2\u0006\u0002\u0010\u0003\u001a\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0005H\u0002\u00a2\u0006\u0002\u0010\u0006\u001a\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u0008H\u0002\u00a2\u0006\u0002\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "toMsOrNull",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;",
        "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Ljava/lang/Long;",
        "valueOrNull",
        "Lorg/bytedeco/javacpp/LongPointer;",
        "(Lorg/bytedeco/javacpp/LongPointer;)Ljava/lang/Long;",
        "",
        "Lorg/bytedeco/javacpp/BoolPointer;",
        "(Lorg/bytedeco/javacpp/BoolPointer;)Ljava/lang/Boolean;",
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
.method public static final synthetic access$toMsOrNull(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Ljava/lang/Long;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/network/HTTPMetricsKt;->toMsOrNull(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Ljava/lang/Long;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$valueOrNull(Lorg/bytedeco/javacpp/BoolPointer;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/network/HTTPMetricsKt;->valueOrNull(Lorg/bytedeco/javacpp/BoolPointer;)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$valueOrNull(Lorg/bytedeco/javacpp/LongPointer;)Ljava/lang/Long;
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/network/HTTPMetricsKt;->valueOrNull(Lorg/bytedeco/javacpp/LongPointer;)Ljava/lang/Long;

    move-result-object p0

    return-object p0
.end method

.method private static final toMsOrNull(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Ljava/lang/Long;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;->get()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->toMs()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method private static final valueOrNull(Lorg/bytedeco/javacpp/BoolPointer;)Ljava/lang/Boolean;
    .locals 2

    const/4 v0, 0x0

    if-eqz p0, :cond_1

    .line 2
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->isNull()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    move-object p0, v0

    :goto_0
    if-eqz p0, :cond_1

    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BoolPointer;->get()Z

    move-result p0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    :cond_1
    return-object v0
.end method

.method private static final valueOrNull(Lorg/bytedeco/javacpp/LongPointer;)Ljava/lang/Long;
    .locals 2

    const/4 v0, 0x0

    if-eqz p0, :cond_1

    .line 1
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->isNull()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    move-object p0, v0

    :goto_0
    if-eqz p0, :cond_1

    invoke-virtual {p0}, Lorg/bytedeco/javacpp/LongPointer;->get()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    return-object p0

    :cond_1
    return-object v0
.end method
