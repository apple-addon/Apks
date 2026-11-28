.class public final enum Lcom/apple/android/music/utils/w0;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/utils/w0;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lcom/apple/android/music/utils/w0;

.field public static final enum COVER_ONLY:Lcom/apple/android/music/utils/w0;

.field public static final enum EXISTING_PLAYLIST:Lcom/apple/android/music/utils/w0;

.field public static final enum NEW_PLAYLIST:Lcom/apple/android/music/utils/w0;

.field public static final enum NEW_PLAYLIST_WITH_TRACKS:Lcom/apple/android/music/utils/w0;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lcom/apple/android/music/utils/w0;

    .line 2
    .line 3
    const-string v1, "NEW_PLAYLIST"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/android/music/utils/w0;->NEW_PLAYLIST:Lcom/apple/android/music/utils/w0;

    .line 10
    .line 11
    new-instance v1, Lcom/apple/android/music/utils/w0;

    .line 12
    .line 13
    const-string v2, "NEW_PLAYLIST_WITH_TRACKS"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lcom/apple/android/music/utils/w0;->NEW_PLAYLIST_WITH_TRACKS:Lcom/apple/android/music/utils/w0;

    .line 20
    .line 21
    new-instance v2, Lcom/apple/android/music/utils/w0;

    .line 22
    .line 23
    const-string v3, "EXISTING_PLAYLIST"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lcom/apple/android/music/utils/w0;->EXISTING_PLAYLIST:Lcom/apple/android/music/utils/w0;

    .line 30
    .line 31
    new-instance v3, Lcom/apple/android/music/utils/w0;

    .line 32
    .line 33
    const-string v4, "COVER_ONLY"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Lcom/apple/android/music/utils/w0;->COVER_ONLY:Lcom/apple/android/music/utils/w0;

    .line 40
    .line 41
    filled-new-array {v0, v1, v2, v3}, [Lcom/apple/android/music/utils/w0;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lcom/apple/android/music/utils/w0;->$VALUES:[Lcom/apple/android/music/utils/w0;

    .line 46
    .line 47
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Lcom/apple/android/music/utils/w0;->$ENTRIES:Lhi/a;

    .line 52
    .line 53
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/utils/w0;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/utils/w0;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/utils/w0;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/utils/w0;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/utils/w0;->$VALUES:[Lcom/apple/android/music/utils/w0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/utils/w0;

    .line 8
    .line 9
    return-object v0
.end method
