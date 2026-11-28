.class public final Lcom/apple/android/music/collection/mediaapi/fragment/f2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LDh/g;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/f2;->a:Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    check-cast p1, Lcom/apple/android/music/search/f$a;

    .line 3
    .line 4
    const-string v1, "searchQueryEvent"

    .line 5
    .line 6
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->x:Ljava/util/HashMap;

    .line 10
    .line 11
    iget-object p1, p1, Lcom/apple/android/music/search/f$a;->a:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    sub-int/2addr v1, v0

    .line 21
    const/4 v2, 0x0

    .line 22
    move v3, v2

    .line 23
    move v4, v3

    .line 24
    :goto_0
    if-gt v3, v1, :cond_5

    .line 25
    .line 26
    if-nez v4, :cond_0

    .line 27
    .line 28
    move v5, v3

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    move v5, v1

    .line 31
    :goto_1
    invoke-virtual {p1, v5}, Ljava/lang/String;->charAt(I)C

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    const/16 v6, 0x20

    .line 36
    .line 37
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->h(II)I

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-gtz v5, :cond_1

    .line 42
    .line 43
    move v5, v0

    .line 44
    goto :goto_2

    .line 45
    :cond_1
    move v5, v2

    .line 46
    :goto_2
    if-nez v4, :cond_3

    .line 47
    .line 48
    if-nez v5, :cond_2

    .line 49
    .line 50
    move v4, v0

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    add-int/2addr v3, v0

    .line 53
    goto :goto_0

    .line 54
    :cond_3
    if-nez v5, :cond_4

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_4
    add-int/lit8 v1, v1, -0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_5
    :goto_3
    add-int/2addr v1, v0

    .line 61
    invoke-virtual {p1, v3, v1}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/f2;->a:Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;

    .line 74
    .line 75
    if-eqz v1, :cond_7

    .line 76
    .line 77
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->f:Ljava/lang/String;

    .line 78
    .line 79
    if-eqz v1, :cond_7

    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-lez v1, :cond_7

    .line 86
    .line 87
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    if-eqz v1, :cond_6

    .line 92
    .line 93
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->s1()Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    const/4 v2, 0x0

    .line 98
    invoke-static {v1, v2, v0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getRecentAndUserPlaylistFromLibrary$default(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Ljava/lang/String;ILjava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    goto :goto_4

    .line 102
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->d:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 103
    .line 104
    if-eqz v0, :cond_7

    .line 105
    .line 106
    invoke-virtual {v0}, Landroidx/appcompat/widget/SearchView;->clearFocus()V

    .line 107
    .line 108
    .line 109
    :cond_7
    :goto_4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->f:Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->s1()Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getRecentAndUserPlaylistFromLibrary(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    sget-object p0, LKh/i;->a:LKh/i;

    .line 119
    .line 120
    return-object p0
.end method
