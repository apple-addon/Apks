.class public final enum Lcom/apple/android/music/mediaapi/models/anthem/StationType;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/anthem/StationType$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/mediaapi/models/anthem/StationType;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u000e\u0008\u0087\u0081\u0002\u0018\u0000 \u00102\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000f\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/anthem/StationType;",
        "",
        "typeId",
        "",
        "<init>",
        "(Ljava/lang/String;II)V",
        "getTypeId",
        "()I",
        "SongSeeded",
        "ArtistSeeded",
        "Format",
        "Editorial",
        "Streaming",
        "GracenoteGenre",
        "Siri",
        "User",
        "Companion",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lcom/apple/android/music/mediaapi/models/anthem/StationType;

.field private static final $cachedSerializer$delegate:Lai/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lai/k<",
            "Lbk/c<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field public static final enum ArtistSeeded:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/anthem/StationType$Companion;

.field public static final enum Editorial:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

.field public static final enum Format:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

.field public static final enum GracenoteGenre:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

.field public static final enum Siri:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

.field public static final enum SongSeeded:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

.field public static final enum Streaming:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

.field public static final enum User:Lcom/apple/android/music/mediaapi/models/anthem/StationType;


# instance fields
.field private final typeId:I


# direct methods
.method private static final synthetic $values()[Lcom/apple/android/music/mediaapi/models/anthem/StationType;
    .locals 8

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->SongSeeded:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->ArtistSeeded:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->Format:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->Editorial:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->Streaming:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->GracenoteGenre:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 12
    .line 13
    sget-object v6, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->Siri:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 14
    .line 15
    sget-object v7, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->User:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 16
    .line 17
    filled-new-array/range {v0 .. v7}, [Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 2
    .line 3
    const-string v1, "SongSeeded"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/mediaapi/models/anthem/StationType;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->SongSeeded:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 11
    .line 12
    new-instance v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 13
    .line 14
    const-string v1, "ArtistSeeded"

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/android/music/mediaapi/models/anthem/StationType;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->ArtistSeeded:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 21
    .line 22
    new-instance v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 23
    .line 24
    const-string v1, "Format"

    .line 25
    .line 26
    const/4 v3, 0x3

    .line 27
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/mediaapi/models/anthem/StationType;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->Format:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 31
    .line 32
    new-instance v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 33
    .line 34
    const-string v1, "Editorial"

    .line 35
    .line 36
    const/4 v2, 0x4

    .line 37
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/android/music/mediaapi/models/anthem/StationType;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->Editorial:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 41
    .line 42
    new-instance v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 43
    .line 44
    const-string v1, "Streaming"

    .line 45
    .line 46
    const/4 v3, 0x5

    .line 47
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/mediaapi/models/anthem/StationType;-><init>(Ljava/lang/String;II)V

    .line 48
    .line 49
    .line 50
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->Streaming:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 51
    .line 52
    new-instance v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 53
    .line 54
    const-string v1, "GracenoteGenre"

    .line 55
    .line 56
    const/4 v2, 0x6

    .line 57
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/android/music/mediaapi/models/anthem/StationType;-><init>(Ljava/lang/String;II)V

    .line 58
    .line 59
    .line 60
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->GracenoteGenre:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 61
    .line 62
    new-instance v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 63
    .line 64
    const-string v1, "Siri"

    .line 65
    .line 66
    const/4 v3, 0x7

    .line 67
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/mediaapi/models/anthem/StationType;-><init>(Ljava/lang/String;II)V

    .line 68
    .line 69
    .line 70
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->Siri:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 71
    .line 72
    new-instance v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 73
    .line 74
    const-string v1, "User"

    .line 75
    .line 76
    const/16 v2, 0x8

    .line 77
    .line 78
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/android/music/mediaapi/models/anthem/StationType;-><init>(Ljava/lang/String;II)V

    .line 79
    .line 80
    .line 81
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->User:Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 82
    .line 83
    invoke-static {}, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->$values()[Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->$VALUES:[Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 88
    .line 89
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->$ENTRIES:Lhi/a;

    .line 94
    .line 95
    new-instance v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType$Companion;

    .line 96
    .line 97
    const/4 v1, 0x0

    .line 98
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/anthem/StationType$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 99
    .line 100
    .line 101
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->Companion:Lcom/apple/android/music/mediaapi/models/anthem/StationType$Companion;

    .line 102
    .line 103
    sget-object v0, Lai/m;->PUBLICATION:Lai/m;

    .line 104
    .line 105
    new-instance v1, LRb/f;

    .line 106
    .line 107
    const/4 v2, 0x5

    .line 108
    invoke-direct {v1, v2}, LRb/f;-><init>(I)V

    .line 109
    .line 110
    .line 111
    invoke-static {v0, v1}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->$cachedSerializer$delegate:Lai/k;

    .line 116
    .line 117
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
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
    iput p3, p0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->typeId:I

    .line 5
    .line 6
    return-void
.end method

.method private static final synthetic _init_$_anonymous_()Lbk/c;
    .locals 2

    .line 1
    const-string v0, "com.apple.android.music.mediaapi.models.anthem.StationType"

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->values()[Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, LL0/a;->k(Ljava/lang/String;[Ljava/lang/Enum;)Lfk/y;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public static synthetic a()Lbk/c;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->_init_$_anonymous_()Lbk/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic access$get$cachedSerializer$delegate$cp()Lai/k;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->$cachedSerializer$delegate:Lai/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public static getEntries()Lhi/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lhi/a<",
            "Lcom/apple/android/music/mediaapi/models/anthem/StationType;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/anthem/StationType;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/mediaapi/models/anthem/StationType;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->$VALUES:[Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/mediaapi/models/anthem/StationType;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getTypeId()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/models/anthem/StationType;->typeId:I

    .line 2
    .line 3
    return p0
.end method
