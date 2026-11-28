.class public Lcom/apple/android/music/renderer/javanative/Automation;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/renderer/javanative/Automation$a;,
        Lcom/apple/android/music/renderer/javanative/Automation$AutomationNativePtr;
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "Automation"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "seamlesscomposer"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "composer/Automation.h"
    }
    link = {
        "seamless-composer"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public native interpolation()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "seamlesscomposer::Automation::InterpolationType"
        }
    .end annotation
.end method

.method public native timeRange()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native track()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "seamlesscomposer::Automation::Track"
        }
    .end annotation
.end method

.method public native type()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "seamlesscomposer::Automation::AutomationType"
        }
    .end annotation
.end method

.method public native valueRange()Lcom/apple/android/music/renderer/javanative/RangeFloat$RangeNativePtr;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method
