.class public final Ltc/e;
.super Lmc/s;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Ltc/e;",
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
    const-class v1, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Ltc/e$a;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Ltc/e$a;-><init>(Ltc/e;)V

    .line 15
    .line 16
    .line 17
    new-instance v2, Ltc/e$b;

    .line 18
    .line 19
    invoke-direct {v2, p0}, Ltc/e$b;-><init>(Ltc/e;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, Ltc/e$c;

    .line 23
    .line 24
    invoke-direct {v3, p0}, Ltc/e$c;-><init>(Ltc/e;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Ltc/e;->b:Landroidx/lifecycle/d0;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final g1(Lz0/n;)V
    .locals 9

    .line 1
    const v0, 0x7085a0fd

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x2a663049

    .line 8
    .line 9
    .line 10
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Ltc/e;->b:Landroidx/lifecycle/d0;

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;->getPreviewTitle()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    const/4 v2, 0x0

    .line 30
    if-nez v1, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/apple/android/music/widget/WidgetConfigViewModel;->getPreviewTitleRes()Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const v1, 0x2a6636a0

    .line 43
    .line 44
    .line 45
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 46
    .line 47
    .line 48
    if-nez v0, :cond_0

    .line 49
    .line 50
    move-object v0, v2

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-static {p1, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    :goto_0
    invoke-interface {p1}, Lz0/n;->J()V

    .line 61
    .line 62
    .line 63
    if-nez v0, :cond_1

    .line 64
    .line 65
    const-string v0, ""

    .line 66
    .line 67
    :cond_1
    move-object v5, v0

    .line 68
    invoke-interface {p1}, Lz0/n;->J()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;

    .line 76
    .line 77
    invoke-virtual {v0}, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;->getPreviewItems()Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object v7

    .line 81
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    check-cast p0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;

    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;->getPreviewErrorReason()Ljava/lang/Integer;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    const v0, 0x2a664920

    .line 92
    .line 93
    .line 94
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 95
    .line 96
    .line 97
    if-nez p0, :cond_2

    .line 98
    .line 99
    :goto_1
    move-object v6, v2

    .line 100
    goto :goto_2

    .line 101
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    invoke-static {p1, p0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    goto :goto_1

    .line 110
    :goto_2
    invoke-interface {p1}, Lz0/n;->J()V

    .line 111
    .line 112
    .line 113
    const/4 v3, 0x0

    .line 114
    const/4 v4, 0x0

    .line 115
    move-object v8, p1

    .line 116
    invoke-static/range {v3 .. v8}, Lsc/g;->a(ILO0/i$a;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lz0/n;)V

    .line 117
    .line 118
    .line 119
    invoke-interface {v8}, Lz0/n;->J()V

    .line 120
    .line 121
    .line 122
    return-void
.end method

.method public final i1()Lcom/apple/android/music/widget/WidgetConfigViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Ltc/e;->b:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/widget/radio/RadioWidgetConfigViewModel;

    .line 8
    .line 9
    return-object p0
.end method
