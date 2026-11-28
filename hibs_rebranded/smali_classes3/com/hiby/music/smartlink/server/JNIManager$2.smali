.class Lcom/hiby/music/smartlink/server/JNIManager$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/smartlink/server/JNIManager;->nativeUpdataCoverShow()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public CoverProPareFailed()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {v0, v1}, Lcom/hiby/music/smartlink/server/JNIManager;->native_notify_media_cover([BI)I

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public CoverProPareSuccess([B)V
    .locals 1

    .line 1
    invoke-static {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->access$1202([B)[B

    .line 2
    .line 3
    .line 4
    array-length v0, p1

    .line 5
    invoke-static {p1, v0}, Lcom/hiby/music/smartlink/server/JNIManager;->native_notify_media_cover([BI)I

    .line 6
    .line 7
    .line 8
    return-void
.end method
