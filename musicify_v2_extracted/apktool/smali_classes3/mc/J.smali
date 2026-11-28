.class public final Lmc/J;
.super Lmc/v;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lmc/J;",
        "Lmc/v;",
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
.field public static final synthetic b:I


# instance fields
.field public final a:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lmc/v;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 5
    .line 6
    const-class v1, Lcom/apple/android/music/widget/recommendations/RecommendationsWidgetConfigViewModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lmc/J$e;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lmc/J$e;-><init>(Lmc/J;)V

    .line 15
    .line 16
    .line 17
    new-instance v2, Lmc/J$f;

    .line 18
    .line 19
    invoke-direct {v2, p0}, Lmc/J$f;-><init>(Lmc/J;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, Lmc/J$g;

    .line 23
    .line 24
    invoke-direct {v3, p0}, Lmc/J$g;-><init>(Lmc/J;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lmc/J;->a:Landroidx/lifecycle/d0;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 12

    .line 1
    const v1, 0x7b580ab3

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lmc/J;->a:Landroidx/lifecycle/d0;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lcom/apple/android/music/widget/recommendations/RecommendationsWidgetConfigViewModel;

    .line 14
    .line 15
    invoke-virtual {v1}, Lcom/apple/android/music/widget/recommendations/RecommendationsWidgetConfigViewModel;->getDataSourceOptions()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const/4 v2, 0x3

    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-static {v3, p1, v2}, LU/O;->a(ILz0/n;I)LU/L;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 26
    .line 27
    invoke-static {v4}, LBh/b;->g(LO0/i;)LO0/i;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    sget-object v5, LSb/v;->a:LSb/v;

    .line 32
    .line 33
    const v6, 0x7f0700e6

    .line 34
    .line 35
    .line 36
    invoke-static {p1, v6}, LE1/M;->f(Lz0/n;I)F

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    const/16 v5, 0x186

    .line 44
    .line 45
    invoke-static {v3, v6, p1, v5, v3}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    sget-object v5, LRb/n;->c:Lz0/E1;

    .line 50
    .line 51
    invoke-interface {p1, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    check-cast v5, Lbc/l;

    .line 56
    .line 57
    iget v5, v5, Lbc/l;->b:F

    .line 58
    .line 59
    const/4 v6, 0x2

    .line 60
    invoke-static {v5, v6}, LS/O0;->a(FI)LS/T0;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    invoke-static {v3, v5, p1}, LO2/j;->j(LS/T0;LS/R0;Lz0/n;)LS/T0;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    const v5, 0x2796cd13

    .line 69
    .line 70
    .line 71
    invoke-interface {p1, v5}, Lz0/n;->P(I)V

    .line 72
    .line 73
    .line 74
    invoke-interface {p1, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v6

    .line 82
    or-int/2addr v5, v6

    .line 83
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    if-nez v5, :cond_0

    .line 88
    .line 89
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 90
    .line 91
    if-ne v6, v5, :cond_1

    .line 92
    .line 93
    :cond_0
    new-instance v6, Lcom/apple/android/music/player/s;

    .line 94
    .line 95
    const/4 v5, 0x2

    .line 96
    invoke-direct {v6, v1, v5, p0}, Lcom/apple/android/music/player/s;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    invoke-interface {p1, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    :cond_1
    move-object v8, v6

    .line 103
    check-cast v8, Loi/l;

    .line 104
    .line 105
    invoke-interface {p1}, Lz0/n;->J()V

    .line 106
    .line 107
    .line 108
    const/4 v6, 0x0

    .line 109
    const/4 v7, 0x0

    .line 110
    move-object v1, v2

    .line 111
    move-object v2, v3

    .line 112
    const/4 v3, 0x0

    .line 113
    move-object v0, v4

    .line 114
    const/4 v4, 0x0

    .line 115
    const/4 v5, 0x0

    .line 116
    const/4 v10, 0x6

    .line 117
    const/16 v11, 0x1f8

    .line 118
    .line 119
    move-object v9, p1

    .line 120
    invoke-static/range {v0 .. v11}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 121
    .line 122
    .line 123
    invoke-interface {p1}, Lz0/n;->J()V

    .line 124
    .line 125
    .line 126
    return-void
.end method
