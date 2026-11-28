.class public final Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001:\u0001!B\u0011\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008R\u001d\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0010\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u000f8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0011\u001a\u0004\u0008\u0013\u0010\u0012R\u0017\u0010\u0015\u001a\u00020\u00148\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u0011\u0010\u001a\u001a\u00020\u00148F\u00a2\u0006\u0006\u001a\u0004\u0008\u0019\u0010\u0018R\u0011\u0010\u001e\u001a\u00020\u001b8F\u00a2\u0006\u0006\u001a\u0004\u0008\u001c\u0010\u001dR\u0011\u0010 \u001a\u00020\u00148F\u00a2\u0006\u0006\u001a\u0004\u0008\u001f\u0010\u0018\u00a8\u0006\""
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;",
        "internal",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;)V",
        "Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;",
        "Lkotlin/Function0;",
        "",
        "action",
        "Loi/a;",
        "getAction",
        "()Loi/a;",
        "",
        "isBold",
        "Z",
        "()Z",
        "isEnabled",
        "",
        "accessibilityLabel",
        "Ljava/lang/String;",
        "getAccessibilityLabel",
        "()Ljava/lang/String;",
        "getSystemImageName",
        "systemImageName",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;",
        "getStyle",
        "()Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;",
        "style",
        "getTitle",
        "title",
        "Style",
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


# instance fields
.field private final accessibilityLabel:Ljava/lang/String;

.field private final action:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private final internal:Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;

.field private final isBold:Z

.field private final isEnabled:Z


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;)V
    .locals 2

    .line 1
    const-string v0, "internal"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;->internal:Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$action$1;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;->getViewAction()Lcom/apple/mediaservices/amskit/bindings/ViewAction;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$action$1;-><init>(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;->action:Loi/a;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;->getIsBold()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    iput-boolean v0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;->isBold:Z

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;->getIsEnabled()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    iput-boolean v0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;->isEnabled:Z

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;->getAccessibilityLabel()Lorg/bytedeco/javacpp/BytePointer;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/utils/BytePointerUtilsKt;->stringOrEmpty(Lorg/bytedeco/javacpp/BytePointer;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;->accessibilityLabel:Ljava/lang/String;

    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public final getAccessibilityLabel()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;->accessibilityLabel:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getAction()Loi/a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;->action:Loi/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;->internal:Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStyle()Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;->Companion:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style$Companion;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;->internal:Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;->getStyle()B

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style$Companion;->fromByte(B)Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final getSystemImageName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;->internal:Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;->getSystemImageName()Lorg/bytedeco/javacpp/BytePointer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/utils/BytePointerUtilsKt;->stringOrEmpty(Lorg/bytedeco/javacpp/BytePointer;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;->internal:Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    const-string p0, ""

    .line 10
    .line 11
    :cond_0
    return-object p0
.end method

.method public final isBold()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;->isBold:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;->isEnabled:Z

    .line 2
    .line 3
    return p0
.end method
