.class public final Lcom/apple/mediaservices/amskit/bindings/DataBufferKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0000\u001a\u000c\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u000c\u0010\u0000\u001a\u00020\u0001*\u00020\u0003H\u0000\u00a8\u0006\u0004"
    }
    d2 = {
        "toAMSDataBuffer",
        "Lcom/apple/mediaservices/amskit/bindings/DataBuffer;",
        "",
        "",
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
.method public static final toAMSDataBuffer(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/DataBuffer;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;

    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method public static final toAMSDataBuffer([B)Lcom/apple/mediaservices/amskit/bindings/DataBuffer;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;

    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/DataBuffer;-><init>([B)V

    return-object v0
.end method
