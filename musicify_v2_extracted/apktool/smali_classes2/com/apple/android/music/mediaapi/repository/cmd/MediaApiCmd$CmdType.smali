.class public final enum Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "CmdType"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u0008\u0086\u0081\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005j\u0002\u0008\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;",
        "",
        "type",
        "",
        "<init>",
        "(Ljava/lang/String;II)V",
        "QUERY",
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

.field private static final synthetic $VALUES:[Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;

.field public static final enum QUERY:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;


# direct methods
.method private static final synthetic $values()[Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;->QUERY:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;

    .line 2
    .line 3
    filled-new-array {v0}, [Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const-string v2, "QUERY"

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;->QUERY:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;

    .line 11
    .line 12
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;->$values()[Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;->$VALUES:[Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;->$ENTRIES:Lhi/a;

    .line 23
    .line 24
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
    return-void
.end method

.method public static getEntries()Lhi/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lhi/a<",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;->$VALUES:[Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;

    .line 8
    .line 9
    return-object v0
.end method
