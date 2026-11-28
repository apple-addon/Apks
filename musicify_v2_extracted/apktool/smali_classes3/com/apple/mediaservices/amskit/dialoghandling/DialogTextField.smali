.class public final Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0010\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0018\u00002\u00020\u0001:\u0001 B\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B5\u0008\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0008\u001a\u00020\t\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0004\u0010\u000fJ\u0013\u0010\u001b\u001a\u00020\t2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0008\u0010\u001d\u001a\u00020\u000bH\u0016J\u0008\u0010\u001e\u001a\u00020\u001fH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0010\u0010\u0011R\u0011\u0010\u0008\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0016\u0010\u0014R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0019\u0010\u001a\u00a8\u0006!"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/DialogTextField;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/DialogTextField;)V",
        "keyboardType",
        "Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;",
        "isSecure",
        "",
        "placeholder",
        "",
        "text",
        "tag",
        "",
        "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;ZLjava/lang/String;Ljava/lang/String;J)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/DialogTextField;",
        "()Z",
        "getPlaceholder",
        "()Ljava/lang/String;",
        "initialText",
        "getInitialText",
        "getTag",
        "()J",
        "getKeyboardType",
        "()Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;",
        "equals",
        "other",
        "toString",
        "hashCode",
        "",
        "KeyboardType",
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
.field private final initialText:Ljava/lang/String;

.field private final internal:Lcom/apple/mediaservices/amskit/bindings/DialogTextField;

.field private final isSecure:Z

.field private final keyboardType:Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;

.field private final placeholder:Ljava/lang/String;

.field private final tag:J


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/DialogTextField;)V
    .locals 2

    const-string v0, "internal"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogTextField;

    .line 2
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/DialogTextField;->getIsSecure()Z

    move-result v0

    iput-boolean v0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->isSecure:Z

    .line 3
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/DialogTextField;->getPlaceholder()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->placeholder:Ljava/lang/String;

    .line 4
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/DialogTextField;->getInitialText()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->initialText:Ljava/lang/String;

    .line 5
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/DialogTextField;->getTag()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->tag:J

    .line 6
    sget-object v0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;->Companion:Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType$Companion;

    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/DialogTextField;->getKeyboardType()B

    move-result p1

    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType$Companion;->fromByte(B)Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->keyboardType:Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;ZLjava/lang/String;Ljava/lang/String;J)V
    .locals 8

    const-string v0, "keyboardType"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/DialogTextField;

    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;->getValue$AMSKit_fullRelease()B

    move-result v2

    move v3, p2

    move-object v4, p3

    move-object v5, p4

    move-wide v6, p5

    invoke-direct/range {v1 .. v7}, Lcom/apple/mediaservices/amskit/bindings/DialogTextField;-><init>(BZLjava/lang/String;Ljava/lang/String;J)V

    invoke-direct {p0, v1}, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;-><init>(Lcom/apple/mediaservices/amskit/bindings/DialogTextField;)V

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogTextField;

    .line 6
    .line 7
    check-cast p1, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogTextField;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/DialogTextField;->equals(Lcom/apple/mediaservices/amskit/bindings/DialogTextField;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
.end method

.method public final getInitialText()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->initialText:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/DialogTextField;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogTextField;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getKeyboardType()Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->keyboardType:Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaceholder()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->placeholder:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTag()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->tag:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->isSecure:Z

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-wide v2, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->tag:J

    .line 11
    .line 12
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->placeholder:Ljava/lang/String;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v2, v3

    .line 27
    :goto_0
    add-int/2addr v0, v2

    .line 28
    mul-int/2addr v0, v1

    .line 29
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->initialText:Ljava/lang/String;

    .line 30
    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    :cond_1
    add-int/2addr v0, v3

    .line 38
    mul-int/2addr v0, v1

    .line 39
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->keyboardType:Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;

    .line 40
    .line 41
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    add-int/2addr p0, v0

    .line 46
    return p0
.end method

.method public final isSecure()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->isSecure:Z

    .line 2
    .line 3
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;->internal:Lcom/apple/mediaservices/amskit/bindings/DialogTextField;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/ToStringAdaptor;->toString(Lcom/apple/mediaservices/amskit/bindings/DialogTextField;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
