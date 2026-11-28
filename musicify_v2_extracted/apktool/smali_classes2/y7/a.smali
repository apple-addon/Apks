.class public final enum Ly7/a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ly7/a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Ly7/a;

.field public static final enum AlbumMultiArtist:Ly7/a;

.field public static final enum AlbumOneArtist:Ly7/a;

.field public static final enum MixedPlaylist:Ly7/a;

.field public static final enum Playlist:Ly7/a;


# instance fields
.field private final minHeight:F


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Ly7/a;

    .line 2
    .line 3
    sget v1, Ly7/b$c;->a:F

    .line 4
    .line 5
    const-string v2, "AlbumOneArtist"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, Ly7/a;-><init>(Ljava/lang/String;IF)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Ly7/a;->AlbumOneArtist:Ly7/a;

    .line 12
    .line 13
    new-instance v1, Ly7/a;

    .line 14
    .line 15
    sget v2, Ly7/b$b;->a:F

    .line 16
    .line 17
    const-string v3, "AlbumMultiArtist"

    .line 18
    .line 19
    const/4 v4, 0x1

    .line 20
    invoke-direct {v1, v3, v4, v2}, Ly7/a;-><init>(Ljava/lang/String;IF)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Ly7/a;->AlbumMultiArtist:Ly7/a;

    .line 24
    .line 25
    new-instance v2, Ly7/a;

    .line 26
    .line 27
    sget v3, Ly7/b$d;->a:F

    .line 28
    .line 29
    const-string v4, "Playlist"

    .line 30
    .line 31
    const/4 v5, 0x2

    .line 32
    invoke-direct {v2, v4, v5, v3}, Ly7/a;-><init>(Ljava/lang/String;IF)V

    .line 33
    .line 34
    .line 35
    sput-object v2, Ly7/a;->Playlist:Ly7/a;

    .line 36
    .line 37
    new-instance v3, Ly7/a;

    .line 38
    .line 39
    sget v4, Ly7/b$a;->a:F

    .line 40
    .line 41
    const-string v5, "MixedPlaylist"

    .line 42
    .line 43
    const/4 v6, 0x3

    .line 44
    invoke-direct {v3, v5, v6, v4}, Ly7/a;-><init>(Ljava/lang/String;IF)V

    .line 45
    .line 46
    .line 47
    sput-object v3, Ly7/a;->MixedPlaylist:Ly7/a;

    .line 48
    .line 49
    filled-new-array {v0, v1, v2, v3}, [Ly7/a;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, Ly7/a;->$VALUES:[Ly7/a;

    .line 54
    .line 55
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sput-object v0, Ly7/a;->$ENTRIES:Lhi/a;

    .line 60
    .line 61
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IF)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Ly7/a;->minHeight:F

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Ly7/a;
    .locals 1

    .line 1
    const-class v0, Ly7/a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ly7/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Ly7/a;
    .locals 1

    .line 1
    sget-object v0, Ly7/a;->$VALUES:[Ly7/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ly7/a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()F
    .locals 0

    .line 1
    iget p0, p0, Ly7/a;->minHeight:F

    .line 2
    .line 3
    return p0
.end method
