.class public final Lcom/apple/android/music/playback/model/HTTPErrorException;
.super Ljava/io/IOException;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/android/music/playback/model/HTTPErrorException;",
        "Ljava/io/IOException;",
        "msg",
        "",
        "httpStatus",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "getHttpStatus",
        "()I",
        "SV_MediaPlayback_fuseRelease"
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
.field private final httpStatus:I


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 1

    .line 1
    const-string v0, "msg"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iput p2, p0, Lcom/apple/android/music/playback/model/HTTPErrorException;->httpStatus:I

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getHttpStatus()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/HTTPErrorException;->httpStatus:I

    .line 2
    .line 3
    return p0
.end method
