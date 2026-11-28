.class public Lcom/apple/mediaservices/amskit/bindings/DialogTextField;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/NoOffset;
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    inherit = {
        Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;
    }
.end annotation


# static fields
.field public static final alphanumeric:B = 0x0t

.field public static final email:B = 0x1t

.field public static final numeric:B = 0x2t


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Loader;->load()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public constructor <init>(BZLjava/lang/String;Ljava/lang/String;J)V
    .locals 1
    .param p1    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::DialogTextField::KeyboardType"
            }
        .end annotation
    .end param
    .param p2    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p5    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::int64_t"
            }
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct/range {p0 .. p6}, Lcom/apple/mediaservices/amskit/bindings/DialogTextField;->allocate(BZLjava/lang/String;Ljava/lang/String;J)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method private native allocate(BZLjava/lang/String;Ljava/lang/String;J)V
    .param p1    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::DialogTextField::KeyboardType"
            }
        .end annotation
    .end param
    .param p2    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p5    # J
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::int64_t"
            }
        .end annotation
    .end param
.end method


# virtual methods
.method public native equals(Lcom/apple/mediaservices/amskit/bindings/DialogTextField;)Z
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/DialogTextField;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "operator =="
        }
    .end annotation
.end method

.method public native getInitialText()Ljava/lang/String;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getIsSecure()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation
.end method

.method public native getKeyboardType()B
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "AMSCore::DialogTextField::KeyboardType"
        }
    .end annotation
.end method

.method public native getPlaceholder()Ljava/lang/String;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getTag()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::int64_t"
        }
    .end annotation
.end method
