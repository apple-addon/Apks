.class public Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;
.super Lorg/bytedeco/javacpp/FunctionPointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    link = {
        "medialibrarycore"
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "UpdateProgressEventCallback"


# instance fields
.field private final updateLibraryEventHandler:LG6/k;


# direct methods
.method public constructor <init>(LG6/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/FunctionPointer;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;->updateLibraryEventHandler:LG6/k;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;->allocate()V

    .line 7
    .line 8
    .line 9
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
.method public call(D)V
    .locals 3
    .param p1    # D
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "UpdateProgressEventCallback call() progress: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1, p2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;->LOG(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;->updateLibraryEventHandler:LG6/k;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    new-instance v0, Ly6/b;

    .line 23
    .line 24
    const-wide/high16 v1, 0x4059000000000000L    # 100.0

    .line 25
    .line 26
    mul-double/2addr p1, v1

    .line 27
    const/16 v1, 0x13

    .line 28
    .line 29
    invoke-direct {v0, v1, p1, p2}, Ly6/b;-><init>(ID)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/UpdateProgressEventCallback;->updateLibraryEventHandler:LG6/k;

    .line 33
    .line 34
    invoke-interface {p0, v0}, LG6/k;->b(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method
