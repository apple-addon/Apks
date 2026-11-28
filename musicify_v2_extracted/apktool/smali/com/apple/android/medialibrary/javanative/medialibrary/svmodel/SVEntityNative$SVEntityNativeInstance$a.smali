.class public final enum Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

.field public static final enum ENTITY_TYPE_ALBUM:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

.field public static final enum ENTITY_TYPE_ARTIST:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

.field public static final enum ENTITY_TYPE_COLLABORATOR:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

.field public static final enum ENTITY_TYPE_COMPOSER:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

.field public static final enum ENTITY_TYPE_GENRE:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

.field public static final enum ENTITY_TYPE_ITEM:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

.field public static final enum ENTITY_TYPE_ITEM_ARTIST:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

.field public static final enum ENTITY_TYPE_NONE:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

.field public static final enum ENTITY_TYPE_PERSON:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

.field public static final enum ENTITY_TYPE_PLAYLIST:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

.field public static final enum ENTITY_TYPE_REACTION:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;


# instance fields
.field private type:I


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .line 1
    new-instance v0, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 2
    .line 3
    const-string v1, "ENTITY_TYPE_NONE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_NONE:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 10
    .line 11
    new-instance v1, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 12
    .line 13
    const-string v2, "ENTITY_TYPE_ITEM"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_ITEM:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 20
    .line 21
    new-instance v2, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 22
    .line 23
    const-string v3, "ENTITY_TYPE_ALBUM"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_ALBUM:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 30
    .line 31
    new-instance v3, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 32
    .line 33
    const-string v4, "ENTITY_TYPE_ARTIST"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5, v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_ARTIST:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 40
    .line 41
    new-instance v4, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 42
    .line 43
    const-string v5, "ENTITY_TYPE_ITEM_ARTIST"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v4, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_ITEM_ARTIST:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 50
    .line 51
    new-instance v5, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 52
    .line 53
    const-string v6, "ENTITY_TYPE_PLAYLIST"

    .line 54
    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7, v7}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v5, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_PLAYLIST:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 60
    .line 61
    new-instance v6, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 62
    .line 63
    const-string v7, "ENTITY_TYPE_GENRE"

    .line 64
    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v6, v7, v8, v8}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;-><init>(Ljava/lang/String;II)V

    .line 67
    .line 68
    .line 69
    sput-object v6, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_GENRE:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 70
    .line 71
    new-instance v7, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 72
    .line 73
    const-string v8, "ENTITY_TYPE_COMPOSER"

    .line 74
    .line 75
    const/4 v9, 0x7

    .line 76
    invoke-direct {v7, v8, v9, v9}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;-><init>(Ljava/lang/String;II)V

    .line 77
    .line 78
    .line 79
    sput-object v7, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_COMPOSER:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 80
    .line 81
    new-instance v8, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 82
    .line 83
    const-string v9, "ENTITY_TYPE_PERSON"

    .line 84
    .line 85
    const/16 v10, 0x8

    .line 86
    .line 87
    invoke-direct {v8, v9, v10, v10}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;-><init>(Ljava/lang/String;II)V

    .line 88
    .line 89
    .line 90
    sput-object v8, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_PERSON:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 91
    .line 92
    new-instance v9, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 93
    .line 94
    const-string v10, "ENTITY_TYPE_REACTION"

    .line 95
    .line 96
    const/16 v11, 0x9

    .line 97
    .line 98
    invoke-direct {v9, v10, v11, v11}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;-><init>(Ljava/lang/String;II)V

    .line 99
    .line 100
    .line 101
    sput-object v9, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_REACTION:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 102
    .line 103
    new-instance v10, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 104
    .line 105
    const-string v11, "ENTITY_TYPE_COLLABORATOR"

    .line 106
    .line 107
    const/16 v12, 0xa

    .line 108
    .line 109
    invoke-direct {v10, v11, v12, v12}, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;-><init>(Ljava/lang/String;II)V

    .line 110
    .line 111
    .line 112
    sput-object v10, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->ENTITY_TYPE_COLLABORATOR:Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 113
    .line 114
    filled-new-array/range {v0 .. v10}, [Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    sput-object v0, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->$VALUES:[Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 119
    .line 120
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
    iput p3, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->type:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->$VALUES:[Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/svmodel/SVEntityNative$SVEntityNativeInstance$a;->type:I

    .line 2
    .line 3
    return p0
.end method
