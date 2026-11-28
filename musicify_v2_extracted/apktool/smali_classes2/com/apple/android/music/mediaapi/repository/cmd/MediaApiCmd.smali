.class public Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0016\u0018\u00002\u00020\u0001:\u0001\u0008B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd;",
        "",
        "cmdType",
        "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;",
        "<init>",
        "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;)V",
        "getCmdType",
        "()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;",
        "CmdType",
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


# instance fields
.field private final cmdType:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;)V
    .locals 1

    .line 1
    const-string v0, "cmdType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd;->cmdType:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getCmdType()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd;->cmdType:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;

    .line 2
    .line 3
    return-object p0
.end method
