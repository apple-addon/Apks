.class public final LF9/o;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF9/o$b;
    }
.end annotation


# static fields
.field public static a:LF9/o$a;


# direct methods
.method public static a(Lcom/apple/android/music/model/BaseContentItem;Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-static {p0}, LF9/o;->s(Lcom/apple/android/music/model/BaseContentItem;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    if-eqz p1, :cond_3

    .line 9
    .line 10
    if-eqz p0, :cond_3

    .line 11
    .line 12
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_3

    .line 17
    .line 18
    invoke-static {}, Lja/L0;->d()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_3

    .line 23
    .line 24
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->isExplicitAgeVerificationRequired()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    const-string v1, "korea"

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getExplicitBadgeTreatment()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    instance-of v0, p1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 49
    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    new-instance v0, Ljava/util/HashMap;

    .line 53
    .line 54
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 55
    .line 56
    .line 57
    const-string v1, "adamId"

    .line 58
    .line 59
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {v0, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-object p0, p1

    .line 67
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 68
    .line 69
    new-instance v1, Lcom/apple/android/music/utils/K0;

    .line 70
    .line 71
    const-string v2, "korAgeVerificationUrl"

    .line 72
    .line 73
    invoke-direct {v1, v2}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-static {p1}, Lcom/apple/android/music/player/L0;->o(Landroid/content/Context;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iput-object p1, v1, Lcom/apple/android/music/utils/K0;->c:Ljava/lang/String;

    .line 81
    .line 82
    const-string p1, ""

    .line 83
    .line 84
    iput-object p1, v1, Lcom/apple/android/music/utils/K0;->b:Ljava/lang/String;

    .line 85
    .line 86
    iput-object v0, v1, Lcom/apple/android/music/utils/K0;->d:Ljava/util/HashMap;

    .line 87
    .line 88
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/activity/BaseActivity;->q0(Lcom/apple/android/music/utils/K0;)V

    .line 89
    .line 90
    .line 91
    :cond_1
    :goto_0
    return-void

    .line 92
    :cond_2
    sget-object p0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 93
    .line 94
    sget-object v0, Lcom/apple/android/music/utils/i$b;->ADD:Lcom/apple/android/music/utils/i$b;

    .line 95
    .line 96
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    invoke-static {p1, v0}, Lcom/apple/android/music/utils/i;->D(Landroid/content/Context;Lcom/apple/android/music/utils/i$b;)V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :cond_3
    new-instance p1, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;

    .line 104
    .line 105
    invoke-direct {p1, p0}, Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction;-><init>(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 106
    .line 107
    .line 108
    const/4 p0, 0x1

    .line 109
    iput-boolean p0, p1, LD9/q;->e:Z

    .line 110
    .line 111
    invoke-virtual {p1}, LD9/e;->d()V

    .line 112
    .line 113
    .line 114
    return-void
.end method

.method public static b(Lcom/apple/android/music/model/PlaylistCollectionItem;LB6/k;)V
    .locals 2

    .line 1
    iget-wide v0, p1, LB6/k;->a:J

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, LB6/k;->b:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setDescription(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-boolean v0, p1, LB6/k;->k:Z

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setInLibrary(Z)V

    .line 14
    .line 15
    .line 16
    iget v0, p1, LB6/k;->j:I

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setLikeState(I)V

    .line 19
    .line 20
    .line 21
    iget-boolean v0, p1, LB6/k;->h:Z

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BaseContentItem;->setEditable(Z)V

    .line 24
    .line 25
    .line 26
    iget-boolean v0, p1, LB6/k;->f:Z

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setOwner(Z)V

    .line 29
    .line 30
    .line 31
    iget-boolean v0, p1, LB6/k;->d:Z

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setSmart(Z)V

    .line 34
    .line 35
    .line 36
    iget-boolean v0, p1, LB6/k;->c:Z

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setIsSmartGenius(Z)V

    .line 39
    .line 40
    .line 41
    iget-wide v0, p1, LB6/k;->e:J

    .line 42
    .line 43
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setParentPersistentId(J)V

    .line 44
    .line 45
    .line 46
    iget-boolean v0, p1, LB6/k;->l:Z

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setHasCloudArtwork(Z)V

    .line 49
    .line 50
    .line 51
    iget-boolean v0, p1, LB6/k;->i:Z

    .line 52
    .line 53
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setShareable(Z)V

    .line 54
    .line 55
    .line 56
    iget-boolean p1, p1, LB6/k;->g:Z

    .line 57
    .line 58
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->setSubscribed(Z)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public static c(LF9/a;)LM6/d;
    .locals 6

    .line 1
    iget v0, p0, LF9/a;->b:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-lez v0, :cond_1

    .line 5
    .line 6
    const-wide/16 v2, 0x0

    .line 7
    .line 8
    iget-wide v4, p0, LF9/a;->d:J

    .line 9
    .line 10
    cmp-long p0, v4, v2

    .line 11
    .line 12
    if-lez p0, :cond_1

    .line 13
    .line 14
    if-lez v0, :cond_1

    .line 15
    .line 16
    const/4 p0, 0x7

    .line 17
    if-eq v0, p0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeComposer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 21
    .line 22
    sget-object v0, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 23
    .line 24
    new-instance v1, LM6/d;

    .line 25
    .line 26
    invoke-direct {v1, p0, v0, v4, v5}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    return-object v1
.end method

.method public static d(ILjava/lang/String;Z)Lzh/m;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, p0, p2, v0}, LF9/o;->k(Ljava/lang/String;IZLcom/apple/android/music/model/BaseContentItem;)LM6/d;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    invoke-static {}, LF9/o;->t()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    new-instance p0, Ljava/lang/Throwable;

    .line 13
    .line 14
    const-string p1, "MediaLibraryUtil : getBaseContentItemFromML: MediaLibrary is null"

    .line 15
    .line 16
    invoke-direct {p0, p1}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 29
    .line 30
    invoke-virtual {p1, p0, v0}, Lcom/apple/android/medialibrary/library/a;->C(LM6/d;LN6/g;)Lzh/m;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    new-instance p1, LF9/i;

    .line 35
    .line 36
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p1}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method public static e()LDh/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LDh/e<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LF9/o;->a:LF9/o$a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LF9/o$a;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, LF9/o;->a:LF9/o$a;

    .line 11
    .line 12
    :cond_0
    sget-object v0, LF9/o;->a:LF9/o$a;

    .line 13
    .line 14
    return-object v0
.end method

.method public static f(IJZ)Lzh/m;
    .locals 3

    .line 1
    invoke-static {}, LF9/o;->t()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-static {p0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const/4 p2, 0x1

    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-static {p1, p0, p2, v0}, LF9/o;->k(Ljava/lang/String;IZLcom/apple/android/music/model/BaseContentItem;)LM6/d;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    new-instance v0, LN6/f$a;

    .line 28
    .line 29
    invoke-direct {v0}, LN6/f$a;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-boolean p2, v0, LN6/f$a;->n:Z

    .line 33
    .line 34
    if-eqz p3, :cond_1

    .line 35
    .line 36
    sget-object p3, LN6/g$a;->Downloaded:LN6/g$a;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    sget-object p3, LN6/g$a;->None:LN6/g$a;

    .line 40
    .line 41
    :goto_0
    iput-object p3, v0, LN6/h$a;->c:LN6/g$a;

    .line 42
    .line 43
    invoke-static {}, Lja/L0;->d()Z

    .line 44
    .line 45
    .line 46
    move-result p3

    .line 47
    if-nez p3, :cond_3

    .line 48
    .line 49
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    if-eqz p3, :cond_2

    .line 54
    .line 55
    invoke-virtual {p3}, Lcom/apple/android/music/storeapi/model/BagConfig;->isExplicitAgeVerificationRequired()Z

    .line 56
    .line 57
    .line 58
    move-result p3

    .line 59
    if-eqz p3, :cond_2

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_2
    new-instance p3, LN6/d;

    .line 63
    .line 64
    invoke-direct {p3}, LN6/d;-><init>()V

    .line 65
    .line 66
    .line 67
    iget-object v2, p3, LN6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;

    .line 68
    .line 69
    invoke-virtual {v2, p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;->setRestrictExplicitLyrics(Z)V

    .line 70
    .line 71
    .line 72
    iput-object p3, v0, LN6/h$a;->e:LN6/d;

    .line 73
    .line 74
    :cond_3
    :goto_1
    new-instance p3, LC3/k;

    .line 75
    .line 76
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 77
    .line 78
    .line 79
    const/4 v2, 0x3

    .line 80
    if-eq p0, v2, :cond_6

    .line 81
    .line 82
    const/4 v2, 0x5

    .line 83
    if-ne p0, v2, :cond_4

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_4
    const/4 v2, 0x4

    .line 87
    if-ne p0, v2, :cond_5

    .line 88
    .line 89
    iput-boolean v1, v0, LN6/h$a;->f:Z

    .line 90
    .line 91
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    new-instance p2, LN6/f;

    .line 96
    .line 97
    invoke-direct {p2, v0}, LN6/f;-><init>(LN6/f$a;)V

    .line 98
    .line 99
    .line 100
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 101
    .line 102
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/medialibrary/library/a;->e(LM6/d;LN6/g;)Lzh/m;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    invoke-virtual {p0, p3}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    return-object p0

    .line 111
    :cond_5
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    invoke-static {p0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    return-object p0

    .line 120
    :cond_6
    :goto_2
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    new-instance p2, LN6/f;

    .line 125
    .line 126
    invoke-direct {p2, v0}, LN6/f;-><init>(LN6/f$a;)V

    .line 127
    .line 128
    .line 129
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 130
    .line 131
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/medialibrary/library/a;->d(LM6/d;LN6/g;)Lzh/m;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    invoke-virtual {p0, p3}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    return-object p0
.end method

.method public static g(ILjava/lang/String;)Lzh/m;
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, p0, v0, v1}, LF9/o;->k(Ljava/lang/String;IZLcom/apple/android/music/model/BaseContentItem;)LM6/d;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {}, LF9/o;->t()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance p0, Ljava/lang/Throwable;

    .line 14
    .line 15
    const-string p1, "MediaLibraryUtil : getTracksFromML: MediaLibrary is null"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/16 v2, 0x1a

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    if-eq p0, v2, :cond_3

    .line 33
    .line 34
    const/16 v2, 0x1b

    .line 35
    .line 36
    if-eq p0, v2, :cond_2

    .line 37
    .line 38
    const/16 v2, 0x1e

    .line 39
    .line 40
    if-eq p0, v2, :cond_2

    .line 41
    .line 42
    const/16 v2, 0x21

    .line 43
    .line 44
    if-eq p0, v2, :cond_1

    .line 45
    .line 46
    const/16 v2, 0x24

    .line 47
    .line 48
    if-eq p0, v2, :cond_2

    .line 49
    .line 50
    packed-switch p0, :pswitch_data_0

    .line 51
    .line 52
    .line 53
    new-instance p0, Lcom/apple/android/mediaservices/utils/b;

    .line 54
    .line 55
    invoke-direct {p0, v1}, Lcom/apple/android/mediaservices/utils/b;-><init>(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-static {p0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0

    .line 63
    :pswitch_0
    new-instance p0, LN6/f$a;

    .line 64
    .line 65
    invoke-direct {p0}, LN6/f$a;-><init>()V

    .line 66
    .line 67
    .line 68
    sget-object v1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 69
    .line 70
    invoke-virtual {p0, v1}, LN6/f$a;->c(LN6/g$c;)V

    .line 71
    .line 72
    .line 73
    iput-boolean v3, p0, LN6/h$a;->f:Z

    .line 74
    .line 75
    new-instance v1, LN6/f;

    .line 76
    .line 77
    invoke-direct {v1, p0}, LN6/f;-><init>(LN6/f$a;)V

    .line 78
    .line 79
    .line 80
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 81
    .line 82
    invoke-virtual {v0, p1, v1}, Lcom/apple/android/medialibrary/library/a;->e(LM6/d;LN6/g;)Lzh/m;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    new-instance p1, LF9/h;

    .line 87
    .line 88
    const/4 v0, 0x0

    .line 89
    invoke-direct {p1, v0}, LF9/h;-><init>(I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, p1}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0

    .line 97
    :cond_1
    :pswitch_1
    new-instance p0, LN6/f$a;

    .line 98
    .line 99
    invoke-direct {p0}, LN6/f$a;-><init>()V

    .line 100
    .line 101
    .line 102
    iput-boolean v3, p0, LN6/h$a;->f:Z

    .line 103
    .line 104
    sget-object v1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 105
    .line 106
    invoke-virtual {p0, v1}, LN6/f$a;->c(LN6/g$c;)V

    .line 107
    .line 108
    .line 109
    sget-object v1, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 110
    .line 111
    invoke-virtual {p0, v1}, LN6/f$a;->b(LN6/g$c;)V

    .line 112
    .line 113
    .line 114
    sget-object v1, LN6/g$c;->MediaTypeTVShow:LN6/g$c;

    .line 115
    .line 116
    invoke-virtual {p0, v1}, LN6/f$a;->b(LN6/g$c;)V

    .line 117
    .line 118
    .line 119
    new-instance v1, LN6/f;

    .line 120
    .line 121
    invoke-direct {v1, p0}, LN6/f;-><init>(LN6/f$a;)V

    .line 122
    .line 123
    .line 124
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 125
    .line 126
    invoke-virtual {v0, p1, v1}, Lcom/apple/android/medialibrary/library/a;->k(LM6/d;LN6/g;)Lzh/m;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    new-instance p1, LF9/g;

    .line 131
    .line 132
    const/4 v0, 0x0

    .line 133
    invoke-direct {p1, v0}, LF9/g;-><init>(I)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0, p1}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    return-object p0

    .line 141
    :cond_2
    :pswitch_2
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 142
    .line 143
    invoke-virtual {v0, p1, v1}, Lcom/apple/android/medialibrary/library/a;->C(LM6/d;LN6/g;)Lzh/m;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    new-instance p1, LF9/e;

    .line 148
    .line 149
    const/4 v0, 0x0

    .line 150
    invoke-direct {p1, v0}, LF9/e;-><init>(I)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p0, p1}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    return-object p0

    .line 158
    :cond_3
    :pswitch_3
    new-instance p0, LN6/f$a;

    .line 159
    .line 160
    invoke-direct {p0}, LN6/f$a;-><init>()V

    .line 161
    .line 162
    .line 163
    iput-boolean v3, p0, LN6/h$a;->f:Z

    .line 164
    .line 165
    sget-object v1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 166
    .line 167
    invoke-virtual {p0, v1}, LN6/f$a;->c(LN6/g$c;)V

    .line 168
    .line 169
    .line 170
    sget-object v1, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 171
    .line 172
    invoke-virtual {p0, v1}, LN6/f$a;->b(LN6/g$c;)V

    .line 173
    .line 174
    .line 175
    sget-object v1, LN6/g$c;->MediaTypeTVShow:LN6/g$c;

    .line 176
    .line 177
    invoke-virtual {p0, v1}, LN6/f$a;->b(LN6/g$c;)V

    .line 178
    .line 179
    .line 180
    new-instance v1, LN6/f;

    .line 181
    .line 182
    invoke-direct {v1, p0}, LN6/f;-><init>(LN6/f$a;)V

    .line 183
    .line 184
    .line 185
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 186
    .line 187
    invoke-virtual {v0, p1, v1}, Lcom/apple/android/medialibrary/library/a;->d(LM6/d;LN6/g;)Lzh/m;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    new-instance p1, LF9/f;

    .line 192
    .line 193
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p0, p1}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 197
    .line 198
    .line 199
    move-result-object p0

    .line 200
    return-object p0

    .line 201
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2
        :pswitch_2
        :pswitch_3
        :pswitch_0
        :pswitch_3
        :pswitch_1
    .end packed-switch
.end method

.method public static h(IJ)LM6/d;
    .locals 0

    .line 1
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p0, p1}, LF9/o;->i(ILjava/lang/String;)LM6/d;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static i(ILjava/lang/String;)LM6/d;
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    move p0, v0

    .line 5
    :cond_0
    if-eq p0, v0, :cond_4

    .line 6
    .line 7
    const/4 v0, 0x2

    .line 8
    if-eq p0, v0, :cond_4

    .line 9
    .line 10
    const/4 v0, 0x4

    .line 11
    if-eq p0, v0, :cond_1

    .line 12
    .line 13
    const/16 v0, 0xe

    .line 14
    .line 15
    if-eq p0, v0, :cond_5

    .line 16
    .line 17
    const/16 v0, 0x1b

    .line 18
    .line 19
    if-eq p0, v0, :cond_4

    .line 20
    .line 21
    const/16 v0, 0x1e

    .line 22
    .line 23
    if-eq p0, v0, :cond_4

    .line 24
    .line 25
    const/16 v0, 0x24

    .line 26
    .line 27
    if-eq p0, v0, :cond_4

    .line 28
    .line 29
    const/16 v0, 0x2a

    .line 30
    .line 31
    if-eq p0, v0, :cond_5

    .line 32
    .line 33
    invoke-static {p0}, LF9/o;->w(I)Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    :try_start_0
    sget-object v0, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 38
    .line 39
    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 40
    .line 41
    .line 42
    move-result-wide v1

    .line 43
    new-instance p1, LM6/d;

    .line 44
    .line 45
    invoke-direct {p1, p0, v0, v1, v2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    .line 48
    return-object p1

    .line 49
    :cond_1
    if-eqz p1, :cond_2

    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    if-nez p0, :cond_2

    .line 56
    .line 57
    const-string p0, "pl."

    .line 58
    .line 59
    invoke-virtual {p1, p0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-eqz p0, :cond_2

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    if-eqz p1, :cond_3

    .line 67
    .line 68
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    if-nez p0, :cond_3

    .line 73
    .line 74
    const-string p0, "p."

    .line 75
    .line 76
    invoke-virtual {p1, p0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    if-eqz p0, :cond_3

    .line 81
    .line 82
    :goto_0
    sget-object p0, LM6/d$b;->ID_TYPE_STORE_CLOUD_ID:LM6/d$b;

    .line 83
    .line 84
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 85
    .line 86
    new-instance v1, LM6/d;

    .line 87
    .line 88
    invoke-direct {v1, v0, p0, p1}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    return-object v1

    .line 92
    :cond_3
    sget-object p0, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 93
    .line 94
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 95
    .line 96
    invoke-static {p1}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 101
    .line 102
    .line 103
    move-result-wide v1

    .line 104
    new-instance p1, LM6/d;

    .line 105
    .line 106
    invoke-direct {p1, v0, p0, v1, v2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 107
    .line 108
    .line 109
    return-object p1

    .line 110
    :cond_4
    :try_start_1
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 111
    .line 112
    sget-object v0, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 113
    .line 114
    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 115
    .line 116
    .line 117
    move-result-wide v1

    .line 118
    new-instance p1, LM6/d;

    .line 119
    .line 120
    invoke-direct {p1, p0, v0, v1, v2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    .line 121
    .line 122
    .line 123
    return-object p1

    .line 124
    :catch_0
    :cond_5
    const/4 p0, 0x0

    .line 125
    return-object p0
.end method

.method public static j(Lcom/apple/android/music/model/CollectionItemView;)LM6/d;
    .locals 4

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmp-long v0, v0, v2

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    const/4 v2, 0x1

    .line 25
    invoke-static {v0, p0, v2, v1}, LF9/o;->k(Ljava/lang/String;IZLcom/apple/android/music/model/BaseContentItem;)LM6/d;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    const/4 v2, 0x0

    .line 39
    invoke-static {v0, p0, v2, v1}, LF9/o;->k(Ljava/lang/String;IZLcom/apple/android/music/model/BaseContentItem;)LM6/d;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method public static k(Ljava/lang/String;IZLcom/apple/android/music/model/BaseContentItem;)LM6/d;
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    move p1, v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eq p1, v0, :cond_a

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-eq p1, v0, :cond_a

    .line 10
    .line 11
    const/4 v0, 0x4

    .line 12
    if-eq p1, v0, :cond_3

    .line 13
    .line 14
    const/16 p3, 0x1b

    .line 15
    .line 16
    if-eq p1, p3, :cond_a

    .line 17
    .line 18
    const/16 p3, 0x1e

    .line 19
    .line 20
    if-eq p1, p3, :cond_a

    .line 21
    .line 22
    const/16 p3, 0x24

    .line 23
    .line 24
    if-eq p1, p3, :cond_a

    .line 25
    .line 26
    invoke-static {p1}, Lcom/apple/android/music/data/storeplatform/ContentTypeToMediaLibraryEntityType;->mapContentTypeToEntityType(I)Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    sget-object p3, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeUnknown:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 31
    .line 32
    if-ne p1, p3, :cond_1

    .line 33
    .line 34
    goto/16 :goto_3

    .line 35
    .line 36
    :cond_1
    if-nez p2, :cond_2

    .line 37
    .line 38
    :try_start_0
    sget-object p2, LM6/d$b;->ID_TYPE_STORE_ID:LM6/d$b;

    .line 39
    .line 40
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 41
    .line 42
    .line 43
    move-result-wide v2

    .line 44
    new-instance p0, LM6/d;

    .line 45
    .line 46
    invoke-direct {p0, p1, p2, v2, v3}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 47
    .line 48
    .line 49
    return-object p0

    .line 50
    :cond_2
    sget-object p2, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 51
    .line 52
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 53
    .line 54
    .line 55
    move-result-wide v2

    .line 56
    new-instance p0, LM6/d;

    .line 57
    .line 58
    invoke-direct {p0, p1, p2, v2, v3}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_1

    .line 59
    .line 60
    .line 61
    return-object p0

    .line 62
    :cond_3
    if-nez p0, :cond_5

    .line 63
    .line 64
    new-instance p1, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    const-string v0, "Getting item info with id null "

    .line 67
    .line 68
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    if-eqz p3, :cond_4

    .line 72
    .line 73
    invoke-virtual {p3}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    goto :goto_0

    .line 78
    :cond_4
    const-string v0, ""

    .line 79
    .line 80
    :goto_0
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-static {p1}, Ldc/c;->b(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    :cond_5
    if-eqz p2, :cond_6

    .line 91
    .line 92
    sget-object p1, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 93
    .line 94
    sget-object p2, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 95
    .line 96
    invoke-static {p0}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 101
    .line 102
    .line 103
    move-result-wide v0

    .line 104
    new-instance p0, LM6/d;

    .line 105
    .line 106
    invoke-direct {p0, p2, p1, v0, v1}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 107
    .line 108
    .line 109
    return-object p0

    .line 110
    :cond_6
    if-eqz p0, :cond_7

    .line 111
    .line 112
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    if-nez p1, :cond_7

    .line 117
    .line 118
    const-string p1, "pl."

    .line 119
    .line 120
    invoke-virtual {p0, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    if-eqz p1, :cond_7

    .line 125
    .line 126
    sget-object p1, LM6/d$b;->ID_TYPE_STORE_CLOUD_ID:LM6/d$b;

    .line 127
    .line 128
    sget-object p2, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 129
    .line 130
    new-instance p3, LM6/d;

    .line 131
    .line 132
    invoke-direct {p3, p2, p1, p0}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    return-object p3

    .line 136
    :cond_7
    if-eqz p0, :cond_8

    .line 137
    .line 138
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    if-nez p1, :cond_8

    .line 143
    .line 144
    invoke-static {p0}, Landroid/text/TextUtils;->isDigitsOnly(Ljava/lang/CharSequence;)Z

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    if-eqz p1, :cond_8

    .line 149
    .line 150
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 151
    .line 152
    .line 153
    move-result-wide p0

    .line 154
    new-instance p2, LM6/d;

    .line 155
    .line 156
    sget-object p3, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 157
    .line 158
    sget-object v0, LM6/d$b;->ID_TYPE_SAGA_ID:LM6/d$b;

    .line 159
    .line 160
    invoke-direct {p2, p3, v0, p0, p1}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 161
    .line 162
    .line 163
    return-object p2

    .line 164
    :cond_8
    :try_start_1
    sget-object p1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 165
    .line 166
    sget-object p2, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 167
    .line 168
    if-eqz p3, :cond_9

    .line 169
    .line 170
    invoke-virtual {p3}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 171
    .line 172
    .line 173
    move-result-wide v2

    .line 174
    goto :goto_1

    .line 175
    :catch_0
    move-exception p0

    .line 176
    goto :goto_2

    .line 177
    :cond_9
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 178
    .line 179
    .line 180
    move-result-wide v2

    .line 181
    :goto_1
    new-instance p0, LM6/d;

    .line 182
    .line 183
    invoke-direct {p0, p1, p2, v2, v3}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    .line 184
    .line 185
    .line 186
    return-object p0

    .line 187
    :goto_2
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    return-object v1

    .line 191
    :cond_a
    if-nez p2, :cond_b

    .line 192
    .line 193
    :try_start_2
    sget-object p1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 194
    .line 195
    sget-object p2, LM6/d$b;->ID_TYPE_SUBSCRIPTION_STORE_ID:LM6/d$b;

    .line 196
    .line 197
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 198
    .line 199
    .line 200
    move-result-wide v2

    .line 201
    new-instance p0, LM6/d;

    .line 202
    .line 203
    invoke-direct {p0, p1, p2, v2, v3}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 204
    .line 205
    .line 206
    return-object p0

    .line 207
    :cond_b
    sget-object p1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 208
    .line 209
    sget-object p2, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 210
    .line 211
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 212
    .line 213
    .line 214
    move-result-wide v2

    .line 215
    new-instance p0, LM6/d;

    .line 216
    .line 217
    invoke-direct {p0, p1, p2, v2, v3}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_1

    .line 218
    .line 219
    .line 220
    return-object p0

    .line 221
    :catch_1
    :goto_3
    return-object v1
.end method

.method public static l(Lzh/k;Lzh/k;)LKh/o;
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/medialibrary/library/a;->F:LXh/c;

    .line 2
    .line 3
    new-instance v1, LF9/p;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LF9/p;-><init>(Lzh/k;Lzh/k;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    new-instance p0, LKh/o;

    .line 12
    .line 13
    invoke-direct {p0, v0, v1}, LKh/o;-><init>(Lzh/i;LDh/g;)V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public static m(ILjava/lang/String;)Lzh/m;
    .locals 3

    .line 1
    invoke-static {}, LF9/o;->t()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-wide/16 p0, 0x0

    .line 8
    .line 9
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const/4 v1, 0x0

    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-static {p1, p0, v1, v2}, LF9/o;->k(Ljava/lang/String;IZLcom/apple/android/music/model/BaseContentItem;)LM6/d;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 29
    .line 30
    invoke-virtual {v0, p0, v2}, Lcom/apple/android/medialibrary/library/a;->C(LM6/d;LN6/g;)Lzh/m;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    new-instance p1, LF9/d;

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    invoke-direct {p1, v0}, LF9/d;-><init>(I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p1}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method public static n(Lcom/apple/android/music/model/BaseContentItem;)Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/BaseContentItem;",
            ")",
            "Lzh/m<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    cmp-long v2, v2, v0

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-static {p0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_0
    invoke-static {}, LF9/o;->t()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-nez v2, :cond_1

    .line 31
    .line 32
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-static {p0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :cond_1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {p0}, LF9/o;->j(Lcom/apple/android/music/model/CollectionItemView;)LM6/d;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    invoke-virtual {v0, p0, v1}, Lcom/apple/android/medialibrary/library/a;->C(LM6/d;LN6/g;)Lzh/m;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    new-instance v0, LF9/b;

    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    invoke-direct {v0, v1}, LF9/b;-><init>(I)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v0}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0
.end method

.method public static o(Ljava/util/Collection;)Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;)",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LN6/i$a;

    .line 7
    .line 8
    invoke-direct {v1}, LN6/i$a;-><init>()V

    .line 9
    .line 10
    .line 11
    sget-object v2, LN6/i$b;->USER_CREATED_PLAYLISTS:LN6/i$b;

    .line 12
    .line 13
    invoke-virtual {v1, v2}, LN6/i$a;->b(LN6/i$b;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Ljava/lang/String;

    .line 31
    .line 32
    sget-object v3, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 33
    .line 34
    invoke-static {v3, v2}, LM6/d;->b(Lcom/apple/android/medialibrary/library/MediaLibrary$e;Ljava/lang/String;)LM6/d;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v0, v2}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {v1}, LN6/i$a;->a()LN6/g;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 51
    .line 52
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/medialibrary/library/a;->D(Ljava/util/List;LN6/g;)Lzh/m;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method

.method public static p(ILjava/lang/Object;Z)Lzh/m;
    .locals 3

    .line 1
    instance-of v0, p1, Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {p0, p1}, LF9/o;->m(ILjava/lang/String;)Lzh/m;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance v0, LF9/l;

    .line 12
    .line 13
    invoke-direct {v0, p0, p2}, LF9/l;-><init>(IZ)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lzh/m;->f(LDh/g;)LMh/i;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_0
    check-cast p1, Ljava/lang/Long;

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 24
    .line 25
    .line 26
    move-result-wide v0

    .line 27
    const/4 p1, 0x3

    .line 28
    if-eq p0, p1, :cond_1

    .line 29
    .line 30
    const/4 p1, 0x4

    .line 31
    if-eq p0, p1, :cond_1

    .line 32
    .line 33
    const/4 p1, 0x5

    .line 34
    if-eq p0, p1, :cond_1

    .line 35
    .line 36
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 37
    .line 38
    invoke-static {p0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_1
    const/4 p1, 0x1

    .line 44
    invoke-static {p0, v0, v1, p1}, LF9/o;->f(IJZ)Lzh/m;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {p1, v2}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    const/4 v2, 0x0

    .line 57
    invoke-static {p0, v0, v1, v2}, LF9/o;->f(IJZ)Lzh/m;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {p0, v0}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    new-instance v0, LF9/m;

    .line 70
    .line 71
    invoke-direct {v0, p2}, LF9/m;-><init>(Z)V

    .line 72
    .line 73
    .line 74
    invoke-static {p0, p1, v0}, Lzh/m;->m(Lzh/m;Lzh/m;LDh/c;)Lzh/m;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0
.end method

.method public static q(I)Z
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    if-eq p0, v0, :cond_1

    .line 3
    .line 4
    const/4 v0, 0x4

    .line 5
    if-eq p0, v0, :cond_1

    .line 6
    .line 7
    const/16 v0, 0x1a

    .line 8
    .line 9
    if-eq p0, v0, :cond_1

    .line 10
    .line 11
    const/4 v0, 0x5

    .line 12
    if-ne p0, v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 18
    return p0
.end method

.method public static r(I)Z
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-static {p0}, LF9/o;->u(I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p0, v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x4

    .line 13
    if-eq p0, v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x6

    .line 16
    if-eq p0, v0, :cond_0

    .line 17
    .line 18
    const/16 v0, 0x21

    .line 19
    .line 20
    if-eq p0, v0, :cond_0

    .line 21
    .line 22
    const/16 v0, 0x1a

    .line 23
    .line 24
    if-eq p0, v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x7

    .line 27
    if-eq p0, v0, :cond_0

    .line 28
    .line 29
    const/16 v0, 0x8

    .line 30
    .line 31
    if-eq p0, v0, :cond_0

    .line 32
    .line 33
    const/4 v0, 0x5

    .line 34
    if-ne p0, v0, :cond_1

    .line 35
    .line 36
    :cond_0
    const/4 p0, 0x1

    .line 37
    return p0

    .line 38
    :cond_1
    const/4 p0, 0x0

    .line 39
    return p0
.end method

.method public static s(Lcom/apple/android/music/model/BaseContentItem;)Z
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-static {}, LA/b;->g()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, LQb/a;->a:LQb/a;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-static {}, LQb/a;->h()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    invoke-static {p0}, LF9/o;->r(I)Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-eqz p0, :cond_0

    .line 29
    .line 30
    const/4 p0, 0x1

    .line 31
    return p0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    return p0
.end method

.method public static t()Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 24
    .line 25
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 26
    .line 27
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 28
    .line 29
    if-eq v0, v1, :cond_0

    .line 30
    .line 31
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 36
    .line 37
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 38
    .line 39
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->RESET_SYNC_IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 40
    .line 41
    if-eq v0, v1, :cond_0

    .line 42
    .line 43
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->f0()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-nez v0, :cond_0

    .line 54
    .line 55
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 60
    .line 61
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->E()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_1

    .line 66
    .line 67
    :cond_0
    const/4 v0, 0x1

    .line 68
    return v0

    .line 69
    :cond_1
    const/4 v0, 0x0

    .line 70
    return v0
.end method

.method public static u(I)Z
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_1

    .line 3
    .line 4
    const/4 v1, 0x2

    .line 5
    if-eq p0, v1, :cond_1

    .line 6
    .line 7
    const/16 v1, 0x1b

    .line 8
    .line 9
    if-eq p0, v1, :cond_1

    .line 10
    .line 11
    const/16 v1, 0x1f

    .line 12
    .line 13
    if-eq p0, v1, :cond_1

    .line 14
    .line 15
    const/16 v1, 0x1e

    .line 16
    .line 17
    if-eq p0, v1, :cond_1

    .line 18
    .line 19
    const/16 v1, 0x24

    .line 20
    .line 21
    if-ne p0, v1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return p0

    .line 26
    :cond_1
    :goto_0
    return v0
.end method

.method public static v(Lcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/medialibrary/library/MediaLibrary$f;IZ)V
    .locals 1

    .line 1
    invoke-static {p0}, LF9/o;->s(Lcom/apple/android/music/model/BaseContentItem;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, LD9/p;

    .line 9
    .line 10
    invoke-direct {v0, p0, p1, p2}, LD9/p;-><init>(Lcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/medialibrary/library/MediaLibrary$f;I)V

    .line 11
    .line 12
    .line 13
    iput-boolean p3, v0, LD9/p;->i:Z

    .line 14
    .line 15
    invoke-virtual {v0}, LD9/e;->d()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static final w(I)Lcom/apple/android/medialibrary/library/MediaLibrary$e;
    .locals 1

    .line 1
    const/16 v0, 0x1a

    .line 2
    .line 3
    if-eq p0, v0, :cond_2

    .line 4
    .line 5
    const/16 v0, 0x1b

    .line 6
    .line 7
    if-eq p0, v0, :cond_1

    .line 8
    .line 9
    const/16 v0, 0x1e

    .line 10
    .line 11
    if-eq p0, v0, :cond_1

    .line 12
    .line 13
    const/16 v0, 0x21

    .line 14
    .line 15
    if-eq p0, v0, :cond_0

    .line 16
    .line 17
    const/16 v0, 0x24

    .line 18
    .line 19
    if-eq p0, v0, :cond_1

    .line 20
    .line 21
    packed-switch p0, :pswitch_data_0

    .line 22
    .line 23
    .line 24
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 25
    .line 26
    return-object p0

    .line 27
    :pswitch_0
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeGenre:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 28
    .line 29
    return-object p0

    .line 30
    :pswitch_1
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeComposer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 31
    .line 32
    return-object p0

    .line 33
    :pswitch_2
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbumArtist:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_3
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 37
    .line 38
    return-object p0

    .line 39
    :cond_0
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeArtist:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_1
    :pswitch_4
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 43
    .line 44
    return-object p0

    .line 45
    :cond_2
    :pswitch_5
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbum:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 46
    .line 47
    return-object p0

    .line 48
    nop

    .line 49
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_4
        :pswitch_5
        :pswitch_3
        :pswitch_5
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static x(Lcom/apple/android/music/model/BaseContentItem;)Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/BaseContentItem;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/mediaservices/utils/b<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, LF9/o;->t()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    invoke-static {p0}, LF9/o;->s(Lcom/apple/android/music/model/BaseContentItem;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-static {p0}, LF9/o;->j(Lcom/apple/android/music/model/CollectionItemView;)LM6/d;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    new-instance p0, Lcom/apple/android/mediaservices/utils/b;

    .line 22
    .line 23
    invoke-direct {p0, v1}, Lcom/apple/android/mediaservices/utils/b;-><init>(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 36
    .line 37
    invoke-virtual {v0, p0, v1}, Lcom/apple/android/medialibrary/library/a;->C(LM6/d;LN6/g;)Lzh/m;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    new-instance v0, LF9/c;

    .line 42
    .line 43
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v0}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_2
    :goto_0
    new-instance p0, Lcom/apple/android/mediaservices/utils/b;

    .line 52
    .line 53
    invoke-direct {p0, v1}, Lcom/apple/android/mediaservices/utils/b;-><init>(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-static {p0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0
.end method

.method public static y(Landroid/content/Context;Lcom/apple/android/music/model/BaseContentItem;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {p1}, LF9/o;->s(Lcom/apple/android/music/model/BaseContentItem;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    new-instance v0, LD9/c;

    .line 12
    .line 13
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {v0, v1, p1}, LD9/c;-><init>(Ljava/lang/ref/WeakReference;Lcom/apple/android/music/model/BaseContentItem;)V

    .line 19
    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    iput-boolean p0, v0, LD9/q;->c:Z

    .line 23
    .line 24
    iput-object p2, v0, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;->g:Ljava/lang/String;

    .line 25
    .line 26
    const/4 p0, -0x1

    .line 27
    iput p0, v0, LD9/q;->f:I

    .line 28
    .line 29
    invoke-virtual {v0}, LD9/c;->d()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public static z(Lcom/apple/android/music/model/BaseContentItem;Z)V
    .locals 9

    .line 1
    sget-object v5, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeUnknown:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, LF9/o;->r(I)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance v0, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v6, -0x1

    .line 19
    const-wide/16 v7, -0x1

    .line 20
    .line 21
    move-object v1, p0

    .line 22
    move v4, p1

    .line 23
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction;-><init>(Lcom/apple/android/music/model/BaseContentItem;ZZZLcom/apple/android/medialibrary/library/MediaLibrary$e;IJ)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, LD9/e;->d()V

    .line 27
    .line 28
    .line 29
    return-void
.end method
