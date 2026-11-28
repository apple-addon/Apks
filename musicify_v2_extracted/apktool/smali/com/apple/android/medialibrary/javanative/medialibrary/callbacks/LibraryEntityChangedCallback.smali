.class public Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LibraryEntityChangedCallback;
.super Lorg/bytedeco/javacpp/FunctionPointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    link = {
        "androidappmusic"
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "LibraryEntityChangedCallback"


# instance fields
.field private handler:LG6/d;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 4
    invoke-direct {p0}, Lorg/bytedeco/javacpp/FunctionPointer;-><init>()V

    .line 5
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LibraryEntityChangedCallback;->allocate()V

    return-void
.end method

.method public constructor <init>(LG6/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/FunctionPointer;-><init>()V

    .line 2
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LibraryEntityChangedCallback;->allocate()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LibraryEntityChangedCallback;->handler:LG6/d;

    return-void
.end method

.method private native allocate()V
.end method

.method private convertNativeVectorToList(Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->size()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    const-wide/16 v2, 0x0

    .line 13
    .line 14
    cmp-long v0, v0, v2

    .line 15
    .line 16
    if-lez v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->size()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    const/4 v2, 0x0

    .line 23
    :goto_0
    int-to-long v3, v2

    .line 24
    cmp-long v5, v3, v0

    .line 25
    .line 26
    if-gez v5, :cond_0

    .line 27
    .line 28
    invoke-virtual {p1, v3, v4}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->get(J)J

    .line 29
    .line 30
    .line 31
    move-result-wide v3

    .line 32
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    add-int/lit8 v2, v2, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-object p0
.end method

.method private mapEntityTypeToContentType(Lcom/apple/android/medialibrary/library/MediaLibrary$e;)I
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LibraryEntityChangedCallback$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p0, p0, p1

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    return p0

    .line 14
    :pswitch_0
    const/4 p0, 0x7

    .line 15
    return p0

    .line 16
    :pswitch_1
    const/4 p0, 0x3

    .line 17
    return p0

    .line 18
    :pswitch_2
    const/16 p0, 0x8

    .line 19
    .line 20
    return p0

    .line 21
    :pswitch_3
    const/4 p0, 0x6

    .line 22
    return p0

    .line 23
    :pswitch_4
    const/4 p0, 0x4

    .line 24
    return p0

    .line 25
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public call(Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;)V
    .locals 9
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;->entityPid()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;->contentType()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;->added()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;->removed()Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;->playlistEventType()I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVEntityChangedEvent$EntityChangedEventNative;->entityNewPid()J

    .line 57
    .line 58
    .line 59
    move-result-wide v6

    .line 60
    invoke-static {v2}, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->a(I)Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-direct {p0, p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LibraryEntityChangedCallback;->mapEntityTypeToContentType(Lcom/apple/android/medialibrary/library/MediaLibrary$e;)I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    new-instance v2, Lv6/c;

    .line 69
    .line 70
    sget-object v8, Lv6/d;->Companion:Lv6/d$a;

    .line 71
    .line 72
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    invoke-static {}, Lv6/d;->a()[Lv6/d;

    .line 76
    .line 77
    .line 78
    move-result-object v8

    .line 79
    aget-object v5, v8, v5

    .line 80
    .line 81
    invoke-direct {p0, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LibraryEntityChangedCallback;->convertNativeVectorToList(Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;)Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-direct {p0, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LibraryEntityChangedCallback;->convertNativeVectorToList(Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;)Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    const-string v8, "playlistEventType"

    .line 90
    .line 91
    invoke-static {v5, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    const-string v8, "added"

    .line 95
    .line 96
    invoke-static {v3, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    const-string v8, "removed"

    .line 100
    .line 101
    invoke-static {v4, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 105
    .line 106
    .line 107
    iput-wide v0, v2, Lv6/c;->a:J

    .line 108
    .line 109
    iput p1, v2, Lv6/c;->b:I

    .line 110
    .line 111
    iput-object v5, v2, Lv6/c;->c:Lv6/d;

    .line 112
    .line 113
    iput-object v3, v2, Lv6/c;->d:Ljava/util/List;

    .line 114
    .line 115
    iput-object v4, v2, Lv6/c;->e:Ljava/util/List;

    .line 116
    .line 117
    iput-wide v6, v2, Lv6/c;->f:J

    .line 118
    .line 119
    iget-object p0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LibraryEntityChangedCallback;->handler:LG6/d;

    .line 120
    .line 121
    check-cast p0, LA6/e;

    .line 122
    .line 123
    iget-object p0, p0, LA6/e;->b:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 126
    .line 127
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->s:LXh/b;

    .line 128
    .line 129
    invoke-virtual {p0}, LXh/b;->p()Z

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    if-eqz p1, :cond_0

    .line 134
    .line 135
    invoke-virtual {p0, v2}, LXh/b;->c(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    :cond_0
    return-void
.end method
