.class public final enum Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "StatusCode"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\r\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005j\u0002\u0008\u0006j\u0002\u0008\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "Success",
        "Unknown",
        "FailedToStart",
        "Cancelled",
        "StoreFrontChanged",
        "InvalidCredentials",
        "NeedsHSA2VerificationCode",
        "NotAgreedToTerms",
        "NotITunesStoreAccount",
        "NotYetBeenUsedWithAppStore",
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
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

.field public static final enum Cancelled:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

.field public static final enum FailedToStart:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

.field public static final enum InvalidCredentials:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

.field public static final enum NeedsHSA2VerificationCode:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

.field public static final enum NotAgreedToTerms:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

.field public static final enum NotITunesStoreAccount:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

.field public static final enum NotYetBeenUsedWithAppStore:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

.field public static final enum StoreFrontChanged:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

.field public static final enum Success:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

.field public static final enum Unknown:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;


# direct methods
.method private static final synthetic $values()[Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;
    .locals 10

    .line 1
    sget-object v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->Success:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->Unknown:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->FailedToStart:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->Cancelled:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->StoreFrontChanged:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->InvalidCredentials:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 12
    .line 13
    sget-object v6, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->NeedsHSA2VerificationCode:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 14
    .line 15
    sget-object v7, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->NotAgreedToTerms:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 16
    .line 17
    sget-object v8, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->NotITunesStoreAccount:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 18
    .line 19
    sget-object v9, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->NotYetBeenUsedWithAppStore:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 20
    .line 21
    filled-new-array/range {v0 .. v9}, [Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 2
    .line 3
    const-string v1, "Success"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->Success:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 12
    .line 13
    const-string v1, "Unknown"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->Unknown:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 22
    .line 23
    const-string v1, "FailedToStart"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->FailedToStart:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 32
    .line 33
    const-string v1, "Cancelled"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->Cancelled:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 40
    .line 41
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 42
    .line 43
    const-string v1, "StoreFrontChanged"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->StoreFrontChanged:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 50
    .line 51
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 52
    .line 53
    const-string v1, "InvalidCredentials"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->InvalidCredentials:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 62
    .line 63
    const-string v1, "NeedsHSA2VerificationCode"

    .line 64
    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->NeedsHSA2VerificationCode:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 70
    .line 71
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 72
    .line 73
    const-string v1, "NotAgreedToTerms"

    .line 74
    .line 75
    const/4 v2, 0x7

    .line 76
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;-><init>(Ljava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->NotAgreedToTerms:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 80
    .line 81
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 82
    .line 83
    const-string v1, "NotITunesStoreAccount"

    .line 84
    .line 85
    const/16 v2, 0x8

    .line 86
    .line 87
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;-><init>(Ljava/lang/String;I)V

    .line 88
    .line 89
    .line 90
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->NotITunesStoreAccount:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 91
    .line 92
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 93
    .line 94
    const-string v1, "NotYetBeenUsedWithAppStore"

    .line 95
    .line 96
    const/16 v2, 0x9

    .line 97
    .line 98
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;-><init>(Ljava/lang/String;I)V

    .line 99
    .line 100
    .line 101
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->NotYetBeenUsedWithAppStore:Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 102
    .line 103
    invoke-static {}, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->$values()[Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->$VALUES:[Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 108
    .line 109
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->$ENTRIES:Lhi/a;

    .line 114
    .line 115
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getEntries()Lhi/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lhi/a<",
            "Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;->$VALUES:[Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/storeapi/model/responses/AuthenticateStatus$StatusCode;

    .line 8
    .line 9
    return-object v0
.end method
