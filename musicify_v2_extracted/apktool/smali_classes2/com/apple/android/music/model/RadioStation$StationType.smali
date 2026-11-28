.class public final enum Lcom/apple/android/music/model/RadioStation$StationType;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/model/RadioStation;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "StationType"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/model/RadioStation$StationType;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/model/RadioStation$StationType;

.field public static final enum ArtistSeeded:Lcom/apple/android/music/model/RadioStation$StationType;

.field public static final enum Editorial:Lcom/apple/android/music/model/RadioStation$StationType;

.field public static final enum Format:Lcom/apple/android/music/model/RadioStation$StationType;

.field public static final enum GracenoteGenre:Lcom/apple/android/music/model/RadioStation$StationType;

.field public static final enum Siri:Lcom/apple/android/music/model/RadioStation$StationType;

.field public static final enum SongSeeded:Lcom/apple/android/music/model/RadioStation$StationType;

.field public static final enum Streaming:Lcom/apple/android/music/model/RadioStation$StationType;

.field public static final enum User:Lcom/apple/android/music/model/RadioStation$StationType;


# instance fields
.field public final typeId:I


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/model/RadioStation$StationType;
    .locals 8

    .line 1
    sget-object v0, Lcom/apple/android/music/model/RadioStation$StationType;->SongSeeded:Lcom/apple/android/music/model/RadioStation$StationType;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/model/RadioStation$StationType;->ArtistSeeded:Lcom/apple/android/music/model/RadioStation$StationType;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/model/RadioStation$StationType;->Format:Lcom/apple/android/music/model/RadioStation$StationType;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/model/RadioStation$StationType;->Editorial:Lcom/apple/android/music/model/RadioStation$StationType;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/model/RadioStation$StationType;->Streaming:Lcom/apple/android/music/model/RadioStation$StationType;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/android/music/model/RadioStation$StationType;->GracenoteGenre:Lcom/apple/android/music/model/RadioStation$StationType;

    .line 12
    .line 13
    sget-object v6, Lcom/apple/android/music/model/RadioStation$StationType;->Siri:Lcom/apple/android/music/model/RadioStation$StationType;

    .line 14
    .line 15
    sget-object v7, Lcom/apple/android/music/model/RadioStation$StationType;->User:Lcom/apple/android/music/model/RadioStation$StationType;

    .line 16
    .line 17
    filled-new-array/range {v0 .. v7}, [Lcom/apple/android/music/model/RadioStation$StationType;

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
    new-instance v0, Lcom/apple/android/music/model/RadioStation$StationType;

    .line 2
    .line 3
    const-string v1, "SongSeeded"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/model/RadioStation$StationType;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/apple/android/music/model/RadioStation$StationType;->SongSeeded:Lcom/apple/android/music/model/RadioStation$StationType;

    .line 11
    .line 12
    new-instance v0, Lcom/apple/android/music/model/RadioStation$StationType;

    .line 13
    .line 14
    const-string v1, "ArtistSeeded"

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/android/music/model/RadioStation$StationType;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/apple/android/music/model/RadioStation$StationType;->ArtistSeeded:Lcom/apple/android/music/model/RadioStation$StationType;

    .line 21
    .line 22
    new-instance v0, Lcom/apple/android/music/model/RadioStation$StationType;

    .line 23
    .line 24
    const-string v1, "Format"

    .line 25
    .line 26
    const/4 v3, 0x3

    .line 27
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/model/RadioStation$StationType;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lcom/apple/android/music/model/RadioStation$StationType;->Format:Lcom/apple/android/music/model/RadioStation$StationType;

    .line 31
    .line 32
    new-instance v0, Lcom/apple/android/music/model/RadioStation$StationType;

    .line 33
    .line 34
    const-string v1, "Editorial"

    .line 35
    .line 36
    const/4 v2, 0x4

    .line 37
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/android/music/model/RadioStation$StationType;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v0, Lcom/apple/android/music/model/RadioStation$StationType;->Editorial:Lcom/apple/android/music/model/RadioStation$StationType;

    .line 41
    .line 42
    new-instance v0, Lcom/apple/android/music/model/RadioStation$StationType;

    .line 43
    .line 44
    const-string v1, "Streaming"

    .line 45
    .line 46
    const/4 v3, 0x5

    .line 47
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/model/RadioStation$StationType;-><init>(Ljava/lang/String;II)V

    .line 48
    .line 49
    .line 50
    sput-object v0, Lcom/apple/android/music/model/RadioStation$StationType;->Streaming:Lcom/apple/android/music/model/RadioStation$StationType;

    .line 51
    .line 52
    new-instance v0, Lcom/apple/android/music/model/RadioStation$StationType;

    .line 53
    .line 54
    const-string v1, "GracenoteGenre"

    .line 55
    .line 56
    const/4 v2, 0x6

    .line 57
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/android/music/model/RadioStation$StationType;-><init>(Ljava/lang/String;II)V

    .line 58
    .line 59
    .line 60
    sput-object v0, Lcom/apple/android/music/model/RadioStation$StationType;->GracenoteGenre:Lcom/apple/android/music/model/RadioStation$StationType;

    .line 61
    .line 62
    new-instance v0, Lcom/apple/android/music/model/RadioStation$StationType;

    .line 63
    .line 64
    const-string v1, "Siri"

    .line 65
    .line 66
    const/4 v3, 0x7

    .line 67
    invoke-direct {v0, v1, v2, v3}, Lcom/apple/android/music/model/RadioStation$StationType;-><init>(Ljava/lang/String;II)V

    .line 68
    .line 69
    .line 70
    sput-object v0, Lcom/apple/android/music/model/RadioStation$StationType;->Siri:Lcom/apple/android/music/model/RadioStation$StationType;

    .line 71
    .line 72
    new-instance v0, Lcom/apple/android/music/model/RadioStation$StationType;

    .line 73
    .line 74
    const-string v1, "User"

    .line 75
    .line 76
    const/16 v2, 0x8

    .line 77
    .line 78
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/android/music/model/RadioStation$StationType;-><init>(Ljava/lang/String;II)V

    .line 79
    .line 80
    .line 81
    sput-object v0, Lcom/apple/android/music/model/RadioStation$StationType;->User:Lcom/apple/android/music/model/RadioStation$StationType;

    .line 82
    .line 83
    invoke-static {}, Lcom/apple/android/music/model/RadioStation$StationType;->$values()[Lcom/apple/android/music/model/RadioStation$StationType;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    sput-object v0, Lcom/apple/android/music/model/RadioStation$StationType;->$VALUES:[Lcom/apple/android/music/model/RadioStation$StationType;

    .line 88
    .line 89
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
    iput p3, p0, Lcom/apple/android/music/model/RadioStation$StationType;->typeId:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/model/RadioStation$StationType;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/model/RadioStation$StationType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/model/RadioStation$StationType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/model/RadioStation$StationType;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/model/RadioStation$StationType;->$VALUES:[Lcom/apple/android/music/model/RadioStation$StationType;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/model/RadioStation$StationType;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/model/RadioStation$StationType;

    .line 8
    .line 9
    return-object v0
.end method
