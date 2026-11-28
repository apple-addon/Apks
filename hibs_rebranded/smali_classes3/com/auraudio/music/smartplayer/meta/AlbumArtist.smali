.class public Lcom/auraudio/music/smartplayer/meta/AlbumArtist;
.super Lcom/activeandroid/Model;
.source "SourceFile"


# annotations
.annotation runtime Lcom/activeandroid/annotation/Table;
    name = "AlbumArtist"
.end annotation


# static fields
.field public static final COL_ASCII_NAME_STRING:Ljava/lang/String; = "Ascii_Name_String"

.field public static final COL_COUNT:Ljava/lang/String; = "Count"

.field public static final COL_FIRST_AUDIO_PATH:Ljava/lang/String; = "FirstAudioPath"

.field public static final COL_NAME:Ljava/lang/String; = "Name"

.field private static mLowerName2AlbumArtist:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/meta/AlbumArtist;",
            ">;"
        }
    .end annotation
.end field

.field private static mName2AlbumArtist:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/meta/AlbumArtist;",
            ">;"
        }
    .end annotation
.end field

.field public static sDefault_Album_Artist_Name:Ljava/lang/String;


# instance fields
.field public asciiNameString:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Ascii_Name_String"
    .end annotation
.end field

.field public count:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Count"
    .end annotation
.end field

.field public firstAudioPath:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "FirstAudioPath"
    .end annotation
.end field

.field public name:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Name"
        unique = true
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->mName2AlbumArtist:Ljava/util/HashMap;

    .line 7
    .line 8
    new-instance v0, Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->mLowerName2AlbumArtist:Ljava/util/HashMap;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->count:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;I)V
    .locals 1

    .line 3
    const-string v0, ""

    invoke-direct {p0, p1, p2, p3, v0}, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;-><init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->name:Ljava/lang/String;

    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->asciiNameString:Ljava/lang/String;

    .line 7
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->count:I

    .line 8
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->firstAudioPath:Ljava/lang/String;

    return-void
.end method

.method public static synthetic access$000()Ljava/util/HashMap;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->mName2AlbumArtist:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$100()Ljava/util/HashMap;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->mLowerName2AlbumArtist:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object v0
.end method

.method private checkValid()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->name:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    return v0
.end method

.method public static clearCache()V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->mName2AlbumArtist:Ljava/util/HashMap;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->mLowerName2AlbumArtist:Ljava/util/HashMap;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public static createAlbumArtistForAudioIfNeeded(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->checkValid()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->albumArtist:Ljava/lang/String;

    .line 9
    .line 10
    if-eqz p0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, ""

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    :cond_1
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->sDefault_Album_Artist_Name:Ljava/lang/String;

    .line 25
    .line 26
    :cond_2
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->mLowerName2AlbumArtist:Ljava/util/HashMap;

    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;

    .line 37
    .line 38
    const/4 v1, 0x1

    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    iget-object p0, v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->name:Ljava/lang/String;

    .line 42
    .line 43
    iput-object p0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->albumArtist:Ljava/lang/String;

    .line 44
    .line 45
    iget p0, v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->count:I

    .line 46
    .line 47
    add-int/2addr p0, v1

    .line 48
    iput p0, v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->count:I

    .line 49
    .line 50
    return-void

    .line 51
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getInstance()Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-interface {p1, p0}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->stringToAscII3ForUnlimitedLength(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;

    .line 64
    .line 65
    invoke-direct {v0, p0, p1, v1}, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 66
    .line 67
    .line 68
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->mName2AlbumArtist:Ljava/util/HashMap;

    .line 69
    .line 70
    invoke-virtual {p1, p0, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->mLowerName2AlbumArtist:Ljava/util/HashMap;

    .line 74
    .line 75
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-virtual {p1, p0, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method public static deleteAlbumArtist(Ljava/lang/String;)V
    .locals 4

    .line 1
    new-instance v0, Lcom/activeandroid/query/Delete;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Delete;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Delete;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "Name=?"

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    new-array v2, v2, [Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    aput-object p0, v2, v3

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->mName2AlbumArtist:Ljava/util/HashMap;

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->mName2AlbumArtist:Ljava/util/HashMap;

    .line 38
    .line 39
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->mLowerName2AlbumArtist:Ljava/util/HashMap;

    .line 43
    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    if-eqz p0, :cond_1

    .line 47
    .line 48
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    :cond_1
    return-void
.end method

.method public static getAlbumArtist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/AlbumArtist;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->mName2AlbumArtist:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;

    .line 8
    .line 9
    return-object p0
.end method

.method public static init(Landroid/content/Context;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->sDefault_Album_Artist_Name:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->db_album_artist_name:I

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    sput-object p0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->sDefault_Album_Artist_Name:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    new-instance p0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist$1;

    .line 20
    .line 21
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/AlbumArtist$1;-><init>()V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-static {v0, p0}, LG6/b;->b(LG6/h;LG6/b$e;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public static saveAll()V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->mName2AlbumArtist:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/lang/String;

    .line 22
    .line 23
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->mName2AlbumArtist:Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->save()Ljava/lang/Long;

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    return-void
.end method


# virtual methods
.method public save()Ljava/lang/Long;
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->checkValid()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-super {p0}, Lcom/activeandroid/Model;->save()Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public setFirstAudioPath(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->firstAudioPath:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
