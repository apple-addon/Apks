.class public final Lcom/apple/mediaservices/amskit/datastorage/EncodeOptionsKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\u0000\u00a8\u0006\u0004"
    }
    d2 = {
        "toByte",
        "",
        "Ljava/util/EnumSet;",
        "Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;",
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
.method public static final toByte(Ljava/util/EnumSet;)B
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/EnumSet<",
            "Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;",
            ">;)B"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$EncodeOptions;->None:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$EncodeOptions;

    .line 7
    .line 8
    iget-byte v0, v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$EncodeOptions;->value:B

    .line 9
    .line 10
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/datastorage/EncodeOptions;->getValue$AMSKit_fullRelease()B

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    or-int/2addr v0, v1

    .line 31
    int-to-byte v0, v0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return v0
.end method
