.class public final LD9/p;
.super LD9/e;
.source "MusicApp"


# instance fields
.field public final c:Ljava/lang/String;

.field public final d:I

.field public final e:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

.field public final f:I

.field public final g:Z

.field public final h:Lcom/apple/android/music/model/BaseContentItem;

.field public i:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/medialibrary/library/MediaLibrary$f;I)V
    .locals 2

    .line 1
    invoke-direct {p0}, LD9/e;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LD9/p;->g:Z

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, LD9/p;->c:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p2, p0, LD9/p;->e:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    iput p2, p0, LD9/p;->d:I

    .line 20
    .line 21
    iput-object p1, p0, LD9/p;->h:Lcom/apple/android/music/model/BaseContentItem;

    .line 22
    .line 23
    iput p3, p0, LD9/p;->f:I

    .line 24
    .line 25
    instance-of p2, p1, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 26
    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    move-object p2, p1

    .line 30
    check-cast p2, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 31
    .line 32
    invoke-virtual {p2}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackEndpointType()I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    const/4 p3, 0x2

    .line 37
    if-eq p2, p3, :cond_1

    .line 38
    .line 39
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    const/4 p3, 0x6

    .line 44
    if-ne p2, p3, :cond_2

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 47
    .line 48
    .line 49
    move-result-wide p2

    .line 50
    const-wide/16 v0, 0x0

    .line 51
    .line 52
    cmp-long p2, p2, v0

    .line 53
    .line 54
    if-lez p2, :cond_2

    .line 55
    .line 56
    :cond_1
    const/4 p2, 0x1

    .line 57
    iput-boolean p2, p0, LD9/p;->g:Z

    .line 58
    .line 59
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 60
    .line 61
    .line 62
    move-result-wide p1

    .line 63
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iput-object p1, p0, LD9/p;->c:Ljava/lang/String;

    .line 68
    .line 69
    :cond_2
    return-void
.end method


