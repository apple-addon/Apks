.class public final enum Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "ErrorCode"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode$WhenMappings;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000e2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000cH\u0000\u00a2\u0006\u0002\u0008\u0010j\u0002\u0008\u0004j\u0002\u0008\u0005j\u0002\u0008\u0006j\u0002\u0008\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\n\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "GeneralError",
        "MaxAttemptExceed",
        "WrongOtp",
        "SendingTooFrequent",
        "SessionExpired",
        "VerificationFailed",
        "ContactApple",
        "getLocalizedErrorMessage",
        "",
        "context",
        "Landroid/content/Context;",
        "carrierName",
        "getLocalizedErrorMessage$AMSUIKit_release",
        "AMSUIKit_release"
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

.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

.field public static final enum ContactApple:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

.field public static final enum GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

.field public static final enum MaxAttemptExceed:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

.field public static final enum SendingTooFrequent:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

.field public static final enum SessionExpired:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

.field public static final enum VerificationFailed:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

.field public static final enum WrongOtp:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;


# direct methods
.method private static final synthetic $values()[Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;
    .locals 7

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->MaxAttemptExceed:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->WrongOtp:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->SendingTooFrequent:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->SessionExpired:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->VerificationFailed:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 12
    .line 13
    sget-object v6, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->ContactApple:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 2
    .line 3
    const-string v1, "GeneralError"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 12
    .line 13
    const-string v1, "MaxAttemptExceed"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->MaxAttemptExceed:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 22
    .line 23
    const-string v1, "WrongOtp"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->WrongOtp:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 32
    .line 33
    const-string v1, "SendingTooFrequent"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->SendingTooFrequent:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 40
    .line 41
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 42
    .line 43
    const-string v1, "SessionExpired"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->SessionExpired:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 50
    .line 51
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 52
    .line 53
    const-string v1, "VerificationFailed"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->VerificationFailed:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 62
    .line 63
    const-string v1, "ContactApple"

    .line 64
    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->ContactApple:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 70
    .line 71
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->$values()[Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->$VALUES:[Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 76
    .line 77
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->$ENTRIES:Lhi/a;

    .line 82
    .line 83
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
            "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->$VALUES:[Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getLocalizedErrorMessage$AMSUIKit_release(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    aget p0, v0, p0

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    const-string v1, "getString(...)"

    .line 16
    .line 17
    packed-switch p0, :pswitch_data_0

    .line 18
    .line 19
    .line 20
    new-instance p0, Lai/n;

    .line 21
    .line 22
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :pswitch_0
    if-eqz p2, :cond_1

    .line 27
    .line 28
    sget p0, Lcom/apple/applemediaservices/amsuikit/R$string;->error_contact_apple:I

    .line 29
    .line 30
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {p1, p0, p2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-nez p0, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-object p0

    .line 42
    :cond_1
    :goto_0
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 43
    .line 44
    invoke-virtual {p0, p1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->getLocalizedErrorMessage$AMSUIKit_release(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0

    .line 49
    :pswitch_1
    if-eqz p2, :cond_3

    .line 50
    .line 51
    sget p0, Lcom/apple/applemediaservices/amsuikit/R$string;->error_verification_failed:I

    .line 52
    .line 53
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-virtual {p1, p0, p2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    if-nez p0, :cond_2

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    return-object p0

    .line 65
    :cond_3
    :goto_1
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->GeneralError:Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;

    .line 66
    .line 67
    invoke-virtual {p0, p1, v0}, Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError$ErrorCode;->getLocalizedErrorMessage$AMSUIKit_release(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0

    .line 72
    :pswitch_2
    sget p0, Lcom/apple/applemediaservices/amsuikit/R$string;->error_session_expired:I

    .line 73
    .line 74
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    return-object p0

    .line 82
    :pswitch_3
    sget p0, Lcom/apple/applemediaservices/amsuikit/R$string;->error_sending_too_frequent:I

    .line 83
    .line 84
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    return-object p0

    .line 92
    :pswitch_4
    sget p0, Lcom/apple/applemediaservices/amsuikit/R$string;->error_wrong_otp:I

    .line 93
    .line 94
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    return-object p0

    .line 102
    :pswitch_5
    sget p0, Lcom/apple/applemediaservices/amsuikit/R$string;->error_max_attempt_exceed:I

    .line 103
    .line 104
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    return-object p0

    .line 112
    :pswitch_6
    sget p0, Lcom/apple/applemediaservices/amsuikit/R$string;->error_general_error:I

    .line 113
    .line 114
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    return-object p0

    .line 122
    nop

    .line 123
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
