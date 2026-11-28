.class public final Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "PageWithState"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<PageState:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState<",
        "TPageState;>;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u000c\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\u0008\u0081\u0008\u0018\u0000*\u0004\u0008\u0002\u0010\u00012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u0002H\u00010\u00000\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00052\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00028\u00020\u0000H\u0096\u0002J\u000e\u0010\r\u001a\u00028\u0002H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005H\u00c2\u0003J(\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00028\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00028\u00022\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0013H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0013\u0010\u0003\u001a\u00028\u0002\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\u0008\u0008\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;",
        "PageState",
        "",
        "state",
        "pageNumber",
        "",
        "<init>",
        "(Ljava/lang/Object;I)V",
        "getState",
        "()Ljava/lang/Object;",
        "Ljava/lang/Object;",
        "compareTo",
        "other",
        "component1",
        "component2",
        "copy",
        "(Ljava/lang/Object;I)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;",
        "equals",
        "",
        "",
        "hashCode",
        "toString",
        "",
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
.field public static final $stable:I


# instance fields
.field private final pageNumber:I

.field private final state:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TPageState;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Object;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TPageState;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;->state:Ljava/lang/Object;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;->pageNumber:I

    .line 7
    .line 8
    return-void
.end method

.method private final component2()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;->pageNumber:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic copy$default(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;Ljava/lang/Object;IILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;
    .locals 0

    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;->state:Ljava/lang/Object;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 8
    .line 9
    if-eqz p3, :cond_1

    .line 10
    .line 11
    iget p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;->pageNumber:I

    .line 12
    .line 13
    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;->copy(Ljava/lang/Object;I)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method


# virtual methods
.method public compareTo(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState<",
            "TPageState;>;)I"
        }
    .end annotation

    const-string v0, "other"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;->pageNumber:I

    iget p1, p1, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;->pageNumber:I

    sub-int/2addr p0, p1

    return p0
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;->compareTo(Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;)I

    move-result p0

    return p0
.end method

.method public final component1()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TPageState;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;->state:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Ljava/lang/Object;I)Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TPageState;I)",
            "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState<",
            "TPageState;>;"
        }
    .end annotation

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;-><init>(Ljava/lang/Object;I)V

    .line 4
    .line 5
    .line 6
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
    instance-of v1, p1, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;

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
    check-cast p1, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;->state:Ljava/lang/Object;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;->state:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;->pageNumber:I

    .line 25
    .line 26
    iget p1, p1, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;->pageNumber:I

    .line 27
    .line 28
    if-eq p0, p1, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    return v0
.end method

.method public final getState()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TPageState;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;->state:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;->state:Ljava/lang/Object;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    .line 12
    .line 13
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;->pageNumber:I

    .line 14
    .line 15
    invoke-static {p0}, Ljava/lang/Integer;->hashCode(I)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    add-int/2addr p0, v0

    .line 20
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "PageWithState(state="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;->state:Ljava/lang/Object;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", pageNumber="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$PageWithState;->pageNumber:I

    .line 19
    .line 20
    const/16 v1, 0x29

    .line 21
    .line 22
    invoke-static {v0, p0, v1}, LJ3/x;->d(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method
