.class Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/UsbHidHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CoverTransferRequest"
.end annotation


# instance fields
.field private final audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field private final cover:Landroid/graphics/Bitmap;

.field private final epoch:I

.field private final transferListener:LZ6/q;


# direct methods
.method private constructor <init>(Landroid/graphics/Bitmap;LZ6/q;ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;->cover:Landroid/graphics/Bitmap;

    .line 4
    iput-object p2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;->transferListener:LZ6/q;

    .line 5
    iput p3, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;->epoch:I

    .line 6
    iput-object p4, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;->audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/graphics/Bitmap;LZ6/q;ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/Presenter/UsbHidHelper$1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;-><init>(Landroid/graphics/Bitmap;LZ6/q;ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    return-void
.end method

.method public static synthetic access$3000(Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;->epoch:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$3100(Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;)LZ6/q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;->transferListener:LZ6/q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$3400(Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;->audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$3500(Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;->cover:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object p0
.end method
