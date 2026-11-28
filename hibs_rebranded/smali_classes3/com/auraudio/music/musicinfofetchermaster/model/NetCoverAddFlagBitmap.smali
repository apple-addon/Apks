.class public Lcom/auraudio/music/musicinfofetchermaster/model/NetCoverAddFlagBitmap;
.super LX2/e;
.source "SourceFile"


# static fields
.field private static final TAG:Ljava/lang/String; = "NetCoverAddFlagBitmap"


# instance fields
.field private mContext:Landroid/content/Context;

.field private mFlag:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LX2/e;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/auraudio/music/musicinfofetchermaster/model/NetCoverAddFlagBitmap;->mFlag:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/NetCoverAddFlagBitmap;->mContext:Landroid/content/Context;

    .line 7
    .line 8
    return-void
.end method

.method private addFlag(Landroid/graphics/Bitmap;Ljava/lang/String;)Landroid/graphics/Bitmap;
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 10
    .line 11
    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    new-instance v3, Landroid/graphics/Canvas;

    .line 16
    .line 17
    invoke-direct {v3, v2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 18
    .line 19
    .line 20
    new-instance v4, Landroid/graphics/Paint;

    .line 21
    .line 22
    invoke-direct {v4}, Landroid/graphics/Paint;-><init>()V

    .line 23
    .line 24
    .line 25
    const/16 v5, 0x66

    .line 26
    .line 27
    const/16 v6, 0xff

    .line 28
    .line 29
    invoke-static {v5, v6, v5}, Landroid/graphics/Color;->rgb(III)I

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 34
    .line 35
    .line 36
    iget-object v5, p0, Lcom/auraudio/music/musicinfofetchermaster/model/NetCoverAddFlagBitmap;->mContext:Landroid/content/Context;

    .line 37
    .line 38
    const/high16 v6, 0x41400000    # 12.0f

    .line 39
    .line 40
    invoke-static {v5, v6}, Lcom/auraudio/music/smartplayer/utils/Util;->dip2px(Landroid/content/Context;F)I

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    int-to-float v5, v5

    .line 45
    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 46
    .line 47
    .line 48
    const/4 v5, 0x1

    .line 49
    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 50
    .line 51
    .line 52
    const/4 v5, 0x0

    .line 53
    invoke-virtual {v3, p1, v5, v5, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 54
    .line 55
    .line 56
    div-int/lit8 v0, v0, 0x2

    .line 57
    .line 58
    int-to-float p1, v0

    .line 59
    div-int/lit8 v1, v1, 0x2

    .line 60
    .line 61
    int-to-float v0, v1

    .line 62
    invoke-virtual {v3, p2, p1, v0, v4}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3}, Landroid/graphics/Canvas;->save()I

    .line 66
    .line 67
    .line 68
    invoke-virtual {v3}, Landroid/graphics/Canvas;->restore()V

    .line 69
    .line 70
    .line 71
    return-object v2
.end method


# virtual methods
.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "com.auraudio.music.musicinfofetchermaster.model.NetCoverAddFlagBitmap"

    .line 2
    .line 3
    return-object v0
.end method

.method public transform(LP2/c;Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p3, p0, Lcom/auraudio/music/musicinfofetchermaster/model/NetCoverAddFlagBitmap;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    const/4 p4, 0x0

    .line 8
    const-string v0, "HiBy_Music_Test_Mode"

    .line 9
    .line 10
    invoke-virtual {p1, v0, p3, p4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/musicinfofetchermaster/model/NetCoverAddFlagBitmap;->mFlag:Ljava/lang/String;

    .line 17
    .line 18
    invoke-direct {p0, p2, p1}, Lcom/auraudio/music/musicinfofetchermaster/model/NetCoverAddFlagBitmap;->addFlag(Landroid/graphics/Bitmap;Ljava/lang/String;)Landroid/graphics/Bitmap;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :cond_0
    return-object p2
.end method
