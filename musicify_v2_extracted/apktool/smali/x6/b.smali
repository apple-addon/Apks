.class public final enum Lx6/b;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lx6/b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lx6/b;

.field public static final enum JOINED:Lx6/b;

.field public static final enum NOT_JOINED:Lx6/b;

.field public static final enum PENDING:Lx6/b;

.field public static final enum UKNOWN:Lx6/b;


# instance fields
.field private final status:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lx6/b;

    .line 2
    .line 3
    const-string v1, "available"

    .line 4
    .line 5
    const-string v2, "NOT_JOINED"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, Lx6/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lx6/b;->NOT_JOINED:Lx6/b;

    .line 12
    .line 13
    new-instance v1, Lx6/b;

    .line 14
    .line 15
    const-string v2, "pending"

    .line 16
    .line 17
    const-string v3, "PENDING"

    .line 18
    .line 19
    const/4 v4, 0x1

    .line 20
    invoke-direct {v1, v3, v4, v2}, Lx6/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Lx6/b;->PENDING:Lx6/b;

    .line 24
    .line 25
    new-instance v2, Lx6/b;

    .line 26
    .line 27
    const-string v3, "active"

    .line 28
    .line 29
    const-string v4, "JOINED"

    .line 30
    .line 31
    const/4 v5, 0x2

    .line 32
    invoke-direct {v2, v4, v5, v3}, Lx6/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v2, Lx6/b;->JOINED:Lx6/b;

    .line 36
    .line 37
    new-instance v3, Lx6/b;

    .line 38
    .line 39
    const-string v4, ""

    .line 40
    .line 41
    const-string v5, "UKNOWN"

    .line 42
    .line 43
    const/4 v6, 0x3

    .line 44
    invoke-direct {v3, v5, v6, v4}, Lx6/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v3, Lx6/b;->UKNOWN:Lx6/b;

    .line 48
    .line 49
    filled-new-array {v0, v1, v2, v3}, [Lx6/b;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, Lx6/b;->$VALUES:[Lx6/b;

    .line 54
    .line 55
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sput-object v0, Lx6/b;->$ENTRIES:Lhi/a;

    .line 60
    .line 61
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lx6/b;->status:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lx6/b;
    .locals 1

    .line 1
    const-class v0, Lx6/b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lx6/b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lx6/b;
    .locals 1

    .line 1
    sget-object v0, Lx6/b;->$VALUES:[Lx6/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lx6/b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lx6/b;->status:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
