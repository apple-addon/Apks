.class public final Lcom/apple/android/music/connect/fragments/ReportConcernFragment;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\r\u00b2\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002\u00b2\u0006\u0014\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u000c\u001a\u00020\u000b8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/connect/fragments/ReportConcernFragment;",
        "LYb/f;",
        "<init>",
        "()V",
        "Ll8/b;",
        "concernsResponse",
        "Lcom/apple/android/music/common/T0;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "postConcernResult",
        "",
        "selectedConcernId",
        "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;",
        "lyricsViewModel",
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
.field public final a:Landroidx/lifecycle/d0;

.field public final b:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LYb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$i;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$i;-><init>(Lcom/apple/android/music/connect/fragments/ReportConcernFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$j;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$j;-><init>(Lcom/apple/android/music/connect/fragments/ReportConcernFragment$i;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 21
    .line 22
    const-class v2, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    new-instance v3, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$k;

    .line 29
    .line 30
    invoke-direct {v3, v0}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$k;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v4, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$l;

    .line 34
    .line 35
    invoke-direct {v4, v0}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$l;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v5, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$m;

    .line 39
    .line 40
    invoke-direct {v5, p0, v0}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$m;-><init>(Lcom/apple/android/music/connect/fragments/ReportConcernFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v2, v3, v4, v5}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->a:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    const-class v0, Lcom/apple/android/music/collection/DialogFlowViewModel;

    .line 50
    .line 51
    invoke-virtual {v1, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    new-instance v1, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$f;

    .line 56
    .line 57
    invoke-direct {v1, p0}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$f;-><init>(Lcom/apple/android/music/connect/fragments/ReportConcernFragment;)V

    .line 58
    .line 59
    .line 60
    new-instance v2, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$g;

    .line 61
    .line 62
    invoke-direct {v2, p0}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$g;-><init>(Lcom/apple/android/music/connect/fragments/ReportConcernFragment;)V

    .line 63
    .line 64
    .line 65
    new-instance v3, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$h;

    .line 66
    .line 67
    invoke-direct {v3, p0}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$h;-><init>(Lcom/apple/android/music/connect/fragments/ReportConcernFragment;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iput-object v0, p0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->b:Landroidx/lifecycle/d0;

    .line 75
    .line 76
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 2

    .line 1
    const v0, 0x543dc93c

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->t1()Lcom/apple/android/music/connect/activity/ReportConcernViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->getConcernBagResponseLiveResult()Landroidx/lifecycle/H;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0, p1}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Ll8/b;

    .line 24
    .line 25
    const v1, 0x6c840ee2

    .line 26
    .line 27
    .line 28
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 29
    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    move-object v0, v1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    shl-int/lit8 p2, p2, 0x3

    .line 37
    .line 38
    and-int/lit8 p2, p2, 0x70

    .line 39
    .line 40
    invoke-virtual {p0, v0, p1, p2}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->s1(Ll8/b;Lz0/n;I)V

    .line 41
    .line 42
    .line 43
    :goto_0
    invoke-interface {p1}, Lz0/n;->J()V

    .line 44
    .line 45
    .line 46
    if-nez v0, :cond_1

    .line 47
    .line 48
    const/4 p0, 0x1

    .line 49
    const/4 p2, 0x0

    .line 50
    invoke-static {v1, p1, p2, p0}, LSb/E1;->a(LO0/i;Lz0/n;II)V

    .line 51
    .line 52
    .line 53
    :cond_1
    invoke-interface {p1}, Lz0/n;->J()V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->t1()Lcom/apple/android/music/connect/activity/ReportConcernViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    const-string v0, "concern_type"

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    invoke-static {p0}, Ll8/a;->valueOf(Ljava/lang/String;)Ll8/a;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    :goto_0
    invoke-virtual {p1, p0}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->requestConcernsFromBag(Ll8/a;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final onDestroyView()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x1

    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->b:Landroidx/lifecycle/d0;

    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Lcom/apple/android/music/collection/DialogFlowViewModel;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/DialogFlowViewModel;->notifyPromptMessage(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "item"

    .line 4
    .line 5
    move-object/from16 v2, p1

    .line 6
    .line 7
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const-string v3, "input_method"

    .line 15
    .line 16
    invoke-virtual {v1, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    instance-of v3, v1, Landroid/view/inputmethod/InputMethodManager;

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    check-cast v1, Landroid/view/inputmethod/InputMethodManager;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object v1, v4

    .line 29
    :goto_0
    const/4 v3, 0x0

    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireView()Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    invoke-virtual {v5}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    invoke-virtual {v1, v5, v3}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 41
    .line 42
    .line 43
    :cond_1
    invoke-interface {v2}, Landroid/view/MenuItem;->getItemId()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    const v5, 0x7f0a0772

    .line 48
    .line 49
    .line 50
    if-ne v1, v5, :cond_11

    .line 51
    .line 52
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    instance-of v2, v1, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 57
    .line 58
    if-eqz v2, :cond_2

    .line 59
    .line 60
    check-cast v1, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    move-object v1, v4

    .line 64
    :goto_1
    if-eqz v1, :cond_3

    .line 65
    .line 66
    invoke-virtual {v1}, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d1()Lcom/apple/android/music/collection/DialogHostViewModel;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    if-eqz v1, :cond_3

    .line 71
    .line 72
    invoke-virtual {v1, v3}, Lcom/apple/android/music/collection/DialogHostViewModel;->notifyPositiveOptionEnabled(Z)V

    .line 73
    .line 74
    .line 75
    :cond_3
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 76
    .line 77
    const-class v2, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 78
    .line 79
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    new-instance v2, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$c;

    .line 84
    .line 85
    invoke-direct {v2, v0}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$c;-><init>(Lcom/apple/android/music/connect/fragments/ReportConcernFragment;)V

    .line 86
    .line 87
    .line 88
    new-instance v5, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$d;

    .line 89
    .line 90
    invoke-direct {v5, v0}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$d;-><init>(Lcom/apple/android/music/connect/fragments/ReportConcernFragment;)V

    .line 91
    .line 92
    .line 93
    new-instance v6, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$e;

    .line 94
    .line 95
    invoke-direct {v6, v0}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$e;-><init>(Lcom/apple/android/music/connect/fragments/ReportConcernFragment;)V

    .line 96
    .line 97
    .line 98
    invoke-static {v0, v1, v2, v5, v6}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {v0}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->t1()Lcom/apple/android/music/connect/activity/ReportConcernViewModel;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    if-eqz v5, :cond_10

    .line 111
    .line 112
    const-string v6, "concern_type"

    .line 113
    .line 114
    invoke-virtual {v5, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    if-eqz v5, :cond_10

    .line 119
    .line 120
    invoke-static {v5}, Ll8/a;->valueOf(Ljava/lang/String;)Ll8/a;

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    if-eqz v7, :cond_10

    .line 125
    .line 126
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    if-eqz v5, :cond_4

    .line 131
    .line 132
    const-string v6, "connect_post_id"

    .line 133
    .line 134
    invoke-virtual {v5, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    move-object v8, v5

    .line 139
    goto :goto_2

    .line 140
    :cond_4
    move-object v8, v4

    .line 141
    :goto_2
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    if-eqz v5, :cond_5

    .line 146
    .line 147
    const-string v6, "connect_post_comment_id"

    .line 148
    .line 149
    invoke-virtual {v5, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    move-object v9, v5

    .line 154
    goto :goto_3

    .line 155
    :cond_5
    move-object v9, v4

    .line 156
    :goto_3
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    if-eqz v5, :cond_6

    .line 161
    .line 162
    const-string v6, "connect_post_target_id"

    .line 163
    .line 164
    invoke-virtual {v5, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    move-object v10, v5

    .line 169
    goto :goto_4

    .line 170
    :cond_6
    move-object v10, v4

    .line 171
    :goto_4
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 172
    .line 173
    .line 174
    move-result-object v5

    .line 175
    if-eqz v5, :cond_7

    .line 176
    .line 177
    const-string v3, "connect_post_target_type"

    .line 178
    .line 179
    invoke-virtual {v5, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 180
    .line 181
    .line 182
    move-result v3

    .line 183
    :cond_7
    move v11, v3

    .line 184
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    if-eqz v3, :cond_8

    .line 189
    .line 190
    const-string v5, "connect_post_target_auc_type"

    .line 191
    .line 192
    invoke-virtual {v3, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    move-object v15, v3

    .line 197
    goto :goto_5

    .line 198
    :cond_8
    move-object v15, v4

    .line 199
    :goto_5
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    if-eqz v3, :cond_9

    .line 204
    .line 205
    const-string v5, "lyricsVersion"

    .line 206
    .line 207
    invoke-virtual {v3, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    move-object v12, v3

    .line 212
    goto :goto_6

    .line 213
    :cond_9
    move-object v12, v4

    .line 214
    :goto_6
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 215
    .line 216
    .line 217
    move-result-object v3

    .line 218
    if-eqz v3, :cond_a

    .line 219
    .line 220
    const-string v5, "lyricsLineId"

    .line 221
    .line 222
    invoke-virtual {v3, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v3

    .line 226
    move-object v13, v3

    .line 227
    goto :goto_7

    .line 228
    :cond_a
    move-object v13, v4

    .line 229
    :goto_7
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    check-cast v1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 234
    .line 235
    invoke-virtual {v1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getCurrentSystemLyricsLanguage()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v14

    .line 239
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    if-eqz v1, :cond_b

    .line 244
    .line 245
    const-string v3, "songId"

    .line 246
    .line 247
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    move-object/from16 v16, v1

    .line 252
    .line 253
    goto :goto_8

    .line 254
    :cond_b
    move-object/from16 v16, v4

    .line 255
    .line 256
    :goto_8
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    if-eqz v1, :cond_c

    .line 261
    .line 262
    const-string v3, "artistId"

    .line 263
    .line 264
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    move-object/from16 v17, v1

    .line 269
    .line 270
    goto :goto_9

    .line 271
    :cond_c
    move-object/from16 v17, v4

    .line 272
    .line 273
    :goto_9
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    if-eqz v1, :cond_d

    .line 278
    .line 279
    const-string v3, "intent_key_report_a_concern_item"

    .line 280
    .line 281
    const-class v5, Lcom/apple/android/music/model/QueryContext;

    .line 282
    .line 283
    invoke-static {v1, v3, v5}, Lcom/apple/android/music/utils/ExtensionsKt;->l(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/io/Serializable;

    .line 284
    .line 285
    .line 286
    move-result-object v1

    .line 287
    check-cast v1, Lcom/apple/android/music/model/QueryContext;

    .line 288
    .line 289
    move-object/from16 v18, v1

    .line 290
    .line 291
    goto :goto_a

    .line 292
    :cond_d
    move-object/from16 v18, v4

    .line 293
    .line 294
    :goto_a
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    if-eqz v1, :cond_e

    .line 299
    .line 300
    const-string v3, "sessionID"

    .line 301
    .line 302
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v1

    .line 306
    move-object/from16 v19, v1

    .line 307
    .line 308
    goto :goto_b

    .line 309
    :cond_e
    move-object/from16 v19, v4

    .line 310
    .line 311
    :goto_b
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    if-eqz v0, :cond_f

    .line 316
    .line 317
    const-string v1, "revisionID"

    .line 318
    .line 319
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v4

    .line 323
    :cond_f
    move-object/from16 v20, v4

    .line 324
    .line 325
    new-instance v6, Ll8/c;

    .line 326
    .line 327
    invoke-direct/range {v6 .. v20}, Ll8/c;-><init>(Ll8/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/model/QueryContext;Ljava/lang/String;Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v2, v6}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->postConcern(Ll8/c;)V

    .line 331
    .line 332
    .line 333
    const/4 v0, 0x1

    .line 334
    return v0

    .line 335
    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 336
    .line 337
    const-string v1, "Mandatory BUNDLE_KEY_CONCERN_TYPE argument missing for "

    .line 338
    .line 339
    const-string v2, "ReportConcernFragment"

    .line 340
    .line 341
    const-string v3, "!"

    .line 342
    .line 343
    invoke-static {v1, v2, v3}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v1

    .line 347
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 348
    .line 349
    .line 350
    throw v0

    .line 351
    :cond_11
    invoke-super/range {p0 .. p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 352
    .line 353
    .line 354
    move-result v0

    .line 355
    return v0
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 p2, 0x0

    .line 14
    const/4 v0, 0x1

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-static {p1}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-ne p1, v0, :cond_1

    .line 22
    .line 23
    iget-object p1, p0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->b:Landroidx/lifecycle/d0;

    .line 24
    .line 25
    invoke-virtual {p1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lcom/apple/android/music/collection/DialogFlowViewModel;

    .line 30
    .line 31
    const v1, 0x7f1408aa

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1, v1}, Lcom/apple/android/music/collection/DialogFlowViewModel;->notifyPromptMessage(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    instance-of v1, p1, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 46
    .line 47
    if-eqz v1, :cond_0

    .line 48
    .line 49
    check-cast p1, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    move-object p1, p2

    .line 53
    :goto_0
    if-eqz p1, :cond_1

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d1()Lcom/apple/android/music/collection/DialogHostViewModel;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-eqz p1, :cond_1

    .line 60
    .line 61
    const/4 v1, 0x0

    .line 62
    invoke-virtual {p1, v1}, Lcom/apple/android/music/collection/DialogHostViewModel;->notifyPositiveOptionEnabled(Z)V

    .line 63
    .line 64
    .line 65
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-eqz p1, :cond_3

    .line 70
    .line 71
    invoke-static {p1}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-ne p1, v0, :cond_3

    .line 76
    .line 77
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    instance-of v0, p1, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 82
    .line 83
    if-eqz v0, :cond_2

    .line 84
    .line 85
    check-cast p1, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_2
    move-object p1, p2

    .line 89
    :goto_1
    if-eqz p1, :cond_3

    .line 90
    .line 91
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    const-string v1, "getViewLifecycleOwner(...)"

    .line 96
    .line 97
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    new-instance v1, Lcom/apple/android/music/connect/fragments/d;

    .line 105
    .line 106
    invoke-direct {v1, p0, p1, p2}, Lcom/apple/android/music/connect/fragments/d;-><init>(Lcom/apple/android/music/connect/fragments/ReportConcernFragment;Lcom/apple/android/music/collection/fragment/DialogHostFragment;Lkotlin/coroutines/Continuation;)V

    .line 107
    .line 108
    .line 109
    const/4 p1, 0x3

    .line 110
    invoke-static {v0, p2, p2, v1, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 111
    .line 112
    .line 113
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->t1()Lcom/apple/android/music/connect/activity/ReportConcernViewModel;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {p1}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->getResponseLiveData()Landroidx/lifecycle/H;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    new-instance v0, LI/t0;

    .line 126
    .line 127
    const/4 v1, 0x5

    .line 128
    invoke-direct {v0, p0, v1}, LI/t0;-><init>(Ljava/lang/Object;I)V

    .line 129
    .line 130
    .line 131
    new-instance p0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$sam$androidx_lifecycle_Observer$0;

    .line 132
    .line 133
    invoke-direct {p0, v0}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1, p2, p0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 137
    .line 138
    .line 139
    return-void
.end method

.method public final s1(Ll8/b;Lz0/n;I)V
    .locals 37

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    const v3, -0x17a16785

    .line 8
    .line 9
    .line 10
    move-object/from16 v4, p2

    .line 11
    .line 12
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v13

    .line 16
    and-int/lit8 v3, v2, 0x6

    .line 17
    .line 18
    const/4 v4, 0x2

    .line 19
    if-nez v3, :cond_1

    .line 20
    .line 21
    invoke-virtual {v13, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    const/4 v3, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v3, v4

    .line 30
    :goto_0
    or-int/2addr v3, v2

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move v3, v2

    .line 33
    :goto_1
    and-int/lit8 v5, v2, 0x30

    .line 34
    .line 35
    if-nez v5, :cond_3

    .line 36
    .line 37
    invoke-virtual {v13, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-eqz v5, :cond_2

    .line 42
    .line 43
    const/16 v5, 0x20

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/16 v5, 0x10

    .line 47
    .line 48
    :goto_2
    or-int/2addr v3, v5

    .line 49
    :cond_3
    and-int/lit8 v3, v3, 0x13

    .line 50
    .line 51
    const/16 v5, 0x12

    .line 52
    .line 53
    if-ne v3, v5, :cond_5

    .line 54
    .line 55
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-nez v3, :cond_4

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_4
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 63
    .line 64
    .line 65
    goto/16 :goto_e

    .line 66
    .line 67
    :cond_5
    :goto_3
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 68
    .line 69
    const/high16 v3, 0x3f800000    # 1.0f

    .line 70
    .line 71
    invoke-static {v5, v3}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    sget-object v7, LO0/c$a;->a:LO0/e;

    .line 76
    .line 77
    const/4 v14, 0x0

    .line 78
    invoke-static {v7, v14}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 79
    .line 80
    .line 81
    move-result-object v7

    .line 82
    iget-wide v8, v13, Lz0/q;->T:J

    .line 83
    .line 84
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 85
    .line 86
    .line 87
    move-result v8

    .line 88
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    .line 89
    .line 90
    .line 91
    move-result-object v9

    .line 92
    invoke-static {v6, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 97
    .line 98
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 102
    .line 103
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 104
    .line 105
    .line 106
    iget-boolean v10, v13, Lz0/q;->S:Z

    .line 107
    .line 108
    if-eqz v10, :cond_6

    .line 109
    .line 110
    invoke-virtual {v13, v15}, Lz0/q;->H(Loi/a;)V

    .line 111
    .line 112
    .line 113
    goto :goto_4

    .line 114
    :cond_6
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 115
    .line 116
    .line 117
    :goto_4
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 118
    .line 119
    invoke-static {v7, v10, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 120
    .line 121
    .line 122
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 123
    .line 124
    invoke-static {v9, v7, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 125
    .line 126
    .line 127
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 132
    .line 133
    invoke-static {v13, v8, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 134
    .line 135
    .line 136
    sget-object v8, Lo1/g$a;->h:Lo1/g$a$a;

    .line 137
    .line 138
    invoke-static {v13, v8}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 139
    .line 140
    .line 141
    sget-object v11, Lo1/g$a;->d:Lo1/g$a$d;

    .line 142
    .line 143
    invoke-static {v6, v11, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->t1()Lcom/apple/android/music/connect/activity/ReportConcernViewModel;

    .line 147
    .line 148
    .line 149
    move-result-object v6

    .line 150
    invoke-virtual {v6}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->getResponseLiveData()Landroidx/lifecycle/H;

    .line 151
    .line 152
    .line 153
    move-result-object v6

    .line 154
    invoke-static {v6, v13}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 155
    .line 156
    .line 157
    move-result-object v29

    .line 158
    const v6, -0x63c0b297

    .line 159
    .line 160
    .line 161
    invoke-virtual {v13, v6}, Lz0/q;->P(I)V

    .line 162
    .line 163
    .line 164
    invoke-interface/range {v29 .. v29}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v6

    .line 168
    check-cast v6, Lcom/apple/android/music/common/T0;

    .line 169
    .line 170
    const/16 v30, 0x0

    .line 171
    .line 172
    if-eqz v6, :cond_7

    .line 173
    .line 174
    iget-object v6, v6, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 175
    .line 176
    goto :goto_5

    .line 177
    :cond_7
    move-object/from16 v6, v30

    .line 178
    .line 179
    :goto_5
    sget-object v12, Lcom/apple/android/music/common/U0;->LOADING:Lcom/apple/android/music/common/U0;

    .line 180
    .line 181
    if-ne v6, v12, :cond_8

    .line 182
    .line 183
    const/high16 v6, 0x3f000000    # 0.5f

    .line 184
    .line 185
    :goto_6
    move-object/from16 v16, v10

    .line 186
    .line 187
    goto :goto_7

    .line 188
    :cond_8
    move v6, v3

    .line 189
    goto :goto_6

    .line 190
    :goto_7
    const/4 v10, 0x0

    .line 191
    move-object/from16 v17, v11

    .line 192
    .line 193
    const/4 v11, 0x0

    .line 194
    move-object/from16 v18, v8

    .line 195
    .line 196
    move v8, v6

    .line 197
    const/4 v6, 0x0

    .line 198
    move-object/from16 v19, v7

    .line 199
    .line 200
    const/4 v7, 0x0

    .line 201
    move-object/from16 v20, v9

    .line 202
    .line 203
    const/4 v9, 0x0

    .line 204
    move-object/from16 v21, v12

    .line 205
    .line 206
    const v12, 0x7fffb

    .line 207
    .line 208
    .line 209
    move-object/from16 v31, v16

    .line 210
    .line 211
    move-object/from16 v35, v17

    .line 212
    .line 213
    move-object/from16 v34, v18

    .line 214
    .line 215
    move-object/from16 v32, v19

    .line 216
    .line 217
    move-object/from16 v33, v20

    .line 218
    .line 219
    move-object/from16 v36, v21

    .line 220
    .line 221
    invoke-static/range {v5 .. v12}, LV0/L;->c(LO0/i;FFFFLV0/f0;ZI)LO0/i;

    .line 222
    .line 223
    .line 224
    move-result-object v6

    .line 225
    invoke-static {v6, v3}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 226
    .line 227
    .line 228
    move-result-object v6

    .line 229
    const v7, -0x63c0ae32

    .line 230
    .line 231
    .line 232
    invoke-virtual {v13, v7}, Lz0/q;->P(I)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 236
    .line 237
    .line 238
    move-result-object v7

    .line 239
    const/4 v8, 0x1

    .line 240
    if-eqz v7, :cond_9

    .line 241
    .line 242
    invoke-static {v7}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 243
    .line 244
    .line 245
    move-result v7

    .line 246
    if-ne v7, v8, :cond_9

    .line 247
    .line 248
    goto :goto_8

    .line 249
    :cond_9
    const v7, 0x7f060094

    .line 250
    .line 251
    .line 252
    invoke-static {v13, v7}, Lu1/a;->a(Lz0/n;I)J

    .line 253
    .line 254
    .line 255
    move-result-wide v9

    .line 256
    sget-object v7, LV0/a0;->a:LV0/a0$a;

    .line 257
    .line 258
    invoke-static {v6, v9, v10, v7}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 259
    .line 260
    .line 261
    move-result-object v16

    .line 262
    sget-object v6, LRb/n;->c:Lz0/E1;

    .line 263
    .line 264
    invoke-virtual {v13, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v6

    .line 268
    check-cast v6, Lbc/l;

    .line 269
    .line 270
    iget v6, v6, Lbc/l;->g:F

    .line 271
    .line 272
    const/16 v19, 0x0

    .line 273
    .line 274
    const/16 v20, 0x0

    .line 275
    .line 276
    const/16 v17, 0x0

    .line 277
    .line 278
    const/16 v21, 0xd

    .line 279
    .line 280
    move/from16 v18, v6

    .line 281
    .line 282
    invoke-static/range {v16 .. v21}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 283
    .line 284
    .line 285
    move-result-object v6

    .line 286
    :goto_8
    invoke-virtual {v13, v14}, Lz0/q;->Y(Z)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v13, v14}, Lz0/q;->Y(Z)V

    .line 290
    .line 291
    .line 292
    sget-object v7, LRb/n;->c:Lz0/E1;

    .line 293
    .line 294
    invoke-virtual {v13, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v9

    .line 298
    check-cast v9, Lbc/l;

    .line 299
    .line 300
    iget v9, v9, Lbc/l;->b:F

    .line 301
    .line 302
    const/4 v10, 0x0

    .line 303
    invoke-static {v6, v9, v10, v4}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 304
    .line 305
    .line 306
    move-result-object v6

    .line 307
    sget-object v9, LS/e;->c:LS/e$l;

    .line 308
    .line 309
    sget-object v11, LO0/c$a;->m:LO0/e$a;

    .line 310
    .line 311
    invoke-static {v9, v11, v13, v14}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 312
    .line 313
    .line 314
    move-result-object v9

    .line 315
    iget-wide v11, v13, Lz0/q;->T:J

    .line 316
    .line 317
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 318
    .line 319
    .line 320
    move-result v11

    .line 321
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    .line 322
    .line 323
    .line 324
    move-result-object v12

    .line 325
    invoke-static {v6, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 326
    .line 327
    .line 328
    move-result-object v6

    .line 329
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 330
    .line 331
    .line 332
    iget-boolean v8, v13, Lz0/q;->S:Z

    .line 333
    .line 334
    if-eqz v8, :cond_a

    .line 335
    .line 336
    invoke-virtual {v13, v15}, Lz0/q;->H(Loi/a;)V

    .line 337
    .line 338
    .line 339
    :goto_9
    move-object/from16 v8, v31

    .line 340
    .line 341
    goto :goto_a

    .line 342
    :cond_a
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 343
    .line 344
    .line 345
    goto :goto_9

    .line 346
    :goto_a
    invoke-static {v9, v8, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 347
    .line 348
    .line 349
    move-object/from16 v8, v32

    .line 350
    .line 351
    invoke-static {v12, v8, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 352
    .line 353
    .line 354
    move-object/from16 v8, v33

    .line 355
    .line 356
    move-object/from16 v9, v34

    .line 357
    .line 358
    invoke-static {v11, v13, v8, v13, v9}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 359
    .line 360
    .line 361
    move-object/from16 v8, v35

    .line 362
    .line 363
    invoke-static {v6, v8, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 364
    .line 365
    .line 366
    invoke-virtual {v13, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v6

    .line 370
    check-cast v6, Lbc/l;

    .line 371
    .line 372
    iget v6, v6, Lbc/l;->g:F

    .line 373
    .line 374
    invoke-static {v5, v6, v10, v4}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 375
    .line 376
    .line 377
    move-result-object v4

    .line 378
    iget v6, v1, Ll8/b;->b:I

    .line 379
    .line 380
    invoke-static {v13, v6}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v6

    .line 384
    sget-object v8, LRb/n;->d:Lz0/E1;

    .line 385
    .line 386
    invoke-virtual {v13, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object v8

    .line 390
    check-cast v8, Lbc/a;

    .line 391
    .line 392
    iget-wide v8, v8, Lbc/a;->A:J

    .line 393
    .line 394
    sget-object v10, LRb/n;->e:Lz0/E1;

    .line 395
    .line 396
    invoke-virtual {v13, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 397
    .line 398
    .line 399
    move-result-object v10

    .line 400
    check-cast v10, Lbc/g;

    .line 401
    .line 402
    iget-object v10, v10, Lbc/g;->x:Lg8/a;

    .line 403
    .line 404
    invoke-virtual {v10, v13}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 405
    .line 406
    .line 407
    move-result-object v24

    .line 408
    new-instance v10, LK1/h;

    .line 409
    .line 410
    const/4 v11, 0x5

    .line 411
    invoke-direct {v10, v11}, LK1/h;-><init>(I)V

    .line 412
    .line 413
    .line 414
    const/16 v23, 0x0

    .line 415
    .line 416
    const/16 v26, 0x0

    .line 417
    .line 418
    move-object v12, v5

    .line 419
    move-object v11, v7

    .line 420
    move-object v5, v4

    .line 421
    move-object v4, v6

    .line 422
    move-wide v6, v8

    .line 423
    const-wide/16 v8, 0x0

    .line 424
    .line 425
    move-object/from16 v16, v10

    .line 426
    .line 427
    const/4 v10, 0x0

    .line 428
    move-object v15, v11

    .line 429
    const/4 v11, 0x0

    .line 430
    move-object/from16 v17, v12

    .line 431
    .line 432
    const/4 v12, 0x0

    .line 433
    move-object/from16 v25, v13

    .line 434
    .line 435
    move/from16 v18, v14

    .line 436
    .line 437
    const-wide/16 v13, 0x0

    .line 438
    .line 439
    move-object/from16 v19, v15

    .line 440
    .line 441
    const/4 v15, 0x0

    .line 442
    move-object/from16 v20, v17

    .line 443
    .line 444
    move/from16 v21, v18

    .line 445
    .line 446
    const-wide/16 v17, 0x0

    .line 447
    .line 448
    move-object/from16 v22, v19

    .line 449
    .line 450
    const/16 v19, 0x0

    .line 451
    .line 452
    move-object/from16 v27, v20

    .line 453
    .line 454
    const/16 v20, 0x0

    .line 455
    .line 456
    move/from16 v28, v21

    .line 457
    .line 458
    const/16 v21, 0x0

    .line 459
    .line 460
    move-object/from16 v31, v22

    .line 461
    .line 462
    const/16 v22, 0x0

    .line 463
    .line 464
    move-object/from16 v32, v27

    .line 465
    .line 466
    const/16 v27, 0x0

    .line 467
    .line 468
    move/from16 v33, v28

    .line 469
    .line 470
    const v28, 0x1fbf8

    .line 471
    .line 472
    .line 473
    move-object/from16 v3, v31

    .line 474
    .line 475
    invoke-static/range {v4 .. v28}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 476
    .line 477
    .line 478
    move-object/from16 v13, v25

    .line 479
    .line 480
    iget-object v4, v1, Ll8/b;->d:Ljava/util/Map;

    .line 481
    .line 482
    invoke-interface {v4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 483
    .line 484
    .line 485
    move-result-object v4

    .line 486
    check-cast v4, Ljava/lang/Iterable;

    .line 487
    .line 488
    invoke-static {v4}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 489
    .line 490
    .line 491
    move-result-object v4

    .line 492
    invoke-virtual {v13, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 493
    .line 494
    .line 495
    move-result-object v3

    .line 496
    check-cast v3, Lbc/l;

    .line 497
    .line 498
    iget v7, v3, Lbc/l;->g:F

    .line 499
    .line 500
    const/4 v8, 0x0

    .line 501
    const/4 v9, 0x0

    .line 502
    const/4 v6, 0x0

    .line 503
    const/16 v10, 0xd

    .line 504
    .line 505
    move-object/from16 v5, v32

    .line 506
    .line 507
    invoke-static/range {v5 .. v10}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 508
    .line 509
    .line 510
    move-result-object v3

    .line 511
    const/high16 v5, 0x3f800000    # 1.0f

    .line 512
    .line 513
    invoke-static {v3, v5}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 514
    .line 515
    .line 516
    move-result-object v3

    .line 517
    const v5, -0x37d0dda5

    .line 518
    .line 519
    .line 520
    invoke-virtual {v13, v5}, Lz0/q;->P(I)V

    .line 521
    .line 522
    .line 523
    invoke-virtual {v13, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 524
    .line 525
    .line 526
    move-result v5

    .line 527
    invoke-virtual {v13, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 528
    .line 529
    .line 530
    move-result v6

    .line 531
    or-int/2addr v5, v6

    .line 532
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 533
    .line 534
    .line 535
    move-result-object v6

    .line 536
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 537
    .line 538
    if-nez v5, :cond_b

    .line 539
    .line 540
    if-ne v6, v7, :cond_c

    .line 541
    .line 542
    :cond_b
    new-instance v6, LK/j0;

    .line 543
    .line 544
    const/4 v5, 0x1

    .line 545
    invoke-direct {v6, v4, v5, v0}, LK/j0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 546
    .line 547
    .line 548
    invoke-virtual {v13, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 549
    .line 550
    .line 551
    :cond_c
    move-object v12, v6

    .line 552
    check-cast v12, Loi/l;

    .line 553
    .line 554
    const/4 v4, 0x0

    .line 555
    invoke-virtual {v13, v4}, Lz0/q;->Y(Z)V

    .line 556
    .line 557
    .line 558
    const/4 v10, 0x0

    .line 559
    const/4 v11, 0x0

    .line 560
    const/4 v5, 0x0

    .line 561
    const/4 v6, 0x0

    .line 562
    move-object v8, v7

    .line 563
    const/4 v7, 0x0

    .line 564
    move-object v9, v8

    .line 565
    const/4 v8, 0x0

    .line 566
    move-object v14, v9

    .line 567
    const/4 v9, 0x0

    .line 568
    move-object v15, v14

    .line 569
    const/4 v14, 0x0

    .line 570
    move-object/from16 v16, v15

    .line 571
    .line 572
    const/16 v15, 0x1fe

    .line 573
    .line 574
    move-object v4, v3

    .line 575
    move-object/from16 v3, v16

    .line 576
    .line 577
    invoke-static/range {v4 .. v15}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 578
    .line 579
    .line 580
    const/4 v4, 0x1

    .line 581
    invoke-virtual {v13, v4}, Lz0/q;->Y(Z)V

    .line 582
    .line 583
    .line 584
    const v5, -0x63bbaf6b

    .line 585
    .line 586
    .line 587
    invoke-virtual {v13, v5}, Lz0/q;->P(I)V

    .line 588
    .line 589
    .line 590
    invoke-interface/range {v29 .. v29}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 591
    .line 592
    .line 593
    move-result-object v5

    .line 594
    check-cast v5, Lcom/apple/android/music/common/T0;

    .line 595
    .line 596
    if-eqz v5, :cond_d

    .line 597
    .line 598
    iget-object v5, v5, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 599
    .line 600
    :goto_b
    move-object/from16 v6, v36

    .line 601
    .line 602
    goto :goto_c

    .line 603
    :cond_d
    move-object/from16 v5, v30

    .line 604
    .line 605
    goto :goto_b

    .line 606
    :goto_c
    if-ne v5, v6, :cond_f

    .line 607
    .line 608
    const v5, -0x63bb8b18

    .line 609
    .line 610
    .line 611
    invoke-virtual {v13, v5}, Lz0/q;->P(I)V

    .line 612
    .line 613
    .line 614
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 615
    .line 616
    .line 617
    move-result-object v5

    .line 618
    if-ne v5, v3, :cond_e

    .line 619
    .line 620
    new-instance v5, LSb/B1;

    .line 621
    .line 622
    const/4 v3, 0x2

    .line 623
    invoke-direct {v5, v3}, LSb/B1;-><init>(I)V

    .line 624
    .line 625
    .line 626
    invoke-virtual {v13, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 627
    .line 628
    .line 629
    :cond_e
    move-object v10, v5

    .line 630
    check-cast v10, Loi/a;

    .line 631
    .line 632
    const/4 v3, 0x0

    .line 633
    invoke-virtual {v13, v3}, Lz0/q;->Y(Z)V

    .line 634
    .line 635
    .line 636
    const/4 v8, 0x0

    .line 637
    const/4 v9, 0x0

    .line 638
    const/4 v6, 0x0

    .line 639
    const/4 v7, 0x0

    .line 640
    const/16 v11, 0x1c

    .line 641
    .line 642
    move-object/from16 v5, v32

    .line 643
    .line 644
    invoke-static/range {v5 .. v11}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    .line 645
    .line 646
    .line 647
    move-result-object v5

    .line 648
    invoke-static {v5, v13, v3, v3}, LSb/E1;->a(LO0/i;Lz0/n;II)V

    .line 649
    .line 650
    .line 651
    goto :goto_d

    .line 652
    :cond_f
    const/4 v3, 0x0

    .line 653
    :goto_d
    invoke-virtual {v13, v3}, Lz0/q;->Y(Z)V

    .line 654
    .line 655
    .line 656
    invoke-virtual {v13, v4}, Lz0/q;->Y(Z)V

    .line 657
    .line 658
    .line 659
    :goto_e
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 660
    .line 661
    .line 662
    move-result-object v3

    .line 663
    if-eqz v3, :cond_10

    .line 664
    .line 665
    new-instance v4, LI/z0;

    .line 666
    .line 667
    const/4 v5, 0x1

    .line 668
    invoke-direct {v4, v2, v5, v0, v1}, LI/z0;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 669
    .line 670
    .line 671
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 672
    .line 673
    :cond_10
    return-void
.end method

.method public final t1()Lcom/apple/android/music/connect/activity/ReportConcernViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->a:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;

    .line 8
    .line 9
    return-object p0
.end method
