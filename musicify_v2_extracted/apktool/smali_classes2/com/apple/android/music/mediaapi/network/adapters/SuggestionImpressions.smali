.class final Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions$$serializer;,
        Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0013\u0008\u0083\u0008\u0018\u0000 42\u00020\u0001:\u000254B#\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008B9\u0008\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\u0007\u0010\rJ\'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ2\u0010\u001c\u001a\u00020\u00002\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\u0008\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\tH\u00d6\u0001\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\u0008\u0010\"\u001a\u0004\u0018\u00010!H\u00d6\u0003\u00a2\u0006\u0004\u0008$\u0010%R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u0003\u0010&\u0012\u0004\u0008*\u0010+\u001a\u0004\u0008\'\u0010\u0018\"\u0004\u0008(\u0010)R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u0004\u0010&\u0012\u0004\u0008.\u0010+\u001a\u0004\u0008,\u0010\u0018\"\u0004\u0008-\u0010)R(\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u0006\u0010/\u0012\u0004\u00083\u0010+\u001a\u0004\u00080\u0010\u001b\"\u0004\u00081\u00102\u00a8\u00066"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;",
        "Ljava/io/Serializable;",
        "",
        "id",
        "type",
        "Lcom/apple/android/music/mediaapi/network/adapters/Meta;",
        "meta",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/Meta;)V",
        "",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/Meta;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;Lek/b;Ldk/e;)V",
        "write$Self",
        "component1",
        "()Ljava/lang/String;",
        "component2",
        "component3",
        "()Lcom/apple/android/music/mediaapi/network/adapters/Meta;",
        "copy",
        "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/Meta;)Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;",
        "toString",
        "hashCode",
        "()I",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Ljava/lang/String;",
        "getId",
        "setId",
        "(Ljava/lang/String;)V",
        "getId$annotations",
        "()V",
        "getType",
        "setType",
        "getType$annotations",
        "Lcom/apple/android/music/mediaapi/network/adapters/Meta;",
        "getMeta",
        "setMeta",
        "(Lcom/apple/android/music/mediaapi/network/adapters/Meta;)V",
        "getMeta$annotations",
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
.field public static final Companion:Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions$Companion;


# instance fields
.field private id:Ljava/lang/String;

.field private meta:Lcom/apple/android/music/mediaapi/network/adapters/Meta;

.field private type:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->Companion:Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/Meta;Lfk/k0;)V
    .locals 1

    and-int/lit8 p5, p1, 0x7

    const/4 v0, 0x7

    if-ne v0, p5, :cond_0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->id:Ljava/lang/String;

    iput-object p3, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->type:Ljava/lang/String;

    iput-object p4, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->meta:Lcom/apple/android/music/mediaapi/network/adapters/Meta;

    return-void

    :cond_0
    sget-object p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions$$serializer;

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions$$serializer;->getDescriptor()Ldk/e;

    move-result-object p0

    invoke-static {p1, v0, p0}, LJi/e;->h(IILdk/e;)V

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/Meta;)V
    .locals 1

    const-string v0, "meta"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->id:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->type:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->meta:Lcom/apple/android/music/mediaapi/network/adapters/Meta;

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/Meta;ILjava/lang/Object;)Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->id:Ljava/lang/String;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->type:Ljava/lang/String;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 14
    .line 15
    if-eqz p4, :cond_2

    .line 16
    .line 17
    iget-object p3, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->meta:Lcom/apple/android/music/mediaapi/network/adapters/Meta;

    .line 18
    .line 19
    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->copy(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/Meta;)Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static synthetic getId$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getMeta$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getType$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;Lek/b;Ldk/e;)V
    .locals 3

    .line 1
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->id:Ljava/lang/String;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->type:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    sget-object v0, Lcom/apple/android/music/mediaapi/network/adapters/Meta$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/network/adapters/Meta$$serializer;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->meta:Lcom/apple/android/music/mediaapi/network/adapters/Meta;

    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->v(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()Lcom/apple/android/music/mediaapi/network/adapters/Meta;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->meta:Lcom/apple/android/music/mediaapi/network/adapters/Meta;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/Meta;)Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;
    .locals 0

    .line 1
    const-string p0, "meta"

    .line 2
    .line 3
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;

    .line 7
    .line 8
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/Meta;)V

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
    instance-of v1, p1, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;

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
    check-cast p1, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->id:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->id:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->type:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->type:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->meta:Lcom/apple/android/music/mediaapi/network/adapters/Meta;

    .line 36
    .line 37
    iget-object p1, p1, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->meta:Lcom/apple/android/music/mediaapi/network/adapters/Meta;

    .line 38
    .line 39
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-nez p0, :cond_4

    .line 44
    .line 45
    return v2

    .line 46
    :cond_4
    return v0
.end method

.method public final getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMeta()Lcom/apple/android/music/mediaapi/network/adapters/Meta;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->meta:Lcom/apple/android/music/mediaapi/network/adapters/Meta;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->id:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    move v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    .line 13
    .line 14
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->type:Ljava/lang/String;

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    :goto_1
    add-int/2addr v0, v1

    .line 24
    mul-int/lit8 v0, v0, 0x1f

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->meta:Lcom/apple/android/music/mediaapi/network/adapters/Meta;

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/network/adapters/Meta;->hashCode()I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    add-int/2addr v0, p0

    .line 33
    return v0
.end method

.method public final setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setMeta(Lcom/apple/android/music/mediaapi/network/adapters/Meta;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->meta:Lcom/apple/android/music/mediaapi/network/adapters/Meta;

    .line 7
    .line 8
    return-void
.end method

.method public final setType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->id:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->type:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->meta:Lcom/apple/android/music/mediaapi/network/adapters/Meta;

    .line 6
    .line 7
    const-string v2, "SuggestionImpressions(id="

    .line 8
    .line 9
    const-string v3, ", type="

    .line 10
    .line 11
    const-string v4, ", meta="

    .line 12
    .line 13
    invoke-static {v2, v0, v3, v1, v4}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string p0, ")"

    .line 21
    .line 22
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method
