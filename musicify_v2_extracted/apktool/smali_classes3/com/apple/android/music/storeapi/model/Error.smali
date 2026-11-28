.class public final enum Lcom/apple/android/music/storeapi/model/Error;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/storeapi/model/Error;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0010\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005j\u0002\u0008\u0006j\u0002\u0008\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/Error;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "Success",
        "DefaultFailure",
        "NotImplemented",
        "AuthInProgress",
        "AuthCancelled",
        "AuthCreateAccount",
        "AuthNoMoreRetries",
        "HttpRequestFailed",
        "NoHSA2Code",
        "NotAgreedToTerms",
        "NoITunesAccount",
        "NotYetBeenUsedWithAppStore",
        "ReAuthCancelled",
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

.field private static final synthetic $VALUES:[Lcom/apple/android/music/storeapi/model/Error;

.field public static final enum AuthCancelled:Lcom/apple/android/music/storeapi/model/Error;

.field public static final enum AuthCreateAccount:Lcom/apple/android/music/storeapi/model/Error;

.field public static final enum AuthInProgress:Lcom/apple/android/music/storeapi/model/Error;

.field public static final enum AuthNoMoreRetries:Lcom/apple/android/music/storeapi/model/Error;

.field public static final enum DefaultFailure:Lcom/apple/android/music/storeapi/model/Error;

.field public static final enum HttpRequestFailed:Lcom/apple/android/music/storeapi/model/Error;

.field public static final enum NoHSA2Code:Lcom/apple/android/music/storeapi/model/Error;

.field public static final enum NoITunesAccount:Lcom/apple/android/music/storeapi/model/Error;

.field public static final enum NotAgreedToTerms:Lcom/apple/android/music/storeapi/model/Error;

.field public static final enum NotImplemented:Lcom/apple/android/music/storeapi/model/Error;

.field public static final enum NotYetBeenUsedWithAppStore:Lcom/apple/android/music/storeapi/model/Error;

.field public static final enum ReAuthCancelled:Lcom/apple/android/music/storeapi/model/Error;

.field public static final enum Success:Lcom/apple/android/music/storeapi/model/Error;


# direct methods
.method private static final synthetic $values()[Lcom/apple/android/music/storeapi/model/Error;
    .locals 13

    .line 1
    sget-object v0, Lcom/apple/android/music/storeapi/model/Error;->Success:Lcom/apple/android/music/storeapi/model/Error;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/storeapi/model/Error;->DefaultFailure:Lcom/apple/android/music/storeapi/model/Error;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/storeapi/model/Error;->NotImplemented:Lcom/apple/android/music/storeapi/model/Error;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/storeapi/model/Error;->AuthInProgress:Lcom/apple/android/music/storeapi/model/Error;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/storeapi/model/Error;->AuthCancelled:Lcom/apple/android/music/storeapi/model/Error;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/android/music/storeapi/model/Error;->AuthCreateAccount:Lcom/apple/android/music/storeapi/model/Error;

    .line 12
    .line 13
    sget-object v6, Lcom/apple/android/music/storeapi/model/Error;->AuthNoMoreRetries:Lcom/apple/android/music/storeapi/model/Error;

    .line 14
    .line 15
    sget-object v7, Lcom/apple/android/music/storeapi/model/Error;->HttpRequestFailed:Lcom/apple/android/music/storeapi/model/Error;

    .line 16
    .line 17
    sget-object v8, Lcom/apple/android/music/storeapi/model/Error;->NoHSA2Code:Lcom/apple/android/music/storeapi/model/Error;

    .line 18
    .line 19
    sget-object v9, Lcom/apple/android/music/storeapi/model/Error;->NotAgreedToTerms:Lcom/apple/android/music/storeapi/model/Error;

    .line 20
    .line 21
    sget-object v10, Lcom/apple/android/music/storeapi/model/Error;->NoITunesAccount:Lcom/apple/android/music/storeapi/model/Error;

    .line 22
    .line 23
    sget-object v11, Lcom/apple/android/music/storeapi/model/Error;->NotYetBeenUsedWithAppStore:Lcom/apple/android/music/storeapi/model/Error;

    .line 24
    .line 25
    sget-object v12, Lcom/apple/android/music/storeapi/model/Error;->ReAuthCancelled:Lcom/apple/android/music/storeapi/model/Error;

    .line 26
    .line 27
    filled-new-array/range {v0 .. v12}, [Lcom/apple/android/music/storeapi/model/Error;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/Error;

    .line 2
    .line 3
    const-string v1, "Success"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/Error;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/storeapi/model/Error;->Success:Lcom/apple/android/music/storeapi/model/Error;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/storeapi/model/Error;

    .line 12
    .line 13
    const-string v1, "DefaultFailure"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/Error;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/android/music/storeapi/model/Error;->DefaultFailure:Lcom/apple/android/music/storeapi/model/Error;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/storeapi/model/Error;

    .line 22
    .line 23
    const-string v1, "NotImplemented"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/Error;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/android/music/storeapi/model/Error;->NotImplemented:Lcom/apple/android/music/storeapi/model/Error;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/android/music/storeapi/model/Error;

    .line 32
    .line 33
    const-string v1, "AuthInProgress"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/Error;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/apple/android/music/storeapi/model/Error;->AuthInProgress:Lcom/apple/android/music/storeapi/model/Error;

    .line 40
    .line 41
    new-instance v0, Lcom/apple/android/music/storeapi/model/Error;

    .line 42
    .line 43
    const-string v1, "AuthCancelled"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/Error;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/apple/android/music/storeapi/model/Error;->AuthCancelled:Lcom/apple/android/music/storeapi/model/Error;

    .line 50
    .line 51
    new-instance v0, Lcom/apple/android/music/storeapi/model/Error;

    .line 52
    .line 53
    const-string v1, "AuthCreateAccount"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/Error;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/android/music/storeapi/model/Error;->AuthCreateAccount:Lcom/apple/android/music/storeapi/model/Error;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/android/music/storeapi/model/Error;

    .line 62
    .line 63
    const-string v1, "AuthNoMoreRetries"

    .line 64
    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/Error;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v0, Lcom/apple/android/music/storeapi/model/Error;->AuthNoMoreRetries:Lcom/apple/android/music/storeapi/model/Error;

    .line 70
    .line 71
    new-instance v0, Lcom/apple/android/music/storeapi/model/Error;

    .line 72
    .line 73
    const-string v1, "HttpRequestFailed"

    .line 74
    .line 75
    const/4 v2, 0x7

    .line 76
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/Error;-><init>(Ljava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    sput-object v0, Lcom/apple/android/music/storeapi/model/Error;->HttpRequestFailed:Lcom/apple/android/music/storeapi/model/Error;

    .line 80
    .line 81
    new-instance v0, Lcom/apple/android/music/storeapi/model/Error;

    .line 82
    .line 83
    const-string v1, "NoHSA2Code"

    .line 84
    .line 85
    const/16 v2, 0x8

    .line 86
    .line 87
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/Error;-><init>(Ljava/lang/String;I)V

    .line 88
    .line 89
    .line 90
    sput-object v0, Lcom/apple/android/music/storeapi/model/Error;->NoHSA2Code:Lcom/apple/android/music/storeapi/model/Error;

    .line 91
    .line 92
    new-instance v0, Lcom/apple/android/music/storeapi/model/Error;

    .line 93
    .line 94
    const-string v1, "NotAgreedToTerms"

    .line 95
    .line 96
    const/16 v2, 0x9

    .line 97
    .line 98
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/Error;-><init>(Ljava/lang/String;I)V

    .line 99
    .line 100
    .line 101
    sput-object v0, Lcom/apple/android/music/storeapi/model/Error;->NotAgreedToTerms:Lcom/apple/android/music/storeapi/model/Error;

    .line 102
    .line 103
    new-instance v0, Lcom/apple/android/music/storeapi/model/Error;

    .line 104
    .line 105
    const-string v1, "NoITunesAccount"

    .line 106
    .line 107
    const/16 v2, 0xa

    .line 108
    .line 109
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/Error;-><init>(Ljava/lang/String;I)V

    .line 110
    .line 111
    .line 112
    sput-object v0, Lcom/apple/android/music/storeapi/model/Error;->NoITunesAccount:Lcom/apple/android/music/storeapi/model/Error;

    .line 113
    .line 114
    new-instance v0, Lcom/apple/android/music/storeapi/model/Error;

    .line 115
    .line 116
    const-string v1, "NotYetBeenUsedWithAppStore"

    .line 117
    .line 118
    const/16 v2, 0xb

    .line 119
    .line 120
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/Error;-><init>(Ljava/lang/String;I)V

    .line 121
    .line 122
    .line 123
    sput-object v0, Lcom/apple/android/music/storeapi/model/Error;->NotYetBeenUsedWithAppStore:Lcom/apple/android/music/storeapi/model/Error;

    .line 124
    .line 125
    new-instance v0, Lcom/apple/android/music/storeapi/model/Error;

    .line 126
    .line 127
    const-string v1, "ReAuthCancelled"

    .line 128
    .line 129
    const/16 v2, 0xc

    .line 130
    .line 131
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/Error;-><init>(Ljava/lang/String;I)V

    .line 132
    .line 133
    .line 134
    sput-object v0, Lcom/apple/android/music/storeapi/model/Error;->ReAuthCancelled:Lcom/apple/android/music/storeapi/model/Error;

    .line 135
    .line 136
    invoke-static {}, Lcom/apple/android/music/storeapi/model/Error;->$values()[Lcom/apple/android/music/storeapi/model/Error;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    sput-object v0, Lcom/apple/android/music/storeapi/model/Error;->$VALUES:[Lcom/apple/android/music/storeapi/model/Error;

    .line 141
    .line 142
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    sput-object v0, Lcom/apple/android/music/storeapi/model/Error;->$ENTRIES:Lhi/a;

    .line 147
    .line 148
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
            "Lcom/apple/android/music/storeapi/model/Error;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/storeapi/model/Error;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/Error;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/storeapi/model/Error;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/storeapi/model/Error;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/storeapi/model/Error;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/storeapi/model/Error;->$VALUES:[Lcom/apple/android/music/storeapi/model/Error;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/storeapi/model/Error;

    .line 8
    .line 9
    return-object v0
.end method
