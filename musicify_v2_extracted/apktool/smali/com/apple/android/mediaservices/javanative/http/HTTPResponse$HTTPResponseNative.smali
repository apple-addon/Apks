.class public Lcom/apple/android/mediaservices/javanative/http/HTTPResponse$HTTPResponseNative;
.super Lcom/apple/android/mediaservices/javanative/http/HTTPMessage$HTTPMessageNative;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/http/HTTPResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "HTTPResponseNative"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "HTTPResponse"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/mediaservices/javanative/http/HTTPMessage$HTTPMessageNative;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public native getStatus()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "status"
        }
    .end annotation
.end method

.method public native setStatus(I)V
.end method
