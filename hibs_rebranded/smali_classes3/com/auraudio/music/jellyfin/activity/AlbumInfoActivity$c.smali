.class public Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$c;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;->H3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LK6/a<",
        "Ly4/d;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic i:Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$c;->i:Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$c;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$c;->o(ILandroid/view/View;)V

    return-void
.end method

.method private synthetic o(ILandroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$c;->i:Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;->C3(Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;)Lz5/X0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$c;->i:Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;->C3(Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;)Lz5/X0;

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
    check-cast p2, Ly4/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$c;->n(LL6/c;Ly4/d;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n(LL6/c;Ly4/d;I)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Ly4/d;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f0a04b5

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v1, v0}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 9
    .line 10
    .line 11
    const v0, 0x7f0a04b7

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, Ly4/d;->j0()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {p1, v0, v2}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 19
    .line 20
    .line 21
    new-instance v0, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v2, p3, 0x1

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v2, ""

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const v2, 0x7f0a04bf

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v2, v0}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$c;->i:Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;

    .line 47
    .line 48
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    check-cast v1, Landroid/widget/TextView;

    .line 53
    .line 54
    invoke-static {v0, v1, p2}, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;->A3(Landroid/content/Context;Landroid/widget/TextView;Ly4/d;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    const v1, 0x7f0a06b4

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    check-cast v1, Landroid/widget/ProgressBar;

    .line 66
    .line 67
    invoke-virtual {p2}, Ly4/d;->t2()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    iget-object v2, p0, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$c;->i:Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;

    .line 72
    .line 73
    invoke-static {v2}, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;->y3(Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-static {v0, v1, p2, v2}, Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity;->B3(ZLandroid/widget/ProgressBar;Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    new-instance p2, Lu5/e;

    .line 81
    .line 82
    invoke-direct {p2, p0, p3}, Lu5/e;-><init>(Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$c;I)V

    .line 83
    .line 84
    .line 85
    const p3, 0x7f0a06cc

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, p3, p2}, LL6/c;->o(ILandroid/view/View$OnClickListener;)LL6/c;

    .line 89
    .line 90
    .line 91
    return-void
.end method
