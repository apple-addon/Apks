.class public final enum Lcom/auraudio/subsonicapi/entity/AlbumListType;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/auraudio/subsonicapi/entity/AlbumListType;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/auraudio/subsonicapi/entity/AlbumListType;

.field public static final enum BY_GENRE:Lcom/auraudio/subsonicapi/entity/AlbumListType;

.field public static final enum BY_YEAR:Lcom/auraudio/subsonicapi/entity/AlbumListType;

.field public static final enum FREQUENT:Lcom/auraudio/subsonicapi/entity/AlbumListType;

.field public static final enum HIGHEST:Lcom/auraudio/subsonicapi/entity/AlbumListType;

.field public static final enum NEWEST:Lcom/auraudio/subsonicapi/entity/AlbumListType;

.field public static final enum RANDOM:Lcom/auraudio/subsonicapi/entity/AlbumListType;

.field public static final enum RECENT:Lcom/auraudio/subsonicapi/entity/AlbumListType;

.field public static final enum SORTED_BY_ARTIST:Lcom/auraudio/subsonicapi/entity/AlbumListType;

.field public static final enum SORTED_BY_NAME:Lcom/auraudio/subsonicapi/entity/AlbumListType;

.field public static final enum STARRED:Lcom/auraudio/subsonicapi/entity/AlbumListType;


# instance fields
.field private typeName:Ljava/lang/String;


