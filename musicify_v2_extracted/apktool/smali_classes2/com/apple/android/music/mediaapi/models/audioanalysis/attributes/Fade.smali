.class public Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade$$serializer;,
        Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000c\u0008\u0017\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aB\u001f\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006B/\u0008\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\u0005\u0010\nJ\'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0003\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0016\u0010\u0017R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0004\u0010\u0013\u001a\u0004\u0008\u0018\u0010\u0015\"\u0004\u0008\u0019\u0010\u0017\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;",
        "Ljava/io/Serializable;",
        "",
        "startInMilliseconds",
        "endInMilliseconds",
        "<init>",
        "(Ljava/lang/Integer;Ljava/lang/Integer;)V",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/Integer;Ljava/lang/Integer;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self",
        "(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;Lek/b;Ldk/e;)V",
        "Ljava/lang/Integer;",
        "getStartInMilliseconds",
        "()Ljava/lang/Integer;",
        "setStartInMilliseconds",
        "(Ljava/lang/Integer;)V",
        "getEndInMilliseconds",
        "setEndInMilliseconds",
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
.field public static final Companion:Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade$Companion;


# instance fields
.field private endInMilliseconds:Ljava/lang/Integer;

.field private startInMilliseconds:Ljava/lang/Integer;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->Companion:Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x3

    invoke-direct {p0, v0, v0, v1, v0}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Integer;Ljava/lang/Integer;Lfk/k0;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p4, p1, 0x1

    const/4 v0, 0x0

    if-nez p4, :cond_0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->startInMilliseconds:Ljava/lang/Integer;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->startInMilliseconds:Ljava/lang/Integer;

    :goto_0
    and-int/lit8 p1, p1, 0x2

    if-nez p1, :cond_1

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->endInMilliseconds:Ljava/lang/Integer;

    return-void

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->endInMilliseconds:Ljava/lang/Integer;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->startInMilliseconds:Ljava/lang/Integer;

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->endInMilliseconds:Ljava/lang/Integer;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Integer;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p4, p3, 0x1

    const/4 v0, 0x0

    if-eqz p4, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    move-object p2, v0

    .line 4
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;)V

    return-void
.end method

.method public static final synthetic write$Self(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;Lek/b;Ldk/e;)V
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
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->startInMilliseconds:Ljava/lang/Integer;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    sget-object v0, Lfk/J;->a:Lfk/J;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->startInMilliseconds:Ljava/lang/Integer;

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
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->endInMilliseconds:Ljava/lang/Integer;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    :goto_1
    sget-object v0, Lfk/J;->a:Lfk/J;

    .line 32
    .line 33
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->endInMilliseconds:Ljava/lang/Integer;

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    :cond_3
    return-void
.end method


# virtual methods
.method public final getEndInMilliseconds()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->endInMilliseconds:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStartInMilliseconds()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->startInMilliseconds:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setEndInMilliseconds(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->endInMilliseconds:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public final setStartInMilliseconds(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Fade;->startInMilliseconds:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method
