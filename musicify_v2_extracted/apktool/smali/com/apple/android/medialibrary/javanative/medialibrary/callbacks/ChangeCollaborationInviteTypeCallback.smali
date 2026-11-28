.class public Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ChangeCollaborationInviteTypeCallback;
.super Lorg/bytedeco/javacpp/FunctionPointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    link = {
        "androidappmusic"
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "ChangeCollaborationInviteTypeCallback"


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
    iput-object p1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ChangeCollaborationInviteTypeCallback;->observer:Lzh/o;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ChangeCollaborationInviteTypeCallback;->disposable:LAh/b;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ChangeCollaborationInviteTypeCallback;->stateProvider:LG6/g;

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ChangeCollaborationInviteTypeCallback;->allocate()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public call(Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;I)V
    .locals 2
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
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
    iput p2, v0, Lx6/a;->f:I

    .line 16
    .line 17
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ChangeCollaborationInviteTypeCallback;->disposable:LAh/b;

    .line 21
    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    invoke-interface {p1}, LAh/b;->e()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    iget-object p1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ChangeCollaborationInviteTypeCallback;->stateProvider:LG6/g;

    .line 32
    .line 33
    invoke-interface {p1}, LG6/g;->J()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    iget-object p0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ChangeCollaborationInviteTypeCallback;->observer:Lzh/o;

    .line 40
    .line 41
    invoke-interface {p0, v0}, Lzh/o;->onSuccess(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    iget-object p0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ChangeCollaborationInviteTypeCallback;->observer:Lzh/o;

    .line 46
    .line 47
    new-instance p1, LA6/b;

    .line 48
    .line 49
    const-string p2, "ERROR could not report the results canNotifyResult: false"

    .line 50
    .line 51
    invoke-direct {p1, p2}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {p0, p1}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method