# direct methods
.method private static synthetic $values()[Lcom/auraudio/subsonicapi/entity/AlbumListType;
    .locals 3

    .line 1
    const/16 v0, 0xa

    .line 2
    .line 3
    new-array v0, v0, [Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 4
    .line 5
    sget-object v1, Lcom/auraudio/subsonicapi/entity/AlbumListType;->RANDOM:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    aput-object v1, v0, v2

    .line 9
    .line 10
    sget-object v1, Lcom/auraudio/subsonicapi/entity/AlbumListType;->NEWEST:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    aput-object v1, v0, v2

    .line 14
    .line 15
    sget-object v1, Lcom/auraudio/subsonicapi/entity/AlbumListType;->HIGHEST:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    aput-object v1, v0, v2

    .line 19
    .line 20
    sget-object v1, Lcom/auraudio/subsonicapi/entity/AlbumListType;->FREQUENT:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 21
    .line 22
    const/4 v2, 0x3

    .line 23
    aput-object v1, v0, v2

    .line 24
    .line 25
    sget-object v1, Lcom/auraudio/subsonicapi/entity/AlbumListType;->RECENT:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 26
    .line 27
    const/4 v2, 0x4

    .line 28
    aput-object v1, v0, v2

    .line 29
    .line 30
    sget-object v1, Lcom/auraudio/subsonicapi/entity/AlbumListType;->SORTED_BY_NAME:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 31
    .line 32
    const/4 v2, 0x5

    .line 33
    aput-object v1, v0, v2

    .line 34
    .line 35
    sget-object v1, Lcom/auraudio/subsonicapi/entity/AlbumListType;->SORTED_BY_ARTIST:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 36
    .line 37
    const/4 v2, 0x6

    .line 38
    aput-object v1, v0, v2

    .line 39
    .line 40
    sget-object v1, Lcom/auraudio/subsonicapi/entity/AlbumListType;->STARRED:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 41
    .line 42
    const/4 v2, 0x7

    .line 43
    aput-object v1, v0, v2

    .line 44
    .line 45
    sget-object v1, Lcom/auraudio/subsonicapi/entity/AlbumListType;->BY_YEAR:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 46
    .line 47
    const/16 v2, 0x8

    .line 48
    .line 49
    aput-object v1, v0, v2

    .line 50
    .line 51
    sget-object v1, Lcom/auraudio/subsonicapi/entity/AlbumListType;->BY_GENRE:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 52
    .line 53
    const/16 v2, 0x9

    .line 54
    .line 55
    aput-object v1, v0, v2

    .line 56
    .line 57
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "random"

    .line 5
    .line 6
    const-string v3, "RANDOM"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/subsonicapi/entity/AlbumListType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->RANDOM:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 12
    .line 13
    new-instance v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "newest"

    .line 17
    .line 18
    const-string v3, "NEWEST"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/subsonicapi/entity/AlbumListType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->NEWEST:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 24
    .line 25
    new-instance v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "highest"

    .line 29
    .line 30
    const-string v3, "HIGHEST"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/subsonicapi/entity/AlbumListType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->HIGHEST:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 36
    .line 37
    new-instance v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const-string v2, "frequent"

    .line 41
    .line 42
    const-string v3, "FREQUENT"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/subsonicapi/entity/AlbumListType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->FREQUENT:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 48
    .line 49
    new-instance v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    const-string v2, "recent"

    .line 53
    .line 54
    const-string v3, "RECENT"

    .line 55
    .line 56
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/subsonicapi/entity/AlbumListType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->RECENT:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 60
    .line 61
    new-instance v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 62
    .line 63
    const/4 v1, 0x5

    .line 64
    const-string v2, "alphabeticalByName"

    .line 65
    .line 66
    const-string v3, "SORTED_BY_NAME"

    .line 67
    .line 68
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/subsonicapi/entity/AlbumListType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->SORTED_BY_NAME:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 72
    .line 73
    new-instance v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 74
    .line 75
    const/4 v1, 0x6

    .line 76
    const-string v2, "alphabeticalByArtist"

    .line 77
    .line 78
    const-string v3, "SORTED_BY_ARTIST"

    .line 79
    .line 80
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/subsonicapi/entity/AlbumListType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sput-object v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->SORTED_BY_ARTIST:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 84
    .line 85
    new-instance v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 86
    .line 87
    const/4 v1, 0x7

    .line 88
    const-string v2, "starred"

    .line 89
    .line 90
    const-string v3, "STARRED"

    .line 91
    .line 92
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/subsonicapi/entity/AlbumListType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    sput-object v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->STARRED:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 96
    .line 97
    new-instance v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 98
    .line 99
    const/16 v1, 0x8

    .line 100
    .line 101
    const-string v2, "byYear"

    .line 102
    .line 103
    const-string v3, "BY_YEAR"

    .line 104
    .line 105
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/subsonicapi/entity/AlbumListType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 106
    .line 107
    .line 108
    sput-object v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->BY_YEAR:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 109
    .line 110
    new-instance v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 111
    .line 112
    const/16 v1, 0x9

    .line 113
    .line 114
    const-string v2, "byGenre"

    .line 115
    .line 116
    const-string v3, "BY_GENRE"

    .line 117
    .line 118
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/subsonicapi/entity/AlbumListType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 119
    .line 120
    .line 121
    sput-object v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->BY_GENRE:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 122
    .line 123
    invoke-static {}, Lcom/auraudio/subsonicapi/entity/AlbumListType;->$values()[Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    sput-object v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->$VALUES:[Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 128
    .line 129
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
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
    iput-object p3, p0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->typeName:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static fromName(Ljava/lang/String;)Lcom/auraudio/subsonicapi/entity/AlbumListType;
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->RANDOM:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->typeName:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->NEWEST:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 13
    .line 14
    iget-object v1, v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->typeName:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_1
    sget-object v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->HIGHEST:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 24
    .line 25
    iget-object v1, v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->typeName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    return-object v0

    .line 34
    :cond_2
    sget-object v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->FREQUENT:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 35
    .line 36
    iget-object v1, v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->typeName:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_3

    .line 43
    .line 44
    return-object v0

    .line 45
    :cond_3
    sget-object v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->RECENT:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 46
    .line 47
    iget-object v1, v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->typeName:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_4

    .line 54
    .line 55
    return-object v0

    .line 56
    :cond_4
    sget-object v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->SORTED_BY_NAME:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 57
    .line 58
    iget-object v1, v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->typeName:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_5

    .line 65
    .line 66
    return-object v0

    .line 67
    :cond_5
    sget-object v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->SORTED_BY_ARTIST:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 68
    .line 69
    iget-object v1, v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->typeName:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_6

    .line 76
    .line 77
    return-object v0

    .line 78
    :cond_6
    sget-object v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->STARRED:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 79
    .line 80
    iget-object v1, v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->typeName:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-eqz v1, :cond_7

    .line 87
    .line 88
    return-object v0

    .line 89
    :cond_7
    sget-object v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->BY_YEAR:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 90
    .line 91
    iget-object v1, v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->typeName:Ljava/lang/String;

    .line 92
    .line 93
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-eqz v1, :cond_8

    .line 98
    .line 99
    return-object v0

    .line 100
    :cond_8
    sget-object v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->BY_GENRE:Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 101
    .line 102
    iget-object v1, v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->typeName:Ljava/lang/String;

    .line 103
    .line 104
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-eqz v1, :cond_9

    .line 109
    .line 110
    return-object v0

    .line 111
    :cond_9
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 112
    .line 113
    new-instance v1, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 116
    .line 117
    .line 118
    const-string v2, "Unknown type: "

    .line 119
    .line 120
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    throw v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/auraudio/subsonicapi/entity/AlbumListType;
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/auraudio/subsonicapi/entity/AlbumListType;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->$VALUES:[Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/auraudio/subsonicapi/entity/AlbumListType;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/auraudio/subsonicapi/entity/AlbumListType;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/subsonicapi/entity/AlbumListType;->typeName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
