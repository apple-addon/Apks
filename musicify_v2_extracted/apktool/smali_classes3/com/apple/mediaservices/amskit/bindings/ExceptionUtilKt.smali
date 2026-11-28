.class public final Lcom/apple/mediaservices/amskit/bindings/ExceptionUtilKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000c\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u000c\u0010\u0000\u001a\u00020\u0001*\u00020\u0003H\u0000\u001a\u000c\u0010\u0000\u001a\u00020\u0001*\u00020\u0004H\u0000\u001a\u000c\u0010\u0000\u001a\u00020\u0001*\u00020\u0005H\u0000\u001a\u000c\u0010\u0000\u001a\u00020\u0001*\u00020\u0006H\u0000\u001a\u000c\u0010\u0000\u001a\u00020\u0001*\u00020\u0007H\u0000\u001a\u000c\u0010\u0000\u001a\u00020\u0001*\u00020\u0008H\u0000\u001a\u000c\u0010\u0000\u001a\u00020\u0001*\u00020\tH\u0000\u001a\u000c\u0010\u0000\u001a\u00020\u0001*\u00020\nH\u0000\u001a\u000c\u0010\u0000\u001a\u00020\u0001*\u00020\u000bH\u0000\u001a\u000c\u0010\u0000\u001a\u00020\u0001*\u00020\u000cH\u0000\u001a\u000c\u0010\u0000\u001a\u00020\u0001*\u00020\rH\u0000\u00a8\u0006\u000e"
    }
    d2 = {
        "toStdErrorCode",
        "Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;",
        "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;",
        "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountsErrorCode;",
        "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$BagErrorCode;",
        "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;",
        "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MediaAPIErrorCode;",
        "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$JNIErrorCode;",
        "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$FairPlayErrorCode;",
        "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;",
        "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$CompressionErrorCode;",
        "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DataErrorCode;",
        "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MetricsErrorCode;",
        "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AppleErrorCode;",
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
.method public static final toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountsErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->Companion:Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;

    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;->makeErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountsErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    move-result-object p0

    return-object p0
.end method

.method public static final toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AppleErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->Companion:Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;

    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;->makeErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AppleErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    move-result-object p0

    return-object p0
.end method

.method public static final toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$BagErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->Companion:Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;

    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;->makeErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$BagErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    move-result-object p0

    return-object p0
.end method

.method public static final toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$CompressionErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->Companion:Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;

    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;->makeErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$CompressionErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    move-result-object p0

    return-object p0
.end method

.method public static final toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DataErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->Companion:Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;

    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;->makeErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DataErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    move-result-object p0

    return-object p0
.end method

.method public static final toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->Companion:Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;

    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;->makeErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    move-result-object p0

    return-object p0
.end method

.method public static final toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->Companion:Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;

    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;->makeErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    move-result-object p0

    return-object p0
.end method

.method public static final toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$FairPlayErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->Companion:Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;

    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;->makeErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$FairPlayErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    move-result-object p0

    return-object p0
.end method

.method public static final toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$JNIErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->Companion:Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;

    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;->makeErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$JNIErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    move-result-object p0

    return-object p0
.end method

.method public static final toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MediaAPIErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->Companion:Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;

    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;->makeErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MediaAPIErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    move-result-object p0

    return-object p0
.end method

.method public static final toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MetricsErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->Companion:Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;

    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;->makeErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MetricsErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    move-result-object p0

    return-object p0
.end method

.method public static final toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->Companion:Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;

    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;->makeErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    move-result-object p0

    return-object p0
.end method
