.class public final Lcom/apple/android/music/browse/TopChartRoomFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements La8/d$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/browse/TopChartRoomFragment;->onOptionsItemSelected(Landroid/view/MenuItem;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/ArrayList;

.field public final synthetic b:Lcom/apple/android/music/browse/TopChartRoomFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/browse/TopChartRoomFragment;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/browse/TopChartRoomFragment$a;->b:Lcom/apple/android/music/browse/TopChartRoomFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/browse/TopChartRoomFragment$a;->a:Ljava/util/ArrayList;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(La8/a;Landroid/widget/PopupWindow;)V
    .locals 4

    .line 1
    iget v0, p1, La8/a;->e:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/browse/TopChartRoomFragment$a;->b:Lcom/apple/android/music/browse/TopChartRoomFragment;

    .line 4
    .line 5
    const/16 v2, 0x3e9

    .line 6
    .line 7
    if-ne v0, v2, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const p1, 0x7f0a008c

    .line 14
    .line 15
    .line 16
    invoke-static {p0, p1}, LM9/p;->a(Landroid/content/Context;I)V

    .line 17
    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    iget-boolean v0, p1, La8/a;->f:Z

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    iget-object v0, v1, Lcom/apple/android/music/browse/TopChartRoomFragment;->k:Lcom/apple/android/music/browse/TopChartRoomViewModel;

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/android/music/browse/TopChartRoomViewModel;->getChartGenreList()Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget v2, p1, La8/a;->e:I

    .line 31
    .line 32
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lcom/apple/android/music/model/Link;

    .line 37
    .line 38
    iget-object v2, v1, Lcom/apple/android/music/browse/TopChartRoomFragment;->k:Lcom/apple/android/music/browse/TopChartRoomViewModel;

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/apple/android/music/model/Link;->getUrl()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v2, v3}, Lcom/apple/android/music/room/BaseRoomViewModel;->setRoomUrl(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget-object v2, v1, Lcom/apple/android/music/browse/TopChartRoomFragment;->k:Lcom/apple/android/music/browse/TopChartRoomViewModel;

    .line 48
    .line 49
    invoke-virtual {v2, v0}, Lcom/apple/android/music/browse/TopChartRoomViewModel;->setSelectedChartGenre(Lcom/apple/android/music/model/Link;)V

    .line 50
    .line 51
    .line 52
    iget-object p0, p0, Lcom/apple/android/music/browse/TopChartRoomFragment$a;->a:Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_1

    .line 63
    .line 64
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, La8/a;

    .line 69
    .line 70
    const/4 v2, 0x0

    .line 71
    iput-boolean v2, v0, La8/a;->a:Z

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    const/4 p0, 0x1

    .line 75
    iput-boolean p0, p1, La8/a;->a:Z

    .line 76
    .line 77
    iput-boolean p0, v1, Lcom/apple/android/music/browse/TopChartRoomFragment;->j:Z

    .line 78
    .line 79
    iget-object p0, v1, Lcom/apple/android/music/browse/TopChartRoomFragment;->k:Lcom/apple/android/music/browse/TopChartRoomViewModel;

    .line 80
    .line 81
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomViewModel;->invalidate()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1}, Lcom/apple/android/music/room/BaseRoomFragment;->reload()V

    .line 85
    .line 86
    .line 87
    :cond_2
    :goto_1
    invoke-virtual {p2}, Landroid/widget/PopupWindow;->dismiss()V

    .line 88
    .line 89
    .line 90
    return-void
.end method
