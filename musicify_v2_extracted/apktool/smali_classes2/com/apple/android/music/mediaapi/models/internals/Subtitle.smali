.class public final Lcom/apple/android/music/mediaapi/models/internals/Subtitle;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/internals/Subtitle$$serializer;,
        Lcom/apple/android/music/mediaapi/models/internals/Subtitle$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\t\u0008\u0007\u0018\u0000 \u00172\u00020\u0001:\u0002\u0018\u0017B\u0011\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B%\u0008\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\u0004\u0010\nJ\'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/Subtitle;",
        "Ljava/io/Serializable;",
        "",
        "stringForDisplay",
        "<init>",
        "(Ljava/lang/String;)V",
        "",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/internals/Subtitle;Lek/b;Ldk/e;)V",
        "write$Self",
        "Ljava/lang/String;",
        "getStringForDisplay",
        "()Ljava/lang/String;",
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
.field public static final Companion:Lcom/apple/android/music/mediaapi/models/internals/Subtitle$Companion;


# instance fields
.field private final stringForDisplay:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/Subtitle$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Subtitle$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/Subtitle;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Subtitle$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Lfk/k0;)V
    .locals 1

    and-int/lit8 p3, p1, 0x1

    const/4 v0, 0x1

    if-ne v0, p3, :cond_0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Subtitle;->stringForDisplay:Ljava/lang/String;

    return-void

    :cond_0
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/Subtitle$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Subtitle$$serializer;

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Subtitle$$serializer;->getDescriptor()Ldk/e;

    move-result-object p0

    invoke-static {p1, v0, p0}, LJi/e;->h(IILdk/e;)V

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Subtitle;->stringForDisplay:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/internals/Subtitle;Lek/b;Ldk/e;)V
    .locals 2

    .line 1
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Subtitle;->stringForDisplay:Ljava/lang/String;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final getStringForDisplay()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Subtitle;->stringForDisplay:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
