.class public final synthetic LK/j0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LK/j0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LK/j0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LK/j0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LK/j0;->c:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, LK/j0;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LK/j0;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, Ljava/lang/String;

    .line 12
    .line 13
    sget p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->e:I

    .line 14
    .line 15
    const-string p0, "platformId"

    .line 16
    .line 17
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast v2, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

    .line 21
    .line 22
    invoke-virtual {v2}, Landroidx/fragment/app/o;->isAdded()Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    const/4 p0, 0x0

    .line 29
    invoke-static {v2, p0, v0, p0}, LYb/f;->dismissModalBottomSheet$default(LYb/f;Loi/a;ILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object p0, v2, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->b:Landroidx/lifecycle/d0;

    .line 33
    .line 34
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;

    .line 39
    .line 40
    invoke-virtual {v2}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v2, "requireActivity(...)"

    .line 45
    .line 46
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    check-cast v1, Ljava/io/File;

    .line 50
    .line 51
    invoke-virtual {p0, v1, p1, v0}, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;->shareAssetToPlatform(Ljava/io/File;Ljava/lang/String;Landroid/app/Activity;)V

    .line 52
    .line 53
    .line 54
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0

    .line 57
    :pswitch_0
    check-cast p1, LU/E;

    .line 58
    .line 59
    sget p0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->c:I

    .line 60
    .line 61
    const-string p0, "$this$LazyColumn"

    .line 62
    .line 63
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    check-cast v2, Ljava/util/List;

    .line 67
    .line 68
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    new-instance v3, LS/Q;

    .line 73
    .line 74
    const/4 v4, 0x2

    .line 75
    invoke-direct {v3, v2, v4}, LS/Q;-><init>(Ljava/lang/Object;I)V

    .line 76
    .line 77
    .line 78
    new-instance v4, LO/p0;

    .line 79
    .line 80
    const/4 v5, 0x3

    .line 81
    invoke-direct {v4, v5}, LO/p0;-><init>(I)V

    .line 82
    .line 83
    .line 84
    new-instance v5, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$a;

    .line 85
    .line 86
    check-cast v1, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;

    .line 87
    .line 88
    invoke-direct {v5, v2, v1}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$a;-><init>(Ljava/util/List;Lcom/apple/android/music/connect/fragments/ReportConcernFragment;)V

    .line 89
    .line 90
    .line 91
    new-instance v2, LH0/h;

    .line 92
    .line 93
    const v6, 0x38ca9e15

    .line 94
    .line 95
    .line 96
    invoke-direct {v2, v6, v5, v0}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 97
    .line 98
    .line 99
    invoke-interface {p1, p0, v3, v4, v2}, LU/E;->b(ILoi/l;Loi/l;LH0/h;)V

    .line 100
    .line 101
    .line 102
    new-instance p0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$b;

    .line 103
    .line 104
    invoke-direct {p0, v1}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$b;-><init>(Lcom/apple/android/music/connect/fragments/ReportConcernFragment;)V

    .line 105
    .line 106
    .line 107
    new-instance v1, LH0/h;

    .line 108
    .line 109
    const v2, -0x75b5574

    .line 110
    .line 111
    .line 112
    invoke-direct {v1, v2, p0, v0}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 113
    .line 114
    .line 115
    const-string p0, "COMMENTS_ID"

    .line 116
    .line 117
    const-string v0, "COMMENTS"

    .line 118
    .line 119
    invoke-interface {p1, p0, v0, v1}, LU/E;->g(Ljava/lang/Object;Ljava/lang/String;Loi/q;)V

    .line 120
    .line 121
    .line 122
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 123
    .line 124
    return-object p0

    .line 125
    :pswitch_1
    check-cast p1, Ljava/lang/Throwable;

    .line 126
    .line 127
    check-cast v1, LQ/j;

    .line 128
    .line 129
    check-cast v2, LQ/k;

    .line 130
    .line 131
    invoke-interface {v2, v1}, LQ/k;->a(LQ/j;)Z

    .line 132
    .line 133
    .line 134
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 135
    .line 136
    return-object p0

    .line 137
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
