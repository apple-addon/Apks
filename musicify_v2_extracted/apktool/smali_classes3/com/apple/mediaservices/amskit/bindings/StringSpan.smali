.class public final Lcom/apple/mediaservices/amskit/bindings/StringSpan;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/bindings/INativeVector;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lorg/bytedeco/javacpp/Pointer;",
        "Lcom/apple/mediaservices/amskit/bindings/INativeVector<",
        "Lcom/apple/mediaservices/amskit/bindings/StringView;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0010\t\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00030\u0002B\u0011\u0008\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001d\u0010\u0007\u001a\u00020\u00082\u0008\u0008\u0001\u0010\t\u001a\u00020\u00032\u0008\u0008\u0001\u0010\n\u001a\u00020\u000bH\u0083 J\t\u0010\n\u001a\u00020\u000cH\u0096 J\u0013\u0010\r\u001a\u00020\u00032\u0008\u0008\u0001\u0010\u000e\u001a\u00020\u000cH\u0097 \u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/StringSpan;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "Lcom/apple/mediaservices/amskit/bindings/INativeVector;",
        "Lcom/apple/mediaservices/amskit/bindings/StringView;",
        "vec",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/StringView;)V",
        "allocate",
        "",
        "item",
        "size",
        "",
        "",
        "at",
        "i",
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
        "std::span<const std::string_view>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    inherit = {
        Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/StringView;)V
    .locals 1
    .annotation build Lcom/apple/mediaservices/amskit/bindings/DangerousSharedMemoryApi;
    .end annotation

    .line 1
    const-string v0, "vec"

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
    const/4 v0, 0x1

    .line 10
    invoke-direct {p0, p1, v0}, Lcom/apple/mediaservices/amskit/bindings/StringSpan;->allocate(Lcom/apple/mediaservices/amskit/bindings/StringView;I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private final native allocate(Lcom/apple/mediaservices/amskit/bindings/StringView;I)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/StringView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method


# virtual methods
.method public native at(J)Lcom/apple/mediaservices/amskit/bindings/StringView;
    .param p1    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "size_t"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator[]"
        }
    .end annotation
.end method

.method public bridge synthetic at(J)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/StringSpan;->at(J)Lcom/apple/mediaservices/amskit/bindings/StringView;

    move-result-object p0

    return-object p0
.end method

.method public native size()J
.end method
