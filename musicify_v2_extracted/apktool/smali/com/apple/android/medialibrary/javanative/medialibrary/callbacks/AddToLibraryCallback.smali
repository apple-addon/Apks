.class public Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/AddToLibraryCallback;
.super Lorg/bytedeco/javacpp/FunctionPointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    link = {
        "androidappmusic"
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "AddToLibraryCallback"


# instance fields
.field private final disposable:LAh/b;

.field private final observer:Lzh/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzh/o<",
            "-",
            "Lcom/apple/android/medialibrary/results/c;",
            ">;"
        }
    .end annotation
.end field

.field private final stateProvider:LG6/g;


# direct methods
.method public constructor <init>(Lzh/o;LAh/b;LG6/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-",
            "Lcom/apple/android/medialibrary/results/c;",
            ">;",
            "LAh/b;",
            "LG6/g;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/FunctionPointer;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/AddToLibraryCallback;->observer:Lzh/o;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/AddToLibraryCallback;->disposable:LAh/b;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/AddToLibraryCallback;->stateProvider:LG6/g;

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/AddToLibraryCallback;->allocate()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private static LOG(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public call(Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult$ChangeRequestResult;)V
    .locals 3
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult$ChangeRequestResult;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "AddItemsToLibraryCallback call() cloudCmdID: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult$ChangeRequestResult;->getCloudCommandID()J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/AddToLibraryCallback;->LOG(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/AddToLibraryCallback;->disposable:LAh/b;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-interface {v0}, LAh/b;->e()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult$ChangeRequestResult;->getCloudCommandID()J

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_0
    iget-object v0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/AddToLibraryCallback;->stateProvider:LG6/g;

    .line 37
    .line 38
    invoke-interface {v0}, LG6/g;->J()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    new-instance v0, Lcom/apple/android/medialibrary/results/c;

    .line 45
    .line 46
    invoke-direct {v0, p1}, Lcom/apple/android/medialibrary/results/c;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaChangeRequestResult$ChangeRequestResult;)V

    .line 47
    .line 48
    .line 49
    iget-object p0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/AddToLibraryCallback;->observer:Lzh/o;

    .line 50
    .line 51
    invoke-interface {p0, v0}, Lzh/o;->onSuccess(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_1
    iget-object p0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/AddToLibraryCallback;->observer:Lzh/o;

    .line 56
    .line 57
    new-instance p1, LA6/b;

    .line 58
    .line 59
    const-string v0, "ERROR could not report the results canNotifyResult: false"

    .line 60
    .line 61
    invoke-direct {p1, v0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {p0, p1}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method
