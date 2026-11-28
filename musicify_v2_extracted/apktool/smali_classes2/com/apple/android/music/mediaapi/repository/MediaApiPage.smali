.class public final Lcom/apple/android/music/mediaapi/repository/MediaApiPage;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/repository/MediaApiPage$$serializer;,
        Lcom/apple/android/music/mediaapi/repository/MediaApiPage$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0008\u0008\u0087\u0008\u0018\u0000 $2\u00020\u0001:\u0002$%B\u001b\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006B+\u0008\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\u0005\u0010\nJ\'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0016\u0010\u0015J$\u0010\u0017\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0002H\u00c6\u0001\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019H\u00d6\u0001\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\u0008\u001c\u0010\u0015J\u001a\u0010\u001f\u001a\u00020\u001e2\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010!\u001a\u0004\u0008\"\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010!\u001a\u0004\u0008#\u0010\u0015\u00a8\u0006&"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;",
        "",
        "",
        "offset",
        "limit",
        "<init>",
        "(II)V",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(IIILfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lek/b;Ldk/e;)V",
        "write$Self",
        "component1",
        "()I",
        "component2",
        "copy",
        "(II)Lcom/apple/android/music/mediaapi/repository/MediaApiPage;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "hashCode",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "I",
        "getOffset",
        "getLimit",
        "Companion",
        "$serializer",
        "SV_MediaApi_release"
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
.field public static final Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiPage$Companion;

.field public static final DEFAULT_PAGE_LIMIT:I = 0x64


# instance fields
.field private final limit:I

.field private final offset:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiPage$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    const/4 v0, 0x3

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {p0, v2, v2, v0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;-><init>(IIILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(II)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->offset:I

    iput p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->limit:I

    return-void
.end method

.method public synthetic constructor <init>(IIILfk/k0;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p4, p1, 0x1

    if-nez p4, :cond_0

    const/4 p2, 0x0

    :cond_0
    iput p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->offset:I

    and-int/lit8 p1, p1, 0x2

    if-nez p1, :cond_1

    const/16 p1, 0x64

    iput p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->limit:I

    return-void

    :cond_1
    iput p3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->limit:I

    return-void
.end method

.method public synthetic constructor <init>(IIILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    const/4 p1, 0x0

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    const/16 p2, 0x64

    .line 4
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;-><init>(II)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;IIILjava/lang/Object;)Lcom/apple/android/music/mediaapi/repository/MediaApiPage;
    .locals 0

    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    iget p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->offset:I

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 8
    .line 9
    if-eqz p3, :cond_1

    .line 10
    .line 11
    iget p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->limit:I

    .line 12
    .line 13
    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->copy(II)Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lek/b;Ldk/e;)V
    .locals 2

    .line 1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->offset:I

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    iget v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->offset:I

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-interface {p1, v1, v0, p2}, Lek/b;->Y(IILdk/e;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_2
    iget v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->limit:I

    .line 26
    .line 27
    const/16 v1, 0x64

    .line 28
    .line 29
    if-eq v0, v1, :cond_3

    .line 30
    .line 31
    :goto_1
    iget p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->limit:I

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    invoke-interface {p1, v0, p0, p2}, Lek/b;->Y(IILdk/e;)V

    .line 35
    .line 36
    .line 37
    :cond_3
    return-void
.end method


# virtual methods
.method public final component1()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->offset:I

    .line 2
    .line 3
    return p0
.end method

.method public final component2()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->limit:I

    .line 2
    .line 3
    return p0
.end method

.method public final copy(II)Lcom/apple/android/music/mediaapi/repository/MediaApiPage;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;-><init>(II)V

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
    instance-of v1, p1, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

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
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 12
    .line 13
    iget v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->offset:I

    .line 14
    .line 15
    iget v3, p1, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->offset:I

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->limit:I

    .line 21
    .line 22
    iget p1, p1, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->limit:I

    .line 23
    .line 24
    if-eq p0, p1, :cond_3

    .line 25
    .line 26
    return v2

    .line 27
    :cond_3
    return v0
.end method

.method public final getLimit()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->limit:I

    .line 2
    .line 3
    return p0
.end method

.method public final getOffset()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->offset:I

    .line 2
    .line 3
    return p0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->offset:I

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
    iget p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->limit:I

    .line 10
    .line 11
    invoke-static {p0}, Ljava/lang/Integer;->hashCode(I)I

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
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->offset:I

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;->limit:I

    .line 4
    .line 5
    const-string v1, "MediaApiPage(offset="

    .line 6
    .line 7
    const-string v2, ", limit="

    .line 8
    .line 9
    const-string v3, ")"

    .line 10
    .line 11
    invoke-static {v1, v0, v2, p0, v3}, LB3/b;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
