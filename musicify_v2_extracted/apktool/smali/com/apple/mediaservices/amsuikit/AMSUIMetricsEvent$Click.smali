.class public final Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Click"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\u0008\u0087\u0008\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B)\u0008\u0010\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\t0\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u000bJ\u0010\u0010\u000c\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002H\u00c6\u0001\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u00d6\u0003\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u001b\u001a\u0004\u0008\u001c\u0010\r\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;",
        "Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent;",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "payload",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V",
        "overlay",
        "Lkotlin/Function1;",
        "Lgk/z;",
        "",
        "builderAction",
        "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)V",
        "component1",
        "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "copy",
        "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "",
        "hashCode",
        "()I",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "getPayload",
        "AMSUIKit_release"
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
.field public static final $stable:I = 0x8


# instance fields
.field private final payload:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V
    .locals 1

    const-string v0, "payload"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;->payload:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            "Loi/l<",
            "-",
            "Lgk/z;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    const-string v0, "builderAction"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    sget-object v0, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->Companion:Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$Companion;

    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$Companion;->getTypeClick()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1, p2}, Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEventKt;->access$buildPayload(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p3, p3, 0x1

    if-eqz p3, :cond_0

    const/4 p1, 0x0

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;->payload:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;->copy(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;->payload:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;
    .locals 0

    .line 1
    const-string p0, "payload"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;

    .line 7
    .line 8
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;->payload:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;->payload:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 16
    .line 17
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    return v0
.end method

.method public getPayload()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;->payload:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;->payload:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Click(payload="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent$Click;->payload:Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const/16 p0, 0x29

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
