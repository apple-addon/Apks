.class public final Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest$$serializer;,
        Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000e\u0008\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f\u001eB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B/\u0008\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u0002\u0010\u000cJ\'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u001a\u0012\u0004\u0008\u001b\u0010\u0003R\u001e\u0010\t\u001a\u0004\u0018\u00010\u00088\u0002@\u0002X\u0083\u000e\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u001c\u0012\u0004\u0008\u001d\u0010\u0003\u00a8\u0006 "
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;",
        "Ljava/io/Serializable;",
        "<init>",
        "()V",
        "",
        "seen0",
        "",
        "country",
        "",
        "under13",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Ljava/lang/Boolean;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$StoreApi_musicRelease",
        "(Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;Lek/b;Ldk/e;)V",
        "write$Self",
        "setCountry",
        "(Ljava/lang/String;)V",
        "setUnder13",
        "(Z)V",
        "Ljava/lang/String;",
        "getCountry$annotations",
        "Ljava/lang/Boolean;",
        "getUnder13$annotations",
        "Companion",
        "$serializer",
        "StoreApi_musicRelease"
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
.field public static final Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest$Companion;


# instance fields
.field private country:Ljava/lang/String;

.field private under13:Ljava/lang/Boolean;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/Boolean;Lfk/k0;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p4, p1, 0x1

    const/4 v0, 0x0

    if-nez p4, :cond_0

    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;->country:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;->country:Ljava/lang/String;

    :goto_0
    and-int/lit8 p1, p1, 0x2

    if-nez p1, :cond_1

    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;->under13:Ljava/lang/Boolean;

    return-void

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;->under13:Ljava/lang/Boolean;

    return-void
.end method

.method private static synthetic getCountry$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private static synthetic getUnder13$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$StoreApi_musicRelease(Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;Lek/b;Ldk/e;)V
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
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;->country:Ljava/lang/String;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;->country:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;->under13:Ljava/lang/Boolean;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    :goto_1
    sget-object v0, Lfk/h;->a:Lfk/h;

    .line 32
    .line 33
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;->under13:Ljava/lang/Boolean;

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
.method public final setCountry(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;->country:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setUnder13(Z)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;->under13:Ljava/lang/Boolean;

    .line 6
    .line 7
    return-void
.end method
