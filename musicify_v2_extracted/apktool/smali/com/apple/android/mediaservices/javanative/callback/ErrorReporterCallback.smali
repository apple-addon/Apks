.class public Lcom/apple/android/mediaservices/javanative/callback/ErrorReporterCallback;
.super Lorg/bytedeco/javacpp/FunctionPointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    link = {
        "androidappmusic"
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "ErrorReporterCallback"


# instance fields
.field private final weakSubscriber:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/google/firebase/crashlytics/FirebaseCrashlytics;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/google/firebase/crashlytics/FirebaseCrashlytics;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/FunctionPointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/mediaservices/javanative/callback/ErrorReporterCallback;->allocate()V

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
    iput-object v0, p0, Lcom/apple/android/mediaservices/javanative/callback/ErrorReporterCallback;->weakSubscriber:Ljava/lang/ref/WeakReference;

    .line 13
    .line 14
    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public call(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param

    .line 1
    iget-object p0, p0, Lcom/apple/android/mediaservices/javanative/callback/ErrorReporterCallback;->weakSubscriber:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 8
    .line 9
    new-instance v0, Ljava/lang/Throwable;

    .line 10
    .line 11
    invoke-direct {v0, p1}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
