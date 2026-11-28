.class public final Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Error"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u000b\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\t\u0008\u0087\u0008\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0010\u0010\r\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J6\u0010\u0011\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0010\u0008\u0002\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0016\u0010\u000cJ\u001a\u0010\u001a\u001a\u00020\u00192\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u00d6\u0003\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u000cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u001e\u001a\u0004\u0008\u001f\u0010\u000eR\u001f\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010 \u001a\u0004\u0008!\u0010\u0010\u00a8\u0006\""
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;",
        "",
        "messageID",
        "",
        "cause",
        "Lkotlin/Function0;",
        "",
        "onRetry",
        "<init>",
        "(ILjava/lang/Throwable;Loi/a;)V",
        "component1",
        "()I",
        "component2",
        "()Ljava/lang/Throwable;",
        "component3",
        "()Loi/a;",
        "copy",
        "(ILjava/lang/Throwable;Loi/a;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "hashCode",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "I",
        "getMessageID",
        "Ljava/lang/Throwable;",
        "getCause",
        "Loi/a;",
        "getOnRetry",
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
.field private final cause:Ljava/lang/Throwable;

.field private final messageID:I

.field private final onRetry:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ILjava/lang/Throwable;Loi/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Throwable;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "cause"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->messageID:I

    .line 10
    .line 11
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->cause:Ljava/lang/Throwable;

    .line 12
    .line 13
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->onRetry:Loi/a;

    .line 14
    .line 15
    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;ILjava/lang/Throwable;Loi/a;ILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    iget p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->messageID:I

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->cause:Ljava/lang/Throwable;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 14
    .line 15
    if-eqz p4, :cond_2

    .line 16
    .line 17
    iget-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->onRetry:Loi/a;

    .line 18
    .line 19
    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->copy(ILjava/lang/Throwable;Loi/a;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method


# virtual methods
.method public final component1()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->messageID:I

    .line 2
    .line 3
    return p0
.end method

.method public final component2()Ljava/lang/Throwable;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->cause:Ljava/lang/Throwable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()Loi/a;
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
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->onRetry:Loi/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(ILjava/lang/Throwable;Loi/a;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Throwable;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;"
        }
    .end annotation

    .line 1
    const-string p0, "cause"

    .line 2
    .line 3
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;

    .line 7
    .line 8
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;-><init>(ILjava/lang/Throwable;Loi/a;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;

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
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;

    .line 12
    .line 13
    iget v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->messageID:I

    .line 14
    .line 15
    iget v3, p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->messageID:I

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->cause:Ljava/lang/Throwable;

    .line 21
    .line 22
    iget-object v3, p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->cause:Ljava/lang/Throwable;

    .line 23
    .line 24
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->onRetry:Loi/a;

    .line 32
    .line 33
    iget-object p1, p1, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->onRetry:Loi/a;

    .line 34
    .line 35
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-nez p0, :cond_4

    .line 40
    .line 41
    return v2

    .line 42
    :cond_4
    return v0
.end method

.method public final getCause()Ljava/lang/Throwable;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->cause:Ljava/lang/Throwable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMessageID()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->messageID:I

    .line 2
    .line 3
    return p0
.end method

.method public final getOnRetry()Loi/a;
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
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->onRetry:Loi/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->messageID:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->cause:Ljava/lang/Throwable;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    mul-int/lit8 v1, v1, 0x1f

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->onRetry:Loi/a;

    .line 19
    .line 20
    if-nez p0, :cond_0

    .line 21
    .line 22
    const/4 p0, 0x0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    :goto_0
    add-int/2addr v1, p0

    .line 29
    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Error(messageID="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->messageID:I

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", cause="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->cause:Ljava/lang/Throwable;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", onRetry="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;->onRetry:Loi/a;

    .line 29
    .line 30
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const/16 p0, 0x29

    .line 34
    .line 35
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method
