.class public final LI6/E;
.super LI6/V;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LI6/V<",
        "Lcom/apple/android/medialibrary/results/c;",
        ">;"
    }
.end annotation


# static fields
.field public static g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end field

.field public static h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final f:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;


# direct methods
.method public constructor <init>(Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;Lcom/apple/android/medialibrary/library/a;ILjava/util/List;Ljava/util/List;)V
    .locals 1

    .line 1
    const-string v0, "E"

    .line 2
    .line 3
    invoke-direct {p0, p3, v0, p2}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LI6/E;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 7
    .line 8
    sput-object p5, LI6/E;->g:Ljava/util/List;

    .line 9
    .line 10
    sput-object p4, LI6/E;->h:Ljava/util/List;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final u(Lzh/o;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-",
            "Lcom/apple/android/medialibrary/results/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, LI6/E;->h:Ljava/util/List;

    .line 2
    .line 3
    const-string v1, "playlistItemPersistentIdsToSaveList"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v0, :cond_7

    .line 7
    .line 8
    check-cast v0, Ljava/util/Collection;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget-object v3, p0, LI6/E;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 19
    .line 20
    sget-object v4, LI6/E;->h:Ljava/util/List;

    .line 21
    .line 22
    if-eqz v4, :cond_0

    .line 23
    .line 24
    invoke-direct {v0, v4}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;-><init>(Ljava/util/List;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const/4 v4, 0x1

    .line 32
    invoke-virtual {v1, v0, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;->setIdsToAdd(Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;Z)V

    .line 33
    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_0
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw v2

    .line 40
    :cond_1
    sget-object v0, LI6/E;->g:Ljava/util/List;

    .line 41
    .line 42
    const-string v1, "playlistItemsToSaveList"

    .line 43
    .line 44
    if-eqz v0, :cond_6

    .line 45
    .line 46
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 47
    .line 48
    .line 49
    new-instance v0, Ljava/util/ArrayList;

    .line 50
    .line 51
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 52
    .line 53
    .line 54
    sget-object v4, LI6/E;->g:Ljava/util/List;

    .line 55
    .line 56
    if-eqz v4, :cond_5

    .line 57
    .line 58
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    :cond_2
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    if-eqz v4, :cond_3

    .line 67
    .line 68
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    check-cast v4, Lcom/apple/android/music/model/CollectionItemView;

    .line 73
    .line 74
    if-eqz v4, :cond_2

    .line 75
    .line 76
    invoke-static {v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/a;->a(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    if-eqz v4, :cond_2

    .line 81
    .line 82
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_3
    new-instance v1, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtrVector;

    .line 87
    .line 88
    const/4 v4, 0x0

    .line 89
    new-array v4, v4, [Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;

    .line 90
    .line 91
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    check-cast v4, [Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;

    .line 96
    .line 97
    array-length v5, v4

    .line 98
    invoke-static {v4, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    check-cast v4, [Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;

    .line 103
    .line 104
    invoke-direct {v1, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtrVector;-><init>([Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    invoke-virtual {v4, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;->setItemsToSave(Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtrVector;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    const-string v1, "iterator(...)"

    .line 122
    .line 123
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    if-eqz v1, :cond_4

    .line 131
    .line 132
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    check-cast v1, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/LookupItem$LookupItemPtr;

    .line 137
    .line 138
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 139
    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_4
    :goto_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 143
    .line 144
    .line 145
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionNativeInstance;->save()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult$ChangeRequestResult;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 154
    .line 155
    .line 156
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    invoke-virtual {v1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    new-instance v1, Lcom/apple/android/medialibrary/results/c;

    .line 164
    .line 165
    invoke-direct {v1, v0}, Lcom/apple/android/medialibrary/results/c;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult$ChangeRequestResult;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p0, p1, v1, v2}, LD6/a;->r(Lzh/o;Ljava/lang/Object;Ljava/lang/Runnable;)V

    .line 169
    .line 170
    .line 171
    return-void

    .line 172
    :cond_5
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    throw v2

    .line 176
    :cond_6
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    throw v2

    .line 180
    :cond_7
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    throw v2
.end method
