.class public final enum Ll8/a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ll8/a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Ll8/a;

.field public static final enum CONCERN_TYPE_CREDITS:Ll8/a;

.field public static final enum CONCERN_TYPE_CREDIT_ARTIST:Ll8/a;

.field public static final enum CONCERN_TYPE_LYRICS:Ll8/a;

.field public static final enum CONCERN_TYPE_PLAYLIST_EDIT:Ll8/a;

.field public static final enum CONCERN_TYPE_PROFILE:Ll8/a;

.field public static final enum CONCERN_TYPE_QUERY_CONTEXT:Ll8/a;

.field public static final enum CONCERN_TYPE_SHARED_PLAYLIST:Ll8/a;


# instance fields
.field private final concernActionItemType:Ljava/lang/String;

.field private final freeFormTextId:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    .line 1
    new-instance v0, Ll8/a;

    .line 2
    .line 3
    const-string v1, "CONCERN_TYPE_SHARED_PLAYLIST"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const-string v3, "PUBLIC_PLAYLIST"

    .line 7
    .line 8
    const-string v4, "CONCERN_NOT_LISTED"

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Ll8/a;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Ll8/a;->CONCERN_TYPE_SHARED_PLAYLIST:Ll8/a;

    .line 14
    .line 15
    new-instance v1, Ll8/a;

    .line 16
    .line 17
    const-string v2, "SOCIAL_PROFILE"

    .line 18
    .line 19
    const-string v3, "CONCERN_TYPE_PROFILE"

    .line 20
    .line 21
    const/4 v5, 0x1

    .line 22
    invoke-direct {v1, v3, v5, v2, v4}, Ll8/a;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    sput-object v1, Ll8/a;->CONCERN_TYPE_PROFILE:Ll8/a;

    .line 26
    .line 27
    new-instance v2, Ll8/a;

    .line 28
    .line 29
    const-string v3, "CONCERN_TYPE_LYRICS"

    .line 30
    .line 31
    const/4 v5, 0x2

    .line 32
    const-string v6, "LYRICS"

    .line 33
    .line 34
    const-string v7, "LYRICS_NOT_LISTED"

    .line 35
    .line 36
    invoke-direct {v2, v3, v5, v6, v7}, Ll8/a;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    sput-object v2, Ll8/a;->CONCERN_TYPE_LYRICS:Ll8/a;

    .line 40
    .line 41
    new-instance v3, Ll8/a;

    .line 42
    .line 43
    const-string v5, "CREDITS"

    .line 44
    .line 45
    const-string v6, "CONCERN_TYPE_CREDITS"

    .line 46
    .line 47
    const/4 v7, 0x3

    .line 48
    invoke-direct {v3, v6, v7, v5, v4}, Ll8/a;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    sput-object v3, Ll8/a;->CONCERN_TYPE_CREDITS:Ll8/a;

    .line 52
    .line 53
    move-object v5, v4

    .line 54
    new-instance v4, Ll8/a;

    .line 55
    .line 56
    const-string v6, "CREDIT_ARTISTS"

    .line 57
    .line 58
    const-string v7, "CONCERN_TYPE_CREDIT_ARTIST"

    .line 59
    .line 60
    const/4 v8, 0x4

    .line 61
    invoke-direct {v4, v7, v8, v6, v5}, Ll8/a;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    sput-object v4, Ll8/a;->CONCERN_TYPE_CREDIT_ARTIST:Ll8/a;

    .line 65
    .line 66
    move-object v6, v5

    .line 67
    new-instance v5, Ll8/a;

    .line 68
    .line 69
    const-string v7, "QUERY_CONTEXT"

    .line 70
    .line 71
    const-string v8, "CONCERN_TYPE_QUERY_CONTEXT"

    .line 72
    .line 73
    const/4 v9, 0x5

    .line 74
    invoke-direct {v5, v8, v9, v7, v6}, Ll8/a;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    sput-object v5, Ll8/a;->CONCERN_TYPE_QUERY_CONTEXT:Ll8/a;

    .line 78
    .line 79
    move-object v7, v6

    .line 80
    new-instance v6, Ll8/a;

    .line 81
    .line 82
    const-string v8, "PLAYLIST-EDIT"

    .line 83
    .line 84
    const-string v9, "CONCERN_TYPE_PLAYLIST_EDIT"

    .line 85
    .line 86
    const/4 v10, 0x6

    .line 87
    invoke-direct {v6, v9, v10, v8, v7}, Ll8/a;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    sput-object v6, Ll8/a;->CONCERN_TYPE_PLAYLIST_EDIT:Ll8/a;

    .line 91
    .line 92
    filled-new-array/range {v0 .. v6}, [Ll8/a;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    sput-object v0, Ll8/a;->$VALUES:[Ll8/a;

    .line 97
    .line 98
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    sput-object v0, Ll8/a;->$ENTRIES:Lhi/a;

    .line 103
    .line 104
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Ll8/a;->concernActionItemType:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p4, p0, Ll8/a;->freeFormTextId:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Ll8/a;
    .locals 1

    .line 1
    const-class v0, Ll8/a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ll8/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Ll8/a;
    .locals 1

    .line 1
    sget-object v0, Ll8/a;->$VALUES:[Ll8/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ll8/a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Ll8/a;->concernActionItemType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
