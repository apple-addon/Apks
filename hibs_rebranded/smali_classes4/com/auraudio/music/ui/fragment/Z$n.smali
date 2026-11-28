.class public Lcom/auraudio/music/ui/fragment/Z$n;
.super LX2/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/Z;->j2(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/Z;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/Z;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$n;->a:Lcom/auraudio/music/ui/fragment/Z;

    .line 2
    .line 3
    invoke-direct {p0, p2}, LX2/e;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public transform(LP2/c;Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkEnableSetAlbumTitleBackgroungThemeColor()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/high16 p3, 0x40800000    # 4.0f

    .line 12
    .line 13
    invoke-static {p1, p3}, Lcom/auraudio/music/tools/Util;->dip2px(Landroid/content/Context;F)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    const/4 p3, 0x3

    .line 18
    invoke-static {p2, p1, p3}, Lcom/auraudio/music/tools/BItmapRoundUtils;->roundBitMap(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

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
