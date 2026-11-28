.class public final Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVectorKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001aY\u0010\t\u001a\u00028\u0000\"\u000e\u0008\u0000\u0010\u0001*\u0008\u0012\u0004\u0012\u00028\u00010\u0000\"\u0008\u0008\u0001\u0010\u0003*\u00020\u0002\"\u0004\u0008\u0002\u0010\u0004*\u00028\u00002\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00028\u00020\u00052\u0012\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00010\u0007H\u0080\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\t\u0010\n\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;",
        "Vector",
        "Lorg/bytedeco/javacpp/Pointer;",
        "NativeItem",
        "Item",
        "",
        "list",
        "Lkotlin/Function1;",
        "map",
        "withMappedList",
        "(Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;Ljava/util/Collection;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;",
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
.method public static final withMappedList(Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;Ljava/util/Collection;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Vector::",
            "Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector<",
            "TNativeItem;>;NativeItem:",
            "Lorg/bytedeco/javacpp/Pointer;",
            "Item:",
            "Ljava/lang/Object;",
            ">(TVector;",
            "Ljava/util/Collection<",
            "+TItem;>;",
            "Loi/l<",
            "-TItem;+TNativeItem;>;)TVector;"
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
    const-string v0, "list"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "map"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    int-to-long v0, v0

    .line 21
    invoke-interface {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;->reserve(J)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {p2, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-interface {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;->pushBack(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    return-object p0
.end method