# virtual methods
.method public final e(LDh/e;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LDh/e<",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, LD9/p;->c:Ljava/lang/String;

    .line 2
    .line 3
    iget-boolean v0, p0, LD9/p;->g:Z

    .line 4
    .line 5
    iget v1, p0, LD9/p;->d:I

    .line 6
    .line 7
    iget-object v2, p0, LD9/p;->h:Lcom/apple/android/music/model/BaseContentItem;

    .line 8
    .line 9
    invoke-static {p1, v1, v0, v2}, LF9/o;->k(Ljava/lang/String;IZLcom/apple/android/music/model/BaseContentItem;)LM6/d;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, LD9/p;->e:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->e()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget-object v1, p1, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNative;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNative;->setLikeState(I)V

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {v2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 43
    .line 44
    invoke-virtual {v0, p1, v1}, Lcom/apple/android/medialibrary/library/a;->b(Ljava/util/List;Ljava/util/List;)Lzh/m;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    new-instance v0, LD9/o;

    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-direct {v0, p0, v1}, LD9/o;-><init>(Ljava/lang/Object;I)V

    .line 52
    .line 53
    .line 54
    new-instance p0, Lcom/apple/android/music/common/D0;

    .line 55
    .line 56
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {p1, v0, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final f()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, LE9/a;

    .line 2
    .line 3
    iget-object p0, p0, LD9/p;->c:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, p0}, LE9/b;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final h()Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, LD9/p;->h:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    iget v1, p0, LD9/p;->f:I

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setLikeState(I)V

    .line 12
    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    if-eq v1, v2, :cond_2

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-eq v1, v2, :cond_1

    .line 19
    .line 20
    const/4 v2, 0x3

    .line 21
    if-eq v1, v2, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v3, Lcom/apple/android/music/events/SnackBarEvent;

    .line 29
    .line 30
    sget-object v4, LW7/d$c;->SUGGEST_LESS:LW7/d$c;

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    invoke-direct {v3, v4, v5}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(LW7/d$c;I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v3}, Llh/b;->f(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    new-instance v1, Lcom/apple/android/music/common/v0;

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-direct {v1, v0, v2}, Lcom/apple/android/music/common/v0;-><init>(Ljava/lang/String;I)V

    .line 49
    .line 50
    .line 51
    sget-object v0, Lcom/apple/android/music/common/activity/F;->a:LQj/k0;

    .line 52
    .line 53
    new-instance v0, LP9/c;

    .line 54
    .line 55
    invoke-direct {v0, v1}, LP9/c;-><init>(Lcom/apple/android/music/common/v0;)V

    .line 56
    .line 57
    .line 58
    invoke-static {v0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    new-instance v3, Lcom/apple/android/music/events/SnackBarEvent;

    .line 67
    .line 68
    sget-object v4, LW7/d$c;->FAVORITE:LW7/d$c;

    .line 69
    .line 70
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    invoke-direct {v3, v4, v5}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(LW7/d$c;I)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, v3}, Llh/b;->f(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    new-instance v1, Lcom/apple/android/music/common/v0;

    .line 81
    .line 82
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-direct {v1, v0, v2}, Lcom/apple/android/music/common/v0;-><init>(Ljava/lang/String;I)V

    .line 87
    .line 88
    .line 89
    sget-object v0, Lcom/apple/android/music/common/activity/F;->a:LQj/k0;

    .line 90
    .line 91
    new-instance v0, LP9/c;

    .line 92
    .line 93
    invoke-direct {v0, v1}, LP9/c;-><init>(Lcom/apple/android/music/common/v0;)V

    .line 94
    .line 95
    .line 96
    invoke-static {v0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_2
    iget-boolean v1, p0, LD9/p;->i:Z

    .line 101
    .line 102
    if-eqz v1, :cond_3

    .line 103
    .line 104
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    new-instance v3, Lcom/apple/android/music/events/SnackBarEvent;

    .line 109
    .line 110
    sget-object v4, LW7/d$c;->UNDO_FAVORITE:LW7/d$c;

    .line 111
    .line 112
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 113
    .line 114
    .line 115
    move-result v5

    .line 116
    invoke-direct {v3, v4, v5}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(LW7/d$c;I)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v1, v3}, Llh/b;->f(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    :cond_3
    new-instance v1, Lcom/apple/android/music/common/v0;

    .line 123
    .line 124
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-direct {v1, v0, v2}, Lcom/apple/android/music/common/v0;-><init>(Ljava/lang/String;I)V

    .line 129
    .line 130
    .line 131
    sget-object v0, Lcom/apple/android/music/common/activity/F;->a:LQj/k0;

    .line 132
    .line 133
    new-instance v0, LP9/c;

    .line 134
    .line 135
    invoke-direct {v0, v1}, LP9/c;-><init>(Lcom/apple/android/music/common/v0;)V

    .line 136
    .line 137
    .line 138
    invoke-static {v0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 139
    .line 140
    .line 141
    :goto_0
    new-instance v0, Lcom/apple/android/music/medialibrary/events/ItemLoveSuccessMLEvent;

    .line 142
    .line 143
    iget-object v1, p0, LD9/p;->e:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 144
    .line 145
    iget-object p0, p0, LD9/p;->c:Ljava/lang/String;

    .line 146
    .line 147
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/medialibrary/events/ItemLoveSuccessMLEvent;-><init>(Ljava/lang/String;Lcom/apple/android/medialibrary/library/MediaLibrary$f;)V

    .line 148
    .line 149
    .line 150
    return-object v0
.end method

.method public final i()I
    .locals 0

    .line 1
    const/16 p0, 0x56

    .line 2
    .line 3
    return p0
.end method

.method public final k()I
    .locals 0

    .line 1
    const/16 p0, 0x21

    .line 2
    .line 3
    return p0
.end method
