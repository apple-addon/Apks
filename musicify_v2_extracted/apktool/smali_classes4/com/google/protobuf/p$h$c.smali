.class public final enum Lcom/google/protobuf/p$h$c;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/K$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/p$h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/protobuf/p$h$c;",
        ">;",
        "Lcom/google/protobuf/K$c;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/google/protobuf/p$h$c;

.field public static final enum CORD:Lcom/google/protobuf/p$h$c;

.field public static final CORD_VALUE:I = 0x1

.field public static final enum STRING:Lcom/google/protobuf/p$h$c;

.field public static final enum STRING_PIECE:Lcom/google/protobuf/p$h$c;

.field public static final STRING_PIECE_VALUE:I = 0x2

.field public static final STRING_VALUE:I

.field private static final VALUES:[Lcom/google/protobuf/p$h$c;

.field private static final internalValueMap:Lcom/google/protobuf/K$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/K$d<",
            "Lcom/google/protobuf/p$h$c;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/google/protobuf/p$h$c;

    .line 2
    .line 3
    const-string v1, "STRING"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/google/protobuf/p$h$c;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/google/protobuf/p$h$c;->STRING:Lcom/google/protobuf/p$h$c;

    .line 10
    .line 11
    new-instance v1, Lcom/google/protobuf/p$h$c;

    .line 12
    .line 13
    const-string v2, "CORD"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, Lcom/google/protobuf/p$h$c;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lcom/google/protobuf/p$h$c;->CORD:Lcom/google/protobuf/p$h$c;

    .line 20
    .line 21
    new-instance v2, Lcom/google/protobuf/p$h$c;

    .line 22
    .line 23
    const-string v3, "STRING_PIECE"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4}, Lcom/google/protobuf/p$h$c;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lcom/google/protobuf/p$h$c;->STRING_PIECE:Lcom/google/protobuf/p$h$c;

    .line 30
    .line 31
    filled-new-array {v0, v1, v2}, [Lcom/google/protobuf/p$h$c;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/google/protobuf/p$h$c;->$VALUES:[Lcom/google/protobuf/p$h$c;

    .line 36
    .line 37
    new-instance v0, Lcom/google/protobuf/p$h$c$a;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 40
    .line 41
    .line 42
    sput-object v0, Lcom/google/protobuf/p$h$c;->internalValueMap:Lcom/google/protobuf/K$d;

    .line 43
    .line 44
    invoke-static {}, Lcom/google/protobuf/p$h$c;->values()[Lcom/google/protobuf/p$h$c;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    sput-object v0, Lcom/google/protobuf/p$h$c;->VALUES:[Lcom/google/protobuf/p$h$c;

    .line 49
    .line 50
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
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
    iput p3, p0, Lcom/google/protobuf/p$h$c;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static a(I)Lcom/google/protobuf/p$h$c;
    .locals 1

    .line 1
    if-eqz p0, :cond_2

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    sget-object p0, Lcom/google/protobuf/p$h$c;->STRING_PIECE:Lcom/google/protobuf/p$h$c;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_1
    sget-object p0, Lcom/google/protobuf/p$h$c;->CORD:Lcom/google/protobuf/p$h$c;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_2
    sget-object p0, Lcom/google/protobuf/p$h$c;->STRING:Lcom/google/protobuf/p$h$c;

    .line 18
    .line 19
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/protobuf/p$h$c;
    .locals 1

    .line 1
    const-class v0, Lcom/google/protobuf/p$h$c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/protobuf/p$h$c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/google/protobuf/p$h$c;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/protobuf/p$h$c;->$VALUES:[Lcom/google/protobuf/p$h$c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/google/protobuf/p$h$c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/protobuf/p$h$c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/protobuf/p$h$c;->value:I

    .line 2
    .line 3
    return p0
.end method
