.class public Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse$$serializer;,
        Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0016\u0008\u0017\u0018\u0000 )2\u00020\u0001:\u0002*)B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003BI\u0008\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0007\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\n\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\u0008\u0002\u0010\u000fJ\'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0007\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0006\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001a\"\u0004\u0008\u001b\u0010\u001cR*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\t\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u001f\"\u0004\u0008 \u0010!R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000b\u0010\"\u001a\u0004\u0008#\u0010$\"\u0004\u0008%\u0010&R$\u0010\u000c\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000c\u0010\"\u001a\u0004\u0008\'\u0010$\"\u0004\u0008(\u0010&\u00a8\u0006+"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;",
        "",
        "<init>",
        "()V",
        "",
        "seen0",
        "responseCode",
        "",
        "Lcom/apple/android/music/mediaapi/models/Error;",
        "errors",
        "",
        "error",
        "code",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self",
        "(Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;Lek/b;Ldk/e;)V",
        "Ljava/lang/Integer;",
        "getResponseCode",
        "()Ljava/lang/Integer;",
        "setResponseCode",
        "(Ljava/lang/Integer;)V",
        "[Lcom/apple/android/music/mediaapi/models/Error;",
        "getErrors",
        "()[Lcom/apple/android/music/mediaapi/models/Error;",
        "setErrors",
        "([Lcom/apple/android/music/mediaapi/models/Error;)V",
        "Ljava/lang/String;",
        "getError",
        "()Ljava/lang/String;",
        "setError",
        "(Ljava/lang/String;)V",
        "getCode",
        "setCode",
        "Companion",
        "$serializer",
        "app_fuseRelease"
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

.field public static final $stable:I

.field public static final Companion:Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse$Companion;


# instance fields
.field private code:Ljava/lang/String;

.field private error:Ljava/lang/String;

.field private errors:[Lcom/apple/android/music/mediaapi/models/Error;

.field private responseCode:Ljava/lang/Integer;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->Companion:Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse$Companion;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->$stable:I

    .line 12
    .line 13
    new-instance v0, Lfk/i0;

    .line 14
    .line 15
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 16
    .line 17
    const-class v3, Lcom/apple/android/music/mediaapi/models/Error;

    .line 18
    .line 19
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Error$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/Error$$serializer;

    .line 24
    .line 25
    invoke-direct {v0, v2, v3}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 26
    .line 27
    .line 28
    const/4 v2, 0x4

    .line 29
    new-array v2, v2, [Lbk/c;

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    aput-object v1, v2, v3

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    aput-object v0, v2, v3

    .line 36
    .line 37
    const/4 v0, 0x2

    .line 38
    aput-object v1, v2, v0

    .line 39
    .line 40
    const/4 v0, 0x3

    .line 41
    aput-object v1, v2, v0

    .line 42
    .line 43
    sput-object v2, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->$childSerializers:[Lbk/c;

    .line 44
    .line 45
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p6, p1, 0x1

    const/4 v0, 0x0

    if-nez p6, :cond_0

    iput-object v0, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->responseCode:Ljava/lang/Integer;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->responseCode:Ljava/lang/Integer;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v0, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-object v0, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->error:Ljava/lang/String;

    goto :goto_2

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->error:Ljava/lang/String;

    :goto_2
    and-int/lit8 p1, p1, 0x8

    if-nez p1, :cond_3

    iput-object v0, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->code:Ljava/lang/String;

    return-void

    :cond_3
    iput-object p5, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->code:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic write$Self(Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->$childSerializers:[Lbk/c;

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
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->responseCode:Ljava/lang/Integer;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    :goto_0
    sget-object v1, Lfk/J;->a:Lfk/J;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->responseCode:Ljava/lang/Integer;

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
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    :goto_1
    const/4 v1, 0x1

    .line 34
    aget-object v0, v0, v1

    .line 35
    .line 36
    iget-object v2, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 37
    .line 38
    invoke-interface {p1, p2, v1, v0, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_4

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->error:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v0, :cond_5

    .line 51
    .line 52
    :goto_2
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 53
    .line 54
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->error:Ljava/lang/String;

    .line 55
    .line 56
    const/4 v2, 0x2

    .line 57
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_6

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->code:Ljava/lang/String;

    .line 68
    .line 69
    if-eqz v0, :cond_7

    .line 70
    .line 71
    :goto_3
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 72
    .line 73
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->code:Ljava/lang/String;

    .line 74
    .line 75
    const/4 v1, 0x3

    .line 76
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :cond_7
    return-void
.end method


# virtual methods
.method public final getCode()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->code:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getError()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->error:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getErrors()[Lcom/apple/android/music/mediaapi/models/Error;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getResponseCode()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->responseCode:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setCode(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->code:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setError(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->error:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setErrors([Lcom/apple/android/music/mediaapi/models/Error;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 2
    .line 3
    return-void
.end method

.method public final setResponseCode(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->responseCode:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method
