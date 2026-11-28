.class public final enum Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/K$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "SendError"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;",
        ">;",
        "Lcom/google/protobuf/K$c;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

.field public static final enum SendError_ApplicationNotFound:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

.field public static final SendError_ApplicationNotFound_VALUE:I = 0x1

.field public static final enum SendError_ApplicationNotInstalled:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

.field public static final SendError_ApplicationNotInstalled_VALUE:I = 0x9

.field public static final enum SendError_ConnectionFailed:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

.field public static final SendError_ConnectionFailed_VALUE:I = 0x2

.field public static final enum SendError_CouldNotLaunchApplication:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

.field public static final SendError_CouldNotLaunchApplication_VALUE:I = 0x4

.field public static final enum SendError_Ignored:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

.field public static final SendError_Ignored_VALUE:I = 0x3

.field public static final enum SendError_InvalidOptions:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

.field public static final SendError_InvalidOptions_VALUE:I = 0x7

.field public static final enum SendError_NoCommandHandlers:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

.field public static final SendError_NoCommandHandlers_VALUE:I = 0x8

.field public static final enum SendError_None:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

.field public static final SendError_None_VALUE:I = 0x0

.field public static final enum SendError_NotSupported:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

.field public static final SendError_NotSupported_VALUE:I = 0xa

.field public static final enum SendError_OriginDoesNotExist:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

.field public static final SendError_OriginDoesNotExist_VALUE:I = 0x6

.field public static final enum SendError_TimedOut:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

.field public static final SendError_TimedOut_VALUE:I = 0x5

.field private static final VALUES:[Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

.field private static final internalValueMap:Lcom/google/protobuf/K$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/K$d<",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final value:I


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;
    .locals 11

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_None:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_ApplicationNotFound:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_ConnectionFailed:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_Ignored:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_CouldNotLaunchApplication:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_TimedOut:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 12
    .line 13
    sget-object v6, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_OriginDoesNotExist:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 14
    .line 15
    sget-object v7, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_InvalidOptions:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 16
    .line 17
    sget-object v8, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_NoCommandHandlers:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 18
    .line 19
    sget-object v9, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_ApplicationNotInstalled:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 20
    .line 21
    sget-object v10, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_NotSupported:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 22
    .line 23
    filled-new-array/range {v0 .. v10}, [Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 2
    .line 3
    const-string v1, "SendError_None"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_None:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 12
    .line 13
    const-string v1, "SendError_ApplicationNotFound"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_ApplicationNotFound:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 22
    .line 23
    const-string v1, "SendError_ConnectionFailed"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_ConnectionFailed:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 32
    .line 33
    const-string v1, "SendError_Ignored"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_Ignored:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 40
    .line 41
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 42
    .line 43
    const-string v1, "SendError_CouldNotLaunchApplication"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_CouldNotLaunchApplication:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 50
    .line 51
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 52
    .line 53
    const-string v1, "SendError_TimedOut"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_TimedOut:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 62
    .line 63
    const-string v1, "SendError_OriginDoesNotExist"

    .line 64
    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;-><init>(Ljava/lang/String;II)V

    .line 67
    .line 68
    .line 69
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_OriginDoesNotExist:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 70
    .line 71
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 72
    .line 73
    const-string v1, "SendError_InvalidOptions"

    .line 74
    .line 75
    const/4 v2, 0x7

    .line 76
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;-><init>(Ljava/lang/String;II)V

    .line 77
    .line 78
    .line 79
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_InvalidOptions:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 80
    .line 81
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 82
    .line 83
    const-string v1, "SendError_NoCommandHandlers"

    .line 84
    .line 85
    const/16 v2, 0x8

    .line 86
    .line 87
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;-><init>(Ljava/lang/String;II)V

    .line 88
    .line 89
    .line 90
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_NoCommandHandlers:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 91
    .line 92
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 93
    .line 94
    const-string v1, "SendError_ApplicationNotInstalled"

    .line 95
    .line 96
    const/16 v2, 0x9

    .line 97
    .line 98
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;-><init>(Ljava/lang/String;II)V

    .line 99
    .line 100
    .line 101
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_ApplicationNotInstalled:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 102
    .line 103
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 104
    .line 105
    const-string v1, "SendError_NotSupported"

    .line 106
    .line 107
    const/16 v2, 0xa

    .line 108
    .line 109
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;-><init>(Ljava/lang/String;II)V

    .line 110
    .line 111
    .line 112
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_NotSupported:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 113
    .line 114
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->$values()[Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 119
    .line 120
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError$1;

    .line 121
    .line 122
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError$1;-><init>()V

    .line 123
    .line 124
    .line 125
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 126
    .line 127
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->values()[Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->VALUES:[Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 132
    .line 133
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
    iput p3, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static forNumber(I)Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;
    .locals 0

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return-object p0

    .line 6
    :pswitch_0
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_NotSupported:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 7
    .line 8
    return-object p0

    .line 9
    :pswitch_1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_ApplicationNotInstalled:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 10
    .line 11
    return-object p0

    .line 12
    :pswitch_2
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_NoCommandHandlers:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 13
    .line 14
    return-object p0

    .line 15
    :pswitch_3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_InvalidOptions:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 16
    .line 17
    return-object p0

    .line 18
    :pswitch_4
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_OriginDoesNotExist:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 19
    .line 20
    return-object p0

    .line 21
    :pswitch_5
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_TimedOut:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_6
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_CouldNotLaunchApplication:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 25
    .line 26
    return-object p0

    .line 27
    :pswitch_7
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_Ignored:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 28
    .line 29
    return-object p0

    .line 30
    :pswitch_8
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_ConnectionFailed:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 31
    .line 32
    return-object p0

    .line 33
    :pswitch_9
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_ApplicationNotFound:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_a
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->SendError_None:Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 37
    .line 38
    return-object p0

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$e;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf;->getDescriptor()Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/q$b;->r()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/google/protobuf/q$e;

    .line 15
    .line 16
    return-object v0
.end method

.method public static internalGetValueMap()Lcom/google/protobuf/K$d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/K$d<",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(I)Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    move-result-object p0

    return-object p0
.end method

.method public static valueOf(Lcom/google/protobuf/q$f;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/google/protobuf/q$f;->d:Lcom/google/protobuf/q$e;

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->getDescriptor()Lcom/google/protobuf/q$e;

    move-result-object v1

    if-ne v0, v1, :cond_0

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->VALUES:[Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    iget p0, p0, Lcom/google/protobuf/q$f;->a:I

    aget-object p0, v0, p0

    return-object p0

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "EnumValueDescriptor is not for this type."

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getDescriptorForType()Lcom/google/protobuf/q$e;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->getDescriptor()Lcom/google/protobuf/q$e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->value:I

    .line 2
    .line 3
    return p0
.end method

.method public final getValueDescriptor()Lcom/google/protobuf/q$f;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultMessageProtobuf$SendError;->getDescriptor()Lcom/google/protobuf/q$e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/q$e;->q()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    invoke-interface {v0, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lcom/google/protobuf/q$f;

    .line 18
    .line 19
    return-object p0
.end method
