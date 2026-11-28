.class public LH4/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Landroid/graphics/Bitmap;

.field public d:Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/graphics/Bitmap;Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;)V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, LH4/c;->a:Ljava/lang/String;

    .line 7
    iput-object p2, p0, LH4/c;->c:Landroid/graphics/Bitmap;

    .line 8
    iput-object p3, p0, LH4/c;->d:Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LH4/c;->a:Ljava/lang/String;

    .line 3
    iput-object p2, p0, LH4/c;->b:Ljava/lang/String;

    .line 4
    iput-object p3, p0, LH4/c;->d:Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    return-void
.end method
