.class Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$ProxyItemModel;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ProxyItemModel"
.end annotation


# instance fields
.field public itemModel:Lcom/auraudio/music/smartplayer/model/ItemModel;

.field public realPos:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/model/ItemModel;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$ProxyItemModel;->itemModel:Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$ProxyItemModel;->realPos:I

    .line 7
    .line 8
    return-void
.end method
