.class public final Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorBuilderKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\'\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\u0007"
    }
    d2 = {
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorBuilder;",
        "",
        "block",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;",
        "buildAMSAnyVector",
        "(Loi/l;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;",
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
.method public static final buildAMSAnyVector(Loi/l;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorBuilder;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;"
        }
    .end annotation

    .line 1
    const-string v0, "block"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorBuilder;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVectorBuilder;->build()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
