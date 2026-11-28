.class public final enum LOa/d;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LOa/d;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[LOa/d;

.field public static final enum BY_ARTIST:LOa/d;

.field public static final enum BY_NEWEST_FIRST:LOa/d;

.field public static final enum BY_OLDEST_FIRST:LOa/d;

.field public static final enum BY_PLAYLIST_TYPE:LOa/d;

.field public static final enum BY_RECENTLY_ADDED:LOa/d;

.field public static final enum BY_RECENTLY_DOWNLOADED:LOa/d;

.field public static final enum BY_RECENTLY_PLAYED:LOa/d;

.field public static final enum BY_RECENTLY_UPDATED:LOa/d;

.field public static final enum BY_TITLE:LOa/d;


# instance fields
.field private final displayStringId:I


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    new-instance v0, LOa/d;

    .line 2
    .line 3
    const v1, 0x7f140abe

    .line 4
    .line 5
    .line 6
    const-string v2, "BY_ARTIST"

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-direct {v0, v2, v3, v1}, LOa/d;-><init>(Ljava/lang/String;II)V

    .line 10
    .line 11
    .line 12
    sput-object v0, LOa/d;->BY_ARTIST:LOa/d;

    .line 13
    .line 14
    new-instance v1, LOa/d;

    .line 15
    .line 16
    const v2, 0x7f140ac6

    .line 17
    .line 18
    .line 19
    const-string v3, "BY_TITLE"

    .line 20
    .line 21
    const/4 v4, 0x1

    .line 22
    invoke-direct {v1, v3, v4, v2}, LOa/d;-><init>(Ljava/lang/String;II)V

    .line 23
    .line 24
    .line 25
    sput-object v1, LOa/d;->BY_TITLE:LOa/d;

    .line 26
    .line 27
    new-instance v2, LOa/d;

    .line 28
    .line 29
    const v3, 0x7f140ac1

    .line 30
    .line 31
    .line 32
    const-string v4, "BY_PLAYLIST_TYPE"

    .line 33
    .line 34
    const/4 v5, 0x2

    .line 35
    invoke-direct {v2, v4, v5, v3}, LOa/d;-><init>(Ljava/lang/String;II)V

    .line 36
    .line 37
    .line 38
    sput-object v2, LOa/d;->BY_PLAYLIST_TYPE:LOa/d;

    .line 39
    .line 40
    new-instance v3, LOa/d;

    .line 41
    .line 42
    const v4, 0x7f140ac2

    .line 43
    .line 44
    .line 45
    const-string v5, "BY_RECENTLY_ADDED"

    .line 46
    .line 47
    const/4 v6, 0x3

    .line 48
    invoke-direct {v3, v5, v6, v4}, LOa/d;-><init>(Ljava/lang/String;II)V

    .line 49
    .line 50
    .line 51
    sput-object v3, LOa/d;->BY_RECENTLY_ADDED:LOa/d;

    .line 52
    .line 53
    new-instance v4, LOa/d;

    .line 54
    .line 55
    const v5, 0x7f140ac0

    .line 56
    .line 57
    .line 58
    const-string v6, "BY_OLDEST_FIRST"

    .line 59
    .line 60
    const/4 v7, 0x4

    .line 61
    invoke-direct {v4, v6, v7, v5}, LOa/d;-><init>(Ljava/lang/String;II)V

    .line 62
    .line 63
    .line 64
    sput-object v4, LOa/d;->BY_OLDEST_FIRST:LOa/d;

    .line 65
    .line 66
    new-instance v5, LOa/d;

    .line 67
    .line 68
    const v6, 0x7f140abf

    .line 69
    .line 70
    .line 71
    const-string v7, "BY_NEWEST_FIRST"

    .line 72
    .line 73
    const/4 v8, 0x5

    .line 74
    invoke-direct {v5, v7, v8, v6}, LOa/d;-><init>(Ljava/lang/String;II)V

    .line 75
    .line 76
    .line 77
    sput-object v5, LOa/d;->BY_NEWEST_FIRST:LOa/d;

    .line 78
    .line 79
    new-instance v6, LOa/d;

    .line 80
    .line 81
    const v7, 0x7f140ac4

    .line 82
    .line 83
    .line 84
    const-string v8, "BY_RECENTLY_PLAYED"

    .line 85
    .line 86
    const/4 v9, 0x6

    .line 87
    invoke-direct {v6, v8, v9, v7}, LOa/d;-><init>(Ljava/lang/String;II)V

    .line 88
    .line 89
    .line 90
    sput-object v6, LOa/d;->BY_RECENTLY_PLAYED:LOa/d;

    .line 91
    .line 92
    new-instance v7, LOa/d;

    .line 93
    .line 94
    const v8, 0x7f140ac3

    .line 95
    .line 96
    .line 97
    const-string v9, "BY_RECENTLY_DOWNLOADED"

    .line 98
    .line 99
    const/4 v10, 0x7

    .line 100
    invoke-direct {v7, v9, v10, v8}, LOa/d;-><init>(Ljava/lang/String;II)V

    .line 101
    .line 102
    .line 103
    sput-object v7, LOa/d;->BY_RECENTLY_DOWNLOADED:LOa/d;

    .line 104
    .line 105
    new-instance v8, LOa/d;

    .line 106
    .line 107
    const v9, 0x7f140ac5

    .line 108
    .line 109
    .line 110
    const-string v10, "BY_RECENTLY_UPDATED"

    .line 111
    .line 112
    const/16 v11, 0x8

    .line 113
    .line 114
    invoke-direct {v8, v10, v11, v9}, LOa/d;-><init>(Ljava/lang/String;II)V

    .line 115
    .line 116
    .line 117
    sput-object v8, LOa/d;->BY_RECENTLY_UPDATED:LOa/d;

    .line 118
    .line 119
    filled-new-array/range {v0 .. v8}, [LOa/d;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    sput-object v0, LOa/d;->$VALUES:[LOa/d;

    .line 124
    .line 125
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
    iput p3, p0, LOa/d;->displayStringId:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LOa/d;
    .locals 1

    .line 1
    const-class v0, LOa/d;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LOa/d;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LOa/d;
    .locals 1

    .line 1
    sget-object v0, LOa/d;->$VALUES:[LOa/d;

    .line 2
    .line 3
    invoke-virtual {v0}, [LOa/d;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LOa/d;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, LOa/d;->displayStringId:I

    .line 2
    .line 3
    return p0
.end method

.method public final getPosition()I
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    add-int/lit8 p0, p0, 0x1

    .line 6
    .line 7
    return p0
.end method
