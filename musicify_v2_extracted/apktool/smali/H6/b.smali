.class public final synthetic LH6/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;
.implements LG6/k;
.implements LZ3/r;
.implements Lcom/airbnb/epoxy/i0;
.implements LDh/g;
.implements Lcom/airbnb/epoxy/g0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LH6/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LH6/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LH6/b;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    const-string v0, "it"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LH6/b;->b:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lkotlin/jvm/internal/F;

    .line 14
    .line 15
    iput-object p1, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 16
    .line 17
    iget-object p0, p0, LH6/b;->c:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p0, Ljava/util/concurrent/Semaphore;

    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/util/concurrent/Semaphore;->release()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, Lv6/a;

    .line 2
    .line 3
    iget-object v0, p0, LH6/b;->c:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Ljava/util/HashMap;

    .line 6
    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    iget-object v1, p1, Lv6/a;->a:Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v1}, Ljava/util/Set;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    iget-object p0, p0, LH6/b;->b:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p0, Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, LM6/d;

    .line 40
    .line 41
    invoke-virtual {p1, v1}, Lv6/a;->a(LM6/d;)Ljava/util/Vector;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v2}, Ljava/util/Vector;->isEmpty()Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-nez v3, :cond_0

    .line 50
    .line 51
    iget-object v1, v1, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 52
    .line 53
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNative;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNative;->itemID()J

    .line 58
    .line 59
    .line 60
    move-result-wide v3

    .line 61
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    return-object v0
.end method

