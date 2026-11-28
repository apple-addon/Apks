.class public Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;,
        Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "Error.h"
    }
    link = {
        "medialibrarycore"
    }
.end annotation


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->load()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
