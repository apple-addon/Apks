.class public final Lcom/apple/android/music/mediaapi/models/internals/Display;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/internals/Display$$serializer;,
        Lcom/apple/android/music/mediaapi/models/internals/Display$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0017\u0008\u0007\u0018\u0000 02\u00020\u0001:\u000201Bs\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u001c\u0008\u0002\u0010\u0008\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00020\u0007\u0018\u00010\u0006\u0012\u0010\u0008\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t\u0012\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u0012\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010By\u0008\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u001a\u0010\u0008\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\u0008\u000f\u0010\u0015J\'\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001\u00a2\u0006\u0004\u0008\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u001f\u001a\u0004\u0008 \u0010!R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u001f\u001a\u0004\u0008\"\u0010!R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u001f\u001a\u0004\u0008#\u0010!R+\u0010\u0008\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00020\u0007\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010$\u001a\u0004\u0008%\u0010&R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\'\u001a\u0004\u0008(\u0010)R\u0019\u0010\u000c\u001a\u0004\u0018\u00010\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010*\u001a\u0004\u0008+\u0010,R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010-\u001a\u0004\u0008.\u0010/\u00a8\u00062"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/Display;",
        "Ljava/io/Serializable;",
        "",
        "kind",
        "style",
        "layoutDirection",
        "",
        "",
        "variants",
        "",
        "decorations",
        "Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;",
        "serviceTypeData",
        "Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;",
        "templateParameters",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;)V",
        "",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/internals/Display;Lek/b;Ldk/e;)V",
        "write$Self",
        "Ljava/lang/String;",
        "getKind",
        "()Ljava/lang/String;",
        "getStyle",
        "getLayoutDirection",
        "Ljava/util/Map;",
        "getVariants",
        "()Ljava/util/Map;",
        "[Ljava/lang/String;",
        "getDecorations",
        "()[Ljava/lang/String;",
        "Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;",
        "getServiceTypeData",
        "()Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;",
        "Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;",
        "getTemplateParameters",
        "()Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;",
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
.field private static final $childSerializers:[Lbk/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lbk/c<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/internals/Display$Companion;

.field public static final DECORATION_GRADIENT:Ljava/lang/String; = "gradient"


# instance fields
.field private final decorations:[Ljava/lang/String;

.field private final kind:Ljava/lang/String;

.field private final layoutDirection:Ljava/lang/String;

.field private final serviceTypeData:Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;

.field private final style:Ljava/lang/String;

.field private final templateParameters:Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;

.field private final variants:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/Display$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Display$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/Display;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Display$Companion;

    .line 8
    .line 9
    new-instance v0, Lfk/L;

    .line 10
    .line 11
    sget-object v2, Lfk/o0;->a:Lfk/o0;

    .line 12
    .line 13
    new-instance v3, Lfk/e;

    .line 14
    .line 15
    invoke-direct {v3, v2}, Lfk/e;-><init>(Lbk/c;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {v0, v2, v3}, Lfk/L;-><init>(Lbk/c;Lbk/c;)V

    .line 19
    .line 20
    .line 21
    new-instance v3, Lfk/i0;

    .line 22
    .line 23
    sget-object v4, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 24
    .line 25
    const-class v5, Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v4, v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-direct {v3, v4, v2}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 32
    .line 33
    .line 34
    const/4 v2, 0x7

    .line 35
    new-array v2, v2, [Lbk/c;

    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    aput-object v1, v2, v4

    .line 39
    .line 40
    const/4 v4, 0x1

    .line 41
    aput-object v1, v2, v4

    .line 42
    .line 43
    const/4 v4, 0x2

    .line 44
    aput-object v1, v2, v4

    .line 45
    .line 46
    const/4 v4, 0x3

    .line 47
    aput-object v0, v2, v4

    .line 48
    .line 49
    const/4 v0, 0x4

    .line 50
    aput-object v3, v2, v0

    .line 51
    .line 52
    const/4 v0, 0x5

    .line 53
    aput-object v1, v2, v0

    .line 54
    .line 55
    const/4 v0, 0x6

    .line 56
    aput-object v1, v2, v0

    .line 57
    .line 58
    sput-object v2, Lcom/apple/android/music/mediaapi/models/internals/Display;->$childSerializers:[Lbk/c;

    .line 59
    .line 60
    return-void
.end method

.method public constructor <init>()V
    .locals 10

    .line 1
    const/16 v8, 0x7f

    const/4 v9, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/mediaapi/models/internals/Display;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;Lfk/k0;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p9, p1, 0x1

    const/4 v0, 0x0

    if-nez p9, :cond_0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->kind:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->kind:Ljava/lang/String;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->style:Ljava/lang/String;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->style:Ljava/lang/String;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->layoutDirection:Ljava/lang/String;

    goto :goto_2

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->layoutDirection:Ljava/lang/String;

    :goto_2
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->variants:Ljava/util/Map;

    goto :goto_3

    :cond_3
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->variants:Ljava/util/Map;

    :goto_3
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_4

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->decorations:[Ljava/lang/String;

    goto :goto_4

    :cond_4
    iput-object p6, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->decorations:[Ljava/lang/String;

    :goto_4
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_5

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->serviceTypeData:Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;

    goto :goto_5

    :cond_5
    iput-object p7, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->serviceTypeData:Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;

    :goto_5
    and-int/lit8 p1, p1, 0x40

    if-nez p1, :cond_6

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->templateParameters:Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;

    return-void

    :cond_6
    iput-object p8, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->templateParameters:Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;[",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;",
            "Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;",
            ")V"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->kind:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->style:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->layoutDirection:Ljava/lang/String;

    .line 6
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->variants:Ljava/util/Map;

    .line 7
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->decorations:[Ljava/lang/String;

    .line 8
    iput-object p6, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->serviceTypeData:Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;

    .line 9
    iput-object p7, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->templateParameters:Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p9, p8, 0x1

    const/4 v0, 0x0

    if-eqz p9, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p9, p8, 0x2

    if-eqz p9, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p9, p8, 0x4

    if-eqz p9, :cond_2

    move-object p3, v0

    :cond_2
    and-int/lit8 p9, p8, 0x8

    if-eqz p9, :cond_3

    move-object p4, v0

    :cond_3
    and-int/lit8 p9, p8, 0x10

    if-eqz p9, :cond_4

    move-object p5, v0

    :cond_4
    and-int/lit8 p9, p8, 0x20

    if-eqz p9, :cond_5

    move-object p6, v0

    :cond_5
    and-int/lit8 p8, p8, 0x40

    if-eqz p8, :cond_6

    move-object p7, v0

    .line 10
    :cond_6
    invoke-direct/range {p0 .. p7}, Lcom/apple/android/music/mediaapi/models/internals/Display;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Display;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/internals/Display;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Display;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->kind:Ljava/lang/String;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    :goto_0
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->kind:Ljava/lang/String;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->style:Ljava/lang/String;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    :goto_1
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 34
    .line 35
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->style:Ljava/lang/String;

    .line 36
    .line 37
    const/4 v3, 0x1

    .line 38
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_4

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->layoutDirection:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v1, :cond_5

    .line 51
    .line 52
    :goto_2
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 53
    .line 54
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->layoutDirection:Ljava/lang/String;

    .line 55
    .line 56
    const/4 v3, 0x2

    .line 57
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_6

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->variants:Ljava/util/Map;

    .line 68
    .line 69
    if-eqz v1, :cond_7

    .line 70
    .line 71
    :goto_3
    const/4 v1, 0x3

    .line 72
    aget-object v2, v0, v1

    .line 73
    .line 74
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->variants:Ljava/util/Map;

    .line 75
    .line 76
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_8

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->decorations:[Ljava/lang/String;

    .line 87
    .line 88
    if-eqz v1, :cond_9

    .line 89
    .line 90
    :goto_4
    const/4 v1, 0x4

    .line 91
    aget-object v0, v0, v1

    .line 92
    .line 93
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->decorations:[Ljava/lang/String;

    .line 94
    .line 95
    invoke-interface {p1, p2, v1, v0, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-eqz v0, :cond_a

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_a
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->serviceTypeData:Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;

    .line 106
    .line 107
    if-eqz v0, :cond_b

    .line 108
    .line 109
    :goto_5
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData$$serializer;

    .line 110
    .line 111
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->serviceTypeData:Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;

    .line 112
    .line 113
    const/4 v2, 0x5

    .line 114
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    :cond_b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    if-eqz v0, :cond_c

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_c
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->templateParameters:Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;

    .line 125
    .line 126
    if-eqz v0, :cond_d

    .line 127
    .line 128
    :goto_6
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters$$serializer;

    .line 129
    .line 130
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->templateParameters:Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;

    .line 131
    .line 132
    const/4 v1, 0x6

    .line 133
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    :cond_d
    return-void
.end method


# virtual methods
.method public final getDecorations()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->decorations:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getKind()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->kind:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLayoutDirection()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->layoutDirection:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getServiceTypeData()Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->serviceTypeData:Lcom/apple/android/music/mediaapi/models/internals/ServiceTypeData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStyle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->style:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTemplateParameters()Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->templateParameters:Lcom/apple/android/music/mediaapi/models/internals/TemplateParameters;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getVariants()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Display;->variants:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method
