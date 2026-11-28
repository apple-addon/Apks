.class public final Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;
.super Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM$$serializer;,
        Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000b\u0008\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001d\u001cB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003BC\u0008\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\u0002\u0010\rJ\'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R$\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\n\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019\"\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;",
        "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;",
        "<init>",
        "()V",
        "",
        "seen0",
        "",
        "main",
        "beginning",
        "ending",
        "percentDeviation",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;Lek/b;Ldk/e;)V",
        "write$Self",
        "Ljava/lang/Double;",
        "getPercentDeviation",
        "()Ljava/lang/Double;",
        "setPercentDeviation",
        "(Ljava/lang/Double;)V",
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
.field public static final Companion:Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM$Companion;


# instance fields
.field private percentDeviation:Ljava/lang/Double;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;->Companion:Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    .line 2
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;-><init>(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lfk/k0;)V
    .locals 6

    move-object v0, p0

    move v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p6

    .line 1
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;-><init>(ILjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lfk/k0;)V

    and-int/lit8 p0, v1, 0x8

    if-nez p0, :cond_0

    const/4 p0, 0x0

    iput-object p0, v0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;->percentDeviation:Ljava/lang/Double;

    return-void

    :cond_0
    iput-object p5, v0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;->percentDeviation:Ljava/lang/Double;

    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;Lek/b;Ldk/e;)V
    .locals 2

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;->write$Self(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lek/b;Ldk/e;)V

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;->percentDeviation:Ljava/lang/Double;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    :goto_0
    sget-object v0, Lfk/t;->a:Lfk/t;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;->percentDeviation:Ljava/lang/Double;

    .line 18
    .line 19
    const/4 v1, 0x3

    .line 20
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method


# virtual methods
.method public final getPercentDeviation()Ljava/lang/Double;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;->percentDeviation:Ljava/lang/Double;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setPercentDeviation(Ljava/lang/Double;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;->percentDeviation:Ljava/lang/Double;

    .line 2
    .line 3
    return-void
.end method
