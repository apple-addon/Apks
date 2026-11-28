.class public final LF6/o;
.super LF6/n;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LF6/n<",
        "Lcom/apple/android/medialibrary/results/n;",
        ">;"
    }
.end annotation


# static fields
.field public static final synthetic j:I


# instance fields
.field public final f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

.field public final g:Ljava/lang/String;

.field public final h:LN6/g;

.field public final i:Lcom/apple/android/medialibrary/library/MediaLibrary$e;


# direct methods
.method public constructor <init>(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Ljava/lang/String;LN6/g;Lcom/apple/android/medialibrary/library/a;ILcom/apple/android/medialibrary/library/MediaLibrary$e;)V
    .locals 1

    .line 1
    const-string v0, "o"

    .line 2
    .line 3
    invoke-direct {p0, p5, v0, p4}, LF6/n;-><init>(ILjava/lang/String;LG6/g;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LF6/o;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 7
    .line 8
    iput-object p2, p0, LF6/o;->g:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p3, p0, LF6/o;->h:LN6/g;

    .line 11
    .line 12
    iput-object p6, p0, LF6/o;->i:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final t(Lzh/o;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-",
            "Lcom/apple/android/medialibrary/results/n;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LF6/n;->c:LG6/g;

    .line 2
    .line 3
    iget-object v1, p0, LF6/o;->g:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, LF6/o;->i:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 6
    .line 7
    :try_start_0
    iget-object v3, p0, LF6/o;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->e()I

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    iget-object v5, p0, LF6/o;->h:LN6/g;

    .line 18
    .line 19
    invoke-interface {v5}, LN6/g;->i()Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    invoke-virtual {v3, v1, v4, v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->searchForPattern(Ljava/lang/String;ILcom/apple/android/medialibrary/javanative/medialibrary/query/params/SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr;)Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNativeVector;

    .line 24
    .line 25
    .line 26
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    if-nez v3, :cond_0

    .line 28
    .line 29
    invoke-interface {v0}, LG6/g;->state()Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    new-instance p0, LA6/b;

    .line 40
    .line 41
    const-string v0, "searchForPattern returned null vector"

    .line 42
    .line 43
    invoke-direct {p0, v0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-interface {p1, p0}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_0
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNativeVector;->size()J

    .line 51
    .line 52
    .line 53
    new-instance v0, Lcom/apple/android/medialibrary/results/n;

    .line 54
    .line 55
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object v3, v0, Lcom/apple/android/medialibrary/results/n;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNativeVector;

    .line 59
    .line 60
    iput-object v1, v0, Lcom/apple/android/medialibrary/results/n;->a:Ljava/lang/String;

    .line 61
    .line 62
    const/4 v1, 0x0

    .line 63
    invoke-virtual {p0, p1, v0, v1}, LD6/a;->r(Lzh/o;Ljava/lang/Object;Ljava/lang/Runnable;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :catchall_0
    move-exception p0

    .line 68
    invoke-interface {v0}, LG6/g;->state()Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    new-instance v0, LA6/b;

    .line 79
    .line 80
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    const-string v1, "searchForPattern failed: "

    .line 85
    .line 86
    invoke-static {v1, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-direct {v0, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-interface {p1, v0}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    return-void
.end method
