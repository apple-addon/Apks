.class public Lcom/apple/android/music/typeadapter/FcStructureSerializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lbk/c<",
        "Lcom/apple/android/music/model/PageModule;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0016\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J!\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\'\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u000fJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\'\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u000fJ!\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0019\u0010 \u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001f\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0014\u00a2\u0006\u0004\u0008%\u0010&R\u0014\u0010(\u001a\u00020\'8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u0010)R\u001a\u0010+\u001a\u00020*8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008+\u0010,\u001a\u0004\u0008-\u0010.\u00a8\u0006/"
    }
    d2 = {
        "Lcom/apple/android/music/typeadapter/FcStructureSerializer;",
        "Lbk/c;",
        "Lcom/apple/android/music/model/PageModule;",
        "<init>",
        "()V",
        "Lgk/k;",
        "jsonDecoder",
        "Lgk/l;",
        "element",
        "readModelObject",
        "(Lgk/k;Lgk/l;)Lcom/apple/android/music/model/PageModule;",
        "Lgk/d;",
        "parent",
        "",
        "readChildrenArray",
        "(Lgk/k;Lgk/d;Lcom/apple/android/music/model/PageModule;)V",
        "module",
        "readContentArray",
        "",
        "readContentId",
        "(Lgk/l;)Ljava/lang/String;",
        "readLinksArray",
        "",
        "readLink",
        "(Lgk/k;Lgk/l;)Ljava/lang/Object;",
        "Lek/d;",
        "encoder",
        "value",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/model/PageModule;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/model/PageModule;",
        "",
        "fcKind",
        "",
        "isValidFcKind",
        "(I)Z",
        "Lcom/apple/android/music/typeadapter/ArtworkUrlSerializer;",
        "artworkSerializer",
        "Lcom/apple/android/music/typeadapter/ArtworkUrlSerializer;",
        "Ldk/e;",
        "descriptor",
        "Ldk/e;",
        "getDescriptor",
        "()Ldk/e;",
        "SV_DataModel_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final artworkSerializer:Lcom/apple/android/music/typeadapter/ArtworkUrlSerializer;

.field private final descriptor:Ldk/e;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/apple/android/music/typeadapter/ArtworkUrlSerializer;->INSTANCE:Lcom/apple/android/music/typeadapter/ArtworkUrlSerializer;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/typeadapter/FcStructureSerializer;->artworkSerializer:Lcom/apple/android/music/typeadapter/ArtworkUrlSerializer;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    new-array v0, v0, [Ldk/e;

    .line 10
    .line 11
    const-string v1, "FcStructure"

    .line 12
    .line 13
    invoke-static {v1, v0}, Ldk/h;->b(Ljava/lang/String;[Ldk/e;)Ldk/f;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/typeadapter/FcStructureSerializer;->descriptor:Ldk/e;

    .line 18
    .line 19
    return-void
.end method

.method private final readChildrenArray(Lgk/k;Lgk/d;Lcom/apple/android/music/model/PageModule;)V
    .locals 2

    .line 1
    iget-object v0, p2, Lgk/d;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    iget-object p2, p2, Lgk/d;->a:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    :cond_1
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Lgk/l;

    .line 32
    .line 33
    invoke-direct {p0, p1, v1}, Lcom/apple/android/music/typeadapter/FcStructureSerializer;->readModelObject(Lgk/k;Lgk/l;)Lcom/apple/android/music/model/PageModule;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->trimToSize()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p3, v0}, Lcom/apple/android/music/model/PageModule;->setChildren(Ljava/util/List;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method private final readContentArray(Lgk/k;Lgk/d;Lcom/apple/android/music/model/PageModule;)V
    .locals 1

    .line 1
    iget-object p1, p2, Lgk/d;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    iget-object p2, p2, Lgk/d;->a:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    :cond_1
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lgk/l;

    .line 32
    .line 33
    invoke-direct {p0, v0}, Lcom/apple/android/music/typeadapter/FcStructureSerializer;->readContentId(Lgk/l;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-nez p0, :cond_3

    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/util/ArrayList;->trimToSize()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p3, p1}, Lcom/apple/android/music/model/PageModule;->setContentIds(Ljava/util/List;)V

    .line 53
    .line 54
    .line 55
    :cond_3
    :goto_1
    return-void
.end method

.method private final readContentId(Lgk/l;)Ljava/lang/String;
    .locals 2

    .line 1
    instance-of p0, p1, Lgk/y;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    check-cast p1, Lgk/y;

    .line 7
    .line 8
    iget-object p0, p1, Lgk/y;->a:Ljava/util/Map;

    .line 9
    .line 10
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_2

    .line 23
    .line 24
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Ljava/util/Map$Entry;

    .line 29
    .line 30
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Ljava/lang/String;

    .line 35
    .line 36
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Lgk/l;

    .line 41
    .line 42
    const-string v1, "contentId"

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    instance-of v0, p1, Lgk/B;

    .line 51
    .line 52
    if-eqz v0, :cond_1

    .line 53
    .line 54
    check-cast p1, Lgk/B;

    .line 55
    .line 56
    invoke-virtual {p1}, Lgk/B;->f()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_1

    .line 61
    .line 62
    invoke-virtual {p1}, Lgk/B;->d()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0

    .line 67
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 68
    return-object p0
.end method

.method private final readLink(Lgk/k;Lgk/l;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of p0, p2, Lgk/y;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    if-nez p0, :cond_0

    .line 5
    .line 6
    goto/16 :goto_1

    .line 7
    .line 8
    :cond_0
    check-cast p2, Lgk/y;

    .line 9
    .line 10
    iget-object p0, p2, Lgk/y;->a:Ljava/util/Map;

    .line 11
    .line 12
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    move-object p2, p1

    .line 21
    move-object v0, p2

    .line 22
    move-object v1, v0

    .line 23
    move-object v2, v1

    .line 24
    move-object v3, v2

    .line 25
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-eqz v4, :cond_8

    .line 30
    .line 31
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Ljava/util/Map$Entry;

    .line 36
    .line 37
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    check-cast v5, Ljava/lang/String;

    .line 42
    .line 43
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    check-cast v4, Lgk/l;

    .line 48
    .line 49
    instance-of v6, v4, Lgk/B;

    .line 50
    .line 51
    if-eqz v6, :cond_1

    .line 52
    .line 53
    check-cast v4, Lgk/B;

    .line 54
    .line 55
    invoke-virtual {v4}, Lgk/B;->f()Z

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    if-nez v6, :cond_2

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    sparse-switch v6, :sswitch_data_0

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :sswitch_0
    const-string v6, "label"

    .line 71
    .line 72
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    if-nez v5, :cond_3

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_3
    invoke-virtual {v4}, Lgk/B;->d()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    goto :goto_0

    .line 84
    :sswitch_1
    const-string v6, "type"

    .line 85
    .line 86
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    if-nez v5, :cond_4

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_4
    invoke-virtual {v4}, Lgk/B;->d()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    goto :goto_0

    .line 98
    :sswitch_2
    const-string v6, "url"

    .line 99
    .line 100
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v5

    .line 104
    if-nez v5, :cond_5

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_5
    invoke-virtual {v4}, Lgk/B;->d()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    goto :goto_0

    .line 112
    :sswitch_3
    const-string v6, "contentId"

    .line 113
    .line 114
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v5

    .line 118
    if-nez v5, :cond_6

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_6
    invoke-virtual {v4}, Lgk/B;->d()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    goto :goto_0

    .line 126
    :sswitch_4
    const-string v6, "target"

    .line 127
    .line 128
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v5

    .line 132
    if-nez v5, :cond_7

    .line 133
    .line 134
    goto :goto_0

    .line 135
    :cond_7
    invoke-virtual {v4}, Lgk/B;->d()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    goto :goto_0

    .line 140
    :cond_8
    const-string p0, "content"

    .line 141
    .line 142
    invoke-virtual {p0, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result p0

    .line 146
    if-eqz p0, :cond_9

    .line 147
    .line 148
    return-object v1

    .line 149
    :cond_9
    if-eqz v0, :cond_b

    .line 150
    .line 151
    new-instance p0, Lcom/apple/android/music/model/Link;

    .line 152
    .line 153
    invoke-direct {p0}, Lcom/apple/android/music/model/Link;-><init>()V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p0, v2}, Lcom/apple/android/music/model/Link;->setLabel(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/Link;->setUrl(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    if-eqz v3, :cond_a

    .line 163
    .line 164
    const-string p1, "external"

    .line 165
    .line 166
    invoke-virtual {p1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result p1

    .line 170
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/Link;->setExternal(Z)V

    .line 171
    .line 172
    .line 173
    :cond_a
    return-object p0

    .line 174
    :cond_b
    :goto_1
    return-object p1

    .line 175
    :sswitch_data_0
    .sparse-switch
        -0x34818e6f -> :sswitch_4
        -0x1843fc8c -> :sswitch_3
        0x1c56f -> :sswitch_2
        0x368f3a -> :sswitch_1
        0x61f7ef4 -> :sswitch_0
    .end sparse-switch
.end method

.method private final readLinksArray(Lgk/k;Lgk/d;Lcom/apple/android/music/model/PageModule;)V
    .locals 4

    .line 1
    iget-object v0, p2, Lgk/d;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v1, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    iget-object p2, p2, Lgk/d;->a:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    :cond_1
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_3

    .line 31
    .line 32
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Lgk/l;

    .line 37
    .line 38
    invoke-direct {p0, p1, v2}, Lcom/apple/android/music/typeadapter/FcStructureSerializer;->readLink(Lgk/k;Lgk/l;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    instance-of v3, v2, Ljava/lang/String;

    .line 43
    .line 44
    if-eqz v3, :cond_2

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    instance-of v3, v2, Lcom/apple/android/music/model/Link;

    .line 51
    .line 52
    if-eqz v3, :cond_1

    .line 53
    .line 54
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_3
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    if-nez p0, :cond_4

    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/util/ArrayList;->trimToSize()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p3, v0}, Lcom/apple/android/music/model/PageModule;->setLinks(Ljava/util/List;)V

    .line 68
    .line 69
    .line 70
    :cond_4
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    if-nez p0, :cond_5

    .line 75
    .line 76
    invoke-virtual {v1}, Ljava/util/ArrayList;->trimToSize()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p3, v1}, Lcom/apple/android/music/model/PageModule;->setContentIds(Ljava/util/List;)V

    .line 80
    .line 81
    .line 82
    :cond_5
    :goto_1
    return-void
.end method

.method private final readModelObject(Lgk/k;Lgk/l;)Lcom/apple/android/music/model/PageModule;
    .locals 5

    .line 1
    instance-of v0, p2, Lgk/y;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_1

    .line 6
    .line 7
    :cond_0
    new-instance v0, Lcom/apple/android/music/model/PageModule;

    .line 8
    .line 9
    invoke-direct {v0}, Lcom/apple/android/music/model/PageModule;-><init>()V

    .line 10
    .line 11
    .line 12
    check-cast p2, Lgk/y;

    .line 13
    .line 14
    iget-object p2, p2, Lgk/y;->a:Ljava/util/Map;

    .line 15
    .line 16
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    const/4 v1, 0x1

    .line 25
    :cond_1
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_11

    .line 30
    .line 31
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Ljava/util/Map$Entry;

    .line 36
    .line 37
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Ljava/lang/String;

    .line 42
    .line 43
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, Lgk/l;

    .line 48
    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    sparse-switch v4, :sswitch_data_0

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :sswitch_0
    const-string v4, "designTag"

    .line 60
    .line 61
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-nez v3, :cond_2

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    instance-of v3, v2, Lgk/B;

    .line 69
    .line 70
    if-eqz v3, :cond_1

    .line 71
    .line 72
    check-cast v2, Lgk/B;

    .line 73
    .line 74
    invoke-virtual {v2}, Lgk/B;->f()Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-eqz v3, :cond_1

    .line 79
    .line 80
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/PageModule;->setTag(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :sswitch_1
    const-string v4, "children"

    .line 89
    .line 90
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    if-nez v3, :cond_3

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_3
    instance-of v3, v2, Lgk/d;

    .line 98
    .line 99
    if-eqz v3, :cond_1

    .line 100
    .line 101
    check-cast v2, Lgk/d;

    .line 102
    .line 103
    invoke-direct {p0, p1, v2, v0}, Lcom/apple/android/music/typeadapter/FcStructureSerializer;->readChildrenArray(Lgk/k;Lgk/d;Lcom/apple/android/music/model/PageModule;)V

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :sswitch_2
    const-string v4, "displayStyle"

    .line 108
    .line 109
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    if-nez v3, :cond_4

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_4
    instance-of v3, v2, Lgk/B;

    .line 117
    .line 118
    if-eqz v3, :cond_1

    .line 119
    .line 120
    check-cast v2, Lgk/B;

    .line 121
    .line 122
    invoke-virtual {v2}, Lgk/B;->f()Z

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    if-eqz v3, :cond_1

    .line 127
    .line 128
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/PageModule;->setViewDisplayType(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    goto :goto_0

    .line 136
    :sswitch_3
    const-string v4, "content"

    .line 137
    .line 138
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    if-nez v3, :cond_5

    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_5
    instance-of v3, v2, Lgk/d;

    .line 146
    .line 147
    if-eqz v3, :cond_1

    .line 148
    .line 149
    check-cast v2, Lgk/d;

    .line 150
    .line 151
    invoke-direct {p0, p1, v2, v0}, Lcom/apple/android/music/typeadapter/FcStructureSerializer;->readContentArray(Lgk/k;Lgk/d;Lcom/apple/android/music/model/PageModule;)V

    .line 152
    .line 153
    .line 154
    goto/16 :goto_0

    .line 155
    .line 156
    :sswitch_4
    const-string v4, "title"

    .line 157
    .line 158
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v3

    .line 162
    if-nez v3, :cond_7

    .line 163
    .line 164
    goto/16 :goto_0

    .line 165
    .line 166
    :sswitch_5
    const-string v4, "links"

    .line 167
    .line 168
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v3

    .line 172
    if-nez v3, :cond_6

    .line 173
    .line 174
    goto/16 :goto_0

    .line 175
    .line 176
    :cond_6
    instance-of v3, v2, Lgk/d;

    .line 177
    .line 178
    if-eqz v3, :cond_1

    .line 179
    .line 180
    check-cast v2, Lgk/d;

    .line 181
    .line 182
    invoke-direct {p0, p1, v2, v0}, Lcom/apple/android/music/typeadapter/FcStructureSerializer;->readLinksArray(Lgk/k;Lgk/d;Lcom/apple/android/music/model/PageModule;)V

    .line 183
    .line 184
    .line 185
    goto/16 :goto_0

    .line 186
    .line 187
    :sswitch_6
    const-string v4, "name"

    .line 188
    .line 189
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    if-nez v3, :cond_7

    .line 194
    .line 195
    goto/16 :goto_0

    .line 196
    .line 197
    :cond_7
    instance-of v3, v2, Lgk/B;

    .line 198
    .line 199
    if-eqz v3, :cond_1

    .line 200
    .line 201
    check-cast v2, Lgk/B;

    .line 202
    .line 203
    invoke-virtual {v2}, Lgk/B;->f()Z

    .line 204
    .line 205
    .line 206
    move-result v3

    .line 207
    if-eqz v3, :cond_1

    .line 208
    .line 209
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/PageModule;->setTitle(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    goto/16 :goto_0

    .line 217
    .line 218
    :sswitch_7
    const-string v4, "link"

    .line 219
    .line 220
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result v3

    .line 224
    if-nez v3, :cond_8

    .line 225
    .line 226
    goto/16 :goto_0

    .line 227
    .line 228
    :cond_8
    invoke-direct {p0, p1, v2}, Lcom/apple/android/music/typeadapter/FcStructureSerializer;->readLink(Lgk/k;Lgk/l;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    instance-of v3, v2, Ljava/lang/String;

    .line 233
    .line 234
    if-eqz v3, :cond_9

    .line 235
    .line 236
    new-instance v3, Ljava/util/ArrayList;

    .line 237
    .line 238
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    check-cast v2, Ljava/util/Collection;

    .line 243
    .line 244
    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v0, v3}, Lcom/apple/android/music/model/PageModule;->setContentIds(Ljava/util/List;)V

    .line 248
    .line 249
    .line 250
    goto/16 :goto_0

    .line 251
    .line 252
    :cond_9
    instance-of v3, v2, Lcom/apple/android/music/model/Link;

    .line 253
    .line 254
    if-eqz v3, :cond_1

    .line 255
    .line 256
    new-instance v3, Ljava/util/ArrayList;

    .line 257
    .line 258
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    check-cast v2, Ljava/util/Collection;

    .line 263
    .line 264
    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v0, v3}, Lcom/apple/android/music/model/PageModule;->setLinks(Ljava/util/List;)V

    .line 268
    .line 269
    .line 270
    goto/16 :goto_0

    .line 271
    .line 272
    :sswitch_8
    const-string v4, "Description"

    .line 273
    .line 274
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    move-result v3

    .line 278
    if-nez v3, :cond_a

    .line 279
    .line 280
    goto/16 :goto_0

    .line 281
    .line 282
    :cond_a
    instance-of v3, v2, Lgk/B;

    .line 283
    .line 284
    if-eqz v3, :cond_1

    .line 285
    .line 286
    check-cast v2, Lgk/B;

    .line 287
    .line 288
    invoke-virtual {v2}, Lgk/B;->f()Z

    .line 289
    .line 290
    .line 291
    move-result v3

    .line 292
    if-eqz v3, :cond_1

    .line 293
    .line 294
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v2

    .line 298
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/PageModule;->setDescription(Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    goto/16 :goto_0

    .line 302
    .line 303
    :sswitch_9
    const-string v4, "seeAllUrl"

    .line 304
    .line 305
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    move-result v3

    .line 309
    if-nez v3, :cond_b

    .line 310
    .line 311
    goto/16 :goto_0

    .line 312
    .line 313
    :cond_b
    instance-of v3, v2, Lgk/B;

    .line 314
    .line 315
    if-eqz v3, :cond_1

    .line 316
    .line 317
    check-cast v2, Lgk/B;

    .line 318
    .line 319
    invoke-virtual {v2}, Lgk/B;->f()Z

    .line 320
    .line 321
    .line 322
    move-result v3

    .line 323
    if-eqz v3, :cond_1

    .line 324
    .line 325
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/PageModule;->setRoomUrl(Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    goto/16 :goto_0

    .line 333
    .line 334
    :sswitch_a
    const-string v4, "artwork"

    .line 335
    .line 336
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    move-result v3

    .line 340
    if-nez v3, :cond_c

    .line 341
    .line 342
    goto/16 :goto_0

    .line 343
    .line 344
    :cond_c
    invoke-interface {p1}, Lgk/k;->g()Lgk/c;

    .line 345
    .line 346
    .line 347
    move-result-object v3

    .line 348
    iget-object v4, p0, Lcom/apple/android/music/typeadapter/FcStructureSerializer;->artworkSerializer:Lcom/apple/android/music/typeadapter/ArtworkUrlSerializer;

    .line 349
    .line 350
    invoke-virtual {v3, v4, v2}, Lgk/c;->a(Lbk/b;Lgk/l;)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v2

    .line 354
    check-cast v2, Ljava/lang/String;

    .line 355
    .line 356
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/PageModule;->setImageUrl(Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    goto/16 :goto_0

    .line 360
    .line 361
    :sswitch_b
    const-string v4, "separatorOverride"

    .line 362
    .line 363
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    move-result v3

    .line 367
    if-nez v3, :cond_d

    .line 368
    .line 369
    goto/16 :goto_0

    .line 370
    .line 371
    :cond_d
    instance-of v3, v2, Lgk/B;

    .line 372
    .line 373
    if-eqz v3, :cond_1

    .line 374
    .line 375
    check-cast v2, Lgk/B;

    .line 376
    .line 377
    invoke-virtual {v2}, Lgk/B;->f()Z

    .line 378
    .line 379
    .line 380
    move-result v3

    .line 381
    if-eqz v3, :cond_1

    .line 382
    .line 383
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v2

    .line 387
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/PageModule;->setSeparatorOverride(Ljava/lang/String;)V

    .line 388
    .line 389
    .line 390
    goto/16 :goto_0

    .line 391
    .line 392
    :sswitch_c
    const-string v4, "designBadge"

    .line 393
    .line 394
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 395
    .line 396
    .line 397
    move-result v3

    .line 398
    if-nez v3, :cond_e

    .line 399
    .line 400
    goto/16 :goto_0

    .line 401
    .line 402
    :cond_e
    instance-of v3, v2, Lgk/B;

    .line 403
    .line 404
    if-eqz v3, :cond_1

    .line 405
    .line 406
    check-cast v2, Lgk/B;

    .line 407
    .line 408
    invoke-virtual {v2}, Lgk/B;->f()Z

    .line 409
    .line 410
    .line 411
    move-result v3

    .line 412
    if-eqz v3, :cond_1

    .line 413
    .line 414
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v2

    .line 418
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/PageModule;->setBadge(Ljava/lang/String;)V

    .line 419
    .line 420
    .line 421
    goto/16 :goto_0

    .line 422
    .line 423
    :sswitch_d
    const-string v4, "fcKind"

    .line 424
    .line 425
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 426
    .line 427
    .line 428
    move-result v3

    .line 429
    if-nez v3, :cond_f

    .line 430
    .line 431
    goto/16 :goto_0

    .line 432
    .line 433
    :cond_f
    instance-of v3, v2, Lgk/B;

    .line 434
    .line 435
    if-eqz v3, :cond_1

    .line 436
    .line 437
    check-cast v2, Lgk/B;

    .line 438
    .line 439
    invoke-static {v2}, Lgk/m;->i(Lgk/B;)Ljava/lang/Integer;

    .line 440
    .line 441
    .line 442
    move-result-object v3

    .line 443
    if-eqz v3, :cond_1

    .line 444
    .line 445
    invoke-static {v2}, Lgk/m;->h(Lgk/B;)I

    .line 446
    .line 447
    .line 448
    move-result v1

    .line 449
    invoke-virtual {p0, v1}, Lcom/apple/android/music/typeadapter/FcStructureSerializer;->isValidFcKind(I)Z

    .line 450
    .line 451
    .line 452
    move-result v2

    .line 453
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/PageModule;->setKind(I)V

    .line 454
    .line 455
    .line 456
    move v1, v2

    .line 457
    goto/16 :goto_0

    .line 458
    .line 459
    :sswitch_e
    const-string v4, "adamId"

    .line 460
    .line 461
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 462
    .line 463
    .line 464
    move-result v3

    .line 465
    if-nez v3, :cond_10

    .line 466
    .line 467
    goto/16 :goto_0

    .line 468
    .line 469
    :cond_10
    instance-of v3, v2, Lgk/B;

    .line 470
    .line 471
    if-eqz v3, :cond_1

    .line 472
    .line 473
    check-cast v2, Lgk/B;

    .line 474
    .line 475
    invoke-virtual {v2}, Lgk/B;->f()Z

    .line 476
    .line 477
    .line 478
    move-result v3

    .line 479
    if-eqz v3, :cond_1

    .line 480
    .line 481
    invoke-virtual {v2}, Lgk/B;->d()Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v2

    .line 485
    invoke-virtual {v0, v2}, Lcom/apple/android/music/model/PageModule;->setId(Ljava/lang/String;)V

    .line 486
    .line 487
    .line 488
    goto/16 :goto_0

    .line 489
    .line 490
    :cond_11
    if-eqz v1, :cond_12

    .line 491
    .line 492
    return-object v0

    .line 493
    :cond_12
    :goto_1
    const/4 p0, 0x0

    .line 494
    return-object p0

    .line 495
    :sswitch_data_0
    .sparse-switch
        -0x54cb02f6 -> :sswitch_e
        -0x4c5aea0f -> :sswitch_d
        -0x3770af7b -> :sswitch_c
        -0x3210522f -> :sswitch_b
        -0x2ba0a80c -> :sswitch_a
        -0x1586bdbf -> :sswitch_9
        -0x360d424 -> :sswitch_8
        0x32affa -> :sswitch_7
        0x337a8b -> :sswitch_6
        0x6234fb9 -> :sswitch_5
        0x6942258 -> :sswitch_4
        0x38b73479 -> :sswitch_3
        0x5f9e3e0f -> :sswitch_2
        0x62ea5dff -> :sswitch_1
        0x630a44fc -> :sswitch_0
    .end sparse-switch
.end method


# virtual methods
.method public deserialize(Lek/c;)Lcom/apple/android/music/model/PageModule;
    .locals 5

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of v0, p1, Lgk/k;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Lgk/k;

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_4

    .line 3
    invoke-interface {p1}, Lgk/k;->A()Lgk/l;

    move-result-object v0

    .line 4
    instance-of v2, v0, Lgk/y;

    if-nez v2, :cond_1

    return-object v1

    .line 5
    :cond_1
    check-cast v0, Lgk/y;

    .line 6
    iget-object v0, v0, Lgk/y;->a:Ljava/util/Map;

    .line 7
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    .line 8
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lgk/l;

    .line 9
    const-string v4, "model"

    invoke-virtual {v4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    .line 10
    invoke-direct {p0, p1, v2}, Lcom/apple/android/music/typeadapter/FcStructureSerializer;->readModelObject(Lgk/k;Lgk/l;)Lcom/apple/android/music/model/PageModule;

    move-result-object v1

    goto :goto_1

    :cond_3
    return-object v1

    .line 11
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "This serializer can only be used with JSON"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public bridge synthetic deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/typeadapter/FcStructureSerializer;->deserialize(Lek/c;)Lcom/apple/android/music/model/PageModule;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptor()Ldk/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/typeadapter/FcStructureSerializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public isValidFcKind(I)Z
    .locals 0

    .line 1
    const/16 p0, 0x53

    .line 2
    .line 3
    if-eq p1, p0, :cond_0

    .line 4
    .line 5
    const/16 p0, 0x14a

    .line 6
    .line 7
    if-eq p1, p0, :cond_0

    .line 8
    .line 9
    const/16 p0, 0x14c

    .line 10
    .line 11
    if-eq p1, p0, :cond_0

    .line 12
    .line 13
    const/16 p0, 0x159

    .line 14
    .line 15
    if-eq p1, p0, :cond_0

    .line 16
    .line 17
    const/16 p0, 0x16f

    .line 18
    .line 19
    if-eq p1, p0, :cond_0

    .line 20
    .line 21
    const/16 p0, 0x187

    .line 22
    .line 23
    if-eq p1, p0, :cond_0

    .line 24
    .line 25
    const/16 p0, 0x18a

    .line 26
    .line 27
    if-eq p1, p0, :cond_0

    .line 28
    .line 29
    const/16 p0, 0x197

    .line 30
    .line 31
    if-eq p1, p0, :cond_0

    .line 32
    .line 33
    const/16 p0, 0x19a

    .line 34
    .line 35
    if-eq p1, p0, :cond_0

    .line 36
    .line 37
    const/16 p0, 0x17e

    .line 38
    .line 39
    if-eq p1, p0, :cond_0

    .line 40
    .line 41
    const/16 p0, 0x17f

    .line 42
    .line 43
    if-eq p1, p0, :cond_0

    .line 44
    .line 45
    const/16 p0, 0x191

    .line 46
    .line 47
    if-eq p1, p0, :cond_0

    .line 48
    .line 49
    const/16 p0, 0x192

    .line 50
    .line 51
    if-eq p1, p0, :cond_0

    .line 52
    .line 53
    const/16 p0, 0x194

    .line 54
    .line 55
    if-eq p1, p0, :cond_0

    .line 56
    .line 57
    const/16 p0, 0x195

    .line 58
    .line 59
    if-eq p1, p0, :cond_0

    .line 60
    .line 61
    packed-switch p1, :pswitch_data_0

    .line 62
    .line 63
    .line 64
    packed-switch p1, :pswitch_data_1

    .line 65
    .line 66
    .line 67
    packed-switch p1, :pswitch_data_2

    .line 68
    .line 69
    .line 70
    packed-switch p1, :pswitch_data_3

    .line 71
    .line 72
    .line 73
    packed-switch p1, :pswitch_data_4

    .line 74
    .line 75
    .line 76
    packed-switch p1, :pswitch_data_5

    .line 77
    .line 78
    .line 79
    const/4 p0, 0x0

    .line 80
    return p0

    .line 81
    :cond_0
    :pswitch_0
    const/4 p0, 0x1

    .line 82
    return p0

    .line 83
    :pswitch_data_0
    .packed-switch 0x13b
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    :pswitch_data_1
    .packed-switch 0x140
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    :pswitch_data_2
    .packed-switch 0x146
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    :pswitch_data_3
    .packed-switch 0x150
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    :pswitch_data_4
    .packed-switch 0x161
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 128
    .line 129
    .line 130
    .line 131
    :pswitch_data_5
    .packed-switch 0x181
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public serialize(Lek/d;Lcom/apple/android/music/model/PageModule;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of p0, p1, Lgk/p;

    if-eqz p0, :cond_0

    check-cast p1, Lgk/p;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_1

    .line 3
    new-instance p0, Lgk/y;

    sget-object p2, Lbi/y;->a:Lbi/y;

    invoke-direct {p0, p2}, Lgk/y;-><init>(Ljava/util/Map;)V

    invoke-interface {p1, p0}, Lgk/p;->E(Lgk/l;)V

    return-void

    .line 4
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "This serializer can only be used with JSON"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/apple/android/music/model/PageModule;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/typeadapter/FcStructureSerializer;->serialize(Lek/d;Lcom/apple/android/music/model/PageModule;)V

    return-void
.end method
