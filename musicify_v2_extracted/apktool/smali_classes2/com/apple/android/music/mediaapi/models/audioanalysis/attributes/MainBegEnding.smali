.class public Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding$$serializer;,
        Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000e\u0008\u0017\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f\u001eB+\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007B9\u0008\u0016\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u0006\u0010\u000cJ\'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0003\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\"\u0004\u0008\u0018\u0010\u0019R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0004\u0010\u0015\u001a\u0004\u0008\u001a\u0010\u0017\"\u0004\u0008\u001b\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010\u0015\u001a\u0004\u0008\u001c\u0010\u0017\"\u0004\u0008\u001d\u0010\u0019\u00a8\u0006 "
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;",
        "Ljava/io/Serializable;",
        "",
        "main",
        "beginning",
        "ending",
        "<init>",
        "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V",
        "",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self",
        "(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lek/b;Ldk/e;)V",
        "Ljava/lang/Double;",
        "getMain",
        "()Ljava/lang/Double;",
        "setMain",
        "(Ljava/lang/Double;)V",
        "getBeginning",
        "setBeginning",
        "getEnding",
        "setEnding",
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
.field public static final Companion:Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding$Companion;


# instance fields
.field private beginning:Ljava/lang/Double;

.field private ending:Ljava/lang/Double;

.field private main:Ljava/lang/Double;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->Companion:Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;-><init>(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lfk/k0;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p5, p1, 0x1

    const/4 v0, 0x0

    if-nez p5, :cond_0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->main:Ljava/lang/Double;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->main:Ljava/lang/Double;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->beginning:Ljava/lang/Double;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->beginning:Ljava/lang/Double;

    :goto_1
    and-int/lit8 p1, p1, 0x4

    if-nez p1, :cond_2

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->ending:Ljava/lang/Double;

    return-void

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->ending:Ljava/lang/Double;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->main:Ljava/lang/Double;

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->beginning:Ljava/lang/Double;

    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->ending:Ljava/lang/Double;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p5, p4, 0x1

    const/4 v0, 0x0

    if-eqz p5, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    move-object p3, v0

    .line 4
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;-><init>(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V

    return-void
.end method

.method public static final synthetic write$Self(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lek/b;Ldk/e;)V
    .locals 3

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
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->main:Ljava/lang/Double;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    sget-object v0, Lfk/t;->a:Lfk/t;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->main:Ljava/lang/Double;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->beginning:Ljava/lang/Double;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    :goto_1
    sget-object v0, Lfk/t;->a:Lfk/t;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->beginning:Ljava/lang/Double;

    .line 34
    .line 35
    const/4 v2, 0x1

    .line 36
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_4

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->ending:Ljava/lang/Double;

    .line 47
    .line 48
    if-eqz v0, :cond_5

    .line 49
    .line 50
    :goto_2
    sget-object v0, Lfk/t;->a:Lfk/t;

    .line 51
    .line 52
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->ending:Ljava/lang/Double;

    .line 53
    .line 54
    const/4 v1, 0x2

    .line 55
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    :cond_5
    return-void
.end method


# virtual methods
.method public final getBeginning()Ljava/lang/Double;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->beginning:Ljava/lang/Double;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEnding()Ljava/lang/Double;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->ending:Ljava/lang/Double;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMain()Ljava/lang/Double;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->main:Ljava/lang/Double;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setBeginning(Ljava/lang/Double;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->beginning:Ljava/lang/Double;

    .line 2
    .line 3
    return-void
.end method

.method public final setEnding(Ljava/lang/Double;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->ending:Ljava/lang/Double;

    .line 2
    .line 3
    return-void
.end method

.method public final setMain(Ljava/lang/Double;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->main:Ljava/lang/Double;

    .line 2
    .line 3
    return-void
.end method
