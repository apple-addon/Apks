.class public Lcom/apple/android/music/library/fragments/G;
.super Lcom/apple/android/music/common/fragment/a;
.source "MusicApp"

# interfaces
.implements Ld9/h;


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final synthetic k:I


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            ">;>;"
        }
    .end annotation
.end field

.field public b:Ljava/lang/Thread;

.field public c:Ljava/util/ArrayList;

.field public d:Lf9/a;

.field public volatile e:Lcom/apple/android/music/storeapi/model/BagConfig;

.field public volatile f:Z

.field public g:Landroidx/recyclerview/widget/RecyclerView;

.field public h:Landroidx/recyclerview/widget/p;

.field public j:Lcom/apple/android/music/common/g;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/fragment/a;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/library/fragments/G;->f:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final L0(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/G;->h:Landroidx/recyclerview/widget/p;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/p;->t(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final f1(Z)Landroid/util/Pair;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Landroid/util/Pair<",
            "Ljava/util/List<",
            "Landroid/util/Pair<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            "Ljava/lang/Boolean;",
            ">;>;",
            "Ljava/util/List<",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lja/Y;->l()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/G;->e:Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/G;->e:Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 14
    .line 15
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/G;->e:Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/G;->e:Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/BagConfig;->isVideoSupported()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    iput-boolean v1, p0, Lcom/apple/android/music/library/fragments/G;->f:Z

    .line 26
    .line 27
    :cond_1
    invoke-static {p1}, Lcom/apple/android/music/library/model/LibrarySections;->getDefaultEnabledSections(Z)Ljava/util/Set;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    if-nez v0, :cond_8

    .line 32
    .line 33
    new-instance v0, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-static {}, Lcom/apple/android/music/library/model/LibrarySections;->values()[Lcom/apple/android/music/library/model/LibrarySections;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    array-length v2, v2

    .line 40
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 41
    .line 42
    .line 43
    invoke-static {}, Lcom/apple/android/music/library/model/LibrarySections;->values()[Lcom/apple/android/music/library/model/LibrarySections;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    array-length v3, v2

    .line 48
    const/4 v4, 0x0

    .line 49
    :goto_0
    const/4 v5, 0x0

    .line 50
    if-ge v4, v3, :cond_7

    .line 51
    .line 52
    aget-object v6, v2, v4

    .line 53
    .line 54
    iget-boolean v7, p0, Lcom/apple/android/music/library/fragments/G;->f:Z

    .line 55
    .line 56
    if-nez v7, :cond_2

    .line 57
    .line 58
    sget-object v7, Lcom/apple/android/music/library/model/LibrarySections;->MUSICVIDEOS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 59
    .line 60
    if-eq v6, v7, :cond_6

    .line 61
    .line 62
    sget-object v7, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 63
    .line 64
    if-ne v6, v7, :cond_2

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    if-eqz p1, :cond_3

    .line 68
    .line 69
    sget-object v7, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 70
    .line 71
    if-ne v6, v7, :cond_3

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_3
    invoke-interface {v1, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    if-eqz v7, :cond_4

    .line 79
    .line 80
    sget-object v7, Lcom/apple/android/music/library/model/LibrarySections;->MADEFORYOU:Lcom/apple/android/music/library/model/LibrarySections;

    .line 81
    .line 82
    if-ne v6, v7, :cond_5

    .line 83
    .line 84
    :cond_4
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 85
    .line 86
    :cond_5
    new-instance v7, Landroid/util/Pair;

    .line 87
    .line 88
    invoke-direct {v7, v6, v5}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    :cond_6
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_7
    new-instance p0, Landroid/util/Pair;

    .line 98
    .line 99
    invoke-direct {p0, v0, v5}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    return-object p0

    .line 103
    :cond_8
    new-instance p1, Ljava/util/ArrayList;

    .line 104
    .line 105
    invoke-static {}, Lcom/apple/android/music/library/model/LibrarySections;->values()[Lcom/apple/android/music/library/model/LibrarySections;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    array-length v1, v1

    .line 110
    invoke-direct {p1, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 111
    .line 112
    .line 113
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    :cond_9
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-eqz v2, :cond_d

    .line 122
    .line 123
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    check-cast v2, Landroid/util/Pair;

    .line 128
    .line 129
    iget-object v3, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast v3, Ljava/lang/Integer;

    .line 132
    .line 133
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    invoke-static {v3}, Lcom/apple/android/music/library/model/LibrarySections;->getItemAtPosition(I)Lcom/apple/android/music/library/model/LibrarySections;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    if-nez v3, :cond_a

    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_a
    sget-object v4, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 145
    .line 146
    if-ne v3, v4, :cond_b

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_b
    iget-boolean v4, p0, Lcom/apple/android/music/library/fragments/G;->f:Z

    .line 150
    .line 151
    if-nez v4, :cond_c

    .line 152
    .line 153
    sget-object v4, Lcom/apple/android/music/library/model/LibrarySections;->MUSICVIDEOS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 154
    .line 155
    if-eq v3, v4, :cond_9

    .line 156
    .line 157
    sget-object v4, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 158
    .line 159
    if-ne v3, v4, :cond_c

    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_c
    new-instance v4, Landroid/util/Pair;

    .line 163
    .line 164
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 165
    .line 166
    check-cast v2, Ljava/lang/Boolean;

    .line 167
    .line 168
    invoke-direct {v4, v3, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    goto :goto_2

    .line 175
    :cond_d
    new-instance p0, Landroid/util/Pair;

    .line 176
    .line 177
    invoke-direct {p0, p1, v0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    return-object p0
.end method

.method public final g1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/G;->d:Lf9/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lf9/a;->n()Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/G;->a:Ljava/util/List;

    .line 8
    .line 9
    invoke-static {v0}, Lja/Y;->y(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/G;->d:Lf9/a;

    .line 18
    .line 19
    invoke-virtual {p0}, Lf9/a;->o()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Ljava/lang/Integer;

    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    invoke-static {v1}, Lcom/apple/android/music/library/model/LibrarySections;->getItemAtPosition(I)Lcom/apple/android/music/library/model/LibrarySections;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    sget-object p0, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 54
    .line 55
    invoke-static {v0, p0}, Lja/Y;->r(Ljava/util/List;Lcom/apple/android/music/library/model/LibraryState;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    iget-object p3, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    return-object p3

    .line 6
    :cond_0
    const p3, 0x7f0d03f7

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Landroid/view/ViewGroup;

    .line 15
    .line 16
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 17
    .line 18
    const p2, 0x7f0a033b

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 26
    .line 27
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/G;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 28
    .line 29
    const/4 p1, 0x1

    .line 30
    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->setHasOptionsMenu(Z)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->setRetainInstance(Z)V

    .line 34
    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 37
    .line 38
    return-object p0
.end method

.method public final onDestroyView()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/G;->b:Ljava/lang/Thread;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/G;->b:Ljava/lang/Thread;

    .line 10
    .line 11
    :cond_0
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onDestroyView()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onPrepareOptionsMenu(Landroid/view/Menu;)V
    .locals 0

    .line 1
    invoke-interface {p1}, Landroid/view/Menu;->clear()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/fragment/a;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-static {p2}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    new-instance v0, Ljava/lang/Thread;

    .line 15
    .line 16
    new-instance v1, Lcom/apple/android/music/library/fragments/E;

    .line 17
    .line 18
    invoke-direct {v1, p0, p2, p1}, Lcom/apple/android/music/library/fragments/E;-><init>(Lcom/apple/android/music/library/fragments/G;ZLandroid/view/View;)V

    .line 19
    .line 20
    .line 21
    const-string p1, "LibraryEditSections-load"

    .line 22
    .line 23
    invoke-direct {v0, v1, p1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/G;->b:Ljava/lang/Thread;

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public final v0()V
    .locals 0

    .line 1
    return-void
.end method
