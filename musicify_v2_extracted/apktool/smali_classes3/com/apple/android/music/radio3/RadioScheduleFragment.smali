.class public final Lcom/apple/android/music/radio3/RadioScheduleFragment;
.super LYb/i;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006\u00b2\u0006\u000c\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/radio3/RadioScheduleFragment;",
        "LYb/i;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/radio3/e;",
        "uiState",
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
.field public static final synthetic d:I


# instance fields
.field public a:Ljava/lang/String;

.field public final b:Landroidx/lifecycle/d0;

.field public final c:Loa/n;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/i;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LN5/P;

    .line 5
    .line 6
    const/16 v1, 0xb

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, LN5/P;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lcom/apple/android/music/radio3/RadioScheduleFragment$e;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lcom/apple/android/music/radio3/RadioScheduleFragment$e;-><init>(Lcom/apple/android/music/radio3/RadioScheduleFragment;)V

    .line 14
    .line 15
    .line 16
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 17
    .line 18
    new-instance v3, Lcom/apple/android/music/radio3/RadioScheduleFragment$f;

    .line 19
    .line 20
    invoke-direct {v3, v1}, Lcom/apple/android/music/radio3/RadioScheduleFragment$f;-><init>(Lcom/apple/android/music/radio3/RadioScheduleFragment$e;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 28
    .line 29
    const-class v3, Lcom/apple/android/music/radio3/LiveRadioShowViewModel;

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    new-instance v3, Lcom/apple/android/music/radio3/RadioScheduleFragment$g;

    .line 36
    .line 37
    invoke-direct {v3, v1}, Lcom/apple/android/music/radio3/RadioScheduleFragment$g;-><init>(Lai/k;)V

    .line 38
    .line 39
    .line 40
    new-instance v4, Lcom/apple/android/music/radio3/RadioScheduleFragment$h;

    .line 41
    .line 42
    invoke-direct {v4, v1}, Lcom/apple/android/music/radio3/RadioScheduleFragment$h;-><init>(Lai/k;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p0, v2, v3, v4, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iput-object v0, p0, Lcom/apple/android/music/radio3/RadioScheduleFragment;->b:Landroidx/lifecycle/d0;

    .line 50
    .line 51
    new-instance v0, Loa/n;

    .line 52
    .line 53
    invoke-direct {v0}, LZb/f;-><init>()V

    .line 54
    .line 55
    .line 56
    iput-object v0, p0, Lcom/apple/android/music/radio3/RadioScheduleFragment;->c:Loa/n;

    .line 57
    .line 58
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 3

    .line 1
    const p2, 0x7a139f29

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    iget-object p2, p0, Lcom/apple/android/music/radio3/RadioScheduleFragment;->b:Landroidx/lifecycle/d0;

    .line 8
    .line 9
    invoke-virtual {p2}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    check-cast p2, Lcom/apple/android/music/radio3/LiveRadioShowViewModel;

    .line 14
    .line 15
    invoke-virtual {p2}, Lcom/apple/android/music/radio3/LiveRadioShowViewModel;->getScheduleUiStateFlow()LQj/x0;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-static {p2, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-static {p1}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sget-object v1, LRb/n;->h:Lz0/E1;

    .line 28
    .line 29
    iget-object v2, p0, Lcom/apple/android/music/radio3/RadioScheduleFragment;->c:Loa/n;

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    sget-object v2, LRb/n;->b:Lz0/E1;

    .line 36
    .line 37
    invoke-virtual {v2, v0}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    filled-new-array {v1, v0}, [Lz0/P0;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    new-instance v1, Lcom/apple/android/music/radio3/RadioScheduleFragment$a;

    .line 46
    .line 47
    invoke-direct {v1, p0, p2}, Lcom/apple/android/music/radio3/RadioScheduleFragment$a;-><init>(Lcom/apple/android/music/radio3/RadioScheduleFragment;Lz0/t0;)V

    .line 48
    .line 49
    .line 50
    const p0, -0x18877d97

    .line 51
    .line 52
    .line 53
    const/4 p2, 0x1

    .line 54
    invoke-static {p0, p2, v1, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    const/16 p2, 0x38

    .line 59
    .line 60
    invoke-static {v0, p0, p1, p2}, Lz0/F;->b([Lz0/P0;Loi/p;Lz0/n;I)V

    .line 61
    .line 62
    .line 63
    invoke-interface {p1}, Lz0/n;->J()V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final getLockupFactory()LZb/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio3/RadioScheduleFragment;->c:Loa/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio3/RadioScheduleFragment;->b:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/radio3/LiveRadioShowViewModel;->getScheduleUiStateFlow()LQj/x0;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lcom/apple/android/music/radio3/e;

    .line 18
    .line 19
    instance-of v0, p0, Lcom/apple/android/music/radio3/e$c;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    check-cast p0, Lcom/apple/android/music/radio3/e$c;

    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/radio3/e$c;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Schedule"

    .line 2
    .line 3
    return-object p0
.end method

.method public final isMetricImpressionEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const-string v0, "key_id"

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    iput-object p1, p0, Lcom/apple/android/music/radio3/RadioScheduleFragment;->a:Ljava/lang/String;

    .line 19
    .line 20
    return-void
.end method

.method public final onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Landroid/os/Bundle;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "entities"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const-string v1, "curator"

    .line 19
    .line 20
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    invoke-static {v0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 v0, 0x0

    .line 42
    :goto_0
    if-eqz v0, :cond_2

    .line 43
    .line 44
    new-instance v3, Landroid/os/Bundle;

    .line 45
    .line 46
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string p1, "adamId"

    .line 50
    .line 51
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-virtual {v3, p1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const-string p1, "url"

    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-virtual {v3, p1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const-string p1, "intent_key_content_type"

    .line 68
    .line 69
    const/16 p2, 0xc

    .line 70
    .line 71
    invoke-virtual {v3, p1, p2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    if-nez p1, :cond_1

    .line 79
    .line 80
    return-void

    .line 81
    :cond_1
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    const/4 v4, 0x0

    .line 86
    const/4 v5, 0x0

    .line 87
    const v2, 0x7f0a02cc

    .line 88
    .line 89
    .line 90
    const/16 v6, 0xc

    .line 91
    .line 92
    invoke-static/range {v1 .. v6}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_2
    invoke-virtual {p0, p2}, Lcom/apple/android/music/radio3/RadioScheduleFragment;->w1(Ljava/util/List;)Ljava/util/ArrayList;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    invoke-super {p0, p1, p2, p3}, LYb/i;->onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V

    .line 101
    .line 102
    .line 103
    return-void
.end method

.method public final t1(Lcom/apple/android/music/radio3/e;Lz0/n;I)V
    .locals 8

    .line 1
    const-string v0, "uiState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x523c97e5

    .line 7
    .line 8
    .line 9
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    invoke-virtual {v4, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    const/4 v0, 0x2

    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    const/4 p2, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move p2, v0

    .line 23
    :goto_0
    or-int/2addr p2, p3

    .line 24
    invoke-virtual {v4, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    const/16 v1, 0x20

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/16 v1, 0x10

    .line 34
    .line 35
    :goto_1
    or-int/2addr p2, v1

    .line 36
    and-int/lit8 v1, p2, 0x13

    .line 37
    .line 38
    const/16 v2, 0x12

    .line 39
    .line 40
    if-ne v1, v2, :cond_3

    .line 41
    .line 42
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_2

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 50
    .line 51
    .line 52
    goto/16 :goto_5

    .line 53
    .line 54
    :cond_3
    :goto_2
    instance-of v1, p1, Lcom/apple/android/music/radio3/e$b;

    .line 55
    .line 56
    const/4 v7, 0x0

    .line 57
    const/4 v2, 0x1

    .line 58
    const/4 v3, 0x0

    .line 59
    if-eqz v1, :cond_4

    .line 60
    .line 61
    const p2, -0x68b82516

    .line 62
    .line 63
    .line 64
    invoke-virtual {v4, p2}, Lz0/q;->P(I)V

    .line 65
    .line 66
    .line 67
    invoke-static {v3, v4, v7, v2}, LSb/E1;->a(LO0/i;Lz0/n;II)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v4, v7}, Lz0/q;->Y(Z)V

    .line 71
    .line 72
    .line 73
    goto/16 :goto_5

    .line 74
    .line 75
    :cond_4
    instance-of v1, p1, Lcom/apple/android/music/radio3/e$a;

    .line 76
    .line 77
    if-eqz v1, :cond_5

    .line 78
    .line 79
    const p2, -0x68b69862

    .line 80
    .line 81
    .line 82
    invoke-virtual {v4, p2}, Lz0/q;->P(I)V

    .line 83
    .line 84
    .line 85
    move-object p2, p1

    .line 86
    check-cast p2, Lcom/apple/android/music/radio3/e$a;

    .line 87
    .line 88
    iget-object p2, p2, Lcom/apple/android/music/radio3/e$a;->a:Ljava/util/List;

    .line 89
    .line 90
    invoke-static {p2, v3, v4, v7, v0}, LSb/f1;->d(Ljava/util/List;Loi/a;Lz0/n;II)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v4, v7}, Lz0/q;->Y(Z)V

    .line 94
    .line 95
    .line 96
    goto/16 :goto_5

    .line 97
    .line 98
    :cond_5
    instance-of v0, p1, Lcom/apple/android/music/radio3/e$c;

    .line 99
    .line 100
    if-eqz v0, :cond_b

    .line 101
    .line 102
    const v0, -0x68b48563

    .line 103
    .line 104
    .line 105
    invoke-virtual {v4, v0}, Lz0/q;->P(I)V

    .line 106
    .line 107
    .line 108
    move-object v0, p1

    .line 109
    check-cast v0, Lcom/apple/android/music/radio3/e$c;

    .line 110
    .line 111
    const v1, -0xba2b51a

    .line 112
    .line 113
    .line 114
    invoke-virtual {v4, v1}, Lz0/q;->P(I)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v4, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    if-nez v1, :cond_6

    .line 126
    .line 127
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 128
    .line 129
    if-ne v3, v1, :cond_7

    .line 130
    .line 131
    :cond_6
    new-instance v3, Lb9/a;

    .line 132
    .line 133
    const/4 v1, 0x7

    .line 134
    invoke-direct {v3, p0, v1}, Lb9/a;-><init>(Ljava/lang/Object;I)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v4, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    :cond_7
    check-cast v3, Loi/l;

    .line 141
    .line 142
    invoke-virtual {v4, v7}, Lz0/q;->Y(Z)V

    .line 143
    .line 144
    .line 145
    iget-object v0, v0, Lcom/apple/android/music/radio3/e$c;->b:Ljava/util/List;

    .line 146
    .line 147
    invoke-static {v0, v3, v4}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 148
    .line 149
    .line 150
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    if-eqz v1, :cond_8

    .line 155
    .line 156
    const p2, -0x68b054dc

    .line 157
    .line 158
    .line 159
    invoke-virtual {v4, p2}, Lz0/q;->P(I)V

    .line 160
    .line 161
    .line 162
    const/4 v2, 0x0

    .line 163
    const/4 v3, 0x0

    .line 164
    const/4 v1, 0x0

    .line 165
    const/4 v5, 0x0

    .line 166
    const/4 v6, 0x7

    .line 167
    invoke-static/range {v1 .. v6}, LSb/f1;->c(Ljava/lang/String;Ljava/lang/String;Loi/a;Lz0/n;II)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v4, v7}, Lz0/q;->Y(Z)V

    .line 171
    .line 172
    .line 173
    goto :goto_4

    .line 174
    :cond_8
    const v1, -0x68af2927

    .line 175
    .line 176
    .line 177
    invoke-virtual {v4, v1}, Lz0/q;->P(I)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    const v3, 0x7f0b006b

    .line 185
    .line 186
    .line 187
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    if-le v1, v2, :cond_9

    .line 192
    .line 193
    const v2, -0x68acfbe1

    .line 194
    .line 195
    .line 196
    invoke-virtual {v4, v2}, Lz0/q;->P(I)V

    .line 197
    .line 198
    .line 199
    shl-int/lit8 p2, p2, 0x3

    .line 200
    .line 201
    and-int/lit16 p2, p2, 0x380

    .line 202
    .line 203
    invoke-virtual {p0, v1, v0, v4, p2}, Lcom/apple/android/music/radio3/RadioScheduleFragment;->u1(ILjava/util/List;Lz0/n;I)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v4, v7}, Lz0/q;->Y(Z)V

    .line 207
    .line 208
    .line 209
    goto :goto_3

    .line 210
    :cond_9
    const v1, -0x68ab6694

    .line 211
    .line 212
    .line 213
    invoke-virtual {v4, v1}, Lz0/q;->P(I)V

    .line 214
    .line 215
    .line 216
    and-int/lit8 p2, p2, 0x70

    .line 217
    .line 218
    invoke-virtual {p0, v0, v4, p2}, Lcom/apple/android/music/radio3/RadioScheduleFragment;->v1(Ljava/util/List;Lz0/n;I)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v4, v7}, Lz0/q;->Y(Z)V

    .line 222
    .line 223
    .line 224
    :goto_3
    invoke-virtual {v4, v7}, Lz0/q;->Y(Z)V

    .line 225
    .line 226
    .line 227
    :goto_4
    invoke-virtual {v4, v7}, Lz0/q;->Y(Z)V

    .line 228
    .line 229
    .line 230
    :goto_5
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 231
    .line 232
    .line 233
    move-result-object p2

    .line 234
    if-eqz p2, :cond_a

    .line 235
    .line 236
    new-instance v0, LQ9/o;

    .line 237
    .line 238
    const/4 v1, 0x2

    .line 239
    invoke-direct {v0, p3, v1, p0, p1}, LQ9/o;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 243
    .line 244
    :cond_a
    return-void

    .line 245
    :cond_b
    const p0, -0xba2dc17

    .line 246
    .line 247
    .line 248
    invoke-static {p0, v4, v7}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 249
    .line 250
    .line 251
    move-result-object p0

    .line 252
    throw p0
.end method

.method public final u1(ILjava/util/List;Lz0/n;I)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p4

    .line 8
    .line 9
    const v4, -0x3800540

    .line 10
    .line 11
    .line 12
    move-object/from16 v5, p3

    .line 13
    .line 14
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v14

    .line 18
    and-int/lit8 v4, v3, 0x6

    .line 19
    .line 20
    const/4 v5, 0x4

    .line 21
    if-nez v4, :cond_1

    .line 22
    .line 23
    invoke-virtual {v14, v1}, Lz0/q;->e(I)Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-eqz v4, :cond_0

    .line 28
    .line 29
    move v4, v5

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v4, 0x2

    .line 32
    :goto_0
    or-int/2addr v4, v3

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move v4, v3

    .line 35
    :goto_1
    and-int/lit8 v6, v3, 0x30

    .line 36
    .line 37
    if-nez v6, :cond_3

    .line 38
    .line 39
    invoke-virtual {v14, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    if-eqz v6, :cond_2

    .line 44
    .line 45
    const/16 v6, 0x20

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v6, 0x10

    .line 49
    .line 50
    :goto_2
    or-int/2addr v4, v6

    .line 51
    :cond_3
    and-int/lit16 v6, v3, 0x180

    .line 52
    .line 53
    if-nez v6, :cond_5

    .line 54
    .line 55
    invoke-virtual {v14, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    if-eqz v6, :cond_4

    .line 60
    .line 61
    const/16 v6, 0x100

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_4
    const/16 v6, 0x80

    .line 65
    .line 66
    :goto_3
    or-int/2addr v4, v6

    .line 67
    :cond_5
    and-int/lit16 v6, v4, 0x93

    .line 68
    .line 69
    const/16 v7, 0x92

    .line 70
    .line 71
    if-ne v6, v7, :cond_7

    .line 72
    .line 73
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    if-nez v6, :cond_6

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_6
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 81
    .line 82
    .line 83
    goto/16 :goto_6

    .line 84
    .line 85
    :cond_7
    :goto_4
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 86
    .line 87
    sget-object v6, LRb/n;->c:Lz0/E1;

    .line 88
    .line 89
    invoke-virtual {v14, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    check-cast v6, Lbc/l;

    .line 94
    .line 95
    iget v10, v6, Lbc/l;->b:F

    .line 96
    .line 97
    const/4 v9, 0x0

    .line 98
    const/4 v11, 0x0

    .line 99
    const/4 v8, 0x0

    .line 100
    const/16 v12, 0xb

    .line 101
    .line 102
    invoke-static/range {v7 .. v12}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    sget-object v8, LRb/n;->b:Lz0/E1;

    .line 107
    .line 108
    invoke-virtual {v14, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v8

    .line 112
    check-cast v8, Lmh/w;

    .line 113
    .line 114
    const/4 v9, 0x0

    .line 115
    if-eqz v8, :cond_8

    .line 116
    .line 117
    const/4 v10, 0x6

    .line 118
    invoke-static {v7, v8, v9, v10}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 119
    .line 120
    .line 121
    move-result-object v7

    .line 122
    :cond_8
    sget-object v8, LSb/v;->a:LSb/v;

    .line 123
    .line 124
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    .line 126
    .line 127
    const/4 v8, 0x0

    .line 128
    const/16 v10, 0x180

    .line 129
    .line 130
    const/4 v11, 0x3

    .line 131
    invoke-static {v8, v9, v14, v10, v11}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 132
    .line 133
    .line 134
    move-result-object v9

    .line 135
    const v10, 0x55a30857

    .line 136
    .line 137
    .line 138
    invoke-virtual {v14, v10}, Lz0/q;->P(I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v14, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v10

    .line 145
    invoke-virtual {v14, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v11

    .line 149
    or-int/2addr v10, v11

    .line 150
    and-int/lit8 v4, v4, 0xe

    .line 151
    .line 152
    if-ne v4, v5, :cond_9

    .line 153
    .line 154
    const/4 v4, 0x1

    .line 155
    goto :goto_5

    .line 156
    :cond_9
    move v4, v8

    .line 157
    :goto_5
    or-int/2addr v4, v10

    .line 158
    invoke-virtual {v14, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v5

    .line 162
    or-int/2addr v4, v5

    .line 163
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v5

    .line 167
    if-nez v4, :cond_a

    .line 168
    .line 169
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 170
    .line 171
    if-ne v5, v4, :cond_b

    .line 172
    .line 173
    :cond_a
    new-instance v5, LYb/j;

    .line 174
    .line 175
    invoke-direct {v5, v6, v1, v2, v0}, LYb/j;-><init>(LO0/i;ILjava/util/List;Lcom/apple/android/music/radio3/RadioScheduleFragment;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v14, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    :cond_b
    move-object v13, v5

    .line 182
    check-cast v13, Loi/l;

    .line 183
    .line 184
    invoke-virtual {v14, v8}, Lz0/q;->Y(Z)V

    .line 185
    .line 186
    .line 187
    const/4 v11, 0x0

    .line 188
    const/4 v12, 0x0

    .line 189
    const/4 v6, 0x0

    .line 190
    const/4 v8, 0x0

    .line 191
    move-object v5, v7

    .line 192
    move-object v7, v9

    .line 193
    const/4 v9, 0x0

    .line 194
    const/4 v10, 0x0

    .line 195
    const/4 v15, 0x0

    .line 196
    const/16 v16, 0x1fa

    .line 197
    .line 198
    invoke-static/range {v5 .. v16}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 199
    .line 200
    .line 201
    :goto_6
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    if-eqz v4, :cond_c

    .line 206
    .line 207
    new-instance v5, Loa/i;

    .line 208
    .line 209
    invoke-direct {v5, v0, v1, v2, v3}, Loa/i;-><init>(Lcom/apple/android/music/radio3/RadioScheduleFragment;ILjava/util/List;I)V

    .line 210
    .line 211
    .line 212
    iput-object v5, v4, Lz0/S0;->d:Loi/p;

    .line 213
    .line 214
    :cond_c
    return-void
.end method

.method public final v1(Ljava/util/List;Lz0/n;I)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object v1, p1

    .line 2
    move/from16 v13, p3

    .line 3
    .line 4
    const v0, 0x2721c015

    .line 5
    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v10

    .line 13
    invoke-virtual {v10, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x2

    .line 22
    :goto_0
    or-int/2addr v0, v13

    .line 23
    invoke-virtual {v10, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    const/16 v2, 0x20

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    const/16 v2, 0x10

    .line 33
    .line 34
    :goto_1
    or-int/2addr v0, v2

    .line 35
    and-int/lit8 v2, v0, 0x13

    .line 36
    .line 37
    const/16 v3, 0x12

    .line 38
    .line 39
    if-ne v2, v3, :cond_3

    .line 40
    .line 41
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_2

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 49
    .line 50
    .line 51
    goto/16 :goto_3

    .line 52
    .line 53
    :cond_3
    :goto_2
    sget-object v2, LRb/n;->b:Lz0/E1;

    .line 54
    .line 55
    invoke-virtual {v10, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Lmh/w;

    .line 60
    .line 61
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 62
    .line 63
    const/4 v4, 0x0

    .line 64
    if-eqz v2, :cond_4

    .line 65
    .line 66
    const/4 v5, 0x6

    .line 67
    invoke-static {v3, v2, v4, v5}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    :cond_4
    sget-object v2, LSb/v;->a:LSb/v;

    .line 72
    .line 73
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    const/4 v2, 0x0

    .line 77
    const/16 v5, 0x180

    .line 78
    .line 79
    const/4 v6, 0x3

    .line 80
    invoke-static {v2, v4, v10, v5, v6}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 81
    .line 82
    .line 83
    move-result-object v9

    .line 84
    move v4, v0

    .line 85
    move-object v0, v3

    .line 86
    iget-object v3, p0, Lcom/apple/android/music/radio3/RadioScheduleFragment;->a:Ljava/lang/String;

    .line 87
    .line 88
    const v5, 0x253bb764

    .line 89
    .line 90
    .line 91
    invoke-virtual {v10, v5}, Lz0/q;->P(I)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v10, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 103
    .line 104
    if-nez v5, :cond_5

    .line 105
    .line 106
    if-ne v7, v8, :cond_6

    .line 107
    .line 108
    :cond_5
    new-instance v7, LVb/B;

    .line 109
    .line 110
    const/16 v5, 0x9

    .line 111
    .line 112
    invoke-direct {v7, p0, v5}, LVb/B;-><init>(Ljava/lang/Object;I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v10, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    :cond_6
    check-cast v7, Loi/l;

    .line 119
    .line 120
    invoke-virtual {v10, v2}, Lz0/q;->Y(Z)V

    .line 121
    .line 122
    .line 123
    const v5, 0x253b7dc5

    .line 124
    .line 125
    .line 126
    invoke-virtual {v10, v5}, Lz0/q;->P(I)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v10, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v5

    .line 133
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v11

    .line 137
    if-nez v5, :cond_7

    .line 138
    .line 139
    if-ne v11, v8, :cond_8

    .line 140
    .line 141
    :cond_7
    new-instance v11, Loa/h;

    .line 142
    .line 143
    invoke-direct {v11, p0}, Loa/h;-><init>(Lcom/apple/android/music/radio3/RadioScheduleFragment;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v10, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    :cond_8
    check-cast v11, Loi/q;

    .line 150
    .line 151
    invoke-virtual {v10, v2}, Lz0/q;->Y(Z)V

    .line 152
    .line 153
    .line 154
    const v5, 0x253ba201

    .line 155
    .line 156
    .line 157
    invoke-virtual {v10, v5}, Lz0/q;->P(I)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v10, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v12

    .line 168
    if-nez v5, :cond_9

    .line 169
    .line 170
    if-ne v12, v8, :cond_a

    .line 171
    .line 172
    :cond_9
    new-instance v12, Lcom/apple/android/music/connect/activity/b;

    .line 173
    .line 174
    const/4 v5, 0x2

    .line 175
    invoke-direct {v12, p0, v5}, Lcom/apple/android/music/connect/activity/b;-><init>(Ljava/lang/Object;I)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v10, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    :cond_a
    check-cast v12, Loi/p;

    .line 182
    .line 183
    invoke-virtual {v10, v2}, Lz0/q;->Y(Z)V

    .line 184
    .line 185
    .line 186
    shl-int/lit8 v2, v4, 0x3

    .line 187
    .line 188
    and-int/lit8 v2, v2, 0x70

    .line 189
    .line 190
    const v4, 0x36000

    .line 191
    .line 192
    .line 193
    or-int/2addr v2, v4

    .line 194
    const/4 v5, 0x1

    .line 195
    const/4 v8, 0x0

    .line 196
    const/4 v4, 0x1

    .line 197
    move-object v6, v11

    .line 198
    move v11, v2

    .line 199
    move-object v2, v7

    .line 200
    move-object v7, v12

    .line 201
    const/16 v12, 0x100

    .line 202
    .line 203
    invoke-static/range {v0 .. v12}, LSb/K3;->a(LO0/i;Ljava/util/List;Loi/l;Ljava/lang/String;ZZLoi/q;Loi/p;ZLS/T0;Lz0/n;II)V

    .line 204
    .line 205
    .line 206
    :goto_3
    invoke-virtual {v10}, Lz0/q;->a0()Lz0/S0;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    if-eqz v0, :cond_b

    .line 211
    .line 212
    new-instance v2, LS/t;

    .line 213
    .line 214
    invoke-direct {v2, p0, p1, v13}, LS/t;-><init>(Lcom/apple/android/music/radio3/RadioScheduleFragment;Ljava/util/List;I)V

    .line 215
    .line 216
    .line 217
    iput-object v2, v0, Lz0/S0;->d:Loi/p;

    .line 218
    .line 219
    :cond_b
    return-void
.end method

.method public final w1(Ljava/util/List;)Ljava/util/ArrayList;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio3/RadioScheduleFragment;->b:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/radio3/LiveRadioShowViewModel;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/radio3/LiveRadioShowViewModel;->getScheduleUiStateFlow()LQj/x0;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lcom/apple/android/music/radio3/e;

    .line 18
    .line 19
    instance-of v0, p0, Lcom/apple/android/music/radio3/e$c;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    check-cast p0, Lcom/apple/android/music/radio3/e$c;

    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/radio3/e$c;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    :goto_0
    check-cast p1, Ljava/lang/Iterable;

    .line 30
    .line 31
    new-instance v0, Ljava/util/ArrayList;

    .line 32
    .line 33
    const/16 v1, 0xa

    .line 34
    .line 35
    invoke-static {p1, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 57
    .line 58
    if-nez p0, :cond_1

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_1
    move-object v1, p0

    .line 62
    :goto_2
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    return-object v0
.end method
