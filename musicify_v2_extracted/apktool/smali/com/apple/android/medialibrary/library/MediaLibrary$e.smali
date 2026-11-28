.class public final enum Lcom/apple/android/medialibrary/library/MediaLibrary$e;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/library/MediaLibrary;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$e;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/medialibrary/library/MediaLibrary$e;

.field public static final enum EntityTypeAlbum:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

.field public static final enum EntityTypeAlbumArtist:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

.field public static final enum EntityTypeArtist:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

.field public static final enum EntityTypeComposer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

.field public static final enum EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

.field public static final enum EntityTypeContainerItem:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

.field public static final enum EntityTypeContainerItemPerson:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

.field public static final enum EntityTypeGenre:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

.field public static final enum EntityTypeLibraryProperty:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

.field public static final enum EntityTypePerson:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

.field public static final enum EntityTypeStoreLink:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

.field public static final enum EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

.field public static final enum EntityTypeUnknown:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

.field private static allValues:[Lcom/apple/android/medialibrary/library/MediaLibrary$e;


# instance fields
.field private final entityType:I


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .line 1
    new-instance v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 2
    .line 3
    const-string v1, "EntityTypeUnknown"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, -0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/medialibrary/library/MediaLibrary$e;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeUnknown:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 11
    .line 12
    new-instance v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 13
    .line 14
    const-string v3, "EntityTypeTrack"

    .line 15
    .line 16
    const/4 v4, 0x1

    .line 17
    invoke-direct {v1, v3, v4, v2}, Lcom/apple/android/medialibrary/library/MediaLibrary$e;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 21
    .line 22
    new-instance v2, Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 23
    .line 24
    const-string v3, "EntityTypeContainer"

    .line 25
    .line 26
    const/4 v5, 0x2

    .line 27
    invoke-direct {v2, v3, v5, v4}, Lcom/apple/android/medialibrary/library/MediaLibrary$e;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 31
    .line 32
    new-instance v3, Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 33
    .line 34
    const-string v4, "EntityTypeArtist"

    .line 35
    .line 36
    const/4 v6, 0x3

    .line 37
    invoke-direct {v3, v4, v6, v5}, Lcom/apple/android/medialibrary/library/MediaLibrary$e;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v3, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeArtist:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 41
    .line 42
    new-instance v4, Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 43
    .line 44
    const-string v5, "EntityTypeGenre"

    .line 45
    .line 46
    const/4 v7, 0x4

    .line 47
    invoke-direct {v4, v5, v7, v6}, Lcom/apple/android/medialibrary/library/MediaLibrary$e;-><init>(Ljava/lang/String;II)V

    .line 48
    .line 49
    .line 50
    sput-object v4, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeGenre:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 51
    .line 52
    new-instance v5, Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 53
    .line 54
    const-string v6, "EntityTypeAlbum"

    .line 55
    .line 56
    const/4 v8, 0x5

    .line 57
    invoke-direct {v5, v6, v8, v7}, Lcom/apple/android/medialibrary/library/MediaLibrary$e;-><init>(Ljava/lang/String;II)V

    .line 58
    .line 59
    .line 60
    sput-object v5, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbum:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 61
    .line 62
    new-instance v6, Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 63
    .line 64
    const-string v7, "EntityTypeComposer"

    .line 65
    .line 66
    const/4 v9, 0x6

    .line 67
    invoke-direct {v6, v7, v9, v8}, Lcom/apple/android/medialibrary/library/MediaLibrary$e;-><init>(Ljava/lang/String;II)V

    .line 68
    .line 69
    .line 70
    sput-object v6, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeComposer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 71
    .line 72
    new-instance v7, Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 73
    .line 74
    const-string v8, "EntityTypeStoreLink"

    .line 75
    .line 76
    const/4 v10, 0x7

    .line 77
    invoke-direct {v7, v8, v10, v9}, Lcom/apple/android/medialibrary/library/MediaLibrary$e;-><init>(Ljava/lang/String;II)V

    .line 78
    .line 79
    .line 80
    sput-object v7, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeStoreLink:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 81
    .line 82
    new-instance v8, Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 83
    .line 84
    const-string v9, "EntityTypeAlbumArtist"

    .line 85
    .line 86
    const/16 v11, 0x8

    .line 87
    .line 88
    invoke-direct {v8, v9, v11, v10}, Lcom/apple/android/medialibrary/library/MediaLibrary$e;-><init>(Ljava/lang/String;II)V

    .line 89
    .line 90
    .line 91
    sput-object v8, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbumArtist:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 92
    .line 93
    new-instance v9, Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 94
    .line 95
    const-string v10, "EntityTypeLibraryProperty"

    .line 96
    .line 97
    const/16 v12, 0x9

    .line 98
    .line 99
    invoke-direct {v9, v10, v12, v11}, Lcom/apple/android/medialibrary/library/MediaLibrary$e;-><init>(Ljava/lang/String;II)V

    .line 100
    .line 101
    .line 102
    sput-object v9, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeLibraryProperty:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 103
    .line 104
    new-instance v10, Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 105
    .line 106
    const-string v11, "EntityTypeContainerItem"

    .line 107
    .line 108
    const/16 v13, 0xa

    .line 109
    .line 110
    invoke-direct {v10, v11, v13, v12}, Lcom/apple/android/medialibrary/library/MediaLibrary$e;-><init>(Ljava/lang/String;II)V

    .line 111
    .line 112
    .line 113
    sput-object v10, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainerItem:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 114
    .line 115
    new-instance v11, Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 116
    .line 117
    const-string v12, "EntityTypePerson"

    .line 118
    .line 119
    const/16 v14, 0xb

    .line 120
    .line 121
    invoke-direct {v11, v12, v14, v13}, Lcom/apple/android/medialibrary/library/MediaLibrary$e;-><init>(Ljava/lang/String;II)V

    .line 122
    .line 123
    .line 124
    sput-object v11, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypePerson:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 125
    .line 126
    new-instance v12, Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 127
    .line 128
    const-string v13, "EntityTypeContainerItemPerson"

    .line 129
    .line 130
    const/16 v15, 0xc

    .line 131
    .line 132
    invoke-direct {v12, v13, v15, v14}, Lcom/apple/android/medialibrary/library/MediaLibrary$e;-><init>(Ljava/lang/String;II)V

    .line 133
    .line 134
    .line 135
    sput-object v12, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainerItemPerson:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 136
    .line 137
    filled-new-array/range {v0 .. v12}, [Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    sput-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->$VALUES:[Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 142
    .line 143
    invoke-static {}, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->values()[Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    sput-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->allValues:[Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 148
    .line 149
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
    iput p3, p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->entityType:I

    .line 5
    .line 6
    return-void
.end method

.method public static a(I)Lcom/apple/android/medialibrary/library/MediaLibrary$e;
    .locals 6

    .line 1
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeUnknown:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->allValues:[Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 4
    .line 5
    array-length v2, v1

    .line 6
    const/4 v3, 0x0

    .line 7
    :goto_0
    if-ge v3, v2, :cond_1

    .line 8
    .line 9
    aget-object v4, v1, v3

    .line 10
    .line 11
    iget v5, v4, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->entityType:I

    .line 12
    .line 13
    if-ne v5, p0, :cond_0

    .line 14
    .line 15
    return-object v4

    .line 16
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/medialibrary/library/MediaLibrary$e;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/medialibrary/library/MediaLibrary$e;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->$VALUES:[Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/medialibrary/library/MediaLibrary$e;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final e()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->entityType:I

    .line 2
    .line 3
    return p0
.end method
