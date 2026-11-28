.class public final Lcom/apple/android/music/library2/LibraryTabbedContentFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/library2/J;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/library2/LibraryTabbedContentFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/library2/LibraryTabbedContentFragment;",
        "Lcom/apple/android/music/common/BaseActivityFragment;",
        "Lcom/apple/android/music/library2/J;",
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
.field public static final synthetic W:I


# instance fields
.field public H:Lcom/apple/android/music/library2/y;

.field public L:LNj/J0;

.field public M:LNj/J0;

.field public Q:LNj/J0;

.field public final T:Lcom/apple/android/music/common/B;

.field public U:I

.field public final V:Lai/t;

.field public a:LNj/r0;

.field public b:LNj/r0;

.field public c:LNj/r0;

.field public d:Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

.field public e:Z

.field public f:Lq8/H4;

.field public g:Lcom/apple/android/music/library2/H;

.field public h:Lcom/google/android/material/tabs/c;

.field public final j:Landroidx/lifecycle/d0;

.field public final k:Landroidx/lifecycle/d0;

.field public final l:Landroidx/lifecycle/d0;

.field public x:Lcom/apple/android/music/common/actionsheet/b0;

.field public y:Lcom/apple/android/music/library2/x;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 5
    .line 6
    const-class v1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v2, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$b;

    .line 13
    .line 14
    invoke-direct {v2, p0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$b;-><init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;)V

    .line 15
    .line 16
    .line 17
    new-instance v3, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$c;

    .line 18
    .line 19
    invoke-direct {v3, p0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$c;-><init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;)V

    .line 20
    .line 21
    .line 22
    new-instance v4, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$d;

    .line 23
    .line 24
    invoke-direct {v4, p0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$d;-><init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iput-object v1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->j:Landroidx/lifecycle/d0;

    .line 32
    .line 33
    const-class v1, Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    new-instance v2, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$e;

    .line 40
    .line 41
    invoke-direct {v2, p0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$e;-><init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;)V

    .line 42
    .line 43
    .line 44
    new-instance v3, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$f;

    .line 45
    .line 46
    invoke-direct {v3, p0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$f;-><init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;)V

    .line 47
    .line 48
    .line 49
    new-instance v4, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$g;

    .line 50
    .line 51
    invoke-direct {v4, p0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$g;-><init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;)V

    .line 52
    .line 53
    .line 54
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    iput-object v1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->k:Landroidx/lifecycle/d0;

    .line 59
    .line 60
    const-class v1, Lcom/apple/android/music/mli/MLIViewModel;

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    new-instance v1, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$h;

    .line 67
    .line 68
    invoke-direct {v1, p0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$h;-><init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;)V

    .line 69
    .line 70
    .line 71
    new-instance v2, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$i;

    .line 72
    .line 73
    invoke-direct {v2, p0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$i;-><init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;)V

    .line 74
    .line 75
    .line 76
    new-instance v3, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$j;

    .line 77
    .line 78
    invoke-direct {v3, p0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$j;-><init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;)V

    .line 79
    .line 80
    .line 81
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    iput-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->l:Landroidx/lifecycle/d0;

    .line 86
    .line 87
    new-instance v0, Lcom/apple/android/music/common/B;

    .line 88
    .line 89
    invoke-direct {v0}, Lcom/apple/android/music/common/B;-><init>()V

    .line 90
    .line 91
    .line 92
    iput-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->T:Lcom/apple/android/music/common/B;

    .line 93
    .line 94
    const/4 v0, -0x1

    .line 95
    iput v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->U:I

    .line 96
    .line 97
    new-instance v0, LF7/v;

    .line 98
    .line 99
    const/4 v1, 0x3

    .line 100
    invoke-direct {v0, p0, v1}, LF7/v;-><init>(Ljava/lang/Object;I)V

    .line 101
    .line 102
    .line 103
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    iput-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->V:Lai/t;

    .line 108
    .line 109
    return-void
.end method

.method public static r1(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;Landroid/view/MenuItem;)Z
    .locals 1

    .line 1
    const-string v0, "menuItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public static s1(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;)Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBackPressed()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public final F()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->b:LNj/r0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v1, "Showing MediaLibrary content now. No longer need to observe initial library state for progress bars."

    .line 6
    .line 7
    invoke-static {v0, v1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 v0, 0x1

    .line 11
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->setToolbarCollapseViewVisible(Z)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->t1()Lkc/a;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment;->initializeToolbarCollapseViewVisible(Lkc/a;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    if-eqz v1, :cond_6

    .line 25
    .line 26
    iget-object v1, v1, Lq8/H4;->b0:Lcom/google/android/material/tabs/TabLayout;

    .line 27
    .line 28
    const-string v3, "slidingTabs"

    .line 29
    .line 30
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {v3}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    sget-object v4, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 42
    .line 43
    const/4 v5, 0x0

    .line 44
    if-eq v3, v4, :cond_1

    .line 45
    .line 46
    move v3, v5

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const/16 v3, 0x8

    .line 49
    .line 50
    :goto_0
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->u1()V

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->L:LNj/J0;

    .line 60
    .line 61
    if-nez v1, :cond_5

    .line 62
    .line 63
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->showLoader(Z)V

    .line 64
    .line 65
    .line 66
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->L:LNj/J0;

    .line 67
    .line 68
    if-eqz v1, :cond_2

    .line 69
    .line 70
    new-instance v3, Ljava/util/concurrent/CancellationException;

    .line 71
    .line 72
    const-string v4, "Reloading Library content; cancel the previous wait task"

    .line 73
    .line 74
    invoke-direct {v3, v4}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, v3}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 78
    .line 79
    .line 80
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    const-string v3, "getViewLifecycleOwner(...)"

    .line 85
    .line 86
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-static {v1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    new-instance v3, Lcom/apple/android/music/library2/A;

    .line 94
    .line 95
    const/4 v4, 0x2

    .line 96
    invoke-direct {v3, v4, v2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 97
    .line 98
    .line 99
    const/4 v4, 0x3

    .line 100
    invoke-static {v1, v2, v2, v3, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    new-instance v2, LU5/N;

    .line 105
    .line 106
    const/4 v3, 0x5

    .line 107
    invoke-direct {v2, p0, v3}, LU5/N;-><init>(Ljava/lang/Object;I)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1, v2}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 111
    .line 112
    .line 113
    iput-object v1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->L:LNj/J0;

    .line 114
    .line 115
    invoke-static {}, LA/b;->g()Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-eqz v1, :cond_5

    .line 120
    .line 121
    sget-object v1, LQb/a;->a:LQb/a;

    .line 122
    .line 123
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 124
    .line 125
    .line 126
    invoke-static {}, LQb/a;->h()Z

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    if-eqz v1, :cond_5

    .line 131
    .line 132
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->l(Z)V

    .line 133
    .line 134
    .line 135
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->x:Lcom/apple/android/music/common/actionsheet/b0;

    .line 136
    .line 137
    if-eqz v0, :cond_3

    .line 138
    .line 139
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->getHeadersLiveResult()Landroidx/lifecycle/H;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 152
    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_3
    invoke-virtual {p0, v5}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->showLoader(Z)V

    .line 156
    .line 157
    .line 158
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->y:Lcom/apple/android/music/library2/x;

    .line 159
    .line 160
    if-eqz v0, :cond_4

    .line 161
    .line 162
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryStateLiveResult()Landroidx/lifecycle/H;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 175
    .line 176
    .line 177
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->H:Lcom/apple/android/music/library2/y;

    .line 178
    .line 179
    if-eqz v0, :cond_5

    .line 180
    .line 181
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->k:Landroidx/lifecycle/d0;

    .line 182
    .line 183
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    check-cast v1, Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 188
    .line 189
    invoke-virtual {v1}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->getActionBannerLiveResult()Landroidx/lifecycle/H;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    invoke-virtual {v1, p0, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 198
    .line 199
    .line 200
    :cond_5
    return-void

    .line 201
    :cond_6
    const-string p0, "binding"

    .line 202
    .line 203
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    throw v2
.end method

.method public final H0()LNj/r0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->c:LNj/r0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final I()Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->d:Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 2
    .line 3
    return-object p0
.end method

.method public final P0(LNj/r0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->b:LNj/r0;

    .line 2
    .line 3
    return-void
.end method

.method public final Q(LNj/r0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->a:LNj/r0;

    .line 2
    .line 3
    return-void
.end method

.method public final Q0()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->e:Z

    .line 3
    .line 4
    return-void
.end method

.method public final R0(LNj/J0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->M:LNj/J0;

    .line 2
    .line 3
    return-void
.end method

.method public final S(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->d:Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 2
    .line 3
    return-void
.end method

.method public final V()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, v0, Lq8/H4;->a0:Landroidx/viewpager2/widget/ViewPager2;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->g:Lcom/apple/android/music/library2/H;

    .line 12
    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getHeadersLiveResult()Landroidx/lifecycle/H;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0}, Landroidx/lifecycle/H;->hasActiveObservers()Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    return p0

    .line 33
    :cond_1
    const-string p0, "binding"

    .line 34
    .line 35
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const/4 p0, 0x0

    .line 39
    throw p0
.end method

.method public final W(LNj/r0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->c:LNj/r0;

    .line 2
    .line 3
    return-void
.end method

.method public final b0()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "LibraryTabbedContentFragment"

    .line 2
    .line 3
    return-object p0
.end method

.method public final e0()Lcom/apple/android/music/common/views/Loader;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-string v0, "initImportProgressLoader"

    .line 6
    .line 7
    iget-object p0, p0, Lq8/H4;->Y:Lcom/apple/android/music/common/views/Loader;

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    const-string p0, "binding"

    .line 14
    .line 15
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    throw p0
.end method

.method public final getCallback()Lcom/apple/android/music/common/I0$b;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Library"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageDetails()Ljava/util/HashMap;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LQb/a;->a:LQb/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LQb/a;->j()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->k:Landroidx/lifecycle/d0;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->getActionBannerLiveResult()Landroidx/lifecycle/H;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->l:Landroidx/lifecycle/d0;

    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, Lcom/apple/android/music/mli/MLIViewModel;

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/mli/MLIViewModel;->getProgressStatus()Lcom/apple/android/music/mli/n;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/mli/n;->a()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    new-instance v0, Lkotlin/Pair;

    .line 47
    .line 48
    const-string v1, "referralStatus"

    .line 49
    .line 50
    invoke-direct {v0, v1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    filled-new-array {v0}, [Lkotlin/Pair;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-static {p0}, Lbi/H;->r([Lkotlin/Pair;)Ljava/util/HashMap;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0

    .line 62
    :cond_0
    const/4 p0, 0x0

    .line 63
    return-object p0

    .line 64
    :cond_1
    new-instance p0, Lkotlin/Pair;

    .line 65
    .line 66
    const-string v0, "name"

    .line 67
    .line 68
    const-string v1, "upsell"

    .line 69
    .line 70
    invoke-direct {p0, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    filled-new-array {p0}, [Lkotlin/Pair;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-static {p0}, Lbi/H;->r([Lkotlin/Pair;)Ljava/util/HashMap;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "LibraryMenuSelection"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Library"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getOptionsMenuLayout()I
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->e0()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0

    .line 18
    :cond_1
    :goto_0
    const p0, 0x7f0f000b

    .line 19
    .line 20
    .line 21
    return p0
.end method

.method public final getRefUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->l:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/mli/MLIViewModel;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/mli/MLIViewModel;->getMetricsRefUrl()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->g:Lcom/apple/android/music/library2/H;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, v0, Lcom/apple/android/music/library2/H;->l:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v1

    .line 14
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->V()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    if-lez v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryRefreshingState()LQj/x0;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library2/LibraryViewModel;->updatePullToRefreshState(Z)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/apple/android/music/library2/J;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final m()LNj/r0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->b:LNj/r0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final n(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final observeChangesForNavigationFragment()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesForNavigationFragment()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    new-instance v2, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$1;

    .line 15
    .line 16
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$1;-><init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;Landroidx/lifecycle/C;)V

    .line 17
    .line 18
    .line 19
    const/16 v1, 0x36

    .line 20
    .line 21
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    new-instance v2, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$2;

    .line 33
    .line 34
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$2;-><init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;Landroidx/lifecycle/C;)V

    .line 35
    .line 36
    .line 37
    const/16 v1, 0x35

    .line 38
    .line 39
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 43
    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    new-instance v2, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$3;

    .line 51
    .line 52
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$observeChangesForNavigationFragment$3;-><init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;Landroidx/lifecycle/C;)V

    .line 53
    .line 54
    .line 55
    const/16 p0, 0x4f

    .line 56
    .line 57
    invoke-interface {v0, p0, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 58
    .line 59
    .line 60
    :cond_2
    return-void
.end method

.method public final onBackPressed()Z
    .locals 2

    .line 1
    new-instance v0, LO4/u;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, p0, v1}, LO4/u;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->o0(Loi/a;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->j:Landroidx/lifecycle/d0;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 21
    .line 22
    invoke-virtual {p1, v1, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->init(Lcom/apple/android/music/viewmodel/b;Lcom/apple/android/music/viewmodel/c;)Lcom/apple/android/music/library2/LibraryViewModel;

    .line 23
    .line 24
    .line 25
    new-instance p1, Lcom/apple/android/music/common/actionsheet/b0;

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/common/actionsheet/b0;-><init>(Landroidx/fragment/app/o;I)V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->x:Lcom/apple/android/music/common/actionsheet/b0;

    .line 32
    .line 33
    new-instance p1, Lcom/apple/android/music/library2/x;

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/library2/x;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->y:Lcom/apple/android/music/library2/x;

    .line 40
    .line 41
    new-instance p1, Lcom/apple/android/music/library2/y;

    .line 42
    .line 43
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/library2/y;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->H:Lcom/apple/android/music/library2/y;

    .line 47
    .line 48
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 4

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    const-string p3, "library"

    .line 10
    .line 11
    invoke-virtual {p0, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->setPlayActivityFeatureName(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 15
    .line 16
    const v0, 0x7f0d0246

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lq8/H4;

    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-virtual {p1, p2}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p2}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-virtual {p1, p2}, Lq8/H4;->o0(Landroidx/lifecycle/H;)V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 45
    .line 46
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    const-string p2, "getParentFragmentManager(...)"

    .line 51
    .line 52
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1}, Lcom/apple/android/music/library2/LibraryViewModel;->getHeadersLiveResult()Landroidx/lifecycle/H;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    check-cast p1, Ljava/util/List;

    .line 68
    .line 69
    if-nez p1, :cond_0

    .line 70
    .line 71
    sget-object p1, Lbi/x;->a:Lbi/x;

    .line 72
    .line 73
    :cond_0
    iget-object p2, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 74
    .line 75
    const/4 p3, 0x0

    .line 76
    const-string v0, "binding"

    .line 77
    .line 78
    if-eqz p2, :cond_8

    .line 79
    .line 80
    new-instance v2, Lcom/apple/android/music/library2/H;

    .line 81
    .line 82
    invoke-direct {v2, p0, p1}, Lcom/apple/android/music/library2/H;-><init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;Ljava/util/List;)V

    .line 83
    .line 84
    .line 85
    iput-object v2, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->g:Lcom/apple/android/music/library2/H;

    .line 86
    .line 87
    iget-object p1, p2, Lq8/H4;->a0:Landroidx/viewpager2/widget/ViewPager2;

    .line 88
    .line 89
    invoke-virtual {p1, v2}, Landroidx/viewpager2/widget/ViewPager2;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 90
    .line 91
    .line 92
    new-instance p1, Lcom/google/android/material/tabs/c;

    .line 93
    .line 94
    iget-object p2, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 95
    .line 96
    if-eqz p2, :cond_7

    .line 97
    .line 98
    new-instance v2, LI3/K;

    .line 99
    .line 100
    invoke-direct {v2, p0}, LI3/K;-><init>(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    iget-object v3, p2, Lq8/H4;->b0:Lcom/google/android/material/tabs/TabLayout;

    .line 104
    .line 105
    iget-object p2, p2, Lq8/H4;->a0:Landroidx/viewpager2/widget/ViewPager2;

    .line 106
    .line 107
    invoke-direct {p1, v3, p2, v1, v2}, Lcom/google/android/material/tabs/c;-><init>(Lcom/google/android/material/tabs/TabLayout;Landroidx/viewpager2/widget/ViewPager2;ZLcom/google/android/material/tabs/c$b;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1}, Lcom/google/android/material/tabs/c;->a()V

    .line 111
    .line 112
    .line 113
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->h:Lcom/google/android/material/tabs/c;

    .line 114
    .line 115
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->e0()Lcom/apple/android/music/common/views/Loader;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-static {}, Lcom/apple/android/music/utils/f1;->g()Landroid/util/DisplayMetrics;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    iget p2, p2, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 124
    .line 125
    div-int/lit8 p2, p2, 0x2

    .line 126
    .line 127
    invoke-virtual {p1, p2}, Lcom/apple/android/music/common/views/Loader;->setLoaderSize(I)V

    .line 128
    .line 129
    .line 130
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    if-nez p1, :cond_1

    .line 135
    .line 136
    new-instance p1, LF7/n;

    .line 137
    .line 138
    const/4 p2, 0x5

    .line 139
    invoke-direct {p1, p0, p2}, LF7/n;-><init>(Ljava/lang/Object;I)V

    .line 140
    .line 141
    .line 142
    invoke-interface {p0, p1}, Lcom/apple/android/music/library2/J;->b1(Loi/a;)V

    .line 143
    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_1
    invoke-static {}, LF9/o;->t()Z

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    if-eqz p1, :cond_2

    .line 151
    .line 152
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->F()V

    .line 153
    .line 154
    .line 155
    goto :goto_0

    .line 156
    :cond_2
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->Z0()V

    .line 157
    .line 158
    .line 159
    :goto_0
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->u()V

    .line 160
    .line 161
    .line 162
    :goto_1
    sget-object p1, Lcom/apple/android/music/utils/StoreListener;->i:Landroidx/lifecycle/MutableLiveData;

    .line 163
    .line 164
    if-eqz p1, :cond_3

    .line 165
    .line 166
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 167
    .line 168
    .line 169
    move-result-object p2

    .line 170
    new-instance v1, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$setupListeners$2;

    .line 171
    .line 172
    invoke-direct {v1, p0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment$setupListeners$2;-><init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p1, p2, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 176
    .line 177
    .line 178
    :cond_3
    new-instance p1, LS/B0;

    .line 179
    .line 180
    const/4 p2, 0x4

    .line 181
    invoke-direct {p1, p0, p2}, LS/B0;-><init>(Ljava/lang/Object;I)V

    .line 182
    .line 183
    .line 184
    iget-object p2, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->T:Lcom/apple/android/music/common/B;

    .line 185
    .line 186
    invoke-virtual {p2, p1}, Lcom/apple/android/music/common/B;->b(Loi/l;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    const-string p2, "getViewLifecycleOwner(...)"

    .line 194
    .line 195
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    new-instance p2, Lcom/apple/android/music/library2/B;

    .line 203
    .line 204
    invoke-direct {p2, p0, p3}, Lcom/apple/android/music/library2/B;-><init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;Lkotlin/coroutines/Continuation;)V

    .line 205
    .line 206
    .line 207
    const/4 v1, 0x3

    .line 208
    invoke-static {p1, p3, p3, p2, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->Q:LNj/J0;

    .line 213
    .line 214
    iget-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 215
    .line 216
    if-eqz p1, :cond_6

    .line 217
    .line 218
    new-instance p2, Lcom/apple/android/music/library2/C;

    .line 219
    .line 220
    invoke-direct {p2, p0}, Lcom/apple/android/music/library2/C;-><init>(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;)V

    .line 221
    .line 222
    .line 223
    iget-object p1, p1, Lq8/H4;->b0:Lcom/google/android/material/tabs/TabLayout;

    .line 224
    .line 225
    invoke-virtual {p1, p2}, Lcom/google/android/material/tabs/TabLayout;->a(Lcom/google/android/material/tabs/TabLayout$c;)V

    .line 226
    .line 227
    .line 228
    iget-object p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 229
    .line 230
    if-eqz p1, :cond_5

    .line 231
    .line 232
    iget-object p1, p1, Lq8/H4;->b0:Lcom/google/android/material/tabs/TabLayout;

    .line 233
    .line 234
    invoke-virtual {p1}, Lcom/google/android/material/tabs/TabLayout;->getSelectedTabPosition()I

    .line 235
    .line 236
    .line 237
    move-result p1

    .line 238
    iput p1, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->U:I

    .line 239
    .line 240
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 241
    .line 242
    if-eqz p0, :cond_4

    .line 243
    .line 244
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 245
    .line 246
    const-string p1, "getRoot(...)"

    .line 247
    .line 248
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    return-object p0

    .line 252
    :cond_4
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    throw p3

    .line 256
    :cond_5
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    throw p3

    .line 260
    :cond_6
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    throw p3

    .line 264
    :cond_7
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    throw p3

    .line 268
    :cond_8
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    throw p3
.end method

.method public final onDestroyView()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-static {v0, v2, v1, v2}, Lcom/apple/android/music/library2/LibraryViewModel;->commitChangesToLibrarySections$default(Lcom/apple/android/music/library2/LibraryViewModel;Ljava/util/List;ILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->T:Lcom/apple/android/music/common/B;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/apple/android/music/common/B;->a()V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 31
    .line 32
    if-eqz v0, :cond_7

    .line 33
    .line 34
    iget-object v0, v0, Lq8/H4;->a0:Landroidx/viewpager2/widget/ViewPager2;

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Landroidx/viewpager2/widget/ViewPager2;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 37
    .line 38
    .line 39
    iput-object v2, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->g:Lcom/apple/android/music/library2/H;

    .line 40
    .line 41
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->h:Lcom/google/android/material/tabs/c;

    .line 42
    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/google/android/material/tabs/c;->b()V

    .line 46
    .line 47
    .line 48
    :cond_1
    iput-object v2, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->h:Lcom/google/android/material/tabs/c;

    .line 49
    .line 50
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->a:LNj/r0;

    .line 51
    .line 52
    const-string v1, "fragment view destroyed"

    .line 53
    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    invoke-static {v0, v1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    :cond_2
    iput-object v2, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->a:LNj/r0;

    .line 60
    .line 61
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->b:LNj/r0;

    .line 62
    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    invoke-static {v0, v1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    :cond_3
    iput-object v2, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->b:LNj/r0;

    .line 69
    .line 70
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->c:LNj/r0;

    .line 71
    .line 72
    if-eqz v0, :cond_4

    .line 73
    .line 74
    invoke-static {v0, v1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    :cond_4
    iput-object v2, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->c:LNj/r0;

    .line 78
    .line 79
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->M:LNj/J0;

    .line 80
    .line 81
    if-eqz v0, :cond_5

    .line 82
    .line 83
    new-instance v3, Ljava/util/concurrent/CancellationException;

    .line 84
    .line 85
    invoke-direct {v3, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, v3}, LNj/x0;->Q(Ljava/util/concurrent/CancellationException;)V

    .line 89
    .line 90
    .line 91
    :cond_5
    iput-object v2, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->M:LNj/J0;

    .line 92
    .line 93
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->Q:LNj/J0;

    .line 94
    .line 95
    if-eqz v0, :cond_6

    .line 96
    .line 97
    new-instance v3, Ljava/util/concurrent/CancellationException;

    .line 98
    .line 99
    invoke-direct {v3, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, v3}, LNj/x0;->Q(Ljava/util/concurrent/CancellationException;)V

    .line 103
    .line 104
    .line 105
    :cond_6
    iput-object v2, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->Q:LNj/J0;

    .line 106
    .line 107
    return-void

    .line 108
    :cond_7
    const-string p0, "binding"

    .line 109
    .line 110
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    throw v2
.end method

.method public final onHiddenChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const-string p1, "getParentFragmentManager(...)"

    .line 11
    .line 12
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 2

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LO4/D;

    .line 7
    .line 8
    const/4 v1, 0x6

    .line 9
    invoke-direct {v0, p0, v1}, LO4/D;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p0, p1, v0}, Lcom/apple/android/music/library2/J;->n0(Landroid/view/MenuItem;Loi/l;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public final onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onStop()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->S(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onSubscriptionStatusUpdateEvent(LI7/b;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LI7/b;->c()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, LI7/b;->a()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->reload()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-virtual {p1}, LI7/b;->d()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {p1}, LI7/b;->a()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return-void

    .line 36
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->reload()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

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
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->reload()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final p0()LNj/r0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->a:LNj/r0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final refreshViews()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->e:Z

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    const-string v1, "LF_NetworkEvent"

    .line 10
    .line 11
    const-string v2, "recoverLibraryFromStateError: "

    .line 12
    .line 13
    invoke-static {v1, v2, v0}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->B0()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final reload()V
    .locals 4

    .line 1
    invoke-static {}, LA/b;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, LQb/a;->a:LQb/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {}, LQb/a;->h()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->u1()V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 28
    .line 29
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 30
    .line 31
    const-string v1, "state(...)"

    .line 32
    .line 33
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->I0(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    const/4 v0, 0x1

    .line 43
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->showLoader(Z)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    const-string v2, "binding"

    .line 51
    .line 52
    if-eqz v0, :cond_4

    .line 53
    .line 54
    const-string v3, "slidingTabs"

    .line 55
    .line 56
    iget-object v0, v0, Lq8/H4;->b0:Lcom/google/android/material/tabs/TabLayout;

    .line 57
    .line 58
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    const/16 v3, 0x8

    .line 62
    .line 63
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 70
    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    iget-object v0, v0, Lq8/H4;->a0:Landroidx/viewpager2/widget/ViewPager2;

    .line 74
    .line 75
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    instance-of v0, v0, Lcom/apple/android/music/library2/V;

    .line 80
    .line 81
    if-nez v0, :cond_2

    .line 82
    .line 83
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 84
    .line 85
    if-eqz v0, :cond_1

    .line 86
    .line 87
    new-instance v1, Lcom/apple/android/music/library2/V;

    .line 88
    .line 89
    invoke-direct {v1, p0}, LA5/b;-><init>(Landroidx/fragment/app/o;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, v0, Lq8/H4;->a0:Landroidx/viewpager2/widget/ViewPager2;

    .line 93
    .line 94
    invoke-virtual {v0, v1}, Landroidx/viewpager2/widget/ViewPager2;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 95
    .line 96
    .line 97
    const/4 v0, 0x0

    .line 98
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->setToolbarCollapseViewVisible(Z)V

    .line 99
    .line 100
    .line 101
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->g0()V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    throw v1

    .line 109
    :cond_2
    return-void

    .line 110
    :cond_3
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    throw v1

    .line 114
    :cond_4
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw v1
.end method

.method public final showLoader(Z)V
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, Lq8/H4;->a0:Landroidx/viewpager2/widget/ViewPager2;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$f;->d()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-lez v0, :cond_2

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    const-string p0, "binding"

    .line 23
    .line 24
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const/4 p0, 0x0

    .line 28
    throw p0

    .line 29
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->L:LNj/J0;

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    new-instance v1, Ljava/util/concurrent/CancellationException;

    .line 34
    .line 35
    const-string v2, "Loader is explicitly dismissed; cancel the Library page content wait task."

    .line 36
    .line 37
    invoke-direct {v1, v2}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, LNj/x0;->Q(Ljava/util/concurrent/CancellationException;)V

    .line 41
    .line 42
    .line 43
    :cond_2
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final t1()Lkc/a;
    .locals 5

    .line 1
    new-instance v0, Lkc/a;

    .line 2
    .line 3
    invoke-direct {v0}, Lkc/a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicToPlaylistMode()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    invoke-interface {p0, v1, v2}, Lcom/apple/android/music/library2/J;->T(ZZ)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iput-object v1, v0, Lkc/a;->a:Ljava/lang/String;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    iput-boolean v1, v0, Lkc/a;->e:Z

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    iput-boolean v2, v0, Lkc/a;->f:Z

    .line 28
    .line 29
    sget-object v2, LQb/a;->a:LQb/a;

    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-static {}, LQb/a;->h()Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_0

    .line 39
    .line 40
    const v2, 0x7f14092e

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    iput-object v2, v0, Lkc/a;->a:Ljava/lang/String;

    .line 48
    .line 49
    const v2, 0x7f1407a4

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    iput-object v2, v0, Lkc/a;->b:Ljava/lang/String;

    .line 57
    .line 58
    iput-boolean v1, v0, Lkc/a;->c:Z

    .line 59
    .line 60
    :cond_0
    invoke-static {}, LQb/a;->h()Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    const/4 v3, 0x0

    .line 65
    if-eqz v2, :cond_3

    .line 66
    .line 67
    invoke-static {}, LF9/o;->t()Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-nez v2, :cond_1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v2}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    sget-object v4, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 83
    .line 84
    if-ne v2, v4, :cond_2

    .line 85
    .line 86
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    invoke-static {v2}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    iput v2, v0, Lkc/a;->g:I

    .line 95
    .line 96
    const v2, 0x7f1405d8

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    iput-object v2, v0, Lkc/a;->b:Ljava/lang/String;

    .line 104
    .line 105
    iput-boolean v1, v0, Lkc/a;->c:Z

    .line 106
    .line 107
    iput-boolean v3, v0, Lkc/a;->e:Z

    .line 108
    .line 109
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    const v2, 0x7f060081

    .line 114
    .line 115
    .line 116
    invoke-virtual {v1, v2}, Landroid/content/Context;->getColor(I)I

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    iput v1, v0, Lkc/a;->d:I

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-static {v2}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 128
    .line 129
    .line 130
    move-result v2

    .line 131
    iput v2, v0, Lkc/a;->g:I

    .line 132
    .line 133
    iput-boolean v1, v0, Lkc/a;->c:Z

    .line 134
    .line 135
    iput-boolean v1, v0, Lkc/a;->e:Z

    .line 136
    .line 137
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    const v2, 0x7f06042c

    .line 142
    .line 143
    .line 144
    invoke-virtual {v1, v2}, Landroid/content/Context;->getColor(I)I

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    iput v1, v0, Lkc/a;->d:I

    .line 149
    .line 150
    invoke-static {}, Lja/Y;->f()Z

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    iput-boolean v1, v0, Lkc/a;->f:Z

    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_3
    :goto_0
    iput-boolean v3, v0, Lkc/a;->c:Z

    .line 158
    .line 159
    iput-boolean v3, v0, Lkc/a;->e:Z

    .line 160
    .line 161
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicToPlaylistMode()Z

    .line 162
    .line 163
    .line 164
    return-object v0
.end method

.method public final u1()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "binding"

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    iget-object v0, v0, Lq8/H4;->a0:Landroidx/viewpager2/widget/ViewPager2;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    instance-of v0, v0, Lcom/apple/android/music/library2/V;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->f:Lq8/H4;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object v0, v0, Lq8/H4;->a0:Landroidx/viewpager2/widget/ViewPager2;

    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->g:Lcom/apple/android/music/library2/H;

    .line 25
    .line 26
    invoke-virtual {v0, p0}, Landroidx/viewpager2/widget/ViewPager2;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw v1

    .line 34
    :cond_1
    return-void

    .line 35
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw v1
.end method

.method public final y()LNj/r0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->M:LNj/J0;

    .line 2
    .line 3
    return-object p0
.end method
