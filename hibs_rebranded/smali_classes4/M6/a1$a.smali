.class public LM6/a1$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/adapters3/v$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/a1;->z1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/a1;


# direct methods
.method public constructor <init>(LM6/a1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/a1$a;->a:LM6/a1;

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
    iget-object v0, p0, LM6/a1$a;->a:LM6/a1;

    .line 2
    .line 3
    iget-object v0, v0, LM6/a1;->k:Lcom/auraudio/music/ui/adapters3/v;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters3/v;->a()Landroidx/fragment/app/Fragment;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, LM6/x0;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    const-string v0, "FavPlaylistFragment"

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    instance-of v1, v0, Lcom/auraudio/music/ui/fragment/Z0;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    const-string v0, "NewSonglistFragment"

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    instance-of v1, v0, LM6/C1;

    .line 24
    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    const-string v0, "RecentlyPlaylistFragment"

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    instance-of v1, v0, LM6/m2;

    .line 31
    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    const-string v0, "StatisticsListFragment"

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_3
    instance-of v0, v0, LM6/B1;

    .line 38
    .line 39
    if-eqz v0, :cond_4

    .line 40
    .line 41
    const-string v0, "CreateFilePlaylistFragment"

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_4
    const/4 v0, 0x0

    .line 45
    :goto_0
    iget-object v1, p0, LM6/a1$a;->a:LM6/a1;

    .line 46
    .line 47
    iget-object v2, v1, LM6/a1;->a:Lcom/auraudio/music/Presenter/ListFragmentPresenter;

    .line 48
    .line 49
    invoke-static {v1}, LM6/a1;->y1(LM6/a1;)Ljava/util/HashMap;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v2, v1, v0}, Lcom/auraudio/music/Presenter/ListFragmentPresenter;->setViewGetFocus(Ljava/util/HashMap;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method
