.class public final enum LN6/f$b;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN6/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LN6/f$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LN6/f$b;

.field public static final enum CollectionTypeAlbum:LN6/f$b;

.field public static final enum CollectionTypeAlbumArtist:LN6/f$b;

.field public static final enum CollectionTypeCompilation:LN6/f$b;

.field public static final enum CollectionTypeNone:LN6/f$b;

.field public static final enum CollectionTypePlaylist:LN6/f$b;

.field public static final enum CollectionTypeSmartPlaylist:LN6/f$b;


# instance fields
.field private final collectionType:I


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, LN6/f$b;

    .line 2
    .line 3
    const-string v1, "CollectionTypeNone"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, LN6/f$b;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LN6/f$b;->CollectionTypeNone:LN6/f$b;

    .line 10
    .line 11
    new-instance v1, LN6/f$b;

    .line 12
    .line 13
    const-string v2, "CollectionTypeAlbum"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, LN6/f$b;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v1, LN6/f$b;->CollectionTypeAlbum:LN6/f$b;

    .line 20
    .line 21
    new-instance v2, LN6/f$b;

    .line 22
    .line 23
    const-string v3, "CollectionTypeCompilation"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4}, LN6/f$b;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v2, LN6/f$b;->CollectionTypeCompilation:LN6/f$b;

    .line 30
    .line 31
    new-instance v3, LN6/f$b;

    .line 32
    .line 33
    const-string v4, "CollectionTypeAlbumArtist"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    const/4 v6, 0x4

    .line 37
    invoke-direct {v3, v4, v5, v6}, LN6/f$b;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v3, LN6/f$b;->CollectionTypeAlbumArtist:LN6/f$b;

    .line 41
    .line 42
    new-instance v4, LN6/f$b;

    .line 43
    .line 44
    const-string v5, "CollectionTypePlaylist"

    .line 45
    .line 46
    const/16 v7, 0x8

    .line 47
    .line 48
    invoke-direct {v4, v5, v6, v7}, LN6/f$b;-><init>(Ljava/lang/String;II)V

    .line 49
    .line 50
    .line 51
    sput-object v4, LN6/f$b;->CollectionTypePlaylist:LN6/f$b;

    .line 52
    .line 53
    new-instance v5, LN6/f$b;

    .line 54
    .line 55
    const/16 v6, 0x10

    .line 56
    .line 57
    const-string v7, "CollectionTypeSmartPlaylist"

    .line 58
    .line 59
    const/4 v8, 0x5

    .line 60
    invoke-direct {v5, v7, v8, v6}, LN6/f$b;-><init>(Ljava/lang/String;II)V

    .line 61
    .line 62
    .line 63
    sput-object v5, LN6/f$b;->CollectionTypeSmartPlaylist:LN6/f$b;

    .line 64
    .line 65
    filled-new-array/range {v0 .. v5}, [LN6/f$b;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    sput-object v0, LN6/f$b;->$VALUES:[LN6/f$b;

    .line 70
    .line 71
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sput-object v0, LN6/f$b;->$ENTRIES:Lhi/a;

    .line 76
    .line 77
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
    iput p3, p0, LN6/f$b;->collectionType:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LN6/f$b;
    .locals 1

    .line 1
    const-class v0, LN6/f$b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LN6/f$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LN6/f$b;
    .locals 1

    .line 1
    sget-object v0, LN6/f$b;->$VALUES:[LN6/f$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LN6/f$b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, LN6/f$b;->collectionType:I

    .line 2
    .line 3
    return p0
.end method
