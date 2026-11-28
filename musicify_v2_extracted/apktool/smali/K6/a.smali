.class public final enum LK6/a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LK6/a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LK6/a;

.field public static final enum ANTHEM_INIT:LK6/a;

.field public static final enum ANTHEM_NETWORK:LK6/a;

.field public static final enum ANTHEM_QUERY:LK6/a;

.field public static final enum ANTHEM_QUICK_ACTION_ADD:LK6/a;

.field public static final enum ANTHEM_QUICK_ACTION_REFRESH:LK6/a;

.field public static final enum ANTHEM_QUICK_ACTION_REORDER:LK6/a;

.field public static final enum ANTHEM_QUICK_ACTION_TITLE:LK6/a;

.field public static final enum SESSION:LK6/a;


# instance fields
.field private final errorType:I


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v0, LK6/a;

    .line 2
    .line 3
    const-string v1, "SESSION"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, LK6/a;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LK6/a;->SESSION:LK6/a;

    .line 10
    .line 11
    new-instance v1, LK6/a;

    .line 12
    .line 13
    const-string v2, "ANTHEM_NETWORK"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, LK6/a;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, LK6/a;->ANTHEM_NETWORK:LK6/a;

    .line 20
    .line 21
    new-instance v2, LK6/a;

    .line 22
    .line 23
    const-string v3, "ANTHEM_INIT"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4}, LK6/a;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v2, LK6/a;->ANTHEM_INIT:LK6/a;

    .line 30
    .line 31
    new-instance v3, LK6/a;

    .line 32
    .line 33
    const-string v4, "ANTHEM_QUERY"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5, v5}, LK6/a;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v3, LK6/a;->ANTHEM_QUERY:LK6/a;

    .line 40
    .line 41
    new-instance v4, LK6/a;

    .line 42
    .line 43
    const-string v5, "ANTHEM_QUICK_ACTION_ADD"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6, v6}, LK6/a;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v4, LK6/a;->ANTHEM_QUICK_ACTION_ADD:LK6/a;

    .line 50
    .line 51
    new-instance v5, LK6/a;

    .line 52
    .line 53
    const-string v6, "ANTHEM_QUICK_ACTION_REFRESH"

    .line 54
    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7, v7}, LK6/a;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v5, LK6/a;->ANTHEM_QUICK_ACTION_REFRESH:LK6/a;

    .line 60
    .line 61
    new-instance v6, LK6/a;

    .line 62
    .line 63
    const-string v7, "ANTHEM_QUICK_ACTION_REORDER"

    .line 64
    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v6, v7, v8, v8}, LK6/a;-><init>(Ljava/lang/String;II)V

    .line 67
    .line 68
    .line 69
    sput-object v6, LK6/a;->ANTHEM_QUICK_ACTION_REORDER:LK6/a;

    .line 70
    .line 71
    new-instance v7, LK6/a;

    .line 72
    .line 73
    const-string v8, "ANTHEM_QUICK_ACTION_TITLE"

    .line 74
    .line 75
    const/4 v9, 0x7

    .line 76
    invoke-direct {v7, v8, v9, v9}, LK6/a;-><init>(Ljava/lang/String;II)V

    .line 77
    .line 78
    .line 79
    sput-object v7, LK6/a;->ANTHEM_QUICK_ACTION_TITLE:LK6/a;

    .line 80
    .line 81
    filled-new-array/range {v0 .. v7}, [LK6/a;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    sput-object v0, LK6/a;->$VALUES:[LK6/a;

    .line 86
    .line 87
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    sput-object v0, LK6/a;->$ENTRIES:Lhi/a;

    .line 92
    .line 93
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
    iput p3, p0, LK6/a;->errorType:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LK6/a;
    .locals 1

    .line 1
    const-class v0, LK6/a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LK6/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LK6/a;
    .locals 1

    .line 1
    sget-object v0, LK6/a;->$VALUES:[LK6/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LK6/a;

    .line 8
    .line 9
    return-object v0
.end method
