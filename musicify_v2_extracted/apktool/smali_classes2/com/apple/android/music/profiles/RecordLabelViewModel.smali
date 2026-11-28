.class public final Lcom/apple/android/music/profiles/RecordLabelViewModel;
.super Lcom/apple/android/music/profiles/GenericProfileViewModel;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0014\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0014\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001e\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/apple/android/music/profiles/RecordLabelViewModel;",
        "Lcom/apple/android/music/profiles/GenericProfileViewModel;",
        "Lcom/apple/android/music/viewmodel/a;",
        "activityLevelAttributesReaderInterface",
        "playerLevelAttributesReaderInterface",
        "Lcom/apple/android/music/library2/LibraryViewModel;",
        "libraryViewModel",
        "Lcom/apple/android/music/viewmodel/c;",
        "notifyActivityOfChanges",
        "<init>",
        "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V",
        "Lcom/apple/android/music/profiles/GenericProfileViewModel$a;",
        "requestProfileType",
        "",
        "getPageResponse",
        "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "entity",
        "Lcom/apple/android/music/profiles/d0;",
        "createProfileHeaderData",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/profiles/d0;",
        "",
        "Lcom/apple/android/music/profiles/o0;",
        "extractShelves",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;",
        "",
        "getPlayActivityFeatureName",
        "()Ljava/lang/String;",
        "LNj/r0;",
        "job",
        "LNj/r0;",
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
.field public static final $stable:I = 0x8


