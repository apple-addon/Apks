.class public final Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lorg/bytedeco/javacpp/Pointer;",
        "Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector<",
        "Lcom/apple/mediaservices/amskit/bindings/DialogTextField;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0008\u0016\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\t\u0010\u0008\u001a\u00020\tH\u0082 J\t\u0010\n\u001a\u00020\u000bH\u0096 J\u0011\u0010\u000c\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bH\u0096 J\u0013\u0010\u000e\u001a\u00020\t2\u0008\u0008\u0001\u0010\u000f\u001a\u00020\u0003H\u0097 J\u0011\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000bH\u0097 \u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;",
        "Lcom/apple/mediaservices/amskit/bindings/DialogTextField;",
        "values",
        "",
        "<init>",
        "(Ljava/util/Collection;)V",
        "allocate",
        "",
        "size",
        "",
        "reserve",
        "i",
        "pushBack",
        "dialogAction",
        "at",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::vector<AMSCore::DialogTextField>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/Dialog Handling/DialogTextField.hpp"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/util/Collection;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "Lcom/apple/mediaservices/amskit/bindings/DialogTextField;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "values"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;->allocate()V

    .line 10
    .line 11
    .line 12
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    int-to-long v0, v0

    .line 17
    invoke-virtual {p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;->reserve(J)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/DialogTextField;

    .line 35
    .line 36
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;->pushBack(Lcom/apple/mediaservices/amskit/bindings/DialogTextField;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    return-void
.end method

.method private final native allocate()V
.end method


# virtual methods
.method public native at(J)Lcom/apple/mediaservices/amskit/bindings/DialogTextField;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public bridge synthetic at(J)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;->at(J)Lcom/apple/mediaservices/amskit/bindings/DialogTextField;

    move-result-object p0

    return-object p0
.end method

.method public native pushBack(Lcom/apple/mediaservices/amskit/bindings/DialogTextField;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/DialogTextField;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "push_back"
        }
    .end annotation
.end method

.method public bridge synthetic pushBack(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/DialogTextField;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;->pushBack(Lcom/apple/mediaservices/amskit/bindings/DialogTextField;)V

    return-void
.end method

.method public native reserve(J)V
.end method

.method public native size()J
.end method
