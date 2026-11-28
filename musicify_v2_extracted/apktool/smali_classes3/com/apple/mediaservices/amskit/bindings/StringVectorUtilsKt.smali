.class public final Lcom/apple/mediaservices/amskit/bindings/StringVectorUtilsKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u001a\u0019\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/StringVector;",
        "LFj/i;",
        "",
        "asSequence",
        "(Lcom/apple/mediaservices/amskit/bindings/StringVector;)LFj/i;",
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
.method public static final asSequence(Lcom/apple/mediaservices/amskit/bindings/StringVector;)LFj/i;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/StringVector;",
            ")",
            "LFj/i<",
            "Ljava/lang/String;",
            ">;"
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
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/StringVectorUtilsKt$asSequence$1;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, v1}, Lcom/apple/mediaservices/amskit/bindings/StringVectorUtilsKt$asSequence$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/StringVector;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    new-instance p0, LFj/l;

    .line 13
    .line 14
    invoke-direct {p0, v0}, LFj/l;-><init>(Loi/p;)V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method
