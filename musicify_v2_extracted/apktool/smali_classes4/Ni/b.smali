.class public final enum LNi/b;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LNi/b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LNi/b;

.field public static final enum FIELD:LNi/b;

.field public static final enum METHOD_RETURN_TYPE:LNi/b;

.field public static final enum TYPE_PARAMETER:LNi/b;

.field public static final enum TYPE_PARAMETER_BOUNDS:LNi/b;

.field public static final enum TYPE_USE:LNi/b;

.field public static final enum VALUE_PARAMETER:LNi/b;


# instance fields
.field private final javaTarget:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, LNi/b;

    .line 2
    .line 3
    const-string v1, "METHOD"

    .line 4
    .line 5
    const-string v2, "METHOD_RETURN_TYPE"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, LNi/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LNi/b;->METHOD_RETURN_TYPE:LNi/b;

    .line 12
    .line 13
    new-instance v1, LNi/b;

    .line 14
    .line 15
    const-string v2, "PARAMETER"

    .line 16
    .line 17
    const-string v3, "VALUE_PARAMETER"

    .line 18
    .line 19
    const/4 v4, 0x1

    .line 20
    invoke-direct {v1, v3, v4, v2}, LNi/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, LNi/b;->VALUE_PARAMETER:LNi/b;

    .line 24
    .line 25
    new-instance v2, LNi/b;

    .line 26
    .line 27
    const-string v3, "FIELD"

    .line 28
    .line 29
    const/4 v4, 0x2

    .line 30
    invoke-direct {v2, v3, v4, v3}, LNi/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sput-object v2, LNi/b;->FIELD:LNi/b;

    .line 34
    .line 35
    new-instance v3, LNi/b;

    .line 36
    .line 37
    const-string v4, "TYPE_USE"

    .line 38
    .line 39
    const/4 v5, 0x3

    .line 40
    invoke-direct {v3, v4, v5, v4}, LNi/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 41
    .line 42
    .line 43
    sput-object v3, LNi/b;->TYPE_USE:LNi/b;

    .line 44
    .line 45
    move-object v5, v4

    .line 46
    new-instance v4, LNi/b;

    .line 47
    .line 48
    const-string v6, "TYPE_PARAMETER_BOUNDS"

    .line 49
    .line 50
    const/4 v7, 0x4

    .line 51
    invoke-direct {v4, v6, v7, v5}, LNi/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 52
    .line 53
    .line 54
    sput-object v4, LNi/b;->TYPE_PARAMETER_BOUNDS:LNi/b;

    .line 55
    .line 56
    new-instance v5, LNi/b;

    .line 57
    .line 58
    const-string v6, "TYPE_PARAMETER"

    .line 59
    .line 60
    const/4 v7, 0x5

    .line 61
    invoke-direct {v5, v6, v7, v6}, LNi/b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 62
    .line 63
    .line 64
    sput-object v5, LNi/b;->TYPE_PARAMETER:LNi/b;

    .line 65
    .line 66
    filled-new-array/range {v0 .. v5}, [LNi/b;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    sput-object v0, LNi/b;->$VALUES:[LNi/b;

    .line 71
    .line 72
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    sput-object v0, LNi/b;->$ENTRIES:Lhi/a;

    .line 77
    .line 78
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
    iput-object p3, p0, LNi/b;->javaTarget:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LNi/b;
    .locals 1

    .line 1
    const-class v0, LNi/b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LNi/b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LNi/b;
    .locals 1

    .line 1
    sget-object v0, LNi/b;->$VALUES:[LNi/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LNi/b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LNi/b;->javaTarget:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
