.class public final synthetic LC2/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/f;
.implements LDh/e;
.implements LJ4/e1$c;
.implements Lcom/airbnb/epoxy/b0;
.implements LDh/h;
.implements Lcom/google/android/material/tabs/c$b;
.implements LZ3/e$d;
.implements Lcom/airbnb/epoxy/g0;
.implements Lz2/c;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC2/f;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lz2/d;ILandroid/os/Bundle;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    and-int/2addr p2, v0

    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    :try_start_0
    iget-object p2, p1, Lz2/d;->a:Lz2/d$a;

    .line 6
    .line 7
    iget-object p2, p2, Lz2/d$a;->a:Landroid/view/inputmethod/InputContentInfo;

    .line 8
    .line 9
    invoke-virtual {p2}, Landroid/view/inputmethod/InputContentInfo;->requestPermission()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    iget-object p2, p1, Lz2/d;->a:Lz2/d$a;

    .line 13
    .line 14
    iget-object p2, p2, Lz2/d$a;->a:Landroid/view/inputmethod/InputContentInfo;

    .line 15
    .line 16
    if-nez p3, :cond_0

    .line 17
    .line 18
    new-instance p3, Landroid/os/Bundle;

    .line 19
    .line 20
    invoke-direct {p3}, Landroid/os/Bundle;-><init>()V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v1, Landroid/os/Bundle;

    .line 25
    .line 26
    invoke-direct {v1, p3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 27
    .line 28
    .line 29
    move-object p3, v1

    .line 30
    :goto_0
    const-string v1, "androidx.core.view.extra.INPUT_CONTENT_INFO"

    .line 31
    .line 32
    invoke-virtual {p3, v1, p2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    new-instance p2, Landroid/content/ClipData;

    .line 36
    .line 37
    iget-object v1, p1, Lz2/d;->a:Lz2/d$a;

    .line 38
    .line 39
    iget-object v1, v1, Lz2/d$a;->a:Landroid/view/inputmethod/InputContentInfo;

    .line 40
    .line 41
    invoke-virtual {v1}, Landroid/view/inputmethod/InputContentInfo;->getDescription()Landroid/content/ClipDescription;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    new-instance v2, Landroid/content/ClipData$Item;

    .line 46
    .line 47
    iget-object p1, p1, Lz2/d;->a:Lz2/d$a;

    .line 48
    .line 49
    iget-object v3, p1, Lz2/d$a;->a:Landroid/view/inputmethod/InputContentInfo;

    .line 50
    .line 51
    invoke-virtual {v3}, Landroid/view/inputmethod/InputContentInfo;->getContentUri()Landroid/net/Uri;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-direct {v2, v3}, Landroid/content/ClipData$Item;-><init>(Landroid/net/Uri;)V

    .line 56
    .line 57
    .line 58
    invoke-direct {p2, v1, v2}, Landroid/content/ClipData;-><init>(Landroid/content/ClipDescription;Landroid/content/ClipData$Item;)V

    .line 59
    .line 60
    .line 61
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 62
    .line 63
    const/16 v2, 0x1f

    .line 64
    .line 65
    const/4 v3, 0x2

    .line 66
    if-lt v1, v2, :cond_2

    .line 67
    .line 68
    new-instance v1, Lx2/c$a;

    .line 69
    .line 70
    invoke-direct {v1, p2, v3}, Lx2/c$a;-><init>(Landroid/content/ClipData;I)V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_2
    new-instance v1, Lx2/c$c;

    .line 75
    .line 76
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object p2, v1, Lx2/c$c;->a:Landroid/content/ClipData;

    .line 80
    .line 81
    iput v3, v1, Lx2/c$c;->b:I

    .line 82
    .line 83
    :goto_1
    iget-object p1, p1, Lz2/d$a;->a:Landroid/view/inputmethod/InputContentInfo;

    .line 84
    .line 85
    invoke-virtual {p1}, Landroid/view/inputmethod/InputContentInfo;->getLinkUri()Landroid/net/Uri;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-interface {v1, p1}, Lx2/c$b;->b(Landroid/net/Uri;)V

    .line 90
    .line 91
    .line 92
    invoke-interface {v1, p3}, Lx2/c$b;->a(Landroid/os/Bundle;)V

    .line 93
    .line 94
    .line 95
    invoke-interface {v1}, Lx2/c$b;->build()Lx2/c;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    iget-object p0, p0, LC2/f;->a:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast p0, Lq/k;

    .line 102
    .line 103
    invoke-static {p0, p1}, Lx2/E;->h(Landroid/view/View;Lx2/c;)Lx2/c;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    if-nez p0, :cond_3

    .line 108
    .line 109
    return v0

    .line 110
    :catch_0
    :cond_3
    const/4 p0, 0x0

    .line 111
    return p0
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p1, Ljava/lang/Long;

    .line 2
    .line 3
    iget-object p0, p0, LC2/f;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    const-wide/16 v2, 0x0

    .line 15
    .line 16
    cmp-long v0, v0, v2

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 21
    .line 22
    .line 23
    move-result-wide v2

    .line 24
    iget-object v1, p0, LD9/e;->b:Landroid/content/Context;

    .line 25
    .line 26
    new-instance v6, LD9/n;

    .line 27
    .line 28
    invoke-direct {v6, p0}, LD9/n;-><init>(Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;)V

    .line 29
    .line 30
    .line 31
    iget-object v5, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->l:Ljava/lang/String;

    .line 32
    .line 33
    iget v4, p0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->j:I

    .line 34
    .line 35
    invoke-static/range {v1 .. v6}, Ls8/j;->b(Landroid/content/Context;JILjava/lang/String;LD9/n;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;->a()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public b(Lcom/google/android/material/tabs/TabLayout$g;I)V
    .locals 6

    .line 1
    sget v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->u0:I

    .line 2
    .line 3
    iget-object p0, p0, LC2/f;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->m0:Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->n0:Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Ljava/lang/String;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    const-string v4, "getDefault(...)"

    .line 32
    .line 33
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v3}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const-string v3, "toUpperCase(...)"

    .line 41
    .line 42
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    move-object v1, v2

    .line 47
    :goto_0
    invoke-virtual {p1, v1}, Lcom/google/android/material/tabs/TabLayout$g;->b(Ljava/lang/CharSequence;)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->g0:Landroidx/viewpager2/widget/ViewPager2;

    .line 51
    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    invoke-virtual {p1}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    move-object p1, v2

    .line 60
    :goto_1
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.ScreenSlidePagerAdapter"

    .line 61
    .line 62
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    check-cast p1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$a;

    .line 66
    .line 67
    iget-object p1, p1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$a;->n:Ljava/util/HashMap;

    .line 68
    .line 69
    if-eqz p1, :cond_2

    .line 70
    .line 71
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {p1, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    check-cast p1, Lz9/f;

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_2
    move-object p1, v2

    .line 83
    :goto_2
    new-instance v1, Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 86
    .line 87
    .line 88
    new-instance v3, Ljava/util/ArrayList;

    .line 89
    .line 90
    const/4 v4, 0x1

    .line 91
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 92
    .line 93
    .line 94
    if-eqz p1, :cond_3

    .line 95
    .line 96
    invoke-virtual {p1}, Lz9/f;->e()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    goto :goto_3

    .line 101
    :cond_3
    move-object p1, v2

    .line 102
    :goto_3
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    check-cast v0, Ljava/lang/String;

    .line 111
    .line 112
    new-instance v4, LN8/c;

    .line 113
    .line 114
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 115
    .line 116
    .line 117
    new-instance v5, Ljava/util/ArrayList;

    .line 118
    .line 119
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 120
    .line 121
    .line 122
    iput-object p1, v4, LN8/c;->a:Ljava/lang/String;

    .line 123
    .line 124
    const/4 p1, 0x0

    .line 125
    iput p1, v4, LN8/c;->b:I

    .line 126
    .line 127
    const-string v5, "filter"

    .line 128
    .line 129
    iput-object v5, v4, LN8/c;->c:Ljava/lang/String;

    .line 130
    .line 131
    iput-object v2, v4, LN8/c;->d:Ljava/lang/String;

    .line 132
    .line 133
    iput p2, v4, LN8/c;->e:I

    .line 134
    .line 135
    iput-object v1, v4, LN8/c;->f:Ljava/util/List;

    .line 136
    .line 137
    iput-object v2, v4, LN8/c;->g:Ljava/lang/Integer;

    .line 138
    .line 139
    iput-object v2, v4, LN8/c;->i:Ljava/util/Map;

    .line 140
    .line 141
    iput-object v2, v4, LN8/c;->j:Ljava/util/Map;

    .line 142
    .line 143
    iput-object v0, v4, LN8/c;->n:Ljava/lang/String;

    .line 144
    .line 145
    iput-object v2, v4, LN8/c;->o:Ljava/lang/String;

    .line 146
    .line 147
    iput-object v3, v4, LN8/c;->k:Ljava/util/List;

    .line 148
    .line 149
    iput-object v2, v4, LN8/c;->p:Ljava/lang/String;

    .line 150
    .line 151
    iput-object v2, v4, LN8/c;->q:Ljava/lang/String;

    .line 152
    .line 153
    iput-boolean p1, v4, LN8/c;->r:Z

    .line 154
    .line 155
    iput-boolean p1, v4, LN8/c;->s:Z

    .line 156
    .line 157
    iput-object v2, v4, LN8/c;->l:LN8/c$d;

    .line 158
    .line 159
    iput-object v2, v4, LN8/c;->m:Ljava/lang/String;

    .line 160
    .line 161
    iput-object v2, v4, LN8/c;->h:Ljava/lang/String;

    .line 162
    .line 163
    iput-object v2, v4, LN8/c;->t:Ljava/lang/String;

    .line 164
    .line 165
    iget-object p0, p0, LDa/a;->e0:LN8/d;

    .line 166
    .line 167
    if-eqz p0, :cond_4

    .line 168
    .line 169
    const-string p1, "filters"

    .line 170
    .line 171
    invoke-virtual {p0, v4, p1}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    :cond_4
    return-void
.end method

.method public d(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/K;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LC2/f;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->f(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/K;Lcom/airbnb/epoxy/l$a;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public e(LJ4/r;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LC2/f;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/e1;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/e1;->c:LJ4/z1;

    .line 6
    .line 7
    invoke-interface {p1, p0, p2}, LJ4/r;->t1(LJ4/q;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onFailure(Ljava/lang/Exception;)V
    .locals 4

    .line 1
    sget v0, Landroidx/credentials/playservices/HiddenActivity;->c:I

    .line 2
    .line 3
    instance-of v0, p1, Lke/b;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, LD2/a;->a:Ljava/util/Set;

    .line 8
    .line 9
    move-object v1, p1

    .line 10
    check-cast v1, Lke/b;

    .line 11
    .line 12
    iget-object v1, v1, Lke/b;->a:Lcom/google/android/gms/common/api/Status;

    .line 13
    .line 14
    iget v1, v1, Lcom/google/android/gms/common/api/Status;->a:I

    .line 15
    .line 16
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const-string v0, "GET_INTERRUPTED"

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const-string v0, "GET_NO_CREDENTIALS"

    .line 30
    .line 31
    :goto_0
    iget-object p0, p0, LC2/f;->a:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p0, Landroidx/credentials/playservices/HiddenActivity;

    .line 34
    .line 35
    iget-object v1, p0, Landroidx/credentials/playservices/HiddenActivity;->a:Landroid/os/ResultReceiver;

    .line 36
    .line 37
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    new-instance v2, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    const-string v3, "During get sign-in intent, failure response from one tap: "

    .line 43
    .line 44
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p0, v1, v0, p1}, Landroidx/credentials/playservices/HiddenActivity;->a(Landroid/os/ResultReceiver;Ljava/lang/String;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/k0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LC2/f;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/library2/LibraryEditEpoxyController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/library2/LibraryEditEpoxyController;->a(Lcom/apple/android/music/library2/LibraryEditEpoxyController;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public test(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LC2/f;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;

    .line 4
    .line 5
    check-cast p1, Lv6/c;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;->i(Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider;Lv6/c;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public timeUsToTargetTime(J)J
    .locals 8

    .line 1
    iget-object p0, p0, LC2/f;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LZ3/v;

    .line 4
    .line 5
    iget v0, p0, LZ3/v;->e:I

    .line 6
    .line 7
    int-to-long v0, v0

    .line 8
    mul-long/2addr p1, v0

    .line 9
    const-wide/32 v0, 0xf4240

    .line 10
    .line 11
    .line 12
    div-long v2, p1, v0

    .line 13
    .line 14
    iget-wide p0, p0, LZ3/v;->j:J

    .line 15
    .line 16
    const-wide/16 v0, 0x1

    .line 17
    .line 18
    sub-long v6, p0, v0

    .line 19
    .line 20
    const-wide/16 v4, 0x0

    .line 21
    .line 22
    invoke-static/range {v2 .. v7}, LC3/d0;->k(JJJ)J

    .line 23
    .line 24
    .line 25
    move-result-wide p0

    .line 26
    return-wide p0
.end method
