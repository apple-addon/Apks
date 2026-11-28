.class public Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/StartCollaborationCallback;
.super Lorg/bytedeco/javacpp/FunctionPointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    link = {
        "androidappmusic"
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "StartCollaborationCallback"


# instance fields
.field private disposable:LAh/b;

.field private observer:Lzh/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzh/o<",
            "-",
            "Lx6/a;",
            ">;"
        }
    .end annotation
.end field

.field private stateProvider:LG6/g;


# direct methods
.method public constructor <init>(Lzh/o;LAh/b;LG6/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-",
            "Lx6/a;",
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
    iput-object p1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/StartCollaborationCallback;->observer:Lzh/o;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/StartCollaborationCallback;->disposable:LAh/b;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/StartCollaborationCallback;->stateProvider:LG6/g;

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/StartCollaborationCallback;->allocate()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public call(Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;Ljava/lang/String;JJ)V
    .locals 2
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param

    .line 1
    new-instance v0, Lx6/a;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;->errorCode()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-direct {v1, p1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(I)V

    .line 10
    .line 11
    .line 12
    invoke-direct {v0, v1}, Lx6/a;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 13
    .line 14
    .line 15
    iput-wide p5, v0, Lx6/a;->d:J

    .line 16
    .line 17
    iput-wide p3, v0, Lx6/a;->c:J

    .line 18
    .line 19
    iput-object p2, v0, Lx6/a;->b:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/StartCollaborationCallback;->disposable:LAh/b;

    .line 25
    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    invoke-interface {p1}, LAh/b;->e()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    iget-object p1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/StartCollaborationCallback;->stateProvider:LG6/g;

    .line 36
    .line 37
    invoke-interface {p1}, LG6/g;->J()Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    iget-object p0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/StartCollaborationCallback;->observer:Lzh/o;

    .line 44
    .line 45
    invoke-interface {p0, v0}, Lzh/o;->onSuccess(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    iget-object p0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/StartCollaborationCallback;->observer:Lzh/o;

    .line 50
    .line 51
    new-instance p1, LA6/b;

    .line 52
    .line 53
    const-string p2, "ERROR could not report the results canNotifyResult: false"

    .line 54
    .line 55
    invoke-direct {p1, p2}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-interface {p0, p1}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method
