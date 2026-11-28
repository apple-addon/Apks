.class public final Lcom/apple/android/music/playback/model/AudioRendererException;
.super Ljava/lang/Exception;
.source "MusicApp"


# instance fields
.field private final componentErrorCode:I

.field private final errorCode:I


# direct methods
.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iput p2, p0, Lcom/apple/android/music/playback/model/AudioRendererException;->errorCode:I

    .line 5
    .line 6
    iput p3, p0, Lcom/apple/android/music/playback/model/AudioRendererException;->componentErrorCode:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getComponentErrorCode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/AudioRendererException;->componentErrorCode:I

    .line 2
    .line 3
    return p0
.end method

.method public getErrorCode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/AudioRendererException;->errorCode:I

    .line 2
    .line 3
    return p0
.end method
