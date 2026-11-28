.class public final enum Lbj/a$d$c$c;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Lej/i$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lbj/a$d$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lbj/a$d$c$c;",
        ">;",
        "Lej/i$a;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lbj/a$d$c$c;

.field public static final enum DESC_TO_CLASS_ID:Lbj/a$d$c$c;

.field public static final enum INTERNAL_TO_CLASS_ID:Lbj/a$d$c$c;

.field public static final enum NONE:Lbj/a$d$c$c;

.field private static internalValueMap:Lej/i$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lej/i$b<",
            "Lbj/a$d$c$c;",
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
    new-instance v0, Lbj/a$d$c$c;

    .line 2
    .line 3
    const-string v1, "NONE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lbj/a$d$c$c;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lbj/a$d$c$c;->NONE:Lbj/a$d$c$c;

    .line 10
    .line 11
    new-instance v1, Lbj/a$d$c$c;

    .line 12
    .line 13
    const-string v2, "INTERNAL_TO_CLASS_ID"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, Lbj/a$d$c$c;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lbj/a$d$c$c;->INTERNAL_TO_CLASS_ID:Lbj/a$d$c$c;

    .line 20
    .line 21
    new-instance v2, Lbj/a$d$c$c;

    .line 22
    .line 23
    const-string v3, "DESC_TO_CLASS_ID"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4}, Lbj/a$d$c$c;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lbj/a$d$c$c;->DESC_TO_CLASS_ID:Lbj/a$d$c$c;

    .line 30
    .line 31
    filled-new-array {v0, v1, v2}, [Lbj/a$d$c$c;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lbj/a$d$c$c;->$VALUES:[Lbj/a$d$c$c;

    .line 36
    .line 37
    new-instance v0, Lbj/a$d$c$c$a;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 40
    .line 41
    .line 42
    sput-object v0, Lbj/a$d$c$c;->internalValueMap:Lej/i$b;

    .line 43
    .line 44
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lbj/a$d$c$c;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lbj/a$d$c$c;
    .locals 1

    .line 1
    const-class v0, Lbj/a$d$c$c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lbj/a$d$c$c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lbj/a$d$c$c;
    .locals 1

    .line 1
    sget-object v0, Lbj/a$d$c$c;->$VALUES:[Lbj/a$d$c$c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lbj/a$d$c$c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lbj/a$d$c$c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 0

    .line 1
    iget p0, p0, Lbj/a$d$c$c;->value:I

    .line 2
    .line 3
    return p0
.end method
