.class public Lcom/auraudio/music/smartplayer/utils/ModelComparator;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/activeandroid/Model;",
        ">;"
    }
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

.method public static compare(Ljava/lang/String;Ljava/lang/String;)I
    .locals 7

    .line 8
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const-string v1, "sort_max"

    if-eqz v0, :cond_0

    move-object p0, v1

    .line 9
    :cond_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    move-object p1, v1

    .line 10
    :cond_1
    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {p1, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    return v2

    .line 11
    :cond_2
    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    const/4 v3, 0x1

    if-eqz v0, :cond_3

    return v3

    .line 12
    :cond_3
    invoke-virtual {p1, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    const/4 v1, -0x1

    if-eqz v0, :cond_4

    return v1

    .line 13
    :cond_4
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v4

    if-gt v0, v4, :cond_5

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    goto :goto_0

    :cond_5
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    :goto_0
    const/4 v4, 0x0

    :goto_1
    if-ge v4, v0, :cond_8

    .line 14
    invoke-virtual {p0, v4}, Ljava/lang/String;->charAt(I)C

    move-result v5

    .line 15
    invoke-virtual {p1, v4}, Ljava/lang/String;->charAt(I)C

    move-result v6

    if-le v5, v6, :cond_6

    return v3

    :cond_6
    if-ge v5, v6, :cond_7

    return v1

    :cond_7
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    .line 16
    :cond_8
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v4

    if-ne v0, v4, :cond_9

    return v2

    .line 17
    :cond_9
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p0

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    if-le p0, p1, :cond_a

    goto :goto_2

    :cond_a
    const/4 v3, -0x1

    :goto_2
    return v3
.end method


# virtual methods
.method public compare(Lcom/activeandroid/Model;Lcom/activeandroid/Model;)I
    .locals 1

    .line 2
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/Album;

    if-eqz v0, :cond_0

    .line 3
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/Album;

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/Album;->asciinameString:Ljava/lang/String;

    check-cast p2, Lcom/auraudio/music/smartplayer/meta/Album;

    iget-object p2, p2, Lcom/auraudio/music/smartplayer/meta/Album;->asciinameString:Ljava/lang/String;

    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/ModelComparator;->compare(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/Artist;

    if-eqz v0, :cond_1

    .line 5
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/Artist;

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/Artist;->asciinameString:Ljava/lang/String;

    check-cast p2, Lcom/auraudio/music/smartplayer/meta/Artist;

    iget-object p2, p2, Lcom/auraudio/music/smartplayer/meta/Artist;->asciinameString:Ljava/lang/String;

    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/ModelComparator;->compare(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    goto :goto_0

    .line 6
    :cond_1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;

    if-eqz v0, :cond_2

    .line 7
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->asciiNameString:Ljava/lang/String;

    check-cast p2, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;

    iget-object p2, p2, Lcom/auraudio/music/smartplayer/meta/AlbumArtist;->asciiNameString:Ljava/lang/String;

    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/ModelComparator;->compare(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/activeandroid/Model;

    check-cast p2, Lcom/activeandroid/Model;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/utils/ModelComparator;->compare(Lcom/activeandroid/Model;Lcom/activeandroid/Model;)I

    move-result p1

    return p1
.end method
