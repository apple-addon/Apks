.class public final Lcom/apple/android/music/mediaapi/models/internals/ContentRating;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/internals/ContentRating$$serializer;,
        Lcom/apple/android/music/mediaapi/models/internals/ContentRating$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\r\u0008\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001d\u001eB%\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008B9\u0008\u0010\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u0007\u0010\u000cJ\'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0019\u001a\u0004\u0008\u001c\u0010\u001b\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/ContentRating;",
        "Ljava/io/Serializable;",
        "",
        "name",
        "",
        "value",
        "rank",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/internals/ContentRating;Lek/b;Ldk/e;)V",
        "write$Self",
        "Ljava/lang/String;",
        "getName",
        "()Ljava/lang/String;",
        "Ljava/lang/Integer;",
        "getValue",
        "()Ljava/lang/Integer;",
        "getRank",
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
.field public static final Companion:Lcom/apple/android/music/mediaapi/models/internals/ContentRating$Companion;

.field public static final EXPLICIT_VALUE:Ljava/lang/String; = "explicit"

.field public static final RIAA_CONTENT_RATING_EXPLICIT:I = 0x1f4

.field public static final RIAA_SYSTEM:Ljava/lang/String; = "riaa"


# instance fields
.field private final name:Ljava/lang/String;

.field private final rank:Ljava/lang/Integer;

.field private final value:Ljava/lang/Integer;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/ContentRating$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/ContentRating$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/ContentRating;->Companion:Lcom/apple/android/music/mediaapi/models/internals/ContentRating$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lfk/k0;)V
    .locals 1

    and-int/lit8 p5, p1, 0x7

    const/4 v0, 0x7

    if-ne v0, p5, :cond_0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/ContentRating;->name:Ljava/lang/String;

    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/ContentRating;->value:Ljava/lang/Integer;

    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/ContentRating;->rank:Ljava/lang/Integer;

    return-void

    :cond_0
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/ContentRating$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/ContentRating$$serializer;

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/ContentRating$$serializer;->getDescriptor()Ldk/e;

    move-result-object p0

    invoke-static {p1, v0, p0}, LJi/e;->h(IILdk/e;)V

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/ContentRating;->name:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/ContentRating;->value:Ljava/lang/Integer;

    .line 4
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/ContentRating;->rank:Ljava/lang/Integer;

    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/internals/ContentRating;Lek/b;Ldk/e;)V
    .locals 3

    .line 1
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/ContentRating;->name:Ljava/lang/String;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    sget-object v0, Lfk/J;->a:Lfk/J;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/ContentRating;->value:Ljava/lang/Integer;

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ContentRating;->rank:Ljava/lang/Integer;

    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final getName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ContentRating;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRank()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ContentRating;->rank:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getValue()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ContentRating;->value:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method
