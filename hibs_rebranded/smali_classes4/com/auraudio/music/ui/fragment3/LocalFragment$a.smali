.class public Lcom/auraudio/music/ui/fragment3/LocalFragment$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/adapters3/v$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment3/LocalFragment;->M1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment3/LocalFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment3/LocalFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$a;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public FragmentHasChange()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$a;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->x1(Lcom/auraudio/music/ui/fragment3/LocalFragment;)Lcom/auraudio/music/ui/adapters3/v;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters3/v;->a()Landroidx/fragment/app/Fragment;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    instance-of v1, v0, Lcom/auraudio/music/ui/fragment/e0;

    .line 12
    .line 13
    if-nez v1, :cond_7

    .line 14
    .line 15
    instance-of v1, v0, Lcom/auraudio/music/ui/fragment/E0;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    instance-of v1, v0, Lcom/auraudio/music/ui/fragment/H0;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const-string v0, "ArtistPlaylistFragment"

    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_1
    instance-of v1, v0, Lcom/auraudio/music/ui/fragment/P1;

    .line 28
    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    const-string v0, "StylePlaylistFragment"

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_2
    instance-of v1, v0, Lcom/auraudio/music/ui/fragment/S;

    .line 35
    .line 36
    const-string v2, "AlbumPlaylistFragment"

    .line 37
    .line 38
    if-eqz v1, :cond_3

    .line 39
    .line 40
    :goto_0
    move-object v0, v2

    .line 41
    goto :goto_2

    .line 42
    :cond_3
    instance-of v1, v0, Lcom/auraudio/music/ui/fragment/Z;

    .line 43
    .line 44
    if-eqz v1, :cond_4

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_4
    instance-of v1, v0, LM6/B0;

    .line 48
    .line 49
    if-eqz v1, :cond_5

    .line 50
    .line 51
    const-string v0, "FileFragment"

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_5
    instance-of v1, v0, Lcom/auraudio/music/ui/fragment/T0;

    .line 55
    .line 56
    if-eqz v1, :cond_6

    .line 57
    .line 58
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-eqz v0, :cond_6

    .line 63
    .line 64
    const-string v1, "NoSongTag"

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Ljava/lang/String;

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_6
    const/4 v0, 0x0

    .line 74
    goto :goto_2

    .line 75
    :cond_7
    :goto_1
    const-string v0, "AllSongPlaylistFragment"

    .line 76
    .line 77
    :goto_2
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$a;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 78
    .line 79
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->z1(Lcom/auraudio/music/ui/fragment3/LocalFragment;)Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$a;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 84
    .line 85
    invoke-static {v2}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->y1(Lcom/auraudio/music/ui/fragment3/LocalFragment;)Ljava/util/HashMap;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v1, v2, v0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->setViewGetFocus(Ljava/util/HashMap;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    return-void
.end method
