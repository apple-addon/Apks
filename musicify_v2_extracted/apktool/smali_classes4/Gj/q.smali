.class public final enum LGj/q;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LGj/q;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LGj/q;

.field public static final enum CANON_EQ:LGj/q;

.field public static final enum COMMENTS:LGj/q;

.field public static final enum DOT_MATCHES_ALL:LGj/q;

.field public static final enum IGNORE_CASE:LGj/q;

.field public static final enum LITERAL:LGj/q;

.field public static final enum MULTILINE:LGj/q;

.field public static final enum UNIX_LINES:LGj/q;


# instance fields
.field private final mask:I

.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v0, LGj/q;

    .line 2
    .line 3
    const-string v1, "IGNORE_CASE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x2

    .line 7
    invoke-direct {v0, v1, v2, v3}, LGj/q;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LGj/q;->IGNORE_CASE:LGj/q;

    .line 11
    .line 12
    new-instance v1, LGj/q;

    .line 13
    .line 14
    const/16 v2, 0x8

    .line 15
    .line 16
    const-string v4, "MULTILINE"

    .line 17
    .line 18
    const/4 v5, 0x1

    .line 19
    invoke-direct {v1, v4, v5, v2}, LGj/q;-><init>(Ljava/lang/String;II)V

    .line 20
    .line 21
    .line 22
    sput-object v1, LGj/q;->MULTILINE:LGj/q;

    .line 23
    .line 24
    new-instance v2, LGj/q;

    .line 25
    .line 26
    const-string v4, "LITERAL"

    .line 27
    .line 28
    const/16 v6, 0x10

    .line 29
    .line 30
    invoke-direct {v2, v4, v3, v6}, LGj/q;-><init>(Ljava/lang/String;II)V

    .line 31
    .line 32
    .line 33
    sput-object v2, LGj/q;->LITERAL:LGj/q;

    .line 34
    .line 35
    new-instance v3, LGj/q;

    .line 36
    .line 37
    const-string v4, "UNIX_LINES"

    .line 38
    .line 39
    const/4 v6, 0x3

    .line 40
    invoke-direct {v3, v4, v6, v5}, LGj/q;-><init>(Ljava/lang/String;II)V

    .line 41
    .line 42
    .line 43
    sput-object v3, LGj/q;->UNIX_LINES:LGj/q;

    .line 44
    .line 45
    new-instance v4, LGj/q;

    .line 46
    .line 47
    const-string v5, "COMMENTS"

    .line 48
    .line 49
    const/4 v6, 0x4

    .line 50
    invoke-direct {v4, v5, v6, v6}, LGj/q;-><init>(Ljava/lang/String;II)V

    .line 51
    .line 52
    .line 53
    sput-object v4, LGj/q;->COMMENTS:LGj/q;

    .line 54
    .line 55
    new-instance v5, LGj/q;

    .line 56
    .line 57
    const/4 v6, 0x5

    .line 58
    const/16 v7, 0x20

    .line 59
    .line 60
    const-string v8, "DOT_MATCHES_ALL"

    .line 61
    .line 62
    invoke-direct {v5, v8, v6, v7}, LGj/q;-><init>(Ljava/lang/String;II)V

    .line 63
    .line 64
    .line 65
    sput-object v5, LGj/q;->DOT_MATCHES_ALL:LGj/q;

    .line 66
    .line 67
    new-instance v6, LGj/q;

    .line 68
    .line 69
    const/4 v7, 0x6

    .line 70
    const/16 v8, 0x80

    .line 71
    .line 72
    const-string v9, "CANON_EQ"

    .line 73
    .line 74
    invoke-direct {v6, v9, v7, v8}, LGj/q;-><init>(Ljava/lang/String;II)V

    .line 75
    .line 76
    .line 77
    sput-object v6, LGj/q;->CANON_EQ:LGj/q;

    .line 78
    .line 79
    filled-new-array/range {v0 .. v6}, [LGj/q;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    sput-object v0, LGj/q;->$VALUES:[LGj/q;

    .line 84
    .line 85
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    sput-object v0, LGj/q;->$ENTRIES:Lhi/a;

    .line 90
    .line 91
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, LGj/q;->value:I

    iput p3, p0, LGj/q;->mask:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LGj/q;
    .locals 1

    .line 1
    const-class v0, LGj/q;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LGj/q;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LGj/q;
    .locals 1

    .line 1
    sget-object v0, LGj/q;->$VALUES:[LGj/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LGj/q;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, LGj/q;->value:I

    .line 2
    .line 3
    return p0
.end method
