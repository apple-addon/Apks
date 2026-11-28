.class public final synthetic Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "EntriesMappings"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic entries$0:Lhi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lhi/a<",
            "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;",
            ">;"
        }
    .end annotation
.end field

.field public static final synthetic entries$1:Lhi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lhi/a<",
            "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountsErrorCode;",
            ">;"
        }
    .end annotation
.end field

.field public static final synthetic entries$10:Lhi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lhi/a<",
            "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MetricsErrorCode;",
            ">;"
        }
    .end annotation
.end field

.field public static final synthetic entries$11:Lhi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lhi/a<",
            "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AppleErrorCode;",
            ">;"
        }
    .end annotation
.end field

.field public static final synthetic entries$2:Lhi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lhi/a<",
            "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$BagErrorCode;",
            ">;"
        }
    .end annotation
.end field

.field public static final synthetic entries$3:Lhi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lhi/a<",
            "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;",
            ">;"
        }
    .end annotation
.end field

.field public static final synthetic entries$4:Lhi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lhi/a<",
            "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MediaAPIErrorCode;",
            ">;"
        }
    .end annotation
.end field

.field public static final synthetic entries$5:Lhi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lhi/a<",
            "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$JNIErrorCode;",
            ">;"
        }
    .end annotation
.end field

.field public static final synthetic entries$6:Lhi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lhi/a<",
            "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$FairPlayErrorCode;",
            ">;"
        }
    .end annotation
.end field

.field public static final synthetic entries$7:Lhi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lhi/a<",
            "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;",
            ">;"
        }
    .end annotation
.end field

.field public static final synthetic entries$8:Lhi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lhi/a<",
            "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$CompressionErrorCode;",
            ">;"
        }
    .end annotation
.end field

.field public static final synthetic entries$9:Lhi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lhi/a<",
            "Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DataErrorCode;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$0:Lhi/a;

    .line 10
    .line 11
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountsErrorCode;->values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AccountsErrorCode;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$1:Lhi/a;

    .line 20
    .line 21
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$BagErrorCode;->values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$BagErrorCode;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$2:Lhi/a;

    .line 30
    .line 31
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$3:Lhi/a;

    .line 40
    .line 41
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MediaAPIErrorCode;->values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MediaAPIErrorCode;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$4:Lhi/a;

    .line 50
    .line 51
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$JNIErrorCode;->values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$JNIErrorCode;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$5:Lhi/a;

    .line 60
    .line 61
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$FairPlayErrorCode;->values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$FairPlayErrorCode;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$6:Lhi/a;

    .line 70
    .line 71
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;->values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DialogErrorCode;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$7:Lhi/a;

    .line 80
    .line 81
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$CompressionErrorCode;->values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$CompressionErrorCode;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$8:Lhi/a;

    .line 90
    .line 91
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DataErrorCode;->values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$DataErrorCode;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$9:Lhi/a;

    .line 100
    .line 101
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MetricsErrorCode;->values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$MetricsErrorCode;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$10:Lhi/a;

    .line 110
    .line 111
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AppleErrorCode;->values()[Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$AppleErrorCode;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$EntriesMappings;->entries$11:Lhi/a;

    .line 120
    .line 121
    return-void
.end method
