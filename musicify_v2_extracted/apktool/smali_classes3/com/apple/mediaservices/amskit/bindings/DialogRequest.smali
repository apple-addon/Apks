.class public Lcom/apple/mediaservices/amskit/bindings/DialogRequest;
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
.field public static final actionSheet:B = 0x1t

.field public static final alert:B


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

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEventOptional;Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEventOptional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p4    # Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
            nullValue = "std::vector<AMSCore::DialogTextField>{}"
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/bindings/DialogRequest;->allocate(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEventOptional;Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/BytePointer;Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEventOptional;Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;)V
    .locals 1
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEventOptional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p4    # Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
            nullValue = "std::vector<AMSCore::DialogTextField>{}"
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/bindings/DialogRequest;->allocate(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/BytePointer;Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEventOptional;Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;)V

    return-void
.end method

.method private native allocate(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEventOptional;Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEventOptional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p4    # Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
            nullValue = "std::vector<AMSCore::DialogTextField>{}"
        .end annotation
    .end param
.end method

.method private native allocate(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/BytePointer;Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEventOptional;Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;)V
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p2    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEventOptional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p4    # Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
            nullValue = "std::vector<AMSCore::DialogTextField>{}"
        .end annotation
    .end param
.end method


# virtual methods
.method public native getActions()Lcom/apple/mediaservices/amskit/bindings/DialogActionsVector;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native getDefaultAction()Ljava/lang/String;
    .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getMessage()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native getMetricsEvent()Lcom/apple/mediaservices/amskit/bindings/FinanceMetricsEventOptional;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getStyle()B
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "AMSCore::DialogRequest::Style"
        }
    .end annotation
.end method

.method public native getTextFields()Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getTitle()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native getUserInfo()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native setActions(Lcom/apple/mediaservices/amskit/bindings/DialogActionsVector;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/DialogActionsVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public native setDefaultAction(Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public native setPreventsCancelActionStyle(Z)V
    .param p1    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
.end method

.method public native setStyle(B)V
    .param p1    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::DialogRequest::Style"
            }
        .end annotation
    .end param
.end method

.method public native setTextFields(Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method
