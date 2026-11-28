.class public Lcom/auraudio/music/online/df/DingFangProvider$Product_AlbumOrSingleMusic;
.super Lcom/auraudio/music/online/df/DingFangProvider$UserBaseProduct;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/online/df/DingFangProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Product_AlbumOrSingleMusic"
.end annotation


# static fields
.field public static final KEY_CONTENT_ID:Ljava/lang/String; = "contentid"

.field public static final KEY_ORDER_TYPE:Ljava/lang/String; = "ordertype"

.field public static final KEY_TYPE:Ljava/lang/String; = "type"


# instance fields
.field contentid:J

.field ordertype:J

.field type:Ljava/lang/String;


# direct methods
.method public constructor <init>(JJJ)V
    .locals 0

    .line 1
    invoke-direct {p0, p5, p6}, Lcom/auraudio/music/online/df/DingFangProvider$UserBaseProduct;-><init>(J)V

    .line 2
    .line 3
    .line 4
    const-string p5, "newDownload"

    .line 5
    .line 6
    iput-object p5, p0, Lcom/auraudio/music/online/df/DingFangProvider$Product_AlbumOrSingleMusic;->type:Ljava/lang/String;

    .line 7
    .line 8
    iput-wide p1, p0, Lcom/auraudio/music/online/df/DingFangProvider$Product_AlbumOrSingleMusic;->ordertype:J

    .line 9
    .line 10
    iput-wide p3, p0, Lcom/auraudio/music/online/df/DingFangProvider$Product_AlbumOrSingleMusic;->contentid:J

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public getLong(Ljava/lang/String;)J
    .locals 2

    .line 1
    const-string v0, "ordertype"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-wide v0, p0, Lcom/auraudio/music/online/df/DingFangProvider$Product_AlbumOrSingleMusic;->ordertype:J

    .line 10
    .line 11
    return-wide v0

    .line 12
    :cond_0
    const-string v0, "contentid"

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-wide v0, p0, Lcom/auraudio/music/online/df/DingFangProvider$Product_AlbumOrSingleMusic;->contentid:J

    .line 21
    .line 22
    return-wide v0

    .line 23
    :cond_1
    invoke-super {p0, p1}, Lcom/auraudio/music/online/df/DingFangProvider$UserBaseProduct;->getLong(Ljava/lang/String;)J

    .line 24
    .line 25
    .line 26
    move-result-wide v0

    .line 27
    return-wide v0
.end method

.method public getString(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/online/df/DingFangProvider$Product_AlbumOrSingleMusic;->type:Ljava/lang/String;

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    invoke-super {p0, p1}, Lcom/auraudio/music/online/p;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
