.class public final Luc/f;
.super Lmc/s;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Luc/f;",
        "Lmc/s;",
        "<init>",
        "()V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final b:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lmc/s;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 5
    .line 6
    const-class v1, Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigViewModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Luc/f$a;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Luc/f$a;-><init>(Luc/f;)V

    .line 15
    .line 16
    .line 17
    new-instance v2, Luc/f$b;

    .line 18
    .line 19
    invoke-direct {v2, p0}, Luc/f$b;-><init>(Luc/f;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, Luc/f$c;

    .line 23
    .line 24
    invoke-direct {v3, p0}, Luc/f$c;-><init>(Luc/f;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Luc/f;->b:Landroidx/lifecycle/d0;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final g1(Lz0/n;)V
    .locals 11

    .line 1
    const v0, -0x1d48af95

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Luc/f;->k1()Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigViewModel;->getPreviewHeaderTitle()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p0}, Luc/f;->k1()Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigViewModel;->getPreviewHeaderSubtitle()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {p0}, Luc/f;->k1()Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigViewModel;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigViewModel;->getPreviewHeaderArtworkUrl()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-virtual {p0}, Luc/f;->k1()Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigViewModel;->getPreviewHeaderPlaceholderRes()I

    .line 36
    .line 37
    .line 38
    move-result v7

    .line 39
    invoke-virtual {p0}, Luc/f;->k1()Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigViewModel;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigViewModel;->getPreviewListItems()Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    const v0, 0x7f1401fb

    .line 48
    .line 49
    .line 50
    invoke-static {p1, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    invoke-virtual {p0}, Luc/f;->k1()Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigViewModel;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-virtual {p0}, Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigViewModel;->getPreviewErrorReason()Ljava/lang/Integer;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    const v0, 0x5186403a

    .line 63
    .line 64
    .line 65
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 66
    .line 67
    .line 68
    if-nez p0, :cond_0

    .line 69
    .line 70
    const/4 p0, 0x0

    .line 71
    :goto_0
    move-object v8, p0

    .line 72
    goto :goto_1

    .line 73
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    invoke-static {p1, p0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    goto :goto_0

    .line 82
    :goto_1
    invoke-interface {p1}, Lz0/n;->J()V

    .line 83
    .line 84
    .line 85
    const/4 v10, 0x0

    .line 86
    const/4 v1, 0x0

    .line 87
    move-object v9, p1

    .line 88
    invoke-static/range {v1 .. v10}, Lsc/n;->a(LO0/i$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ILjava/lang/String;Lz0/n;I)V

    .line 89
    .line 90
    .line 91
    invoke-interface {v9}, Lz0/n;->J()V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public final i1()Lcom/apple/android/music/widget/WidgetConfigViewModel;
    .locals 0

    .line 1
    invoke-virtual {p0}, Luc/f;->k1()Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final k1()Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Luc/f;->b:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigViewModel;

    .line 8
    .line 9
    return-object p0
.end method
