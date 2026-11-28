.class public final synthetic LJ6/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ6/q;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Lcom/apple/android/music/model/CollectionItemView;


# direct methods
.method public synthetic constructor <init>(LJ6/q;Ljava/util/List;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ6/k;->a:LJ6/q;

    .line 5
    .line 6
    iput-object p2, p0, LJ6/k;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, LJ6/k;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, LJ6/k;->a:LJ6/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, LJ6/k;->b:Ljava/util/List;

    .line 14
    .line 15
    check-cast v1, Ljava/lang/Iterable;

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_4

    .line 26
    .line 27
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Lcom/apple/android/music/model/CollectionItemView;

    .line 32
    .line 33
    new-instance v3, LJ6/a;

    .line 34
    .line 35
    iget-object v4, p0, LJ6/k;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 36
    .line 37
    invoke-direct {v3, v2, v4}, LJ6/a;-><init>(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    iget-object v2, v0, LJ6/q;->f:LJ6/e;

    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3}, LJ6/a;->b()Lcom/apple/android/music/model/CollectionItemView;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 53
    .line 54
    .line 55
    invoke-virtual {v3}, LJ6/a;->a()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    iget-object v5, v3, LJ6/a;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 60
    .line 61
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {v5}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    const-string v5, "storeID"

    .line 72
    .line 73
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget-object v5, v2, LJ6/e;->a:Ljava/util/HashSet;

    .line 77
    .line 78
    invoke-virtual {v5, v4}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    invoke-virtual {v5}, Ljava/util/HashSet;->size()I

    .line 82
    .line 83
    .line 84
    invoke-virtual {v3}, LJ6/a;->b()Lcom/apple/android/music/model/CollectionItemView;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    const/4 v5, 0x1

    .line 93
    if-eq v4, v5, :cond_1

    .line 94
    .line 95
    invoke-virtual {v3}, LJ6/a;->b()Lcom/apple/android/music/model/CollectionItemView;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    const/4 v5, 0x2

    .line 104
    if-ne v4, v5, :cond_0

    .line 105
    .line 106
    :cond_1
    invoke-virtual {v3}, LJ6/a;->b()Lcom/apple/android/music/model/CollectionItemView;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 111
    .line 112
    .line 113
    invoke-virtual {v3}, LJ6/a;->a()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    iget-object v5, v3, LJ6/a;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 118
    .line 119
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    invoke-interface {v5}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v3}, LJ6/a;->b()Lcom/apple/android/music/model/CollectionItemView;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    instance-of v6, v6, Lcom/apple/android/music/model/BaseContentItem;

    .line 134
    .line 135
    if-eqz v6, :cond_2

    .line 136
    .line 137
    invoke-virtual {v3}, LJ6/a;->b()Lcom/apple/android/music/model/CollectionItemView;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    check-cast v3, Lcom/apple/android/music/model/BaseContentItem;

    .line 142
    .line 143
    invoke-virtual {v3}, Lcom/apple/android/music/model/BaseContentItem;->getTrackCount()I

    .line 144
    .line 145
    .line 146
    :cond_2
    iget-object v2, v2, LJ6/e;->b:Ljava/util/LinkedHashMap;

    .line 147
    .line 148
    invoke-static {v5, v2}, Lbi/H;->q(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    check-cast v3, Ljava/util/HashMap;

    .line 153
    .line 154
    if-eqz v3, :cond_0

    .line 155
    .line 156
    invoke-interface {v3}, Ljava/util/Map;->isEmpty()Z

    .line 157
    .line 158
    .line 159
    move-result v6

    .line 160
    if-eqz v6, :cond_3

    .line 161
    .line 162
    goto/16 :goto_0

    .line 163
    .line 164
    :cond_3
    invoke-virtual {v3}, Ljava/util/HashMap;->size()I

    .line 165
    .line 166
    .line 167
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v3}, Ljava/util/HashMap;->size()I

    .line 171
    .line 172
    .line 173
    invoke-virtual {v2, v5, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    goto/16 :goto_0

    .line 177
    .line 178
    :cond_4
    invoke-virtual {v0}, LJ6/q;->e()V

    .line 179
    .line 180
    .line 181
    return-void
.end method
