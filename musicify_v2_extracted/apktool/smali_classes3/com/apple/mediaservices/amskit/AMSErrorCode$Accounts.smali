.class public final enum Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/AMSErrorCode;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/AMSErrorCode;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "Accounts"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;",
        ">;",
        "Lcom/apple/mediaservices/amskit/AMSErrorCode;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0081\u0002\u0018\u00002\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008R\u0014\u0010\u0017\u001a\u00020\u00188VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0019\u0010\u001aj\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012j\u0002\u0008\u0013j\u0002\u0008\u0014j\u0002\u0008\u0015j\u0002\u0008\u0016\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;",
        "Lcom/apple/mediaservices/amskit/AMSErrorCode;",
        "",
        "value",
        "",
        "<init>",
        "(Ljava/lang/String;II)V",
        "getValue",
        "()I",
        "NoAccount",
        "AuthenticationFailed",
        "SaveAccountFailed",
        "FetchAccountImageFailed",
        "UnderlyingAppleError",
        "MismatchAccount",
        "UnsupportedRegion",
        "AcceptPrivacyFailed",
        "MismatchAccountIdentifier",
        "InvalidAccountState",
        "MismatchAccountDSID",
        "CommerceAuthenticationFailed",
        "LogoutFailed",
        "AccountRemoveFailed",
        "category",
        "Lcom/apple/mediaservices/amskit/AMSException$Category;",
        "getCategory",
        "()Lcom/apple/mediaservices/amskit/AMSException$Category;",
        "AMSKit_fullRelease"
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

.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

.field public static final enum AcceptPrivacyFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

.field public static final enum AccountRemoveFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

.field public static final enum AuthenticationFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

.field public static final enum CommerceAuthenticationFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

.field public static final enum FetchAccountImageFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

.field public static final enum InvalidAccountState:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

.field public static final enum LogoutFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

.field public static final enum MismatchAccount:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

.field public static final enum MismatchAccountDSID:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

.field public static final enum MismatchAccountIdentifier:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

.field public static final enum NoAccount:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

.field public static final enum SaveAccountFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

.field public static final enum UnderlyingAppleError:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

.field public static final enum UnsupportedRegion:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;


# instance fields
.field private final value:I


