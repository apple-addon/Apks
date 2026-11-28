.class public Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryImportProgressEvent;
.super Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryEvent;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "SVMediaLibraryImportProgressEvent"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "SVMediaLibraryImportProgressEvent.hpp"
    }
    link = {
        "androidappmusic"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryEvent;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static native castToImportProgressEvent(Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryEvent;)Lcom/apple/android/medialibrary/javanative/medialibrary/svevents/SVMediaLibraryImportProgressEvent;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "static_cast<SVMediaLibraryImportProgressEvent*>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = ""
    .end annotation
.end method


# virtual methods
.method public native imported()J
.end method

.method public native total()J
.end method
