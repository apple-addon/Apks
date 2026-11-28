.class public final enum LK9/a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LK9/a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LK9/a;

.field public static final enum ADD:LK9/a;

.field public static final enum INIT:LK9/a;

.field public static final enum QUERY:LK9/a;

.field public static final enum REFRESH:LK9/a;

.field public static final enum REORDER:LK9/a;

.field public static final enum TITLE:LK9/a;


# instance fields
.field private final title:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, LK9/a;

    .line 2
    .line 3
    const-string v1, "query"

    .line 4
    .line 5
    const-string v2, "QUERY"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, LK9/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LK9/a;->QUERY:LK9/a;

    .line 12
    .line 13
    new-instance v1, LK9/a;

    .line 14
    .line 15
    const-string v2, "add-tracks"

    .line 16
    .line 17
    const-string v3, "ADD"

    .line 18
    .line 19
    const/4 v4, 0x1

    .line 20
    invoke-direct {v1, v3, v4, v2}, LK9/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, LK9/a;->ADD:LK9/a;

    .line 24
    .line 25
    new-instance v2, LK9/a;

    .line 26
    .line 27
    const-string v3, "refresh-tracks"

    .line 28
    .line 29
    const-string v4, "REFRESH"

    .line 30
    .line 31
    const/4 v5, 0x2

    .line 32
    invoke-direct {v2, v4, v5, v3}, LK9/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v2, LK9/a;->REFRESH:LK9/a;

    .line 36
    .line 37
    new-instance v3, LK9/a;

    .line 38
    .line 39
    const-string v4, "reorder-tracks"

    .line 40
    .line 41
    const-string v5, "REORDER"

    .line 42
    .line 43
    const/4 v6, 0x3

    .line 44
    invoke-direct {v3, v5, v6, v4}, LK9/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v3, LK9/a;->REORDER:LK9/a;

    .line 48
    .line 49
    new-instance v4, LK9/a;

    .line 50
    .line 51
    const-string v5, "generate-title"

    .line 52
    .line 53
    const-string v6, "TITLE"

    .line 54
    .line 55
    const/4 v7, 0x4

    .line 56
    invoke-direct {v4, v6, v7, v5}, LK9/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v4, LK9/a;->TITLE:LK9/a;

    .line 60
    .line 61
    new-instance v5, LK9/a;

    .line 62
    .line 63
    const-string v6, ""

    .line 64
    .line 65
    const-string v7, "INIT"

    .line 66
    .line 67
    const/4 v8, 0x5

    .line 68
    invoke-direct {v5, v7, v8, v6}, LK9/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v5, LK9/a;->INIT:LK9/a;

    .line 72
    .line 73
    filled-new-array/range {v0 .. v5}, [LK9/a;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    sput-object v0, LK9/a;->$VALUES:[LK9/a;

    .line 78
    .line 79
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    sput-object v0, LK9/a;->$ENTRIES:Lhi/a;

    .line 84
    .line 85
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
    iput-object p3, p0, LK9/a;->title:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LK9/a;
    .locals 1

    .line 1
    const-class v0, LK9/a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LK9/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LK9/a;
    .locals 1

    .line 1
    sget-object v0, LK9/a;->$VALUES:[LK9/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LK9/a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LK9/a;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
