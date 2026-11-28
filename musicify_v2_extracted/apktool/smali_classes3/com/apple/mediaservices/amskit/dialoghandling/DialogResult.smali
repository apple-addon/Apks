.class public final Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0006\u0010\u0008\u001a\u00020\tJ\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000bJ\u0008\u0010\r\u001a\u00020\u000cH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/DialogResult;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/DialogResult;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/DialogResult;",
        "getSelectedAction",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;",
        "getTextFields",
        "",
        "",
        "toString",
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
.field public static final Companion:Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult$Companion;


# instance fields
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/DialogResult;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;->Companion:Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/DialogResult;)V
    .locals 1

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
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogResult;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/DialogResult;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogResult;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSelectedAction()Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogResult;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/DialogResult;->getSelectedAction()Lcom/apple/mediaservices/amskit/bindings/DialogAction;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getSelectedAction(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;-><init>(Lcom/apple/mediaservices/amskit/bindings/DialogAction;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final getTextFields()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogResult;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/DialogResult;->getTextFieldValues()Lcom/apple/mediaservices/amskit/bindings/StringVector;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/bindings/StringVectorUtilsKt;->asSequence(Lcom/apple/mediaservices/amskit/bindings/StringVector;)LFj/i;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {v1}, LFj/t;->M(LFj/i;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    invoke-interface {v0}, Ljava/lang/AutoCloseable;->close()V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogResult;

    .line 22
    .line 23
    invoke-static {p0}, Ljava/lang/ref/Reference;->reachabilityFence(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-object v1

    .line 27
    :catchall_0
    move-exception p0

    .line 28
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 29
    :catchall_1
    move-exception v1

    .line 30
    invoke-static {v0, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    throw v1
.end method

.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogResult;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/ToStringAdaptor;->toString(Lcom/apple/mediaservices/amskit/bindings/DialogResult;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
