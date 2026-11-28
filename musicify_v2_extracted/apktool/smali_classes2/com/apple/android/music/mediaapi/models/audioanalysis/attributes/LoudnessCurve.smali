.class public final Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve$$serializer;,
        Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000b\u0008\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B+\u0008\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\u0008\u0002\u0010\u000bJ\'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000c\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R*\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\"\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;",
        "Ljava/io/Serializable;",
        "<init>",
        "()V",
        "",
        "seen0",
        "",
        "",
        "value",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(I[Ljava/lang/Float;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;Lek/b;Ldk/e;)V",
        "write$Self",
        "[Ljava/lang/Float;",
        "getValue",
        "()[Ljava/lang/Float;",
        "setValue",
        "([Ljava/lang/Float;)V",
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

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve$Companion;


# instance fields
.field private value:[Ljava/lang/Float;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;->Companion:Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve$Companion;

    .line 8
    .line 9
    new-instance v0, Lfk/i0;

    .line 10
    .line 11
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 12
    .line 13
    const-class v2, Ljava/lang/Float;

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sget-object v2, Lfk/B;->a:Lfk/B;

    .line 20
    .line 21
    invoke-direct {v0, v1, v2}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 22
    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    new-array v1, v1, [Lbk/c;

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    aput-object v0, v1, v2

    .line 29
    .line 30
    sput-object v1, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;->$childSerializers:[Lbk/c;

    .line 31
    .line 32
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Float;

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;->value:[Ljava/lang/Float;

    return-void
.end method

.method public synthetic constructor <init>(I[Ljava/lang/Float;Lfk/k0;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p1, p1, 0x1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    .line 4
    new-array p1, p1, [Ljava/lang/Float;

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;->value:[Ljava/lang/Float;

    return-void

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;->value:[Ljava/lang/Float;

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;->value:[Ljava/lang/Float;

    .line 12
    .line 13
    new-array v3, v2, [Ljava/lang/Float;

    .line 14
    .line 15
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    :goto_0
    aget-object v0, v0, v2

    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;->value:[Ljava/lang/Float;

    .line 24
    .line 25
    invoke-interface {p1, p2, v2, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method


# virtual methods
.method public final getValue()[Ljava/lang/Float;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;->value:[Ljava/lang/Float;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setValue([Ljava/lang/Float;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/LoudnessCurve;->value:[Ljava/lang/Float;

    .line 2
    .line 3
    return-void
.end method