# direct methods
.method private static final synthetic $values()[Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;
    .locals 14

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->NoAccount:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->AuthenticationFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->SaveAccountFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->FetchAccountImageFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->UnderlyingAppleError:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->MismatchAccount:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 12
    .line 13
    sget-object v6, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->UnsupportedRegion:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 14
    .line 15
    sget-object v7, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->AcceptPrivacyFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 16
    .line 17
    sget-object v8, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->MismatchAccountIdentifier:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 18
    .line 19
    sget-object v9, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->InvalidAccountState:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 20
    .line 21
    sget-object v10, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->MismatchAccountDSID:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 22
    .line 23
    sget-object v11, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->CommerceAuthenticationFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 24
    .line 25
    sget-object v12, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->LogoutFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 26
    .line 27
    sget-object v13, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->AccountRemoveFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 28
    .line 29
    filled-new-array/range {v0 .. v13}, [Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 2
    .line 3
    const/16 v1, 0x64

    .line 4
    .line 5
    const-string v2, "NoAccount"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;-><init>(Ljava/lang/String;II)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->NoAccount:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 12
    .line 13
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 14
    .line 15
    const/16 v1, 0x65

    .line 16
    .line 17
    const-string v2, "AuthenticationFailed"

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;-><init>(Ljava/lang/String;II)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->AuthenticationFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 24
    .line 25
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 26
    .line 27
    const/16 v1, 0x66

    .line 28
    .line 29
    const-string v2, "SaveAccountFailed"

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;-><init>(Ljava/lang/String;II)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->SaveAccountFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 36
    .line 37
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 38
    .line 39
    const/16 v1, 0x67

    .line 40
    .line 41
    const-string v2, "FetchAccountImageFailed"

    .line 42
    .line 43
    const/4 v3, 0x3

    .line 44
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;-><init>(Ljava/lang/String;II)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->FetchAccountImageFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 48
    .line 49
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 50
    .line 51
    const/16 v1, 0x68

    .line 52
    .line 53
    const-string v2, "UnderlyingAppleError"

    .line 54
    .line 55
    const/4 v3, 0x4

    .line 56
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->UnderlyingAppleError:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 62
    .line 63
    const/16 v1, 0x6a

    .line 64
    .line 65
    const-string v2, "MismatchAccount"

    .line 66
    .line 67
    const/4 v3, 0x5

    .line 68
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;-><init>(Ljava/lang/String;II)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->MismatchAccount:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 72
    .line 73
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 74
    .line 75
    const/16 v1, 0x6b

    .line 76
    .line 77
    const-string v2, "UnsupportedRegion"

    .line 78
    .line 79
    const/4 v3, 0x6

    .line 80
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;-><init>(Ljava/lang/String;II)V

    .line 81
    .line 82
    .line 83
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->UnsupportedRegion:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 84
    .line 85
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 86
    .line 87
    const/16 v1, 0x6c

    .line 88
    .line 89
    const-string v2, "AcceptPrivacyFailed"

    .line 90
    .line 91
    const/4 v3, 0x7

    .line 92
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;-><init>(Ljava/lang/String;II)V

    .line 93
    .line 94
    .line 95
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->AcceptPrivacyFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 96
    .line 97
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 98
    .line 99
    const/16 v1, 0x6d

    .line 100
    .line 101
    const-string v2, "MismatchAccountIdentifier"

    .line 102
    .line 103
    const/16 v3, 0x8

    .line 104
    .line 105
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;-><init>(Ljava/lang/String;II)V

    .line 106
    .line 107
    .line 108
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->MismatchAccountIdentifier:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 109
    .line 110
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 111
    .line 112
    const/16 v1, 0x6e

    .line 113
    .line 114
    const-string v2, "InvalidAccountState"

    .line 115
    .line 116
    const/16 v3, 0x9

    .line 117
    .line 118
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;-><init>(Ljava/lang/String;II)V

    .line 119
    .line 120
    .line 121
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->InvalidAccountState:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 122
    .line 123
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 124
    .line 125
    const/16 v1, 0x6f

    .line 126
    .line 127
    const-string v2, "MismatchAccountDSID"

    .line 128
    .line 129
    const/16 v3, 0xa

    .line 130
    .line 131
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;-><init>(Ljava/lang/String;II)V

    .line 132
    .line 133
    .line 134
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->MismatchAccountDSID:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 135
    .line 136
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 137
    .line 138
    const/16 v1, 0x70

    .line 139
    .line 140
    const-string v2, "CommerceAuthenticationFailed"

    .line 141
    .line 142
    const/16 v3, 0xb

    .line 143
    .line 144
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;-><init>(Ljava/lang/String;II)V

    .line 145
    .line 146
    .line 147
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->CommerceAuthenticationFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 148
    .line 149
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 150
    .line 151
    const/16 v1, 0x71

    .line 152
    .line 153
    const-string v2, "LogoutFailed"

    .line 154
    .line 155
    const/16 v3, 0xc

    .line 156
    .line 157
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;-><init>(Ljava/lang/String;II)V

    .line 158
    .line 159
    .line 160
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->LogoutFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 161
    .line 162
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 163
    .line 164
    const/16 v1, 0x72

    .line 165
    .line 166
    const-string v2, "AccountRemoveFailed"

    .line 167
    .line 168
    const/16 v3, 0xd

    .line 169
    .line 170
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;-><init>(Ljava/lang/String;II)V

    .line 171
    .line 172
    .line 173
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->AccountRemoveFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 174
    .line 175
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->$values()[Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->$VALUES:[Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 180
    .line 181
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->$ENTRIES:Lhi/a;

    .line 186
    .line 187
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static getEntries()Lhi/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lhi/a<",
            "Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->$VALUES:[Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getCategory()Lcom/apple/mediaservices/amskit/AMSException$Category;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amskit/AMSException$Category;->Accounts:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 2
    .line 3
    return-object p0
.end method

.method public getValue()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;->value:I

    .line 2
    .line 3
    return p0
.end method
