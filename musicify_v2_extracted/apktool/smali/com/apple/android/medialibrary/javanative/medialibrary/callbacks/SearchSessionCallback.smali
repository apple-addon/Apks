.class public Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/SearchSessionCallback;
.super Lorg/bytedeco/javacpp/FunctionPointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    link = {
        "androidappmusic"
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "SearchSessionCallback"


# instance fields
.field private weakSubscriber:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lzh/k<",
            "-",
            "LP6/a;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lzh/k;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/k<",
            "-",
            "LP6/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/FunctionPointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/SearchSessionCallback;->allocate()V

    .line 5
    .line 6
    .line 7
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 8
    .line 9
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/SearchSessionCallback;->weakSubscriber:Ljava/lang/ref/WeakReference;

    .line 13
    .line 14
    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public call(ILcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;Z)V
    .locals 3
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param

    .line 1
    sget-object p1, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/SearchSessionCallback;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/SearchSessionCallback;->weakSubscriber:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lzh/k;

    .line 10
    .line 11
    if-eqz p0, :cond_7

    .line 12
    .line 13
    new-instance p3, LP6/a;

    .line 14
    .line 15
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResults;->resultsType()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    sget-object v1, Lcom/apple/android/medialibrary/results/l$a;->ITEMS:Lcom/apple/android/medialibrary/results/l$a;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    const/4 v2, 0x0

    .line 30
    if-ne v0, v1, :cond_0

    .line 31
    .line 32
    invoke-static {p2, v2, p1}, Lcom/apple/android/medialibrary/results/i;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/i;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    sget-object v1, Lcom/apple/android/medialibrary/results/l$a;->ALBUMS:Lcom/apple/android/medialibrary/results/l$a;

    .line 38
    .line 39
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-ne v0, v1, :cond_1

    .line 44
    .line 45
    invoke-static {p2, v2, p1}, Lcom/apple/android/medialibrary/results/a;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/a;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    sget-object v1, Lcom/apple/android/medialibrary/results/l$a;->ARTISTS:Lcom/apple/android/medialibrary/results/l$a;

    .line 51
    .line 52
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eq v0, v1, :cond_6

    .line 57
    .line 58
    sget-object v1, Lcom/apple/android/medialibrary/results/l$a;->ITEM_ARTIST:Lcom/apple/android/medialibrary/results/l$a;

    .line 59
    .line 60
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-ne v0, v1, :cond_2

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    sget-object v1, Lcom/apple/android/medialibrary/results/l$a;->PLAYLISTS:Lcom/apple/android/medialibrary/results/l$a;

    .line 68
    .line 69
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-ne v0, v1, :cond_3

    .line 74
    .line 75
    invoke-static {p2, v2, p1}, Lcom/apple/android/medialibrary/results/k;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/k;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    goto :goto_1

    .line 80
    :cond_3
    sget-object v1, Lcom/apple/android/medialibrary/results/l$a;->GENRES:Lcom/apple/android/medialibrary/results/l$a;

    .line 81
    .line 82
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-ne v0, v1, :cond_4

    .line 87
    .line 88
    invoke-static {p2, v2, p1}, Lcom/apple/android/medialibrary/results/g;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/g;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    goto :goto_1

    .line 93
    :cond_4
    sget-object v1, Lcom/apple/android/medialibrary/results/l$a;->COMPOSERS:Lcom/apple/android/medialibrary/results/l$a;

    .line 94
    .line 95
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l$a;->a()I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-ne v0, v1, :cond_5

    .line 100
    .line 101
    invoke-static {p2, v2, p1}, Lcom/apple/android/medialibrary/results/e;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/e;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    goto :goto_1

    .line 106
    :cond_5
    const/4 p1, 0x0

    .line 107
    goto :goto_1

    .line 108
    :cond_6
    :goto_0
    invoke-static {p2, v2, p1}, Lcom/apple/android/medialibrary/results/b;->o(Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNative$SVMediaLibraryQueryResultsPtr;ZLjava/lang/String;)Lcom/apple/android/medialibrary/results/b;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    :goto_1
    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    .line 113
    .line 114
    .line 115
    iput-object p1, p3, LP6/a;->a:Lcom/apple/android/medialibrary/results/l;

    .line 116
    .line 117
    invoke-interface {p0, p3}, Lzh/k;->c(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    :cond_7
    return-void
.end method
