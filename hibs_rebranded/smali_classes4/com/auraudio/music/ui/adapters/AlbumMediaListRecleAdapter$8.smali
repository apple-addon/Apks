.class Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$8;
.super LX2/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->loadImagViewResources(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$8;->this$0:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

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
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$8;->this$0:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->access$000(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;)Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/high16 p3, 0x40800000    # 4.0f

    .line 14
    .line 15
    invoke-static {p1, p3}, Lcom/auraudio/music/tools/Util;->dip2px(Landroid/content/Context;F)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const/4 p3, 0x3

    .line 20
    invoke-static {p2, p1, p3}, Lcom/auraudio/music/tools/BItmapRoundUtils;->roundBitMap(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :cond_0
    return-object p2
.end method
