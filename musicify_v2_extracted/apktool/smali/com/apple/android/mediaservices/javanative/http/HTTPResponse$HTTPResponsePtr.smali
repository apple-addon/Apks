.class public Lcom/apple/android/mediaservices/javanative/http/HTTPResponse$HTTPResponsePtr;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/http/HTTPResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "HTTPResponsePtr"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "std::shared_ptr<mediaplatform::HTTPResponse>"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation


# instance fields
.field private context:Lcom/apple/android/mediaservices/javanative/http/HTTPResponse$HTTPResponseNative;


# direct methods
.method public constructor <init>(Lcom/apple/android/mediaservices/javanative/http/HTTPResponse$HTTPResponseNative;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/mediaservices/javanative/http/HTTPResponse$HTTPResponsePtr;->context:Lcom/apple/android/mediaservices/javanative/http/HTTPResponse$HTTPResponseNative;

    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/apple/android/mediaservices/javanative/http/HTTPResponse$HTTPResponsePtr;->allocate(Lcom/apple/android/mediaservices/javanative/http/HTTPResponse$HTTPResponseNative;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private native allocate(Lcom/apple/android/mediaservices/javanative/http/HTTPResponse$HTTPResponseNative;)V
.end method


# virtual methods
.method public native get()Lcom/apple/android/mediaservices/javanative/http/HTTPResponse$HTTPResponseNative;
.end method
