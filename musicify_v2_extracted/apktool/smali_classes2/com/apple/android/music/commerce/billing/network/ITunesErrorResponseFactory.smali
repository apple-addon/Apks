.class public final Lcom/apple/android/music/commerce/billing/network/ITunesErrorResponseFactory;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/billing/network/ITunesErrorResponseFactory;",
        "",
        "<init>",
        "()V",
        "createBabyTokenApiResponse",
        "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;",
        "code",
        "",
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
.field public static final $stable:I

.field public static final INSTANCE:Lcom/apple/android/music/commerce/billing/network/ITunesErrorResponseFactory;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/billing/network/ITunesErrorResponseFactory;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/commerce/billing/network/ITunesErrorResponseFactory;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/commerce/billing/network/ITunesErrorResponseFactory;->INSTANCE:Lcom/apple/android/music/commerce/billing/network/ITunesErrorResponseFactory;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final createBabyTokenApiResponse(I)Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;
    .locals 9

    .line 1
    new-instance p0, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 7
    .line 8
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-static {p1}, LN5/b0;->m(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-static {p1}, LN5/b0;->e(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v6, 0x0

    .line 22
    const/4 v1, 0x0

    .line 23
    const/16 v7, 0x25

    .line 24
    .line 25
    const/4 v8, 0x0

    .line 26
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 27
    .line 28
    .line 29
    filled-new-array {v0}, [Lcom/apple/android/music/mediaapi/models/Error;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->setErrors([Lcom/apple/android/music/mediaapi/models/Error;)V

    .line 34
    .line 35
    .line 36
    return-object p0
.end method