# instance fields
.field private job:LNj/r0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V
    .locals 1

    .line 1
    const-string v0, "activityLevelAttributesReaderInterface"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "playerLevelAttributesReaderInterface"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "notifyActivityOfChanges"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/profiles/GenericProfileViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public createProfileHeaderData(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/profiles/d0;
    .locals 13

    .line 1
    const-string v0, "entity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->BANNER_UBER:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x2

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-static {p1, v0, v1, v2, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtwork$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    move-object v8, v2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v8, v3

    .line 24
    :goto_0
    const/4 v2, 0x1

    .line 25
    if-eqz v8, :cond_1

    .line 26
    .line 27
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-nez v4, :cond_2

    .line 32
    .line 33
    :cond_1
    move v1, v2

    .line 34
    :cond_2
    xor-int/lit8 v10, v1, 0x1

    .line 35
    .line 36
    new-instance v4, Lcom/apple/android/music/profiles/d0;

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    if-eqz v1, :cond_3

    .line 47
    .line 48
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    move-object v6, v1

    .line 53
    goto :goto_1

    .line 54
    :cond_3
    move-object v6, v3

    .line 55
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-eqz p1, :cond_4

    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDescription()Lcom/apple/android/music/mediaapi/models/internals/Description;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-eqz p1, :cond_4

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Description;->getStandard()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    move-object v7, p1

    .line 72
    goto :goto_2

    .line 73
    :cond_4
    move-object v7, v3

    .line 74
    :goto_2
    if-eqz v0, :cond_5

    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getBgColor()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    :cond_5
    move-object v9, v3

    .line 81
    invoke-virtual {p0, v0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->isHeroImageDark(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)Z

    .line 82
    .line 83
    .line 84
    move-result v12

    .line 85
    const/4 v11, 0x0

    .line 86
    invoke-direct/range {v4 .. v12}, Lcom/apple/android/music/profiles/d0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)V

    .line 87
    .line 88
    .line 89
    return-object v4
.end method

.method public extractShelves(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/profiles/o0;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p0, "entity"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getViews()Lcom/apple/android/music/mediaapi/models/internals/Views;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Views;->getOrder()[Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    invoke-static {p0}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    if-eqz p0, :cond_1

    .line 34
    .line 35
    invoke-interface {p0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    if-eqz p0, :cond_1

    .line 40
    .line 41
    check-cast p0, Ljava/lang/Iterable;

    .line 42
    .line 43
    invoke-static {p0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 49
    .line 50
    :goto_0
    check-cast p0, Ljava/lang/Iterable;

    .line 51
    .line 52
    new-instance v0, Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    :cond_2
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_a

    .line 66
    .line 67
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    move-object v3, v1

    .line 72
    check-cast v3, Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    const/4 v2, 0x0

    .line 79
    if-eqz v1, :cond_3

    .line 80
    .line 81
    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_3
    move-object v1, v2

    .line 89
    :goto_2
    if-eqz v1, :cond_4

    .line 90
    .line 91
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    if-eqz v4, :cond_4

    .line 96
    .line 97
    invoke-static {v4}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    move-object v5, v4

    .line 102
    goto :goto_3

    .line 103
    :cond_4
    move-object v5, v2

    .line 104
    :goto_3
    move-object v4, v5

    .line 105
    check-cast v4, Ljava/util/Collection;

    .line 106
    .line 107
    if-eqz v4, :cond_9

    .line 108
    .line 109
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    if-eqz v4, :cond_5

    .line 114
    .line 115
    goto :goto_6

    .line 116
    :cond_5
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    const-string v6, "latest-releases"

    .line 121
    .line 122
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v7

    .line 126
    if-eqz v7, :cond_6

    .line 127
    .line 128
    sget-object v7, LW8/c;->a:LW8/c;

    .line 129
    .line 130
    goto :goto_4

    .line 131
    :cond_6
    sget-object v7, LW8/c;->b:LW8/c;

    .line 132
    .line 133
    :goto_4
    invoke-static {v3, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v6

    .line 137
    if-eqz v6, :cond_7

    .line 138
    .line 139
    const/4 v6, 0x3

    .line 140
    goto :goto_5

    .line 141
    :cond_7
    const/4 v6, 0x2

    .line 142
    :goto_5
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 143
    .line 144
    .line 145
    move-result-object v8

    .line 146
    if-eqz v8, :cond_8

    .line 147
    .line 148
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDisplayStyle()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    :cond_8
    const-string v8, "expanded"

    .line 153
    .line 154
    invoke-static {v2, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v10

    .line 158
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v8

    .line 162
    invoke-static {v1}, Lcom/apple/android/music/utils/q0;->a(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Ljava/lang/Integer;

    .line 163
    .line 164
    .line 165
    move-result-object v9

    .line 166
    new-instance v2, Lcom/apple/android/music/profiles/o0;

    .line 167
    .line 168
    const/16 v11, 0x36a0

    .line 169
    .line 170
    move-object v12, v7

    .line 171
    move v7, v6

    .line 172
    move-object v6, v12

    .line 173
    invoke-direct/range {v2 .. v11}, Lcom/apple/android/music/profiles/o0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;LW8/c;ILjava/lang/String;Ljava/lang/Integer;ZI)V

    .line 174
    .line 175
    .line 176
    :cond_9
    :goto_6
    if-eqz v2, :cond_2

    .line 177
    .line 178
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    goto :goto_1

    .line 182
    :cond_a
    return-object v0
.end method

.method public getPageResponse(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V
    .locals 5

    .line 1
    const-string v0, "requestProfileType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/profiles/RecordLabelViewModel;->job:LNj/r0;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v1}, LNj/r0;->isActive()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v3, 0x1

    .line 23
    if-ne v1, v3, :cond_1

    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/profiles/RecordLabelViewModel;->job:LNj/r0;

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    invoke-interface {v1, v2}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 37
    .line 38
    sget-object v3, LXj/b;->b:LXj/b;

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getGenericProfileErrorHandler()LNj/D;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v3, v4}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    new-instance v4, Lcom/apple/android/music/profiles/RecordLabelViewModel$a;

    .line 49
    .line 50
    invoke-direct {v4, v0, p0, p1, v2}, Lcom/apple/android/music/profiles/RecordLabelViewModel$a;-><init>(Ljava/lang/String;Lcom/apple/android/music/profiles/RecordLabelViewModel;Lcom/apple/android/music/profiles/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)V

    .line 51
    .line 52
    .line 53
    const/4 p1, 0x2

    .line 54
    invoke-static {v1, v3, v2, v4, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iput-object p1, p0, Lcom/apple/android/music/profiles/RecordLabelViewModel;->job:LNj/r0;

    .line 59
    .line 60
    return-void
.end method

.method public getPlayActivityFeatureName()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "label_page"

    .line 2
    .line 3
    return-object p0
.end method
