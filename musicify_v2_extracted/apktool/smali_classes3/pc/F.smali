.class public final enum Lpc/F;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lpc/F$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lpc/F;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lpc/F;

.field public static final Companion:Lpc/F$a;

.field public static final enum Row:Lpc/F;

.field public static final enum RowNoText:Lpc/F;

.field public static final enum RowSmaller:Lpc/F;

.field public static final enum RowSmallerNoText:Lpc/F;

.field public static final enum RowSmallest:Lpc/F;

.field public static final enum ScrollingGrid:Lpc/F;

.field public static final enum ScrollingGridSmaller:Lpc/F;

.field public static final enum ScrollingList:Lpc/F;

.field private static final minHeightGrid:F

.field private static final minHeightRow:F

.field private static final minHeightRowSmaller:F

.field private static final minHeightRowSmallerWithText:F

.field private static final minHeightRowSmallest:F

.field private static final minHeightRowWithText:F

.field private static final minHeightSmaller:F

.field private static final minWidthGrid:F

.field private static final minWidthGridSmaller:F

.field private static final minWidthRow:F

.field private static final minWidthRowSmaller:F

.field private static final minWidthRowSmallest:F


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v0, Lpc/F;

    .line 2
    .line 3
    const-string v1, "Row"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lpc/F;->Row:Lpc/F;

    .line 10
    .line 11
    new-instance v1, Lpc/F;

    .line 12
    .line 13
    const-string v2, "RowNoText"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lpc/F;->RowNoText:Lpc/F;

    .line 20
    .line 21
    new-instance v2, Lpc/F;

    .line 22
    .line 23
    const-string v3, "RowSmaller"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lpc/F;->RowSmaller:Lpc/F;

    .line 30
    .line 31
    new-instance v3, Lpc/F;

    .line 32
    .line 33
    const-string v4, "RowSmallerNoText"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Lpc/F;->RowSmallerNoText:Lpc/F;

    .line 40
    .line 41
    new-instance v4, Lpc/F;

    .line 42
    .line 43
    const-string v5, "RowSmallest"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v4, Lpc/F;->RowSmallest:Lpc/F;

    .line 50
    .line 51
    new-instance v5, Lpc/F;

    .line 52
    .line 53
    const-string v6, "ScrollingGrid"

    .line 54
    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v5, Lpc/F;->ScrollingGrid:Lpc/F;

    .line 60
    .line 61
    new-instance v6, Lpc/F;

    .line 62
    .line 63
    const-string v7, "ScrollingGridSmaller"

    .line 64
    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v6, v7, v8}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v6, Lpc/F;->ScrollingGridSmaller:Lpc/F;

    .line 70
    .line 71
    new-instance v7, Lpc/F;

    .line 72
    .line 73
    const-string v8, "ScrollingList"

    .line 74
    .line 75
    const/4 v9, 0x7

    .line 76
    invoke-direct {v7, v8, v9}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    sput-object v7, Lpc/F;->ScrollingList:Lpc/F;

    .line 80
    .line 81
    filled-new-array/range {v0 .. v7}, [Lpc/F;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    sput-object v0, Lpc/F;->$VALUES:[Lpc/F;

    .line 86
    .line 87
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    sput-object v0, Lpc/F;->$ENTRIES:Lhi/a;

    .line 92
    .line 93
    new-instance v0, Lpc/F$a;

    .line 94
    .line 95
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 96
    .line 97
    .line 98
    sput-object v0, Lpc/F;->Companion:Lpc/F$a;

    .line 99
    .line 100
    const/16 v0, 0x290

    .line 101
    .line 102
    int-to-float v0, v0

    .line 103
    sput v0, Lpc/F;->minWidthRow:F

    .line 104
    .line 105
    const/16 v0, 0xa0

    .line 106
    .line 107
    int-to-float v0, v0

    .line 108
    sput v0, Lpc/F;->minHeightRow:F

    .line 109
    .line 110
    const/16 v1, 0xc4

    .line 111
    .line 112
    int-to-float v1, v1

    .line 113
    sput v1, Lpc/F;->minHeightRowWithText:F

    .line 114
    .line 115
    const/16 v1, 0x200

    .line 116
    .line 117
    int-to-float v1, v1

    .line 118
    sput v1, Lpc/F;->minWidthRowSmaller:F

    .line 119
    .line 120
    const/16 v1, 0x88

    .line 121
    .line 122
    int-to-float v1, v1

    .line 123
    sput v1, Lpc/F;->minHeightRowSmaller:F

    .line 124
    .line 125
    const/16 v2, 0xac

    .line 126
    .line 127
    int-to-float v2, v2

    .line 128
    sput v2, Lpc/F;->minHeightRowSmallerWithText:F

    .line 129
    .line 130
    const/16 v2, 0x164

    .line 131
    .line 132
    int-to-float v2, v2

    .line 133
    sput v2, Lpc/F;->minWidthRowSmallest:F

    .line 134
    .line 135
    const/16 v2, 0x6e

    .line 136
    .line 137
    int-to-float v2, v2

    .line 138
    sput v2, Lpc/F;->minHeightRowSmallest:F

    .line 139
    .line 140
    const/16 v2, 0x7e

    .line 141
    .line 142
    int-to-float v2, v2

    .line 143
    sput v2, Lpc/F;->minWidthGrid:F

    .line 144
    .line 145
    sput v0, Lpc/F;->minHeightGrid:F

    .line 146
    .line 147
    const/16 v0, 0x66

    .line 148
    .line 149
    int-to-float v0, v0

    .line 150
    sput v0, Lpc/F;->minWidthGridSmaller:F

    .line 151
    .line 152
    sput v1, Lpc/F;->minHeightSmaller:F

    .line 153
    .line 154
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static final synthetic a()F
    .locals 1

    .line 1
    sget v0, Lpc/F;->minHeightGrid:F

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic e()F
    .locals 1

    .line 1
    sget v0, Lpc/F;->minHeightRow:F

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic g()F
    .locals 1

    .line 1
    sget v0, Lpc/F;->minHeightRowSmaller:F

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic n()F
    .locals 1

    .line 1
    sget v0, Lpc/F;->minHeightRowSmallerWithText:F

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic o()F
    .locals 1

    .line 1
    sget v0, Lpc/F;->minHeightRowSmallest:F

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic p()F
    .locals 1

    .line 1
    sget v0, Lpc/F;->minHeightRowWithText:F

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic q()F
    .locals 1

    .line 1
    sget v0, Lpc/F;->minHeightSmaller:F

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic r()F
    .locals 1

    .line 1
    sget v0, Lpc/F;->minWidthGrid:F

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic s()F
    .locals 1

    .line 1
    sget v0, Lpc/F;->minWidthGridSmaller:F

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic t()F
    .locals 1

    .line 1
    sget v0, Lpc/F;->minWidthRow:F

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic u()F
    .locals 1

    .line 1
    sget v0, Lpc/F;->minWidthRowSmaller:F

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic v()F
    .locals 1

    .line 1
    sget v0, Lpc/F;->minWidthRowSmallest:F

    .line 2
    .line 3
    return v0
.end method

.method public static valueOf(Ljava/lang/String;)Lpc/F;
    .locals 1

    .line 1
    const-class v0, Lpc/F;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lpc/F;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lpc/F;
    .locals 1

    .line 1
    sget-object v0, Lpc/F;->$VALUES:[Lpc/F;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lpc/F;

    .line 8
    .line 9
    return-object v0
.end method
