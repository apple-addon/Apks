.class public final Lnc/e;
.super Lmc/s;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lnc/e;",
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


# static fields
.field public static final synthetic c:I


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
    const-class v1, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lnc/e$a;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lnc/e$a;-><init>(Lnc/e;)V

    .line 15
    .line 16
    .line 17
    new-instance v2, Lnc/e$b;

    .line 18
    .line 19
    invoke-direct {v2, p0}, Lnc/e$b;-><init>(Lnc/e;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, Lnc/e$c;

    .line 23
    .line 24
    invoke-direct {v3, p0}, Lnc/e$c;-><init>(Lnc/e;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lnc/e;->b:Landroidx/lifecycle/d0;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final g1(Lz0/n;)V
    .locals 9

    .line 1
    const v0, 0x37ac585d

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7d3b8443

    .line 8
    .line 9
    .line 10
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lnc/e;->k1()Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->getPreviewTitle()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/4 v2, 0x0

    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Lnc/e;->k1()Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lcom/apple/android/music/widget/WidgetConfigViewModel;->getPreviewTitleRes()Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const v1, 0x7d3b8a9a

    .line 37
    .line 38
    .line 39
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 40
    .line 41
    .line 42
    if-nez v0, :cond_0

    .line 43
    .line 44
    move-object v0, v2

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    invoke-static {p1, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    :goto_0
    invoke-interface {p1}, Lz0/n;->J()V

    .line 55
    .line 56
    .line 57
    if-nez v0, :cond_1

    .line 58
    .line 59
    const-string v0, ""

    .line 60
    .line 61
    :cond_1
    move-object v5, v0

    .line 62
    invoke-interface {p1}, Lz0/n;->J()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Lnc/e;->k1()Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->getPreviewItems()Ljava/util/List;

    .line 70
    .line 71
    .line 72
    move-result-object v7

    .line 73
    invoke-virtual {p0}, Lnc/e;->k1()Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-virtual {p0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->getPreviewErrorReason()Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    const v0, 0x7d3b9d1a

    .line 82
    .line 83
    .line 84
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 85
    .line 86
    .line 87
    if-nez p0, :cond_2

    .line 88
    .line 89
    :goto_1
    move-object v6, v2

    .line 90
    goto :goto_2

    .line 91
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    invoke-static {p1, p0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    goto :goto_1

    .line 100
    :goto_2
    invoke-interface {p1}, Lz0/n;->J()V

    .line 101
    .line 102
    .line 103
    const/4 v3, 0x0

    .line 104
    const/4 v4, 0x0

    .line 105
    move-object v8, p1

    .line 106
    invoke-static/range {v3 .. v8}, Lsc/c;->a(ILO0/i$a;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lz0/n;)V

    .line 107
    .line 108
    .line 109
    invoke-interface {v8}, Lz0/n;->J()V

    .line 110
    .line 111
    .line 112
    return-void
.end method

.method public final h1(Lz0/n;)Ljava/util/ArrayList;
    .locals 10

    .line 1
    const v0, 0x7e2be889

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    const v1, 0x7f1401e7

    .line 13
    .line 14
    .line 15
    invoke-static {p1, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {p0}, Lnc/e;->k1()Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->getDataSourceTitle()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    const v1, 0x55e04bf2

    .line 28
    .line 29
    .line 30
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    if-nez v1, :cond_0

    .line 42
    .line 43
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 44
    .line 45
    if-ne v2, v1, :cond_1

    .line 46
    .line 47
    :cond_0
    new-instance v2, LG5/d;

    .line 48
    .line 49
    const/16 v1, 0xa

    .line 50
    .line 51
    invoke-direct {v2, p0, v1}, LG5/d;-><init>(Ljava/lang/Object;I)V

    .line 52
    .line 53
    .line 54
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :cond_1
    move-object v8, v2

    .line 58
    check-cast v8, Loi/a;

    .line 59
    .line 60
    invoke-interface {p1}, Lz0/n;->J()V

    .line 61
    .line 62
    .line 63
    new-instance v2, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 64
    .line 65
    const/4 v7, 0x0

    .line 66
    const/16 v9, 0x17a

    .line 67
    .line 68
    const/4 v5, 0x0

    .line 69
    const/4 v6, 0x0

    .line 70
    invoke-direct/range {v2 .. v9}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, p1}, Lmc/s;->j1(Lz0/n;)Ljava/util/ArrayList;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-static {p0, v0}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 81
    .line 82
    .line 83
    invoke-interface {p1}, Lz0/n;->J()V

    .line 84
    .line 85
    .line 86
    return-object v0
.end method

.method public final i1()Lcom/apple/android/music/widget/WidgetConfigViewModel;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lnc/e;->k1()Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final k1()Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lnc/e;->b:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 8
    .line 9
    return-object p0
.end method
