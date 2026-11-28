.class public final enum Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/K$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "SendCommandResultType"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;",
        ">;",
        "Lcom/google/protobuf/K$c;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

.field public static final enum SendCommandResultType_Custom:Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

.field public static final SendCommandResultType_Custom_VALUE:I = 0x3e7

.field public static final enum SendCommandResultType_Dialog:Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

.field public static final SendCommandResultType_Dialog_VALUE:I = 0x1

.field public static final enum SendCommandResultType_Error:Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

.field public static final SendCommandResultType_Error_VALUE:I = 0x2

.field public static final enum SendCommandResultType_Unknown:Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

.field public static final SendCommandResultType_Unknown_VALUE:I

.field private static final VALUES:[Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

.field private static final internalValueMap:Lcom/google/protobuf/K$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/K$d<",
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final value:I


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->SendCommandResultType_Unknown:Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->SendCommandResultType_Dialog:Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->SendCommandResultType_Error:Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->SendCommandResultType_Custom:Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 2
    .line 3
    const-string v1, "SendCommandResultType_Unknown"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->SendCommandResultType_Unknown:Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 12
    .line 13
    const-string v1, "SendCommandResultType_Dialog"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->SendCommandResultType_Dialog:Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 22
    .line 23
    const-string v1, "SendCommandResultType_Error"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->SendCommandResultType_Error:Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 32
    .line 33
    const/4 v1, 0x3

    .line 34
    const/16 v2, 0x3e7

    .line 35
    .line 36
    const-string v3, "SendCommandResultType_Custom"

    .line 37
    .line 38
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;-><init>(Ljava/lang/String;II)V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->SendCommandResultType_Custom:Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 42
    .line 43
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->$values()[Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 48
    .line 49
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType$1;

    .line 50
    .line 51
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType$1;-><init>()V

    .line 52
    .line 53
    .line 54
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 55
    .line 56
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->values()[Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->VALUES:[Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 61
    .line 62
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
    iput p3, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static forNumber(I)Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;
    .locals 1

    .line 1
    if-eqz p0, :cond_3

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_2

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_1

    .line 8
    .line 9
    const/16 v0, 0x3e7

    .line 10
    .line 11
    if-eq p0, v0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    return-object p0

    .line 15
    :cond_0
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->SendCommandResultType_Custom:Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->SendCommandResultType_Error:Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_2
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->SendCommandResultType_Dialog:Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_3
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->SendCommandResultType_Unknown:Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 25
    .line 26
    return-object p0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$e;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf;->getDescriptor()Lcom/google/protobuf/q$b;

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
            "Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(I)Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->forNumber(I)Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    move-result-object p0

    return-object p0
.end method

.method public static valueOf(Lcom/google/protobuf/q$f;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;
    .locals 2

    .line 3
    iget-object v0, p0, Lcom/google/protobuf/q$f;->d:Lcom/google/protobuf/q$e;

    .line 4
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->getDescriptor()Lcom/google/protobuf/q$e;

    move-result-object v1

    if-ne v0, v1, :cond_0

    .line 5
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->VALUES:[Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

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

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->$VALUES:[Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getDescriptorForType()Lcom/google/protobuf/q$e;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->getDescriptor()Lcom/google/protobuf/q$e;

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
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->value:I

    .line 2
    .line 3
    return p0
.end method

.method public final getValueDescriptor()Lcom/google/protobuf/q$f;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandResultStatusProtobuf$SendCommandResultType;->getDescriptor()Lcom/google/protobuf/q$e;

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
