.class public Lcom/auraudio/music/Activity/StreamAlbumInfoActivity$c;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;->F3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LK6/a<",
        "Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic i:Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity$c;->i:Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/Activity/StreamAlbumInfoActivity$c;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity$c;->o(ILandroid/view/View;)V

    return-void
.end method

.method private synthetic o(ILandroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity$c;->i:Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;->A3(Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;)Lt5/c0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity$c;->i:Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;->A3(Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;)Lt5/c0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0, p2, p1}, Lt5/p;->onClickOptionButton(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method


# virtual methods
.method public bridge synthetic l(LL6/c;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity$c;->n(LL6/c;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n(LL6/c;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;I)V
    .locals 3

    .line 1
    iget-object v0, p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->title:Ljava/lang/String;

    .line 2
    .line 3
    const v1, 0x7f0a04b5

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v1, v0}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 7
    .line 8
    .line 9
    const v0, 0x7f0a04b7

    .line 10
    .line 11
    .line 12
    iget-object v2, p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->artist:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {p1, v0, v2}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 15
    .line 16
    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    add-int/lit8 v2, p3, 0x1

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v2, ""

    .line 28
    .line 29
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const v2, 0x7f0a04bf

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v2, v0}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity$c;->i:Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;

    .line 43
    .line 44
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Landroid/widget/TextView;

    .line 49
    .line 50
    invoke-static {v0, v1, p2}, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;->y3(Landroid/content/Context;Landroid/widget/TextView;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    const v1, 0x7f0a06b4

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    check-cast v1, Landroid/widget/ProgressBar;

    .line 62
    .line 63
    iget-object p2, p2, Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;->url:Ljava/lang/String;

    .line 64
    .line 65
    iget-object v2, p0, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity$c;->i:Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;

    .line 66
    .line 67
    invoke-static {v2}, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;->w3(Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-static {v0, v1, p2, v2}, Lcom/auraudio/music/Activity/StreamAlbumInfoActivity;->z3(ZLandroid/widget/ProgressBar;Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    new-instance p2, Lcom/auraudio/music/Activity/w3;

    .line 75
    .line 76
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/Activity/w3;-><init>(Lcom/auraudio/music/Activity/StreamAlbumInfoActivity$c;I)V

    .line 77
    .line 78
    .line 79
    const p3, 0x7f0a06cc

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, p3, p2}, LL6/c;->o(ILandroid/view/View$OnClickListener;)LL6/c;

    .line 83
    .line 84
    .line 85
    return-void
.end method
