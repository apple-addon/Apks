.class public final enum Lcom/fasterxml/jackson/core/f$b;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/fasterxml/jackson/core/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/fasterxml/jackson/core/f$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/fasterxml/jackson/core/f$b;

.field public static final enum AUTO_CLOSE_JSON_CONTENT:Lcom/fasterxml/jackson/core/f$b;

.field public static final enum AUTO_CLOSE_TARGET:Lcom/fasterxml/jackson/core/f$b;

.field public static final enum ESCAPE_NON_ASCII:Lcom/fasterxml/jackson/core/f$b;

.field public static final enum FLUSH_PASSED_TO_STREAM:Lcom/fasterxml/jackson/core/f$b;

.field public static final enum IGNORE_UNKNOWN:Lcom/fasterxml/jackson/core/f$b;

.field public static final enum QUOTE_FIELD_NAMES:Lcom/fasterxml/jackson/core/f$b;

.field public static final enum QUOTE_NON_NUMERIC_NUMBERS:Lcom/fasterxml/jackson/core/f$b;

.field public static final enum STRICT_DUPLICATE_DETECTION:Lcom/fasterxml/jackson/core/f$b;

.field public static final enum WRITE_BIGDECIMAL_AS_PLAIN:Lcom/fasterxml/jackson/core/f$b;

.field public static final enum WRITE_NUMBERS_AS_STRINGS:Lcom/fasterxml/jackson/core/f$b;


# instance fields
.field private final _defaultState:Z

