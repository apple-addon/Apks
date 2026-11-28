.class public final Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0008\u0087\u0008\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0010\u0010\u000b\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\n\u0010\u0008J$\u0010\u000e\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0002H\u00c6\u0001\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u000fH\u00d6\u0001\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u0008R\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u0019\u001a\u0004\u0008\u001b\u0010\u0008\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;",
        "",
        "LO1/f;",
        "contentHorizontalMargins",
        "scrollContentInlineBottomPadding",
        "<init>",
        "(FFLkotlin/jvm/internal/g;)V",
        "component1-D9Ej5fM",
        "()F",
        "component1",
        "component2-D9Ej5fM",
        "component2",
        "copy-YgX7TsA",
        "(FF)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;",
        "copy",
        "",
        "toString",
        "()Ljava/lang/String;",
        "",
        "hashCode",
        "()I",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "F",
        "getContentHorizontalMargins-D9Ej5fM",
        "getScrollContentInlineBottomPadding-D9Ej5fM",
        "Companion",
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

.field public static final Companion:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants$Companion;


# instance fields
.field private final contentHorizontalMargins:F

.field private final scrollContentInlineBottomPadding:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;->Companion:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(FF)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;->contentHorizontalMargins:F

    .line 4
    iput p2, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;->scrollContentInlineBottomPadding:F

    return-void
.end method

.method public synthetic constructor <init>(FFLkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;-><init>(FF)V

    return-void
.end method

.method public static synthetic copy-YgX7TsA$default(Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;FFILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;
    .locals 0

    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    iget p1, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;->contentHorizontalMargins:F

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 8
    .line 9
    if-eqz p3, :cond_1

    .line 10
    .line 11
    iget p2, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;->scrollContentInlineBottomPadding:F

    .line 12
    .line 13
    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;->copy-YgX7TsA(FF)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method


# virtual methods
.method public final component1-D9Ej5fM()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;->contentHorizontalMargins:F

    .line 2
    .line 3
    return p0
.end method

.method public final component2-D9Ej5fM()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;->scrollContentInlineBottomPadding:F

    .line 2
    .line 3
    return p0
.end method

.method public final copy-YgX7TsA(FF)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;
    .locals 1

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;-><init>(FFLkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    instance-of v0, p1, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_1
    check-cast p1, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;->contentHorizontalMargins:F

    .line 12
    .line 13
    iget v1, p1, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;->contentHorizontalMargins:F

    .line 14
    .line 15
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;->scrollContentInlineBottomPadding:F

    .line 23
    .line 24
    iget p1, p1, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;->scrollContentInlineBottomPadding:F

    .line 25
    .line 26
    invoke-static {p0, p1}, LO1/f;->e(FF)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-nez p0, :cond_3

    .line 31
    .line 32
    :goto_0
    const/4 p0, 0x0

    .line 33
    return p0

    .line 34
    :cond_3
    :goto_1
    const/4 p0, 0x1

    .line 35
    return p0
.end method

.method public final getContentHorizontalMargins-D9Ej5fM()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;->contentHorizontalMargins:F

    .line 2
    .line 3
    return p0
.end method

.method public final getScrollContentInlineBottomPadding-D9Ej5fM()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;->scrollContentInlineBottomPadding:F

    .line 2
    .line 3
    return p0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;->contentHorizontalMargins:F

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;->scrollContentInlineBottomPadding:F

    .line 10
    .line 11
    invoke-static {p0}, Ljava/lang/Float;->hashCode(F)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    add-int/2addr p0, v0

    .line 16
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "AMSUIKitConstants(contentHorizontalMargins="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;->contentHorizontalMargins:F

    .line 9
    .line 10
    const-string v2, ", scrollContentInlineBottomPadding="

    .line 11
    .line 12
    invoke-static {v1, v2, v0}, LJ3/q;->e(FLjava/lang/String;Ljava/lang/StringBuilder;)V

    .line 13
    .line 14
    .line 15
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;->scrollContentInlineBottomPadding:F

    .line 16
    .line 17
    invoke-static {p0}, LO1/f;->g(F)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const/16 p0, 0x29

    .line 25
    .line 26
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method
