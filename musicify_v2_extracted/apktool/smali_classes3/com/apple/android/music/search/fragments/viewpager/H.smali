.class public final Lcom/apple/android/music/search/fragments/viewpager/H;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment$setupViewPager$1"
    f = "SearchViewPagerFragment.kt"
    l = {
        0x6b
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;

.field public b:Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;

.field public c:I

.field public final synthetic d:Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/search/fragments/viewpager/H;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/H;->d:Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/search/fragments/viewpager/H;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/H;->d:Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/search/fragments/viewpager/H;-><init>(Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/search/fragments/viewpager/H;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/search/fragments/viewpager/H;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/H;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/search/fragments/viewpager/H;->c:I

    .line 4
    .line 5
    iget-object v3, p0, Lcom/apple/android/music/search/fragments/viewpager/H;->d:Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;

    .line 6
    .line 7
    const/4 v8, 0x1

    .line 8
    const/4 v9, 0x0

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-ne v1, v8, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/H;->b:Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/H;->a:Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;

    .line 16
    .line 17
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :try_start_1
    sget-object p1, Lja/M0;->a:Lja/M0;

    .line 33
    .line 34
    iput-object v3, p0, Lcom/apple/android/music/search/fragments/viewpager/H;->a:Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;

    .line 35
    .line 36
    iput-object v3, p0, Lcom/apple/android/music/search/fragments/viewpager/H;->b:Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;

    .line 37
    .line 38
    iput v8, p0, Lcom/apple/android/music/search/fragments/viewpager/H;->c:I

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-static {}, Lja/M0;->c()Lja/E0;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    new-instance v1, Ljava/lang/Integer;

    .line 48
    .line 49
    invoke-direct {v1, v9}, Ljava/lang/Integer;-><init>(I)V

    .line 50
    .line 51
    .line 52
    sget-object v2, Lja/M0;->e:LO2/e$a;

    .line 53
    .line 54
    invoke-virtual {p1, v2, v1, p0}, Lja/E0;->e(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 58
    if-ne p1, v0, :cond_2

    .line 59
    .line 60
    return-object v0

    .line 61
    :cond_2
    move-object p0, v3

    .line 62
    move-object v0, p0

    .line 63
    :goto_0
    :try_start_2
    check-cast p1, Ljava/lang/Number;

    .line 64
    .line 65
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 66
    .line 67
    .line 68
    move-result p0
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 69
    goto :goto_1

    .line 70
    :catch_0
    move-object p0, v3

    .line 71
    :catch_1
    sget p1, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->k0:I

    .line 72
    .line 73
    move-object v0, p0

    .line 74
    move p0, v9

    .line 75
    :goto_1
    iput p0, v0, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->i0:I

    .line 76
    .line 77
    invoke-virtual {v3}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    if-nez p0, :cond_3

    .line 82
    .line 83
    iput v8, v3, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->i0:I

    .line 84
    .line 85
    :cond_3
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    if-eqz p0, :cond_4

    .line 90
    .line 91
    const-string p1, "intent_key_fragments_to_pop"

    .line 92
    .line 93
    invoke-virtual {p0, p1, v9}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 94
    .line 95
    .line 96
    move-result p0

    .line 97
    move v7, p0

    .line 98
    goto :goto_2

    .line 99
    :cond_4
    move v7, v9

    .line 100
    :goto_2
    new-instance v2, Lcom/apple/android/music/search/a;

    .line 101
    .line 102
    invoke-virtual {v3}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    iget v5, v3, LDa/a;->a0:I

    .line 107
    .line 108
    iget v6, v3, LDa/a;->b0:I

    .line 109
    .line 110
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/search/a;-><init>(Landroidx/fragment/app/o;ZIII)V

    .line 111
    .line 112
    .line 113
    iput-object v2, v3, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->g0:Lcom/apple/android/music/search/a;

    .line 114
    .line 115
    iget-object p0, v3, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 116
    .line 117
    const/4 p1, 0x0

    .line 118
    if-eqz p0, :cond_5

    .line 119
    .line 120
    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    goto :goto_3

    .line 125
    :cond_5
    move-object v0, p1

    .line 126
    :goto_3
    iget-object v1, v3, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->g0:Lcom/apple/android/music/search/a;

    .line 127
    .line 128
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    iget-object p0, v3, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 138
    .line 139
    if-eqz p0, :cond_6

    .line 140
    .line 141
    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    :cond_6
    if-nez p1, :cond_9

    .line 146
    .line 147
    iget-object p0, v3, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->g0:Lcom/apple/android/music/search/a;

    .line 148
    .line 149
    if-eqz p0, :cond_9

    .line 150
    .line 151
    iget-object p1, v3, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 152
    .line 153
    if-eqz p1, :cond_7

    .line 154
    .line 155
    invoke-virtual {p1, p0}, Landroidx/viewpager2/widget/ViewPager2;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 156
    .line 157
    .line 158
    :cond_7
    iget-object p0, v3, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 159
    .line 160
    if-eqz p0, :cond_8

    .line 161
    .line 162
    iget p1, v3, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->i0:I

    .line 163
    .line 164
    invoke-virtual {p0, p1, v9}, Landroidx/viewpager2/widget/ViewPager2;->d(IZ)V

    .line 165
    .line 166
    .line 167
    :cond_8
    iget-object p0, v3, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 168
    .line 169
    if-eqz p0, :cond_9

    .line 170
    .line 171
    invoke-virtual {p0, v9}, Landroidx/viewpager2/widget/ViewPager2;->setOrientation(I)V

    .line 172
    .line 173
    .line 174
    :cond_9
    iget-object p0, v3, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->h0:Lcom/google/android/material/tabs/TabLayout;

    .line 175
    .line 176
    if-eqz p0, :cond_a

    .line 177
    .line 178
    iget-object p1, v3, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 179
    .line 180
    if-eqz p1, :cond_a

    .line 181
    .line 182
    new-instance v0, Lcom/google/android/material/tabs/c;

    .line 183
    .line 184
    new-instance v1, LJ4/Z;

    .line 185
    .line 186
    const/4 v2, 0x7

    .line 187
    invoke-direct {v1, v3, v2}, LJ4/Z;-><init>(Ljava/lang/Object;I)V

    .line 188
    .line 189
    .line 190
    invoke-direct {v0, p0, p1, v8, v1}, Lcom/google/android/material/tabs/c;-><init>(Lcom/google/android/material/tabs/TabLayout;Landroidx/viewpager2/widget/ViewPager2;ZLcom/google/android/material/tabs/c$b;)V

    .line 191
    .line 192
    .line 193
    iput-object v0, v3, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->j0:Lcom/google/android/material/tabs/c;

    .line 194
    .line 195
    :cond_a
    iget-object p0, v3, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->j0:Lcom/google/android/material/tabs/c;

    .line 196
    .line 197
    if-eqz p0, :cond_b

    .line 198
    .line 199
    invoke-virtual {p0}, Lcom/google/android/material/tabs/c;->a()V

    .line 200
    .line 201
    .line 202
    :cond_b
    iget-object p0, v3, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 203
    .line 204
    if-eqz p0, :cond_c

    .line 205
    .line 206
    invoke-virtual {p0, v9}, Landroidx/viewpager2/widget/ViewPager2;->setUserInputEnabled(Z)V

    .line 207
    .line 208
    .line 209
    :cond_c
    iget-object p0, v3, Lcom/apple/android/music/search/fragments/viewpager/SearchViewPagerFragment;->f0:Landroidx/viewpager2/widget/ViewPager2;

    .line 210
    .line 211
    if-eqz p0, :cond_d

    .line 212
    .line 213
    invoke-virtual {p0, v8}, Landroidx/viewpager2/widget/ViewPager2;->setOffscreenPageLimit(I)V

    .line 214
    .line 215
    .line 216
    :cond_d
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 217
    .line 218
    return-object p0

    .line 219
    :catch_2
    move-exception v0

    .line 220
    move-object p0, v0

    .line 221
    throw p0
.end method
