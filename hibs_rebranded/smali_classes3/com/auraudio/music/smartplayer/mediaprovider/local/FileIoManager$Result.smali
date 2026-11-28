.class Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Result"
.end annotation


# static fields
.field public static RESULT_FAILED:I = -0x1

.field public static RESULT_OK:I


# instance fields
.field resultCode:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->resultCode:I

    .line 5
    .line 6
    return-void
.end method