.field private final _mask:I


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .line 1
    new-instance v0, Lcom/fasterxml/jackson/core/f$b;

    .line 2
    .line 3
    const-string v1, "AUTO_CLOSE_TARGET"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lcom/fasterxml/jackson/core/f$b;-><init>(Ljava/lang/String;IZ)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/fasterxml/jackson/core/f$b;->AUTO_CLOSE_TARGET:Lcom/fasterxml/jackson/core/f$b;

    .line 11
    .line 12
    new-instance v1, Lcom/fasterxml/jackson/core/f$b;

    .line 13
    .line 14
    const-string v4, "AUTO_CLOSE_JSON_CONTENT"

    .line 15
    .line 16
    invoke-direct {v1, v4, v3, v3}, Lcom/fasterxml/jackson/core/f$b;-><init>(Ljava/lang/String;IZ)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lcom/fasterxml/jackson/core/f$b;->AUTO_CLOSE_JSON_CONTENT:Lcom/fasterxml/jackson/core/f$b;

    .line 20
    .line 21
    move v4, v2

    .line 22
    new-instance v2, Lcom/fasterxml/jackson/core/f$b;

    .line 23
    .line 24
    const-string v5, "FLUSH_PASSED_TO_STREAM"

    .line 25
    .line 26
    const/4 v6, 0x2

    .line 27
    invoke-direct {v2, v5, v6, v3}, Lcom/fasterxml/jackson/core/f$b;-><init>(Ljava/lang/String;IZ)V

    .line 28
    .line 29
    .line 30
    sput-object v2, Lcom/fasterxml/jackson/core/f$b;->FLUSH_PASSED_TO_STREAM:Lcom/fasterxml/jackson/core/f$b;

    .line 31
    .line 32
    move v5, v3

    .line 33
    new-instance v3, Lcom/fasterxml/jackson/core/f$b;

    .line 34
    .line 35
    const-string v6, "QUOTE_FIELD_NAMES"

    .line 36
    .line 37
    const/4 v7, 0x3

    .line 38
    invoke-direct {v3, v6, v7, v5}, Lcom/fasterxml/jackson/core/f$b;-><init>(Ljava/lang/String;IZ)V

    .line 39
    .line 40
    .line 41
    sput-object v3, Lcom/fasterxml/jackson/core/f$b;->QUOTE_FIELD_NAMES:Lcom/fasterxml/jackson/core/f$b;

    .line 42
    .line 43
    move v6, v4

    .line 44
    new-instance v4, Lcom/fasterxml/jackson/core/f$b;

    .line 45
    .line 46
    const-string v7, "QUOTE_NON_NUMERIC_NUMBERS"

    .line 47
    .line 48
    const/4 v8, 0x4

    .line 49
    invoke-direct {v4, v7, v8, v5}, Lcom/fasterxml/jackson/core/f$b;-><init>(Ljava/lang/String;IZ)V

    .line 50
    .line 51
    .line 52
    sput-object v4, Lcom/fasterxml/jackson/core/f$b;->QUOTE_NON_NUMERIC_NUMBERS:Lcom/fasterxml/jackson/core/f$b;

    .line 53
    .line 54
    new-instance v5, Lcom/fasterxml/jackson/core/f$b;

    .line 55
    .line 56
    const-string v7, "WRITE_NUMBERS_AS_STRINGS"

    .line 57
    .line 58
    const/4 v8, 0x5

    .line 59
    invoke-direct {v5, v7, v8, v6}, Lcom/fasterxml/jackson/core/f$b;-><init>(Ljava/lang/String;IZ)V

    .line 60
    .line 61
    .line 62
    sput-object v5, Lcom/fasterxml/jackson/core/f$b;->WRITE_NUMBERS_AS_STRINGS:Lcom/fasterxml/jackson/core/f$b;

    .line 63
    .line 64
    move v7, v6

    .line 65
    new-instance v6, Lcom/fasterxml/jackson/core/f$b;

    .line 66
    .line 67
    const-string v8, "WRITE_BIGDECIMAL_AS_PLAIN"

    .line 68
    .line 69
    const/4 v9, 0x6

    .line 70
    invoke-direct {v6, v8, v9, v7}, Lcom/fasterxml/jackson/core/f$b;-><init>(Ljava/lang/String;IZ)V

    .line 71
    .line 72
    .line 73
    sput-object v6, Lcom/fasterxml/jackson/core/f$b;->WRITE_BIGDECIMAL_AS_PLAIN:Lcom/fasterxml/jackson/core/f$b;

    .line 74
    .line 75
    move v8, v7

    .line 76
    new-instance v7, Lcom/fasterxml/jackson/core/f$b;

    .line 77
    .line 78
    const-string v9, "ESCAPE_NON_ASCII"

    .line 79
    .line 80
    const/4 v10, 0x7

    .line 81
    invoke-direct {v7, v9, v10, v8}, Lcom/fasterxml/jackson/core/f$b;-><init>(Ljava/lang/String;IZ)V

    .line 82
    .line 83
    .line 84
    sput-object v7, Lcom/fasterxml/jackson/core/f$b;->ESCAPE_NON_ASCII:Lcom/fasterxml/jackson/core/f$b;

    .line 85
    .line 86
    move v9, v8

    .line 87
    new-instance v8, Lcom/fasterxml/jackson/core/f$b;

    .line 88
    .line 89
    const-string v10, "STRICT_DUPLICATE_DETECTION"

    .line 90
    .line 91
    const/16 v11, 0x8

    .line 92
    .line 93
    invoke-direct {v8, v10, v11, v9}, Lcom/fasterxml/jackson/core/f$b;-><init>(Ljava/lang/String;IZ)V

    .line 94
    .line 95
    .line 96
    sput-object v8, Lcom/fasterxml/jackson/core/f$b;->STRICT_DUPLICATE_DETECTION:Lcom/fasterxml/jackson/core/f$b;

    .line 97
    .line 98
    move v10, v9

    .line 99
    new-instance v9, Lcom/fasterxml/jackson/core/f$b;

    .line 100
    .line 101
    const-string v11, "IGNORE_UNKNOWN"

    .line 102
    .line 103
    const/16 v12, 0x9

    .line 104
    .line 105
    invoke-direct {v9, v11, v12, v10}, Lcom/fasterxml/jackson/core/f$b;-><init>(Ljava/lang/String;IZ)V

    .line 106
    .line 107
    .line 108
    sput-object v9, Lcom/fasterxml/jackson/core/f$b;->IGNORE_UNKNOWN:Lcom/fasterxml/jackson/core/f$b;

    .line 109
    .line 110
    filled-new-array/range {v0 .. v9}, [Lcom/fasterxml/jackson/core/f$b;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    sput-object v0, Lcom/fasterxml/jackson/core/f$b;->$VALUES:[Lcom/fasterxml/jackson/core/f$b;

    .line 115
    .line 116
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-boolean p3, p0, Lcom/fasterxml/jackson/core/f$b;->_defaultState:Z

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    shl-int/2addr p1, p2

    .line 12
    iput p1, p0, Lcom/fasterxml/jackson/core/f$b;->_mask:I

    .line 13
    .line 14
    return-void
.end method

.method public static a()I
    .locals 6

    .line 1
    invoke-static {}, Lcom/fasterxml/jackson/core/f$b;->values()[Lcom/fasterxml/jackson/core/f$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    move v3, v2

    .line 8
    :goto_0
    if-ge v2, v1, :cond_1

    .line 9
    .line 10
    aget-object v4, v0, v2

    .line 11
    .line 12
    iget-boolean v5, v4, Lcom/fasterxml/jackson/core/f$b;->_defaultState:Z

    .line 13
    .line 14
    if-eqz v5, :cond_0

    .line 15
    .line 16
    iget v4, v4, Lcom/fasterxml/jackson/core/f$b;->_mask:I

    .line 17
    .line 18
    or-int/2addr v3, v4

    .line 19
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    return v3
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/core/f$b;
    .locals 1

    .line 1
    const-class v0, Lcom/fasterxml/jackson/core/f$b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/fasterxml/jackson/core/f$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/fasterxml/jackson/core/f$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/f$b;->$VALUES:[Lcom/fasterxml/jackson/core/f$b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/fasterxml/jackson/core/f$b;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/fasterxml/jackson/core/f$b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final e(I)Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/fasterxml/jackson/core/f$b;->_mask:I

    .line 2
    .line 3
    and-int/2addr p0, p1

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public final g()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/fasterxml/jackson/core/f$b;->_mask:I

    .line 2
    .line 3
    return p0
.end method
