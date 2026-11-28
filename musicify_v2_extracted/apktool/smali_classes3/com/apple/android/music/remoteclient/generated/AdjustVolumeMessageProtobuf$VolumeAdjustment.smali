.class public final enum Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/K$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "VolumeAdjustment"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;",
        ">;",
        "Lcom/google/protobuf/K$c;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

.field private static final VALUES:[Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

.field public static final enum VolumeAdjustment_DecrementLarge:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

.field public static final VolumeAdjustment_DecrementLarge_VALUE:I = 0x6

.field public static final enum VolumeAdjustment_DecrementMedium:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

.field public static final VolumeAdjustment_DecrementMedium_VALUE:I = 0x5

.field public static final enum VolumeAdjustment_DecrementSmall:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

.field public static final VolumeAdjustment_DecrementSmall_VALUE:I = 0x4

.field public static final enum VolumeAdjustment_IncrementLarge:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

.field public static final VolumeAdjustment_IncrementLarge_VALUE:I = 0x3

.field public static final enum VolumeAdjustment_IncrementMedium:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

.field public static final VolumeAdjustment_IncrementMedium_VALUE:I = 0x2

.field public static final enum VolumeAdjustment_IncrementSmall:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

.field public static final VolumeAdjustment_IncrementSmall_VALUE:I = 0x1

.field private static final internalValueMap:Lcom/google/protobuf/K$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/K$d<",
            "Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final value:I


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;
    .locals 6

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->VolumeAdjustment_IncrementSmall:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->VolumeAdjustment_IncrementMedium:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->VolumeAdjustment_IncrementLarge:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->VolumeAdjustment_DecrementSmall:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->VolumeAdjustment_DecrementMedium:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->VolumeAdjustment_DecrementLarge:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 2
    .line 3
    const-string v1, "VolumeAdjustment_IncrementSmall"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->VolumeAdjustment_IncrementSmall:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 11
    .line 12
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 13
    .line 14
    const-string v1, "VolumeAdjustment_IncrementMedium"

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->VolumeAdjustment_IncrementMedium:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 21
    .line 22
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 23
    .line 24
    const-string v1, "VolumeAdjustment_IncrementLarge"

    .line 25
    .line 26
    const/4 v3, 0x3

    .line 27
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->VolumeAdjustment_IncrementLarge:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 31
    .line 32
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 33
    .line 34
    const-string v1, "VolumeAdjustment_DecrementSmall"

    .line 35
    .line 36
    const/4 v2, 0x4

    .line 37
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->VolumeAdjustment_DecrementSmall:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 41
    .line 42
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 43
    .line 44
    const-string v1, "VolumeAdjustment_DecrementMedium"

    .line 45
    .line 46
    const/4 v3, 0x5

    .line 47
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;-><init>(Ljava/lang/String;II)V

    .line 48
    .line 49
    .line 50
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->VolumeAdjustment_DecrementMedium:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 51
    .line 52
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 53
    .line 54
    const-string v1, "VolumeAdjustment_DecrementLarge"

    .line 55
    .line 56
    const/4 v2, 0x6

    .line 57
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;-><init>(Ljava/lang/String;II)V

    .line 58
    .line 59
    .line 60
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->VolumeAdjustment_DecrementLarge:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 61
    .line 62
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->$values()[Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 67
    .line 68
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment$1;

    .line 69
    .line 70
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment$1;-><init>()V

    .line 71
    .line 72
    .line 73
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 74
    .line 75
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->values()[Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->VALUES:[Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 80
    .line 81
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
    iput p3, p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static forNumber(I)Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;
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
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->VolumeAdjustment_DecrementLarge:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 7
    .line 8
    return-object p0

    .line 9
    :pswitch_1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->VolumeAdjustment_DecrementMedium:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 10
    .line 11
    return-object p0

    .line 12
    :pswitch_2
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->VolumeAdjustment_DecrementSmall:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 13
    .line 14
    return-object p0

    .line 15
    :pswitch_3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->VolumeAdjustment_IncrementLarge:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 16
    .line 17
    return-object p0

    .line 18
    :pswitch_4
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->VolumeAdjustment_IncrementMedium:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 19
    .line 20
    return-object p0

    .line 21
    :pswitch_5
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->VolumeAdjustment_IncrementSmall:Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 22
    .line 23
    return-object p0

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x1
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
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf;->getDescriptor()Lcom/google/protobuf/q$b;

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
            "Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(I)Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    move-result-object p0

    return-object p0
.end method

.method public static valueOf(Lcom/google/protobuf/q$f;)Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/google/protobuf/q$f;->d:Lcom/google/protobuf/q$e;

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->getDescriptor()Lcom/google/protobuf/q$e;

    move-result-object v1

    if-ne v0, v1, :cond_0

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->VALUES:[Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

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

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getDescriptorForType()Lcom/google/protobuf/q$e;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->getDescriptor()Lcom/google/protobuf/q$e;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->value:I

    .line 2
    .line 3
    return p0
.end method

.method public final getValueDescriptor()Lcom/google/protobuf/q$f;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/AdjustVolumeMessageProtobuf$VolumeAdjustment;->getDescriptor()Lcom/google/protobuf/q$e;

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