.method public b(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 2

    .line 1
    iget-object v0, p0, LH6/b;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LI6/u;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    iget-boolean v1, v0, LI6/u;->i:Z

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    iput-object p1, v0, LI6/u;->j:Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    invoke-virtual {v0, p1}, LI6/u;->v(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, v0, LI6/V;->d:LAh/b;

    .line 28
    .line 29
    invoke-interface {v0}, LAh/b;->e()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_4

    .line 34
    .line 35
    iget-object p1, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->b:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 36
    .line 37
    iget-object p0, p0, LH6/b;->c:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p0, Lzh/o;

    .line 40
    .line 41
    invoke-interface {p0, p1}, Lzh/o;->onSuccess(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_2
    iget p0, p1, Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;->a:I

    .line 46
    .line 47
    const/16 v1, 0x64

    .line 48
    .line 49
    if-le p0, v1, :cond_5

    .line 50
    .line 51
    instance-of p0, p1, Ly6/a;

    .line 52
    .line 53
    if-eqz p0, :cond_3

    .line 54
    .line 55
    check-cast p1, Ly6/a;

    .line 56
    .line 57
    new-instance p0, Lcom/apple/android/medialibrary/utils/DeorphaningException;

    .line 58
    .line 59
    invoke-virtual {p1}, Ly6/a;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-direct {p0, v0}, Lcom/apple/android/medialibrary/utils/DeorphaningException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1}, Ly6/a;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_3
    const/4 p0, 0x0

    .line 71
    :goto_0
    if-eqz p0, :cond_4

    .line 72
    .line 73
    invoke-virtual {p0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    if-eqz p1, :cond_4

    .line 81
    .line 82
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p1, p0}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    :cond_4
    :goto_1
    return-void

    .line 90
    :cond_5
    const/4 v1, 0x1

    .line 91
    if-eq p0, v1, :cond_9

    .line 92
    .line 93
    const/4 v1, 0x2

    .line 94
    if-eq p0, v1, :cond_8

    .line 95
    .line 96
    const/4 v1, 0x3

    .line 97
    if-eq p0, v1, :cond_7

    .line 98
    .line 99
    const/4 v1, 0x5

    .line 100
    if-eq p0, v1, :cond_6

    .line 101
    .line 102
    packed-switch p0, :pswitch_data_0

    .line 103
    .line 104
    .line 105
    goto :goto_2

    .line 106
    :pswitch_0
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->TASTES_INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 107
    .line 108
    invoke-virtual {v0, p0}, LI6/u;->w(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V

    .line 109
    .line 110
    .line 111
    goto :goto_2

    .line 112
    :pswitch_1
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->LYRICS_INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 113
    .line 114
    invoke-virtual {v0, p0}, LI6/u;->w(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V

    .line 115
    .line 116
    .line 117
    goto :goto_2

    .line 118
    :pswitch_2
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->CONTAINERS_INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 119
    .line 120
    invoke-virtual {v0, p0}, LI6/u;->w(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V

    .line 121
    .line 122
    .line 123
    goto :goto_2

    .line 124
    :pswitch_3
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ITEMS_INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 125
    .line 126
    invoke-virtual {v0, p0}, LI6/u;->w(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V

    .line 127
    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_6
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->RESET_SYNC_IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 131
    .line 132
    invoke-virtual {v0, p0}, LI6/u;->w(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V

    .line 133
    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_7
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 137
    .line 138
    invoke-virtual {v0, p0}, LI6/u;->w(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V

    .line 139
    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_8
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIAL_IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 143
    .line 144
    invoke-virtual {v0, p0}, LI6/u;->w(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V

    .line 145
    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_9
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->VALIDATING:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 149
    .line 150
    invoke-virtual {v0, p0}, LI6/u;->w(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V

    .line 151
    .line 152
    .line 153
    :goto_2
    invoke-virtual {v0, p1}, LI6/u;->x(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 154
    .line 155
    .line 156
    return-void

    .line 157
    :pswitch_data_0
    .packed-switch 0x3c
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public createExtractors()[LZ3/n;
    .locals 2

    .line 1
    iget-object v0, p0, LH6/b;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LR3/n;

    .line 4
    .line 5
    iget-object v1, v0, LR3/n;->c:Lw4/e;

    .line 6
    .line 7
    iget-object p0, p0, LH6/b;->c:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Lz3/r;

    .line 10
    .line 11
    invoke-virtual {v1, p0}, Lw4/e;->a(Lz3/r;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    new-instance v1, Lw4/k;

    .line 18
    .line 19
    iget-object v0, v0, LR3/n;->c:Lw4/e;

    .line 20
    .line 21
    invoke-virtual {v0, p0}, Lw4/e;->c(Lz3/r;)Lw4/n;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-direct {v1, p0}, Lw4/k;-><init>(Lw4/n;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    new-instance v1, LR3/n$b;

    .line 30
    .line 31
    invoke-direct {v1, p0}, LR3/n$b;-><init>(Lz3/r;)V

    .line 32
    .line 33
    .line 34
    :goto_0
    const/4 p0, 0x1

    .line 35
    new-array p0, p0, [LZ3/n;

    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    aput-object v1, p0, v0

    .line 39
    .line 40
    return-object p0
.end method

.method public d(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LH6/b;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/apple/android/music/v1;

    .line 7
    .line 8
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 9
    .line 10
    iget-object v0, p0, LH6/b;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 13
    .line 14
    iget-object p0, p0, LH6/b;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {p0, v0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->B(Ljava/lang/String;Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/M0;

    .line 23
    .line 24
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 25
    .line 26
    iget-object v0, p0, LH6/b;->c:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Landroidx/lifecycle/MutableLiveData;

    .line 29
    .line 30
    iget-object p0, p0, LH6/b;->b:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p0, Landroidx/lifecycle/K;

    .line 33
    .line 34
    invoke-static {p0, v0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->z(Landroidx/lifecycle/K;Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/M0;Lcom/airbnb/epoxy/l$a;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_0
    .end packed-switch
.end method

.method public g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 7

    .line 1
    check-cast p1, Lcom/apple/android/music/D1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    if-nez p3, :cond_4

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p2, p1

    .line 14
    :goto_0
    instance-of p3, p2, Lq8/Ge;

    .line 15
    .line 16
    if-eqz p3, :cond_1

    .line 17
    .line 18
    check-cast p2, Lq8/Ge;

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-object p2, p1

    .line 22
    :goto_1
    if-eqz p2, :cond_4

    .line 23
    .line 24
    const p3, 0x7f0a0786

    .line 25
    .line 26
    .line 27
    iget-object v0, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 28
    .line 29
    invoke-virtual {v0, p3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    instance-of v0, p3, Ljava/lang/Integer;

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    move-object p1, p3

    .line 38
    check-cast p1, Ljava/lang/Integer;

    .line 39
    .line 40
    :cond_2
    if-eqz p1, :cond_3

    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    :goto_2
    move v2, p1

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    const/4 p1, -0x1

    .line 49
    goto :goto_2

    .line 50
    :goto_3
    iget-object p1, p0, LH6/b;->b:Ljava/lang/Object;

    .line 51
    .line 52
    move-object v0, p1

    .line 53
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    const-string v3, "ShelfItem"

    .line 60
    .line 61
    const/4 v5, 0x0

    .line 62
    iget-object v1, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 63
    .line 64
    const/16 v6, 0x60

    .line 65
    .line 66
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 67
    .line 68
    .line 69
    iget-object p0, p0, LH6/b;->c:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast p0, LX8/m0;

    .line 72
    .line 73
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    :cond_4
    return-void
.end method
