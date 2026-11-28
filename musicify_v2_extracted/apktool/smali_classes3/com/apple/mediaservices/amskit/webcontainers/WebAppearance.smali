.class public final Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0010\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0011\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B3\u0008\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0004\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R$\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001a\u0010\u001b\"\u0004\u0008\u001c\u0010\u001dR$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001e\u0010\u001f\"\u0004\u0008 \u0010!\u00a8\u0006#"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/WebAppearance;",
        "internal",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/WebAppearance;)V",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "LNj/G;",
        "scope",
        "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;",
        "backgroundColor",
        "Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;",
        "viewFactory",
        "",
        "clientHandlesDismissability",
        "(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;Z)V",
        "",
        "name",
        "",
        "updateBackgroundColor",
        "(Ljava/lang/String;)V",
        "Lcom/apple/mediaservices/amskit/bindings/WebAppearance;",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/WebAppearance;",
        "value",
        "getBackgroundColor",
        "()Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;",
        "setBackgroundColor",
        "(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;)V",
        "getClientHandlesDismissability",
        "()Z",
        "setClientHandlesDismissability",
        "(Z)V",
        "Companion",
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


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance$Companion;


# instance fields
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/WebAppearance;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;->Companion:Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;Z)V
    .locals 1

    const-string v0, "amsKit"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "scope"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "backgroundColor"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "viewFactory"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/WebAppearance;

    .line 4
    invoke-static {p3}, Lcom/apple/mediaservices/amskit/webcontainers/IViewColorKt;->nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;)Lcom/apple/mediaservices/amskit/bindings/IViewColor;

    move-result-object p3

    .line 5
    invoke-static {p4, p1, p2}, Lcom/apple/mediaservices/amskit/webcontainers/IViewFactoryKt;->nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)Lcom/apple/mediaservices/amskit/bindings/AndroidViewFactory;

    move-result-object p1

    .line 6
    invoke-direct {v0, p3, p1, p5}, Lcom/apple/mediaservices/amskit/bindings/WebAppearance;-><init>(Lcom/apple/mediaservices/amskit/bindings/IViewColor;Lcom/apple/mediaservices/amskit/bindings/IViewFactory;Z)V

    .line 7
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;-><init>(Lcom/apple/mediaservices/amskit/bindings/WebAppearance;)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;ZILkotlin/jvm/internal/g;)V
    .locals 6

    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_0

    const/4 p5, 0x0

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move v5, p5

    .line 2
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;Z)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/WebAppearance;)V
    .locals 1

    const-string v0, "internal"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;->internal:Lcom/apple/mediaservices/amskit/bindings/WebAppearance;

    return-void
.end method


# virtual methods
.method public final getBackgroundColor()Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;->internal:Lcom/apple/mediaservices/amskit/bindings/WebAppearance;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/WebAppearance;->getBackgroundColor()Lcom/apple/mediaservices/amskit/bindings/IViewColor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getBackgroundColor(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/IViewColorKt;->unwrap(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final getClientHandlesDismissability()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;->internal:Lcom/apple/mediaservices/amskit/bindings/WebAppearance;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/WebAppearance;->getClientHandlesDismissability()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/WebAppearance;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;->internal:Lcom/apple/mediaservices/amskit/bindings/WebAppearance;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setBackgroundColor(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;->internal:Lcom/apple/mediaservices/amskit/bindings/WebAppearance;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/webcontainers/IViewColorKt;->nativeWrapper(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;)Lcom/apple/mediaservices/amskit/bindings/IViewColor;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/WebAppearance;->setBackgroundColor(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final setClientHandlesDismissability(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;->internal:Lcom/apple/mediaservices/amskit/bindings/WebAppearance;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/WebAppearance;->setClientHandlesDismissability(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final updateBackgroundColor(Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/StringView;->Companion:Lcom/apple/mediaservices/amskit/bindings/StringView$Companion;

    .line 7
    .line 8
    new-instance v0, Lorg/bytedeco/javacpp/BytePointer;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lorg/bytedeco/javacpp/BytePointer;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    :try_start_0
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/StringView;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-direct {v1, v0, p1, v2}, Lcom/apple/mediaservices/amskit/bindings/StringView;-><init>(Lorg/bytedeco/javacpp/BytePointer;ILkotlin/jvm/internal/g;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 21
    .line 22
    .line 23
    :try_start_1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;->internal:Lcom/apple/mediaservices/amskit/bindings/WebAppearance;

    .line 24
    .line 25
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/WebAppearance;->updateBackgroundColor(Lcom/apple/mediaservices/amskit/bindings/StringView;)V

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    .line 30
    :try_start_2
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 31
    .line 32
    .line 33
    invoke-interface {v0}, Ljava/lang/AutoCloseable;->close()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception p0

    .line 38
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 39
    :catchall_1
    move-exception p1

    .line 40
    :try_start_4
    invoke-static {v1, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 44
    :catchall_2
    move-exception p0

    .line 45
    :try_start_5
    throw p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 46
    :catchall_3
    move-exception p1

    .line 47
    invoke-static {v0, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    throw p1
.end method
