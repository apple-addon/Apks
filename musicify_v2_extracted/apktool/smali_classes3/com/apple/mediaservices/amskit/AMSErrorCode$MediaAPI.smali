.class public final enum Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;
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
    name = "MediaAPI"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;",
        ">;",
        "Lcom/apple/mediaservices/amskit/AMSErrorCode;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0081\u0002\u0018\u00002\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0016\u0010\u0017j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012j\u0002\u0008\u0013\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;",
        "Lcom/apple/mediaservices/amskit/AMSErrorCode;",
        "",
        "value",
        "",
        "<init>",
        "(Ljava/lang/String;II)V",
        "getValue",
        "()I",
        "MediaTokenServiceDisabled",
        "MediaTokenExpired",
        "MediaTokenRequestThrottled",
        "MediaTokenInvalid",
        "MediaBuildURLFailed",
        "MediaResourceNotFound",
        "MediaTokenLoadFailed",
        "MediaTokenSaveFailed",
        "NoStorefront",
        "ParseTokenFailed",
        "MediaTokenFetchFailed",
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

.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

.field public static final enum MediaBuildURLFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

.field public static final enum MediaResourceNotFound:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

.field public static final enum MediaTokenExpired:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

.field public static final enum MediaTokenFetchFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

.field public static final enum MediaTokenInvalid:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

.field public static final enum MediaTokenLoadFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

.field public static final enum MediaTokenRequestThrottled:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

.field public static final enum MediaTokenSaveFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

.field public static final enum MediaTokenServiceDisabled:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

.field public static final enum NoStorefront:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

.field public static final enum ParseTokenFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;


# instance fields
.field private final value:I


# direct methods
.method private static final synthetic $values()[Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;
    .locals 11

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->MediaTokenServiceDisabled:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->MediaTokenExpired:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->MediaTokenRequestThrottled:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->MediaTokenInvalid:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->MediaBuildURLFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->MediaResourceNotFound:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 12
    .line 13
    sget-object v6, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->MediaTokenLoadFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 14
    .line 15
    sget-object v7, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->MediaTokenSaveFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 16
    .line 17
    sget-object v8, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->NoStorefront:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 18
    .line 19
    sget-object v9, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->ParseTokenFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 20
    .line 21
    sget-object v10, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->MediaTokenFetchFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 22
    .line 23
    filled-new-array/range {v0 .. v10}, [Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 2
    .line 3
    const/16 v1, 0x190

    .line 4
    .line 5
    const-string v2, "MediaTokenServiceDisabled"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;-><init>(Ljava/lang/String;II)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->MediaTokenServiceDisabled:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 12
    .line 13
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 14
    .line 15
    const/16 v1, 0x191

    .line 16
    .line 17
    const-string v2, "MediaTokenExpired"

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;-><init>(Ljava/lang/String;II)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->MediaTokenExpired:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 24
    .line 25
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 26
    .line 27
    const/16 v1, 0x192

    .line 28
    .line 29
    const-string v2, "MediaTokenRequestThrottled"

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;-><init>(Ljava/lang/String;II)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->MediaTokenRequestThrottled:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 36
    .line 37
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 38
    .line 39
    const/16 v1, 0x193

    .line 40
    .line 41
    const-string v2, "MediaTokenInvalid"

    .line 42
    .line 43
    const/4 v3, 0x3

    .line 44
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;-><init>(Ljava/lang/String;II)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->MediaTokenInvalid:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 48
    .line 49
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 50
    .line 51
    const/16 v1, 0x194

    .line 52
    .line 53
    const-string v2, "MediaBuildURLFailed"

    .line 54
    .line 55
    const/4 v3, 0x4

    .line 56
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->MediaBuildURLFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 62
    .line 63
    const/16 v1, 0x195

    .line 64
    .line 65
    const-string v2, "MediaResourceNotFound"

    .line 66
    .line 67
    const/4 v3, 0x5

    .line 68
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;-><init>(Ljava/lang/String;II)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->MediaResourceNotFound:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 72
    .line 73
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 74
    .line 75
    const/16 v1, 0x196

    .line 76
    .line 77
    const-string v2, "MediaTokenLoadFailed"

    .line 78
    .line 79
    const/4 v3, 0x6

    .line 80
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;-><init>(Ljava/lang/String;II)V

    .line 81
    .line 82
    .line 83
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->MediaTokenLoadFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 84
    .line 85
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 86
    .line 87
    const/16 v1, 0x197

    .line 88
    .line 89
    const-string v2, "MediaTokenSaveFailed"

    .line 90
    .line 91
    const/4 v3, 0x7

    .line 92
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;-><init>(Ljava/lang/String;II)V

    .line 93
    .line 94
    .line 95
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->MediaTokenSaveFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 96
    .line 97
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 98
    .line 99
    const/16 v1, 0x198

    .line 100
    .line 101
    const-string v2, "NoStorefront"

    .line 102
    .line 103
    const/16 v3, 0x8

    .line 104
    .line 105
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;-><init>(Ljava/lang/String;II)V

    .line 106
    .line 107
    .line 108
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->NoStorefront:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 109
    .line 110
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 111
    .line 112
    const/16 v1, 0x199

    .line 113
    .line 114
    const-string v2, "ParseTokenFailed"

    .line 115
    .line 116
    const/16 v3, 0x9

    .line 117
    .line 118
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;-><init>(Ljava/lang/String;II)V

    .line 119
    .line 120
    .line 121
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->ParseTokenFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 122
    .line 123
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 124
    .line 125
    const/16 v1, 0x19a

    .line 126
    .line 127
    const-string v2, "MediaTokenFetchFailed"

    .line 128
    .line 129
    const/16 v3, 0xa

    .line 130
    .line 131
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;-><init>(Ljava/lang/String;II)V

    .line 132
    .line 133
    .line 134
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->MediaTokenFetchFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 135
    .line 136
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->$values()[Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->$VALUES:[Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 141
    .line 142
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->$ENTRIES:Lhi/a;

    .line 147
    .line 148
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
    iput p3, p0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->value:I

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
            "Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->$VALUES:[Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getCategory()Lcom/apple/mediaservices/amskit/AMSException$Category;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amskit/AMSException$Category;->MediaAPI:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 2
    .line 3
    return-object p0
.end method

.method public getValue()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;->value:I

    .line 2
    .line 3
    return p0
.end method
